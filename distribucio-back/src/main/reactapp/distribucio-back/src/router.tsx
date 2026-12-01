import { createBrowserRouter } from 'react-router-dom';
import App from './App';
import ProtectedRoute from './components/ProtectedRoute';
import RutaInicial from './components/RutaInicial';
import Home from './pages/Home';
import NotFound from './pages/NotFound';
import EntitatGrid from './pages/entitat/EntitatGrid';
import EntitatForm from './pages/entitat/EntitatForm';
import AvisGrid from './pages/avis/AvisGrid';
import AvisForm from './pages/avis/AvisForm';
import {UnitatOrganitzativaGrid} from "./pages/unitatOrganitzativa/UnitatOrganitzativaGrid.tsx";
import ServeiGrid from './pages/servei/ServeiGrid';
import LimitCanviEstatGrid from './pages/limitCanviEstat/LimitCanviEstatGrid.tsx';
import ProcedimentGrid from './pages/procediment/ProcedimentGrid.tsx';
import {BustiaGrid} from "./pages/bustia/BustiaGrid.tsx";
import {BustiaOrganigrama} from "./pages/bustia/BustiaOrganigrama.tsx";
import {EntitatPermisos} from "./pages/entitat/EntitatPermisos.tsx";
import ContingutGrid from './pages/contingut/ContingutGrid.tsx';
import {Propietats} from "./pages/propietats/Propietats.tsx";
import {BackofficeGrid} from "./pages/backoffice/BackofficeGrid.tsx";
import {ExecucioMassivaGrid} from "./pages/execucioMassiva/ExecucioMassivaGrid.tsx";
import IntegracioGrid from './pages/integracio/IntegracioGrid.tsx';
import MonitorSistemaPage from './pages/monitorSistema/MonitorSistemaPage.tsx';
import MetriquesPage from './pages/metriques/MetriquesPage.tsx';
import PendentsArxiuPage from './pages/pendentsArxiu/PendentsArxiuPage.tsx';
import ExcepcioGrid from './pages/excepcio/ExcepcioGrid.tsx';
import AnnexGrid from './pages/annex/AnnexGrid.tsx';
import {RegistreGrid} from "./pages/registre/RegistreGrid.tsx";
import {VistaMovimentsGrid} from "./pages/vistaMoviments/VistaMovimentsGrid.tsx";
import ReglaGrid from './pages/regla/ReglaGrid.tsx';
import UsuariCanviCodis from './pages/usuari/UsuariCanviCodis.tsx';
import {MetaDadaGrid} from "./pages/metadada/MetaDadaGrid.tsx";
import {DominiGrid} from "./pages/domini/DominiGrid.tsx";
import SiaGrid from "./pages/sia/SiaGrid.tsx";
import Accesibilitat from './pages/Accesibilitat';
import Sitemap from "./pages/Sitemap.tsx";

