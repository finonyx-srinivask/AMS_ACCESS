CREATE OR REPLACE TRIGGER TR_CUST_DETAIL_POPULATE
  AFTER INSERT OR UPDATE OF AUTH_STAT ON FCUBSLIVE.STTM_CUST_ACCOUNT
  FOR EACH ROW
  WHEN ((NVL(OLD.AUTH_STAT, 'U') = 'U' AND NEW.AUTH_STAT = 'A') AND
       (NVL(OLD.ONCE_AUTH, 'N') = 'N' AND NEW.ONCE_AUTH = 'Y'))
DECLARE
  L_CUSTOMER_TYPE FCUBSLIVE.STTM_CUSTOMER.CUSTOMER_TYPE%TYPE;
  L_DATE_OF_BIRTH FCUBSLIVE.STTM_CUST_PERSONAL.DATE_OF_BIRTH%TYPE;
  L_MOBILE_NO     FCUBSLIVE.STTM_CUST_PERSONAL.MOBILE_NUMBER%TYPE;
  L_EMAIL_ID      FCUBSLIVE.STTM_CUST_PERSONAL.E_MAIL%TYPE;
  L_PROCEED       CHAR(1) := 'Y';
  L_ERRMSG        TB_EXCEPTION_LOG.ERROR_MSG%TYPE;
  L_FIRST_NAME    FCUBSLIVE.STTM_CUST_PERSONAL.FIRST_NAME%TYPE;
  L_MIDDLE_NAME   FCUBSLIVE.STTM_CUST_PERSONAL.MIDDLE_NAME%TYPE;
  L_LAST_NAME     FCUBSLIVE.STTM_CUST_PERSONAL.LAST_NAME%TYPE;
  TYPE TY_TB_SMS_PARAM IS TABLE OF TB_PARAM.PARAM_VALUE%TYPE INDEX BY TB_PARAM.PARAM_NAME%TYPE;
  L_SMS_PARAM     TY_TB_SMS_PARAM;
  L_CNT           NUMBER;
  L_MOBILE_NO_OLD FCUBSLIVE.STTM_CUST_PERSONAL.MOBILE_NUMBER%TYPE;
  L_CIF_CREATION_DATE DATE;
