package androidx.compose.foundation.pager;

import androidx.compose.foundation.f5;
import androidx.compose.foundation.gestures.j5;
import androidx.compose.foundation.gestures.l5;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.z2;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.layout.g8;
import androidx.compose.foundation.lazy.layout.b2;
import androidx.compose.foundation.lazy.layout.c2;
import androidx.compose.foundation.lazy.layout.y2;
import androidx.compose.foundation.o6;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.compose.ui.e;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty0;

/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aå\u0001\u0010*\u001a\u00020&2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152#\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!21\u0010)\u001a-\u0012\u0004\u0012\u00020$\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020&0#¢\u0006\u0002\b'¢\u0006\u0002\b(H\u0001¢\u0006\u0004\b*\u0010+\u001a\u0083\u0001\u0010/\u001a\b\u0012\u0004\u0012\u00020.0,2\u0006\u0010\u0003\u001a\u00020\u000221\u0010)\u001a-\u0012\u0004\u0012\u00020$\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020&0#¢\u0006\u0002\b'¢\u0006\u0002\b(2#\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00172\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0,H\u0003¢\u0006\u0004\b/\u00100\u001a\u001b\u00101\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/pager/o1;", "state", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/foundation/gestures/l5;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/f5;", "overscrollEffect", "", "beyondViewportPageCount", "Landroidx/compose/ui/unit/i;", "pageSpacing", "Landroidx/compose/foundation/pager/q;", "pageSize", "Landroidx/compose/ui/input/nestedscroll/a;", "pageNestedScrollConnection", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "", "key", "Landroidx/compose/ui/e$b;", "horizontalAlignment", "Landroidx/compose/ui/e$c;", "verticalAlignment", "Landroidx/compose/foundation/gestures/snapping/o;", "snapPosition", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/a1;", "page", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "pageContent", "f", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/f5;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V", "Lkotlin/Function0;", "pageCount", "Landroidx/compose/foundation/pager/q0;", "k", "(Landroidx/compose/foundation/pager/o1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,513:1\n118#2:514\n97#3,4:515\n1047#4,6:519\n1047#4,3:532\n1050#4,3:536\n1047#4,6:539\n1047#4,6:545\n1047#4,6:553\n1047#4,6:559\n1047#4,6:565\n615#5:525\n612#5,6:526\n613#6:535\n75#7:551\n75#7:552\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt\n*L\n92#1:514\n108#1:515,4\n114#1:519,6\n118#1:532,3\n118#1:536,3\n134#1:539,6\n140#1:545,6\n146#1:553,6\n150#1:559,6\n272#1:565,6\n118#1:525\n118#1:526,6\n118#1:535\n142#1:551\n143#1:552\n*E\n"})
public final class k {

    /* JADX INFO: compiled from: LazyLayoutPager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1 f12458a;

        /* JADX INFO: renamed from: androidx.compose.foundation.pager.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyLayoutPager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1", f = "LazyLayoutPager.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0090a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12459a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f12460b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ o1 f12461c;

            /* JADX INFO: renamed from: androidx.compose.foundation.pager.k$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LazyLayoutPager.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1", f = "LazyLayoutPager.kt", i = {0, 1, 1, 1}, l = {298, 302}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "downEvent", "upEventOrCancellation"}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 1)
            @SourceDebugExtension({"SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt$dragDirectionDetector$1$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,513:1\n88#2:514\n35#2,5:515\n89#2:520\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt$dragDirectionDetector$1$1$1\n*L\n303#1:514\n303#1:515,5\n303#1:520\n*E\n"})
            static final class C0091a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f12462b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f12463c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f12464d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private /* synthetic */ Object f12465e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ o1 f12466f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0091a(o1 o1Var, Continuation<? super C0091a> continuation) {
                    super(2, continuation);
                    this.f12466f = o1Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0091a c0091a = new C0091a(this.f12466f, continuation);
                    c0091a.f12465e = obj;
                    return c0091a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
                
                    if (r11 == r0) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
                
                    if (r11 == r0) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
                
