package kotlinx.coroutines.flow;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/flow/v0;", "Lkotlinx/coroutines/flow/s0;", "<init>", "()V", "Lkotlinx/coroutines/flow/x0;", "", "subscriptionCount", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/q0;", "a", "(Lkotlinx/coroutines/flow/x0;)Lkotlinx/coroutines/flow/i;", "", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class v0 implements s0 {

    /* JADX INFO: compiled from: SharingStarted.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/j;", "Lkotlinx/coroutines/flow/q0;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", i = {}, l = {org.objectweb.asm.w.L2}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<j<? super q0>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f110169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f110170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x0<Integer> f110171c;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.v0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SharingStarted.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C1193a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.BooleanRef f110172a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j<q0> f110173b;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.v0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SharingStarted.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", i = {}, l = {org.objectweb.asm.w.O2}, m = "emit", n = {}, s = {})
            static final class C1194a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f110174a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C1193a<T> f110175b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f110176c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C1194a(C1193a<? super T> c1193a, Continuation<? super C1194a> continuation) {
                    super(continuation);
                    this.f110175b = c1193a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f110174a = obj;
                    this.f110176c |= Integer.MIN_VALUE;
                    return this.f110175b.a(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C1193a(Ref.BooleanRef booleanRef, j<? super q0> jVar) {
                this.f110172a = booleanRef;
                this.f110173b = jVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object a(int i10, Continuation<? super Unit> continuation) throws Throwable {
                C1194a c1194a;
                if (continuation instanceof C1194a) {
                    c1194a = (C1194a) continuation;
                    int i11 = c1194a.f110176c;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c1194a.f110176c = i11 - Integer.MIN_VALUE;
                    } else {
                        c1194a = new C1194a(this, continuation);
                    }
                }
                Object obj = c1194a.f110174a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i12 = c1194a.f110176c;
                if (i12 == 0) {
                    ResultKt.n(obj);
                    if (i10 > 0) {
                        Ref.BooleanRef booleanRef = this.f110172a;
                        if (!booleanRef.f108329a) {
                            booleanRef.f108329a = true;
                            j<q0> jVar = this.f110173b;
                            q0 q0Var = q0.START;
                            c1194a.f110176c = 1;
                            if (jVar.emit(q0Var, c1194a) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    }
                    return Unit.f107790a;
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }

            @Override // kotlinx.coroutines.flow.j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x0<Integer> x0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f110171c = x0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f110171c, continuation);
            aVar.f110170b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f110169a;
            if (i10 == 0) {
                ResultKt.n(obj);
                j jVar = (j) this.f110170b;
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                x0<Integer> x0Var = this.f110171c;
                C1193a c1193a = new C1193a(booleanRef, jVar);
                this.f110169a = 1;
                if (x0Var.collect(c1193a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j<? super q0> jVar, Continuation<? super Unit> continuation) {
            return ((a) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @Override // kotlinx.coroutines.flow.s0
    @qd.l
    public i<q0> a(@qd.l x0<Integer> x0Var) {
        return new l0(new a(x0Var, null));
    }

    @qd.l
    public String toString() {
        return "SharingStarted.Lazily";
    }
}