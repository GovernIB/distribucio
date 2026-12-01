package es.caib.distribucio.logic.intf.model;

import es.caib.distribucio.logic.intf.base.annotation.ResourceAccessConstraint;
import es.caib.distribucio.logic.intf.base.annotation.ResourceArtifact;
import es.caib.distribucio.logic.intf.base.annotation.ResourceConfig;
import es.caib.distribucio.logic.intf.base.annotation.ResourceField;
import es.caib.distribucio.logic.intf.base.model.MassiveForm;
import es.caib.distribucio.logic.intf.base.model.ResourceArtifactType;
import es.caib.distribucio.logic.intf.base.model.ResourceReference;
import es.caib.distribucio.logic.intf.base.permission.PermissionEnum;
import es.caib.distribucio.logic.intf.dto.*;
import es.caib.distribucio.logic.intf.registre.FileNameOption;
import es.caib.distribucio.logic.intf.resourcevalidation.EmailValid;
import es.caib.distribucio.logic.intf.config.BaseConfig;
import es.caib.distribucio.logic.intf.registre.RegistreProcesEstatEnum;
import es.caib.distribucio.logic.intf.registre.RegistreProcesEstatSistraEnum;
import es.caib.distribucio.logic.intf.registre.RegistreTipusEnum;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import org.springframework.data.annotation.Transient;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.*;

/**
 * Informació d'una bústia.
 *
 * @author Límit Tecnologies
 */
