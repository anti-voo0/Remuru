package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.r8;
import androidx.compose.ui.text.input.b0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CoreTextFieldSemanticsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b<\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ]\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00103\u001a\u0004\b<\u00105\"\u0004\b=\u00107R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u00105¨\u0006X"}, d2 = {"Landroidx/compose/foundation/text/input/internal/r0;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/text/input/h1;", "transformedText", "Landroidx/compose/ui/text/input/y0;", "value", "Landroidx/compose/foundation/text/s5;", "state", "", "readOnly", "enabled", "isPassword", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/foundation/text/selection/s4;", "manager", "Landroidx/compose/ui/text/input/u;", "imeOptions", "Landroidx/compose/ui/focus/k0;", "focusRequester", "<init>", "(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V", "", "text", "", "Yc", "(Landroidx/compose/foundation/text/s5;Ljava/lang/String;ZZ)V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "kd", "s", "Landroidx/compose/ui/text/input/h1;", "Wc", "()Landroidx/compose/ui/text/input/h1;", "id", "(Landroidx/compose/ui/text/input/h1;)V", "t", "Landroidx/compose/ui/text/input/y0;", "Xc", "()Landroidx/compose/ui/text/input/y0;", "jd", "(Landroidx/compose/ui/text/input/y0;)V", "u", "Landroidx/compose/foundation/text/s5;", "Vc", "()Landroidx/compose/foundation/text/s5;", "hd", "(Landroidx/compose/foundation/text/s5;)V", "v", "Z", "Uc", "()Z", "gd", "(Z)V", "w", "Qc", "ad", "x", "Zc", "fd", "y", "Landroidx/compose/ui/text/input/m0;", "Tc", "()Landroidx/compose/ui/text/input/m0;", "ed", "(Landroidx/compose/ui/text/input/m0;)V", "z", "Landroidx/compose/foundation/text/selection/s4;", "Sc", "()Landroidx/compose/foundation/text/selection/s4;", "dd", "(Landroidx/compose/foundation/text/selection/s4;)V", "A", "Landroidx/compose/ui/text/input/u;", "Rc", "()Landroidx/compose/ui/text/input/u;", "cd", "(Landroidx/compose/ui/text/input/u;)V", "B", "Landroidx/compose/ui/focus/k0;", "J1", "()Landroidx/compose/ui/focus/k0;", "bd", "(Landroidx/compose/ui/focus/k0;)V", "W5", "shouldMergeDescendantSemantics", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nCoreTextFieldSemanticsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextFieldSemanticsModifier.kt\nandroidx/compose/foundation/text/input/internal/CoreTextFieldSemanticsModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,362:1\n1#2:363\n*E\n"})
public final class r0 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.k2 {
    public static final int C = 8;

    @qd.l
    private androidx.compose.ui.text.input.u A;

    @qd.l
    private androidx.compose.ui.focus.k0 B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.input.h1 f14172s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.input.y0 f14173t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.text.s5 f14174u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f14175v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14176w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14177x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.input.m0 f14178y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.text.selection.s4 f14179z;

    public r0(@qd.l androidx.compose.ui.text.input.h1 h1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.foundation.text.s5 s5Var, boolean z10, boolean z11, boolean z12, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l androidx.compose.foundation.text.selection.s4 s4Var, @qd.l androidx.compose.ui.text.input.u uVar, @qd.l androidx.compose.ui.focus.k0 k0Var) {
        this.f14172s = h1Var;
        this.f14173t = y0Var;
        this.f14174u = s5Var;
        this.f14175v = z10;
        this.f14176w = z11;
        this.f14177x = z12;
        this.f14178y = m0Var;
        this.f14179z = s4Var;
        this.A = uVar;
        this.B = k0Var;
        s4Var.Z0(new Function0() { // from class: androidx.compose.foundation.text.input.internal.i0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.compose.ui.node.k.t(this.f13987a);
                return Unit.f107790a;
            }
        });
    }

    public static /* synthetic */ boolean Ac(r0 r0Var) {
        Pc(r0Var);
        return true;
    }

    public static /* synthetic */ boolean Bc(r0 r0Var) {
        Nc(r0Var);
        return true;
    }

    public static Unit Dc(r0 r0Var) {
        androidx.compose.ui.node.k.t(r0Var);
        return Unit.f107790a;
    }

    private static final Unit Ec(r0 r0Var) {
        androidx.compose.ui.node.k.t(r0Var);
        return Unit.f107790a;
    }

    private static final boolean Fc(r0 r0Var, androidx.compose.ui.autofill.b0 b0Var) {
        r0Var.f14174u.P(true);
        r0Var.f14174u.J(true);
        androidx.compose.foundation.text.s5 s5Var = r0Var.f14174u;
        CharSequence charSequenceC = b0Var.c();
        Intrinsics.n(charSequenceC, "null cannot be cast to non-null type kotlin.String");
        r0Var.Yc(s5Var, (String) charSequenceC, r0Var.f14175v, r0Var.f14176w);
        return true;
    }

    private static final boolean Gc(r0 r0Var) {
        r0Var.f14179z.I();
        return true;
    }

    private static final boolean Hc(r0 r0Var) {
        r0Var.f14179z.G0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Ic(r0 r0Var, List list) {
        if (r0Var.f14174u.n() == null) {
            return false;
        }
        r8 r8VarN = r0Var.f14174u.n();
        Intrinsics.m(r8VarN);
        list.add(r8VarN.i());
        return true;
    }

    private static final boolean Jc(r0 r0Var, androidx.compose.ui.text.f fVar) {
        r0Var.Yc(r0Var.f14174u, fVar.m(), r0Var.f14175v, r0Var.f14176w);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Kc(r0 r0Var, androidx.compose.ui.semantics.k0 k0Var, androidx.compose.ui.text.f fVar) {
        if (r0Var.f14175v || !r0Var.f14176w) {
            return false;
        }
        androidx.compose.ui.text.input.g1 g1VarJ = r0Var.f14174u.j();
        if (g1VarJ != null) {
            androidx.compose.foundation.text.y6.f16043a.k(CollectionsKt.Q(new androidx.compose.ui.text.input.p(), new androidx.compose.ui.text.input.b(fVar, 1)), r0Var.f14174u.s(), r0Var.f14174u.r(), g1VarJ);
        } else {
            String string = StringsKt.d5(r0Var.f14173t.m(), androidx.compose.ui.text.t4.n(r0Var.f14173t.l()), (int) (r0Var.f14173t.l() & 4294967295L), fVar).toString();
            int length = fVar.length() + ((int) (r0Var.f14173t.l() >> 32));
            r0Var.f14174u.r().invoke(new androidx.compose.ui.text.input.y0(string, androidx.compose.ui.text.u4.b(length, length), (androidx.compose.ui.text.t4) null, 4, (DefaultConstructorMarker) null));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Lc(r0 r0Var, int i10, int i11, boolean z10) {
        if (!z10) {
            i10 = r0Var.f14178y.a(i10);
        }
        if (!z10) {
            i11 = r0Var.f14178y.a(i11);
        }
        if (!r0Var.f14176w) {
            return false;
        }
        if (i10 == androidx.compose.ui.text.t4.n(r0Var.f14173t.l()) && i11 == ((int) (r0Var.f14173t.l() & 4294967295L))) {
            return false;
        }
        if (Math.min(i10, i11) < 0 || Math.max(i10, i11) > r0Var.f14173t.j().length()) {
            r0Var.f14179z.O();
            return false;
        }
        if (z10 || i10 == i11) {
            r0Var.f14179z.O();
        } else {
            androidx.compose.foundation.text.selection.s4.N(r0Var.f14179z, false, 1, null);
        }
        r0Var.f14174u.r().invoke(new androidx.compose.ui.text.input.y0(r0Var.f14173t.j(), androidx.compose.ui.text.u4.b(i10, i11), (androidx.compose.ui.text.t4) null, 4, (DefaultConstructorMarker) null));
        return true;
    }

    private static final boolean Mc(r0 r0Var) {
        r0Var.f14174u.p().invoke(androidx.compose.ui.text.input.t.j(r0Var.A.k()));
        return true;
    }

    private static final boolean Nc(r0 r0Var) {
        androidx.compose.foundation.text.f4.h0(r0Var.f14174u, r0Var.B, !r0Var.f14175v);
        return true;
    }

    private static final boolean Oc(r0 r0Var) {
        androidx.compose.foundation.text.selection.s4.N(r0Var.f14179z, false, 1, null);
        return true;
    }

    private static final boolean Pc(r0 r0Var) {
        androidx.compose.foundation.text.selection.s4.D(r0Var.f14179z, false, 1, null);
        return true;
    }

    private final void Yc(androidx.compose.foundation.text.s5 s5Var, String str, boolean z10, boolean z11) {
        if (z10 || !z11) {
            return;
        }
        androidx.compose.ui.text.input.g1 g1VarJ = s5Var.j();
        if (g1VarJ != null) {
            androidx.compose.foundation.text.y6.f16043a.k(CollectionsKt.Q(new androidx.compose.ui.text.input.g(), new androidx.compose.ui.text.input.b(str, 1)), s5Var.s(), s5Var.r(), g1VarJ);
            return;
        }
        Function1<androidx.compose.ui.text.input.y0, Unit> function1R = s5Var.r();
        int length = str.length();
        function1R.invoke(new androidx.compose.ui.text.input.y0(str, androidx.compose.ui.text.u4.b(length, length), (androidx.compose.ui.text.t4) null, 4, (DefaultConstructorMarker) null));
    }

    private static final Unit ld(r0 r0Var) {
        androidx.compose.ui.node.k.t(r0Var);
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean rc(r0 r0Var) {
        Oc(r0Var);
        return true;
    }

    public static /* synthetic */ boolean uc(r0 r0Var, androidx.compose.ui.text.f fVar) {
        Jc(r0Var, fVar);
        return true;
    }

    public static /* synthetic */ boolean vc(r0 r0Var, androidx.compose.ui.autofill.b0 b0Var) {
        Fc(r0Var, b0Var);
        return true;
    }

    public static /* synthetic */ boolean wc(r0 r0Var) {
        Mc(r0Var);
        return true;
    }

    public static Unit xc(r0 r0Var) {
        androidx.compose.ui.node.k.t(r0Var);
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean yc(r0 r0Var) {
        Gc(r0Var);
        return true;
    }

    public static /* synthetic */ boolean zc(r0 r0Var) {
        Hc(r0Var);
        return true;
    }

    @qd.l
    public final androidx.compose.ui.focus.k0 J1() {
        return this.B;
    }

    public final boolean Qc() {
        return this.f14176w;
    }

    @qd.l
    public final androidx.compose.ui.text.input.u Rc() {
        return this.A;
    }

    @qd.l
    public final androidx.compose.foundation.text.selection.s4 Sc() {
        return this.f14179z;
    }

    @qd.l
    public final androidx.compose.ui.text.input.m0 Tc() {
        return this.f14178y;
    }

    public final boolean Uc() {
        return this.f14175v;
    }

    @qd.l
    public final androidx.compose.foundation.text.s5 Vc() {
        return this.f14174u;
    }

    @Override // androidx.compose.ui.node.k2
    public boolean W5() {
        return true;
    }

    @qd.l
    public final androidx.compose.ui.text.input.h1 Wc() {
        return this.f14172s;
    }

    @qd.l
    public final androidx.compose.ui.text.input.y0 Xc() {
        return this.f14173t;
    }

    public final boolean Zc() {
        return this.f14177x;
    }

    public final void ad(boolean z10) {
        this.f14176w = z10;
    }

    public final void bd(@qd.l androidx.compose.ui.focus.k0 k0Var) {
        this.B = k0Var;
    }

    public final void cd(@qd.l androidx.compose.ui.text.input.u uVar) {
        this.A = uVar;
    }

    public final void dd(@qd.l androidx.compose.foundation.text.selection.s4 s4Var) {
        this.f14179z = s4Var;
    }

    public final void ed(@qd.l androidx.compose.ui.text.input.m0 m0Var) {
        this.f14178y = m0Var;
    }

    public final void fd(boolean z10) {
        this.f14177x = z10;
    }

    public final void gd(boolean z10) {
        this.f14175v = z10;
    }

    public final void hd(@qd.l androidx.compose.foundation.text.s5 s5Var) {
        this.f14174u = s5Var;
    }

    public final void id(@qd.l androidx.compose.ui.text.input.h1 h1Var) {
        this.f14172s = h1Var;
    }

    public final void jd(@qd.l androidx.compose.ui.text.input.y0 y0Var) {
        this.f14173t = y0Var;
    }

    public final void kd(@qd.l androidx.compose.ui.text.input.h1 h1Var, @qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.foundation.text.s5 s5Var, boolean z10, boolean z11, boolean z12, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.l androidx.compose.foundation.text.selection.s4 s4Var, @qd.l androidx.compose.ui.text.input.u uVar, @qd.l androidx.compose.ui.focus.k0 k0Var) {
        boolean z13 = this.f14176w;
        boolean z14 = false;
        boolean z15 = z13 && !this.f14175v;
        boolean z16 = this.f14177x;
        androidx.compose.ui.text.input.u uVar2 = this.A;
        androidx.compose.foundation.text.selection.s4 s4Var2 = this.f14179z;
        if (z11 && !z10) {
            z14 = true;
        }
        this.f14172s = h1Var;
        this.f14173t = y0Var;
        this.f14174u = s5Var;
        this.f14175v = z10;
        this.f14176w = z11;
        this.f14178y = m0Var;
        this.f14179z = s4Var;
        this.A = uVar;
        this.B = k0Var;
        if (z11 != z13 || z14 != z15 || !Intrinsics.g(uVar, uVar2) || z12 != z16 || !androidx.compose.ui.text.t4.h(y0Var.l())) {
            androidx.compose.ui.node.k.z(this).i1();
        }
        if (Intrinsics.g(s4Var, s4Var2)) {
            return;
        }
        s4Var.Z0(new Function0() { // from class: androidx.compose.foundation.text.input.internal.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.compose.ui.node.k.t(this.f13901a);
                return Unit.f107790a;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x006b  */
    @Override // androidx.compose.ui.node.k2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void w0(@qd.l final androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.M1(k0Var, this.f14173t.j());
        androidx.compose.ui.semantics.h0.H1(k0Var, this.f14172s.b());
        androidx.compose.ui.semantics.h0.h2(k0Var, this.f14173t.l());
        androidx.compose.ui.semantics.h0.C1(k0Var, androidx.compose.ui.autofill.x.f31752a.d());
        androidx.compose.ui.semantics.h0.I1(k0Var, androidx.compose.ui.autofill.c0.e(androidx.compose.ui.autofill.b0.f31705a, this.f14173t.j()));
        androidx.compose.ui.semantics.h0.Y0(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                r0.vc(this.f14009a, (androidx.compose.ui.autofill.b0) obj);
                return Boolean.TRUE;
            }
        }, 1, null);
        int iL = this.A.l();
        b0.a aVar = androidx.compose.ui.text.input.b0.f36631b;
        aVar.getClass();
        if (iL == androidx.compose.ui.text.input.b0.f36638i) {
            androidx.compose.ui.semantics.h0.E1(k0Var, androidx.compose.ui.autofill.z.f31759a.p());
        } else {
            aVar.getClass();
            if (iL == androidx.compose.ui.text.input.b0.f36639j) {
                androidx.compose.ui.semantics.h0.E1(k0Var, androidx.compose.ui.autofill.z.f31759a.t());
            } else {
                aVar.getClass();
                if (iL != androidx.compose.ui.text.input.b0.f36640k) {
                    aVar.getClass();
                    if (iL == androidx.compose.ui.text.input.b0.f36636g) {
                        androidx.compose.ui.semantics.h0.E1(k0Var, androidx.compose.ui.autofill.z.f31759a.C());
                    }
                }
            }
        }
        if (!this.f14176w) {
            androidx.compose.ui.semantics.h0.n(k0Var);
        }
        if (this.f14177x) {
            androidx.compose.ui.semantics.h0.l1(k0Var);
        }
        boolean z10 = this.f14176w && !this.f14175v;
        androidx.compose.ui.semantics.h0.G1(k0Var, z10);
        androidx.compose.ui.semantics.h0.r0(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(r0.Ic(this.f14088a, (List) obj));
            }
        }, 1, null);
        if (z10) {
            androidx.compose.ui.semantics.h0.f2(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.m0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    r0.uc(this.f14097a, (androidx.compose.ui.text.f) obj);
                    return Boolean.TRUE;
                }
            }, 1, null);
            androidx.compose.ui.semantics.h0.G0(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.n0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(r0.Kc(this.f14105a, k0Var, (androidx.compose.ui.text.f) obj));
                }
            }, 1, null);
        }
        androidx.compose.ui.semantics.h0.X1(k0Var, null, new Function3() { // from class: androidx.compose.foundation.text.input.internal.o0
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(r0.Lc(this.f14135a, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue()));
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.a1(k0Var, this.A.k(), null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.p0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r0.wc(this.f14146a);
                return Boolean.TRUE;
            }
        }, 2, null);
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.q0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r0.Bc(this.f14161a);
                return Boolean.TRUE;
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.c1(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r0.rc(this.f13946a);
                return Boolean.TRUE;
            }
        }, 1, null);
        if (!androidx.compose.ui.text.t4.h(this.f14173t.l()) && !this.f14177x) {
            androidx.compose.ui.semantics.h0.j(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.g0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    r0.Ac(this.f13953a);
                    return Boolean.TRUE;
                }
            }, 1, null);
            if (this.f14176w && !this.f14175v) {
                androidx.compose.ui.semantics.h0.l(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        r0.yc(this.f13974a);
                        return Boolean.TRUE;
                    }
                }, 1, null);
            }
        }
        if (!this.f14176w || this.f14175v) {
            return;
        }
        androidx.compose.ui.semantics.h0.n1(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.k0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r0.zc(this.f14071a);
                return Boolean.TRUE;
            }
        }, 1, null);
    }
}