package org.ocpsoft.prettytime.impl;

import org.ocpsoft.prettytime.TimeUnit;
import org.ocpsoft.prettytime.units.JustNow;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ResourcesTimeUnit implements TimeUnit {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f117934a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f117935b = 1;

    @Override // org.ocpsoft.prettytime.TimeUnit
    public long a() {
        return this.f117935b;
    }

    @Override // org.ocpsoft.prettytime.TimeUnit
    public long b() {
        return this.f117934a;
    }

    @Override // org.ocpsoft.prettytime.TimeUnit
    public boolean c() {
        return !(this instanceof JustNow);
    }

    protected String d() {
        return "org.ocpsoft.prettytime.i18n.Resources";
    }

    protected abstract String e();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResourcesTimeUnit resourcesTimeUnit = (ResourcesTimeUnit) obj;
        return this.f117934a == resourcesTimeUnit.f117934a && this.f117935b == resourcesTimeUnit.f117935b;
    }

    public void f(long j10) {
        this.f117934a = j10;
    }

    public void g(long j10) {
        this.f117935b = j10;
    }

    public int hashCode() {
        long j10 = this.f117934a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) + 31) * 31;
        long j11 = this.f117935b;
        return i10 + ((int) ((j11 >>> 32) ^ j11));
    }

    public String toString() {
        return e();
    }
}