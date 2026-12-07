import {useTranslation} from "react-i18next";
import {GridPage, useBaseAppContext, useMuiContentDialog, useMuiDataGridApiRef} from "reactlib";
import ScreenFrame from '../../components/ScreenFrame';
import { icons } from '../../util/icons';
import StyledMuiGrid, {ToolbarButton} from "../../components/StyledMuiGrid.tsx";
import {Chip} from "@mui/material";
import TonalLinearProgress from "../../components/TonalLinearProgress.tsx";
import {tonal, tonalNeutre} from "../../util/tonal.ts";
import {useEMContent} from "./ExecucioMassivaContingutGrid.tsx";
import ExecucioMassivaFilter from "./ExecucioMassivaFiltre.tsx";
import React, {useEffect, useMemo, useRef, useState} from "react";
import {useExecucioMassivaActions} from "./detail/ExecucioMassivaActions.tsx";
import {Theme} from "@mui/material/styles";
import { ExecucioMassivaEstat } from './ExecucioMassivaEstat.tsx';

const XipRecompte = ({ valor = 0, color }: { valor?: number; color?: 'info' | 'error' }) => (
    <Chip label={valor} size="small" sx={color ? tonal(color) : tonalNeutre} />
);

const useToogleInterval = (time:number, fn: () => void) => {
    const [isRunning, setIsRunning] = useState(false);
    const intervalRef = useRef<ReturnType<typeof setInterval> | null>(null);

    useEffect(() => {
        if (isRunning) {
            intervalRef.current = setInterval(() => {
                fn()
            }, time);
        } else {
            if (intervalRef.current) {
                clearInterval(intervalRef.current);
                intervalRef.current = null;
            }
        }

        return () => {
            if (intervalRef.current) {
                clearInterval(intervalRef.current);
            }
        };
    }, [isRunning]);

    const handleToggle = () => {
        setIsRunning((prev) => !prev);
    };

    return {
        isRunning,
        handleToggle
    }
}

const sortModel:any = [{ field: 'createdDate', sort: 'desc' }]

// `autoHeight`: la graella creix amb el contingut (diàleg d'execucions massives). A la pantalla pròpia
// s'hi passa `false` perquè ocupi l'alçada de ScreenFrame i la seva barra d'eines vagi a la barra de títol.
const EMGrid = ({ autoHeight = true }: { autoHeight?: boolean }) => {
    const { t } = useTranslation();
    const apiRef = useMuiDataGridApiRef();
    const [springFilter, setSpringFilter] = React.useState<string>();
    const {apiRef: apiRefEMC, handleOpen, component} = useEMContent()

    const refresh = () => {
        apiRef.current?.refresh()
        apiRefEMC.current?.refresh()
    }

    const {actions, components} = useExecucioMassivaActions(refresh)

    const additionalActions = useMemo(() => [
        {
            label: t('page.massiva.accio.detail.label'),
            icon: icons.detall,
            showInMenu: true,
            onClick: handleOpen,
        },
        ...actions,
    ], [t, actions])

    const intervalTime = 5;
    const {isRunning, handleToggle} = useToogleInterval(intervalTime * 1000, refresh);

    const columns: any[] = useMemo(() => [
        { field: 'tipus', flex: 1.2, minWidth: 150, },
        { field: 'estat', flex: 0.7, minWidth: 120, maxWidth: 200, sortable: false,
            renderCell: (params: any) => (<ExecucioMassivaEstat value={params?.row?.estat} label={params?.formattedValue} />),
        },
        { field: 'exec', flex: 0.5, minWidth: 80, maxWidth: 150, sortable: false, align: 'center', headerAlign: 'center', 
            headerName: t('page.massiva.grid.elements'),
            renderCell: (params: any) => (<XipRecompte valor={params?.row?.exec} color="info" />),
        },
        { field: 'percExec', flex: 1, minWidth: 150, sortable: false, headerName: t('page.massiva.grid.progres'),
            renderCell: (params: any) => {
                const percentatge = params?.row?.percExec ?? 0;
                return (
                    <TonalLinearProgress
                        value={percentatge}
                        color={(params?.row?.errors ?? 0) > 0 ? 'warning' : 'success'}
                        boxSx={{ my: 'auto' }}
                        sx={{ height: 22 }}
                    >
                        {`${percentatge}%`}
                    </TonalLinearProgress>
                );
            },
        },
        { field: 'errors', type: 'number', flex: 0.4, minWidth: 80, maxWidth: 150, sortable: false, align: 'center', headerAlign: 'center',
            renderCell: (params: any) => (<XipRecompte valor={params?.row?.errors} color={(params?.row?.errors ?? 0) > 0 ? 'error' : undefined} />),
        },
        { field: 'dataInici', flex: 0.8, minWidth: 90, maxWidth: 200 },
        { field: 'dataFi', flex: 0.8, minWidth: 90, maxWidth: 200 },
        { field: 'createdByFullName', flex: 1, minWidth: 80 },
    ], [t]);

    return (
        <>
            <ExecucioMassivaFilter onSpringFilterChange={setSpringFilter} />
            {isRunning}
            <StyledMuiGrid
                apiRef={apiRef}
                resourceName="execucioMassivaResource"
                columns={columns}
                filter={springFilter}
                fixedSortModel={sortModel}
                disableColumnSorting
                toolbarShowFilterCount
                rowAdditionalActions={additionalActions}
                toolbarHideRefresh
                onRowClick={(params: any) => {
                    handleOpen(params?.id);
                }}
                toolbarElementsWithPositions={[
                    {
                        position: 2,
                        element: (
                            <ToolbarButton
                                // title={t('page.massiva.refresh', {segons: intervalTime})}
                                icon={isRunning ? icons.opcioMarcada : icons.opcioDesmarcada}
                                aria-pressed={isRunning}
                                onClick={handleToggle}
                            >
                                {t('page.massiva.refresh', { segons: intervalTime })}
                            </ToolbarButton>
                        ),
                    },
                    {
                        position: 2,
                        element: (
                            <ToolbarButton
                                title={t('common.refresh')}
                                icon={icons.refresca}
                                onClick={refresh}
                                sx={{ color: (theme: Theme) => theme.palette.primary.contrastText }}
                            />
                        ),
                    },
                ]}
                paginationActive
                autoHeight={autoHeight}
                readOnly
            />
            {component}
            {components}
        </>
    );
}

export const ExecucioMassivaGrid = () => {
    const { t } = useTranslation();

    return (<>
         <GridPage>
             <ScreenFrame icon={icons.massiva} title={t('page.massiva.title')}>
                <EMGrid autoHeight={false}/>
             </ScreenFrame>
         </GridPage>
    </>)
}

export const useExecucioMassivaGrid = () => {
    const { t } = useBaseAppContext();
    const apiRef = useMuiDataGridApiRef();
    const [dialogShow, dialogComponent] = useMuiContentDialog();

    const handleOpen = () => {
        dialogShow(
            t('page.massiva.title'),
            <EMGrid/>,
            [],
            { maxWidth: 'xl', fullWidth: true }
        );
    };

    return {
        apiRef,
        handleOpen,
        component: dialogComponent
    };
}