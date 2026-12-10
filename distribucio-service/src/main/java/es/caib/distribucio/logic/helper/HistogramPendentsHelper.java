/**
 * 
 */
package es.caib.distribucio.logic.helper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

import es.caib.distribucio.logic.intf.dto.HistogramPendentsEntryDto;
import es.caib.distribucio.logic.intf.model.PendentsArxiuResource;

/**
 * Mètodes per a la gestió d'integracions.
 * 
 * @author Limit Tecnologies <limit@limit.es>
 */
@Component
public class HistogramPendentsHelper {
	
	public static final int MAX_HISTOGRAM = 60;

	private List<HistogramPendentsEntryDto> histogram = new ArrayList<HistogramPendentsEntryDto>();
	
	/**
	 * Only for tests
	 */
	HistogramPendentsHelper(){

//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 5, 8500, 1200, 1800, 900));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 3, 2, 0, 6200, 800, 1400, 700));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 3, 5, 9200, 1500, 2200, 1100));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 1, 0, 3800, 600, 900, 400));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 3, 4, 10500, 2000, 2500, 1300));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 2, 5, 15800, 3200, 4100, 1800));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 3, 7200, 900, 1600, 800));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 5, 14500, 2800, 3500, 1500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 10, 2, 0, 4500, 500, 1000, 600));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 3, 5, 5300, 700, 1200, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 1, 0, 4100, 600, 1100, 400));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 3, 15, 18000, 3500, 4800, 2200));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 2, 5, 6800, 1000, 1500, 700));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 3, 5600, 800, 1200, 600));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 5, 16500, 3000, 4200, 1900));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 3, 2, 0, 4900, 700, 1000, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 3, 5, 6100, 900, 1300, 600));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 1, 0, 3700, 500, 800, 400));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 3, 4, 8200, 1300, 1800, 900));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 2, 5, 14200, 2600, 3800, 1700));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 3, 9700, 1800, 2400, 1100));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 5, 5200, 700, 1200, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 10, 2, 0, 3900, 500, 800, 400));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 3, 5, 7500, 1200, 1800, 800));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 1, 0, 15800, 3000, 4200, 1900));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 3, 15, 12500, 2200, 3100, 1400));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 2, 5, 4800, 600, 1000, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 3, 18500, 3800, 4900, 2100));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 5, 5600, 800, 1200, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 3, 2, 0, 4300, 500, 900, 400));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 3, 5, 6900, 1100, 1600, 700));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 1, 0, 5200, 800, 1200, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 3, 4, 15500, 3000, 4000, 1800));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 2, 5, 4700, 600, 900, 400));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 3, 6100, 900, 1400, 600));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 5, 8200, 1300, 1900, 800));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 10, 2, 0, 17200, 3500, 4500, 2000));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 3, 5, 5500, 700, 1100, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 1, 0, 4300, 600, 900, 400));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 3, 15, 9200, 1500, 2300, 1000));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 2, 5, 5800, 800, 1300, 600));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 3, 7100, 1100, 1700, 700));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 5, 4900, 600, 900, 400));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 3, 2, 0, 6300, 900, 1500, 600));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 3, 5, 7800, 1300, 1900, 800));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 1, 0, 4600, 600, 1000, 400));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 3, 4, 11200, 2100, 2800, 1200));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 2, 5, 5900, 800, 1300, 600));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 3, 6800, 1000, 1600, 700));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 5, 9300, 1600, 2200, 1000));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 10, 2, 0, 5100, 700, 1100, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 3, 5, 7400, 1200, 1800, 800));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 1, 0, 4800, 700, 1100, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 3, 15, 13500, 2500, 3400, 1500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 2, 5, 6200, 900, 1400, 600));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 3, 8100, 1400, 2000, 900));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 2, 3, 5, 5700, 800, 1200, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 3, 2, 0, 6500, 900, 1500, 700));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 3, 5, 7600, 1200, 1800, 800));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 1, 1, 0, 5300, 800, 1200, 500));
//		histogram.add(new HistogramPendentsEntryDto(new Date(), 0, 3, 4, 8800, 1500, 2100, 900));

	}
	
	
	public List<HistogramPendentsEntryDto> getAll() {
		return this.histogram;
	}

