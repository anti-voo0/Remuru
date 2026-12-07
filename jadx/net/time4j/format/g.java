package net.time4j.format;

/* JADX INFO: compiled from: Leniency.java */
/* JADX INFO: loaded from: classes7.dex */
public enum g {
    STRICT,
    SMART,
    LAX;

    public boolean a() {
        return this == LAX;
    }

    public boolean b() {
        return this == SMART;
    }

    public boolean c() {
        return this == STRICT;
    }
}