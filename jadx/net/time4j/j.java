package net.time4j;

import net.time4j.engine.n0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ClockUnit.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class j implements y {
    private static final /* synthetic */ j[] $VALUES;
    private static final long[] FACTORS;
    public static final j HOURS;
    public static final j MICROS;
    public static final j MILLIS;
    public static final j MINUTES;
    public static final j NANOS;
    public static final j SECONDS;

    /* JADX INFO: compiled from: ClockUnit.java */
    enum a extends j {
        a(String str, int i10) {
            super(str, i10);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return 3600.0d;
        }

        @Override // net.time4j.z
        public char l() {
            return 'H';
        }
    }

    static {
        a aVar = new a("HOURS", 0);
        HOURS = aVar;
        j jVar = new j("MINUTES", 1) { // from class: net.time4j.j.b
            @Override // net.time4j.engine.w
            public double getLength() {
                return 60.0d;
            }

            @Override // net.time4j.z
            public char l() {
                return 'M';
            }
        };
        MINUTES = jVar;
        j jVar2 = new j("SECONDS", 2) { // from class: net.time4j.j.c
            @Override // net.time4j.engine.w
            public double getLength() {
                return 1.0d;
            }

            @Override // net.time4j.z
            public char l() {
                return 'S';
            }
        };
        SECONDS = jVar2;
        j jVar3 = new j("MILLIS", 3) { // from class: net.time4j.j.d
            @Override // net.time4j.engine.w
            public double getLength() {
                return 0.001d;
            }

            @Override // net.time4j.z
            public char l() {
                return '3';
            }
        };
        MILLIS = jVar3;
        j jVar4 = new j("MICROS", 4) { // from class: net.time4j.j.e
            @Override // net.time4j.engine.w
            public double getLength() {
                return 1.0E-6d;
            }

            @Override // net.time4j.z
            public char l() {
                return '6';
            }
        };
        MICROS = jVar4;
        j jVar5 = new j("NANOS", 5) { // from class: net.time4j.j.f
            @Override // net.time4j.engine.w
            public double getLength() {
                return 1.0E-9d;
            }

            @Override // net.time4j.z
            public char l() {
                return '9';
            }
        };
        NANOS = jVar5;
        $VALUES = new j[]{aVar, jVar, jVar2, jVar3, jVar4, jVar5};
        FACTORS = new long[]{1, 60, 3600, 3600000, 3600000000L, 3600000000000L};
    }

    private j(String str, int i10) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }

    public <T extends net.time4j.engine.m0<? super j, T>> long a(T t10, T t11) {
        return t10.U(t11, this);
    }

    public long b(long j10, j jVar) {
        if (j10 == 0) {
            return 0L;
        }
        int iOrdinal = ordinal();
        int iOrdinal2 = jVar.ordinal();
        if (iOrdinal == iOrdinal2) {
            return j10;
        }
        if (iOrdinal > iOrdinal2) {
            long[] jArr = FACTORS;
            return net.time4j.base.c.i(j10, jArr[iOrdinal] / jArr[iOrdinal2]);
        }
        long[] jArr2 = FACTORS;
        return j10 / (jArr2[iOrdinal2] / jArr2[iOrdinal]);
    }

    public long c(net.time4j.engine.n0<? extends j> n0Var) {
        long jK = 0;
        if (n0Var.isEmpty()) {
            return 0L;
        }
        j jVar = null;
        for (int size = n0Var.f().size() - 1; size >= 0; size--) {
            n0.a<? extends j> aVar = n0Var.f().get(size);
            j jVarB = aVar.b();
            if (jVar == null) {
                jK = aVar.a();
                jVar = jVarB;
            } else {
                jK = net.time4j.base.c.f(jK, jVar.b(aVar.a(), jVarB));
            }
        }
        if (n0Var.d()) {
            jK = net.time4j.base.c.k(jK);
        }
        return b(jK, jVar);
    }

    public net.time4j.engine.f0<j> d() {
        return i.c(this);
    }

    public net.time4j.engine.f0<j> e() {
        return i.d(this);
    }

    public net.time4j.engine.f0<j> f() {
        return i.e(this);
    }

    @Override // net.time4j.engine.w
    public boolean o() {
        return false;
    }

    j(String str, int i10, a aVar) {
    }
}