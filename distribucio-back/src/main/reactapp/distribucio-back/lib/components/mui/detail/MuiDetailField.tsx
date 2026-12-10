import React from 'react';
import Stack from '@mui/material/Stack';
import Typography from '@mui/material/Typography';
import { useResourceApiContext } from '../../ResourceApiContext';
import { DetailFieldCustomProps } from '../../detail/DetailField';
import { formattedFieldValue } from '../../../util/fields';

export const MuiDetailField: React.FC<DetailFieldCustomProps> = (props) => {
    const { label, value, field, inline, type, formattedFieldParams } = props;
    const { currentLanguage } = useResourceApiContext();
    const formattedValue = formattedFieldValue(value, field, {
        type,
        currentLanguage,
        ...formattedFieldParams,
    });
    if (inline) {
        return (
            <Stack direction="row">
                <Typography variant="body1" color="text.secondary">
                    <strong>{label + ':'}</strong>
                </Typography>
                &nbsp;<Typography variant="body1">{formattedValue}</Typography>
            </Stack>
        );
    } else {
        return (
            <Stack>
                <Typography variant="caption" color="text.secondary">
                    {label}
                </Typography>
                <Typography>{formattedValue}</Typography>
            </Stack>
        );
    }
};
export default MuiDetailField;
