package androidx.activity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Landroidx/activity/g1;", "Landroidx/navigationevent/g;", "Landroidx/activity/f1;", "callback", "Landroidx/lifecycle/o0;", "owner", "<init>", "(Landroidx/activity/f1;Landroidx/lifecycle/o0;)V", "a", "()Landroidx/activity/f1;", "b", "()Landroidx/lifecycle/o0;", "c", "(Landroidx/activity/f1;Landroidx/lifecycle/o0;)Landroidx/activity/g1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/activity/f1;", "e", "Landroidx/lifecycle/o0;", "f", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class g1 extends androidx.navigationevent.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final f1 f1374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final androidx.lifecycle.o0 f1375b;

    public g1(@qd.l f1 callback, @qd.m androidx.lifecycle.o0 o0Var) {
        Intrinsics.p(callback, "callback");
        this.f1374a = callback;
        this.f1375b = o0Var;
    }

    public static /* synthetic */ g1 d(g1 g1Var, f1 f1Var, androidx.lifecycle.o0 o0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f1Var = g1Var.f1374a;
        }
        if ((i10 & 2) != 0) {
            o0Var = g1Var.f1375b;
        }
        return g1Var.c(f1Var, o0Var);
    }

    @qd.l
    public final f1 a() {
        return this.f1374a;
    }

    @qd.m
    public final androidx.lifecycle.o0 b() {
        return this.f1375b;
    }

    @qd.l
    public final g1 c(@qd.l f1 callback, @qd.m androidx.lifecycle.o0 o0Var) {
        Intrinsics.p(callback, "callback");
        return new g1(callback, o0Var);
    }

    @qd.l
    public final f1 e() {
        return this.f1374a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return Intrinsics.g(this.f1374a, g1Var.f1374a) && Intrinsics.g(this.f1375b, g1Var.f1375b);
    }

    @qd.m
    public final androidx.lifecycle.o0 f() {
        return this.f1375b;
    }

    public int hashCode() {
        int iHashCode = this.f1374a.hashCode() * 31;
        androidx.lifecycle.o0 o0Var = this.f1375b;
        return iHashCode + (o0Var == null ? 0 : o0Var.hashCode());
    }

    @qd.l
    public String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.f1374a + ", owner=" + this.f1375b + ')';
    }

    public /* synthetic */ g1(f1 f1Var, androidx.lifecycle.o0 o0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f1Var, (i10 & 2) != 0 ? null : o0Var);
    }
}