import {Box, Card, CardContent, CardHeader, Grid, Typography, Icon, IconButton, Collapse, darken} from "@mui/material";
import React, {useState} from "react";
import {useDetailContext} from "reactlib";
import {formatDate} from "../util/dateUtils.ts";

const iconButton = { p: 0.5, borderRadius: '5px', maxWidth: 'max-content', border: '1px solid grey' }

type CardPageProps = {
    icon?: string;
    title?: string;
    header?: React.ReactNode;
    children: React.ReactNode;
    headerProps?: any;
    [key: string]: any;
}
type DetailCardProps = CardPageProps & {
    size?: any;
    cardProps?: any;
    variant?: any;
    /** Element HTML del títol quan ha de ser un encapçalament d'un nivell diferent del de `variant` (p. ex. 'h2'). */
    titleComponent?: React.ElementType;
    buttons?: any[];
    hidden?: boolean;
}
type CardDataProps = DetailCardProps & {
    hiddenIfEmpty?: boolean;
}
type ContenidoDataProps = {
    title?: string | any;
    children: React.ReactNode | any;
    size?: any;
    titleSize?: any;
    textSize?: any;
    componentTitleProps?: any;
    componentTextProps?: any;
    hidden?: boolean;
    hiddenIfEmpty?: boolean;
}
type DetailCardContentProps = ContenidoDataProps & {
    /** Amplada fixa (px) de l'etiqueta, per alinear els valors (amb titleSize 'auto'); com a màxim el 45% del camp. */
    labelWidth?: number;
    sx?: any;
    isObject?:boolean;
}

const CardHead = (props: any) => {
    const { icon, children, componentProps, action, ...other } = props;
    return (
        <CardHeader
            title={
                <Box display={'flex'} alignItems={'center'} {...componentProps}>
                    {children}
                </Box>
            }
            avatar={icon ? <Icon sx={{fontSize: '20px'}}>{icon}</Icon> : undefined}
            slotProps={{
                avatar: { sx: { mr: 1 } },
                action: { sx: { alignSelf: 'center', margin: 0, display: 'flex', alignItems: 'center' } },
            }}
            action={action}
            {...other}
        />
    );
};

export const CardButton = (props: any) => {
    const { text, icon, onClick, flex = 12, buttonProps, hidden } = props;

    if (hidden) {
        return <></>;
    }

    return (
        <Grid size={flex} display={'flex'} justifyContent={'end'}>
            <IconButton sx={{ ...iconButton, ...buttonProps }} title={text} onClick={onClick}>
                <Typography sx={{ display: 'flex', alignItems: 'center' }} variant={'caption'} color={'textPrimary'}>
                    {icon && <Icon fontSize={'inherit'}>{icon}</Icon>}
                    {text}
                </Typography>
            </IconButton>
        </Grid>
    );
};

const isEmpty = (value:any) => {
    return !value || value?.length === 0 || value?.trim?.() === '' || value?.every?.((item:any) => isEmpty(item))
}

export const DetailCard = (props: DetailCardProps) => {
    const { icon, title, header, actionHeader, children, size = 12, hidden, cardProps = {}, headerProps = {}, gridProps = {}, contentProps = {}, variant = 'overline', titleComponent, ...other } = props;

    if (hidden) {
        return <></>;
    }

    return (
        <Grid size={size} {...gridProps}>
            <Card sx={cardProps}>
                {(title || header) && (
                    <CardHead icon={icon} action={actionHeader} className={'detail'} sx={{ py: 0, px: 2, backgroundColor: 'primarySoft', ...headerProps }}>
                        {title && (
                            <Typography mt={0.5} variant={variant} sx={{ fontWeight: 600, color: headerProps.color ?? 'primary.dark' }} {...(titleComponent && { component: titleComponent })}>
                                {title}
                            </Typography>
                        )}
                        {header}
                    </CardHead>
                )}

                <CardContent sx={{ p: '0 !important', ...contentProps }}>
                    <Grid container {...other} sx={{ ...(other?.sx ?? {}), ...(!(title || header) && { paddingTop: '0 !important' }) }}>
                        {children}
                    </Grid>
                </CardContent>
            </Card>
        </Grid>
    );
};

