package com.google.firebase.sessions;

import androidx.compose.animation.core.r1;
import androidx.compose.foundation.h4;
import androidx.compose.foundation.layout.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010JV\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0013J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b$\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b(\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b*\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b+\u0010\u0010R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b,\u0010\u0010¨\u0006-"}, d2 = {"Lcom/google/firebase/sessions/h0;", "", "", "sessionId", "firstSessionId", "", "sessionIndex", "", "eventTimestampUs", "Lcom/google/firebase/sessions/f;", "dataCollectionStatus", "firebaseInstallationId", "firebaseAuthenticationToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJLcom/google/firebase/sessions/f;Ljava/lang/String;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "c", "()I", "d", "()J", "e", "()Lcom/google/firebase/sessions/f;", "f", "g", "h", "(Ljava/lang/String;Ljava/lang/String;IJLcom/google/firebase/sessions/f;Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/sessions/h0;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "o", "n", "I", "p", "J", "k", "Lcom/google/firebase/sessions/f;", "j", "m", "l", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f90296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f90297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f90298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f90299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final f f90300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final String f90301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final String f90302g;

    public h0(@qd.l String sessionId, @qd.l String firstSessionId, int i10, long j10, @qd.l f dataCollectionStatus, @qd.l String firebaseInstallationId, @qd.l String firebaseAuthenticationToken) {
        Intrinsics.p(sessionId, "sessionId");
        Intrinsics.p(firstSessionId, "firstSessionId");
        Intrinsics.p(dataCollectionStatus, "dataCollectionStatus");
        Intrinsics.p(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.p(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f90296a = sessionId;
        this.f90297b = firstSessionId;
        this.f90298c = i10;
        this.f90299d = j10;
        this.f90300e = dataCollectionStatus;
        this.f90301f = firebaseInstallationId;
        this.f90302g = firebaseAuthenticationToken;
    }

    public static /* synthetic */ h0 i(h0 h0Var, String str, String str2, int i10, long j10, f fVar, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = h0Var.f90296a;
        }
        if ((i11 & 2) != 0) {
            str2 = h0Var.f90297b;
        }
        if ((i11 & 4) != 0) {
            i10 = h0Var.f90298c;
        }
        if ((i11 & 8) != 0) {
            j10 = h0Var.f90299d;
        }
        if ((i11 & 16) != 0) {
            fVar = h0Var.f90300e;
        }
        if ((i11 & 32) != 0) {
            str3 = h0Var.f90301f;
        }
        if ((i11 & 64) != 0) {
            str4 = h0Var.f90302g;
        }
        String str5 = str4;
        f fVar2 = fVar;
        long j11 = j10;
        int i12 = i10;
        return h0Var.h(str, str2, i12, j11, fVar2, str3, str5);
    }

    @qd.l
    public final String a() {
        return this.f90296a;
    }

    @qd.l
    public final String b() {
        return this.f90297b;
    }

    public final int c() {
        return this.f90298c;
    }

    public final long d() {
        return this.f90299d;
    }

    @qd.l
    public final f e() {
        return this.f90300e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.g(this.f90296a, h0Var.f90296a) && Intrinsics.g(this.f90297b, h0Var.f90297b) && this.f90298c == h0Var.f90298c && this.f90299d == h0Var.f90299d && Intrinsics.g(this.f90300e, h0Var.f90300e) && Intrinsics.g(this.f90301f, h0Var.f90301f) && Intrinsics.g(this.f90302g, h0Var.f90302g);
    }

    @qd.l
    public final String f() {
        return this.f90301f;
    }

    @qd.l
    public final String g() {
        return this.f90302g;
    }

    @qd.l
    public final h0 h(@qd.l String sessionId, @qd.l String firstSessionId, int i10, long j10, @qd.l f dataCollectionStatus, @qd.l String firebaseInstallationId, @qd.l String firebaseAuthenticationToken) {
        Intrinsics.p(sessionId, "sessionId");
        Intrinsics.p(firstSessionId, "firstSessionId");
        Intrinsics.p(dataCollectionStatus, "dataCollectionStatus");
        Intrinsics.p(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.p(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        return new h0(sessionId, firstSessionId, i10, j10, dataCollectionStatus, firebaseInstallationId, firebaseAuthenticationToken);
    }

    public int hashCode() {
        return this.f90302g.hashCode() + androidx.compose.foundation.text.modifiers.k0.a(this.f90301f, (this.f90300e.hashCode() + h4.a(this.f90299d, r1.a(this.f90298c, androidx.compose.foundation.text.modifiers.k0.a(this.f90297b, this.f90296a.hashCode() * 31, 31), 31), 31)) * 31, 31);
    }

    @qd.l
    public final f j() {
        return this.f90300e;
    }

    public final long k() {
        return this.f90299d;
    }

    @qd.l
    public final String l() {
        return this.f90302g;
    }

    @qd.l
    public final String m() {
        return this.f90301f;
    }

    @qd.l
    public final String n() {
        return this.f90297b;
    }

    @qd.l
    public final String o() {
        return this.f90296a;
    }

    public final int p() {
        return this.f90298c;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SessionInfo(sessionId=");
        sb2.append(this.f90296a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f90297b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f90298c);
        sb2.append(", eventTimestampUs=");
        sb2.append(this.f90299d);
        sb2.append(", dataCollectionStatus=");
        sb2.append(this.f90300e);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f90301f);
        sb2.append(", firebaseAuthenticationToken=");
        return bc.a(sb2, this.f90302g, ')');
    }
}