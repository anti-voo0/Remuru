package androidx.constraintlayout.compose;

import androidx.compose.foundation.gestures.j5;
import androidx.compose.runtime.b5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.t;

/* JADX INFO: compiled from: MotionDragHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0090\u0001\u0010\u001a\u001a\u00020\u000e*\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001026\u0010\u0019\u001a2\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000e0\u0013H\u0082@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/g0;", "", "key", "Landroidx/compose/runtime/b5;", "motionProgress", "Landroidx/constraintlayout/compose/g2;", "measurer", "c", "(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/runtime/b5;Landroidx/constraintlayout/compose/g2;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/input/pointer/n0;", "Lkotlin/Function1;", "Lo0/g;", "", "onAcceptFirstDown", "", "onDragStart", "Lkotlin/Function0;", "onDragEnd", "onDragCancel", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/f0;", "Lkotlin/ParameterName;", "name", "change", "dragAmount", "onDrag", "b", "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMotionDragHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionDragHandler.kt\nandroidx/constraintlayout/compose/MotionDragHandlerKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,195:1\n135#2:196\n*S KotlinDebug\n*F\n+ 1 MotionDragHandler.kt\nandroidx/constraintlayout/compose/MotionDragHandlerKt\n*L\n55#1:196\n*E\n"})
public final class y1 {

    /* JADX INFO: compiled from: MotionDragHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.constraintlayout.compose.MotionDragHandlerKt$detectDragGesturesWhenNeeded$2", f = "MotionDragHandler.kt", i = {0, 1, 1, 1}, l = {org.objectweb.asm.w.f117641a3, org.objectweb.asm.w.f117681i3, org.objectweb.asm.w.f117726r3}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "overSlop"}, s = {"L$0", "L$0", "L$1", "L$2"})
    static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f38512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f38513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f38514d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f38515e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Boolean> f38516f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f38517g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.input.pointer.f0, o0.g, Unit> f38518h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f38519i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f38520j;

        /* JADX INFO: renamed from: androidx.constraintlayout.compose.y1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MotionDragHandler.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/f0;", "change", "Lo0/g;", "over", "", "d", "(Landroidx/compose/ui/input/pointer/f0;J)V"}, k = 3, mv = {1, 8, 0})
        static final class C0307a extends Lambda implements Function2<androidx.compose.ui.input.pointer.f0, o0.g, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Ref.LongRef f38521b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0307a(Ref.LongRef longRef) {
                super(2);
                this.f38521b = longRef;
            }

            public final void d(androidx.compose.ui.input.pointer.f0 f0Var, long j10) {
                f0Var.a();
                this.f38521b.f108335a = j10;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.input.pointer.f0 f0Var, o0.g gVar) {
                d(f0Var, gVar.B());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: MotionDragHandler.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/f0;", "it", "", "d", "(Landroidx/compose/ui/input/pointer/f0;)V"}, k = 3, mv = {1, 8, 0})
        static final class b extends Lambda implements Function1<androidx.compose.ui.input.pointer.f0, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.ui.input.pointer.f0, o0.g, Unit> f38522b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2) {
                super(1);
                this.f38522b = function2;
            }

            public final void d(androidx.compose.ui.input.pointer.f0 f0Var) {
                this.f38522b.invoke(f0Var, o0.g.d(androidx.compose.ui.input.pointer.t.k(f0Var)));
                f0Var.a();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.input.pointer.f0 f0Var) {
                d(f0Var);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super o0.g, Boolean> function1, Function1<? super o0.g, Unit> function12, Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f38516f = function1;
            this.f38517g = function12;
            this.f38518h = function2;
            this.f38519i = function0;
            this.f38520j = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f38516f, this.f38517g, this.f38518h, this.f38519i, this.f38520j, continuation);
            aVar.f38515e = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00d4, code lost:
        
            if (r12 == r0) goto L31;
         */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0098 A[PHI: r1 r4 r5 r8 r12
          0x0098: PHI (r1v5 kotlin.jvm.internal.Ref$LongRef) = (r1v4 kotlin.jvm.internal.Ref$LongRef), (r1v12 kotlin.jvm.internal.Ref$LongRef) binds: [B:22:0x0095, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]
          0x0098: PHI (r4v8 androidx.compose.ui.input.pointer.f0) = (r4v7 androidx.compose.ui.input.pointer.f0), (r4v11 androidx.compose.ui.input.pointer.f0) binds: [B:22:0x0095, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]
          0x0098: PHI (r5v8 androidx.compose.ui.input.pointer.c) = (r5v7 androidx.compose.ui.input.pointer.c), (r5v10 androidx.compose.ui.input.pointer.c) binds: [B:22:0x0095, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]
          0x0098: PHI (r8v3 androidx.constraintlayout.compose.y1$a) = (r8v2 androidx.constraintlayout.compose.y1$a), (r8v6 androidx.constraintlayout.compose.y1$a) binds: [B:22:0x0095, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]
          0x0098: PHI (r12v8 java.lang.Object) = (r12v7 java.lang.Object), (r12v0 java.lang.Object) binds: [B:22:0x0095, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0095 -> B:24:0x0098). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            androidx.compose.ui.input.pointer.c cVar;
            androidx.compose.ui.input.pointer.c cVar2;
            Ref.LongRef longRef;
            androidx.compose.ui.input.pointer.f0 f0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f38514d;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) this.f38515e;
                this.f38515e = cVar3;
                this.f38514d = 1;
                aVar = this;
                obj = j5.f(cVar3, true, null, aVar, 2, null);
                if (obj != coroutineSingletons) {
                    cVar = cVar3;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    aVar = this;
                    if (((Boolean) obj).booleanValue()) {
                        aVar.f38520j.invoke();
                    } else {
                        aVar.f38519i.invoke();
                    }
                    return Unit.f107790a;
                }
                longRef = (Ref.LongRef) this.f38513c;
                f0Var = (androidx.compose.ui.input.pointer.f0) this.f38512b;
                cVar2 = (androidx.compose.ui.input.pointer.c) this.f38515e;
                ResultKt.n(obj);
                aVar = this;
                androidx.compose.ui.input.pointer.f0 f0Var2 = (androidx.compose.ui.input.pointer.f0) obj;
                if (f0Var2 != null || f0Var2.J()) {
                    if (f0Var2 != null) {
                        aVar.f38517g.invoke(o0.g.d(f0Var2.x()));
                        aVar.f38518h.invoke(f0Var2, o0.g.d(longRef.f108335a));
                        long jU = f0Var2.u();
                        b bVar = new b(aVar.f38518h);
                        aVar.f38515e = null;
                        aVar.f38512b = null;
                        aVar.f38513c = null;
                        aVar.f38514d = 3;
                        obj = androidx.compose.foundation.gestures.x1.o0(cVar2, jU, bVar, this);
                    }
                    return Unit.f107790a;
                }
                long jU2 = f0Var.u();
                C0307a c0307a = new C0307a(longRef);
                aVar.f38515e = cVar2;
                aVar.f38512b = f0Var;
                aVar.f38513c = longRef;
                aVar.f38514d = 2;
                obj = androidx.compose.foundation.gestures.x1.F(cVar2, jU2, c0307a, this);
                if (obj != coroutineSingletons) {
                    androidx.compose.ui.input.pointer.f0 f0Var22 = (androidx.compose.ui.input.pointer.f0) obj;
                    if (f0Var22 != null) {
                    }
                    if (f0Var22 != null) {
                    }
                    return Unit.f107790a;
                }
                return coroutineSingletons;
            }
            cVar = (androidx.compose.ui.input.pointer.c) this.f38515e;
            ResultKt.n(obj);
            aVar = this;
            androidx.compose.ui.input.pointer.f0 f0Var3 = (androidx.compose.ui.input.pointer.f0) obj;
            if (!aVar.f38516f.invoke(o0.g.d(f0Var3.x())).booleanValue()) {
                return Unit.f107790a;
            }
            Ref.LongRef longRef2 = new Ref.LongRef();
            o0.g.f114490b.getClass();
            longRef2.f108335a = o0.g.f114491c;
            cVar2 = cVar;
            longRef = longRef2;
            f0Var = f0Var3;
            long jU22 = f0Var.u();
            C0307a c0307a2 = new C0307a(longRef);
            aVar.f38515e = cVar2;
            aVar.f38512b = f0Var;
            aVar.f38513c = longRef;
            aVar.f38514d = 2;
            obj = androidx.compose.foundation.gestures.x1.F(cVar2, jU22, c0307a2, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 MotionDragHandler.kt\nandroidx/constraintlayout/compose/MotionDragHandlerKt\n*L\n1#1,178:1\n56#2,5:179\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f38523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b5 f38524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g2 f38525d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, b5 b5Var, g2 g2Var) {
            super(1);
            this.f38523b = obj;
            this.f38524c = b5Var;
            this.f38525d = g2Var;
        }

        public final void d(@qd.l androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("motionPointerInput");
            n2Var.b().c("key", this.f38523b);
            n2Var.b().c("motionProgress", this.f38524c);
            n2Var.b().c("measurer", this.f38525d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionDragHandler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nMotionDragHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionDragHandler.kt\nandroidx/constraintlayout/compose/MotionDragHandlerKt$motionPointerInput$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,195:1\n1225#2,6:196\n1225#2,6:202\n1225#2,6:208\n1225#2,6:214\n*S KotlinDebug\n*F\n+ 1 MotionDragHandler.kt\nandroidx/constraintlayout/compose/MotionDragHandlerKt$motionPointerInput$2\n*L\n66#1:196,6\n69#1:202,6\n71#1:208,6\n108#1:214,6\n*E\n"})
    static final class c extends Lambda implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f38526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f38527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b5 f38528d;

        /* JADX INFO: compiled from: MotionDragHandler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.constraintlayout.compose.MotionDragHandlerKt$motionPointerInput$2$1$1", f = "MotionDragHandler.kt", i = {0, 0, 0, 1, 2, 2}, l = {77, 80, org.objectweb.asm.w.f117754x1}, m = "invokeSuspend", n = {"$this$effectScope", "dragState", "isTouchUp", "$this$effectScope", "$this$effectScope", "isTouchUp"}, s = {"L$0", "L$1", "I$0", "L$0", "L$0", "I$0"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f38529a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f38530b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f38531c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private /* synthetic */ Object f38532d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e3 f38533e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.channels.p<z1> f38534f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e3 e3Var, kotlinx.coroutines.channels.p<z1> pVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f38533e = e3Var;
                this.f38534f = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f38533e, this.f38534f, continuation);
                aVar.f38532d = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
            
                if (r12 == r0) goto L32;
             */
            /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00d0  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a8 -> B:34:0x00a9). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ab -> B:36:0x00b4). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                kotlinx.coroutines.r0 r0Var;
                int i10;
                z1 z1Var;
                kotlinx.coroutines.r0 r0Var2;
                boolean zH;
                int i11;
                Object objB;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i12 = this.f38531c;
                if (i12 == 0) {
                    ResultKt.n(obj);
                    r0Var = (kotlinx.coroutines.r0) this.f38532d;
                    i10 = 0;
                    z1Var = null;
                    if (!kotlinx.coroutines.o2.D(r0Var.getCoroutineContext())) {
                    }
                } else if (i12 == 1) {
                    int i13 = this.f38530b;
                    z1Var = (z1) this.f38529a;
                    kotlinx.coroutines.r0 r0Var3 = (kotlinx.coroutines.r0) this.f38532d;
                    ResultKt.n(obj);
                    i10 = i13;
                    r0Var = r0Var3;
                    objB = this.f38534f.B();
                    if (!(objB instanceof t.c)) {
                    }
                    if (!kotlinx.coroutines.o2.D(r0Var.getCoroutineContext())) {
                    }
                } else {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i14 = this.f38530b;
                        r0Var2 = (kotlinx.coroutines.r0) this.f38532d;
                        ResultKt.n(obj);
                        i11 = i14;
                        r0Var = r0Var2;
                        i10 = i11;
                        z1Var = null;
                        objB = this.f38534f.B();
                        if (!(objB instanceof t.c)) {
                            kotlinx.coroutines.channels.t.i(objB);
                            z1Var = (z1) objB;
                            if (z1Var.h()) {
                                i10 = 0;
                            }
                        }
                        if (!kotlinx.coroutines.o2.D(r0Var.getCoroutineContext())) {
                            return Unit.f107790a;
                        }
                        if (i10 != 0 && this.f38533e.f()) {
                            e3 e3Var = this.f38533e;
                            this.f38532d = r0Var;
                            this.f38529a = z1Var;
                            this.f38530b = i10;
                            this.f38531c = 1;
                            if (e3Var.h(this) != coroutineSingletons) {
                                i10 = i10;
                                r0Var = r0Var;
                                objB = this.f38534f.B();
                                if (!(objB instanceof t.c)) {
                                }
                                if (!kotlinx.coroutines.o2.D(r0Var.getCoroutineContext())) {
                                }
                            }
                        } else if (z1Var == null) {
                            kotlinx.coroutines.channels.p<z1> pVar = this.f38534f;
                            this.f38532d = r0Var;
                            this.f38529a = null;
                            this.f38531c = 2;
                            obj = pVar.X(this);
                        } else {
                            z1 z1Var2 = z1Var;
                            r0Var2 = r0Var;
                            kotlinx.coroutines.o2.y(r0Var2.getCoroutineContext());
                            zH = z1Var2.h();
                            i11 = !zH ? 1 : 0;
                            if (zH) {
                                e3 e3Var2 = this.f38533e;
                                long jG = z1Var2.g();
                                this.f38532d = r0Var2;
                                this.f38529a = null;
                                this.f38530b = i11;
                                this.f38531c = 3;
                                if (e3Var2.e(jG, this) != coroutineSingletons) {
                                    i14 = i11;
                                    i11 = i14;
                                    r0Var = r0Var2;
                                    i10 = i11;
                                    z1Var = null;
                                    objB = this.f38534f.B();
                                    if (!(objB instanceof t.c)) {
                                    }
                                    if (!kotlinx.coroutines.o2.D(r0Var.getCoroutineContext())) {
                                    }
                                }
                            } else {
                                this.f38533e.g(z1Var2.f());
                                r0Var = r0Var2;
                                i10 = i11;
                                z1Var = null;
                                objB = this.f38534f.B();
                                if (!(objB instanceof t.c)) {
                                }
                                if (!kotlinx.coroutines.o2.D(r0Var.getCoroutineContext())) {
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    r0Var = (kotlinx.coroutines.r0) this.f38532d;
                    ResultKt.n(obj);
                    z1Var = (z1) obj;
                    z1 z1Var22 = z1Var;
                    r0Var2 = r0Var;
                    kotlinx.coroutines.o2.y(r0Var2.getCoroutineContext());
                    zH = z1Var22.h();
                    i11 = !zH ? 1 : 0;
                    if (zH) {
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: MotionDragHandler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/n0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.constraintlayout.compose.MotionDragHandlerKt$motionPointerInput$2$2$1", f = "MotionDragHandler.kt", i = {}, l = {org.objectweb.asm.w.W1}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<androidx.compose.ui.input.pointer.n0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f38535a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f38536b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e3 f38537c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.channels.p<z1> f38538d;

            /* JADX INFO: compiled from: MotionDragHandler.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo0/g;", "offset", "", "d", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
            static final class a extends Lambda implements Function1<o0.g, Boolean> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ e3 f38539b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(e3 e3Var) {
                    super(1);
                    this.f38539b = e3Var;
                }

                public final Boolean d(long j10) {
                    return Boolean.valueOf(this.f38539b.d(j10));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(o0.g gVar) {
                    return d(gVar.B());
                }
            }

            /* JADX INFO: renamed from: androidx.constraintlayout.compose.y1$c$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MotionDragHandler.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo0/g;", "<anonymous parameter 0>", "", "d", "(J)V"}, k = 3, mv = {1, 8, 0})
            static final class C0308b extends Lambda implements Function1<o0.g, Unit> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ t0.h f38540b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0308b(t0.h hVar) {
                    super(1);
                    this.f38540b = hVar;
                }

                public final void d(long j10) {
                    this.f38540b.e();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(o0.g gVar) {
                    d(gVar.B());
                    return Unit.f107790a;
                }
            }

            /* JADX INFO: renamed from: androidx.constraintlayout.compose.y1$c$b$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MotionDragHandler.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
            static final class C0309c extends Lambda implements Function0<Unit> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.channels.p<z1> f38541b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ t0.h f38542c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0309c(kotlinx.coroutines.channels.p<z1> pVar, t0.h hVar) {
                    super(0);
                    this.f38541b = pVar;
                    this.f38542c = hVar;
                }

                public final void d() {
                    this.f38541b.n(z1.f38558d.b(this.f38542c.b()));
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    d();
                    return Unit.f107790a;
                }
            }

            /* JADX INFO: compiled from: MotionDragHandler.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
            static final class d extends Lambda implements Function0<Unit> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.channels.p<z1> f38543b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ t0.h f38544c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(kotlinx.coroutines.channels.p<z1> pVar, t0.h hVar) {
                    super(0);
                    this.f38543b = pVar;
                    this.f38544c = hVar;
                }

                public final void d() {
                    this.f38543b.n(z1.f38558d.b(this.f38544c.b()));
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    d();
                    return Unit.f107790a;
                }
            }

            /* JADX INFO: compiled from: MotionDragHandler.kt */
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/f0;", "change", "Lo0/g;", "dragAmount", "", "d", "(Landroidx/compose/ui/input/pointer/f0;J)V"}, k = 3, mv = {1, 8, 0})
            static final class e extends Lambda implements Function2<androidx.compose.ui.input.pointer.f0, o0.g, Unit> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ t0.h f38545b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.channels.p<z1> f38546c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                e(t0.h hVar, kotlinx.coroutines.channels.p<z1> pVar) {
                    super(2);
                    this.f38545b = hVar;
                    this.f38546c = pVar;
                }

                public final void d(androidx.compose.ui.input.pointer.f0 f0Var, long j10) {
                    t0.i.d(this.f38545b, f0Var);
                    this.f38546c.n(z1.f38558d.a(j10));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.input.pointer.f0 f0Var, o0.g gVar) {
                    d(f0Var, gVar.B());
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(e3 e3Var, kotlinx.coroutines.channels.p<z1> pVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f38537c = e3Var;
                this.f38538d = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f38537c, this.f38538d, continuation);
                bVar.f38536b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f38535a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.n0 n0Var = (androidx.compose.ui.input.pointer.n0) this.f38536b;
                    t0.h hVar = new t0.h();
                    a aVar = new a(this.f38537c);
                    C0308b c0308b = new C0308b(hVar);
                    kotlinx.coroutines.channels.p<z1> pVar = this.f38538d;
                    C0309c c0309c = new C0309c(pVar, hVar);
                    d dVar = new d(pVar, hVar);
                    e eVar = new e(hVar, pVar);
                    this.f38535a = 1;
                    if (y1.b(n0Var, aVar, c0308b, c0309c, dVar, eVar, this) == coroutineSingletons) {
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
            public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
                return ((b) create(n0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g2 g2Var, Object obj, b5 b5Var) {
            super(3);
            this.f38526b = g2Var;
            this.f38527c = obj;
            this.f38528d = b5Var;
        }

        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(146198586);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(146198586, i10, -1, "androidx.constraintlayout.compose.motionPointerInput.<anonymous> (MotionDragHandler.kt:61)");
            }
            if (!this.f38526b.I().V()) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var.J();
                return g0Var;
            }
            boolean zM = h0Var.M(this.f38527c);
            g2 g2Var = this.f38526b;
            b5 b5Var = this.f38528d;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new e3(g2Var, b5Var);
                h0Var.h0(objR0);
            }
            e3 e3Var = (e3) objR0;
            boolean zM2 = h0Var.M(this.f38527c);
            Object objR02 = h0Var.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
                h0Var.h0(objR02);
            }
            kotlinx.coroutines.channels.p pVar = (kotlinx.coroutines.channels.p) objR02;
            Object obj = this.f38527c;
            boolean zT0 = h0Var.t0(e3Var) | h0Var.t0(pVar);
            Object objR03 = h0Var.r0();
            if (zT0 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new a(e3Var, pVar, null);
                h0Var.h0(objR03);
            }
            androidx.compose.runtime.y1.i(obj, (Function2) objR03, h0Var, 0);
            Object obj2 = this.f38527c;
            boolean zT02 = h0Var.t0(e3Var) | h0Var.t0(pVar);
            Object objR04 = h0Var.r0();
            if (zT02 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = new b(e3Var, pVar, null);
                h0Var.h0(objR04);
            }
            androidx.compose.ui.g0 g0VarH = androidx.compose.ui.input.pointer.a1.h(g0Var, obj2, (Function2) objR04);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarH;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object b(androidx.compose.ui.input.pointer.n0 n0Var, Function1<? super o0.g, Boolean> function1, Function1<? super o0.g, Unit> function12, Function0<Unit> function0, Function0<Unit> function02, Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, Continuation<? super Unit> continuation) {
        Object objE = androidx.compose.foundation.gestures.z2.e(n0Var, new a(function1, function12, function2, function02, function0, null), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    @s0
    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Object obj, @qd.l b5 b5Var, @qd.l g2 g2Var) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new b(obj, b5Var, g2Var) : androidx.compose.ui.platform.l2.b(), new c(g2Var, obj, b5Var));
    }
}