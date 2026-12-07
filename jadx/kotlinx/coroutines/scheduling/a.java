package kotlinx.coroutines.scheduling;

import androidx.camera.camera2.internal.y4;
import androidx.compose.ui.input.pointer.v;
import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.s0;
import kotlinx.coroutines.internal.x0;
import kotlinx.coroutines.w0;

/* JADX INFO: compiled from: CoroutineScheduler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 12\u00020\u00012\u00020\u0002:\u0003N8\u001aB+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00032\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 H\u0082\b¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000eH\u0082\b¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b%\u0010\u001fJ\u001f\u0010(\u001a\u00020 2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010$J\u000f\u0010-\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010\u001cJ+\u0010/\u001a\u0004\u0018\u00010\f*\b\u0018\u00010\u0011R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b1\u0010\u0013J)\u00104\u001a\u00020 2\n\u0010\u0014\u001a\u00060\u0011R\u00020\u00002\u0006\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0003¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\u000e2\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000¢\u0006\u0004\b6\u00107J\u0018\u00108\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b8\u0010\u0019J\u001b\u0010<\u001a\u00020 2\n\u0010;\u001a\u000609j\u0002`:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020 H\u0016¢\u0006\u0004\b>\u0010\"J\u0015\u0010@\u001a\u00020 2\u0006\u0010?\u001a\u00020\u0006¢\u0006\u0004\b@\u0010AJ1\u0010E\u001a\u00020 2\n\u0010B\u001a\u000609j\u0002`:2\f\b\u0002\u0010D\u001a\u00060\u000ej\u0002`C2\b\b\u0002\u0010.\u001a\u00020\u000e¢\u0006\u0004\bE\u0010FJ%\u0010G\u001a\u00020\f2\n\u0010B\u001a\u000609j\u0002`:2\n\u0010D\u001a\u00060\u000ej\u0002`C¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020 ¢\u0006\u0004\bI\u0010\"J\u000f\u0010J\u001a\u00020\bH\u0016¢\u0006\u0004\bJ\u0010KJ\u0015\u0010L\u001a\u00020 2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010OR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010PR\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010QR\u0014\u0010T\u001a\u00020R8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010SR\u0014\u0010U\u001a\u00020R8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010SR\u001e\u0010X\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00000V8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010WR\u0015\u0010Z\u001a\u00020\u00038Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010\u001cR\u0015\u0010\\\u001a\u00020\u00038Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\u001cR\u0011\u0010]\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b]\u0010$R\u000b\u0010_\u001a\u00020^8\u0002X\u0082\u0004R\u000b\u0010`\u001a\u00020^8\u0002X\u0082\u0004R\u000b\u0010b\u001a\u00020a8\u0002X\u0082\u0004¨\u0006c"}, d2 = {"Lkotlinx/coroutines/scheduling/a;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Lkotlinx/coroutines/scheduling/i;", "task", "", "b", "(Lkotlinx/coroutines/scheduling/i;)Z", "Lkotlinx/coroutines/scheduling/a$c;", "L", "()Lkotlinx/coroutines/scheduling/a$c;", "worker", "K", "(Lkotlinx/coroutines/scheduling/a$c;)I", "state", "g", "(J)I", "d", "D", "()I", "k", "C", "()J", "", "i", "()V", "d0", "()Z", "Q", "stateSnapshot", "skipUnpark", "a0", "(JZ)V", "e0", "(J)Z", "g0", "e", "tailDispatch", "c0", "(Lkotlinx/coroutines/scheduling/a$c;Lkotlinx/coroutines/scheduling/i;Z)Lkotlinx/coroutines/scheduling/i;", "h", "oldIndex", "newIndex", "P", "(Lkotlinx/coroutines/scheduling/a$c;II)V", "N", "(Lkotlinx/coroutines/scheduling/a$c;)Z", "c", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "command", "execute", "(Ljava/lang/Runnable;)V", "close", "timeout", "Z", "(J)V", "block", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", "o", "(Ljava/lang/Runnable;ZZ)V", "f", "(Ljava/lang/Runnable;Z)Lkotlinx/coroutines/scheduling/i;", "b0", "toString", "()Ljava/lang/String;", "R", "(Lkotlinx/coroutines/scheduling/i;)V", "a", "I", "J", "Ljava/lang/String;", "Lkotlinx/coroutines/scheduling/e;", "Lkotlinx/coroutines/scheduling/e;", "globalCpuQueue", "globalBlockingQueue", "Lkotlinx/coroutines/internal/s0;", "Lkotlinx/coroutines/internal/s0;", "workers", "v", "createdWorkers", "r", "availableCpuPermits", "isTerminated", "Lkotlinx/atomicfu/AtomicLong;", "parkedWorkersStack", "controlState", "Lkotlinx/atomicfu/AtomicBoolean;", "_isTerminated", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n+ 2 Tasks.kt\nkotlinx/coroutines/scheduling/TasksKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 5 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 6 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n*L\n1#1,1044:1\n286#1:1047\n284#1:1048\n284#1:1049\n286#1:1050\n281#1:1053\n282#1,5:1054\n292#1:1060\n284#1:1061\n285#1:1062\n284#1:1065\n285#1:1066\n281#1:1067\n289#1:1068\n284#1:1069\n284#1:1072\n285#1:1073\n286#1:1074\n77#2:1045\n77#2:1059\n77#2:1070\n1#3:1046\n27#4:1051\n27#4:1063\n16#5:1052\n16#5:1064\n622#6:1071\n*S KotlinDebug\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n*L\n282#1:1047\n289#1:1048\n290#1:1049\n299#1:1050\n348#1:1053\n377#1:1054,5\n400#1:1060\n447#1:1061\n448#1:1062\n484#1:1065\n485#1:1066\n491#1:1067\n500#1:1068\n500#1:1069\n581#1:1072\n582#1:1073\n583#1:1074\n120#1:1045\n397#1:1059\n517#1:1070\n348#1:1051\n480#1:1063\n348#1:1052\n480#1:1064\n524#1:1071\n*E\n"})
public final class a implements Executor, Closeable, AutoCloseable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final C1201a f110601h = new C1201a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f110602i = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f110603j = AtomicLongFieldUpdater.newUpdater(a.class, "controlState$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f110604k = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final x0 f110605l = new x0("NOT_IN_STACK");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f110606m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f110607n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f110608o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f110609p = 21;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f110610q = 2097151;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f110611r = 4398044413952L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f110612s = 42;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f110613t = 9223367638808264704L;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f110614u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f110615v = 2097150;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final long f110616w = 2097151;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final long f110617x = -2097152;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final long f110618y = 2097152;
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public final int f110619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public final int f110620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public final long f110621c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public final String f110622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public final e f110623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public final e f110624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @JvmField
    public final s0<c> f110625g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: kotlinx.coroutines.scheduling.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010\tR\u0014\u0010\u0015\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lkotlinx/coroutines/scheduling/a$a;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/x0;", "NOT_IN_STACK", "Lkotlinx/coroutines/internal/x0;", "", "PARKED", "I", "CLAIMED", "TERMINATED", "BLOCKING_SHIFT", "", "CREATED_MASK", "J", "BLOCKING_MASK", "CPU_PERMITS_SHIFT", "CPU_PERMITS_MASK", "MIN_SUPPORTED_POOL_SIZE", "MAX_SUPPORTED_POOL_SIZE", "PARKED_INDEX_MASK", "PARKED_VERSION_MASK", "PARKED_VERSION_INC", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C1201a {
        private C1201a() {
        }

        public C1201a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f110626a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f110626a = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/scheduling/a$d;", "", "<init>", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d CPU_ACQUIRED = new d("CPU_ACQUIRED", 0);
        public static final d BLOCKING = new d("BLOCKING", 1);
        public static final d PARKING = new d("PARKING", 2);
        public static final d DORMANT = new d("DORMANT", 3);
        public static final d TERMINATED = new d("TERMINATED", 4);

        static {
            d[] dVarArrA = a();
            $VALUES = dVarArrA;
            $ENTRIES = EnumEntriesKt.c(dVarArrA);
        }

        private d(String str, int i10) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{CPU_ACQUIRED, BLOCKING, PARKING, DORMANT, TERMINATED};
        }

        @qd.l
        public static EnumEntries<d> b() {
            return $ENTRIES;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    public a(int i10, int i11, long j10, @qd.l String str) {
        this.f110619a = i10;
        this.f110620b = i11;
        this.f110621c = j10;
        this.f110622d = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(y4.a("Core pool size ", i10, " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Max pool size ", i11, " should be greater than or equals to core pool size ", i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(y4.a("Max pool size ", i11, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(v.a("Idle worker keep alive time ", j10, " must be positive").toString());
        }
        this.f110623e = new e(false);
        this.f110624f = new e(false);
        this.f110625g = new s0<>((i10 + 1) * 2);
        this.controlState$volatile = ((long) i10) << 42;
        this._isTerminated$volatile = 0;
    }

    private final long C() {
        return f110603j.addAndGet(this, 2097152L);
    }

    private final int D() {
        return (int) (f110603j.incrementAndGet(this) & 2097151);
    }

    private final /* synthetic */ void H(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, Function1<? super Long, Unit> function1) {
        while (true) {
            function1.invoke(Long.valueOf(atomicLongFieldUpdater.get(obj)));
        }
    }

    private final int K(c cVar) {
        Object objH = cVar.h();
        while (objH != f110605l) {
            if (objH == null) {
                return 0;
            }
            c cVar2 = (c) objH;
            int iG = cVar2.g();
            if (iG != 0) {
                return iG;
            }
            objH = cVar2.h();
        }
        return -1;
    }

    private final c L() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f110602i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.f110625g.b((int) (2097151 & j10));
            if (cVar == null) {
                return null;
            }
            long j11 = (2097152 + j10) & f110617x;
            int iK = K(cVar);
            if (iK >= 0 && f110602i.compareAndSet(this, j10, ((long) iK) | j11)) {
                cVar.t(f110605l);
                return cVar;
            }
        }
    }

    private final long Q() {
        return f110603j.addAndGet(this, 4398046511104L);
    }

    private final /* synthetic */ void T(long j10) {
        this.controlState$volatile = j10;
    }

    private final /* synthetic */ void V(long j10) {
        this.parkedWorkersStack$volatile = j10;
    }

    private final /* synthetic */ void W(int i10) {
        this._isTerminated$volatile = i10;
    }

    private final void a0(long j10, boolean z10) {
        if (z10 || g0() || e0(j10)) {
            return;
        }
        g0();
    }

    private final boolean b(i iVar) {
        return iVar.f110646b ? this.f110624f.a(iVar) : this.f110623e.a(iVar);
    }

    private final i c0(c cVar, i iVar, boolean z10) {
        d dVar;
        if (cVar == null || (dVar = cVar.f110630c) == d.TERMINATED) {
            return iVar;
        }
        if (!iVar.f110646b && dVar == d.BLOCKING) {
            return iVar;
        }
        cVar.f110634g = true;
        return cVar.f110628a.a(iVar, z10);
    }

    private final int d(long j10) {
        return (int) ((j10 & f110611r) >> 21);
    }

    private final boolean d0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f110603j;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) ((f110613t & j10) >> 42)) == 0) {
                return false;
            }
        } while (!f110603j.compareAndSet(this, j10, j10 - 4398046511104L));
        return true;
    }

    private final int e() {
        synchronized (this.f110625g) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f110603j;
                long j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 & 2097151);
                int i11 = i10 - ((int) ((j10 & f110611r) >> 21));
                if (i11 < 0) {
                    i11 = 0;
                }
                if (i11 >= this.f110619a) {
                    return 0;
                }
                if (i10 >= this.f110620b) {
                    return 0;
                }
                int i12 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i12 <= 0 || this.f110625g.b(i12) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i12);
                this.f110625g.c(i12, cVar);
                if (i12 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i13 = i11 + 1;
                cVar.start();
                return i13;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean e0(long j10) {
        int i10 = ((int) (2097151 & j10)) - ((int) ((j10 & f110611r) >> 21));
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 < this.f110619a) {
            int iE = e();
            if (iE == 1 && this.f110619a > 1) {
                e();
            }
            if (iE > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean f0(a aVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f110603j.get(aVar);
        }
        return aVar.e0(j10);
    }

    private final int g(long j10) {
        return (int) (j10 & 2097151);
    }

    private final boolean g0() {
        c cVarL;
        do {
            cVarL = L();
            if (cVarL == null) {
                return false;
            }
        } while (!c.f110627i.compareAndSet(cVarL, -1, 0));
        LockSupport.unpark(cVarL);
        return true;
    }

    private final c h() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !Intrinsics.g(a.this, this)) {
            return null;
        }
        return cVar;
    }

    private final void i() {
        f110603j.addAndGet(this, f110617x);
    }

    private final int k() {
        return (int) (f110603j.getAndDecrement(this) & 2097151);
    }

    public static /* synthetic */ void p(a aVar, Runnable runnable, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        aVar.o(runnable, z10, z11);
    }

    private final int r() {
        return (int) ((f110603j.get(this) & f110613t) >> 42);
    }

    private final /* synthetic */ long t() {
        return this.controlState$volatile;
    }

    private final int v() {
        return (int) (f110603j.get(this) & 2097151);
    }

    private final /* synthetic */ long x() {
        return this.parkedWorkersStack$volatile;
    }

    private final /* synthetic */ int z() {
        return this._isTerminated$volatile;
    }

    public final boolean N(@qd.l c cVar) {
        long j10;
        long j11;
        int iG;
        if (cVar.h() != f110605l) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f110602i;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            j11 = (2097152 + j10) & f110617x;
            iG = cVar.g();
            cVar.t(this.f110625g.b((int) (2097151 & j10)));
        } while (!f110602i.compareAndSet(this, j10, j11 | ((long) iG)));
        return true;
    }

    public final void P(@qd.l c cVar, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f110602i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iK = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & f110617x;
            if (iK == i10) {
                iK = i11 == 0 ? K(cVar) : i11;
            }
            if (iK >= 0) {
                if (f110602i.compareAndSet(this, j10, j11 | ((long) iK))) {
                    return;
                }
            }
        }
    }

    public final void R(@qd.l i iVar) {
        try {
            iVar.run();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
                if (bVarA != null) {
                    bVarA.f();
                }
            } finally {
                kotlinx.coroutines.b bVarA2 = kotlinx.coroutines.c.a();
                if (bVarA2 != null) {
                    bVarA2.f();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(long j10) throws InterruptedException {
        int i10;
        i iVarF;
        if (f110604k.compareAndSet(this, 0, 1)) {
            c cVarH = h();
            synchronized (this.f110625g) {
                i10 = (int) (f110603j.get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    Object objB = this.f110625g.b(i11);
                    Intrinsics.m(objB);
                    c cVar = (c) objB;
                    if (cVar != cVarH) {
                        while (cVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar);
                            cVar.join(j10);
                        }
                        cVar.f110628a.o(this.f110624f);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f110624f.b();
            this.f110623e.b();
            while (true) {
                if (cVarH == null) {
                    iVarF = (i) this.f110623e.j();
                    if (iVarF == null && (iVarF = (i) this.f110624f.j()) == null) {
                        break;
                    }
                } else {
                    iVarF = cVarH.f(true);
                    if (iVarF != null) {
                        continue;
                    }
                }
                R(iVarF);
            }
            if (cVarH != null) {
                cVarH.z(d.TERMINATED);
            }
            f110602i.set(this, 0L);
            f110603j.set(this, 0L);
        }
    }

    public final void b0() {
        if (g0() || f0(this, 0L, 1, null)) {
            return;
        }
        g0();
    }

    public final int c(long j10) {
        return (int) ((j10 & f110613t) >> 42);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        Z(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@qd.l Runnable runnable) {
        p(this, runnable, false, false, 6, null);
    }

    @qd.l
    public final i f(@qd.l Runnable runnable, boolean z10) {
        long jA = k.f110653f.a();
        if (!(runnable instanceof i)) {
            return new j(runnable, jA, z10);
        }
        i iVar = (i) runnable;
        iVar.f110645a = jA;
        iVar.f110646b = z10;
        return iVar;
    }

    public final boolean isTerminated() {
        return f110604k.get(this) != 0;
    }

    public final void o(@qd.l Runnable runnable, boolean z10, boolean z11) {
        kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
        if (bVarA != null) {
            bVarA.e();
        }
        i iVarF = f(runnable, z10);
        boolean z12 = iVarF.f110646b;
        long jAddAndGet = z12 ? f110603j.addAndGet(this, 2097152L) : 0L;
        c cVarH = h();
        i iVarC0 = c0(cVarH, iVarF, z11);
        if (iVarC0 != null && !b(iVarC0)) {
            throw new RejectedExecutionException(android.support.v4.media.c.a(new StringBuilder(), this.f110622d, " was terminated"));
        }
        boolean z13 = z11 && cVarH != null;
        if (z12) {
            a0(jAddAndGet, z13);
        } else {
            if (z13) {
                return;
            }
            b0();
        }
    }

    @qd.l
    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f110625g.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iA; i15++) {
            c cVar = (c) this.f110625g.b(i15);
            if (cVar != null) {
                int iN = cVar.f110628a.n();
                int i16 = b.f110626a[cVar.f110630c.ordinal()];
                if (i16 == 1) {
                    i12++;
                } else if (i16 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iN);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i16 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(iN);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i16 == 4) {
                    i13++;
                    if (iN > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(iN);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i16 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i14++;
                }
            }
        }
        long j10 = f110603j.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f110622d);
        sb5.append('@');
        sb5.append(w0.b(this));
        sb5.append("[Pool Size {core = ");
        sb5.append(this.f110619a);
        sb5.append(", max = ");
        androidx.compose.ui.spatial.d.a(sb5, this.f110620b, "}, Worker States {CPU = ", i10, ", blocking = ");
        androidx.compose.ui.spatial.d.a(sb5, i11, ", parked = ", i12, ", dormant = ");
        androidx.compose.ui.spatial.d.a(sb5, i13, ", terminated = ", i14, "}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f110623e.c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f110624f.c());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j10));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((f110611r & j10) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(this.f110619a - ((int) ((f110613t & j10) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\n\u0010\u001d\u001a\u00060\u0004j\u0002`\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010\fJ\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\tJ\u0015\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u0004\u0018\u00010\u000f2\u0006\u0010,\u001a\u00020\u0007¢\u0006\u0004\b-\u0010\u001aR*\u0010.\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00107\u001a\u0002048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00109R\u0016\u0010<\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010;R\u0016\u0010>\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010=R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010=R\u0016\u0010G\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010/R\u0016\u0010,\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u0010HR\u0012\u0010L\u001a\u00020I8Æ\u0002¢\u0006\u0006\u001a\u0004\bJ\u0010KR\b\u0010N\u001a\u00020M8\u0006¨\u0006O"}, d2 = {"Lkotlinx/coroutines/scheduling/a$c;", "Ljava/lang/Thread;", "<init>", "(Lkotlinx/coroutines/scheduling/a;)V", "", "index", "(Lkotlinx/coroutines/scheduling/a;I)V", "", "w", "()Z", "", "r", "()V", "x", "l", "Lkotlinx/coroutines/scheduling/i;", "task", "b", "(Lkotlinx/coroutines/scheduling/i;)V", "o", "B", "d", "()Lkotlinx/coroutines/scheduling/i;", "e", "scanLocalQueue", "c", "(Z)Lkotlinx/coroutines/scheduling/i;", "p", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "A", "(I)Lkotlinx/coroutines/scheduling/i;", "Lkotlinx/coroutines/scheduling/a$d;", "newState", "z", "(Lkotlinx/coroutines/scheduling/a$d;)Z", "run", "", "q", "()J", "m", "upperBound", "n", "(I)I", "mayHaveLocalTasks", "f", "indexInArray", "I", "g", "()I", "s", "(I)V", "Lkotlinx/coroutines/scheduling/m;", "a", "Lkotlinx/coroutines/scheduling/m;", "localQueue", "Lkotlin/jvm/internal/Ref$ObjectRef;", "Lkotlin/jvm/internal/Ref$ObjectRef;", "stolenTask", "Lkotlinx/coroutines/scheduling/a$d;", "state", "J", "terminationDeadline", "", "nextParkedWorker", "Ljava/lang/Object;", "h", "()Ljava/lang/Object;", "t", "(Ljava/lang/Object;)V", "minDelayUntilStealableTaskNs", "rngState", "Z", "Lkotlinx/coroutines/scheduling/a;", "i", "()Lkotlinx/coroutines/scheduling/a;", "scheduler", "Lkotlinx/atomicfu/AtomicInt;", "workerCtl", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n+ 2 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Tasks.kt\nkotlinx/coroutines/scheduling/TasksKt\n+ 5 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 6 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,1044:1\n298#2,2:1045\n286#2:1047\n300#2,4:1048\n305#2:1052\n295#2,2:1053\n295#2,2:1058\n281#2:1062\n290#2:1063\n284#2:1064\n281#2:1065\n1#3:1055\n77#4:1056\n77#4:1057\n27#5:1060\n16#6:1061\n*S KotlinDebug\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n*L\n687#1:1045,2\n687#1:1047\n687#1:1048,4\n702#1:1052\n776#1:1053,2\n824#1:1058,2\n875#1:1062\n901#1:1063\n901#1:1064\n974#1:1065\n815#1:1056\n818#1:1057\n871#1:1060\n871#1:1061\n*E\n"})
    public final class c extends Thread {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f110627i = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final m f110628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Ref.ObjectRef<i> f110629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public d f110630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f110631d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f110632e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f110633f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @JvmField
        public boolean f110634g;
        private volatile int indexInArray;

        @qd.m
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(a.this.getClass().getClassLoader());
            this.f110628a = new m();
            this.f110629b = new Ref.ObjectRef<>();
            this.f110630c = d.DORMANT;
            this.nextParkedWorker = a.f110605l;
            int iNanoTime = (int) System.nanoTime();
            this.f110633f = iNanoTime == 0 ? 42 : iNanoTime;
        }

        private final i A(int i10) {
            int i11 = (int) (a.f110603j.get(a.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iN = n(i11);
            a aVar = a.this;
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iN++;
                if (iN > i11) {
                    iN = 1;
                }
                c cVar = (c) aVar.f110625g.b(iN);
                if (cVar != null && cVar != this) {
                    long jB = cVar.f110628a.B(i10, this.f110629b);
                    if (jB == -1) {
                        Ref.ObjectRef<i> objectRef = this.f110629b;
                        i iVar = (i) objectRef.f108336a;
                        objectRef.f108336a = null;
                        return iVar;
                    }
                    if (jB > 0) {
                        jMin = Math.min(jMin, jB);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f110632e = jMin;
            return null;
        }

        private final void B() {
            a aVar = a.this;
            synchronized (aVar.f110625g) {
                try {
                    if (aVar.isTerminated()) {
                        return;
                    }
                    if (((int) (a.f110603j.get(aVar) & 2097151)) <= aVar.f110619a) {
                        return;
                    }
                    if (f110627i.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        s(0);
                        aVar.P(this, i10, 0);
                        int andDecrement = (int) (a.f110603j.getAndDecrement(aVar) & 2097151);
                        if (andDecrement != i10) {
                            Object objB = aVar.f110625g.b(andDecrement);
                            Intrinsics.m(objB);
                            c cVar = (c) objB;
                            aVar.f110625g.c(i10, cVar);
                            cVar.s(i10);
                            aVar.P(cVar, andDecrement, i10);
                        }
                        aVar.f110625g.c(andDecrement, null);
                        Unit unit = Unit.f107790a;
                        this.f110630c = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private final void b(i iVar) {
            this.f110631d = 0L;
            if (this.f110630c == d.PARKING) {
                this.f110630c = d.BLOCKING;
            }
            if (!iVar.f110646b) {
                a.this.R(iVar);
                return;
            }
            if (z(d.BLOCKING)) {
                a.this.b0();
            }
            a.this.R(iVar);
            a.f110603j.addAndGet(a.this, a.f110617x);
            if (this.f110630c != d.TERMINATED) {
                this.f110630c = d.DORMANT;
            }
        }

        private final i c(boolean z10) {
            i iVarP;
            i iVarP2;
            if (z10) {
                boolean z11 = n(a.this.f110619a * 2) == 0;
                if (z11 && (iVarP2 = p()) != null) {
                    return iVarP2;
                }
                i iVarP3 = this.f110628a.p();
                if (iVarP3 != null) {
                    return iVarP3;
                }
                if (!z11 && (iVarP = p()) != null) {
                    return iVarP;
                }
            } else {
                i iVarP4 = p();
                if (iVarP4 != null) {
                    return iVarP4;
                }
            }
            return A(3);
        }

        private final i d() {
            i iVarQ = this.f110628a.q();
            if (iVarQ != null) {
                return iVarQ;
            }
            i iVar = (i) a.this.f110624f.j();
            return iVar == null ? A(1) : iVar;
        }

        private final i e() {
            i iVarS = this.f110628a.s();
            if (iVarS != null) {
                return iVarS;
            }
            i iVar = (i) a.this.f110624f.j();
            return iVar == null ? A(2) : iVar;
        }

        private final /* synthetic */ int j() {
            return this.workerCtl$volatile;
        }

        private final boolean l() {
            return this.nextParkedWorker != a.f110605l;
        }

        private final void o() {
            if (this.f110631d == 0) {
                this.f110631d = System.nanoTime() + a.this.f110621c;
            }
            LockSupport.parkNanos(a.this.f110621c);
            if (System.nanoTime() - this.f110631d >= 0) {
                this.f110631d = 0L;
                B();
            }
        }

        private final i p() {
            if (n(2) == 0) {
                i iVar = (i) a.this.f110623e.j();
                return iVar != null ? iVar : (i) a.this.f110624f.j();
            }
            i iVar2 = (i) a.this.f110624f.j();
            return iVar2 != null ? iVar2 : (i) a.this.f110623e.j();
        }

        private final void r() {
            loop0: while (true) {
                boolean z10 = false;
                while (!a.this.isTerminated() && this.f110630c != d.TERMINATED) {
                    i iVarF = f(this.f110634g);
                    if (iVarF != null) {
                        this.f110632e = 0L;
                        b(iVarF);
                    } else {
                        this.f110634g = false;
                        if (this.f110632e == 0) {
                            x();
                        } else if (z10) {
                            z(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f110632e);
                            this.f110632e = 0L;
                        } else {
                            z10 = true;
                        }
                    }
                }
                break loop0;
            }
            z(d.TERMINATED);
        }

        private final /* synthetic */ void u(int i10) {
            this.workerCtl$volatile = i10;
        }

        private final boolean w() {
            long j10;
            if (this.f110630c == d.CPU_ACQUIRED) {
                return true;
            }
            a aVar = a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdater = a.f110603j;
            do {
                j10 = atomicLongFieldUpdater.get(aVar);
                if (((int) ((a.f110613t & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!a.f110603j.compareAndSet(aVar, j10, j10 - 4398046511104L));
            this.f110630c = d.CPU_ACQUIRED;
            return true;
        }

        private final void x() {
            if (!l()) {
                a.this.N(this);
                return;
            }
            f110627i.set(this, -1);
            while (l() && f110627i.get(this) == -1 && !a.this.isTerminated() && this.f110630c != d.TERMINATED) {
                z(d.PARKING);
                Thread.interrupted();
                o();
            }
        }

        @qd.m
        public final i f(boolean z10) {
            return w() ? c(z10) : d();
        }

        public final int g() {
            return this.indexInArray;
        }

        @qd.m
        public final Object h() {
            return this.nextParkedWorker;
        }

        @qd.l
        public final a i() {
            return a.this;
        }

        public final boolean m() {
            return this.f110630c == d.BLOCKING;
        }

        public final int n(int i10) {
            int i11 = this.f110633f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f110633f = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & Integer.MAX_VALUE) % i10;
        }

        public final long q() {
            boolean z10 = this.f110630c == d.CPU_ACQUIRED;
            i iVarE = z10 ? e() : d();
            if (iVarE == null) {
                long j10 = this.f110632e;
                if (j10 == 0) {
                    return -1L;
                }
                return j10;
            }
            a.this.R(iVarE);
            if (!z10) {
                a.f110603j.addAndGet(a.this, a.f110617x);
            }
            return 0L;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            r();
        }

        public final void s(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.this.f110622d);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void t(@qd.m Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean z(@qd.l d dVar) {
            d dVar2 = this.f110630c;
            boolean z10 = dVar2 == d.CPU_ACQUIRED;
            if (z10) {
                a.f110603j.addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f110630c = dVar;
            }
            return z10;
        }

        public c(a aVar, int i10) {
            this();
            s(i10);
        }
    }

    public /* synthetic */ a(int i10, int i11, long j10, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, (i12 & 4) != 0 ? k.f110652e : j10, (i12 & 8) != 0 ? k.f110648a : str);
    }
}