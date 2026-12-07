package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoreTextFieldSemanticsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001a*\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b)\u0010'J\u0010\u0010*\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b0\u00101Jt\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00105\u001a\u000204HÖ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00108\u001a\u000207HÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010<\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b<\u0010=R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010>\u001a\u0004\b?\u0010!R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010C\u001a\u0004\bD\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u0010E\u001a\u0004\bF\u0010'R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010E\u001a\u0004\bG\u0010'R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010E\u001a\u0004\bH\u0010'R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010+R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b&\u0010L\u001a\u0004\bM\u0010-R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b(\u0010N\u001a\u0004\bO\u0010/R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b)\u0010P\u001a\u0004\bQ\u00101¨\u0006R"}, d2 = {"Landroidx/compose/foundation/text/input/internal/d0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/text/input/internal/r0;", "Landroidx/compose/ui/text/input/h1;", "transformedText", "Landroidx/compose/ui/text/input/y0;", "value", "Landroidx/compose/foundation/text/s5;", "state", "", "readOnly", "enabled", "isPassword", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/foundation/text/selection/s4;", "manager", "Landroidx/compose/ui/text/input/u;", "imeOptions", "Landroidx/compose/ui/focus/k0;", "focusRequester", "<init>", "(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V", "s", "()Landroidx/compose/foundation/text/input/internal/r0;", "node", "", "E", "(Landroidx/compose/foundation/text/input/internal/r0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/ui/text/input/h1;", "g", "()Landroidx/compose/ui/text/input/y0;", "h", "()Landroidx/compose/foundation/text/s5;", "j", "()Z", "k", "l", "m", "()Landroidx/compose/ui/text/input/m0;", "n", "()Landroidx/compose/foundation/text/selection/s4;", "p", "()Landroidx/compose/ui/text/input/u;", "f", "()Landroidx/compose/ui/focus/k0;", "q", "(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)Landroidx/compose/foundation/text/input/internal/d0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/text/input/h1;", "B", "d", "Landroidx/compose/ui/text/input/y0;", "C", "Landroidx/compose/foundation/text/s5;", "A", "Z", "y", "t", "D", "i", "Landroidx/compose/ui/text/input/m0;", "x", "Landroidx/compose/foundation/text/selection/s4;", "v", "Landroidx/compose/ui/text/input/u;", "u", "Landroidx/compose/ui/focus/k0;", "J1", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class d0 extends androidx.compose.ui.node.g1<r0> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f13826m = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.h1 f13827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.y0 f13828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.s5 f13829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f13830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f13831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f13832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.m0 f13833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.selection.s4 f13834j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.u f13835k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.focus.k0 f13836l;

    public d0(@qd.l androidx.compose.ui.text.input.h1 h1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.foundation.text.s5 s5Var, boolean z10, boolean z11, boolean z12, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l androidx.compose.foundation.text.selection.s4 s4Var, @qd.l androidx.compose.ui.text.input.u uVar, @qd.l androidx.compose.ui.focus.k0 k0Var) {
        this.f13827c = h1Var;
        this.f13828d = y0Var;
        this.f13829e = s5Var;
        this.f13830f = z10;
        this.f13831g = z11;
        this.f13832h = z12;
        this.f13833i = m0Var;
        this.f13834j = s4Var;
        this.f13835k = uVar;
        this.f13836l = k0Var;
    }

    public static d0 r(d0 d0Var, androidx.compose.ui.text.input.h1 h1Var, androidx.compose.ui.text.input.y0 y0Var, androidx.compose.foundation.text.s5 s5Var, boolean z10, boolean z11, boolean z12, androidx.compose.ui.text.input.m0 m0Var, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.input.u uVar, androidx.compose.ui.focus.k0 k0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            h1Var = d0Var.f13827c;
        }
        if ((i10 & 2) != 0) {
            y0Var = d0Var.f13828d;
        }
        if ((i10 & 4) != 0) {
            s5Var = d0Var.f13829e;
        }
        if ((i10 & 8) != 0) {
            z10 = d0Var.f13830f;
        }
        if ((i10 & 16) != 0) {
            z11 = d0Var.f13831g;
        }
        if ((i10 & 32) != 0) {
            z12 = d0Var.f13832h;
        }
        if ((i10 & 64) != 0) {
            m0Var = d0Var.f13833i;
        }
        if ((i10 & 128) != 0) {
            s4Var = d0Var.f13834j;
        }
        if ((i10 & 256) != 0) {
            uVar = d0Var.f13835k;
        }
        if ((i10 & 512) != 0) {
            k0Var = d0Var.f13836l;
        }
        androidx.compose.ui.focus.k0 k0Var2 = k0Var;
        d0Var.getClass();
        androidx.compose.foundation.text.selection.s4 s4Var2 = s4Var;
        boolean z13 = z12;
        androidx.compose.ui.text.input.u uVar2 = uVar;
        androidx.compose.ui.text.input.m0 m0Var2 = m0Var;
        boolean z14 = z11;
        androidx.compose.foundation.text.s5 s5Var2 = s5Var;
        return new d0(h1Var, y0Var, s5Var2, z10, z14, z13, m0Var2, s4Var2, uVar2, k0Var2);
    }

    @qd.l
    public final androidx.compose.foundation.text.s5 A() {
        return this.f13829e;
    }

    @qd.l
    public final androidx.compose.ui.text.input.h1 B() {
        return this.f13827c;
    }

    @qd.l
    public final androidx.compose.ui.text.input.y0 C() {
        return this.f13828d;
    }

    public final boolean D() {
        return this.f13832h;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l r0 r0Var) {
        r0Var.kd(this.f13827c, this.f13828d, this.f13829e, this.f13830f, this.f13831g, this.f13832h, this.f13833i, this.f13834j, this.f13835k, this.f13836l);
    }

    @qd.l
    public final androidx.compose.ui.focus.k0 J1() {
        return this.f13836l;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
    }

    @qd.l
    public final androidx.compose.ui.text.input.h1 e() {
        return this.f13827c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.g(this.f13827c, d0Var.f13827c) && Intrinsics.g(this.f13828d, d0Var.f13828d) && Intrinsics.g(this.f13829e, d0Var.f13829e) && this.f13830f == d0Var.f13830f && this.f13831g == d0Var.f13831g && this.f13832h == d0Var.f13832h && Intrinsics.g(this.f13833i, d0Var.f13833i) && Intrinsics.g(this.f13834j, d0Var.f13834j) && Intrinsics.g(this.f13835k, d0Var.f13835k) && Intrinsics.g(this.f13836l, d0Var.f13836l);
    }

    @qd.l
    public final androidx.compose.ui.focus.k0 f() {
        return this.f13836l;
    }

    @qd.l
    public final androidx.compose.ui.text.input.y0 g() {
        return this.f13828d;
    }

    @qd.l
    public final androidx.compose.foundation.text.s5 h() {
        return this.f13829e;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f13836l.hashCode() + ((this.f13835k.hashCode() + ((this.f13834j.hashCode() + ((this.f13833i.hashCode() + androidx.compose.animation.y2.a(this.f13832h, androidx.compose.animation.y2.a(this.f13831g, androidx.compose.animation.y2.a(this.f13830f, (this.f13829e.hashCode() + ((this.f13828d.hashCode() + (this.f13827c.hashCode() * 31)) * 31)) * 31, 31), 31), 31)) * 31)) * 31)) * 31);
    }

    public final boolean j() {
        return this.f13830f;
    }

    public final boolean k() {
        return this.f13831g;
    }

    public final boolean l() {
        return this.f13832h;
    }

    @qd.l
    public final androidx.compose.ui.text.input.m0 m() {
        return this.f13833i;
    }

    @qd.l
    public final androidx.compose.foundation.text.selection.s4 n() {
        return this.f13834j;
    }

    @qd.l
    public final androidx.compose.ui.text.input.u p() {
        return this.f13835k;
    }

    @qd.l
    public final d0 q(@qd.l androidx.compose.ui.text.input.h1 h1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.foundation.text.s5 s5Var, boolean z10, boolean z11, boolean z12, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l androidx.compose.foundation.text.selection.s4 s4Var, @qd.l androidx.compose.ui.text.input.u uVar, @qd.l androidx.compose.ui.focus.k0 k0Var) {
        return new d0(h1Var, y0Var, s5Var, z10, z11, z12, m0Var, s4Var, uVar, k0Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public r0 a() {
        return new r0(this.f13827c, this.f13828d, this.f13829e, this.f13830f, this.f13831g, this.f13832h, this.f13833i, this.f13834j, this.f13835k, this.f13836l);
    }

    public final boolean t() {
        return this.f13831g;
    }

    @qd.l
    public String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.f13827c + ", value=" + this.f13828d + ", state=" + this.f13829e + ", readOnly=" + this.f13830f + ", enabled=" + this.f13831g + ", isPassword=" + this.f13832h + ", offsetMapping=" + this.f13833i + ", manager=" + this.f13834j + ", imeOptions=" + this.f13835k + ", focusRequester=" + this.f13836l + ')';
    }

    @qd.l
    public final androidx.compose.ui.text.input.u u() {
        return this.f13835k;
    }

    @qd.l
    public final androidx.compose.foundation.text.selection.s4 v() {
        return this.f13834j;
    }

    @qd.l
    public final androidx.compose.ui.text.input.m0 x() {
        return this.f13833i;
    }

    public final boolean y() {
        return this.f13830f;
    }
}