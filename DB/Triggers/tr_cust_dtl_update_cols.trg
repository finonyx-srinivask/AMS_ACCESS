CREATE OR REPLACE TRIGGER TR_CUST_DTL_UPDATE_COLS
  BEFORE INSERT OR UPDATE ON TB_CUSTOMER_DETAILS
  FOR EACH ROW
  WHEN ((NVL(OLD.ACCOUNT_NUMBER, 'X') != NEW.ACCOUNT_NUMBER) OR
       (NVL(NEW.MOBILE_NO, 'X') != NEW.MOBILE_NO))       
DECLARE
  L_ERRMSG TB_EXCEPTION_LOG.ERROR_MSG%TYPE;
BEGIN

  :NEW.MOBILE_NO_TYPE := CASE
                           WHEN (SUBSTR(:NEW.MOBILE_NO, 1, 3) IN
                                ('234', '080', '070', '081', '090')) THEN
                            'L'
                           WHEN (SUBSTR(NVL(:NEW.MOBILE_NO, 'X'), 1, 3) = 'X') THEN
                            NULL
                           ELSE
                            'I'
                         END;
  IF (NVL(:OLD.ACCOUNT_NUMBER, 'X') <> :NEW.ACCOUNT_NUMBER) THEN
    :NEW.MASKED_ACC_NO := SUBSTR(:NEW.ACCOUNT_NUMBER, 1, 3) ||
                          REGEXP_REPLACE(SUBSTR(:NEW.ACCOUNT_NUMBER, 4, 6),
                                         '[a-z|A-Z|0-9]',
                                         '*') ||
                          SUBSTR(:NEW.ACCOUNT_NUMBER, -3, 3);
  END IF;
EXCEPTION
  WHEN OTHERS THEN
    L_ERRMSG := SQLERRM;
    INSERT INTO TB_EXCEPTION_LOG
      (ERROR_COD, PROCESS, ERROR_MSG, ERROR_OBJECT, ERROR_DATE)
    VALUES
      ('100',
       'TR_CUST_DTL_UPDATE_COLS',
       L_ERRMSG,
       'TR_CUST_DTL_UPDATE_COLS',
       SYSDATE);
END;
/

