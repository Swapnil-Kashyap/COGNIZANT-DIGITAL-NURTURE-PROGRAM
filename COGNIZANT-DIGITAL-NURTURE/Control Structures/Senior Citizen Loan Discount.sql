DECLARE
    
    CURSOR c_senior_customers IS
        SELECT customer_id 
        FROM customers 
        WHERE age > 60;
BEGIN
   
    FOR v_customer IN c_senior_customers LOOP
        
        SET interest_rate = interest_rate - 1
        WHERE customer_id = v_customer.customer_id;
    END LOOP;
    
    
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Discounts applied successfully.');
END;
/