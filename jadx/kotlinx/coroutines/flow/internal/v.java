package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\"D\u0010\t\u001a,\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lkotlin/Function3;", "Lkotlinx/coroutines/flow/j;", "", "Lkotlin/coroutines/Continuation;", "", "a", "Lkotlin/jvm/functions/Function3;", "b", "()V", "emitFun", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function3<kotlinx.coroutines.flow.j<Object>, Object, Continuation<? super Unit>, Object> f109958a;

    /* JADX INFO: compiled from: SafeCollector.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function3<kotlinx.coroutines.flow.j<? super Object>, Object, Continuation<? super Unit>, Object>, SuspendFunction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f109959a = new a();

        a() {
            super(3, kotlinx.coroutines.flow.j.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object i(kotlinx.coroutines.flow.j<Object> jVar, Object obj, Continuation<? super Unit> continuation) {
            return jVar.emit(obj, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public Object r(kotlinx.coroutines.flow.j<? super Object> jVar, Object obj, Continuation<? super Unit> continuation) {
            return jVar.emit(obj, continuation);
        }
    }

    static {
        a aVar = a.f109959a;
        Intrinsics.n(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        TypeIntrinsics.q(aVar, 3);
        f109958a = aVar;
    }

    private static /* synthetic */ void b() {
    }
}