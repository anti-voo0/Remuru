package androidx.paging;

import androidx.paging.b2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CachedPageEventFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005H\u0086@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00050\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/paging/l0;", "", "T", "<init>", "()V", "Lkotlin/collections/IndexedValue;", "Landroidx/paging/b2;", "event", "", "c", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/b2$b;", "a", "()Landroidx/paging/b2$b;", "Landroidx/paging/m0;", "Landroidx/paging/m0;", "list", "Lkotlinx/coroutines/sync/a;", "Lkotlinx/coroutines/sync/a;", "lock", "", "I", "maxEventIndex", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCachedPageEventFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/FlattenedPageController\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,268:1\n116#2,11:269\n116#2,8:280\n125#2,2:293\n1573#3:288\n1604#3,4:289\n*S KotlinDebug\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/FlattenedPageController\n*L\n124#1:269,11\n132#1:280,8\n132#1:293,2\n136#1:288\n136#1:289,4\n*E\n"})
final class l0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m0<T> f60291a = new m0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f60292b = kotlinx.coroutines.sync.g.b(false, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60293c = -1;

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", i = {0}, l = {274}, m = "getStateAsEvents", n = {"$this$withLock_u24default$iv"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f60295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l0<T> f60296c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f60297d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l0<T> l0Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f60296c = l0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f60295b = obj;
            this.f60297d |= Integer.MIN_VALUE;
            return this.f60296c.b(this);
        }
    }

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", i = {0, 0}, l = {274}, m = "record", n = {"event", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f60300c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l0<T> f60301d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f60302e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l0<T> l0Var, Continuation<? super b> continuation) {
            super(continuation);
            this.f60301d = l0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f60300c = obj;
            this.f60302e |= Integer.MIN_VALUE;
            return this.f60301d.c(null, this);
        }
    }

    @qd.m
    public final b2.b<T> a() {
        b2 b2Var = (b2) CollectionsKt.L2(this.f60291a.b());
        if (b2Var != null && (b2Var instanceof b2.b)) {
            b2.b<T> bVar = (b2.b) b2Var;
            if (bVar.o() == r1.REFRESH) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@qd.l Continuation<? super List<? extends IndexedValue<? extends b2<T>>>> continuation) {
        a aVar;
        kotlinx.coroutines.sync.a aVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f60297d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f60297d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        }
        Object obj = aVar.f60295b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f60297d;
        if (i11 == 0) {
            ResultKt.n(obj);
            kotlinx.coroutines.sync.a aVar3 = this.f60292b;
            aVar.f60294a = aVar3;
            aVar.f60297d = 1;
            if (aVar3.h(null, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar2 = aVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar2 = (kotlinx.coroutines.sync.a) aVar.f60294a;
            ResultKt.n(obj);
        }
        try {
            List<b2<T>> listB = this.f60291a.b();
            int size = (this.f60293c - listB.size()) + 1;
            List<b2<T>> list = listB;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
            int i12 = 0;
            for (T t10 : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.b0();
                    throw null;
                }
                arrayList.add(new IndexedValue(i12 + size, (b2) t10));
                i12 = i13;
            }
            aVar2.i(null);
            return arrayList;
        } catch (Throwable th) {
            aVar2.i(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(@qd.l IndexedValue<? extends b2<T>> indexedValue, @qd.l Continuation<? super Unit> continuation) {
        b bVar;
        kotlinx.coroutines.sync.a aVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f60302e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f60302e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        }
        Object obj = bVar.f60300c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f60302e;
        if (i11 == 0) {
            ResultKt.n(obj);
            aVar = this.f60292b;
            bVar.f60298a = indexedValue;
            bVar.f60299b = aVar;
            bVar.f60302e = 1;
            if (aVar.h(null, bVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) bVar.f60299b;
            IndexedValue<? extends b2<T>> indexedValue2 = (IndexedValue) bVar.f60298a;
            ResultKt.n(obj);
            aVar = aVar2;
            indexedValue = indexedValue2;
        }
        try {
            this.f60293c = indexedValue.e();
            this.f60291a.a(indexedValue.f());
            return Unit.f107790a;
        } finally {
            aVar.i(null);
        }
    }
}