export const DetailExpandCard = (props: DetailCardProps) => {
    const { icon, title, header, children, size = 12, hidden, cardProps = {}, headerProps = {}, variant = 'overline',
        expanded = false, ...other } = props;
    const [e, setE] = useState(expanded);

    const handleExpandClick = () => {
        setE(!e);
    };

    if (hidden) {
        return <></>;
    }

    return (
        <Grid size={size}>
            <Card sx={cardProps}>
                {(title || header) && (
                    <CardHead icon={icon} className={'detail'} sx={{ py: 0, px: 2, backgroundColor: 'primarySoft', ...headerProps }}
                              componentProps={{width: '100%', display: 'flex', justifyContent: 'space-between'}} onClick={handleExpandClick}>
                        {title && (<>
                            <Typography mt={0.5} variant={variant} sx={{ fontWeight: 600, color: 'primary.dark' }}>
                                {title}
                            </Typography>

                            <IconButton
                                onClick={handleExpandClick}
                            >
                                <Icon>{e?'expand_less':'expand_more'}</Icon>
                            </IconButton>
                        </>)}
                        {header}
                    </CardHead>
                )}

                <Collapse in={e} timeout="auto" unmountOnExit>
                    <CardContent sx={{ p: '0 !important' }}>
                        <Grid container {...other} sx={{ ...(other?.sx ?? {}), ...(!(title || header) && { paddingTop: '0 !important' }) }}>
                            {children}
                        </Grid>
                    </CardContent>
                </Collapse>
            </Card>
        </Grid>
    );
};

export const DetailCardContent = (props:DetailCardContentProps) => {
    const {title, children, isObject, size = 12, titleSize = 12, textSize = 12, labelWidth, componentTitleProps, componentTextProps, hidden, hiddenIfEmpty, ...other} = props;

    if (hidden || (hiddenIfEmpty && isEmpty(children))) {
        return <></>;
    }

    const compartitFila = size !== 12;

    return (
        <Grid
            size={size}
            container
            direction={'row'}
            {...other}
            sx={{
                py: 0.75,
                px: 2,
                borderBottom: '1px solid',
                borderColor: other?.sx?.borderColor || 'divider',
                // flexGrow: un camp que queda sol a la fila (p. ex. perquè el seu company està ocult) l'omple tota
                ...(compartitFila && { borderLeft: '1px solid', borderLeftColor: 'divider', ml: '-1px', flexGrow: 1 }),
                ...(other?.sx ?? {}),
            }}
        >
            <Grid size={titleSize} sx={labelWidth ? { width: labelWidth, maxWidth: '45%', flexShrink: 0, pr: 1 } : undefined}>
                <Typography
                    variant={'body1'}
                    sx={{ fontWeight: 'bold', color: 'text.primary', ...componentTitleProps }}
                >
                    {title}
                </Typography>
            </Grid>
            <Grid size={textSize} sx={{ minWidth: 0 }}>
                {isEmpty(children) ? (
                    ' - '
                ) : isObject ? (
                    children
                ) : (
                    <Typography variant="inherit" color="text.primary" sx={{ overflowWrap: 'anywhere', ...componentTextProps }}>
                        {children}
                    </Typography>
                )}
            </Grid>
        </Grid>
    );
}

export const CardData = (props:CardDataProps) => {
    const {icon, title, header, children, size = 12, hidden, hiddenIfEmpty, buttons, cardProps, headerProps, variant = "h6", ...other} = props;

    if (hidden || (hiddenIfEmpty && isEmpty(children))){
        return <></>
    }

    return (
        <Grid size={size}>
            <Card sx={cardProps}>
                {(title || header) && (
                    <CardHead icon={icon} sx={headerProps}>
                        {title && <Typography variant={variant}>{title}</Typography>}
                        {header}
                    </CardHead>
                )}

                <CardContent hidden={!children}>
                    <Grid container columnSpacing={1} rowSpacing={1} {...other}>
                        {children}
                        {buttons?.map((button: any) => (
                            <CardButton key={button?.text} {...button} />
                        ))}
                    </Grid>
                </CardContent>
            </Card>
        </Grid>
    );
}