@Getter
@Setter
@NoArgsConstructor
@FieldNameConstants
@ResourceConfig(
        descriptionField = ContingutResource.Fields.nom,
        quickFilterFields = {ContingutResource.Fields.nom},
        accessConstraints = {
                @ResourceAccessConstraint(
                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                        roles = {BaseConfig.ROLE_ADMIN_LECTURA, BaseConfig.ROLE_USER},
                        grantedPermissions = {PermissionEnum.READ}
                ),
                @ResourceAccessConstraint(
                        type = ResourceAccessConstraint.ResourceAccessConstraintType.CUSTOM,
                        roles = {BaseConfig.ROLE_USER},
                        grantedPermissions = {PermissionEnum.WRITE}
                ),
                @ResourceAccessConstraint(
                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                        roles = {BaseConfig.ROLE_ADMIN},
                        grantedPermissions = {PermissionEnum.READ, PermissionEnum.WRITE}
                )
        },
        artifacts = {
                @ResourceArtifact(
                        type = ResourceArtifactType.FILTER,
                        code = RegistreResource.FILTER_CODE,
                        formClass = RegistreResource.FormFilter.class),
                @ResourceArtifact(
                        type = ResourceArtifactType.PERSPECTIVE,
                        code = RegistreResource.PERSPECTIVE_DARRER_MOVIMENT_CODE),
                @ResourceArtifact(
                        type = ResourceArtifactType.PERSPECTIVE,
                        code = RegistreResource.PERSPECTIVE_ARXIU_DETALL_CODE),
                @ResourceArtifact(
                        type = ResourceArtifactType.PERSPECTIVE,
                        code = RegistreResource.PERSPECTIVE_VISTA_MOVIMENTS_CODE),
                @ResourceArtifact(
                        type = ResourceArtifactType.PERSPECTIVE,
                        code = ContingutResource.PERSPECTIVE_COMMENT_NUM_CODE),
                @ResourceArtifact(
                        type = ResourceArtifactType.PERSPECTIVE,
                        code = RegistreResource.PERSPECTIVE_DETAIL_INFO_CODE),
                @ResourceArtifact(
                        type = ResourceArtifactType.PERSPECTIVE,
                        code = RegistreResource.PERSPECTIVE_ENVIAT_EMAIL_CODE),
                @ResourceArtifact(
                        type = ResourceArtifactType.REPORT,
                        code = RegistreResource.REPORT_INFORME_LOGS_CODE,
                        requiresId = true),
                @ResourceArtifact(
                        type = ResourceArtifactType.REPORT,
                        code = RegistreResource.REPORT_JUSTIFICANT_CODE,
                        requiresId = true),
                @ResourceArtifact(
                        type = ResourceArtifactType.REPORT,
                        code = RegistreResource.REPORT_DESCARREGAR_DOC_CODE,
                        requiresId = true,
                        formClass = RegistreResource.DescarregarDoc.class),
                @ResourceArtifact(
                        type = ResourceArtifactType.REPORT,
                        code = RegistreResource.REPORT_EXPORT_CODE,
                        formClass = MassiveForm.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = {BaseConfig.ROLE_ADMIN, BaseConfig.ROLE_ADMIN_LECTURA, BaseConfig.ROLE_USER},
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_CLASSIFICAR_CODE,
                        formClass = RegistreResource.ClassificarForm.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = {BaseConfig.ROLE_ADMIN, BaseConfig.ROLE_USER},
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_ENVIAR_EMAIL_CODE,
                        formClass = RegistreResource.EnviarEmailForm.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = {BaseConfig.ROLE_ADMIN, BaseConfig.ROLE_USER},
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_REENVIAR_CODE,
                        formClass = RegistreResource.ReenviarForm.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = {BaseConfig.ROLE_ADMIN, BaseConfig.ROLE_USER},
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_MARCAR_PROCESSADA_CODE,
                        formClass = RegistreResource.MarcarForm.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = {BaseConfig.ROLE_ADMIN, BaseConfig.ROLE_USER},
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_MARCAR_PENDENT_CODE,
                        formClass = RegistreResource.MarcarForm.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = {BaseConfig.ROLE_ADMIN, BaseConfig.ROLE_USER},
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_TORNAR_PROCESSAR_CODE,
                        formClass = RegistreResource.MassiveWarningForm.class
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_UPDATE_DADES_CODE,
                        requiresId = true,
                        formClass = RegistreResource.DadaForm.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = {BaseConfig.ROLE_ADMIN, BaseConfig.ROLE_ADMIN_LECTURA, BaseConfig.ROLE_USER}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_MARCAR_SOBREESCRIURE_CODE,
                        formClass = MassiveForm.class
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_DESCARREGAR_MASSIU_CODE,
                        formClass = RegistreResource.DescarregarMassiu.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = {BaseConfig.ROLE_ADMIN, BaseConfig.ROLE_ADMIN_LECTURA, BaseConfig.ROLE_USER},
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_REENVIAR_BACKOFFICE_CODE,
                        formClass = MassiveForm.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = {BaseConfig.ROLE_ADMIN, BaseConfig.ROLE_USER},
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_ENVIAR_MARCAR_CODE,
                        formClass = RegistreResource.EnviarMarcarForm.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = {BaseConfig.ROLE_ADMIN, BaseConfig.ROLE_USER},
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_RESERVAR_CODE,
                        requiresId = true,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.CUSTOM,
                                        roles = { BaseConfig.ROLE_USER },
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_ALLIBERAR_CODE,
                        requiresId = true,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.CUSTOM,
                                        roles = { BaseConfig.ROLE_USER },
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_ASSIGNAR_CODE,
                        requiresId = true,
                        formClass = RegistreResource.AssignarForm.class,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.CUSTOM,
                                        roles = { BaseConfig.ROLE_USER },
                                        grantedPermissions = {PermissionEnum.WRITE}
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_PROCESSAR_ANNEXOS_CODE,
                        requiresId = true,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = { BaseConfig.ROLE_ADMIN }
                                ),
                        }
                ),
                @ResourceArtifact(
                        type = ResourceArtifactType.ACTION,
                        code = RegistreResource.ACTION_ANOTACIO_NUM_CODE,
                        accessConstraints = {
                                @ResourceAccessConstraint(
                                        type = ResourceAccessConstraint.ResourceAccessConstraintType.ROLE,
                                        roles = { BaseConfig.ROLE_USER }
                                ),
                        }
                ),
        }
)
public class RegistreResource extends ContingutResource {

