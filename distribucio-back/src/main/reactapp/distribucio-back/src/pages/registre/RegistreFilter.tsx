import React, {useMemo} from 'react';
import StyledMuiFilter from '../../components/StyledMuiFilter';
import GridFormField, {GridButtonField} from '../../components/GridFormField';
import * as builder from '../../util/springFilterUtils';
import {useFormContext} from "reactlib";
import {useTranslation} from 'react-i18next';
import {ROLE_ADMIN, ROLE_ADMIN_LECTURA, useDistribucioContext} from "../../components/DistribucioContext.ts";
import { icons } from '../../util/icons';
import Load from "../../components/Load.tsx";

const RegistreFilterForm: React.FC<any> = ({ isAdmin, isPermesAssignarAnotacions }: any) => {
    const { t } = useTranslation();
    const { data } = useFormContext();

    const bustiaFilter = useMemo(() => (!data.inactives ? builder.eq('activa', true) : undefined), [data.inactives]);
    const bustiaQueries = useMemo(() => (!isAdmin ? ['WITH_PERMISION'] : undefined), [isAdmin]);

    return (
        <>
            {!data?.advanced && (
                <>
                    <GridFormField size={{ xs: 12, sm: 6, md: 2 }} name="numero" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 2.75 }} name="titol" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 2.25 }} name="interessat" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 2 }} name="dataRecepcioInici" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 1.5 }} name="estat" />
                </>
            )}
            {data?.advanced && (
                <>
                    <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="numero" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="titol" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="numeroOrigen" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="remitent" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="interessat" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="dataRecepcioInici" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="dataRecepcioFi" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="unitatOrganitzativa" />
                    <GridFormField
                        size={{ xs: 12, sm: 6, md: 3.25 }}
                        name="bustia"
                        filter={bustiaFilter}
                        namedQueries={bustiaQueries}
                    />
                    <GridButtonField icon={icons.bustia} size={{ xs: 12, sm: 1, md: 0.5 }} name="inactives" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="enviatPerEmail" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 3.75 }} name="documentacio" />
                    <GridButtonField icon={icons.advertencia} size={{ xs: 12, sm: 1, md: 0.75 }} name="ambEsborranys" />
                    <GridButtonField
                        icon={icons.mostra}
                        size={{ xs: 12, sm: 1, md: 0.75 }}
                        name="annexosInterns"
                        hidden={!isAdmin}
                    />
                    <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="backoffice"
                                   additionalOpctions={() => [{id: -1, description: "Sense backoffice"}]} valueField={'codi'} />
                    <GridFormField size={{ xs: 12, sm: 6, md: 1.25 }} name="estat" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 2.5 }} name="procesEstat" />
                    <GridButtonField icon={icons.error} size={{ xs: 12, sm: 1, md: 0.5 }} name="ambErrors" />
                    <GridFormField size={{ xs: 12, sm: 6, md: 2.5 }} name="sobreescriure" hidden={!isAdmin} />

                    <GridFormField size={{ xs: 12, sm: 6, md: 2 }} name="assignacio" disabled={data?.senseAssignar} hidden={isAdmin || !isPermesAssignarAnotacions} />
                    <GridButtonField icon={'person_off'} size={{ xs: 12, sm: 1, md: 0.5 }} name="senseAssignar" hidden={isAdmin || !isPermesAssignarAnotacions} />

                    <GridFormField size={{ xs: 12, sm: 6, md: 2.25 }} name="nombreAnnexes" />
                    <GridFormField
                        size={{ xs: 12, sm: 6, md: 4 }}
                        name="procediment"
                        valueField={'codiSia'}
                        additionalOpctions={(q) =>
                            q ? [{ id: q, description: t('common.optionNotFound', { value: q }) }] : []
                        }
                    />
                    <GridFormField
                        size={{ xs: 12, sm: 6, md: 4 }}
                        name="servei"
                        valueField={'codiSia'}
                        additionalOpctions={(q) =>
                            q ? [{ id: q, description: t('common.optionNotFound', { value: q }) }] : []
                        }
                    />
                    <GridFormField size={{ xs: 12, sm: 6, md: 2 }} name="reintents" />
                </>
            )}
        </>
    );
};

