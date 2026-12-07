package androidx.compose.ui.draw;

import androidx.compose.animation.v0;
import androidx.compose.animation.y2;
import androidx.compose.foundation.s1;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PainterModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b$\u0010%JN\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u00102\u001a\u0004\b3\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u00107\u001a\u0004\b8\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u00109\u001a\u0004\b:\u0010!R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010;\u001a\u0004\b<\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b \u0010=\u001a\u0004\b>\u0010%¨\u0006?"}, d2 = {"Landroidx/compose/ui/draw/y;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/draw/a0;", "Landroidx/compose/ui/graphics/painter/e;", "painter", "", "sizeToIntrinsics", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "<init>", "(Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)V", "n", "()Landroidx/compose/ui/draw/a0;", "node", "", "v", "(Landroidx/compose/ui/draw/a0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/ui/graphics/painter/e;", "f", "()Z", "g", "()Landroidx/compose/ui/e;", "h", "()Landroidx/compose/ui/layout/n;", "j", "()F", "k", "()Landroidx/compose/ui/graphics/i2;", "l", "(Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/draw/y;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/graphics/painter/e;", "t", "d", "Z", "u", "Landroidx/compose/ui/e;", "p", "Landroidx/compose/ui/layout/n;", "s", "F", "q", "Landroidx/compose/ui/graphics/i2;", "r", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y extends g1<a0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.painter.e f31984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f31985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f31986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.n f31987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f31988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final i2 f31989h;

    public y(@qd.l androidx.compose.ui.graphics.painter.e eVar, boolean z10, @qd.l androidx.compose.ui.e eVar2, @qd.l androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var) {
        this.f31984c = eVar;
        this.f31985d = z10;
        this.f31986e = eVar2;
        this.f31987f = nVar;
        this.f31988g = f10;
        this.f31989h = i2Var;
    }

    public static y m(y yVar, androidx.compose.ui.graphics.painter.e eVar, boolean z10, androidx.compose.ui.e eVar2, androidx.compose.ui.layout.n nVar, float f10, i2 i2Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = yVar.f31984c;
        }
        if ((i10 & 2) != 0) {
            z10 = yVar.f31985d;
        }
        if ((i10 & 4) != 0) {
            eVar2 = yVar.f31986e;
        }
        if ((i10 & 8) != 0) {
            nVar = yVar.f31987f;
        }
        if ((i10 & 16) != 0) {
            f10 = yVar.f31988g;
        }
        if ((i10 & 32) != 0) {
            i2Var = yVar.f31989h;
        }
        i2 i2Var2 = i2Var;
        yVar.getClass();
        float f11 = f10;
        androidx.compose.ui.e eVar3 = eVar2;
        return new y(eVar, z10, eVar3, nVar, f11, i2Var2);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("paint");
        n2Var.b().c("painter", this.f31984c);
        s1.a(this.f31985d, n2Var.b(), "sizeToIntrinsics", n2Var).c("alignment", this.f31986e);
        n2Var.b().c("contentScale", this.f31987f);
        n2Var.b().c("alpha", Float.valueOf(this.f31988g));
        n2Var.b().c("colorFilter", this.f31989h);
    }

    @qd.l
    public final androidx.compose.ui.graphics.painter.e e() {
        return this.f31984c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.g(this.f31984c, yVar.f31984c) && this.f31985d == yVar.f31985d && Intrinsics.g(this.f31986e, yVar.f31986e) && Intrinsics.g(this.f31987f, yVar.f31987f) && Float.compare(this.f31988g, yVar.f31988g) == 0 && Intrinsics.g(this.f31989h, yVar.f31989h);
    }

    public final boolean f() {
        return this.f31985d;
    }

    @qd.l
    public final androidx.compose.ui.e g() {
        return this.f31986e;
    }

    @qd.l
    public final androidx.compose.ui.layout.n h() {
        return this.f31987f;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = v0.a(this.f31988g, (this.f31987f.hashCode() + ((this.f31986e.hashCode() + y2.a(this.f31985d, this.f31984c.hashCode() * 31, 31)) * 31)) * 31, 31);
        i2 i2Var = this.f31989h;
        return iA + (i2Var == null ? 0 : i2Var.hashCode());
    }

    public final float j() {
        return this.f31988g;
    }

    @qd.m
    public final i2 k() {
        return this.f31989h;
    }

    @qd.l
    public final y l(@qd.l androidx.compose.ui.graphics.painter.e eVar, boolean z10, @qd.l androidx.compose.ui.e eVar2, @qd.l androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var) {
        return new y(eVar, z10, eVar2, nVar, f10, i2Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a0 a() {
        return new a0(this.f31984c, this.f31985d, this.f31986e, this.f31987f, this.f31988g, this.f31989h);
    }

    @qd.l
    public final androidx.compose.ui.e p() {
        return this.f31986e;
    }

    public final float q() {
        return this.f31988g;
    }

    @qd.m
    public final i2 r() {
        return this.f31989h;
    }

    @qd.l
    public final androidx.compose.ui.layout.n s() {
        return this.f31987f;
    }

    @qd.l
    public final androidx.compose.ui.graphics.painter.e t() {
        return this.f31984c;
    }

    @qd.l
    public String toString() {
        return "PainterElement(painter=" + this.f31984c + ", sizeToIntrinsics=" + this.f31985d + ", alignment=" + this.f31986e + ", contentScale=" + this.f31987f + ", alpha=" + this.f31988g + ", colorFilter=" + this.f31989h + ')';
    }

    public final boolean u() {
        return this.f31985d;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l a0 a0Var) {
        boolean zKc = a0Var.kc();
        boolean z10 = this.f31985d;
        boolean z11 = zKc != z10 || (z10 && !o0.n.k(a0Var.jc().i(), this.f31984c.i()));
        a0Var.rc(this.f31984c);
        a0Var.sc(this.f31985d);
        a0Var.pc(this.f31986e);
        a0Var.qc(this.f31987f);
        a0Var.setAlpha(this.f31988g);
        a0Var.k(this.f31989h);
        if (z11) {
            androidx.compose.ui.node.k.z(a0Var).f1();
        }
        androidx.compose.ui.node.u.b(a0Var);
    }
}