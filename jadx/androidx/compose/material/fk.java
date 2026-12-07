package androidx.compose.material;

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

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a<\u0010\u0015\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a;\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\f2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001d2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\fH\u0003¢\u0006\u0004\b \u0010!\"\u0014\u0010%\u001a\u00020\"8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$\"\u0014\u0010'\u001a\u00020\"8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010$\"\u0014\u0010)\u001a\u00020\"8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010$*b\b\u0002\u0010,\"-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u0007¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u0007¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¨\u0006-"}, d2 = {"Landroidx/compose/material/gk;", "hostState", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/material/tj;", "", "Landroidx/compose/runtime/q;", "snackbar", "r", "(Landroidx/compose/material/gk;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/material/vj;", "", "hasAction", "Landroidx/compose/ui/platform/c;", "accessibilityManager", "", "w", "(Landroidx/compose/material/vj;ZLandroidx/compose/ui/platform/c;)J", "current", "content", "j", "(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/animation/core/n;", "", "animation", "visible", "Lkotlin/Function0;", "onAnimationFinish", "Landroidx/compose/runtime/d9;", "t", "(Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "v", "(Landroidx/compose/animation/core/n;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "", "a", "I", "SnackbarFadeInMillis", "b", "SnackbarFadeOutMillis", "c", "SnackbarInBetweenDelayMillis", "Lkotlin/ParameterName;", "name", "FadeInFadeOutTransition", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,362:1\n75#2:363\n1047#3,6:364\n1047#3,6:370\n1047#3,6:442\n1047#3,6:448\n1047#3,6:454\n1047#3,6:460\n1047#3,6:466\n1047#3,6:472\n1047#3,6:478\n150#4,3:376\n34#4,6:379\n153#4:385\n197#4,2:386\n34#4,6:388\n199#4:394\n34#4,6:432\n70#5:395\n67#5,9:396\n77#5:441\n70#5:484\n67#5,9:485\n77#5:524\n79#6,6:405\n86#6,3:420\n89#6,2:429\n93#6:440\n79#6,6:494\n86#6,3:509\n89#6,2:518\n93#6:523\n347#7,9:411\n356#7:431\n357#7,2:438\n347#7,9:500\n356#7,3:520\n4206#8,6:423\n4206#8,6:512\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt\n*L\n158#1:363\n159#1:364,6\n247#1:370,6\n340#1:442,6\n342#1:448,6\n343#1:454,6\n352#1:460,6\n353#1:466,6\n276#1:472,6\n300#1:478,6\n251#1:376,3\n251#1:379,6\n251#1:385\n256#1:386,2\n256#1:388,6\n256#1:394\n318#1:432,6\n316#1:395\n316#1:396,9\n316#1:441\n294#1:484\n294#1:485,9\n294#1:524\n316#1:405,6\n316#1:420,3\n316#1:429,2\n316#1:440\n294#1:494,6\n294#1:509,3\n294#1:518,2\n294#1:523\n316#1:411,9\n316#1:431\n316#1:438,2\n294#1:500,9\n294#1:520,3\n316#1:423,6\n294#1:512,6\n*E\n"})
public final class fk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f17173a = 150;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f17174b = 75;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f17175c = 0;

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", i = {}, l = {org.objectweb.asm.w.f117641a3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ tj f17177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.c f17178c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(tj tjVar, androidx.compose.ui.platform.c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f17177b = tjVar;
            this.f17178c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f17177b, this.f17178c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f17176a;
            if (i10 == 0) {
                ResultKt.n(obj);
                tj tjVar = this.f17177b;
                if (tjVar != null) {
                    long jW = fk.w(tjVar.b(), this.f17177b.d() != null, this.f17178c);
                    this.f17176a = 1;
                    if (kotlinx.coroutines.c1.b(jW, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f17177b.dismiss();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17179a;

        static {
            int[] iArr = new int[vj.values().length];
            try {
                iArr[vj.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vj.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vj.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17179a = iArr;
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f17181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f17182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f17183d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f17184e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, boolean z10, androidx.compose.animation.core.n<Float> nVar, Function0<Unit> function0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f17181b = cVar;
            this.f17182c = z10;
            this.f17183d = nVar;
            this.f17184e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f17181b, this.f17182c, this.f17183d, this.f17184e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            c cVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f17180a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar2 = this.f17181b;
                Float f10 = new Float(this.f17182c ? 1.0f : 0.0f);
                androidx.compose.animation.core.n<Float> nVar = this.f17183d;
                this.f17180a = 1;
                cVar = this;
                if (androidx.compose.animation.core.c.i(cVar2, f10, nVar, null, null, cVar, 12, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                cVar = this;
            }
            cVar.f17184e.invoke();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f17186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f17187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f17188d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, boolean z10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f17186b = cVar;
            this.f17187c = z10;
            this.f17188d = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f17186b, this.f17187c, this.f17188d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f17185a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f17186b;
                Float f10 = new Float(this.f17187c ? 1.0f : 0.8f);
                androidx.compose.animation.core.n<Float> nVar = this.f17188d;
                this.f17185a = 1;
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
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public static boolean c(tj tjVar) {
        tjVar.dismiss();
        return true;
    }

    public static Unit g() {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 12419, key = 1354335728, startOffset = 9239)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void j(final tj tjVar, androidx.compose.ui.g0 g0Var, final Function3<? super tj, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        int i12;
        tj tjVar2 = tjVar;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1354335728);
        int i13 = (i10 & 6) == 0 ? ((i10 & 8) == 0 ? h0VarA0.M(tjVar2) : h0VarA0.t0(tjVar2) ? 4 : 2) | i10 : i10;
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function3) ? 256 : 128;
            }
            if (h0VarA0.r((i13 & org.objectweb.asm.w.H2) == 146, i13 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
            } else {
                androidx.compose.ui.g0 g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1354335728, i13, -1, "androidx.compose.material.FadeInFadeOutWithScale (SnackbarHost.kt:245)");
                }
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new gb();
                    h0VarA0.h0(objR0);
                }
                final gb gbVar = (gb) objR0;
                xk.f19830b.getClass();
                int i15 = 6;
                final String strA = yk.a(xk.f19838j, h0VarA0, 6);
                if (Intrinsics.g(tjVar2, gbVar.a())) {
                    i12 = 6;
                    h0VarA0.N(95881138);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(93279711);
                    gbVar.d(tjVar2);
                    List listB = gbVar.b();
                    ArrayList arrayList = new ArrayList(listB.size());
                    int size = listB.size();
                    for (int i16 = 0; i16 < size; i16++) {
                        arrayList.add((tj) ((fb) listB.get(i16)).e());
                    }
                    final List listD6 = CollectionsKt.d6(arrayList);
                    ArrayList arrayList2 = (ArrayList) listD6;
                    if (!arrayList2.contains(tjVar2)) {
                        arrayList2.add(tjVar2);
                    }
                    gbVar.b().clear();
                    List listF = androidx.compose.ui.util.e.f(listD6);
                    List listB2 = gbVar.b();
                    ArrayList arrayList3 = (ArrayList) listF;
                    int i17 = 0;
                    for (int size2 = arrayList3.size(); i17 < size2; size2 = size2) {
                        final tj tjVar3 = (tj) arrayList3.get(i17);
                        int i18 = i17;
                        final tj tjVar4 = tjVar2;
                        listB2.add(new fb(tjVar3, androidx.compose.runtime.internal.a0.e(-1032415134, true, new Function3() { // from class: androidx.compose.material.bk
                            @Override // kotlin.jvm.functions.Function3
                            public final Object r(Object obj, Object obj2, Object obj3) {
                                return fk.k(tjVar3, tjVar4, listD6, gbVar, strA, (Function2) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                            }
                        }, h0VarA0, 54)));
                        i17 = i18 + 1;
                        tjVar2 = tjVar;
                        i15 = i15;
                    }
                    i12 = i15;
                    h0VarA0.J();
                }
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var4);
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
                Function2 function2A = n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                gbVar.f(androidx.compose.runtime.a0.q(h0VarA0, 0));
                h0VarA0.N(-1757732554);
                List listB3 = gbVar.b();
                int size3 = listB3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    fb fbVar = (fb) listB3.get(i19);
                    final tj tjVar5 = (tj) fbVar.a();
                    Function3 function3B = fbVar.b();
                    h0VarA0.v0(-1515535286, tjVar5);
                    function3B.r(androidx.compose.runtime.internal.a0.e(2017516783, true, new Function2() { // from class: androidx.compose.material.ck
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return fk.p(function3, tjVar5, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    }, h0VarA0, 54), h0VarA0, Integer.valueOf(i12));
                    h0VarA0.E0();
                }
                h0VarA0.J();
                h0VarA0.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.dk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return fk.q(tjVar, g0Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= 48;
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if (h0VarA0.r((i13 & org.objectweb.asm.w.H2) == 146, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 12234, key = -1032415134, startOffset = 9859)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final Unit k(final tj tjVar, tj tjVar2, List list, final gb gbVar, final String str, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = i10 | (h0Var.t0(function2) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1032415134, i11, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:257)");
            }
            final boolean zG = Intrinsics.g(tjVar, tjVar2);
            int i12 = zG ? 150 : 75;
            int i13 = (!zG || ((ArrayList) androidx.compose.ui.util.e.f(list)).size() == 1) ? 0 : 75;
            androidx.compose.animation.core.a4 a4Var = new androidx.compose.animation.core.a4(i12, i13, androidx.compose.animation.core.v0.e());
            boolean zT0 = h0Var.t0(tjVar) | h0Var.t0(gbVar);
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material.xj
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fk.l(tjVar, gbVar);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.runtime.d9<Float> d9VarT = t(a4Var, zG, (Function0) objR0, h0Var, 0, 0);
            androidx.compose.animation.core.p pVar = (androidx.compose.animation.core.p) v(new androidx.compose.animation.core.a4(i12, i13, androidx.compose.animation.core.v0.d()), zG, h0Var, 0);
            androidx.compose.ui.g0 g0VarG = androidx.compose.ui.graphics.i3.g(androidx.compose.ui.g0.O, ((Number) pVar.getValue()).floatValue(), ((Number) pVar.getValue()).floatValue(), ((Number) ((androidx.compose.animation.core.p) d9VarT).getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
            boolean zP = h0Var.P(zG) | h0Var.M(str) | h0Var.t0(tjVar);
            Object objR02 = h0Var.r0();
            if (zP || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material.yj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return fk.n(zG, str, tjVar, (androidx.compose.ui.semantics.k0) obj);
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
            Function2 function2A = n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            if (androidx.compose.foundation.r0.a(i11 & 14, function2, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(final tj tjVar, gb gbVar) {
        if (!Intrinsics.g(tjVar, gbVar.a())) {
            CollectionsKt.N0(gbVar.b(), new Function1() { // from class: androidx.compose.material.ak
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(fk.m(tjVar, (fb) obj));
                }
            });
            androidx.compose.runtime.k6 k6VarC = gbVar.c();
            if (k6VarC != null) {
                k6VarC.invalidate();
            }
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(tj tjVar, fb fbVar) {
        return Intrinsics.g(fbVar.e(), tjVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z10, String str, final tj tjVar, androidx.compose.ui.semantics.k0 k0Var) {
        if (z10) {
            androidx.compose.ui.semantics.k.f35977b.getClass();
            androidx.compose.ui.semantics.h0.O1(k0Var, androidx.compose.ui.semantics.k.f35978c);
        }
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        androidx.compose.ui.semantics.h0.p(k0Var, null, new Function0() { // from class: androidx.compose.material.wj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                tjVar.dismiss();
                return Boolean.TRUE;
            }
        }, 1, null);
        return Unit.f107790a;
    }

    private static final boolean o(tj tjVar) {
        tjVar.dismiss();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 12407, key = 2017516783, startOffset = 12388)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit p(Function3 function3, tj tjVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2017516783, i10, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:317)");
            }
            Intrinsics.m(tjVar);
            function3.r(tjVar, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(tj tjVar, androidx.compose.ui.g0 g0Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        j(tjVar, g0Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7207, key = 1351125615, startOffset = 6407)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void r(@qd.l final gk gkVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function3<? super tj, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.g0 g0Var2;
        final Function3<? super tj, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1351125615);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(gkVar) ? 4 : 2) | i10;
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
                function3 = w6.f19679a.b();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1351125615, i12, -1, "androidx.compose.material.SnackbarHost (SnackbarHost.kt:155)");
            }
            tj tjVarB = gkVar.b();
            androidx.compose.ui.platform.c cVar = (androidx.compose.ui.platform.c) h0VarA0.f0(androidx.compose.ui.platform.o1.c());
            boolean zT0 = h0VarA0.t0(tjVarB) | h0VarA0.t0(cVar);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(tjVarB, cVar, null);
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.y1.i(tjVarB, (Function2) objR0, h0VarA0, 0);
            Function3<? super tj, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function3;
            j(gkVar.b(), g0Var3, function33, h0VarA0, i12 & 1008, 0);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ek
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return fk.s(gkVar, g0Var2, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(gk gkVar, androidx.compose.ui.g0 g0Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        r(gkVar, g0Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 13285, key = 1016418159, startOffset = 12913)
    @androidx.compose.runtime.q
    private static final androidx.compose.runtime.d9<Float> t(androidx.compose.animation.core.n<Float> nVar, boolean z10, Function0<Unit> function0, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new zj();
                h0Var.h0(objR0);
            }
            function0 = (Function0) objR0;
        }
        Function0<Unit> function02 = function0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1016418159, i10, -1, "androidx.compose.material.animatedOpacity (SnackbarHost.kt:340)");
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
            Object cVar2 = new c(cVar, z10, nVar, function02, null);
            h0Var.h0(cVar2);
            objR03 = cVar2;
        }
        androidx.compose.runtime.y1.i(boolValueOf, (Function2) objR03, h0Var, (i10 >> 3) & 14);
        androidx.compose.runtime.d9<Float> d9VarJ = cVar.j();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarJ;
    }

    private static final Unit u() {
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 13602, key = 2003504988, startOffset = 13307)
    @androidx.compose.runtime.q
    private static final androidx.compose.runtime.d9<Float> v(androidx.compose.animation.core.n<Float> nVar, boolean z10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2003504988, i10, -1, "androidx.compose.material.animatedScale (SnackbarHost.kt:350)");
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
            objR02 = new d(cVar, z10, nVar, null);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.i(boolValueOf, (Function2) objR02, h0Var, (i10 >> 3) & 14);
        androidx.compose.runtime.d9<Float> d9VarJ = cVar.j();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarJ;
    }

    public static final long w(@qd.l vj vjVar, boolean z10, @qd.m androidx.compose.ui.platform.c cVar) {
        long j10;
        int i10 = b.f17179a[vjVar.ordinal()];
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