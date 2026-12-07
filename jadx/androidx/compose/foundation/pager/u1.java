package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.l5;
import androidx.compose.foundation.gestures.y2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u000b\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/pager/u1;", "Landroidx/compose/foundation/gestures/y2;", "Landroidx/compose/foundation/gestures/l5;", "originalFlingBehavior", "Landroidx/compose/foundation/pager/o1;", "pagerState", "<init>", "(Landroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/pager/o1;)V", "Landroidx/compose/foundation/gestures/d4;", "", "initialVelocity", "a", "(Landroidx/compose/foundation/gestures/d4;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/l5;", "f", "()Landroidx/compose/foundation/gestures/l5;", "b", "Landroidx/compose/foundation/pager/o1;", "g", "()Landroidx/compose/foundation/pager/o1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerWrapperFlingBehavior\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,513:1\n1#2:514\n*E\n"})
final class u1 implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l5 f12618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final o1 f12619b;

    /* JADX INFO: compiled from: LazyLayoutPager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", f = "LazyLayoutPager.kt", i = {}, l = {488}, m = "performFling", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f12620a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12622c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f12620a = obj;
            this.f12622c |= Integer.MIN_VALUE;
            return u1.this.a(null, 0.0f, this);
        }
    }

    public u1(@qd.l l5 l5Var, @qd.l o1 o1Var) {
        this.f12618a = l5Var;
        this.f12619b = o1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(u1 u1Var, d4 d4Var, float f10) {
        u1Var.f12619b.Z0(d4Var, u1Var.f12619b.L() + MathKt.L0(u1Var.f12619b.f0() != 0 ? f10 / u1Var.f12619b.f0() : 0.0f));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.y2
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@qd.l final d4 d4Var, float f10, @qd.l Continuation<? super Float> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f12622c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f12622c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objB = aVar.f12620a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f12622c;
        if (i11 == 0) {
            ResultKt.n(objB);
            l5 l5Var = this.f12618a;
            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.pager.t1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return u1.h(this.f12609a, d4Var, ((Float) obj).floatValue());
                }
            };
            aVar.f12622c = 1;
            objB = l5Var.b(d4Var, f10, function1, aVar);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objB);
        }
        float fFloatValue = ((Number) objB).floatValue();
        if (this.f12619b.M() != 0.0f && Math.abs(this.f12619b.M()) < 0.001d) {
            o1 o1Var = this.f12619b;
            o1.C0(o1Var, o1Var.L(), 0.0f, 2, null);
        } else {
            Boxing.e(this.f12619b.M());
        }
        return new Float(fFloatValue);
    }

    @qd.l
    public final l5 f() {
        return this.f12618a;
    }

    @qd.l
    public final o1 g() {
        return this.f12619b;
    }
}