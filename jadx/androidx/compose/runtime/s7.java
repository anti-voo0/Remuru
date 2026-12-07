package androidx.compose.runtime;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotFlow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J%\u0010\n\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u0011\u0010\u0003J\u001d\u0010\u0012\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0010¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u0010R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Landroidx/compose/runtime/s7;", "Landroidx/compose/runtime/a8;", "<init>", "()V", "", "k", "Lkotlinx/coroutines/channels/m0;", "channel", "", "obj", "h", "(Lkotlinx/coroutines/channels/m0;Ljava/lang/Object;)V", "Lkotlin/Function1;", "e", "(Lkotlinx/coroutines/channels/m0;)Lkotlin/jvm/functions/Function1;", "a", "(Lkotlinx/coroutines/channels/m0;)V", "b", "f", "c", "Landroidx/compose/runtime/z4;", "m", "()Landroidx/compose/runtime/z4;", "Ljava/lang/Object;", "soleWatchedObject", "d", "workingSoleWatchedObject", "Landroidx/collection/s2;", "Landroidx/collection/s2;", "watchSet", "workingWatchSet", "g", "Lkotlinx/coroutines/channels/m0;", "l", "()Lkotlinx/coroutines/channels/m0;", "o", "subscribedChannel", "Lkotlin/jvm/functions/Function1;", "readObserverCache", "Landroidx/compose/runtime/snapshots/h;", "i", "Landroidx/compose/runtime/snapshots/h;", "unregisterApplyObserver", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SingleSubscriptionSnapshotFlowManager\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,587:1\n49#2,4:588\n49#2,4:592\n49#2,4:596\n49#2,4:602\n33#3:600\n33#3:601\n33#3:631\n231#4,3:606\n200#4,7:609\n211#4,3:617\n214#4,9:621\n234#4:630\n256#4,2:632\n231#4,3:634\n200#4,7:637\n211#4,3:645\n214#4,9:649\n234#4:658\n258#4:659\n1399#5:616\n1270#5:620\n1399#5:644\n1270#5:648\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SingleSubscriptionSnapshotFlowManager\n*L\n275#1:588,4\n293#1:592,4\n302#1:596,4\n360#1:602,4\n319#1:600\n344#1:601\n258#1:631\n368#1:606,3\n368#1:609,7\n368#1:617,3\n368#1:621,9\n368#1:630\n266#1:632,2\n266#1:634,3\n266#1:637,7\n266#1:645,3\n266#1:649,9\n266#1:658\n266#1:659\n368#1:616\n368#1:620\n266#1:644\n266#1:648\n*E\n"})
final class s7 extends a8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Object f31100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Object f31101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.collection.s2<Object> f31102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private androidx.collection.s2<Object> f31103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.channels.m0<? super Unit> f31104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function1<Object, Unit> f31105h = new Function1() { // from class: androidx.compose.runtime.q7
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return s7.n(this.f31024a, obj);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.snapshots.h f31106i = androidx.compose.runtime.snapshots.m.f31262e.t(new Function2() { // from class: androidx.compose.runtime.r7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return s7.p(this.f31045a, (Set) obj, (androidx.compose.runtime.snapshots.m) obj2);
        }
    });

    private final void k() {
        this.f31101d = null;
        this.f31103f = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(s7 s7Var, Object obj) {
        kotlinx.coroutines.channels.m0<? super Unit> m0Var = s7Var.f31104g;
        Intrinsics.m(m0Var);
        s7Var.h(m0Var, obj);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[EDGE_INSN: B:38:0x0065->B:27:0x0065 BREAK  A[LOOP:0: B:14:0x0027->B:26:0x0062], EDGE_INSN: B:39:0x0065->B:27:0x0065 BREAK  A[LOOP:0: B:14:0x0027->B:26:0x0062]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit p(s7 s7Var, Set set, androidx.compose.runtime.snapshots.m mVar) {
        kotlinx.coroutines.channels.m0<? super Unit> m0Var;
        Unit unit;
        synchronized (s7Var.d()) {
            try {
                androidx.collection.s2<Object> s2Var = s7Var.f31102e;
                if (s2Var == null) {
                    m0Var = CollectionsKt.a2(set, s7Var.f31100c) ? s7Var.f31104g : null;
                } else {
                    Object[] objArr = s2Var.f6033b;
                    long[] jArr = s2Var.f6032a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        loop0: while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if ((255 & j10) < 128 && set.contains(objArr[(i10 << 3) + i12])) {
                                        m0Var = s7Var.f31104g;
                                        break loop0;
                                    }
                                    j10 >>= 8;
                                }
                                if (i11 != 8) {
                                    break;
                                }
                                if (i10 == length) {
                                    break;
                                }
                                i10++;
                            }
                        }
                    }
                }
                unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m0Var != null) {
            m0Var.n(unit);
        }
        return unit;
    }

    @Override // androidx.compose.runtime.a8
    public void a(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var) {
        k();
    }

    @Override // androidx.compose.runtime.a8
    public void b() {
        synchronized (d()) {
            try {
                this.f31100c = this.f31101d;
                if (this.f31103f == null) {
                    this.f31102e = null;
                } else {
                    if (this.f31102e == null) {
                        this.f31102e = androidx.collection.k3.b();
                    }
                    androidx.collection.s2<Object> s2Var = this.f31102e;
                    this.f31102e = this.f31103f;
                    this.f31103f = s2Var;
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.a8
    public void c() {
        this.f31106i.dispose();
        k();
        synchronized (d()) {
            this.f31104g = null;
            this.f31100c = null;
            this.f31102e = null;
            Unit unit = Unit.f107790a;
        }
    }

    @Override // androidx.compose.runtime.a8
    @qd.l
    public Function1<Object, Unit> e(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var) {
        kotlinx.coroutines.channels.m0<? super Unit> m0Var2 = this.f31104g;
        if (!(m0Var2 == null || Intrinsics.g(m0Var2, m0Var))) {
            z5.e("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.f31104g = m0Var;
        return this.f31105h;
    }

    @Override // androidx.compose.runtime.a8
    public void f(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var) {
        this.f31104g = null;
        k();
        b();
    }

    @Override // androidx.compose.runtime.a8
    public void h(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var, @qd.l Object obj) {
        if (!Intrinsics.g(this.f31104g, m0Var)) {
            z5.e("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        androidx.collection.s2<Object> s2Var = this.f31103f;
        Object obj2 = this.f31101d;
        if (s2Var != null) {
            if (!(obj2 == null)) {
                z5.e("workingSoleWatchedObject must be null when workingWatchSet is non-null");
            }
            s2Var.C(obj);
        } else {
            if (obj2 == null) {
                this.f31101d = obj;
                return;
            }
            androidx.collection.s2<Object> s2VarB = androidx.collection.k3.b();
            s2VarB.C(obj2);
            s2VarB.C(obj);
            this.f31103f = s2VarB;
            this.f31101d = null;
        }
    }

    @qd.m
    public final kotlinx.coroutines.channels.m0<Unit> l() {
        return this.f31104g;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z4 m() {
        z4 z4Var = new z4();
        kotlinx.coroutines.channels.m0<? super Unit> m0Var = this.f31104g;
        if (!(m0Var != null)) {
            z5.e("promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second");
        }
        androidx.collection.s2<Object> s2Var = this.f31102e;
        if (s2Var == null) {
            Object obj = this.f31100c;
            Intrinsics.m(obj);
            z4Var.h(m0Var, obj);
        } else {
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
                                z4Var.h(m0Var, objArr[(i10 << 3) + i12]);
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        z4Var.b();
        c();
        return z4Var;
    }

    public final void o(@qd.m kotlinx.coroutines.channels.m0<? super Unit> m0Var) {
        this.f31104g = m0Var;
    }
}