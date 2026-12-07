package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b%\u0010$JZ\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u00102\u001a\u0004\b3\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b5\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u00106\u001a\u0004\b7\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u00108\u001a\u0004\b9\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010:\u001a\u0004\b;\u0010\"R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010<\u001a\u0004\b=\u0010$R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b>\u0010<\u001a\u0004\b?\u0010$¨\u0006@"}, d2 = {"Landroidx/compose/material3/pi;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/material3/si;", "", "enabled", "isError", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/material3/j40;", "colors", "Landroidx/compose/ui/graphics/j5;", "textFieldShape", "Landroidx/compose/ui/unit/i;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "<init>", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "p", "()Landroidx/compose/material3/si;", "node", "", "y", "(Landroidx/compose/material3/si;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Z", "f", "g", "()Landroidx/compose/foundation/interaction/h;", "h", "()Landroidx/compose/material3/j40;", "j", "()Landroidx/compose/ui/graphics/j5;", "k", "()F", "l", "m", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FF)Landroidx/compose/material3/pi;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "r", "d", "x", "Landroidx/compose/foundation/interaction/h;", "t", "Landroidx/compose/material3/j40;", "q", "Landroidx/compose/ui/graphics/j5;", "u", "F", "s", "i", "v", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class pi extends androidx.compose.ui.node.g1<si> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f25933j = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f25934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f25935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.h f25936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final j40 f25937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.graphics.j5 f25938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f25939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f25940i;

    public /* synthetic */ pi(boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, hVar, j40Var, j5Var, f10, f11);
    }

    public static pi n(pi piVar, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = piVar.f25934c;
        }
        if ((i10 & 2) != 0) {
            z11 = piVar.f25935d;
        }
        if ((i10 & 4) != 0) {
            hVar = piVar.f25936e;
        }
        if ((i10 & 8) != 0) {
            j40Var = piVar.f25937f;
        }
        if ((i10 & 16) != 0) {
            j5Var = piVar.f25938g;
        }
        if ((i10 & 32) != 0) {
            f10 = piVar.f25939h;
        }
        if ((i10 & 64) != 0) {
            f11 = piVar.f25940i;
        }
        float f12 = f11;
        piVar.getClass();
        float f13 = f10;
        androidx.compose.ui.graphics.j5 j5Var2 = j5Var;
        androidx.compose.foundation.interaction.h hVar2 = hVar;
        return new pi(z10, z11, hVar2, j40Var, j5Var2, f13, f12);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("indicatorLine");
        androidx.compose.foundation.s1.a(this.f25935d, androidx.compose.foundation.s1.a(this.f25934c, n2Var.b(), "enabled", n2Var), "isError", n2Var).c("interactionSource", this.f25936e);
        n2Var.b().c("colors", this.f25937f);
        n2Var.b().c("textFieldShape", this.f25938g);
        androidx.compose.foundation.g4.a(this.f25939h, n2Var.b(), "focusedIndicatorLineThickness", n2Var).c("unfocusedIndicatorLineThickness", androidx.compose.ui.unit.i.d(this.f25940i));
    }

    public final boolean e() {
        return this.f25934c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi)) {
            return false;
        }
        pi piVar = (pi) obj;
        return this.f25934c == piVar.f25934c && this.f25935d == piVar.f25935d && Intrinsics.g(this.f25936e, piVar.f25936e) && Intrinsics.g(this.f25937f, piVar.f25937f) && Intrinsics.g(this.f25938g, piVar.f25938g) && androidx.compose.ui.unit.i.l(this.f25939h, piVar.f25939h) && androidx.compose.ui.unit.i.l(this.f25940i, piVar.f25940i);
    }

    public final boolean f() {
        return this.f25935d;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.h g() {
        return this.f25936e;
    }

    @qd.m
    public final j40 h() {
        return this.f25937f;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = (this.f25936e.hashCode() + androidx.compose.animation.y2.a(this.f25935d, Boolean.hashCode(this.f25934c) * 31, 31)) * 31;
        j40 j40Var = this.f25937f;
        int iHashCode2 = (iHashCode + (j40Var == null ? 0 : j40Var.hashCode())) * 31;
        androidx.compose.ui.graphics.j5 j5Var = this.f25938g;
        return Float.hashCode(this.f25940i) + androidx.compose.animation.v0.a(this.f25939h, (iHashCode2 + (j5Var != null ? j5Var.hashCode() : 0)) * 31, 31);
    }

    @qd.m
    public final androidx.compose.ui.graphics.j5 j() {
        return this.f25938g;
    }

    public final float k() {
        return this.f25939h;
    }

    public final float l() {
        return this.f25940i;
    }

    @qd.l
    public final pi m(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m j40 j40Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, float f11) {
        return new pi(z10, z11, hVar, j40Var, j5Var, f10, f11);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public si a() {
        return new si(this.f25934c, this.f25935d, this.f25936e, this.f25937f, this.f25938g, this.f25939h, this.f25940i, null);
    }

    @qd.m
    public final j40 q() {
        return this.f25937f;
    }

    public final boolean r() {
        return this.f25934c;
    }

    public final float s() {
        return this.f25939h;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.h t() {
        return this.f25936e;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("IndicatorLineElement(enabled=");
        sb2.append(this.f25934c);
        sb2.append(", isError=");
        sb2.append(this.f25935d);
        sb2.append(", interactionSource=");
        sb2.append(this.f25936e);
        sb2.append(", colors=");
        sb2.append(this.f25937f);
        sb2.append(", textFieldShape=");
        sb2.append(this.f25938g);
        sb2.append(", focusedIndicatorLineThickness=");
        androidx.compose.foundation.j1.a(this.f25939h, sb2, ", unfocusedIndicatorLineThickness=");
        sb2.append((Object) androidx.compose.ui.unit.i.s(this.f25940i));
        sb2.append(')');
        return sb2.toString();
    }

    @qd.m
    public final androidx.compose.ui.graphics.j5 u() {
        return this.f25938g;
    }

    public final float v() {
        return this.f25940i;
    }

    public final boolean x() {
        return this.f25935d;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l si siVar) {
        siVar.Kc(this.f25934c, this.f25935d, this.f25936e, this.f25937f, this.f25938g, this.f25939h, this.f25940i);
    }

    private pi(boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var, float f10, float f11) {
        this.f25934c = z10;
        this.f25935d = z11;
        this.f25936e = hVar;
        this.f25937f = j40Var;
        this.f25938g = j5Var;
        this.f25939h = f10;
        this.f25940i = f11;
    }
}