DECLARE
    
    CURSOR c_customers IS
        SELECT customer_id, balance 
        FROM customers;
BEGIN
   
    FOR v_customer IN c_customers LOOP
        
        IF v_customer.balance > 10000 THEN
            UPDATE customers
            SET is_vip = 'TRUE'
            WHERE customer_id = v_customer.customer_id;
        END IF;
    END LOOP;
    
  
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('VIP statuses updated successfully.');
END;
/