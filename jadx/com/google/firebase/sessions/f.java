package com.google.firebase.sessions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001c\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/google/firebase/sessions/f;", "", "Lcom/google/firebase/sessions/e;", "performance", "crashlytics", "", "sessionSamplingRate", "<init>", "(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;D)V", "a", "()Lcom/google/firebase/sessions/e;", "b", "c", "()D", "d", "(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;D)Lcom/google/firebase/sessions/f;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/google/firebase/sessions/e;", "g", "f", "D", "h", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e f90260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e f90261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f90262c;

    public f() {
        this(null, null, 0.0d, 7, null);
    }

    public static /* synthetic */ f e(f fVar, e eVar, e eVar2, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = fVar.f90260a;
        }
        if ((i10 & 2) != 0) {
            eVar2 = fVar.f90261b;
        }
        if ((i10 & 4) != 0) {
            d10 = fVar.f90262c;
        }
        return fVar.d(eVar, eVar2, d10);
    }

    @qd.l
    public final e a() {
        return this.f90260a;
    }

    @qd.l
    public final e b() {
        return this.f90261b;
    }

    public final double c() {
        return this.f90262c;
    }

    @qd.l
    public final f d(@qd.l e performance, @qd.l e crashlytics, double d10) {
        Intrinsics.p(performance, "performance");
        Intrinsics.p(crashlytics, "crashlytics");
        return new f(performance, crashlytics, d10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f90260a == fVar.f90260a && this.f90261b == fVar.f90261b && Double.compare(this.f90262c, fVar.f90262c) == 0;
    }

    @qd.l
    public final e f() {
        return this.f90261b;
    }

    @qd.l
    public final e g() {
        return this.f90260a;
    }

    public final double h() {
        return this.f90262c;
    }

    public int hashCode() {
        return Double.hashCode(this.f90262c) + ((this.f90261b.hashCode() + (this.f90260a.hashCode() * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return "DataCollectionStatus(performance=" + this.f90260a + ", crashlytics=" + this.f90261b + ", sessionSamplingRate=" + this.f90262c + ')';
    }

    public f(@qd.l e performance, @qd.l e crashlytics, double d10) {
        Intrinsics.p(performance, "performance");
        Intrinsics.p(crashlytics, "crashlytics");
        this.f90260a = performance;
        this.f90261b = crashlytics;
        this.f90262c = d10;
    }

    public /* synthetic */ f(e eVar, e eVar2, double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? e.COLLECTION_SDK_NOT_INSTALLED : eVar, (i10 & 2) != 0 ? e.COLLECTION_SDK_NOT_INSTALLED : eVar2, (i10 & 4) != 0 ? 1.0d : d10);
    }
}