    public static final String FILTER_CODE = "FILTER";
    public static final String PERSPECTIVE_DARRER_MOVIMENT_CODE = "DARRER_MOVIMENT";
    public static final String PERSPECTIVE_ARXIU_DETALL_CODE = "ARXIU_DETALL";
    public static final String PERSPECTIVE_VISTA_MOVIMENTS_CODE = "VISTA_MOVIMENTS";
    public static final String PERSPECTIVE_DETAIL_INFO_CODE = "DETAIL_INFO";
    public static final String PERSPECTIVE_ENVIAT_EMAIL_CODE = "ENVIAT_EMAIL";

    public static final String REPORT_INFORME_LOGS_CODE = "INFORME_LOGS";
    public static final String REPORT_JUSTIFICANT_CODE = "JUSTIFICANT";
    public static final String REPORT_DESCARREGAR_DOC_CODE = "DESCARREGAR_DOC";
    public static final String REPORT_EXPORT_CODE = "EXPORT";

    public static final String ACTION_CLASSIFICAR_CODE = "CLASSIFICAR";
    public static final String ACTION_ENVIAR_EMAIL_CODE = "ENVIAR_EMAIL";
    public static final String ACTION_REENVIAR_CODE = "REENVIAR";
    public static final String ACTION_MARCAR_PROCESSADA_CODE = "MARCAR_PROCESSADA";
    public static final String ACTION_MARCAR_PENDENT_CODE = "MARCAR_PENDENT";
    public static final String ACTION_TORNAR_PROCESSAR_CODE = "TORNAR_PROCESSAR";
    public static final String ACTION_UPDATE_DADES_CODE = "UPDATE_DADES";
    public static final String ACTION_MARCAR_SOBREESCRIURE_CODE = "MARCAR_SOBREESCRIURE";
    public static final String ACTION_DESCARREGAR_MASSIU_CODE = "DESCARREGAR_MASSIU";
    public static final String ACTION_REENVIAR_BACKOFFICE_CODE = "REENVIAR_BACKOFFICE";
    public static final String ACTION_ENVIAR_MARCAR_CODE = "ENVIAR_MARCAR";
    public static final String ACTION_RESERVAR_CODE = "RESERVAR";
    public static final String ACTION_ALLIBERAR_CODE = "ALLIBERAR";
    public static final String ACTION_ASSIGNAR_CODE = "ASSIGNAR";
    public static final String ACTION_PROCESSAR_ANNEXOS_CODE = "PROCESSAR_ANNEXOS";
    public static final String ACTION_ANOTACIO_NUM_CODE = "ANOTACIO_NUM";

    private RegistreTipusEnum registreTipus;
    private String numero;
    private Date data;
    private String identificador;
    private String extracte;
//    private String procedimentCodi;
//    private String serveiCodi;
    private String siaCodi;
    private String referencia;
    private String expedientNumero;
    private String expedientArxiuUuid;
    private String numeroOrigen;
    private String transportNumero;
    private String usuariContacte;
    private String observacions;
    private String exposa;
    private String solicita;
    private String motiuRebuig;
    private Date procesData;
    private RegistreProcesEstatEnum procesEstat;
    /** Indica si l'anotació de registre està pendent de processament (true) o processada (false). */
    private Boolean pendent;
    private Date dataOrigen;
    private RegistreProcesEstatSistraEnum procesEstatSistra;
    private String identificadorTramitSistra;
    private String identificadorProcedimentSistra;
    private String procesError;
    private int procesIntents;
    // Date when regla change state of anotacio to RegistreProcesEstatEnum.BACK_PENDENT
    private Date backPendentData;
    // Date when backoffice called BackofficeIntegracioWsService.canviEstat(RegistreProcesEstatEnum.BACK_REBUDA) method
    private Date backRebudaData;
    // Date when change state of anotacio to RegistreProcesEstatEnum.BACK_COMUNICADA
    private Date backComunicadaData;
    // Date when backoffice called BackofficeIntegracioWsService.canviEstat(RegistreProcesEstatEnum.BACK_PROCESADA) or (RegistreProcesEstatEnum.BACK_REBUTJADA) or (RegistreProcesEstatEnum.BACK_ERROR) method
    private Date backProcesRebutjErrorData;
    private String backObservacions;
    // Date when distribucio will retry to send anotacio to backoffice
    private Date backRetryEnviarData;

