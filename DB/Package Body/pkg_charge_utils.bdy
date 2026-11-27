CREATE OR REPLACE PACKAGE BODY PKG_CHARGE_UTILS IS
  PROCEDURE PR_POPULATE_SMS_CHG_STMT(P_CHG_DATE DATE) IS
    L_MSG      VARCHAR2(2000);
    L_MONTHS   NUMBER := 0;
    L_CHG_DATE DATE;
  BEGIN
  
    IF TO_CHAR(TRUNC(P_CHG_DATE) - 1, 'DD') < 24 THEN
      L_MONTHS := 0;
    ELSE
      L_MONTHS := 1;
    END IF;
    SELECT TRUNC(ADD_MONTHS(TRUNC(P_CHG_DATE) - 1, L_MONTHS), 'MM') + 22
      INTO L_CHG_DATE
      FROM DUAL;
  
    INSERT INTO TB_CHARGE_STATEMENT
      (MEDIA, ALERT_CATEGORY, AC_NO, ALERT_COUNT, STMT_DATE, CHG_DATE)
      SELECT 'SMS',
             'TXN',
             TOT.AC_NO,
             TOT.CNT,
             TRUNC(P_CHG_DATE) - 1,
             L_CHG_DATE
        FROM (SELECT AC_NO, COUNT(1) CNT
                FROM TB_TXN_SMS_ALERT_LOG_HIST
               WHERE IN_DATE = TRUNC(P_CHG_DATE) - 1
                 AND SMS_STATUS = 'P'
               GROUP BY AC_NO) TOT;
    COMMIT;
  EXCEPTION
    WHEN OTHERS THEN
      L_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG_CHARGE
        (ERROR_OBJECT, ERROR_MSG)
      VALUES
        ('PR_POPULATE_SMS_CHG_STMT', L_MSG);
      COMMIT;
  END PR_POPULATE_SMS_CHG_STMT;

  PROCEDURE PR_POPULATE_CHG_STMT IS
  BEGIN
    PKG_CHARGE_UTILS.PR_POPULATE_SMS_CHG_STMT(SYSDATE);
    IF TO_CHAR(SYSDATE, 'DD') = '24' THEN
      PKG_CHARGE_UTILS.PR_POST_SMS_CHG_POPULATE(TRUNC(SYSDATE) - 1);
      PKG_CHARGE_UTILS.PR_POST_SMS_CHG_CALCULATE(TRUNC(SYSDATE) - 1);
    END IF;
  END PR_POPULATE_CHG_STMT;

  PROCEDURE PR_POST_SMS_CHG_POPULATE(P_CHG_DATE IN DATE) IS
    L_MSG VARCHAR2(2000);
  BEGIN
    INSERT INTO TB_CHARGE_POST
      (ID, MEDIA, ALERT_CATEGORY, AC_NO, ALERT_COUNT, CHARGE_DATE, JOB_ID)
      SELECT SQ_CHG_POST.NEXTVAL, T.*, SQ_CHG_POST_JOB_ID.NEXTVAL
        FROM (SELECT MEDIA,
                     ALERT_CATEGORY,
                     AC_NO,
                     SUM(ALERT_COUNT) ALERT_CNT,
                     CHG_DATE
                FROM TB_CHARGE_STATEMENT
               WHERE CHG_DATE = P_CHG_DATE
               GROUP BY MEDIA, ALERT_CATEGORY, AC_NO, CHG_DATE) T;
    COMMIT;
  EXCEPTION
    WHEN OTHERS THEN
      L_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG_CHARGE
        (ERROR_OBJECT, ERROR_MSG)
      VALUES
        ('PR_POST_SMS_CHG_POPULATE', L_MSG);
      COMMIT;
  END PR_POST_SMS_CHG_POPULATE;

  PROCEDURE PR_POST_SMS_CHG_CALCULATE(P_CHG_DATE IN DATE) IS
    L_MSG        VARCHAR2(2000);
    L_TRN_REF_NO VARCHAR2(20);
    L_NARRATIVE  VARCHAR2(4000);
    L_FROM_DATE  VARCHAR2(10);
  BEGIN
  
    SELECT FCUBSLIVE.EXPKS_AMS_CHARGE_UTILS.FN_GET_TRN_REF_NO
      INTO L_TRN_REF_NO
      FROM DUAL;
  
    IF L_TRN_REF_NO != '0' THEN
      FOR X IN (SELECT *
                  FROM TB_CHARGE_MAINT
                 WHERE RECORD_STAT = 'O'
                   AND AUTH_STAT = 'A') LOOP
        BEGIN
        
          UPDATE TB_CHARGE_POST T
             SET CHARGE_TYPE        = X.CHARGE_TYPE,
                 FREE_NOTIFICATIONS = X.FREE_NOTIFICATIONS,
                 SLAB_VAL1          = X.SLAB_VAL1,
                 SLAB_CHG1          = X.SLAB_CHG1,
                 SLAB_VAL2          = X.SLAB_VAL2,
                 SLAB_CHG2          = X.SLAB_CHG2,
                 SLAB_VAL3          = X.SLAB_VAL3,
                 SLAB_CHG3          = X.SLAB_CHG3,
                 SLAB_VAL4          = X.SLAB_VAL4,
                 SLAB_CHG4          = X.SLAB_CHG4,
                 SLAB_VAL5          = X.SLAB_VAL5,
                 SLAB_CHG5          = X.SLAB_CHG5,
                 CHARGE_FREQUENCY   = X.CHARGE_FREQUENCY,
                 FEE_OR_COUNT       = X.FEE_OR_PER_TXN,
                 TRN_REF_NO         = L_TRN_REF_NO
           WHERE T.CHARGE_DATE = P_CHG_DATE
             AND T.CHARGE_CLASS = X.CHARGE_CLASS
             AND T.MEDIA = CASE X.MSG_SOURCE
                   WHEN 'ALL' THEN
                    'SMS'
                   ELSE
                    X.MSG_SOURCE
                 END;
        EXCEPTION
          WHEN OTHERS THEN
            L_MSG := SQLERRM;
            INSERT INTO TB_EXCEPTION_LOG_CHARGE
              (ERROR_OBJECT, ERROR_MSG)
            VALUES
              ('PR_POST_SMS_CHG_CALCULATE', 'WOT UPD' || L_MSG);
            COMMIT;
        END;
      END LOOP;
    
      BEGIN
        L_FROM_DATE := TO_CHAR(P_CHG_DATE + 1, 'DD') || '/' ||
                       TO_CHAR(ADD_MONTHS(P_CHG_DATE, -1), 'MM');
      
        L_NARRATIVE := 'SMS Alert Fee-' || L_FROM_DATE || '-' ||
                       TO_CHAR(P_CHG_DATE, 'DD/MM/YYYY');
      
        FCUBSLIVE.EXPKS_AMS_CHARGE_UTILS.PR_POPULATE_NARRATIVE(L_TRN_REF_NO,
                                                               L_NARRATIVE);
      EXCEPTION
        WHEN OTHERS THEN
          L_MSG := SQLERRM;
          INSERT INTO TB_EXCEPTION_LOG_CHARGE
            (ERROR_OBJECT, ERROR_MSG)
          VALUES
            ('PR_POST_SMS_CHG_CALCULATE', 'NARRATIVE ' || L_MSG);
          COMMIT;
      END;
    
    END IF;
    COMMIT;
  
  EXCEPTION
    WHEN OTHERS THEN
      L_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG_CHARGE
        (ERROR_OBJECT, ERROR_MSG)
      VALUES
        ('PR_POST_SMS_CHG_CALCULATE', 'WOT ' || L_MSG);
      COMMIT;
  END PR_POST_SMS_CHG_CALCULATE;

  PROCEDURE PR_CHARGE(P_JOB_ID IN NUMBER) IS
    L_ERR_MSG     VARCHAR2(4000);
    L_JOB_LOG_SEQ NUMBER;
  BEGIN
  
    L_JOB_LOG_SEQ := SQ_CHG_ID.NEXTVAL;
    INSERT INTO TB_JOB_RUN_LOG_CHG
      (JOB_NO, JOB_ID, START_DATE)
    VALUES
      (L_JOB_LOG_SEQ, P_JOB_ID, SYSDATE);
    COMMIT;
  
    FOR I IN 1 .. 40 LOOP
      UPDATE TB_CHARGE_POST
         SET POSTING_STATUS = 'U', JOB_NO = L_JOB_LOG_SEQ
       WHERE POSTING_STATUS = 'N'
         AND JOB_ID = P_JOB_ID
         AND ROWNUM <= 500;
      COMMIT;
    END LOOP;
  
    UPDATE TB_JOB_RUN_LOG_CHG
       SET END_DATE = SYSDATE
     WHERE JOB_NO = L_JOB_LOG_SEQ;
    COMMIT;
  
  EXCEPTION
    WHEN OTHERS THEN
      L_ERR_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG_CHARGE
        (ERROR_OBJECT, ERROR_MSG)
      VALUES
        ('PR_CHARGE', 'WOT ' || L_ERR_MSG);
      COMMIT;
  END;

  PROCEDURE PR_CHARGE_TRACK(P_JOB_ID IN NUMBER) IS
    L_ERR_MSG     VARCHAR2(4000);
    L_JOB_LOG_SEQ NUMBER;
  BEGIN
  
    FOR Y IN 1 .. 5 LOOP
      --P_JOB_ID      := Y;
      L_JOB_LOG_SEQ := SQ_CHG_ID.NEXTVAL;
      INSERT INTO TB_JOB_RUN_LOG_CHG
        (JOB_NO, JOB_ID, START_DATE)
      VALUES
        (L_JOB_LOG_SEQ, Y, SYSDATE);
      COMMIT;
      --fcubslive.GLOBAL.PR_INIT('099', 'SMSALERTUSER');
      FOR X IN (SELECT DISTINCT CHARGE_DATE
                  FROM TB_CHARGE_POST
                 ORDER BY CHARGE_DATE DESC) LOOP
        UPDATE TB_CHARGE_POST
           SET POSTING_STATUS = 'T'
         WHERE POSTING_STATUS = 'P'
           AND JOB_ID = P_JOB_ID
           AND CHARGE_DATE = X.CHARGE_DATE
           AND PKG_EXTRACT_ETL_RPT.FN_GET_AVLBAL(AC_NO, AC_BRANCH) > 0;
        COMMIT;
      
        FOR I IN 1 .. 40 LOOP
          UPDATE TB_CHARGE_POST
             SET POSTING_STATUS = 'U', JOB_NO = L_JOB_LOG_SEQ
           WHERE POSTING_STATUS = 'T'
             AND JOB_ID = P_JOB_ID
             AND ROWNUM <= 500;
          COMMIT;
        END LOOP;
      END LOOP;
      UPDATE TB_JOB_RUN_LOG_CHG
         SET END_DATE = SYSDATE
       WHERE JOB_NO = L_JOB_LOG_SEQ;
      COMMIT;
    END LOOP;
  EXCEPTION
    WHEN OTHERS THEN
      L_ERR_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG_CHARGE
        (ERROR_OBJECT, ERROR_MSG)
      VALUES
        ('PR_CHARGE_TRACK', 'WOT ' || L_ERR_MSG);
      COMMIT;
  END;

  PROCEDURE PR_CHARGE_SUBMIT IS
    L_CNT    NUMBER;
    L_JOB_ID NUMBER;
    L_JOB    VARCHAR2(4000);
  BEGIN
    FOR I IN 1 .. 40 LOOP
    
      BEGIN
        SELECT COUNT(1)
          INTO L_CNT
          FROM USER_JOBS
         WHERE TRIM(WHAT) = TRIM('BEGIN PKG_CHARGE_UTILS.PR_CHARGE(''' || I ||
                                 '''); END;');
        IF L_CNT = 0 THEN
        
          L_JOB := 'BEGIN PKG_CHARGE_UTILS.PR_CHARGE(''' || I ||
                   '''); END;';
          DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
          COMMIT;
        END IF;
      END;
    
    END LOOP;
  END;

  PROCEDURE PR_CHARGE_TRACK_SUBMIT IS
    L_CNT    NUMBER;
    L_JOB_ID NUMBER;
    L_JOB    VARCHAR2(4000);
  BEGIN
  
    FOR I IN 1 .. 40 LOOP
    
      BEGIN
        SELECT COUNT(1)
          INTO L_CNT
          FROM USER_JOBS
         WHERE TRIM(WHAT) = TRIM('BEGIN PKG_CHARGE_UTILS.PR_CHARGE_TRACK(''' || I ||
                                 '''); END;');
        IF L_CNT = 0 THEN
        
          L_JOB := 'BEGIN PKG_CHARGE_UTILS.PR_CHARGE_TRACK(''' || I ||
                   '''); END;';
          DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
          COMMIT;
        END IF;
      END;
    
    END LOOP;
  END;

  PROCEDURE PR_FUND_TRACK IS
    TYPE TYP_CHG_POST IS TABLE OF TB_TXN_ETL%ROWTYPE;
    T               TYP_CHG_POST;
    L_AVL_BAL       NUMBER;
    L_BLK_AMT       NUMBER;
    L_ERR_CODE      VARCHAR2(100);
    L_ERR_PARAM     VARCHAR2(1000);
    L_BLOCK_NO      VARCHAR2(100);
    L_PREV_DATE     DATE;
    L_SYSDATE       DATE;
    L_FUND_TRACK_ID NUMBER;
    CURSOR C1 IS
      SELECT *
        FROM TB_TXN_ETL B
       WHERE IN_DATE = TRUNC(SYSDATE)
         AND DR_CR = 'C'
         AND IN_TIME BETWEEN L_PREV_DATE AND SYSDATE
         AND EXISTS (SELECT AC_NO
                FROM TB_CHARGE_POST
               WHERE AC_NO = B.AC_NO
                 AND POSTING_STATUS = 'P'
                 AND AC_CCY = 'NGN');
  BEGIN
    L_FUND_TRACK_ID := SQ_FUND_TRACK.NEXTVAL;
    INSERT INTO TB_FUND_TRACK_LOG
      (JOB_NO, START_DATE)
    VALUES
      (L_FUND_TRACK_ID, SYSDATE);
    SELECT LAST_PROCESSED_TIME INTO L_PREV_DATE FROM TB_CHG_PROCESSED_DATE;
    L_SYSDATE := SYSDATE;
    OPEN C1;
    LOOP
      FETCH C1 BULK COLLECT
        INTO T LIMIT 10000;
      EXIT WHEN T.COUNT = 0;
      IF T.COUNT > 0 THEN
        FOR I IN T.FIRST .. T.LAST LOOP
          GLOBALS.PR_INIT(T(I).AC_BRANCH, 'SYSTEM');
          L_AVL_BAL := PKG_CHARGE_UTILS.FN_GET_AVLBAL(T(I).AC_NO,
                                                      T(I).AC_BRANCH); --pick from prod db
          IF L_AVL_BAL > 0 THEN
            FOR Y IN (SELECT *
                        FROM TB_CHARGE_POST
                       WHERE AC_NO = T(I).AC_NO
                         AND POSTING_STATUS = 'P'
                         AND AC_CCY = 'NGN'
                       ORDER BY CHARGE_DATE) LOOP
              L_BLK_AMT := LEAST(Y.BALANCE_AMOUNT, L_AVL_BAL);
              IF Y.AMOUNT_BLOCK_NO IS NULL THEN
              
                -----------------------------------------------------------------------------------------------
              
                IF NOT
                    CASAPKS.FN_CREATE_AMOUNT_BLOCK(P_BRANCH_DATE    => GLOBAL.APPLICATION_DATE,
                                                   P_ACC_BRANCH     => Y.AC_BRANCH,
                                                   P_ACCOUNT        => Y.AC_NO,
                                                   P_AMOUNT         => L_BLK_AMT,
                                                   P_EFFECTIVE_DATE => GLOBAL.APPLICATION_DATE,
                                                   P_EXPIRY_DATE    => NULL,
                                                   P_REMARKS        => 'AMS Charge for ' || Y
                                                                      .CHARGE_DATE,
                                                   P_ERROR_CODES    => L_ERR_CODE,
                                                   P_ERROR_PARAMS   => L_ERR_PARAM,
                                                   P_BLOCK_NO       => L_BLOCK_NO) THEN
                
                  DBMS_OUTPUT.PUT_LINE(L_ERR_CODE || '~~' || L_ERR_PARAM); --log it into exception
                  INSERT INTO TB_EXCEPTION_LOG_AMTBLK_REL
                    (ERROR_OBJECT,
                     ERROR_MSG,
                     AC_NO,
                     CHARGE_DATE,
                     AMOUNT_BLOCK_NO)
                  VALUES
                    ('PR_FUND_TRACK',
                     L_ERR_CODE || '~' || L_ERR_PARAM,
                     Y.AC_NO,
                     Y.CHARGE_DATE,
                     L_BLOCK_NO);
                ELSE
                
                  UPDATE TB_CHARGE_POST
                     SET AMOUNT_BLOCK_NO = L_BLOCK_NO,
                         BLOCKED_AMT     = L_BLK_AMT,
                         POSTING_STATUS  = CASE Y.BALANCE_AMOUNT - L_BLK_AMT
                                             WHEN 0 THEN
                                              'H'
                                             ELSE
                                              'P'
                                           END,
                         BALANCE_AMOUNT  = Y.BALANCE_AMOUNT - L_BLK_AMT
                   WHERE AC_NO = Y.AC_NO
                     AND CHARGE_DATE = Y.CHARGE_DATE;
                
                END IF;
              
              ELSE
                --Change amount block              
                IF NOT
                    CASAPKS.FN_CHANGE_BLOCK_AMOUNT(P_BRANCH_DATE  => GLOBAL.APPLICATION_DATE,
                                                   P_ACC_BRANCH   => Y.AC_BRANCH,
                                                   P_BLOCK_NO     => Y.AMOUNT_BLOCK_NO,
                                                   P_ACCOUNT      => Y.AC_NO,
                                                   P_AMOUNT       => L_BLK_AMT,
                                                   P_ERROR_CODES  => L_ERR_CODE,
                                                   P_ERROR_PARAMS => L_ERR_PARAM) THEN
                  DBMS_OUTPUT.PUT_LINE(L_ERR_CODE || '~~' || L_ERR_PARAM); --log it into exception
                  INSERT INTO TB_EXCEPTION_LOG_AMTBLK_REL
                    (ERROR_OBJECT,
                     ERROR_MSG,
                     AC_NO,
                     CHARGE_DATE,
                     AMOUNT_BLOCK_NO)
                  VALUES
                    ('PR_FUND_TRACK',
                     L_ERR_CODE || '~' || L_ERR_PARAM,
                     Y.AC_NO,
                     Y.CHARGE_DATE,
                     Y.AMOUNT_BLOCK_NO);
                ELSE
                  UPDATE TB_CHARGE_POST
                     SET BLOCKED_AMT    = BLOCKED_AMT + L_BLK_AMT,
                         POSTING_STATUS = CASE Y.TOTAL_CHARGE -
                                           (COLLECTED_AMOUNT +
                                           BLOCKED_AMT + L_BLK_AMT)
                                            WHEN 0 THEN
                                             'H'
                                            ELSE
                                             'P'
                                          END,
                         BALANCE_AMOUNT = Y.TOTAL_CHARGE -
                                          (COLLECTED_AMOUNT + BLOCKED_AMT +
                                          L_BLK_AMT)
                   WHERE AC_NO = Y.AC_NO
                     AND CHARGE_DATE = Y.CHARGE_DATE;
                
                END IF;
              
              END IF;
              -----------------------------------------------------------------------------------------------
              L_AVL_BAL := L_AVL_BAL - L_BLK_AMT;
            END LOOP;
          END IF;
        END LOOP;
      END IF;
    END LOOP;
    CLOSE C1;
    UPDATE TB_CHG_PROCESSED_DATE SET LAST_PROCESSED_TIME = L_SYSDATE;
    UPDATE TB_FUND_TRACK_LOG
       SET END_DATE = SYSDATE
     WHERE JOB_NO = L_FUND_TRACK_ID;
    COMMIT;
  END;

  PROCEDURE PR_FUND_TRACK_RELEASE IS
    L_ERR_MSG     VARCHAR2(4000);
    L_FUND_REL_ID NUMBER;
  BEGIN
    L_FUND_REL_ID := SQ_FUND_RELEASE.NEXTVAL;
    INSERT INTO TB_FUND_RELEASE_LOG
      (JOB_NO, START_DATE)
    VALUES
      (L_FUND_REL_ID, SYSDATE);
    COMMIT;
  
    UPDATE TB_CHARGE_POST
       SET POSTING_STATUS = 'B', JOB_NO = L_FUND_REL_ID
     WHERE POSTING_STATUS = 'H'
       AND NVL(BLOCKED_AMT, 0) <> 0
       AND AC_NO = '0078561682';
    COMMIT;
  
    UPDATE TB_CHARGE_POST
       SET POSTING_STATUS = 'B', JOB_NO = L_FUND_REL_ID
     WHERE POSTING_STATUS = 'P'
       AND NVL(BLOCKED_AMT, 0) <> 0
       AND AC_NO = '0078561682';
    COMMIT;
  
    UPDATE TB_FUND_RELEASE_LOG
       SET END_DATE = SYSDATE
     WHERE JOB_NO = L_FUND_REL_ID;
    COMMIT;
  
  EXCEPTION
    WHEN OTHERS THEN
      L_ERR_MSG := SQLERRM;
      INSERT INTO TB_EXCEPTION_LOG_CHARGE
        (ERROR_OBJECT, ERROR_MSG)
      VALUES
        ('PR_FUND_TRACK_RELEASE', 'WOT ' || L_ERR_MSG);
      COMMIT;
  END;

  PROCEDURE PR_FUND_TRACK_SUBMIT IS
    L_CNT    NUMBER := 0;
    L_JOB    VARCHAR2(1000);
    L_JOB_ID NUMBER;
  BEGIN
    SELECT COUNT(1)
      INTO L_CNT
      FROM USER_JOBS
     WHERE TRIM(WHAT) = TRIM('BEGIN PKG_CHARGE_UTILS.PR_FUND_TRACK; END;');
    IF L_CNT = 0 THEN
      L_JOB := 'BEGIN PKG_CHARGE_UTILS.PR_FUND_TRACK; END;';
      DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
      COMMIT;
    END IF;
  END;

  PROCEDURE PR_FUND_TRACK_RELEASE_SUBMIT IS
    L_CNT    NUMBER := 0;
    L_JOB    VARCHAR2(1000);
    L_JOB_ID NUMBER;
  BEGIN
    SELECT COUNT(1)
      INTO L_CNT
      FROM USER_JOBS
     WHERE TRIM(WHAT) =
           TRIM('BEGIN PKG_CHARGE_UTILS.PR_FUND_TRACK_RELEASE; END;');
    IF L_CNT = 0 THEN
      L_JOB := 'BEGIN PKG_CHARGE_UTILS.PR_FUND_TRACK_RELEASE; END;';
      DBMS_JOB.SUBMIT(L_JOB_ID, L_JOB);
      COMMIT;
    END IF;
  END;

  FUNCTION FN_RELEASE_AMT_BLK(P_ACCOUNT_NO  IN VARCHAR2,
                              P_BRANCH_CODE IN VARCHAR2,
                              P_BLOCK_NO    IN VARCHAR2,
                              P_ERR_CODE    OUT VARCHAR2,
                              P_ERR_PARAM   OUT VARCHAR2) RETURN BOOLEAN IS
  BEGIN
    IF NOT CASAPKS.FN_AMOUNT_BLOCK_SWITCH(P_BRANCH_DATE  => GLOBAL.APPLICATION_DATE,
                                          P_ACC_BRANCH   => P_BRANCH_CODE,
                                          P_BLOCK_NO     => P_BLOCK_NO,
                                          P_ACCOUNT      => P_ACCOUNT_NO,
                                          P_ACTION       => 'C',
                                          P_ERROR_CODES  => P_ERR_CODE,
                                          P_ERROR_PARAMS => P_ERR_PARAM) THEN
      RETURN FALSE;
    ELSE
      RETURN TRUE;
    END IF;
  END;

  FUNCTION FN_GET_AVLBAL(P_ACC_NO IN VARCHAR2, P_BRANCH IN VARCHAR2)
    RETURN NUMBER AS
    L_AVL_BAL NUMBER;
  BEGIN
    L_AVL_BAL := FCUBSLIVE.CASAPKS.FN_POPULATE_NET_BALANCE(P_ACC_NO,
                                                           P_BRANCH);
    RETURN L_AVL_BAL;
  EXCEPTION
    WHEN OTHERS THEN
      RETURN 0;
  END FN_GET_AVLBAL;

END PKG_CHARGE_UTILS;