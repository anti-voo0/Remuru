package androidx.compose.foundation.style;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StyleState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u001a(\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\r\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\f\u001a\u001b\u0010\u000e\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\f\u001a\u001b\u0010\u0010\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\f\u001a\u001b\u0010\u0011\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0011\u0010\f\u001a\u001b\u0010\u0012\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0012\u0010\f\u001a\u001b\u0010\u0013\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0013\u0010\f\u001a\u001b\u0010\u0014\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\f\u001a5\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0019\b\u0002\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017¢\u0006\u0002\b\u0019H\u0087\b¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010 \u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001f\"\u0014\u0010$\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001f\"\u0014\u0010&\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001f\"\u0014\u0010(\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001f\"\u0014\u0010*\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u001f\"\u0014\u0010,\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\u001f\"\u0014\u0010.\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u001f\"\u0014\u00100\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010\u001f\"\u0014\u00101\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u00062"}, d2 = {"", "predefinedState", "mask", "", "include", "C", "(IIZ)I", "Landroidx/compose/foundation/style/a0;", "Landroidx/compose/foundation/style/k;", "value", "", "j", "(Landroidx/compose/foundation/style/a0;Landroidx/compose/foundation/style/k;)V", "l", "n", "p", "r", "u", "A", "y", "w", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Lkotlin/Function1;", "Landroidx/compose/foundation/style/e;", "Landroidx/compose/runtime/q;", "block", "Landroidx/compose/foundation/style/c0;", "t", "(Landroidx/compose/foundation/interaction/h;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/style/c0;", "a", "I", "PressedStateMask", "b", "HoveredStateMask", "c", "FocusedStateMask", "d", "SelectedStateMask", "e", "EnabledStateMask", "f", "ToggleStateShift", "g", "ToggleStateOff", "h", "ToggleStateOn", "i", "ToggleStateIndeterminate", "ToggleStateMask", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/StyleStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,685:1\n1047#2,6:686\n*S KotlinDebug\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/StyleStateKt\n*L\n647#1:686,6\n*E\n"})
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f12992a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f12993b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f12994c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f12995d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f12996e = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f12997f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f12998g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f12999h = 32;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f13000i = 64;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f13001j = 96;

    /* JADX INFO: compiled from: StyleState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nStyleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/StyleStateKt$rememberUpdatedStyleState$1\n*L\n1#1,685:1\n*E\n"})
    public static final class a implements Function3<e, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f13002a = new a();

        @androidx.compose.runtime.internal.k0(endOffset = 25258, key = 1477568411, startOffset = 25256)
        @androidx.compose.runtime.q
        public final void d(e eVar, androidx.compose.runtime.h0 h0Var, int i10) {
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(e eVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            num.intValue();
            return Unit.f107790a;
        }
    }

    @c
    public static final void A(@qd.l a0 a0Var, @qd.l k kVar) {
        d0.f12874b.getClass();
        a0Var.x5(g.f12896i, kVar, new e0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(d0 d0Var, c0 c0Var) {
        return c0Var.c() == x0.a.On;
    }

    private static final int C(int i10, int i11, boolean z10) {
        int i12 = i10 & (~i11);
        if (!z10) {
            i11 = 0;
        }
        return i12 | i11;
    }

    public static boolean a(d0 d0Var, c0 c0Var) {
        return c0Var.d();
    }

    public static boolean d(d0 d0Var, c0 c0Var) {
        return c0Var.i();
    }

    public static boolean f(d0 d0Var, c0 c0Var) {
        return c0Var.g();
    }

    public static boolean g(d0 d0Var, c0 c0Var) {
        return c0Var.f();
    }

    public static boolean h(d0 d0Var, c0 c0Var) {
        return c0Var.h();
    }

    @c
    public static final void j(@qd.l a0 a0Var, @qd.l k kVar) {
        d0.f12874b.getClass();
        a0Var.x5(g.f12896i, kVar, new m0());
    }

    private static final boolean k(d0 d0Var, c0 c0Var) {
        return c0Var.d();
    }

    @c
    public static final void l(@qd.l a0 a0Var, @qd.l k kVar) {
        d0.f12874b.getClass();
        a0Var.x5(d0.a(), kVar, new i0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(d0 d0Var, c0 c0Var) {
        return !c0Var.e();
    }

    @c
    public static final void n(@qd.l a0 a0Var, @qd.l k kVar) {
        d0.f12874b.getClass();
        a0Var.x5(d0.b(), kVar, new f0());
    }

    private static final boolean o(d0 d0Var, c0 c0Var) {
        return c0Var.f();
    }

    @c
    public static final void p(@qd.l a0 a0Var, @qd.l k kVar) {
        d0.f12874b.getClass();
        a0Var.x5(d0.c(), kVar, new k0());
    }

    private static final boolean q(d0 d0Var, c0 c0Var) {
        return c0Var.g();
    }

    @c
    public static final void r(@qd.l a0 a0Var, @qd.l k kVar) {
        d0.f12874b.getClass();
        a0Var.x5(d0.d(), kVar, new g0());
    }

    private static final boolean s(d0 d0Var, c0 c0Var) {
        return c0Var.h();
    }

    @c
    @androidx.compose.runtime.internal.k0(endOffset = 25432, key = 172476298, startOffset = 25129)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final c0 t(@qd.m androidx.compose.foundation.interaction.h hVar, @qd.m Function3<? super e, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            function3 = a.f13002a;
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(hVar)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new e(hVar);
            h0Var.h0(objR0);
        }
        e eVar = (e) objR0;
        function3.r(eVar, h0Var, Integer.valueOf(i10 & org.objectweb.asm.w.Y1));
        return eVar;
    }

    @c
    public static final void u(@qd.l a0 a0Var, @qd.l k kVar) {
        d0.f12874b.getClass();
        a0Var.x5(d0.e(), kVar, new j0());
    }

    private static final boolean v(d0 d0Var, c0 c0Var) {
        return c0Var.i();
    }

    @c
    public static final void w(@qd.l a0 a0Var, @qd.l k kVar) {
        d0.f12874b.getClass();
        a0Var.x5(g.f12896i, kVar, new l0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(d0 d0Var, c0 c0Var) {
        return c0Var.c() == x0.a.Indeterminate;
    }

    @c
    public static final void y(@qd.l a0 a0Var, @qd.l k kVar) {
        d0.f12874b.getClass();
        a0Var.x5(g.f12896i, kVar, new h0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(d0 d0Var, c0 c0Var) {
        return c0Var.c() == x0.a.Off;
    }
}