BEGIN

  SELECT COUNT(1)
    INTO L_CNT
    FROM TB_RESTR_ACLASS X
   WHERE X.ACCOUNT_CLASS = :NEW.ACCOUNT_CLASS;

  IF L_CNT = 0 THEN
    BEGIN
      FOR X IN (SELECT PARAM_NAME, PARAM_VALUE
                  FROM TB_PARAM
                 WHERE PARAM_NAME IN ('ALERT_ENABLED',
                                      'CUSTOMER_CATEGORY',
                                      'DORMANCY',
                                      'DEPOSIT',
                                      'LOANS',
                                      'BIRTHDAY',
                                      'CHEQUE',
                                      'STANDING_INST',
                                      'DAILY_STATEMENT',
                                      'MONTHLY_STATEMENT',
                                      'SMS_CR',
                                      'SMS_CR_LIMIT',
                                      'SMS_DR',
                                      'SMS_DR_LIMIT',
                                      'SMS_OTHER',
                                      'SMS_ACC_MASK',
                                      'EMAIL_CR',
                                      'EMAIL_CR_LIMIT',
                                      'EMAIL_DR',
                                      'EMAIL_DR_LIMIT',
                                      'EMAIL_OTHER',
                                      'EMAIL_ACC_MASK',
                                      'PUSH_CR',
                                      'PUSH_CR_LIMIT',
                                      'PUSH_DR',
                                      'PUSH_DR_LIMIT',
                                      'PUSH_OTHER',
                                      'PUSH_ACC_MASK',
                                      'CHARGE_CLASS',
                                      'SMS_SHOW_BALANCE',
                                      'EMAIL_SHOW_BALANCE',
                                      'PUSH_SHOW_BALANCE',
                                      'SHOW_MONTHLY_BALANCE_SMS',
                                      'SHOW_WEEKLY_BALANCE_SMS',
                                      'SHOW_MONTHLY_BALANCE_EMAIL',
                                      'SHOW_WEEKLY_BALANCE_EMAIL',
                                      'LANG_CODE')
                   AND AUTH_STAT = 'A'
                   AND RECORD_STAT = 'O') LOOP
        L_SMS_PARAM(X.PARAM_NAME) := X.PARAM_VALUE;
      END LOOP;
    END;
  
    BEGIN
      SELECT CUST.CUSTOMER_TYPE,
             PERSONAL.DATE_OF_BIRTH,
             REPLACE(PERSONAL.MOBILE_NUMBER, '+', ''),
             TRIM(PERSONAL.E_MAIL),
             INITCAP(TRIM(PERSONAL.FIRST_NAME)),
             INITCAP(TRIM(PERSONAL.MIDDLE_NAME)),
             INITCAP(TRIM(PERSONAL.LAST_NAME)),
             CUST.CIF_CREATION_DATE
        INTO L_CUSTOMER_TYPE,
             L_DATE_OF_BIRTH,
             L_MOBILE_NO_OLD,
             L_EMAIL_ID,
             L_FIRST_NAME,
             L_MIDDLE_NAME,
             L_LAST_NAME,
             L_CIF_CREATION_DATE
        FROM FCUBSLIVE.STTM_CUSTOMER      CUST,
             FCUBSLIVE.STTM_CUST_PERSONAL PERSONAL
       WHERE PERSONAL.CUSTOMER_NO = :NEW.CUST_NO
         AND CUST.CUSTOMER_NO = PERSONAL.CUSTOMER_NO;
    
      L_MOBILE_NO := REPLACE(L_MOBILE_NO_OLD, '+', '');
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
    
    EXCEPTION
      WHEN OTHERS THEN
        L_ERRMSG := SQLERRM;
        BEGIN
          INSERT INTO TB_EXCEPTION_LOG
            (ERROR_COD, PROCESS, ERROR_MSG, ERROR_OBJECT, ERROR_DATE)
          VALUES
            ('25',
             'TR_CUST_DETAIL_POPULATE',
             L_ERRMSG,
             :NEW.CUST_AC_NO,
             SYSDATE);
        EXCEPTION
          WHEN OTHERS THEN
            NULL;
        END;
        L_PROCEED := 'N';
    END;
    BEGIN
      IF L_PROCEED = 'Y' THEN
        INSERT INTO TB_CUSTOMER_DETAILS
          (ID,
           CUSTOMER_NUMBER,
           FIRST_NAME,
           MIDDLE_NAME,
           LAST_NAME,
           CUSTOMER_FULL_NAME,
           CUSTOMER_TYPE,
           CUSTOMER_CATEGORY,
           DATE_OF_BIRTH,
           BRANCH_CODE,
           ACCOUNT_CLASS,
           ACCOUNT_CURRENCY,
           ACCOUNT_NUMBER,
           ACC_OPEN_DATE,
           ACC_TYPE,
           LANG_CODE,
           CHARGE_CLASS,
           MOBILE_NO,
           EMAIL_ID,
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
           DORMANCY,
           DEPOSIT,
           LOANS,
           BIRTHDAY,
           CHEQUE,
           STANDING_INST,
           DAILY_STATEMENT,
           MONTHLY_STATEMENT,
           SMS_SHOW_BALANCE,
           SMS_CR,
           SMS_CR_LIMIT,
           SMS_DR,
           SMS_DR_LIMIT,
           SMS_OTHER,
           SMS_ACC_MASK,
           SHOW_MONTHLY_BALANCE_SMS,
           SHOW_WEEKLY_BALANCE_SMS,
           EMAIL_SHOW_BALANCE,
           EMAIL_CR,
           EMAIL_CR_LIMIT,
           EMAIL_DR,
           EMAIL_DR_LIMIT,
           EMAIL_OTHER,
           EMAIL_ACC_MASK,
           SHOW_MONTHLY_BALANCE_EMAIL,
           SHOW_WEEKLY_BALANCE_EMAIL,
           /*PUSH_SHOW_BALANCE,
           PUSH_CR,
           PUSH_CR_LIMIT,
           PUSH_DR,
           PUSH_DR_LIMIT,
           PUSH_OTHER,
           PUSH_ACC_MASK,
           SHOW_MONTHLY_BALANCE_PUSH,
           SHOW_WEEKLY_BALANCE_PUSH,*/
           PROFILE_SOURCE,
           M_STATUS,
           CIF_CREATION_DATE)
        VALUES
          (SQ_PROFILE_ID.NEXTVAL,
           :NEW.CUST_NO,
           L_FIRST_NAME,
           L_MIDDLE_NAME,
           L_LAST_NAME,
           --TRIM(:NEW.AC_DESC),
           TRIM(REPLACE(:NEW.AC_DESC, CHR(10), ' ')),
           L_CUSTOMER_TYPE,
           L_SMS_PARAM('CUSTOMER_CATEGORY'),
           L_DATE_OF_BIRTH,
           :NEW.BRANCH_CODE,
           :NEW.ACCOUNT_CLASS,
           :NEW.CCY,
           :NEW.CUST_AC_NO,
           :NEW.AC_OPEN_DATE,
           :NEW.ACCOUNT_TYPE,
           L_SMS_PARAM('LANG_CODE'),
           L_SMS_PARAM('CHARGE_CLASS'),
           L_MOBILE_NO,
           LOWER(L_EMAIL_ID),
           'A',
           'Y',
           'O',
           1,
           1,
           'SYSTEM',
           SYSDATE,
           'SYSTEM',
           SYSDATE,
           L_SMS_PARAM('ALERT_ENABLED'),
           L_SMS_PARAM('DORMANCY'),
           L_SMS_PARAM('DEPOSIT'),
           L_SMS_PARAM('LOANS'),
           L_SMS_PARAM('BIRTHDAY'),
           L_SMS_PARAM('CHEQUE'),
           L_SMS_PARAM('STANDING_INST'),
           L_SMS_PARAM('DAILY_STATEMENT'),
           L_SMS_PARAM('MONTHLY_STATEMENT'),
           L_SMS_PARAM('SMS_SHOW_BALANCE'),
           L_SMS_PARAM('SMS_CR'),
           L_SMS_PARAM('SMS_CR_LIMIT'),
           L_SMS_PARAM('SMS_DR'),
           L_SMS_PARAM('SMS_DR_LIMIT'),
           L_SMS_PARAM('SMS_OTHER'),
           L_SMS_PARAM('SMS_ACC_MASK'),
           L_SMS_PARAM('SHOW_MONTHLY_BALANCE_SMS'),
           L_SMS_PARAM('SHOW_WEEKLY_BALANCE_SMS'),
           L_SMS_PARAM('EMAIL_SHOW_BALANCE'),
           L_SMS_PARAM('EMAIL_CR'),
           L_SMS_PARAM('EMAIL_CR_LIMIT'),
           L_SMS_PARAM('EMAIL_DR'),
           L_SMS_PARAM('EMAIL_DR_LIMIT'),
           L_SMS_PARAM('EMAIL_OTHER'),
           L_SMS_PARAM('EMAIL_ACC_MASK'),
           L_SMS_PARAM('SHOW_MONTHLY_BALANCE_EMAIL'),
           L_SMS_PARAM('SHOW_WEEKLY_BALANCE_EMAIL'),
           /*L_SMS_PARAM('PUSH_SHOW_BALANCE'),
           L_SMS_PARAM('PUSH_CR'),
           L_SMS_PARAM('PUSH_CR_LIMIT'),
           L_SMS_PARAM('PUSH_DR'),
           L_SMS_PARAM('PUSH_DR_LIMIT'),
           L_SMS_PARAM('PUSH_OTHER'),
           L_SMS_PARAM('PUSH_ACC_MASK'),
           L_SMS_PARAM('SHOW_MONTHLY_BALANCE_PUSH'),
           L_SMS_PARAM('SHOW_WEEKLY_BALANCE_PUSH'),*/
           'FLEXCUBE',
           'F',
           L_CIF_CREATION_DATE);
      
      END IF;
    EXCEPTION
      WHEN OTHERS THEN
        L_ERRMSG := SQLERRM;
        INSERT INTO TB_EXCEPTION_LOG_SYNC
          (ACC, MOB, MOB_NEW, MSG)
        VALUES
          (:NEW.CUST_AC_NO,
           L_MOBILE_NO_OLD,
           L_MOBILE_NO,
           'TR_CUST_DETAIL_POPULATE ' || L_ERRMSG);
    END;
  
  ELSE
  
    BEGIN
      FOR X IN (SELECT PARAM_NAME, PARAM_VALUE
                  FROM TB_PARAM
                 WHERE PARAM_NAME IN
                       ('CUSTOMER_CATEGORY', 'CHARGE_CLASS', 'LANG_CODE')
                   AND AUTH_STAT = 'A'
                   AND RECORD_STAT = 'O') LOOP
        L_SMS_PARAM(X.PARAM_NAME) := X.PARAM_VALUE;
      END LOOP;
    END;
  
    BEGIN
      BEGIN
        SELECT CUST.CUSTOMER_TYPE,
               PERSONAL.DATE_OF_BIRTH,
               REPLACE(PERSONAL.MOBILE_NUMBER, '+', ''),
               TRIM(PERSONAL.E_MAIL),
               INITCAP(TRIM(PERSONAL.FIRST_NAME)),
               INITCAP(TRIM(PERSONAL.MIDDLE_NAME)),
               INITCAP(TRIM(PERSONAL.LAST_NAME)),
               CUST.CIF_CREATION_DATE
          INTO L_CUSTOMER_TYPE,
               L_DATE_OF_BIRTH,
               L_MOBILE_NO_OLD,
               L_EMAIL_ID,
               L_FIRST_NAME,
               L_MIDDLE_NAME,
               L_LAST_NAME,
               L_CIF_CREATION_DATE
          FROM FCUBSLIVE.STTM_CUSTOMER      CUST,
               FCUBSLIVE.STTM_CUST_PERSONAL PERSONAL
         WHERE PERSONAL.CUSTOMER_NO = :NEW.CUST_NO
           AND CUST.CUSTOMER_NO = PERSONAL.CUSTOMER_NO;
      EXCEPTION
        WHEN OTHERS THEN
          L_ERRMSG := SQLERRM;
          INSERT INTO TB_EXCEPTION_LOG_SYNC
            (ACC, MOB, MOB_NEW, MSG)
          VALUES
            (:NEW.CUST_NO,
             L_MOBILE_NO_OLD,
             L_MOBILE_NO,
             'TR_CUST_DETAIL_POPULATE SEL ' || L_ERRMSG);
      END;
      L_MOBILE_NO := REPLACE(L_MOBILE_NO_OLD, '+', '');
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
    
    EXCEPTION
      WHEN OTHERS THEN
        L_ERRMSG := SQLERRM;
        BEGIN
          INSERT INTO TB_EXCEPTION_LOG
            (ERROR_COD, PROCESS, ERROR_MSG, ERROR_OBJECT, ERROR_DATE)
          VALUES
            ('25',
             'TR_CUST_DETAIL_POPULATE ELSE',
             L_ERRMSG,
             :NEW.CUST_AC_NO,
             SYSDATE);
        EXCEPTION
          WHEN OTHERS THEN
            NULL;
        END;
        L_PROCEED := 'N';
    END;
  
    BEGIN
      IF L_PROCEED = 'Y' THEN
        INSERT INTO TB_CUSTOMER_DETAILS
          (ID,
           CUSTOMER_NUMBER,
           FIRST_NAME,
           MIDDLE_NAME,
           LAST_NAME,
           CUSTOMER_FULL_NAME,
           CUSTOMER_TYPE,
           CUSTOMER_CATEGORY,
           DATE_OF_BIRTH,
           BRANCH_CODE,
           ACCOUNT_CLASS,
           ACCOUNT_CURRENCY,
           ACCOUNT_NUMBER,
           ACC_OPEN_DATE,
           ACC_TYPE,
           LANG_CODE,
           CHARGE_CLASS,
           MOBILE_NO,
           EMAIL_ID,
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
           DORMANCY,
           DEPOSIT,
           LOANS,
           BIRTHDAY,
           CHEQUE,
           STANDING_INST,
           DAILY_STATEMENT,
           MONTHLY_STATEMENT,
           SMS_SHOW_BALANCE,
           SMS_CR,
           SMS_CR_LIMIT,
           SMS_DR,
           SMS_DR_LIMIT,
           SMS_OTHER,
           SMS_ACC_MASK,
           SHOW_MONTHLY_BALANCE_SMS,
           SHOW_WEEKLY_BALANCE_SMS,
           EMAIL_SHOW_BALANCE,
           EMAIL_CR,
           EMAIL_CR_LIMIT,
           EMAIL_DR,
           EMAIL_DR_LIMIT,
           EMAIL_OTHER,
           EMAIL_ACC_MASK,
           SHOW_MONTHLY_BALANCE_EMAIL,
           SHOW_WEEKLY_BALANCE_EMAIL,
           /*PUSH_SHOW_BALANCE,
           PUSH_CR,
           PUSH_CR_LIMIT,
           PUSH_DR,
           PUSH_DR_LIMIT,
           PUSH_OTHER,
           PUSH_ACC_MASK,
           SHOW_MONTHLY_BALANCE_PUSH,
           SHOW_WEEKLY_BALANCE_PUSH,*/
           PROFILE_SOURCE,
           M_STATUS,
           CIF_CREATION_DATE)
        VALUES
          (SQ_PROFILE_ID.NEXTVAL,
           :NEW.CUST_NO,
           L_FIRST_NAME,
           L_MIDDLE_NAME,
           L_LAST_NAME,
           --TRIM(:NEW.AC_DESC),
           TRIM(REPLACE(:NEW.AC_DESC, CHR(10), ' ')),           
           L_CUSTOMER_TYPE,
           L_SMS_PARAM('CUSTOMER_CATEGORY'),
           L_DATE_OF_BIRTH,
           :NEW.BRANCH_CODE,
           :NEW.ACCOUNT_CLASS,
           :NEW.CCY,
           :NEW.CUST_AC_NO,
           :NEW.AC_OPEN_DATE,
           :NEW.ACCOUNT_TYPE,
           L_SMS_PARAM('LANG_CODE'),
           L_SMS_PARAM('CHARGE_CLASS'),
           L_MOBILE_NO,
           LOWER(L_EMAIL_ID),
           'A',
           'Y',
           'O',
           1,
           1,
           'SYSTEM',
           SYSDATE,
           'SYSTEM',
           SYSDATE,
           'N',
           'N',
           'N',
           'N',
           'N',
           'N',
           'N',
           'N',
           'N',
           'N',
           'N',
           5,
           'N',
           5,
           'N',
           'Y',
           'N',
           'N',
           'N',
           'N',
           5,
           'N',
           5,
           'N',
           'Y',
           'N',
           'N',
           /*'N',
           'N',
           5,
           'N',
           5,
           'N',
           'Y',
           'N',
           'N',*/
           'FLEXCUBE',
           'F',
           L_CIF_CREATION_DATE);
      
      END IF;
    EXCEPTION
      WHEN OTHERS THEN
        L_ERRMSG := DBMS_UTILITY.FORMAT_ERROR_BACKTRACE || '~' || SQLERRM;
        INSERT INTO TB_EXCEPTION_LOG_SYNC
          (ACC, MOB, MOB_NEW, MSG)
        VALUES
          (:NEW.CUST_AC_NO,
           L_MOBILE_NO_OLD,
           L_MOBILE_NO,
           'TR_CUST_DETAIL_POPULATE RESTR' || L_ERRMSG);
    END;
  
  END IF;

EXCEPTION
  WHEN OTHERS THEN
    L_ERRMSG := SQLERRM;
    INSERT INTO TB_EXCEPTION_LOG_SYNC
      (ACC, MOB, MOB_NEW, MSG)
    VALUES
      (:NEW.CUST_AC_NO,
       L_MOBILE_NO_OLD,
       L_MOBILE_NO,
       'TR_CUST_DETAIL_POPULATE 2 RESTR' || L_ERRMSG);
END;
/

