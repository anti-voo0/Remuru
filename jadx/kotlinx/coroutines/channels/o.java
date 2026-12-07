package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.internal.c1;
import kotlinx.coroutines.internal.x0;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b?\u001a3\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001ax\u0010\u0017\u001a\u00020\u0016\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002O\b\u0002\u0010\u0015\u001aI\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0000\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0000\u0010\u001b\u001a\u001f\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010!\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"\"\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010)\u001a\u00020\u00198\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b'\u0010(\"\u0014\u0010+\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(\"\u0014\u0010.\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010-\"\u0014\u00100\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010-\"\u0014\u00104\u001a\u0002018\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b2\u00103\"\u0014\u00106\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103\"\u0014\u00108\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00103\"\u0014\u0010:\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00103\"\u0014\u0010<\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00103\"\u0014\u0010>\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00103\"\u0014\u0010@\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00103\"\u0014\u0010B\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00103\"\u001a\u0010F\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u00103\u001a\u0004\bD\u0010E\"\u0014\u0010H\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00103\"\u0014\u0010J\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u00103\"\u0014\u0010L\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00103\"\u0014\u0010N\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010(\"\u0014\u0010P\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\bO\u0010(\"\u0014\u0010R\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\bQ\u0010(\"\u0014\u0010T\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\bS\u0010(\"\u0014\u0010U\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010(\"\u0014\u0010V\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010(\"\u0014\u0010W\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00103\"\u0014\u0010X\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00103\"\u0014\u0010Y\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u00103\"\u0014\u0010[\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u00103\"\u0014\u0010]\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\\\u0010(\"\u0014\u0010_\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b^\u0010(\"\u0014\u0010a\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b`\u0010(\"\u0014\u0010b\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0000\u0010(\"\u0014\u0010c\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010(\"\u0014\u0010e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bd\u0010-\"\u0014\u0010g\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bf\u0010-\"\u0014\u0010h\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010-\"\u0019\u0010j\u001a\u00020\u0002*\u00020\u00028Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010i\"\u0019\u0010l\u001a\u00020\u0019*\u00020\u00028Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010k\"\u0019\u0010m\u001a\u00020\u0002*\u00020\u00028Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010i\"\u0019\u0010o\u001a\u00020\u0016*\u00020\u00028Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010n¨\u0006p"}, d2 = {"E", "Lkotlin/reflect/KFunction2;", "", "Lkotlinx/coroutines/channels/u;", "y", "()Lkotlin/reflect/KFunction;", "id", "prev", "x", "(JLkotlinx/coroutines/channels/u;)Lkotlinx/coroutines/channels/u;", "T", "Lkotlinx/coroutines/n;", "value", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "", "onCancellation", "", "F", "(Lkotlinx/coroutines/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Z", "", "capacity", "(I)J", "counter", "closeStatus", "w", "(JI)J", "pauseEB", "v", "(JZ)J", "", "a", "Lkotlinx/coroutines/channels/u;", "NULL_SEGMENT", "b", "I", "SEGMENT_SIZE", "c", "EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS", "d", "J", "BUFFER_END_RENDEZVOUS", "e", "BUFFER_END_UNLIMITED", "Lkotlinx/coroutines/internal/x0;", "f", "Lkotlinx/coroutines/internal/x0;", "BUFFERED", "g", "IN_BUFFER", "h", "RESUMING_BY_RCV", "i", "RESUMING_BY_EB", "j", "POISONED", "k", "DONE_RCV", "l", "INTERRUPTED_SEND", "m", "INTERRUPTED_RCV", "n", "z", "()Lkotlinx/coroutines/internal/x0;", "CHANNEL_CLOSED", "o", "SUSPEND", "p", "SUSPEND_NO_WAITER", "q", "FAILED", "r", "RESULT_RENDEZVOUS", "s", "RESULT_BUFFERED", "t", "RESULT_SUSPEND", "u", "RESULT_SUSPEND_NO_WAITER", "RESULT_CLOSED", "RESULT_FAILED", "NO_RECEIVE_RESULT", "CLOSE_HANDLER_CLOSED", "CLOSE_HANDLER_INVOKED", "A", "NO_CLOSE_CAUSE", "B", "CLOSE_STATUS_ACTIVE", "C", "CLOSE_STATUS_CANCELLATION_STARTED", "D", "CLOSE_STATUS_CLOSED", "CLOSE_STATUS_CANCELLED", "SENDERS_CLOSE_STATUS_SHIFT", "G", "SENDERS_COUNTER_MASK", "H", "EB_COMPLETED_PAUSE_EXPAND_BUFFERS_BIT", "EB_COMPLETED_COUNTER_MASK", "(J)J", "sendersCounter", "(J)I", "sendersCloseStatus", "ebCompletedCounter", "(J)Z", "ebPauseExpandBuffers", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {
    private static final int B = 0;
    private static final int C = 1;
    private static final int D = 2;
    private static final int E = 3;
    private static final int F = 60;
    private static final long G = 1152921504606846975L;
    private static final long H = 4611686018427387904L;
    private static final long I = 4611686018427387903L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f109250d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f109251e = Long.MAX_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f109264r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f109265s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f109266t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f109267u = 3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f109268v = 4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f109269w = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final u<Object> f109247a = new u<>(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public static final int f109248b = c1.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f109249c = c1.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final x0 f109252f = new x0("BUFFERED");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final x0 f109253g = new x0("SHOULD_BUFFER");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final x0 f109254h = new x0("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final x0 f109255i = new x0("RESUMING_BY_EB");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final x0 f109256j = new x0("POISONED");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final x0 f109257k = new x0("DONE_RCV");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final x0 f109258l = new x0("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final x0 f109259m = new x0("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final x0 f109260n = new x0("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final x0 f109261o = new x0("SUSPEND");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final x0 f109262p = new x0("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final x0 f109263q = new x0("FAILED");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final x0 f109270x = new x0("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final x0 f109271y = new x0("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final x0 f109272z = new x0("CLOSE_HANDLER_INVOKED");

    @qd.l
    private static final x0 A = new x0("NO_CLOSE_CAUSE");

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a<E> extends FunctionReferenceImpl implements Function2<Long, u<E>, u<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f109273a = new a();

        a() {
            super(2, o.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public final u<E> i(long j10, u<E> uVar) {
            return o.x(j10, uVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public Object invoke(Long l10, Object obj) {
            return o.x(l10.longValue(), (u) obj);
        }
    }

    private static final long A(long j10) {
        return j10 & 4611686018427387903L;
    }

    private static final boolean B(long j10) {
        return (j10 & 4611686018427387904L) != 0;
    }

    private static final int C(long j10) {
        return (int) (j10 >> 60);
    }

    private static final long D(long j10) {
        return j10 & G;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long E(int i10) {
        if (i10 == 0) {
            return 0L;
        }
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean F(kotlinx.coroutines.n<? super T> nVar, T t10, Function3<? super Throwable, ? super T, ? super CoroutineContext, Unit> function3) {
        Object objQ0 = nVar.q0(t10, null, function3);
        if (objQ0 == null) {
            return false;
        }
        nVar.O(objQ0);
        return true;
    }

    static /* synthetic */ boolean G(kotlinx.coroutines.n nVar, Object obj, Function3 function3, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            function3 = null;
        }
        return F(nVar, obj, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j10, boolean z10) {
        return (z10 ? 4611686018427387904L : 0L) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> u<E> x(long j10, u<E> uVar) {
        return new u<>(j10, uVar, uVar.G(), 0);
    }

    @qd.l
    public static final <E> KFunction<u<E>> y() {
        return a.f109273a;
    }

    @qd.l
    public static final x0 z() {
        return f109260n;
    }
}