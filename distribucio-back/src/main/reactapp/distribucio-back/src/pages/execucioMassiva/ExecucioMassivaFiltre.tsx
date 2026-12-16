import React from 'react';
import StyledMuiFilter from '../../components/StyledMuiFilter';
import GridFormField from '../../components/GridFormField';
import * as builder from '../../util/springFilterUtils';
import {ROLE_ADMIN, useDistribucioContext} from "../../components/DistribucioContext.ts";
import {useFormContext} from "reactlib";

const ExecucioMassivaFilterForm: React.FC = () => {
    const {data} = useFormContext()
    return (
        <>
            <GridFormField size={{ xs: 12, sm: 6, md: 5.85 }} name="usuari" disabled={data.isUser} />
            <GridFormField size={{ xs: 12, sm: 6, md: 5.65 }} name="tipus" />
        </>
    );
};

const springFilterBuilder = (data: any) => {
    return builder.and(
        builder.eq('usuari.id', data?.usuari?.id),
        builder.eq('tipus', `'${data?.tipus}'`),
    );
};

export const ExecucioMassivaFilter: React.FC<any> = (props) => {
    const { currentUser, currentRole } = useDistribucioContext();
    const isUser = currentRole != ROLE_ADMIN
    return (
        <StyledMuiFilter
            resourceName="execucioMassivaResource"
            code="FILTER"
            springFilterBuilder={springFilterBuilder}
            defaultData={{
                usuari: isUser ? {
                    id: currentUser.id,
                    description: currentUser.nom,
                } :undefined,
                isUser
            }}
            sessionKey={null}
            {...props}
        >
            <ExecucioMassivaFilterForm />
        </StyledMuiFilter>
    );
};

export default ExecucioMassivaFilter;
