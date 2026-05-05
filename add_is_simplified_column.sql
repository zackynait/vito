-- 1. Aggiungi colonna IS_SIMPLIFIED alla tabella PS_DOCUMENTO_T
ALTER TABLE POAS.PS_DOCUMENTO_T ADD (
    IS_SIMPLIFIED VARCHAR2(1) DEFAULT 'N' NOT NULL
);

-- 2. Aggiorna i 6 documenti POAS semplificato che abbiamo inserito prima
UPDATE POAS.PS_DOCUMENTO_T 
SET IS_SIMPLIFIED = 'Y' 
WHERE DOCUMENTO_DESC IN (
    'POAS_SEMPL_072026',
    'Relazione_POAS_S', 
    'Consiglio_Sanitari',
    'Collegio_Direzione',
    'Collegio_Sindacale',
    'OOSS',
    'Rettore'
);

-- 3. Verifica
SELECT DOCUMENTO_DESC, IS_SIMPLIFIED 
FROM POAS.PS_DOCUMENTO_T 
WHERE IS_SIMPLIFIED = 'Y';

COMMIT;
