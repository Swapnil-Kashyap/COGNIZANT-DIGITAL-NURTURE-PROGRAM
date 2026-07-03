CREATE OR REPLACE PROCEDURE TransferFunds (
    p_from_account IN NUMBER,
    p_to_account   IN NUMBER,
    p_amount       IN NUMBER
) IS
    v_current_balance NUMBER;
BEGIN
    -- 1. Fetch and lock the source account balance to prevent race conditions
    SELECT balance INTO v_current_balance
    FROM accounts
    WHERE account_id = p_from_account
    FOR UPDATE; 

    -- 2. Verify the account has sufficient funds
    IF v_current_balance >= p_amount THEN
        -- Deduct from the source account
        UPDATE accounts
        SET balance = balance - p_amount
        WHERE account_id = p_from_account;

        -- Add to the destination account
        UPDATE accounts
        SET balance = balance + p_amount
        WHERE account_id = p_to_account;

        -- Finalize the transaction
        COMMIT;
        DBMS_OUTPUT.PUT_LINE('Transfer of $' || p_amount || ' completed successfully.');
    ELSE
        -- Cancel the transaction if funds are too low
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Transfer failed: Insufficient funds in the source account.');
    END IF;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Error: Source account does not exist.');
    WHEN OTHERS THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Unexpected error during transfer: ' || SQLERRM);
END TransferFunds;
/