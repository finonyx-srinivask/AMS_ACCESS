CREATE OR REPLACE TRIGGER TR_LUBRED_AMS_SYNC_E
  AFTER INSERT OR UPDATE ON LUBREDSMSALERT.ALERTSETUP
  FOR EACH ROW
  WHEN (NEW.MOBILENO IS NULL AND NEW.EMAIL IS NOT NULL)
DECLARE
  L_ERRMSG TB_EXCEPTION_LOG.ERROR_MSG%TYPE;
  L_CNT    NUMBER := 0;
  L_CNT2   NUMBER := 0;
  L_CNT3   NUMBER := 0;
  L_EMAIL  TB_CUSTOMER_DETAILS.EMAIL_ID%TYPE;
BEGIN

  L_EMAIL := LOWER(TRIM(:NEW.EMAIL));
  BEGIN
    BEGIN
      SELECT COUNT(1)
        INTO L_CNT
        FROM TB_CUSTOMER_DETAILS A
       WHERE A.ACCOUNT_NUMBER = :NEW.ACCOUNTNO
         AND NVL(A.EMAIL_ID, 'Zi') = L_EMAIL;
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
         AND A.E_MAIL IS NULL;
    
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
           EMAIL_ID,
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
           EMAIL_SHOW_BALANCE,
           EMAIL_CR,
           EMAIL_CR_LIMIT,
           EMAIL_DR,
           EMAIL_DR_LIMIT,
           EMAIL_ACC_MASK,
           SHOW_MONTHLY_BALANCE_EMAIL,
           SHOW_WEEKLY_BALANCE_EMAIL,
           PROFILE_SOURCE,
           M_STATUS,
           EMAIL_ENABLED)
          SELECT SQ_PROFILE_ID.Nextval,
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
                 L_EMAIL,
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
                 :NEW.EMAIL_ALERT_FLG
            FROM TB_CUSTOMER_DETAILS
           WHERE ACCOUNT_NUMBER = :NEW.ACCOUNTNO
             AND PROFILE_SOURCE = 'FLEXCUBE'
             AND AUTH_STAT = 'A'
             AND RECORD_STAT = 'O';
      ELSE
        UPDATE TB_CUSTOMER_DETAILS A
           SET CUSTOMER_CATEGORY          = :NEW.CUST_CATEGORY,
               ALERT_ENABLED              = :NEW.STATUS_FLG,
               EMAIL_SHOW_BALANCE         = :NEW.SHOWBAL,
               EMAIL_CR                   = :NEW.CR_FLG,
               EMAIL_CR_LIMIT             = :NEW.CR_LIMIT,
               EMAIL_DR                   = :NEW.DR_FLG,
               EMAIL_DR_LIMIT             = :NEW.DR_LIMIT,
               EMAIL_ACC_MASK             = :NEW.MASK_ACCTNO,
               SHOW_MONTHLY_BALANCE_EMAIL = :NEW.MNTH_BAL_FLG,
               SHOW_WEEKLY_BALANCE_EMAIL  = :NEW.WK_BAL_FLG,
               M_STATUS                   = 'L',
               A.CHECKER_DT_STAMP         = SYSDATE,
               EMAIL_ENABLED              = :NEW.EMAIL_ALERT_FLG,
               EMAIL_ID                   = TRIM(LOWER(:NEW.EMAIL))
         WHERE A.ACCOUNT_NUMBER = :NEW.ACCOUNTNO
           AND A.EMAIL_ID IS NULL
           AND A.PROFILE_SOURCE = 'FLEXCUBE';
      
      END IF;
    ELSE
      UPDATE TB_CUSTOMER_DETAILS A
         SET CUSTOMER_CATEGORY          = :NEW.CUST_CATEGORY,
             ALERT_ENABLED              = :NEW.STATUS_FLG,
             EMAIL_SHOW_BALANCE         = :NEW.SHOWBAL,
             EMAIL_CR                   = :NEW.CR_FLG,
             EMAIL_CR_LIMIT             = :NEW.CR_LIMIT,
             EMAIL_DR                   = :NEW.DR_FLG,
             EMAIL_DR_LIMIT             = :NEW.DR_LIMIT,
             EMAIL_ACC_MASK             = :NEW.MASK_ACCTNO,
             SHOW_MONTHLY_BALANCE_EMAIL = :NEW.MNTH_BAL_FLG,
             SHOW_WEEKLY_BALANCE_EMAIL  = :NEW.WK_BAL_FLG,
             M_STATUS                   = 'L',
             A.CHECKER_DT_STAMP         = SYSDATE,
             EMAIL_ENABLED              = :NEW.EMAIL_ALERT_FLG
       WHERE A.ACCOUNT_NUMBER = :NEW.ACCOUNTNO
         AND NVL(A.EMAIL_ID, 'Zi') = L_EMAIL;
    
    END IF;
  EXCEPTION
    WHEN OTHERS THEN
      L_ERRMSG := SQLERRM;
    
      INSERT INTO TB_EXCEPTION_LOG_SYNC
        (ACC, MOB, MOB_NEW, MSG)
      VALUES
        (:NEW.ACCOUNTNO,
         :NEW.EMAIL,
         L_EMAIL,
         'TR_LUBRED_AMS_SYNC_E EMAIL' || L_ERRMSG);
  END;
EXCEPTION
  WHEN OTHERS THEN
    L_ERRMSG := SQLERRM;
  
    INSERT INTO TB_EXCEPTION_LOG_SYNC
      (ACC, MOB, MOB_NEW, MSG)
    VALUES
      (:NEW.ACCOUNTNO,
       :NEW.Email,
       L_EMAIL,
       'TR_LUBRED_AMS_SYNC_E WOT' || L_ERRMSG);
END;
/

