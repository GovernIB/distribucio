package es.caib.distribucio.plugin.utils;

import java.util.EnumMap;

public final class TempsAccioCollector {

    public enum Seccio { VALIDACIO, FIRMA, DESAT }

    private static final ThreadLocal<EnumMap<Seccio, Long>> TL =
            ThreadLocal.withInitial(() -> new EnumMap<>(Seccio.class));

    private TempsAccioCollector() {}

    public static void init() {
        TL.get();
    }

    public static void clear() {
        TL.remove();
    }

    public static void add(Seccio seccio, long ms) {
        if (ms > 0) {
            TL.get().merge(seccio, ms, Long::sum);
        }
    }

    public static long get(Seccio seccio) {
        return TL.get().getOrDefault(seccio, 0L);
    }
}