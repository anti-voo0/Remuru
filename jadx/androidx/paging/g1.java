package androidx.paging;

import androidx.paging.o1;
import androidx.paging.r2;
import androidx.paging.w3;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LegacyPageFetcher.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002,*BW\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010#J\r\u0010&\u001a\u00020\u0017¢\u0006\u0004\b&\u0010#J\r\u0010'\u001a\u00020\u0017¢\u0006\u0004\b'\u0010#J\r\u0010(\u001a\u00020\u0017¢\u0006\u0004\b(\u0010#J\r\u0010)\u001a\u00020\u0017¢\u0006\u0004\b)\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00105R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u00060;j\u0002`<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R(\u0010E\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b7\u0010A\u0012\u0004\b=\u0010#\u001a\u0004\b9\u0010B\"\u0004\bC\u0010DR\u0011\u0010I\u001a\u00020F8F¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006J"}, d2 = {"Landroidx/paging/g1;", "", "K", "V", "Lkotlinx/coroutines/r0;", "pagedListScope", "Landroidx/paging/r2$e;", "config", "Landroidx/paging/w3;", "source", "Lkotlinx/coroutines/m0;", "notifyDispatcher", "fetchDispatcher", "Landroidx/paging/g1$b;", "pageConsumer", "Landroidx/paging/g1$a;", "keyProvider", "<init>", "(Lkotlinx/coroutines/r0;Landroidx/paging/r2$e;Landroidx/paging/w3;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/g1$b;Landroidx/paging/g1$a;)V", "Landroidx/paging/r1;", "type", "Landroidx/paging/w3$a;", "params", "", "q", "(Landroidx/paging/r1;Landroidx/paging/w3$a;)V", "Landroidx/paging/w3$b$c;", "value", "n", "(Landroidx/paging/r1;Landroidx/paging/w3$b$c;)V", "", "throwable", "l", "(Landroidx/paging/r1;Ljava/lang/Throwable;)V", "m", "()V", "r", "p", "u", "t", "o", "e", "a", "Lkotlinx/coroutines/r0;", "b", "Landroidx/paging/r2$e;", "f", "()Landroidx/paging/r2$e;", "c", "Landroidx/paging/w3;", "j", "()Landroidx/paging/w3;", "d", "Lkotlinx/coroutines/m0;", "Landroidx/paging/g1$b;", "i", "()Landroidx/paging/g1$b;", "g", "Landroidx/paging/g1$a;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/paging/internal/AtomicBoolean;", "h", "Ljava/util/concurrent/atomic/AtomicBoolean;", "detached", "Landroidx/paging/r2$f;", "Landroidx/paging/r2$f;", "()Landroidx/paging/r2$f;", "s", "(Landroidx/paging/r2$f;)V", "loadStateManager", "", "k", "()Z", "isDetached", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLegacyPageFetcher.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyPageFetcher.jvmAndAndroid.kt\nandroidx/paging/LegacyPageFetcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class g1<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f60114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final r2.e f60115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final w3<K, V> f60116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.m0 f60117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.m0 f60118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final b<V> f60119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final a<K> f60120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final AtomicBoolean f60121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private r2.f f60122i;

    /* JADX INFO: compiled from: LegacyPageFetcher.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b`\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00018\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00018\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/paging/g1$a;", "", "K", "i", "()Ljava/lang/Object;", "prevKey", "f", "nextKey", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a<K> {
        @qd.m
        K f();

        @qd.m
        K i();
    }

    /* JADX INFO: compiled from: LegacyPageFetcher.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Landroidx/paging/g1$b;", "", "V", "Landroidx/paging/r1;", "type", "Landroidx/paging/w3$b$c;", "page", "", "c", "(Landroidx/paging/r1;Landroidx/paging/w3$b$c;)Z", "Landroidx/paging/o1;", "state", "", "f", "(Landroidx/paging/r1;Landroidx/paging/o1;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b<V> {
        boolean c(@qd.l r1 r1Var, @qd.l w3.b.c<?, V> cVar);

        void f(@qd.l r1 r1Var, @qd.l o1 o1Var);
    }

    /* JADX INFO: compiled from: LegacyPageFetcher.jvmAndAndroid.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60123a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r1.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f60123a = iArr;
        }
    }

    /* JADX INFO: compiled from: LegacyPageFetcher.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/paging/g1$d", "Landroidx/paging/r2$f;", "Landroidx/paging/r1;", "type", "Landroidx/paging/o1;", "state", "", "e", "(Landroidx/paging/r1;Landroidx/paging/o1;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends r2.f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g1<K, V> f60124d;

        d(g1<K, V> g1Var) {
            this.f60124d = g1Var;
        }

        @Override // androidx.paging.r2.f
        public void e(r1 type, o1 state) {
            Intrinsics.p(type, "type");
            Intrinsics.p(state, "state");
            this.f60124d.i().f(type, state);
        }
    }

    /* JADX INFO: compiled from: LegacyPageFetcher.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1", f = "LegacyPageFetcher.jvmAndAndroid.kt", i = {0}, l = {53}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g1<K, V> f60127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w3.a<K> f60128d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r1 f60129e;

        /* JADX INFO: compiled from: LegacyPageFetcher.jvmAndAndroid.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1$1", f = "LegacyPageFetcher.jvmAndAndroid.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60130a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ w3.b<K, V> f60131b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g1<K, V> f60132c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ r1 f60133d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(w3.b<K, V> bVar, g1<K, V> g1Var, r1 r1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60131b = bVar;
                this.f60132c = g1Var;
                this.f60133d = r1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f60131b, this.f60132c, this.f60133d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f60130a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                w3.b<K, V> bVar = this.f60131b;
                if (bVar instanceof w3.b.c) {
                    this.f60132c.n(this.f60133d, (w3.b.c) bVar);
                } else if (bVar instanceof w3.b.a) {
                    this.f60132c.l(this.f60133d, ((w3.b.a) bVar).i());
                } else {
                    if (!(bVar instanceof w3.b.C0541b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f60132c.m();
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(g1<K, V> g1Var, w3.a<K> aVar, r1 r1Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f60127c = g1Var;
            this.f60128d = aVar;
            this.f60129e = r1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f60127c, this.f60128d, this.f60129e, continuation);
            eVar.f60126b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.r0 r0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60125a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) this.f60126b;
                w3<K, V> w3VarJ = this.f60127c.j();
                w3.a<K> aVar = this.f60128d;
                this.f60126b = r0Var2;
                this.f60125a = 1;
                Object objJ = w3VarJ.j(aVar, this);
                if (objJ == coroutineSingletons) {
                    return coroutineSingletons;
                }
                r0Var = r0Var2;
                obj = objJ;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (kotlinx.coroutines.r0) this.f60126b;
                ResultKt.n(obj);
            }
            w3.b bVar = (w3.b) obj;
            if (this.f60127c.j().c()) {
                this.f60127c.e();
                return Unit.f107790a;
            }
            kotlinx.coroutines.k.f(r0Var, ((g1) this.f60127c).f60117d, null, new a(bVar, this.f60127c, this.f60129e, null), 2, null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public g1(@qd.l kotlinx.coroutines.r0 pagedListScope, @qd.l r2.e config, @qd.l w3<K, V> source, @qd.l kotlinx.coroutines.m0 notifyDispatcher, @qd.l kotlinx.coroutines.m0 fetchDispatcher, @qd.l b<V> pageConsumer, @qd.l a<K> keyProvider) {
        Intrinsics.p(pagedListScope, "pagedListScope");
        Intrinsics.p(config, "config");
        Intrinsics.p(source, "source");
        Intrinsics.p(notifyDispatcher, "notifyDispatcher");
        Intrinsics.p(fetchDispatcher, "fetchDispatcher");
        Intrinsics.p(pageConsumer, "pageConsumer");
        Intrinsics.p(keyProvider, "keyProvider");
        this.f60114a = pagedListScope;
        this.f60115b = config;
        this.f60116c = source;
        this.f60117d = notifyDispatcher;
        this.f60118e = fetchDispatcher;
        this.f60119f = pageConsumer;
        this.f60120g = keyProvider;
        this.f60121h = new AtomicBoolean(false);
        this.f60122i = new d(this);
    }

    public static /* synthetic */ void h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(r1 r1Var, Throwable th) {
        if (this.f60121h.get()) {
            return;
        }
        this.f60122i.i(r1Var, new o1.a(th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        this.f60116c.h();
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(r1 r1Var, w3.b.c<K, V> cVar) {
        o1.c cVar2;
        if (this.f60121h.get()) {
            return;
        }
        if (this.f60119f.c(r1Var, cVar)) {
            int i10 = c.f60123a[r1Var.ordinal()];
            if (i10 == 1) {
                r();
                return;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("Can only fetch more during append/prepend");
                }
                p();
                return;
            }
        }
        r2.f fVar = this.f60122i;
        if (cVar.o().isEmpty()) {
            o1.c.f60530b.getClass();
            cVar2 = o1.c.f60531c;
        } else {
            o1.c.f60530b.getClass();
            cVar2 = o1.c.f60532d;
        }
        fVar.i(r1Var, cVar2);
    }

    private final void p() {
        K kF = this.f60120g.f();
        if (kF == null) {
            n(r1.APPEND, w3.b.c.f60812f.a());
            return;
        }
        r2.f fVar = this.f60122i;
        r1 r1Var = r1.APPEND;
        fVar.i(r1Var, o1.b.f60529b);
        r2.e eVar = this.f60115b;
        q(r1Var, new w3.a.C0539a(kF, eVar.f60674a, eVar.f60676c));
    }

    private final void q(r1 r1Var, w3.a<K> aVar) {
        kotlinx.coroutines.k.f(this.f60114a, this.f60118e, null, new e(this, aVar, r1Var, null), 2, null);
    }

    private final void r() {
        K kI = this.f60120g.i();
        if (kI == null) {
            n(r1.PREPEND, w3.b.c.f60812f.a());
            return;
        }
        r2.f fVar = this.f60122i;
        r1 r1Var = r1.PREPEND;
        fVar.i(r1Var, o1.b.f60529b);
        r2.e eVar = this.f60115b;
        q(r1Var, new w3.a.c(kI, eVar.f60674a, eVar.f60676c));
    }

    public final void e() {
        this.f60121h.set(true);
    }

    @qd.l
    public final r2.e f() {
        return this.f60115b;
    }

    @qd.l
    public final r2.f g() {
        return this.f60122i;
    }

    @qd.l
    public final b<V> i() {
        return this.f60119f;
    }

    @qd.l
    public final w3<K, V> j() {
        return this.f60116c;
    }

    public final boolean k() {
        return this.f60121h.get();
    }

    public final void o() {
        if (this.f60122i.d() instanceof o1.a) {
            r();
        }
        if (this.f60122i.b() instanceof o1.a) {
            p();
        }
    }

    public final void s(@qd.l r2.f fVar) {
        Intrinsics.p(fVar, "<set-?>");
        this.f60122i = fVar;
    }

    public final void t() {
        o1 o1VarB = this.f60122i.b();
        if (!(o1VarB instanceof o1.c) || o1VarB.a()) {
            return;
        }
        p();
    }

    public final void u() {
        o1 o1VarD = this.f60122i.d();
        if (!(o1VarD instanceof o1.c) || o1VarD.a()) {
            return;
        }
        r();
    }
}