const translationEs = {
    comu: {
        empty: {
            option: 'Selecciona...',
        },
    },
    // Claves compartidas por los componentes portados de RIPEA (StyledMuiFilter...). Se mantiene
    // el nombre "common" que usan estos componentes para que los próximos ports encajen sin
    // retoques.
    common: {
        save: "Guarda",
        update: 'Modifica',
        delete: 'Borra',
        actualitza: "Actualiza",
        cancel: "Cancela",
        close: 'Cierra',
        clear: 'Limpia',
        filter: 'Filtra',
        filterCount_one: '{{num}} filtro aplicado',
        filterCount_other: '{{num}} filtros aplicados',
        cerca: 'Buscar',
        advancedSearch: 'Búsqueda avanzada',
        advancedSearchOpen: 'Avanzado',
        advancedSearchClose: 'Básico',
        copiat: 'Copiado correctamente',
        refresh: 'Refresca',
        create: 'Crea',
        processing: 'Procesando...',
        optionNotFound: '{{value}} - (No encontrado)',
        boolean: {
            true: "Si",
            false: "No",
        },
        actions: "Acciones",
        download: "Descarga",
    },
    app: {
        loading: 'Iniciando DISTRIBUCIO',
        sessio: {
            caducada: 'La sesión ha caducado. Vuelve a iniciar la sesión para continuar.',
            iniciar: 'Inicia la sesión',
            error: 'No se ha podido obtener la sesión del usuario.',
            tornarAProvar: 'Vuelve a intentarlo',
        },
        footer: {
            sitemap: "Mapa del sitio web",
            accessibilitat: 'Accesibilidad',
        },
        menu: {
            home: 'Inicio',
            entitats: 'Entidades',
            avisos: 'Avisos',
            consultar: "Consultar",
            serveis: 'Servicios',
            sia: 'Procedimientos y servicios',
            configuracio: "Configuración",
            configurar: "Configuración",
            limitCanviEstat: "Limites de cambios de estado",
            usuariCanviCodis: "Cambio de códigos de usuarios",
            bustia: 'Buzones',
            unitatOrganitzativa: 'Unidades Organizativas',
            procediment: 'Procedimientos',
            contingut: 'Contenidos',
            annex: 'Anexos',
            config: 'Propiedades de configuración',
            massiva: "Consultar acciones masivas",
            monitoritzar: 'Monitorización',
            integracio: 'Integraciones',
            monitor: 'Monitor de sistema',
            metriques: 'Métricas',
            pendentsArxiu: 'Anotaciones pendientes de Archivo',
            excepcio: 'Excepciones',
            registre: "Anotaciones",
            vistaMoviments: "Vista de movimientos",
            regla: "Reglas",
        },
        avisos: {
            mostra: 'Muestra el detalle del aviso',
            amaga: 'Oculta el detalle del aviso',
            tanca: 'Minimiza el aviso',
            nivell: {
                INFO: 'Información',
                WARNING: 'Advertencia',
                ERROR: 'Error',
            },
            chip: '{{nivell}}: {{count}}',
            chipRestaura: 'Muestra los avisos de nivel «{{nivell}}» que has minimizado',
            chipBuit: 'Ningún aviso de nivel «{{nivell}}»',
        },
        interficie: {
            classica: 'Interfaz clásica',
        },
    },
    page: {
        forbidden: {
            message: 'No tiene acceso a esta página con el rol actual',
        },
        notFound: {
            message: 'Página no encontrada',
        },
        accesibilitat: {
            title: "Declaración de Accesibilidad",
            intro: {
                title: "Introducción",
                p1Part1: "El Govern de les Illes Balears se ha comprometido a hacer accesible su sitio web y su aplicación para dispositivos móviles, de conformidad con",
                p1LinkText: "el Real Decreto 1112/2018",
                p1Part2: ", de 7 de septiembre, de accesibilidad de los sitios web y aplicaciones móviles del sector público.",
                p2Part1: "La presente declaración de accesibilidad se aplica al sitio web",
                p2Part2: "y excluye las páginas que conducen a enlaces externos.",
            },
            compliment: {
                title: "Situación de cumplimiento",
                introPart1: "Este sitio web es parcialmente conforme con",
                introLinkText: "el RD 1112/2018",
                introPart2: "a causa de las excepciones y de la falta de conformidad de los aspectos que se indican a continuación.",
            },
            noAccesible: {
                title: "Lista de contenido no accesible y explicación del motivo",
                item1: {
                    title: "Uso de listas",
                    desc1: "Criterio 1.3: las listas no se estructuran correctamente, en todas las páginas.",
                    desc2: "Se trata del menú lateral: los grupos con submenú quedan dentro del elemento <ul> sin el elemento <li> correspondiente. La corrección debe hacerse en la librería base de componentes (lib/) y está prevista para una próxima versión.",
                },
                item2: {
                    title: "Formularios y etiquetas",
                    desc1: "Criterio 1.9: no se realiza adecuadamente la asociación explícita entre controles y etiquetas, en 4 páginas.",
                    desc2: "En los campos de formulario de tipo selector (por ejemplo, el campo \"Estado\" del listado de anotaciones), el atributo \"for\" de la etiqueta apunta a un elemento <div role=\"combobox\"> y no a un campo de entrada, porque la librería Material UI (MUI) asigna el identificador al elemento que hace de selector. El validador lo reporta estrictamente como error; el selector dispone igualmente de un nombre accesible correcto para los lectores de pantalla mediante el atributo \"aria-labelledby\".",
                },
                item3: {
                    title: "Múltiples vías de navegación",
                    desc1: "Criterio 2.4: ausencia de un enlace al mapa web y de un buscador en el sitio, en todas las páginas.",
                    desc2: "Nivel de advertencia al no proporcionar ningún método complementario de navegación como un mapa web o una opción de búsqueda.",
                },
            },
            preparacio: {
                title: "Preparación de la presente declaración",
                elaborat: "Esta declaración se ha elaborado mediante autoevaluación realizada por el equipo de desarrollo utilizando la herramienta automatizada: Rastreador Web del Observatorio de Accesibilidad Web.",
                darreraRevisio: "Última revisión: 23/10/2026",
                properaRevisio: "Próxima revisión programada: 23/10/2027",
                norma: "Norma de referencia: UNE-EN 301549:2022, niveles A y AA",
                mostra: "Muestra evaluada: 10 páginas de la aplicación, con los roles de superadministrador y administrador de entidad",
                resultatTitle: "Resultado",
                puntuacioLabel: "Puntuación media del sitio web",
                puntuacioVal: "8,47",
                nivellLabel: "Nivel de adecuación estimado",
                nivellVal: "AA",
                situacioLabel: "Situación de cumplimiento estimada",
                situacioVal: "Parcialmente conforme",
                responsive: "El sitio web está diseñado para su visualización responsive, de manera que se visualiza de forma óptima en dispositivos tableta y móviles.",
            },
            contacte: {
                title: "Observaciones y datos de contacto",
                p1: "El Govern de les Illes Balears pretende continuar mejorando y ofrecer a los ciudadanos el mejor servicio posible. Podéis realizar comunicaciones sobre requisitos de accesibilidad (artículo 10.2.a) del RD 1112/2018, como por ejemplo:",
                li1: "Informar sobre cualquier posible incumplimiento por parte de este sitio web",
                li2: "Transmitir otras dificultades de acceso al contenido",
                li3: "Formular cualquier otra consulta o sugerencia de mejora relativa a la accesibilidad del sitio web",
                p2Part1: "A través del siguiente formulario de",
                p2LinkText: "contacto",
                p2Part2: "o llamando al teléfono 971177140. Puede presentar:",
                li4: "Una queja relativa al cumplimiento de los requisitos del RD 1112/2018, o",
                li5: "Una solicitud de información accesible relativa a:",
                li5a: "Contenidos que están excluidos del ámbito de aplicación del RD 1112/2018 según lo establecido en el artículo 3, apartado 4, o",
                li5b: "Contenidos que están exentos del cumplimiento de los requisitos de accesibilidad por imponer una carga desproporcionada.",
                p4Part1: "A través del siguiente procedimiento:",
                p4LinkText: "Peticiones de información accesible y quejas relativas a la accesibilidad de sitios web y aplicaciones móviles.",
            },
            procediment: {
                title: "Procedimiento de aplicación",
                p1: "El procedimiento de reclamación recogido en el artículo 13 del RD 1112/2018 entró en vigor el 20 de septiembre de 2020.",
                p2: "Si una vez realizada una solicitud de información accesible o una queja, esta ha sido desestimada, no se está de acuerdo con la decisión adoptada, o la respuesta no cumple los requisitos contemplados en el artículo 12.5, la persona interesada podrá iniciar una reclamación. Igualmente, se podrá iniciar una reclamación en el caso de que haya transcurrido el plazo de veinte días hábiles sin haber obtenido respuesta.",
                p3Part1: "La reclamación puede ser presentada a través del procedimiento",
                p3LinkText: "Reclamaciones relativas a la accesibilidad de sitios web y aplicaciones móviles",
            },
            opcional: {
                title: "Contenido opcional",
                mesures: "Medidas de accesibilidad adicionales implementadas: identificación del idioma de la página (atributo lang), que se actualiza cuando el usuario cambia el idioma de la aplicación; estructura de encabezados revisada (se han eliminado encabezados vacíos y corregido los saltos de nivel); estructura de listas corregida en los formularios y en las entradas de primer nivel del menú de navegación (los submenús todavía no, véase el apartado \"Uso de listas\" de la lista de contenido no accesible); añadidas etiquetas a los campos de formulario y a los buscadores que no las tenían; corrección de los bloques de texto de más de 150 caracteres sin marcado de párrafo en los listados.",
                config: "Configuración técnica recomendada: navegadores actualizados (Chrome, Firefox, Edge, Safari en sus dos últimas versiones), resolución mínima de 1280x720 píxeles, y soporte de zoom hasta 200% sin pérdida de contenido o funcionalidad.",
                recursos: "Recursos de interés: Guía de accesibilidad web del W3C (https://www.w3.org/WAI/), lista de herramientas de evaluación de accesibilidad del W3C (https://www.w3.org/WAI/test-evaluate/tools/list/), Observatorio de Accesibilidad Web (OAW) de la Administración General del Estado, herramienta con la que se ha realizado la medición, y el Real Decreto 1112/2018 (https://www.boe.es/eli/es/rd/2018/09/07/1112).",
            },
        },
        home: {
            toolbar: {
                title: 'DISTRIBUCIO',
                subtitle: 'Distribución de anotaciones de registro a los diferentes buzones de los organismos.',
            },
        },
        entitats: {
            grid: {
                title: 'Entidades',
                column: {
                    // Única cabecera que no es un atributo del recurso: es la columna del botón
                    // que abre el listado de permisos. El resto las aporta el backend (_prompt).
                    permisos: 'Permisos',
                },
                adminAllowed: "Administración",
                perm0Allowed: "Admin (Lectura)",
                readAllowed: "Usuarios",
            },
            permis: {
                title: 'Permisos de la entidad',
                grid: {
                    buit: 'Esta entidad no tiene ningún permiso',
                },
                form: {
                    titleCreate: 'Nuevo permiso',
                    titleUpdate: 'Modifica el permiso',
                },
                esborrar: {
                    title: 'Confirmación',
                    confirm: '¿Está seguro de que desea eliminar este permiso?',
                },
                accio: {
                    gestionar: 'Gestiona los permisos',
                    nou: 'Nuevo permiso de entidad',
                    modificar: 'Modifica',
                    esborrar: 'Elimina',
                    guardarOk: 'El permiso se ha guardado correctamente',
                    esborrarOk: 'El permiso se ha eliminado correctamente',
                    error: 'No se ha podido ejecutar la acción',
                },
            },
            form: {
                titleCreate: 'Nueva entidad',
                titleUpdate: 'Modifica entidad',
                // El diálogo de la cuadrícula compone el título con el verbo de la acción ("Crea" o
                // "Modifica") más este nombre de recurso.
                resourceTitle: 'entidad',
                legend: {
                    clar: 'Configuración para el tema claro',
                    oscur: 'Configuración para el tema oscuro',
                },
            },
            accio: {
                new: "Nueva entidad",
                modificar: 'Modifica',
                activar: 'Activa',
                desactivar: 'Desactiva',
                esborrar: 'Elimina',
                crearOk: 'La entidad se ha creado correctamente',
                modificarOk: 'La entidad se ha modificado correctamente',
                esborrarOk: 'La entidad se ha eliminado correctamente',
                activarOk: 'La entidad se ha activado correctamente',
                desactivarOk: 'La entidad se ha desactivado correctamente',
                error: 'No se ha podido ejecutar la acción',
            },
        },
        avisos: {
            grid: {
                title: "Avisos",
            },
            form: {
                titleCreate: 'Nuevo aviso',
                titleUpdate: 'Modifica aviso',
                resourceTitle: 'aviso',
            },
            accio: {
                new: "Nuevo aviso",
                modificar: 'Modifica',
                activar: 'Activa',
                desactivar: 'Desactiva',
                esborrar: 'Elimina',
                crearOk: 'El aviso se ha creado correctamente',
                modificarOk: 'El aviso se ha modificado correctamente',
                esborrarOk: 'El aviso se ha eliminado correctamente',
                activarOk: 'El aviso se ha activado correctamente',
                desactivarOk: 'El aviso se ha desactivado correctamente',
                activarMassiuOk: 'Los avisos seleccionados se han activado correctamente',
                desactivarMassiuOk: 'Los avisos seleccionados se han desactivado correctamente',
                esborrarMassiuOk: 'Los avisos seleccionados se han eliminado correctamente',
                error: 'No se ha podido ejecutar la acción',
            },
        },
        serveis: {
            extingit: "El servicio está marcado como extinguido porque no se ha encontrado en ROLSAC",
            grid: {
                title: "Servicios",
            },
            accio: {
                actualitzarTotsButton: 'Actualiza todos los servicios',
                actualitzar: 'Actualiza el servicio',
                esborrar: 'Borra',
                actualitzarOk: "El servicio se ha actualizado correctamente",
                actualitzarTotsOk: "Todos los servicios se han actualizado correctamente",
                esborrarOk: "El servicio se ha borrado correctamente",
                error: "No se ha podido ejecutar la acción",
                actualitzarTots: {
                    title: "Actualización de servicios",
                    confirmacio: "¿Quiere actualizar los servicios con la información de ROLSAC?",
                    estat: "Estado",
                    total: "Número de servicios totales",
                    processats: "Número de servicios processados",
                    estats: {
                        INICIALITZANT: "Inicializando",
                        ACTUALITZANT: "Actualizando",
                        FINALITZAT: "Finalizado",
                        ERROR: "Error",
                    },
                    close: {
					    check: "¿Está seguro de que desea cerrar esta ventana?",
					    description: "La acción continuará en segundo plano y podrá consultar el resultado más tarde.",
					},
                },
            },
        },
        procediments: {
            extingit: "El procedimiento está marcado como extinguido porque no se ha encontrado en ROLSAC",
            grid: {
                title: "Procedimientos",
            },
            accio: {
                actualitzarTotsButton: "Actualiza todos los procedimientos",
                actualitzar: "Actualiza el procedimiento",
                actualitzarOk: "El procedimiento se ha actualizado correctamente",
                actualitzarTotsOk: "Todos los procedimientos se han actualizado correctamente",
                error: "No se ha podido ejecutar la acción",
                actualitzarTots: {
                    title: "Actualización de procedimientos",
                    confirmacio: "¿Quiere actualizar los procedimientos con la información de ROLSAC?",
                    estat: "Estado",
                    total: "Número de procedimientos totales",
                    processats: "Número de procedimientos processados",
                    estats: {
                        INICIALITZANT: "Inicializando",
                        ACTUALITZANT: "Actualizando",
                        FINALITZAT: "Finalizado",
                        ERROR: "Error",
                    },
                    close: {
					    check: "¿Está seguro de que desea cerrar esta ventana?",
					    description: "La acción continuará en segundo plano y podrá consultar el resultado más tarde.",
					},
                },
            },
        },
        sia: {
            title: 'Procedimientos y servicios',
        },
        contingut: {
            grid: {
                title: "Localizador de contenidos",
                icona: {
                    bustia: "Buzón",
                    registre: "Anotación de registro",
                    unitat: "Unidad organizativa",
                    esborrat: "Eliminado",
                    alerta: "Este registro se ha distribuido con reglas",
                },
            },
            accio: {
                detalls: {
                    label: "Detalles",
                    title: "Detalles del contenido",
                },
                historial: {
                    label: "Histórico de acciones",
                },
            },
            detall: {
                title: "Detalle del elemento",
                camp: {
                    nom: "Nombre",
                    entitat: "Entidad",
                    unitatOrganitzativa: "Unidad organizativa",
                    activa: "Activa",
                    perDefecte: "Por defecto",
                    permisos: "Permisos",
                },
            },
            historial: {
                title: "Histórico de acciones del elemento",
                tab: {
                    accions: "Acciones",
                    moviments: "Movimientos",
                    auditoria: "Auditoría",
                },
                informe: {
                    label: "Informe",
                    ok: "El informe se ha descaregado correctamente",
                },
                detall: {
                    title: "Detalle de la acción",
                    objecte: "Objeto: {{nom}}",
                    params: "Parámetros",
                    accioPare: "Acción padre",
                    moviment: "Movimiento",
                    movimentOrigen: "Origen",
                    movimentDesti: "Destino",
                },
                auditoria: {
                    creacio: "Creación",
                    modificacio: "Última modificación",
                    usuari: "Usuario",
                    data: "Fecha",
                },
            },
        },
        annex: {
            grid: {
                title: 'Localizador de anexos',
                registre: {
                    original: 'original',
                    copia: 'copia {{num}}',
                },
                arxiuEstat: {
                    buitAvis: 'Este anexo no está guardado dentro del Arxiu',
                    firmaInvalida: "Este anexo contiene una firma no válida o no se ha podido validar",
                    esborrany: "Este anexo se encuentra en estado de borrador en el Archivo",
                },
            },
            accio: {
                detalls: 'Detalles del anexo',
                detallsAnotacio: 'Detalles de la anotación',
                concsv: 'Enlace a ConCSV',
                descarregarOriginal: 'Descarga original',
                descarregarImprimible: 'Copia auténtica imprimible',
                previsualitzar: 'Previsualizar',
                guardarDefinitiu: {
                    label: 'Custodia',
                    jaDefinitiu: 'El anexo "{{titol}}" de la anotación {{numero}} ya consta como Definitivo en Distribución',
                    expedientTancat: 'El expediente que contiene el anexo "{{titol}}" de la anotación {{numero}} está cerrado en el archivo',
                    definitiuArxiu: 'El documento anexo "{{titol}}" de la anotación {{numero}} ya estaba como definitivo en el archivo',
                    mogutBackoffice: 'El documento anexo "{{titol}}" de la anotación {{numero}} se ha movido a un expediente de la aplicación de cliente',
                    updated: 'El anexo "{{titol}}" de la anotación {{numero}} se ha marcado como Definitivo',
                    errorUpdate: 'Ha ocurrido un error al crear/modificar en el archivo el anexo "{{titol}}" de la anotación {{numero}}',
                    errorArxiu: 'Error no controlado marcando el anexo "{{titol}}" de la anotación {{numero}} como definitivo',
                    errorFirma: 'Ha habido un error validando la firma del anexo {{titol}} de la anotación {{numero}}',
                    senseFirma: 'Error no controlado con la firma del anexo "{{titol}}" de la anotación {{numero}}',
                },
                guardarDefinitiuMultiple: {
                    label: 'Custodia',
                    duplicat: 'Ya existe una ejecución masiva pendiente de los elementos seleccionados: {{elements}}',
                },
                validarFirmes: {
                    valides: 'Las firmas del anexo son válidas',
                    noValides: 'Las firmas no son válidas',
                    errorValidant: 'Las firmas no se han podido validar',
                    custodiat: 'Anexo custodiado correctamente',
                },
                error: 'No se ha podido ejecutar la acción',
            },
            detall: {
                title: 'Detalles del anexo',
                camp: {
                    dataCaptura: 'Fecha de captura (ENI)',
                    origen: 'Origen (ENI)',
                    ntiElaboracioEstat: 'Estado de elaboración (ENI)',
                    ntiTipusDocument: 'Tipo documental (ENI)',
                    sicresTipusDocument: 'Tipo de documento anexado',
                    localitzacio: 'Localización',
                    observacions: 'Observaciones',
                    fitxerArxiuUuid: 'Identificador dentro del Arxiu',
                    firmaCsv: 'Firma CSV',
                    concsvUrl: 'Enlace a ConCSV',
                    fitxerTipusMime: 'Tipo MIME',
                    validacioFirmaEstat: 'Validación de firma',
                    arxiuEstat: 'Estado en el Arxiu',
                    gestioDocumental: 'Gestión documental',
                    fitxer: 'Fichero',
                    firma: 'Firma',
                    firmes: 'Firmas',
                    firmants: 'Firmantes',
                },
                firmes: {
                    mostrar: 'Muestra firmas',
                    column: {
                        nom: 'Nombre',
                        nif: 'NIF',
                        data: 'Fecha',
                        emissor: 'Emisor',
                        fitxerNom: 'Fichero',
                        csvRegulacio: 'CSV regulación',
                    },
                    data: {
                        nd: 'N/D',
                    },
                    autofirma: {
                        info: 'DISTRIBUCIÓN ha añadido automaticamente esta firma al anexo de la anotación de registro para guardarlo como definitivo al archivo',
                    },
                    tipus: {
                        CSV: 'CSV',
                        XADES_DET: 'XAdES internally detached signature',
                        XADES_ENV: 'XAdES enveloped signature',
                        CADES_DET: 'CAdES detached/explicit signature',
                        CADES_ATT: 'CAdES attached/implicit signature',
                        PADES: 'PAdES',
                        SMIME: 'S/MIME',
                        ODT: 'ODT',
                        OOXML: 'OOXML',
                    },
                },
                gestioDocumental: {
                    identificador: 'Identificador',
                    firmes: 'Firmas',
                    cap: '(ninguna)',
                    column: {
                        tipus: 'Tipo firma',
                        perfil: 'Perfil firma',
                        fitxer: 'Fichero',
                        csvRegulacio: 'CSV regulación',
                        autofirma: 'Firmado por DISTRIBUCIÓN',
                        autofirmaTitle: "DISTRIBUCIÓ ha añadido automáticamente esta firma al anexo de la anotación de registro para guardarlo como definitivo en el Archivo",
                        gesdocFirmaId: 'Gestión documental firma',
                    },
                },
                ntiElaboracioEstat: {
                    ORIGINAL: 'Original',
                    COPIA_ELECT_AUTENTICA_CANVI_FORMAT: 'Copia electrónica auténtica con cambio de formato',
                    COPIA_ELECT_AUTENTICA_PAPER: 'Copia electrónica auténtica de documento papel',
                    COPIA_ELECT_AUTENTICA_PARCIAL: 'Copia electrónica parcial auténtica',
                    ALTRES: 'Otros',
                },
                ntiTipusDocument: {
                    RESOLUCIO: 'Resolución',
                    ACORD: 'Acuerdo',
                    CONTRACTE: 'Contrato',
                    CONVENI: 'Convenio',
                    DECLARACIO: 'Declaración',
                    COMUNICACIO: 'Comunicación',
                    NOTIFICACIO: 'Notificación',
                    PUBLICACIO: 'Publicación',
                    ACUS_REBUT: 'Justificante de recepción',
                    ACTE: 'Acta',
                    CERTIFICAT: 'Certificado',
                    DILIGENCIA: 'Diligéncia',
                    INFORME: 'Informe',
                    SOLICITUD: 'Solicitud',
                    DENUNCIA: 'Denuncia',
                    ALEGACIONS: 'Alegación',
                    RECURSOS: 'Recursos',
                    COMUNICACIO_CIUTADA: 'Comunicación ciudadano',
                    FACTURA: 'Factura',
                    ALTRES_INCAUTATS: 'Otros confiscados',
                    LLEI: 'Ley',
                    MOCIO: 'Moción',
                    INSTRUCCIO: 'Instrucción',
                    CONVOCATORIA: 'Convocatoria',
                    ORDRE_DIA: 'Orden del dia',
                    INFORME_PONENCIA: 'Informe de ponencia',
                    DICTAMEN_COMISSIO: 'Dictamen de comisión',
                    INICIATIVA_LEGISLATIVA: 'Iniciativa legislativa',
                    PREGUNTA: 'Pregunta',
                    INTERPELACIO: 'Interpelación',
                    RESPOSTA: 'Respuesta',
                    PROPOSICIO_NO_LLEI: 'Proposición no de ley',
                    ESQUEMA: 'Enmienda',
                    PROPOSTA_RESOLUCIO: 'Propuesta de resolución',
                    COMPAREIXENSA: 'Comparecencia',
                    SOLICITUD_INFORMACIO: 'Solicitud de información',
                    ESCRIT: 'Escrito',
                    INICIATIVA__LEGISLATIVA: 'Iniciativa legislativa',
                    PETICIO: 'Petición',
                    ALTRES: 'Otros tipo de documentos',
                },
                sicresTipusDocument: {
                    FORM: 'Formulario',
                    FORM_ADJUNT: 'Documento adjunto al formulario',
                    INTERN: 'Fichero técnico interno',
                },
                metaData: {
                    codiProcediment: 'Código de procedimiento',
                    resolucion: 'Resolución',
                    profundidadColor: 'Profundidad color',
                    titol: 'Título',
                    idioma: 'Idioma',
                    descripcio: 'Descripción',
                    appTramitDoc: 'App trámite documento',
                    organ: 'Órgano',
                    origen: 'Origen',
                    estatElaboracio: 'Estado elaboración',
                    tipusDocEni: 'Tipo doc ENI',
                    codiClassificacio: 'Código clasificación',
                    csv: 'Csv',
                    defCsv: 'Def. csv',
                    id: 'Id',
                    idOrigen: 'Id origen',
                    dataInici: 'Fecha inicio',
                    nomFormat: 'Nombre formato',
                    extensioFormat: 'Extensión formato',
                    midaLogica: 'Tamaño lógico',
                    termePuntAcces: 'Término punto acceso',
                    idPuntAcces: 'Id punto acceso',
                    esquemaPuntAcces: 'Esquema punto acceso',
                    suport: 'Soporte',
                    locArxiuCentral: 'Loc. archivo central',
                    arxiuGeneral: 'Archivo general',
                    unitats: 'Unidades',
                    subtipusDoc: 'Subtipo doc.',
                    tipusAsientoRegistral: 'Tipo asiento registral',
                    codiOficinaRegistre: 'Código oficina registro',
                    dataAsientoRegistral: 'Fecha asiento registral',
                    numAsientoRegistral: 'Número asiento registral',
                    tipusFirma: 'Tipo firma',
                    perfilFirma: 'Perfil firma',
                    dataSegellat: 'Fecha sellado',
                    idTramite: 'Id trámite',
                },
                validacioFirmaEstat: {
                    NO_VALIDAT: 'No validado',
                    SENSE_FIRMES: 'Sin firmas',
                    FIRMA_VALIDA: 'Firma válida',
                    FIRMA_INVALIDA: 'Firma inválida',
                    ERROR_VALIDANT: 'Error en la validación',
                },
                action: {
                    validarFirmes: 'Valida firmas',
                    validarICustodiar: 'Valida y custodia',
                    descarregarFirma: 'Descarga firma',
                },
                alert: {
                    esborranys: "Hay {{num}} anexos en estado de borrador en el Archivo",
                    noGodatsAxiu: "Hay {{num}} anexos pendientes de guardar en el Archivo",
                    firmaInvalida: "Hay {{num}} anexos con una firma no válida o con errores en la validación",
                },
            },
        },
        metriques: {
            title: 'Métricas',
            timers: 'Timers',
            accio: {
                importar: 'Importa',
                exportar: 'Exporta',
                error: 'Error',
                errorCarrega: 'No se han podido obtener las métricas',
                errorImportar: 'El fichero seleccionado no contiene métricas válidas',
            },
            llegenda: {
                title: 'Leyenda:',
                pes: 'Peso: Número de ejecuciones x Tiempo medio de una ejecución (ms)',
                tempsMig: 'Tiempo medio de una ejecución (ms)',
                tempsMaxim: 'Tiempo máximo (ms)',
            },
            generics: 'Genéricos',
            execucions: '{{count}} ejecuciones',
            detail: {
                frequencia: 'Frecuencia',
                total: '{{count}} en total',
                durada: 'Duración',
                percentils: 'Percentiles',
                minut1: '1 min',
                minut5: '5 min',
                minut15: '15 min',
                mitjana: 'Media',
                minim: 'Mínimo',
                maxim: 'Máximo',
                desviacio: 'Desv. estándar',
            },
        },
        pendentsArxiu: {
            title: 'Monitor anotaciones pendientes de Archivo',
            tasca: 'Datos de la tarea',
            dataConsulta: 'Fecha consulta',
            threads: 'Número de threads configurado',
            pendents: 'Número de anotaciones pendientes',
            cronInactivitat: "Expresión 'cron' inactividad",
            histograma: 'Histograma',
            refrescar: 'Refresca',
            errorCarrega: 'No se ha podido obtener el histórico de anotaciones pendientes',
            senseDades: 'Todavía no hay datos de la tarea',
            serie: {
                pendents: 'Pendientes',
                processats: 'Procesados',
                errors: 'Errores',
                tempsMitja: 'Tiempo medio (segundos)',
            },
        },
        monitorSistema: {
            title: 'Monitor de sistema',
            tabs: {
                sistema: 'Sistema',
                fils: 'Hilos de ejecución',
                tasques: 'Tareas en segundo plano',
            },
            detail: {
                sistemaOperatiu: 'Sistema operativo',
                arquitectura: 'Arquitectura',
                processadors: 'Procesadores',
                versioJboss: 'Versión de JBoss',
                servidorAplicacions: 'Servidor de aplicaciones',
                jvm: 'JVM',
                versioJdk: 'Versión del JDK',
                dataArrencada: 'Fecha de arranque',
                tempsFuncionant: 'Tiempo funcionando',
                memoriaJvm: 'Máquina virtual de Java',
                memoriaMaxima: 'Memoria máxima de la JVM',
                senseLimit: 'Ilimitada',
                memoriaFisica: 'Memoria física',
                filsActius: 'Hilos activos',
                filsPic: 'Máximo de hilos',
                filsDaemon: 'Hilos daemon',
                filsDeadlock: 'Hilos en deadlock',
                gcExecucions: 'Ejecuciones del GC',
                gcTemps: 'Tiempo de GC (ms)',
                nuclis: 'Núcleos',
                carregaMitjana: 'Carga media',
                carregaCpuSistema: 'Carga de CPU del sistema',
                carregaCpuProces: 'Carga de CPU del proceso',
                discos: 'Disco y CPU',
            },
            accio: {
                refrescar: 'Refresca',
                error: 'Error',
                reiniciar: {
                    label: 'Reinicia tarea',
                    ok: 'La tarea se ha reiniciado correctamente',
                },
                reiniciarTotes: {
                    label: 'Reinicia seleccionadas',
                    ok: 'Las tareas se han reiniciado correctamente',
                },
            },
        },
        excepcio: {
            grid: {
                title: 'Excepciones del sistema',
            },
            detail: {
                title: 'Detalle de la excepción',
                boto: 'Detalle',
            },
        },
        integracio: {
            grid: {
                title: 'Monitor de integraciones',
            },
            pipella: {
                USUARIS: 'Usuarios',
                UNITATS: 'Unidades admin.',
                ARXIU: 'Archivo digital',
                DADESEXT: 'Datos ext.',
                SIGNATURA: 'Signatura',
                VALIDASIG: 'Valida firma',
                GESDOC: 'Gestión documental',
                BUSTIAWS: 'Buzón WS',
                PROCEDIMENT: 'Procedimientos',
                SERVEI: 'Servicios',
                DISTRIBUCIO: 'Distribución',
                BACKOFFICE: 'Aplicación de cliente',
            },
            detail: {
                title: 'Detalle',
                copyTooltip: 'Copia la traza al portapapeles',
            },
            diagnostic: {
                boto: 'Diagnóstico',
                title: 'Diagnóstico de las integraciones',
                entitat: 'Entidad',
                entitatAjuda: 'Los plugins se prueban con la configuración de esta entidad',
                executant: 'Ejecutando la prueba...',
                executa: 'Vuelve a ejecutar la prueba',
                executaTotes: 'Vuelve a ejecutarlas todas',
                mostraTraca: 'Muestra la traza',
                amagaTraca: 'Oculta la traza',
            },
            accio: {
                delete: {
                    ok: "Se han borrado correctamente {{num}} entradas para la integración con código {{codi}}",
                }
            },
        },
        unitatOrganitzativa: {
            grid: {
                title: "Gestión de unidades organizativas",
                dataSinc: "Fecha de sincronización",
                dataDarrerSinc: "Fecha de la última actualización",
            },
            accio: {
                organigrama: {
                    label: "Mostrar árbol de unidades vigentes",
                    title: "Árbol de unidades vigentes",
                },
                descarregarPdf: {
                    label: "Descarga PDF",
                },
                sincronitzar: {
                    label: "Sincroniza",
                    title: "Predicción de sincronización",
                    sincronitzar: "Sincroniza",
                    forzar: "Fuerza sincronización",
                    ok: "Sincronización realizada correctamente",
                    info: {
                        first: 'Primera sincronización',
                        empty: {
                            title: "No hay cambios",
                            label: "Las unidades organizativas están actualizadas",
                            unitat: "No se ha encontrado ninguna unidad vigente con esta unidad superior",
                        },
                        noves: 'NUEVAS',
                        divisions: 'DIVISIONES',
                        fusions: 'FUSIONES',
                        substitucio: 'SUSTITUCIONES',
                        canvi: 'CAMBIOS EN ATRIBUTOS',
                        reglesAfectades: 'REGLAS AFECTADAS POR LA SINCRONIZACIÓN',
                    }
                },
            },
        },
        limitCanviEstat: {
            grid: {
                title: "Límites de cambios de estado",
            },
            form: {
                resourceTitle: "limite de cambio de estado",
            },
            accio: {
                new: "Nuevo límite de cambio de estado",
                modificar: 'Modifica',
                esborrar: 'Borra',
                crearOk: "El nuevo límite de cambio de estado se ha creado correctamente",
                modificarOk: "El límite de cambio de estado se ha modificado correctamente",
                esborrarOk: "El límite de cambio de estado se ha borrado correctamente",
            },
        },
        usuariCanviCodis: {
            title: "Cambio de códigos de usuarios",
            form: {
                mapeig: {
                    ajuda: "Añade todas las entradas que quieras utilizando el formato 'codigo_actual=codigo_nuevo'. Ejemplo: e12345678Z=u123456",
                },
                unifica: {
                    ajuda: "Si el código nuevo ya corresponde a un usuario existente, la línea se omite. Si lo marcas, se unificarán los dos usuarios con este último: los datos del usuario antiguo pasarán al nuevo y también se fusionarán los permisos (el usuario nuevo tendrá los suyos y los del antiguo), los buzones favoritos y el buzón por defecto (si ambos tienen, se mantiene el del nuevo). El usuario antiguo se borra.",
                },
            },
            accio: {
                modificar: 'Modifica',
                error: "No se ha podido hacer el cambio de códigos",
                respostaInesperada: "El servidor no ha devuelto el resultado de esta línea",
                confirmar: {
                    titol: "Cambiar los códigos de usuario",
                    text: "Se cambiará el código de todos los usuarios indicados en todas las tablas de la aplicación (auditoría, permisos, buzones, movimientos y anotaciones) y se borrará el usuario antiguo. Mientras se cambia el código de un usuario, ni el código antiguo ni el nuevo podrán usar la aplicación, y sus ejecuciones masivas pendientes esperarán a que termine. Esta acción no se puede deshacer. ¿Quieres continuar?",
                },
            },
            info: {
                enExecucio: "El proceso puede tardar según el número de registros. No cierres ni refresques la página hasta que termine.",
                progres: "Procesando {{fetes}} de {{total}} líneas ({{percent}} %)",
                enCurs: "En curso: '{{linia}}'",
                sortir: "Hay un cambio de códigos en curso. Si sales, las líneas pendientes no se ejecutarán. ¿Quieres salir igualmente?",
            },
            resultat: {
                title: "Resultado",
                resum: {
                    titol: 'Proceso finalizado en {{durada}}',
                    text: '{{total}} líneas procesadas: {{ok}} cambios correctos, {{errors}} con error y {{omeses}} omitidas. {{registres}} registros modificados en total.',
                },
                canvi: "Para cada cambio correcto se ha sustituido el código antiguo por el nuevo en la auditoría (creado por y modificado por) de todas las tablas, en los permisos, en los buzones por defecto y favoritos, en los movimientos y en las anotaciones; el usuario antiguo se ha eliminado y se ha refrescado la caché de usuarios, entidades y permisos. El código antiguo queda retirado: quien intente entrar con él verá el código nuevo, y la aplicación no lo volverá a crear.",
                unificats: "Como has marcado la unificación, los usuarios nuevos que ya existían han absorbido los datos y los permisos de los usuarios antiguos.",
                senseLinies: "No había ninguna línea que procesar.",
                columna: {
                    linia: 'Línea',
                    canvi: 'Cambio de código',
                    resultat: 'Resultado',
                    durada: 'Duración',
                },
                estat: {
                    OK_sense: "Cambio hecho. El usuario no tenía ningún registro asociado",
                    OK_one: 'Cambio hecho: {{count}} registro actualizado',
                    OK_other: 'Cambio hecho: {{count}} registros actualizados',
                    ERROR: "Se ha producido un error al modificar el código del usuario",
                    FORMAT_INCORRECTE: "El formato no es correcto. El formato debe ser 'codigoAntiguo=codigoNuevo', y los códigos no pueden tener espacios",
                    ANTIC_NO_EXISTEIX: "El usuario a modificar no existe",
                    NOU_EXISTEIX_SALTAT: "El usuario nuevo ya existe: línea omitida (marca la unificación para unir los dos usuarios)",
                    DUPLICAT: "El código actual ya aparece en una línea anterior",
                    CANVI_EN_CURS: "Alguno de los dos usuarios ya tiene un cambio de código en curso: no se ha hecho. Vuelve a intentarlo cuando haya terminado",
                    MASSIVA_EN_CURS: "Alguno de los dos usuarios tiene ejecuciones masivas en curso ({{ids}}): no se ha hecho. Vuelve a intentarlo cuando hayan terminado",
                },
            },
        },
        regla: {
            unitatObsoleta: 'La unidad está obsoleta',
            grid: {
                title: 'Reglas',
                unitatObsoleta: 'La unidad organizativa de filtro ha quedado obsoleta',
                columna: {
                    destinacio: 'Destino',
                    aturar: 'Para',
                    icona: {
                        bustia: 'Buzón',
                        backoffice: 'Aplicación de cliente',
                        unitat: 'Unidad',
                    },
                },
            },
            form: {
                resourceTitle: 'regla',
                legend: {
                    filtre: 'Filtro',
                    accio: 'Acción',
                },
                camp: {
                    procedimentCodiFiltre: {
                        info: 'Introduzca los códigos SIA de procedimiento separados por espacio',
                    },
                    serveiCodiFiltre: {
                        info: 'Introduzca los códigos SIA de servicio separados por espacio',
                    },
                },
                auditoria: {
                    creat: 'Creado el {{data}} por {{usuari}}.',
                    modificat: 'Modificado el {{data}} por {{usuari}}.',
                },
            },
            accio: {
                new: 'Nueva regla',
                modificar: 'Modifica',
                esborrar: 'Borra',
                aplicarManualment: 'Aplica manualmente',
                simular: 'Simula',
                amunt: 'Arriba',
                avall: 'Abajo',
                activar: 'Activa',
                desactivar: 'Desactiva',
                esborrarMassiu: 'Borra',
                crearOk: 'La regla se ha creado correctamente',
                modificarOk: 'La regla se ha modificado correctamente',
                esborrarOk: 'La regla se ha borrado correctamente',
                activarOk: 'La regla se ha activado correctamente',
                desactivarOk: 'La regla se ha desactivado correctamente',
                amuntAvallOk: 'La regla se ha movido correctamente',
                activarMassiuOk: 'Las reglas seleccionadas se han activado correctamente',
                desactivarMassiuOk: 'Las reglas seleccionadas se han desactivado correctamente',
                esborrarMassiuOk: 'Las reglas seleccionadas se han borrado correctamente',
                error: 'Se ha producido un error ejecutando la acción',
                aplicarManualmentOk: 'La regla se ha asignado correctamente a {{count}} anotaciones que se procesarán en segundo plano',
            },
            simulador: {
                title: 'Simulador de reglas',
                avaluarTotes: 'Evaluar todas las reglas',
                senseResultat: 'No se ha aplicado ninguna regla',
                columna: {
                    ordre: 'Orden',
                    descripcio: 'Descripción',
                    regla: 'Regla',
                },
                accio: {
                    BACKOFFICE: 'Se distribuye en la aplicación de cliente',
                    UNITAT: 'Se reenvía a la U.O.',
                    BUSTIA_PER_DEFECTE: 'Se mueve al buzón principal',
                    BUSTIA: 'Se mueve al buzón',
                    LOOP_DETECTED:
                        'Esta regla ya se ha aplicado anteriormente. Se finaliza la ejecución de reglas encadenadas para evitar el bucle infinito',
                    ATURAR_EVALUACIO:
                        'Esta regla está marcada para parar la evaluación de las siguientes. Se finaliza la ejecución de las reglas encadenadas',
                },
            },
            aplicar: {
                title: 'Aplica manualmente',
                confirm:
                    'Con esta acción se asignará la regla a las anotaciones que coincidan con el filtro para que se procesen en segundo plano. ¿Desea continuar?',
                columna: {
                    numero: 'Número',
                    titol: 'Título',
                    data: 'Fecha',
                    unitatOrganitzativa: 'Unidad organizativa',
                    bustia: 'Buzón',
                },
            },
        },
        bustia: {
            title: "Buzón",
            vista: "Cambia de vista",
            grid: {
                title: "Gestión de buzones",
                writeAllowed: "Acceso",
                principal: "principal",
                favorit: "Favorito"
            },
            permisos: {
                readAllowed: "Solo lectura",
                writeAllowed: "Completo",
            },
            accio: {
                new: {
                    label: "Nuevo buzón",
                },
                update: {
                    title: "Modifica buzón",
                },
                moureAnotacions: {
                    title: "Mover las anotaciones de registro del buzón '{{nom}}'",
                    label: "Mueve anotaciones",
                    ok: "Las anotaciones se han movido correctamente",
                },
                perDefecte: {
                    label: "Marca como principal",
                    ok: "El buzón se ha marcado como principal",
                },
                activar: {
                    label: "Activa",
                    ok: "El buzón se ha activado correctamente",
                },
                desactivar: {
                    label: "Desactiva",
                    title: "Seleccionar otro buzón principal",
                    ok: "El buzón se ha desactivado correctamente",
                },
                usuarisBustia: {
                    label: "Usuarios",
                    ok: "El documento se ha descargado correctamente",
                },
                usersPermis: {
                    label: 'Permisos por usuario...',
                    title: "Permisos por usuario del buzón '{{nom}}'",
                    grid: {
                        codi: 'Código',
                        nom: 'Nombre',
                        hasUsuariPermission: '¿Por usuario?',
                        rols: 'Roles',
                    }
                },
            },
        },
        config: {
            title: "Propiedades de configuración",
            accio: {
                sync: {
                    label: "Sincroniza con JBoss",
                    ok: "Sincronización realizada correctamente",
                },
            }
        },
        backoffice: {
            title: "Aplicaciones de cliente",
            form: {
                resourceTitle: "aplicación de cliente",
                codi: "Código para identificar con qué aplicación de cliente se ha distribuido la anotación",
                url: "Clave del fichero de propiedades correspondiente a la URL para la conexión con formato ${clau.fitxer.propietats.url} o URL directamente",
                usuari: "Clave del fichero de propiedades correspondiente al nombre de usuario para la conexión con formato ${clau.fitxer.propietats.usuari} o usuario directamente",
                contrasenya: "Clave del fichero de propiedades correspondiente a la contraseña para la conexión con formato ${clau.fitxer.propietats.contrasenya} o contraseña directamente",
            },
            accio: {
                new: {
                    label: "Nueva aplicación de cliente",
                },
                prova: {
                    title: "Prueba de comunicación",
                    label: "Prueba",
                    helperText: "Notifica una lista de anotaciones vacía para probar la comunicación.",
                }
            }
        },
        massiva: {
            title: "Ejecuciones masivas globales",
            refresh: "Actualizar cada {{segons}}s.",
            accio: {
                detail: {
                    label: "Detalle",
                    title: "Contenido",
                },
                play: {
                    label: "Reanuda",
                    ok: "La acción se ha reanudado correctamente",
                },
                pause: {
                    label: "Pausa",
                    ok: "La acción se ha pausado correctamente",
                },
                cancel: {
                    label: "Cancela",
                    ok: "La acción se ha cancelado correctamente",
                },
                download: {
                    label: "Descarga",
                    notFound: "Documento no disponible",
                    ok: "Documento descargado correctamente",
                }
            }
        },
        registre: {
            title: "Anotaciones de registro",
            remitentEmpty: "Remitente vacío",
            arxiu: {
                identificador: "Identificador del archivo",
                nom: "Nombre",
                serieDocumental: "Serie documental",
                eniVersio: "Versión",
                eniIdentificador: "Identificador",
                eniOrgans: "Órganos",
                eniDataObertura: "Fecha de apertura",
                eniClassificacio: "Clasificación",
                eniEstat: "Estado",
                estat: {
                    OBERT: "Abierto",
                    TANCAT: "Cerrado",
                    INDEX_REMISSIO: "Índice por remisión cerrado",
                },
            },
            detail: {
                coneixement: 'Para conocimiento',
                tramit: "Para tramitar",
                unitatAdmin: {
                    ENTRADA: "Órgano destino",
                    SORTIDA: "Órgano origen",
                }
            },
            dades: {
                title: "Datos del registro",
                success: "Los datos se han actualizado correctamente",
            },
            grid: {
                avisos: "Avisos",
                procesEstat: "Estado",
                agafatPer: "Asignado a",
                remitent: "Remitente",
                isCopia: "Registro actual",
                bustiaActiva: "El buzón está inactivo",
                backProcesData: "Fecha de procesamiento",
                backRebutjData: "Fecha de rechazo",
                backErrorData: "Fecha del error",
                darrerMoviment: {
                    createdDate: "Fecha de puesta en buzón",
                    createdBy: "Procesada por",
                },
            },
            estat: {
                regla: "La anotación está pendiente de una regla sin regla, es necesario reprocesarla",
                maxReintents: "Se han realizado {{num}} intentos de un máximo de {{max}}",
            },
            avisos: {
                sobreescriure: "Marcada para sobrescribir",
                enviatPerEmail: "Enviada por correo electrónico",
                documentacio: {
                    _1: "Documentación adjunta en soporte PAPEL (u otros soportes)",
                    _2: "Documentación adjunta digitalizada y complementariamente en papel",
                    _3: "Documentación adjunta digitalizada",
                },
                estatEsborrany: "La anotación tiene anexos en estado de borrador en el Archivo",
                alerta: "Este registro se ha distribuido con reglas",
                procesError: {
                    ARXIU_PENDENT: "Error al guardar la anotación de registro en el Archivo",
                    REGLA_PENDENT: "Error al aplicar la regla de distribución",
                    BACK_PENDENT: "Error al enviar la anotación a la aplicación de cliente",
                    BACK_ERROR: "Procesada en la aplicación de cliente con errores",
                    default: "Anotación con error",
                },
                pendentExecucioMassiva: "Incluida en una acción masiva pendiente de ejecución",
            },
            accio: {
                classifica: {
                    label: "Clasifíca...",
                    title: "Clasificación de la anotación de registro",
                    warning: "La clasificación de una anotación de registro puede desencadenar la ejecución de reglas, lo que puede provocar que la anotación desaparezca del buzón actual.",
                    ok: {
                        PROCEDIMENT: "La anotación de registro '{{numero}}' se ha clasificado correctamente dentro del procedimiento '{{sia}}'",
                        SERVEI: "La anotación de registro '{{numero}}' se ha clasificado correctamente dentro del servicio '{{sia}}'",
                    },
                },
                email: {
                    label: "Envía por correo electrónico...",
                    title: "Envía por correo electrónico",
                    titleMassive: "Enviar por correo electrónico {{num}} anotaciones",
                    ok: "L'anotació \"{{numero}}\" s'ha enviat correctament",
                    form: {
                        vistaMoviments: "El envío por correo electrónico se realizará de los registros diferentes a partir de la selección de movimientos",
                        destinatari: "Introduïu els destinataris separats per coma o espai",
                    }
                },
                reenviar: {
                    label: "Reenvía...",
                    title: "Reenvía",
                    titleMassive: "Reenviar {{num}} anotaciones",
                    ok: "La anotación \"{{numero}}\" se ha reenviado correctamente",
                },
                marcarProcessada: {
                    label: "Marca como procesada...",
                    title: "Marca como procesada",
                    titleMassive: "Marcar como procesadas {{num}} anotaciones",
                    ok: "La anotación \"{{numero}}\" se ha marcado como procesada",
                },
                marcarPendent: {
                    label: "Marca como pendiente...",
                    title: "Marca como pendiente",
                    titleMassive: "Marcar como pendientes {{num}} anotaciones",
                    ok: "La anotación \"{{numero}}\" se ha marcado como pendiente",
                },
                tornarProcessar: {
                    label: "Volver a procesar...",
                    title: "Volver a procesar",
                    titleMassive: "Volver a procesar {{num}} anotaciones",
                },
                justificant: {
                    label: "Justificante",
                    ok: "El justificante se ha descargado correctamente",
                },
                sobreescriure: {
                    label: "Marca para sobrescribir...",
                    title: "Marca para sobrescribir",
                    titleMassive: "Marcar para sobrescribir {{num}} anotaciones",
                    ok: "La anotación con número \"{{numero}}\" se ha marcado para sobrescribir correctamente",
                },
                reenviarBackoffice: {
                    label: "Reintenta el envío a la aplicación de cliente",
                    titleMassive: "Reintentar el envío a la aplicación de cliente de {{num}} anotaciones",
                    ok: "La anotación \"{{numero}}\" se ha procesado correctamente",
                },
                descargaMassiva: {
                    label: "Descarga justificante y anexos...",
                    titleMassive: "Exportar el contenido de las {{num}} anotaciones seleccionadas",
                },
                export: {
                    ODS: "Exporta ODS",
                    CSV: "Exporta CSV",
                    ok: "Las anotaciones se han exportado a {{format}} correctamente",
                },
                enviaMarca: {
                    destinatari: "Introduze los destinatarios separados por coma o por espacio",
                    label: "Enviar y marcar como procesadas...",
                    titleMassive: "Enviar por correo electrónico y marcar como procesadas {{num}} anotaciones",
                },
                descargaOriginal: {
                    label: "Versión original del justificante y anexos",
                    ok: "La versión original del justificante y anexos se ha descargado correctamente",
                },
                descargaAutentica: {
                    label: "Copia auténtica imprimible",
                    ok: "La copia auténtica imprimible se ha descargado correctamente",
                },
                reservar: {
                    label: "Bloquea",
                    ok: "La anotación {{numero}} se ha bloqueado correctamente",
                },
                alliberar: {
                    label: "Libera",
                    ok: "La anotación {{numero}} se ha liberado correctamente",
                },
                assignar: {
                    label: "Asigna...",
                    reassignaLabel: "Reasigna...",
                    title: "Asignación de la anotación de registro a un usuario",
                    ok: "La anotación {{numero}} se ha asignado correctamente",
                },
                processarAnnexos: {
                    label: "Procesar el guardado de anexos",
                    ok: "El guardado en el Archivo se ha procesado correctamente",
                },
            },
        },
        alerta: {
            label: "Listado de alertas",
            title: "Listado de alertas",
            accio: {
                llegida: {
                    label: "Leída",
                    ok: "La alerta se ha marcado como leída",
                    confirm: {
                        message: "¿Está seguro de que desea marcar la alerta como leída?"
                    }
                }
            }
        },
        vistaMoviments: {
            title: "Vista de movimientos",
            grid: {
                enviatPerEmail: "Enviada vía email",
                bustiaInactiva: "El buzón está inactivo",
            },
        },
        metadada: {
            title: "Metadatos",
            accio: {
                new: {
                    label: "Nuevo metadato",
                    ok: "El metadato se ha creado correctamente",
                },
                update: {
                    ok: "El metadato se ha modificado correctamente",
                },
                delete: {
                    ok: "El metadato se ha eliminado correctamente",
                },
                activar: {
                    label: "Activa",
                    ok: "El metadato se ha activado correctamente",
                },
                desactivar: {
                    label: "Desactiva",
                    ok: "El metadato se ha desactivado correctamente",
                },
            },
        },
        domini: {
            title: "Dominios",
            accio: {
                cache: {
                    label: "Vacia caché",
                    title: "Vacia la caché de los dominios",
                    ok: "La caché se ha vaciado correctamente",
                },
                new: {
                    label: "Añade dominio",
                    ok: "El dominio se ha creado correctamente",
                },
                update: {
                    ok: "El dominio se ha modificado correctamente",
                },
                delete: {
                    ok: "El dominio se ha eliminado correctamente",
                },
            },
        },
    },
    component: {
        Offline: {
            message: 'No se ha podido conectar con el servidor',
            retry: 'Reinténtalo',
        },
        UserProfile: {
            perfil: 'Mi perfil',
            seccioDades: 'Datos',
            seccioConfig: 'Configuración',
            rols: 'Roles',
            entitatPerDefecte: 'Entidad por defecto',
            bustiaPerDefecte: 'Buzón por defecto',
            interficieUsuari: {
                // Etiqueta de l'opció buida: sense valor mana la propietat del sistema.
                perDefecte: 'Por defecto del sistema',
            },
            tema: {
                label: 'Tema',
                clar: 'Claro',
                obscur: 'Oscuro',
                dracula: 'Dracula',
                sistema: 'Sistema',
                fils: 'Hilos de ejecución',
            },
            estilMenu: {
                label: 'Estilo del menú',
                tema: 'Tema',
                temaInvertit: 'Tema invertido',
                peu: 'Fijo',
            },
        },
        EntitatRolSelector: {
            rol: {
                DIS_SUPER: 'Superusuario',
                DIS_ADMIN: 'Administrador Entidades',
                DIS_ADMIN_LECTURA: 'Admin (Lectura)',
                tothom: 'Usuario',
            },
        },
        AclPermissionManager: {
            title: "Permisos",
            resourceTitle: "permiso",
        },
        MassiveActionSelector: {
            options: "Opciones",
            all: "Seleccionarlo todo",
            clear: "Limpiar la selección",
        },
        RegistreEstat: {
            processadaPer: "Procesada por",
        },
        ProcesEstatLegend: {
            title: "Leyenda de los estados del proceso de las anotaciones de registro",
            tanca: "Cierra",
            estat: {
                ARXIU_PENDENT: {
                    label: "Pendiente de guardar anexos",
                    info: "Se ha recibido la anotación de registro y se encuentra pendiente de guardar los anexos en el Arxiu. En este punto no se tiene la información de las firmas.",
                },
                REGLA_PENDENT: {
                    label: "Pendiente de procesar regla",
                    info: "La anotación está pendiente de que se procese la regla que reenvía o procesa la anotación del registro",
                },
                BUSTIA_PENDENT: {
                    label: "Pendiente del usuario",
                    info: "La anotación está pendiente del procesamiento por parte del usuario",
                },
                BUSTIA_PROCESSADA: {
                    label: "Procesada en el buzón",
                    info: "La anotación ha sido procesada por el usuario",
                },
                BACK_PENDENT: {
                    label: "Pendiente de comunicar a la aplicación de cliente",
                    info: "La anotación está pendiente de comunicar a la aplicación de cliente de Distribución",
                },
                BACK_COMUNICADA: {
                    label: "Comunicada a la aplicación de cliente",
                    info: "La anotación se ha comunicado a la aplicación de cliente y está pendiente de que la aplicación de cliente la reciba y procese. El cambio de estado ya depende de la aplicación de cliente",
                },
                BACK_REBUDA: {
                    label: "Recibida en la aplicación de cliente",
                    info: "La anotación ha sido recibida por la aplicación de cliente de Distribución",
                },
                BACK_PROCESSADA: {
                    label: "Procesada por la aplicación de cliente",
                    info: "La anotación ha sido procesada por la aplicación de cliente de Distribución",
                },
                BACK_REBUTJADA: {
                    label: "Rechazada por la aplicación de cliente",
                    info: "La anotación ha sido procesada y rechazada por la aplicación de cliente de Distribución",
                },
                BACK_ERROR: {
                    label: "Procesada en la aplicación de cliente con errores",
                    info: "La anotación ha sido procesada con error por la aplicación de cliente de Distribución",
                },
            },
        },
        CommentDialog: {
            title: "Comentarios del contenido: {{name}}",
            label: "Comentarios",
            envia: "Envía",
        },
        RecordNavigation: {
            prev: "Anterior",
            next: "Siguiente",
            error: "No se ha podido cargar el registro",
        },
        RegistreSelector:{
            title: "Anotaciones seleccionadas",
        },
        RegistreReenviar: {
            quickfilter: "Buzón destino",
            favoritfilter: "Mostrar solo buzones favoritos",
            busties: "Buzones seleccionados",
            todosContinguts: "Cuando solo se envía para conocimiento, es necesario dejar una copia en el buzón actual",
            grid: {
                userCodi: "Código de usuario",
                userNom: "Nombre de usuario",
                empty: "Sin permisos",
            },
            coneixement: {
                marcar: "Añade a conocimiento",
                desmarcar: "Quita de conocimiento",
            },
            favorit: {
                marcar: "Añade a favoritos",
                desmarcar: "Quita de favoritos",
            },
        },
        RegistreDetail: {
            error: "El procesamiento automático de esta anotación ha producido errores",
            avancar: "Avanzar página al reenviar",
            titles: {
                representant: "Representante",
                original: "Original",
                justificant: "Justificante",
                obligatori: "Datos obligatorios",
                opcional: "Datos opcionales",
                seguiment: "Datos de seguimiento",
            },
            tabs: {
                resum: "Resumen",
                info: "Información de registro",
                interessats: "Interesados",
                annexos: "Anexos",
                arxiu: "Info. del archivo",
                procesBack: "Procesamiento de la aplicación de cliente",
                procesAuto: "Procesamiento automático",
                dades: "Datos",
                copia: "Copias",
            }
        },
        BustiaObsoleta: {
            unitat: "La unidad está obsoleta",
            title: "La unidad de este buzón está obsoleta",
            alert: "La unidad: {{unitat}} del buzón: {{bustia}}",
            newUnitats: "Nuevas unidades",
            afectedBusties: "Otros buzones afectados",
        },
        TreeView: {
            expandAll: "Expandir todo",
            collapseAll: "Contraer todo",
        },
        UserLastConection: {
            lastConnection: "Fecha y hora de la última conexión del usuario",
            darreraConnexio: "Última conexión:",
        },
        DownloadManuals: {
            manual: "Manual de usuario",
            manualAdmin: "Manual de administrador",
        },
        Sitemap: {
            title: "Mapa del sitio web",
            subtitle: "Acceso directo a todas las secciones principales de la aplicación.",
        }
    },
};

export default translationEs;
