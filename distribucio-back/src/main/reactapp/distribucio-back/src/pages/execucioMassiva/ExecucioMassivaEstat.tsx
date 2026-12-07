import { Box, Icon, Tooltip, Typography } from '@mui/material';
import { tonal } from '../../util/tonal.ts';

type TonalColor = Parameters<typeof tonal>[0];
type Aparenca = { color: TonalColor; icon: string };

const etiquetaSx = {
    display: 'flex',
    alignItems: 'center',
    gap: 0.5,
    p: '4px',
    px: 1,
    borderRadius: '4px',
};

const ESTATS_EXECUCIO: Record<string, Aparenca> = {
    PENDENT: { color: 'info', icon: 'schedule' },
    PROCESSANT: { color: 'info', icon: 'autorenew' },
    FINALITZADA: { color: 'success', icon: 'done' },
    PAUSADA: { color: 'warning', icon: 'pause' },
    CANCELADA: { color: 'warning', icon: 'block' },
};

const Insignia = ({ aparenca, text, titol }: { aparenca: Aparenca; text: string; titol?: string }) => (
    <Tooltip
        title={titol ?? ''}
        placement="top"
        arrow
        disableHoverListener={!titol}
        slotProps={{ tooltip: { sx: { maxWidth: 480, whiteSpace: 'pre-wrap', wordBreak: 'break-word' } } }}
    >
        <Box sx={[etiquetaSx, tonal(aparenca.color)]}>
            <Icon fontSize="small" sx={{ fontSize: '18px' }}>{aparenca.icon}</Icon>
            <Typography variant="caption">{text}</Typography>
        </Box>
    </Tooltip>
);

export const ExecucioMassivaEstat = ({
    value,
    label,
}: {
    value?: string | null;
    label?: string;
}) => {
    if (!value) return null;
    const aparenca = ESTATS_EXECUCIO[value];
    return aparenca ? <Insignia aparenca={aparenca} text={label ?? value} /> : <>{label ?? value}</>;
};

export default ExecucioMassivaEstat;