package androidx.room.paging;

import androidx.paging.w3;
import androidx.room.h2;
import androidx.room.s0;
import androidx.room.u1;
import androidx.room.u2;
import androidx.room.v2;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.k;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: LimitOffsetPagingSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 6*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u001bBU\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012.\u0010\r\u001a*\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0015\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0086@¢\u0006\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR<\u0010\r\u001a*\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010,\u001a\u00060&j\u0002`'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u00101\u001a\u00060-j\u0002`.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Landroidx/room/paging/b;", "", "Value", "", "", "tables", "Landroidx/room/paging/f;", "pagingSource", "Lkotlin/Function3;", "Landroidx/room/h2;", "", "Lkotlin/coroutines/Continuation;", "", "convertRows", "<init>", "([Ljava/lang/String;Landroidx/room/paging/f;Lkotlin/jvm/functions/Function3;)V", "Landroidx/paging/w3$a;", "params", "Landroidx/paging/w3$b;", "m", "(Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tempCount", "o", "(Landroidx/paging/w3$a;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "a", "[Ljava/lang/String;", "b", "Landroidx/room/paging/f;", "c", "Lkotlin/jvm/functions/Function3;", "Landroidx/room/u1;", "d", "Landroidx/room/u1;", "db", "e", "Landroidx/room/h2;", "sourceQuery", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/room/concurrent/AtomicInt;", "f", "Ljava/util/concurrent/atomic/AtomicInteger;", "l", "()Ljava/util/concurrent/atomic/AtomicInteger;", "itemCount", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "g", "Ljava/util/concurrent/atomic/AtomicBoolean;", "refreshComplete", "Lkotlinx/coroutines/m2;", "h", "Lkotlinx/coroutines/m2;", "invalidationFlowJob", "i", "room-paging"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLimitOffsetPagingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitOffsetPagingSource.kt\nandroidx/room/paging/CommonLimitOffsetImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1#2:176\n*E\n"})
public final class b<Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final String[] f62515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final androidx.room.paging.f<Value> f62516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Function3<h2, Integer, Continuation<? super List<? extends Value>>, Object> f62517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final u1 f62518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final h2 f62519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final AtomicInteger f62520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final AtomicBoolean f62521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m
    private m2 f62522h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @l
    public static final String f62514k = "https://issuetracker.google.com/issues/new?component=413107&template=1096568";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    public static final C0584b f62512i = new C0584b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private static final w3.b.C0541b<Object, Object> f62513j = new w3.b.C0541b<>(null);

    /* JADX INFO: compiled from: LimitOffsetPagingSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl$1", f = "LimitOffsetPagingSource.kt", i = {}, l = {w.f117749w1}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<Value> f62524b;

        /* JADX INFO: renamed from: androidx.room.paging.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LimitOffsetPagingSource.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0583a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b<Value> f62525a;

            C0583a(b<Value> bVar) {
                this.f62525a = bVar;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Set<String> set, Continuation<? super Unit> continuation) {
                if (((b) this.f62525a).f62516b.c()) {
                    throw new CancellationException("PagingSource is invalid");
                }
                if (((b) this.f62525a).f62521g.get()) {
                    ((b) this.f62525a).f62516b.h();
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<Value> bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f62524b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f62524b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62523a;
            if (i10 == 0) {
                ResultKt.n(obj);
                s0 s0VarY = ((b) this.f62524b).f62518d.y();
                String[] strArr = ((b) this.f62524b).f62515a;
                i<Set<String>> iVarO = s0VarY.o((String[]) Arrays.copyOf(strArr, strArr.length), false);
                C0583a c0583a = new C0583a(this.f62524b);
                this.f62523a = 1;
                if (iVarO.collect(c0583a, this) == coroutineSingletons) {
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
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: renamed from: androidx.room.paging.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LimitOffsetPagingSource.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/room/paging/b$b;", "", "<init>", "()V", "Landroidx/paging/w3$b$b;", "INVALID", "Landroidx/paging/w3$b$b;", "a", "()Landroidx/paging/w3$b$b;", "", "BUG_LINK", "Ljava/lang/String;", "room-paging"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0584b {
        private C0584b() {
        }

        @l
        public final w3.b.C0541b<Object, Object> a() {
            return b.f62513j;
        }

        public C0584b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LimitOffsetPagingSource.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Lkotlinx/coroutines/r0;", "Landroidx/paging/w3$b;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/paging/w3$b;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl$initialLoad$2", f = "LimitOffsetPagingSource.kt", i = {}, l = {w.f117690k2}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<r0, Continuation<? super w3.b<Integer, Value>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<Value> f62527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w3.a<Integer> f62528c;

        /* JADX INFO: compiled from: LimitOffsetPagingSource.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Value", "Landroidx/room/v2;", "connection", "Landroidx/paging/w3$b;", "", "<anonymous>", "(Landroidx/room/v2;)Landroidx/paging/w3$b;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl$initialLoad$2$1", f = "LimitOffsetPagingSource.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<v2, Continuation<? super w3.b<Integer, Value>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62529a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f62530b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b<Value> f62531c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ w3.a<Integer> f62532d;

            /* JADX INFO: renamed from: androidx.room.paging.b$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LimitOffsetPagingSource.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Landroidx/room/u2;", "Landroidx/paging/w3$b;", "", "<anonymous>", "(Landroidx/room/u2;)Landroidx/paging/w3$b;"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl$initialLoad$2$1$1", f = "LimitOffsetPagingSource.kt", i = {}, l = {127, 129}, m = "invokeSuspend", n = {}, s = {})
            static final class C0585a extends SuspendLambda implements Function2<u2<w3.b<Integer, Value>>, Continuation<? super w3.b<Integer, Value>>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f62533a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ b<Value> f62534b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ w3.a<Integer> f62535c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0585a(b<Value> bVar, w3.a<Integer> aVar, Continuation<? super C0585a> continuation) {
                    super(2, continuation);
                    this.f62534b = bVar;
                    this.f62535c = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0585a(this.f62534b, this.f62535c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f62533a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        h2 h2Var = ((b) this.f62534b).f62519e;
                        u1 u1Var = ((b) this.f62534b).f62518d;
                        this.f62533a = 1;
                        obj = androidx.room.paging.util.a.i(h2Var, u1Var, this);
                        if (obj != coroutineSingletons) {
                        }
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        return obj;
                    }
                    ResultKt.n(obj);
                    int iIntValue = ((Number) obj).intValue();
                    this.f62534b.l().set(iIntValue);
                    w3.a<Integer> aVar = this.f62535c;
                    h2 h2Var2 = ((b) this.f62534b).f62519e;
                    Function3 function3 = ((b) this.f62534b).f62517c;
                    this.f62533a = 2;
                    Object objF = androidx.room.paging.util.a.f(aVar, h2Var2, iIntValue, function3, this);
                    return objF == coroutineSingletons ? coroutineSingletons : objF;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(u2<w3.b<Integer, Value>> u2Var, Continuation<? super w3.b<Integer, Value>> continuation) {
                    return ((C0585a) create(u2Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b<Value> bVar, w3.a<Integer> aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62531c = bVar;
                this.f62532d = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f62531c, this.f62532d, continuation);
                aVar.f62530b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f62529a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                v2 v2Var = (v2) this.f62530b;
                v2.a aVar = v2.a.DEFERRED;
                C0585a c0585a = new C0585a(this.f62531c, this.f62532d, null);
                this.f62529a = 1;
                Object objD = v2Var.d(aVar, c0585a, this);
                return objD == coroutineSingletons ? coroutineSingletons : objD;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(v2 v2Var, Continuation<? super w3.b<Integer, Value>> continuation) {
                return ((a) create(v2Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b<Value> bVar, w3.a<Integer> aVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f62527b = bVar;
            this.f62528c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f62527b, this.f62528c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62526a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            u1 u1Var = ((b) this.f62527b).f62518d;
            a aVar = new a(this.f62527b, this.f62528c, null);
            this.f62526a = 1;
            Object objQ0 = u1Var.q0(true, aVar, this);
            return objQ0 == coroutineSingletons ? coroutineSingletons : objQ0;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super w3.b<Integer, Value>> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LimitOffsetPagingSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl", f = "LimitOffsetPagingSource.kt", i = {}, l = {102, 104}, m = "load", n = {}, s = {})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f62536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<Value> f62537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f62538c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(b<Value> bVar, Continuation<? super d> continuation) {
            super(continuation);
            this.f62537b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f62536a = obj;
            this.f62538c |= Integer.MIN_VALUE;
            return this.f62537b.n(null, this);
        }
    }

    /* JADX INFO: compiled from: LimitOffsetPagingSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl", f = "LimitOffsetPagingSource.kt", i = {1}, l = {w.F2, 153}, m = "nonInitialLoad", n = {"loadResult"}, s = {"L$0"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b<Value> f62541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62542d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b<Value> bVar, Continuation<? super e> continuation) {
            super(continuation);
            this.f62541c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f62540b = obj;
            this.f62542d |= Integer.MIN_VALUE;
            return this.f62541c.o(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: LimitOffsetPagingSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl$nonInitialLoad$2", f = "LimitOffsetPagingSource.kt", i = {}, l = {w.O2}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<Value> f62544b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(b<Value> bVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f62544b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f62544b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62543a;
            if (i10 == 0) {
                ResultKt.n(obj);
                s0 s0VarY = ((b) this.f62544b).f62518d.y();
                String[] strArr = ((b) this.f62544b).f62515a;
                String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
                this.f62543a = 1;
                obj = s0VarY.D(strArr2, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                ((b) this.f62544b).f62516b.h();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@l String[] tables, @l androidx.room.paging.f<Value> pagingSource, @l Function3<? super h2, ? super Integer, ? super Continuation<? super List<? extends Value>>, ? extends Object> convertRows) {
        Intrinsics.p(tables, "tables");
        Intrinsics.p(pagingSource, "pagingSource");
        Intrinsics.p(convertRows, "convertRows");
        this.f62515a = tables;
        this.f62516b = pagingSource;
        this.f62517c = convertRows;
        u1 u1VarR = pagingSource.r();
        this.f62518d = u1VarR;
        this.f62519e = pagingSource.u();
        this.f62520f = new AtomicInteger(-1);
        this.f62521g = new AtomicBoolean(false);
        this.f62522h = k.f(u1VarR.w(), null, null, new a(this, null), 3, null);
        pagingSource.k(new Function0() { // from class: androidx.room.paging.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b.b(this.f62511a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(b bVar) {
        m2 m2Var = bVar.f62522h;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object m(w3.a<Integer> aVar, Continuation<? super w3.b<Integer, Value>> continuation) {
        return kotlinx.coroutines.i.h(this.f62518d.w().getCoroutineContext(), new c(this, aVar, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0065, code lost:
    
        if (kotlinx.coroutines.i.h(r7, r8, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(w3.a<Integer> aVar, int i10, Continuation<? super w3.b<Integer, Value>> continuation) {
        e eVar;
        w3.b bVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i11 = eVar.f62542d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                eVar.f62542d = i11 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, continuation);
            }
        }
        Object objF = eVar.f62540b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = eVar.f62542d;
        if (i12 == 0) {
            ResultKt.n(objF);
            h2 h2Var = this.f62519e;
            Function3<h2, Integer, Continuation<? super List<? extends Value>>, Object> function3 = this.f62517c;
            eVar.f62542d = 1;
            objF = androidx.room.paging.util.a.f(aVar, h2Var, i10, function3, eVar);
            if (objF != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (w3.b) eVar.f62539a;
            ResultKt.n(objF);
            if (!this.f62516b.c()) {
                return bVar;
            }
            w3.b.C0541b<Object, Object> c0541b = f62513j;
            Intrinsics.n(c0541b, "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Invalid<kotlin.Int, Value of androidx.room.paging.CommonLimitOffsetImpl>");
            return c0541b;
        }
        ResultKt.n(objF);
        bVar = (w3.b) objF;
        CoroutineContext coroutineContext = this.f62518d.w().getCoroutineContext();
        f fVar = new f(this, null);
        eVar.f62539a = bVar;
        eVar.f62542d = 2;
    }

    @l
    public final AtomicInteger l() {
        return this.f62520f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if (r7 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(@l w3.a<Integer> aVar, @l Continuation<? super w3.b<Integer, Value>> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f62538c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f62538c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        }
        Object objO = dVar.f62536a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f62538c;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(objO);
                    return (w3.b) objO;
                }
                ResultKt.n(objO);
                this.f62521g.compareAndSet(false, true);
                return (w3.b) objO;
            }
            ResultKt.n(objO);
            int i12 = this.f62520f.get();
            if (i12 == -1) {
                dVar.f62538c = 1;
                objO = m(aVar, dVar);
                if (objO == coroutineSingletons) {
                }
                this.f62521g.compareAndSet(false, true);
                return (w3.b) objO;
            }
            dVar.f62538c = 2;
            objO = o(aVar, i12, dVar);
            return coroutineSingletons;
        } catch (Exception e10) {
            return new w3.b.a(e10);
        }
    }
}