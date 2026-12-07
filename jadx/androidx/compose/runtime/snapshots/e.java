package androidx.compose.runtime.snapshots;

import android.os.Trace;
import androidx.collection.k3;
import androidx.collection.s2;
import androidx.compose.runtime.snapshots.n;
import androidx.compose.runtime.z5;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\b\u001d\b\u0017\u0018\u0000 M2\u00020\u0001:\u0001rBI\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u0016\u001a\u00020\u00002\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ%\u0010\u001c\u001a\u00020\u00012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0001H\u0010¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\tH\u0010¢\u0006\u0004\b\"\u0010\u000fJ\u000f\u0010#\u001a\u00020\tH\u0010¢\u0006\u0004\b#\u0010\u000fJ\u000f\u0010$\u001a\u00020\tH\u0010¢\u0006\u0004\b$\u0010\u000fJG\u0010-\u001a\u00020\u00182\n\u0010%\u001a\u00060\u0002j\u0002`\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*\u0018\u00010)2\u0006\u0010,\u001a\u00020\u0005H\u0000¢\u0006\u0004\b-\u0010.J$\u00102\u001a\u00028\u0000\"\u0004\b\u0000\u0010/2\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0080\b¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\tH\u0000¢\u0006\u0004\b4\u0010\u000fJ\u001b\u00106\u001a\u00020\t2\n\u00105\u001a\u00060\u0002j\u0002`\u0003H\u0000¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\t2\u0006\u00105\u001a\u000208H\u0000¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\t2\u0006\u0010<\u001a\u00020;H\u0000¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u0005H\u0000¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\t2\u0006\u0010B\u001a\u00020'H\u0010¢\u0006\u0004\bC\u0010DR(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\bI\u0010F\u001a\u0004\bJ\u0010HR\"\u0010P\u001a\u0002088\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010:R*\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bK\u0010S\"\u0004\bT\u0010UR*\u0010]\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010V8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010c\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010AR\"\u0010h\u001a\u00020;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\b/\u0010f\"\u0004\bg\u0010>R\u0016\u0010?\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010LR\"\u0010n\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010=\u001a\u0004\bk\u0010\u0015\"\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u0015R\u0014\u0010q\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bi\u0010p¨\u0006s"}, d2 = {"Landroidx/compose/runtime/snapshots/e;", "Landroidx/compose/runtime/snapshots/m;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/u;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "writeObserver", "<init>", "(JLandroidx/compose/runtime/snapshots/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "i0", "()V", "j0", "M", "a0", "", "s", "()Z", "g0", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/e;", "Landroidx/compose/runtime/snapshots/n;", "P", "()Landroidx/compose/runtime/snapshots/n;", "d", "G", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/m;", "snapshot", "v", "(Landroidx/compose/runtime/snapshots/m;)V", "w", "x", "c", "A", "nextId", "Landroidx/collection/s2;", "Landroidx/compose/runtime/snapshots/c1;", "modified", "", "Landroidx/compose/runtime/snapshots/e1;", "optimisticMerges", "invalidSnapshots", "V", "(JLandroidx/collection/s2;Ljava/util/Map;Landroidx/compose/runtime/snapshots/u;)Landroidx/compose/runtime/snapshots/n;", "T", "Lkotlin/Function0;", "block", "N", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "O", "id", "W", "(J)V", "", "Y", "(I)V", "", "handles", "Z", "([I)V", "snapshots", "X", "(Landroidx/compose/runtime/snapshots/u;)V", "state", "y", "(Landroidx/compose/runtime/snapshots/c1;)V", "h", "Lkotlin/jvm/functions/Function1;", "U", "()Lkotlin/jvm/functions/Function1;", "i", "r", "j", "I", "q", "()I", "F", "writeCount", "k", "Landroidx/collection/s2;", "()Landroidx/collection/s2;", "d0", "(Landroidx/collection/s2;)V", "", "l", "Ljava/util/List;", "R", "()Ljava/util/List;", "c0", "(Ljava/util/List;)V", "merged", "m", "Landroidx/compose/runtime/snapshots/u;", "S", "()Landroidx/compose/runtime/snapshots/u;", "e0", "previousIds", "n", "[I", "()[I", "f0", "previousPinnedSnapshots", "o", "p", "Q", "b0", "(Z)V", "applied", "readOnly", "()Landroidx/compose/runtime/snapshots/m;", "root", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/MutableSnapshot\n+ 2 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 ComposeToolingFlags.kt\nandroidx/compose/runtime/tooling/ComposeToolingFlagsKt\n+ 8 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 9 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 10 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 11 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 12 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 13 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n1#1,2541:1\n1150#1,2:2554\n1156#1,3:2560\n1159#1:2565\n1160#1,5:2568\n1150#1,2:2672\n1156#1,3:2679\n1159#1:2684\n1160#1,5:2687\n1150#1,9:2772\n1159#1:2783\n1160#1,5:2786\n166#2,12:2542\n178#2,2:2573\n166#2,12:2660\n178#2,2:2692\n1941#3:2556\n1941#3:2563\n1941#3:2575\n1941#3:2603\n1941#3:2674\n1941#3:2682\n1941#3:2760\n1941#3:2768\n1941#3:2781\n1941#3:2791\n1941#3:2793\n33#4:2557\n33#4:2564\n33#4:2576\n33#4:2604\n33#4:2675\n33#4:2683\n33#4:2761\n33#4:2769\n33#4:2782\n33#4:2792\n33#4:2794\n37#5:2558\n37#5:2559\n37#5:2567\n37#5:2677\n37#5:2678\n37#5:2686\n37#5:2770\n37#5:2771\n37#5:2785\n1#6:2566\n1#6:2676\n1#6:2685\n1#6:2749\n1#6:2784\n1#6:2795\n69#7,2:2577\n72#7,2:2588\n69#7,2:2590\n72#7,2:2601\n45#8,3:2579\n49#8:2587\n45#8,3:2592\n49#8:2600\n35#9,5:2582\n35#9,5:2595\n35#9,5:2655\n35#9,3:2757\n39#9:2762\n35#9,5:2763\n231#10,3:2605\n200#10,7:2608\n211#10,3:2616\n214#10,9:2620\n234#10:2629\n231#10,3:2630\n200#10,7:2633\n211#10,3:2641\n214#10,9:2645\n234#10:2654\n231#10,3:2707\n200#10,7:2710\n211#10,3:2718\n214#10,9:2722\n234#10:2731\n231#10,3:2732\n200#10,7:2735\n211#10,3:2743\n214#10,2:2747\n217#10,6:2750\n234#10:2756\n1399#11:2615\n1270#11:2619\n1399#11:2640\n1270#11:2644\n1399#11:2717\n1270#11:2721\n1399#11:2742\n1270#11:2746\n34#12,4:2694\n49#12,4:2698\n49#12,4:2703\n207#13:2702\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/MutableSnapshot\n*L\n782#1:2554,2\n782#1:2560,3\n782#1:2565\n782#1:2568,5\n938#1:2672,2\n938#1:2679,3\n938#1:2684\n938#1:2687,5\n1167#1:2772,9\n1167#1:2783\n1167#1:2786,5\n779#1:2542,12\n779#1:2573,2\n932#1:2660,12\n932#1:2692,2\n783#1:2556\n782#1:2563\n841#1:2575\n901#1:2603\n939#1:2674\n938#1:2682\n1133#1:2760\n1158#1:2768\n1167#1:2781\n1170#1:2791\n1191#1:2793\n783#1:2557\n782#1:2564\n841#1:2576\n901#1:2604\n939#1:2675\n938#1:2683\n1133#1:2761\n1158#1:2769\n1167#1:2782\n1170#1:2792\n1191#1:2794\n785#1:2558\n791#1:2559\n782#1:2567\n940#1:2677\n944#1:2678\n938#1:2686\n1159#1:2770\n1162#1:2771\n1167#1:2785\n782#1:2566\n938#1:2685\n1167#1:2784\n883#1:2577,2\n883#1:2588,2\n891#1:2590,2\n891#1:2601,2\n883#1:2579,3\n883#1:2587\n891#1:2592,3\n891#1:2600\n884#1:2582,5\n892#1:2595,5\n906#1:2655,5\n1130#1:2757,3\n1130#1:2762\n1141#1:2763,5\n904#1:2605,3\n904#1:2608,7\n904#1:2616,3\n904#1:2620,9\n904#1:2629\n905#1:2630,3\n905#1:2633,7\n905#1:2641,3\n905#1:2645,9\n905#1:2654\n1004#1:2707,3\n1004#1:2710,7\n1004#1:2718,3\n1004#1:2722,9\n1004#1:2731\n1073#1:2732,3\n1073#1:2735,7\n1073#1:2743,3\n1073#1:2747,2\n1073#1:2750,6\n1073#1:2756\n904#1:2615\n904#1:2619\n905#1:2640\n905#1:2644\n1004#1:2717\n1004#1:2721\n1073#1:2742\n1073#1:2746\n958#1:2694,4\n982#1:2698,4\n986#1:2703,4\n986#1:2702\n*E\n"})
public class e extends m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f31189r = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final Function1<Object, Unit> f31191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final Function1<Object, Unit> f31192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f31193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private s2<c1> f31194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private List<? extends c1> f31195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private u f31196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private int[] f31197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f31198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f31199p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final a f31188q = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final int[] f31190s = new int[0];

    /* JADX INFO: compiled from: Snapshot.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/snapshots/e$a;", "", "<init>", "()V", "", "EmptyIntArray", "[I", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public e(long j10, @qd.l u uVar, @qd.m Function1<Object, Unit> function1, @qd.m Function1<Object, Unit> function12) {
        super(j10, uVar, (DefaultConstructorMarker) null);
        this.f31191h = function1;
        this.f31192i = function12;
        u.f31321e.getClass();
        this.f31196m = u.f31323g;
        this.f31197n = f31190s;
        this.f31198o = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void M() {
        s2<c1> s2VarJ = j();
        if (s2VarJ != null) {
            i0();
            d0(null);
            long jP = p();
            Object[] objArr = s2VarJ.f6033b;
            long[] jArr = s2VarJ.f6032a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                for (e1 e1VarM = ((c1) objArr[(i10 << 3) + i12]).M(); e1VarM != null; e1VarM = e1VarM.g()) {
                                    if (e1VarM.h() == jP || CollectionsKt.a2(this.f31196m, Long.valueOf(e1VarM.h()))) {
                                        e1VarM.j(a0.f31169b);
                                    }
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 == length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        }
        b();
    }

    private final void a0() {
        int length = this.f31197n.length;
        for (int i10 = 0; i10 < length; i10++) {
            a0.k0(this.f31197n[i10]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ e h0(e eVar, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: takeNestedMutableSnapshot");
        }
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        if ((i10 & 2) != 0) {
            function12 = null;
        }
        return eVar.g0(function1, function12);
    }

    private final void i0() {
        if (this.f31199p) {
            z5.e("Unsupported operation on a snapshot that has been applied");
        }
    }

    private final void j0() {
        if (!this.f31199p || ((m) this).f31268d >= 0) {
            return;
        }
        z5.e("Unsupported operation on a disposed or applied snapshot");
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void A() {
        a0();
        z();
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void F(int i10) {
        this.f31193j = i10;
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.l
    public m G(@qd.m Function1<Object, Unit> function1) {
        Map<n0.b, n0.a> mapF;
        long j10;
        g gVar;
        L();
        j0();
        long jP = p();
        e eVar = this instanceof c ? null : this;
        androidx.compose.runtime.external.kotlinx.collections.immutable.g gVar2 = n0.e.f112294a;
        Function1<Object, Unit> function12 = function1;
        if (gVar2 != null) {
            Pair<n0.a, Map<n0.b, n0.a>> pairI = n0.e.i(gVar2, eVar, true, function12, null);
            Function1<Object, Unit> function1A = pairI.e().a();
            mapF = pairI.f();
            function12 = function1A;
        } else {
            mapF = null;
        }
        W(p());
        synchronized (a0.O()) {
            long j11 = a0.f31173f;
            j10 = 1;
            a0.f31173f += j10;
            a0.f31172e = a0.f31172e.x(j11);
            gVar = new g(j11, a0.D(i(), jP + j10, j11), a0.T(function12, l(), false, 4, null), this);
        }
        if (!this.f31199p && !f()) {
            long jP2 = p();
            synchronized (a0.O()) {
                long j12 = a0.f31173f;
                a0.f31173f += j10;
                E(j12);
                a0.f31172e = a0.f31172e.x(p());
                Unit unit = Unit.f107790a;
            }
            D(a0.D(i(), jP2 + j10, p()));
        }
        if (gVar2 != null) {
            n0.e.e(gVar2, eVar, gVar, mapF);
        }
        return gVar;
    }

    public final <T> T N(@qd.l Function0<? extends T> function0) {
        long j10;
        W(p());
        T tInvoke = function0.invoke();
        if (this.f31199p || f()) {
            return tInvoke;
        }
        long jP = p();
        synchronized (a0.O()) {
            long j11 = a0.f31173f;
            j10 = 1;
            a0.f31173f += j10;
            E(j11);
            a0.f31172e = a0.f31172e.x(p());
            Unit unit = Unit.f107790a;
        }
        D(a0.D(i(), jP + j10, p()));
        return tInvoke;
    }

    public final void O() {
        long j10;
        W(p());
        Unit unit = Unit.f107790a;
        if (this.f31199p || f()) {
            return;
        }
        long jP = p();
        synchronized (a0.O()) {
            long j11 = a0.f31173f;
            j10 = 1;
            a0.f31173f += j10;
            E(j11);
            a0.f31172e = a0.f31172e.x(p());
        }
        D(a0.D(i(), jP + j10, p()));
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e5  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n P() {
        Map<e1, ? extends e1> mapB0;
        List list;
        s2<c1> s2Var;
        long j10;
        long j11;
        s2<c1> s2VarJ = j();
        if (s2VarJ != null) {
            c cVar = a0.f31178k;
            mapB0 = a0.b0(cVar.p(), this, a0.f31172e.n(cVar.p()));
        } else {
            mapB0 = null;
        }
        EmptyList emptyList = EmptyList.f107855a;
        synchronized (a0.O()) {
            try {
                a0.u0(this);
                if (s2VarJ == null || s2VarJ.f6035d == 0) {
                    c();
                    c cVar2 = a0.f31178k;
                    s2<c1> s2Var2 = cVar2.f31194k;
                    a0.m0(cVar2, a0.f31168a);
                    if (s2Var2 == null || !s2Var2.s()) {
                        list = emptyList;
                        s2Var = null;
                    } else {
                        list = a0.f31176i;
                        s2Var = s2Var2;
                    }
                } else {
                    c cVar3 = a0.f31178k;
                    n nVarV = V(a0.f31173f, s2VarJ, mapB0, a0.f31172e.n(cVar3.p()));
                    if (!Intrinsics.g(nVarV, n.b.f31273b)) {
                        return nVarV;
                    }
                    c();
                    s2Var = cVar3.f31194k;
                    a0.m0(cVar3, a0.f31168a);
                    d0(null);
                    cVar3.f31194k = null;
                    list = a0.f31176i;
                }
                Unit unit = Unit.f107790a;
                this.f31199p = true;
                if (s2Var != null) {
                    androidx.compose.runtime.collection.g gVar = new androidx.compose.runtime.collection.g(s2Var);
                    if (!gVar.isEmpty()) {
                        if (androidx.compose.runtime.tooling.h.f31399b) {
                            androidx.compose.runtime.internal.d1.f30517a.getClass();
                            Trace.beginSection("Compose:applyObservers");
                            try {
                                int size = list.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    ((Function2) list.get(i10)).invoke(gVar, this);
                                }
                                Unit unit2 = Unit.f107790a;
                                androidx.compose.runtime.internal.d1.f30517a.getClass();
                                Trace.endSection();
                            } finally {
                            }
                        } else {
                            int size2 = list.size();
                            for (int i11 = 0; i11 < size2; i11++) {
                                ((Function2) list.get(i11)).invoke(gVar, this);
                            }
                        }
                    }
                }
                if (s2VarJ != null && s2VarJ.s()) {
                    androidx.compose.runtime.collection.g gVar2 = new androidx.compose.runtime.collection.g(s2VarJ);
                    if (androidx.compose.runtime.tooling.h.f31399b) {
                        androidx.compose.runtime.internal.d1.f30517a.getClass();
                        Trace.beginSection("Compose:applyObservers");
                        try {
                            int size3 = list.size();
                            for (int i12 = 0; i12 < size3; i12++) {
                                ((Function2) list.get(i12)).invoke(gVar2, this);
                            }
                            Unit unit3 = Unit.f107790a;
                            androidx.compose.runtime.internal.d1.f30517a.getClass();
                            Trace.endSection();
                        } finally {
                        }
                    } else {
                        int size4 = list.size();
                        for (int i13 = 0; i13 < size4; i13++) {
                            ((Function2) list.get(i13)).invoke(gVar2, this);
                        }
                    }
                }
                n0.e.f(this, s2VarJ);
                synchronized (a0.O()) {
                    try {
                        A();
                        a0.G();
                        if (s2Var != null) {
                            Object[] objArr = s2Var.f6033b;
                            long[] jArr = s2Var.f6032a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i14 = 0;
                                j10 = 128;
                                while (true) {
                                    long j12 = jArr[i14];
                                    j11 = 255;
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i15 = 8 - ((~(i14 - length)) >>> 31);
                                        for (int i16 = 0; i16 < i15; i16++) {
                                            if ((j12 & 255) < 128) {
                                                a0.f0((c1) objArr[(i14 << 3) + i16]);
                                            }
                                            j12 >>= 8;
                                        }
                                        if (i15 != 8) {
                                            break;
                                        }
                                        if (i14 == length) {
                                            break;
                                        }
                                        i14++;
                                    }
                                }
                            } else {
                                j10 = 128;
                                j11 = 255;
                            }
                        }
                        if (s2VarJ != null) {
                            Object[] objArr2 = s2VarJ.f6033b;
                            long[] jArr2 = s2VarJ.f6032a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i17 = 0;
                                while (true) {
                                    long j13 = jArr2[i17];
                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i18 = 8 - ((~(i17 - length2)) >>> 31);
                                        for (int i19 = 0; i19 < i18; i19++) {
                                            if ((j13 & j11) < j10) {
                                                a0.f0((c1) objArr2[(i17 << 3) + i19]);
                                            }
                                            j13 >>= 8;
                                        }
                                        if (i18 != 8) {
                                            break;
                                        }
                                        if (i17 == length2) {
                                            break;
                                        }
                                        i17++;
                                    }
                                }
                            }
                        }
                        List<? extends c1> list2 = this.f31195l;
                        if (list2 != null) {
                            int size5 = list2.size();
                            for (int i20 = 0; i20 < size5; i20++) {
                                a0.f0(list2.get(i20));
                            }
                        }
                        this.f31195l = null;
                        Unit unit4 = Unit.f107790a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return n.b.f31273b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean Q() {
        return this.f31199p;
    }

    @qd.m
    public final List<c1> R() {
        return this.f31195l;
    }

    @qd.l
    public final u S() {
        return this.f31196m;
    }

    @qd.l
    public final int[] T() {
        return this.f31197n;
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.m
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public Function1<Object, Unit> l() {
        return this.f31191h;
    }

    @qd.l
    public final n V(long j10, @qd.l s2<c1> s2Var, @qd.m Map<e1, ? extends e1> map, @qd.l u uVar) {
        ArrayList arrayList;
        List<? extends c1> listI4;
        ArrayList arrayList2;
        u uVar2;
        Object[] objArr;
        long[] jArr;
        u uVar3;
        Object[] objArr2;
        long[] jArr2;
        int i10;
        long j11;
        List<? extends c1> list;
        e1 e1VarZ;
        u uVarW = i().x(p()).w(this.f31196m);
        Object[] objArr3 = s2Var.f6033b;
        long[] jArr3 = s2Var.f6032a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i11 = 0;
            arrayList2 = null;
            listI4 = null;
            while (true) {
                long j12 = jArr3[i11];
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j12 & 255) < 128) {
                            objArr2 = objArr3;
                            c1 c1Var = (c1) objArr3[(i11 << 3) + i13];
                            jArr2 = jArr3;
                            e1 e1VarM = c1Var.M();
                            i10 = i13;
                            ArrayList arrayList3 = arrayList2;
                            e1 e1VarH0 = a0.h0(e1VarM, j10, uVar);
                            if (e1VarH0 == null) {
                                uVar3 = uVarW;
                                list = listI4;
                                j11 = j12;
                            } else {
                                list = listI4;
                                j11 = j12;
                                e1 e1VarH02 = a0.h0(e1VarM, p(), uVarW);
                                if (e1VarH02 == null) {
                                    uVar3 = uVarW;
                                } else {
                                    uVar3 = uVarW;
                                    if (e1VarH02.h() != 1 && !e1VarH0.equals(e1VarH02)) {
                                        e1 e1VarH03 = a0.h0(e1VarM, p(), i());
                                        if (e1VarH03 == null) {
                                            a0.t();
                                            throw null;
                                        }
                                        if (map == null || (e1VarZ = map.get(e1VarH0)) == null) {
                                            e1VarZ = c1Var.z(e1VarH02, e1VarH0, e1VarH03);
                                        }
                                        if (e1VarZ == null) {
                                            return new n.a(this);
                                        }
                                        if (!e1VarZ.equals(e1VarH03)) {
                                            if (e1VarZ.equals(e1VarH0)) {
                                                ArrayList arrayList4 = arrayList3 == null ? new ArrayList() : arrayList3;
                                                arrayList4.add(new Pair(c1Var, e1VarH0.f(p())));
                                                listI4 = list == null ? new ArrayList<>() : list;
                                                listI4.add(c1Var);
                                                arrayList2 = arrayList4;
                                            } else {
                                                arrayList2 = arrayList3 == null ? new ArrayList() : arrayList3;
                                                arrayList2.add(!e1VarZ.equals(e1VarH02) ? new Pair(c1Var, e1VarZ) : new Pair(c1Var, e1VarH02.f(p())));
                                            }
                                        }
                                        listI4 = list;
                                    }
                                }
                            }
                            arrayList2 = arrayList3;
                            listI4 = list;
                        } else {
                            uVar3 = uVarW;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i10 = i13;
                            j11 = j12;
                        }
                        j12 = j11 >> 8;
                        i13 = i10 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        uVarW = uVar3;
                    }
                    uVar2 = uVarW;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i12 != 8) {
                        break;
                    }
                } else {
                    uVar2 = uVarW;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i11 == length) {
                    arrayList = arrayList2;
                    break;
                }
                i11++;
                jArr3 = jArr;
                objArr3 = objArr;
                uVarW = uVar2;
            }
        } else {
            arrayList = null;
            listI4 = null;
        }
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            O();
            int size = arrayList2.size();
            for (int i14 = 0; i14 < size; i14++) {
                Pair pair = (Pair) arrayList2.get(i14);
                c1 c1Var2 = (c1) pair.a();
                e1 e1Var = (e1) pair.b();
                e1Var.j(j10);
                synchronized (a0.O()) {
                    e1Var.i(c1Var2.M());
                    c1Var2.c(e1Var);
                    Unit unit = Unit.f107790a;
                }
            }
        }
        if (listI4 != null) {
            int size2 = listI4.size();
            for (int i15 = 0; i15 < size2; i15++) {
                s2Var.g0(listI4.get(i15));
            }
            List<? extends c1> list2 = this.f31195l;
            if (list2 != null) {
                listI4 = CollectionsKt.I4(list2, listI4);
            }
            this.f31195l = listI4;
        }
        return n.b.f31273b;
    }

    public final void W(long j10) {
        synchronized (a0.O()) {
            this.f31196m = this.f31196m.x(j10);
            Unit unit = Unit.f107790a;
        }
    }

    public final void X(@qd.l u uVar) {
        synchronized (a0.O()) {
            this.f31196m = this.f31196m.w(uVar);
            Unit unit = Unit.f107790a;
        }
    }

    public final void Y(int i10) {
        if (i10 >= 0) {
            this.f31197n = ArraysKt.q3(this.f31197n, i10);
        }
    }

    public final void Z(@qd.l int[] iArr) {
        if (iArr.length == 0) {
            return;
        }
        int[] iArr2 = this.f31197n;
        if (iArr2.length != 0) {
            iArr = ArraysKt.s3(iArr2, iArr);
        }
        this.f31197n = iArr;
    }

    public final void b0(boolean z10) {
        this.f31199p = z10;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void c() {
        a0.f31172e = a0.f31172e.n(p()).m(this.f31196m);
    }

    public final void c0(@qd.m List<? extends c1> list) {
        this.f31195l = list;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void d() {
        if (f()) {
            return;
        }
        super.d();
        w(this);
        n0.e.g(this);
    }

    public void d0(@qd.m s2<c1> s2Var) {
        this.f31194k = s2Var;
    }

    public final void e0(@qd.l u uVar) {
        this.f31196m = uVar;
    }

    public final void f0(@qd.l int[] iArr) {
        this.f31197n = iArr;
    }

    @qd.l
    public e g0(@qd.m Function1<Object, Unit> function1, @qd.m Function1<Object, Unit> function12) {
        Map<n0.b, n0.a> mapF;
        long j10;
        f fVar;
        L();
        j0();
        androidx.compose.runtime.external.kotlinx.collections.immutable.g gVar = n0.e.f112294a;
        Function1<Object, Unit> function13 = function1;
        Function1<Object, Unit> function1B = function12;
        if (gVar != null) {
            Pair<n0.a, Map<n0.b, n0.a>> pairI = n0.e.i(gVar, this, false, function13, function1B);
            n0.a aVarE = pairI.e();
            Function1<Object, Unit> function1A = aVarE.a();
            function1B = aVarE.b();
            mapF = pairI.f();
            function13 = function1A;
        } else {
            mapF = null;
        }
        W(p());
        synchronized (a0.O()) {
            long j11 = a0.f31173f;
            j10 = 1;
            a0.f31173f += j10;
            a0.f31172e = a0.f31172e.x(j11);
            u uVarI = i();
            D(uVarI.x(j11));
            fVar = new f(j11, a0.D(uVarI, p() + j10, j11), a0.T(function13, l(), false, 4, null), a0.V(function1B, r()), this);
        }
        if (!this.f31199p && !f()) {
            long jP = p();
            synchronized (a0.O()) {
                long j12 = a0.f31173f;
                a0.f31173f += j10;
                E(j12);
                a0.f31172e = a0.f31172e.x(p());
                Unit unit = Unit.f107790a;
            }
            D(a0.D(i(), jP + j10, p()));
        }
        if (gVar != null) {
            n0.e.e(gVar, this, fVar, mapF);
        }
        return fVar;
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.m
    public s2<c1> j() {
        return this.f31194k;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public boolean n() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.l
    public m o() {
        return this;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public int q() {
        return this.f31193j;
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.m
    public Function1<Object, Unit> r() {
        return this.f31192i;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public boolean s() {
        s2<c1> s2VarJ = j();
        return s2VarJ != null && s2VarJ.s();
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void v(@qd.l m mVar) {
        this.f31198o++;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void w(@qd.l m mVar) {
        if (!(this.f31198o > 0)) {
            z5.d("no pending nested snapshots");
        }
        int i10 = this.f31198o - 1;
        this.f31198o = i10;
        if (i10 != 0 || this.f31199p) {
            return;
        }
        M();
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void x() {
        if (this.f31199p || f()) {
            return;
        }
        O();
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void y(@qd.l c1 c1Var) {
        s2<c1> s2VarJ = j();
        if (s2VarJ == null) {
            s2VarJ = k3.b();
            d0(s2VarJ);
        }
        s2VarJ.C(c1Var);
    }
}