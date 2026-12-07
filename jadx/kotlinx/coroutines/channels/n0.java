package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: TickerChannels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a.\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000e\u001a.\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"", "delayMillis", "initialDelayMillis", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/channels/o0;", "mode", "Lkotlinx/coroutines/channels/l0;", "", "e", "(JJLkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/o0;)Lkotlinx/coroutines/channels/l0;", "Lkotlinx/coroutines/channels/m0;", "channel", "d", "(JJLkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTickerChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TickerChannels.kt\nkotlinx/coroutines/channels/TickerChannelsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class n0 {

    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 1, 1, 2, 2}, l = {102, 104, 105}, m = "fixedDelayTicker", n = {"channel", "delayMillis", "channel", "delayMillis", "channel", "delayMillis"}, s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f109232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f109234c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109235d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109234c = obj;
            this.f109235d |= Integer.MIN_VALUE;
            return n0.c(0L, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {80, org.objectweb.asm.w.f117749w1, 90, org.objectweb.asm.w.E1}, m = "fixedPeriodTicker", n = {"channel", "delayMillis", "deadline", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs"}, s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f109236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f109237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109239d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109240e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109239d = obj;
            this.f109240e |= Integer.MIN_VALUE;
            return n0.d(0L, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt$ticker$3", f = "TickerChannels.kt", i = {}, l = {org.objectweb.asm.d0.f117360p, org.objectweb.asm.d0.f117361q}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<j0<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f109241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f109242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o0 f109243c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f109244d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f109245e;

        /* JADX INFO: compiled from: TickerChannels.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f109246a;

            static {
                int[] iArr = new int[o0.values().length];
                try {
                    iArr[o0.FIXED_PERIOD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o0.FIXED_DELAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f109246a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(o0 o0Var, long j10, long j11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f109243c = o0Var;
            this.f109244d = j10;
            this.f109245e = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f109243c, this.f109244d, this.f109245e, continuation);
            cVar.f109242b = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (kotlinx.coroutines.channels.n0.c(r4, r6, r8, r10) == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        
            if (kotlinx.coroutines.channels.n0.d(r1, r3, r11, r10) == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109241a;
            if (i10 == 0) {
                ResultKt.n(obj);
                j0 j0Var = (j0) this.f109242b;
                int i11 = a.f109246a[this.f109243c.ordinal()];
                if (i11 == 1) {
                    long j10 = this.f109244d;
                    long j11 = this.f109245e;
                    m0 m0VarC = j0Var.c();
                    this.f109241a = 1;
                } else {
                    if (i11 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    long j12 = this.f109244d;
                    long j13 = this.f109245e;
                    m0 m0VarC2 = j0Var.c();
                    this.f109241a = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j0<? super Unit> j0Var, Continuation<? super Unit> continuation) {
            return ((c) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        if (kotlinx.coroutines.c1.b(r6, r0) != r1) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007b -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(long j10, long j11, m0<? super Unit> m0Var, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        m0<? super Unit> m0Var2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f109235d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f109235d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f109234c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f109235d;
        if (i11 == 0) {
            ResultKt.n(obj);
            aVar.f109233b = m0Var;
            aVar.f109232a = j10;
            aVar.f109235d = 1;
            if (c1.b(j11, aVar) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 == 1) {
            j10 = aVar.f109232a;
            m0Var = (m0) aVar.f109233b;
            ResultKt.n(obj);
        } else if (i11 == 2) {
            j10 = aVar.f109232a;
            m0Var2 = (m0) aVar.f109233b;
            ResultKt.n(obj);
            aVar.f109233b = m0Var2;
            aVar.f109232a = j10;
            aVar.f109235d = 3;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = aVar.f109232a;
            m0Var2 = (m0) aVar.f109233b;
            ResultKt.n(obj);
            m0Var = m0Var2;
        }
        Unit unit = Unit.f107790a;
        aVar.f109233b = m0Var;
        aVar.f109232a = j10;
        aVar.f109235d = 2;
        if (m0Var.r0(unit, aVar) != coroutineSingletons) {
            m0Var2 = m0Var;
            aVar.f109233b = m0Var2;
            aVar.f109232a = j10;
            aVar.f109235d = 3;
        }
        return coroutineSingletons;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f9, code lost:
    
        if (kotlinx.coroutines.c1.b(r13 / 1000000, r1) != r2) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00e7 -> B:19:0x0047). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00f9 -> B:18:0x0042). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(long j10, long j11, m0<? super Unit> m0Var, Continuation<? super Unit> continuation) throws Throwable {
        b bVar;
        m0<? super Unit> m0Var2;
        long j12;
        long j13;
        long jD;
        long j14;
        long j15;
        m0<? super Unit> m0Var3;
        long j16;
        Unit unit;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f109240e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f109240e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f109239d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f109240e;
        if (i11 == 0) {
            ResultKt.n(obj);
            kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
            long jB = (bVarA != null ? bVarA.b() : System.nanoTime()) + u1.d(j11);
            m0Var2 = m0Var;
            bVar.f109238c = m0Var2;
            j12 = j10;
            bVar.f109236a = j12;
            bVar.f109237b = jB;
            bVar.f109240e = 1;
            if (c1.b(j11, bVar) != coroutineSingletons) {
                j13 = jB;
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                j15 = bVar.f109237b;
                j14 = bVar.f109236a;
                m0Var3 = (m0) bVar.f109238c;
                ResultKt.n(obj);
                kotlinx.coroutines.b bVarA2 = kotlinx.coroutines.c.a();
                if (bVarA2 == null) {
                }
                j16 = j14 - jB;
                if (j16 < 0) {
                }
                if (j16 == 0) {
                    bVar.f109238c = m0Var3;
                    bVar.f109236a = j14;
                    bVar.f109237b = j15;
                    bVar.f109240e = 4;
                }
                m0Var2 = m0Var3;
                long j17 = j13 + jD;
                unit = Unit.f107790a;
                bVar.f109238c = m0Var2;
                bVar.f109236a = j17;
                bVar.f109237b = jD;
                bVar.f109240e = 2;
                if (m0Var2.r0(unit, bVar) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i11 != 3 && i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j15 = bVar.f109237b;
            j14 = bVar.f109236a;
            m0Var3 = (m0) bVar.f109238c;
            ResultKt.n(obj);
            long j18 = j14;
            jD = j15;
            j13 = j18;
            m0Var2 = m0Var3;
            long j172 = j13 + jD;
            unit = Unit.f107790a;
            bVar.f109238c = m0Var2;
            bVar.f109236a = j172;
            bVar.f109237b = jD;
            bVar.f109240e = 2;
            if (m0Var2.r0(unit, bVar) != coroutineSingletons) {
                long j19 = jD;
                j14 = j172;
                j15 = j19;
                m0Var3 = m0Var2;
                kotlinx.coroutines.b bVarA22 = kotlinx.coroutines.c.a();
                long jB2 = bVarA22 == null ? bVarA22.b() : System.nanoTime();
                j16 = j14 - jB2;
                if (j16 < 0) {
                    j16 = 0;
                }
                if (j16 == 0 || j15 == 0) {
                    bVar.f109238c = m0Var3;
                    bVar.f109236a = j14;
                    bVar.f109237b = j15;
                    bVar.f109240e = 4;
                } else {
                    long j20 = j15 - ((jB2 - j14) % j15);
                    long j21 = jB2 + j20;
                    bVar.f109238c = m0Var3;
                    bVar.f109236a = j21;
                    bVar.f109237b = j15;
                    bVar.f109240e = 3;
                    if (c1.b(j20 / 1000000, bVar) != coroutineSingletons) {
                        jD = j15;
                        j13 = j21;
                        m0Var2 = m0Var3;
                        long j1722 = j13 + jD;
                        unit = Unit.f107790a;
                        bVar.f109238c = m0Var2;
                        bVar.f109236a = j1722;
                        bVar.f109237b = jD;
                        bVar.f109240e = 2;
                        if (m0Var2.r0(unit, bVar) != coroutineSingletons) {
                        }
                    }
                }
            }
            return coroutineSingletons;
        }
        j13 = bVar.f109237b;
        long j22 = bVar.f109236a;
        m0<? super Unit> m0Var4 = (m0) bVar.f109238c;
        ResultKt.n(obj);
        m0Var2 = m0Var4;
        j12 = j22;
        jD = u1.d(j12);
        long j17222 = j13 + jD;
        unit = Unit.f107790a;
        bVar.f109238c = m0Var2;
        bVar.f109236a = j17222;
        bVar.f109237b = jD;
        bVar.f109240e = 2;
        if (m0Var2.r0(unit, bVar) != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    @qd.l
    @b3
    public static final l0<Unit> e(long j10, long j11, @qd.l CoroutineContext coroutineContext, @qd.l o0 o0Var) {
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.compose.ui.input.pointer.v.a("Expected non-negative delay, but has ", j10, " ms").toString());
        }
        if (j11 >= 0) {
            return h0.e(d2.f109322a, j1.g().P(coroutineContext), 0, new c(o0Var, j10, j11, null));
        }
        throw new IllegalArgumentException(androidx.compose.ui.input.pointer.v.a("Expected non-negative initial delay, but has ", j11, " ms").toString());
    }

    public static /* synthetic */ l0 f(long j10, long j11, CoroutineContext coroutineContext, o0 o0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j11 = j10;
        }
        if ((i10 & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        if ((i10 & 8) != 0) {
            o0Var = o0.FIXED_PERIOD;
        }
        return e(j10, j11, coroutineContext, o0Var);
    }
}