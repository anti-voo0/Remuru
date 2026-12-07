package net.time4j;

import java.lang.Comparable;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PrecisionElement.java */
/* JADX INFO: loaded from: classes7.dex */
class o0<U extends Comparable<U>> implements net.time4j.engine.q<U> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final net.time4j.engine.q<j> f114164d = new o0(j.class, j.HOURS, j.NANOS);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final net.time4j.engine.q<TimeUnit> f114165e = new o0(TimeUnit.class, TimeUnit.DAYS, TimeUnit.NANOSECONDS);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<U> f114166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient U f114167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient U f114168c;

    private o0(Class<U> cls, U u10, U u11) {
        this.f114166a = cls;
        this.f114167b = u10;
        this.f114168c = u11;
    }

    private Object g() {
        return this.f114166a == j.class ? f114164d : f114165e;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
        Comparable comparable = (Comparable) pVar.v(this);
        Comparable comparable2 = (Comparable) pVar2.v(this);
        return this.f114166a == j.class ? comparable.compareTo(comparable2) : comparable2.compareTo(comparable);
    }

    @Override // net.time4j.engine.q
    public String S(Locale locale) {
        return "PRECISION";
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return true;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public U y0() {
        return this.f114168c;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public U Y0() {
        return this.f114167b;
    }

    @Override // net.time4j.engine.q
    public Class<U> getType() {
        return this.f114166a;
    }

    @Override // net.time4j.engine.q
    public char l() {
        return (char) 0;
    }

    @Override // net.time4j.engine.q
    public String name() {
        return "PRECISION";
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return false;
    }

    @Override // net.time4j.engine.q
    public boolean x() {
        return false;
    }
}