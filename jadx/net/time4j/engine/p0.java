package net.time4j.engine;

import java.util.Locale;

/* JADX INFO: compiled from: ValidationElement.java */
/* JADX INFO: loaded from: classes7.dex */
public enum p0 implements q<String> {
    ERROR_MESSAGE;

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
    public /* bridge */ /* synthetic */ String Y0() {
        return "";
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    public String a() {
        return String.valueOf((char) 65535);
    }

    public String d() {
        return "";
    }

    @Override // net.time4j.engine.q
    public Class<String> getType() {
        return String.class;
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
    public String y0() {
        return String.valueOf((char) 65535);
    }
}