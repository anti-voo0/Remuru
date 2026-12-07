package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageFetcherSnapshot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Landroidx/paging/o0;", "", "", "generationId", "Landroidx/paging/k5;", "hint", "<init>", "(ILandroidx/paging/k5;)V", "a", "()I", "b", "()Landroidx/paging/k5;", "c", "(ILandroidx/paging/k5;)Landroidx/paging/o0;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "e", "Landroidx/paging/k5;", "f", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.m1
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f60525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final k5 f60526b;

    public o0(int i10, @qd.l k5 hint) {
        Intrinsics.p(hint, "hint");
        this.f60525a = i10;
        this.f60526b = hint;
    }

    public static /* synthetic */ o0 d(o0 o0Var, int i10, k5 k5Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = o0Var.f60525a;
        }
        if ((i11 & 2) != 0) {
            k5Var = o0Var.f60526b;
        }
        return o0Var.c(i10, k5Var);
    }

    public final int a() {
        return this.f60525a;
    }

    @qd.l
    public final k5 b() {
        return this.f60526b;
    }

    @qd.l
    public final o0 c(int i10, @qd.l k5 hint) {
        Intrinsics.p(hint, "hint");
        return new o0(i10, hint);
    }

    public final int e() {
        return this.f60525a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f60525a == o0Var.f60525a && Intrinsics.g(this.f60526b, o0Var.f60526b);
    }

    @qd.l
    public final k5 f() {
        return this.f60526b;
    }

    public int hashCode() {
        return this.f60526b.hashCode() + (Integer.hashCode(this.f60525a) * 31);
    }

    @qd.l
    public String toString() {
        return "GenerationalViewportHint(generationId=" + this.f60525a + ", hint=" + this.f60526b + ')';
    }
}