package net.time4j;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import net.time4j.engine.n0;

/* JADX INFO: compiled from: ClockNormalizer.java */
/* JADX INFO: loaded from: classes7.dex */
final class i implements net.time4j.engine.f0<j> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f113973c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f113974d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f113975e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<j, i> f113976f = a(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<j, i> f113977g = a(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<j, i> f113978h = a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f113979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f113980b;

    /* JADX INFO: compiled from: ClockNormalizer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113981a;

        static {
            int[] iArr = new int[j.values().length];
            f113981a = iArr;
            try {
                iArr[j.HOURS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113981a[j.MINUTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113981a[j.SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113981a[j.MILLIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113981a[j.MICROS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private i(j jVar, int i10) {
        this.f113979a = jVar;
        this.f113980b = i10;
    }

    private static Map<j, i> a(int i10) {
        EnumMap enumMap = new EnumMap(j.class);
        for (j jVar : j.values()) {
            enumMap.put(jVar, new i(jVar, i10));
        }
        return Collections.unmodifiableMap(enumMap);
    }

    static i c(j jVar) {
        i iVar = f113976f.get(jVar);
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalArgumentException(jVar.name());
    }

    static i d(j jVar) {
        i iVar = f113978h.get(jVar);
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalArgumentException(jVar.name());
    }

    static i e(j jVar) {
        i iVar = f113977g.get(jVar);
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalArgumentException(jVar.name());
    }

    @Override // net.time4j.engine.f0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p<j> g(net.time4j.engine.n0<? extends j> n0Var) {
        long j10;
        int i10 = this.f113980b;
        if (i10 == 0) {
            return p.Y(this.f113979a.c(n0Var), this.f113979a);
        }
        if (i10 == 1) {
            ArrayList arrayList = new ArrayList();
            for (n0.a aVar : n0Var.f()) {
                j jVar = (j) aVar.b();
                if (jVar.compareTo(this.f113979a) <= 0) {
                    arrayList.add(n0.a.c(aVar.a(), jVar));
                }
            }
            return arrayList.isEmpty() ? p.f0() : new p<>(arrayList, n0Var.d());
        }
        if (i10 != 2) {
            throw new UnsupportedOperationException("Unknown mode: " + this.f113980b);
        }
        boolean zD = n0Var.d();
        p pVarS0 = p.f0().s0(n0Var);
        if (zD) {
            pVarS0 = pVarS0.l();
        }
        p<j> pVarF0 = pVarS0.F0(p.f114182q);
        int i11 = a.f113981a[this.f113979a.ordinal()];
        if (i11 == 1 || i11 == 2) {
            j10 = 30;
        } else {
            if (i11 != 3 && i11 != 4 && i11 != 5) {
                return pVarF0;
            }
            j10 = 500;
        }
        j jVar2 = j.values()[this.f113979a.ordinal() + 1];
        pVarF0.getClass();
        if (pVarF0.e(jVar2) >= j10) {
            pVarF0 = pVarF0.r0(1L, this.f113979a).F0(p.f114182q);
        }
        p pVarF02 = pVarF0.F0(this.f113979a.f());
        return zD ? pVarF02.X(-1) : pVarF02;
    }
}