-- Oracle
UPDATE DIS_CONFIG SET GROUP_CODE = 'GENERAL' WHERE KEY = 'es.caib.distribucio.plugin.fitxer.logs.path';
UPDATE DIS_CONFIG_GROUP SET CODE = 'COMANDA', DESCRIPTION = 'Plugin de comanda', POSITION = 28 WHERE CODE = 'LOGS';
UPDATE DIS_CONFIG SET KEY = 'es.caib.distribucio.plugin.comanda.logs.path', GROUP_CODE = 'COMANDA' WHERE KEY = 'es.caib.distribucio.plugin.fitxer.logs.path';

-- Postgresql
UPDATE DIS_CONFIG SET GROUP_CODE = 'GENERAL' WHERE KEY = 'es.caib.distribucio.plugin.fitxer.logs.path';
UPDATE DIS_CONFIG_GROUP SET CODE = 'COMANDA', DESCRIPTION = 'Plugin de comanda', POSITION = 28 WHERE CODE = 'LOGS';
UPDATE DIS_CONFIG SET KEY = 'es.caib.distribucio.plugin.comanda.logs.path', GROUP_CODE = 'COMANDA' WHERE KEY = 'es.caib.distribucio.plugin.fitxer.logs.path';