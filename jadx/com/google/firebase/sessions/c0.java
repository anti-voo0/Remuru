package com.google.firebase.sessions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@m6.a
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lcom/google/firebase/sessions/c0;", "", "Lcom/google/firebase/sessions/j;", "eventType", "Lcom/google/firebase/sessions/h0;", "sessionData", "Lcom/google/firebase/sessions/b;", "applicationInfo", "<init>", "(Lcom/google/firebase/sessions/j;Lcom/google/firebase/sessions/h0;Lcom/google/firebase/sessions/b;)V", "a", "()Lcom/google/firebase/sessions/j;", "b", "()Lcom/google/firebase/sessions/h0;", "c", "()Lcom/google/firebase/sessions/b;", "d", "(Lcom/google/firebase/sessions/j;Lcom/google/firebase/sessions/h0;Lcom/google/firebase/sessions/b;)Lcom/google/firebase/sessions/c0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/google/firebase/sessions/j;", "g", "Lcom/google/firebase/sessions/h0;", "h", "Lcom/google/firebase/sessions/b;", "f", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final j f90249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final h0 f90250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final b f90251c;

    public c0(@qd.l j eventType, @qd.l h0 sessionData, @qd.l b applicationInfo) {
        Intrinsics.p(eventType, "eventType");
        Intrinsics.p(sessionData, "sessionData");
        Intrinsics.p(applicationInfo, "applicationInfo");
        this.f90249a = eventType;
        this.f90250b = sessionData;
        this.f90251c = applicationInfo;
    }

    public static /* synthetic */ c0 e(c0 c0Var, j jVar, h0 h0Var, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jVar = c0Var.f90249a;
        }
        if ((i10 & 2) != 0) {
            h0Var = c0Var.f90250b;
        }
        if ((i10 & 4) != 0) {
            bVar = c0Var.f90251c;
        }
        return c0Var.d(jVar, h0Var, bVar);
    }

    @qd.l
    public final j a() {
        return this.f90249a;
    }

    @qd.l
    public final h0 b() {
        return this.f90250b;
    }

    @qd.l
    public final b c() {
        return this.f90251c;
    }

    @qd.l
    public final c0 d(@qd.l j eventType, @qd.l h0 sessionData, @qd.l b applicationInfo) {
        Intrinsics.p(eventType, "eventType");
        Intrinsics.p(sessionData, "sessionData");
        Intrinsics.p(applicationInfo, "applicationInfo");
        return new c0(eventType, sessionData, applicationInfo);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f90249a == c0Var.f90249a && Intrinsics.g(this.f90250b, c0Var.f90250b) && Intrinsics.g(this.f90251c, c0Var.f90251c);
    }

    @qd.l
    public final b f() {
        return this.f90251c;
    }

    @qd.l
    public final j g() {
        return this.f90249a;
    }

    @qd.l
    public final h0 h() {
        return this.f90250b;
    }

    public int hashCode() {
        return this.f90251c.hashCode() + ((this.f90250b.hashCode() + (this.f90249a.hashCode() * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return "SessionEvent(eventType=" + this.f90249a + ", sessionData=" + this.f90250b + ", applicationInfo=" + this.f90251c + ')';
    }
}