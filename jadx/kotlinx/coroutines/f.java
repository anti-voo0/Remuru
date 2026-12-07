package kotlinx.coroutines;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Await.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a<\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u001e\u0010\u0003\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001\"\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a,\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0007H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a$\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0001\"\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a\u001a\u0010\u000f\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\n0\u0007H\u0086@¢\u0006\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"T", "", "Lkotlinx/coroutines/z0;", "deferreds", "", "b", "([Lkotlinx/coroutines/z0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/m2;", "jobs", "", "d", "([Lkotlinx/coroutines/m2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n37#2,2:122\n13346#3,2:124\n1863#4,2:126\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitKt\n*L\n36#1:122,2\n47#1:124,2\n58#1:126,2\n*E\n"})
public final class f {

    /* JADX INFO: compiled from: Await.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", i = {0}, l = {47}, m = "joinAll", n = {"$this$forEach$iv"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f109414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109415c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109416d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109417e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109416d = obj;
            this.f109417e |= Integer.MIN_VALUE;
            return f.d(null, this);
        }
    }

    /* JADX INFO: compiled from: Await.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", i = {}, l = {58}, m = "joinAll", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f109419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109420c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109419b = obj;
            this.f109420c |= Integer.MIN_VALUE;
            return f.c(null, this);
        }
    }

    @qd.m
    public static final <T> Object a(@qd.l Collection<? extends z0<? extends T>> collection, @qd.l Continuation<? super List<? extends T>> continuation) {
        return collection.isEmpty() ? EmptyList.f107855a : new e((z0[]) collection.toArray(new z0[0])).c(continuation);
    }

    @qd.m
    public static final <T> Object b(@qd.l z0<? extends T>[] z0VarArr, @qd.l Continuation<? super List<? extends T>> continuation) {
        return z0VarArr.length == 0 ? EmptyList.f107855a : new e(z0VarArr).c(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(@qd.l Collection<? extends m2> collection, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        b bVar;
        Iterator it;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f109420c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f109420c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f109419b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f109420c;
        if (i11 == 0) {
            ResultKt.n(obj);
            it = collection.iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) bVar.f109418a;
            ResultKt.n(obj);
        }
        while (it.hasNext()) {
            m2 m2Var = (m2) it.next();
            bVar.f109418a = it;
            bVar.f109420c = 1;
            if (m2Var.o0(bVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0050 -> B:19:0x0053). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(@qd.l m2[] m2VarArr, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        int i10;
        m2[] m2VarArr2;
        int length;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i11 = aVar.f109417e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f109417e = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f109416d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = aVar.f109417e;
        if (i12 == 0) {
            ResultKt.n(obj);
            i10 = 0;
            m2VarArr2 = m2VarArr;
            length = m2VarArr.length;
            if (i10 < length) {
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = aVar.f109415c;
            i10 = aVar.f109414b;
            m2[] m2VarArr3 = (m2[]) aVar.f109413a;
            ResultKt.n(obj);
            m2VarArr2 = m2VarArr3;
            i10++;
            if (i10 < length) {
                m2 m2Var = m2VarArr2[i10];
                aVar.f109413a = m2VarArr2;
                aVar.f109414b = i10;
                aVar.f109415c = length;
                aVar.f109417e = 1;
                if (m2Var.o0(aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i10++;
                if (i10 < length) {
                    return Unit.f107790a;
                }
            }
        }
    }
}