package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextFieldCoreModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0006HÂ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\nHÂ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\fHÂ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b$\u0010\u001aJ\u0010\u0010%\u001a\u00020\u000fHÂ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0011HÂ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0013HÂ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0015HÂ\u0003¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0002H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b1\u00102J\u0013\u00104\u001a\u000200*\u000203H\u0016¢\u0006\u0004\b4\u00105J\u0080\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00109\u001a\u000208HÖ\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010<\u001a\u00020;HÖ\u0001¢\u0006\u0004\b<\u0010=J\u001a\u0010@\u001a\u00020\u00032\b\u0010?\u001a\u0004\u0018\u00010>HÖ\u0003¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010BR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010ER\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010FR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010GR\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010BR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010IR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010JR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010KR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010L¨\u0006M"}, d2 = {"Landroidx/compose/foundation/text/input/internal/y4;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/text/input/internal/e5;", "", "isFocused", "isDragHovered", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Landroidx/compose/ui/graphics/x1;", "cursorBrush", "writeable", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "toolbarRequester", "Landroidx/compose/foundation/text/selection/b0;", "platformSelectionBehaviors", "<init>", "(ZZLandroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/graphics/x1;ZLandroidx/compose/foundation/m6;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/text/contextmenu/modifier/u;Landroidx/compose/foundation/text/selection/b0;)V", "e", "()Z", "h", "j", "()Landroidx/compose/foundation/text/input/internal/d7;", "k", "()Landroidx/compose/foundation/text/input/internal/n7;", "l", "()Landroidx/compose/foundation/text/input/internal/selection/a0;", "m", "()Landroidx/compose/ui/graphics/x1;", "n", "p", "()Landroidx/compose/foundation/m6;", "q", "()Landroidx/compose/foundation/gestures/u3;", "f", "()Landroidx/compose/foundation/text/contextmenu/modifier/u;", "g", "()Landroidx/compose/foundation/text/selection/b0;", "t", "()Landroidx/compose/foundation/text/input/internal/e5;", "node", "", "u", "(Landroidx/compose/foundation/text/input/internal/e5;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "r", "(ZZLandroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/graphics/x1;ZLandroidx/compose/foundation/m6;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/text/contextmenu/modifier/u;Landroidx/compose/foundation/text/selection/b0;)Landroidx/compose/foundation/text/input/internal/y4;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "Landroidx/compose/foundation/text/input/internal/d7;", "Landroidx/compose/foundation/text/input/internal/n7;", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "Landroidx/compose/ui/graphics/x1;", "i", "Landroidx/compose/foundation/m6;", "Landroidx/compose/foundation/gestures/u3;", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "Landroidx/compose/foundation/text/selection/b0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class y4 extends androidx.compose.ui.node.g1<e5> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f14573n = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f14574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f14575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final d7 f14576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final n7 f14577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.input.internal.selection.a0 f14578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.x1 f14579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f14580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.m6 f14581j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.u3 f14582k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.contextmenu.modifier.u f14583l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.text.selection.b0 f14584m;

    public y4(boolean z10, boolean z11, @qd.l d7 d7Var, @qd.l n7 n7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.l androidx.compose.ui.graphics.x1 x1Var, boolean z12, @qd.l androidx.compose.foundation.m6 m6Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, @qd.l androidx.compose.foundation.text.contextmenu.modifier.u uVar, @qd.m androidx.compose.foundation.text.selection.b0 b0Var) {
        this.f14574c = z10;
        this.f14575d = z11;
        this.f14576e = d7Var;
        this.f14577f = n7Var;
        this.f14578g = a0Var;
        this.f14579h = x1Var;
        this.f14580i = z12;
        this.f14581j = m6Var;
        this.f14582k = u3Var;
        this.f14583l = uVar;
        this.f14584m = b0Var;
    }

    private final boolean e() {
        return this.f14574c;
    }

    private final androidx.compose.foundation.text.contextmenu.modifier.u f() {
        return this.f14583l;
    }

    private final androidx.compose.foundation.text.selection.b0 g() {
        return this.f14584m;
    }

    private final boolean h() {
        return this.f14575d;
    }

    private final d7 j() {
        return this.f14576e;
    }

    private final n7 k() {
        return this.f14577f;
    }

    private final androidx.compose.foundation.text.input.internal.selection.a0 l() {
        return this.f14578g;
    }

    private final androidx.compose.ui.graphics.x1 m() {
        return this.f14579h;
    }

    private final boolean n() {
        return this.f14580i;
    }

    private final androidx.compose.foundation.m6 p() {
        return this.f14581j;
    }

    private final androidx.compose.foundation.gestures.u3 q() {
        return this.f14582k;
    }

    public static y4 s(y4 y4Var, boolean z10, boolean z11, d7 d7Var, n7 n7Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.ui.graphics.x1 x1Var, boolean z12, androidx.compose.foundation.m6 m6Var, androidx.compose.foundation.gestures.u3 u3Var, androidx.compose.foundation.text.contextmenu.modifier.u uVar, androidx.compose.foundation.text.selection.b0 b0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = y4Var.f14574c;
        }
        if ((i10 & 2) != 0) {
            z11 = y4Var.f14575d;
        }
        if ((i10 & 4) != 0) {
            d7Var = y4Var.f14576e;
        }
        if ((i10 & 8) != 0) {
            n7Var = y4Var.f14577f;
        }
        if ((i10 & 16) != 0) {
            a0Var = y4Var.f14578g;
        }
        if ((i10 & 32) != 0) {
            x1Var = y4Var.f14579h;
        }
        if ((i10 & 64) != 0) {
            z12 = y4Var.f14580i;
        }
        if ((i10 & 128) != 0) {
            m6Var = y4Var.f14581j;
        }
        if ((i10 & 256) != 0) {
            u3Var = y4Var.f14582k;
        }
        if ((i10 & 512) != 0) {
            uVar = y4Var.f14583l;
        }
        if ((i10 & 1024) != 0) {
            b0Var = y4Var.f14584m;
        }
        androidx.compose.foundation.text.selection.b0 b0Var2 = b0Var;
        y4Var.getClass();
        androidx.compose.foundation.text.contextmenu.modifier.u uVar2 = uVar;
        androidx.compose.foundation.m6 m6Var2 = m6Var;
        androidx.compose.ui.graphics.x1 x1Var2 = x1Var;
        androidx.compose.foundation.gestures.u3 u3Var2 = u3Var;
        boolean z13 = z12;
        androidx.compose.foundation.text.input.internal.selection.a0 a0Var2 = a0Var;
        d7 d7Var2 = d7Var;
        return new y4(z10, z11, d7Var2, n7Var, a0Var2, x1Var2, z13, m6Var2, u3Var2, uVar2, b0Var2);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y4)) {
            return false;
        }
        y4 y4Var = (y4) obj;
        return this.f14574c == y4Var.f14574c && this.f14575d == y4Var.f14575d && Intrinsics.g(this.f14576e, y4Var.f14576e) && Intrinsics.g(this.f14577f, y4Var.f14577f) && Intrinsics.g(this.f14578g, y4Var.f14578g) && Intrinsics.g(this.f14579h, y4Var.f14579h) && this.f14580i == y4Var.f14580i && Intrinsics.g(this.f14581j, y4Var.f14581j) && this.f14582k == y4Var.f14582k && Intrinsics.g(this.f14583l, y4Var.f14583l) && Intrinsics.g(this.f14584m, y4Var.f14584m);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = (this.f14583l.hashCode() + ((this.f14582k.hashCode() + ((this.f14581j.hashCode() + androidx.compose.animation.y2.a(this.f14580i, (this.f14579h.hashCode() + ((this.f14578g.hashCode() + ((this.f14577f.hashCode() + ((this.f14576e.hashCode() + androidx.compose.animation.y2.a(this.f14575d, Boolean.hashCode(this.f14574c) * 31, 31)) * 31)) * 31)) * 31)) * 31, 31)) * 31)) * 31)) * 31;
        androidx.compose.foundation.text.selection.b0 b0Var = this.f14584m;
        return iHashCode + (b0Var == null ? 0 : b0Var.hashCode());
    }

    @qd.l
    public final y4 r(boolean z10, boolean z11, @qd.l d7 d7Var, @qd.l n7 n7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.l androidx.compose.ui.graphics.x1 x1Var, boolean z12, @qd.l androidx.compose.foundation.m6 m6Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, @qd.l androidx.compose.foundation.text.contextmenu.modifier.u uVar, @qd.m androidx.compose.foundation.text.selection.b0 b0Var) {
        return new y4(z10, z11, d7Var, n7Var, a0Var, x1Var, z12, m6Var, u3Var, uVar, b0Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public e5 a() {
        return new e5(this.f14574c, this.f14575d, this.f14576e, this.f14577f, this.f14578g, this.f14579h, this.f14580i, this.f14581j, this.f14582k, this.f14583l, this.f14584m);
    }

    @qd.l
    public String toString() {
        return "TextFieldCoreModifier(isFocused=" + this.f14574c + ", isDragHovered=" + this.f14575d + ", textLayoutState=" + this.f14576e + ", textFieldState=" + this.f14577f + ", textFieldSelectionState=" + this.f14578g + ", cursorBrush=" + this.f14579h + ", writeable=" + this.f14580i + ", scrollState=" + this.f14581j + ", orientation=" + this.f14582k + ", toolbarRequester=" + this.f14583l + ", platformSelectionBehaviors=" + this.f14584m + ')';
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l e5 e5Var) {
        e5Var.Kc(this.f14574c, this.f14575d, this.f14576e, this.f14577f, this.f14578g, this.f14579h, this.f14580i, this.f14581j, this.f14582k, this.f14583l, this.f14584m);
    }
}