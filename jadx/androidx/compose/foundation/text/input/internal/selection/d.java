package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.gestures.j5;
import androidx.compose.foundation.gestures.z2;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PressDownGesture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a.\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "Landroidx/compose/foundation/text/input/internal/selection/f;", "onDown", "Lkotlin/Function0;", "", "onUp", "a", "(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/input/internal/selection/f;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: compiled from: PressDownGesture.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2", f = "PressDownGesture.kt", i = {0, 1, 1}, l = {31, 37}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nPressDownGesture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PressDownGesture.kt\nandroidx/compose/foundation/text/input/internal/selection/PressDownGestureKt$detectPressDownGesture$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,47:1\n103#2:48\n35#2,5:49\n104#2:54\n*S KotlinDebug\n*F\n+ 1 PressDownGesture.kt\nandroidx/compose/foundation/text/input/internal/selection/PressDownGestureKt$detectPressDownGesture$2\n*L\n38#1:48\n38#1:49,5\n38#1:54\n*E\n"})
    static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f14321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f14322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f14323d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f14324e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14325f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f fVar, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14324e = fVar;
            this.f14325f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f14324e, this.f14325f, continuation);
            aVar.f14323d = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
        
            if (r14 != r0) goto L20;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005f -> B:20:0x0062). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            androidx.compose.ui.input.pointer.c cVar;
            androidx.compose.ui.input.pointer.c cVar2;
            androidx.compose.ui.input.pointer.f0 f0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14322c;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) this.f14323d;
                this.f14323d = cVar3;
                this.f14322c = 1;
                aVar = this;
                obj = j5.f(cVar3, false, null, aVar, 2, null);
                if (obj != coroutineSingletons) {
                    cVar = cVar3;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f0Var = (androidx.compose.ui.input.pointer.f0) this.f14321b;
                cVar2 = (androidx.compose.ui.input.pointer.c) this.f14323d;
                ResultKt.n(obj);
                aVar = this;
                List<androidx.compose.ui.input.pointer.f0> listE = ((androidx.compose.ui.input.pointer.s) obj).e();
                int size = listE.size();
                for (int i11 = 0; i11 < size; i11++) {
                    androidx.compose.ui.input.pointer.f0 f0Var2 = listE.get(i11);
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var2.u(), f0Var.u()) && f0Var2.z()) {
                        aVar.f14323d = cVar2;
                        aVar.f14321b = f0Var;
                        aVar.f14322c = 2;
                        obj = androidx.compose.ui.input.pointer.c.x1(cVar2, null, this, 1, null);
                    }
                }
                aVar.f14325f.invoke();
                return Unit.f107790a;
            }
            cVar = (androidx.compose.ui.input.pointer.c) this.f14323d;
            ResultKt.n(obj);
            aVar = this;
            androidx.compose.ui.input.pointer.f0 f0Var3 = (androidx.compose.ui.input.pointer.f0) obj;
            aVar.f14324e.a(f0Var3.x());
            if (aVar.f14325f != null) {
                cVar2 = cVar;
                f0Var = f0Var3;
                aVar.f14323d = cVar2;
                aVar.f14321b = f0Var;
                aVar.f14322c = 2;
                obj = androidx.compose.ui.input.pointer.c.x1(cVar2, null, this, 1, null);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.m
    public static final Object a(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l f fVar, @qd.m Function0<Unit> function0, @qd.l Continuation<? super Unit> continuation) {
        Object objE = z2.e(n0Var, new a(fVar, function0, null), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    public static /* synthetic */ Object b(androidx.compose.ui.input.pointer.n0 n0Var, f fVar, Function0 function0, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return a(n0Var, fVar, function0, continuation);
    }
}