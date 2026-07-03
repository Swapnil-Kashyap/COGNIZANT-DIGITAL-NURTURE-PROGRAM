CREATE OR REPLACE PROCEDURE UpdateEmployeeBonus (
    p_department_id IN NUMBER,
    p_bonus_percent IN NUMBER
) IS
BEGIN
    
    UPDATE employees
    SET salary = salary + (salary * (p_bonus_percent / 100))
    WHERE department_id = p_department_id;

    
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Bonuses applied to department ' || p_department_id || '.');
    
EXCEPTION
    WHEN OTHERS THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Error updating bonuses: ' || SQLERRM);
END UpdateEmployeeBonus;
/