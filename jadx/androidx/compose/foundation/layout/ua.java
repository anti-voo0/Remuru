package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.PlaybackException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\f\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f\"\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\f\"\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\f\"\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0018\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0016\"\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\f\"\u0014\u0010\u001b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\f\"\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\f\"\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\f¨\u0006 "}, d2 = {"Landroidx/compose/ui/g0;", "f", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/layout/k;", "windowInsets", "Landroidx/compose/foundation/layout/cc;", "side", "Landroidx/compose/ui/input/nestedscroll/a;", "h", "(Landroidx/compose/foundation/layout/k;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/input/nestedscroll/a;", "", "a", "F", "Inflection", "b", "PlatformFlingScrollFriction", "c", "GravityEarth", "d", "InchesPerMeter", "", "e", "D", "DecelerationRate", "DecelMinusOne", "g", "StartTension", "EndTension", "i", "P1", "j", "P2", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsConnection_androidKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,708:1\n110#2:709\n75#3:710\n75#3:711\n75#3:712\n1047#4,6:713\n1047#4,6:719\n68#5,5:725\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsConnection_androidKt\n*L\n76#1:709\n110#1:710\n112#1:711\n113#1:712\n115#1:713,6\n118#1:719,6\n118#1:725,5\n*E\n"})
public final class ua {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f10552a = 0.35f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f10553b = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f10554c = 9.80665f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f10555d = 39.37f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final double f10556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final double f10557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f10558g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f10559h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f10560i = 0.175f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f10561j = 0.35000002f;

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsConnection_androidKt\n*L\n1#1,156:1\n76#2:157\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public a() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("imeNestedScroll");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsConnection_androidKt\n*L\n1#1,629:1\n118#2:630\n*E\n"})
    public static final class b implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kb f10562a;

        public b(kb kbVar) {
            this.f10562a = kbVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f10562a.l();
        }
    }

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        f10556e = dLog;
        f10557f = dLog - 1.0d;
    }

    public static androidx.compose.runtime.r1 a(kb kbVar, androidx.compose.runtime.s1 s1Var) {
        return new b(kbVar);
    }

    @o2
    @qd.l
    public static final androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var) {
        if (Build.VERSION.SDK_INT < 30) {
            return g0Var;
        }
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new a(1) : androidx.compose.ui.platform.l2.b(), new ta());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3338, key = -369978792, startOffset = 3099)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 g(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-369978792);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-369978792, i10, -1, "androidx.compose.foundation.layout.imeNestedScroll.<anonymous> (WindowInsetsConnection.android.kt:76)");
        }
        k kVarJ = xa.f10671y.d(h0Var, 6).j();
        cc.f9823b.getClass();
        androidx.compose.ui.g0 g0VarB = androidx.compose.ui.input.nestedscroll.d.b(g0Var, h(kVarJ, cc.f9831j, h0Var, 48), null, 2, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarB;
    }

    @o2
    @androidx.compose.runtime.internal.k0(endOffset = PlaybackException.f47539p1, key = -1011341039, startOffset = 4271)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.input.nestedscroll.a h(@qd.l k kVar, int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11) {
        h0Var.N(-1011341039);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1011341039, i11, -1, "androidx.compose.foundation.layout.rememberWindowInsetsConnection (WindowInsetsConnection.android.kt:105)");
        }
        if (Build.VERSION.SDK_INT < 30) {
            k2 k2Var = k2.f10114a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return k2Var;
        }
        s9 s9VarA = s9.f10409a.a(i10, (androidx.compose.ui.unit.x) h0Var.f0(androidx.compose.ui.platform.o1.u()));
        View view = (View) h0Var.f0(AndroidCompositionLocals_androidKt.i());
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        boolean zM = ((((i11 & 14) ^ 6) > 4 && h0Var.M(kVar)) || (i11 & 6) == 4) | h0Var.M(view) | h0Var.M(s9VarA) | h0Var.M(eVar);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new kb(kVar, view, s9VarA, eVar);
            h0Var.h0(objR0);
        }
        final kb kbVar = (kb) objR0;
        boolean zT0 = h0Var.t0(kbVar);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function1() { // from class: androidx.compose.foundation.layout.sa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ua.a(kbVar, (androidx.compose.runtime.s1) obj);
                }
            };
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.d(kbVar, (Function1) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return kbVar;
    }

    private static final androidx.compose.runtime.r1 i(kb kbVar, androidx.compose.runtime.s1 s1Var) {
        return new b(kbVar);
    }
}