import React from 'react';
import { Box, Typography, SxProps, Theme } from '@mui/material';
import { useTranslation } from 'react-i18next';

export interface LeyendaItem {
    /** Color del cuadrado. Acepta cualquier valor CSS válido o ruta del theme MUI (ej: 'warning.main') */
    color: string;
    /** Texto de la etiqueta (ya traducido) */
    label: string;
}

interface LeyendaProps {
    items: LeyendaItem[];
    /** Título de la leyenda. Por defecto "Llegenda:" (traducido) */
    title?: string;
    /** Tamaño del cuadrado de color en px */
    size?: number;
    /** Separación entre items */
    spacing?: number;
    /** Estilos extra del contenedor */
    sx?: SxProps<Theme>;
}

export const Leyenda: React.FC<LeyendaProps> = ({
    items,
    title,
    size = 12,
    spacing = 2,
    sx,
}) => {
    const { t } = useTranslation();
    const legendTitle = title ?? `${t('common.llegenda')}:`;

    if (!items?.length) return null;

    return (
        <Box
            component="dl"
            aria-label={legendTitle.replace(':', '')}
            sx={{
                display: 'flex',
                alignItems: 'center',
                flexWrap: 'wrap',
                gap: spacing,
                margin: 0,
                ...sx,
            }}
        >
            <Typography
                component="dt"
                variant="body2"
                sx={{ color: 'text.secondary', fontWeight: 500 }}
            >
                {legendTitle}
            </Typography>

            {items.map((item, index) => (
                <Box
                    key={index}
                    component="dd"
                    sx={{
                        display: 'flex',
                        alignItems: 'center',
                        gap: 0.75,
                        margin: 0,
                    }}
                >
                    <Box
                        component="span"
                        aria-hidden="true"
                        sx={{
                            width: size,
                            height: size,
                            backgroundColor: item.color,
                            borderRadius: 0.5,
                            flexShrink: 0,
                            border: '1px solid rgba(0,0,0,0.08)',
                        }}
                    />
                    <Typography component="span" variant="body2">
                        {item.label}
                    </Typography>
                </Box>
            ))}
        </Box>
    );
};