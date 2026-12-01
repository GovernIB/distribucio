-- #923 Modificar les dades estadístiques per tenir dades d'anotacions per bústies i distingir per dimensió si són dades de bústies, UOs o estats
-- Afegeix columnes per guardar el número d'anotacions noves, amb errors i pendents.
ALTER TABLE DIS_HIS_BUSTIA ADD NOVES NUMBER(19) DEFAULT 0 NOT NULL;
ALTER TABLE DIS_HIS_BUSTIA ADD ERRORS NUMBER(19) DEFAULT 0 NOT NULL;
ALTER TABLE DIS_HIS_BUSTIA ADD PENDENTS NUMBER(19) DEFAULT 0 NOT NULL;
