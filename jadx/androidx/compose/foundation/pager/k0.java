package androidx.compose.foundation.pager;

import androidx.compose.foundation.f5;
import androidx.compose.foundation.gestures.l5;
import androidx.compose.foundation.gestures.snapping.o;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.foundation.pager.q;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.ui.e;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aë\u0001\u0010&\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d21\u0010%\u001a-\u0012\u0004\u0012\u00020 \u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\"0\u001f¢\u0006\u0002\b#¢\u0006\u0002\b$H\u0007¢\u0006\u0004\b&\u0010'\u001aß\u0001\u0010(\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b21\u0010%\u001a-\u0012\u0004\u0012\u00020 \u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\"0\u001f¢\u0006\u0002\b#¢\u0006\u0002\b$H\u0007¢\u0006\u0004\b(\u0010)\u001aë\u0001\u0010,\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d21\u0010%\u001a-\u0012\u0004\u0012\u00020 \u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\"0\u001f¢\u0006\u0002\b#¢\u0006\u0002\b$H\u0007¢\u0006\u0004\b,\u0010-\u001aß\u0001\u0010.\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b21\u0010%\u001a-\u0012\u0004\u0012\u00020 \u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\"0\u001f¢\u0006\u0002\b#¢\u0006\u0002\b$H\u0007¢\u0006\u0004\b.\u0010/\u001aS\u00108\u001a\u00020\b*\u00020\u001b2\u0006\u00100\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\bH\u0000¢\u0006\u0004\b8\u00109\u001a3\u0010=\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00102\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b=\u0010>\u001a\u001e\u0010B\u001a\u00020\"2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?H\u0082\b¢\u0006\u0004\bB\u0010C¨\u0006D"}, d2 = {"Landroidx/compose/foundation/pager/o1;", "state", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/foundation/pager/q;", "pageSize", "", "beyondViewportPageCount", "Landroidx/compose/ui/unit/i;", "pageSpacing", "Landroidx/compose/ui/e$c;", "verticalAlignment", "Landroidx/compose/foundation/gestures/l5;", "flingBehavior", "", "userScrollEnabled", "reverseLayout", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "", "key", "Landroidx/compose/ui/input/nestedscroll/a;", "pageNestedScrollConnection", "Landroidx/compose/foundation/gestures/snapping/o;", "snapPosition", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/a1;", "page", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "pageContent", "j", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V", "k", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/ui/e$b;", "horizontalAlignment", "n", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V", "o", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V", "layoutSize", "spaceBetweenPages", "beforeContentPadding", "afterContentPadding", "currentPage", "", "currentPageOffsetFraction", "pageCount", "r", "(Landroidx/compose/foundation/gestures/snapping/o;IIIIIIFI)I", "isVertical", "Lkotlinx/coroutines/r0;", "scope", "t", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;ZLkotlinx/coroutines/r0;Z)Landroidx/compose/ui/g0;", "Lkotlin/Function0;", "", "generateMsg", "s", "(Lkotlin/jvm/functions/Function0;)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,613:1\n118#2:614\n118#2:615\n118#2:616\n118#2:617\n118#2:618\n118#2:619\n118#2:620\n118#2:621\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerKt\n*L\n119#1:614\n122#1:615\n160#1:616\n163#1:617\n249#1:618\n252#1:619\n290#1:620\n293#1:621\n*E\n"})
public final class k0 {

