package androidx.compose.material3;

import androidx.compose.material3.d10;
import androidx.compose.material3.qs;
import androidx.compose.runtime.h0;
import androidx.compose.ui.node.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a<\u0010\u0015\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a;\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\f2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001d2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\fH\u0003¢\u0006\u0004\b \u0010!*b\b\u0002\u0010$\"-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u0007¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u0007¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¨\u0006%"}, d2 = {"Landroidx/compose/material3/e10;", "hostState", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/material3/t00;", "", "Landroidx/compose/runtime/q;", "snackbar", "f", "(Landroidx/compose/material3/e10;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/material3/v00;", "", "hasAction", "Landroidx/compose/ui/platform/c;", "accessibilityManager", "", "m", "(Landroidx/compose/material3/v00;ZLandroidx/compose/ui/platform/c;)J", "current", "content", "d", "(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/animation/core/n;", "", "animation", "visible", "Lkotlin/Function0;", "onAnimationFinish", "Landroidx/compose/runtime/d9;", "j", "(Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "l", "(Landroidx/compose/animation/core/n;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "Lkotlin/ParameterName;", "name", "FadeInFadeOutTransition", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,423:1\n75#2:424\n1282#3,6:425\n1282#3,6:432\n1282#3,6:504\n1282#3,6:510\n1282#3,6:516\n1282#3,6:522\n1282#3,6:528\n78#4:431\n150#5,3:438\n34#5,6:441\n153#5:447\n197#5,2:448\n34#5,6:450\n199#5:456\n34#5,6:494\n70#6:457\n67#6,9:458\n77#6:503\n79#7,6:467\n86#7,3:482\n89#7,2:491\n93#7:502\n347#8,9:473\n356#8:493\n357#8,2:500\n4206#9,6:485\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt\n*L\n223#1:424\n224#1:425,6\n329#1:432,6\n405#1:504,6\n407#1:510,6\n408#1:516,6\n417#1:522,6\n418#1:528,6\n328#1:431\n332#1:438,3\n332#1:441,6\n332#1:447\n337#1:448,2\n337#1:450,6\n337#1:456\n383#1:494,6\n381#1:457\n381#1:458,9\n381#1:503\n381#1:467,6\n381#1:482,3\n381#1:491,2\n381#1:502\n381#1:473,9\n381#1:493\n381#1:500,2\n381#1:485,6\n*E\n"})
public final class d10 {

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt$FadeInFadeOutWithScale$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,423:1\n1282#2,6:424\n1282#2,6:430\n70#3:436\n67#3,9:437\n77#3:476\n79#4,6:446\n86#4,3:461\n89#4,2:470\n93#4:475\n347#5,9:452\n356#5,3:472\n4206#6,6:464\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt$FadeInFadeOutWithScale$1$1\n*L\n345#1:424,6\n365#1:430,6\n359#1:436\n359#1:437,9\n359#1:476\n359#1:446,6\n359#1:461,3\n359#1:470,2\n359#1:475\n359#1:452,9\n359#1:472,3\n359#1:464,6\n*E\n"})
    static final class a implements Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit>, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t00 f21295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t00 f21296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kg<t00> f21297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f21298d;

        a(t00 t00Var, t00 t00Var2, kg<t00> kgVar, String str) {
            this.f21295a = t00Var;
            this.f21296b = t00Var2;
            this.f21297c = kgVar;
            this.f21298d = str;
        }

        public static boolean e(t00 t00Var) {
            t00Var.dismiss();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit l(final t00 t00Var, kg kgVar) {
            if (!Intrinsics.g(t00Var, kgVar.a())) {
                CollectionsKt.N0(kgVar.b(), new Function1() { // from class: androidx.compose.material3.a10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(d10.a.n(t00Var, (jg) obj));
                    }
                });
                androidx.compose.runtime.k6 k6VarC = kgVar.c();
                if (k6VarC != null) {
                    k6VarC.invalidate();
                }
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean n(t00 t00Var, jg jgVar) {
            return Intrinsics.g(jgVar.e(), t00Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit o(boolean z10, String str, final t00 t00Var, androidx.compose.ui.semantics.k0 k0Var) {
            if (z10) {
                androidx.compose.ui.semantics.k.f35977b.getClass();
                androidx.compose.ui.semantics.h0.O1(k0Var, androidx.compose.ui.semantics.k.f35978c);
            }
            androidx.compose.ui.semantics.h0.p(k0Var, null, new Function0() { // from class: androidx.compose.material3.z00
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    t00Var.dismiss();
                    return Boolean.TRUE;
                }
            }, 1, null);
            androidx.compose.ui.semantics.h0.Q1(k0Var, str);
            return Unit.f107790a;
        }

        private static final boolean q(t00 t00Var) {
            t00Var.dismiss();
            return true;
        }

        @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
        @androidx.compose.runtime.q
        public final void j(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | (h0Var.t0(function2) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1952400805, i11, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:338)");
            }
            final boolean zG = Intrinsics.g(this.f21295a, this.f21296b);
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.FastEffects, h0Var, 6);
            boolean zM = h0Var.M(this.f21295a) | h0Var.t0(this.f21297c);
            final t00 t00Var = this.f21295a;
            final kg<t00> kgVar = this.f21297c;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material3.b10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return d10.a.l(t00Var, kgVar);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.runtime.d9 d9VarJ = d10.j(z0VarB, zG, (Function0) objR0, h0Var, 0, 0);
            androidx.compose.animation.core.p pVar = (androidx.compose.animation.core.p) d10.l(jm.b(c0.h1.FastSpatial, h0Var, 6), zG, h0Var, 0);
            androidx.compose.ui.g0 g0VarG = androidx.compose.ui.graphics.i3.g(androidx.compose.ui.g0.O, ((Number) pVar.getValue()).floatValue(), ((Number) pVar.getValue()).floatValue(), ((Number) ((androidx.compose.animation.core.p) d9VarJ).getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
            boolean zP = h0Var.P(zG) | h0Var.M(this.f21295a) | h0Var.M(this.f21298d);
            final String str = this.f21298d;
            final t00 t00Var2 = this.f21295a;
            Object objR02 = h0Var.r0();
            if (zP || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.c10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return d10.a.o(zG, str, t00Var2, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0Var.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarG, false, (Function1) objR02, 1, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarF);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            if (androidx.compose.foundation.r0.a(i11 & 14, function2, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit> function2, androidx.compose.runtime.h0 h0Var, Integer num) {
            j(function2, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<t00, androidx.compose.runtime.h0, Integer, Unit> f21299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t00 f21300b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super t00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, t00 t00Var) {
            this.f21299a = function3;
            this.f21300b = t00Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1893791890, i10, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:382)");
            }
            Function3<t00, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f21299a;
            t00 t00Var = this.f21300b;
            Intrinsics.m(t00Var);
            function3.r(t00Var, h0Var, 0);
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

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t00 f21302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.c f21303c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(t00 t00Var, androidx.compose.ui.platform.c cVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f21302b = t00Var;
            this.f21303c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f21302b, this.f21303c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21301a;
            if (i10 == 0) {
                ResultKt.n(obj);
                t00 t00Var = this.f21302b;
                if (t00Var != null) {
                    long jM = d10.m(t00Var.a().b(), this.f21302b.a().d() != null, this.f21303c);
                    this.f21301a = 1;
                    if (kotlinx.coroutines.c1.b(jM, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f21302b.dismiss();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21304a;

        static {
            int[] iArr = new int[v00.values().length];
            try {
                iArr[v00.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v00.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v00.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21304a = iArr;
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", i = {}, l = {HttpStatus.SC_CONFLICT}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f21306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f21307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f21308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f21309e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, boolean z10, androidx.compose.animation.core.n<Float> nVar, Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f21306b = cVar;
            this.f21307c = z10;
            this.f21308d = nVar;
            this.f21309e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f21306b, this.f21307c, this.f21308d, this.f21309e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            e eVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21305a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f21306b;
                Float f10 = new Float(this.f21307c ? 1.0f : 0.0f);
                androidx.compose.animation.core.n<Float> nVar = this.f21308d;
                this.f21305a = 1;
                eVar = this;
                if (androidx.compose.animation.core.c.i(cVar, f10, nVar, null, null, eVar, 12, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                eVar = this;
            }
            eVar.f21309e.invoke();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", i = {}, l = {HttpStatus.SC_INSUFFICIENT_SPACE_ON_RESOURCE}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f21311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f21312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f21313d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, boolean z10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f21311b = cVar;
            this.f21312c = z10;
            this.f21313d = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f21311b, this.f21312c, this.f21313d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21310a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f21311b;
                Float f10 = new Float(this.f21312c ? 1.0f : 0.8f);
                androidx.compose.animation.core.n<Float> nVar = this.f21313d;
                this.f21310a = 1;
                if (androidx.compose.animation.core.c.i(cVar, f10, nVar, null, null, this, 12, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public static Unit b() {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void d(final t00 t00Var, androidx.compose.ui.g0 g0Var, final Function3<? super t00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-977568115);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(t00Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & 4) == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(function3) ? 256 : 128;
            }
            if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
            } else {
                g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-977568115, i12, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:326)");
                }
                String strB = androidx.compose.material3.internal.m3.b(qs.b.S, h0VarA0, 0);
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new kg();
                    h0VarA0.h0(objR0);
                }
                kg kgVar = (kg) objR0;
                if (Intrinsics.g(t00Var, kgVar.a())) {
                    h0VarA0.N(1443908949);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(1154891761);
                    kgVar.d(t00Var);
                    List listB = kgVar.b();
                    ArrayList arrayList = new ArrayList(listB.size());
                    int size = listB.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        arrayList.add((t00) ((jg) listB.get(i14)).e());
                    }
                    List listD6 = CollectionsKt.d6(arrayList);
                    ArrayList arrayList2 = (ArrayList) listD6;
                    if (!arrayList2.contains(t00Var)) {
                        arrayList2.add(t00Var);
                    }
                    kgVar.b().clear();
                    List listF = androidx.compose.ui.util.e.f(listD6);
                    List listB2 = kgVar.b();
                    ArrayList arrayList3 = (ArrayList) listF;
                    int size2 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        t00 t00Var2 = (t00) arrayList3.get(i15);
                        listB2.add(new jg(t00Var2, androidx.compose.runtime.internal.a0.e(-1952400805, true, new a(t00Var2, t00Var, kgVar, strB), h0VarA0, 54)));
                        i15++;
                        strB = strB;
                    }
                    h0VarA0.J();
                }
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var3);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                kgVar.f(androidx.compose.runtime.a0.q(h0VarA0, 0));
                h0VarA0.N(-1888182177);
                List listB3 = kgVar.b();
                int size3 = listB3.size();
                for (int i16 = 0; i16 < size3; i16++) {
                    jg jgVar = (jg) listB3.get(i16);
                    t00 t00Var3 = (t00) jgVar.a();
                    Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, androidx.compose.runtime.h0, Integer, Unit> function3B = jgVar.b();
                    h0VarA0.v0(1325010085, t00Var3);
                    function3B.r(androidx.compose.runtime.internal.a0.e(-1893791890, true, new b(function3, t00Var3), h0VarA0, 54), h0VarA0, 6);
                    h0VarA0.E0();
                }
                h0VarA0.J();
                h0VarA0.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var4 = g0Var3;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.y00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return d10.e(t00Var, g0Var4, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        g0Var2 = g0Var;
        if ((i11 & 4) == 0) {
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(t00 t00Var, androidx.compose.ui.g0 g0Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        d(t00Var, g0Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void f(@qd.l final e10 e10Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function3<? super t00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.g0 g0Var2;
        final Function3<? super t00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1077081618);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(e10Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function3) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0Var3 = g0Var;
            if (i14 != 0) {
                function3 = a7.f20179a.a();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1077081618, i12, -1, "androidx.compose.material3.SnackbarHost (SnackbarHost.kt:220)");
            }
            t00 t00VarB = e10Var.b();
            androidx.compose.ui.platform.c cVar = (androidx.compose.ui.platform.c) h0VarA0.f0(androidx.compose.ui.platform.o1.c());
            boolean zM = h0VarA0.M(t00VarB) | h0VarA0.t0(cVar);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new c(t00VarB, cVar, null);
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.y1.i(t00VarB, (Function2) objR0, h0VarA0, 0);
            Function3<? super t00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function3;
            d(e10Var.b(), g0Var3, function33, h0VarA0, i12 & 1008, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            g0Var2 = g0Var3;
            function32 = function33;
        } else {
            h0VarA0.E();
            g0Var2 = g0Var;
            function32 = function3;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.w00
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return d10.g(e10Var, g0Var2, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(e10 e10Var, androidx.compose.ui.g0 g0Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(e10Var, g0Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    public static final androidx.compose.runtime.d9<Float> j(androidx.compose.animation.core.n<Float> nVar, boolean z10, Function0<Unit> function0, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new x00();
                h0Var.h0(objR0);
            }
            function0 = (Function0) objR0;
        }
        Function0<Unit> function02 = function0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1431889134, i10, -1, "androidx.compose.material3.animatedOpacity (SnackbarHost.kt:405)");
        }
        Object objR02 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR02 == aVar.a()) {
            objR02 = androidx.compose.animation.core.d.b(!z10 ? 1.0f : 0.0f, 0.0f, 2, null);
            h0Var.h0(objR02);
        }
        androidx.compose.animation.core.c cVar = (androidx.compose.animation.core.c) objR02;
        Boolean boolValueOf = Boolean.valueOf(z10);
        boolean zT0 = h0Var.t0(cVar) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.P(z10)) || (i10 & 48) == 32) | h0Var.t0(nVar) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(function02)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256);
        Object objR03 = h0Var.r0();
        if (zT0 || objR03 == aVar.a()) {
            Object eVar = new e(cVar, z10, nVar, function02, null);
            h0Var.h0(eVar);
            objR03 = eVar;
        }
        androidx.compose.runtime.y1.i(boolValueOf, (Function2) objR03, h0Var, (i10 >> 3) & 14);
        androidx.compose.runtime.d9<Float> d9VarJ = cVar.j();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarJ;
    }

    private static final Unit k() {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    public static final androidx.compose.runtime.d9<Float> l(androidx.compose.animation.core.n<Float> nVar, boolean z10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1966809761, i10, -1, "androidx.compose.material3.animatedScale (SnackbarHost.kt:415)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = androidx.compose.animation.core.d.b(!z10 ? 1.0f : 0.8f, 0.0f, 2, null);
            h0Var.h0(objR0);
        }
        androidx.compose.animation.core.c cVar = (androidx.compose.animation.core.c) objR0;
        Boolean boolValueOf = Boolean.valueOf(z10);
        boolean zT0 = h0Var.t0(cVar) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.P(z10)) || (i10 & 48) == 32) | h0Var.t0(nVar);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == aVar.a()) {
            objR02 = new f(cVar, z10, nVar, null);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.i(boolValueOf, (Function2) objR02, h0Var, (i10 >> 3) & 14);
        androidx.compose.runtime.d9<Float> d9VarJ = cVar.j();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarJ;
    }

    public static final long m(@qd.l v00 v00Var, boolean z10, @qd.m androidx.compose.ui.platform.c cVar) {
        long j10;
        int i10 = d.f21304a[v00Var.ordinal()];
        if (i10 == 1) {
            j10 = Long.MAX_VALUE;
        } else if (i10 == 2) {
            j10 = 10000;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            j10 = 4000;
        }
        long j11 = j10;
        return cVar == null ? j11 : cVar.a(j11, true, true, z10);
    }
}