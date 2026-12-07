package net.time4j.engine;

import java.io.Serializable;

/* JADX INFO: compiled from: CalendarDays.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements Comparable<i>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f113476a = new i(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f113477b = new i(1);
    private final long days;

    private i(long j10) {
        this.days = j10;
    }

    public static i b(h hVar, h hVar2) {
        return i(net.time4j.base.c.m(hVar2.d(), hVar.d()));
    }

    public static i i(long j10) {
        return j10 == 0 ? f113476a : j10 == 1 ? f113477b : new i(j10);
    }

    public i a() {
        return this.days < 0 ? e() : this;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        long j10 = this.days;
        long j11 = iVar.days;
        if (j10 < j11) {
            return -1;
        }
        return j10 > j11 ? 1 : 0;
    }

    public long d() {
        return this.days;
    }

    public i e() {
        return i(net.time4j.base.c.k(this.days));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.days == ((i) obj).days;
    }

    public boolean f() {
        return this.days < 0;
    }

    public boolean g() {
        return this.days == 0;
    }

    public i h(i iVar) {
        return i(net.time4j.base.c.m(this.days, iVar.days));
    }

    public int hashCode() {
        long j10 = this.days;
        return (int) (j10 ^ (j10 >>> 32));
    }

    public i j(i iVar) {
        return i(net.time4j.base.c.f(this.days, iVar.days));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.days < 0) {
            sb2.append(org.objectweb.asm.signature.b.f117578c);
        }
        sb2.append('P');
        sb2.append(Math.abs(this.days));
        sb2.append('D');
        return sb2.toString();
    }
}