package com.google.firebase.sessions;

import androidx.camera.core.impl.r3;
import androidx.compose.animation.core.r1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011¨\u0006 "}, d2 = {"Lcom/google/firebase/sessions/v;", "", "", "processName", "", "pid", "importance", "", "isDefaultProcess", "<init>", "(Ljava/lang/String;IIZ)V", "a", "()Ljava/lang/String;", "b", "()I", "c", "d", "()Z", "e", "(Ljava/lang/String;IIZ)Lcom/google/firebase/sessions/v;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "i", "I", "h", "g", "Z", "j", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f90425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f90427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f90428d;

    public v(@qd.l String processName, int i10, int i11, boolean z10) {
        Intrinsics.p(processName, "processName");
        this.f90425a = processName;
        this.f90426b = i10;
        this.f90427c = i11;
        this.f90428d = z10;
    }

    public static /* synthetic */ v f(v vVar, String str, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = vVar.f90425a;
        }
        if ((i12 & 2) != 0) {
            i10 = vVar.f90426b;
        }
        if ((i12 & 4) != 0) {
            i11 = vVar.f90427c;
        }
        if ((i12 & 8) != 0) {
            z10 = vVar.f90428d;
        }
        return vVar.e(str, i10, i11, z10);
    }

    @qd.l
    public final String a() {
        return this.f90425a;
    }

    public final int b() {
        return this.f90426b;
    }

    public final int c() {
        return this.f90427c;
    }

    public final boolean d() {
        return this.f90428d;
    }

    @qd.l
    public final v e(@qd.l String processName, int i10, int i11, boolean z10) {
        Intrinsics.p(processName, "processName");
        return new v(processName, i10, i11, z10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.g(this.f90425a, vVar.f90425a) && this.f90426b == vVar.f90426b && this.f90427c == vVar.f90427c && this.f90428d == vVar.f90428d;
    }

    public final int g() {
        return this.f90427c;
    }

    public final int h() {
        return this.f90426b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int iA = r1.a(this.f90427c, r1.a(this.f90426b, this.f90425a.hashCode() * 31, 31), 31);
        boolean z10 = this.f90428d;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return iA + r12;
    }

    @qd.l
    public final String i() {
        return this.f90425a;
    }

    public final boolean j() {
        return this.f90428d;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails(processName=");
        sb2.append(this.f90425a);
        sb2.append(", pid=");
        sb2.append(this.f90426b);
        sb2.append(", importance=");
        sb2.append(this.f90427c);
        sb2.append(", isDefaultProcess=");
        return r3.a(sb2, this.f90428d, ')');
    }
}