package androidx.compose.material;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b$\u0010\u001fJ-\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b%\u0010#J-\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b&\u0010#J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b)\u0010(J-\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b+\u0010#J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b,\u0010(J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b-\u0010(J\u001a\u00100\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u00010.H\u0096\u0002¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00105R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00105R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00105R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00105R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00105R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00105R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00105R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00105R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00105R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00105R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00105R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00105R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00105R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00105R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00105R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00105R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00105R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00105R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00105R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00105¨\u0006B²\u0006\f\u0010A\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/p7;", "Landroidx/compose/material/zn;", "Landroidx/compose/ui/graphics/h2;", "textColor", "disabledTextColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "errorIndicatorColor", "disabledIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "backgroundColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "<init>", "(JJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "isError", "Landroidx/compose/runtime/d9;", "b", "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "d", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "f", "j", "e", "a", "(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "g", "error", "h", "c", "i", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "focused", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/DefaultTextFieldColors\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,970:1\n85#2:971\n85#2:972\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/DefaultTextFieldColors\n*L\n837#1:971\n869#1:972\n*E\n"})
final class p7 implements zn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f18597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f18598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f18599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f18600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f18601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f18602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f18603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f18604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f18605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f18606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f18607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f18608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f18609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f18610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f18611t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f18612u;

    public /* synthetic */ p7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30);
    }

    private static final boolean k(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    private static final boolean l(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 38667, key = -1423938813, startOffset = 38555)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> a(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1423938813);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1423938813, i10, -1, "androidx.compose.material.DefaultTextFieldColors.backgroundColor (TextFieldDefaults.kt:853)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(this.f18606o), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 36640, key = 1016171324, startOffset = 36339)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> b(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1016171324);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1016171324, i10, -1, "androidx.compose.material.DefaultTextFieldColors.leadingIconColor (TextFieldDefaults.kt:778)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18601j : z11 ? this.f18602k : this.f18600i), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 39545, key = 9804418, startOffset = 39409)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> c(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(9804418);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(9804418, i10, -1, "androidx.compose.material.DefaultTextFieldColors.textColor (TextFieldDefaults.kt:881)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f18592a : this.f18593b), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 37041, key = -1519634405, startOffset = 36671)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1519634405);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1519634405, i10, -1, "androidx.compose.material.DefaultTextFieldColors.leadingIconColor (TextFieldDefaults.kt:793)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18601j : z11 ? this.f18602k : this.f18600i), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 38524, key = 998675979, startOffset = 37866)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> e(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW;
        h0Var.N(998675979);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(998675979, i10, -1, "androidx.compose.material.DefaultTextFieldColors.indicatorColor (TextFieldDefaults.kt:835)");
        }
        long j10 = !z10 ? this.f18599h : z11 ? this.f18598g : k(androidx.compose.foundation.interaction.d.a(hVar, h0Var, (i10 >> 6) & 14)) ? this.f18596e : this.f18597f;
        if (z10) {
            h0Var.N(318120148);
            h0Var2 = h0Var;
            d9VarW = androidx.compose.animation.i2.c(j10, androidx.compose.animation.core.o.t(150, 0, null, 6, null), null, null, h0Var2, 48, 12);
            h0Var2.J();
        } else {
            h0Var2 = h0Var;
            h0Var2.N(318223006);
            d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(j10), h0Var2, 0);
            h0Var2.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var2.J();
        return d9VarW;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p7.class != obj.getClass()) {
            return false;
        }
        p7 p7Var = (p7) obj;
        return androidx.compose.ui.graphics.h2.y(this.f18592a, p7Var.f18592a) && ULong.o(this.f18593b, p7Var.f18593b) && ULong.o(this.f18594c, p7Var.f18594c) && ULong.o(this.f18595d, p7Var.f18595d) && ULong.o(this.f18596e, p7Var.f18596e) && ULong.o(this.f18597f, p7Var.f18597f) && ULong.o(this.f18598g, p7Var.f18598g) && ULong.o(this.f18599h, p7Var.f18599h) && ULong.o(this.f18600i, p7Var.f18600i) && ULong.o(this.f18601j, p7Var.f18601j) && ULong.o(this.f18602k, p7Var.f18602k) && ULong.o(this.f18603l, p7Var.f18603l) && ULong.o(this.f18604m, p7Var.f18604m) && ULong.o(this.f18605n, p7Var.f18605n) && ULong.o(this.f18606o, p7Var.f18606o) && ULong.o(this.f18607p, p7Var.f18607p) && ULong.o(this.f18608q, p7Var.f18608q) && ULong.o(this.f18609r, p7Var.f18609r) && ULong.o(this.f18610s, p7Var.f18610s) && ULong.o(this.f18611t, p7Var.f18611t) && ULong.o(this.f18612u, p7Var.f18612u);
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 37430, key = 225259054, startOffset = 37125)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> f(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(225259054);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(225259054, i10, -1, "androidx.compose.material.DefaultTextFieldColors.trailingIconColor (TextFieldDefaults.kt:805)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18604m : z11 ? this.f18605n : this.f18603l), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 38855, key = 264799724, startOffset = 38698)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> g(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(264799724);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(264799724, i10, -1, "androidx.compose.material.DefaultTextFieldColors.placeholderColor (TextFieldDefaults.kt:858)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f18611t : this.f18612u), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 39378, key = 727091888, startOffset = 38886)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> h(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(727091888);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(727091888, i10, -1, "androidx.compose.material.DefaultTextFieldColors.labelColor (TextFieldDefaults.kt:867)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18609r : z11 ? this.f18610s : l(androidx.compose.foundation.interaction.d.a(hVar, h0Var, (i10 >> 6) & 14)) ? this.f18607p : this.f18608q), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    public int hashCode() {
        return ULong.u(this.f18612u) + androidx.compose.animation.d1.a(this.f18611t, androidx.compose.animation.d1.a(this.f18610s, androidx.compose.animation.d1.a(this.f18609r, androidx.compose.animation.d1.a(this.f18608q, androidx.compose.animation.d1.a(this.f18607p, androidx.compose.animation.d1.a(this.f18606o, androidx.compose.animation.d1.a(this.f18605n, androidx.compose.animation.d1.a(this.f18604m, androidx.compose.animation.d1.a(this.f18603l, androidx.compose.animation.d1.a(this.f18602k, androidx.compose.animation.d1.a(this.f18601j, androidx.compose.animation.d1.a(this.f18600i, androidx.compose.animation.d1.a(this.f18599h, androidx.compose.animation.d1.a(this.f18598g, androidx.compose.animation.d1.a(this.f18597f, androidx.compose.animation.d1.a(this.f18596e, androidx.compose.animation.d1.a(this.f18595d, androidx.compose.animation.d1.a(this.f18594c, androidx.compose.animation.d1.a(this.f18593b, androidx.compose.ui.graphics.h2.K(this.f18592a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 39715, key = -1446422485, startOffset = 39576)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> i(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1446422485);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1446422485, i10, -1, "androidx.compose.material.DefaultTextFieldColors.cursorColor (TextFieldDefaults.kt:886)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f18595d : this.f18594c), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 37835, key = 1383318157, startOffset = 37461)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> j(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1383318157);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1383318157, i10, -1, "androidx.compose.material.DefaultTextFieldColors.trailingIconColor (TextFieldDefaults.kt:820)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18604m : z11 ? this.f18605n : this.f18603l), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    private p7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30) {
        this.f18592a = j10;
        this.f18593b = j11;
        this.f18594c = j12;
        this.f18595d = j13;
        this.f18596e = j14;
        this.f18597f = j15;
        this.f18598g = j16;
        this.f18599h = j17;
        this.f18600i = j18;
        this.f18601j = j19;
        this.f18602k = j20;
        this.f18603l = j21;
        this.f18604m = j22;
        this.f18605n = j23;
        this.f18606o = j24;
        this.f18607p = j25;
        this.f18608q = j26;
        this.f18609r = j27;
        this.f18610s = j28;
        this.f18611t = j29;
        this.f18612u = j30;
    }
}