    /* JADX INFO: compiled from: Pager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performBackwardPaging$1", f = "Pager.kt", i = {}, l = {575}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o1 f12468b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o1 o1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12468b = o1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f12468b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12467a;
            if (i10 == 0) {
                ResultKt.n(obj);
                o1 o1Var = this.f12468b;
                this.f12467a = 1;
                if (s1.k(o1Var, this) == coroutineSingletons) {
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
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Pager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performForwardPaging$1", f = "Pager.kt", i = {}, l = {566}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o1 f12470b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o1 o1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f12470b = o1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f12470b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12469a;
            if (i10 == 0) {
                ResultKt.n(obj);
                o1 o1Var = this.f12470b;
                this.f12469a = 1;
                if (s1.j(o1Var, this) == coroutineSingletons) {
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
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    private static final boolean A(o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        if (!o1Var.g()) {
            return false;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new b(o1Var, null), 3, null);
        return true;
    }

    public static boolean b(o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        return z(o1Var, r0Var);
    }

    public static boolean d(o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        return z(o1Var, r0Var);
    }

    public static boolean e(o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        return A(o1Var, r0Var);
    }

    public static boolean g(o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        return A(o1Var, r0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:237:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @androidx.compose.runtime.internal.k0(endOffset = 8384, key = 1860873769, startOffset = 6793)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@qd.l final o1 o1Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m g8 g8Var, @qd.m q qVar, int i10, float f10, @qd.m e.c cVar, @qd.m l5 l5Var, boolean z10, boolean z11, @qd.m Function1<? super Integer, ? extends Object> function1, @qd.m androidx.compose.ui.input.nestedscroll.a aVar, @qd.m androidx.compose.foundation.gestures.snapping.o oVar, @qd.m f5 f5Var, @qd.l final Function4<? super a1, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        int i16;
        int i17;
        final int i18;
        int i19;
        float f11;
        int i20;
        e.c cVarQ;
        l5 l5VarB;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        androidx.compose.runtime.h0 h0Var2;
        final g8 g8Var2;
        final q qVar2;
        final boolean z12;
        final ?? r10;
        final Function1<? super Integer, ? extends Object> function12;
        final androidx.compose.ui.input.nestedscroll.a aVar2;
        final androidx.compose.foundation.gestures.snapping.o oVar2;
        final float f12;
        final androidx.compose.ui.g0 g0Var3;
        final e.c cVar2;
        final l5 l5Var2;
        final f5 f5Var2;
        o7 o7VarC0;
        o1 o1Var2;
        int i31;
        int i32;
        int i33;
        androidx.compose.ui.input.nestedscroll.a aVarD;
        int i34;
        androidx.compose.foundation.gestures.snapping.o oVar3;
        l5 l5Var3;
        f5 f5VarE;
        Function1<? super Integer, ? extends Object> function13;
        androidx.compose.ui.input.nestedscroll.a aVar3;
        g8 g8Var3;
        q qVar3;
        boolean z13;
        int i35;
        float f13;
        int i36;
        ?? r32;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1860873769);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(o1Var) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i37 = i13 & 2;
        if (i37 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= i5.R0;
            } else {
                if ((i11 & i5.R0) == 0) {
                    i14 |= h0VarA0.M(g8Var) ? 256 : 128;
                }
                i16 = i13 & 8;
                int i38 = 1024;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i11 & 3072) == 0) {
                        i14 |= h0VarA0.M(qVar) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 == 0) {
                        i14 |= 24576;
                    } else {
                        if ((i11 & 24576) == 0) {
                            i18 = i10;
                            i14 |= h0VarA0.T(i18) ? 16384 : 8192;
                        }
                        i19 = i13 & 32;
                        if (i19 != 0) {
                            i14 |= n.c.f61245m;
                            f11 = f10;
                        } else {
                            f11 = f10;
                            if ((i11 & n.c.f61245m) == 0) {
                                i14 |= h0VarA0.R(f11) ? 131072 : 65536;
                            }
                        }
                        i20 = i13 & 64;
                        if (i20 != 0) {
                            i14 |= 1572864;
                            cVarQ = cVar;
                        } else {
                            cVarQ = cVar;
                            if ((i11 & 1572864) == 0) {
                                i14 |= h0VarA0.M(cVarQ) ? 1048576 : 524288;
                            }
                        }
                        if ((i11 & 12582912) == 0) {
                            if ((i13 & 128) == 0) {
                                l5VarB = l5Var;
                                int i39 = h0VarA0.M(l5VarB) ? 8388608 : 4194304;
                                i14 |= i39;
                            } else {
                                l5VarB = l5Var;
                            }
                            i14 |= i39;
                        } else {
                            l5VarB = l5Var;
                        }
                        i21 = i13 & 256;
                        if (i21 != 0) {
                            i14 |= 100663296;
                        } else if ((i11 & 100663296) == 0) {
                            i14 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i22 = i13 & 512;
                        if (i22 != 0) {
                            i24 = i14 | 805306368;
                            i23 = i22;
                        } else {
                            if ((i11 & 805306368) == 0) {
                                i23 = i22;
                                i14 |= h0VarA0.P(z11) ? 536870912 : 268435456;
                            } else {
                                i23 = i22;
                            }
                            i24 = i14;
                        }
                        i25 = i13 & 1024;
                        if (i25 != 0) {
                            i26 = i12 | 6;
                        } else if ((i12 & 6) == 0) {
                            i26 = i12 | (h0VarA0.t0(function1) ? 4 : 2);
                        } else {
                            i26 = i12;
                        }
                        if ((i12 & 48) == 0) {
                            i27 = i25;
                            i26 |= ((i13 & 2048) == 0 && h0VarA0.t0(aVar)) ? 32 : 16;
                        } else {
                            i27 = i25;
                        }
                        int i40 = i26;
                        i28 = i13 & 4096;
                        if (i28 == 0) {
                            i29 = i40;
                            if ((i12 & i5.R0) == 0) {
                                i29 |= h0VarA0.M(oVar) ? 256 : 128;
                            }
                            if ((i12 & 3072) == 0) {
                                if ((i13 & 8192) == 0 && h0VarA0.M(f5Var)) {
                                    i38 = 2048;
                                }
                                i29 |= i38;
                            }
                            if ((i12 & 24576) == 0) {
                                i29 |= h0VarA0.t0(function4) ? 16384 : 8192;
                            }
                            i30 = i29;
                            if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g8Var2 = g8Var;
                                qVar2 = qVar;
                                z12 = z10;
                                r10 = z11;
                                function12 = function1;
                                aVar2 = aVar;
                                oVar2 = oVar;
                                f12 = f11;
                                g0Var3 = g0Var2;
                                cVar2 = cVarQ;
                                l5Var2 = l5VarB;
                                f5Var2 = f5Var;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i37 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    g8 g8VarF = i15 != 0 ? d8.f(0) : g8Var;
                                    q qVar4 = i16 != 0 ? q.a.f12559a : qVar;
                                    int i41 = i17 != 0 ? 0 : i18;
                                    float f14 = i19 != 0 ? 0 : f11;
                                    if (i20 != 0) {
                                        cVarQ = androidx.compose.ui.e.f31990a.q();
                                    }
                                    if ((i13 & 128) != 0) {
                                        z zVar = z.f12660a;
                                        int i42 = (i24 & 14) | n.c.f61245m;
                                        i32 = i28;
                                        i33 = i30;
                                        o1Var2 = o1Var;
                                        i24 &= -29360129;
                                        i31 = 0;
                                        l5VarB = zVar.b(o1Var2, null, null, null, 0.0f, h0VarA0, i42, 30);
                                    } else {
                                        o1Var2 = o1Var;
                                        i31 = 0;
                                        i32 = i28;
                                        i33 = i30;
                                    }
                                    boolean z14 = i21 == 0 ? z10 : true;
                                    ?? r02 = i23 != 0 ? i31 : z11;
                                    Function1<? super Integer, ? extends Object> function14 = i27 != 0 ? null : function1;
                                    if ((i13 & 2048) != 0) {
                                        aVarD = z.f12660a.d(o1Var2, u3.Horizontal, h0VarA0, (i24 & 14) | 432);
                                        i34 = i33 & (-113);
                                    } else {
                                        aVarD = aVar;
                                        i34 = i33;
                                    }
                                    androidx.compose.foundation.gestures.snapping.o oVar4 = i32 != 0 ? o.c.f9118a : oVar;
                                    if ((i13 & 8192) != 0) {
                                        f5VarE = androidx.compose.foundation.i5.e(h0VarA0, i31);
                                        i34 &= -7169;
                                        l5 l5Var4 = l5VarB;
                                        oVar3 = oVar4;
                                        l5Var3 = l5Var4;
                                    } else {
                                        l5 l5Var5 = l5VarB;
                                        oVar3 = oVar4;
                                        l5Var3 = l5Var5;
                                        f5VarE = f5Var;
                                    }
                                    function13 = function14;
                                    aVar3 = aVarD;
                                    h0Var2 = h0VarA0;
                                    g8Var3 = g8VarF;
                                    qVar3 = qVar4;
                                    z13 = z14;
                                    i35 = i41;
                                    f13 = f14;
                                    i36 = i24;
                                    r32 = r02;
                                    g0Var4 = g0Var5;
                                } else {
                                    h0VarA0.E();
                                    if ((i13 & 128) != 0) {
                                        i24 &= -29360129;
                                    }
                                    if ((i13 & 2048) != 0) {
                                        i30 &= -113;
                                    }
                                    if ((i13 & 8192) != 0) {
                                        i30 &= -7169;
                                    }
                                    qVar3 = qVar;
                                    r32 = z11;
                                    function13 = function1;
                                    aVar3 = aVar;
                                    i34 = i30;
                                    h0Var2 = h0VarA0;
                                    f13 = f11;
                                    g0Var4 = g0Var2;
                                    i36 = i24;
                                    g8Var3 = g8Var;
                                    z13 = z10;
                                    f5VarE = f5Var;
                                    i35 = i18;
                                    l5Var3 = l5VarB;
                                    oVar3 = oVar;
                                }
                                h0Var2.i0();
                                androidx.compose.ui.g0 g0Var6 = g0Var4;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1860873769, i36, i34, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:132)");
                                }
                                int i43 = i34;
                                u3 u3Var = u3.Horizontal;
                                e.b bVarM = androidx.compose.ui.e.f31990a.m();
                                int i44 = i36 >> 6;
                                int i45 = i36 << 12;
                                int i46 = ((i36 >> 3) & 14) | 24576 | ((i36 << 3) & org.objectweb.asm.w.Y1) | (i36 & 896) | ((i36 >> 18) & 7168) | (i44 & org.objectweb.asm.w.f117652d) | (i44 & 3670016) | ((i43 << 12) & 29360128) | (i45 & 234881024) | (i45 & androidx.media3.common.z.J);
                                int i47 = ((i36 >> 9) & 14) | 3072 | (i43 & org.objectweb.asm.w.Y1);
                                int i48 = i43 << 6;
                                k.f(g0Var6, o1Var, g8Var3, r32, u3Var, l5Var3, z13, f5VarE, i35, f13, qVar3, aVar3, function13, bVarM, cVarQ, oVar3, function4, h0Var2, i46, i47 | (i48 & 896) | (i44 & 57344) | ((i43 << 9) & org.objectweb.asm.w.f117652d) | (i48 & 3670016), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                int i49 = i35;
                                l5Var2 = l5Var3;
                                i18 = i49;
                                float f15 = f13;
                                z12 = z13;
                                f12 = f15;
                                e.c cVar3 = cVarQ;
                                f5Var2 = f5VarE;
                                cVar2 = cVar3;
                                Function1<? super Integer, ? extends Object> function15 = function13;
                                aVar2 = aVar3;
                                function12 = function15;
                                qVar2 = qVar3;
                                oVar2 = oVar3;
                                r10 = r32;
                                g8Var2 = g8Var3;
                                g0Var3 = g0Var6;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.pager.j0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return k0.l(o1Var, g0Var3, g8Var2, qVar2, i18, f12, cVar2, l5Var2, z12, r10, function12, aVar2, oVar2, f5Var2, function4, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i29 = i40 | i5.R0;
                        if ((i12 & 3072) == 0) {
                        }
                        if ((i12 & 24576) == 0) {
                        }
                        i30 = i29;
                        if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i10;
                    i19 = i13 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i13 & 64;
                    if (i20 != 0) {
                    }
                    if ((i11 & 12582912) == 0) {
                    }
                    i21 = i13 & 256;
                    if (i21 != 0) {
                    }
                    i22 = i13 & 512;
                    if (i22 != 0) {
                    }
                    i25 = i13 & 1024;
                    if (i25 != 0) {
                    }
                    if ((i12 & 48) == 0) {
                    }
                    int i402 = i26;
                    i28 = i13 & 4096;
                    if (i28 == 0) {
                    }
                    if ((i12 & 3072) == 0) {
                    }
                    if ((i12 & 24576) == 0) {
                    }
                    i30 = i29;
                    if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i17 = i13 & 16;
                if (i17 == 0) {
                }
                i18 = i10;
                i19 = i13 & 32;
                if (i19 != 0) {
                }
                i20 = i13 & 64;
                if (i20 != 0) {
                }
                if ((i11 & 12582912) == 0) {
                }
                i21 = i13 & 256;
                if (i21 != 0) {
                }
                i22 = i13 & 512;
                if (i22 != 0) {
                }
                i25 = i13 & 1024;
                if (i25 != 0) {
                }
                if ((i12 & 48) == 0) {
                }
                int i4022 = i26;
                i28 = i13 & 4096;
                if (i28 == 0) {
                }
                if ((i12 & 3072) == 0) {
                }
                if ((i12 & 24576) == 0) {
                }
                i30 = i29;
                if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            i16 = i13 & 8;
            int i382 = 1024;
            if (i16 != 0) {
            }
            i17 = i13 & 16;
            if (i17 == 0) {
            }
            i18 = i10;
            i19 = i13 & 32;
            if (i19 != 0) {
            }
            i20 = i13 & 64;
            if (i20 != 0) {
            }
            if ((i11 & 12582912) == 0) {
            }
            i21 = i13 & 256;
            if (i21 != 0) {
            }
            i22 = i13 & 512;
            if (i22 != 0) {
            }
            i25 = i13 & 1024;
            if (i25 != 0) {
            }
            if ((i12 & 48) == 0) {
            }
            int i40222 = i26;
            i28 = i13 & 4096;
            if (i28 == 0) {
            }
            if ((i12 & 3072) == 0) {
            }
            if ((i12 & 24576) == 0) {
            }
            i30 = i29;
            if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        i16 = i13 & 8;
        int i3822 = 1024;
        if (i16 != 0) {
        }
        i17 = i13 & 16;
        if (i17 == 0) {
        }
        i18 = i10;
        i19 = i13 & 32;
        if (i19 != 0) {
        }
        i20 = i13 & 64;
        if (i20 != 0) {
        }
        if ((i11 & 12582912) == 0) {
        }
        i21 = i13 & 256;
        if (i21 != 0) {
        }
        i22 = i13 & 512;
        if (i22 != 0) {
        }
        i25 = i13 & 1024;
        if (i25 != 0) {
        }
        if ((i12 & 48) == 0) {
        }
        int i402222 = i26;
        i28 = i13 & 4096;
        if (i28 == 0) {
        }
        if ((i12 & 3072) == 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        i30 = i29;
        if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @androidx.compose.runtime.internal.k0(endOffset = 9913, key = 1163833967, startOffset = 8478)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(final o1 o1Var, androidx.compose.ui.g0 g0Var, g8 g8Var, q qVar, int i10, float f10, e.c cVar, l5 l5Var, boolean z10, boolean z11, Function1 function1, androidx.compose.ui.input.nestedscroll.a aVar, androidx.compose.foundation.gestures.snapping.o oVar, final Function4 function4, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        int i16;
        int i17;
        final int i18;
        int i19;
        final float f11;
        int i20;
        e.c cVarQ;
        l5 l5VarB;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        final g8 g8Var2;
        final q qVar2;
        final boolean z12;
        final ?? r10;
        final Function1 function12;
        final androidx.compose.ui.input.nestedscroll.a aVar2;
        final androidx.compose.ui.g0 g0Var3;
        final e.c cVar2;
        final l5 l5Var2;
        final androidx.compose.foundation.gestures.snapping.o oVar2;
        o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        o1 o1Var2;
        int i31;
        androidx.compose.runtime.h0 h0Var2;
        int i32;
        androidx.compose.ui.input.nestedscroll.a aVarD;
        androidx.compose.foundation.gestures.snapping.o oVar3;
        ?? r92;
        Function1 function13;
        androidx.compose.ui.input.nestedscroll.a aVar3;
        l5 l5Var3;
        q qVar3;
        boolean z13;
        int i33;
        float f12;
        g8 g8Var3;
        int i34;
        ?? r93;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1163833967);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(o1Var) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i35 = i13 & 2;
        if (i35 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= i5.R0;
            } else {
                if ((i11 & i5.R0) == 0) {
                    i14 |= h0VarA0.M(g8Var) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i11 & 3072) == 0) {
                        i14 |= h0VarA0.M(qVar) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 == 0) {
                        i14 |= 24576;
                    } else {
                        if ((i11 & 24576) == 0) {
                            i18 = i10;
                            i14 |= h0VarA0.T(i18) ? 16384 : 8192;
                        }
                        i19 = i13 & 32;
                        if (i19 != 0) {
                            i14 |= n.c.f61245m;
                            f11 = f10;
                        } else {
                            f11 = f10;
                            if ((i11 & n.c.f61245m) == 0) {
                                i14 |= h0VarA0.R(f11) ? 131072 : 65536;
                            }
                        }
                        i20 = i13 & 64;
                        if (i20 != 0) {
                            i14 |= 1572864;
                            cVarQ = cVar;
                        } else {
                            cVarQ = cVar;
                            if ((i11 & 1572864) == 0) {
                                i14 |= h0VarA0.M(cVarQ) ? 1048576 : 524288;
                            }
                        }
                        if ((i11 & 12582912) == 0) {
                            if ((i13 & 128) == 0) {
                                l5VarB = l5Var;
                                int i36 = h0VarA0.M(l5VarB) ? 8388608 : 4194304;
                                i14 |= i36;
                            } else {
                                l5VarB = l5Var;
                            }
                            i14 |= i36;
                        } else {
                            l5VarB = l5Var;
                        }
                        i21 = i13 & 256;
                        if (i21 != 0) {
                            i14 |= 100663296;
                        } else if ((i11 & 100663296) == 0) {
                            i14 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i22 = i13 & 512;
                        if (i22 != 0) {
                            i24 = i14 | 805306368;
                            i23 = i22;
                        } else {
                            if ((i11 & 805306368) == 0) {
                                i23 = i22;
                                i14 |= h0VarA0.P(z11) ? 536870912 : 268435456;
                            } else {
                                i23 = i22;
                            }
                            i24 = i14;
                        }
                        i25 = i13 & 1024;
                        if (i25 != 0) {
                            i26 = i12 | 6;
                        } else if ((i12 & 6) == 0) {
                            i26 = i12 | (h0VarA0.t0(function1) ? 4 : 2);
                        } else {
                            i26 = i12;
                        }
                        if ((i12 & 48) == 0) {
                            i27 = i25;
                            i26 |= ((i13 & 2048) == 0 && h0VarA0.t0(aVar)) ? 32 : 16;
                        } else {
                            i27 = i25;
                        }
                        int i37 = i26;
                        i28 = i13 & 4096;
                        if (i28 == 0) {
                            i29 = i37;
                            if ((i12 & i5.R0) == 0) {
                                i29 |= h0VarA0.M(oVar) ? 256 : 128;
                            }
                            if ((i12 & 3072) == 0) {
                                i29 |= h0VarA0.t0(function4) ? 2048 : 1024;
                            }
                            i30 = i29;
                            if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
                                h0VarA0.E();
                                g8Var2 = g8Var;
                                qVar2 = qVar;
                                z12 = z10;
                                r10 = z11;
                                function12 = function1;
                                aVar2 = aVar;
                                g0Var3 = g0Var2;
                                cVar2 = cVarQ;
                                l5Var2 = l5VarB;
                                oVar2 = oVar;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    g0Var4 = i35 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    g8 g8VarF = i15 != 0 ? d8.f(0) : g8Var;
                                    q qVar4 = i16 != 0 ? q.a.f12559a : qVar;
                                    int i38 = i17 != 0 ? 0 : i18;
                                    float f13 = i19 != 0 ? 0 : f11;
                                    if (i20 != 0) {
                                        cVarQ = androidx.compose.ui.e.f31990a.q();
                                    }
                                    if ((i13 & 128) != 0) {
                                        z zVar = z.f12660a;
                                        int i39 = (i24 & 14) | n.c.f61245m;
                                        h0Var2 = h0VarA0;
                                        i32 = i30;
                                        o1Var2 = o1Var;
                                        i24 &= -29360129;
                                        l5VarB = zVar.b(o1Var2, null, null, null, 0.0f, h0Var2, i39, 30);
                                        i31 = 0;
                                    } else {
                                        o1Var2 = o1Var;
                                        i31 = 0;
                                        h0Var2 = h0VarA0;
                                        i32 = i30;
                                    }
                                    boolean z14 = i21 == 0 ? z10 : true;
                                    ?? r22 = i23 != 0 ? i31 : z11;
                                    Function1 function14 = i27 != 0 ? null : function1;
                                    if ((i13 & 2048) != 0) {
                                        aVarD = z.f12660a.d(o1Var2, u3.Horizontal, h0Var2, (i24 & 14) | 432);
                                        i32 &= -113;
                                    } else {
                                        aVarD = aVar;
                                    }
                                    if (i28 != 0) {
                                        r92 = r22;
                                        function13 = function14;
                                        aVar3 = aVarD;
                                        oVar3 = o.c.f9118a;
                                    } else {
                                        oVar3 = oVar;
                                        r92 = r22;
                                        function13 = function14;
                                        aVar3 = aVarD;
                                    }
                                    l5Var3 = l5VarB;
                                    qVar3 = qVar4;
                                    z13 = z14;
                                    i33 = i38;
                                    f12 = f13;
                                    g8Var3 = g8VarF;
                                    i34 = i24;
                                    r93 = r92;
                                } else {
                                    h0VarA0.E();
                                    if ((i13 & 128) != 0) {
                                        i24 &= -29360129;
                                    }
                                    if ((i13 & 2048) != 0) {
                                        i30 &= -113;
                                    }
                                    z13 = z10;
                                    r93 = z11;
                                    function13 = function1;
                                    aVar3 = aVar;
                                    oVar3 = oVar;
                                    i31 = 0;
                                    i33 = i18;
                                    f12 = f11;
                                    g0Var4 = g0Var2;
                                    l5Var3 = l5VarB;
                                    h0Var2 = h0VarA0;
                                    i34 = i24;
                                    qVar3 = qVar;
                                    i32 = i30;
                                    g8Var3 = g8Var;
                                }
                                h0Var2.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1163833967, i34, i32, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:172)");
                                    i31 = 0;
                                }
                                int i40 = (i32 & androidx.media3.exoplayer.analytics.b.f50371b0) | ((i32 << 3) & 57344);
                                h0VarA0 = h0Var2;
                                e.c cVar3 = cVarQ;
                                androidx.compose.ui.g0 g0Var5 = g0Var4;
                                j(o1Var, g0Var5, g8Var3, qVar3, i33, f12, cVar3, l5Var3, z13, r93, function13, aVar3, oVar3, androidx.compose.foundation.i5.e(h0Var2, i31), function4, h0VarA0, i34 & 2147483646, i40, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                oVar2 = oVar3;
                                aVar2 = aVar3;
                                function12 = function13;
                                r10 = r93;
                                z12 = z13;
                                l5Var2 = l5Var3;
                                cVar2 = cVar3;
                                f11 = f12;
                                i18 = i33;
                                qVar2 = qVar3;
                                g8Var2 = g8Var3;
                                g0Var3 = g0Var5;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.pager.i0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return k0.m(o1Var, g0Var3, g8Var2, qVar2, i18, f11, cVar2, l5Var2, z12, r10, function12, aVar2, oVar2, function4, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i29 = i37 | i5.R0;
                        if ((i12 & 3072) == 0) {
                        }
                        i30 = i29;
                        if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i10;
                    i19 = i13 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i13 & 64;
                    if (i20 != 0) {
                    }
                    if ((i11 & 12582912) == 0) {
                    }
                    i21 = i13 & 256;
                    if (i21 != 0) {
                    }
                    i22 = i13 & 512;
                    if (i22 != 0) {
                    }
                    i25 = i13 & 1024;
                    if (i25 != 0) {
                    }
                    if ((i12 & 48) == 0) {
                    }
                    int i372 = i26;
                    i28 = i13 & 4096;
                    if (i28 == 0) {
                    }
                    if ((i12 & 3072) == 0) {
                    }
                    i30 = i29;
                    if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i17 = i13 & 16;
                if (i17 == 0) {
                }
                i18 = i10;
                i19 = i13 & 32;
                if (i19 != 0) {
                }
                i20 = i13 & 64;
                if (i20 != 0) {
                }
                if ((i11 & 12582912) == 0) {
                }
                i21 = i13 & 256;
                if (i21 != 0) {
                }
                i22 = i13 & 512;
                if (i22 != 0) {
                }
                i25 = i13 & 1024;
                if (i25 != 0) {
                }
                if ((i12 & 48) == 0) {
                }
                int i3722 = i26;
                i28 = i13 & 4096;
                if (i28 == 0) {
                }
                if ((i12 & 3072) == 0) {
                }
                i30 = i29;
                if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            i17 = i13 & 16;
            if (i17 == 0) {
            }
            i18 = i10;
            i19 = i13 & 32;
            if (i19 != 0) {
            }
            i20 = i13 & 64;
            if (i20 != 0) {
            }
            if ((i11 & 12582912) == 0) {
            }
            i21 = i13 & 256;
            if (i21 != 0) {
            }
            i22 = i13 & 512;
            if (i22 != 0) {
            }
            i25 = i13 & 1024;
            if (i25 != 0) {
            }
            if ((i12 & 48) == 0) {
            }
            int i37222 = i26;
            i28 = i13 & 4096;
            if (i28 == 0) {
            }
            if ((i12 & 3072) == 0) {
            }
            i30 = i29;
            if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        i17 = i13 & 16;
        if (i17 == 0) {
        }
        i18 = i10;
        i19 = i13 & 32;
        if (i19 != 0) {
        }
        i20 = i13 & 64;
        if (i20 != 0) {
        }
        if ((i11 & 12582912) == 0) {
        }
        i21 = i13 & 256;
        if (i21 != 0) {
        }
        i22 = i13 & 512;
        if (i22 != 0) {
        }
        i25 = i13 & 1024;
        if (i25 != 0) {
        }
        if ((i12 & 48) == 0) {
        }
        int i372222 = i26;
        i28 = i13 & 4096;
        if (i28 == 0) {
        }
        if ((i12 & 3072) == 0) {
        }
        i30 = i29;
        if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(o1 o1Var, androidx.compose.ui.g0 g0Var, g8 g8Var, q qVar, int i10, float f10, e.c cVar, l5 l5Var, boolean z10, boolean z11, Function1 function1, androidx.compose.ui.input.nestedscroll.a aVar, androidx.compose.foundation.gestures.snapping.o oVar, f5 f5Var, Function4 function4, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        j(o1Var, g0Var, g8Var, qVar, i10, f10, cVar, l5Var, z10, z11, function1, aVar, oVar, f5Var, function4, h0Var, n6.a(i11 | 1), n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(o1 o1Var, androidx.compose.ui.g0 g0Var, g8 g8Var, q qVar, int i10, float f10, e.c cVar, l5 l5Var, boolean z10, boolean z11, Function1 function1, androidx.compose.ui.input.nestedscroll.a aVar, androidx.compose.foundation.gestures.snapping.o oVar, Function4 function4, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        k(o1Var, g0Var, g8Var, qVar, i10, f10, cVar, l5Var, z10, z11, function1, aVar, oVar, function4, h0Var, n6.a(i11 | 1), n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:237:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @androidx.compose.runtime.internal.k0(endOffset = 15311, key = -1590376023, startOffset = 13720)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@qd.l final o1 o1Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m g8 g8Var, @qd.m q qVar, int i10, float f10, @qd.m e.b bVar, @qd.m l5 l5Var, boolean z10, boolean z11, @qd.m Function1<? super Integer, ? extends Object> function1, @qd.m androidx.compose.ui.input.nestedscroll.a aVar, @qd.m androidx.compose.foundation.gestures.snapping.o oVar, @qd.m f5 f5Var, @qd.l final Function4<? super a1, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        int i16;
        int i17;
        final int i18;
        int i19;
        float f11;
        int i20;
        e.b bVarM;
        l5 l5VarB;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        androidx.compose.runtime.h0 h0Var2;
        final g8 g8Var2;
        final q qVar2;
        final boolean z12;
        final ?? r10;
        final Function1<? super Integer, ? extends Object> function12;
        final androidx.compose.ui.input.nestedscroll.a aVar2;
        final androidx.compose.foundation.gestures.snapping.o oVar2;
        final float f12;
        final androidx.compose.ui.g0 g0Var3;
        final e.b bVar2;
        final l5 l5Var2;
        final f5 f5Var2;
        o7 o7VarC0;
        o1 o1Var2;
        int i31;
        int i32;
        int i33;
        androidx.compose.ui.input.nestedscroll.a aVarD;
        int i34;
        androidx.compose.foundation.gestures.snapping.o oVar3;
        l5 l5Var3;
        f5 f5VarE;
        Function1<? super Integer, ? extends Object> function13;
        androidx.compose.ui.input.nestedscroll.a aVar3;
        g8 g8Var3;
        e.b bVar3;
        q qVar3;
        boolean z13;
        int i35;
        float f13;
        int i36;
        ?? r32;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1590376023);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(o1Var) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i37 = i13 & 2;
        if (i37 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= i5.R0;
            } else {
                if ((i11 & i5.R0) == 0) {
                    i14 |= h0VarA0.M(g8Var) ? 256 : 128;
                }
                i16 = i13 & 8;
                int i38 = 1024;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i11 & 3072) == 0) {
                        i14 |= h0VarA0.M(qVar) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 == 0) {
                        i14 |= 24576;
                    } else {
                        if ((i11 & 24576) == 0) {
                            i18 = i10;
                            i14 |= h0VarA0.T(i18) ? 16384 : 8192;
                        }
                        i19 = i13 & 32;
                        if (i19 != 0) {
                            i14 |= n.c.f61245m;
                            f11 = f10;
                        } else {
                            f11 = f10;
                            if ((i11 & n.c.f61245m) == 0) {
                                i14 |= h0VarA0.R(f11) ? 131072 : 65536;
                            }
                        }
                        i20 = i13 & 64;
                        if (i20 != 0) {
                            i14 |= 1572864;
                            bVarM = bVar;
                        } else {
                            bVarM = bVar;
                            if ((i11 & 1572864) == 0) {
                                i14 |= h0VarA0.M(bVarM) ? 1048576 : 524288;
                            }
                        }
                        if ((i11 & 12582912) == 0) {
                            if ((i13 & 128) == 0) {
                                l5VarB = l5Var;
                                int i39 = h0VarA0.M(l5VarB) ? 8388608 : 4194304;
                                i14 |= i39;
                            } else {
                                l5VarB = l5Var;
                            }
                            i14 |= i39;
                        } else {
                            l5VarB = l5Var;
                        }
                        i21 = i13 & 256;
                        if (i21 != 0) {
                            i14 |= 100663296;
                        } else if ((i11 & 100663296) == 0) {
                            i14 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i22 = i13 & 512;
                        if (i22 != 0) {
                            i24 = i14 | 805306368;
                            i23 = i22;
                        } else {
                            if ((i11 & 805306368) == 0) {
                                i23 = i22;
                                i14 |= h0VarA0.P(z11) ? 536870912 : 268435456;
                            } else {
                                i23 = i22;
                            }
                            i24 = i14;
                        }
                        i25 = i13 & 1024;
                        if (i25 != 0) {
                            i26 = i12 | 6;
                        } else if ((i12 & 6) == 0) {
                            i26 = i12 | (h0VarA0.t0(function1) ? 4 : 2);
                        } else {
                            i26 = i12;
                        }
                        if ((i12 & 48) == 0) {
                            i27 = i25;
                            i26 |= ((i13 & 2048) == 0 && h0VarA0.t0(aVar)) ? 32 : 16;
                        } else {
                            i27 = i25;
                        }
                        int i40 = i26;
                        i28 = i13 & 4096;
                        if (i28 == 0) {
                            i29 = i40;
                            if ((i12 & i5.R0) == 0) {
                                i29 |= h0VarA0.M(oVar) ? 256 : 128;
                            }
                            if ((i12 & 3072) == 0) {
                                if ((i13 & 8192) == 0 && h0VarA0.M(f5Var)) {
                                    i38 = 2048;
                                }
                                i29 |= i38;
                            }
                            if ((i12 & 24576) == 0) {
                                i29 |= h0VarA0.t0(function4) ? 16384 : 8192;
                            }
                            i30 = i29;
                            if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g8Var2 = g8Var;
                                qVar2 = qVar;
                                z12 = z10;
                                r10 = z11;
                                function12 = function1;
                                aVar2 = aVar;
                                oVar2 = oVar;
                                f12 = f11;
                                g0Var3 = g0Var2;
                                bVar2 = bVarM;
                                l5Var2 = l5VarB;
                                f5Var2 = f5Var;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i37 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    g8 g8VarF = i15 != 0 ? d8.f(0) : g8Var;
                                    q qVar4 = i16 != 0 ? q.a.f12559a : qVar;
                                    int i41 = i17 != 0 ? 0 : i18;
                                    float f14 = i19 != 0 ? 0 : f11;
                                    if (i20 != 0) {
                                        bVarM = androidx.compose.ui.e.f31990a.m();
                                    }
                                    if ((i13 & 128) != 0) {
                                        z zVar = z.f12660a;
                                        int i42 = (i24 & 14) | n.c.f61245m;
                                        i32 = i28;
                                        i33 = i30;
                                        o1Var2 = o1Var;
                                        i24 &= -29360129;
                                        i31 = 0;
                                        l5VarB = zVar.b(o1Var2, null, null, null, 0.0f, h0VarA0, i42, 30);
                                    } else {
                                        o1Var2 = o1Var;
                                        i31 = 0;
                                        i32 = i28;
                                        i33 = i30;
                                    }
                                    boolean z14 = i21 == 0 ? z10 : true;
                                    ?? r02 = i23 != 0 ? i31 : z11;
                                    Function1<? super Integer, ? extends Object> function14 = i27 != 0 ? null : function1;
                                    if ((i13 & 2048) != 0) {
                                        aVarD = z.f12660a.d(o1Var2, u3.Vertical, h0VarA0, (i24 & 14) | 432);
                                        i34 = i33 & (-113);
                                    } else {
                                        aVarD = aVar;
                                        i34 = i33;
                                    }
                                    androidx.compose.foundation.gestures.snapping.o oVar4 = i32 != 0 ? o.c.f9118a : oVar;
                                    if ((i13 & 8192) != 0) {
                                        f5VarE = androidx.compose.foundation.i5.e(h0VarA0, i31);
                                        i34 &= -7169;
                                        l5 l5Var4 = l5VarB;
                                        oVar3 = oVar4;
                                        l5Var3 = l5Var4;
                                    } else {
                                        l5 l5Var5 = l5VarB;
                                        oVar3 = oVar4;
                                        l5Var3 = l5Var5;
                                        f5VarE = f5Var;
                                    }
                                    function13 = function14;
                                    aVar3 = aVarD;
                                    h0Var2 = h0VarA0;
                                    g8Var3 = g8VarF;
                                    bVar3 = bVarM;
                                    qVar3 = qVar4;
                                    z13 = z14;
                                    i35 = i41;
                                    f13 = f14;
                                    i36 = i24;
                                    r32 = r02;
                                    g0Var4 = g0Var5;
                                } else {
                                    h0VarA0.E();
                                    if ((i13 & 128) != 0) {
                                        i24 &= -29360129;
                                    }
                                    if ((i13 & 2048) != 0) {
                                        i30 &= -113;
                                    }
                                    if ((i13 & 8192) != 0) {
                                        i30 &= -7169;
                                    }
                                    qVar3 = qVar;
                                    r32 = z11;
                                    function13 = function1;
                                    aVar3 = aVar;
                                    i34 = i30;
                                    h0Var2 = h0VarA0;
                                    f13 = f11;
                                    g0Var4 = g0Var2;
                                    bVar3 = bVarM;
                                    i36 = i24;
                                    g8Var3 = g8Var;
                                    z13 = z10;
                                    f5VarE = f5Var;
                                    i35 = i18;
                                    l5Var3 = l5VarB;
                                    oVar3 = oVar;
                                }
                                h0Var2.i0();
                                androidx.compose.ui.g0 g0Var6 = g0Var4;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1590376023, i36, i34, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:262)");
                                }
                                int i43 = i34;
                                u3 u3Var = u3.Vertical;
                                e.c cVarQ = androidx.compose.ui.e.f31990a.q();
                                int i44 = i36 >> 6;
                                int i45 = ((i36 >> 3) & 14) | 24576 | ((i36 << 3) & org.objectweb.asm.w.Y1) | (i36 & 896) | ((i36 >> 18) & 7168) | (i44 & org.objectweb.asm.w.f117652d) | (i44 & 3670016) | ((i43 << 12) & 29360128);
                                int i46 = i36 << 12;
                                int i47 = i45 | (i46 & 234881024) | (i46 & androidx.media3.common.z.J);
                                int i48 = i36 >> 9;
                                int i49 = i43 << 6;
                                g8 g8Var4 = g8Var3;
                                k.f(g0Var6, o1Var, g8Var4, r32, u3Var, l5Var3, z13, f5VarE, i35, f13, qVar3, aVar3, function13, bVar3, cVarQ, oVar3, function4, h0Var2, i47, (i48 & 7168) | (i49 & 896) | (i48 & 14) | 24576 | (i43 & org.objectweb.asm.w.Y1) | ((i43 << 9) & org.objectweb.asm.w.f117652d) | (i49 & 3670016), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                int i50 = i35;
                                l5Var2 = l5Var3;
                                i18 = i50;
                                float f15 = f13;
                                z12 = z13;
                                f12 = f15;
                                Function1<? super Integer, ? extends Object> function15 = function13;
                                aVar2 = aVar3;
                                function12 = function15;
                                f5Var2 = f5VarE;
                                qVar2 = qVar3;
                                bVar2 = bVar3;
                                oVar2 = oVar3;
                                r10 = r32;
                                g8Var2 = g8Var4;
                                g0Var3 = g0Var6;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.pager.h0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return k0.p(o1Var, g0Var3, g8Var2, qVar2, i18, f12, bVar2, l5Var2, z12, r10, function12, aVar2, oVar2, f5Var2, function4, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i29 = i40 | i5.R0;
                        if ((i12 & 3072) == 0) {
                        }
                        if ((i12 & 24576) == 0) {
                        }
                        i30 = i29;
                        if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i10;
                    i19 = i13 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i13 & 64;
                    if (i20 != 0) {
                    }
                    if ((i11 & 12582912) == 0) {
                    }
                    i21 = i13 & 256;
                    if (i21 != 0) {
                    }
                    i22 = i13 & 512;
                    if (i22 != 0) {
                    }
                    i25 = i13 & 1024;
                    if (i25 != 0) {
                    }
                    if ((i12 & 48) == 0) {
                    }
                    int i402 = i26;
                    i28 = i13 & 4096;
                    if (i28 == 0) {
                    }
                    if ((i12 & 3072) == 0) {
                    }
                    if ((i12 & 24576) == 0) {
                    }
                    i30 = i29;
                    if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i17 = i13 & 16;
                if (i17 == 0) {
                }
                i18 = i10;
                i19 = i13 & 32;
                if (i19 != 0) {
                }
                i20 = i13 & 64;
                if (i20 != 0) {
                }
                if ((i11 & 12582912) == 0) {
                }
                i21 = i13 & 256;
                if (i21 != 0) {
                }
                i22 = i13 & 512;
                if (i22 != 0) {
                }
                i25 = i13 & 1024;
                if (i25 != 0) {
                }
                if ((i12 & 48) == 0) {
                }
                int i4022 = i26;
                i28 = i13 & 4096;
                if (i28 == 0) {
                }
                if ((i12 & 3072) == 0) {
                }
                if ((i12 & 24576) == 0) {
                }
                i30 = i29;
                if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            i16 = i13 & 8;
            int i382 = 1024;
            if (i16 != 0) {
            }
            i17 = i13 & 16;
            if (i17 == 0) {
            }
            i18 = i10;
            i19 = i13 & 32;
            if (i19 != 0) {
            }
            i20 = i13 & 64;
            if (i20 != 0) {
            }
            if ((i11 & 12582912) == 0) {
            }
            i21 = i13 & 256;
            if (i21 != 0) {
            }
            i22 = i13 & 512;
            if (i22 != 0) {
            }
            i25 = i13 & 1024;
            if (i25 != 0) {
            }
            if ((i12 & 48) == 0) {
            }
            int i40222 = i26;
            i28 = i13 & 4096;
            if (i28 == 0) {
            }
            if ((i12 & 3072) == 0) {
            }
            if ((i12 & 24576) == 0) {
            }
            i30 = i29;
            if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        i16 = i13 & 8;
        int i3822 = 1024;
        if (i16 != 0) {
        }
        i17 = i13 & 16;
        if (i17 == 0) {
        }
        i18 = i10;
        i19 = i13 & 32;
        if (i19 != 0) {
        }
        i20 = i13 & 64;
        if (i20 != 0) {
        }
        if ((i11 & 12582912) == 0) {
        }
        i21 = i13 & 256;
        if (i21 != 0) {
        }
        i22 = i13 & 512;
        if (i22 != 0) {
        }
        i25 = i13 & 1024;
        if (i25 != 0) {
        }
        if ((i12 & 48) == 0) {
        }
        int i402222 = i26;
        i28 = i13 & 4096;
        if (i28 == 0) {
        }
        if ((i12 & 3072) == 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        i30 = i29;
        if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 9363) != 9362, i24 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @androidx.compose.runtime.internal.k0(endOffset = 16844, key = -1474550033, startOffset = 15405)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(final o1 o1Var, androidx.compose.ui.g0 g0Var, g8 g8Var, q qVar, int i10, float f10, e.b bVar, l5 l5Var, boolean z10, boolean z11, Function1 function1, androidx.compose.ui.input.nestedscroll.a aVar, androidx.compose.foundation.gestures.snapping.o oVar, final Function4 function4, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        int i16;
        int i17;
        final int i18;
        int i19;
        final float f11;
        int i20;
        e.b bVarM;
        l5 l5VarB;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        final g8 g8Var2;
        final q qVar2;
        final boolean z12;
        final ?? r10;
        final Function1 function12;
        final androidx.compose.ui.input.nestedscroll.a aVar2;
        final androidx.compose.ui.g0 g0Var3;
        final e.b bVar2;
        final l5 l5Var2;
        final androidx.compose.foundation.gestures.snapping.o oVar2;
        o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        o1 o1Var2;
        int i31;
        androidx.compose.runtime.h0 h0Var2;
        int i32;
        androidx.compose.ui.input.nestedscroll.a aVarD;
        androidx.compose.foundation.gestures.snapping.o oVar3;
        ?? r92;
        Function1 function13;
        androidx.compose.ui.input.nestedscroll.a aVar3;
        l5 l5Var3;
        q qVar3;
        boolean z13;
        int i33;
        float f12;
        g8 g8Var3;
        int i34;
        ?? r93;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1474550033);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(o1Var) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i35 = i13 & 2;
        if (i35 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= i5.R0;
            } else {
                if ((i11 & i5.R0) == 0) {
                    i14 |= h0VarA0.M(g8Var) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i11 & 3072) == 0) {
                        i14 |= h0VarA0.M(qVar) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 == 0) {
                        i14 |= 24576;
                    } else {
                        if ((i11 & 24576) == 0) {
                            i18 = i10;
                            i14 |= h0VarA0.T(i18) ? 16384 : 8192;
                        }
                        i19 = i13 & 32;
                        if (i19 != 0) {
                            i14 |= n.c.f61245m;
                            f11 = f10;
                        } else {
                            f11 = f10;
                            if ((i11 & n.c.f61245m) == 0) {
                                i14 |= h0VarA0.R(f11) ? 131072 : 65536;
                            }
                        }
                        i20 = i13 & 64;
                        if (i20 != 0) {
                            i14 |= 1572864;
                            bVarM = bVar;
                        } else {
                            bVarM = bVar;
                            if ((i11 & 1572864) == 0) {
                                i14 |= h0VarA0.M(bVarM) ? 1048576 : 524288;
                            }
                        }
                        if ((i11 & 12582912) == 0) {
                            if ((i13 & 128) == 0) {
                                l5VarB = l5Var;
                                int i36 = h0VarA0.M(l5VarB) ? 8388608 : 4194304;
                                i14 |= i36;
                            } else {
                                l5VarB = l5Var;
                            }
                            i14 |= i36;
                        } else {
                            l5VarB = l5Var;
                        }
                        i21 = i13 & 256;
                        if (i21 != 0) {
                            i14 |= 100663296;
                        } else if ((i11 & 100663296) == 0) {
                            i14 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i22 = i13 & 512;
                        if (i22 != 0) {
                            i24 = i14 | 805306368;
                            i23 = i22;
                        } else {
                            if ((i11 & 805306368) == 0) {
                                i23 = i22;
                                i14 |= h0VarA0.P(z11) ? 536870912 : 268435456;
                            } else {
                                i23 = i22;
                            }
                            i24 = i14;
                        }
                        i25 = i13 & 1024;
                        if (i25 != 0) {
                            i26 = i12 | 6;
                        } else if ((i12 & 6) == 0) {
                            i26 = i12 | (h0VarA0.t0(function1) ? 4 : 2);
                        } else {
                            i26 = i12;
                        }
                        if ((i12 & 48) == 0) {
                            i27 = i25;
                            i26 |= ((i13 & 2048) == 0 && h0VarA0.t0(aVar)) ? 32 : 16;
                        } else {
                            i27 = i25;
                        }
                        int i37 = i26;
                        i28 = i13 & 4096;
                        if (i28 == 0) {
                            i29 = i37;
                            if ((i12 & i5.R0) == 0) {
                                i29 |= h0VarA0.M(oVar) ? 256 : 128;
                            }
                            if ((i12 & 3072) == 0) {
                                i29 |= h0VarA0.t0(function4) ? 2048 : 1024;
                            }
                            i30 = i29;
                            if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
                                h0VarA0.E();
                                g8Var2 = g8Var;
                                qVar2 = qVar;
                                z12 = z10;
                                r10 = z11;
                                function12 = function1;
                                aVar2 = aVar;
                                g0Var3 = g0Var2;
                                bVar2 = bVarM;
                                l5Var2 = l5VarB;
                                oVar2 = oVar;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    g0Var4 = i35 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    g8 g8VarF = i15 != 0 ? d8.f(0) : g8Var;
                                    q qVar4 = i16 != 0 ? q.a.f12559a : qVar;
                                    int i38 = i17 != 0 ? 0 : i18;
                                    float f13 = i19 != 0 ? 0 : f11;
                                    if (i20 != 0) {
                                        bVarM = androidx.compose.ui.e.f31990a.m();
                                    }
                                    if ((i13 & 128) != 0) {
                                        z zVar = z.f12660a;
                                        int i39 = (i24 & 14) | n.c.f61245m;
                                        h0Var2 = h0VarA0;
                                        i32 = i30;
                                        o1Var2 = o1Var;
                                        i24 &= -29360129;
                                        l5VarB = zVar.b(o1Var2, null, null, null, 0.0f, h0Var2, i39, 30);
                                        i31 = 0;
                                    } else {
                                        o1Var2 = o1Var;
                                        i31 = 0;
                                        h0Var2 = h0VarA0;
                                        i32 = i30;
                                    }
                                    boolean z14 = i21 == 0 ? z10 : true;
                                    ?? r22 = i23 != 0 ? i31 : z11;
                                    Function1 function14 = i27 != 0 ? null : function1;
                                    if ((i13 & 2048) != 0) {
                                        aVarD = z.f12660a.d(o1Var2, u3.Vertical, h0Var2, (i24 & 14) | 432);
                                        i32 &= -113;
                                    } else {
                                        aVarD = aVar;
                                    }
                                    if (i28 != 0) {
                                        r92 = r22;
                                        function13 = function14;
                                        aVar3 = aVarD;
                                        oVar3 = o.c.f9118a;
                                    } else {
                                        oVar3 = oVar;
                                        r92 = r22;
                                        function13 = function14;
                                        aVar3 = aVarD;
                                    }
                                    l5Var3 = l5VarB;
                                    qVar3 = qVar4;
                                    z13 = z14;
                                    i33 = i38;
                                    f12 = f13;
                                    g8Var3 = g8VarF;
                                    i34 = i24;
                                    r93 = r92;
                                } else {
                                    h0VarA0.E();
                                    if ((i13 & 128) != 0) {
                                        i24 &= -29360129;
                                    }
                                    if ((i13 & 2048) != 0) {
                                        i30 &= -113;
                                    }
                                    z13 = z10;
                                    r93 = z11;
                                    function13 = function1;
                                    aVar3 = aVar;
                                    oVar3 = oVar;
                                    i31 = 0;
                                    i33 = i18;
                                    f12 = f11;
                                    g0Var4 = g0Var2;
                                    l5Var3 = l5VarB;
                                    h0Var2 = h0VarA0;
                                    i34 = i24;
                                    qVar3 = qVar;
                                    i32 = i30;
                                    g8Var3 = g8Var;
                                }
                                h0Var2.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1474550033, i34, i32, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:302)");
                                    i31 = 0;
                                }
                                int i40 = (i32 & androidx.media3.exoplayer.analytics.b.f50371b0) | ((i32 << 3) & 57344);
                                h0VarA0 = h0Var2;
                                e.b bVar3 = bVarM;
                                androidx.compose.ui.g0 g0Var5 = g0Var4;
                                n(o1Var, g0Var5, g8Var3, qVar3, i33, f12, bVar3, l5Var3, z13, r93, function13, aVar3, oVar3, androidx.compose.foundation.i5.e(h0Var2, i31), function4, h0VarA0, i34 & 2147483646, i40, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                oVar2 = oVar3;
                                aVar2 = aVar3;
                                function12 = function13;
                                r10 = r93;
                                z12 = z13;
                                l5Var2 = l5Var3;
                                bVar2 = bVar3;
                                f11 = f12;
                                i18 = i33;
                                qVar2 = qVar3;
                                g8Var2 = g8Var3;
                                g0Var3 = g0Var5;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.pager.c0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return k0.q(o1Var, g0Var3, g8Var2, qVar2, i18, f11, bVar2, l5Var2, z12, r10, function12, aVar2, oVar2, function4, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i29 = i37 | i5.R0;
                        if ((i12 & 3072) == 0) {
                        }
                        i30 = i29;
                        if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i10;
                    i19 = i13 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i13 & 64;
                    if (i20 != 0) {
                    }
                    if ((i11 & 12582912) == 0) {
                    }
                    i21 = i13 & 256;
                    if (i21 != 0) {
                    }
                    i22 = i13 & 512;
                    if (i22 != 0) {
                    }
                    i25 = i13 & 1024;
                    if (i25 != 0) {
                    }
                    if ((i12 & 48) == 0) {
                    }
                    int i372 = i26;
                    i28 = i13 & 4096;
                    if (i28 == 0) {
                    }
                    if ((i12 & 3072) == 0) {
                    }
                    i30 = i29;
                    if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i17 = i13 & 16;
                if (i17 == 0) {
                }
                i18 = i10;
                i19 = i13 & 32;
                if (i19 != 0) {
                }
                i20 = i13 & 64;
                if (i20 != 0) {
                }
                if ((i11 & 12582912) == 0) {
                }
                i21 = i13 & 256;
                if (i21 != 0) {
                }
                i22 = i13 & 512;
                if (i22 != 0) {
                }
                i25 = i13 & 1024;
                if (i25 != 0) {
                }
                if ((i12 & 48) == 0) {
                }
                int i3722 = i26;
                i28 = i13 & 4096;
                if (i28 == 0) {
                }
                if ((i12 & 3072) == 0) {
                }
                i30 = i29;
                if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            i17 = i13 & 16;
            if (i17 == 0) {
            }
            i18 = i10;
            i19 = i13 & 32;
            if (i19 != 0) {
            }
            i20 = i13 & 64;
            if (i20 != 0) {
            }
            if ((i11 & 12582912) == 0) {
            }
            i21 = i13 & 256;
            if (i21 != 0) {
            }
            i22 = i13 & 512;
            if (i22 != 0) {
            }
            i25 = i13 & 1024;
            if (i25 != 0) {
            }
            if ((i12 & 48) == 0) {
            }
            int i37222 = i26;
            i28 = i13 & 4096;
            if (i28 == 0) {
            }
            if ((i12 & 3072) == 0) {
            }
            i30 = i29;
            if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        i17 = i13 & 16;
        if (i17 == 0) {
        }
        i18 = i10;
        i19 = i13 & 32;
        if (i19 != 0) {
        }
        i20 = i13 & 64;
        if (i20 != 0) {
        }
        if ((i11 & 12582912) == 0) {
        }
        i21 = i13 & 256;
        if (i21 != 0) {
        }
        i22 = i13 & 512;
        if (i22 != 0) {
        }
        i25 = i13 & 1024;
        if (i25 != 0) {
        }
        if ((i12 & 48) == 0) {
        }
        int i372222 = i26;
        i28 = i13 & 4096;
        if (i28 == 0) {
        }
        if ((i12 & 3072) == 0) {
        }
        i30 = i29;
        if (h0VarA0.r((i24 & 306783379) == 306783378 || (i30 & 1171) != 1170, i24 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(o1 o1Var, androidx.compose.ui.g0 g0Var, g8 g8Var, q qVar, int i10, float f10, e.b bVar, l5 l5Var, boolean z10, boolean z11, Function1 function1, androidx.compose.ui.input.nestedscroll.a aVar, androidx.compose.foundation.gestures.snapping.o oVar, f5 f5Var, Function4 function4, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        n(o1Var, g0Var, g8Var, qVar, i10, f10, bVar, l5Var, z10, z11, function1, aVar, oVar, f5Var, function4, h0Var, n6.a(i11 | 1), n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(o1 o1Var, androidx.compose.ui.g0 g0Var, g8 g8Var, q qVar, int i10, float f10, e.b bVar, l5 l5Var, boolean z10, boolean z11, Function1 function1, androidx.compose.ui.input.nestedscroll.a aVar, androidx.compose.foundation.gestures.snapping.o oVar, Function4 function4, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        o(o1Var, g0Var, g8Var, qVar, i10, f10, bVar, l5Var, z10, z11, function1, aVar, oVar, function4, h0Var, n6.a(i11 | 1), n6.a(i12), i13);
        return Unit.f107790a;
    }

    public static final int r(@qd.l androidx.compose.foundation.gestures.snapping.o oVar, int i10, int i11, int i12, int i13, int i14, int i15, float f10, int i16) {
        return MathKt.L0(oVar.a(i10, i11, i13, i14, i15, i16) - (f10 * (i11 + i12)));
    }

    private static final void s(Function0<String> function0) {
    }

    @qd.l
    public static final androidx.compose.ui.g0 t(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final o1 o1Var, final boolean z10, @qd.l final kotlinx.coroutines.r0 r0Var, boolean z11) {
        return z11 ? g0Var.w3(androidx.compose.ui.semantics.y.f(androidx.compose.ui.g0.O, false, new Function1() { // from class: androidx.compose.foundation.pager.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k0.u(z10, o1Var, r0Var, (androidx.compose.ui.semantics.k0) obj);
            }
        }, 1, null)) : g0Var.w3(androidx.compose.ui.g0.O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(boolean z10, final o1 o1Var, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.semantics.k0 k0Var) {
        if (z10) {
            androidx.compose.ui.semantics.h0.k1(k0Var, null, new Function0() { // from class: androidx.compose.foundation.pager.d0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(k0.b(o1Var, r0Var));
                }
            }, 1, null);
            androidx.compose.ui.semantics.h0.e1(k0Var, null, new Function0() { // from class: androidx.compose.foundation.pager.e0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(k0.e(o1Var, r0Var));
                }
            }, 1, null);
        } else {
            androidx.compose.ui.semantics.h0.g1(k0Var, null, new Function0() { // from class: androidx.compose.foundation.pager.f0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(k0.d(o1Var, r0Var));
                }
            }, 1, null);
            androidx.compose.ui.semantics.h0.i1(k0Var, null, new Function0() { // from class: androidx.compose.foundation.pager.g0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(k0.g(o1Var, r0Var));
                }
            }, 1, null);
        }
        return Unit.f107790a;
    }

    private static final boolean v(o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        return z(o1Var, r0Var);
    }

    private static final boolean w(o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        return A(o1Var, r0Var);
    }

    private static final boolean x(o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        return z(o1Var, r0Var);
    }

    private static final boolean y(o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        return A(o1Var, r0Var);
    }

    private static final boolean z(o1 o1Var, kotlinx.coroutines.r0 r0Var) {
        if (!o1Var.l()) {
            return false;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new a(o1Var, null), 3, null);
        return true;
    }
}