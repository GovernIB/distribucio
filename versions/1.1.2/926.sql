-- #926 Revisar i unificar utilitat de canvi de codi d'usuari
--
-- Historial dels canvis de codi d'usuari. Cada canvi hi deixa una fila:
--   EN_CURS mentre dura: fa de bloqueig dels dos codis (les execucions massives dels dos usuaris s'ajornen
--           i no es pot començar cap altre canvi amb cap dels dos). Si el servidor cau a mitges, una fila
--           EN_CURS de fa més de 30 minuts ja no compta i es tanca com a ERROR al següent canvi.
--   FET     quan s'ha confirmat. Un codi antic amb una fila FET i sense usuari a DIS_USUARI és un codi
--           retirat: l'aplicació no el torna a crear i en informa l'usuari si hi intenta entrar.
--   ERROR   si no s'ha pogut fer (amb el missatge a ERROR_MISSATGE).
-- No té claus foranes cap a DIS_USUARI a posta: l'usuari antic s'esborra en acabar el canvi.
CREATE TABLE DIS_USUARI_CANVI_CODI (
    ID                   NUMBER(19,0) NOT NULL,
    CODI_ANTIC           VARCHAR2(64 CHAR) NOT NULL,
    CODI_NOU             VARCHAR2(64 CHAR) NOT NULL,
    ESTAT                VARCHAR2(16 CHAR) NOT NULL,
    DATA_INICI           TIMESTAMP NOT NULL,
    DATA_FI              TIMESTAMP,
    REGISTRES_MODIFICATS NUMBER(19,0),
    ERROR_MISSATGE       VARCHAR2(4000 CHAR),
    CREATEDBY_CODI       VARCHAR2(64 CHAR),
    CREATEDDATE          TIMESTAMP,
    LASTMODIFIEDBY_CODI  VARCHAR2(64 CHAR),
    LASTMODIFIEDDATE     TIMESTAMP,
    CONSTRAINT DIS_USUARI_CANVI_CODI_PK PRIMARY KEY (ID)
);
-- PostgreSQL: NUMBER(19,0) -> BIGINT i VARCHAR2(n CHAR) -> VARCHAR(n).

-- Codis retirats (per CODI_ANTIC), canvis en curs d'un codi (per CODI_ANTIC i CODI_NOU) i canvis en curs
-- no caducats (per ESTAT i DATA_INICI, consulta de la cua d'execucions massives).
CREATE INDEX DIS_USUCANVI_ANTIC_I ON DIS_USUARI_CANVI_CODI(CODI_ANTIC);
CREATE INDEX DIS_USUCANVI_NOU_I ON DIS_USUARI_CANVI_CODI(CODI_NOU);
CREATE INDEX DIS_USUCANVI_ESTAT_I ON DIS_USUARI_CANVI_CODI(ESTAT, DATA_INICI);

GRANT SELECT, UPDATE, INSERT, DELETE ON DIS_USUARI_CANVI_CODI TO WWW_DISTRIBUCIO;
-- PostgreSQL: no cal el GRANT.

-- Espera entre bloquejar els dos usuaris i començar el canvi, perquè acabin les peticions que ja tenien en curs.
INSERT INTO DIS_CONFIG (KEY,VALUE,DESCRIPTION,GROUP_CODE,POSITION,JBOSS_PROPERTY,TYPE_CODE,CONFIGURABLE) VALUES
    ('es.caib.distribucio.usuari.canvi.codi.espera.segons','5','Segons d''espera entre bloquejar els dos usuaris d''un canvi de codi i començar-lo, perquè acabin les peticions que ja tenien en curs (de 0 a 60). Per defecte 5','GENERAL_COMUNES',25,0,'INT',0);
-- PostgreSQL: els camps JBOSS_PROPERTY i CONFIGURABLE són booleans, s'han de posar a false en lloc de 0.
