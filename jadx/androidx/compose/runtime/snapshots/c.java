package androidx.compose.runtime.snapshots;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0011\u001a\u00020\u00012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u0014¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/snapshots/c;", "Landroidx/compose/runtime/snapshots/e;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/u;", "invalid", "<init>", "(JLandroidx/compose/runtime/snapshots/u;)V", "Lkotlin/Function1;", "", "", "readObserver", "Landroidx/compose/runtime/snapshots/m;", "G", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/m;", "writeObserver", "g0", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/e;", "x", "()V", "snapshot", "", "n0", "(Landroidx/compose/runtime/snapshots/m;)Ljava/lang/Void;", "m0", "Landroidx/compose/runtime/snapshots/n;", "P", "()Landroidx/compose/runtime/snapshots/n;", "d", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot\n+ 2 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,2541:1\n166#2,14:2542\n166#2,14:2556\n1941#3:2570\n1941#3:2572\n33#4:2571\n33#4:2573\n35#5,5:2574\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot\n*L\n1540#1:2542,14\n1560#1:2556,14\n1594#1:2570\n1535#1:2572\n1594#1:2571\n1535#1:2573\n1535#1:2574,5\n*E\n"})
public final class c extends e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f31181t = 8;

    /* JADX INFO: compiled from: Snapshot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedMutableSnapshot$1$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,2541:1\n1941#2:2542\n33#3:2543\n1#4:2544\n37#5:2545\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedMutableSnapshot$1$1\n*L\n1568#1:2542\n1568#1:2543\n1568#1:2545\n*E\n"})
    static final class a implements Function1<u, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Object, Unit> f31182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Object, Unit> f31183b;

        a(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
            this.f31182a = function1;
            this.f31183b = function12;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final e invoke(u uVar) {
            long j10;
            synchronized (a0.O()) {
                j10 = a0.f31173f;
                a0.f31173f += (long) 1;
            }
            return new e(j10, uVar, this.f31182a, this.f31183b);
        }
    }

    /* JADX INFO: compiled from: Snapshot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedSnapshot$1$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,2541:1\n1941#2:2542\n33#3:2543\n1#4:2544\n37#5:2545\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedSnapshot$1$1\n*L\n1548#1:2542\n1548#1:2543\n1548#1:2545\n*E\n"})
    static final class b implements Function1<u, j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Object, Unit> f31184a;

        b(Function1<Object, Unit> function1) {
            this.f31184a = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final j invoke(u uVar) {
            long j10;
            synchronized (a0.O()) {
                j10 = a0.f31173f;
                a0.f31173f += (long) 1;
            }
            return new j(j10, uVar, this.f31184a);
        }
    }

    public c(long j10, @qd.l u uVar) {
        super(j10, uVar, null, new androidx.compose.runtime.snapshots.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(Object obj) {
        Unit unit;
        synchronized (a0.O()) {
            try {
                List list = a0.f31177j;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Function1) list.get(i10)).invoke(obj);
                }
                unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return unit;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    @qd.l
    public m G(@qd.m Function1<Object, Unit> function1) {
        Map<n0.b, n0.a> mapF;
        androidx.compose.runtime.external.kotlinx.collections.immutable.g gVar = n0.e.f112294a;
        if (gVar != null) {
            Pair<n0.a, Map<n0.b, n0.a>> pairI = n0.e.i(gVar, null, true, function1, null);
            Function1<Object, Unit> function1A = pairI.e().a();
            mapF = pairI.f();
            function1 = function1A;
        } else {
            mapF = null;
        }
        j jVar = (j) a0.o0(new b(function1));
        if (gVar != null) {
            n0.e.e(gVar, null, jVar, mapF);
        }
        return jVar;
    }

    @Override // androidx.compose.runtime.snapshots.e
    @qd.l
    public n P() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void d() {
        synchronized (a0.O()) {
            z();
            Unit unit = Unit.f107790a;
        }
    }

    @Override // androidx.compose.runtime.snapshots.e
    @qd.l
    public e g0(@qd.m Function1<Object, Unit> function1, @qd.m Function1<Object, Unit> function12) {
        Function1<Object, Unit> function13;
        Map<n0.b, n0.a> mapF;
        androidx.compose.runtime.external.kotlinx.collections.immutable.g gVar = n0.e.f112294a;
        if (gVar != null) {
            Pair<n0.a, Map<n0.b, n0.a>> pairI = n0.e.i(gVar, null, false, function1, function12);
            n0.a aVarE = pairI.e();
            Function1<Object, Unit> function1A = aVarE.a();
            Function1<Object, Unit> function1B = aVarE.b();
            mapF = pairI.f();
            function1 = function1A;
            function13 = function1B;
        } else {
            function13 = function12;
            mapF = null;
        }
        e eVar = (e) a0.o0(new a(function1, function13));
        if (gVar != null) {
            n0.e.e(gVar, null, eVar, mapF);
        }
        return eVar;
    }

    @qd.l
    public Void m0(@qd.l m mVar) {
        l0.b();
        throw null;
    }

    @qd.l
    public Void n0(@qd.l m mVar) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void v(m mVar) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void w(m mVar) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void x() {
        a0.F();
    }
}