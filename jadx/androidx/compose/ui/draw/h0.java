package androidx.compose.ui.draw;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0015¨\u0006("}, d2 = {"Landroidx/compose/ui/draw/h0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/draw/i0;", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/shadow/l;", "shadow", "<init>", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V", "j", "()Landroidx/compose/ui/draw/i0;", "node", "", "m", "(Landroidx/compose/ui/draw/i0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/ui/graphics/j5;", "f", "()Landroidx/compose/ui/graphics/shadow/l;", "g", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/draw/h0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/graphics/j5;", "l", "d", "Landroidx/compose/ui/graphics/shadow/l;", "k", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class h0 extends g1<i0> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31939e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final j5 f31940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.shadow.l f31941d;

    public h0(@qd.l j5 j5Var, @qd.l androidx.compose.ui.graphics.shadow.l lVar) {
        this.f31940c = j5Var;
        this.f31941d = lVar;
    }

    public static h0 h(h0 h0Var, j5 j5Var, androidx.compose.ui.graphics.shadow.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j5Var = h0Var.f31940c;
        }
        if ((i10 & 2) != 0) {
            lVar = h0Var.f31941d;
        }
        h0Var.getClass();
        return new h0(j5Var, lVar);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("dropShadow");
        n2Var.b().c("shape", this.f31940c);
        n2Var.b().c("dropShadow", this.f31941d);
    }

    @qd.l
    public final j5 e() {
        return this.f31940c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.g(this.f31940c, h0Var.f31940c) && Intrinsics.g(this.f31941d, h0Var.f31941d);
    }

    @qd.l
    public final androidx.compose.ui.graphics.shadow.l f() {
        return this.f31941d;
    }

    @qd.l
    public final h0 g(@qd.l j5 j5Var, @qd.l androidx.compose.ui.graphics.shadow.l lVar) {
        return new h0(j5Var, lVar);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f31941d.hashCode() + (this.f31940c.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public i0 a() {
        return new i0(this.f31940c, this.f31941d);
    }

    @qd.l
    public final androidx.compose.ui.graphics.shadow.l k() {
        return this.f31941d;
    }

    @qd.l
    public final j5 l() {
        return this.f31940c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l i0 i0Var) {
        i0Var.hc(this.f31940c, this.f31941d);
    }

    @qd.l
    public String toString() {
        return "SimpleDropShadowElement(shape=" + this.f31940c + ", shadow=" + this.f31941d + ')';
    }
}