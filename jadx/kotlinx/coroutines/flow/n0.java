package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.o2;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010 \n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u0001uB\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001e2\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J/\u0010.\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u0010\u0015J\u0019\u00102\u001a\u0004\u0018\u00010\u001a2\u0006\u00101\u001a\u00020\u0003H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0004\u0018\u00010\u001a2\u0006\u00106\u001a\u00020\u0016H\u0002¢\u0006\u0004\b7\u00108J\u0018\u00109\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b9\u0010:J3\u0010=\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010;0\u001e2\u0014\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010;0\u001eH\u0002¢\u0006\u0004\b=\u0010>J\u001e\u0010B\u001a\u00020A2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0096@¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\bD\u0010\u0011J\u0018\u0010E\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0096@¢\u0006\u0004\bE\u0010%J\u000f\u0010F\u001a\u00020\u0016H\u0000¢\u0006\u0004\bF\u0010GJ%\u0010I\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010;0\u001e2\u0006\u0010H\u001a\u00020\u0016H\u0000¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0003H\u0014¢\u0006\u0004\bK\u0010LJ\u001f\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e2\u0006\u0010M\u001a\u00020\u0007H\u0014¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0013H\u0016¢\u0006\u0004\bP\u0010\u0015J-\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000T2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bU\u0010VR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010WR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010WR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010]\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010$R\u0016\u0010a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010$R\u0016\u0010c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010WR\u0016\u0010e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010WR\u0014\u0010g\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010GR\u0014\u0010j\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010k\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010iR\u0014\u0010m\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010GR\u0014\u0010o\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010GR\u001a\u0010s\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\br\u0010\u0015\u001a\u0004\bp\u0010qR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00028\u00000t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010v¨\u0006x"}, d2 = {"Lkotlinx/coroutines/flow/n0;", "T", "Lkotlinx/coroutines/flow/internal/a;", "Lkotlinx/coroutines/flow/p0;", "Lkotlinx/coroutines/flow/h0;", "Lkotlinx/coroutines/flow/c;", "Lkotlinx/coroutines/flow/internal/p;", "", "replay", "bufferCapacity", "Lkotlinx/coroutines/channels/j;", "onBufferOverflow", "<init>", "(IILkotlinx/coroutines/channels/j;)V", "value", "", "V", "(Ljava/lang/Object;)Z", "W", "", "H", "()V", "", "newHead", "E", "(J)V", "", "item", "K", "(Ljava/lang/Object;)V", "", "curBuffer", "curSize", "newSize", "U", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "J", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/n0$a;", "emitter", "B", "(Lkotlinx/coroutines/flow/n0$a;)V", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "Z", "(JJJJ)V", "C", "slot", "Y", "(Lkotlinx/coroutines/flow/p0;)Ljava/lang/Object;", "X", "(Lkotlinx/coroutines/flow/p0;)J", "index", "Q", "(J)Ljava/lang/Object;", "A", "(Lkotlinx/coroutines/flow/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/Continuation;", "resumesIn", "L", "([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "emit", "b0", "()J", "oldIndex", "a0", "(J)[Lkotlin/coroutines/Continuation;", "F", "()Lkotlinx/coroutines/flow/p0;", "size", "G", "(I)[Lkotlinx/coroutines/flow/p0;", "d", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Lkotlinx/coroutines/flow/i;", "b", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/i;", "I", "f", "g", "Lkotlinx/coroutines/channels/j;", "h", "[Ljava/lang/Object;", "buffer", "i", "replayIndex", "j", "minCollectorIndex", "k", "bufferSize", "l", "queueSize", "N", "head", "S", "()I", "replaySize", "totalSize", "M", "bufferEndIndex", "R", "queueEndIndex", "O", "()Ljava/lang/Object;", "P", "lastReplayedLocked", "", "a", "()Ljava/util/List;", "replayCache", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,746:1\n27#2:747\n27#2:750\n27#2:769\n27#2:773\n27#2:782\n27#2:793\n27#2:804\n16#3:748\n16#3:751\n16#3:770\n16#3:774\n16#3:783\n16#3:794\n16#3:805\n326#4:749\n1#5:752\n91#6,2:753\n93#6,2:756\n95#6:759\n91#6,2:775\n93#6,2:778\n95#6:781\n91#6,2:797\n93#6,2:800\n95#6:803\n13346#7:755\n13347#7:758\n13346#7:777\n13347#7:780\n13346#7:799\n13347#7:802\n351#8,9:760\n360#8,2:771\n351#8,9:784\n360#8,2:795\n*S KotlinDebug\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n*L\n366#1:747\n406#1:750\n500#1:769\n521#1:773\n641#1:782\n676#1:793\n704#1:804\n366#1:748\n406#1:751\n500#1:770\n521#1:774\n641#1:783\n676#1:794\n704#1:805\n388#1:749\n468#1:753,2\n468#1:756,2\n468#1:759\n544#1:775,2\n544#1:778,2\n544#1:781\n691#1:797,2\n691#1:800,2\n691#1:803\n468#1:755\n468#1:758\n544#1:777\n544#1:780\n691#1:799\n691#1:802\n498#1:760,9\n498#1:771,2\n675#1:784,9\n675#1:795,2\n*E\n"})
public class n0<T> extends kotlinx.coroutines.flow.internal.a<p0> implements h0<T>, kotlinx.coroutines.flow.c<T>, kotlinx.coroutines.flow.internal.p<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f110060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f110061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.j f110062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private Object[] f110063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f110064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f110065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f110066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f110067l;

    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lkotlinx/coroutines/flow/n0$a;", "Lkotlinx/coroutines/m1;", "Lkotlinx/coroutines/flow/n0;", "flow", "", "index", "", "value", "Lkotlin/coroutines/Continuation;", "", "cont", "<init>", "(Lkotlinx/coroutines/flow/n0;JLjava/lang/Object;Lkotlin/coroutines/Continuation;)V", "dispose", "()V", "a", "Lkotlinx/coroutines/flow/n0;", "b", "J", "c", "Ljava/lang/Object;", "d", "Lkotlin/coroutines/Continuation;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a implements m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final n0<?> f110068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        public long f110069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        @JvmField
        public final Object f110070c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public final Continuation<Unit> f110071d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l n0<?> n0Var, long j10, @qd.m Object obj, @qd.l Continuation<? super Unit> continuation) {
            this.f110068a = n0Var;
            this.f110069b = j10;
            this.f110070c = obj;
            this.f110071d = continuation;
        }

        @Override // kotlinx.coroutines.m1
        public void dispose() {
            this.f110068a.B(this);
        }
    }

    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f110072a;

        static {
            int[] iArr = new int[kotlinx.coroutines.channels.j.values().length];
            try {
                iArr[kotlinx.coroutines.channels.j.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kotlinx.coroutines.channels.j.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kotlinx.coroutines.channels.j.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f110072a = iArr;
        }
    }

    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {387, 394, 397}, m = "collect$suspendImpl", n = {"$this", "collector", "slot", "$this", "collector", "slot", "collectorJob", "$this", "collector", "slot", "collectorJob"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class c<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f110074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f110075c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f110076d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f110077e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ n0<T> f110078f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f110079g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n0<T> n0Var, Continuation<? super c> continuation) {
            super(continuation);
            this.f110078f = n0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110077e = obj;
            this.f110079g |= Integer.MIN_VALUE;
            return n0.D(this.f110078f, null, this);
        }
    }

    public n0(int i10, int i11, @qd.l kotlinx.coroutines.channels.j jVar) {
        this.f110060e = i10;
        this.f110061f = i11;
        this.f110062g = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object A(p0 p0Var, Continuation<? super Unit> continuation) {
        Unit unit;
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        synchronized (this) {
            try {
                if (X(p0Var) < 0) {
                    p0Var.f110086b = pVar;
                } else {
                    Result.Companion companion = Result.f107742b;
                    pVar.resumeWith(Unit.f107790a);
                }
                unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objX = pVar.x();
        return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(a aVar) {
        synchronized (this) {
            if (aVar.f110069b < N()) {
                return;
            }
            Object[] objArr = this.f110063h;
            Intrinsics.m(objArr);
            if (o0.f(objArr, aVar.f110069b) != aVar) {
                return;
            }
            o0.g(objArr, aVar.f110069b, o0.f110084a);
            C();
            Unit unit = Unit.f107790a;
        }
    }

    private final void C() {
        if (this.f110061f != 0 || this.f110067l > 1) {
            Object[] objArr = this.f110063h;
            Intrinsics.m(objArr);
            while (this.f110067l > 0 && o0.f(objArr, (N() + ((long) T())) - 1) == o0.f110084a) {
                this.f110067l--;
                o0.g(objArr, N() + ((long) T()), null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        if (((kotlinx.coroutines.flow.b1) r9).a(r0) == r1) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <T> Object D(n0<T> n0Var, j<? super T> jVar, Continuation<?> continuation) throws Throwable {
        c cVar;
        n0<T> n0Var2;
        Throwable th;
        p0 p0Var;
        j<? super T> jVar2;
        m2 m2Var;
        j jVar3;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f110079g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f110079g = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(n0Var, continuation);
            }
        }
        Object obj = cVar.f110077e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f110079g;
        if (i11 != 0) {
            if (i11 == 1) {
                p0Var = (p0) cVar.f110075c;
                j<? super T> jVar4 = (j) cVar.f110074b;
                n0<T> n0Var3 = (n0) cVar.f110073a;
                try {
                    ResultKt.n(obj);
                    jVar2 = jVar4;
                    n0Var = n0Var3;
                    try {
                        m2Var = (m2) cVar.getContext().e(m2.Z1);
                        jVar3 = jVar2;
                    } catch (Throwable th2) {
                        n0Var2 = n0Var;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    n0Var2 = n0Var3;
                }
            } else {
                if (i11 != 2 && i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m2 m2Var2 = (m2) cVar.f110076d;
                p0Var = (p0) cVar.f110075c;
                j jVar5 = (j) cVar.f110074b;
                n0Var2 = (n0) cVar.f110073a;
                try {
                    ResultKt.n(obj);
                    jVar3 = jVar5;
                    m2Var = m2Var2;
                    n0Var = n0Var2;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            n0Var2.l(p0Var);
            throw th;
        }
        ResultKt.n(obj);
        p0 p0Var2 = (p0) n0Var.g();
        try {
            if (jVar instanceof b1) {
                cVar.f110073a = n0Var;
                cVar.f110074b = jVar;
                cVar.f110075c = p0Var2;
                cVar.f110079g = 1;
            }
            jVar2 = jVar;
            p0Var = p0Var2;
            m2Var = (m2) cVar.getContext().e(m2.Z1);
            jVar3 = jVar2;
        } catch (Throwable th5) {
            n0Var2 = n0Var;
            th = th5;
            p0Var = p0Var2;
        }
        while (true) {
            Object objY = n0Var.Y(p0Var);
            if (objY == o0.f110084a) {
                cVar.f110073a = n0Var;
                cVar.f110074b = jVar3;
                cVar.f110075c = p0Var;
                cVar.f110076d = m2Var;
                cVar.f110079g = 2;
                if (n0Var.A(p0Var, cVar) == coroutineSingletons) {
                    break;
                }
            } else {
                if (m2Var != null) {
                    o2.z(m2Var);
                }
                cVar.f110073a = n0Var;
                cVar.f110074b = jVar3;
                cVar.f110075c = p0Var;
                cVar.f110076d = m2Var;
                cVar.f110079g = 3;
                if (jVar3.emit(objY, cVar) == coroutineSingletons) {
                    break;
                }
            }
        }
        return coroutineSingletons;
    }

    private final void E(long j10) {
        kotlinx.coroutines.flow.internal.c[] cVarArrF;
        if (kotlinx.coroutines.flow.internal.a.c(this) != 0 && (cVarArrF = kotlinx.coroutines.flow.internal.a.f(this)) != null) {
            for (kotlinx.coroutines.flow.internal.c cVar : cVarArrF) {
                if (cVar != null) {
                    p0 p0Var = (p0) cVar;
                    long j11 = p0Var.f110085a;
                    if (j11 >= 0 && j11 < j10) {
                        p0Var.f110085a = j10;
                    }
                }
            }
        }
        this.f110065j = j10;
    }

    private final void H() {
        Object[] objArr = this.f110063h;
        Intrinsics.m(objArr);
        o0.g(objArr, N(), null);
        this.f110066k--;
        long jN = N() + 1;
        if (this.f110064i < jN) {
            this.f110064i = jN;
        }
        if (this.f110065j < jN) {
            E(jN);
        }
    }

    static <T> Object I(n0<T> n0Var, T t10, Continuation<? super Unit> continuation) throws Throwable {
        if (n0Var.e(t10)) {
            return Unit.f107790a;
        }
        Object objJ = n0Var.J(t10, continuation);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object J(T t10, Continuation<? super Unit> continuation) throws Throwable {
        Throwable th;
        Continuation<Unit>[] continuationArrL;
        a aVar;
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        Continuation<Unit>[] continuationArrL2 = kotlinx.coroutines.flow.internal.b.f109819a;
        synchronized (this) {
            try {
                if (V(t10)) {
                    try {
                        Result.Companion companion = Result.f107742b;
                        pVar.resumeWith(Unit.f107790a);
                        continuationArrL = L(continuationArrL2);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        a aVar2 = new a(this, N() + ((long) T()), t10, pVar);
                        K(aVar2);
                        this.f110067l++;
                        if (this.f110061f == 0) {
                            continuationArrL2 = L(continuationArrL2);
                        }
                        continuationArrL = continuationArrL2;
                        aVar = aVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    kotlinx.coroutines.r.a(pVar, aVar);
                }
                for (Continuation<Unit> continuation2 : continuationArrL) {
                    if (continuation2 != null) {
                        Result.Companion companion2 = Result.f107742b;
                        continuation2.resumeWith(Unit.f107790a);
                    }
                }
                Object objX = pVar.x();
                return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(Object obj) {
        int iT = T();
        Object[] objArrU = this.f110063h;
        if (objArrU == null) {
            objArrU = U(null, 0, 2);
        } else if (iT >= objArrU.length) {
            objArrU = U(objArrU, iT, objArrU.length * 2);
        }
        o0.g(objArrU, N() + ((long) iT), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation<kotlin.Unit>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Continuation<Unit>[] L(Continuation<Unit>[] continuationArr) {
        kotlinx.coroutines.flow.internal.c[] cVarArrF;
        p0 p0Var;
        Continuation<? super Unit> continuation;
        int length = continuationArr.length;
        if (kotlinx.coroutines.flow.internal.a.c(this) != 0 && (cVarArrF = kotlinx.coroutines.flow.internal.a.f(this)) != null) {
            int length2 = cVarArrF.length;
            int i10 = 0;
            continuationArr = continuationArr;
            while (i10 < length2) {
                kotlinx.coroutines.flow.internal.c cVar = cVarArrF[i10];
                if (cVar != null && (continuation = (p0Var = (p0) cVar).f110086b) != null && X(p0Var) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) continuationArr, Math.max(2, continuationArr.length * 2));
                        Intrinsics.o(objArrCopyOf, "copyOf(...)");
                        continuationArr = objArrCopyOf;
                    }
                    ((Continuation[]) continuationArr)[length] = continuation;
                    p0Var.f110086b = null;
                    length++;
                }
                i10++;
                continuationArr = continuationArr;
            }
        }
        return (Continuation[]) continuationArr;
    }

    private final long M() {
        return N() + ((long) this.f110066k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long N() {
        return Math.min(this.f110065j, this.f110064i);
    }

    protected static /* synthetic */ void P() {
    }

    private final Object Q(long j10) {
        Object[] objArr = this.f110063h;
        Intrinsics.m(objArr);
        Object objF = o0.f(objArr, j10);
        return objF instanceof a ? ((a) objF).f110070c : objF;
    }

    private final long R() {
        return N() + ((long) this.f110066k) + ((long) this.f110067l);
    }

    private final int S() {
        return (int) ((N() + ((long) this.f110066k)) - this.f110064i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int T() {
        return this.f110066k + this.f110067l;
    }

    private final Object[] U(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f110063h = objArr2;
        if (objArr != null) {
            long jN = N();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jN;
                o0.g(objArr2, j10, o0.f(objArr, j10));
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean V(T t10) {
        if (m() == 0) {
            W(t10);
            return true;
        }
        if (this.f110066k >= this.f110061f && this.f110065j <= this.f110064i) {
            int i10 = b.f110072a[this.f110062g.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        K(t10);
        int i11 = this.f110066k + 1;
        this.f110066k = i11;
        if (i11 > this.f110061f) {
            H();
        }
        if (S() > this.f110060e) {
            Z(this.f110064i + 1, this.f110065j, M(), R());
        }
        return true;
    }

    private final boolean W(T t10) {
        if (this.f110060e == 0) {
            return true;
        }
        K(t10);
        int i10 = this.f110066k + 1;
        this.f110066k = i10;
        if (i10 > this.f110060e) {
            H();
        }
        this.f110065j = N() + ((long) this.f110066k);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long X(p0 p0Var) {
        long j10 = p0Var.f110085a;
        if (j10 >= M() && (this.f110061f > 0 || j10 > N() || this.f110067l == 0)) {
            return -1L;
        }
        return j10;
    }

    private final Object Y(p0 p0Var) {
        Object obj;
        Continuation<Unit>[] continuationArrA0 = kotlinx.coroutines.flow.internal.b.f109819a;
        synchronized (this) {
            try {
                long jX = X(p0Var);
                if (jX < 0) {
                    obj = o0.f110084a;
                } else {
                    long j10 = p0Var.f110085a;
                    Object objQ = Q(jX);
                    p0Var.f110085a = jX + 1;
                    continuationArrA0 = a0(j10);
                    obj = objQ;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation<Unit> continuation : continuationArrA0) {
            if (continuation != null) {
                Result.Companion companion = Result.f107742b;
                continuation.resumeWith(Unit.f107790a);
            }
        }
        return obj;
    }

    private final void Z(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jN = N(); jN < jMin; jN++) {
            Object[] objArr = this.f110063h;
            Intrinsics.m(objArr);
            o0.g(objArr, jN, null);
        }
        this.f110064i = j10;
        this.f110065j = j11;
        this.f110066k = (int) (j12 - jMin);
        this.f110067l = (int) (j13 - j12);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.a
    @qd.l
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public p0 i() {
        return new p0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.a
    @qd.l
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public p0[] j(int i10) {
        return new p0[i10];
    }

    protected final T O() {
        Object[] objArr = this.f110063h;
        Intrinsics.m(objArr);
        return (T) o0.f(objArr, (this.f110064i + ((long) S())) - 1);
    }

    @Override // kotlinx.coroutines.flow.m0
    @qd.l
    public List<T> a() {
        synchronized (this) {
            int iS = S();
            if (iS == 0) {
                return EmptyList.f107855a;
            }
            ArrayList arrayList = new ArrayList(iS);
            Object[] objArr = this.f110063h;
            Intrinsics.m(objArr);
            for (int i10 = 0; i10 < iS; i10++) {
                arrayList.add(o0.f(objArr, this.f110064i + ((long) i10)));
            }
            return arrayList;
        }
    }

    @qd.l
    public final Continuation<Unit>[] a0(long j10) {
        long j11;
        long j12;
        long j13;
        kotlinx.coroutines.flow.internal.c[] cVarArrF;
        if (j10 > this.f110065j) {
            return kotlinx.coroutines.flow.internal.b.f109819a;
        }
        long jN = N();
        long j14 = ((long) this.f110066k) + jN;
        if (this.f110061f == 0 && this.f110067l > 0) {
            j14++;
        }
        if (kotlinx.coroutines.flow.internal.a.c(this) != 0 && (cVarArrF = kotlinx.coroutines.flow.internal.a.f(this)) != null) {
            for (kotlinx.coroutines.flow.internal.c cVar : cVarArrF) {
                if (cVar != null) {
                    long j15 = ((p0) cVar).f110085a;
                    if (j15 >= 0 && j15 < j14) {
                        j14 = j15;
                    }
                }
            }
        }
        if (j14 <= this.f110065j) {
            return kotlinx.coroutines.flow.internal.b.f109819a;
        }
        long jM = M();
        int iMin = m() > 0 ? Math.min(this.f110067l, this.f110061f - ((int) (jM - j14))) : this.f110067l;
        Continuation<Unit>[] continuationArr = kotlinx.coroutines.flow.internal.b.f109819a;
        long j16 = ((long) this.f110067l) + jM;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.f110063h;
            Intrinsics.m(objArr);
            j13 = 1;
            long j17 = jM;
            int i10 = 0;
            while (true) {
                if (jM >= j16) {
                    j11 = jN;
                    j12 = j14;
                    jM = j17;
                    break;
                }
                Object objF = o0.f(objArr, jM);
                j11 = jN;
                kotlinx.coroutines.internal.x0 x0Var = o0.f110084a;
                if (objF != x0Var) {
                    Intrinsics.n(objF, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objF;
                    int i11 = i10 + 1;
                    j12 = j14;
                    continuationArr[i10] = aVar.f110071d;
                    o0.g(objArr, jM, x0Var);
                    o0.g(objArr, j17, aVar.f110070c);
                    long j18 = j17 + 1;
                    if (i11 >= iMin) {
                        jM = j18;
                        break;
                    }
                    i10 = i11;
                    j17 = j18;
                } else {
                    j12 = j14;
                }
                jM++;
                jN = j11;
                j14 = j12;
            }
        } else {
            j11 = jN;
            j12 = j14;
            j13 = 1;
        }
        Continuation<Unit>[] continuationArr2 = continuationArr;
        int i12 = (int) (jM - j11);
        long j19 = m() == 0 ? jM : j12;
        long jMax = Math.max(this.f110064i, jM - ((long) Math.min(this.f110060e, i12)));
        if (this.f110061f == 0 && jMax < j16) {
            Object[] objArr2 = this.f110063h;
            Intrinsics.m(objArr2);
            if (Intrinsics.g(o0.f(objArr2, jMax), o0.f110084a)) {
                jM += j13;
                jMax += j13;
            }
        }
        Z(jMax, j19, jM, j16);
        C();
        return !(continuationArr2.length == 0) ? L(continuationArr2) : continuationArr2;
    }

    @Override // kotlinx.coroutines.flow.internal.p
    @qd.l
    public i<T> b(@qd.l CoroutineContext coroutineContext, int i10, @qd.l kotlinx.coroutines.channels.j jVar) {
        return o0.e(this, coroutineContext, i10, jVar);
    }

    public final long b0() {
        long j10 = this.f110064i;
        if (j10 < this.f110065j) {
            this.f110065j = j10;
        }
        return j10;
    }

    @Override // kotlinx.coroutines.flow.m0, kotlinx.coroutines.flow.i
    @qd.m
    public Object collect(@qd.l j<? super T> jVar, @qd.l Continuation<?> continuation) {
        return D(this, jVar, continuation);
    }

    @Override // kotlinx.coroutines.flow.h0
    public void d() throws Throwable {
        synchronized (this) {
            try {
                try {
                    Z(M(), this.f110065j, M(), R());
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.h0
    public boolean e(T t10) {
        int i10;
        boolean z10;
        Continuation<Unit>[] continuationArrL = kotlinx.coroutines.flow.internal.b.f109819a;
        synchronized (this) {
            if (V(t10)) {
                continuationArrL = L(continuationArrL);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (Continuation<Unit> continuation : continuationArrL) {
            if (continuation != null) {
                Result.Companion companion = Result.f107742b;
                continuation.resumeWith(Unit.f107790a);
            }
        }
        return z10;
    }

    @Override // kotlinx.coroutines.flow.h0, kotlinx.coroutines.flow.j
    @qd.m
    public Object emit(T t10, @qd.l Continuation<? super Unit> continuation) {
        return I(this, t10, continuation);
    }
}