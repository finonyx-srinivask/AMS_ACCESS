CREATE OR REPLACE TRIGGER TR_TXN_SMS_ALERTS
  AFTER INSERT ON TB_TXN_ETL
  FOR EACH ROW
  WHEN (NEW.SMS_STATUS = 'N')
DECLARE
  L_ERRMSG TB_EXCEPTION_LOG.ERROR_MSG%TYPE;
BEGIN

  FOR REC IN (SELECT *
                FROM TB_CUSTOMER_DETAILS C
               WHERE C.ACCOUNT_NUMBER = :NEW.AC_NO
                 AND C.MOBILE_NO IS NOT NULL
                 AND C.ALERT_ENABLED = 'Y'
                 AND C.SMS_ENABLED = 'Y') LOOP
    BEGIN
      INSERT INTO TB_TXN_SMS_ALERT_LOG
        (ID,
         MODULE,
         TRN_REF_NO,
         AC_ENTRY_SR_NO,
         CUSTOMER_NO,
         AC_BRANCH,
         AC_NO,
         DR_CR,
         TRN_BRN,
         TRN_CCY,
         TRN_AMT,
         TRN_CODE,
         AMOUNT_TAG,
         RELATED_REFERENCE,
         EVENT,
         INSTRUMENT,
         TRN_DATE,
         VALUE_DATE,
         AVAIL_BAL,
         LEDGER_BAL,
         NARRATIVE,
         MOBILE_NUMBER,
         SMS_SHOW_BALANCE,
         SMS_CR,
         SMS_CR_LIMIT,
         SMS_DR,
         SMS_DR_LIMIT,
         SMS_ACC_MASK,
         LANG_CODE,
         CUSTOMER_CATEGORY,
         MASKED_ACC_NO,
         CUSTOMER_FULL_NAME,
         FLEX_TIME,
         JOB_ID)
      VALUES
        (SQ_RECORD_ID.NEXTVAL,
         :NEW.MODULE,
         :NEW.TRN_REF_NO,
         :NEW.AC_ENTRY_SR_NO,
         :NEW.RELATED_CUSTOMER,
         :NEW.AC_BRANCH,
         :NEW.AC_NO,
         :NEW.DR_CR,
         :NEW.TRN_BRN,
         :NEW.TRN_CCY,
         :NEW.TRN_AMT,
         :NEW.TRN_CODE,
         :NEW.AMOUNT_TAG,
         :NEW.RELATED_REFERENCE,
         :NEW.EVENT,
         :NEW.INSTRUMENT,
         :NEW.TRN_DATE,
         :NEW.VALUE_DATE,
         :NEW.AVAIL_BAL,
         :NEW.LEDGER_BAL,
         :NEW.NARRATIVE,
         REC.MOBILE_NO,
         REC.SMS_SHOW_BALANCE,
         REC.SMS_CR,
         REC.SMS_CR_LIMIT,
         REC.SMS_DR,
         REC.SMS_DR_LIMIT,
         REC.SMS_ACC_MASK,
         REC.LANG_CODE,
         REC.CUSTOMER_CATEGORY,
         REC.MASKED_ACC_NO,
         REC.CUSTOMER_FULL_NAME,
         :NEW.FLEX_TIME,
         :NEW.JOB_ID);
    
    EXCEPTION
      WHEN OTHERS THEN
        L_ERRMSG := SQLERRM;
        BEGIN
          INSERT INTO TB_EXCEPTION_LOG
            (ERROR_COD, PROCESS, ERROR_MSG, ERROR_OBJECT, ERROR_DATE)
          VALUES
            ('TR_TXN_SMS_ALERTS',
             'MOBILE INSERT',
             L_ERRMSG,
             :NEW.AC_ENTRY_SR_NO,
             SYSDATE);
        EXCEPTION
          WHEN OTHERS THEN
            NULL;
        END;
    END;
  END LOOP;
EXCEPTION
  WHEN OTHERS THEN
    L_ERRMSG := SQLERRM;
    BEGIN
      INSERT INTO TB_EXCEPTION_LOG
        (ERROR_COD, PROCESS, ERROR_MSG, ERROR_OBJECT, ERROR_DATE)
      VALUES
        ('TR_TXN_SMS_ALERTS',
         'WOT OUTSIDE LOOP',
         L_ERRMSG,
         :NEW.AC_ENTRY_SR_NO,
         SYSDATE);
    EXCEPTION
      WHEN OTHERS THEN
        NULL;
    END;
END;
/