export const router = createBrowserRouter(
    [
        {
            path: '/',
            element: <App />,
            children: [
                {
                    index: true,
                    element: <RutaInicial />,
                },
                // El "handle" de cada ruta duu la clau de traducció del títol de la pestanya del
                // navegador (veure TitolPagina): el mateix títol que la pantalla mostra a la barra
                // d'eines, com a la interfície JSP.
                // Cada pantalla penja d'un ProtectedRoute que en comprova el rol (veure
                // PANTALLA_ROLS a util/pantalles.ts). Una ruta nova ha d'anar dins d'un
                // d'aquests grups: si es penja directament d'aquí queda oberta a tots els rols.
                {
                    element: <ProtectedRoute pantalla="home" />,
                    children: [
                        {
                            path: 'home',
                            element: <Home />,
                            handle: { titol: 'app.menu.home' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="entitat" />,
                    children: [
                        {
                            path: 'entitat',
                            element: <EntitatGrid />,
                            handle: { titol: 'page.entitats.grid.title' },
                        },
                        {
                            path: 'entitat/form',
                            element: <EntitatForm />,
                            handle: { titol: 'page.entitats.form.titleCreate' },
                        },
                        {
                            path: 'entitat/form/:id',
                            element: <EntitatForm />,
                            handle: { titol: 'page.entitats.form.titleUpdate' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="avis" />,
                    children: [
                        {
                            path: 'avis',
                            element: <AvisGrid />,
                            handle: { titol: 'page.avisos.grid.title' },
                        },
                        {
                            path: 'avis/form',
                            element: <AvisForm />,
                            handle: { titol: 'page.avisos.form.titleCreate' },
                        },
                        {
                            path: 'avis/form/:id',
                            element: <AvisForm />,
                            handle: { titol: 'page.avisos.form.titleUpdate' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="procediment" />,
                    children: [
                        {
                            path: 'procediment',
                            element: <ProcedimentGrid />,
                            handle: { titol: 'page.procediments.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="servei" />,
                    children: [
                        {
                            path: 'servei',
                            element: <ServeiGrid />,
                            handle: { titol: 'page.serveis.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="sia" />,
                    children: [
                        {
                            path: 'sia',
                            element: <SiaGrid />,
                            handle: { titol: 'page.sia.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="unitatOrganitzativa" />,
                    children: [
                        {
                            path: 'unitatOrganitzativa',
                            element: <UnitatOrganitzativaGrid />,
                            handle: { titol: 'page.unitatOrganitzativa.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="limitCanviEstat" />,
                    children: [
                        {
                            path: 'limitCanviEstat',
                            element: <LimitCanviEstatGrid />,
                            handle: { titol: 'page.limitCanviEstat.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="usuariCanviCodis" />,
                    children: [
                        {
                            path: 'usuariCanviCodis',
                            element: <UsuariCanviCodis />,
                            handle: { titol: 'page.usuariCanviCodis.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="regla" />,
                    children: [
                        {
                            path: 'regla',
                            element: <ReglaGrid />,
                            handle: { titol: 'page.regla.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="bustiaAdmin" />,
                    children: [
                        {
                            path: 'bustiaAdmin',
                            element: <BustiaGrid />,
                            handle: { titol: 'page.bustia.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="bustiaAdminOrganigrama" />,
                    children: [
                        {
                            path: 'bustiaAdminOrganigrama',
                            element: <BustiaOrganigrama />,
                            handle: { titol: 'page.bustia.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="contingut" />,
                    children: [
                        {
                            path: 'contingut',
                            element: <ContingutGrid />,
                            handle: { titol: 'page.contingut.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="integracio" />,
                    children: [
                        {
                            path: 'integracio',
                            element: <IntegracioGrid />,
                            handle: { titol: 'page.integracio.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="metriques" />,
                    children: [
                        {
                            path: 'metriques',
                            element: <MetriquesPage />,
                            handle: { titol: 'page.metriques.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="pendentsArxiu" />,
                    children: [
                        {
                            path: 'pendentsArxiu',
                            element: <PendentsArxiuPage />,
                            handle: { titol: 'page.pendentsArxiu.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="monitor" />,
                    children: [
                        {
                            path: 'monitor',
                            element: <MonitorSistemaPage />,
                            handle: { titol: 'page.monitorSistema.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="excepcio" />,
                    children: [
                        {
                            path: 'excepcio',
                            element: <ExcepcioGrid />,
                            handle: { titol: 'page.excepcio.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="annex" />,
                    children: [
                        {
                            path: 'annexosAdmin',
                            element: <AnnexGrid />,
                            handle: { titol: 'page.annex.grid.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="permis" />,
                    children: [
                        {
                            path: 'permis',
                            element: <EntitatPermisos/>,
                            handle: { titol: 'page.entitats.permis.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="config" />,
                    children: [
                        {
                            path: 'config',
                            element: <Propietats/>,
                            handle: { titol: 'page.config.title' },
                        },
                        {
                            path: 'config/propietatsEntitat/:id',
                            element: <Propietats/>,
                            handle: { titol: 'page.config.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="backoffice" />,
                    children: [
                        {
                            path: 'backoffice',
                            element: <BackofficeGrid/>,
                            handle: { titol: 'page.backoffice.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="massiva" />,
                    children: [
                        {
                            path: 'massiva',
                            element: <ExecucioMassivaGrid/>,
                            handle: { titol: 'page.massiva.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="registre" />,
                    children: [
                        {
                            path: 'registre',
                            element: <RegistreGrid/>,
                            handle: { titol: 'page.registre.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="vistaMoviments" />,
                    children: [
                        {
                            path: 'vistaMoviments',
                            element: <VistaMovimentsGrid/>,
                            handle: { titol: 'page.vistaMoviments.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="metaDada" />,
                    children: [
                        {
                            path: 'metaDada',
                            element: <MetaDadaGrid/>,
                            handle: { titol: 'page.metadada.title' },
                        },
                    ],
                },
                {
                    element: <ProtectedRoute pantalla="domini" />,
                    children: [
                        {
                            path: 'domini',
                            element: <DominiGrid/>,
                            handle: { titol: 'page.domini.title' },
                        },
                    ],
                },
                {
                    path: 'sitemap',
                    element: <Sitemap />,
                    handle: { titol: 'component.Sitemap.title' },
                },
                {
                    path: 'accessibilitat',
                    element: <Accesibilitat />,
                    handle: { titol: 'page.accesibilitat.title' },
                },
                // Necessari perquè OidcAuthProvider (App -> AuthProvider) es munti també quan
                // l'iframe de renovació silenciosa de sessió (oidc-client-ts) navega a
                // "oidcSilentRenew": sense cap ruta que hi encaixi, React Router no arriba mai a
                // muntar <App>, signinSilentCallback() no s'executa mai, i el fallback que hauria
                // de redirigir a la pantalla real de login de Keycloak tampoc s'arriba a disparar.
                {
                    path: '*',
                    element: <NotFound />,
                    handle: { titol: 'page.notFound.message' },
                },
            ],
        },
    ],
    {
        basename: import.meta.env.BASE_URL,
    }
);
