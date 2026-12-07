package androidx.room.coroutines;

import android.database.SQLException;
import androidx.room.v2;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: ConnectionPoolImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JB\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0013\u001a\u00020\u00122\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0018H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u00101\u001a\u0012\u0012\u0004\u0012\u00020\r0-j\b\u0012\u0004\u0012\u00020\r`.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010B\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006C"}, d2 = {"Landroidx/room/coroutines/h;", "Landroidx/room/coroutines/c;", "Lu3/d;", "driver", "", "fileName", "", "preparedStatementCacheSize", "<init>", "(Lu3/d;Ljava/lang/String;I)V", "maxNumOfReaders", "maxNumOfWriters", "(Lu3/d;Ljava/lang/String;III)V", "Landroidx/room/coroutines/r;", "connection", "Lkotlin/coroutines/CoroutineContext;", "h", "(Landroidx/room/coroutines/r;)Lkotlin/coroutines/CoroutineContext;", "", "isReadOnly", "", "o", "(Z)V", "R", "Lkotlin/Function2;", "Landroidx/room/v2;", "Lkotlin/coroutines/Continuation;", "", "block", "Q2", "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "()V", "a", "Lu3/d;", "Landroidx/room/coroutines/q;", "b", "Landroidx/room/coroutines/q;", "readers", "c", "writers", "Landroidx/room/coroutines/b;", "d", "Landroidx/room/coroutines/b;", "connectionElementKey", "Ljava/lang/ThreadLocal;", "Landroidx/room/concurrent/ThreadLocal;", "e", "Ljava/lang/ThreadLocal;", "connectionThreadLocal", "f", "Z", "isClosed", "Lkotlin/time/Duration;", "g", "J", "k", "()J", "r", "(J)V", "timeout", "I", "i", "()I", "p", "(I)V", "onTimeout", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionPoolImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,624:1\n1#2:625\n*E\n"})
public final class h implements androidx.room.coroutines.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u3.d f62051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final q f62052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final q f62053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.room.coroutines.b f62054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ThreadLocal<r> f62055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f62056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f62057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f62058h;

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.ConnectionPoolImpl", f = "ConnectionPoolImpl.kt", i = {2, 2, 2, 2, 2, 3, 3}, l = {131, 135, w.O2, w.T2}, m = "useConnection", n = {"block", "pool", "connection", "currentContext", "isReadOnly", "pool", "connection"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1"})
    static final class a<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f62059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f62061c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f62062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f62063e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f62064f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f62065g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f62066h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f62068j;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62066h = obj;
            this.f62068j |= Integer.MIN_VALUE;
            return h.this.Q2(false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$2", f = "ConnectionPoolImpl.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
    static final class b<R> extends SuspendLambda implements Function2<r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<v2, Continuation<? super R>, Object> f62070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f62071c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, r rVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f62070b = function2;
            this.f62071c = rVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f62070b, this.f62071c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62069a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            Function2<v2, Continuation<? super R>, Object> function2 = this.f62070b;
            r rVar = this.f62071c;
            this.f62069a = 1;
            Object objInvoke = function2.invoke(rVar, this);
            return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super R> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", f = "ConnectionPoolImpl.kt", i = {}, l = {w.T2}, m = "invokeSuspend", n = {}, s = {})
    static final class c<R> extends SuspendLambda implements Function2<r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<v2, Continuation<? super R>, Object> f62073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<r> f62074c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, Ref.ObjectRef<r> objectRef, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f62073b = function2;
            this.f62074c = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f62073b, this.f62074c, continuation);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.room.coroutines.h$c<R> for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r3.f62072a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                kotlin.ResultKt.n(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L15:
                kotlin.ResultKt.n(r4)
                kotlin.jvm.functions.Function2<androidx.room.v2, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r4 = r3.f62073b
                kotlin.jvm.internal.Ref$ObjectRef<androidx.room.coroutines.r> r1 = r3.f62074c
                T r1 = r1.f108336a
                r3.f62072a = r2
                java.lang.Object r4 = r4.invoke(r1, r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.h.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super R> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public h(@qd.l final u3.d driver, @qd.l final String fileName, int i10) {
        Intrinsics.p(driver, "driver");
        Intrinsics.p(fileName, "fileName");
        this.f62054d = new androidx.room.coroutines.b();
        this.f62055e = new ThreadLocal<>();
        Duration.Companion companion = Duration.f108853b;
        this.f62057g = DurationKt.w(30, DurationUnit.SECONDS);
        this.f62058h = 2;
        this.f62051a = driver;
        q qVar = new q(1, new Function0() { // from class: androidx.room.coroutines.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return driver.a(fileName);
            }
        }, i10);
        this.f62052b = qVar;
        this.f62053c = qVar;
    }

    public static Unit a(h hVar, boolean z10) {
        hVar.o(z10);
        return Unit.f107790a;
    }

    public static u3.c c(u3.d dVar, String str) {
        return dVar.a(str);
    }

    public static u3.c d(u3.d dVar, String str) {
        return dVar.a(str);
    }

    private static final u3.c e(u3.d dVar, String str) {
        return dVar.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.c f(u3.d dVar, String str) {
        u3.c cVarA = dVar.a(str);
        u3.b.a(cVarA, "PRAGMA query_only = 1");
        return cVarA;
    }

    private static final u3.c g(u3.d dVar, String str) {
        return dVar.a(str);
    }

    private final CoroutineContext h(r rVar) {
        return CoroutineContext.Element.DefaultImpls.d(new androidx.room.coroutines.a(this.f62054d, rVar), o3.j.b(this.f62055e, rVar));
    }

    private final void o(boolean z10) {
        String str = z10 ? "reader" : "writer";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Timed out attempting to acquire a " + str + " connection.");
        sb2.append("\n\nWriter pool:\n");
        this.f62053c.d(sb2);
        sb2.append("Reader pool:");
        sb2.append('\n');
        this.f62052b.d(sb2);
        try {
            u3.b.b(5, sb2.toString());
            throw null;
        } catch (SQLException e10) {
            int i10 = this.f62058h;
            if (i10 == 1) {
                throw e10;
            }
            if (i10 != 2) {
                return;
            }
            e10.printStackTrace();
        }
    }

    private static final Unit t(h hVar, boolean z10) {
        hVar.o(z10);
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0134 A[Catch: all -> 0x016e, TRY_LEAVE, TryCatch #4 {all -> 0x016e, blocks: (B:64:0x011a, B:69:0x0129, B:71:0x0134, B:81:0x0172, B:82:0x0179), top: B:105:0x011a }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0172 A[Catch: all -> 0x016e, TRY_ENTER, TryCatch #4 {all -> 0x016e, blocks: (B:64:0x011a, B:69:0x0129, B:71:0x0134, B:81:0x0172, B:82:0x0179), top: B:105:0x011a }] */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, androidx.room.coroutines.r] */
    @Override // androidx.room.coroutines.c
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <R> Object Q2(boolean z10, @qd.l Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        a aVar;
        Ref.ObjectRef objectRef;
        Throwable th;
        q qVar;
        CoroutineContext context;
        Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function22;
        androidx.room.coroutines.b bVar;
        q qVar2;
        Ref.ObjectRef objectRef2;
        T t10;
        Ref.ObjectRef objectRef3;
        r rVar;
        final boolean z11 = z10;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f62068j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f62068j = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objH = aVar.f62066h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f62068j;
        boolean z12 = true;
        if (i11 == 0) {
            ResultKt.n(objH);
            if (this.f62056f) {
                u3.b.b(21, "Connection pool is closed");
                throw null;
            }
            r rVarC = this.f62055e.get();
            if (rVarC == null) {
                androidx.room.coroutines.a aVar2 = (androidx.room.coroutines.a) aVar.getContext().e(this.f62054d);
                rVarC = aVar2 != null ? aVar2.c() : null;
            }
            if (rVarC == null) {
                q qVar3 = z11 ? this.f62052b : this.f62053c;
                objectRef = new Ref.ObjectRef();
                try {
                    context = aVar.getContext();
                    androidx.room.coroutines.b bVar2 = this.f62054d;
                    long j10 = this.f62057g;
                    Function0<Unit> function0 = new Function0() { // from class: androidx.room.coroutines.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return h.a(this.f62047a, z11);
                        }
                    };
                    aVar.f62060b = function2;
                    aVar.f62061c = qVar3;
                    aVar.f62062d = objectRef;
                    aVar.f62063e = context;
                    aVar.f62064f = objectRef;
                    aVar.f62065g = bVar2;
                    aVar.f62059a = z11;
                    aVar.f62068j = 3;
                    Object objB = qVar3.b(j10, function0, aVar);
                    if (objB != coroutineSingletons) {
                        function22 = function2;
                        bVar = bVar2;
                        qVar2 = qVar3;
                        objH = objB;
                        objectRef2 = objectRef;
                        k kVar = (k) objH;
                        kVar.g(context);
                        if (this.f62052b != this.f62053c) {
                        }
                        z12 = false;
                        objectRef2.f108336a = new r(bVar, kVar, z12);
                        t10 = objectRef.f108336a;
                        if (t10 != 0) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    qVar = qVar3;
                }
            } else {
                if (!z11 && rVarC.p()) {
                    u3.b.b(1, "Cannot upgrade connection from reader to writer");
                    throw null;
                }
                if (aVar.getContext().e(this.f62054d) == null) {
                    CoroutineContext coroutineContextH = h(rVarC);
                    b bVar3 = new b(function2, rVarC, null);
                    aVar.f62068j = 1;
                    Object objH2 = kotlinx.coroutines.i.h(coroutineContextH, bVar3, aVar);
                    if (objH2 != coroutineSingletons) {
                        return objH2;
                    }
                } else {
                    aVar.f62068j = 2;
                    Object objInvoke = function2.invoke(rVarC, aVar);
                    if (objInvoke != coroutineSingletons) {
                        return objInvoke;
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i11 == 1) {
            ResultKt.n(objH);
            return objH;
        }
        if (i11 == 2) {
            ResultKt.n(objH);
            return objH;
        }
        if (i11 == 3) {
            z11 = aVar.f62059a;
            bVar = (androidx.room.coroutines.b) aVar.f62065g;
            Ref.ObjectRef objectRef4 = (Ref.ObjectRef) aVar.f62064f;
            CoroutineContext coroutineContext = (CoroutineContext) aVar.f62063e;
            Ref.ObjectRef objectRef5 = (Ref.ObjectRef) aVar.f62062d;
            qVar2 = (q) aVar.f62061c;
            function22 = (Function2) aVar.f62060b;
            try {
                ResultKt.n(objH);
                objectRef2 = objectRef4;
                objectRef = objectRef5;
                context = coroutineContext;
            } catch (Throwable th3) {
                th = th3;
                objectRef = objectRef5;
                qVar = qVar2;
                throw th;
            }
            try {
                k kVar2 = (k) objH;
                kVar2.g(context);
                if (this.f62052b != this.f62053c || !z11) {
                    z12 = false;
                }
                objectRef2.f108336a = new r(bVar, kVar2, z12);
                t10 = objectRef.f108336a;
                if (t10 != 0) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                CoroutineContext coroutineContextH2 = h((r) t10);
                c cVar = new c(function22, objectRef, null);
                aVar.f62060b = qVar2;
                aVar.f62061c = objectRef;
                aVar.f62062d = null;
                aVar.f62063e = null;
                aVar.f62064f = null;
                aVar.f62065g = null;
                aVar.f62068j = 4;
                objH = kotlinx.coroutines.i.h(coroutineContextH2, cVar, aVar);
                if (objH != coroutineSingletons) {
                    objectRef3 = objectRef;
                    qVar = qVar2;
                    rVar = (r) objectRef3.f108336a;
                    if (rVar != null) {
                    }
                    return objH;
                }
                return coroutineSingletons;
            } catch (Throwable th4) {
                th = th4;
                qVar = qVar2;
                throw th;
            }
        }
        if (i11 != 4) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef3 = (Ref.ObjectRef) aVar.f62061c;
        qVar = (q) aVar.f62060b;
        try {
            ResultKt.n(objH);
            rVar = (r) objectRef3.f108336a;
            if (rVar != null) {
                rVar.q();
                rVar.o().k();
                qVar.h(rVar.o());
            }
            return objH;
        } catch (Throwable th5) {
            objectRef = objectRef3;
            th = th5;
        }
        try {
            throw th;
        } finally {
        }
    }

    @Override // androidx.room.coroutines.c, java.lang.AutoCloseable
    public void close() {
        if (this.f62056f) {
            return;
        }
        this.f62056f = true;
        this.f62052b.c();
        this.f62053c.c();
    }

    public final int i() {
        return this.f62058h;
    }

    public final long k() {
        return this.f62057g;
    }

    public final void p(int i10) {
        this.f62058h = i10;
    }

    public final void r(long j10) {
        this.f62057g = j10;
    }

    public h(@qd.l final u3.d driver, @qd.l final String fileName, int i10, int i11, int i12) {
        Intrinsics.p(driver, "driver");
        Intrinsics.p(fileName, "fileName");
        this.f62054d = new androidx.room.coroutines.b();
        this.f62055e = new ThreadLocal<>();
        Duration.Companion companion = Duration.f108853b;
        this.f62057g = DurationKt.w(30, DurationUnit.SECONDS);
        this.f62058h = 2;
        if (i10 <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if (i11 > 0) {
            this.f62051a = driver;
            this.f62052b = new q(i10, new Function0() { // from class: androidx.room.coroutines.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return h.f(driver, fileName);
                }
            }, i12);
            this.f62053c = new q(i11, new Function0() { // from class: androidx.room.coroutines.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return driver.a(fileName);
                }
            }, i12);
            return;
        }
        throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
    }
}