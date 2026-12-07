package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J<\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010+\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Landroidx/compose/foundation/layout/b9;", "", "", "weight", "", "fill", "Landroidx/compose/foundation/layout/a2;", "crossAxisAlignment", "Landroidx/compose/foundation/layout/e4;", "flowLayoutData", "<init>", "(FZLandroidx/compose/foundation/layout/a2;Landroidx/compose/foundation/layout/e4;)V", "a", "()F", "b", "()Z", "c", "()Landroidx/compose/foundation/layout/a2;", "d", "()Landroidx/compose/foundation/layout/e4;", "e", "(FZLandroidx/compose/foundation/layout/a2;Landroidx/compose/foundation/layout/e4;)Landroidx/compose/foundation/layout/b9;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "F", "j", "n", "(F)V", "Z", "h", "l", "(Z)V", "Landroidx/compose/foundation/layout/a2;", "g", "k", "(Landroidx/compose/foundation/layout/a2;)V", "Landroidx/compose/foundation/layout/e4;", "i", "m", "(Landroidx/compose/foundation/layout/e4;)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class b9 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9789e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f9790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private a2 f9792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private e4 f9793d;

    public b9() {
        this(0.0f, false, null, null, 15, null);
    }

    public static b9 f(b9 b9Var, float f10, boolean z10, a2 a2Var, e4 e4Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = b9Var.f9790a;
        }
        if ((i10 & 2) != 0) {
            z10 = b9Var.f9791b;
        }
        if ((i10 & 4) != 0) {
            a2Var = b9Var.f9792c;
        }
        if ((i10 & 8) != 0) {
            e4Var = b9Var.f9793d;
        }
        b9Var.getClass();
        return new b9(f10, z10, a2Var, e4Var);
    }

    public final float a() {
        return this.f9790a;
    }

    public final boolean b() {
        return this.f9791b;
    }

    @qd.m
    public final a2 c() {
        return this.f9792c;
    }

    @qd.m
    public final e4 d() {
        return this.f9793d;
    }

    @qd.l
    public final b9 e(float f10, boolean z10, @qd.m a2 a2Var, @qd.m e4 e4Var) {
        return new b9(f10, z10, a2Var, e4Var);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b9)) {
            return false;
        }
        b9 b9Var = (b9) obj;
        return Float.compare(this.f9790a, b9Var.f9790a) == 0 && this.f9791b == b9Var.f9791b && Intrinsics.g(this.f9792c, b9Var.f9792c) && Intrinsics.g(this.f9793d, b9Var.f9793d);
    }

    @qd.m
    public final a2 g() {
        return this.f9792c;
    }

    public final boolean h() {
        return this.f9791b;
    }

    public int hashCode() {
        int iA = androidx.compose.animation.y2.a(this.f9791b, Float.hashCode(this.f9790a) * 31, 31);
        a2 a2Var = this.f9792c;
        int iHashCode = (iA + (a2Var == null ? 0 : a2Var.hashCode())) * 31;
        e4 e4Var = this.f9793d;
        return iHashCode + (e4Var != null ? e4Var.hashCode() : 0);
    }

    @qd.m
    public final e4 i() {
        return this.f9793d;
    }

    public final float j() {
        return this.f9790a;
    }

    public final void k(@qd.m a2 a2Var) {
        this.f9792c = a2Var;
    }

    public final void l(boolean z10) {
        this.f9791b = z10;
    }

    public final void m(@qd.m e4 e4Var) {
        this.f9793d = e4Var;
    }

    public final void n(float f10) {
        this.f9790a = f10;
    }

    @qd.l
    public String toString() {
        return "RowColumnParentData(weight=" + this.f9790a + ", fill=" + this.f9791b + ", crossAxisAlignment=" + this.f9792c + ", flowLayoutData=" + this.f9793d + ')';
    }

    public b9(float f10, boolean z10, @qd.m a2 a2Var, @qd.m e4 e4Var) {
        this.f9790a = f10;
        this.f9791b = z10;
        this.f9792c = a2Var;
        this.f9793d = e4Var;
    }

    public /* synthetic */ b9(float f10, boolean z10, a2 a2Var, e4 e4Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? null : a2Var, (i10 & 8) != 0 ? null : e4Var);
    }
}