export const CardPage = (props:CardPageProps) => {
    const {icon, title, header, headerProps, cardProps, children, ...other} = props;
    return <Card sx={{
        height: '100%',
        // La Card té overflow hidden i, com a element flex, es podria encongir per davall del
        // contingut i retallar-lo (p. ex. la graella amb la seva alçada mínima en una finestra
        // baixa). Així no s'encongeix per davall del contingut i fa scroll la pàgina.
        minHeight: 'min-content',
        display: 'flex',
        flexDirection: 'column',
        // Permet a una pantalla que gestioni el seu propi scroll (p. ex. minHeight: 0)
        ...cardProps,
    }}>
        {(title || header) &&
            <CardHead icon={icon} sx={(theme: any) => ({
                // Banner de cabecera de pantalla (solo afecta a CardPage, que lleva el h1)
                // bgcolor: theme.palette.primary.main,
                borderBottom: 'none',
                '& h1': { color: theme.palette.primary.contrastText, fontWeight: 600 },
                backgroundColor: theme.palette.mode === 'dark' ? darken(theme.palette.primary.main, 0.3) : theme.palette.primary.main,
                ...headerProps,
            })}>
                {title && <Typography mt={0.5} variant={"h4"} component={"h1"}>{title}</Typography>}
                {header}
            </CardHead>
        }

        <CardContent sx={{height: '100%', display: 'flex', flexDirection: 'column'}} {...other}>
            {children}
        </CardContent>
    </Card>
}

export const ContenidoData = (props:ContenidoDataProps) => {
    const {title, children, size = 12, titleSize = 4, textSize = 8, componentTitleProps, componentTextProps, hidden, hiddenIfEmpty, ...other} = props;

    if (hidden || (hiddenIfEmpty && isEmpty(children))) {
        return <></>;
    }

    return (
        <Grid container direction={'row'} columnSpacing={1} size={size} {...other}>
            <Grid size={titleSize}>
                <Typography variant={'body1'} color={'primary.contrastText'} sx={componentTitleProps}>
                    {title}
                </Typography>
            </Grid>
            <Grid size={textSize}>
                <Typography variant={'inherit'} color={'textSecondary'} sx={componentTextProps}>
                    {children}
                </Typography>
            </Grid>
        </Grid>
    );
}

// Only with MuiDetail
export const DetailField = (props: any) => {
    const { name, size, inline = false, children, formatterValue, ...other } = props;
    const { data, fields } = useDetailContext();
    const field = fields?.find?.((item: any) => item?.name === name);
    const value = field?.options?.[data[name]] ?? data[name];

    // Només es formaten les dates en format ISO: el motor de JavaScript també llegeix com a data textos
    // com «Recurs 3».
    const esData = /^\d{4}-\d{2}-\d{2}(T|$)/.test(value);
    const v = value?.description || (esData && formatDate(value)) || value;
    // inline, l'etiqueta té una amplada fixa (no una proporció de la graella) perquè els valors quedin
    // alineats entre camps de fila sencera, de mitja fila i de targetes estretes; en tres columnes és més curta.
    const labelWidth = (size ?? 12) <= 4 ? 100 : 140;

    return (
        <DetailCardContent
            title={props.label ?? field?.label ?? name}
            size={size}
            titleSize={inline ? 'auto' : 12}
            textSize={inline ? 'grow' : 12}
            labelWidth={inline ? labelWidth : undefined}
            {...other}
        >
            {children || formatterValue?.(v, data) || v}
        </DetailCardContent>
    );
};
