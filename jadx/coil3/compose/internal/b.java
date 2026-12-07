package coil3.compose.internal;

import androidx.compose.animation.v0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.u;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ContentPainterModifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000bHÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u001c*\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!JD\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010/R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00102R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00103R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00104¨\u00065"}, d2 = {"Lcoil3/compose/internal/b;", "Landroidx/compose/ui/node/g1;", "Lcoil3/compose/internal/d;", "Landroidx/compose/ui/graphics/painter/e;", "painter", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "<init>", "(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)V", "e", "()Landroidx/compose/ui/graphics/painter/e;", "f", "()Landroidx/compose/ui/e;", "g", "()Landroidx/compose/ui/layout/n;", "h", "()F", "j", "()Landroidx/compose/ui/graphics/i2;", "m", "()Lcoil3/compose/internal/d;", "node", "", "n", "(Lcoil3/compose/internal/d;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "k", "(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)Lcoil3/compose/internal/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/graphics/painter/e;", "d", "Landroidx/compose/ui/e;", "Landroidx/compose/ui/layout/n;", "F", "Landroidx/compose/ui/graphics/i2;", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 1)
public final class b extends g1<d> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f68801h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final androidx.compose.ui.graphics.painter.e f68802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final androidx.compose.ui.e f68803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final n f68804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f68805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private final i2 f68806g;

    public b(@l androidx.compose.ui.graphics.painter.e eVar, @l androidx.compose.ui.e eVar2, @l n nVar, float f10, @m i2 i2Var) {
        this.f68802c = eVar;
        this.f68803d = eVar2;
        this.f68804e = nVar;
        this.f68805f = f10;
        this.f68806g = i2Var;
    }

    private final androidx.compose.ui.graphics.painter.e e() {
        return this.f68802c;
    }

    private final androidx.compose.ui.e f() {
        return this.f68803d;
    }

    private final n g() {
        return this.f68804e;
    }

    private final float h() {
        return this.f68805f;
    }

    private final i2 j() {
        return this.f68806g;
    }

    public static b l(b bVar, androidx.compose.ui.graphics.painter.e eVar, androidx.compose.ui.e eVar2, n nVar, float f10, i2 i2Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = bVar.f68802c;
        }
        if ((i10 & 2) != 0) {
            eVar2 = bVar.f68803d;
        }
        if ((i10 & 4) != 0) {
            nVar = bVar.f68804e;
        }
        if ((i10 & 8) != 0) {
            f10 = bVar.f68805f;
        }
        if ((i10 & 16) != 0) {
            i2Var = bVar.f68806g;
        }
        i2 i2Var2 = i2Var;
        bVar.getClass();
        n nVar2 = nVar;
        return new b(eVar, eVar2, nVar2, f10, i2Var2);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@l n2 n2Var) {
        n2Var.d("content");
        n2Var.b().c("painter", this.f68802c);
        n2Var.b().c("alignment", this.f68803d);
        n2Var.b().c("contentScale", this.f68804e);
        n2Var.b().c("alpha", Float.valueOf(this.f68805f));
        n2Var.b().c("colorFilter", this.f68806g);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.g(this.f68802c, bVar.f68802c) && Intrinsics.g(this.f68803d, bVar.f68803d) && Intrinsics.g(this.f68804e, bVar.f68804e) && Float.compare(this.f68805f, bVar.f68805f) == 0 && Intrinsics.g(this.f68806g, bVar.f68806g);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = v0.a(this.f68805f, (this.f68804e.hashCode() + ((this.f68803d.hashCode() + (this.f68802c.hashCode() * 31)) * 31)) * 31, 31);
        i2 i2Var = this.f68806g;
        return iA + (i2Var == null ? 0 : i2Var.hashCode());
    }

    @l
    public final b k(@l androidx.compose.ui.graphics.painter.e eVar, @l androidx.compose.ui.e eVar2, @l n nVar, float f10, @m i2 i2Var) {
        return new b(eVar, eVar2, nVar, f10, i2Var);
    }

    @Override // androidx.compose.ui.node.g1
    @l
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public d a() {
        return new d(this.f68802c, this.f68803d, this.f68804e, this.f68805f, this.f68806g);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void d(@l d dVar) {
        boolean zK = o0.n.k(dVar.kc().i(), this.f68802c.i());
        dVar.pc(this.f68802c);
        dVar.nc(this.f68803d);
        dVar.oc(this.f68804e);
        dVar.setAlpha(this.f68805f);
        dVar.k(this.f68806g);
        if (!zK) {
            k.z(dVar).f1();
        }
        u.b(dVar);
    }

    @l
    public String toString() {
        return "ContentPainterElement(painter=" + this.f68802c + ", alignment=" + this.f68803d + ", contentScale=" + this.f68804e + ", alpha=" + this.f68805f + ", colorFilter=" + this.f68806g + ')';
    }
}