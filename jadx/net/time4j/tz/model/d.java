package net.time4j.tz.model;

import net.time4j.l0;
import net.time4j.m;
import net.time4j.m0;

/* JADX INFO: compiled from: DaylightSavingRule.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient long f114356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient m0 f114357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient i f114358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f114359d;

    protected d(int i10, i iVar, int i11) {
        if (iVar == null) {
            throw new NullPointerException("Missing offset indicator.");
        }
        if (i11 != Integer.MAX_VALUE && (i11 < -64800 || i11 > 64800)) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("DST out of range: ", i11));
        }
        if (i10 == 86400) {
            this.f114356a = 0L;
            this.f114357b = m0.c1();
        } else {
            m mVarQ1 = m0.d1().q1(i10, net.time4j.j.SECONDS);
            this.f114356a = mVarQ1.a();
            this.f114357b = mVarQ1.b();
        }
        this.f114358c = iVar;
        this.f114359d = i11 == Integer.MAX_VALUE ? 0 : i11;
    }

    protected String a() {
        net.time4j.format.c cVar = (net.time4j.format.c) getClass().getAnnotation(net.time4j.format.c.class);
        if (cVar != null) {
            return cVar.value();
        }
        throw new IllegalStateException("Cannot find calendar type annotation: " + getClass());
    }

    public abstract l0 b(int i10);

    protected final long c() {
        return this.f114356a;
    }

    public final i d() {
        return this.f114358c;
    }

    public final int e() {
        return this.f114359d;
    }

    public final m0 f() {
        return this.f114357b;
    }

    int g() {
        return 0;
    }

    protected abstract int h(long j10);

    protected abstract int i(net.time4j.base.a aVar);
}