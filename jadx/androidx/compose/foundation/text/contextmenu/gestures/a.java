package androidx.compose.foundation.text.contextmenu.gestures;

import androidx.compose.foundation.gestures.j5;
import androidx.compose.foundation.gestures.z2;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.input.pointer.n0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RightClickGestures.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0080@¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0014\u0010\t\u001a\u00020\b*\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "Lkotlin/Function1;", "Lo0/g;", "", "onDown", "c", "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/input/pointer/f0;", "b", "(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRightClickGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RightClickGestures.kt\nandroidx/compose/foundation/text/contextmenu/gestures/RightClickGesturesKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,51:1\n88#2:52\n35#2,5:53\n89#2:58\n*S KotlinDebug\n*F\n+ 1 RightClickGestures.kt\nandroidx/compose/foundation/text/contextmenu/gestures/RightClickGesturesKt\n*L\n46#1:52\n46#1:53,5\n46#1:58\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.gestures.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RightClickGestures.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.gestures.RightClickGesturesKt", f = "RightClickGestures.kt", i = {0}, l = {45}, m = "awaitFirstRightClickDown", n = {"$this$awaitFirstRightClickDown"}, s = {"L$0"}, v = 1)
    static final class C0102a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f13218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f13220c;

        C0102a(Continuation<? super C0102a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f13219b = obj;
            this.f13220c |= Integer.MIN_VALUE;
            return a.b(null, this);
        }
    }

    /* JADX INFO: compiled from: RightClickGestures.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.gestures.RightClickGesturesKt$onRightClickDown$2", f = "RightClickGestures.kt", i = {0}, l = {32, 35}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"}, v = 1)
    static final class b extends RestrictedSuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f13222c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<g, Unit> f13223d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super g, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13223d = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f13223d, continuation);
            bVar.f13222c = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        
            if (r8 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            c cVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13221b;
            if (i10 == 0) {
                ResultKt.n(obj);
                cVar = (c) this.f13222c;
                this.f13222c = cVar;
                this.f13221b = 1;
                obj = a.b(cVar, this);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                f0 f0Var = (f0) obj;
                if (f0Var != null) {
                    f0Var.a();
                }
                return Unit.f107790a;
            }
            cVar = (c) this.f13222c;
            ResultKt.n(obj);
            f0 f0Var2 = (f0) obj;
            f0Var2.a();
            this.f13223d.invoke(g.d(f0Var2.x()));
            this.f13222c = null;
            this.f13221b = 2;
            obj = j5.y(cVar, null, this, 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
            return ((b) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003f -> B:18:0x0042). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object b(androidx.compose.ui.input.pointer.c r8, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.f0> r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.text.contextmenu.gestures.a.C0102a
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.text.contextmenu.gestures.a$a r0 = (androidx.compose.foundation.text.contextmenu.gestures.a.C0102a) r0
            int r1 = r0.f13220c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13220c = r1
            goto L18
        L13:
            androidx.compose.foundation.text.contextmenu.gestures.a$a r0 = new androidx.compose.foundation.text.contextmenu.gestures.a$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f13219b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f13220c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r8 = r0.f13218a
            androidx.compose.ui.input.pointer.c r8 = (androidx.compose.ui.input.pointer.c) r8
            kotlin.ResultKt.n(r9)
            goto L42
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.n(r9)
        L36:
            r0.f13218a = r8
            r0.f13220c = r3
            r9 = 0
            java.lang.Object r9 = androidx.compose.ui.input.pointer.c.x1(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L42
            return r1
        L42:
            androidx.compose.ui.input.pointer.s r9 = (androidx.compose.ui.input.pointer.s) r9
            int r2 = r9.d()
            boolean r2 = androidx.compose.ui.input.pointer.x.q(r2)
            if (r2 == 0) goto L36
            java.util.List r2 = r9.e()
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
            r6 = r5
        L5b:
            if (r6 >= r4) goto L6d
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.f0 r7 = (androidx.compose.ui.input.pointer.f0) r7
            boolean r7 = androidx.compose.ui.input.pointer.t.b(r7)
            if (r7 != 0) goto L6a
            goto L36
        L6a:
            int r6 = r6 + 1
            goto L5b
        L6d:
            java.util.List r8 = r9.e()
            java.lang.Object r8 = r8.get(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.gestures.a.b(androidx.compose.ui.input.pointer.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @m
    public static final Object c(@l n0 n0Var, @l Function1<? super g, Unit> function1, @l Continuation<? super Unit> continuation) {
        Object objE = z2.e(n0Var, new b(function1, null), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }
}