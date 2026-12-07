package androidx.compose.foundation.layout;

import android.graphics.Path;
import android.view.View;
import android.view.WindowInsets;
import androidx.compose.foundation.layout.xa;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsets.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 M2\u00020\u0001:\u0001\u0015B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001c\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010 \u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010#\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\u0018R\u0017\u0010&\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018R\u0017\u0010)\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b'\u0010\u0016\u001a\u0004\b(\u0010\u0018R\u0017\u0010,\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b*\u0010\u0016\u001a\u0004\b+\u0010\u0018R\u0017\u0010.\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b-\u0010\u0018R\u0017\u00103\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b\u001d\u00100\u001a\u0004\b1\u00102R/\u0010;\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u0001048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b*\u00108\"\u0004\b9\u0010:R\u0017\u0010A\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010C\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b\u001f\u0010>\u001a\u0004\bB\u0010@R\u0017\u0010E\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b\"\u0010>\u001a\u0004\bD\u0010@R\u0017\u0010G\u001a\u00020/8\u0006¢\u0006\f\n\u0004\bF\u00100\u001a\u0004\b!\u00102R\u0017\u0010H\u001a\u00020/8\u0006¢\u0006\f\n\u0004\bD\u00100\u001a\u0004\bF\u00102R\u0017\u0010J\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\bI\u00102R\u0017\u0010L\u001a\u00020/8\u0006¢\u0006\f\n\u0004\bB\u00100\u001a\u0004\bK\u00102R\u0017\u0010N\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b%\u00100\u001a\u0004\bM\u00102R\u0017\u0010O\u001a\u00020/8\u0006¢\u0006\f\n\u0004\bI\u00100\u001a\u0004\b=\u00102R\u0017\u0010P\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b(\u00100\u001a\u0004\b6\u00102R\u001d\u0010U\u001a\u00020Q8\u0006¢\u0006\u0012\n\u0004\bK\u0010R\u0012\u0004\b'\u0010T\u001a\u0004\b$\u0010SR\u0016\u0010W\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010VR\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010Y¨\u0006["}, d2 = {"Landroidx/compose/foundation/layout/xa;", "", "Landroidx/core/view/o3;", "insets", "Landroid/view/View;", "view", "<init>", "(Landroidx/core/view/o3;Landroid/view/View;)V", "", "A", "(Landroid/view/View;)V", "c", "windowInsets", "", "types", "C", "(Landroidx/core/view/o3;I)V", "E", "(Landroidx/core/view/o3;)V", "F", "Landroidx/compose/foundation/layout/k;", "a", "Landroidx/compose/foundation/layout/k;", "d", "()Landroidx/compose/foundation/layout/k;", "captionBar", "b", "i", "displayCutout", "j", "ime", "m", "mandatorySystemGestures", "e", "n", "navigationBars", "f", "s", "statusBars", "g", "u", "systemBars", "h", "w", "systemGestures", "x", "tappableElement", "Landroidx/compose/foundation/layout/ja;", "Landroidx/compose/foundation/layout/ja;", "z", "()Landroidx/compose/foundation/layout/ja;", "waterfall", "Landroidx/compose/ui/graphics/d4;", "<set-?>", "k", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/ui/graphics/d4;", "B", "(Landroidx/compose/ui/graphics/d4;)V", "cutoutPath", "Landroidx/compose/foundation/layout/qa;", "l", "Landroidx/compose/foundation/layout/qa;", "q", "()Landroidx/compose/foundation/layout/qa;", "safeDrawing", "r", "safeGestures", "p", "safeContent", "o", "captionBarIgnoringVisibility", "navigationBarsIgnoringVisibility", "t", "statusBarsIgnoringVisibility", "v", "systemBarsIgnoringVisibility", "y", "tappableElementIgnoringVisibility", "imeAnimationTarget", "imeAnimationSource", "", "Z", "()Z", "()V", "consumes", "I", "accessCount", "Landroidx/compose/foundation/layout/o6;", "Landroidx/compose/foundation/layout/o6;", "insetsListener", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nWindowInsets.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,723:1\n85#2:724\n117#2,2:725\n*S KotlinDebug\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder\n*L\n375#1:724\n375#1:725,2\n*E\n"})
public final class xa {
    private static boolean B = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f10672z = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k f10673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final k f10674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final k f10675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final k f10676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final k f10677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final k f10678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final k f10679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final k f10680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final k f10681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final ja f10682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f10683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final qa f10684l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final qa f10685m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final qa f10686n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final ja f10687o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final ja f10688p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final ja f10689q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final ja f10690r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final ja f10691s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final ja f10692t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final ja f10693u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f10694v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f10695w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final o6 f10696x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    public static final a f10671y = new a();

