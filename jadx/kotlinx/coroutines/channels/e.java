package kotlinx.coroutines.channels;

import androidx.camera.camera2.internal.y4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t0;

/* JADX INFO: compiled from: BroadcastChannel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002@AB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\n2\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0010¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010*\u001a\u00060'j\u0002`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010)R\"\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R&\u00105\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0017028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0017\u0010:\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b8\u00109\u001a\u0004\b6\u00107R\u0019\u0010=\u001a\u0004\u0018\u00018\u00008F¢\u0006\f\u0012\u0004\b<\u00109\u001a\u0004\b;\u00107R\u0014\u0010?\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010>¨\u0006B"}, d2 = {"Lkotlinx/coroutines/channels/e;", "E", "Lkotlinx/coroutines/channels/n;", "Lkotlinx/coroutines/channels/d;", "", "capacity", "<init>", "(I)V", "Lkotlinx/coroutines/channels/l0;", "s", "", "J2", "(Lkotlinx/coroutines/channels/l0;)V", "l", "()Lkotlinx/coroutines/channels/l0;", "element", "r0", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/t;", "n", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/m;", "select", "", "Q1", "(Lkotlinx/coroutines/selects/m;Ljava/lang/Object;)V", "", "cause", "", "i0", "(Ljava/lang/Throwable;)Z", "b0", "", "toString", "()Ljava/lang/String;", "m", "I", "E2", "()I", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "", "o", "Ljava/util/List;", "subscribers", "p", "Ljava/lang/Object;", "lastConflatedElement", "Ljava/util/HashMap;", "q", "Ljava/util/HashMap;", "onSendInternalResult", "F2", "()Ljava/lang/Object;", "G2", "()V", "value", "H2", "I2", "valueOrNull", "()Z", "isClosedForSend", "a", "b", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n9#2:364\n9#2:365\n9#2:369\n9#2:372\n9#2:378\n9#2:379\n9#2:385\n9#2:388\n9#2:389\n9#2:390\n774#3:366\n865#3,2:367\n1863#3,2:370\n1755#3,3:373\n1863#3,2:376\n1863#3,2:380\n774#3:382\n865#3,2:383\n1863#3,2:386\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl\n*L\n115#1:364\n137#1:365\n162#1:369\n186#1:372\n228#1:378\n280#1:379\n292#1:385\n304#1:388\n331#1:389\n343#1:390\n138#1:366\n138#1:367,2\n175#1:370,2\n191#1:373,3\n200#1:376,2\n282#1:380,2\n287#1:382\n287#1:383,2\n295#1:386,2\n*E\n"})
public final class e<E> extends n<E> implements kotlinx.coroutines.channels.d<E> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f109154m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final ReentrantLock f109155n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private List<? extends n<E>> f109156o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private Object f109157p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final HashMap<kotlinx.coroutines.selects.m<?>, Object> f109158q;

    /* JADX INFO: compiled from: BroadcastChannel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/channels/e$a;", "Lkotlinx/coroutines/channels/n;", "<init>", "(Lkotlinx/coroutines/channels/e;)V", "", "cause", "", "B2", "(Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberBuffered\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n*L\n1#1,363:1\n9#2:364\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberBuffered\n*L\n311#1:364\n*E\n"})
    private final class a extends n<E> {
        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            super(e.this.E2(), null, 2, 0 == true ? 1 : 0);
        }

        @Override // kotlinx.coroutines.channels.n
        /* JADX INFO: renamed from: B2, reason: merged with bridge method [inline-methods] */
        public boolean b0(@qd.m Throwable th) {
            ReentrantLock reentrantLock = ((e) e.this).f109155n;
            e<E> eVar = e.this;
            reentrantLock.lock();
            try {
                eVar.J2(this);
                return super.b0(th);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* JADX INFO: compiled from: BroadcastChannel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/channels/e$b;", "Lkotlinx/coroutines/channels/d0;", "<init>", "(Lkotlinx/coroutines/channels/e;)V", "", "cause", "", "F2", "(Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class b extends d0<E> {
        public b() {
            super(1, j.DROP_OLDEST, null, 4, null);
        }

        @Override // kotlinx.coroutines.channels.n
        /* JADX INFO: renamed from: F2, reason: merged with bridge method [inline-methods] */
        public boolean b0(@qd.m Throwable th) {
            e.this.J2(this);
            return super.b0(th);
        }
    }

    /* JADX INFO: compiled from: BroadcastChannel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2", f = "BroadcastChannel.kt", i = {}, l = {androidx.media3.extractor.ts.c0.A}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$registerSelectForSend$2\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,363:1\n9#2:364\n1#3:365\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl$registerSelectForSend$2\n*L\n253#1:364\n*E\n"})
    static final class c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f109161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e<E> f109162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f109163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.selects.m<?> f109164d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e<E> eVar, Object obj, kotlinx.coroutines.selects.m<?> mVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f109162b = eVar;
            this.f109163c = obj;
            this.f109164d = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f109162b, this.f109163c, this.f109164d, continuation);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to kotlinx.coroutines.channels.e$c for r5v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.f109161a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.n(r6)     // Catch: java.lang.Throwable -> Ld
                goto L3c
            Ld:
                r6 = move-exception
                goto L27
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                kotlin.ResultKt.n(r6)
                kotlinx.coroutines.channels.e<E> r6 = r5.f109162b     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r1 = r5.f109163c     // Catch: java.lang.Throwable -> Ld
                r5.f109161a = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r6 = r6.r0(r1, r5)     // Catch: java.lang.Throwable -> Ld
                if (r6 != r0) goto L3c
                return r0
            L27:
                kotlinx.coroutines.channels.e<E> r0 = r5.f109162b
                boolean r0 = r0.I()
                if (r0 == 0) goto L7f
                boolean r0 = r6 instanceof kotlinx.coroutines.channels.ClosedSendChannelException
                if (r0 != 0) goto L3b
                kotlinx.coroutines.channels.e<E> r0 = r5.f109162b
                java.lang.Throwable r0 = r0.N0()
                if (r0 != r6) goto L7f
            L3b:
                r2 = 0
            L3c:
                kotlinx.coroutines.channels.e<E> r6 = r5.f109162b
                java.util.concurrent.locks.ReentrantLock r6 = kotlinx.coroutines.channels.e.B2(r6)
                kotlinx.coroutines.channels.e<E> r0 = r5.f109162b
                kotlinx.coroutines.selects.m<?> r1 = r5.f109164d
                r6.lock()
                java.util.HashMap r3 = kotlinx.coroutines.channels.e.C2(r0)     // Catch: java.lang.Throwable -> L52
                if (r2 == 0) goto L54
                kotlin.Unit r2 = kotlin.Unit.f107790a     // Catch: java.lang.Throwable -> L52
                goto L58
            L52:
                r0 = move-exception
                goto L7b
            L54:
                kotlinx.coroutines.internal.x0 r2 = kotlinx.coroutines.channels.o.z()     // Catch: java.lang.Throwable -> L52
            L58:
                r3.put(r1, r2)     // Catch: java.lang.Throwable -> L52
                java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>"
                kotlin.jvm.internal.Intrinsics.n(r1, r2)     // Catch: java.lang.Throwable -> L52
                r2 = r1
                kotlinx.coroutines.selects.l r2 = (kotlinx.coroutines.selects.l) r2     // Catch: java.lang.Throwable -> L52
                r2 = r1
                kotlinx.coroutines.selects.l r2 = (kotlinx.coroutines.selects.l) r2     // Catch: java.lang.Throwable -> L52
                kotlin.Unit r3 = kotlin.Unit.f107790a     // Catch: java.lang.Throwable -> L52
                kotlinx.coroutines.selects.r r2 = r2.L(r0, r3)     // Catch: java.lang.Throwable -> L52
                kotlinx.coroutines.selects.r r4 = kotlinx.coroutines.selects.r.REREGISTER     // Catch: java.lang.Throwable -> L52
                if (r2 == r4) goto L77
                java.util.HashMap r0 = kotlinx.coroutines.channels.e.C2(r0)     // Catch: java.lang.Throwable -> L52
                r0.remove(r1)     // Catch: java.lang.Throwable -> L52
            L77:
                r6.unlock()
                return r3
            L7b:
                r6.unlock()
                throw r0
            L7f:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.e.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BroadcastChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.BroadcastChannelImpl", f = "BroadcastChannel.kt", i = {0, 0}, l = {org.objectweb.asm.w.f117706n3}, m = "send", n = {"this", "element"}, s = {"L$0", "L$1"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e<E> f109169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f109170f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e<E> eVar, Continuation<? super d> continuation) {
            super(continuation);
            this.f109169e = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109168d = obj;
            this.f109170f |= Integer.MIN_VALUE;
            return this.f109169e.r0(null, this);
        }
    }

    public e(int i10) {
        super(0, null);
        this.f109154m = i10;
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException(y4.a("BroadcastChannel capacity must be positive or Channel.CONFLATED, but ", i10, " was specified").toString());
        }
        this.f109155n = new ReentrantLock();
        this.f109156o = EmptyList.f107855a;
        this.f109157p = f.f109173a;
        this.f109158q = new HashMap<>();
    }

    public static /* synthetic */ void G2() {
    }

    public static /* synthetic */ void I2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void J2(l0<? extends E> l0Var) {
        ReentrantLock reentrantLock = this.f109155n;
        reentrantLock.lock();
        try {
            List<? extends n<E>> list = this.f109156o;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((n) obj) != l0Var) {
                    arrayList.add(obj);
                }
            }
            this.f109156o = arrayList;
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final int E2() {
        return this.f109154m;
    }

    public final E F2() {
        ReentrantLock reentrantLock = this.f109155n;
        reentrantLock.lock();
        try {
            if (I()) {
                Throwable thX0 = x0();
                if (thX0 == null) {
                    throw new IllegalStateException("This broadcast channel is closed");
                }
                throw thX0;
            }
            if (this.f109157p == f.f109173a) {
                throw new IllegalStateException("No value");
            }
            E e10 = (E) this.f109157p;
            reentrantLock.unlock();
            return e10;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @qd.m
    public final E H2() {
        ReentrantLock reentrantLock = this.f109155n;
        reentrantLock.lock();
        try {
            E e10 = null;
            if (!J() && this.f109157p != f.f109173a) {
                e10 = (E) this.f109157p;
            }
            return e10;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.n, kotlinx.coroutines.channels.m0
    public boolean I() {
        ReentrantLock reentrantLock = this.f109155n;
        reentrantLock.lock();
        try {
            return super.I();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.n
    protected void Q1(@qd.l kotlinx.coroutines.selects.m<?> mVar, @qd.m Object obj) {
        ReentrantLock reentrantLock = this.f109155n;
        reentrantLock.lock();
        try {
            Object objRemove = this.f109158q.remove(mVar);
            if (objRemove != null) {
                mVar.f(objRemove);
                reentrantLock.unlock();
            } else {
                Unit unit = Unit.f107790a;
                reentrantLock.unlock();
                kotlinx.coroutines.k.f(s0.a(mVar.getContext()), null, t0.UNDISPATCHED, new c(this, obj, mVar, null), 1, null);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.n
    public boolean b0(@qd.m Throwable th) {
        ReentrantLock reentrantLock = this.f109155n;
        reentrantLock.lock();
        try {
            Iterator<T> it = this.f109156o.iterator();
            while (it.hasNext()) {
                ((n) it.next()).b0(th);
            }
            this.f109157p = f.f109173a;
            boolean zB0 = super.b0(th);
            reentrantLock.unlock();
            return zB0;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.n, kotlinx.coroutines.channels.m0
    public boolean i0(@qd.m Throwable th) {
        ReentrantLock reentrantLock = this.f109155n;
        reentrantLock.lock();
        try {
            Iterator<T> it = this.f109156o.iterator();
            while (it.hasNext()) {
                ((n) it.next()).i0(th);
            }
            List<? extends n<E>> list = this.f109156o;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((n) obj).V0()) {
                    arrayList.add(obj);
                }
            }
            this.f109156o = arrayList;
            boolean zF0 = f0(th, false);
            reentrantLock.unlock();
            return zF0;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.channels.d
    @qd.l
    public l0<E> l() {
        ReentrantLock reentrantLock = this.f109155n;
        reentrantLock.lock();
        try {
            a bVar = this.f109154m == -1 ? new b() : new a();
            if (I() && this.f109157p == f.f109173a) {
                ((n) bVar).i0(x0());
                reentrantLock.unlock();
                return bVar;
            }
            if (this.f109157p != f.f109173a) {
                ((n) bVar).n(F2());
            }
            this.f109156o = CollectionsKt.J4(this.f109156o, bVar);
            reentrantLock.unlock();
            return bVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.n, kotlinx.coroutines.channels.m0
    @qd.l
    public Object n(E e10) {
        ReentrantLock reentrantLock = this.f109155n;
        reentrantLock.lock();
        try {
            if (I()) {
                return super.n(e10);
            }
            List<? extends n<E>> list = this.f109156o;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((n) it.next()).m2()) {
                        t.f109294b.getClass();
                        return t.f109295c;
                    }
                }
            }
            if (this.f109154m == -1) {
                this.f109157p = e10;
            }
            Iterator<T> it2 = this.f109156o.iterator();
            while (it2.hasNext()) {
                ((n) it2.next()).n(e10);
            }
            t.b bVar = t.f109294b;
            Unit unit = Unit.f107790a;
            bVar.getClass();
            return unit;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007b -> B:30:0x007e). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.channels.n, kotlinx.coroutines.channels.m0
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object r0(E e10, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        d dVar;
        Object obj;
        Iterator it;
        e<E> eVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f109170f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f109170f = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        }
        Object obj2 = dVar.f109168d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f109170f;
        if (i11 == 0) {
            ResultKt.n(obj2);
            ReentrantLock reentrantLock = this.f109155n;
            reentrantLock.lock();
            try {
                if (I()) {
                    throw N0();
                }
                if (this.f109154m == -1) {
                    this.f109157p = e10;
                }
                List<? extends n<E>> list = this.f109156o;
                reentrantLock.unlock();
                obj = e10;
                it = list.iterator();
                eVar = this;
                if (it.hasNext()) {
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) dVar.f109167c;
            Object obj3 = dVar.f109166b;
            eVar = (e) dVar.f109165a;
            ResultKt.n(obj2);
            if (((Boolean) obj2).booleanValue() && eVar.I()) {
                throw eVar.N0();
            }
            obj = obj3;
            if (it.hasNext()) {
                n nVar = (n) it.next();
                dVar.f109165a = eVar;
                dVar.f109166b = obj;
                dVar.f109167c = it;
                dVar.f109170f = 1;
                Object objW1 = nVar.W1(obj, dVar);
                if (objW1 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj3 = obj;
                obj2 = objW1;
                if (((Boolean) obj2).booleanValue()) {
                }
                obj = obj3;
                if (it.hasNext()) {
                    return Unit.f107790a;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.channels.n
    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f109157p != f.f109173a ? androidx.camera.core.impl.d.a(new StringBuilder("CONFLATED_ELEMENT="), this.f109157p, "; ") : "");
        sb2.append("BROADCAST=<");
        sb2.append(super.toString());
        sb2.append(">; SUBSCRIBERS=");
        sb2.append(CollectionsKt.r3(this.f109156o, ";", "<", ">", 0, null, null, 56, null));
        return sb2.toString();
    }
}