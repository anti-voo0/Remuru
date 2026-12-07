package androidx.compose.material3;

import androidx.compose.ui.graphics.y3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u001aR\u0017\u0010\u001d\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\u001f\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a¨\u0006 "}, d2 = {"Landroidx/compose/material3/u80;", "Landroidx/compose/ui/graphics/j5;", "Landroidx/compose/runtime/e5;", "Landroidx/compose/ui/graphics/v3;", "transformationMatrix", "tooltipShape", "caretShape", "<init>", "(Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;)V", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/y3;", "a", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;", "b", "Landroidx/compose/runtime/e5;", "c", "Landroidx/compose/ui/graphics/j5;", "d", "Landroidx/compose/ui/graphics/d4;", "e", "Landroidx/compose/ui/graphics/d4;", "()Landroidx/compose/ui/graphics/d4;", "tooltipPath", "f", "combinedPath", "g", "caretPath", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class u80 implements androidx.compose.ui.graphics.j5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<androidx.compose.ui.graphics.v3> f27882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f27883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f27884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.d4 f27885e = androidx.compose.ui.graphics.c1.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.d4 f27886f = androidx.compose.ui.graphics.c1.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.d4 f27887g = androidx.compose.ui.graphics.c1.a();

    public u80(@qd.l androidx.compose.runtime.e5<androidx.compose.ui.graphics.v3> e5Var, @qd.l androidx.compose.ui.graphics.j5 j5Var, @qd.l androidx.compose.ui.graphics.j5 j5Var2) {
        this.f27882b = e5Var;
        this.f27883c = j5Var;
        this.f27884d = j5Var2;
    }

    @Override // androidx.compose.ui.graphics.j5
    @qd.l
    public androidx.compose.ui.graphics.y3 a(long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar) {
        this.f27885e.reset();
        this.f27886f.reset();
        this.f27887g.reset();
        androidx.compose.ui.graphics.y3 y3VarA = this.f27883c.a(j10, xVar, eVar);
        androidx.compose.ui.graphics.y3 y3VarA2 = this.f27884d.a(j10, xVar, eVar);
        if (y3VarA instanceof y3.a) {
            androidx.compose.ui.graphics.d4.z(this.f27885e, ((y3.a) y3VarA).b(), 0L, 2, null);
        } else if (y3VarA instanceof y3.c) {
            androidx.compose.ui.graphics.d4.A(this.f27885e, ((y3.c) y3VarA).b(), null, 2, null);
        } else {
            if (!(y3VarA instanceof y3.b)) {
                throw new NoWhenBranchMatchedException();
            }
            androidx.compose.ui.graphics.d4.s(this.f27885e, ((y3.b) y3VarA).b(), null, 2, null);
        }
        if (y3VarA2 instanceof y3.a) {
            androidx.compose.ui.graphics.d4.z(this.f27887g, ((y3.a) y3VarA2).b(), 0L, 2, null);
        } else if (y3VarA2 instanceof y3.c) {
            androidx.compose.ui.graphics.d4.A(this.f27887g, ((y3.c) y3VarA2).b(), null, 2, null);
        } else {
            if (!(y3VarA2 instanceof y3.b)) {
                throw new NoWhenBranchMatchedException();
            }
            androidx.compose.ui.graphics.d4.s(this.f27887g, ((y3.b) y3VarA2).b(), null, 2, null);
        }
        this.f27887g.a(this.f27882b.getValue().A());
        androidx.compose.ui.graphics.d4 d4Var = this.f27886f;
        androidx.compose.ui.graphics.d4 d4Var2 = this.f27885e;
        androidx.compose.ui.graphics.d4 d4Var3 = this.f27887g;
        androidx.compose.ui.graphics.m4.f32758b.getClass();
        d4Var.V(d4Var2, d4Var3, androidx.compose.ui.graphics.m4.f32761e);
        return new y3.a(this.f27886f);
    }

    @qd.l
    public final androidx.compose.ui.graphics.d4 b() {
        return this.f27887g;
    }

    @qd.l
    public final androidx.compose.ui.graphics.d4 c() {
        return this.f27886f;
    }

    @qd.l
    public final androidx.compose.ui.graphics.d4 d() {
        return this.f27885e;
    }
}