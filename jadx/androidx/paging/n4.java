package androidx.paging;

import androidx.paging.b;
import androidx.paging.h4;
import androidx.paging.n4;
import androidx.paging.o1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u0019*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u001dB#\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0011\u001a\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J+\u0010\u0019\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Landroidx/paging/n4;", "", "Key", "Value", "Landroidx/paging/u4;", "Lkotlinx/coroutines/r0;", "scope", "Landroidx/paging/h4;", "remoteMediator", "<init>", "(Lkotlinx/coroutines/r0;Landroidx/paging/h4;)V", "Landroidx/paging/c;", "Landroidx/paging/r1;", "loadType", "Landroidx/paging/y3;", "pagingState", "", "s", "(Landroidx/paging/c;Landroidx/paging/r1;Landroidx/paging/y3;)V", "r", "()V", "q", "d", "(Landroidx/paging/y3;)V", "b", "e", "(Landroidx/paging/r1;Landroidx/paging/y3;)V", "c", "Landroidx/paging/h4$a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/r0;", "Landroidx/paging/h4;", "Landroidx/paging/c;", "accessorState", "Landroidx/paging/d5;", "Landroidx/paging/d5;", "isolationRunner", "Lkotlinx/coroutines/flow/x0;", "Landroidx/paging/q1;", "getState", "()Lkotlinx/coroutines/flow/x0;", "state", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteMediatorAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/RemoteMediatorAccessImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,432:1\n1869#2,2:433\n*S KotlinDebug\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/RemoteMediatorAccessImpl\n*L\n413#1:433,2\n*E\n"})
final class n4<Key, Value> implements u4<Key, Value> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f60475e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f60476f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f60477g = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f60478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final h4<Key, Value> f60479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.paging.c<Key, Value> f60480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final d5 f60481d;

    /* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/paging/n4$a;", "", "<init>", "()V", "", "PRIORITY_REFRESH", "I", "PRIORITY_APPEND_PREPEND", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60482a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f60482a = iArr;
        }
    }

    /* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl", f = "RemoteMediatorAccessor.kt", i = {}, l = {HttpStatus.SC_EXPECTATION_FAILED}, m = "initialize", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f60483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n4<Key, Value> f60484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f60485c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n4<Key, Value> n4Var, Continuation<? super c> continuation) {
            super(continuation);
            this.f60484b = n4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f60483a = obj;
            this.f60485c |= Integer.MIN_VALUE;
            return this.f60484b.a(this);
        }
    }

    /* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchBoundary$1", f = "RemoteMediatorAccessor.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n4<Key, Value> f60487b;

        /* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchBoundary$1$1", f = "RemoteMediatorAccessor.kt", i = {0}, l = {367}, m = "invokeSuspend", n = {"loadType"}, s = {"L$0"}, v = 1)
        static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f60488a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f60489b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ n4<Key, Value> f60490c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n4<Key, Value> n4Var, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f60490c = n4Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit A(r1 r1Var, h4.b bVar, androidx.paging.b bVar2) {
                bVar2.d(r1Var);
                if (((h4.b.C0512b) bVar).a()) {
                    bVar2.l(r1Var, b.a.COMPLETED);
                }
                return Unit.f107790a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit B(r1 r1Var, h4.b bVar, androidx.paging.b bVar2) {
                bVar2.d(r1Var);
                bVar2.m(r1Var, new o1.a(((h4.b.a) bVar).a()));
                return Unit.f107790a;
            }

            public static Pair l(androidx.paging.b bVar) {
                return bVar.i();
            }

            private static final Pair z(androidx.paging.b bVar) {
                return bVar.i();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f60490c, continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004c -> B:16:0x004f). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Pair pair;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f60489b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    pair = (Pair) ((n4) this.f60490c).f60480c.b(new o4());
                    if (pair == null) {
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    final r1 r1Var = (r1) this.f60488a;
                    ResultKt.n(obj);
                    final h4.b bVar = (h4.b) obj;
                    if (bVar instanceof h4.b.C0512b) {
                        ((n4) this.f60490c).f60480c.b(new Function1() { // from class: androidx.paging.p4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return n4.d.a.A(r1Var, bVar, (b) obj2);
                            }
                        });
                    } else {
                        if (!(bVar instanceof h4.b.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ((n4) this.f60490c).f60480c.b(new Function1() { // from class: androidx.paging.q4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return n4.d.a.B(r1Var, bVar, (b) obj2);
                            }
                        });
                    }
                    pair = (Pair) ((n4) this.f60490c).f60480c.b(new o4());
                    if (pair == null) {
                        return Unit.f107790a;
                    }
                    r1Var = (r1) pair.a();
                    y3 y3Var = (y3) pair.b();
                    h4 h4Var = ((n4) this.f60490c).f60479b;
                    this.f60488a = r1Var;
                    this.f60489b = 1;
                    obj = h4Var.c(r1Var, y3Var, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    final h4.b bVar2 = (h4.b) obj;
                    if (bVar2 instanceof h4.b.C0512b) {
                    }
                    pair = (Pair) ((n4) this.f60490c).f60480c.b(new o4());
                    if (pair == null) {
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(n4<Key, Value> n4Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f60487b = n4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f60487b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60486a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d5 d5Var = ((n4) this.f60487b).f60481d;
                a aVar = new a(this.f60487b, null);
                this.f60486a = 1;
                if (d5Var.b(1, aVar, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1", f = "RemoteMediatorAccessor.kt", i = {0}, l = {288}, m = "invokeSuspend", n = {"launchAppendPrepend"}, s = {"L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f60492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n4<Key, Value> f60493c;

        /* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1", f = "RemoteMediatorAccessor.kt", i = {}, l = {291}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f60494a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f60495b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f60496c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ n4<Key, Value> f60497d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Ref.BooleanRef f60498e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n4<Key, Value> n4Var, Ref.BooleanRef booleanRef, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f60497d = n4Var;
                this.f60498e = booleanRef;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean A(h4.b bVar, androidx.paging.b bVar2) {
                r1 r1Var = r1.REFRESH;
                bVar2.d(r1Var);
                if (((h4.b.C0512b) bVar).a()) {
                    b.a aVar = b.a.COMPLETED;
                    bVar2.l(r1Var, aVar);
                    bVar2.l(r1.PREPEND, aVar);
                    bVar2.l(r1.APPEND, aVar);
                    bVar2.f();
                } else {
                    r1 r1Var2 = r1.PREPEND;
                    b.a aVar2 = b.a.UNBLOCKED;
                    bVar2.l(r1Var2, aVar2);
                    bVar2.l(r1.APPEND, aVar2);
                }
                bVar2.m(r1.PREPEND, null);
                bVar2.m(r1.APPEND, null);
                return bVar2.i() != null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean B(h4.b bVar, androidx.paging.b bVar2) {
                r1 r1Var = r1.REFRESH;
                bVar2.d(r1Var);
                bVar2.m(r1Var, new o1.a(((h4.b.a) bVar).a()));
                return bVar2.i() != null;
            }

            public static y3 j(androidx.paging.b bVar) {
                return bVar.j();
            }

            private static final y3 z(androidx.paging.b bVar) {
                return bVar.j();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f60497d, this.f60498e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                n4<Key, Value> n4Var;
                Ref.BooleanRef booleanRef;
                boolean zBooleanValue;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f60496c;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    y3 y3Var = (y3) ((n4) this.f60497d).f60480c.b(new r4());
                    if (y3Var != null) {
                        n4Var = this.f60497d;
                        Ref.BooleanRef booleanRef2 = this.f60498e;
                        h4 h4Var = ((n4) n4Var).f60479b;
                        r1 r1Var = r1.REFRESH;
                        this.f60494a = n4Var;
                        this.f60495b = booleanRef2;
                        this.f60496c = 1;
                        obj = h4Var.c(r1Var, y3Var, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        booleanRef = booleanRef2;
                    }
                    return Unit.f107790a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.f60495b;
                n4Var = (n4) this.f60494a;
                ResultKt.n(obj);
                final h4.b bVar = (h4.b) obj;
                if (bVar instanceof h4.b.C0512b) {
                    zBooleanValue = ((Boolean) ((n4) n4Var).f60480c.b(new Function1() { // from class: androidx.paging.s4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(n4.e.a.A(bVar, (b) obj2));
                        }
                    })).booleanValue();
                } else {
                    if (!(bVar instanceof h4.b.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zBooleanValue = ((Boolean) ((n4) n4Var).f60480c.b(new Function1() { // from class: androidx.paging.t4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(n4.e.a.B(bVar, (b) obj2));
                        }
                    })).booleanValue();
                }
                booleanRef.f108329a = zBooleanValue;
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(n4<Key, Value> n4Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f60493c = n4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f60493c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.BooleanRef booleanRef;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60492b;
            if (i10 == 0) {
                ResultKt.n(obj);
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                d5 d5Var = ((n4) this.f60493c).f60481d;
                a aVar = new a(this.f60493c, booleanRef2, null);
                this.f60491a = booleanRef2;
                this.f60492b = 1;
                if (d5Var.b(2, aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                booleanRef = booleanRef2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.f60491a;
                ResultKt.n(obj);
            }
            if (booleanRef.f108329a) {
                this.f60493c.q();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public n4(@qd.l kotlinx.coroutines.r0 scope, @qd.l h4<Key, Value> remoteMediator) {
        Intrinsics.p(scope, "scope");
        Intrinsics.p(remoteMediator, "remoteMediator");
        this.f60478a = scope;
        this.f60479b = remoteMediator;
        this.f60480c = new androidx.paging.c<>();
        this.f60481d = new d5(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(androidx.paging.b it) {
        Intrinsics.p(it, "it");
        it.n(true);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.paging.b it) {
        Intrinsics.p(it, "it");
        r1 r1Var = r1.APPEND;
        b.a aVar = b.a.REQUIRES_REFRESH;
        it.l(r1Var, aVar);
        it.l(r1.PREPEND, aVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        kotlinx.coroutines.k.f(this.f60478a, null, null, new d(this, null), 3, null);
    }

    private final void r() {
        kotlinx.coroutines.k.f(this.f60478a, null, null, new e(this, null), 3, null);
    }

    private final void s(androidx.paging.c<Key, Value> cVar, final r1 r1Var, final y3<Key, Value> y3Var) {
        if (((Boolean) cVar.b(new Function1() { // from class: androidx.paging.i4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n4.t(r1Var, y3Var, (b) obj));
            }
        })).booleanValue()) {
            if (b.f60482a[r1Var.ordinal()] == 1) {
                r();
            } else {
                q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(r1 r1Var, y3 y3Var, androidx.paging.b it) {
        Intrinsics.p(it, "it");
        return it.b(r1Var, y3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(n4 n4Var, y3 y3Var, androidx.paging.b it) {
        Intrinsics.p(it, "it");
        if (it.k()) {
            it.n(false);
            n4Var.s(n4Var.f60480c, r1.REFRESH, y3Var);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(List list, androidx.paging.b accessorState) {
        Intrinsics.p(accessorState, "accessorState");
        q1 q1VarG = accessorState.g();
        boolean z10 = q1VarG.k() instanceof o1.a;
        accessorState.c();
        if (z10) {
            r1 r1Var = r1.REFRESH;
            list.add(r1Var);
            accessorState.l(r1Var, b.a.UNBLOCKED);
        }
        if (q1VarG.i() instanceof o1.a) {
            if (!z10) {
                list.add(r1.APPEND);
            }
            accessorState.d(r1.APPEND);
        }
        if (q1VarG.j() instanceof o1.a) {
            if (!z10) {
                list.add(r1.PREPEND);
            }
            accessorState.d(r1.PREPEND);
        }
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.paging.u4
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@qd.l Continuation<? super h4.a> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f60485c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f60485c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, continuation);
            }
        }
        Object objA = cVar.f60483a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f60485c;
        if (i11 == 0) {
            ResultKt.n(objA);
            h4<Key, Value> h4Var = this.f60479b;
            cVar.f60485c = 1;
            objA = h4Var.a(cVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objA);
        }
        if (((h4.a) objA) == h4.a.LAUNCH_INITIAL_REFRESH) {
            this.f60480c.b(new j4());
        }
        return objA;
    }

    @Override // androidx.paging.w4
    public void b() {
        this.f60480c.b(new l4());
    }

    @Override // androidx.paging.w4
    public void c(@qd.l y3<Key, Value> pagingState) {
        Intrinsics.p(pagingState, "pagingState");
        final ArrayList arrayList = new ArrayList();
        this.f60480c.b(new Function1() { // from class: androidx.paging.m4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n4.v(arrayList, (b) obj);
            }
        });
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            e((r1) obj, pagingState);
        }
    }

    @Override // androidx.paging.w4
    public void d(@qd.l final y3<Key, Value> pagingState) {
        Intrinsics.p(pagingState, "pagingState");
        this.f60480c.b(new Function1() { // from class: androidx.paging.k4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n4.u(this.f60282a, pagingState, (b) obj);
            }
        });
    }

    @Override // androidx.paging.w4
    public void e(@qd.l r1 loadType, @qd.l y3<Key, Value> pagingState) {
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(pagingState, "pagingState");
        s(this.f60480c, loadType, pagingState);
    }

    @Override // androidx.paging.u4
    @qd.l
    public kotlinx.coroutines.flow.x0<q1> getState() {
        return this.f60480c.a();
    }
}