                    return r0;
                 */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0066 -> B:18:0x0069). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    androidx.compose.ui.input.pointer.c cVar;
                    androidx.compose.ui.input.pointer.c cVar2;
                    androidx.compose.ui.input.pointer.f0 f0Var;
                    androidx.compose.ui.input.pointer.f0 f0Var2;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f12464d;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        cVar = (androidx.compose.ui.input.pointer.c) this.f12465e;
                        androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Initial;
                        this.f12465e = cVar;
                        this.f12464d = 1;
                        obj = j5.d(cVar, false, uVar, this);
                    } else if (i10 == 1) {
                        cVar = (androidx.compose.ui.input.pointer.c) this.f12465e;
                        ResultKt.n(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        f0Var = (androidx.compose.ui.input.pointer.f0) this.f12463c;
                        f0Var2 = (androidx.compose.ui.input.pointer.f0) this.f12462b;
                        cVar2 = (androidx.compose.ui.input.pointer.c) this.f12465e;
                        ResultKt.n(obj);
                        androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
                        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
                        int size = listE.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= size) {
                                f0Var = sVar.e().get(0);
                                break;
                            }
                            if (!androidx.compose.ui.input.pointer.t.d(listE.get(i11))) {
                                break;
                            }
                            i11++;
                        }
                        if (f0Var == null) {
                            this.f12466f.S0(o0.g.v(f0Var.x(), f0Var2.x()));
                            return Unit.f107790a;
                        }
                        androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Initial;
                        this.f12465e = cVar2;
                        this.f12462b = f0Var2;
                        this.f12463c = f0Var;
                        this.f12464d = 2;
                        obj = cVar2.W8(uVar2, this);
                    }
                    o1 o1Var = this.f12466f;
                    o0.g.f114490b.getClass();
                    o1Var.S0(o0.g.f114491c);
                    cVar2 = cVar;
                    f0Var = null;
                    f0Var2 = (androidx.compose.ui.input.pointer.f0) obj;
                    if (f0Var == null) {
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                    return ((C0091a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0090a(androidx.compose.ui.input.pointer.n0 n0Var, o1 o1Var, Continuation<? super C0090a> continuation) {
                super(2, continuation);
                this.f12460b = n0Var;
                this.f12461c = o1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0090a(this.f12460b, this.f12461c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f12459a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f12460b;
                    C0091a c0091a = new C0091a(this.f12461c, null);
                    this.f12459a = 1;
                    if (z2.e(n0Var, c0091a, this) == coroutineSingletons) {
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
                return ((C0090a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a(o1 o1Var) {
            this.f12458a = o1Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.s0.g(new C0090a(n0Var, this.f12458a, null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    public static int a(o1 o1Var) {
        return o1Var.d0();
    }

    public static int b(o1 o1Var) {
        return o1Var.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    @androidx.compose.runtime.internal.k0(endOffset = 9164, key = -572816025, startOffset = 3563)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@qd.l final androidx.compose.ui.g0 g0Var, @qd.l o1 o1Var, @qd.l final g8 g8Var, final boolean z10, @qd.l final u3 u3Var, @qd.l final l5 l5Var, final boolean z11, @qd.m final f5 f5Var, int i10, float f10, @qd.l final q qVar, @qd.l androidx.compose.ui.input.nestedscroll.a aVar, @qd.m final Function1<? super Integer, ? extends Object> function1, @qd.l final e.b bVar, @qd.l final e.c cVar, @qd.l final androidx.compose.foundation.gestures.snapping.o oVar, @qd.l final Function4<? super a1, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        float f11;
        int i17;
        int i18;
        androidx.compose.ui.input.nestedscroll.a aVar2;
        androidx.compose.runtime.h0 h0Var2;
        final int i19;
        final float f12;
        o7 o7VarC0;
        androidx.compose.foundation.gestures.k0 k0Var;
        androidx.compose.ui.g0 g0VarB;
        final o1 o1Var2 = o1Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-572816025);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(g0Var) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= h0VarA0.M(o1Var2) ? 32 : 16;
        }
        if ((i11 & i5.R0) == 0) {
            i14 |= h0VarA0.M(g8Var) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= h0VarA0.P(z10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i14 |= h0VarA0.T(u3Var.ordinal()) ? 16384 : 8192;
        }
        if ((i11 & n.c.f61245m) == 0) {
            i14 |= h0VarA0.M(l5Var) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i14 |= h0VarA0.P(z11) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= h0VarA0.M(f5Var) ? 8388608 : 4194304;
        }
        int i20 = i13 & 256;
        if (i20 == 0) {
            if ((i11 & 100663296) == 0) {
                i15 = 196608;
                i14 |= h0VarA0.T(i10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
            }
            i16 = i13 & 512;
            if (i16 == 0) {
                i14 |= 805306368;
                f11 = f10;
            } else {
                f11 = f10;
                if ((i11 & 805306368) == 0) {
                    i14 |= h0VarA0.R(f11) ? 536870912 : 268435456;
                }
            }
            if ((i12 & 6) != 0) {
                i17 = i12 | (h0VarA0.M(qVar) ? 4 : 2);
            } else {
                i17 = i12;
            }
            if ((i12 & 48) == 0) {
                i17 |= h0VarA0.t0(aVar) ? 32 : 16;
            }
            if ((i12 & i5.R0) == 0) {
                i17 |= h0VarA0.t0(function1) ? 256 : 128;
            }
            if ((i12 & 3072) == 0) {
                i17 |= h0VarA0.M(bVar) ? 2048 : 1024;
            }
            if ((i12 & 24576) == 0) {
                i17 |= h0VarA0.M(cVar) ? 16384 : 8192;
            }
            if ((i12 & i15) == 0) {
                i17 |= h0VarA0.M(oVar) ? 131072 : 65536;
            }
            if ((i12 & 1572864) == 0) {
                i17 |= h0VarA0.t0(function4) ? 1048576 : 524288;
            }
            i18 = i17;
            if (h0VarA0.r((i14 & 306783379) == 306783378 || (599187 & i18) != 599186, i14 & 1)) {
                aVar2 = aVar;
                h0Var2 = h0VarA0;
                h0Var2.E();
                i19 = i10;
                f12 = f11;
            } else {
                int i21 = i20 != 0 ? 0 : i10;
                float f13 = i16 != 0 ? 0 : f11;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-572816025, i14, i18, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:106)");
                }
                if (i21 < 0) {
                    androidx.compose.foundation.internal.g.g("beyondViewportPageCount should be greater than or equal to 0, you selected " + i21);
                }
                int i22 = i14 & org.objectweb.asm.w.Y1;
                boolean z12 = i22 == 32;
                Object objR0 = h0VarA0.r0();
                if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function0() { // from class: androidx.compose.foundation.pager.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(o1Var2.d0());
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                Function0 function0 = (Function0) objR0;
                int i23 = i14 >> 3;
                int i24 = i23 & 14;
                int i25 = i18 >> 15;
                int i26 = i21;
                int i27 = i14;
                Function0<q0> function0K = k(o1Var2, function4, function1, function0, h0VarA0, i24 | (i25 & org.objectweb.asm.w.Y1) | (i18 & 896));
                Object objR02 = h0VarA0.r0();
                h0.a aVar3 = androidx.compose.runtime.h0.f30440a;
                if (objR02 == aVar3.a()) {
                    objR02 = y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                    h0VarA0.h0(objR02);
                }
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR02;
                boolean z13 = i22 == 32;
                Object objR03 = h0VarA0.r0();
                if (z13 || objR03 == aVar3.a()) {
                    objR03 = new Function0() { // from class: androidx.compose.foundation.pager.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(o1Var2.d0());
                        }
                    };
                    h0VarA0.h0(objR03);
                }
                int i28 = i27 >> 9;
                int i29 = (i27 & 65520) | (i28 & org.objectweb.asm.w.f117652d) | (i28 & 3670016) | ((i18 << 21) & 29360128);
                int i30 = i18 << 15;
                androidx.compose.foundation.lazy.layout.f1 f1VarD = y0.d(function0K, o1Var2, g8Var, z10, u3Var, i26, f13, qVar, bVar, cVar, oVar, r0Var, (Function0) objR03, h0VarA0, (i30 & androidx.media3.common.z.J) | i29 | (i30 & 234881024), i25 & 14);
                float f14 = f13;
                u3 u3Var2 = u3.Vertical;
                b2 b2VarA = f1.a(o1Var2, u3Var == u3Var2, h0VarA0, i24);
                boolean z14 = ((i27 & org.objectweb.asm.w.f117652d) == 131072) | (i22 == 32);
                Object objR04 = h0VarA0.r0();
                if (z14 || objR04 == aVar3.a()) {
                    objR04 = new u1(l5Var, o1Var2);
                    h0VarA0.h0(objR04);
                }
                u1 u1Var = (u1) objR04;
                androidx.compose.foundation.gestures.k0 k0Var2 = (androidx.compose.foundation.gestures.k0) h0VarA0.f0(androidx.compose.foundation.gestures.m0.c());
                androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0VarA0.f0(androidx.compose.ui.platform.o1.u());
                if (k2.f9695g) {
                    h0VarA0.N(-853904960);
                    boolean zM = (i22 == 32) | h0VarA0.M(k0Var2) | h0VarA0.T(xVar.ordinal());
                    Object objR05 = h0VarA0.r0();
                    if (zM || objR05 == aVar3.a()) {
                        objR05 = new t(o1Var2, k0Var2, xVar);
                        h0VarA0.h0(objR05);
                    }
                    k0Var = (t) objR05;
                    h0VarA0.J();
                } else {
                    h0VarA0.N(-853714372);
                    boolean zM2 = (i22 == 32) | h0VarA0.M(k0Var2);
                    Object objR06 = h0VarA0.r0();
                    if (zM2 || objR06 == aVar3.a()) {
                        objR06 = new m(o1Var2, k0Var2);
                        h0VarA0.h0(objR06);
                    }
                    k0Var = (m) objR06;
                    h0VarA0.J();
                }
                androidx.compose.foundation.gestures.k0 k0Var3 = k0Var;
                if (z11) {
                    h0VarA0.N(-853484445);
                    g0VarB = androidx.compose.foundation.lazy.layout.w.b(androidx.compose.ui.g0.O, r.a(o1Var2, i26, h0VarA0, i24 | ((i27 >> 21) & org.objectweb.asm.w.Y1)), o1Var2.J(), z10, u3Var);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(-853054661);
                    h0VarA0.J();
                    g0VarB = androidx.compose.ui.g0.O;
                }
                androidx.compose.ui.g0 g0VarA = o6.a(k0.t(c2.c(g0Var.w3(o1Var2.p0()).w3(o1Var2.I()), function0K, b2VarA, u3Var, z11, z10, h0VarA0, (i23 & 7168) | ((i27 >> 6) & 57344) | ((i27 << 6) & org.objectweb.asm.w.f117652d)), o1Var2, u3Var == u3Var2, r0Var, z11).w3(g0VarB), o1Var2, u3Var, f5Var, z11, z10, u1Var, o1Var2.S(), k0Var3);
                o1Var2 = o1Var2;
                aVar2 = aVar;
                androidx.compose.foundation.lazy.layout.e1.g(function0K, androidx.compose.ui.input.nestedscroll.d.b(j(g0VarA, o1Var2), aVar2, null, 2, null), o1Var2.k0(), f1VarD, h0VarA0, 0, 0);
                h0Var2 = h0VarA0;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                i19 = i26;
                f12 = f14;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.input.nestedscroll.a aVar4 = aVar2;
                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.pager.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return k.i(g0Var, o1Var2, g8Var, z10, u3Var, l5Var, z11, f5Var, i19, f12, qVar, aVar4, function1, bVar, cVar, oVar, function4, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i14 |= 100663296;
        i15 = 196608;
        i16 = i13 & 512;
        if (i16 == 0) {
        }
        if ((i12 & 6) != 0) {
        }
        if ((i12 & 48) == 0) {
        }
        if ((i12 & i5.R0) == 0) {
        }
        if ((i12 & 3072) == 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        if ((i12 & i15) == 0) {
        }
        if ((i12 & 1572864) == 0) {
        }
        i18 = i17;
        if (h0VarA0.r((i14 & 306783379) == 306783378 || (599187 & i18) != 599186, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final int g(o1 o1Var) {
        return o1Var.d0();
    }

    private static final int h(o1 o1Var) {
        return o1Var.d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, u3 u3Var, l5 l5Var, boolean z11, f5 f5Var, int i10, float f10, q qVar, androidx.compose.ui.input.nestedscroll.a aVar, Function1 function1, e.b bVar, e.c cVar, androidx.compose.foundation.gestures.snapping.o oVar, Function4 function4, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        f(g0Var, o1Var, g8Var, z10, u3Var, l5Var, z11, f5Var, i10, f10, qVar, aVar, function1, bVar, cVar, oVar, function4, h0Var, n6.a(i11 | 1), n6.a(i12), i13);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 j(androidx.compose.ui.g0 g0Var, o1 o1Var) {
        return g0Var.w3(androidx.compose.ui.input.pointer.a1.e(androidx.compose.ui.g0.O, o1Var, new a(o1Var)));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12211, key = 1052364153, startOffset = 11133)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    private static final Function0<q0> k(final o1 o1Var, Function4<? super a1, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, Function1<? super Integer, ? extends Object> function1, final Function0<Integer> function0, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1052364153, i10, -1, "androidx.compose.foundation.pager.rememberPagerItemProviderLambda (LazyLayoutPager.kt:268)");
        }
        final d9 d9VarW = t8.w(function4, h0Var, (i10 >> 3) & 14);
        final d9 d9VarW2 = t8.w(function1, h0Var, (i10 >> 6) & 14);
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.M(o1Var)) || (i10 & 6) == 4) | h0Var.M(d9VarW) | h0Var.M(d9VarW2) | ((((i10 & 7168) ^ 3072) > 2048 && h0Var.M(function0)) || (i10 & 3072) == 2048);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            final d9 d9VarD = t8.d(t8.v(), new Function0() { // from class: androidx.compose.foundation.pager.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return k.l(d9VarW, d9VarW2, function0);
                }
            });
            objR0 = new PropertyReference0Impl(t8.d(t8.v(), new Function0() { // from class: androidx.compose.foundation.pager.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return k.m(d9VarD, o1Var);
                }
            })) { // from class: androidx.compose.foundation.pager.k.b
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((d9) this.receiver).getValue();
                }
            };
            h0Var.h0(objR0);
        }
        KProperty0 kProperty0 = (KProperty0) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kProperty0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 l(d9 d9Var, d9 d9Var2, Function0 function0) {
        return new n0((Function4) d9Var.getValue(), (Function1) d9Var2.getValue(), ((Number) function0.invoke()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q0 m(d9 d9Var, o1 o1Var) {
        n0 n0Var = (n0) d9Var.getValue();
        return new q0(o1Var, n0Var, new y2(o1Var.Z(), n0Var));
    }
}