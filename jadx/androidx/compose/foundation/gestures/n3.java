package androidx.compose.foundation.gestures;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NonTouchScrollingLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001BJ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00121\u0010\u000b\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\n*\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u0018\u001a\u00020\n2'\u0010\u0017\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0002\b\u0016H\u0080@¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010'RE\u0010\u000b\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u0010\r\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b*\u0010,\u001a\u0004\b(\u0010-\"\u0004\b.\u0010\u0011R\"\u00105\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u0010:\u001a\u0002068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R\u0019\u0010=\u001a\u00020/*\u00020\u00128À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Landroidx/compose/foundation/gestures/n3;", "", "Landroidx/compose/foundation/gestures/g5;", "scrollingLogic", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/d0;", "Lkotlin/ParameterName;", "name", "velocity", "Lkotlin/coroutines/Continuation;", "", "onScrollStopped", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V", "l", "(Landroidx/compose/ui/unit/e;)V", "Landroidx/compose/ui/input/pointer/s;", "a", "(Landroidx/compose/ui/input/pointer/s;)V", "Landroidx/compose/foundation/gestures/m3;", "Lkotlin/ExtensionFunctionType;", "block", "m", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "h", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "Lkotlinx/coroutines/r0;", "coroutineScope", "k", "(Lkotlinx/coroutines/r0;)V", "Landroidx/compose/foundation/gestures/g5;", "d", "()Landroidx/compose/foundation/gestures/g5;", "b", "Lkotlin/jvm/functions/Function2;", "c", "()Lkotlin/jvm/functions/Function2;", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "i", "", "Z", "g", "()Z", "j", "(Z)V", "isScrolling", "Landroidx/compose/foundation/gestures/a1;", "e", "Landroidx/compose/foundation/gestures/a1;", "()Landroidx/compose/foundation/gestures/a1;", "velocityTracker", "f", "(Landroidx/compose/ui/input/pointer/s;)Z", "isConsumed", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nNonTouchScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NonTouchScrollingLogic.kt\nandroidx/compose/foundation/gestures/NonTouchScrollingLogic\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,92:1\n103#2:93\n35#2,5:94\n104#2:99\n35#2,5:100\n*S KotlinDebug\n*F\n+ 1 NonTouchScrollingLogic.kt\nandroidx/compose/foundation/gestures/NonTouchScrollingLogic\n*L\n46#1:93\n46#1:94,5\n46#1:99\n48#1:100,5\n*E\n"})
public abstract class n3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f8910f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final g5 f8911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.unit.d0, Continuation<? super Unit>, Object> f8912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f8913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final a1 f8915e = new a1();

    /* JADX INFO: compiled from: NonTouchScrollingLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.NonTouchScrollingLogic", f = "NonTouchScrollingLogic.kt", i = {}, l = {55}, m = "userScroll$foundation", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f8916a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8918c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8916a = obj;
            this.f8918c |= Integer.MIN_VALUE;
            return n3.this.m(null, this);
        }
    }

    /* JADX INFO: compiled from: NonTouchScrollingLogic.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.NonTouchScrollingLogic$userScroll$2", f = "NonTouchScrollingLogic.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8919a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<m3, Continuation<? super Unit>, Object> f8921c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super m3, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8921c = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n3.this.new b(this.f8921c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8919a;
            if (i10 == 0) {
                ResultKt.n(obj);
                g5 g5VarD = n3.this.d();
                androidx.compose.foundation.z4 z4Var = androidx.compose.foundation.z4.UserInput;
                Function2<m3, Continuation<? super Unit>, Object> function2 = this.f8921c;
                this.f8919a = 1;
                if (g5VarD.B(z4Var, function2, this) == coroutineSingletons) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public n3(@qd.l g5 g5Var, @qd.l Function2<? super androidx.compose.ui.unit.d0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l androidx.compose.ui.unit.e eVar) {
        this.f8911a = g5Var;
        this.f8912b = function2;
        this.f8913c = eVar;
    }

    public final void a(@qd.l androidx.compose.ui.input.pointer.s sVar) {
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            listE.get(i10).a();
        }
    }

    @qd.l
    protected final androidx.compose.ui.unit.e b() {
        return this.f8913c;
    }

    @qd.l
    protected final Function2<androidx.compose.ui.unit.d0, Continuation<? super Unit>, Object> c() {
        return this.f8912b;
    }

    @qd.l
    protected final g5 d() {
        return this.f8911a;
    }

    @qd.l
    public final a1 e() {
        return this.f8915e;
    }

    public final boolean f(@qd.l androidx.compose.ui.input.pointer.s sVar) {
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (listE.get(i10).J()) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        return this.f8914d;
    }

    public abstract void h(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10);

    protected final void i(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f8913c = eVar;
    }

    public final void j(boolean z10) {
        this.f8914d = z10;
    }

    public abstract void k(@qd.l kotlinx.coroutines.r0 r0Var);

    public final void l(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f8913c = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(@qd.l Function2<? super m3, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f8918c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f8918c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f8916a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f8918c;
        if (i11 == 0) {
            ResultKt.n(obj);
            this.f8914d = true;
            b bVar = new b(function2, null);
            aVar.f8918c = 1;
            if (kotlinx.coroutines.m3.e(bVar, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
        }
        this.f8914d = false;
        return Unit.f107790a;
    }
}