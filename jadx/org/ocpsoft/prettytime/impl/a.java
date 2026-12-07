package org.ocpsoft.prettytime.impl;

import org.ocpsoft.prettytime.Duration;
import org.ocpsoft.prettytime.TimeUnit;

/* JADX INFO: compiled from: DurationImpl.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements Duration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f117936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f117937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeUnit f117938c;

    @Override // org.ocpsoft.prettytime.Duration
    public TimeUnit a() {
        return this.f117938c;
    }

    @Override // org.ocpsoft.prettytime.Duration
    public boolean b() {
        return !e();
    }

    @Override // org.ocpsoft.prettytime.Duration
    public long c() {
        return this.f117937b;
    }

    @Override // org.ocpsoft.prettytime.Duration
    public long d(int i10) {
        long jAbs = Math.abs(f());
        return (c() == 0 || Math.abs((((double) c()) / ((double) a().a())) * 100.0d) <= ((double) i10)) ? jAbs : jAbs + 1;
    }

    @Override // org.ocpsoft.prettytime.Duration
    public boolean e() {
        return f() < 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f117937b != aVar.f117937b || this.f117936a != aVar.f117936a) {
            return false;
        }
        TimeUnit timeUnit = this.f117938c;
        if (timeUnit == null) {
            if (aVar.f117938c != null) {
                return false;
            }
        } else if (!timeUnit.equals(aVar.f117938c)) {
            return false;
        }
        return true;
    }

    @Override // org.ocpsoft.prettytime.Duration
    public long f() {
        return this.f117936a;
    }

    public void g(long j10) {
        this.f117937b = j10;
    }

    public void h(long j10) {
        this.f117936a = j10;
    }

    public int hashCode() {
        long j10 = this.f117937b;
        long j11 = this.f117936a;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) + 31) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        TimeUnit timeUnit = this.f117938c;
        return i10 + (timeUnit == null ? 0 : timeUnit.hashCode());
    }

    public void i(TimeUnit timeUnit) {
        this.f117938c = timeUnit;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DurationImpl [");
        sb2.append(this.f117936a);
        sb2.append(" ");
        sb2.append(this.f117938c);
        sb2.append(", delta=");
        return android.support.v4.media.session.b.a(sb2, this.f117937b, "]");
    }
}