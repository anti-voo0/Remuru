package androidx.compose.ui.platform;

import androidx.annotation.c1;
import androidx.compose.runtime.g6;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.ui.text.font.x;
import androidx.compose.ui.text.font.y;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CompositionLocals.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a2\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"(\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u0013\"&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u0012\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001c\u0010\u0013\"\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u000f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b \u0010\u0013\"&\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u0012\u0004\b$\u0010\u0019\u001a\u0004\b#\u0010\u0013\"\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u000f8\u0006¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b'\u0010\u0013\"\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u000f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b*\u0010\u0013\"\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u000f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b-\u0010\u0013\"\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020/0\u000f8\u0006¢\u0006\f\n\u0004\b'\u0010\u0011\u001a\u0004\b0\u0010\u0013\"&\u00105\u001a\b\u0012\u0004\u0012\u0002020\u000f8\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u0011\u0012\u0004\b4\u0010\u0019\u001a\u0004\b3\u0010\u0013\"\u001d\u00108\u001a\b\u0012\u0004\u0012\u0002060\u000f8\u0006¢\u0006\f\n\u0004\b$\u0010\u0011\u001a\u0004\b7\u0010\u0013\"\u001d\u0010<\u001a\b\u0012\u0004\u0012\u0002090\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010\u0011\u001a\u0004\b;\u0010\u0013\"\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020=0\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010\u0011\u001a\u0004\b>\u0010\u0013\"\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020@0\u000f8\u0006¢\u0006\f\n\u0004\b0\u0010\u0011\u001a\u0004\bA\u0010\u0013\"\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020C0\u000f8\u0007¢\u0006\f\n\u0004\b7\u0010\u0011\u001a\u0004\bD\u0010\u0013\"\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020G0F8\u0006¢\u0006\f\n\u0004\b3\u0010H\u001a\u0004\bI\u0010J\"(\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010\u0011\u0012\u0004\bN\u0010\u0019\u001a\u0004\bM\u0010\u0013\"\u001f\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0\u000f8\u0006¢\u0006\f\n\u0004\b*\u0010\u0011\u001a\u0004\bQ\u0010\u0013\"\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020S0\u000f8\u0006¢\u0006\f\n\u0004\b;\u0010\u0011\u001a\u0004\bT\u0010\u0013\"\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0006¢\u0006\f\n\u0004\b>\u0010\u0011\u001a\u0004\bV\u0010\u0013\"\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020X0\u000f8\u0006¢\u0006\f\n\u0004\bA\u0010\u0011\u001a\u0004\bY\u0010\u0013\"\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020[0\u000f8\u0006¢\u0006\f\n\u0004\bI\u0010\u0011\u001a\u0004\b\\\u0010\u0013\"\"\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010^0\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b_\u0010\u0011\u001a\u0004\b`\u0010\u0013\" \u0010d\u001a\b\u0012\u0004\u0012\u00020b0\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b`\u0010\u0011\u001a\u0004\bc\u0010\u0013\"\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020b0\u000f8\u0006¢\u0006\f\n\u0004\bD\u0010\u0011\u001a\u0004\b:\u0010\u0013\"\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020C0F8F¢\u0006\u0006\u001a\u0004\b_\u0010J\"\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020b0F8F¢\u0006\u0006\u001a\u0004\bg\u0010J¨\u0006i"}, d2 = {"Landroidx/compose/ui/node/z1;", "owner", "Landroidx/compose/ui/platform/e5;", "uriHandler", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "a", "(Landroidx/compose/ui/node/z1;Landroidx/compose/ui/platform/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "", "name", "", "I", "(Ljava/lang/String;)Ljava/lang/Void;", "Landroidx/compose/runtime/g6;", "Landroidx/compose/ui/platform/c;", "Landroidx/compose/runtime/g6;", "c", "()Landroidx/compose/runtime/g6;", "LocalAccessibilityManager", "Landroidx/compose/ui/autofill/j;", "b", "d", "e", "()V", "LocalAutofill", "Landroidx/compose/ui/autofill/u;", "g", "h", "LocalAutofillTree", "Landroidx/compose/ui/autofill/q;", "f", "LocalAutofillManager", "Landroidx/compose/ui/platform/j1;", "j", "k", "LocalClipboardManager", "Landroidx/compose/ui/platform/h1;", "i", "LocalClipboard", "Landroidx/compose/ui/graphics/f3;", "r", "LocalGraphicsContext", "Landroidx/compose/ui/unit/e;", "m", "LocalDensity", "Landroidx/compose/ui/focus/s;", "n", "LocalFocusManager", "Landroidx/compose/ui/text/font/x$b;", "p", "q", "LocalFontLoader", "Landroidx/compose/ui/text/font/y$b;", "o", "LocalFontFamilyResolver", "Lq0/a;", "l", "s", "LocalHapticFeedback", "Lr0/c;", "t", "LocalInputModeManager", "Landroidx/compose/ui/unit/x;", "u", "LocalLayoutDirection", "La1/e;", "y", "LocalProvidableLocaleList", "Landroidx/compose/runtime/r0;", "La1/d;", "Landroidx/compose/runtime/r0;", "v", "()Landroidx/compose/runtime/r0;", "LocalLocale", "Landroidx/compose/ui/text/input/a1;", "C", "D", "LocalTextInputService", "Landroidx/compose/ui/platform/v4;", "B", "LocalSoftwareKeyboardController", "Landroidx/compose/ui/platform/b5;", "E", "LocalTextToolbar", "F", "LocalUriHandler", "Landroidx/compose/ui/platform/l5;", "G", "LocalViewConfiguration", "Landroidx/compose/ui/platform/s5;", "H", "LocalWindowInfo", "Landroidx/compose/ui/input/pointer/c0;", "w", "x", "LocalPointerIconService", "", "z", "LocalProvidableScrollCaptureInProgress", "LocalCursorBlinkEnabled", "LocalLocaleList", "A", "LocalScrollCaptureInProgress", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.compose.ui.platform.c> f35519a = androidx.compose.runtime.y0.p(a.f35544b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.compose.ui.autofill.j> f35520b = androidx.compose.runtime.y0.p(b.f35545b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.compose.ui.autofill.u> f35521c = androidx.compose.runtime.y0.p(d.f35547b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.compose.ui.autofill.q> f35522d = androidx.compose.runtime.y0.p(c.f35546b);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final g6<j1> f35523e = androidx.compose.runtime.y0.p(f.f35549b);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final g6<h1> f35524f = androidx.compose.runtime.y0.p(e.f35548b);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.compose.ui.graphics.f3> f35525g = androidx.compose.runtime.y0.p(l.f35555b);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.compose.ui.unit.e> f35526h = androidx.compose.runtime.y0.p(h.f35551b);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.compose.ui.focus.s> f35527i = androidx.compose.runtime.y0.p(i.f35552b);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final g6<x.b> f35528j = androidx.compose.runtime.y0.p(k.f35554b);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final g6<y.b> f35529k = androidx.compose.runtime.y0.p(j.f35553b);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final g6<q0.a> f35530l = androidx.compose.runtime.y0.p(m.f35556b);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final g6<r0.c> f35531m = androidx.compose.runtime.y0.p(n.f35557b);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.compose.ui.unit.x> f35532n = androidx.compose.runtime.y0.p(o.f35558b);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final g6<a1.e> f35533o = androidx.compose.runtime.y0.p(r.f35561b);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.r0<a1.d> f35534p = new androidx.compose.runtime.h1(p.f35559b);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.compose.ui.text.input.a1> f35535q = androidx.compose.runtime.y0.p(u.f35564b);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final g6<v4> f35536r = androidx.compose.runtime.y0.p(t.f35563b);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final g6<b5> f35537s = androidx.compose.runtime.y0.p(v.f35565b);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final g6<e5> f35538t = androidx.compose.runtime.y0.p(w.f35566b);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final g6<l5> f35539u = androidx.compose.runtime.y0.p(x.f35567b);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final g6<s5> f35540v = androidx.compose.runtime.y0.p(y.f35568b);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.compose.ui.input.pointer.c0> f35541w = androidx.compose.runtime.y0.p(q.f35560b);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final g6<Boolean> f35542x = androidx.compose.runtime.y0.l(null, s.f35562b, 1, null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final g6<Boolean> f35543y = androidx.compose.runtime.y0.p(g.f35550b);

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/c;", "d", "()Landroidx/compose/ui/platform/c;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<androidx.compose.ui.platform.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f35544b = new a(0);

        a() {
            super(0);
        }

        public final androidx.compose.ui.platform.c d() {
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.platform.c invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/autofill/j;", "d", "()Landroidx/compose/ui/autofill/j;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<androidx.compose.ui.autofill.j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f35545b = new b(0);

        b() {
            super(0);
        }

        public final androidx.compose.ui.autofill.j d() {
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.autofill.j invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/autofill/q;", "d", "()Landroidx/compose/ui/autofill/q;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<androidx.compose.ui.autofill.q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f35546b = new c(0);

        c() {
            super(0);
        }

        public final androidx.compose.ui.autofill.q d() {
            o1.b("LocalAutofillManager");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.autofill.q invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/autofill/u;", "d", "()Landroidx/compose/ui/autofill/u;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function0<androidx.compose.ui.autofill.u> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f35547b = new d(0);

        d() {
            super(0);
        }

        public final androidx.compose.ui.autofill.u d() {
            o1.b("LocalAutofillTree");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.autofill.u invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/h1;", "d", "()Landroidx/compose/ui/platform/h1;"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function0<h1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f35548b = new e(0);

        e() {
            super(0);
        }

        public final h1 d() {
            o1.b("LocalClipboard");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ h1 invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/j1;", "d", "()Landroidx/compose/ui/platform/j1;"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function0<j1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f35549b = new f(0);

        f() {
            super(0);
        }

        public final j1 d() {
            o1.b("LocalClipboardManager");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ j1 invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f35550b = new g(0);

        g() {
            super(0);
        }

        public final Boolean d() {
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/unit/e;", "d", "()Landroidx/compose/ui/unit/e;"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function0<androidx.compose.ui.unit.e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f35551b = new h(0);

        h() {
            super(0);
        }

        public final androidx.compose.ui.unit.e d() {
            o1.b("LocalDensity");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.e invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/focus/s;", "d", "()Landroidx/compose/ui/focus/s;"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function0<androidx.compose.ui.focus.s> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f35552b = new i(0);

        i() {
            super(0);
        }

        public final androidx.compose.ui.focus.s d() {
            o1.b("LocalFocusManager");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.focus.s invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/text/font/y$b;", "d", "()Landroidx/compose/ui/text/font/y$b;"}, k = 3, mv = {2, 1, 0})
    static final class j extends Lambda implements Function0<y.b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f35553b = new j(0);

        j() {
            super(0);
        }

        public final y.b d() {
            o1.b("LocalFontFamilyResolver");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ y.b invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/text/font/x$b;", "d", "()Landroidx/compose/ui/text/font/x$b;"}, k = 3, mv = {2, 1, 0})
    static final class k extends Lambda implements Function0<x.b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f35554b = new k(0);

        k() {
            super(0);
        }

        public final x.b d() {
            o1.b("LocalFontLoader");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ x.b invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/f3;", "d", "()Landroidx/compose/ui/graphics/f3;"}, k = 3, mv = {2, 1, 0})
    static final class l extends Lambda implements Function0<androidx.compose.ui.graphics.f3> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f35555b = new l(0);

        l() {
            super(0);
        }

        public final androidx.compose.ui.graphics.f3 d() {
            o1.b("LocalGraphicsContext");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.f3 invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lq0/a;", "d", "()Lq0/a;"}, k = 3, mv = {2, 1, 0})
    static final class m extends Lambda implements Function0<q0.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f35556b = new m(0);

        m() {
            super(0);
        }

        public final q0.a d() {
            o1.b("LocalHapticFeedback");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ q0.a invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lr0/c;", "d", "()Lr0/c;"}, k = 3, mv = {2, 1, 0})
    static final class n extends Lambda implements Function0<r0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f35557b = new n(0);

        n() {
            super(0);
        }

        public final r0.c d() {
            o1.b("LocalInputManager");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ r0.c invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/unit/x;", "d", "()Landroidx/compose/ui/unit/x;"}, k = 3, mv = {2, 1, 0})
    static final class o extends Lambda implements Function0<androidx.compose.ui.unit.x> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f35558b = new o(0);

        o() {
            super(0);
        }

        public final androidx.compose.ui.unit.x d() {
            o1.b("LocalLayoutDirection");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.x invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/s0;", "La1/d;", "d", "(Landroidx/compose/runtime/s0;)La1/d;"}, k = 3, mv = {2, 1, 0})
    static final class p extends Lambda implements Function1<androidx.compose.runtime.s0, a1.d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p f35559b = new p(1);

        p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final a1.d invoke(androidx.compose.runtime.s0 s0Var) {
            return (a1.d) CollectionsKt.E2((Iterable) s0Var.T(o1.w()));
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/c0;", "d", "()Landroidx/compose/ui/input/pointer/c0;"}, k = 3, mv = {2, 1, 0})
    static final class q extends Lambda implements Function0<androidx.compose.ui.input.pointer.c0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f35560b = new q(0);

        q() {
            super(0);
        }

        public final androidx.compose.ui.input.pointer.c0 d() {
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.input.pointer.c0 invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"La1/e;", "d", "()La1/e;"}, k = 3, mv = {2, 1, 0})
    static final class r extends Lambda implements Function0<a1.e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final r f35561b = new r(0);

        r() {
            super(0);
        }

        public final a1.e d() {
            o1.b("LocalProvidableLocaleList");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ a1.e invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class s extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final s f35562b = new s(0);

        s() {
            super(0);
        }

        public final Boolean d() {
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/v4;", "d", "()Landroidx/compose/ui/platform/v4;"}, k = 3, mv = {2, 1, 0})
    static final class t extends Lambda implements Function0<v4> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final t f35563b = new t(0);

        t() {
            super(0);
        }

        public final v4 d() {
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ v4 invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/text/input/a1;", "d", "()Landroidx/compose/ui/text/input/a1;"}, k = 3, mv = {2, 1, 0})
    static final class u extends Lambda implements Function0<androidx.compose.ui.text.input.a1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final u f35564b = new u(0);

        u() {
            super(0);
        }

        public final androidx.compose.ui.text.input.a1 d() {
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.text.input.a1 invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/b5;", "d", "()Landroidx/compose/ui/platform/b5;"}, k = 3, mv = {2, 1, 0})
    static final class v extends Lambda implements Function0<b5> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final v f35565b = new v(0);

        v() {
            super(0);
        }

        public final b5 d() {
            o1.b("LocalTextToolbar");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ b5 invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/e5;", "d", "()Landroidx/compose/ui/platform/e5;"}, k = 3, mv = {2, 1, 0})
    static final class w extends Lambda implements Function0<e5> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final w f35566b = new w(0);

        w() {
            super(0);
        }

        public final e5 d() {
            o1.b("LocalUriHandler");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ e5 invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/l5;", "d", "()Landroidx/compose/ui/platform/l5;"}, k = 3, mv = {2, 1, 0})
    static final class x extends Lambda implements Function0<l5> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final x f35567b = new x(0);

        x() {
            super(0);
        }

        public final l5 d() {
            o1.b("LocalViewConfiguration");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ l5 invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/s5;", "d", "()Landroidx/compose/ui/platform/s5;"}, k = 3, mv = {2, 1, 0})
    static final class y extends Lambda implements Function0<s5> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final y f35568b = new y(0);

        y() {
            super(0);
        }

        public final s5 d() {
            o1.b("LocalWindowInfo");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ s5 invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class z extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.z1 f35569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e5 f35570c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f35571d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f35572e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        z(androidx.compose.ui.node.z1 z1Var, e5 e5Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.f35569b = z1Var;
            this.f35570c = e5Var;
            this.f35571d = function2;
            this.f35572e = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            o1.a(this.f35569b, this.f35570c, this.f35571d, h0Var, n6.a(this.f35572e | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final androidx.compose.runtime.r0<Boolean> A() {
        return f35542x;
    }

    @qd.l
    public static final g6<v4> B() {
        return f35536r;
    }

    @qd.l
    public static final g6<androidx.compose.ui.text.input.a1> C() {
        return f35535q;
    }

    @Deprecated(message = "Use PlatformTextInputModifierNode instead.")
    public static /* synthetic */ void D() {
    }

    @qd.l
    public static final g6<b5> E() {
        return f35537s;
    }

    @qd.l
    public static final g6<e5> F() {
        return f35538t;
    }

    @qd.l
    public static final g6<l5> G() {
        return f35539u;
    }

    @qd.l
    public static final g6<s5> H() {
        return f35540v;
    }

    private static final Void I(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    @androidx.compose.runtime.internal.k0(endOffset = 11548, key = 1925803616, startOffset = 9922)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    @androidx.compose.ui.q
    public static final void a(@qd.l androidx.compose.ui.node.z1 z1Var, @qd.l e5 e5Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1925803616);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(z1Var) : h0VarA0.t0(z1Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0VarA0.M(e5Var) : h0VarA0.t0(e5Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1925803616, i11, -1, "androidx.compose.ui.platform.ProvideCommonCompositionLocals (CompositionLocals.kt:235)");
            }
            androidx.compose.runtime.y0.g(new h6[]{f35519a.e(z1Var.p()), f35520b.e(z1Var.w()), f35522d.e(z1Var.Q()), f35521c.e(z1Var.S()), f35523e.e(z1Var.E0()), f35524f.e(z1Var.A()), f35526h.e(z1Var.a()), f35527i.e(z1Var.Y()), f35528j.h(z1Var.x0()), f35529k.h(z1Var.s0()), f35530l.e(z1Var.L0()), f35531m.e(z1Var.z()), f35532n.e(z1Var.getLayoutDirection()), f35535q.e(z1Var.h()), f35536r.e(z1Var.W()), f35537s.e(z1Var.E()), f35538t.e(e5Var), f35539u.e(z1Var.c()), f35540v.e(z1Var.F0()), f35541w.e(z1Var.f0()), f35525g.e(z1Var.q0()), androidx.compose.runtime.retain.e.f().e(z1Var.y0()), f35533o.e(z1Var.e())}, function2, h0VarA0, ((i11 >> 3) & org.objectweb.asm.w.Y1) | h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new z(z1Var, e5Var, function2, i10));
        }
    }

    public static final /* synthetic */ Void b(String str) {
        I(str);
        throw null;
    }

    @qd.l
    public static final g6<androidx.compose.ui.platform.c> c() {
        return f35519a;
    }

    @qd.l
    public static final g6<androidx.compose.ui.autofill.j> d() {
        return f35520b;
    }

    @Deprecated(message = "\n        Use the new semantics-based Autofill APIs androidx.compose.ui.autofill.ContentType and\n        androidx.compose.ui.autofill.ContentDataType instead.\n        ")
    public static /* synthetic */ void e() {
    }

    @qd.l
    public static final g6<androidx.compose.ui.autofill.q> f() {
        return f35522d;
    }

    @qd.l
    public static final g6<androidx.compose.ui.autofill.u> g() {
        return f35521c;
    }

    @Deprecated(message = "\n        Use the new semantics-based Autofill APIs androidx.compose.ui.autofill.ContentType and\n        androidx.compose.ui.autofill.ContentDataType instead.\n        ")
    public static /* synthetic */ void h() {
    }

    @qd.l
    public static final g6<h1> i() {
        return f35524f;
    }

    @qd.l
    public static final g6<j1> j() {
        return f35523e;
    }

    @Deprecated(message = "Use LocalClipboard instead which supports suspend functions", replaceWith = @ReplaceWith(expression = "LocalClipboard", imports = {"androidx.compose.ui.platform.LocalClipboard"}))
    public static /* synthetic */ void k() {
    }

    @qd.l
    public static final g6<Boolean> l() {
        return f35543y;
    }

    @qd.l
    public static final g6<androidx.compose.ui.unit.e> m() {
        return f35526h;
    }

    @qd.l
    public static final g6<androidx.compose.ui.focus.s> n() {
        return f35527i;
    }

    @qd.l
    public static final g6<y.b> o() {
        return f35529k;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final g6<x.b> p() {
        return f35528j;
    }

    @Deprecated(message = "LocalFontLoader is replaced with LocalFontFamilyResolver", replaceWith = @ReplaceWith(expression = "LocalFontFamilyResolver", imports = {}))
    public static /* synthetic */ void q() {
    }

    @qd.l
    public static final g6<androidx.compose.ui.graphics.f3> r() {
        return f35525g;
    }

    @qd.l
    public static final g6<q0.a> s() {
        return f35530l;
    }

    @qd.l
    public static final g6<r0.c> t() {
        return f35531m;
    }

    @qd.l
    public static final g6<androidx.compose.ui.unit.x> u() {
        return f35532n;
    }

    @qd.l
    public static final androidx.compose.runtime.r0<a1.d> v() {
        return f35534p;
    }

    @qd.l
    public static final androidx.compose.runtime.r0<a1.e> w() {
        return f35533o;
    }

    @qd.l
    public static final g6<androidx.compose.ui.input.pointer.c0> x() {
        return f35541w;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.m1
    public static final g6<a1.e> y() {
        return f35533o;
    }

    @qd.l
    public static final g6<Boolean> z() {
        return f35542x;
    }
}