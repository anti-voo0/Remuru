package androidx.paging;

import androidx.annotation.c1;
import androidx.paging.d0;
import androidx.paging.w3;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LegacyPagingSource.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 %*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u0005:\u0001\u001eB#\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00152\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/paging/i1;", "", "Key", "Value", "Landroidx/paging/w3;", "Landroidx/paging/v;", "Lkotlin/coroutines/CoroutineContext;", "fetchContext", "Landroidx/paging/d0;", "dataSource", "<init>", "(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d0;)V", "Landroidx/paging/w3$a;", "params", "", "p", "(Landroidx/paging/w3$a;)I", "pageSize", "", "a", "(I)V", "Landroidx/paging/w3$b;", "j", "(Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/y3;", "state", "g", "(Landroidx/paging/y3;)Ljava/lang/Object;", "b", "Lkotlin/coroutines/CoroutineContext;", "c", "Landroidx/paging/d0;", "o", "()Landroidx/paging/d0;", "d", "I", "", "e", "()Z", "jumpingSupported", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nLegacyPagingSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyPagingSource.jvmAndAndroid.kt\nandroidx/paging/LegacyPagingSource\n+ 2 PagingState.kt\nandroidx/paging/PagingState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n257#2,8:143\n1#3:151\n*S KotlinDebug\n*F\n+ 1 LegacyPagingSource.jvmAndAndroid.kt\nandroidx/paging/LegacyPagingSource\n*L\n122#1:143,8\n*E\n"})
public final class i1<Key, Value> extends w3<Key, Value> implements v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final c f60195e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f60196f = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f60197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final d0<Key, Value> f60198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f60199d;

    /* JADX INFO: compiled from: LegacyPagingSource.jvmAndAndroid.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a implements d0.d, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i1<Key, Value> f60200a;

        a(i1<Key, Value> i1Var) {
            this.f60200a = i1Var;
        }

        @Override // androidx.paging.d0.d
        public final void a() {
            this.f60200a.h();
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof d0.d) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(0, this.f60200a, i1.class, "invalidate", "invalidate()V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: compiled from: LegacyPagingSource.jvmAndAndroid.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class b implements d0.d, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i1<Key, Value> f60201a;

        b(i1<Key, Value> i1Var) {
            this.f60201a = i1Var;
        }

        @Override // androidx.paging.d0.d
        public final void a() {
            this.f60201a.h();
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof d0.d) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(0, this.f60201a, i1.class, "invalidate", "invalidate()V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: compiled from: LegacyPagingSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/paging/i1$c;", "", "<init>", "()V", "", "PAGE_SIZE_NOT_SET", "I", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c {
        private c() {
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LegacyPagingSource.jvmAndAndroid.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60202a;

        static {
            int[] iArr = new int[d0.e.values().length];
            try {
                iArr[d0.e.POSITIONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.e.PAGE_KEYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.e.ITEM_KEYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60202a = iArr;
        }
    }

    /* JADX INFO: compiled from: LegacyPagingSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Key", "Value", "Lkotlinx/coroutines/r0;", "Landroidx/paging/w3$b$c;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/paging/w3$b$c;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.LegacyPagingSource$load$2", f = "LegacyPagingSource.jvmAndAndroid.kt", i = {}, l = {org.objectweb.asm.w.P1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super w3.b.c<Key, Value>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i1<Key, Value> f60204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d0.f<Key> f60205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w3.a<Key> f60206d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(i1<Key, Value> i1Var, d0.f<Key> fVar, w3.a<Key> aVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f60204b = i1Var;
            this.f60205c = fVar;
            this.f60206d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f60204b, this.f60205c, this.f60206d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60203a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d0<Key, Value> d0VarO = this.f60204b.o();
                d0.f<Key> fVar = this.f60205c;
                this.f60203a = 1;
                obj = d0VarO.p(fVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            w3.a<Key> aVar = this.f60206d;
            d0.a aVar2 = (d0.a) obj;
            List<Value> list = aVar2.f59873a;
            return new w3.b.c(list, (list.isEmpty() && (aVar instanceof w3.a.c)) ? null : aVar2.d(), (aVar2.f59873a.isEmpty() && (aVar instanceof w3.a.C0539a)) ? null : aVar2.c(), aVar2.b(), aVar2.a());
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super w3.b.c<Key, Value>> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public i1(@qd.l CoroutineContext fetchContext, @qd.l d0<Key, Value> dataSource) {
        Intrinsics.p(fetchContext, "fetchContext");
        Intrinsics.p(dataSource, "dataSource");
        this.f60197b = fetchContext;
        this.f60198c = dataSource;
        this.f60199d = Integer.MIN_VALUE;
        dataSource.f(new a(this));
        k(new Function0() { // from class: androidx.paging.h1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return i1.n(this.f60183a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(i1 i1Var) {
        i1Var.f60198c.x(new b(i1Var));
        i1Var.f60198c.k();
        return Unit.f107790a;
    }

    private final int p(w3.a<Key> aVar) {
        if (aVar instanceof w3.a.d) {
            w3.a.d dVar = (w3.a.d) aVar;
            if (dVar.b() % 3 == 0) {
                return dVar.b() / 3;
            }
        }
        return aVar.b();
    }

    @Override // androidx.paging.v
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void a(int i10) {
        int i11 = this.f60199d;
        if (i11 != Integer.MIN_VALUE && i10 != i11) {
            throw new IllegalStateException(androidx.collection.j0.a(new StringBuilder("Page size is already set to "), this.f60199d, org.apache.commons.io.j.f116242a).toString());
        }
        this.f60199d = i10;
    }

    @Override // androidx.paging.w3
    public boolean e() {
        return this.f60198c.j() == d0.e.POSITIONAL;
    }

    @Override // androidx.paging.w3
    @qd.m
    public Key g(@qd.l y3<Key, Value> state) {
        Key keyW;
        Value valueD;
        Intrinsics.p(state, "state");
        int i10 = d.f60202a[this.f60198c.j().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return null;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Integer numG = state.g();
            if (numG == null || (valueD = state.d(numG.intValue())) == null) {
                return null;
            }
            return this.f60198c.h(valueD);
        }
        Integer numG2 = state.g();
        if (numG2 == null) {
            return null;
        }
        int iIntValue = numG2.intValue();
        int size = iIntValue - ((y3) state).f60856d;
        for (int i11 = 0; i11 < CollectionsKt.L(state.i()) && size > CollectionsKt.L(state.i().get(i11).o()); i11++) {
            size -= state.i().get(i11).o().size();
        }
        w3.b.c<Key, Value> cVarE = state.e(iIntValue);
        if (cVarE == null || (keyW = cVarE.w()) == null) {
            keyW = (Key) 0;
        }
        return (Key) Integer.valueOf(keyW.intValue() + size);
    }

    @Override // androidx.paging.w3
    @qd.m
    public Object j(@qd.l w3.a<Key> aVar, @qd.l Continuation<? super w3.b<Key, Value>> continuation) {
        r1 r1Var;
        if (aVar instanceof w3.a.d) {
            r1Var = r1.REFRESH;
        } else if (aVar instanceof w3.a.C0539a) {
            r1Var = r1.APPEND;
        } else {
            if (!(aVar instanceof w3.a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            r1Var = r1.PREPEND;
        }
        r1 r1Var2 = r1Var;
        if (this.f60199d == Integer.MIN_VALUE) {
            System.out.println((Object) "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould've been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106");
            this.f60199d = p(aVar);
        }
        return kotlinx.coroutines.i.h(this.f60197b, new e(this, new d0.f(r1Var2, aVar.a(), aVar.b(), aVar.c(), this.f60199d), aVar, null), continuation);
    }

    @qd.l
    public final d0<Key, Value> o() {
        return this.f60198c;
    }
}