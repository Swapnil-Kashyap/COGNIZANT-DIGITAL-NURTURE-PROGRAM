DECLARE
    
    CURSOR c_due_loans IS
        SELECT c.customer_name, l.loan_id, l.due_date
        FROM customers c
        JOIN loans l ON c.customer_id = l.customer_id
        WHERE l.due_date BETWEEN SYSDATE AND (SYSDATE + 30);
BEGIN
    
    FOR v_loan IN c_due_loans LOOP
        
        DBMS_OUTPUT.PUT_LINE('Reminder: Customer ' || v_loan.customer_name || 
                             ', your loan (ID: ' || v_loan.loan_id || 
                             ') is due on ' || TO_CHAR(v_loan.due_date, 'YYYY-MM-DD') || '.');
    END LOOP;
END;
/