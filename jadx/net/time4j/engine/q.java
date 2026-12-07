package net.time4j.engine;

import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: compiled from: ChronoElement.java */
/* JADX INFO: loaded from: classes7.dex */
public interface q<V> extends Comparator<p> {
    /* JADX INFO: renamed from: F0 */
    int compare(p pVar, p pVar2);

    String S(Locale locale);

    V Y0();

    boolean Z0();

    Class<V> getType();

    char l();

    String name();

    boolean s0();

    boolean x();

    V y0();
}