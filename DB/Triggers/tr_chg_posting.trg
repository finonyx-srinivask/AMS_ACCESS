CREATE OR REPLACE TRIGGER TR_CHG_POSTING
  BEFORE UPDATE OF POSTING_STATUS ON TB_CHARGE_POST
  FOR EACH ROW
--FOLLOWS TR_CHG_POST_CALCULATE
  WHEN (OLD.POSTING_STATUS != 'U' AND NEW.POSTING_STATUS = 'U')
DECLARE
  L_MSG VARCHAR2(2000);
  --  L_RESPONSE       VARCHAR2(32767);
  L_BALANCE_AMOUNT NUMBER := 0;
  L_TRN_REF_NO     TB_CHARGE_POST.TRN_REF_NO%TYPE;
BEGIN
  L_TRN_REF_NO := :NEW.TRN_REF_NO;
  IF FCUBSLIVE.EXPKS_AMS_CHARGE_UTILS.FN_POST_ACCOUNTING(P_ACCOUNT_NO    => :NEW.AC_NO,
                                                         P_BRANCH_CODE   => :NEW.AC_BRANCH,
                                                         P_TXN_AMOUNT    => :NEW.BALANCE_AMOUNT,
                                                         P_ACC_CCY       => :NEW.AC_CCY,
                                                         P_ACCOUNT_CLASS => :NEW.ACCOUNT_CLASS,
                                                         P_TRN_REF_NO    => L_TRN_REF_NO,
                                                         P_EXT_REF_NO    => :NEW.ID,
                                                         P_CHG_AMT       => :NEW.BALANCE_AMOUNT,
                                                         P_ERR_CODE      => :NEW.ERR_CODE,
                                                         P_ERR_PARAM     => :NEW.ERR_MSG) THEN
  
    --    :NEW.TRN_REF_NO       := REGEXP_SUBSTR(L_RESPONSE, '[^"]+', 1, 16);
    --L_BALANCE_AMOUNT      := TO_NUMBER(REGEXP_SUBSTR(L_RESPONSE, '[^"]+', 1, 28));
    --    :NEW.BALANCE_AMOUNT   := REGEXP_SUBSTR(L_RESPONSE, '[^"]+', 1, 28);  
    --  :NEW.BALANCE_AMOUNT   := L_BALANCE_AMOUNT;
    :NEW.COLLECTED_AMOUNT := :NEW.TOTAL_CHARGE - :NEW.BALANCE_AMOUNT;
    :NEW.POSTED_DATE      := SYSDATE;
    L_BALANCE_AMOUNT      := :NEW.BALANCE_AMOUNT;
    :NEW.POSTING_STATUS   := CASE L_BALANCE_AMOUNT
                               WHEN 0 THEN
                                'S'
                               ELSE
                                'P'
                             END;
  
    /*IF :NEW.ERR_CODE != '00' THEN
      :NEW.TRN_REF_NO := NULL;
    END IF;*/
  
    --insert into posting History table
    BEGIN
      INSERT INTO TB_CHARGE_POST_HIST
        (ID,
         MEDIA,
         ALERT_CATEGORY,
         CUST_NO,
         AC_NO,
         AC_BRANCH,
         CHARGE_CLASS,
         AC_CCY,
         CHARGE_TYPE,
         ALERT_COUNT,
         FREE_NOTIFICATIONS,
         SLAB_VAL1,
         SLAB_CHG1,
         SLAB_VAL2,
         SLAB_CHG2,
         SLAB_VAL3,
         SLAB_CHG3,
         SLAB_VAL4,
         SLAB_CHG4,
         SLAB_VAL5,
         SLAB_CHG5,
         CHARGE_DATE,
         POSTED_DATE,
         CHARGE_FREQUENCY,
         FEE_OR_COUNT,
         TOTAL_CHARGE,
         COLLECTED_AMOUNT,
         BALANCE_AMOUNT,
         WAIVED_AMOUNT,
         TRN_REF_NO,
         ERR_CODE,
         ERR_MSG,
         DATE_TIME,
         POSTING_STATUS)
      VALUES
        (:OLD.ID,
         :OLD.MEDIA,
         :NEW.ALERT_CATEGORY,
         :NEW.CUST_NO,
         :NEW.AC_NO,
         :NEW.AC_BRANCH,
         :NEW.CHARGE_CLASS,
         :NEW.AC_CCY,
         :NEW.CHARGE_TYPE,
         :NEW.ALERT_COUNT,
         :NEW.FREE_NOTIFICATIONS,
         :NEW.SLAB_VAL1,
         :NEW.SLAB_CHG1,
         :NEW.SLAB_VAL2,
         :NEW.SLAB_CHG2,
         :NEW.SLAB_VAL3,
         :NEW.SLAB_CHG3,
         :NEW.SLAB_VAL4,
         :NEW.SLAB_CHG4,
         :NEW.SLAB_VAL5,
         :NEW.SLAB_CHG5,
         :NEW.CHARGE_DATE,
         :NEW.POSTED_DATE,
         :NEW.CHARGE_FREQUENCY,
         :NEW.FEE_OR_COUNT,
         :NEW.TOTAL_CHARGE,
         :NEW.COLLECTED_AMOUNT,
         :NEW.BALANCE_AMOUNT,
         :NEW.WAIVED_AMOUNT,
         :NEW.TRN_REF_NO,
         :NEW.ERR_CODE,
         :NEW.ERR_MSG,
         :NEW.DATE_TIME,
         :NEW.POSTING_STATUS);
    EXCEPTION
      WHEN OTHERS THEN
        L_MSG := SQLERRM;
        INSERT INTO TB_EXCEPTION_LOG_CHARGE
          (ERROR_OBJECT, ERROR_MSG)
        VALUES
          ('TR_CHG_POSTING', 'WOT INS' || L_MSG);
    END;
  
  ELSE
    :NEW.POSTING_STATUS := 'P';
    --:NEW.TRN_REF_NO     := NULL;
  END IF;
EXCEPTION
  WHEN OTHERS THEN
    L_MSG := SQLERRM;
    INSERT INTO TB_EXCEPTION_LOG_CHARGE
      (ERROR_OBJECT, ERROR_MSG)
    VALUES
      ('TR_CHG_POSTING', 'WOT ' || L_MSG);
END TR_CHG_POSTING;
/

