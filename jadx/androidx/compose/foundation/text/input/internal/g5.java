package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bs\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u000b\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007HÂ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\tHÂ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000bHÂ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000bHÂ\u0003¢\u0006\u0004\b%\u0010$J\u0010\u0010&\u001a\u00020\u000eHÂ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0010HÂ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u000bHÂ\u0003¢\u0006\u0004\b*\u0010$J\u0010\u0010+\u001a\u00020\u0013HÂ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u000bHÂ\u0003¢\u0006\u0004\b-\u0010$J\u0018\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016HÂ\u0003¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0002H\u0016¢\u0006\u0004\b3\u00104J\u0013\u00106\u001a\u00020\u0017*\u000205H\u0016¢\u0006\u0004\b6\u00107J\u0094\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016HÆ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010;\u001a\u00020:HÖ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010>\u001a\u00020=HÖ\u0001¢\u0006\u0004\b>\u0010?J\u001a\u0010B\u001a\u00020\u000b2\b\u0010A\u001a\u0004\u0018\u00010@HÖ\u0003¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010DR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010GR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010HR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010IR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010LR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010IR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010MR\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010IR\u001c\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010N¨\u0006O"}, d2 = {"Landroidx/compose/foundation/text/input/internal/g5;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/text/input/internal/j6;", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/c;", "filter", "", "enabled", "readOnly", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/input/f;", "keyboardActionHandler", "singleLine", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "isPassword", "Lkotlinx/coroutines/flow/h0;", "", "stylusHandwritingTrigger", "<init>", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V", "e", "()Landroidx/compose/foundation/text/input/internal/n7;", "j", "()Landroidx/compose/foundation/text/input/internal/d7;", "k", "()Landroidx/compose/foundation/text/input/internal/selection/a0;", "l", "()Landroidx/compose/foundation/text/input/c;", "m", "()Z", "n", "p", "()Landroidx/compose/foundation/text/m5;", "q", "()Landroidx/compose/foundation/text/input/f;", "r", "f", "()Landroidx/compose/foundation/interaction/j;", "g", "h", "()Lkotlinx/coroutines/flow/h0;", "u", "()Landroidx/compose/foundation/text/input/internal/j6;", "node", "v", "(Landroidx/compose/foundation/text/input/internal/j6;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "s", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)Landroidx/compose/foundation/text/input/internal/g5;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/text/input/internal/n7;", "d", "Landroidx/compose/foundation/text/input/internal/d7;", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "Landroidx/compose/foundation/text/input/c;", "Z", "i", "Landroidx/compose/foundation/text/m5;", "Landroidx/compose/foundation/text/input/f;", "Landroidx/compose/foundation/interaction/j;", "Lkotlinx/coroutines/flow/h0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class g5 extends androidx.compose.ui.node.g1<j6> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f13957o = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final n7 f13958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final d7 f13959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.input.internal.selection.a0 f13960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.text.input.c f13961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f13962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f13963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.m5 f13964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.text.input.f f13965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f13966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.j f13967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f13968m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private final kotlinx.coroutines.flow.h0<Unit> f13969n;

    public g5(@qd.l n7 n7Var, @qd.l d7 d7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.m androidx.compose.foundation.text.input.c cVar, boolean z10, boolean z11, @qd.l androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, boolean z12, @qd.l androidx.compose.foundation.interaction.j jVar, boolean z13, @qd.m kotlinx.coroutines.flow.h0<Unit> h0Var) {
        this.f13958c = n7Var;
        this.f13959d = d7Var;
        this.f13960e = a0Var;
        this.f13961f = cVar;
        this.f13962g = z10;
        this.f13963h = z11;
        this.f13964i = m5Var;
        this.f13965j = fVar;
        this.f13966k = z12;
        this.f13967l = jVar;
        this.f13968m = z13;
        this.f13969n = h0Var;
    }

    private final n7 e() {
        return this.f13958c;
    }

    private final androidx.compose.foundation.interaction.j f() {
        return this.f13967l;
    }

    private final boolean g() {
        return this.f13968m;
    }

    private final kotlinx.coroutines.flow.h0<Unit> h() {
        return this.f13969n;
    }

    private final d7 j() {
        return this.f13959d;
    }

    private final androidx.compose.foundation.text.input.internal.selection.a0 k() {
        return this.f13960e;
    }

    private final androidx.compose.foundation.text.input.c l() {
        return this.f13961f;
    }

    private final boolean m() {
        return this.f13962g;
    }

    private final boolean n() {
        return this.f13963h;
    }

    private final androidx.compose.foundation.text.m5 p() {
        return this.f13964i;
    }

    private final androidx.compose.foundation.text.input.f q() {
        return this.f13965j;
    }

    private final boolean r() {
        return this.f13966k;
    }

    public static g5 t(g5 g5Var, n7 n7Var, d7 d7Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.foundation.text.input.c cVar, boolean z10, boolean z11, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, boolean z12, androidx.compose.foundation.interaction.j jVar, boolean z13, kotlinx.coroutines.flow.h0 h0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            n7Var = g5Var.f13958c;
        }
        if ((i10 & 2) != 0) {
            d7Var = g5Var.f13959d;
        }
        if ((i10 & 4) != 0) {
            a0Var = g5Var.f13960e;
        }
        if ((i10 & 8) != 0) {
            cVar = g5Var.f13961f;
        }
        if ((i10 & 16) != 0) {
            z10 = g5Var.f13962g;
        }
        if ((i10 & 32) != 0) {
            z11 = g5Var.f13963h;
        }
        if ((i10 & 64) != 0) {
            m5Var = g5Var.f13964i;
        }
        if ((i10 & 128) != 0) {
            fVar = g5Var.f13965j;
        }
        if ((i10 & 256) != 0) {
            z12 = g5Var.f13966k;
        }
        if ((i10 & 512) != 0) {
            jVar = g5Var.f13967l;
        }
        if ((i10 & 1024) != 0) {
            z13 = g5Var.f13968m;
        }
        if ((i10 & 2048) != 0) {
            h0Var = g5Var.f13969n;
        }
        kotlinx.coroutines.flow.h0 h0Var2 = h0Var;
        g5Var.getClass();
        androidx.compose.foundation.interaction.j jVar2 = jVar;
        androidx.compose.foundation.text.input.f fVar2 = fVar;
        boolean z14 = z11;
        boolean z15 = z13;
        boolean z16 = z12;
        androidx.compose.foundation.text.m5 m5Var2 = m5Var;
        boolean z17 = z10;
        androidx.compose.foundation.text.input.internal.selection.a0 a0Var2 = a0Var;
        return new g5(n7Var, d7Var, a0Var2, cVar, z17, z14, m5Var2, fVar2, z16, jVar2, z15, h0Var2);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g5)) {
            return false;
        }
        g5 g5Var = (g5) obj;
        return Intrinsics.g(this.f13958c, g5Var.f13958c) && Intrinsics.g(this.f13959d, g5Var.f13959d) && Intrinsics.g(this.f13960e, g5Var.f13960e) && Intrinsics.g(this.f13961f, g5Var.f13961f) && this.f13962g == g5Var.f13962g && this.f13963h == g5Var.f13963h && Intrinsics.g(this.f13964i, g5Var.f13964i) && Intrinsics.g(this.f13965j, g5Var.f13965j) && this.f13966k == g5Var.f13966k && Intrinsics.g(this.f13967l, g5Var.f13967l) && this.f13968m == g5Var.f13968m && Intrinsics.g(this.f13969n, g5Var.f13969n);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = (this.f13960e.hashCode() + ((this.f13959d.hashCode() + (this.f13958c.hashCode() * 31)) * 31)) * 31;
        androidx.compose.foundation.text.input.c cVar = this.f13961f;
        int iHashCode2 = (this.f13964i.hashCode() + androidx.compose.animation.y2.a(this.f13963h, androidx.compose.animation.y2.a(this.f13962g, (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31, 31), 31)) * 31;
        androidx.compose.foundation.text.input.f fVar = this.f13965j;
        int iA = androidx.compose.animation.y2.a(this.f13968m, (this.f13967l.hashCode() + androidx.compose.animation.y2.a(this.f13966k, (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31, 31)) * 31, 31);
        kotlinx.coroutines.flow.h0<Unit> h0Var = this.f13969n;
        return iA + (h0Var != null ? h0Var.hashCode() : 0);
    }

    @qd.l
    public final g5 s(@qd.l n7 n7Var, @qd.l d7 d7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.m androidx.compose.foundation.text.input.c cVar, boolean z10, boolean z11, @qd.l androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, boolean z12, @qd.l androidx.compose.foundation.interaction.j jVar, boolean z13, @qd.m kotlinx.coroutines.flow.h0<Unit> h0Var) {
        return new g5(n7Var, d7Var, a0Var, cVar, z10, z11, m5Var, fVar, z12, jVar, z13, h0Var);
    }

    @qd.l
    public String toString() {
        return "TextFieldDecoratorModifier(textFieldState=" + this.f13958c + ", textLayoutState=" + this.f13959d + ", textFieldSelectionState=" + this.f13960e + ", filter=" + this.f13961f + ", enabled=" + this.f13962g + ", readOnly=" + this.f13963h + ", keyboardOptions=" + this.f13964i + ", keyboardActionHandler=" + this.f13965j + ", singleLine=" + this.f13966k + ", interactionSource=" + this.f13967l + ", isPassword=" + this.f13968m + ", stylusHandwritingTrigger=" + this.f13969n + ')';
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public j6 a() {
        return new j6(this.f13958c, this.f13959d, this.f13960e, this.f13961f, this.f13962g, this.f13963h, this.f13964i, this.f13965j, this.f13966k, this.f13967l, this.f13968m, this.f13969n);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l j6 j6Var) {
        j6Var.ke(this.f13958c, this.f13959d, this.f13960e, this.f13961f, this.f13962g, this.f13963h, this.f13964i, this.f13965j, this.f13966k, this.f13967l, this.f13968m, this.f13969n);
    }
}