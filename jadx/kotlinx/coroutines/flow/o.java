package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Collection.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\u001a6\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086@¢\u0006\u0004\b\t\u0010\n\u001a:\u0010\r\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\f*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u000b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00028\u0001H\u0086@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "", "destination", "", "b", "(Lkotlinx/coroutines/flow/i;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "d", "(Lkotlinx/coroutines/flow/i;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "C", "a", "(Lkotlinx/coroutines/flow/i;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class o {

    /* JADX INFO: compiled from: Collection.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__CollectionKt", f = "Collection.kt", i = {0}, l = {22}, m = "toCollection", n = {"destination"}, s = {"L$0"})
    static final class a<T, C extends Collection<? super T>> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f110081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f110082c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110081b = obj;
            this.f110082c |= Integer.MIN_VALUE;
            return o.a(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Collection.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b<T> implements j {

        /* JADX INFO: Incorrect field signature: TC; */
        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Collection f110083a;

        /* JADX WARN: Incorrect types in method signature: (TC;)V */
        b(Collection collection) {
            this.f110083a = collection;
        }

        @Override // kotlinx.coroutines.flow.j
        public final Object emit(T t10, Continuation<? super Unit> continuation) {
            this.f110083a.add(t10);
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T, C extends Collection<? super T>> Object a(@qd.l i<? extends T> iVar, @qd.l C c10, @qd.l Continuation<? super C> continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f110082c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f110082c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f110081b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f110082c;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Collection collection = (Collection) aVar.f110080a;
            ResultKt.n(obj);
            return collection;
        }
        ResultKt.n(obj);
        j<? super Object> bVar = new b<>(c10);
        aVar.f110080a = c10;
        aVar.f110082c = 1;
        return iVar.collect(bVar, aVar) == coroutineSingletons ? coroutineSingletons : c10;
    }

    @qd.m
    public static final <T> Object b(@qd.l i<? extends T> iVar, @qd.l List<T> list, @qd.l Continuation<? super List<? extends T>> continuation) {
        return a(iVar, list, continuation);
    }

    public static Object c(i iVar, List list, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = new ArrayList();
        }
        return a(iVar, list, continuation);
    }

    @qd.m
    public static final <T> Object d(@qd.l i<? extends T> iVar, @qd.l Set<T> set, @qd.l Continuation<? super Set<? extends T>> continuation) {
        return a(iVar, set, continuation);
    }

    public static Object e(i iVar, Set set, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            set = new LinkedHashSet();
        }
        return a(iVar, set, continuation);
    }
}