package net.time4j.format;

/* JADX INFO: compiled from: DisplayMode.java */
/* JADX INFO: loaded from: classes7.dex */
public enum e implements net.time4j.engine.z {
    FULL(0),
    LONG(1),
    MEDIUM(2),
    SHORT(3);

    private static e[] ENUMS = values();
    private final transient int style;

    e(int i10) {
        this.style = i10;
    }

    public static e b(int i10) {
        for (e eVar : ENUMS) {
            if (eVar.style == i10) {
                return eVar;
            }
        }
        throw new UnsupportedOperationException(android.support.v4.media.a.a("Unknown format style: ", i10));
    }

    @Override // net.time4j.engine.z
    public int a() {
        return this.style;
    }
}