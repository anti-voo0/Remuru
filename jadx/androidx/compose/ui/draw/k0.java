package androidx.compose.ui.draw;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.node.s1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\tJ\u0013\u0010\u0010\u001a\u00020\r*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/compose/ui/draw/k0;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/shadow/l;", "shadow", "<init>", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V", "Landroidx/compose/ui/graphics/shadow/h;", "gc", "()Landroidx/compose/ui/graphics/shadow/h;", "", "hc", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "X7", "()V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "p", "Landroidx/compose/ui/graphics/j5;", "q", "Landroidx/compose/ui/graphics/shadow/l;", "r", "Landroidx/compose/ui/graphics/shadow/h;", "innerShadowPainter", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nShadow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shadow.kt\nandroidx/compose/ui/draw/SimpleInnerShadowNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,895:1\n1#2:896\n*E\n"})
public final class k0 extends g0.d implements androidx.compose.ui.node.t, s1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f31968s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private j5 f31969p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.graphics.shadow.l f31970q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.shadow.h f31971r;

    public k0(@qd.l j5 j5Var, @qd.l androidx.compose.ui.graphics.shadow.l lVar) {
        this.f31969p = j5Var;
        this.f31970q = lVar;
    }

    private final androidx.compose.ui.graphics.shadow.h gc() {
        androidx.compose.ui.graphics.shadow.h hVar = this.f31971r;
        if (hVar != null) {
            return hVar;
        }
        androidx.compose.ui.graphics.shadow.h hVarE = androidx.compose.ui.node.k.A(this).q0().a().e(this.f31969p, this.f31970q);
        this.f31971r = hVarE;
        return hVarE;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        androidx.compose.ui.graphics.painter.e.h(gc(), cVar, cVar.e(), 0.0f, null, 6, null);
        cVar.d6();
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        this.f31971r = null;
        androidx.compose.ui.node.u.b(this);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.g(this.f31969p, k0Var.f31969p) && Intrinsics.g(this.f31970q, k0Var.f31970q);
    }

    public int hashCode() {
        return this.f31970q.hashCode() + (this.f31969p.hashCode() * 31);
    }

    public final void hc(@qd.l j5 j5Var, @qd.l androidx.compose.ui.graphics.shadow.l lVar) {
        if (!Intrinsics.g(this.f31969p, j5Var) || !Intrinsics.g(this.f31970q, lVar)) {
            this.f31971r = null;
        }
        this.f31969p = j5Var;
        this.f31970q = lVar;
    }
}