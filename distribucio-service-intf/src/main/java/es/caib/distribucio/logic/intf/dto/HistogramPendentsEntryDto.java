package es.caib.distribucio.logic.intf.dto;

import java.util.Date;

public class HistogramPendentsEntryDto {
	
	private Date data;
	private int pendentArxiu;
	private int processats = 0;
	private int errors = 0;
	private float processTimeAverage = 0;
    private float processTimeFirma;
    private float processTimeValidacio;
    private float processTimeDesat;
	
	
	public HistogramPendentsEntryDto() {
	}
	/**
	 * Use only for tests
	 */
	public HistogramPendentsEntryDto(
			Date data,
			int pendentArxiu,
			int processats,
			int errors,
			float processTimeAverage,
            float processTimeFirma,
            float processTimeValidacio,
            float processTimeDesat) {
		super();
		this.data = data;
		this.pendentArxiu = pendentArxiu;
		this.errors = errors;
		this.processats = processats;
		this.processTimeAverage = processTimeAverage;
        this.processTimeFirma = processTimeFirma;
        this.processTimeValidacio = processTimeValidacio;
        this.processTimeDesat = processTimeDesat;
	}
	
	public Date getData() {
		return data;
	}
	public int getPendentArxiu() {
		return pendentArxiu;
	}
	public int getErrors() {
		return errors;
	}
	public int getProcessats() {
		return processats;
	}
	public float getProcessTimeAverage() {
		return processTimeAverage;
	}
    public float getProcessTimeFirma() {
        return processTimeFirma;
    }
    public float getProcessTimeValidacio() {
        return processTimeValidacio;
    }
    public float getProcessTimeDesat() {
        return processTimeDesat;
    }
	public void setData(Date data) {
		this.data = data;
	}
	public void setPendentArxiu(int pendentArxiu) {
		this.pendentArxiu = pendentArxiu;
	}
	
	public void increaseErrorCounter() {
		this.errors++;
	}
	public void increaseProcessatsCounter() {
		this.processats++;
	}
	public void setProcessTimeAverage(float processTimeAverage) {
		this.processTimeAverage = processTimeAverage;
	}
    public void setProcessTimeFirma(float processTimeFirma) {
        this.processTimeFirma = processTimeFirma;
    }
    public void setProcessTimeValidacio(float processTimeValidacio) {
        this.processTimeValidacio = processTimeValidacio;
    }
    public void setProcessTimeDesat(float processTimeDesat) {
        this.processTimeDesat = processTimeDesat;
    }
//	@Override
//	public String toString() {
//		return "data="+ data+ ", pendentArxiu="+ pendentArxiu + "errors="+ errors + ", processats="+ processats + ", processTimeAverage="+ processTimeAverage;
//	}

	
	
}