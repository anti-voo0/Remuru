package androidx.compose.runtime.snapshots;

import androidx.collection.j3;
import androidx.collection.m2;
import androidx.collection.r2;
import androidx.collection.s2;
import androidx.collection.x2;
import androidx.compose.animation.core.a2;
import androidx.compose.runtime.m1;
import androidx.compose.runtime.n1;
import androidx.compose.runtime.o1;
import androidx.compose.runtime.r8;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.z5;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: SnapshotStateObserver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u00015B0\u0012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u001b\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00040\u0002H\u0082\b¢\u0006\u0004\b\u001b\u0010\nJ$\u0010\u001c\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0\u0002H\u0082\b¢\u0006\u0004\b\u001c\u0010\nJ1\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0082\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010!\u001a\u00020\u0019\"\b\b\u0000\u0010\u001d*\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b!\u0010\"JA\u0010%\u001a\u00020\u0004\"\b\b\u0000\u0010\u001d*\u00020\u00012\u0006\u0010#\u001a\u00028\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0001¢\u0006\u0004\b)\u0010*J0\u0010,\u001a\u00020\u00042!\u0010+\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u000b0\u0002¢\u0006\u0004\b,\u0010\nJ\r\u0010-\u001a\u00020\u0004¢\u0006\u0004\b-\u0010\u000fJ\r\u0010.\u001a\u00020\u0004¢\u0006\u0004\b.\u0010\u000fJ%\u00102\u001a\u00020\u00042\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0004¢\u0006\u0004\b4\u0010\u000fR5\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R(\u0010;\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000107j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`88\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R,\u0010A\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00040?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010@R \u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00106R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00190D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010ER\u0018\u0010I\u001a\u00060\u0001j\u0002`G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010KR\u0016\u0010M\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010=R\u0018\u0010O\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010NR\u0016\u0010R\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010Q¨\u0006S"}, d2 = {"Landroidx/compose/runtime/snapshots/q0;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "callback", "onChangedExecutor", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "i", "()Z", "r", "()V", "", "set", "d", "(Ljava/util/Set;)V", "o", "()Ljava/util/Set;", "", "q", "()Ljava/lang/Void;", "Landroidx/compose/runtime/snapshots/q0$a;", "block", "k", "p", "T", "w", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "onChanged", "j", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/q0$a;", "scope", "onValueChangedForScope", "m", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "v", "(Lkotlin/jvm/functions/Function0;)V", "g", "(Ljava/lang/Object;)V", "predicate", "h", "t", "u", "changes", "Landroidx/compose/runtime/snapshots/m;", "snapshot", "l", "(Ljava/util/Set;Landroidx/compose/runtime/snapshots/m;)V", "f", "a", "Lkotlin/jvm/functions/Function1;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/internal/AtomicReference;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "pendingChanges", "c", "Z", "sendingNotifications", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "applyObserver", "e", "readObserver", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/collection/d;", "observedScopeMaps", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "observedScopeMapsLock", "Landroidx/compose/runtime/snapshots/h;", "Landroidx/compose/runtime/snapshots/h;", "applyUnsubscribe", "isPaused", "Landroidx/compose/runtime/snapshots/q0$a;", "currentMap", "", "J", "currentMapThreadId", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshotStateObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 6 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap\n+ 7 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 8 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 9 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n1#1,645:1\n186#1:654\n187#1:664\n280#1:690\n280#1:696\n280#1:773\n190#1:776\n191#1:793\n190#1:794\n191#1:811\n186#1:812\n187#1:822\n1107#2:646\n1085#2,2:647\n26#3,4:649\n33#3:653\n33#3:655\n33#3:665\n33#3:674\n33#3:691\n33#3:697\n33#3:774\n33#3:775\n33#3:777\n33#3:795\n33#3:813\n33#3:832\n33#3:841\n424#4,8:656\n424#4,8:666\n742#4,15:675\n44#4:764\n742#4,15:778\n742#4,15:796\n424#4,8:814\n348#4,7:823\n643#4,2:830\n424#4,8:833\n34#5,4:692\n492#6,11:698\n503#6:713\n504#6:762\n506#6,6:767\n402#7,4:709\n407#7:763\n408#7,2:765\n497#8,7:714\n557#8:721\n505#8,34:722\n540#8:761\n150#9,5:756\n*S KotlinDebug\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver\n*L\n74#1:654\n74#1:664\n236#1:690\n255#1:696\n263#1:773\n309#1:776\n309#1:793\n320#1:794\n320#1:811\n347#1:812\n347#1:822\n177#1:646\n177#1:647,2\n178#1:649,4\n68#1:653\n74#1:655\n186#1:665\n190#1:674\n236#1:691\n255#1:697\n263#1:774\n280#1:775\n309#1:777\n320#1:795\n347#1:813\n88#1:832\n168#1:841\n74#1:656,8\n186#1:666,8\n190#1:675,15\n261#1:764\n309#1:778,15\n320#1:796,15\n347#1:814,8\n358#1:823,7\n361#1:830,2\n92#1:833,8\n244#1:692,4\n261#1:698,11\n261#1:713\n261#1:762\n261#1:767,6\n261#1:709,4\n261#1:763\n261#1:765,2\n261#1:714,7\n261#1:721\n261#1:722,34\n261#1:761\n261#1:756,5\n*E\n"})
public final class q0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f31280l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<Function0<Unit>, Unit> f31281a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f31283c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private h f31288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f31289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private a f31290j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final AtomicReference<Object> f31282b = new AtomicReference<>(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function2<Set<? extends Object>, m, Unit> f31284d = new Function2() { // from class: androidx.compose.runtime.snapshots.n0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return q0.e(this.f31275a, (Set) obj, (m) obj2);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function1<Object, Unit> f31285e = new Function1() { // from class: androidx.compose.runtime.snapshots.o0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return q0.n(this.f31277a, obj);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<a> f31286f = new androidx.compose.runtime.collection.d<>(new a[16], 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Object f31287g = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f31291k = -1;

    /* JADX INFO: compiled from: SnapshotStateObserver.kt */
    @Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0011J>\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00012\u0014\b\b\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u0011J0\u0010\u001f\u001a\u00020\u00032!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u001d0\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\r\u0010 \u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010$¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00032\n\u0010)\u001a\u0006\u0012\u0002\b\u00030(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0003¢\u0006\u0004\b,\u0010#R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001e\u00105\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R&\u0010>\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010:R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001e\u0010F\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030(0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0017\u0010L\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\"\u0010R\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010!\"\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00107R$\u0010T\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030(088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010:R<\u0010X\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030(\u0012\u0006\u0012\u0004\u0018\u00010\u00010Uj\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030(\u0012\u0006\u0012\u0004\u0018\u00010\u0001`V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010W¨\u0006Y"}, d2 = {"Landroidx/compose/runtime/snapshots/q0$a;", "", "Lkotlin/Function1;", "", "onChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "value", "", "currentToken", "currentScope", "Landroidx/collection/m2;", "recordedValues", "v", "(Ljava/lang/Object;ILjava/lang/Object;Landroidx/collection/m2;)V", "scope", "l", "(Ljava/lang/Object;)V", "w", "(Ljava/lang/Object;Ljava/lang/Object;)V", "u", "readObserver", "Lkotlin/Function0;", "block", "s", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "m", "Lkotlin/ParameterName;", "name", "", "predicate", "x", "q", "()Z", "k", "()V", "", "changes", "t", "(Ljava/util/Set;)Z", "Landroidx/compose/runtime/n1;", "derivedState", "y", "(Landroidx/compose/runtime/n1;)V", "r", "a", "Lkotlin/jvm/functions/Function1;", "o", "()Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", "c", "Landroidx/collection/m2;", "currentScopeReads", "d", "I", "Landroidx/compose/runtime/collection/i;", "e", "Landroidx/collection/r2;", "valueToScopes", "Landroidx/collection/r2;", "f", "scopeToValues", "Landroidx/collection/s2;", "g", "Landroidx/collection/s2;", "invalidated", "Landroidx/compose/runtime/collection/d;", "h", "Landroidx/compose/runtime/collection/d;", "statesToReread", "Landroidx/compose/runtime/o1;", "i", "Landroidx/compose/runtime/o1;", "n", "()Landroidx/compose/runtime/o1;", "derivedStateObserver", "j", "Z", "p", "z", "(Z)V", "readingDerivedStates", "deriveStateScopeCount", "dependencyToDerivedStates", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "recordedDerivedStateValues", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshotStateObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 6 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 7 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 8 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 10 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n+ 11 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 12 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 13 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 14 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 15 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 16 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 17 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1107#2:646\n1085#2,2:647\n403#3,3:649\n367#3,6:652\n377#3,3:659\n380#3,2:663\n383#3,6:666\n406#3:672\n367#3,6:731\n377#3,3:738\n380#3,2:742\n383#3,6:748\n395#3,4:755\n367#3,6:759\n377#3,3:766\n380#3,9:770\n399#3:779\n395#3,4:795\n367#3,6:799\n377#3,3:806\n380#3,9:810\n399#3:819\n1399#4:658\n1270#4:662\n1399#4:737\n1270#4:741\n1399#4:765\n1270#4:769\n1399#4:787\n1270#4:791\n1399#4:805\n1270#4:809\n1399#4:843\n1270#4:847\n1399#4:867\n1270#4:871\n1399#4:890\n1270#4:894\n1399#4:933\n1270#4:937\n1399#4:969\n1270#4:973\n1399#4:1007\n1270#4:1011\n1399#4:1030\n1270#4:1034\n1399#4:1073\n1270#4:1077\n1399#4:1109\n1270#4:1113\n1399#4:1155\n1270#4:1159\n1399#4:1184\n1270#4:1188\n57#5:665\n57#5:673\n57#5:850\n402#6,4:674\n407#6:726\n408#6,2:728\n497#7,7:678\n557#7:685\n505#7,34:686\n540#7:725\n150#8,5:720\n44#9:727\n519#9:1130\n424#9,8:1131\n775#10:730\n777#10,4:744\n781#10:754\n842#11:780\n844#11:794\n845#11,3:820\n848#11:829\n329#12,6:781\n339#12,3:788\n342#12,2:792\n345#12,6:823\n41#13,3:830\n46#13:995\n48#13:1129\n231#14,3:833\n200#14,7:836\n211#14,3:844\n214#14,2:848\n231#14,3:857\n200#14,7:860\n211#14,3:868\n214#14,2:872\n231#14,3:880\n200#14,7:883\n211#14,3:891\n214#14,9:895\n234#14:904\n217#14,6:909\n234#14:915\n231#14,3:923\n200#14,7:926\n211#14,3:934\n214#14,9:938\n234#14:947\n231#14,3:959\n200#14,7:962\n211#14,3:970\n214#14,9:974\n234#14:983\n217#14,6:988\n234#14:994\n231#14,3:997\n200#14,7:1000\n211#14,3:1008\n214#14,2:1012\n231#14,3:1020\n200#14,7:1023\n211#14,3:1031\n214#14,9:1035\n234#14:1044\n217#14,6:1049\n234#14:1055\n231#14,3:1063\n200#14,7:1066\n211#14,3:1074\n214#14,9:1078\n234#14:1087\n231#14,3:1099\n200#14,7:1102\n211#14,3:1110\n214#14,9:1114\n234#14:1123\n231#14,3:1145\n200#14,7:1148\n211#14,3:1156\n214#14,2:1160\n217#14,6:1163\n234#14:1169\n231#14,3:1174\n200#14,7:1177\n211#14,3:1185\n214#14,9:1189\n234#14:1198\n100#15,6:851\n100#15,6:874\n108#15,4:905\n108#15:916\n100#15,6:917\n108#15,4:948\n111#15:952\n100#15,6:953\n108#15,4:984\n100#15,6:1014\n108#15,4:1045\n108#15:1056\n100#15,6:1057\n108#15,4:1088\n111#15:1092\n100#15,6:1093\n108#15,4:1124\n100#15,6:1139\n108#15,4:1170\n1869#16:996\n1870#16:1128\n1#17:1162\n*S KotlinDebug\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap\n*L\n396#1:646\n396#1:647,2\n468#1:649,3\n468#1:652,6\n468#1:659,3\n468#1:663,2\n468#1:666,6\n468#1:672\n515#1:731,6\n515#1:738,3\n515#1:742,2\n515#1:748,6\n527#1:755,4\n527#1:759,6\n527#1:766,3\n527#1:770,9\n527#1:779\n535#1:795,4\n535#1:799,6\n535#1:806,3\n535#1:810,9\n535#1:819\n468#1:658\n468#1:662\n515#1:737\n515#1:741\n527#1:765\n527#1:769\n532#1:787\n532#1:791\n535#1:805\n535#1:809\n572#1:843\n572#1:847\n581#1:867\n581#1:871\n593#1:890\n593#1:894\n593#1:933\n593#1:937\n607#1:969\n607#1:973\n581#1:1007\n581#1:1011\n593#1:1030\n593#1:1034\n593#1:1073\n593#1:1077\n607#1:1109\n607#1:1113\n625#1:1155\n625#1:1159\n640#1:1184\n640#1:1188\n470#1:665\n478#1:673\n573#1:850\n502#1:674,4\n502#1:726\n502#1:728,2\n503#1:678,7\n503#1:685\n503#1:686,34\n503#1:725\n503#1:720,5\n502#1:727\n613#1:1130\n614#1:1131,8\n515#1:730\n515#1:744,4\n515#1:754\n532#1:780\n532#1:794\n532#1:820,3\n532#1:829\n532#1:781,6\n532#1:788,3\n532#1:792,2\n532#1:823,6\n572#1:830,3\n572#1:995\n572#1:1129\n572#1:833,3\n572#1:836,7\n572#1:844,3\n572#1:848,2\n581#1:857,3\n581#1:860,7\n581#1:868,3\n581#1:872,2\n593#1:880,3\n593#1:883,7\n593#1:891,3\n593#1:895,9\n593#1:904\n581#1:909,6\n581#1:915\n593#1:923,3\n593#1:926,7\n593#1:934,3\n593#1:938,9\n593#1:947\n607#1:959,3\n607#1:962,7\n607#1:970,3\n607#1:974,9\n607#1:983\n572#1:988,6\n572#1:994\n581#1:997,3\n581#1:1000,7\n581#1:1008,3\n581#1:1012,2\n593#1:1020,3\n593#1:1023,7\n593#1:1031,3\n593#1:1035,9\n593#1:1044\n581#1:1049,6\n581#1:1055\n593#1:1063,3\n593#1:1066,7\n593#1:1074,3\n593#1:1078,9\n593#1:1087\n607#1:1099,3\n607#1:1102,7\n607#1:1110,3\n607#1:1114,9\n607#1:1123\n625#1:1145,3\n625#1:1148,7\n625#1:1156,3\n625#1:1160,2\n625#1:1163,6\n625#1:1169\n640#1:1174,3\n640#1:1177,7\n640#1:1185,3\n640#1:1189,9\n640#1:1198\n581#1:851,6\n593#1:874,6\n593#1:905,4\n581#1:916\n593#1:917,6\n593#1:948,4\n581#1:952\n607#1:953,6\n607#1:984,4\n593#1:1014,6\n593#1:1045,4\n581#1:1056\n593#1:1057,6\n593#1:1088,4\n581#1:1092\n607#1:1093,6\n607#1:1124,4\n625#1:1139,6\n625#1:1170,4\n572#1:996\n572#1:1128\n*E\n"})
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Function1<Object, Unit> f31292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private Object f31293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private m2<Object> f31294c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final r2<Object, m2<Object>> f31297f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private final s2<Object> f31298g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f31301j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f31302k;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f31295d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final r2<Object, Object> f31296e = androidx.compose.runtime.collection.i.h(null, 1, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.collection.d<n1<?>> f31299h = new androidx.compose.runtime.collection.d<>(new n1[16], 0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private final o1 f31300i = new C0220a();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private final r2<Object, Object> f31303l = androidx.compose.runtime.collection.i.h(null, 1, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.l
        private final HashMap<n1<?>, Object> f31304m = new HashMap<>();

        /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.q0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SnapshotStateObserver.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/runtime/snapshots/q0$a$a", "Landroidx/compose/runtime/o1;", "Landroidx/compose/runtime/n1;", "derivedState", "", "b", "(Landroidx/compose/runtime/n1;)V", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0220a implements o1 {
            C0220a() {
            }

            @Override // androidx.compose.runtime.o1
            public void a(n1<?> n1Var) {
                a.this.f31302k--;
            }

            @Override // androidx.compose.runtime.o1
            public void b(n1<?> n1Var) {
                a.this.f31302k++;
            }
        }

        public a(@qd.l Function1<Object, Unit> function1) {
            this.f31292a = function1;
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i10 = 1;
            int i11 = 0;
            this.f31297f = new r2<>(i11, i10, defaultConstructorMarker);
            this.f31298g = new s2<>(i11, i10, defaultConstructorMarker);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void l(Object obj) {
            int i10 = this.f31295d;
            m2<Object> m2Var = this.f31294c;
            if (m2Var == null) {
                return;
            }
            long[] jArr = m2Var.f6281a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = (i11 << 3) + i13;
                            Object obj2 = m2Var.f6282b[i14];
                            boolean z10 = m2Var.f6283c[i14] != i10;
                            if (z10) {
                                w(obj, obj2);
                            }
                            if (z10) {
                                m2Var.j0(i14);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        return;
                    }
                }
                if (i11 == length) {
                    return;
                } else {
                    i11++;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void v(Object obj, int i10, Object obj2, m2<Object> m2Var) {
            int i11;
            if (this.f31302k > 0) {
                return;
            }
            int iD0 = m2Var.d0(obj, i10, -1);
            if (!(obj instanceof n1) || iD0 == i10) {
                i11 = -1;
            } else {
                m1.a aVar = (m1.a) ((n1) obj).W();
                this.f31304m.put(obj, aVar.d());
                x2<c1> x2VarA = aVar.a();
                r2<Object, Object> r2Var = this.f31303l;
                androidx.compose.runtime.collection.i.x(r2Var, obj);
                Object[] objArr = x2VarA.f6282b;
                long[] jArr = x2VarA.f6281a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j10 = jArr[i12];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j10 & 255) < 128) {
                                    c1 c1Var = (c1) objArr[(i12 << 3) + i14];
                                    if (c1Var instanceof d1) {
                                        ((d1) c1Var).Y(2);
                                    }
                                    androidx.compose.runtime.collection.i.a(r2Var, c1Var, obj);
                                }
                                j10 >>= 8;
                            }
                            if (i13 != 8) {
                                break;
                            } else if (i12 == length) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                    }
                }
                i11 = -1;
            }
            if (iD0 == i11) {
                if (obj instanceof d1) {
                    ((d1) obj).Y(2);
                }
                androidx.compose.runtime.collection.i.a(this.f31296e, obj, obj2);
            }
        }

        private final void w(Object obj, Object obj2) {
            androidx.compose.runtime.collection.i.v(this.f31296e, obj2, obj);
            if (!(obj2 instanceof n1) || this.f31296e.g(obj2)) {
                return;
            }
            androidx.compose.runtime.collection.i.x(this.f31303l, obj2);
            this.f31304m.remove(obj2);
        }

        public final void k() {
            this.f31296e.K();
            this.f31297f.K();
            this.f31303l.K();
            this.f31304m.clear();
        }

        public final void m(@qd.l Object obj) {
            m2<Object> m2VarL0 = this.f31297f.l0(obj);
            if (m2VarL0 == null) {
                return;
            }
            Object[] objArr = m2VarL0.f6282b;
            int[] iArr = m2VarL0.f6283c;
            long[] jArr = m2VarL0.f6281a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj2 = objArr[i13];
                            int i14 = iArr[i13];
                            w(obj, obj2);
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 == length) {
                    return;
                } else {
                    i10++;
                }
            }
        }

        @qd.l
        public final o1 n() {
            return this.f31300i;
        }

        @qd.l
        public final Function1<Object, Unit> o() {
            return this.f31292a;
        }

        public final boolean p() {
            return this.f31301j;
        }

        public final boolean q() {
            return this.f31297f.y();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void r() {
            s2<Object> s2Var = this.f31298g;
            Function1<Object, Unit> function1 = this.f31292a;
            Object[] objArr = s2Var.f6033b;
            long[] jArr = s2Var.f6032a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                function1.invoke(objArr[(i10 << 3) + i12]);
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
            s2Var.L();
        }

        public final void s(@qd.l Object obj, @qd.l Function1<Object, Unit> function1, @qd.l Function0<Unit> function0) {
            m i1Var;
            Object obj2 = this.f31293b;
            m2<Object> m2Var = this.f31294c;
            int i10 = this.f31295d;
            this.f31293b = obj;
            this.f31294c = this.f31297f.p(obj);
            if (this.f31295d == -1) {
                this.f31295d = Long.hashCode(a0.L().p());
            }
            o1 o1Var = this.f31300i;
            androidx.compose.runtime.collection.d<o1> dVarC = t8.c();
            try {
                dVarC.add(o1Var);
                if (function1 == null) {
                    function0.invoke();
                } else {
                    m mVar = (m) a0.f31170c.a();
                    if ((mVar instanceof i1) && ((i1) mVar).l0() == androidx.compose.runtime.internal.c1.a()) {
                        Function1<Object, Unit> function1U = ((i1) mVar).l();
                        Function1<Object, Unit> function1R = ((i1) mVar).r();
                        try {
                            ((i1) mVar).o0(a0.T(function1, function1U, false, 4, null));
                            ((i1) mVar).p0(function1R);
                            function0.invoke();
                            ((i1) mVar).o0(function1U);
                            ((i1) mVar).p0(function1R);
                        } catch (Throwable th) {
                            ((i1) mVar).o0(function1U);
                            ((i1) mVar).p0(function1R);
                            throw th;
                        }
                    } else {
                        if (mVar == null || (mVar instanceof e)) {
                            i1Var = new i1(mVar instanceof e ? (e) mVar : null, function1, null, true, false);
                        } else {
                            i1Var = mVar.G(function1);
                        }
                        try {
                            m mVarU = i1Var.u();
                            try {
                                function0.invoke();
                                i1Var.B(mVarU);
                                i1Var.d();
                            } catch (Throwable th2) {
                                i1Var.B(mVarU);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            i1Var.d();
                            throw th3;
                        }
                    }
                }
                dVarC.g0(dVarC.J() - 1);
                Object obj3 = this.f31293b;
                Intrinsics.m(obj3);
                l(obj3);
                this.f31293b = obj2;
                this.f31294c = m2Var;
                this.f31295d = i10;
            } catch (Throwable th4) {
                dVarC.g0(dVarC.J() - 1);
                throw th4;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x024b A[PHI: r21
          0x024b: PHI (r21v38 boolean) = (r21v37 boolean), (r21v39 boolean) binds: [B:94:0x0223, B:102:0x0249] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:133:0x02d8 A[PHI: r21
          0x02d8: PHI (r21v30 boolean) = (r21v29 boolean), (r21v31 boolean) binds: [B:124:0x02af, B:132:0x02d6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:243:0x0529 A[PHI: r9
          0x0529: PHI (r9v14 boolean) = (r9v13 boolean), (r9v17 boolean) binds: [B:234:0x04ff, B:242:0x0527] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:249:0x053c  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x014d A[PHI: r21
          0x014d: PHI (r21v49 boolean) = (r21v48 boolean), (r21v50 boolean) binds: [B:52:0x0122, B:61:0x014b] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean t(@qd.l Set<? extends Object> set) {
            boolean z10;
            Iterator it;
            r2<Object, Object> r2Var;
            int i10;
            Object[] objArr;
            long[] jArr;
            Iterator it2;
            r2<Object, Object> r2Var2;
            int i11;
            Object[] objArr2;
            long j10;
            long[] jArr2;
            boolean z11;
            long[] jArr3;
            Object[] objArr3;
            String str;
            int i12;
            int i13;
            long[] jArr4;
            Object[] objArr4;
            String str2;
            int i14;
            int i15;
            int i16;
            int i17;
            long j11;
            int i18;
            Object obj;
            long[] jArr5;
            String str3;
            Object obj2;
            long[] jArr6;
            int i19;
            int i20;
            long j12;
            boolean z12;
            long j13;
            r2<Object, Object> r2Var3 = this.f31303l;
            HashMap<n1<?>, Object> map = this.f31304m;
            r2<Object, Object> r2Var4 = this.f31296e;
            s2<Object> s2Var = this.f31298g;
            String str4 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
            int i21 = 2;
            int i22 = 8;
            if (set instanceof androidx.compose.runtime.collection.g) {
                j3 j3VarB = ((androidx.compose.runtime.collection.g) set).b();
                Object[] objArr5 = j3VarB.f6033b;
                long[] jArr7 = j3VarB.f6032a;
                int length = jArr7.length - 2;
                if (length >= 0) {
                    int i23 = 0;
                    z10 = false;
                    while (true) {
                        long j14 = jArr7[i23];
                        int i24 = length;
                        if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i25 = 8 - ((~(i23 - i24)) >>> 31);
                            int i26 = 0;
                            while (i26 < i25) {
                                if ((j14 & 255) < 128) {
                                    int i27 = i22;
                                    Object obj3 = objArr5[(i23 << 3) + i26];
                                    if (!(obj3 instanceof d1) || ((d1) obj3).X(i21)) {
                                        if (this.f31301j || !r2Var3.g(obj3)) {
                                            jArr4 = jArr7;
                                            objArr4 = objArr5;
                                            str2 = str4;
                                            obj = obj3;
                                            i14 = i25;
                                            i15 = i26;
                                            i16 = i23;
                                            i17 = i21;
                                            j11 = j14;
                                        } else {
                                            this.f31301j = true;
                                            try {
                                                Object objP = r2Var3.p(obj3);
                                                if (objP != null) {
                                                    i17 = i21;
                                                    if (objP instanceof s2) {
                                                        s2 s2Var2 = (s2) objP;
                                                        Object[] objArr6 = s2Var2.f6033b;
                                                        long[] jArr8 = s2Var2.f6032a;
                                                        jArr4 = jArr7;
                                                        int length2 = jArr8.length - 2;
                                                        objArr4 = objArr5;
                                                        if (length2 >= 0) {
                                                            j11 = j14;
                                                            int i28 = 0;
                                                            while (true) {
                                                                long j15 = jArr8[i28];
                                                                i15 = i26;
                                                                i16 = i23;
                                                                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int i29 = 8 - ((~(i28 - length2)) >>> 31);
                                                                    int i30 = 0;
                                                                    while (i30 < i29) {
                                                                        if ((j15 & 255) < 128) {
                                                                            jArr6 = jArr8;
                                                                            n1<?> n1Var = (n1) objArr6[(i28 << 3) + i30];
                                                                            Intrinsics.n(n1Var, str4);
                                                                            i20 = i30;
                                                                            Object obj4 = map.get(n1Var);
                                                                            r8<?> r8VarG = n1Var.g();
                                                                            if (r8VarG == null) {
                                                                                r8VarG = t8.A();
                                                                            }
                                                                            j12 = j15;
                                                                            if (r8VarG.b(((m1.a) n1Var.W()).d(), obj4)) {
                                                                                str3 = str4;
                                                                                obj2 = obj3;
                                                                                i19 = i25;
                                                                                this.f31299h.add(n1Var);
                                                                            } else {
                                                                                Object objP2 = r2Var4.p(n1Var);
                                                                                if (objP2 == null) {
                                                                                    str3 = str4;
                                                                                    obj2 = obj3;
                                                                                } else if (objP2 instanceof s2) {
                                                                                    s2 s2Var3 = (s2) objP2;
                                                                                    Object[] objArr7 = s2Var3.f6033b;
                                                                                    long[] jArr9 = s2Var3.f6032a;
                                                                                    int length3 = jArr9.length - 2;
                                                                                    str3 = str4;
                                                                                    obj2 = obj3;
                                                                                    if (length3 >= 0) {
                                                                                        int i31 = 0;
                                                                                        while (true) {
                                                                                            long j16 = jArr9[i31];
                                                                                            long[] jArr10 = jArr9;
                                                                                            i19 = i25;
                                                                                            if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                                int i32 = 8 - ((~(i31 - length3)) >>> 31);
                                                                                                for (int i33 = 0; i33 < i32; i33++) {
                                                                                                    if ((j16 & 255) < 128) {
                                                                                                        j13 = j16;
                                                                                                        s2Var.C(objArr7[(i31 << 3) + i33]);
                                                                                                        z10 = true;
                                                                                                    } else {
                                                                                                        j13 = j16;
                                                                                                    }
                                                                                                    j16 = j13 >> i27;
                                                                                                }
                                                                                                if (i32 != i27) {
                                                                                                    break;
                                                                                                }
                                                                                                if (i31 == length3) {
                                                                                                    break;
                                                                                                }
                                                                                                i31++;
                                                                                                i25 = i19;
                                                                                                jArr9 = jArr10;
                                                                                                i27 = 8;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    z12 = z10;
                                                                                    Unit unit = Unit.f107790a;
                                                                                    z10 = z12;
                                                                                } else {
                                                                                    str3 = str4;
                                                                                    obj2 = obj3;
                                                                                    i19 = i25;
                                                                                    s2Var.C(objP2);
                                                                                    z12 = true;
                                                                                    Unit unit2 = Unit.f107790a;
                                                                                    z10 = z12;
                                                                                }
                                                                                i19 = i25;
                                                                                z12 = z10;
                                                                                Unit unit22 = Unit.f107790a;
                                                                                z10 = z12;
                                                                            }
                                                                        } else {
                                                                            str3 = str4;
                                                                            obj2 = obj3;
                                                                            jArr6 = jArr8;
                                                                            i19 = i25;
                                                                            i20 = i30;
                                                                            j12 = j15;
                                                                        }
                                                                        j15 = j12 >> 8;
                                                                        i30 = i20 + 1;
                                                                        i27 = 8;
                                                                        jArr8 = jArr6;
                                                                        str4 = str3;
                                                                        obj3 = obj2;
                                                                        i25 = i19;
                                                                    }
                                                                    str2 = str4;
                                                                    obj = obj3;
                                                                    jArr5 = jArr8;
                                                                    i14 = i25;
                                                                    if (i29 != i27) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    str2 = str4;
                                                                    obj = obj3;
                                                                    jArr5 = jArr8;
                                                                    i14 = i25;
                                                                }
                                                                if (i28 == length2) {
                                                                    break;
                                                                }
                                                                i28++;
                                                                i23 = i16;
                                                                i26 = i15;
                                                                jArr8 = jArr5;
                                                                str4 = str2;
                                                                obj3 = obj;
                                                                i25 = i14;
                                                                i27 = 8;
                                                            }
                                                        } else {
                                                            str2 = str4;
                                                            obj = obj3;
                                                            i14 = i25;
                                                            i15 = i26;
                                                            i16 = i23;
                                                        }
                                                    } else {
                                                        jArr4 = jArr7;
                                                        objArr4 = objArr5;
                                                        str2 = str4;
                                                        obj = obj3;
                                                        i14 = i25;
                                                        i15 = i26;
                                                        i16 = i23;
                                                        j11 = j14;
                                                        n1<?> n1Var2 = (n1) objP;
                                                        Object obj5 = map.get(n1Var2);
                                                        r8<?> r8VarG2 = n1Var2.g();
                                                        if (r8VarG2 == null) {
                                                            r8VarG2 = t8.A();
                                                        }
                                                        if (r8VarG2.b(((m1.a) n1Var2.W()).d(), obj5)) {
                                                            this.f31299h.add(n1Var2);
                                                        } else {
                                                            Object objP3 = r2Var4.p(n1Var2);
                                                            if (objP3 != null) {
                                                                if (objP3 instanceof s2) {
                                                                    s2 s2Var4 = (s2) objP3;
                                                                    Object[] objArr8 = s2Var4.f6033b;
                                                                    long[] jArr11 = s2Var4.f6032a;
                                                                    int length4 = jArr11.length - 2;
                                                                    if (length4 >= 0) {
                                                                        int i34 = 0;
                                                                        while (true) {
                                                                            long j17 = jArr11[i34];
                                                                            if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                int i35 = 8 - ((~(i34 - length4)) >>> 31);
                                                                                for (int i36 = 0; i36 < i35; i36++) {
                                                                                    if ((j17 & 255) < 128) {
                                                                                        s2Var.C(objArr8[(i34 << 3) + i36]);
                                                                                        z10 = true;
                                                                                    }
                                                                                    j17 >>= 8;
                                                                                }
                                                                                if (i35 != 8) {
                                                                                    break;
                                                                                }
                                                                                if (i34 == length4) {
                                                                                    break;
                                                                                }
                                                                                i34++;
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    s2Var.C(objP3);
                                                                    z10 = true;
                                                                }
                                                            }
                                                            Unit unit3 = Unit.f107790a;
                                                        }
                                                    }
                                                    this.f31301j = false;
                                                } else {
                                                    jArr4 = jArr7;
                                                    objArr4 = objArr5;
                                                    str2 = str4;
                                                    obj = obj3;
                                                    i14 = i25;
                                                    i15 = i26;
                                                    i16 = i23;
                                                    i17 = i21;
                                                }
                                                j11 = j14;
                                                this.f31301j = false;
                                            } finally {
                                            }
                                        }
                                        Object objP4 = r2Var4.p(obj);
                                        if (objP4 != null) {
                                            if (objP4 instanceof s2) {
                                                s2 s2Var5 = (s2) objP4;
                                                Object[] objArr9 = s2Var5.f6033b;
                                                long[] jArr12 = s2Var5.f6032a;
                                                int length5 = jArr12.length - 2;
                                                if (length5 >= 0) {
                                                    int i37 = 0;
                                                    while (true) {
                                                        long j18 = jArr12[i37];
                                                        if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i38 = 8 - ((~(i37 - length5)) >>> 31);
                                                            long j19 = j18;
                                                            for (int i39 = 0; i39 < i38; i39++) {
                                                                if ((j19 & 255) < 128) {
                                                                    s2Var.C(objArr9[(i37 << 3) + i39]);
                                                                    z10 = true;
                                                                }
                                                                j19 >>= 8;
                                                            }
                                                            if (i38 != 8) {
                                                                break;
                                                            }
                                                            if (i37 == length5) {
                                                                break;
                                                            }
                                                            i37++;
                                                        }
                                                    }
                                                }
                                            } else {
                                                s2Var.C(objP4);
                                                z10 = true;
                                            }
                                        }
                                    } else {
                                        jArr4 = jArr7;
                                        objArr4 = objArr5;
                                        str2 = str4;
                                        i14 = i25;
                                        i15 = i26;
                                        i16 = i23;
                                        i17 = i21;
                                        j11 = j14;
                                    }
                                    i18 = 8;
                                } else {
                                    jArr4 = jArr7;
                                    objArr4 = objArr5;
                                    str2 = str4;
                                    i14 = i25;
                                    i15 = i26;
                                    i16 = i23;
                                    i17 = i21;
                                    j11 = j14;
                                    i18 = i22;
                                }
                                j14 = j11 >> i18;
                                i26 = i15 + 1;
                                i22 = i18;
                                i21 = i17;
                                jArr7 = jArr4;
                                objArr5 = objArr4;
                                i23 = i16;
                                str4 = str2;
                                i25 = i14;
                            }
                            jArr3 = jArr7;
                            objArr3 = objArr5;
                            str = str4;
                            int i40 = i23;
                            i12 = i21;
                            if (i25 != i22) {
                                break;
                            }
                            i13 = i40;
                        } else {
                            jArr3 = jArr7;
                            objArr3 = objArr5;
                            str = str4;
                            i12 = i21;
                            i13 = i23;
                        }
                        length = i24;
                        if (i13 == length) {
                            break;
                        }
                        i23 = i13 + 1;
                        i21 = i12;
                        jArr7 = jArr3;
                        objArr5 = objArr3;
                        str4 = str;
                        i22 = 8;
                    }
                } else {
                    z10 = false;
                }
            } else {
                String str5 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
                int i41 = 2;
                Iterator it3 = set.iterator();
                boolean z13 = false;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (!(next instanceof d1) || ((d1) next).X(i41)) {
                        if (this.f31301j || !r2Var3.g(next)) {
                            it = it3;
                            r2Var = r2Var3;
                            i10 = 0;
                        } else {
                            this.f31301j = true;
                            try {
                                Object objP5 = r2Var3.p(next);
                                if (objP5 == null) {
                                    it = it3;
                                    r2Var = r2Var3;
                                    i10 = 0;
                                    this.f31301j = false;
                                } else {
                                    if (objP5 instanceof s2) {
                                        s2 s2Var6 = (s2) objP5;
                                        Object[] objArr10 = s2Var6.f6033b;
                                        long[] jArr13 = s2Var6.f6032a;
                                        int length6 = jArr13.length - 2;
                                        if (length6 >= 0) {
                                            boolean z14 = z13;
                                            int i42 = 0;
                                            while (true) {
                                                long j20 = jArr13[i42];
                                                long[] jArr14 = jArr13;
                                                if ((((~j20) << 7) & j20 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i43 = 8 - ((~(i42 - length6)) >>> 31);
                                                    int i44 = 0;
                                                    while (i44 < i43) {
                                                        if ((j20 & 255) < 128) {
                                                            it2 = it3;
                                                            n1<?> n1Var3 = (n1) objArr10[(i42 << 3) + i44];
                                                            r2Var2 = r2Var3;
                                                            String str6 = str5;
                                                            Intrinsics.n(n1Var3, str6);
                                                            str5 = str6;
                                                            Object obj6 = map.get(n1Var3);
                                                            r8<?> r8VarG3 = n1Var3.g();
                                                            if (r8VarG3 == null) {
                                                                r8VarG3 = t8.A();
                                                            }
                                                            i11 = i44;
                                                            objArr2 = objArr10;
                                                            if (r8VarG3.b(((m1.a) n1Var3.W()).d(), obj6)) {
                                                                j10 = j20;
                                                                jArr2 = jArr14;
                                                                this.f31299h.add(n1Var3);
                                                            } else {
                                                                Object objP6 = r2Var4.p(n1Var3);
                                                                if (objP6 != null) {
                                                                    if (objP6 instanceof s2) {
                                                                        s2 s2Var7 = (s2) objP6;
                                                                        Object[] objArr11 = s2Var7.f6033b;
                                                                        long[] jArr15 = s2Var7.f6032a;
                                                                        int length7 = jArr15.length - 2;
                                                                        j10 = j20;
                                                                        if (length7 >= 0) {
                                                                            int i45 = 0;
                                                                            boolean z15 = z14;
                                                                            while (true) {
                                                                                long j21 = jArr15[i45];
                                                                                z11 = z15;
                                                                                jArr2 = jArr14;
                                                                                if ((((~j21) << 7) & j21 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                    int i46 = 8 - ((~(i45 - length7)) >>> 31);
                                                                                    long j22 = j21;
                                                                                    for (int i47 = 0; i47 < i46; i47++) {
                                                                                        if ((j22 & 255) < 128) {
                                                                                            s2Var.C(objArr11[(i45 << 3) + i47]);
                                                                                            z11 = true;
                                                                                        }
                                                                                        j22 >>= 8;
                                                                                    }
                                                                                    if (i46 != 8) {
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                z15 = z11;
                                                                                if (i45 == length7) {
                                                                                    z14 = z15;
                                                                                    break;
                                                                                }
                                                                                i45++;
                                                                                jArr14 = jArr2;
                                                                            }
                                                                        }
                                                                        z11 = z14;
                                                                    } else {
                                                                        j10 = j20;
                                                                        jArr2 = jArr14;
                                                                        s2Var.C(objP6);
                                                                        z11 = true;
                                                                    }
                                                                    Unit unit4 = Unit.f107790a;
                                                                    z14 = z11;
                                                                } else {
                                                                    j10 = j20;
                                                                }
                                                                jArr2 = jArr14;
                                                                z11 = z14;
                                                                Unit unit42 = Unit.f107790a;
                                                                z14 = z11;
                                                            }
                                                        } else {
                                                            it2 = it3;
                                                            r2Var2 = r2Var3;
                                                            i11 = i44;
                                                            objArr2 = objArr10;
                                                            j10 = j20;
                                                            jArr2 = jArr14;
                                                        }
                                                        j20 = j10 >> 8;
                                                        i44 = i11 + 1;
                                                        r2Var3 = r2Var2;
                                                        jArr14 = jArr2;
                                                        objArr10 = objArr2;
                                                        it3 = it2;
                                                    }
                                                    it = it3;
                                                    r2Var = r2Var3;
                                                    objArr = objArr10;
                                                    jArr = jArr14;
                                                    if (i43 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    it = it3;
                                                    r2Var = r2Var3;
                                                    objArr = objArr10;
                                                    jArr = jArr14;
                                                }
                                                if (i42 == length6) {
                                                    break;
                                                }
                                                i42++;
                                                it3 = it;
                                                r2Var3 = r2Var;
                                                jArr13 = jArr;
                                                objArr10 = objArr;
                                            }
                                            z13 = z14;
                                        }
                                    } else {
                                        it = it3;
                                        r2Var = r2Var3;
                                        n1<?> n1Var4 = (n1) objP5;
                                        Object obj7 = map.get(n1Var4);
                                        r8<?> r8VarG4 = n1Var4.g();
                                        if (r8VarG4 == null) {
                                            r8VarG4 = t8.A();
                                        }
                                        if (r8VarG4.b(((m1.a) n1Var4.W()).d(), obj7)) {
                                            this.f31299h.add(n1Var4);
                                        } else {
                                            Object objP7 = r2Var4.p(n1Var4);
                                            if (objP7 != null) {
                                                if (objP7 instanceof s2) {
                                                    s2 s2Var8 = (s2) objP7;
                                                    Object[] objArr12 = s2Var8.f6033b;
                                                    long[] jArr16 = s2Var8.f6032a;
                                                    int length8 = jArr16.length - 2;
                                                    if (length8 >= 0) {
                                                        int i48 = 0;
                                                        while (true) {
                                                            long j23 = jArr16[i48];
                                                            if ((((~j23) << 7) & j23 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int i49 = 8 - ((~(i48 - length8)) >>> 31);
                                                                long j24 = j23;
                                                                boolean z16 = z13;
                                                                for (int i50 = 0; i50 < i49; i50++) {
                                                                    if ((j24 & 255) < 128) {
                                                                        s2Var.C(objArr12[(i48 << 3) + i50]);
                                                                        z16 = true;
                                                                    }
                                                                    j24 >>= 8;
                                                                }
                                                                z13 = z16;
                                                                if (i49 != 8) {
                                                                    break;
                                                                }
                                                                if (i48 == length8) {
                                                                    break;
                                                                }
                                                                i48++;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    s2Var.C(objP7);
                                                    z13 = true;
                                                }
                                            }
                                            Unit unit5 = Unit.f107790a;
                                        }
                                    }
                                    i10 = 0;
                                    this.f31301j = false;
                                }
                                it3 = it;
                                r2Var3 = r2Var;
                            } finally {
                            }
                        }
                        Object objP8 = r2Var4.p(next);
                        if (objP8 != null) {
                            if (objP8 instanceof s2) {
                                s2 s2Var9 = (s2) objP8;
                                Object[] objArr13 = s2Var9.f6033b;
                                long[] jArr17 = s2Var9.f6032a;
                                i41 = 2;
                                int length9 = jArr17.length - 2;
                                if (length9 >= 0) {
                                    int i51 = i10;
                                    while (true) {
                                        long j25 = jArr17[i51];
                                        if ((((~j25) << 7) & j25 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i52 = 8 - ((~(i51 - length9)) >>> 31);
                                            long j26 = j25;
                                            boolean z17 = z13;
                                            for (int i53 = i10; i53 < i52; i53++) {
                                                if ((j26 & 255) < 128) {
                                                    s2Var.C(objArr13[(i51 << 3) + i53]);
                                                    z17 = true;
                                                }
                                                j26 >>= 8;
                                            }
                                            z13 = z17;
                                            if (i52 == 8) {
                                                break;
                                            }
                                        }
                                        if (i51 != length9) {
                                            i51++;
                                        }
                                    }
                                }
                            } else {
                                i41 = 2;
                                s2Var.C(objP8);
                                z13 = true;
                            }
                        }
                        it3 = it;
                        r2Var3 = r2Var;
                    } else {
                        it = it3;
                        r2Var = r2Var3;
                    }
                    i41 = 2;
                    it3 = it;
                    r2Var3 = r2Var;
                }
                z10 = z13;
            }
            if (!this.f31301j && this.f31299h.J() != 0) {
                androidx.compose.runtime.collection.d<n1<?>> dVar = this.f31299h;
                n1<?>[] n1VarArr = dVar.f29587a;
                int iJ = dVar.J();
                for (int i54 = 0; i54 < iJ; i54++) {
                    y(n1VarArr[i54]);
                }
                this.f31299h.clear();
            }
            return z10;
        }

        public final void u(@qd.l Object obj) {
            Object obj2 = this.f31293b;
            Intrinsics.m(obj2);
            int i10 = this.f31295d;
            m2<Object> m2Var = this.f31294c;
            if (m2Var == null) {
                m2Var = new m2<>(0, 1, null);
                this.f31294c = m2Var;
                this.f31297f.q0(obj2, m2Var);
                Unit unit = Unit.f107790a;
            }
            v(obj, i10, obj2, m2Var);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void x(@qd.l Function1<Object, Boolean> function1) {
            long[] jArr;
            long[] jArr2;
            long j10;
            char c10;
            long j11;
            int i10;
            long j12;
            r2<Object, m2<Object>> r2Var = this.f31297f;
            long[] jArr3 = r2Var.f6000a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j13 = jArr3[i11];
                char c11 = 7;
                long j14 = -9187201950435737472L;
                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8;
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j13 & 255) < 128) {
                            int i15 = (i11 << 3) + i14;
                            c10 = c11;
                            Object obj = r2Var.f6001b[i15];
                            j11 = j14;
                            m2 m2Var = (m2) r2Var.f6002c[i15];
                            Boolean boolInvoke = function1.invoke(obj);
                            if (boolInvoke.booleanValue()) {
                                Object[] objArr = m2Var.f6282b;
                                int[] iArr = m2Var.f6283c;
                                long[] jArr4 = m2Var.f6281a;
                                int i16 = i12;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    jArr2 = jArr3;
                                    j10 = j13;
                                    int i17 = 0;
                                    while (true) {
                                        long j15 = jArr4[i17];
                                        long[] jArr5 = jArr4;
                                        if ((((~j15) << c10) & j15 & j11) != j11) {
                                            int i18 = 8 - ((~(i17 - length2)) >>> 31);
                                            for (int i19 = 0; i19 < i18; i19++) {
                                                if ((j15 & 255) < 128) {
                                                    int i20 = (i17 << 3) + i19;
                                                    j12 = j15;
                                                    Object obj2 = objArr[i20];
                                                    int i21 = iArr[i20];
                                                    w(obj, obj2);
                                                } else {
                                                    j12 = j15;
                                                }
                                                j15 = j12 >> i16;
                                            }
                                            if (i18 != i16) {
                                                break;
                                            }
                                            if (i17 == length2) {
                                                break;
                                            }
                                            i17++;
                                            jArr4 = jArr5;
                                            i16 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j10 = j13;
                                }
                                if (boolInvoke.booleanValue()) {
                                    r2Var.o0(i15);
                                }
                                i10 = 8;
                            }
                        } else {
                            jArr2 = jArr3;
                            j10 = j13;
                            c10 = c11;
                            j11 = j14;
                            i10 = i12;
                        }
                        i14++;
                        i12 = i10;
                        j13 = j10 >> i10;
                        c11 = c10;
                        j14 = j11;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i13 != i12) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i11 == length) {
                    return;
                }
                i11++;
                jArr3 = jArr;
            }
        }

        public final void y(@qd.l n1<?> n1Var) {
            long[] jArr;
            long[] jArr2;
            int i10;
            m2<Object> m2Var;
            r2<Object, m2<Object>> r2Var = this.f31297f;
            int iHashCode = Long.hashCode(a0.L().p());
            Object objP = this.f31296e.p(n1Var);
            if (objP == null) {
                return;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i11 = 1;
            int i12 = 0;
            if (!(objP instanceof s2)) {
                m2<Object> m2VarP = r2Var.p(objP);
                if (m2VarP == null) {
                    m2VarP = new m2<>(i12, i11, defaultConstructorMarker);
                    r2Var.q0(objP, m2VarP);
                    Unit unit = Unit.f107790a;
                }
                v(n1Var, iHashCode, objP, m2VarP);
                return;
            }
            s2 s2Var = (s2) objP;
            Object[] objArr = s2Var.f6033b;
            long[] jArr3 = s2Var.f6032a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i13 = 0;
            while (true) {
                long j10 = jArr3[i13];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8;
                    int i15 = 8 - ((~(i13 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j10 & 255) < 128) {
                            i10 = i14;
                            Object obj = objArr[(i13 << 3) + i16];
                            m2<Object> m2VarP2 = r2Var.p(obj);
                            jArr2 = jArr3;
                            if (m2VarP2 == null) {
                                m2Var = new m2<>(i12, i11, defaultConstructorMarker);
                                r2Var.q0(obj, m2Var);
                                Unit unit2 = Unit.f107790a;
                            } else {
                                m2Var = m2VarP2;
                            }
                            v(n1Var, iHashCode, obj, m2Var);
                        } else {
                            jArr2 = jArr3;
                            i10 = i14;
                        }
                        j10 >>= i10;
                        i16++;
                        i14 = i10;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i15 != i14) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i13 == length) {
                    return;
                }
                i13++;
                jArr3 = jArr;
            }
        }

        public final void z(boolean z10) {
            this.f31301j = z10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q0(@qd.l Function1<? super Function0<Unit>, Unit> function1) {
        this.f31281a = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d(Set<? extends Object> set) {
        Object obj;
        List listI4;
        do {
            obj = this.f31282b.get();
            if (obj == null) {
                listI4 = set;
            } else if (obj instanceof Set) {
                listI4 = CollectionsKt.Q(obj, set);
            } else {
                if (!(obj instanceof List)) {
                    q();
                    throw null;
                }
                listI4 = CollectionsKt.I4((Collection) obj, CollectionsKt.l(set));
            }
        } while (!a2.a(this.f31282b, obj, listI4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(q0 q0Var, Set set, m mVar) {
        q0Var.d(set);
        if (q0Var.i()) {
            q0Var.r();
        }
        return Unit.f107790a;
    }

    private final boolean i() {
        boolean z10;
        synchronized (this.f31287g) {
            z10 = this.f31283c;
        }
        if (z10) {
            return false;
        }
        boolean z11 = false;
        while (true) {
            Set<? extends Object> setO = o();
            if (setO == null) {
                return z11;
            }
            synchronized (this.f31287g) {
                try {
                    androidx.compose.runtime.collection.d<a> dVar = this.f31286f;
                    a[] aVarArr = dVar.f29587a;
                    int iJ = dVar.J();
                    for (int i10 = 0; i10 < iJ; i10++) {
                        z11 = aVarArr[i10].t(setO) || z11;
                    }
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final <T> a j(Function1<? super T, Unit> function1) {
        a aVar;
        androidx.compose.runtime.collection.d<a> dVar = this.f31286f;
        a[] aVarArr = dVar.f29587a;
        int iJ = dVar.J();
        int i10 = 0;
        while (true) {
            if (i10 >= iJ) {
                aVar = null;
                break;
            }
            aVar = aVarArr[i10];
            if (aVar.o() == function1) {
                break;
            }
            i10++;
        }
        a aVar2 = aVar;
        if (aVar2 != null) {
            return aVar2;
        }
        Intrinsics.n(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        TypeIntrinsics.q(function1, 1);
        a aVar3 = new a(function1);
        this.f31286f.add(aVar3);
        return aVar3;
    }

    private final void k(Function1<? super a, Unit> function1) {
        synchronized (this.f31287g) {
            try {
                androidx.compose.runtime.collection.d<a> dVar = this.f31286f;
                a[] aVarArr = dVar.f29587a;
                int iJ = dVar.J();
                for (int i10 = 0; i10 < iJ; i10++) {
                    function1.invoke(aVarArr[i10]);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(q0 q0Var, Object obj) {
        if (!q0Var.f31289i) {
            synchronized (q0Var.f31287g) {
                a aVar = q0Var.f31290j;
                Intrinsics.m(aVar);
                aVar.u(obj);
                Unit unit = Unit.f107790a;
            }
        }
        return Unit.f107790a;
    }

    private final Set<Object> o() {
        Object obj;
        Object objSubList;
        Set<Object> set;
        do {
            obj = this.f31282b.get();
            objSubList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof Set) {
                set = (Set) obj;
            } else {
                if (!(obj instanceof List)) {
                    q();
                    throw null;
                }
                List list = (List) obj;
                Set<Object> set2 = (Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
                set = set2;
            }
        } while (!a2.a(this.f31282b, obj, objSubList));
        return set;
    }

    private final void p(Function1<? super a, Boolean> function1) {
        synchronized (this.f31287g) {
            try {
                androidx.compose.runtime.collection.d<a> dVar = this.f31286f;
                int iJ = dVar.J();
                int i10 = 0;
                for (int i11 = 0; i11 < iJ; i11++) {
                    if (function1.invoke(dVar.f29587a[i11]).booleanValue()) {
                        i10++;
                    } else if (i10 > 0) {
                        a[] aVarArr = dVar.f29587a;
                        aVarArr[i11 - i10] = aVarArr[i11];
                    }
                }
                int i12 = iJ - i10;
                ArraysKt.M1(dVar.f29587a, null, i12, iJ);
                dVar.l0(i12);
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final Void q() {
        throw androidx.compose.runtime.o0.a("Unexpected notification");
    }

    private final void r() {
        this.f31281a.invoke(new Function0() { // from class: androidx.compose.runtime.snapshots.m0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q0.s(this.f31269a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(q0 q0Var) {
        Unit unit;
        do {
            synchronized (q0Var.f31287g) {
                try {
                    if (!q0Var.f31283c) {
                        q0Var.f31283c = true;
                        try {
                            androidx.compose.runtime.collection.d<a> dVar = q0Var.f31286f;
                            a[] aVarArr = dVar.f29587a;
                            int iJ = dVar.J();
                            for (int i10 = 0; i10 < iJ; i10++) {
                                aVarArr[i10].r();
                            }
                            q0Var.f31283c = false;
                        } finally {
                        }
                    }
                    unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (q0Var.i());
        return unit;
    }

    private final <T> T w(Function0<? extends T> function0) {
        T tInvoke;
        synchronized (this.f31287g) {
            tInvoke = function0.invoke();
        }
        return tInvoke;
    }

    public final void f() {
        synchronized (this.f31287g) {
            try {
                androidx.compose.runtime.collection.d<a> dVar = this.f31286f;
                a[] aVarArr = dVar.f29587a;
                int iJ = dVar.J();
                for (int i10 = 0; i10 < iJ; i10++) {
                    aVarArr[i10].k();
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(@qd.l Object obj) {
        synchronized (this.f31287g) {
            try {
                androidx.compose.runtime.collection.d<a> dVar = this.f31286f;
                int iJ = dVar.J();
                int i10 = 0;
                for (int i11 = 0; i11 < iJ; i11++) {
                    a aVar = dVar.f29587a[i11];
                    aVar.m(obj);
                    if (!aVar.q()) {
                        i10++;
                    } else if (i10 > 0) {
                        a[] aVarArr = dVar.f29587a;
                        aVarArr[i11 - i10] = aVarArr[i11];
                    }
                }
                int i12 = iJ - i10;
                ArraysKt.M1(dVar.f29587a, null, i12, iJ);
                dVar.l0(i12);
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(@qd.l Function1<Object, Boolean> function1) {
        synchronized (this.f31287g) {
            try {
                androidx.compose.runtime.collection.d<a> dVar = this.f31286f;
                int iJ = dVar.J();
                int i10 = 0;
                for (int i11 = 0; i11 < iJ; i11++) {
                    a aVar = dVar.f29587a[i11];
                    aVar.x(function1);
                    if (!aVar.q()) {
                        i10++;
                    } else if (i10 > 0) {
                        a[] aVarArr = dVar.f29587a;
                        aVarArr[i11 - i10] = aVarArr[i11];
                    }
                }
                int i12 = iJ - i10;
                ArraysKt.M1(dVar.f29587a, null, i12, iJ);
                dVar.l0(i12);
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @qd.p
    public final void l(@qd.l Set<? extends Object> set, @qd.l m mVar) {
        this.f31284d.invoke(set, mVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [long] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final <T> void m(@qd.l T t10, @qd.l Function1<? super T, Unit> function1, @qd.l Function0<Unit> function0) throws Throwable {
        a aVarJ;
        boolean z10;
        a aVar;
        long j10;
        Object obj;
        m2 m2Var;
        int i10;
        ?? r82;
        long j11;
        ?? r83;
        m i1Var;
        long jA = androidx.compose.runtime.internal.c1.a();
        synchronized (this.f31287g) {
            aVarJ = j(function1);
            z10 = this.f31289i;
            aVar = this.f31290j;
            j10 = this.f31291k;
            Unit unit = Unit.f107790a;
        }
        ?? r10 = 0;
        if (j10 != -1) {
            if (!(j10 == jA)) {
                StringBuilder sbA = p0.a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=", j10, "), currentThread={id=");
                sbA.append(jA);
                sbA.append(", name=");
                sbA.append(androidx.compose.runtime.internal.c1.b());
                sbA.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
                z5.d(sbA.toString());
            }
        }
        try {
            synchronized (this.f31287g) {
                try {
                    this.f31289i = false;
                    this.f31290j = aVarJ;
                    this.f31291k = jA;
                } catch (Throwable th) {
                    th = th;
                }
            }
            Function1<Object, Unit> function12 = this.f31285e;
            obj = aVarJ.f31293b;
            m2Var = aVarJ.f31294c;
            i10 = aVarJ.f31295d;
            aVarJ.f31293b = t10;
            aVarJ.f31294c = (m2) aVarJ.f31297f.p(t10);
            if (aVarJ.f31295d == -1) {
                aVarJ.f31295d = Long.hashCode(a0.L().p());
            }
            o1 o1VarN = aVarJ.n();
            androidx.compose.runtime.collection.d<o1> dVarC = t8.c();
            try {
                dVarC.add(o1VarN);
                if (function12 == null) {
                    function0.invoke();
                    j11 = j10;
                    r83 = dVarC;
                } else {
                    m mVar = (m) a0.f31170c.a();
                    try {
                        if (mVar instanceof i1) {
                            try {
                                if (((i1) mVar).l0() == androidx.compose.runtime.internal.c1.a()) {
                                    try {
                                        Function1<Object, Unit> function1U = ((i1) mVar).l();
                                        Function1<Object, Unit> function1R = ((i1) mVar).r();
                                        try {
                                            j11 = j10;
                                            try {
                                                ((i1) mVar).o0(a0.T(function12, function1U, false, 4, null));
                                                ((i1) mVar).p0(function1R);
                                                function0.invoke();
                                                ((i1) mVar).o0(function1U);
                                                ((i1) mVar).p0(function1R);
                                                r83 = dVarC;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                ((i1) mVar).o0(function1U);
                                                ((i1) mVar).p0(function1R);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        j11 = j10;
                                        t10 = (T) dVarC;
                                        r82 = t10;
                                        r82.g0(r82.J() - 1);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                j11 = j10;
                                t10 = (T) dVarC;
                            }
                        }
                        j11 = j10;
                        if (mVar == null || (mVar instanceof e)) {
                            r82 = dVarC;
                            try {
                                i1Var = new i1(mVar instanceof e ? (e) mVar : null, function12, null, true, false);
                                r82 = r82;
                            } catch (Throwable th6) {
                                th = th6;
                                r82.g0(r82.J() - 1);
                                throw th;
                            }
                        } else {
                            r82 = dVarC;
                            i1Var = mVar.G(function12);
                        }
                        try {
                            m mVarU = i1Var.u();
                            try {
                                function0.invoke();
                                i1Var.B(mVarU);
                                i1Var.d();
                                r83 = r82;
                            } catch (Throwable th7) {
                                try {
                                    i1Var.B(mVarU);
                                    throw th7;
                                } catch (Throwable th8) {
                                    th = th8;
                                    try {
                                        i1Var.d();
                                        throw th;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        r82.g0(r82.J() - 1);
                                        throw th;
                                    }
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                    }
                }
            } catch (Throwable th12) {
                th = th12;
                r82 = dVarC;
            }
        } catch (Throwable th13) {
            th = th13;
            r10 = j10;
        }
        try {
            r83.g0(r83.J() - 1);
            Object obj2 = aVarJ.f31293b;
            Intrinsics.m(obj2);
            aVarJ.l(obj2);
            aVarJ.f31293b = obj;
            aVarJ.f31294c = m2Var;
            aVarJ.f31295d = i10;
            synchronized (this.f31287g) {
                this.f31290j = aVar;
                this.f31289i = z10;
                this.f31291k = j11;
            }
        } catch (Throwable th14) {
            th = th14;
            r10 = j11;
            synchronized (this.f31287g) {
                this.f31290j = aVar;
                this.f31289i = z10;
                this.f31291k = r10;
                Unit unit2 = Unit.f107790a;
            }
            throw th;
        }
    }

    public final void t() {
        this.f31288h = m.f31262e.t(this.f31284d);
    }

    public final void u() {
        h hVar = this.f31288h;
        if (hVar != null) {
            hVar.dispose();
        }
    }

    @Deprecated(message = "Replace with Snapshot.withoutReadObservation()", replaceWith = @ReplaceWith(expression = "Snapshot.withoutReadObservation(block)", imports = {"androidx.compose.runtime.snapshots.Snapshot"}))
    public final void v(@qd.l Function0<Unit> function0) {
        boolean z10 = this.f31289i;
        this.f31289i = true;
        try {
            function0.invoke();
        } finally {
            this.f31289i = z10;
        }
    }
}