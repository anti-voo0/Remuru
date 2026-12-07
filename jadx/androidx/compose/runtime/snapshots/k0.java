package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.external.kotlinx.collections.immutable.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: SnapshotStateMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010'\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0010\u001f\n\u0002\b\u0011\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001=B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\f\u001a\u00028\u0002\"\u0004\b\u0002\u0010\u00072#\u0010\u000b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t\u0012\u0004\u0012\u00028\u00020\b¢\u0006\u0002\b\nH\u0082\b¢\u0006\u0004\b\f\u0010\rJ;\u0010\u000e\u001a\u00028\u0002\"\u0004\b\u0002\u0010\u00072#\u0010\u000b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t\u0012\u0004\u0012\u00028\u00020\b¢\u0006\u0002\b\nH\u0082\b¢\u0006\u0004\b\u000e\u0010\rJ6\u0010\u000f\u001a\u00028\u0002\"\u0004\b\u0002\u0010\u00072\u001e\u0010\u000b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u00020\bH\u0082\b¢\u0006\u0004\b\u000f\u0010\rJ;\u0010\u0015\u001a\u00020\u0014*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u0018\u001a\u00020\u00172*\u0010\u000b\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00120\bH\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001a\u001a\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 ¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00028\u0001H\u0016¢\u0006\u0004\b&\u0010%J\u001a\u0010'\u001a\u0004\u0018\u00018\u00012\u0006\u0010#\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0014H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0017H\u0016¢\u0006\u0004\b.\u0010\u0006J!\u0010/\u001a\u0004\u0018\u00018\u00012\u0006\u0010#\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00028\u0001H\u0016¢\u0006\u0004\b/\u00100J%\u00102\u001a\u00020\u00172\u0014\u00101\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u0004\u0018\u00018\u00012\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\b4\u0010(J\u0017\u00105\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00028\u0001H\u0000¢\u0006\u0004\b5\u0010%J0\u00108\u001a\u00020\u00142\u001e\u00107\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000106\u0012\u0004\u0012\u00020\u00140\bH\u0080\b¢\u0006\u0004\b8\u00109J0\u0010;\u001a\u00020\u00142\u001e\u00107\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010:\u0012\u0004\u0012\u00020\u00140\bH\u0080\b¢\u0006\u0004\b;\u00109J0\u0010<\u001a\u00020\u00142\u001e\u00107\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010:\u0012\u0004\u0012\u00020\u00140\bH\u0080\b¢\u0006\u0004\b<\u00109R$\u0010A\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R,\u0010F\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001060B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010C\u001a\u0004\bD\u0010ER \u0010H\u001a\b\u0012\u0004\u0012\u00028\u00000B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010C\u001a\u0004\bG\u0010ER \u0010M\u001a\b\u0012\u0004\u0012\u00028\u00010I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010J\u001a\u0004\bK\u0010LR&\u0010Q\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t8@X\u0080\u0004¢\u0006\f\u0012\u0004\bP\u0010\u0006\u001a\u0004\bN\u0010OR&\u0010T\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 8AX\u0080\u0004¢\u0006\f\u0012\u0004\bS\u0010\u0006\u001a\u0004\bR\u0010\"R\u0014\u0010W\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010V¨\u0006Z"}, d2 = {"Landroidx/compose/runtime/snapshots/k0;", "K", "V", "Landroidx/compose/runtime/snapshots/c1;", "", "<init>", "()V", "R", "Lkotlin/Function1;", "Landroidx/compose/runtime/snapshots/k0$a;", "Lkotlin/ExtensionFunctionType;", "block", "x", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "y", "r", "", "currentModification", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/h;", "newMap", "", "e", "(Landroidx/compose/runtime/snapshots/k0$a;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/h;)Z", "", "v", "(Lkotlin/jvm/functions/Function1;)V", "g", "(Landroidx/compose/runtime/snapshots/k0$a;Landroidx/compose/runtime/external/kotlinx/collections/immutable/h;)I", "Landroidx/compose/runtime/snapshots/e1;", "value", "c", "(Landroidx/compose/runtime/snapshots/e1;)V", "", "u", "()Ljava/util/Map;", "key", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "", "toString", "()Ljava/lang/String;", "clear", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "from", "putAll", "(Ljava/util/Map;)V", "remove", "t", "", "predicate", "s", "(Lkotlin/jvm/functions/Function1;)Z", "", "d", "b", "a", "Landroidx/compose/runtime/snapshots/e1;", "M", "()Landroidx/compose/runtime/snapshots/e1;", "firstStateRecord", "", "Ljava/util/Set;", "j", "()Ljava/util/Set;", "entries", "l", "keys", "", "Ljava/util/Collection;", "q", "()Ljava/util/Collection;", "values", "n", "()Landroidx/compose/runtime/snapshots/k0$a;", "o", "readable", "h", "i", "debuggerDisplayValue", "p", "()I", "size", "m", "modification", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,416:1\n186#1:418\n150#1:419\n187#1,2:421\n154#1:423\n189#1:433\n157#1,5:434\n162#1:440\n150#1:441\n163#1,7:443\n154#1:450\n171#1:459\n157#1,5:460\n162#1:466\n150#1:467\n163#1,7:469\n154#1:476\n171#1:485\n157#1,5:486\n162#1:492\n150#1:493\n163#1,7:495\n154#1:502\n171#1:511\n157#1,5:514\n162#1:520\n150#1:521\n163#1,7:523\n154#1:530\n171#1:539\n150#1:540\n150#1:553\n154#1:555\n150#1:566\n154#1:568\n2529#2:417\n2529#2:420\n2415#2,2:424\n1941#2:426\n2417#2,4:428\n2529#2:442\n2415#2,2:451\n1941#2:453\n2417#2,4:454\n2529#2:468\n2415#2,2:477\n1941#2:479\n2417#2,4:480\n2529#2:494\n2415#2,2:503\n1941#2:505\n2417#2,4:506\n2529#2:522\n2415#2,2:531\n1941#2:533\n2417#2,4:534\n2529#2:541\n2529#2:542\n2415#2,2:543\n1941#2:545\n2417#2,4:547\n2529#2:554\n2415#2,2:556\n1941#2:558\n2417#2,4:560\n2529#2:567\n2415#2,2:569\n1941#2:571\n2417#2,4:573\n33#3:427\n33#3:439\n33#3:465\n33#3:491\n33#3:519\n33#3:546\n33#3:552\n33#3:559\n33#3:565\n33#3:572\n33#3:578\n1#4:432\n1#4:458\n1#4:484\n1#4:510\n1#4:538\n1#4:551\n1#4:564\n1#4:577\n295#5,2:512\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap\n*L\n90#1:418\n90#1:419\n90#1:421,2\n90#1:423\n90#1:433\n92#1:434,5\n92#1:440\n92#1:441\n92#1:443,7\n92#1:450\n92#1:459\n94#1:460,5\n94#1:466\n94#1:467\n94#1:469,7\n94#1:476\n94#1:485\n96#1:486,5\n96#1:492\n96#1:493\n96#1:495,7\n96#1:502\n96#1:511\n115#1:514,5\n115#1:520\n115#1:521\n115#1:523,7\n115#1:530\n115#1:539\n146#1:540\n162#1:553\n169#1:555\n186#1:566\n188#1:568\n86#1:417\n90#1:420\n90#1:424,2\n90#1:426\n90#1:428,4\n92#1:442\n92#1:451,2\n92#1:453\n92#1:454,4\n94#1:468\n94#1:477,2\n94#1:479\n94#1:480,4\n96#1:494\n96#1:503,2\n96#1:505\n96#1:506,4\n115#1:522\n115#1:531,2\n115#1:533\n115#1:534,4\n146#1:541\n150#1:542\n154#1:543,2\n154#1:545\n154#1:547,4\n162#1:554\n169#1:556,2\n169#1:558\n169#1:560,4\n186#1:567\n188#1:569,2\n188#1:571\n188#1:573,4\n90#1:427\n92#1:439\n94#1:465\n96#1:491\n115#1:519\n154#1:546\n161#1:552\n169#1:559\n178#1:565\n188#1:572\n193#1:578\n90#1:432\n92#1:458\n94#1:484\n96#1:510\n115#1:538\n154#1:551\n169#1:564\n188#1:577\n103#1:512,2\n*E\n"})
public final class k0<K, V> implements c1, Map<K, V>, KMutableMap {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31252e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private e1 f31253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Set<Map.Entry<K, V>> f31254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Set<K> f31255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Collection<V> f31256d;

