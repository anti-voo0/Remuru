package net.time4j.engine;

import java.util.Locale;

/* JADX INFO: compiled from: FlagElement.java */
/* JADX INFO: loaded from: classes7.dex */
public enum c0 implements q<Boolean> {
    LEAP_SECOND,
    DAYLIGHT_SAVING;

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(p pVar, p pVar2) {
        boolean zO = pVar.o(this);
        if (zO == pVar2.o(this)) {
            return 0;
        }
        return zO ? 1 : -1;
    }

    @Override // net.time4j.engine.q
    public String S(Locale locale) {
        return name();
    }

    @Override // net.time4j.engine.q
    public /* bridge */ /* synthetic */ Boolean Y0() {
        return Boolean.FALSE;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    public Boolean a() {
        return Boolean.TRUE;
    }

    public Boolean d() {
        return Boolean.FALSE;
    }

    @Override // net.time4j.engine.q
    public Class<Boolean> getType() {
        return Boolean.class;
    }

    @Override // net.time4j.engine.q
    public char l() {
        return (char) 0;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return false;
    }

    @Override // net.time4j.engine.q
    public boolean x() {
        return false;
    }

    @Override // net.time4j.engine.q
    public /* bridge */ /* synthetic */ Boolean y0() {
        return Boolean.TRUE;
    }
}