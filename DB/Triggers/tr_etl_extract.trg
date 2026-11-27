CREATE OR REPLACE TRIGGER TR_ETL_EXTRACT
  AFTER INSERT ON FCUBSLIVE.ACTB_DAILY_LOG
  FOR EACH ROW
  WHEN (NEW.AUTH_STAT = 'A' AND NEW.CUST_GL = 'A' AND NEW.EVENT <> 'REVL' AND
       NEW.TRN_CODE NOT IN
       ('SAC', 'TAC', 'DTI', 'VAT', 'DIN', 'MSD', 'MCD', 'ABT','PLF','CIN') AND
       NEW.BATCH_NO IS NULL AND NEW.USER_ID != 'DYMIGRATION')
DECLARE
  L_ERRMSG     TB_EXCEPTION_LOG.ERROR_MSG%TYPE;
  L_AVAIL_BAL  NUMBER := 0;
  L_LEDGER_BAL NUMBER := 0;
  L_TRN_AMT    NUMBER := 0;
BEGIN
  L_TRN_AMT   := CASE :NEW.AC_CCY
                   WHEN 'NGN' THEN
                    :NEW.LCY_AMOUNT
                   ELSE
                    :NEW.FCY_AMOUNT
                 END;
  L_AVAIL_BAL := FCUBSLIVE.CASAPKS.FN_POPULATE_NET_BALANCE(:NEW.AC_NO,
                                                           :NEW.AC_BRANCH);

  SELECT ACY_CURR_BALANCE
    INTO L_LEDGER_BAL
    FROM FCUBSLIVE.STTM_CUST_ACCOUNT
   WHERE BRANCH_CODE = :NEW.AC_BRANCH
     AND CUST_AC_NO = :NEW.AC_NO;

  INSERT INTO TB_TXN_ETL
    (JOB_ID,
     MODULE,
     TRN_REF_NO,
     AC_ENTRY_SR_NO,
     EVENT_SR_NO,
     RELATED_ACCOUNT,
     RELATED_CUSTOMER,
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
     FLEX_TIME)
  VALUES
    (1, --SQ_JOB_ID.NEXTVAL,
     :NEW.MODULE,
     :NEW.TRN_REF_NO,
     :NEW.AC_ENTRY_SR_NO,
     :NEW.EVENT_SR_NO,
     :NEW.RELATED_ACCOUNT,
     :NEW.RELATED_CUSTOMER,
     :NEW.AC_BRANCH,
     :NEW.AC_NO,
     :NEW.DRCR_IND,
     SUBSTR(:NEW.TRN_REF_NO, 1, 3),
     :NEW.AC_CCY,
     L_TRN_AMT,
     :NEW.TRN_CODE,
     :NEW.AMOUNT_TAG,
     :NEW.RELATED_REFERENCE,
     :NEW.EVENT,
     :NEW.INSTRUMENT_CODE,
     :NEW.TRN_DT,
     :NEW.VALUE_DT,
     L_AVAIL_BAL,
     L_LEDGER_BAL,
     CASE WHEN :NEW.USER_ID != 'FLEXSWITCH' THEN SUBSTR(WEBSERVE.FN_GET_DESC(:NEW.MODULE,
                                 :NEW.TRN_REF_NO,
                                 :NEW.AC_ENTRY_SR_NO,
                                 :NEW.EVENT_SR_NO,
                                 :NEW.TRN_CODE,
                                 :NEW.RELATED_ACCOUNT,
                                 :NEW.AC_NO,
                                 :NEW.AC_BRANCH,
                                 :NEW.AC_CCY,
                                 :NEW.AMOUNT_TAG,
                                 :NEW.EVENT,
                                 :NEW.INSTRUMENT_CODE,
                                 :NEW.RELATED_CUSTOMER,
                                 :NEW.VALUE_DT,
                                 :NEW.TRN_DT,
                                 :NEW.RELATED_REFERENCE),
            1,
            42) WHEN :NEW.USER_ID = 'FLEXSWITCH' THEN SUBSTR(PKG_GET_BALANCE_NARRATIVE.FN_GET_NARRTIVE_ATMPOS(:NEW.EXTERNAL_REF_NO,
                                                             :NEW.PRODUCT,
                                                             :NEW.DRCR_IND,
                                                             :NEW.TRN_CODE),
            1,
            42) END,
     :NEW.STMT_DT);

EXCEPTION
  WHEN OTHERS THEN
    L_ERRMSG := SQLERRM;
    BEGIN
      INSERT INTO TB_EXCEPTION_LOG
        (ERROR_COD, PROCESS, ERROR_MSG, ERROR_OBJECT, ERROR_DATE)
      VALUES
        ('ETL_EXTRACTION_TRIGGER',
         'TR_ETL_EXTRACT',
         L_ERRMSG,
         :NEW.AC_ENTRY_SR_NO,
         SYSDATE);
    EXCEPTION
      WHEN OTHERS THEN
        NULL;
    END;
END;
/

