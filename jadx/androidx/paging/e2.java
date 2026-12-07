package androidx.paging;

import androidx.paging.b2;
import androidx.paging.g2;
import androidx.paging.k5;
import androidx.paging.o1;
import androidx.paging.w3;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.flow.w;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: PageFetcherSnapshot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u0085\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\n*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010\u001f\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\nH\u0082@¢\u0006\u0004\b%\u0010&J \u0010)\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0082@¢\u0006\u0004\b)\u0010*J7\u0010/\u001a\u00020.2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010+\u001a\u0004\u0018\u00018\u00002\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100J(\u00102\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001012\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b2\u00103J0\u00106\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00105\u001a\u000204H\u0082@¢\u0006\u0004\b6\u00107J9\u0010:\u001a\u0004\u0018\u00018\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\nH\u0002¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\n¢\u0006\u0004\b@\u0010=J\u001c\u0010A\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010H\u0086@¢\u0006\u0004\bA\u0010&J\u0018\u0010B\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\bB\u0010CJ&\u0010F\u001a\u0004\u0018\u00018\u00002\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010DH\u0080@¢\u0006\u0004\bF\u0010GR\u001c\u0010\u0004\u001a\u0004\u0018\u00018\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u00106R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010e\u001a\u00060aj\u0002`b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR \u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010g0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR \u0010n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR#\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010g0\t8\u0006¢\u0006\f\n\u0004\bs\u0010S\u001a\u0004\bt\u0010u¨\u0006w"}, d2 = {"Landroidx/paging/e2;", "", "Key", "Value", "initialKey", "Landroidx/paging/w3;", "pagingSource", "Landroidx/paging/c3;", "config", "Lkotlinx/coroutines/flow/i;", "", "retryFlow", "", "initialLoadSize", "Landroidx/paging/w4;", "remoteMediatorConnection", "Landroidx/paging/y3;", "cachedInitialState", "Lkotlin/Function0;", "jumpCallback", "<init>", "(Ljava/lang/Object;Landroidx/paging/w3;Landroidx/paging/c3;Lkotlinx/coroutines/flow/i;ILandroidx/paging/w4;Landroidx/paging/y3;Lkotlin/jvm/functions/Function0;)V", "Landroidx/paging/r1;", "loadType", "Landroidx/paging/k5;", "viewportHint", "H", "(Landroidx/paging/r1;Landroidx/paging/k5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/r0;", "K", "(Lkotlinx/coroutines/r0;)V", "s", "(Lkotlinx/coroutines/flow/i;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "Landroidx/paging/w3$a;", "C", "(Landroidx/paging/r1;Ljava/lang/Object;)Landroidx/paging/w3$a;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/o0;", "generationalHint", "v", "(Landroidx/paging/r1;Landroidx/paging/o0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadKey", "Landroidx/paging/w3$b;", "result", "", "D", "(Landroidx/paging/r1;Ljava/lang/Object;Landroidx/paging/w3$b;)Ljava/lang/String;", "Landroidx/paging/g2;", "J", "(Landroidx/paging/g2;Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/o1$a;", "error", "I", "(Landroidx/paging/g2;Landroidx/paging/r1;Landroidx/paging/o1$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generationId", "presentedItemsBeyondAnchor", "E", "(Landroidx/paging/g2;Landroidx/paging/r1;II)Ljava/lang/Object;", "F", "()V", "G", "(Landroidx/paging/k5;)V", "r", "t", "w", "(Landroidx/paging/r1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/w3$b$c;", "page", "y", "(Landroidx/paging/w3$b$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "x", "()Ljava/lang/Object;", "b", "Landroidx/paging/w3;", "A", "()Landroidx/paging/w3;", "c", "Landroidx/paging/c3;", "d", "Lkotlinx/coroutines/flow/i;", "e", "f", "Landroidx/paging/w4;", "B", "()Landroidx/paging/w4;", "g", "Landroidx/paging/y3;", "h", "Lkotlin/jvm/functions/Function0;", "Landroidx/paging/r0;", "i", "Landroidx/paging/r0;", "hintHandler", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/paging/internal/AtomicBoolean;", "j", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pageEventChCollected", "Lkotlinx/coroutines/channels/p;", "Landroidx/paging/b2;", "k", "Lkotlinx/coroutines/channels/p;", "pageEventCh", "Landroidx/paging/g2$a;", "l", "Landroidx/paging/g2$a;", "stateHolder", "Lkotlinx/coroutines/a0;", "m", "Lkotlinx/coroutines/a0;", "pageEventChannelFlowJob", "n", "z", "()Lkotlinx/coroutines/flow/i;", "pageEventFlow", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 FlowExt.kt\nandroidx/paging/FlowExtKt\n+ 5 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,687:1\n471#2:688\n471#2:701\n471#2:723\n471#2:745\n471#2:767\n471#2:789\n471#2:811\n471#2:823\n471#2:845\n471#2:887\n471#2:909\n471#2:921\n471#2:933\n471#2:945\n116#3,11:689\n116#3,11:702\n116#3,11:724\n116#3,8:746\n125#3,2:755\n116#3,11:768\n116#3,11:790\n116#3,11:812\n116#3,11:824\n116#3,11:846\n116#3,11:888\n116#3,11:910\n116#3,11:922\n116#3,11:934\n116#3,11:946\n86#4:700\n33#5,10:713\n33#5,10:735\n33#5,10:757\n33#5,10:779\n33#5,10:801\n33#5,10:835\n33#5,10:857\n33#5,10:867\n33#5,10:877\n33#5,10:899\n1#6:754\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n*L\n223#1:688\n302#1:701\n313#1:723\n334#1:745\n345#1:767\n361#1:789\n380#1:811\n417#1:823\n459#1:845\n484#1:887\n507#1:909\n543#1:921\n619#1:933\n656#1:945\n223#1:689,11\n302#1:702,11\n313#1:724,11\n334#1:746,8\n334#1:755,2\n345#1:768,11\n361#1:790,11\n380#1:812,11\n417#1:824,11\n459#1:846,11\n484#1:888,11\n507#1:910,11\n543#1:922,11\n619#1:934,11\n656#1:946,11\n266#1:700\n306#1:713,10\n332#1:735,10\n338#1:757,10\n360#1:779,10\n367#1:801,10\n432#1:835,10\n465#1:857,10\n469#1:867,10\n483#1:877,10\n495#1:899,10\n*E\n"})
public final class e2<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Key f59924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final w3<Key, Value> f59925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c3 f59926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<Unit> f59927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f59928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final w4<Key, Value> f59929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final y3<Key, Value> f59930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f59931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final r0 f59932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final AtomicBoolean f59933j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.p<b2<Value>> f59934k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final g2.a<Key, Value> f59935l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.a0 f59936m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<b2<Value>> f59937n;

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59938a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r1.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r1.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f59938a = iArr;
        }
    }

    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n¨\u0006\u0005"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/j;", "it", "", "androidx/paging/n0$b", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1", f = "PageFetcherSnapshot.kt", i = {0, 0, 0}, l = {216, org.objectweb.asm.w.f117759y1}, m = "invokeSuspend", n = {"this_$iv", "$this$withLock_u24default$iv$iv", "generationId"}, s = {"L$1", "L$2", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$simpleFlatMapLatest$1\n+ 2 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n+ 3 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 6 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 7 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,208:1\n269#2:209\n273#2,2:219\n275#2,4:222\n280#2,5:227\n471#3:210\n116#4,8:211\n125#4:221\n126#4:226\n49#5:232\n51#5:236\n46#6:233\n51#6:235\n105#7:234\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n*L\n269#1:210\n269#1:211,8\n269#1:221\n269#1:226\n284#1:232\n284#1:236\n284#1:233\n284#1:235\n284#1:234\n*E\n"})
    public static final class b extends SuspendLambda implements Function3<kotlinx.coroutines.flow.j<? super o0>, Integer, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e2 f59942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r1 f59943e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f59944f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f59945g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, e2 e2Var, r1 r1Var) {
            super(3, continuation);
            this.f59942d = e2Var;
            this.f59943e = r1Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00cb, code lost:
        
            if (kotlinx.coroutines.flow.k.m0(r7, r1, r11) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.j jVar;
            int iIntValue;
            g2.a aVar;
            kotlinx.coroutines.sync.a aVar2;
            kotlinx.coroutines.flow.i eVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f59939a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    jVar = (kotlinx.coroutines.flow.j) this.f59940b;
                    iIntValue = ((Number) this.f59941c).intValue();
                    aVar = this.f59942d.f59935l;
                    aVar2 = aVar.f60148b;
                    this.f59940b = jVar;
                    this.f59941c = aVar;
                    this.f59944f = aVar2;
                    this.f59945g = iIntValue;
                    this.f59939a = 1;
                    if (aVar2.h(null, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                iIntValue = this.f59945g;
                aVar2 = (kotlinx.coroutines.sync.a) this.f59944f;
                aVar = (g2.a) this.f59941c;
                jVar = (kotlinx.coroutines.flow.j) this.f59940b;
                ResultKt.n(obj);
                g2 g2Var = aVar.f60149c;
                o1 o1VarA = g2Var.q().a(this.f59943e);
                o1.c.a aVar3 = o1.c.f60530b;
                aVar3.getClass();
                if (Intrinsics.g(o1VarA, o1.c.f60531c)) {
                    eVar = new l.k(new o0[0]);
                } else {
                    if (!(g2Var.q().a(this.f59943e) instanceof o1.a)) {
                        z1 z1VarQ = g2Var.q();
                        r1 r1Var = this.f59943e;
                        aVar3.getClass();
                        z1VarQ.f(r1Var, o1.c.f60532d);
                    }
                    Unit unit = Unit.f107790a;
                    aVar2.i(null);
                    eVar = new e(kotlinx.coroutines.flow.k.j0(this.f59942d.f59932i.f(this.f59943e), iIntValue == 0 ? 0 : 1), iIntValue);
                }
                this.f59940b = null;
                this.f59941c = null;
                this.f59944f = null;
                this.f59939a = 2;
            } finally {
                aVar2.i(null);
            }
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(kotlinx.coroutines.flow.j<? super o0> jVar, Integer num, Continuation<? super Unit> continuation) {
            b bVar = new b(continuation, this.f59942d, this.f59943e);
            bVar.f59940b = jVar;
            bVar.f59941c = num;
            return bVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/paging/o0;", "previous", "next", "<anonymous>", "(Landroidx/paging/o0;Landroidx/paging/o0;)Landroidx/paging/o0;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3", f = "PageFetcherSnapshot.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function3<o0, o0, Continuation<? super o0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f59947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ r1 f59949d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(r1 r1Var, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f59949d = r1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f59946a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            o0 o0Var = (o0) this.f59947b;
            o0 o0Var2 = (o0) this.f59948c;
            return f2.a(o0Var2, o0Var, this.f59949d) ? o0Var2 : o0Var;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(o0 o0Var, o0 o0Var2, Continuation<? super o0> continuation) {
            c cVar = new c(this.f59949d, continuation);
            cVar.f59947b = o0Var;
            cVar.f59948c = o0Var2;
            return cVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f59950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r1 f59951b;

        d(e2<Key, Value> e2Var, r1 r1Var) {
            this.f59950a = e2Var;
            this.f59951b = r1Var;
        }

        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(o0 o0Var, Continuation<? super Unit> continuation) throws Throwable {
            Object objV = this.f59950a.v(this.f59951b, o0Var, continuation);
            return objV == CoroutineSingletons.COROUTINE_SUSPENDED ? objV : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$h", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class e implements kotlinx.coroutines.flow.i<o0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f59952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f59953b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot\n*L\n1#1,49:1\n50#2:50\n284#3:51\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f59954a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f59955b;

            /* JADX INFO: renamed from: androidx.paging.e2$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda$0$$inlined$map$1$2", f = "PageFetcherSnapshot.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0505a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f59956a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f59957b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f59958c;

                public C0505a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f59956a = obj;
                    this.f59957b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar, int i10) {
                this.f59954a = jVar;
                this.f59955b = i10;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C0505a c0505a;
                if (continuation instanceof C0505a) {
                    c0505a = (C0505a) continuation;
                    int i10 = c0505a.f59957b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0505a.f59957b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0505a = new C0505a(continuation);
                    }
                }
                Object obj2 = c0505a.f59956a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0505a.f59957b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar = this.f59954a;
                    o0 o0Var = new o0(this.f59955b, (k5) obj);
                    c0505a.f59957b = 1;
                    if (jVar.emit(o0Var, c0505a) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                }
                return Unit.f107790a;
            }
        }

        public e(kotlinx.coroutines.flow.i iVar, int i10) {
            this.f59952a = iVar;
            this.f59953b = i10;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super o0> jVar, Continuation continuation) {
            Object objCollect = this.f59952a.collect(new a(jVar, this.f59953b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", i = {0, 0}, l = {694}, m = "currentPagingState", n = {"this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1"}, v = 1)
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f59963d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f59964e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(e2<Key, Value> e2Var, Continuation<? super f> continuation) {
            super(continuation);
            this.f59963d = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f59962c = obj;
            this.f59964e |= Integer.MIN_VALUE;
            return this.f59963d.t(this);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", i = {0, 0, 1, 3, 3, 3, 4, 4, 4, 5, 5, 6, 6, 6, 7, 7, 7, 8}, l = {694, 302, 308, 716, 738, 335, 760, 782, 363}, m = "doInitialLoad", n = {"this_$iv", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "result", "$this$withLock_u24default$iv$iv", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"}, v = 1)
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59966b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f59967c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f59968d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f59969e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f59970f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(e2<Key, Value> e2Var, Continuation<? super g> continuation) {
            super(continuation);
            this.f59969e = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f59968d = obj;
            this.f59970f |= Integer.MIN_VALUE;
            return this.f59969e.u(this);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10}, l = {695, 707, 424, 433, 729, 771, 486, 793, 510, 536, 805}, m = "doLoad", n = {"loadType", "generationalHint", "itemsLoaded", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "generationalHint", "itemsLoaded", "loadKey", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "generationalHint", "itemsLoaded", "loadKey", "$this$withLock_u24default$iv$iv", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "generationalHint", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "generationalHint", "$this$withLock_u24default$iv$iv", "state", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "dropType", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "$this$withLock_u24default$iv$iv", "state", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "$this$withLock_u24default$iv$iv", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "this_$iv", "$this$withLock_u24default$iv$iv", "endsPrepend", "endsAppend"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 1)
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f59973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f59974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f59975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f59976f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f59977g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f59978h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f59979i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f59980j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f59981k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f59982l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f59983m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f59984n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f59985o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(e2<Key, Value> e2Var, Continuation<? super h> continuation) {
            super(continuation);
            this.f59984n = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f59983m = obj;
            this.f59985o |= Integer.MIN_VALUE;
            return this.f59984n.v(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", i = {0, 0, 0}, l = {694}, m = "forceSetHint", n = {"loadType", "this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f59988c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f59989d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f59990e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f59991f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(e2<Key, Value> e2Var, Continuation<? super i> continuation) {
            super(continuation);
            this.f59990e = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f59989d = obj;
            this.f59991f |= Integer.MIN_VALUE;
            return this.f59990e.w(null, this);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", i = {0, 0, 0}, l = {694}, m = "getLoadKey$paging_common", n = {"page", "this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f59994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f59995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f59996e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f59997f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(e2<Key, Value> e2Var, Continuation<? super j> continuation) {
            super(continuation);
            this.f59996e = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f59995d = obj;
            this.f59997f |= Integer.MIN_VALUE;
            return this.f59996e.y(null, this);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Landroidx/paging/b5;", "Landroidx/paging/b2;", "", "<anonymous>", "(Landroidx/paging/b5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1", f = "PageFetcherSnapshot.kt", i = {0, 0, 0, 0, 1, 2, 2, 2}, l = {694, org.objectweb.asm.w.f117701m3, 706}, m = "invokeSuspend", n = {"$this$cancelableChannelFlow", "it", "this_$iv", "$this$withLock_u24default$iv$iv", "$this$cancelableChannelFlow", "$this$cancelableChannelFlow", "this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$0", "L$1", "L$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,687:1\n471#2:688\n471#2:700\n116#3,11:689\n116#3,11:701\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1\n*L\n173#1:688\n182#1:700\n173#1:689,11\n182#1:701,11\n*E\n"})
    static final class k extends SuspendLambda implements Function2<b5<b2<Value>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f60000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f60001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f60002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f60003f;

        /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2", f = "PageFetcherSnapshot.kt", i = {}, l = {org.objectweb.asm.w.E1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60004a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e2<Key, Value> f60005b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b5<b2<Value>> f60006c;

            /* JADX INFO: renamed from: androidx.paging.e2$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class C0506a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ b5<b2<Value>> f60007a;

                /* JADX INFO: renamed from: androidx.paging.e2$k$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$1", f = "PageFetcherSnapshot.kt", i = {}, l = {org.objectweb.asm.w.J1}, m = "emit", n = {}, s = {}, v = 1)
                static final class C0507a extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f60008a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C0506a<T> f60009b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f60010c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0507a(C0506a<? super T> c0506a, Continuation<? super C0507a> continuation) {
                        super(continuation);
                        this.f60009b = c0506a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f60008a = obj;
                        this.f60010c |= Integer.MIN_VALUE;
                        return this.f60009b.emit(null, this);
                    }
                }

                C0506a(b5<b2<Value>> b5Var) {
                    this.f60007a = b5Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.j
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(b2<Value> b2Var, Continuation<? super Unit> continuation) {
                    C0507a c0507a;
                    if (continuation instanceof C0507a) {
                        c0507a = (C0507a) continuation;
                        int i10 = c0507a.f60010c;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0507a.f60010c = i10 - Integer.MIN_VALUE;
                        } else {
                            c0507a = new C0507a(this, continuation);
                        }
                    }
                    Object obj = c0507a.f60008a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = c0507a.f60010c;
                    try {
                        if (i11 == 0) {
                            ResultKt.n(obj);
                            b5<b2<Value>> b5Var = this.f60007a;
                            c0507a.f60010c = 1;
                            if (b5Var.r0(b2Var, c0507a) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                        }
                    } catch (ClosedSendChannelException unused) {
                    }
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e2<Key, Value> e2Var, b5<b2<Value>> b5Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60005b = e2Var;
                this.f60006c = b5Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f60005b, this.f60006c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f60004a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.i iVarX = kotlinx.coroutines.flow.k.X(((e2) this.f60005b).f59934k);
                    C0506a c0506a = new C0506a(this.f60006c);
                    this.f60004a = 1;
                    if (iVarX.collect(c0506a, this) == coroutineSingletons) {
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
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3", f = "PageFetcherSnapshot.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60011a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e2<Key, Value> f60012b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.channels.p<Unit> f60013c;

            /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.channels.p<Unit> f60014a;

                a(kotlinx.coroutines.channels.p<Unit> pVar) {
                    this.f60014a = pVar;
                }

                @Override // kotlinx.coroutines.flow.j
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                    this.f60014a.n(unit);
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(e2<Key, Value> e2Var, kotlinx.coroutines.channels.p<Unit> pVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f60012b = e2Var;
                this.f60013c = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f60012b, this.f60013c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f60011a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.i iVar = ((e2) this.f60012b).f59927d;
                    a aVar = new a(this.f60013c);
                    this.f60011a = 1;
                    if (iVar.collect(aVar, this) == coroutineSingletons) {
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
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4", f = "PageFetcherSnapshot.kt", i = {}, l = {org.objectweb.asm.w.Y1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60015a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f60016b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.channels.p<Unit> f60017c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e2<Key, Value> f60018d;

            /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1$4$1\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 LoadStates.kt\nandroidx/paging/LoadStates\n*L\n1#1,687:1\n471#2:688\n471#2:701\n471#2:713\n471#2:725\n471#2:738\n471#2:750\n471#2:762\n471#2:775\n471#2:787\n471#2:799\n116#3,11:689\n116#3,11:702\n116#3,11:714\n116#3,11:726\n116#3,11:739\n116#3,11:751\n116#3,11:763\n116#3,11:776\n116#3,11:788\n116#3,11:800\n35#4:700\n36#4:737\n37#4:774\n38#4:811\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1$4$1\n*L\n114#1:688\n127#1:701\n138#1:713\n148#1:725\n127#1:738\n138#1:750\n148#1:762\n127#1:775\n138#1:787\n148#1:799\n114#1:689,11\n127#1:702,11\n138#1:714,11\n148#1:726,11\n127#1:739,11\n138#1:751,11\n148#1:763,11\n127#1:776,11\n138#1:788,11\n148#1:800,11\n122#1:700\n122#1:737\n122#1:774\n122#1:811\n*E\n"})
            static final class a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e2<Key, Value> f60019a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f60020b;

                /* JADX INFO: renamed from: androidx.paging.e2$k$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final /* synthetic */ class C0508a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public static final /* synthetic */ int[] f60021a;

                    static {
                        int[] iArr = new int[r1.values().length];
                        try {
                            iArr[r1.REFRESH.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        f60021a = iArr;
                    }
                }

                /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$1", f = "PageFetcherSnapshot.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 8, 8, 8, 8, 9, 9, 10, 10, 10, 11, 11, 11, 12, 12, 13, 13, 13, 14, 15, 15}, l = {694, 707, 127, 719, 130, 731, 744, 127, 756, 130, com.google.android.material.internal.g0.f79620a, 781, 127, 793, 130, 805}, m = "emit", n = {"this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this_$iv", "loadType", "this_$iv", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "$this$withLock_u24default$iv$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$2", "L$0", "L$3", "L$4", "L$5", "L$0", "L$3", "L$4", "L$0", "L$3", "L$4", "L$5", "L$0", "L$3", "L$0", "L$3", "L$4", "L$0", "L$3", "L$4", "L$5", "L$0", "L$3", "L$4", "L$0", "L$3", "L$4", "L$5", "L$0", "L$3", "L$0", "L$3", "L$4", "L$2", "L$3", "L$4", "L$2", "L$3", "L$2", "L$3", "L$4", "L$2", "L$2", "L$3"}, v = 1)
                static final class b extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    Object f60022a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    Object f60023b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f60024c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    Object f60025d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    Object f60026e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    Object f60027f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    Object f60028g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    Object f60029h;

                    /* JADX INFO: renamed from: i, reason: collision with root package name */
                    /* synthetic */ Object f60030i;

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    final /* synthetic */ a<T> f60031j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f60032k;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    b(a<? super T> aVar, Continuation<? super b> continuation) {
                        super(continuation);
                        this.f60031j = aVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f60030i = obj;
                        this.f60032k |= Integer.MIN_VALUE;
                        return this.f60031j.emit(null, this);
                    }
                }

                a(e2<Key, Value> e2Var, kotlinx.coroutines.r0 r0Var) {
                    this.f60019a = e2Var;
                    this.f60020b = r0Var;
                }

                /* JADX WARN: Code restructure failed: missing block: B:120:0x03ff, code lost:
                
                    if (r1.h(null, r13) == r0) goto L167;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:49:0x0219, code lost:
                
                    if (r1.h(null, r13) == r0) goto L167;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:74:0x02eb, code lost:
                
                    if (r1.h(null, r13) == r0) goto L167;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:106:0x0382  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0386  */
                /* JADX WARN: Removed duplicated region for block: B:116:0x03dd  */
                /* JADX WARN: Removed duplicated region for block: B:119:0x03e5  */
                /* JADX WARN: Removed duplicated region for block: B:133:0x0429 A[PHI: r1 r4 r14
                  0x0429: PHI (r1v53 androidx.paging.e2<Key, Value>) = (r1v29 androidx.paging.e2<Key, Value>), (r1v55 androidx.paging.e2<Key, Value>) binds: [B:88:0x031d, B:126:0x041b] A[DONT_GENERATE, DONT_INLINE]
                  0x0429: PHI (r4v53 kotlinx.coroutines.r0) = (r4v27 kotlinx.coroutines.r0), (r4v56 kotlinx.coroutines.r0) binds: [B:88:0x031d, B:126:0x041b] A[DONT_GENERATE, DONT_INLINE]
                  0x0429: PHI (r14v48 androidx.paging.q1) = (r14v25 androidx.paging.q1), (r14v53 androidx.paging.q1) binds: [B:88:0x031d, B:126:0x041b] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:135:0x0433  */
                /* JADX WARN: Removed duplicated region for block: B:143:0x0471  */
                /* JADX WARN: Removed duplicated region for block: B:144:0x0473  */
                /* JADX WARN: Removed duplicated region for block: B:152:0x048e  */
                /* JADX WARN: Removed duplicated region for block: B:153:0x0492  */
                /* JADX WARN: Removed duplicated region for block: B:162:0x04e5  */
                /* JADX WARN: Removed duplicated region for block: B:165:0x04ea  */
                /* JADX WARN: Removed duplicated region for block: B:172:0x051d  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x0271  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x0275  */
                /* JADX WARN: Removed duplicated region for block: B:70:0x02ca  */
                /* JADX WARN: Removed duplicated region for block: B:73:0x02d2  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /* JADX WARN: Removed duplicated region for block: B:89:0x031f  */
                /* JADX WARN: Removed duplicated region for block: B:97:0x0362  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x0364  */
                /* JADX WARN: Type inference failed for: r1v0, types: [int] */
                /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.sync.a] */
                /* JADX WARN: Type inference failed for: r1v15, types: [kotlinx.coroutines.sync.a] */
                /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.sync.a] */
                /* JADX WARN: Type inference failed for: r1v3, types: [kotlinx.coroutines.sync.a] */
                /* JADX WARN: Type inference failed for: r1v39, types: [kotlinx.coroutines.sync.a] */
                /* JADX WARN: Type inference failed for: r1v63, types: [kotlinx.coroutines.sync.a] */
                /* JADX WARN: Type inference failed for: r1v81 */
                /* JADX WARN: Type inference failed for: r1v82 */
                /* JADX WARN: Type inference failed for: r1v84 */
                /* JADX WARN: Type inference failed for: r1v85 */
                /* JADX WARN: Type inference failed for: r1v87 */
                /* JADX WARN: Type inference failed for: r1v88 */
                @Override // kotlinx.coroutines.flow.j
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                    b bVar;
                    g2.a aVar;
                    e2<Key, Value> e2Var;
                    kotlinx.coroutines.sync.a aVar2;
                    q1 q1Var;
                    e2<Key, Value> e2Var2;
                    kotlinx.coroutines.r0 r0Var;
                    q1 q1Var2;
                    kotlinx.coroutines.r0 r0Var2;
                    r1 r1Var;
                    kotlinx.coroutines.r0 r0Var3;
                    e2<Key, Value> e2Var3;
                    q1 q1Var3;
                    g2.a aVar3;
                    kotlinx.coroutines.sync.a aVar4;
                    e2<Key, Value> e2Var4;
                    r1 r1Var2;
                    e2<Key, Value> e2Var5;
                    k5 k5Var;
                    r1 r1Var3;
                    e2<Key, Value> e2Var6;
                    r1 r1Var4;
                    kotlinx.coroutines.r0 r0Var4;
                    q1 q1Var4;
                    g2.a aVar5;
                    kotlinx.coroutines.sync.a aVar6;
                    r1 r1Var5;
                    q1 q1Var5;
                    kotlinx.coroutines.r0 r0Var5;
                    r1 r1Var6;
                    e2<Key, Value> e2Var7;
                    kotlinx.coroutines.sync.a aVar7;
                    kotlinx.coroutines.r0 r0Var6;
                    g2.a aVar8;
                    g2 g2Var;
                    kotlinx.coroutines.r0 r0Var7;
                    e2<Key, Value> e2Var8;
                    q1 q1Var6;
                    g2.a aVar9;
                    kotlinx.coroutines.sync.a aVar10;
                    e2<Key, Value> e2Var9;
                    r1 r1Var7;
                    e2<Key, Value> e2Var10;
                    k5 k5Var2;
                    r1 r1Var8;
                    e2<Key, Value> e2Var11;
                    r1 r1Var9;
                    kotlinx.coroutines.r0 r0Var8;
                    q1 q1Var7;
                    g2.a aVar11;
                    kotlinx.coroutines.sync.a aVar12;
                    r1 r1Var10;
                    kotlinx.coroutines.r0 r0Var9;
                    r1 r1Var11;
                    e2<Key, Value> e2Var12;
                    kotlinx.coroutines.sync.a aVar13;
                    kotlinx.coroutines.r0 r0Var10;
                    g2.a aVar14;
                    g2 g2Var2;
                    kotlinx.coroutines.r0 r0Var11;
                    e2<Key, Value> e2Var13;
                    g2.a aVar15;
                    e2<Key, Value> e2Var14;
                    r1 r1Var12;
                    r1 r1Var13;
                    kotlinx.coroutines.sync.a aVar16;
                    e2<Key, Value> e2Var15;
                    k5 k5Var3;
                    r1 r1Var14;
                    kotlinx.coroutines.r0 r0Var12;
                    e2<Key, Value> e2Var16;
                    kotlinx.coroutines.sync.a aVar17;
                    g2.a aVar18;
                    o1 o1VarA;
                    if (continuation instanceof b) {
                        bVar = (b) continuation;
                        int i10 = bVar.f60032k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            bVar.f60032k = i10 - Integer.MIN_VALUE;
                        } else {
                            bVar = new b(this, continuation);
                        }
                    }
                    Object obj = bVar.f60030i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    ?? r12 = bVar.f60032k;
                    try {
                        try {
                            try {
                                switch (r12) {
                                    case 0:
                                        ResultKt.n(obj);
                                        aVar = ((e2) this.f60019a).f59935l;
                                        e2Var = this.f60019a;
                                        aVar2 = aVar.f60148b;
                                        bVar.f60022a = aVar;
                                        bVar.f60023b = e2Var;
                                        bVar.f60024c = aVar2;
                                        bVar.f60032k = 1;
                                        break;
                                    case 1:
                                        aVar2 = (kotlinx.coroutines.sync.a) bVar.f60024c;
                                        e2Var = (e2) bVar.f60023b;
                                        aVar = (g2.a) bVar.f60022a;
                                        ResultKt.n(obj);
                                        try {
                                            g2 g2Var3 = aVar.f60149c;
                                            Pair pair = new Pair(g2Var3.q().j(), g2Var3.g(((e2) e2Var).f59932i.e()));
                                            aVar2.i(null);
                                            q1Var = (q1) pair.a();
                                            y3<Key, Value> y3Var = (y3) pair.b();
                                            w4<Key, Value> w4VarB = this.f60019a.B();
                                            if (w4VarB != null) {
                                                w4VarB.c(y3Var);
                                                Unit unit2 = Unit.f107790a;
                                            }
                                            e2Var2 = this.f60019a;
                                            r0Var = this.f60020b;
                                            r1 r1Var15 = r1.REFRESH;
                                            if (q1Var.k() instanceof o1.a) {
                                                q1Var2 = q1Var;
                                                r0Var2 = r0Var;
                                                r1Var = r1Var15;
                                                if (C0508a.f60021a[r1Var.ordinal()] == 1) {
                                                    e2Var5 = e2Var2;
                                                    k5Var = null;
                                                    r1Var3 = r1Var;
                                                    bVar.f60022a = q1Var2;
                                                    bVar.f60023b = e2Var2;
                                                    bVar.f60024c = r0Var2;
                                                    bVar.f60025d = r1Var;
                                                    bVar.f60026e = null;
                                                    bVar.f60027f = null;
                                                    bVar.f60028g = null;
                                                    bVar.f60029h = null;
                                                    bVar.f60032k = 5;
                                                    if (e2Var5.H(r1Var3, k5Var, bVar) != coroutineSingletons) {
                                                        e2Var6 = e2Var2;
                                                        r1Var4 = r1Var;
                                                        r0Var4 = r0Var2;
                                                        q1Var4 = q1Var2;
                                                        if (r1Var4 == r1.REFRESH) {
                                                            aVar5 = ((e2) e2Var6).f59935l;
                                                            aVar6 = aVar5.f60148b;
                                                            bVar.f60022a = q1Var4;
                                                            bVar.f60023b = e2Var6;
                                                            bVar.f60024c = r0Var4;
                                                            bVar.f60025d = aVar5;
                                                            bVar.f60026e = aVar6;
                                                            bVar.f60032k = 6;
                                                        }
                                                        r0Var = r0Var4;
                                                        e2Var2 = e2Var6;
                                                        q1Var = q1Var4;
                                                        break;
                                                    }
                                                    return coroutineSingletons;
                                                }
                                                aVar3 = ((e2) e2Var2).f59935l;
                                                aVar4 = aVar3.f60148b;
                                                bVar.f60022a = q1Var2;
                                                bVar.f60023b = e2Var2;
                                                bVar.f60024c = r0Var2;
                                                bVar.f60025d = r1Var;
                                                bVar.f60026e = aVar3;
                                                bVar.f60027f = aVar4;
                                                bVar.f60028g = r1Var;
                                                bVar.f60029h = e2Var2;
                                                bVar.f60032k = 4;
                                                if (aVar4.h(null, bVar) != coroutineSingletons) {
                                                    e2Var4 = e2Var2;
                                                    r1Var2 = r1Var;
                                                    try {
                                                        k5Var = aVar3.f60149c.k().get(r1Var2);
                                                        aVar4.i(null);
                                                        e2Var5 = e2Var2;
                                                        r1Var3 = r1Var;
                                                        r1Var = r1Var2;
                                                        e2Var2 = e2Var4;
                                                        bVar.f60022a = q1Var2;
                                                        bVar.f60023b = e2Var2;
                                                        bVar.f60024c = r0Var2;
                                                        bVar.f60025d = r1Var;
                                                        bVar.f60026e = null;
                                                        bVar.f60027f = null;
                                                        bVar.f60028g = null;
                                                        bVar.f60029h = null;
                                                        bVar.f60032k = 5;
                                                        if (e2Var5.H(r1Var3, k5Var, bVar) != coroutineSingletons) {
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                return coroutineSingletons;
                                            }
                                            r1Var5 = r1.PREPEND;
                                            if (!(q1Var.j() instanceof o1.a)) {
                                                r1Var10 = r1.APPEND;
                                                if (q1Var.i() instanceof o1.a) {
                                                    if (r1Var10 != r1.REFRESH) {
                                                        g2.a aVar19 = ((e2) e2Var2).f59935l;
                                                        kotlinx.coroutines.sync.a aVar20 = aVar19.f60148b;
                                                        bVar.f60022a = e2Var2;
                                                        bVar.f60023b = r0Var;
                                                        bVar.f60024c = r1Var10;
                                                        bVar.f60025d = aVar19;
                                                        bVar.f60026e = aVar20;
                                                        bVar.f60032k = 12;
                                                        if (aVar20.h(null, bVar) != coroutineSingletons) {
                                                            e2Var12 = e2Var2;
                                                            aVar13 = aVar20;
                                                            r0Var10 = r0Var;
                                                            aVar14 = aVar19;
                                                            g2Var2 = aVar14.f60149c;
                                                            bVar.f60022a = e2Var12;
                                                            bVar.f60023b = r0Var10;
                                                            bVar.f60024c = r1Var10;
                                                            bVar.f60025d = aVar13;
                                                            bVar.f60026e = null;
                                                            bVar.f60032k = 13;
                                                            if (e2Var12.J(g2Var2, r1Var10, bVar) == coroutineSingletons) {
                                                                r1Var11 = r1Var10;
                                                                r0Var11 = r0Var10;
                                                                e2Var13 = e2Var12;
                                                                r12 = aVar13;
                                                                Unit unit3 = Unit.f107790a;
                                                                r12.i(null);
                                                                r0Var9 = r0Var11;
                                                                e2Var2 = e2Var13;
                                                                if (C0508a.f60021a[r1Var11.ordinal()] == 1) {
                                                                    e2Var15 = e2Var2;
                                                                    k5Var3 = null;
                                                                    r1Var14 = r1Var11;
                                                                    bVar.f60022a = e2Var2;
                                                                    bVar.f60023b = r0Var9;
                                                                    bVar.f60024c = r1Var11;
                                                                    bVar.f60025d = null;
                                                                    bVar.f60026e = null;
                                                                    bVar.f60027f = null;
                                                                    bVar.f60028g = null;
                                                                    bVar.f60032k = 15;
                                                                    if (e2Var15.H(r1Var14, k5Var3, bVar) != coroutineSingletons) {
                                                                        r0Var12 = r0Var9;
                                                                        if (r1Var11 == r1.REFRESH) {
                                                                            g2.a aVar21 = ((e2) e2Var2).f59935l;
                                                                            kotlinx.coroutines.sync.a aVar22 = aVar21.f60148b;
                                                                            bVar.f60022a = e2Var2;
                                                                            bVar.f60023b = r0Var12;
                                                                            bVar.f60024c = aVar21;
                                                                            bVar.f60025d = aVar22;
                                                                            bVar.f60032k = 16;
                                                                            if (aVar22.h(null, bVar) != coroutineSingletons) {
                                                                                e2Var16 = e2Var2;
                                                                                aVar17 = aVar22;
                                                                                aVar18 = aVar21;
                                                                                try {
                                                                                    o1VarA = aVar18.f60149c.q().a(r1.REFRESH);
                                                                                    aVar17.i(null);
                                                                                    if (!(o1VarA instanceof o1.a)) {
                                                                                        e2Var16.K(r0Var12);
                                                                                    }
                                                                                } finally {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    aVar15 = ((e2) e2Var2).f59935l;
                                                                    kotlinx.coroutines.sync.a aVar23 = aVar15.f60148b;
                                                                    bVar.f60022a = e2Var2;
                                                                    bVar.f60023b = r0Var9;
                                                                    bVar.f60024c = r1Var11;
                                                                    bVar.f60025d = aVar15;
                                                                    bVar.f60026e = aVar23;
                                                                    bVar.f60027f = r1Var11;
                                                                    bVar.f60028g = e2Var2;
                                                                    bVar.f60032k = 14;
                                                                    if (aVar23.h(null, bVar) != coroutineSingletons) {
                                                                        e2Var14 = e2Var2;
                                                                        r1Var12 = r1Var11;
                                                                        r1Var13 = r1Var12;
                                                                        aVar16 = aVar23;
                                                                        try {
                                                                            k5Var3 = aVar15.f60149c.k().get(r1Var13);
                                                                            aVar16.i(null);
                                                                            r1Var14 = r1Var12;
                                                                            r1Var11 = r1Var13;
                                                                            e2Var15 = e2Var2;
                                                                            e2Var2 = e2Var14;
                                                                            bVar.f60022a = e2Var2;
                                                                            bVar.f60023b = r0Var9;
                                                                            bVar.f60024c = r1Var11;
                                                                            bVar.f60025d = null;
                                                                            bVar.f60026e = null;
                                                                            bVar.f60027f = null;
                                                                            bVar.f60028g = null;
                                                                            bVar.f60032k = 15;
                                                                            if (e2Var15.H(r1Var14, k5Var3, bVar) != coroutineSingletons) {
                                                                            }
                                                                        } finally {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        r0Var9 = r0Var;
                                                        r1Var11 = r1Var10;
                                                        if (C0508a.f60021a[r1Var11.ordinal()] == 1) {
                                                        }
                                                    }
                                                }
                                                return Unit.f107790a;
                                            }
                                            if (r1Var5 != r1.REFRESH) {
                                                g2.a aVar24 = ((e2) e2Var2).f59935l;
                                                kotlinx.coroutines.sync.a aVar25 = aVar24.f60148b;
                                                bVar.f60022a = q1Var;
                                                bVar.f60023b = e2Var2;
                                                bVar.f60024c = r0Var;
                                                bVar.f60025d = r1Var5;
                                                bVar.f60026e = aVar24;
                                                bVar.f60027f = aVar25;
                                                bVar.f60032k = 7;
                                                if (aVar25.h(null, bVar) != coroutineSingletons) {
                                                    e2Var7 = e2Var2;
                                                    aVar7 = aVar25;
                                                    r0Var6 = r0Var;
                                                    aVar8 = aVar24;
                                                    g2Var = aVar8.f60149c;
                                                    bVar.f60022a = q1Var;
                                                    bVar.f60023b = e2Var7;
                                                    bVar.f60024c = r0Var6;
                                                    bVar.f60025d = r1Var5;
                                                    bVar.f60026e = aVar7;
                                                    bVar.f60027f = null;
                                                    bVar.f60032k = 8;
                                                    if (e2Var7.J(g2Var, r1Var5, bVar) == coroutineSingletons) {
                                                        r1Var6 = r1Var5;
                                                        r0Var7 = r0Var6;
                                                        e2Var8 = e2Var7;
                                                        q1Var6 = q1Var;
                                                        r12 = aVar7;
                                                        Unit unit4 = Unit.f107790a;
                                                        r12.i(null);
                                                        r0Var5 = r0Var7;
                                                        e2Var2 = e2Var8;
                                                        q1Var5 = q1Var6;
                                                        if (C0508a.f60021a[r1Var6.ordinal()] == 1) {
                                                            e2Var10 = e2Var2;
                                                            k5Var2 = null;
                                                            r1Var8 = r1Var6;
                                                            bVar.f60022a = q1Var5;
                                                            bVar.f60023b = e2Var2;
                                                            bVar.f60024c = r0Var5;
                                                            bVar.f60025d = r1Var6;
                                                            bVar.f60026e = null;
                                                            bVar.f60027f = null;
                                                            bVar.f60028g = null;
                                                            bVar.f60029h = null;
                                                            bVar.f60032k = 10;
                                                            if (e2Var10.H(r1Var8, k5Var2, bVar) != coroutineSingletons) {
                                                                e2Var11 = e2Var2;
                                                                r1Var9 = r1Var6;
                                                                r0Var8 = r0Var5;
                                                                q1Var7 = q1Var5;
                                                                if (r1Var9 == r1.REFRESH) {
                                                                    aVar11 = ((e2) e2Var11).f59935l;
                                                                    aVar12 = aVar11.f60148b;
                                                                    bVar.f60022a = q1Var7;
                                                                    bVar.f60023b = e2Var11;
                                                                    bVar.f60024c = r0Var8;
                                                                    bVar.f60025d = aVar11;
                                                                    bVar.f60026e = aVar12;
                                                                    bVar.f60032k = 11;
                                                                    break;
                                                                }
                                                                r0Var = r0Var8;
                                                                e2Var2 = e2Var11;
                                                                q1Var = q1Var7;
                                                                r1Var10 = r1.APPEND;
                                                                if (q1Var.i() instanceof o1.a) {
                                                                }
                                                                return Unit.f107790a;
                                                            }
                                                        } else {
                                                            aVar9 = ((e2) e2Var2).f59935l;
                                                            aVar10 = aVar9.f60148b;
                                                            bVar.f60022a = q1Var5;
                                                            bVar.f60023b = e2Var2;
                                                            bVar.f60024c = r0Var5;
                                                            bVar.f60025d = r1Var6;
                                                            bVar.f60026e = aVar9;
                                                            bVar.f60027f = aVar10;
                                                            bVar.f60028g = r1Var6;
                                                            bVar.f60029h = e2Var2;
                                                            bVar.f60032k = 9;
                                                            if (aVar10.h(null, bVar) != coroutineSingletons) {
                                                                e2Var9 = e2Var2;
                                                                r1Var7 = r1Var6;
                                                                try {
                                                                    k5Var2 = aVar9.f60149c.k().get(r1Var7);
                                                                    aVar10.i(null);
                                                                    e2Var10 = e2Var2;
                                                                    r1Var8 = r1Var6;
                                                                    r1Var6 = r1Var7;
                                                                    e2Var2 = e2Var9;
                                                                    bVar.f60022a = q1Var5;
                                                                    bVar.f60023b = e2Var2;
                                                                    bVar.f60024c = r0Var5;
                                                                    bVar.f60025d = r1Var6;
                                                                    bVar.f60026e = null;
                                                                    bVar.f60027f = null;
                                                                    bVar.f60028g = null;
                                                                    bVar.f60029h = null;
                                                                    bVar.f60032k = 10;
                                                                    if (e2Var10.H(r1Var8, k5Var2, bVar) != coroutineSingletons) {
                                                                    }
                                                                } finally {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                q1Var5 = q1Var;
                                                r0Var5 = r0Var;
                                                r1Var6 = r1Var5;
                                                if (C0508a.f60021a[r1Var6.ordinal()] == 1) {
                                                }
                                            }
                                            return coroutineSingletons;
                                        } finally {
                                        }
                                    case 2:
                                        kotlinx.coroutines.sync.a aVar26 = (kotlinx.coroutines.sync.a) bVar.f60027f;
                                        g2.a aVar27 = (g2.a) bVar.f60026e;
                                        r1 r1Var16 = (r1) bVar.f60025d;
                                        kotlinx.coroutines.r0 r0Var13 = (kotlinx.coroutines.r0) bVar.f60024c;
                                        e2<Key, Value> e2Var17 = (e2) bVar.f60023b;
                                        q1 q1Var8 = (q1) bVar.f60022a;
                                        ResultKt.n(obj);
                                        g2 g2Var4 = aVar27.f60149c;
                                        bVar.f60022a = q1Var8;
                                        bVar.f60023b = e2Var17;
                                        bVar.f60024c = r0Var13;
                                        bVar.f60025d = r1Var16;
                                        bVar.f60026e = aVar26;
                                        bVar.f60027f = null;
                                        bVar.f60032k = 3;
                                        if (e2Var17.J(g2Var4, r1Var16, bVar) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                        r1Var = r1Var16;
                                        r0Var3 = r0Var13;
                                        e2Var3 = e2Var17;
                                        q1Var3 = q1Var8;
                                        r12 = aVar26;
                                        Unit unit5 = Unit.f107790a;
                                        r12.i(null);
                                        r0Var2 = r0Var3;
                                        e2Var2 = e2Var3;
                                        q1Var2 = q1Var3;
                                        if (C0508a.f60021a[r1Var.ordinal()] == 1) {
                                        }
                                        break;
                                    case 3:
                                        kotlinx.coroutines.sync.a aVar28 = (kotlinx.coroutines.sync.a) bVar.f60026e;
                                        r1Var = (r1) bVar.f60025d;
                                        r0Var3 = (kotlinx.coroutines.r0) bVar.f60024c;
                                        e2Var3 = (e2) bVar.f60023b;
                                        q1Var3 = (q1) bVar.f60022a;
                                        ResultKt.n(obj);
                                        r12 = aVar28;
                                        Unit unit52 = Unit.f107790a;
                                        r12.i(null);
                                        r0Var2 = r0Var3;
                                        e2Var2 = e2Var3;
                                        q1Var2 = q1Var3;
                                        if (C0508a.f60021a[r1Var.ordinal()] == 1) {
                                        }
                                        break;
                                    case 4:
                                        e2Var2 = (e2) bVar.f60029h;
                                        r1Var = (r1) bVar.f60028g;
                                        aVar4 = (kotlinx.coroutines.sync.a) bVar.f60027f;
                                        aVar3 = (g2.a) bVar.f60026e;
                                        r1Var2 = (r1) bVar.f60025d;
                                        r0Var2 = (kotlinx.coroutines.r0) bVar.f60024c;
                                        e2Var4 = (e2) bVar.f60023b;
                                        q1Var2 = (q1) bVar.f60022a;
                                        ResultKt.n(obj);
                                        k5Var = aVar3.f60149c.k().get(r1Var2);
                                        aVar4.i(null);
                                        e2Var5 = e2Var2;
                                        r1Var3 = r1Var;
                                        r1Var = r1Var2;
                                        e2Var2 = e2Var4;
                                        bVar.f60022a = q1Var2;
                                        bVar.f60023b = e2Var2;
                                        bVar.f60024c = r0Var2;
                                        bVar.f60025d = r1Var;
                                        bVar.f60026e = null;
                                        bVar.f60027f = null;
                                        bVar.f60028g = null;
                                        bVar.f60029h = null;
                                        bVar.f60032k = 5;
                                        if (e2Var5.H(r1Var3, k5Var, bVar) != coroutineSingletons) {
                                        }
                                        return coroutineSingletons;
                                    case 5:
                                        r1Var4 = (r1) bVar.f60025d;
                                        kotlinx.coroutines.r0 r0Var14 = (kotlinx.coroutines.r0) bVar.f60024c;
                                        e2<Key, Value> e2Var18 = (e2) bVar.f60023b;
                                        q1 q1Var9 = (q1) bVar.f60022a;
                                        ResultKt.n(obj);
                                        q1Var4 = q1Var9;
                                        e2Var6 = e2Var18;
                                        r0Var4 = r0Var14;
                                        if (r1Var4 == r1.REFRESH) {
                                        }
                                        r0Var = r0Var4;
                                        e2Var2 = e2Var6;
                                        q1Var = q1Var4;
                                        r1Var5 = r1.PREPEND;
                                        if (!(q1Var.j() instanceof o1.a)) {
                                        }
                                        return coroutineSingletons;
                                    case 6:
                                        aVar6 = (kotlinx.coroutines.sync.a) bVar.f60026e;
                                        aVar5 = (g2.a) bVar.f60025d;
                                        r0Var4 = (kotlinx.coroutines.r0) bVar.f60024c;
                                        e2Var6 = (e2) bVar.f60023b;
                                        q1Var4 = (q1) bVar.f60022a;
                                        ResultKt.n(obj);
                                        try {
                                            o1 o1VarA2 = aVar5.f60149c.q().a(r1.REFRESH);
                                            aVar6.i(null);
                                            if (!(o1VarA2 instanceof o1.a)) {
                                                e2Var6.K(r0Var4);
                                            }
                                            r0Var = r0Var4;
                                            e2Var2 = e2Var6;
                                            q1Var = q1Var4;
                                            r1Var5 = r1.PREPEND;
                                            if (!(q1Var.j() instanceof o1.a)) {
                                            }
                                            return coroutineSingletons;
                                        } finally {
                                        }
                                    case 7:
                                        kotlinx.coroutines.sync.a aVar29 = (kotlinx.coroutines.sync.a) bVar.f60027f;
                                        aVar8 = (g2.a) bVar.f60026e;
                                        r1Var5 = (r1) bVar.f60025d;
                                        r0Var6 = (kotlinx.coroutines.r0) bVar.f60024c;
                                        e2Var7 = (e2) bVar.f60023b;
                                        q1 q1Var10 = (q1) bVar.f60022a;
                                        ResultKt.n(obj);
                                        q1Var = q1Var10;
                                        aVar7 = aVar29;
                                        g2Var = aVar8.f60149c;
                                        bVar.f60022a = q1Var;
                                        bVar.f60023b = e2Var7;
                                        bVar.f60024c = r0Var6;
                                        bVar.f60025d = r1Var5;
                                        bVar.f60026e = aVar7;
                                        bVar.f60027f = null;
                                        bVar.f60032k = 8;
                                        if (e2Var7.J(g2Var, r1Var5, bVar) == coroutineSingletons) {
                                        }
                                        break;
                                    case 8:
                                        kotlinx.coroutines.sync.a aVar30 = (kotlinx.coroutines.sync.a) bVar.f60026e;
                                        r1Var6 = (r1) bVar.f60025d;
                                        r0Var7 = (kotlinx.coroutines.r0) bVar.f60024c;
                                        e2Var8 = (e2) bVar.f60023b;
                                        q1Var6 = (q1) bVar.f60022a;
                                        ResultKt.n(obj);
                                        r12 = aVar30;
                                        Unit unit42 = Unit.f107790a;
                                        r12.i(null);
                                        r0Var5 = r0Var7;
                                        e2Var2 = e2Var8;
                                        q1Var5 = q1Var6;
                                        if (C0508a.f60021a[r1Var6.ordinal()] == 1) {
                                        }
                                        break;
                                    case 9:
                                        e2Var2 = (e2) bVar.f60029h;
                                        r1Var6 = (r1) bVar.f60028g;
                                        aVar10 = (kotlinx.coroutines.sync.a) bVar.f60027f;
                                        aVar9 = (g2.a) bVar.f60026e;
                                        r1Var7 = (r1) bVar.f60025d;
                                        r0Var5 = (kotlinx.coroutines.r0) bVar.f60024c;
                                        e2Var9 = (e2) bVar.f60023b;
                                        q1Var5 = (q1) bVar.f60022a;
                                        ResultKt.n(obj);
                                        k5Var2 = aVar9.f60149c.k().get(r1Var7);
                                        aVar10.i(null);
                                        e2Var10 = e2Var2;
                                        r1Var8 = r1Var6;
                                        r1Var6 = r1Var7;
                                        e2Var2 = e2Var9;
                                        bVar.f60022a = q1Var5;
                                        bVar.f60023b = e2Var2;
                                        bVar.f60024c = r0Var5;
                                        bVar.f60025d = r1Var6;
                                        bVar.f60026e = null;
                                        bVar.f60027f = null;
                                        bVar.f60028g = null;
                                        bVar.f60029h = null;
                                        bVar.f60032k = 10;
                                        if (e2Var10.H(r1Var8, k5Var2, bVar) != coroutineSingletons) {
                                        }
                                        return coroutineSingletons;
                                    case 10:
                                        r1Var9 = (r1) bVar.f60025d;
                                        kotlinx.coroutines.r0 r0Var15 = (kotlinx.coroutines.r0) bVar.f60024c;
                                        e2<Key, Value> e2Var19 = (e2) bVar.f60023b;
                                        q1 q1Var11 = (q1) bVar.f60022a;
                                        ResultKt.n(obj);
                                        q1Var7 = q1Var11;
                                        e2Var11 = e2Var19;
                                        r0Var8 = r0Var15;
                                        if (r1Var9 == r1.REFRESH) {
                                        }
                                        r0Var = r0Var8;
                                        e2Var2 = e2Var11;
                                        q1Var = q1Var7;
                                        r1Var10 = r1.APPEND;
                                        if (q1Var.i() instanceof o1.a) {
                                        }
                                        return Unit.f107790a;
                                    case 11:
                                        aVar12 = (kotlinx.coroutines.sync.a) bVar.f60026e;
                                        aVar11 = (g2.a) bVar.f60025d;
                                        r0Var8 = (kotlinx.coroutines.r0) bVar.f60024c;
                                        e2Var11 = (e2) bVar.f60023b;
                                        q1Var7 = (q1) bVar.f60022a;
                                        ResultKt.n(obj);
                                        try {
                                            o1 o1VarA3 = aVar11.f60149c.q().a(r1.REFRESH);
                                            aVar12.i(null);
                                            if (!(o1VarA3 instanceof o1.a)) {
                                                e2Var11.K(r0Var8);
                                            }
                                            r0Var = r0Var8;
                                            e2Var2 = e2Var11;
                                            q1Var = q1Var7;
                                            r1Var10 = r1.APPEND;
                                            if (q1Var.i() instanceof o1.a) {
                                            }
                                            return Unit.f107790a;
                                        } finally {
                                        }
                                    case 12:
                                        kotlinx.coroutines.sync.a aVar31 = (kotlinx.coroutines.sync.a) bVar.f60026e;
                                        aVar14 = (g2.a) bVar.f60025d;
                                        r1Var10 = (r1) bVar.f60024c;
                                        r0Var10 = (kotlinx.coroutines.r0) bVar.f60023b;
                                        e2Var12 = (e2) bVar.f60022a;
                                        ResultKt.n(obj);
                                        aVar13 = aVar31;
                                        g2Var2 = aVar14.f60149c;
                                        bVar.f60022a = e2Var12;
                                        bVar.f60023b = r0Var10;
                                        bVar.f60024c = r1Var10;
                                        bVar.f60025d = aVar13;
                                        bVar.f60026e = null;
                                        bVar.f60032k = 13;
                                        if (e2Var12.J(g2Var2, r1Var10, bVar) == coroutineSingletons) {
                                        }
                                        break;
                                    case 13:
                                        kotlinx.coroutines.sync.a aVar32 = (kotlinx.coroutines.sync.a) bVar.f60025d;
                                        r1Var11 = (r1) bVar.f60024c;
                                        r0Var11 = (kotlinx.coroutines.r0) bVar.f60023b;
                                        e2Var13 = (e2) bVar.f60022a;
                                        ResultKt.n(obj);
                                        r12 = aVar32;
                                        Unit unit32 = Unit.f107790a;
                                        r12.i(null);
                                        r0Var9 = r0Var11;
                                        e2Var2 = e2Var13;
                                        if (C0508a.f60021a[r1Var11.ordinal()] == 1) {
                                        }
                                        break;
                                    case 14:
                                        e2Var2 = (e2) bVar.f60028g;
                                        r1Var12 = (r1) bVar.f60027f;
                                        aVar16 = (kotlinx.coroutines.sync.a) bVar.f60026e;
                                        aVar15 = (g2.a) bVar.f60025d;
                                        r1Var13 = (r1) bVar.f60024c;
                                        r0Var9 = (kotlinx.coroutines.r0) bVar.f60023b;
                                        e2Var14 = (e2) bVar.f60022a;
                                        ResultKt.n(obj);
                                        k5Var3 = aVar15.f60149c.k().get(r1Var13);
                                        aVar16.i(null);
                                        r1Var14 = r1Var12;
                                        r1Var11 = r1Var13;
                                        e2Var15 = e2Var2;
                                        e2Var2 = e2Var14;
                                        bVar.f60022a = e2Var2;
                                        bVar.f60023b = r0Var9;
                                        bVar.f60024c = r1Var11;
                                        bVar.f60025d = null;
                                        bVar.f60026e = null;
                                        bVar.f60027f = null;
                                        bVar.f60028g = null;
                                        bVar.f60032k = 15;
                                        if (e2Var15.H(r1Var14, k5Var3, bVar) != coroutineSingletons) {
                                        }
                                        return coroutineSingletons;
                                    case 15:
                                        r1 r1Var17 = (r1) bVar.f60024c;
                                        r0Var12 = (kotlinx.coroutines.r0) bVar.f60023b;
                                        e2<Key, Value> e2Var20 = (e2) bVar.f60022a;
                                        ResultKt.n(obj);
                                        r1Var11 = r1Var17;
                                        e2Var2 = e2Var20;
                                        if (r1Var11 == r1.REFRESH) {
                                        }
                                        return Unit.f107790a;
                                    case 16:
                                        aVar17 = (kotlinx.coroutines.sync.a) bVar.f60025d;
                                        aVar18 = (g2.a) bVar.f60024c;
                                        r0Var12 = (kotlinx.coroutines.r0) bVar.f60023b;
                                        e2Var16 = (e2) bVar.f60022a;
                                        ResultKt.n(obj);
                                        o1VarA = aVar18.f60149c.q().a(r1.REFRESH);
                                        aVar17.i(null);
                                        if (!(o1VarA instanceof o1.a)) {
                                        }
                                        return Unit.f107790a;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(kotlinx.coroutines.channels.p<Unit> pVar, e2<Key, Value> e2Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f60017c = pVar;
                this.f60018d = e2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.f60017c, this.f60018d, continuation);
                cVar.f60016b = obj;
                return cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f60015a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f60016b;
                    kotlinx.coroutines.flow.i iVarX = kotlinx.coroutines.flow.k.X(this.f60017c);
                    a aVar = new a(this.f60018d, r0Var);
                    this.f60015a = 1;
                    if (iVarX.collect(aVar, this) == coroutineSingletons) {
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
                return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(e2<Key, Value> e2Var, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f60003f = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = new k(this.f60003f, continuation);
            kVar.f60002e = obj;
            return kVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00f6  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x010d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            b5 b5Var;
            w4<Key, Value> w4VarB;
            y3<Key, Value> y3Var;
            g2.a aVar;
            kotlinx.coroutines.sync.a aVar2;
            b5 b5Var2;
            w4<Key, Value> w4Var;
            e2<Key, Value> e2Var;
            b5 b5Var3;
            kotlinx.coroutines.sync.a aVar3;
            b5 b5Var4;
            g2.a aVar4;
            o1 o1VarA;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60001d;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    b5Var = (b5) this.f60002e;
                    if (!((e2) this.f60003f).f59933j.compareAndSet(false, true)) {
                        throw new IllegalStateException("Attempt to collect twice from pageEventFlow, which is an illegal operation. Did you forget to call Flow<PagingData<*>>.cachedIn(coroutineScope)?");
                    }
                    kotlinx.coroutines.k.f(b5Var, null, null, new a(this.f60003f, b5Var, null), 3, null);
                    kotlinx.coroutines.channels.p pVarD = kotlinx.coroutines.channels.s.d(0, null, null, 6, null);
                    kotlinx.coroutines.k.f(b5Var, null, null, new b(this.f60003f, pVarD, null), 3, null);
                    kotlinx.coroutines.k.f(b5Var, null, null, new c(pVarD, this.f60003f, null), 3, null);
                    w4VarB = this.f60003f.B();
                    if (w4VarB != null) {
                        e2<Key, Value> e2Var2 = this.f60003f;
                        y3Var = ((e2) e2Var2).f59930g;
                        if (y3Var == null) {
                            g2.a aVar5 = ((e2) e2Var2).f59935l;
                            kotlinx.coroutines.sync.a aVar6 = aVar5.f60148b;
                            this.f60002e = b5Var;
                            this.f59998a = w4VarB;
                            this.f59999b = aVar5;
                            this.f60000c = aVar6;
                            this.f60001d = 1;
                            if (aVar6.h(null, this) != coroutineSingletons) {
                                aVar = aVar5;
                                aVar2 = aVar6;
                                b5Var2 = b5Var;
                                w4Var = w4VarB;
                            }
                        }
                        w4VarB.d(y3Var);
                        e2Var = this.f60003f;
                        this.f60002e = b5Var;
                        this.f59998a = null;
                        this.f59999b = null;
                        this.f60000c = null;
                        this.f60001d = 2;
                        if (e2Var.u(this) != coroutineSingletons) {
                            b5Var3 = b5Var;
                            g2.a aVar7 = ((e2) this.f60003f).f59935l;
                            aVar3 = aVar7.f60148b;
                            this.f60002e = b5Var3;
                            this.f59998a = aVar7;
                            this.f59999b = aVar3;
                            this.f60001d = 3;
                            if (aVar3.h(null, this) != coroutineSingletons) {
                            }
                        }
                    } else {
                        e2Var = this.f60003f;
                        this.f60002e = b5Var;
                        this.f59998a = null;
                        this.f59999b = null;
                        this.f60000c = null;
                        this.f60001d = 2;
                        if (e2Var.u(this) != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlinx.coroutines.sync.a aVar8 = (kotlinx.coroutines.sync.a) this.f59999b;
                        aVar4 = (g2.a) this.f59998a;
                        b5Var4 = (b5) this.f60002e;
                        ResultKt.n(obj);
                        aVar3 = aVar8;
                        try {
                            o1VarA = aVar4.f60149c.q().a(r1.REFRESH);
                            aVar2.i(null);
                            if (!(o1VarA instanceof o1.a)) {
                                this.f60003f.K(b5Var4);
                            }
                            return Unit.f107790a;
                        } finally {
                        }
                    }
                    b5Var3 = (b5) this.f60002e;
                    ResultKt.n(obj);
                    g2.a aVar72 = ((e2) this.f60003f).f59935l;
                    aVar3 = aVar72.f60148b;
                    this.f60002e = b5Var3;
                    this.f59998a = aVar72;
                    this.f59999b = aVar3;
                    this.f60001d = 3;
                    if (aVar3.h(null, this) != coroutineSingletons) {
                        b5Var4 = b5Var3;
                        aVar4 = aVar72;
                        o1VarA = aVar4.f60149c.q().a(r1.REFRESH);
                        aVar2.i(null);
                        if (!(o1VarA instanceof o1.a)) {
                        }
                        return Unit.f107790a;
                    }
                    return coroutineSingletons;
                }
                aVar2 = (kotlinx.coroutines.sync.a) this.f60000c;
                aVar = (g2.a) this.f59999b;
                w4Var = (w4) this.f59998a;
                b5Var2 = (b5) this.f60002e;
                ResultKt.n(obj);
                y3<Key, Value> y3VarG = aVar.f60149c.g(null);
                aVar2.i(null);
                b5 b5Var5 = b5Var2;
                y3Var = y3VarG;
                w4VarB = w4Var;
                b5Var = b5Var5;
                w4VarB.d(y3Var);
                e2Var = this.f60003f;
                this.f60002e = b5Var;
                this.f59998a = null;
                this.f59999b = null;
                this.f60000c = null;
                this.f60001d = 2;
                if (e2Var.u(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            } finally {
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b5<b2<Value>> b5Var, Continuation<? super Unit> continuation) {
            return ((k) create(b5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Lkotlinx/coroutines/flow/j;", "Landroidx/paging/b2;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$2", f = "PageFetcherSnapshot.kt", i = {0, 0}, l = {694, org.objectweb.asm.w.C3}, m = "invokeSuspend", n = {"this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$2\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,687:1\n471#2:688\n116#3,11:689\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$2\n*L\n194#1:688\n194#1:689,11\n*E\n"})
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super b2<Value>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f60035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f60036d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f60037e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(e2<Key, Value> e2Var, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f60037e = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = new l(this.f60037e, continuation);
            lVar.f60036d = obj;
            return lVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
        
            if (r1.emit(r2, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.j jVar;
            g2.a aVar;
            kotlinx.coroutines.sync.a aVar2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60035c;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    jVar = (kotlinx.coroutines.flow.j) this.f60036d;
                    aVar = ((e2) this.f60037e).f59935l;
                    kotlinx.coroutines.sync.a aVar3 = aVar.f60148b;
                    this.f60036d = aVar;
                    this.f60033a = aVar3;
                    this.f60034b = jVar;
                    this.f60035c = 1;
                    if (aVar3.h(null, this) != coroutineSingletons) {
                        aVar2 = aVar3;
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                jVar = (kotlinx.coroutines.flow.j) this.f60034b;
                aVar2 = (kotlinx.coroutines.sync.a) this.f60033a;
                aVar = (g2.a) this.f60036d;
                ResultKt.n(obj);
                q1 q1VarJ = aVar.f60149c.q().j();
                aVar2.i(null);
                b2.c cVar = new b2.c(q1VarJ, null, 2, null);
                this.f60036d = null;
                this.f60033a = null;
                this.f60034b = null;
                this.f60035c = 2;
            } catch (Throwable th) {
                aVar2.i(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super b2<Value>> jVar, Continuation<? super Unit> continuation) {
            return ((l) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$1", f = "PageFetcherSnapshot.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,687:1\n33#2,10:688\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$1\n*L\n239#1:688,10\n*E\n"})
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f60039b;

        /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/paging/k5;", "hint", "", "<anonymous>", "(Landroidx/paging/k5;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$1$jumpHint$1", f = "PageFetcherSnapshot.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<k5, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60040a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60041b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e2<Key, Value> f60042c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e2<Key, Value> e2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60042c = e2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f60042c, continuation);
                aVar.f60041b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f60040a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                k5 k5Var = (k5) this.f60041b;
                return Boolean.valueOf(k5Var.d() * (-1) > ((e2) this.f60042c).f59926c.f59824f || k5Var.c() * (-1) > ((e2) this.f60042c).f59926c.f59824f);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(k5 k5Var, Continuation<? super Boolean> continuation) {
                return ((a) create(k5Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(e2<Key, Value> e2Var, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f60039b = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f60039b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60038a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarA1 = kotlinx.coroutines.flow.k.a1(((e2) this.f60039b).f59932i.f(r1.APPEND), ((e2) this.f60039b).f59932i.f(r1.PREPEND));
                a aVar = new a(this.f60039b, null);
                this.f60038a = 1;
                obj = kotlinx.coroutines.flow.k.x0(iVarA1, aVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            k5 k5Var = (k5) obj;
            if (k5Var != null) {
                e2<Key, Value> e2Var = this.f60039b;
                if (t3.f60761a.a(3)) {
                    String message = "Jump triggered on PagingSource " + e2Var.A() + " by " + k5Var;
                    Intrinsics.p(message, "message");
                }
                ((e2) this.f60039b).f59931h.invoke();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((m) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$2", f = "PageFetcherSnapshot.kt", i = {0, 0}, l = {694, 248}, m = "invokeSuspend", n = {"this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$2\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,687:1\n471#2:688\n116#3,11:689\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$2\n*L\n247#1:688\n247#1:689,11\n*E\n"})
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f60045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f60046d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f60047e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(e2<Key, Value> e2Var, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f60047e = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f60047e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
        
            if (r1.s(r7, r3, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            e2<Key, Value> e2Var;
            g2.a aVar;
            kotlinx.coroutines.sync.a aVar2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60046d;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    e2Var = this.f60047e;
                    aVar = ((e2) e2Var).f59935l;
                    kotlinx.coroutines.sync.a aVar3 = aVar.f60148b;
                    this.f60043a = aVar;
                    this.f60044b = aVar3;
                    this.f60045c = e2Var;
                    this.f60046d = 1;
                    if (aVar3.h(null, this) != coroutineSingletons) {
                        aVar2 = aVar3;
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                e2Var = (e2) this.f60045c;
                aVar2 = (kotlinx.coroutines.sync.a) this.f60044b;
                aVar = (g2.a) this.f60043a;
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i<Integer> iVarF = aVar.f60149c.f();
                aVar2.i(null);
                r1 r1Var = r1.PREPEND;
                this.f60043a = null;
                this.f60044b = null;
                this.f60045c = null;
                this.f60046d = 2;
            } catch (Throwable th) {
                aVar2.i(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((n) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$3", f = "PageFetcherSnapshot.kt", i = {0, 0}, l = {694, 254}, m = "invokeSuspend", n = {"this_$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$3\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,687:1\n471#2:688\n116#3,11:689\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$3\n*L\n253#1:688\n253#1:689,11\n*E\n"})
    static final class o extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f60050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f60051d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f60052e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(e2<Key, Value> e2Var, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f60052e = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.f60052e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
        
            if (r1.s(r7, r3, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            e2<Key, Value> e2Var;
            g2.a aVar;
            kotlinx.coroutines.sync.a aVar2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60051d;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    e2Var = this.f60052e;
                    aVar = ((e2) e2Var).f59935l;
                    kotlinx.coroutines.sync.a aVar3 = aVar.f60148b;
                    this.f60048a = aVar;
                    this.f60049b = aVar3;
                    this.f60050c = e2Var;
                    this.f60051d = 1;
                    if (aVar3.h(null, this) != coroutineSingletons) {
                        aVar2 = aVar3;
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                e2Var = (e2) this.f60050c;
                aVar2 = (kotlinx.coroutines.sync.a) this.f60049b;
                aVar = (g2.a) this.f60048a;
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i<Integer> iVarE = aVar.f60149c.e();
                aVar2.i(null);
                r1 r1Var = r1.APPEND;
                this.f60048a = null;
                this.f60049b = null;
                this.f60050c = null;
                this.f60051d = 2;
            } catch (Throwable th) {
                aVar2.i(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((o) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public e2(@qd.m Key key, @qd.l w3<Key, Value> pagingSource, @qd.l c3 config, @qd.l kotlinx.coroutines.flow.i<Unit> retryFlow, int i10, @qd.m w4<Key, Value> w4Var, @qd.m y3<Key, Value> y3Var, @qd.l Function0<Unit> jumpCallback) {
        Intrinsics.p(pagingSource, "pagingSource");
        Intrinsics.p(config, "config");
        Intrinsics.p(retryFlow, "retryFlow");
        Intrinsics.p(jumpCallback, "jumpCallback");
        this.f59924a = key;
        this.f59925b = pagingSource;
        this.f59926c = config;
        this.f59927d = retryFlow;
        this.f59928e = i10;
        this.f59929f = w4Var;
        this.f59930g = y3Var;
        this.f59931h = jumpCallback;
        if (config.f59824f != Integer.MIN_VALUE && !pagingSource.e()) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.");
        }
        this.f59932i = new r0();
        this.f59933j = new AtomicBoolean(false);
        this.f59934k = kotlinx.coroutines.channels.s.d(-2, null, null, 6, null);
        this.f59935l = new g2.a<>(config);
        kotlinx.coroutines.a0 a0VarC = kotlinx.coroutines.q2.c(null, 1, null);
        this.f59936m = a0VarC;
        this.f59937n = new w.e(new l(this, null), q.a(a0VarC, new k(this, null)));
    }

    private final w3.a<Key> C(r1 r1Var, Key key) {
        return w3.a.f60804c.a(r1Var, key, r1Var == r1.REFRESH ? this.f59928e : this.f59926c.f59819a, this.f59926c.f59821c);
    }

    private final String D(r1 r1Var, Key key, w3.b<Key, Value> bVar) {
        if (bVar == null) {
            return "End " + r1Var + " with loadkey " + key + ". Load CANCELLED.";
        }
        return "End " + r1Var + " with loadKey " + key + ". Returned " + bVar;
    }

    private final Key E(g2<Key, Value> g2Var, r1 r1Var, int i10, int i11) {
        if (i10 == g2Var.j(r1Var) && !(g2Var.q().a(r1Var) instanceof o1.a) && i11 < this.f59926c.f59820b) {
            return r1Var == r1.PREPEND ? (Key) ((w3.b.c) CollectionsKt.G2(g2Var.n())).w() : (Key) ((w3.b.c) CollectionsKt.u3(g2Var.n())).t();
        }
        return null;
    }

    private final void F() {
        r();
        this.f59925b.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object H(r1 r1Var, k5 k5Var, Continuation<? super Unit> continuation) throws Throwable {
        if (a.f59938a[r1Var.ordinal()] == 1) {
            Object objU = u(continuation);
            return objU == CoroutineSingletons.COROUTINE_SUSPENDED ? objU : Unit.f107790a;
        }
        if (k5Var == null) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        }
        this.f59932i.c(r1Var, k5Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object I(g2<Key, Value> g2Var, r1 r1Var, o1.a aVar, Continuation<? super Unit> continuation) {
        if (Intrinsics.g(g2Var.q().a(r1Var), aVar)) {
            return Unit.f107790a;
        }
        g2Var.q().f(r1Var, aVar);
        Object objR0 = this.f59934k.r0(new b2.c(g2Var.q().j(), null), continuation);
        return objR0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objR0 : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object J(g2<Key, Value> g2Var, r1 r1Var, Continuation<? super Unit> continuation) {
        o1 o1VarA = g2Var.q().a(r1Var);
        o1.b bVar = o1.b.f60529b;
        if (Intrinsics.g(o1VarA, bVar)) {
            return Unit.f107790a;
        }
        g2Var.q().f(r1Var, bVar);
        Object objR0 = this.f59934k.r0(new b2.c(g2Var.q().j(), null), continuation);
        return objR0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objR0 : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(kotlinx.coroutines.r0 r0Var) {
        if (this.f59926c.f59824f != Integer.MIN_VALUE) {
            kotlinx.coroutines.k.f(r0Var, null, null, new m(this, null), 3, null);
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new n(this, null), 3, null);
        kotlinx.coroutines.k.f(r0Var, null, null, new o(this, null), 3, null);
    }

    public static Unit a() {
        return Unit.f107790a;
    }

    private static final Unit b() {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object s(kotlinx.coroutines.flow.i<Integer> iVar, r1 r1Var, Continuation<? super Unit> continuation) {
        Object objCollect = kotlinx.coroutines.flow.k.W(n0.f(n0.h(iVar, new b(null, this, r1Var)), new c(r1Var, null))).collect(new d(this, r1Var), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d7 A[Catch: all -> 0x009b, PHI: r2
      0x00d7: PHI (r2v9 ??) = (r2v52 ??), (r2v53 ??) binds: [B:38:0x00d3, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x009b, blocks: (B:28:0x0097, B:40:0x00d7, B:37:0x00c3), top: B:138:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0117 A[PHI: r14
      0x0117: PHI (r14v11 java.lang.Object) = (r14v10 java.lang.Object), (r14v1 java.lang.Object) binds: [B:45:0x0113, B:26:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015e A[Catch: all -> 0x016c, TryCatch #3 {all -> 0x016c, blocks: (B:53:0x0135, B:55:0x015e, B:58:0x016f, B:60:0x0178), top: B:141:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0178 A[Catch: all -> 0x016c, TRY_LEAVE, TryCatch #3 {all -> 0x016c, blocks: (B:53:0x0135, B:55:0x015e, B:58:0x016f, B:60:0x0178), top: B:141:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0243  */
    /* JADX WARN: Type inference failed for: r13v0, types: [androidx.paging.e2, androidx.paging.e2<Key, Value>] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r2v37, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Continuation<? super Unit> continuation) throws Throwable {
        g gVar;
        g2.a<Key, Value> aVar;
        kotlinx.coroutines.sync.a aVar2;
        g2 g2Var;
        r1 r1Var;
        w3.b bVar;
        g2.a<Key, Value> aVar3;
        kotlinx.coroutines.sync.a aVar4;
        w3.b bVar2;
        g2.a<Key, Value> aVar5;
        kotlinx.coroutines.sync.a aVar6;
        w3.b bVar3;
        boolean zS;
        w3.b bVar4;
        g2.a<Key, Value> aVar7;
        kotlinx.coroutines.sync.a aVar8;
        w3.b bVar5;
        kotlinx.coroutines.channels.p<b2<Value>> pVar;
        b2<Value> b2VarV;
        g2.a<Key, Value> aVar9;
        kotlinx.coroutines.sync.a aVar10;
        w3.b bVar6;
        w3.b.c cVar;
        kotlinx.coroutines.sync.a aVar11;
        g2 g2Var2;
        o1.a aVar12;
        r1 r1Var2;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f59970f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f59970f = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, continuation);
            }
        }
        Object objJ = gVar.f59968d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r22 = gVar.f59970f;
        try {
            try {
                switch (r22) {
                    case 0:
                        ResultKt.n(objJ);
                        aVar = this.f59935l;
                        kotlinx.coroutines.sync.a aVar13 = ((g2.a) aVar).f60148b;
                        gVar.f59965a = aVar;
                        gVar.f59966b = aVar13;
                        gVar.f59970f = 1;
                        if (aVar13.h(null, gVar) != coroutineSingletons) {
                            aVar2 = aVar13;
                            g2Var = ((g2.a) aVar).f60149c;
                            r1Var = r1.REFRESH;
                            gVar.f59965a = aVar2;
                            gVar.f59966b = null;
                            gVar.f59970f = 2;
                            r22 = aVar2;
                            if (J(g2Var, r1Var, gVar) == coroutineSingletons) {
                                Unit unit = Unit.f107790a;
                                r22.i(null);
                                w3.a<Key> aVarC = C(r1.REFRESH, this.f59924a);
                                if (t3.f60761a.a(3)) {
                                    String message = "Start REFRESH with loadKey " + this.f59924a + " on " + this.f59925b;
                                    Intrinsics.p(message, "message");
                                }
                                w3<Key, Value> w3Var = this.f59925b;
                                gVar.f59965a = null;
                                gVar.f59970f = 3;
                                objJ = w3Var.j(aVarC, gVar);
                                if (objJ != coroutineSingletons) {
                                    bVar = (w3.b) objJ;
                                    if (!(bVar instanceof w3.b.c)) {
                                        aVar5 = this.f59935l;
                                        aVar6 = ((g2.a) aVar5).f60148b;
                                        gVar.f59965a = bVar;
                                        gVar.f59966b = aVar5;
                                        gVar.f59967c = aVar6;
                                        gVar.f59970f = 4;
                                        if (aVar6.h(null, gVar) != coroutineSingletons) {
                                            bVar3 = bVar;
                                            try {
                                                g2 g2Var3 = ((g2.a) aVar5).f60149c;
                                                r1 r1Var3 = r1.REFRESH;
                                                zS = g2Var3.s(0, r1Var3, (w3.b.c) bVar3, this.f59924a);
                                                z1 z1VarQ = g2Var3.q();
                                                o1.c.f60530b.getClass();
                                                z1VarQ.f(r1Var3, o1.c.f60532d);
                                                if (((w3.b.c) bVar3).w() == null) {
                                                    g2Var3.q().f(r1.PREPEND, o1.c.f60531c);
                                                }
                                                if (((w3.b.c) bVar3).t() == null) {
                                                    g2Var3.q().f(r1.APPEND, o1.c.f60531c);
                                                }
                                                if (zS) {
                                                    if (t3.f60761a.a(2)) {
                                                        String message2 = D(r1Var3, this.f59924a, null);
                                                        Intrinsics.p(message2, "message");
                                                    }
                                                    bVar4 = bVar3;
                                                    if (this.f59929f != null) {
                                                    }
                                                    return Unit.f107790a;
                                                }
                                                if (t3.f60761a.a(3)) {
                                                    String message3 = D(r1Var3, this.f59924a, bVar3);
                                                    Intrinsics.p(message3, "message");
                                                }
                                                aVar7 = this.f59935l;
                                                kotlinx.coroutines.sync.a aVar14 = ((g2.a) aVar7).f60148b;
                                                gVar.f59965a = bVar3;
                                                gVar.f59966b = aVar7;
                                                gVar.f59967c = aVar14;
                                                gVar.f59970f = 5;
                                                if (aVar14.h(null, gVar) != coroutineSingletons) {
                                                    aVar8 = aVar14;
                                                    bVar5 = bVar3;
                                                    g2 g2Var4 = ((g2.a) aVar7).f60149c;
                                                    pVar = this.f59934k;
                                                    b2VarV = g2Var4.v((w3.b.c) bVar5, r1.REFRESH);
                                                    gVar.f59965a = bVar5;
                                                    gVar.f59966b = aVar8;
                                                    gVar.f59967c = null;
                                                    gVar.f59970f = 6;
                                                    if (pVar.r0(b2VarV, gVar) == coroutineSingletons) {
                                                        bVar4 = bVar5;
                                                        r22 = aVar8;
                                                        Unit unit2 = Unit.f107790a;
                                                        if (this.f59929f != null) {
                                                            w3.b.c cVar2 = (w3.b.c) bVar4;
                                                            if (cVar2.w() == null || cVar2.t() == null) {
                                                                aVar9 = this.f59935l;
                                                                kotlinx.coroutines.sync.a aVar15 = ((g2.a) aVar9).f60148b;
                                                                gVar.f59965a = bVar4;
                                                                gVar.f59966b = aVar9;
                                                                gVar.f59967c = aVar15;
                                                                gVar.f59970f = 7;
                                                                if (aVar15.h(null, gVar) != coroutineSingletons) {
                                                                    aVar10 = aVar15;
                                                                    bVar6 = bVar4;
                                                                    try {
                                                                        y3<Key, Value> y3VarG = ((g2.a) aVar9).f60149c.g(this.f59932i.e());
                                                                        aVar10.i(null);
                                                                        cVar = (w3.b.c) bVar6;
                                                                        if (cVar.w() == null) {
                                                                            this.f59929f.e(r1.PREPEND, y3VarG);
                                                                        }
                                                                        if (cVar.t() == null) {
                                                                            this.f59929f.e(r1.APPEND, y3VarG);
                                                                        }
                                                                    } finally {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        return Unit.f107790a;
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                        break;
                                    } else {
                                        if (!(bVar instanceof w3.b.a)) {
                                            if (!(bVar instanceof w3.b.C0541b)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            if (t3.f60761a.a(2)) {
                                                String message4 = D(r1.REFRESH, this.f59924a, bVar);
                                                Intrinsics.p(message4, "message");
                                            }
                                            F();
                                            return Unit.f107790a;
                                        }
                                        if (t3.f60761a.a(2)) {
                                            String message5 = D(r1.REFRESH, this.f59924a, bVar);
                                            Intrinsics.p(message5, "message");
                                        }
                                        aVar3 = this.f59935l;
                                        aVar4 = ((g2.a) aVar3).f60148b;
                                        gVar.f59965a = bVar;
                                        gVar.f59966b = aVar3;
                                        gVar.f59967c = aVar4;
                                        gVar.f59970f = 8;
                                        if (aVar4.h(null, gVar) != coroutineSingletons) {
                                            bVar2 = bVar;
                                            try {
                                                g2Var2 = ((g2.a) aVar3).f60149c;
                                                aVar12 = new o1.a(((w3.b.a) bVar2).i());
                                                r1Var2 = r1.REFRESH;
                                                gVar.f59965a = aVar4;
                                                gVar.f59966b = null;
                                                gVar.f59967c = null;
                                                gVar.f59970f = 9;
                                                if (I(g2Var2, r1Var2, aVar12, gVar) != coroutineSingletons) {
                                                    aVar11 = aVar4;
                                                    return Unit.f107790a;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                aVar11 = aVar4;
                                                throw th;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutineSingletons;
                    case 1:
                        kotlinx.coroutines.sync.a aVar16 = (kotlinx.coroutines.sync.a) gVar.f59966b;
                        aVar = (g2.a) gVar.f59965a;
                        ResultKt.n(objJ);
                        aVar2 = aVar16;
                        g2Var = ((g2.a) aVar).f60149c;
                        r1Var = r1.REFRESH;
                        gVar.f59965a = aVar2;
                        gVar.f59966b = null;
                        gVar.f59970f = 2;
                        r22 = aVar2;
                        if (J(g2Var, r1Var, gVar) == coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    case 2:
                        kotlinx.coroutines.sync.a aVar17 = (kotlinx.coroutines.sync.a) gVar.f59965a;
                        ResultKt.n(objJ);
                        r22 = aVar17;
                        Unit unit3 = Unit.f107790a;
                        r22.i(null);
                        w3.a<Key> aVarC2 = C(r1.REFRESH, this.f59924a);
                        if (t3.f60761a.a(3)) {
                        }
                        w3<Key, Value> w3Var2 = this.f59925b;
                        gVar.f59965a = null;
                        gVar.f59970f = 3;
                        objJ = w3Var2.j(aVarC2, gVar);
                        if (objJ != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    case 3:
                        ResultKt.n(objJ);
                        bVar = (w3.b) objJ;
                        if (!(bVar instanceof w3.b.c)) {
                        }
                        return coroutineSingletons;
                    case 4:
                        aVar6 = (kotlinx.coroutines.sync.a) gVar.f59967c;
                        aVar5 = (g2.a) gVar.f59966b;
                        bVar3 = (w3.b) gVar.f59965a;
                        ResultKt.n(objJ);
                        g2 g2Var32 = ((g2.a) aVar5).f60149c;
                        r1 r1Var32 = r1.REFRESH;
                        zS = g2Var32.s(0, r1Var32, (w3.b.c) bVar3, this.f59924a);
                        z1 z1VarQ2 = g2Var32.q();
                        o1.c.f60530b.getClass();
                        z1VarQ2.f(r1Var32, o1.c.f60532d);
                        if (((w3.b.c) bVar3).w() == null) {
                        }
                        if (((w3.b.c) bVar3).t() == null) {
                        }
                        if (zS) {
                        }
                        break;
                    case 5:
                        kotlinx.coroutines.sync.a aVar18 = (kotlinx.coroutines.sync.a) gVar.f59967c;
                        aVar7 = (g2.a) gVar.f59966b;
                        bVar5 = (w3.b) gVar.f59965a;
                        ResultKt.n(objJ);
                        aVar8 = aVar18;
                        g2 g2Var42 = ((g2.a) aVar7).f60149c;
                        pVar = this.f59934k;
                        b2VarV = g2Var42.v((w3.b.c) bVar5, r1.REFRESH);
                        gVar.f59965a = bVar5;
                        gVar.f59966b = aVar8;
                        gVar.f59967c = null;
                        gVar.f59970f = 6;
                        if (pVar.r0(b2VarV, gVar) == coroutineSingletons) {
                        }
                        break;
                    case 6:
                        kotlinx.coroutines.sync.a aVar19 = (kotlinx.coroutines.sync.a) gVar.f59966b;
                        bVar4 = (w3.b) gVar.f59965a;
                        ResultKt.n(objJ);
                        r22 = aVar19;
                        Unit unit22 = Unit.f107790a;
                        if (this.f59929f != null) {
                        }
                        return Unit.f107790a;
                    case 7:
                        aVar10 = (kotlinx.coroutines.sync.a) gVar.f59967c;
                        aVar9 = (g2.a) gVar.f59966b;
                        bVar6 = (w3.b) gVar.f59965a;
                        ResultKt.n(objJ);
                        y3<Key, Value> y3VarG2 = ((g2.a) aVar9).f60149c.g(this.f59932i.e());
                        aVar10.i(null);
                        cVar = (w3.b.c) bVar6;
                        if (cVar.w() == null) {
                        }
                        if (cVar.t() == null) {
                        }
                        return Unit.f107790a;
                    case 8:
                        aVar4 = (kotlinx.coroutines.sync.a) gVar.f59967c;
                        aVar3 = (g2.a) gVar.f59966b;
                        bVar2 = (w3.b) gVar.f59965a;
                        ResultKt.n(objJ);
                        g2Var2 = ((g2.a) aVar3).f60149c;
                        aVar12 = new o1.a(((w3.b.a) bVar2).i());
                        r1Var2 = r1.REFRESH;
                        gVar.f59965a = aVar4;
                        gVar.f59966b = null;
                        gVar.f59967c = null;
                        gVar.f59970f = 9;
                        if (I(g2Var2, r1Var2, aVar12, gVar) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    case 9:
                        aVar11 = (kotlinx.coroutines.sync.a) gVar.f59965a;
                        try {
                            ResultKt.n(objJ);
                            return Unit.f107790a;
                        } catch (Throwable th3) {
                            th = th3;
                            throw th;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } finally {
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x05bb, code lost:
    
        r0 = r10;
        r8 = r12;
        r10 = r13;
        r12 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:165:0x0546, B:168:0x0551], limit reached: 253 */
    /* JADX WARN: Path cross not found for [B:171:0x0556, B:174:0x0560], limit reached: 253 */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x049a A[Catch: all -> 0x04c7, TRY_LEAVE, TryCatch #3 {all -> 0x04c7, blocks: (B:138:0x048c, B:140:0x049a), top: B:252:0x048c }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04e4 A[Catch: all -> 0x0088, TryCatch #4 {all -> 0x0088, blocks: (B:144:0x04c2, B:149:0x04cd, B:151:0x04e4, B:153:0x04f0, B:155:0x04f8, B:157:0x050b, B:156:0x0502, B:158:0x050e, B:162:0x053c, B:14:0x007b, B:19:0x00b0), top: B:254:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04f8 A[Catch: all -> 0x0088, TryCatch #4 {all -> 0x0088, blocks: (B:144:0x04c2, B:149:0x04cd, B:151:0x04e4, B:153:0x04f0, B:155:0x04f8, B:157:0x050b, B:156:0x0502, B:158:0x050e, B:162:0x053c, B:14:0x007b, B:19:0x00b0), top: B:254:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0502 A[Catch: all -> 0x0088, TryCatch #4 {all -> 0x0088, blocks: (B:144:0x04c2, B:149:0x04cd, B:151:0x04e4, B:153:0x04f0, B:155:0x04f8, B:157:0x050b, B:156:0x0502, B:158:0x050e, B:162:0x053c, B:14:0x007b, B:19:0x00b0), top: B:254:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0300 A[Catch: all -> 0x0322, TRY_LEAVE, TryCatch #0 {all -> 0x0322, blocks: (B:74:0x02e7, B:76:0x0300), top: B:246:0x02e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0394  */
    /* JADX WARN: Type inference failed for: r0v66, types: [androidx.paging.g2] */
    /* JADX WARN: Type inference failed for: r19v0, types: [androidx.paging.e2, androidx.paging.e2<Key, Value>] */
    /* JADX WARN: Type inference failed for: r2v10, types: [T] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v24, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r5v37, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v71 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:182:0x0590 -> B:261:0x0596). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(r1 r1Var, o0 o0Var, Continuation<? super Unit> continuation) throws Throwable {
        h hVar;
        Ref.IntRef intRef;
        g2.a<Key, Value> aVar;
        kotlinx.coroutines.sync.a aVar2;
        o0 o0Var2;
        int i10;
        g2.a<Key, Value> aVar3;
        kotlinx.coroutines.sync.a aVar4;
        Ref.IntRef intRef2;
        r1 r1Var2;
        Ref.ObjectRef objectRef;
        o0 o0Var3;
        Ref.ObjectRef objectRef2;
        kotlinx.coroutines.sync.a aVar5;
        Object objE;
        ?? r22;
        Object obj;
        Ref.BooleanRef booleanRef;
        Ref.IntRef intRef3;
        o0 o0Var4;
        r1 r1Var3;
        w3.a<Key> aVar6;
        Ref.BooleanRef booleanRef2;
        Ref.ObjectRef objectRef3;
        kotlinx.coroutines.sync.a aVar7;
        g2.a<Key, Value> aVar8;
        w3.b bVar;
        g2.a<Key, Value> aVar9;
        kotlinx.coroutines.sync.a aVar10;
        h hVar2;
        r1 r1Var4;
        g2 g2Var;
        kotlinx.coroutines.sync.a aVar11;
        o0 o0Var5;
        g2.a<Key, Value> aVar12;
        r1 r1Var5;
        r1 r1Var6;
        w3.a<Key> aVar13;
        Ref.BooleanRef booleanRef3;
        Ref.ObjectRef objectRef4;
        Ref.IntRef intRef4;
        o0 o0Var6;
        String str;
        kotlinx.coroutines.sync.a aVar14;
        g2 g2Var2;
        w3.b bVar2;
        w3.b bVar3;
        w3.a<Key> aVar15;
        Ref.BooleanRef booleanRef4;
        r1 r1Var7;
        Throwable th;
        g2 g2Var3;
        o1.a aVar16;
        ?? r52;
        int i11;
        int i12;
        Ref.BooleanRef booleanRef5;
        g2.a<Key, Value> aVar17;
        kotlinx.coroutines.sync.a aVar18;
        ?? r53;
        ?? E;
        b2<Value> b2VarV;
        kotlinx.coroutines.channels.p<b2<Value>> pVar;
        o1.c cVar;
        b2.a<Value> aVarI;
        Object obj2;
        Object objW;
        Object obj3;
        r1 r1Var8 = r1Var;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i13 = hVar.f59985o;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                hVar.f59985o = i13 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, continuation);
            }
        }
        Object obj4 = hVar.f59983m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r54 = hVar.f59985o;
        String str2 = "Use doInitialLoad for LoadType == REFRESH";
        try {
            switch (r54) {
                case 0:
                    ResultKt.n(obj4);
                    if (r1Var8 == r1.REFRESH) {
                        throw new IllegalArgumentException("Use doInitialLoad for LoadType == REFRESH");
                    }
                    intRef = new Ref.IntRef();
                    aVar = this.f59935l;
                    aVar2 = ((g2.a) aVar).f60148b;
                    hVar.f59971a = r1Var8;
                    o0Var2 = o0Var;
                    hVar.f59972b = o0Var2;
                    hVar.f59973c = intRef;
                    hVar.f59974d = aVar;
                    hVar.f59975e = aVar2;
                    hVar.f59985o = 1;
                    if (aVar2.h(null, hVar) != coroutineSingletons) {
                        try {
                            g2 g2Var4 = ((g2.a) aVar).f60149c;
                            i10 = a.f59938a[r1Var8.ordinal()];
                            if (i10 != 1) {
                                throw new IllegalStateException("Use doInitialLoad for LoadType == REFRESH");
                            }
                            if (i10 == 2) {
                                int iL = (g2Var4.l() + o0Var2.f().a()) - 1;
                                if (iL > CollectionsKt.L(g2Var4.n())) {
                                    intRef.f108334a = androidx.compose.foundation.text.u4.a(iL, CollectionsKt.L(g2Var4.n()), this.f59926c.f59819a, intRef.f108334a);
                                    iL = CollectionsKt.L(g2Var4.n());
                                }
                                if (iL >= 0) {
                                    int i14 = 0;
                                    while (true) {
                                        intRef.f108334a += g2Var4.n().get(i14).o().size();
                                        if (i14 != iL) {
                                            i14++;
                                        }
                                    }
                                }
                            } else {
                                if (i10 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                int iL2 = g2Var4.l() + o0Var2.f().b() + 1;
                                if (iL2 < 0) {
                                    intRef.f108334a = (this.f59926c.f59819a * (-iL2)) + intRef.f108334a;
                                    iL2 = 0;
                                }
                                int iL3 = CollectionsKt.L(g2Var4.n());
                                if (iL2 <= iL3) {
                                    while (true) {
                                        intRef.f108334a += g2Var4.n().get(iL2).o().size();
                                        if (iL2 != iL3) {
                                            iL2++;
                                        }
                                    }
                                }
                            }
                            Unit unit = Unit.f107790a;
                            aVar2.i(null);
                            Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                            g2.a<Key, Value> aVar19 = this.f59935l;
                            kotlinx.coroutines.sync.a aVar20 = ((g2.a) aVar19).f60148b;
                            hVar.f59971a = r1Var8;
                            hVar.f59972b = o0Var2;
                            hVar.f59973c = intRef;
                            hVar.f59974d = objectRef5;
                            hVar.f59975e = aVar19;
                            hVar.f59976f = aVar20;
                            hVar.f59977g = objectRef5;
                            hVar.f59985o = 2;
                            if (aVar20.h(null, hVar) != coroutineSingletons) {
                                Ref.IntRef intRef5 = intRef;
                                aVar3 = aVar19;
                                aVar4 = aVar20;
                                intRef2 = intRef5;
                                r1Var2 = r1Var8;
                                objectRef = objectRef5;
                                o0Var3 = o0Var2;
                                objectRef2 = objectRef;
                                try {
                                    g2 g2Var5 = ((g2.a) aVar3).f60149c;
                                    objE = E(g2Var5, r1Var2, o0Var3.e(), o0Var3.f().e(r1Var2) + intRef2.f108334a);
                                    if (objE != null) {
                                        r22 = 0;
                                        aVar4.i(null);
                                        objectRef.f108336a = r22;
                                        booleanRef = new Ref.BooleanRef();
                                        obj3 = objectRef2.f108336a;
                                        if (obj3 != null) {
                                        }
                                        return Unit.f107790a;
                                    }
                                    hVar.f59971a = r1Var2;
                                    hVar.f59972b = o0Var3;
                                    hVar.f59973c = intRef2;
                                    hVar.f59974d = objectRef2;
                                    hVar.f59975e = aVar4;
                                    hVar.f59976f = objE;
                                    hVar.f59977g = objectRef;
                                    hVar.f59985o = 3;
                                    if (J(g2Var5, r1Var2, hVar) != coroutineSingletons) {
                                        aVar5 = aVar4;
                                        obj = objE;
                                        r22 = obj;
                                        aVar4 = aVar5;
                                        aVar4.i(null);
                                        objectRef.f108336a = r22;
                                        booleanRef = new Ref.BooleanRef();
                                        obj3 = objectRef2.f108336a;
                                        if (obj3 != null) {
                                            w3.a<Key> aVarC = C(r1Var2, obj3);
                                            if (t3.f60761a.a(3)) {
                                                String message = "Start " + r1Var2 + " with loadKey " + objectRef2.f108336a + " on " + this.f59925b;
                                                Intrinsics.p(message, "message");
                                            }
                                            w3<Key, Value> w3Var = this.f59925b;
                                            hVar.f59971a = r1Var2;
                                            hVar.f59972b = o0Var3;
                                            hVar.f59973c = intRef2;
                                            hVar.f59974d = objectRef2;
                                            hVar.f59975e = booleanRef;
                                            hVar.f59976f = aVarC;
                                            hVar.f59977g = null;
                                            hVar.f59978h = null;
                                            hVar.f59985o = 4;
                                            Object objJ = w3Var.j(aVarC, hVar);
                                            if (objJ != coroutineSingletons) {
                                                o0Var4 = o0Var3;
                                                r1Var3 = r1Var2;
                                                objectRef3 = objectRef2;
                                                intRef3 = intRef2;
                                                booleanRef2 = booleanRef;
                                                aVar6 = aVarC;
                                                obj4 = objJ;
                                                bVar = (w3.b) obj4;
                                                if (bVar instanceof w3.b.c) {
                                                    int i15 = a.f59938a[r1Var3.ordinal()];
                                                    if (i15 == 2) {
                                                        objW = ((w3.b.c) bVar).w();
                                                    } else {
                                                        if (i15 != 3) {
                                                            throw new IllegalArgumentException(str2);
                                                        }
                                                        objW = ((w3.b.c) bVar).t();
                                                    }
                                                    this.f59925b.getClass();
                                                    if (Intrinsics.g(objW, objectRef3.f108336a)) {
                                                        throw new IllegalStateException(StringsKt.x("The same value, " + objectRef3.f108336a + ", was passed as the " + (r1Var3 == r1.PREPEND ? "prevKey" : "nextKey") + " in two\n                            | sequential Pages loaded from a PagingSource. Re-using load keys in\n                            | PagingSource is often an error, and must be explicitly enabled by\n                            | overriding PagingSource.keyReuseSupported.\n                            ", null, 1, null).toString());
                                                    }
                                                    aVar8 = this.f59935l;
                                                    aVar7 = ((g2.a) aVar8).f60148b;
                                                    hVar.f59971a = r1Var3;
                                                    hVar.f59972b = o0Var4;
                                                    hVar.f59973c = intRef3;
                                                    hVar.f59974d = objectRef3;
                                                    hVar.f59975e = booleanRef2;
                                                    hVar.f59976f = aVar6;
                                                    hVar.f59977g = bVar;
                                                    hVar.f59978h = aVar8;
                                                    hVar.f59979i = aVar7;
                                                    hVar.f59985o = 5;
                                                    if (aVar7.h(null, hVar) != coroutineSingletons) {
                                                        kotlinx.coroutines.sync.a aVar21 = aVar7;
                                                        try {
                                                            str = str2;
                                                            if (((g2.a) aVar8).f60149c.s(o0Var4.e(), r1Var3, (w3.b.c) bVar, objectRef3.f108336a)) {
                                                                if (t3.f60761a.a(3)) {
                                                                    String message2 = D(r1Var3, objectRef3.f108336a, bVar);
                                                                    Intrinsics.p(message2, "message");
                                                                }
                                                                w3.b.c cVar2 = (w3.b.c) bVar;
                                                                intRef3.f108334a = cVar2.o().size() + intRef3.f108334a;
                                                                r1 r1Var9 = r1.PREPEND;
                                                                if ((r1Var3 == r1Var9 && cVar2.w() == null) || (r1Var3 == r1.APPEND && cVar2.t() == null)) {
                                                                    booleanRef2.f108329a = true;
                                                                }
                                                                if (a.f59938a[r1Var3.ordinal()] == 2) {
                                                                    r1Var9 = r1.APPEND;
                                                                }
                                                                aVar12 = this.f59935l;
                                                                aVar14 = ((g2.a) aVar12).f60148b;
                                                                hVar.f59971a = r1Var3;
                                                                hVar.f59972b = o0Var4;
                                                                hVar.f59973c = intRef3;
                                                                hVar.f59974d = objectRef3;
                                                                hVar.f59975e = booleanRef2;
                                                                hVar.f59976f = aVar6;
                                                                hVar.f59977g = bVar;
                                                                hVar.f59978h = r1Var9;
                                                                hVar.f59979i = aVar12;
                                                                hVar.f59980j = aVar14;
                                                                hVar.f59985o = 8;
                                                                if (aVar14.h(null, hVar) != coroutineSingletons) {
                                                                    r1Var6 = r1Var3;
                                                                    o0Var6 = o0Var4;
                                                                    intRef4 = intRef3;
                                                                    objectRef4 = objectRef3;
                                                                    booleanRef3 = booleanRef2;
                                                                    aVar13 = aVar6;
                                                                    r1Var5 = r1Var9;
                                                                    try {
                                                                        g2Var2 = ((g2.a) aVar12).f60149c;
                                                                        aVarI = g2Var2.i(r1Var5, o0Var6.f());
                                                                        if (aVarI == null) {
                                                                            g2Var2.h(aVarI);
                                                                            kotlinx.coroutines.channels.p<b2<Value>> pVar2 = this.f59934k;
                                                                            hVar.f59971a = r1Var6;
                                                                            hVar.f59972b = o0Var6;
                                                                            hVar.f59973c = intRef4;
                                                                            hVar.f59974d = objectRef4;
                                                                            hVar.f59975e = booleanRef3;
                                                                            hVar.f59976f = aVar13;
                                                                            hVar.f59977g = bVar;
                                                                            hVar.f59978h = aVar14;
                                                                            hVar.f59979i = g2Var2;
                                                                            hVar.f59980j = null;
                                                                            hVar.f59985o = 9;
                                                                            if (pVar2.r0(aVarI, hVar) != coroutineSingletons) {
                                                                                bVar2 = bVar;
                                                                                r54 = aVar14;
                                                                                Unit unit2 = Unit.f107790a;
                                                                                bVar = bVar2;
                                                                                r53 = r54;
                                                                                aVar15 = aVar13;
                                                                                E = E(g2Var2, r1Var6, o0Var6.e(), o0Var6.f().e(r1Var6) + intRef4.f108334a);
                                                                                objectRef4.f108336a = E;
                                                                                if (E == 0 && !(g2Var2.q().a(r1Var6) instanceof o1.a)) {
                                                                                    z1 z1VarQ = g2Var2.q();
                                                                                    if (booleanRef3.f108329a) {
                                                                                        o1.c.f60530b.getClass();
                                                                                        cVar = o1.c.f60532d;
                                                                                    } else {
                                                                                        o1.c.f60530b.getClass();
                                                                                        cVar = o1.c.f60531c;
                                                                                    }
                                                                                    z1VarQ.f(r1Var6, cVar);
                                                                                }
                                                                                b2VarV = g2Var2.v((w3.b.c) bVar, r1Var6);
                                                                                pVar = this.f59934k;
                                                                                hVar.f59971a = r1Var6;
                                                                                hVar.f59972b = o0Var6;
                                                                                hVar.f59973c = intRef4;
                                                                                hVar.f59974d = objectRef4;
                                                                                hVar.f59975e = booleanRef3;
                                                                                hVar.f59976f = aVar15;
                                                                                hVar.f59977g = bVar;
                                                                                hVar.f59978h = r53;
                                                                                hVar.f59979i = null;
                                                                                hVar.f59980j = null;
                                                                                hVar.f59985o = 10;
                                                                                if (pVar.r0(b2VarV, hVar) != coroutineSingletons) {
                                                                                    bVar3 = bVar;
                                                                                    booleanRef4 = booleanRef3;
                                                                                    o0Var3 = o0Var6;
                                                                                    r1Var7 = r1Var6;
                                                                                    r52 = r53;
                                                                                    Unit unit3 = Unit.f107790a;
                                                                                    r52.i(null);
                                                                                    i11 = ((aVar15 instanceof w3.a.c) || ((w3.b.c) bVar3).w() != null) ? 0 : 1;
                                                                                    i12 = ((aVar15 instanceof w3.a.C0539a) || ((w3.b.c) bVar3).t() != null) ? 0 : 1;
                                                                                    if (this.f59929f != null || (i11 == 0 && i12 == 0)) {
                                                                                        booleanRef = booleanRef4;
                                                                                        objectRef2 = objectRef4;
                                                                                        intRef2 = intRef4;
                                                                                        r1Var2 = r1Var7;
                                                                                        str2 = str;
                                                                                        obj3 = objectRef2.f108336a;
                                                                                        if (obj3 != null) {
                                                                                        }
                                                                                    } else {
                                                                                        g2.a<Key, Value> aVar22 = this.f59935l;
                                                                                        kotlinx.coroutines.sync.a aVar23 = ((g2.a) aVar22).f60148b;
                                                                                        hVar.f59971a = r1Var7;
                                                                                        hVar.f59972b = o0Var3;
                                                                                        hVar.f59973c = intRef4;
                                                                                        hVar.f59974d = objectRef4;
                                                                                        hVar.f59975e = booleanRef4;
                                                                                        hVar.f59976f = aVar22;
                                                                                        hVar.f59977g = aVar23;
                                                                                        hVar.f59978h = null;
                                                                                        hVar.f59981k = i11;
                                                                                        hVar.f59982l = i12;
                                                                                        hVar.f59985o = 11;
                                                                                        if (aVar23.h(null, hVar) != coroutineSingletons) {
                                                                                            booleanRef5 = booleanRef4;
                                                                                            objectRef2 = objectRef4;
                                                                                            intRef2 = intRef4;
                                                                                            r1Var2 = r1Var7;
                                                                                            aVar17 = aVar22;
                                                                                            aVar18 = aVar23;
                                                                                            try {
                                                                                                y3<Key, Value> y3VarG = ((g2.a) aVar17).f60149c.g(this.f59932i.e());
                                                                                                if (i11 != 0) {
                                                                                                    this.f59929f.e(r1.PREPEND, y3VarG);
                                                                                                }
                                                                                                if (i12 != 0) {
                                                                                                    this.f59929f.e(r1.APPEND, y3VarG);
                                                                                                }
                                                                                                booleanRef = booleanRef5;
                                                                                                str2 = str;
                                                                                                obj3 = objectRef2.f108336a;
                                                                                                if (obj3 != null) {
                                                                                                }
                                                                                            } finally {
                                                                                                aVar18.i(null);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            r53 = aVar14;
                                                                            aVar15 = aVar13;
                                                                            E = E(g2Var2, r1Var6, o0Var6.e(), o0Var6.f().e(r1Var6) + intRef4.f108334a);
                                                                            objectRef4.f108336a = E;
                                                                            if (E == 0) {
                                                                                z1 z1VarQ2 = g2Var2.q();
                                                                                if (booleanRef3.f108329a) {
                                                                                }
                                                                                z1VarQ2.f(r1Var6, cVar);
                                                                            }
                                                                            b2VarV = g2Var2.v((w3.b.c) bVar, r1Var6);
                                                                            pVar = this.f59934k;
                                                                            hVar.f59971a = r1Var6;
                                                                            hVar.f59972b = o0Var6;
                                                                            hVar.f59973c = intRef4;
                                                                            hVar.f59974d = objectRef4;
                                                                            hVar.f59975e = booleanRef3;
                                                                            hVar.f59976f = aVar15;
                                                                            hVar.f59977g = bVar;
                                                                            hVar.f59978h = r53;
                                                                            hVar.f59979i = null;
                                                                            hVar.f59980j = null;
                                                                            hVar.f59985o = 10;
                                                                            if (pVar.r0(b2VarV, hVar) != coroutineSingletons) {
                                                                            }
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        r54 = aVar14;
                                                                        r54.i(null);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } else if (t3.f60761a.a(2)) {
                                                                String message3 = D(r1Var3, objectRef3.f108336a, obj2);
                                                                Intrinsics.p(message3, "message");
                                                            }
                                                        } finally {
                                                            aVar21.i(null);
                                                        }
                                                    }
                                                } else {
                                                    if (!(bVar instanceof w3.b.a)) {
                                                        if (!(bVar instanceof w3.b.C0541b)) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        if (t3.f60761a.a(2)) {
                                                            String message4 = D(r1Var3, objectRef3.f108336a, bVar);
                                                            Intrinsics.p(message4, "message");
                                                        }
                                                        F();
                                                        return Unit.f107790a;
                                                    }
                                                    if (t3.f60761a.a(2)) {
                                                        String message5 = D(r1Var3, objectRef3.f108336a, bVar);
                                                        Intrinsics.p(message5, "message");
                                                    }
                                                    aVar9 = this.f59935l;
                                                    kotlinx.coroutines.sync.a aVar24 = ((g2.a) aVar9).f60148b;
                                                    hVar.f59971a = r1Var3;
                                                    hVar.f59972b = o0Var4;
                                                    hVar.f59973c = bVar;
                                                    hVar.f59974d = aVar9;
                                                    hVar.f59975e = aVar24;
                                                    hVar.f59976f = null;
                                                    hVar.f59985o = 6;
                                                    if (aVar24.h(null, hVar) != coroutineSingletons) {
                                                        aVar10 = aVar24;
                                                        hVar2 = hVar;
                                                        r1Var4 = r1Var3;
                                                        try {
                                                            g2Var3 = ((g2.a) aVar9).f60149c;
                                                            aVar16 = new o1.a(((w3.b.a) bVar).i());
                                                            hVar2.f59971a = r1Var4;
                                                            hVar2.f59972b = o0Var4;
                                                            hVar2.f59973c = aVar10;
                                                            hVar2.f59974d = g2Var3;
                                                            hVar2.f59975e = null;
                                                            hVar2.f59985o = 7;
                                                            if (I(g2Var3, r1Var4, aVar16, hVar2) != coroutineSingletons) {
                                                                aVar11 = aVar10;
                                                                g2Var = g2Var3;
                                                                o0Var5 = o0Var4;
                                                                g2Var.k().put(r1Var4, o0Var5.f());
                                                                return Unit.f107790a;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            aVar11 = aVar10;
                                                            aVar11.i(null);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return Unit.f107790a;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    aVar5 = aVar4;
                                    aVar5.i(null);
                                    throw th;
                                }
                            }
                        } catch (Throwable th5) {
                            aVar2.i(null);
                            throw th5;
                        }
                    }
                    return coroutineSingletons;
                case 1:
                    kotlinx.coroutines.sync.a aVar25 = (kotlinx.coroutines.sync.a) hVar.f59975e;
                    aVar = (g2.a) hVar.f59974d;
                    intRef = (Ref.IntRef) hVar.f59973c;
                    o0Var2 = (o0) hVar.f59972b;
                    r1 r1Var10 = (r1) hVar.f59971a;
                    ResultKt.n(obj4);
                    aVar2 = aVar25;
                    r1Var8 = r1Var10;
                    g2 g2Var42 = ((g2.a) aVar).f60149c;
                    i10 = a.f59938a[r1Var8.ordinal()];
                    if (i10 != 1) {
                    }
                    break;
                case 2:
                    objectRef = (Ref.ObjectRef) hVar.f59977g;
                    aVar4 = (kotlinx.coroutines.sync.a) hVar.f59976f;
                    aVar3 = (g2.a) hVar.f59975e;
                    objectRef2 = (Ref.ObjectRef) hVar.f59974d;
                    intRef2 = (Ref.IntRef) hVar.f59973c;
                    o0Var3 = (o0) hVar.f59972b;
                    r1Var2 = (r1) hVar.f59971a;
                    ResultKt.n(obj4);
                    g2 g2Var52 = ((g2.a) aVar3).f60149c;
                    objE = E(g2Var52, r1Var2, o0Var3.e(), o0Var3.f().e(r1Var2) + intRef2.f108334a);
                    if (objE != null) {
                    }
                    break;
                case 3:
                    objectRef = (Ref.ObjectRef) hVar.f59977g;
                    obj = hVar.f59976f;
                    aVar5 = (kotlinx.coroutines.sync.a) hVar.f59975e;
                    objectRef2 = (Ref.ObjectRef) hVar.f59974d;
                    intRef2 = (Ref.IntRef) hVar.f59973c;
                    o0Var3 = (o0) hVar.f59972b;
                    r1Var2 = (r1) hVar.f59971a;
                    try {
                        ResultKt.n(obj4);
                        r22 = obj;
                        aVar4 = aVar5;
                        aVar4.i(null);
                        objectRef.f108336a = r22;
                        booleanRef = new Ref.BooleanRef();
                        obj3 = objectRef2.f108336a;
                        if (obj3 != null) {
                        }
                        return Unit.f107790a;
                    } catch (Throwable th6) {
                        th = th6;
                        aVar5.i(null);
                        throw th;
                    }
                case 4:
                    w3.a<Key> aVar26 = (w3.a) hVar.f59976f;
                    Ref.BooleanRef booleanRef6 = (Ref.BooleanRef) hVar.f59975e;
                    Ref.ObjectRef objectRef6 = (Ref.ObjectRef) hVar.f59974d;
                    Ref.IntRef intRef6 = (Ref.IntRef) hVar.f59973c;
                    o0 o0Var7 = (o0) hVar.f59972b;
                    r1 r1Var11 = (r1) hVar.f59971a;
                    ResultKt.n(obj4);
                    intRef3 = intRef6;
                    o0Var4 = o0Var7;
                    r1Var3 = r1Var11;
                    aVar6 = aVar26;
                    booleanRef2 = booleanRef6;
                    objectRef3 = objectRef6;
                    bVar = (w3.b) obj4;
                    if (bVar instanceof w3.b.c) {
                    }
                    return coroutineSingletons;
                case 5:
                    aVar7 = (kotlinx.coroutines.sync.a) hVar.f59979i;
                    aVar8 = (g2.a) hVar.f59978h;
                    bVar = (w3.b) hVar.f59977g;
                    aVar6 = (w3.a) hVar.f59976f;
                    booleanRef2 = (Ref.BooleanRef) hVar.f59975e;
                    objectRef3 = (Ref.ObjectRef) hVar.f59974d;
                    intRef3 = (Ref.IntRef) hVar.f59973c;
                    o0Var4 = (o0) hVar.f59972b;
                    r1Var3 = (r1) hVar.f59971a;
                    ResultKt.n(obj4);
                    kotlinx.coroutines.sync.a aVar212 = aVar7;
                    str = str2;
                    if (((g2.a) aVar8).f60149c.s(o0Var4.e(), r1Var3, (w3.b.c) bVar, objectRef3.f108336a)) {
                    }
                    break;
                case 6:
                    kotlinx.coroutines.sync.a aVar27 = (kotlinx.coroutines.sync.a) hVar.f59975e;
                    aVar9 = (g2.a) hVar.f59974d;
                    bVar = (w3.b) hVar.f59973c;
                    o0 o0Var8 = (o0) hVar.f59972b;
                    r1 r1Var12 = (r1) hVar.f59971a;
                    ResultKt.n(obj4);
                    aVar10 = aVar27;
                    hVar2 = hVar;
                    o0Var4 = o0Var8;
                    r1Var4 = r1Var12;
                    g2Var3 = ((g2.a) aVar9).f60149c;
                    aVar16 = new o1.a(((w3.b.a) bVar).i());
                    hVar2.f59971a = r1Var4;
                    hVar2.f59972b = o0Var4;
                    hVar2.f59973c = aVar10;
                    hVar2.f59974d = g2Var3;
                    hVar2.f59975e = null;
                    hVar2.f59985o = 7;
                    if (I(g2Var3, r1Var4, aVar16, hVar2) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                case 7:
                    g2Var = (g2) hVar.f59974d;
                    aVar11 = (kotlinx.coroutines.sync.a) hVar.f59973c;
                    o0Var5 = (o0) hVar.f59972b;
                    r1Var4 = (r1) hVar.f59971a;
                    try {
                        ResultKt.n(obj4);
                        g2Var.k().put(r1Var4, o0Var5.f());
                        return Unit.f107790a;
                    } catch (Throwable th7) {
                        th = th7;
                        aVar11.i(null);
                        throw th;
                    }
                case 8:
                    kotlinx.coroutines.sync.a aVar28 = (kotlinx.coroutines.sync.a) hVar.f59980j;
                    aVar12 = (g2.a) hVar.f59979i;
                    r1Var5 = (r1) hVar.f59978h;
                    w3.b bVar4 = (w3.b) hVar.f59977g;
                    w3.a<Key> aVar29 = (w3.a) hVar.f59976f;
                    Ref.BooleanRef booleanRef7 = (Ref.BooleanRef) hVar.f59975e;
                    Ref.ObjectRef objectRef7 = (Ref.ObjectRef) hVar.f59974d;
                    Ref.IntRef intRef7 = (Ref.IntRef) hVar.f59973c;
                    o0 o0Var9 = (o0) hVar.f59972b;
                    r1 r1Var13 = (r1) hVar.f59971a;
                    ResultKt.n(obj4);
                    r1Var6 = r1Var13;
                    bVar = bVar4;
                    aVar13 = aVar29;
                    booleanRef3 = booleanRef7;
                    objectRef4 = objectRef7;
                    intRef4 = intRef7;
                    o0Var6 = o0Var9;
                    str = "Use doInitialLoad for LoadType == REFRESH";
                    aVar14 = aVar28;
                    g2Var2 = ((g2.a) aVar12).f60149c;
                    aVarI = g2Var2.i(r1Var5, o0Var6.f());
                    if (aVarI == null) {
                    }
                    break;
                case 9:
                    g2Var2 = (g2) hVar.f59979i;
                    kotlinx.coroutines.sync.a aVar30 = (kotlinx.coroutines.sync.a) hVar.f59978h;
                    bVar2 = (w3.b) hVar.f59977g;
                    aVar13 = (w3.a) hVar.f59976f;
                    booleanRef3 = (Ref.BooleanRef) hVar.f59975e;
                    objectRef4 = (Ref.ObjectRef) hVar.f59974d;
                    intRef4 = (Ref.IntRef) hVar.f59973c;
                    o0Var6 = (o0) hVar.f59972b;
                    r1Var6 = (r1) hVar.f59971a;
                    ResultKt.n(obj4);
                    str = "Use doInitialLoad for LoadType == REFRESH";
                    r54 = aVar30;
                    Unit unit22 = Unit.f107790a;
                    bVar = bVar2;
                    r53 = r54;
                    aVar15 = aVar13;
                    E = E(g2Var2, r1Var6, o0Var6.e(), o0Var6.f().e(r1Var6) + intRef4.f108334a);
                    objectRef4.f108336a = E;
                    if (E == 0) {
                    }
                    b2VarV = g2Var2.v((w3.b.c) bVar, r1Var6);
                    pVar = this.f59934k;
                    hVar.f59971a = r1Var6;
                    hVar.f59972b = o0Var6;
                    hVar.f59973c = intRef4;
                    hVar.f59974d = objectRef4;
                    hVar.f59975e = booleanRef3;
                    hVar.f59976f = aVar15;
                    hVar.f59977g = bVar;
                    hVar.f59978h = r53;
                    hVar.f59979i = null;
                    hVar.f59980j = null;
                    hVar.f59985o = 10;
                    if (pVar.r0(b2VarV, hVar) != coroutineSingletons) {
                    }
                    break;
                case 10:
                    kotlinx.coroutines.sync.a aVar31 = (kotlinx.coroutines.sync.a) hVar.f59978h;
                    bVar3 = (w3.b) hVar.f59977g;
                    aVar15 = (w3.a) hVar.f59976f;
                    booleanRef4 = (Ref.BooleanRef) hVar.f59975e;
                    Ref.ObjectRef objectRef8 = (Ref.ObjectRef) hVar.f59974d;
                    Ref.IntRef intRef8 = (Ref.IntRef) hVar.f59973c;
                    o0 o0Var10 = (o0) hVar.f59972b;
                    r1Var7 = (r1) hVar.f59971a;
                    ResultKt.n(obj4);
                    objectRef4 = objectRef8;
                    o0Var3 = o0Var10;
                    intRef4 = intRef8;
                    str = "Use doInitialLoad for LoadType == REFRESH";
                    r52 = aVar31;
                    Unit unit32 = Unit.f107790a;
                    r52.i(null);
                    if (aVar15 instanceof w3.a.c) {
                        break;
                    }
                    if (aVar15 instanceof w3.a.C0539a) {
                        break;
                    }
                    if (this.f59929f != null) {
                        booleanRef = booleanRef4;
                        objectRef2 = objectRef4;
                        intRef2 = intRef4;
                        r1Var2 = r1Var7;
                    }
                    str2 = str;
                    obj3 = objectRef2.f108336a;
                    if (obj3 != null) {
                    }
                    return Unit.f107790a;
                case 11:
                    i12 = hVar.f59982l;
                    i11 = hVar.f59981k;
                    aVar18 = (kotlinx.coroutines.sync.a) hVar.f59977g;
                    aVar17 = (g2.a) hVar.f59976f;
                    booleanRef5 = (Ref.BooleanRef) hVar.f59975e;
                    objectRef2 = (Ref.ObjectRef) hVar.f59974d;
                    intRef2 = (Ref.IntRef) hVar.f59973c;
                    o0Var3 = (o0) hVar.f59972b;
                    r1Var2 = (r1) hVar.f59971a;
                    ResultKt.n(obj4);
                    str = "Use doInitialLoad for LoadType == REFRESH";
                    y3<Key, Value> y3VarG2 = ((g2.a) aVar17).f60149c.g(this.f59932i.e());
                    if (i11 != 0) {
                    }
                    if (i12 != 0) {
                    }
                    booleanRef = booleanRef5;
                    str2 = str;
                    obj3 = objectRef2.f108336a;
                    if (obj3 != null) {
                    }
                    return Unit.f107790a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    @qd.l
    public final w3<Key, Value> A() {
        return this.f59925b;
    }

    @qd.m
    public final w4<Key, Value> B() {
        return this.f59929f;
    }

    public final void G(@qd.l k5 viewportHint) {
        Intrinsics.p(viewportHint, "viewportHint");
        this.f59932i.g(viewportHint);
    }

    public final void r() {
        m2.a.b(this.f59936m, null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(@qd.l Continuation<? super y3<Key, Value>> continuation) {
        f fVar;
        g2.a<Key, Value> aVar;
        kotlinx.coroutines.sync.a aVar2;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f59964e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f59964e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, continuation);
            }
        }
        Object obj = fVar.f59962c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f59964e;
        if (i11 == 0) {
            ResultKt.n(obj);
            g2.a<Key, Value> aVar3 = this.f59935l;
            kotlinx.coroutines.sync.a aVar4 = ((g2.a) aVar3).f60148b;
            fVar.f59960a = aVar3;
            fVar.f59961b = aVar4;
            fVar.f59964e = 1;
            if (aVar4.h(null, fVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = aVar3;
            aVar2 = aVar4;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar2 = (kotlinx.coroutines.sync.a) fVar.f59961b;
            aVar = (g2.a) fVar.f59960a;
            ResultKt.n(obj);
        }
        try {
            return ((g2.a) aVar).f60149c.g(this.f59932i.e());
        } finally {
            aVar2.i(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(@qd.l r1 r1Var, @qd.l Continuation<? super Unit> continuation) {
        i iVar;
        kotlinx.coroutines.sync.a aVar;
        g2.a<Key, Value> aVar2;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i10 = iVar.f59991f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f59991f = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, continuation);
            }
        }
        Object obj = iVar.f59989d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = iVar.f59991f;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (r1Var == r1.REFRESH) {
                throw new IllegalArgumentException("Called for REFRESH but this should only be called for either APPEND or PREPEND loads. This error indicates a bug in the Paging library. Please file a bug report in Buganizer.");
            }
            g2.a<Key, Value> aVar3 = this.f59935l;
            aVar = ((g2.a) aVar3).f60148b;
            iVar.f59986a = r1Var;
            iVar.f59987b = aVar3;
            iVar.f59988c = aVar;
            iVar.f59991f = 1;
            if (aVar.h(null, iVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar2 = aVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) iVar.f59988c;
            aVar2 = (g2.a) iVar.f59987b;
            r1 r1Var2 = (r1) iVar.f59986a;
            ResultKt.n(obj);
            aVar = aVar4;
            r1Var = r1Var2;
        }
        try {
            g2 g2Var = ((g2.a) aVar2).f60149c;
            int i12 = -g2Var.l();
            int size = (g2Var.n().size() - g2Var.l()) - 1;
            this.f59932i.c(r1Var, r1Var == r1.APPEND ? new k5.a(size, CollectionsKt.L(((w3.b.c) CollectionsKt.u3(g2Var.n())).o()), g2Var.r() - 1, 0, i12, size) : new k5.a(i12, 0, 0, g2Var.r() - 1, i12, size));
            Unit unit = Unit.f107790a;
            aVar.i(null);
            return unit;
        } catch (Throwable th) {
            aVar.i(null);
            throw th;
        }
    }

    @qd.m
    public final Key x() {
        return this.f59924a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(@qd.l w3.b.c<Key, Value> cVar, @qd.l Continuation<? super Key> continuation) {
        j jVar;
        kotlinx.coroutines.sync.a aVar;
        g2.a<Key, Value> aVar2;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i10 = jVar.f59997f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f59997f = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, continuation);
            }
        }
        Object obj = jVar.f59995d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = jVar.f59997f;
        if (i11 == 0) {
            ResultKt.n(obj);
            g2.a<Key, Value> aVar3 = this.f59935l;
            aVar = ((g2.a) aVar3).f60148b;
            jVar.f59992a = cVar;
            jVar.f59993b = aVar3;
            jVar.f59994c = aVar;
            jVar.f59997f = 1;
            if (aVar.h(null, jVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar2 = aVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) jVar.f59994c;
            aVar2 = (g2.a) jVar.f59993b;
            w3.b.c<Key, Value> cVar2 = (w3.b.c) jVar.f59992a;
            ResultKt.n(obj);
            aVar = aVar4;
            cVar = cVar2;
        }
        try {
            return ((g2.a) aVar2).f60149c.m(cVar);
        } finally {
            aVar.i(null);
        }
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<b2<Value>> z() {
        return this.f59937n;
    }

    public /* synthetic */ e2(Object obj, w3 w3Var, c3 c3Var, kotlinx.coroutines.flow.i iVar, int i10, w4 w4Var, y3 y3Var, Function0 function0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, w3Var, c3Var, iVar, (i11 & 16) != 0 ? c3Var.f59822d : i10, (i11 & 32) != 0 ? null : w4Var, (i11 & 64) != 0 ? null : y3Var, (i11 & 128) != 0 ? new d2() : function0);
    }
}