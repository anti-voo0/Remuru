package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.bc;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.y;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lkotlinx/coroutines/flow/w0;", "Lkotlinx/coroutines/flow/s0;", "", "stopTimeout", "replayExpiration", "<init>", "(JJ)V", "Lkotlinx/coroutines/flow/x0;", "", "subscriptionCount", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/q0;", "a", "(Lkotlinx/coroutines/flow/x0;)Lkotlinx/coroutines/flow/i;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "J", "c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharingStarted.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharingStarted.kt\nkotlinx/coroutines/flow/StartedWhileSubscribed\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
final class w0 implements s0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f110227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f110228c;

    /* JADX INFO: compiled from: SharingStarted.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0015\u0010\u0006\u001a\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lkotlinx/coroutines/flow/j;", "Lkotlinx/coroutines/flow/q0;", "", "Lkotlin/ParameterName;", "name", "value", "count", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;I)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", i = {1, 2, 3}, l = {org.objectweb.asm.w.f117681i3, 176, org.objectweb.asm.w.f117701m3, org.objectweb.asm.w.f117706n3, org.objectweb.asm.w.f117716p3}, m = "invokeSuspend", n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, s = {"L$0", "L$0", "L$0"})
    static final class a extends SuspendLambda implements Function3<j<? super q0>, Integer, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f110229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f110230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ int f110231c;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0097, code lost:
        
            if (r1.emit(r10, r9) != r0) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x008c A[PHI: r1
          0x008c: PHI (r1v5 kotlinx.coroutines.flow.j) = (r1v3 kotlinx.coroutines.flow.j), (r1v4 kotlinx.coroutines.flow.j), (r1v11 kotlinx.coroutines.flow.j) binds: [B:25:0x006c, B:30:0x0089, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            j jVar;
            long j10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f110229a;
            if (i10 == 0) {
                ResultKt.n(obj);
                jVar = (j) this.f110230b;
                if (this.f110231c > 0) {
                    q0 q0Var = q0.START;
                    this.f110229a = 1;
                } else {
                    long j11 = w0.this.f110227b;
                    this.f110230b = jVar;
                    this.f110229a = 2;
                    if (kotlinx.coroutines.c1.b(j11, this) != coroutineSingletons) {
                        if (w0.this.f110228c <= 0) {
                        }
                    }
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    jVar = (j) this.f110230b;
                    ResultKt.n(obj);
                    if (w0.this.f110228c <= 0) {
                        q0 q0Var2 = q0.STOP;
                        this.f110230b = jVar;
                        this.f110229a = 3;
                        if (jVar.emit(q0Var2, this) != coroutineSingletons) {
                            j10 = w0.this.f110228c;
                            this.f110230b = jVar;
                            this.f110229a = 4;
                            if (kotlinx.coroutines.c1.b(j10, this) != coroutineSingletons) {
                            }
                        }
                    }
                    return coroutineSingletons;
                }
                if (i10 == 3) {
                    jVar = (j) this.f110230b;
                    ResultKt.n(obj);
                    j10 = w0.this.f110228c;
                    this.f110230b = jVar;
                    this.f110229a = 4;
                    if (kotlinx.coroutines.c1.b(j10, this) != coroutineSingletons) {
                        q0 q0Var3 = q0.STOP_AND_RESET_REPLAY_CACHE;
                        this.f110230b = null;
                        this.f110229a = 5;
                    }
                    return coroutineSingletons;
                }
                if (i10 == 4) {
                    jVar = (j) this.f110230b;
                    ResultKt.n(obj);
                    q0 q0Var32 = q0.STOP_AND_RESET_REPLAY_CACHE;
                    this.f110230b = null;
                    this.f110229a = 5;
                } else if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        public final Object j(j<? super q0> jVar, int i10, Continuation<? super Unit> continuation) {
            a aVar = w0.this.new a(continuation);
            aVar.f110230b = jVar;
            aVar.f110231c = i10;
            return aVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(j<? super q0> jVar, Integer num, Continuation<? super Unit> continuation) {
            return j(jVar, num.intValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: SharingStarted.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/q0;", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/q0;)Z"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<q0, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f110233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f110234b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f110234b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f110233a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Boolean.valueOf(((q0) this.f110234b) != q0.START);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(q0 q0Var, Continuation<? super Boolean> continuation) {
            return ((b) create(q0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public w0(long j10, long j11) {
        this.f110227b = j10;
        this.f110228c = j11;
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.compose.ui.input.pointer.v.a("stopTimeout(", j10, " ms) cannot be negative").toString());
        }
        if (j11 < 0) {
            throw new IllegalArgumentException(androidx.compose.ui.input.pointer.v.a("replayExpiration(", j11, " ms) cannot be negative").toString());
        }
    }

    @Override // kotlinx.coroutines.flow.s0
    @qd.l
    public i<q0> a(@qd.l x0<Integer> x0Var) {
        return v.e(new y.e(z.n(x0Var, new a(null)), new b(2, null)));
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return this.f110227b == w0Var.f110227b && this.f110228c == w0Var.f110228c;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return Long.hashCode(this.f110228c) + (Long.hashCode(this.f110227b) * 31);
    }

    @qd.l
    public String toString() {
        ListBuilder listBuilder = new ListBuilder(2);
        if (this.f110227b > 0) {
            listBuilder.add("stopTimeout=" + this.f110227b + "ms");
        }
        if (this.f110228c < Long.MAX_VALUE) {
            listBuilder.add("replayExpiration=" + this.f110228c + "ms");
        }
        return bc.a(new StringBuilder("SharingStarted.WhileSubscribed("), CollectionsKt.r3(CollectionsKt.b(listBuilder), null, null, null, 0, null, null, 63, null), ')');
    }
}