    @qd.l
    private static final WeakHashMap<View, xa> A = new WeakHashMap<>();

    /* JADX INFO: compiled from: WindowInsets.android.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/xa$a;", "", "<init>", "()V", "Landroidx/core/view/o3;", "windowInsets", "", "type", "", "name", "Landroidx/compose/foundation/layout/k;", "h", "(Landroidx/core/view/o3;ILjava/lang/String;)Landroidx/compose/foundation/layout/k;", "Landroidx/compose/foundation/layout/ja;", "i", "(Landroidx/core/view/o3;ILjava/lang/String;)Landroidx/compose/foundation/layout/ja;", "", "testInsets", "", "g", "(Z)V", "Landroidx/compose/foundation/layout/xa;", "d", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/xa;", "Landroid/view/View;", "view", "f", "(Landroid/view/View;)Landroidx/compose/foundation/layout/xa;", "Ljava/util/WeakHashMap;", "viewMap", "Ljava/util/WeakHashMap;", "Z", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowInsets.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,723:1\n75#2:724\n1047#3,6:725\n384#4,7:731\n1#5:738\n68#6,5:739\n*S KotlinDebug\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n*L\n576#1:724\n579#1:725,6\n591#1:731,7\n581#1:739,5\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.xa$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n*L\n1#1,629:1\n581#2:630\n*E\n"})
        public static final class C0076a implements androidx.compose.runtime.r1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ xa f10697a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f10698b;

            public C0076a(xa xaVar, View view) {
                this.f10697a = xaVar;
                this.f10698b = view;
            }

            @Override // androidx.compose.runtime.r1
            public void dispose() {
                this.f10697a.c(this.f10698b);
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.runtime.r1 e(xa xaVar, View view, androidx.compose.runtime.s1 s1Var) {
            xaVar.A(view);
            return new C0076a(xaVar, view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final k h(androidx.core.view.o3 o3Var, int i10, String str) {
            k kVar = new k(i10, str);
            if (o3Var != null) {
                kVar.j(o3Var, i10);
            }
            return kVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ja i(androidx.core.view.o3 o3Var, int i10, String str) {
            androidx.core.graphics.m mVarG;
            if (o3Var == null || (mVarG = o3Var.g(i10)) == null) {
                mVarG = androidx.core.graphics.m.f43019e;
            }
            return jc.a(mVarG, str);
        }

        @androidx.compose.runtime.internal.k0(endOffset = 23923, key = -1366542614, startOffset = 23601)
        @qd.l
        @androidx.compose.runtime.q
        public final xa d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1366542614, i10, -1, "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:574)");
            }
            final View view = (View) h0Var.f0(AndroidCompositionLocals_androidKt.i());
            final xa xaVarF = f(view);
            boolean zT0 = h0Var.t0(xaVarF) | h0Var.t0(view);
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.foundation.layout.wa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return xa.a.e(xaVarF, view, (androidx.compose.runtime.s1) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.runtime.y1.d(xaVarF, (Function1) objR0, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            return xaVarF;
        }

        @qd.l
        public final xa f(@qd.l View view) {
            xa xaVar;
            synchronized (xa.A) {
                try {
                    WeakHashMap weakHashMap = xa.A;
                    Object obj = weakHashMap.get(view);
                    Object obj2 = obj;
                    if (obj == null) {
                        xa xaVar2 = new xa(null, view, false ? 1 : 0);
                        weakHashMap.put(view, xaVar2);
                        obj2 = xaVar2;
                    }
                    xaVar = (xa) obj2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return xaVar;
        }

        @qd.p
        public final void g(boolean z10) {
            xa.B = z10;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ xa(androidx.core.view.o3 o3Var, View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(o3Var, view);
    }

    private final void B(androidx.compose.ui.graphics.d4 d4Var) {
        this.f10683k.setValue(d4Var);
    }

    public static /* synthetic */ void D(xa xaVar, androidx.core.view.o3 o3Var, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        xaVar.C(o3Var, i10);
    }

