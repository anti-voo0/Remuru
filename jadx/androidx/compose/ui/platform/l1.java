package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.t8;
import androidx.compose.ui.adaptive.MediaQuery_androidKt;
import androidx.compose.ui.i0;
import androidx.compose.ui.text.font.x;
import androidx.compose.ui.text.font.y;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: ComposeViewContext.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0002\u008b\u0001\b\u0007\u0018\u00002\u00020\u0001BG\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010B;\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010#\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00120 ¢\u0006\u0002\b!H\u0001¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010;\u001a\u0002068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001a\u0010A\u001a\u00020<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180E8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010L\u001a\u00020I8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010J\u001a\u0004\b2\u0010KR\u001a\u0010R\u001a\u00020M8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010W\u001a\u00020S8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bB\u0010VR\u001a\u0010\\\u001a\u00020X8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b=\u0010[R \u0010a\u001a\u00020]8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b^\u0010_\u0012\u0004\bY\u0010\u0014\u001a\u0004\bT\u0010`R \u0010c\u001a\b\u0012\u0004\u0012\u00020b0E8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010F\u001a\u0004\bN\u0010HR\u001a\u0010g\u001a\u00020d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010e\u001a\u0004\b^\u0010fR\u001a\u0010l\u001a\u00020h8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010i\u001a\u0004\bj\u0010kR\u001a\u0010q\u001a\u00020m8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010n\u001a\u0004\bo\u0010pR\u001a\u0010v\u001a\u00020r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bo\u0010s\u001a\u0004\bt\u0010uR\u001a\u0010{\u001a\u00020w8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\b7\u0010zR&\u0010\u0081\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00020|8\u0001@BX\u0080\u000e¢\u0006\r\n\u0004\bP\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R(\u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0001@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b&\u0010\u0083\u0001\u001a\u0005\bx\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001d\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bj\u0010\u0089\u0001R\u0017\u0010\u008d\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u008c\u0001¨\u0006\u008e\u0001"}, d2 = {"Landroidx/compose/ui/platform/l1;", "", "composeViewContext", "Landroid/view/View;", "view", "Landroidx/compose/runtime/m0;", "compositionContext", "Landroidx/lifecycle/o0;", "lifecycleOwner", "Landroidx/savedstate/m;", "savedStateRegistryOwner", "Landroidx/lifecycle/o2;", "viewModelStoreOwner", "", "matchesContext", "<init>", "(Landroidx/compose/ui/platform/l1;Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;Z)V", "(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;)V", "", "D", "()V", "E", "A", "d", "Landroid/content/res/Configuration;", "configuration", "B", "(Landroid/content/res/Configuration;)V", "b", "(Landroid/view/View;Landroidx/compose/runtime/m0;Landroidx/lifecycle/o0;Landroidx/savedstate/m;Landroidx/lifecycle/o2;)Landroidx/compose/ui/platform/l1;", "Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "content", "a", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroid/view/View;", "v", "()Landroid/view/View;", "Landroidx/compose/runtime/m0;", "i", "()Landroidx/compose/runtime/m0;", "c", "Landroidx/lifecycle/o0;", "p", "()Landroidx/lifecycle/o0;", "Landroidx/savedstate/m;", "r", "()Landroidx/savedstate/m;", "e", "Landroidx/lifecycle/o2;", "y", "()Landroidx/lifecycle/o2;", "Lw0/d;", "f", "Lw0/d;", "o", "()Lw0/d;", "imageVectorCache", "Lw0/g;", "g", "Lw0/g;", "q", "()Lw0/g;", "resourceIdCache", "h", "Landroid/content/res/Configuration;", "currentConfiguration", "Landroidx/compose/runtime/e5;", "Landroidx/compose/runtime/e5;", "j", "()Landroidx/compose/runtime/e5;", "Landroidx/compose/ui/platform/d;", "Landroidx/compose/ui/platform/d;", "()Landroidx/compose/ui/platform/d;", "accessibilityManager", "Landroidx/compose/ui/platform/n0;", "k", "Landroidx/compose/ui/platform/n0;", "u", "()Landroidx/compose/ui/platform/n0;", "uriHandler", "Landroidx/compose/ui/platform/f;", "l", "Landroidx/compose/ui/platform/f;", "()Landroidx/compose/ui/platform/f;", "clipboardManager", "Landroidx/compose/ui/platform/e;", "m", "Landroidx/compose/ui/platform/e;", "()Landroidx/compose/ui/platform/e;", "clipboard", "Landroidx/compose/ui/text/font/x$b;", "n", "Landroidx/compose/ui/text/font/x$b;", "()Landroidx/compose/ui/text/font/x$b;", "fontLoader", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Lq0/a;", "Lq0/a;", "()Lq0/a;", "hapticFeedback", "Landroidx/compose/ui/platform/o0;", "Landroidx/compose/ui/platform/o0;", "w", "()Landroidx/compose/ui/platform/o0;", "viewConfiguration", "Landroidx/compose/ui/node/n0;", "Landroidx/compose/ui/node/n0;", "s", "()Landroidx/compose/ui/node/n0;", "sharedDrawScope", "Landroidx/compose/ui/platform/s2;", "Landroidx/compose/ui/platform/s2;", "z", "()Landroidx/compose/ui/platform/s2;", "windowInfo", "Landroidx/compose/ui/graphics/a2;", "t", "Landroidx/compose/ui/graphics/a2;", "()Landroidx/compose/ui/graphics/a2;", "canvasHolder", "", "value", "I", "x", "()I", "viewCount", "Landroidx/compose/ui/unit/v;", "J", "()J", "C", "(J)V", "testWindowSize", "Landroidx/compose/ui/platform/t1;", "Lkotlin/jvm/functions/Function0;", "calculateWindowSizeLambda", "androidx/compose/ui/platform/l1$e", "Landroidx/compose/ui/platform/l1$e;", "callback", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@a2
@SourceDebugExtension({"SMAP\nComposeViewContext.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeViewContext.android.kt\nandroidx/compose/ui/platform/ComposeViewContext\n+ 2 AndroidWindowInfo.android.kt\nandroidx/compose/ui/platform/LazyWindowInfo\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,483:1\n56#2:484\n57#2:486\n56#2:487\n57#2:489\n1#3:485\n1#3:488\n1047#4,6:490\n1047#4,6:496\n1047#4,6:503\n75#5:502\n*S KotlinDebug\n*F\n+ 1 ComposeViewContext.android.kt\nandroidx/compose/ui/platform/ComposeViewContext\n*L\n336#1:484\n336#1:486\n362#1:487\n362#1:489\n336#1:485\n362#1:488\n414#1:490,6\n417#1:496,6\n421#1:503,6\n420#1:502\n*E\n"})
public final class l1 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f35420y = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f35421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.m0 f35422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.lifecycle.o0 f35423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.savedstate.m f35424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.lifecycle.o2 f35425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final w0.d f35426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final w0.g f35427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Configuration f35428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<Configuration> f35429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.platform.d f35430j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final n0 f35431k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final f f35432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.platform.e f35433m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final x.b f35434n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<y.b> f35435o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final q0.a f35436p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final o0 f35437q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.n0 f35438r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final s2 f35439s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.a2 f35440t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f35441u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f35442v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final Function0<t1> f35443w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final e f35444x;

    /* JADX INFO: compiled from: ComposeViewContext.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "d", "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nComposeViewContext.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeViewContext.android.kt\nandroidx/compose/ui/platform/ComposeViewContext$ProvideCompositionLocals$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,483:1\n68#2,5:484\n*S KotlinDebug\n*F\n+ 1 ComposeViewContext.android.kt\nandroidx/compose/ui/platform/ComposeViewContext$ProvideCompositionLocals$1$1\n*L\n417#1:484,5\n*E\n"})
    static final class a extends Lambda implements Function1<androidx.compose.runtime.s1, androidx.compose.runtime.r1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w1 f35445b;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.l1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ComposeViewContext.android.kt\nandroidx/compose/ui/platform/ComposeViewContext$ProvideCompositionLocals$1$1\n*L\n1#1,629:1\n417#2:630\n*E\n"})
        public static final class C0271a implements androidx.compose.runtime.r1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ w1 f35446a;

            public C0271a(w1 w1Var) {
                this.f35446a = w1Var;
            }

            @Override // androidx.compose.runtime.r1
            public void dispose() {
                this.f35446a.d();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w1 w1Var) {
            super(1);
            this.f35445b = w1Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.runtime.r1 invoke(androidx.compose.runtime.s1 s1Var) {
            return new C0271a(this.f35445b);
        }
    }

    /* JADX INFO: compiled from: ComposeViewContext.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f35447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l1 f35448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f35449d;

        /* JADX INFO: compiled from: ComposeViewContext.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AndroidComposeView f35450b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l1 f35451c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f35452d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(AndroidComposeView androidComposeView, l1 l1Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                super(2);
                this.f35450b = androidComposeView;
                this.f35451c = l1Var;
                this.f35452d = function2;
            }

            @androidx.compose.runtime.internal.k0(endOffset = 19478, key = -1423844166, startOffset = 19254)
            @androidx.compose.runtime.q
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1423844166, i10, -1, "androidx.compose.ui.platform.ComposeViewContext.ProvideCompositionLocals.<anonymous>.<anonymous> (ComposeViewContext.android.kt:439)");
                }
                o1.a(this.f35450b, this.f35451c.u(), this.f35452d, h0Var, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(AndroidComposeView androidComposeView, l1 l1Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            super(2);
            this.f35447b = androidComposeView;
            this.f35448c = l1Var;
            this.f35449d = function2;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 19708, key = 1317454175, startOffset = 19025)
        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1317454175, i10, -1, "androidx.compose.ui.platform.ComposeViewContext.ProvideCompositionLocals.<anonymous> (ComposeViewContext.android.kt:436)");
            }
            if (androidx.compose.ui.l.f34035l) {
                h0Var.N(866239106);
                Context context = this.f35447b.getContext();
                AndroidComposeView androidComposeView = this.f35447b;
                androidComposeView.getClass();
                androidx.compose.runtime.y0.f(androidx.compose.ui.f0.d().e(MediaQuery_androidKt.t(context, androidComposeView, this.f35447b.F0(), h0Var, 0)), androidx.compose.runtime.internal.a0.e(-1423844166, true, new a(this.f35447b, this.f35448c, this.f35449d), h0Var, 54), h0Var, h6.f30453i | 48);
                h0Var.J();
            } else {
                h0Var.N(866651995);
                o1.a(this.f35447b, this.f35448c.u(), this.f35449d, h0Var, 0);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ComposeViewContext.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f35454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f35455d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f35456e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(AndroidComposeView androidComposeView, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.f35454c = androidComposeView;
            this.f35455d = function2;
            this.f35456e = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            l1.this.a(this.f35454c, this.f35455d, h0Var, n6.a(this.f35456e | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ComposeViewContext.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/t1;", "d", "()Landroidx/compose/ui/platform/t1;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function0<t1> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final t1 invoke() {
            return androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, l1.this.t()) ? s0.a(l1.this.v()) : t1.f35678c.b(l1.this.t(), androidx.compose.ui.unit.a.a(l1.this.v().getContext()));
        }
    }

    /* JADX INFO: compiled from: ComposeViewContext.android.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"androidx/compose/ui/platform/l1$e", "Landroid/content/ComponentCallbacks2;", "Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "Landroid/content/res/Configuration;", "configuration", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", "level", "onTrimMemory", "(I)V", "", "hasFocus", "onWindowFocusChanged", "(Z)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener {
        e() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            l1.this.B(configuration);
        }

        @Override // android.content.ComponentCallbacks
        @Deprecated(message = "This callback is superseded by onTrimMemory")
        public void onLowMemory() {
            l1.this.o().a();
            l1.this.q().a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            l1.this.o().a();
            l1.this.q().a();
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public void onWindowFocusChanged(boolean z10) {
            l1.this.z().h(z10);
        }
    }

    private l1(l1 l1Var, View view, androidx.compose.runtime.m0 m0Var, androidx.lifecycle.o0 o0Var, androidx.savedstate.m mVar, androidx.lifecycle.o2 o2Var, boolean z10) {
        w0.d dVar;
        Configuration configuration;
        androidx.compose.runtime.e5<Configuration> e5VarL;
        androidx.compose.ui.platform.d dVar2;
        n0 n0Var;
        f fVar;
        androidx.compose.ui.platform.e eVar;
        x.b g0Var;
        androidx.compose.runtime.e5<y.b> e5VarK;
        o0 o0Var2;
        androidx.compose.ui.graphics.a2 a2Var;
        androidx.compose.ui.node.n0 n0Var2;
        w0.g gVar;
        this.f35421a = view;
        this.f35422b = m0Var;
        this.f35423c = o0Var;
        this.f35424d = mVar;
        this.f35425e = o2Var;
        if (z10) {
            Intrinsics.m(l1Var);
            dVar = l1Var.f35426f;
        } else {
            dVar = new w0.d();
        }
        this.f35426f = dVar;
        this.f35427g = (l1Var == null || (gVar = l1Var.f35427g) == null) ? new w0.g() : gVar;
        if (z10) {
            Intrinsics.m(l1Var);
            configuration = l1Var.f35428h;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.f35428h = configuration;
        if (z10) {
            Intrinsics.m(l1Var);
            e5VarL = l1Var.f35429i;
        } else {
            e5VarL = t8.l(new Configuration(configuration), null, 2, null);
        }
        this.f35429i = e5VarL;
        if (z10) {
            Intrinsics.m(l1Var);
            dVar2 = l1Var.f35430j;
        } else {
            dVar2 = new androidx.compose.ui.platform.d(view.getContext());
        }
        this.f35430j = dVar2;
        if (z10) {
            Intrinsics.m(l1Var);
            n0Var = l1Var.f35431k;
        } else {
            n0Var = new n0(view.getContext());
        }
        this.f35431k = n0Var;
        if (z10) {
            Intrinsics.m(l1Var);
            fVar = l1Var.f35432l;
        } else {
            fVar = new f(view.getContext());
        }
        this.f35432l = fVar;
        if (z10) {
            Intrinsics.m(l1Var);
            eVar = l1Var.f35433m;
        } else {
            eVar = new androidx.compose.ui.platform.e(fVar);
        }
        this.f35433m = eVar;
        if (z10) {
            Intrinsics.m(l1Var);
            g0Var = l1Var.f35434n;
        } else {
            g0Var = new g0(view.getContext());
        }
        this.f35434n = g0Var;
        if (z10) {
            Intrinsics.m(l1Var);
            e5VarK = l1Var.f35435o;
        } else {
            e5VarK = t8.k(androidx.compose.ui.text.font.h0.a(view.getContext()), t8.v());
        }
        this.f35435o = e5VarK;
        this.f35436p = view == (l1Var != null ? l1Var.f35421a : null) ? l1Var.f35436p : new q0.c(view);
        if (z10) {
            Intrinsics.m(l1Var);
            o0Var2 = l1Var.f35437q;
        } else {
            o0Var2 = new o0(ViewConfiguration.get(view.getContext()));
        }
        this.f35437q = o0Var2;
        this.f35438r = (l1Var == null || (n0Var2 = l1Var.f35438r) == null) ? new androidx.compose.ui.node.n0(null, 1, null) : n0Var2;
        this.f35439s = new s2();
        this.f35440t = (l1Var == null || (a2Var = l1Var.f35440t) == null) ? new androidx.compose.ui.graphics.a2() : a2Var;
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f35442v = androidx.compose.ui.unit.v.f37267c;
        this.f35443w = new d();
        this.f35444x = new e();
    }

    private final void D() {
        this.f35421a.getContext().registerComponentCallbacks(this.f35444x);
        B(this.f35421a.getResources().getConfiguration());
        this.f35439s.h(this.f35421a.hasWindowFocus());
        this.f35439s.g(this.f35443w);
        s2 s2Var = this.f35439s;
        Function0<t1> function0 = this.f35443w;
        androidx.compose.runtime.e5 e5Var = s2Var.f35673b;
        if (e5Var != null) {
            e5Var.setValue(function0.invoke());
        }
        this.f35421a.getViewTreeObserver().addOnWindowFocusChangeListener(this.f35444x);
    }

    private final void E() {
        this.f35421a.getContext().unregisterComponentCallbacks(this.f35444x);
        this.f35439s.g(null);
        this.f35421a.getViewTreeObserver().removeOnWindowFocusChangeListener(this.f35444x);
    }

    public static /* synthetic */ l1 c(l1 l1Var, View view, androidx.compose.runtime.m0 m0Var, androidx.lifecycle.o0 o0Var, androidx.savedstate.m mVar, androidx.lifecycle.o2 o2Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            view = l1Var.f35421a;
        }
        if ((i10 & 2) != 0) {
            m0Var = l1Var.f35422b;
        }
        if ((i10 & 4) != 0) {
            o0Var = l1Var.f35423c;
        }
        if ((i10 & 8) != 0) {
            mVar = l1Var.f35424d;
        }
        if ((i10 & 16) != 0) {
            o2Var = l1Var.f35425e;
        }
        androidx.lifecycle.o2 o2Var2 = o2Var;
        androidx.lifecycle.o0 o0Var2 = o0Var;
        return l1Var.b(view, m0Var, o0Var2, mVar, o2Var2);
    }

    public static /* synthetic */ void m() {
    }

    public final void A() {
        int i10 = this.f35441u + 1;
        this.f35441u = i10;
        if (i10 == 1) {
            D();
        }
    }

    public final void B(@qd.l Configuration configuration) {
        int iUpdateFrom = this.f35428h.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            this.f35426f.c(iUpdateFrom);
            this.f35429i.setValue(new Configuration(configuration));
            this.f35427g.a();
            if ((268435456 & iUpdateFrom) != 0) {
                this.f35435o.setValue(androidx.compose.ui.text.font.h0.a(this.f35421a.getContext()));
            }
            if (((-1342235264) & iUpdateFrom) != 0) {
                s2 s2Var = this.f35439s;
                Function0<t1> function0 = this.f35443w;
                androidx.compose.runtime.e5 e5Var = s2Var.f35673b;
                if (e5Var != null) {
                    e5Var.setValue(function0.invoke());
                }
            }
        }
    }

    public final void C(long j10) {
        this.f35442v = j10;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 19714, key = 123858079, startOffset = 17178)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public final void a(@qd.l AndroidComposeView androidComposeView, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(123858079);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(androidComposeView) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(this) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(123858079, i11, -1, "androidx.compose.ui.platform.ComposeViewContext.ProvideCompositionLocals (ComposeViewContext.android.kt:403)");
            }
            Object tag = androidComposeView.getTag(i0.b.M);
            Set set = null;
            Set set2 = TypeIntrinsics.J(tag) ? (Set) tag : null;
            if (set2 == null) {
                Object parent = androidComposeView.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(i0.b.M) : null;
                if (TypeIntrinsics.J(tag2)) {
                    set = (Set) tag2;
                }
            } else {
                set = set2;
            }
            if (set != null) {
                set.add(h0VarA0.s0());
                h0VarA0.n0();
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = y1.b(androidComposeView, this.f35424d);
                h0VarA0.h0(objR0);
            }
            w1 w1Var = (w1) objR0;
            Unit unit = Unit.f107790a;
            boolean zT0 = h0VarA0.t0(w1Var);
            Object objR02 = h0VarA0.r0();
            if (zT0 || objR02 == aVar.a()) {
                objR02 = new a(w1Var);
                h0VarA0.h0(objR02);
            }
            androidx.compose.runtime.y1.d(unit, (Function1) objR02, h0VarA0, 6);
            boolean zBooleanValue = ((Boolean) h0VarA0.f0(o1.A())).booleanValue() | androidComposeView.d2();
            boolean zM = h0VarA0.M(androidComposeView);
            Object objR03 = h0VarA0.r0();
            if (zM || objR03 == aVar.a()) {
                objR03 = new q5(androidComposeView);
                h0VarA0.h0(objR03);
            }
            androidx.compose.runtime.y0.g(new h6[]{androidx.lifecycle.compose.d0.c().e(this.f35423c), q3.b.c().e(this.f35424d), AndroidCompositionLocals_androidKt.d().e(this.f35426f), AndroidCompositionLocals_androidKt.f().e(this.f35427g), AndroidCompositionLocals_androidKt.c().e(androidComposeView.getContext()), androidx.compose.runtime.tooling.y.c().e(set), AndroidCompositionLocals_androidKt.b().e(androidComposeView.O1()), androidx.compose.runtime.saveable.z.g().e(w1Var), AndroidCompositionLocals_androidKt.i().e(androidComposeView), o1.z().e(Boolean.valueOf(zBooleanValue)), o1.G().e(androidComposeView.c()), androidx.compose.runtime.w2.c().e((q5) objR03)}, androidx.compose.runtime.internal.a0.e(1317454175, true, new b(androidComposeView, this, function2), h0VarA0, 54), h0VarA0, h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new c(androidComposeView, function2, i10));
        }
    }

    @qd.l
    public final l1 b(@qd.l View view, @qd.l androidx.compose.runtime.m0 m0Var, @qd.l androidx.lifecycle.o0 o0Var, @qd.l androidx.savedstate.m mVar, @qd.m androidx.lifecycle.o2 o2Var) {
        return new l1(this, view, m0Var, o0Var, mVar, o2Var, false, 64, null);
    }

    public final void d() {
        int i10 = this.f35441u - 1;
        this.f35441u = i10;
        if (i10 < 0) {
            this.f35441u = 0;
        }
        if (this.f35441u == 0) {
            E();
        }
    }

    @qd.l
    public final androidx.compose.ui.platform.d e() {
        return this.f35430j;
    }

    @qd.l
    public final androidx.compose.ui.graphics.a2 f() {
        return this.f35440t;
    }

    @qd.l
    public final androidx.compose.ui.platform.e g() {
        return this.f35433m;
    }

    @qd.l
    public final f h() {
        return this.f35432l;
    }

    @qd.l
    public final androidx.compose.runtime.m0 i() {
        return this.f35422b;
    }

    @qd.l
    public final androidx.compose.runtime.e5<Configuration> j() {
        return this.f35429i;
    }

    @qd.l
    public final androidx.compose.runtime.e5<y.b> k() {
        return this.f35435o;
    }

    @qd.l
    public final x.b l() {
        return this.f35434n;
    }

    @qd.l
    public final q0.a n() {
        return this.f35436p;
    }

    @qd.l
    public final w0.d o() {
        return this.f35426f;
    }

    @qd.l
    public final androidx.lifecycle.o0 p() {
        return this.f35423c;
    }

    @qd.l
    public final w0.g q() {
        return this.f35427g;
    }

    @qd.l
    public final androidx.savedstate.m r() {
        return this.f35424d;
    }

    @qd.l
    public final androidx.compose.ui.node.n0 s() {
        return this.f35438r;
    }

    @androidx.annotation.m1
    public final long t() {
        return this.f35442v;
    }

    @qd.l
    public final n0 u() {
        return this.f35431k;
    }

    @qd.l
    public final View v() {
        return this.f35421a;
    }

    @qd.l
    public final o0 w() {
        return this.f35437q;
    }

    @androidx.annotation.m1
    public final int x() {
        return this.f35441u;
    }

    @qd.m
    public final androidx.lifecycle.o2 y() {
        return this.f35425e;
    }

    @qd.l
    public final s2 z() {
        return this.f35439s;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ l1(l1 l1Var, View view, androidx.compose.runtime.m0 m0Var, androidx.lifecycle.o0 o0Var, androidx.savedstate.m mVar, androidx.lifecycle.o2 o2Var, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        View view2;
        if ((i10 & 64) != 0) {
            z10 = Intrinsics.g((l1Var == null || (view2 = l1Var.f35421a) == null) ? null : view2.getContext(), view.getContext());
        }
        this(l1Var, view, m0Var, o0Var, mVar, o2Var, z10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ l1(View view, androidx.compose.runtime.m0 m0Var, androidx.lifecycle.o0 o0Var, androidx.savedstate.m mVar, androidx.lifecycle.o2 o2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 2) != 0 && (m0Var = x5.e(view)) == null) {
            m0Var = x5.i(view);
        }
        androidx.compose.runtime.m0 m0Var2 = m0Var;
        if ((i10 & 4) != 0 && (o0Var = androidx.lifecycle.q2.a(view)) == null) {
            throw new IllegalStateException("Composed into a View which doesn't propagate ViewTreeLifecycleOwner!");
        }
        androidx.lifecycle.o0 o0Var2 = o0Var;
        if ((i10 & 8) != 0 && (mVar = androidx.savedstate.r.a(view)) == null) {
            throw new IllegalStateException("Composed into a View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
        }
        this(view, m0Var2, o0Var2, mVar, (i10 & 16) != 0 ? androidx.lifecycle.s2.a(view) : o2Var);
    }

    public l1(@qd.l View view, @qd.l androidx.compose.runtime.m0 m0Var, @qd.l androidx.lifecycle.o0 o0Var, @qd.l androidx.savedstate.m mVar, @qd.m androidx.lifecycle.o2 o2Var) {
        this(n1.d(view), view, m0Var, o0Var, mVar, o2Var, false, 64, null);
    }
}