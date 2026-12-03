import {useResourceApiContext} from "reactlib";
import {useCallback} from "react";

const commonProps = { width: '100%', height: '500px', border: '1px solid lightgray', borderRadius: '4px' }

export const useToProgramaAntic = () => {
    const { apiUrl } = useResourceApiContext();
    const cleanApiUrl = apiUrl.replace(/\/api\/?$/, '/');

    const getUrl = useCallback(
        (ref: string) => {
            // console.log("apiUrl", apiUrl, cleanApiUrl)
            if (cleanApiUrl.endsWith('/') && ref.startsWith('/')) {
                ref = ref.substring(1);
            }
            if (!cleanApiUrl.endsWith('/') && !ref.startsWith('/')) {
                ref = '/' + ref;
            }
            return `${cleanApiUrl}${ref}`;
        },
        [cleanApiUrl]
    );

    return {
        getUrl,
        toProgramaAntic: (ref: string) => (window.location.href = getUrl(ref)),
    };
};

const Iframe = (props:any) => {
    const { src, hidden, style, ...other } = props

    if(!src || hidden) {
        return <></>
    }

    return <iframe src={src} {...other} style={{...commonProps, ...style}}/>
}

export default Iframe;