const springFilterBuilder = (data: any, setNamedQuery?: (value:string[]) => void) => {
    const namedQueries:any[] = []

    // UNITAT_ORGANITZATIVA -> builder.eq('pare.unitatOrganitzativa.id', data?.unitatOrganitzativa?.id),
    if (data?.unitatOrganitzativa)
        namedQueries.push(`UNITAT_ORGANITZATIVA#${data?.unitatOrganitzativa?.id}`)

    if (data?.nombreAnnexes)
        namedQueries.push(`NOMBRE_ANNEXOS#${data?.nombreAnnexes}`)

    if (data?.reintents != null) {
        if (data?.reintents == 'true') {
            namedQueries.push(`AMB_REINTENTS`)
        } else {
            namedQueries.push(`SENSE_REINTENTS`)
        }
    }

    setNamedQuery?.(namedQueries)
    return builder.and(
        builder.like('numero', data?.numero),
        builder.like('extracte', data?.titol),
        builder.like('numeroOrigen', data?.numeroOrigen),
        builder.eq('darrerMoviment.remitent.id', `'${data?.remitent?.id}'`),
        builder.exists(
            builder.or(
                builder.like(builder.concat(
                    "lower(interessats.documentNum)",
                    "lower(interessats.nom)",
                    "lower(interessats.llinatge1)",
                    "lower(interessats.llinatge2)",
                ), data.interessat?.toLowerCase()),
                builder.like('lower(interessats.raoSocial)', data.interessat?.toLowerCase())
            )
        ),
        builder.betweenDates('data', data?.dataRecepcioInici, data?.dataRecepcioFi),
        builder.eq('pare.id', data?.bustia?.id),
        data?.enviatPerEmail && builder.eq('enviatPerEmail', data?.enviatPerEmail),

        data?.ambEsborranys && builder.exists( // annexos
            builder.and(
                builder.or(
                    builder.eq('justificant.id', null),
                    builder.neq('annexos.id', 'justificant.id'),
                ),
                builder.or(
                    builder.eq('justificantArxiuUuid', null),
                    builder.eq('annexos.fitxerArxiuUuid', null),
                    builder.neq('annexos.fitxerArxiuUuid', 'justificantArxiuUuid'),
                ),
                !data?.isAdmin && builder.neq('annexos.sicresTipusDocument', `'03'`),
                builder.eq('annexos.arxiuEstat', `'ESBORRANY'`),
            ),
        ),

        data?.isAdmin && data.annexosInterns && builder.exists( // annexos
            builder.eq('annexos.sicresTipusDocument', `'03'`)
        ),

        data?.documentacio && builder.eq('documentacioFisicaCodi', data?.documentacio == 'PAPER' ?1 : data?.documentacio == 'DIGIT_PAPER' ?2 :3),
        builder.eq('backCodi', data?.backoffice?.id == -1 ?null :`'${data?.backoffice?.id}'`),
        data?.estat && builder.equals('pendent', true, data?.estat == 'PENDENT'),
        builder.eq('procesEstat', `'${data.procesEstat}'`),
        data?.ambErrors && builder.neq('procesError', null),
        data?.isAdmin && data?.sobreescriure && builder.eq('sobreescriure', data?.sobreescriure),
        builder.eq('procedimentCodi', `'${data?.procediment?.id}'`),
        builder.eq('serveiCodi', `'${data?.servei?.id}'`),
        !data?.isAdmin && data?.isPermesAssignarAnotacions && !data?.senseAssignar && builder.eq('agafatPer.id', `'${data?.assignacio?.id}'`),
        !data?.isAdmin && data?.isPermesAssignarAnotacions && data?.senseAssignar && builder.eq('agafatPer', null),
    );
};

export const RegistreFilter: React.FC<any> = ({isPermesAssignarAnotacions, ...props}) => {
    const { currentRole } = useDistribucioContext()
    const isAdmin = currentRole == ROLE_ADMIN || currentRole == ROLE_ADMIN_LECTURA
    return (<Load value={isAdmin != null && isPermesAssignarAnotacions != null} noEffect>
        <StyledMuiFilter
            resourceName="registreResource"
            code="FILTER"
            springFilterBuilder={(data:any) => springFilterBuilder({...data, isAdmin, isPermesAssignarAnotacions}, props.onNamedQueriesChange)}
            advancedSearch
            {...props}
        >
            <RegistreFilterForm isAdmin={isAdmin} isPermesAssignarAnotacions={isPermesAssignarAnotacions} />
        </StyledMuiFilter>
    </Load>);
};

export default RegistreFilter;
