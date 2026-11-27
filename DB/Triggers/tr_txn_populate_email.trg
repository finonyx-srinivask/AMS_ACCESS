CREATE OR REPLACE TRIGGER TR_TXN_POPULATE_EMAIL
  BEFORE INSERT ON TB_TXN_EMAIL_ALERT_LOG
  FOR EACH ROW
  WHEN (NEW.ALERT_ENABLED = 'Y' AND NEW.EMAIL_ENABLED = 'Y')
DECLARE
  L_MSG      VARCHAR2(500);
  L_URL      VARCHAR2(1000);
  L_RESPONSE VARCHAR2(1000);
  L_BRN      VARCHAR2(1000);
  L_FILENAME VARCHAR2(500);
BEGIN

  IF (:NEW.DR_CR = 'C' AND :NEW.EMAIL_CR = 'Y' AND
     :NEW.EMAIL_CR_LIMIT <= ABS(:NEW.TRN_AMT)) OR
     (:NEW.DR_CR = 'D' AND :NEW.EMAIL_DR = 'Y' AND
     :NEW.EMAIL_DR_LIMIT <= ABS(:NEW.TRN_AMT)) THEN
  
    :NEW.DR_CR := CASE
                    WHEN :NEW.DR_CR = 'D' AND :NEW.EVENT <> 'REVR' THEN
                     'Debited'
                    WHEN :NEW.DR_CR = 'D' AND :NEW.EVENT = 'REVR' THEN
                     'Credited'
                    WHEN :NEW.DR_CR = 'C' AND :NEW.EVENT <> 'REVR' THEN
                     'Credited'
                    WHEN :NEW.DR_CR = 'C' AND :NEW.EVENT = 'REVR' THEN
                     'Debited'
                    ELSE
                     ''
                  END;
  
    :NEW.MASKED_ACC_NO := CASE
                            WHEN :NEW.EMAIL_ACC_MASK = 'N' THEN
                             :NEW.AC_NO
                            ELSE
                             :NEW.MASKED_ACC_NO
                          END;
  
    :NEW.AVAIL_BAL := CASE
                        WHEN :NEW.EMAIL_SHOW_BALANCE = 'N' THEN
                         0
                        ELSE
                         :NEW.AVAIL_BAL
                      END;
    :NEW.LEDGER_BAL := CASE
                         WHEN :NEW.EMAIL_SHOW_BALANCE = 'N' THEN
                          0
                         ELSE
                          :NEW.LEDGER_BAL
                       END;
  
    :NEW.JOB_ID := SQ_JOB_ID.NEXTVAL;
  
    SELECT BRANCH_NAME
      INTO L_BRN
      FROM STTM_BRANCH@FCUBS
     WHERE BRANCH_CODE = :NEW.TRN_BRN;
  
    /*L_URL := CASE
      WHEN :NEW.JOB_ID = 1 THEN
       'http://10.111.30.126:7003/EMAILTXNALERTSJ1/v1/SMTP1'
      WHEN :NEW.JOB_ID = 2 THEN
       'http://10.111.30.126:7007/EMAILTXNALERTSJ2/v1/SMTP1'
      WHEN :NEW.JOB_ID = 3 THEN
       'http://10.111.30.126:7004/EMAILTXNALERTSJ1/v1/SMTP1'
      WHEN :NEW.JOB_ID = 4 THEN
       'http://10.111.30.126:7008/EMAILTXNALERTSJ2/v1/SMTP1'
      WHEN :NEW.JOB_ID = 5 THEN
       'http://10.111.30.126:7005/EMAILTXNALERTSJ1/v1/SMTP1'
      WHEN :NEW.JOB_ID = 6 THEN
       'http://10.111.30.126:7009/EMAILTXNALERTSJ2/v1/SMTP1'
      WHEN :NEW.JOB_ID = 7 THEN
       'http://10.111.30.126:7006/EMAILTXNALERTSJ1/v1/SMTP1'
      WHEN :NEW.JOB_ID = 8 THEN
       'http://10.111.30.126:7010/EMAILTXNALERTSJ2/v1/SMTP1'
      ELSE
       NULL
    END;*/
  
    /* L_URL := CASE
      WHEN :NEW.JOB_ID IN (1, 3, 5, 7, 9) THEN
       'http://10.111.30.126:7077/EMAILTXNALERTSJ2/v1/SMTP1'
      ELSE
       'http://10.111.30.126:7077/EMAILTXNALERTSJ1/v1/SMTP1'
    END;*/
  
    --L_URL := 'http://10.111.30.126:7077/EMAILTXNALERTSJ2/v1/SMTP1';
  
    /* L_URL := CASE
      WHEN :NEW.JOB_ID IN (1, 3, 5, 7, 9) THEN
       'http://10.111.30.126:7077/EMAILTXNALERTSJDS2/v1/SMTP1'
      ELSE
       'http://10.111.30.126:7077/EMAILTXNALERTSJDS1/v1/SMTP1'
    END;*/
  
    IF NVL(:NEW.LAST10, 'N') = 'N' THEN
      L_URL := CASE
                 WHEN :NEW.JOB_ID IN (1, 3, 5, 7, 9) THEN
                  'http://10.111.30.126:7077/EMAILTXNALERTSJDS2/v1/SMTP1'
                 ELSE
                  'http://10.111.30.126:7077/EMAILTXNALERTSJ2/v1/SMTP1'
               END;
      L_FILENAME := 'EmailAlertTemplate_Client';         
    ELSE
      L_URL := CASE
                 WHEN :NEW.JOB_ID IN (1, 3, 5, 7, 9) THEN
                  'http://10.111.30.126:7077/EMAILTXNALERTLTEN1/v1/SMTP1'
                 ELSE
                  'http://10.111.30.126:7077/EMAILTXNALERTLTEN2/v1/SMTP1'
               END;
      L_FILENAME := 'EmailAlertTemplate_Last10';
    END IF;
  
    BEGIN
      begin
     insert into tb_multiple_email_alerts_log(ac_entry_sr_no,email_id)
     values(:new.ac_entry_sr_no,:new.email_id);
     end;
      PKG_EMAIL_UTILS.PR_SEND_EMAIL(P_MAILID         => :NEW.EMAIL_ID,
                                    P_CUST_NAME      => :NEW.CUSTOMER_FULL_NAME,
                                    P_DRCR_IND       => :NEW.DR_CR,
                                    P_CCY            => :NEW.TRN_CCY,
                                    P_TXN_AMOUNT     => :NEW.TRN_AMT,
                                    P_AC_ENTRY_SR_NO => :NEW.AC_ENTRY_SR_NO,
                                    P_AC_NO          => :NEW.AC_NO,
                                    P_AC_NO_M        => :NEW.MASKED_ACC_NO,
                                    P_NARRATION      => :NEW.NARRATIVE,
                                    P_TRN_REF_NO     => :NEW.TRN_REF_NO,
                                    P_TXN_BRANCH     => L_BRN,
                                    P_ACBRANCH       => :NEW.AC_BRANCH,
                                    P_TXN_DATE       => :NEW.TRN_DATE,
                                    P_VALUE_DATE     => :NEW.VALUE_DATE,
                                    P_SUBJECT        => 'Transaction Alert',
                                    P_FILENAME       => L_FILENAME,
                                    P_ALERT_REF_NO   => :NEW.AC_ENTRY_SR_NO,
                                    P_URL            => L_URL,
                                    P_AVAIL_BAL      => :NEW.AVAIL_BAL,
                                    P_LEDGER_BAL     => :NEW.LEDGER_BAL,
                                    P_RESPONSE       => L_RESPONSE);
      IF L_RESPONSE = 'Success' THEN
        :NEW.EMAIL_STATUS      := 'P';
        :NEW.EMAIL_FAIL_REASON := 'Success';
      ELSIF L_RESPONSE IS NULL THEN
        :NEW.EMAIL_STATUS      := 'F';
        :NEW.EMAIL_FAIL_REASON := 'SMTP Call Failed ' || :NEW.JOB_ID || '~' ||
                                  L_URL;
      ELSE
        :NEW.EMAIL_STATUS      := 'R';
        :NEW.EMAIL_FAIL_REASON := L_RESPONSE || ' Denied by EMAIL API';
      END IF;
    
    EXCEPTION
      WHEN OTHERS THEN
        L_MSG := SQLERRM;
        INSERT INTO TB_EXCEPTION_LOG_EMAIL
          (ACC_SR_NO, EMAIL, ERR_OBJ, MSG)
        VALUES
          (:NEW.AC_ENTRY_SR_NO, :NEW.EMAIL_ID, 'TEST_ACCESS_EMAIL', L_MSG);
        /*        :NEW.EMAIL_STATUS      := 'R';
        :NEW.EMAIL_FAIL_REASON := 'Denied by SMTP';*/
    END;
  
  ELSE
    :NEW.EMAIL_STATUS      := 'R';
    :NEW.EMAIL_FAIL_REASON := 'Denied By Profile';
  END IF;
EXCEPTION
  WHEN OTHERS THEN
    L_MSG := SQLERRM;
    INSERT INTO TB_EXCEPTION_LOG A
    VALUES
      ('23',
       'TR_TXN_POPULATE_EMAIL',
       :NEW.AC_ENTRY_SR_NO || ' ' || L_MSG,
       DBMS_UTILITY.FORMAT_ERROR_BACKTRACE,
       SYSDATE);
  
END;
/

