package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Background.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BF\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\r*\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%R%\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/compose/foundation/x;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/a0;", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/x1;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/j5;", "shape", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(JLandroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/foundation/a0;", "node", "f", "(Landroidx/compose/foundation/a0;)V", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "d", "Landroidx/compose/ui/graphics/x1;", "F", "Landroidx/compose/ui/graphics/j5;", "g", "Lkotlin/jvm/functions/Function1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class x extends androidx.compose.ui.node.g1<a0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.graphics.x1 f16170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f16171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f16172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.platform.n2, Unit> f16173g;

    public /* synthetic */ x(long j10, androidx.compose.ui.graphics.x1 x1Var, float f10, androidx.compose.ui.graphics.j5 j5Var, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, x1Var, f10, j5Var, function1);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        this.f16173g.invoke(n2Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a0 a() {
        return new a0(this.f16169c, this.f16170d, this.f16171e, this.f16172f, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        x xVar = obj instanceof x ? (x) obj : null;
        return xVar != null && androidx.compose.ui.graphics.h2.y(this.f16169c, xVar.f16169c) && Intrinsics.g(this.f16170d, xVar.f16170d) && this.f16171e == xVar.f16171e && Intrinsics.g(this.f16172f, xVar.f16172f);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l a0 a0Var) throws Throwable {
        a0Var.R(this.f16169c);
        a0Var.g9(this.f16170d);
        a0Var.setAlpha(this.f16171e);
        if (!Intrinsics.g(a0Var.w4(), this.f16172f)) {
            a0Var.Y4(this.f16172f);
            androidx.compose.ui.node.k.z(a0Var).i1();
        }
        androidx.compose.ui.node.u.b(a0Var);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iK = androidx.compose.ui.graphics.h2.K(this.f16169c) * 31;
        androidx.compose.ui.graphics.x1 x1Var = this.f16170d;
        return this.f16172f.hashCode() + androidx.compose.animation.v0.a(this.f16171e, (iK + (x1Var != null ? x1Var.hashCode() : 0)) * 31, 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private x(long j10, androidx.compose.ui.graphics.x1 x1Var, float f10, androidx.compose.ui.graphics.j5 j5Var, Function1<? super androidx.compose.ui.platform.n2, Unit> function1) {
        this.f16169c = j10;
        this.f16170d = x1Var;
        this.f16171e = f10;
        this.f16172f = j5Var;
        this.f16173g = function1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public x(long j10, androidx.compose.ui.graphics.x1 x1Var, float f10, androidx.compose.ui.graphics.j5 j5Var, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        this(j10, (i10 & 2) != 0 ? null : x1Var, f10, j5Var, function1);
    }
}