CREATE OR REPLACE TRIGGER TR_TXN_POPULATE_EXT
  BEFORE INSERT OR UPDATE ON TB_TXN_EXT_ALERT_LOG
  FOR EACH ROW
   WHEN (NEW.PROCESS_STATUS = 'U') DECLARE
  L_MSG      VARCHAR2(500);
  L_URL      VARCHAR2(1000);
  L_RESPONSE VARCHAR2(1000);
BEGIN

    L_URL := 'http://10.111.30.126:7077/AMSEXTERNAL/v1/NotifyPayment';
  
    BEGIN
    
      PKG_EXT_UTILS.PR_CALL_URL(P_REQUEST => :NEW.REQUEST,
                                P_URL => L_URL,
                                P_RESPONSE => L_RESPONSE);
DBMS_OUTPUT.PUT_LINE('Trigger Response'||l_response);                                 
                                
      IF REGEXP_SUBSTR(L_RESPONSE, '\"(.*?)\"', 1, 2, NULL, 1) = 'Success' THEN
        :NEW.PROCESS_STATUS      := 'P';
        :NEW.FAIL_REASON := 'Success';
      /*ELSIF L_RESPONSE IS NULL THEN
        :NEW.PROCESS_STATUS      := 'F';
        :NEW.FAIL_REASON := 'Null Response';*/
      ELSE
        :NEW.PROCESS_STATUS      := 'F';
        :NEW.FAIL_REASON := L_RESPONSE;
      END IF;
    
    EXCEPTION
      WHEN OTHERS THEN
        L_MSG := SQLERRM;
    END;

EXCEPTION
  WHEN OTHERS THEN
    L_MSG := SQLERRM;
    INSERT INTO TB_EXCEPTION_LOG A
    VALUES
      ('23',
       'TR_TXN_POPULATE_EXT',
       :NEW.AC_ENTRY_SR_NO || ' ' || L_MSG,
       DBMS_UTILITY.FORMAT_ERROR_BACKTRACE,
       SYSDATE);
  
END;
/