	/** Còpia de l'històric (de més antiga a més recent) segura davant de modificacions concurrents: les entrades
	 * es modifiquen des dels fils de processament i se n'afegeixen des de la tasca en segon pla. */
	synchronized public List<PendentsArxiuResource.Entrada> getSnapshot() {
		List<PendentsArxiuResource.Entrada> entrades = new ArrayList<PendentsArxiuResource.Entrada>(this.histogram.size());
		for (HistogramPendentsEntryDto item : this.histogram) {
			PendentsArxiuResource.Entrada entrada = new PendentsArxiuResource.Entrada();
			entrada.setData(item.getData());
			entrada.setPendentArxiu(item.getPendentArxiu());
			entrada.setProcessats(item.getProcessats());
			entrada.setErrors(item.getErrors());
			entrada.setTempsMitjaMs(item.getProcessTimeAverage());
            entrada.setTempsFirmaMitja(item.getProcessTimeFirma());
            entrada.setTempsValidacioMitja(item.getProcessTimeValidacio());
            entrada.setTempsDesatMitja(item.getProcessTimeDesat());
			entrades.add(entrada);
		}
		return entrades;
	}

	/** This method shoult to be called from WorkerThread when there is an error. */
	synchronized public void addHistogramError() {
		if (!this.histogram.isEmpty()){
			HistogramPendentsEntryDto lastOne = this.histogram.get(this.histogram.size()-1);
			lastOne.increaseErrorCounter();
		}
			
	}
	
	/** This method shoult to be called from WorkerThread when an annex has been saven into arxiu. */
	synchronized public void addHistogramProcessat(float tempsProcessament) {
		if (!this.histogram.isEmpty()) {			
			HistogramPendentsEntryDto entry = this.histogram.get(histogram.size()-1);
			if (entry.getProcessats() > 0) {
				entry.setProcessTimeAverage((entry.getProcessTimeAverage() * entry.getProcessats() + tempsProcessament) / (entry.getProcessats() + 1));
			} else {
				entry.setProcessTimeAverage(tempsProcessament);
			}
			entry.increaseProcessatsCounter();
		}
	}

    /** @see #addHistogramProcessat **/
    synchronized public void addHistogramProcessat(
            float tempsProcessament,
            float tempsFirma,
            float tempsValidacio,
            float tempsDesat) {
        if (!this.histogram.isEmpty()) {
            HistogramPendentsEntryDto entry = this.histogram.get(histogram.size()-1);
            if (entry.getProcessats() > 0) {
                entry.setProcessTimeAverage((entry.getProcessTimeAverage() * entry.getProcessats() + tempsProcessament) / (entry.getProcessats() + 1));
                entry.setProcessTimeFirma((entry.getProcessTimeFirma() * entry.getProcessats() + tempsFirma) / (entry.getProcessats() + 1));
                entry.setProcessTimeValidacio((entry.getProcessTimeValidacio() * entry.getProcessats() + tempsValidacio) / (entry.getProcessats() + 1));
                entry.setProcessTimeDesat((entry.getProcessTimeDesat() * entry.getProcessats() + tempsDesat) / (entry.getProcessats() + 1));
            } else {
                entry.setProcessTimeAverage(tempsProcessament);
                entry.setProcessTimeFirma(tempsFirma);
                entry.setProcessTimeValidacio(tempsValidacio);
                entry.setProcessTimeDesat(tempsDesat);
            }
            entry.increaseProcessatsCounter();
        }
    }
	
	
	synchronized public void addNewEntryToHistogram(int pendentArxiu) {

		HistogramPendentsEntryDto entry = new HistogramPendentsEntryDto();
		entry.setData(new Date());
		entry.setPendentArxiu(pendentArxiu);
		if (histogram.size() > MAX_HISTOGRAM)
			histogram.remove(0);
		histogram.add(entry);
	}

}