    /* JADX INFO: compiled from: SnapshotStateMap.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B)\b\u0000\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u00032\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R.\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/runtime/snapshots/k0$a;", "K", "V", "Landroidx/compose/runtime/snapshots/e1;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/h;", "map", "<init>", "(JLandroidx/compose/runtime/external/kotlinx/collections/immutable/h;)V", "value", "", "b", "(Landroidx/compose/runtime/snapshots/e1;)V", "c", "()Landroidx/compose/runtime/snapshots/e1;", "f", "(J)Landroidx/compose/runtime/snapshots/e1;", "d", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/h;", "k", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/h;", "m", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/h;)V", "", "e", "I", "l", "()I", "n", "(I)V", "modification", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,416:1\n33#2:417\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord\n*L\n206#1:417\n*E\n"})
    public static final class a<K, V> extends e1 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f31257f = 8;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> f31258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f31259e;

        public a(long j10, @qd.l androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> hVar) {
            super(j10);
            this.f31258d = hVar;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        public void b(@qd.l e1 e1Var) {
            Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
            a aVar = (a) e1Var;
            synchronized (l0.f31261a) {
                this.f31258d = aVar.f31258d;
                this.f31259e = aVar.f31259e;
                Unit unit = Unit.f107790a;
            }
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        public e1 c() {
            return new a(a0.L().p(), this.f31258d);
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        public e1 f(long j10) {
            return new a(j10, this.f31258d);
        }

        @qd.l
        public final androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> k() {
            return this.f31258d;
        }

        public final int l() {
            return this.f31259e;
        }

        public final void m(@qd.l androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> hVar) {
            this.f31258d = hVar;
        }

        public final void n(int i10) {
            this.f31259e = i10;
        }
    }

    public k0() {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d<K, V> dVarA = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d.f30261f.a();
        m mVarL = a0.L();
        a aVar = new a(mVarL.p(), dVarA);
        if (!(mVarL instanceof c)) {
            aVar.i(new a(1, dVarA));
        }
        this.f31253a = aVar;
        this.f31254b = new b0(this);
        this.f31255c = new c0(this);
        this.f31256d = new e0(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(a<K, V> aVar, int i10, androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> hVar) {
        boolean z10;
        synchronized (l0.f31261a) {
            if (aVar.l() == i10) {
                aVar.m(hVar);
                z10 = true;
                aVar.n(aVar.l() + 1);
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    private final int g(a<K, V> aVar, androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> hVar) {
        int iL;
        synchronized (l0.f31261a) {
            aVar.m(hVar);
            iL = aVar.l();
            aVar.n(iL + 1);
        }
        return iL;
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ void o() {
    }

    private final <R> R r(Function1<? super Map<K, V>, ? extends R> function1) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> hVarK;
        int iL;
        R rInvoke;
        m mVarL;
        boolean zE;
        do {
            synchronized (l0.f31261a) {
                e1 e1Var = this.f31253a;
                Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) a0.J((a) e1Var);
                hVarK = aVar.k();
                iL = aVar.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(hVarK);
            h.a<K, V> aVarBuilder = hVarK.builder();
            rInvoke = function1.invoke(aVarBuilder);
            androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> hVarBuild = aVarBuilder.build2();
            if (Intrinsics.g(hVarBuild, hVarK)) {
                break;
            }
            e1 e1Var2 = this.f31253a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zE = e((a) a0.y0(aVar2, this, mVarL), iL, hVarBuild);
            }
            a0.a0(mVarL, this);
        } while (!zE);
        return rInvoke;
    }

    private final void v(Function1<? super androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V>, ? extends androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V>> function1) {
        m mVarL;
        e1 e1Var = this.f31253a;
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        a aVar = (a) a0.J((a) e1Var);
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> hVarInvoke = function1.invoke(aVar.k());
        if (hVarInvoke != aVar.k()) {
            e1 e1Var2 = this.f31253a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                g((a) a0.y0(aVar2, this, mVarL), hVarInvoke);
            }
            a0.a0(mVarL, this);
        }
    }

    private final <R> R x(Function1<? super a<K, V>, ? extends R> function1) {
        e1 e1Var = this.f31253a;
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return function1.invoke(a0.J((a) e1Var));
    }

    private final <R> R y(Function1<? super a<K, V>, ? extends R> function1) {
        m mVarL;
        R rInvoke;
        e1 e1Var = this.f31253a;
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        a aVar = (a) e1Var;
        synchronized (a0.O()) {
            m.f31262e.getClass();
            mVarL = a0.L();
            rInvoke = function1.invoke(a0.y0(aVar, this, mVarL));
        }
        a0.a0(mVarL, this);
        return rInvoke;
    }

    @Override // androidx.compose.runtime.snapshots.c1
    @qd.l
    public e1 M() {
        return this.f31253a;
    }

    public final boolean b(@qd.l Function1<? super Map.Entry<? extends K, ? extends V>, Boolean> function1) {
        Iterator<E> it = ((androidx.compose.runtime.external.kotlinx.collections.immutable.e) n().k().entrySet()).iterator();
        while (it.hasNext()) {
            if (!function1.invoke((Map.Entry) it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.c1
    public void c(@qd.l e1 e1Var) {
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.f31253a = (a) e1Var;
    }

    @Override // java.util.Map
    public void clear() {
        m mVarL;
        e1 e1Var = this.f31253a;
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        a aVar = (a) a0.J((a) e1Var);
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d<K, V> dVarA = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d.f30261f.a();
        if (dVarA != aVar.k()) {
            e1 e1Var2 = this.f31253a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                g((a) a0.y0(aVar2, this, mVarL), dVarA);
            }
            a0.a0(mVarL, this);
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return n().k().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return n().k().containsValue(obj);
    }

    public final boolean d(@qd.l Function1<? super Map.Entry<? extends K, ? extends V>, Boolean> function1) {
        Iterator<E> it = ((androidx.compose.runtime.external.kotlinx.collections.immutable.e) n().k().entrySet()).iterator();
        while (it.hasNext()) {
            if (function1.invoke((Map.Entry) it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return this.f31254b;
    }

    @Override // java.util.Map
    @qd.m
    public V get(Object obj) {
        return n().k().get(obj);
    }

    @qd.l
    @JvmName(name = "getDebuggerDisplayValue")
    public final Map<K, V> h() {
        e1 e1Var = this.f31253a;
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return ((a) a0.J((a) e1Var)).k();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return n().k().isEmpty();
    }

    @qd.l
    public Set<Map.Entry<K, V>> j() {
        return this.f31254b;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        return this.f31255c;
    }

    @qd.l
    public Set<K> l() {
        return this.f31255c;
    }

    public final int m() {
        return n().l();
    }

    @qd.l
    public final a<K, V> n() {
        e1 e1Var = this.f31253a;
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (a) a0.i0((a) e1Var, this);
    }

    public int p() {
        return n().k().size();
    }

    @Override // java.util.Map
    @qd.m
    public V put(K k10, V v10) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> hVarK;
        int iL;
        V vPut;
        m mVarL;
        boolean zE;
        do {
            synchronized (l0.f31261a) {
                e1 e1Var = this.f31253a;
                Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) a0.J((a) e1Var);
                hVarK = aVar.k();
                iL = aVar.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(hVarK);
            h.a<K, V> aVarBuilder = hVarK.builder();
            vPut = aVarBuilder.put(k10, v10);
            androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> hVarBuild = aVarBuilder.build2();
            if (Intrinsics.g(hVarBuild, hVarK)) {
                break;
            }
            e1 e1Var2 = this.f31253a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zE = e((a) a0.y0(aVar2, this, mVarL), iL, hVarBuild);
            }
            a0.a0(mVarL, this);
        } while (!zE);
        return vPut;
    }

    @Override // java.util.Map
    public void putAll(@qd.l Map<? extends K, ? extends V> map) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> hVarK;
        int iL;
        m mVarL;
        boolean zE;
        do {
            synchronized (l0.f31261a) {
                e1 e1Var = this.f31253a;
                Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) a0.J((a) e1Var);
                hVarK = aVar.k();
                iL = aVar.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(hVarK);
            h.a<K, V> aVarBuilder = hVarK.builder();
            aVarBuilder.putAll(map);
            androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> hVarBuild = aVarBuilder.build2();
            if (Intrinsics.g(hVarBuild, hVarK)) {
                return;
            }
            e1 e1Var2 = this.f31253a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zE = e((a) a0.y0(aVar2, this, mVarL), iL, hVarBuild);
            }
            a0.a0(mVarL, this);
        } while (!zE);
    }

    @qd.l
    public Collection<V> q() {
        return this.f31256d;
    }

    @Override // java.util.Map
    @qd.m
    public V remove(Object obj) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> hVarK;
        int iL;
        V vRemove;
        m mVarL;
        boolean zE;
        do {
            synchronized (l0.f31261a) {
                e1 e1Var = this.f31253a;
                Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) a0.J((a) e1Var);
                hVarK = aVar.k();
                iL = aVar.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(hVarK);
            h.a<K, V> aVarBuilder = hVarK.builder();
            vRemove = aVarBuilder.remove(obj);
            androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> hVarBuild = aVarBuilder.build2();
            if (Intrinsics.g(hVarBuild, hVarK)) {
                break;
            }
            e1 e1Var2 = this.f31253a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zE = e((a) a0.y0(aVar2, this, mVarL), iL, hVarBuild);
            }
            a0.a0(mVarL, this);
        } while (!zE);
        return vRemove;
    }

    public final boolean s(@qd.l Function1<? super Map.Entry<K, V>, Boolean> function1) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> hVarK;
        int iL;
        m mVarL;
        boolean zE;
        boolean z10 = false;
        do {
            synchronized (l0.f31261a) {
                e1 e1Var = this.f31253a;
                Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) a0.J((a) e1Var);
                hVarK = aVar.k();
                iL = aVar.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(hVarK);
            h.a<K, V> aVarBuilder = hVarK.builder();
            for (Map.Entry<K, V> entry : this.f31254b) {
                if (function1.invoke(entry).booleanValue()) {
                    aVarBuilder.remove(entry.getKey());
                    z10 = true;
                }
            }
            Unit unit2 = Unit.f107790a;
            androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, ? extends V> hVarBuild = aVarBuilder.build2();
            if (Intrinsics.g(hVarBuild, hVarK)) {
                break;
            }
            e1 e1Var2 = this.f31253a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zE = e((a) a0.y0(aVar2, this, mVarL), iL, hVarBuild);
            }
            a0.a0(mVarL, this);
        } while (!zE);
        return z10;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return p();
    }

    public final boolean t(V v10) {
        Object next;
        Iterator<T> it = this.f31254b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.g(((Map.Entry) next).getValue(), v10)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return false;
        }
        remove(entry.getKey());
        return true;
    }

    @qd.l
    public String toString() {
        e1 e1Var = this.f31253a;
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((a) a0.J((a) e1Var)).k() + ")@" + hashCode();
    }

    @qd.l
    public final Map<K, V> u() {
        return n().k();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return this.f31256d;
    }
}