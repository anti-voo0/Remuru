package io.reactivex.schedulers;

import java.util.concurrent.TimeUnit;
import pb.f;

/* JADX INFO: compiled from: Timed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final T f103580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f103581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f103582c;

    public d(@f T t10, long j10, @f TimeUnit timeUnit) {
        this.f103580a = t10;
        this.f103581b = j10;
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        this.f103582c = timeUnit;
    }

    public long a() {
        return this.f103581b;
    }

    public long b(@f TimeUnit timeUnit) {
        return timeUnit.convert(this.f103581b, this.f103582c);
    }

    @f
    public TimeUnit c() {
        return this.f103582c;
    }

    @f
    public T d() {
        return this.f103580a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (io.reactivex.internal.functions.b.c(this.f103580a, dVar.f103580a) && this.f103581b == dVar.f103581b && io.reactivex.internal.functions.b.c(this.f103582c, dVar.f103582c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        T t10 = this.f103580a;
        int iHashCode = t10 != null ? t10.hashCode() : 0;
        long j10 = this.f103581b;
        return this.f103582c.hashCode() + (((iHashCode * 31) + ((int) (j10 ^ (j10 >>> 31)))) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Timed[time=");
        sb2.append(this.f103581b);
        sb2.append(", unit=");
        sb2.append(this.f103582c);
        sb2.append(", value=");
        return androidx.camera.core.impl.d.a(sb2, this.f103580a, "]");
    }
}