    public static /* synthetic */ void g() {
    }

    public final void A(@qd.l View view) {
        if (this.f10695w == 0) {
            androidx.core.view.y1.l2(view, this.f10696x);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.f10696x);
            androidx.core.view.y1.I2(view, this.f10696x);
        }
        this.f10695w++;
    }

    public final void C(@qd.l androidx.core.view.o3 o3Var, int i10) {
        androidx.core.graphics.m mVarH;
        Path pathC;
        androidx.compose.ui.graphics.v0 v0Var = null;
        if (B) {
            WindowInsets windowInsetsK = o3Var.K();
            Intrinsics.m(windowInsetsK);
            o3Var = androidx.core.view.o3.M(windowInsetsK, null);
        }
        this.f10673a.j(o3Var, i10);
        this.f10675c.j(o3Var, i10);
        this.f10674b.j(o3Var, i10);
        this.f10677e.j(o3Var, i10);
        this.f10678f.j(o3Var, i10);
        this.f10679g.j(o3Var, i10);
        this.f10680h.j(o3Var, i10);
        this.f10681i.j(o3Var, i10);
        this.f10676d.j(o3Var, i10);
        if (i10 == 0) {
            this.f10687o.g(jc.V(o3Var.g(4)));
            this.f10688p.g(jc.V(o3Var.g(2)));
            this.f10689q.g(jc.V(o3Var.g(1)));
            this.f10690r.g(jc.V(o3Var.g(519)));
            this.f10691s.g(jc.V(o3Var.g(64)));
            androidx.core.view.z zVarE = o3Var.e();
            ja jaVar = this.f10682j;
            if (zVarE == null || (mVarH = zVarE.h()) == null) {
                mVarH = androidx.core.graphics.m.f43019e;
            }
            jaVar.g(jc.V(mVarH));
            if (zVarE != null && (pathC = zVarE.c()) != null) {
                v0Var = new androidx.compose.ui.graphics.v0(pathC);
            }
            B(v0Var);
        }
        androidx.compose.runtime.snapshots.m.f31262e.A();
    }

    public final void E(@qd.l androidx.core.view.o3 o3Var) {
        this.f10693u.g(jc.V(o3Var.f(8)));
    }

    public final void F(@qd.l androidx.core.view.o3 o3Var) {
        this.f10692t.g(jc.V(o3Var.f(8)));
    }

    public final void c(@qd.l View view) {
        int i10 = this.f10695w - 1;
        this.f10695w = i10;
        if (i10 == 0) {
            androidx.core.view.y1.l2(view, null);
            androidx.core.view.y1.I2(view, null);
            view.removeOnAttachStateChangeListener(this.f10696x);
        }
    }

    @qd.l
    public final k d() {
        return this.f10673a;
    }

    @qd.l
    public final ja e() {
        return this.f10687o;
    }

    public final boolean f() {
        return this.f10694v;
    }

    @qd.m
    public final androidx.compose.ui.graphics.d4 h() {
        return (androidx.compose.ui.graphics.d4) this.f10683k.getValue();
    }

    @qd.l
    public final k i() {
        return this.f10674b;
    }

    @qd.l
    public final k j() {
        return this.f10675c;
    }

    @qd.l
    public final ja k() {
        return this.f10693u;
    }

    @qd.l
    public final ja l() {
        return this.f10692t;
    }

    @qd.l
    public final k m() {
        return this.f10676d;
    }

    @qd.l
    public final k n() {
        return this.f10677e;
    }

    @qd.l
    public final ja o() {
        return this.f10688p;
    }

    @qd.l
    public final qa p() {
        return this.f10686n;
    }

    @qd.l
    public final qa q() {
        return this.f10684l;
    }

    @qd.l
    public final qa r() {
        return this.f10685m;
    }

    @qd.l
    public final k s() {
        return this.f10678f;
    }

    @qd.l
    public final ja t() {
        return this.f10689q;
    }

    @qd.l
    public final k u() {
        return this.f10679g;
    }

    @qd.l
    public final ja v() {
        return this.f10690r;
    }

    @qd.l
    public final k w() {
        return this.f10680h;
    }

    @qd.l
    public final k x() {
        return this.f10681i;
    }

    @qd.l
    public final ja y() {
        return this.f10691s;
    }

    @qd.l
    public final ja z() {
        return this.f10682j;
    }

    private xa(androidx.core.view.o3 o3Var, View view) {
        androidx.core.view.z zVarE;
        Path pathC;
        androidx.core.view.z zVarE2;
        androidx.core.graphics.m mVarH;
        a aVar = f10671y;
        k kVarH = aVar.h(o3Var, 4, "captionBar");
        this.f10673a = kVarH;
        k kVarH2 = aVar.h(o3Var, 128, "displayCutout");
        this.f10674b = kVarH2;
        k kVarH3 = aVar.h(o3Var, 8, "ime");
        this.f10675c = kVarH3;
        k kVarH4 = aVar.h(o3Var, 32, "mandatorySystemGestures");
        this.f10676d = kVarH4;
        k kVarH5 = aVar.h(o3Var, 2, "navigationBars");
        this.f10677e = kVarH5;
        k kVarH6 = aVar.h(o3Var, 1, "statusBars");
        this.f10678f = kVarH6;
        k kVarH7 = aVar.h(o3Var, 519, "systemBars");
        this.f10679g = kVarH7;
        k kVarH8 = aVar.h(o3Var, 16, "systemGestures");
        this.f10680h = kVarH8;
        k kVarH9 = aVar.h(o3Var, 64, "tappableElement");
        this.f10681i = kVarH9;
        ja jaVarA = jc.a((o3Var == null || (zVarE2 = o3Var.e()) == null || (mVarH = zVarE2.h()) == null) ? androidx.core.graphics.m.f43019e : mVarH, "waterfall");
        this.f10682j = jaVarA;
        this.f10683k = androidx.compose.runtime.y8.g((o3Var == null || (zVarE = o3Var.e()) == null || (pathC = zVarE.c()) == null) ? null : new androidx.compose.ui.graphics.v0(pathC), null, 2, null);
        da daVar = new da(new da(kVarH7, kVarH3), kVarH2);
        this.f10684l = daVar;
        da daVar2 = new da(new da(new da(kVarH9, kVarH4), kVarH8), jaVarA);
        this.f10685m = daVar2;
        this.f10686n = new da(daVar, daVar2);
        this.f10687o = aVar.i(o3Var, 4, "captionBarIgnoringVisibility");
        this.f10688p = aVar.i(o3Var, 2, "navigationBarsIgnoringVisibility");
        this.f10689q = aVar.i(o3Var, 1, "statusBarsIgnoringVisibility");
        this.f10690r = aVar.i(o3Var, 519, "systemBarsIgnoringVisibility");
        this.f10691s = aVar.i(o3Var, 64, "tappableElementIgnoringVisibility");
        androidx.core.graphics.m mVar = androidx.core.graphics.m.f43019e;
        this.f10692t = jc.a(mVar, "imeAnimationTarget");
        this.f10693u = jc.a(mVar, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(i0.b.K) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f10694v = bool != null ? bool.booleanValue() : false;
        this.f10696x = new o6(this);
        androidx.core.view.o3 o3VarT0 = androidx.core.view.y1.t0(view);
        if (o3VarT0 != null) {
            kVarH.i(o3VarT0.C(4));
            kVarH2.i(o3VarT0.C(128));
            kVarH3.i(o3VarT0.C(8));
            kVarH4.i(o3VarT0.C(32));
            kVarH5.i(o3VarT0.C(2));
            kVarH6.i(o3VarT0.C(1));
            kVarH7.i(o3VarT0.C(519));
            kVarH8.i(o3VarT0.C(16));
            kVarH9.i(o3VarT0.C(64));
        }
    }
}