    private Boolean presencial;

    private boolean justificantDescarregat;

    private String justificantArxiuUuid;
    private Boolean llegida;
    private Date dataTancament;
    private Boolean arxiuTancat;
    private Boolean arxiuTancatError;
    /** Com que es pot reenviar un registre a una altra bústia amb el mateix número de registre es posa el número de còpia per distingir-los. */
    private Integer numeroCopia;
    private boolean enviatPerEmail;

    private boolean reactivat;

    private boolean sobreescriure;

    /** Conté el recompte del número d'annexos en estat esborrany */
    private int annexosEstatEsborrany;

    @Transient private Boolean potModificar;

    @Transient private int numInteressats;
    @Transient private int numAnnexos;
    @Transient private int numDada;
    @Transient private int numCopies;
    @Transient private Boolean siaExtingit;

    @Transient private RegistreProcesEstatSimpleEnumDto procesEstatSimple;
    @Transient private boolean reintentsEsgotat;
    @Transient private boolean bustiaActiva;
    @Transient private int maxReintents;
    @Transient private ArxiuDetallDto arxiuDetall;
    @Transient private String arxiuError;

//    @Transient private ResourceReference<ProcedimentResource, Long> procediment;
//    @Transient private ResourceReference<ServeiResource, Long> servei;
    @Transient private ResourceReference<SiaResource, Long> sia;
    @Transient private RegistreClassificarTipusEnum tipusSia;

    @Transient private List<String> enviamentsPerEmail = new ArrayList<>();

    private ResourceReference<RegistreAnnexResource, Long>  justificant;
//    private List<ResourceReference<RegistreInteressatResource, Long>> interessats = new ArrayList<>();
    @Transient private String interessatsString;
//    private List<ResourceReference<RegistreAnnexEntity>> annexos = new ArrayList<>();
    private ResourceReference<ReglaResource, Long> regla;
    protected ResourceReference<UsuariResource, String> agafatPer;
//    protected Set<ResourceReference<DadaResourceEntity, String>> dades;

    private String unitatAdministrativaCodi;
    private String unitatAdministrativaDescripcio;


    /** Codi del backoffice que ha processat l'anotació, s'informa a partir de la Regla.codiBackoffice */
    private String backCodi;

//    private String entitatCodi;
//    private String entitatDescripcio;

    private String oficinaCodi;
    private String oficinaDescripcio;

    private String llibreCodi;
    private String llibreDescripcio;

    private String assumpteTipusCodi;
    private String assumpteTipusDescripcio;

    private String assumpteCodi;
    private String assumpteDescripcio;

    private String idiomaCodi;
    private String idiomaDescripcio;

    private String transportTipusCodi;
    private String transportTipusDescripcio;

    private String documentacioFisicaCodi;
    private String documentacioFisicaDescripcio;

    private String oficinaOrigenCodi;
    private String oficinaOrigenDescripcio;

    private String tramitCodi;
    private String tramitNom;

    private String usuariCodi;
    private String usuariNom;

    private String aplicacioCodi;
    private String aplicacioVersio;

