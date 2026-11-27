CREATE OR REPLACE TRIGGER TR_LUBRED_AMS_SYNC_M
  AFTER INSERT OR UPDATE ON LUBREDSMSALERT.ALERTSETUP
  FOR EACH ROW
  WHEN (NEW.MOBILENO IS NOT NULL AND NEW.EMAIL IS NULL)
DECLARE
  L_ERRMSG    TB_EXCEPTION_LOG.ERROR_MSG%TYPE;
  L_CNT       NUMBER := 0;
  L_CNT2      NUMBER := 0;
  L_CNT3      NUMBER := 0;
  L_MOBILE_NO TB_CUSTOMER_DETAILS.MOBILE_NO%TYPE;
BEGIN
  BEGIN
    L_MOBILE_NO := REPLACE(:NEW.MOBILENO, '+', '');
  
    L_MOBILE_NO := CASE
                     WHEN (SUBSTR(L_MOBILE_NO, 1, 3) IN
                          ('080', '070', '081', '090')) THEN
                      '234' || SUBSTR(L_MOBILE_NO, 2)
                     WHEN (SUBSTR(L_MOBILE_NO, 1, 2) IN
                          ('80', '70', '81', '90')) THEN
                      '234' || SUBSTR(L_MOBILE_NO, 1)
                     ELSE
                      L_MOBILE_NO
                   END;
    BEGIN
      SELECT COUNT(1)
        INTO L_CNT
        FROM TB_CUSTOMER_DETAILS A
       WHERE A.ACCOUNT_NUMBER = :NEW.ACCOUNTNO
         AND NVL(A.MOBILE_NO, 'Zi') = L_MOBILE_NO;
    END;
  
    IF L_CNT = 0 THEN
    
      SELECT COUNT(1)
        INTO L_CNT2
        FROM TB_CUSTOMER_DETAILS A
       WHERE A.ACCOUNT_NUMBER = :NEW.ACCOUNTNO;
    
      SELECT COUNT(1)
        INTO L_CNT3
        FROM STTM_CUST_PERSONAL@FCUBS A
       WHERE A.CUSTOMER_NO = :NEW.CUSTOMER_ID
         AND A.MOBILE_NUMBER IS NULL;
    
      IF L_CNT2 > 0 AND L_CNT3 = 0 THEN
      
        INSERT INTO TB_CUSTOMER_DETAILS
          (ID,
           CUSTOMER_NUMBER,
           CUSTOMER_FULL_NAME,
           CUSTOMER_TYPE,
           CUSTOMER_CATEGORY, --
           DATE_OF_BIRTH,
           BRANCH_CODE,
           ACCOUNT_CLASS,
           ACCOUNT_CURRENCY,
           ACCOUNT_NUMBER,
           MASKED_ACC_NO,
           ACC_OPEN_DATE,
           ACC_TYPE,
           LANG_CODE,
           CHARGE_CLASS, --
           MOBILE_NO,
           STAFF,
           AUTH_STAT,
           ONCE_AUTH,
           RECORD_STAT,
           VERSION_NO,
           MOD_NO,
           MAKER_ID,
           MAKER_DT_STAMP,
           CHECKER_ID,
           CHECKER_DT_STAMP,
           ALERT_ENABLED,
           SMS_SHOW_BALANCE,
           SMS_CR,
           SMS_CR_LIMIT,
           SMS_DR,
           SMS_DR_LIMIT,
           SMS_ACC_MASK,
           SHOW_MONTHLY_BALANCE_SMS,
           SHOW_WEEKLY_BALANCE_SMS,
           PROFILE_SOURCE,
           M_STATUS,
           SMS_ENABLED)
          SELECT SQ_PROFILE_ID.NEXTVAL,
                 CUSTOMER_NUMBER,
                 CUSTOMER_FULL_NAME,
                 CUSTOMER_TYPE,
                 :NEW.CUST_CATEGORY,
                 DATE_OF_BIRTH,
                 BRANCH_CODE,
                 ACCOUNT_CLASS,
                 ACCOUNT_CURRENCY,
                 ACCOUNT_NUMBER,
                 MASKED_ACC_NO,
                 ACC_OPEN_DATE,
                 ACC_TYPE,
                 'ENG',
                 'DEFAULT',
                 L_MOBILE_NO,
                 :NEW.IS_STAFF,
                 'A',
                 'Y',
                 'O',
                 1,
                 1,
                 'SYSTEM',
                 SYSDATE,
                 'SYSTEM',
                 SYSDATE,
                 :NEW.STATUS_FLG,
                 :NEW.SHOWBAL,
                 :NEW.CR_FLG,
                 :NEW.CR_LIMIT,
                 :NEW.DR_FLG,
                 :NEW.DR_LIMIT,
                 :NEW.MASK_ACCTNO,
                 :NEW.MNTH_BAL_FLG,
                 :NEW.WK_BAL_FLG,
                 'AMS',
                 'L',
                 :NEW.SMS_ALERT_FLG
            FROM TB_CUSTOMER_DETAILS
           WHERE ACCOUNT_NUMBER = :NEW.ACCOUNTNO
             AND PROFILE_SOURCE = 'FLEXCUBE'
             AND AUTH_STAT = 'A'
             AND RECORD_STAT = 'O';
      ELSE
        UPDATE TB_CUSTOMER_DETAILS A
           SET CUSTOMER_CATEGORY        = :NEW.CUST_CATEGORY,
               ALERT_ENABLED            = :NEW.STATUS_FLG,
               SMS_SHOW_BALANCE         = :NEW.SHOWBAL,
               SMS_CR                   = :NEW.CR_FLG,
               SMS_CR_LIMIT             = :NEW.CR_LIMIT,
               SMS_DR                   = :NEW.DR_FLG,
               SMS_DR_LIMIT             = :NEW.DR_LIMIT,
               SMS_ACC_MASK             = :NEW.MASK_ACCTNO,
               SHOW_MONTHLY_BALANCE_SMS = :NEW.MNTH_BAL_FLG,
               SHOW_WEEKLY_BALANCE_SMS  = :NEW.WK_BAL_FLG,
               M_STATUS                 = 'L',
               A.CHECKER_DT_STAMP       = SYSDATE,
               SMS_ENABLED              = :NEW.SMS_ALERT_FLG,
               MOBILE_NO                = L_MOBILE_NO
         WHERE A.ACCOUNT_NUMBER = :NEW.ACCOUNTNO
           AND A.MOBILE_NO IS NULL
           AND A.PROFILE_SOURCE = 'FLEXCUBE';
      
      END IF;
    ELSE
      UPDATE TB_CUSTOMER_DETAILS A
         SET CUSTOMER_CATEGORY        = :NEW.CUST_CATEGORY,
             ALERT_ENABLED            = :NEW.STATUS_FLG,
             SMS_SHOW_BALANCE         = :NEW.SHOWBAL,
             SMS_CR                   = :NEW.CR_FLG,
             SMS_CR_LIMIT             = :NEW.CR_LIMIT,
             SMS_DR                   = :NEW.DR_FLG,
             SMS_DR_LIMIT             = :NEW.DR_LIMIT,
             SMS_ACC_MASK             = :NEW.MASK_ACCTNO,
             SHOW_MONTHLY_BALANCE_SMS = :NEW.MNTH_BAL_FLG,
             SHOW_WEEKLY_BALANCE_SMS  = :NEW.WK_BAL_FLG,
             M_STATUS                 = 'L',
             A.CHECKER_DT_STAMP       = SYSDATE,
             SMS_ENABLED              = :NEW.SMS_ALERT_FLG
       WHERE A.ACCOUNT_NUMBER = :NEW.ACCOUNTNO
         AND NVL(A.MOBILE_NO, 'Zi') = L_MOBILE_NO;
    
    END IF;
  EXCEPTION
    WHEN OTHERS THEN
      L_ERRMSG := SQLERRM;
    
      INSERT INTO TB_EXCEPTION_LOG_SYNC
        (ACC, MOB, MOB_NEW, MSG)
      VALUES
        (:NEW.ACCOUNTNO,
         :NEW.MOBILENO,
         L_MOBILE_NO,
         'TR_LUBRED_AMS_SYNC_M MOBILE' || L_ERRMSG);
  END;

EXCEPTION
  WHEN OTHERS THEN
    L_ERRMSG := SQLERRM;
  
    INSERT INTO TB_EXCEPTION_LOG_SYNC
      (ACC, MOB, MOB_NEW, MSG)
    VALUES
      (:NEW.ACCOUNTNO,
       :NEW.MOBILENO,
       L_MOBILE_NO,
       'TR_LUBRED_AMS_SYNC_M WOT' || L_ERRMSG);
END;
/

