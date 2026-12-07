package androidx.compose.material;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0003\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0017¢\u0006\u0004\b!\u0010 J-\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b$\u0010%J-\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b&\u0010%J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b)\u0010(J-\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b+\u0010%J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b,\u0010(J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001bH\u0017¢\u0006\u0004\b-\u0010(J\u001a\u00100\u001a\u00020\u001b2\b\u0010/\u001a\u0004\u0018\u00010.H\u0096\u0002¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00105R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00105R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00105R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00105R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00105R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00105R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00105R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00105R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00105R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00105R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00105R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00105R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00105R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00105R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00105R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00105R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00105R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00105R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00105R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00105R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00105¨\u0006D²\u0006\f\u0010C\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010C\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010C\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/q7;", "Landroidx/compose/material/zn;", "Landroidx/compose/ui/graphics/h2;", "textColor", "disabledTextColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "errorIndicatorColor", "disabledIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "focusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "backgroundColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "isError", "Landroidx/compose/runtime/d9;", "b", "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "f", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "j", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "e", "a", "(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "g", "error", "h", "c", "i", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "d", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "focused", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material/DefaultTextFieldForExposedDropdownMenusColors\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,671:1\n85#2:672\n85#2:673\n85#2:674\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material/DefaultTextFieldForExposedDropdownMenusColors\n*L\n533#1:672\n551#1:673\n583#1:674\n*E\n"})
final class q7 implements zn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f18833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f18834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f18835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f18836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f18837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f18838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f18839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f18840m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f18841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f18842o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f18843p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f18844q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f18845r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f18846s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f18847t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f18848u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f18849v;

    public /* synthetic */ q7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31);
    }

    private static final boolean k(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    private static final boolean l(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    private static final boolean m(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 26652, key = -28962788, startOffset = 26540)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> a(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-28962788);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-28962788, i10, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.backgroundColor (ExposedDropdownMenu.kt:567)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(this.f18843p), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 24906, key = -776179197, startOffset = 24605)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> b(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-776179197);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-776179197, i10, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.leadingIconColor (ExposedDropdownMenu.kt:504)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18837j : z11 ? this.f18838k : this.f18836i), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 27530, key = 394526077, startOffset = 27394)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> c(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(394526077);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(394526077, i10, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.textColor (ExposedDropdownMenu.kt:595)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f18828a : this.f18829b), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 26509, key = 476110356, startOffset = 25851)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> e(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW;
        h0Var.N(476110356);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(476110356, i10, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.indicatorColor (ExposedDropdownMenu.kt:549)");
        }
        long j10 = !z10 ? this.f18835h : z11 ? this.f18834g : k(androidx.compose.foundation.interaction.d.a(hVar, h0Var, (i10 >> 6) & 14)) ? this.f18832e : this.f18833f;
        if (z10) {
            h0Var.N(1822093355);
            h0Var2 = h0Var;
            d9VarW = androidx.compose.animation.i2.c(j10, androidx.compose.animation.core.o.t(150, 0, null, 6, null), null, null, h0Var2, 48, 12);
            h0Var2.J();
        } else {
            h0Var2 = h0Var;
            h0Var2.N(1822196213);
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
        if (obj == null || q7.class != obj.getClass()) {
            return false;
        }
        q7 q7Var = (q7) obj;
        return androidx.compose.ui.graphics.h2.y(this.f18828a, q7Var.f18828a) && ULong.o(this.f18829b, q7Var.f18829b) && ULong.o(this.f18830c, q7Var.f18830c) && ULong.o(this.f18831d, q7Var.f18831d) && ULong.o(this.f18832e, q7Var.f18832e) && ULong.o(this.f18833f, q7Var.f18833f) && ULong.o(this.f18834g, q7Var.f18834g) && ULong.o(this.f18835h, q7Var.f18835h) && ULong.o(this.f18836i, q7Var.f18836i) && ULong.o(this.f18837j, q7Var.f18837j) && ULong.o(this.f18838k, q7Var.f18838k) && ULong.o(this.f18839l, q7Var.f18839l) && ULong.o(this.f18840m, q7Var.f18840m) && ULong.o(this.f18841n, q7Var.f18841n) && ULong.o(this.f18842o, q7Var.f18842o) && ULong.o(this.f18843p, q7Var.f18843p) && ULong.o(this.f18844q, q7Var.f18844q) && ULong.o(this.f18845r, q7Var.f18845r) && ULong.o(this.f18846s, q7Var.f18846s) && ULong.o(this.f18847t, q7Var.f18847t) && ULong.o(this.f18848u, q7Var.f18848u) && ULong.o(this.f18849v, q7Var.f18849v);
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 25295, key = 1665901393, startOffset = 24990)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> f(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1665901393);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1665901393, i10, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.trailingIconColor (ExposedDropdownMenu.kt:516)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18841n : z11 ? this.f18842o : this.f18839l), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 26840, key = 1742462291, startOffset = 26683)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> g(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1742462291);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1742462291, i10, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.placeholderColor (ExposedDropdownMenu.kt:572)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f18848u : this.f18849v), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 27363, key = -1749156593, startOffset = 26871)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> h(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1749156593);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1749156593, i10, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.labelColor (ExposedDropdownMenu.kt:581)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18846s : z11 ? this.f18847t : l(androidx.compose.foundation.interaction.d.a(hVar, h0Var, (i10 >> 6) & 14)) ? this.f18844q : this.f18845r), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    public int hashCode() {
        return ULong.u(this.f18849v) + androidx.compose.animation.d1.a(this.f18848u, androidx.compose.animation.d1.a(this.f18847t, androidx.compose.animation.d1.a(this.f18846s, androidx.compose.animation.d1.a(this.f18845r, androidx.compose.animation.d1.a(this.f18844q, androidx.compose.animation.d1.a(this.f18843p, androidx.compose.animation.d1.a(this.f18842o, androidx.compose.animation.d1.a(this.f18841n, androidx.compose.animation.d1.a(this.f18840m, androidx.compose.animation.d1.a(this.f18839l, androidx.compose.animation.d1.a(this.f18838k, androidx.compose.animation.d1.a(this.f18837j, androidx.compose.animation.d1.a(this.f18836i, androidx.compose.animation.d1.a(this.f18835h, androidx.compose.animation.d1.a(this.f18834g, androidx.compose.animation.d1.a(this.f18833f, androidx.compose.animation.d1.a(this.f18832e, androidx.compose.animation.d1.a(this.f18831d, androidx.compose.animation.d1.a(this.f18830c, androidx.compose.animation.d1.a(this.f18829b, androidx.compose.ui.graphics.h2.K(this.f18828a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 27700, key = -930693132, startOffset = 27561)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> i(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-930693132);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-930693132, i10, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.cursorColor (ExposedDropdownMenu.kt:600)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(z10 ? this.f18831d : this.f18830c), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.zn
    @androidx.compose.runtime.internal.k0(endOffset = 25820, key = 79259602, startOffset = 25326)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> j(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(79259602);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(79259602, i10, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.trailingIconColor (ExposedDropdownMenu.kt:531)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18841n : z11 ? this.f18842o : m(androidx.compose.foundation.interaction.d.a(hVar, h0Var, (i10 >> 6) & 14)) ? this.f18840m : this.f18839l), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    private q7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31) {
        this.f18828a = j10;
        this.f18829b = j11;
        this.f18830c = j12;
        this.f18831d = j13;
        this.f18832e = j14;
        this.f18833f = j15;
        this.f18834g = j16;
        this.f18835h = j17;
        this.f18836i = j18;
        this.f18837j = j19;
        this.f18838k = j20;
        this.f18839l = j21;
        this.f18840m = j22;
        this.f18841n = j23;
        this.f18842o = j24;
        this.f18843p = j25;
        this.f18844q = j26;
        this.f18845r = j27;
        this.f18846s = j28;
        this.f18847t = j29;
        this.f18848u = j30;
        this.f18849v = j31;
    }
}