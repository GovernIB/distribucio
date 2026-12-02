import { useBaseAppContext } from 'reactlib';
import {Grid, Icon} from '@mui/material';
import { DetailCard, DetailCardContent } from '../../../../components/CardData.tsx';
import { formatDate } from '../../../../util/dateUtils.ts';
import Load from '../../../../components/Load.tsx';
import Alert from "@mui/material/Alert";
import {useState} from "react";
import IconButton from "@mui/material/IconButton";
import Collapse from "@mui/material/Collapse";
import {ErrorArea} from "../../../../components/ErrorArea.tsx";

export const ArxiuDetall = ({ entity, error }: any) => {
    const { t } = useBaseAppContext();
    const [expanded, setExpanded] = useState(false);
    // Si l'estat no té traducció, t() retorna la clau: es mostra el valor tal com arriba
    const clauEstat = `page.registre.arxiu.estat.${entity?.eniEstat}`;
    const estatArxiu = entity?.eniEstat && (t(clauEstat) === clauEstat ? entity.eniEstat : t(clauEstat));

    return (
        <Load value={entity || error}>
            {error && <Grid container columnSpacing={1} rowSpacing={2}>
                <Grid size={12}>
                    <Alert
                        severity="error"
                        sx={{
                            '.MuiAlert-message': {
                                width: '100%'
                            }
                        }}
                        action={
                            <IconButton
                                size="small"
                                onClick={() => setExpanded((prev) => !prev)}
                                aria-expanded={expanded}
                            >
                                <Icon>expand_more</Icon>
                            </IconButton>
                        }
                    >
                        {t('page.registre.arxiu.arxiuError')}
                        <Collapse in={expanded} timeout="auto" unmountOnExit>
                            <ErrorArea sx={{ backgroundColor: 'customBackground', marginTop: 1, fontSize: 12 }}>
                                {error}
                            </ErrorArea>
                        </Collapse>
                    </Alert>
                </Grid>
            </Grid>}
            {entity && <Grid container columnSpacing={1} rowSpacing={2}>
                <DetailCard>
                    <DetailCardContent titleSize={2} textSize={10} title={t('page.registre.arxiu.identificador')}>
                        {entity.identificador}
                    </DetailCardContent>
                    <DetailCardContent titleSize={2} textSize={10} title={t('page.registre.arxiu.nom')}>
                        {entity.nom}
                    </DetailCardContent>
                    <DetailCardContent titleSize={2} textSize={10} title={t('page.registre.arxiu.serieDocumental')}>
                        {entity.serieDocumental}
                    </DetailCardContent>
                </DetailCard>
                <DetailCard>
                    <DetailCardContent titleSize={2} textSize={10} title={t('page.registre.arxiu.eniVersio')}>
                        {entity.eniVersio}
                    </DetailCardContent>
                    <DetailCardContent titleSize={2} textSize={10} title={t('page.registre.arxiu.eniIdentificador')}>
                        {entity.eniIdentificador}
                    </DetailCardContent>
                    <DetailCardContent titleSize={2} textSize={10} title={t('page.registre.arxiu.eniOrgans')}>
                        {entity.eniOrgans}
                    </DetailCardContent>
                    <DetailCardContent titleSize={2} textSize={10} title={t('page.registre.arxiu.eniDataObertura')}>
                        {formatDate(entity.eniDataObertura)}
                    </DetailCardContent>
                    <DetailCardContent titleSize={2} textSize={10} title={t('page.registre.arxiu.eniClassificacio')}>
                        {entity.eniClassificacio}
                    </DetailCardContent>
                    <DetailCardContent titleSize={2} textSize={10} title={t('page.registre.arxiu.eniEstat')}>
                        {estatArxiu}
                    </DetailCardContent>
                </DetailCard>
            </Grid>}
        </Load>
    );
};
