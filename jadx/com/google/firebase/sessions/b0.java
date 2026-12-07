package com.google.firebase.sessions;

import androidx.compose.animation.core.r1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionGenerator.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lcom/google/firebase/sessions/b0;", "", "", "sessionId", "firstSessionId", "", "sessionIndex", "", "sessionStartTimestampUs", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "a", "()Ljava/lang/String;", "b", "c", "()I", "d", "()J", "e", "(Ljava/lang/String;Ljava/lang/String;IJ)Lcom/google/firebase/sessions/b0;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "g", "I", "i", "J", "j", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f90208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f90209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f90210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f90211d;

    public b0(@qd.l String sessionId, @qd.l String firstSessionId, int i10, long j10) {
        Intrinsics.p(sessionId, "sessionId");
        Intrinsics.p(firstSessionId, "firstSessionId");
        this.f90208a = sessionId;
        this.f90209b = firstSessionId;
        this.f90210c = i10;
        this.f90211d = j10;
    }

    public static /* synthetic */ b0 f(b0 b0Var, String str, String str2, int i10, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = b0Var.f90208a;
        }
        if ((i11 & 2) != 0) {
            str2 = b0Var.f90209b;
        }
        if ((i11 & 4) != 0) {
            i10 = b0Var.f90210c;
        }
        if ((i11 & 8) != 0) {
            j10 = b0Var.f90211d;
        }
        int i12 = i10;
        return b0Var.e(str, str2, i12, j10);
    }

    @qd.l
    public final String a() {
        return this.f90208a;
    }

    @qd.l
    public final String b() {
        return this.f90209b;
    }

    public final int c() {
        return this.f90210c;
    }

    public final long d() {
        return this.f90211d;
    }

    @qd.l
    public final b0 e(@qd.l String sessionId, @qd.l String firstSessionId, int i10, long j10) {
        Intrinsics.p(sessionId, "sessionId");
        Intrinsics.p(firstSessionId, "firstSessionId");
        return new b0(sessionId, firstSessionId, i10, j10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.g(this.f90208a, b0Var.f90208a) && Intrinsics.g(this.f90209b, b0Var.f90209b) && this.f90210c == b0Var.f90210c && this.f90211d == b0Var.f90211d;
    }

    @qd.l
    public final String g() {
        return this.f90209b;
    }

    @qd.l
    public final String h() {
        return this.f90208a;
    }

    public int hashCode() {
        return Long.hashCode(this.f90211d) + r1.a(this.f90210c, androidx.compose.foundation.text.modifiers.k0.a(this.f90209b, this.f90208a.hashCode() * 31, 31), 31);
    }

    public final int i() {
        return this.f90210c;
    }

    public final long j() {
        return this.f90211d;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SessionDetails(sessionId=");
        sb2.append(this.f90208a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f90209b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f90210c);
        sb2.append(", sessionStartTimestampUs=");
        return androidx.activity.l.a(sb2, this.f90211d, ')');
    }
}