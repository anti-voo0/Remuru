package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.a0;
import androidx.compose.ui.text.input.b0;
import androidx.compose.ui.text.input.t;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: KeyboardOptions.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b.\b\u0007\u0018\u0000 T2\u00020\u0001:\u0001-BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010BS\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0012B1\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0013B=\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J[\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0019\u0010\u001aJ[\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJC\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b,\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010.\u001a\u0004\b4\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u00107\u001a\u0004\b8\u00109R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u00101\u001a\u0004\b:\u00103R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\u0011\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\bA\u0010B\u001a\u0004\b?\u0010@R\u001a\u0010E\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\bD\u0010B\u001a\u0004\bC\u0010@R\u0014\u0010G\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010@R\u0014\u0010I\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010&R\u0014\u0010K\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010&R\u0014\u0010M\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010>R\u0014\u0010O\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010@R\u0014\u0010Q\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bP\u0010&R\u0014\u0010S\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010@¨\u0006U"}, d2 = {"Landroidx/compose/foundation/text/m5;", "", "Landroidx/compose/ui/text/input/a0;", "capitalization", "", "autoCorrectEnabled", "Landroidx/compose/ui/text/input/b0;", "keyboardType", "Landroidx/compose/ui/text/input/t;", "imeAction", "Landroidx/compose/ui/text/input/p0;", "platformImeOptions", "showKeyboardOnFocus", "La1/e;", "hintLocales", "<init>", "(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "autoCorrect", "(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "(IZIILandroidx/compose/ui/text/input/p0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "singleLine", "Landroidx/compose/ui/text/input/u;", "E", "(Z)Landroidx/compose/ui/text/input/u;", "e", "(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)Landroidx/compose/foundation/text/m5;", "f", "(IZIILandroidx/compose/ui/text/input/p0;Ljava/lang/Boolean;La1/e;)Landroidx/compose/foundation/text/m5;", "i", "(IZIILandroidx/compose/ui/text/input/p0;)Landroidx/compose/foundation/text/m5;", "c", "(IZII)Landroidx/compose/foundation/text/m5;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "(Landroidx/compose/foundation/text/m5;)Landroidx/compose/foundation/text/m5;", "k", "a", "I", "p", "b", "Ljava/lang/Boolean;", "n", "()Ljava/lang/Boolean;", "v", "d", "t", "Landroidx/compose/ui/text/input/p0;", "x", "()Landroidx/compose/ui/text/input/p0;", "A", "g", "La1/e;", "r", "()La1/e;", "l", "()Z", "m", "()V", "y", "z", "shouldShowKeyboardOnFocus", "o", "autoCorrectOrDefault", "q", "capitalizationOrDefault", "w", "keyboardTypeOrDefault", "s", "hintLocalesOrDefault", "C", "isCompletelyUnspecified", "u", "imeActionOrDefault", "B", "showKeyboardOnFocusOrDefault", "h", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKeyboardOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyboardOptions.kt\nandroidx/compose/foundation/text/KeyboardOptions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,395:1\n1#2:396\n*E\n"})
public final class m5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f14782i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final m5 f14784k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Boolean f14786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f14788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.input.p0 f14789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Boolean f14790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final a1.e f14791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f14781h = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final m5 f14783j = new m5(0, (Boolean) null, 0, 0, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, 127, (DefaultConstructorMarker) null);

    /* JADX INFO: compiled from: KeyboardOptions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/text/m5$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/m5;", "Default", "Landroidx/compose/foundation/text/m5;", "a", "()Landroidx/compose/foundation/text/m5;", "b", "SecureTextField", "c", "d", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void b() {
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void d() {
        }

        @qd.l
        public final m5 a() {
            return m5.f14783j;
        }

        @qd.l
        public final m5 c() {
            return m5.f14784k;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        androidx.compose.ui.text.input.b0.f36631b.getClass();
        f14784k = new m5(0, bool, androidx.compose.ui.text.input.b0.f36639j, 0, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, org.objectweb.asm.w.f117675h2, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ m5(int i10, Boolean bool, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var, Boolean bool2, a1.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, bool, i11, i12, p0Var, bool2, eVar);
    }

    private final boolean C() {
        int i10 = this.f14785a;
        androidx.compose.ui.text.input.a0.f36618b.getClass();
        if (i10 != androidx.compose.ui.text.input.a0.f36619c || this.f14786b != null) {
            return false;
        }
        int i11 = this.f14787c;
        androidx.compose.ui.text.input.b0.f36631b.getClass();
        if (i11 != androidx.compose.ui.text.input.b0.f36632c) {
            return false;
        }
        int i12 = this.f14788d;
        androidx.compose.ui.text.input.t.f36758b.getClass();
        return i12 == androidx.compose.ui.text.input.t.f36759c && this.f14789e == null && this.f14790f == null && this.f14791g == null;
    }

    public static androidx.compose.ui.text.input.u F(m5 m5Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.text.input.u.f36772h.getClass();
            z10 = androidx.compose.ui.text.input.u.f36774j.n();
        }
        return m5Var.E(z10);
    }

    public static /* synthetic */ m5 d(m5 m5Var, int i10, boolean z10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = m5Var.f14785a;
        }
        if ((i13 & 2) != 0) {
            z10 = m5Var.o();
        }
        if ((i13 & 4) != 0) {
            i11 = m5Var.f14787c;
        }
        if ((i13 & 8) != 0) {
            i12 = m5Var.f14788d;
        }
        return m5Var.c(i10, z10, i11, i12);
    }

    public static m5 g(m5 m5Var, int i10, Boolean bool, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var, Boolean bool2, a1.e eVar, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = m5Var.f14785a;
        }
        if ((i13 & 2) != 0) {
            bool = m5Var.f14786b;
        }
        if ((i13 & 4) != 0) {
            i11 = m5Var.f14787c;
        }
        if ((i13 & 8) != 0) {
            i12 = m5Var.f14788d;
        }
        if ((i13 & 16) != 0) {
            p0Var = m5Var.f14789e;
        }
        if ((i13 & 32) != 0) {
            bool2 = null;
        }
        a1.e eVar2 = (i13 & 64) != 0 ? null : eVar;
        m5Var.getClass();
        return new m5(i10, bool, i11, i12, p0Var, bool2, eVar2);
    }

    public static /* synthetic */ m5 h(m5 m5Var, int i10, boolean z10, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var, Boolean bool, a1.e eVar, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = m5Var.f14785a;
        }
        if ((i13 & 2) != 0) {
            z10 = m5Var.o();
        }
        if ((i13 & 4) != 0) {
            i11 = m5Var.f14787c;
        }
        if ((i13 & 8) != 0) {
            i12 = m5Var.f14788d;
        }
        if ((i13 & 16) != 0) {
            p0Var = m5Var.f14789e;
        }
        if ((i13 & 32) != 0) {
            bool = Boolean.valueOf(m5Var.B());
        }
        if ((i13 & 64) != 0) {
            eVar = m5Var.f14791g;
        }
        Boolean bool2 = bool;
        a1.e eVar2 = eVar;
        androidx.compose.ui.text.input.p0 p0Var2 = p0Var;
        int i14 = i11;
        return m5Var.f(i10, z10, i14, i12, p0Var2, bool2, eVar2);
    }

    public static /* synthetic */ m5 j(m5 m5Var, int i10, boolean z10, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = m5Var.f14785a;
        }
        if ((i13 & 2) != 0) {
            z10 = m5Var.o();
        }
        if ((i13 & 4) != 0) {
            i11 = m5Var.f14787c;
        }
        if ((i13 & 8) != 0) {
            i12 = m5Var.f14788d;
        }
        if ((i13 & 16) != 0) {
            p0Var = m5Var.f14789e;
        }
        androidx.compose.ui.text.input.p0 p0Var2 = p0Var;
        int i14 = i11;
        return m5Var.i(i10, z10, i14, i12, p0Var2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Please use the autoCorrectEnabled property.")
    public static /* synthetic */ void m() {
    }

    private final boolean o() {
        Boolean bool = this.f14786b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private final int q() {
        androidx.compose.ui.text.input.a0 a0VarF = androidx.compose.ui.text.input.a0.f(this.f14785a);
        int iL = a0VarF.l();
        a0.a aVar = androidx.compose.ui.text.input.a0.f36618b;
        aVar.getClass();
        if (iL == androidx.compose.ui.text.input.a0.f36619c) {
            a0VarF = null;
        }
        if (a0VarF != null) {
            return a0VarF.l();
        }
        aVar.getClass();
        return androidx.compose.ui.text.input.a0.f36620d;
    }

    private final a1.e s() {
        a1.e eVar = this.f14791g;
        if (eVar != null) {
            return eVar;
        }
        a1.e.f39c.getClass();
        return a1.e.b();
    }

    private final int w() {
        androidx.compose.ui.text.input.b0 b0VarK = androidx.compose.ui.text.input.b0.k(this.f14787c);
        int iQ = b0VarK.q();
        b0.a aVar = androidx.compose.ui.text.input.b0.f36631b;
        aVar.getClass();
        if (iQ == androidx.compose.ui.text.input.b0.f36632c) {
            b0VarK = null;
        }
        if (b0VarK != null) {
            return b0VarK.q();
        }
        aVar.getClass();
        return androidx.compose.ui.text.input.b0.f36633d;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Included for binary compatibility. Use showKeyboardOnFocus.")
    public static /* synthetic */ void z() {
    }

    @qd.m
    public final Boolean A() {
        return this.f14790f;
    }

    public final boolean B() {
        Boolean bool = this.f14790f;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @qd.l
    public final m5 D(@qd.m m5 m5Var) {
        return m5Var != null ? m5Var.k(this) : this;
    }

    @qd.l
    public final androidx.compose.ui.text.input.u E(boolean z10) {
        return new androidx.compose.ui.text.input.u(z10, q(), o(), w(), u(), this.f14789e, s(), (DefaultConstructorMarker) null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the new copy function that takes optional platformImeOptions parameter.")
    public final /* synthetic */ m5 c(int i10, boolean z10, int i11, int i12) {
        return new m5(i10, Boolean.valueOf(z10), i11, i12, this.f14789e, this.f14790f, this.f14791g);
    }

    @qd.l
    public final m5 e(int i10, @qd.m Boolean bool, int i11, int i12, @qd.m androidx.compose.ui.text.input.p0 p0Var, @qd.m Boolean bool2, @qd.m a1.e eVar) {
        return new m5(i10, bool, i11, i12, p0Var, bool2, eVar);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m5)) {
            return false;
        }
        m5 m5Var = (m5) obj;
        return this.f14785a == m5Var.f14785a && Intrinsics.g(this.f14786b, m5Var.f14786b) && this.f14787c == m5Var.f14787c && this.f14788d == m5Var.f14788d && Intrinsics.g(this.f14789e, m5Var.f14789e) && Intrinsics.g(this.f14790f, m5Var.f14790f) && Intrinsics.g(this.f14791g, m5Var.f14791g);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the copy function that takes an autoCorrectEnabled parameter.", replaceWith = @ReplaceWith(expression = "copy(capitalization = capitalization, autoCorrectEnabled = autoCorrect, keyboardType = keyboardType, imeAction = imeAction,platformImeOptions = platformImeOptions, showKeyboardOnFocus = showKeyboardOnFocus ?: true,hintLocales = hintLocales)", imports = {}))
    public final /* synthetic */ m5 f(int i10, boolean z10, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var, Boolean bool, a1.e eVar) {
        return new m5(i10, Boolean.valueOf(z10), i11, i12, p0Var, bool, eVar);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f14785a) * 31;
        Boolean bool = this.f14786b;
        int iA = androidx.compose.animation.core.r1.a(this.f14788d, androidx.compose.animation.core.r1.a(this.f14787c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 31);
        androidx.compose.ui.text.input.p0 p0Var = this.f14789e;
        int iHashCode2 = (iA + (p0Var != null ? p0Var.hashCode() : 0)) * 31;
        Boolean bool2 = this.f14790f;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        a1.e eVar = this.f14791g;
        return iHashCode3 + (eVar != null ? eVar.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public final /* synthetic */ m5 i(int i10, boolean z10, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var) {
        return new m5(i10, Boolean.valueOf(z10), i11, i12, p0Var, this.f14790f, this.f14791g);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public final m5 k(@qd.m m5 m5Var) {
        if (m5Var == null || m5Var.C() || m5Var.equals(this)) {
            return this;
        }
        if (C()) {
            return m5Var;
        }
        androidx.compose.ui.text.input.a0 a0VarF = androidx.compose.ui.text.input.a0.f(this.f14785a);
        int iL = a0VarF.l();
        androidx.compose.ui.text.input.a0.f36618b.getClass();
        if (iL == androidx.compose.ui.text.input.a0.f36619c) {
            a0VarF = null;
        }
        int iL2 = a0VarF != null ? a0VarF.l() : m5Var.f14785a;
        Boolean bool = this.f14786b;
        if (bool == null) {
            bool = m5Var.f14786b;
        }
        Boolean bool2 = bool;
        androidx.compose.ui.text.input.b0 b0VarK = androidx.compose.ui.text.input.b0.k(this.f14787c);
        int iQ = b0VarK.q();
        androidx.compose.ui.text.input.b0.f36631b.getClass();
        if (iQ == androidx.compose.ui.text.input.b0.f36632c) {
            b0VarK = null;
        }
        int iQ2 = b0VarK != null ? b0VarK.q() : m5Var.f14787c;
        androidx.compose.ui.text.input.t tVarJ = androidx.compose.ui.text.input.t.j(this.f14788d);
        int iP = tVarJ.p();
        androidx.compose.ui.text.input.t.f36758b.getClass();
        androidx.compose.ui.text.input.t tVar = iP != androidx.compose.ui.text.input.t.f36759c ? tVarJ : null;
        int iP2 = tVar != null ? tVar.p() : m5Var.f14788d;
        androidx.compose.ui.text.input.p0 p0Var = this.f14789e;
        if (p0Var == null) {
            p0Var = m5Var.f14789e;
        }
        androidx.compose.ui.text.input.p0 p0Var2 = p0Var;
        Boolean bool3 = this.f14790f;
        if (bool3 == null) {
            bool3 = m5Var.f14790f;
        }
        Boolean bool4 = bool3;
        a1.e eVar = this.f14791g;
        if (eVar == null) {
            eVar = m5Var.f14791g;
        }
        return new m5(iL2, bool2, iQ2, iP2, p0Var2, bool4, eVar);
    }

    public final boolean l() {
        return o();
    }

    @qd.m
    public final Boolean n() {
        return this.f14786b;
    }

    public final int p() {
        return this.f14785a;
    }

    @qd.m
    public final a1.e r() {
        return this.f14791g;
    }

    public final int t() {
        return this.f14788d;
    }

    @qd.l
    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) androidx.compose.ui.text.input.a0.k(this.f14785a)) + ", autoCorrectEnabled=" + this.f14786b + ", keyboardType=" + ((Object) androidx.compose.ui.text.input.b0.p(this.f14787c)) + ", imeAction=" + ((Object) androidx.compose.ui.text.input.t.o(this.f14788d)) + ", platformImeOptions=" + this.f14789e + "showKeyboardOnFocus=" + this.f14790f + ", hintLocales=" + this.f14791g + ')';
    }

    public final int u() {
        androidx.compose.ui.text.input.t tVarJ = androidx.compose.ui.text.input.t.j(this.f14788d);
        int iP = tVarJ.p();
        t.a aVar = androidx.compose.ui.text.input.t.f36758b;
        aVar.getClass();
        if (iP == androidx.compose.ui.text.input.t.f36759c) {
            tVarJ = null;
        }
        if (tVarJ != null) {
            return tVarJ.p();
        }
        aVar.getClass();
        return androidx.compose.ui.text.input.t.f36760d;
    }

    public final int v() {
        return this.f14787c;
    }

    @qd.m
    public final androidx.compose.ui.text.input.p0 x() {
        return this.f14789e;
    }

    public final /* synthetic */ boolean y() {
        Boolean bool = this.f14790f;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Please use the new constructor that takes optional autoCorrectEnabled parameter.", replaceWith = @ReplaceWith(expression = "KeyboardOptions(capitalization = capitalization, autoCorrectEnabled = autoCorrect, keyboardType = keyboardType, imeAction = imeAction,platformImeOptions = platformImeOptions, showKeyboardOnFocus = showKeyboardOnFocus,hintLocales = hintLocales)", imports = {}))
    public /* synthetic */ m5(int i10, boolean z10, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var, Boolean bool, a1.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10, i11, i12, p0Var, bool, eVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compat")
    public /* synthetic */ m5(int i10, boolean z10, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10, i11, i12, p0Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the new constructor that takes optional platformImeOptions parameter.")
    public /* synthetic */ m5(int i10, boolean z10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10, i11, i12);
    }

    private m5(int i10, Boolean bool, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var, Boolean bool2, a1.e eVar) {
        this.f14785a = i10;
        this.f14786b = bool;
        this.f14787c = i11;
        this.f14788d = i12;
        this.f14789e = p0Var;
        this.f14790f = bool2;
        this.f14791g = eVar;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public m5(int r2, java.lang.Boolean r3, int r4, int r5, androidx.compose.ui.text.input.p0 r6, java.lang.Boolean r7, a1.e r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto Ld
            androidx.compose.ui.text.input.a0$a r2 = androidx.compose.ui.text.input.a0.f36618b
            r2.getClass()
            int r2 = androidx.compose.ui.text.input.a0.d()
        Ld:
            r10 = r9 & 2
            r0 = 0
            if (r10 == 0) goto L13
            r3 = r0
        L13:
            r10 = r9 & 4
            if (r10 == 0) goto L20
            androidx.compose.ui.text.input.b0$a r4 = androidx.compose.ui.text.input.b0.f36631b
            r4.getClass()
            int r4 = androidx.compose.ui.text.input.b0.i()
        L20:
            r10 = r9 & 8
            if (r10 == 0) goto L2d
            androidx.compose.ui.text.input.t$a r5 = androidx.compose.ui.text.input.t.f36758b
            r5.getClass()
            int r5 = androidx.compose.ui.text.input.t.i()
        L2d:
            r10 = r9 & 16
            if (r10 == 0) goto L32
            r6 = r0
        L32:
            r10 = r9 & 32
            if (r10 == 0) goto L37
            r7 = r0
        L37:
            r9 = r9 & 64
            if (r9 == 0) goto L44
            r10 = r0
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L4c
        L44:
            r10 = r8
            r9 = r7
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L4c:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.m5.<init>(int, java.lang.Boolean, int, int, androidx.compose.ui.text.input.p0, java.lang.Boolean, a1.e, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public m5(int r2, boolean r3, int r4, int r5, androidx.compose.ui.text.input.p0 r6, java.lang.Boolean r7, a1.e r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto Ld
            androidx.compose.ui.text.input.a0$a r2 = androidx.compose.ui.text.input.a0.f36618b
            r2.getClass()
            int r2 = androidx.compose.ui.text.input.a0.d()
        Ld:
            r10 = r9 & 4
            if (r10 == 0) goto L1a
            androidx.compose.ui.text.input.b0$a r4 = androidx.compose.ui.text.input.b0.f36631b
            r4.getClass()
            int r4 = androidx.compose.ui.text.input.b0.i()
        L1a:
            r10 = r9 & 8
            if (r10 == 0) goto L27
            androidx.compose.ui.text.input.t$a r5 = androidx.compose.ui.text.input.t.f36758b
            r5.getClass()
            int r5 = androidx.compose.ui.text.input.t.i()
        L27:
            r10 = r9 & 16
            r0 = 0
            if (r10 == 0) goto L2d
            r6 = r0
        L2d:
            r10 = r9 & 32
            if (r10 == 0) goto L32
            r7 = r0
        L32:
            r9 = r9 & 64
            if (r9 == 0) goto L3f
            r10 = r0
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L47
        L3f:
            r10 = r8
            r9 = r7
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L47:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.m5.<init>(int, boolean, int, int, androidx.compose.ui.text.input.p0, java.lang.Boolean, a1.e, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private m5(int i10, boolean z10, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var, Boolean bool, a1.e eVar) {
        this(i10, Boolean.valueOf(z10), i11, i12, p0Var, bool, eVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m5(int i10, boolean z10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i13 & 1) != 0) {
            androidx.compose.ui.text.input.a0.f36618b.getClass();
            i10 = androidx.compose.ui.text.input.a0.f36619c;
        }
        z10 = (i13 & 2) != 0 ? f14783j.o() : z10;
        if ((i13 & 4) != 0) {
            androidx.compose.ui.text.input.b0.f36631b.getClass();
            i11 = androidx.compose.ui.text.input.b0.f36632c;
        }
        if ((i13 & 8) != 0) {
            androidx.compose.ui.text.input.t.f36758b.getClass();
            i12 = androidx.compose.ui.text.input.t.f36760d;
        }
        this(i10, z10, i11, i12);
    }

    private m5(int i10, boolean z10, int i11, int i12) {
        this(i10, Boolean.valueOf(z10), i11, i12, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, 96, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m5(int i10, boolean z10, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i13 & 1) != 0) {
            androidx.compose.ui.text.input.a0.f36618b.getClass();
            i10 = androidx.compose.ui.text.input.a0.f36620d;
        }
        z10 = (i13 & 2) != 0 ? f14783j.o() : z10;
        if ((i13 & 4) != 0) {
            androidx.compose.ui.text.input.b0.f36631b.getClass();
            i11 = androidx.compose.ui.text.input.b0.f36633d;
        }
        if ((i13 & 8) != 0) {
            androidx.compose.ui.text.input.t.f36758b.getClass();
            i12 = androidx.compose.ui.text.input.t.f36760d;
        }
        androidx.compose.ui.text.input.p0 p0Var2 = (i13 & 16) != 0 ? null : p0Var;
        this(i10, z10, i11, i12, p0Var2);
    }

    private m5(int i10, boolean z10, int i11, int i12, androidx.compose.ui.text.input.p0 p0Var) {
        this(i10, Boolean.valueOf(z10), i11, i12, p0Var, Boolean.valueOf(f14783j.B()), (a1.e) null, 64, (DefaultConstructorMarker) null);
    }
}