    @Getter
    @Setter
    public static class FormFilter implements Serializable {
        private String numero;
        private String titol;
        private String numeroOrigen;
        /** Les opcions surten de UsuariLlistatResource: UsuariResource només retorna l'usuari actual. */
        private ResourceReference<UsuariLlistatResource, String> remitent;
        private String interessat;
        private Date dataRecepcioInici;
        private Date dataRecepcioFi;
        private ResourceReference<UnitatOrganitzativaResource, Long> unitatOrganitzativa;
        private ResourceReference<BustiaResource, Long> bustia;
        private boolean inactives;
        private boolean enviatPerEmail;
        private RegistreTipusDocFisicaEnumDto documentacio;
        private boolean ambEsborranys;
        private boolean annexosInterns;
        private ResourceReference<BackofficeResource, Long> backoffice;
        private RegistreProcesEstatSimpleEnumDto estat = RegistreProcesEstatSimpleEnumDto.PENDENT;
        private RegistreProcesEstatEnum procesEstat;
        private boolean ambErrors;
        private boolean sobreescriure;
        private RegistreNombreAnnexesEnumDto nombreAnnexes;
//        private ResourceReference<ProcedimentResource, Long> procediment;
//        private ResourceReference<ServeiResource, Long> servei;
        private ResourceReference<SiaResource, Long> sia;
        private boolean reintents;
    }

    @Getter
    @Setter
//    @RegistreClassificarValid
    @FieldNameConstants
    public static class ClassificarForm extends MassiveForm {
//        @NotNull
//        private RegistreClassificarTipusEnum tipus = RegistreClassificarTipusEnum.PROCEDIMENT;
//        private ResourceReference<ProcedimentResource, Long> procediment;
//        private ResourceReference<ServeiResource, Long> servei;
        @NotNull private ResourceReference<SiaResource, Long> sia;

        private Long bustiaId;
    }

    @Getter
    @Setter
    @FieldNameConstants
    public static class EnviarEmailForm extends MassiveForm {
        @NotNull
        @EmailValid
        private String destinatari;
        private String motiu;
        private boolean vistaMoviments = false;
    }

    @Getter
    @Setter
    @FieldNameConstants
    public static class ReenviarForm extends MassiveWarningForm {
        private boolean bustiaEntitatDisabled = true;
        private boolean favoritaActiva = true;
        private boolean coneixementActiva = true;
        private boolean permisActiva = true;
        private boolean assignarActiva = true;

        @ResourceField(enumType = true)
        private String user;
        private Map<Long, String> assignar = new HashMap<>();
        private Map<Long, String> comentaris = new HashMap<>();

        @NotNull
        private boolean ambCopia;
        private String comentari;

        @NotNull
        @NotEmpty
        private List<Long> busties = new ArrayList<>();
        private List<Long> coneixement = new ArrayList<>();

        private boolean vistaMoviments = false;
        private Long destiLogic;
    }

    @Getter
    @Setter
    @FieldNameConstants
    public static class MarcarForm extends MassiveForm {
        @NotBlank
        private String motiu;
    }

    @Getter
    @Setter
    @FieldNameConstants
    public static class MassiveWarningForm extends MassiveForm {
        private Map<Long, String> warning;
    }

    @Getter
    @Setter
    @FieldNameConstants
    public static class DadaForm implements Serializable {
        private Map<Long, List<Object>> dades;

        @ResourceField(enumType = true)
        private String domini;
    }

    @Getter
    @Setter
    @FieldNameConstants
    public static class DescarregarDoc implements Serializable {
        private boolean imprimible;
    }

    @Getter
    @Setter
    @FieldNameConstants
    public static class DescarregarMassiu implements Serializable {

        @NotEmpty
        @ResourceField(onChangeActive = true)
        private List<Long> ids;
        private boolean massive;

        private boolean estructuraCarpetes;
        private boolean versioImprimible;
        @NotNull
        private FileNameOption nomDocument = FileNameOption.ORIGINAL;

        private boolean disabled;
        private List<String> info;
        private List<String> errors;
    }

    @Getter
    @Setter
    @FieldNameConstants
    public static class EnviarMarcarForm extends MassiveWarningForm {
        @NotNull
        @EmailValid
        private String destinatari;
        @NotBlank
        private String motiu;
    }

    @Getter
    @Setter
    @FieldNameConstants
    public static class AssignarForm implements Serializable {
        @NotNull @ResourceField(enumType = true)
        private String usuari;
        private String motiu;
    }

}
