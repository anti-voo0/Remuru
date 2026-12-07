package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotFlow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0003\u0012\u000e\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\t\u0010\nJ)\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0010¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0010¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u0010\u0010\u0003J\u001d\u0010\u0011\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0010¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u0012\u0010\u0003R(\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR2\u0010\u001f\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u000b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/runtime/z4;", "Landroidx/compose/runtime/a8;", "<init>", "()V", "Lkotlinx/coroutines/channels/m0;", "", "channel", "", "obj", "h", "(Lkotlinx/coroutines/channels/m0;Ljava/lang/Object;)V", "Lkotlin/Function1;", "e", "(Lkotlinx/coroutines/channels/m0;)Lkotlin/jvm/functions/Function1;", "a", "(Lkotlinx/coroutines/channels/m0;)V", "b", "f", "c", "Landroidx/compose/runtime/collection/i;", "Landroidx/collection/r2;", "subscriptions", "", "Landroidx/compose/runtime/z4$c;", "d", "Ljava/util/List;", "pendingChanges", "Landroidx/collection/s2;", "Landroidx/collection/s2;", "toNotify", "Landroidx/collection/r2;", "readObserverCache", "Landroidx/compose/runtime/snapshots/h;", "g", "Landroidx/compose/runtime/snapshots/h;", "unregisterApplyObserver", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/MultiSubscriptionSnapshotFlowManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 5 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,587:1\n1#2:588\n33#3:589\n33#3:595\n33#3:631\n35#4,5:590\n100#5,6:596\n108#5,4:627\n231#6,3:602\n200#6,7:605\n211#6,3:613\n214#6,9:617\n234#6:626\n231#6,3:632\n200#6,7:635\n211#6,3:643\n214#6,9:647\n234#6:656\n1399#7:612\n1270#7:616\n1399#7:642\n1270#7:646\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/MultiSubscriptionSnapshotFlowManager\n*L\n438#1:589\n463#1:595\n410#1:631\n439#1:590,5\n415#1:596,6\n415#1:627,4\n415#1:602,3\n415#1:605,7\n415#1:613,3\n415#1:617,9\n415#1:626\n419#1:632,3\n419#1:635,7\n419#1:643,3\n419#1:647,9\n419#1:656\n415#1:612\n415#1:616\n419#1:642\n419#1:646\n*E\n"})
final class z4 extends a8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.collection.r2<Object, Object> f31648c = androidx.compose.runtime.collection.i.h(null, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<c> f31649d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.collection.s2<kotlinx.coroutines.channels.m0<Unit>> f31650e = androidx.collection.k3.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<kotlinx.coroutines.channels.m0<Unit>, Function1<Object, Unit>> f31651f = androidx.collection.i3.u();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.snapshots.h f31652g = androidx.compose.runtime.snapshots.m.f31262e.t(new Function2() { // from class: androidx.compose.runtime.y4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return z4.m(this.f31636a, (Set) obj, (androidx.compose.runtime.snapshots.m) obj2);
        }
    });

    /* JADX INFO: compiled from: SnapshotFlow.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/z4$a;", "Landroidx/compose/runtime/z4$c;", "", "obj", "Lkotlinx/coroutines/channels/m0;", "", "channel", "<init>", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/m0;)V", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Lkotlinx/coroutines/channels/m0;", "()Lkotlinx/coroutines/channels/m0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Object f31653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.channels.m0<Unit> f31654b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l Object obj, @qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var) {
            this.f31653a = obj;
            this.f31654b = m0Var;
        }

        @qd.l
        public final kotlinx.coroutines.channels.m0<Unit> a() {
            return this.f31654b;
        }

        @qd.l
        public final Object b() {
            return this.f31653a;
        }
    }

    /* JADX INFO: compiled from: SnapshotFlow.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/z4$b;", "Landroidx/compose/runtime/z4$c;", "Lkotlinx/coroutines/channels/m0;", "", "channel", "<init>", "(Lkotlinx/coroutines/channels/m0;)V", "a", "Lkotlinx/coroutines/channels/m0;", "()Lkotlinx/coroutines/channels/m0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.channels.m0<Unit> f31655a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var) {
            this.f31655a = m0Var;
        }

        @qd.l
        public final kotlinx.coroutines.channels.m0<Unit> a() {
            return this.f31655a;
        }
    }

    /* JADX INFO: compiled from: SnapshotFlow.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/z4$c;", "", "Landroidx/compose/runtime/z4$a;", "Landroidx/compose/runtime/z4$b;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface c {
    }

    public static Unit i(z4 z4Var, kotlinx.coroutines.channels.m0 m0Var, Object obj) {
        z4Var.h(m0Var, obj);
        return Unit.f107790a;
    }

    private static final Unit l(z4 z4Var, kotlinx.coroutines.channels.m0 m0Var, Object obj) {
        z4Var.h(m0Var, obj);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit m(final z4 z4Var, final Set set, androidx.compose.runtime.snapshots.m mVar) {
        Unit unit;
        synchronized (z4Var.d()) {
            try {
                androidx.compose.runtime.collection.i.m(z4Var.f31648c, new Function1() { // from class: androidx.compose.runtime.x4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return z4.n(set, z4Var, obj);
                    }
                });
                androidx.collection.s2<kotlinx.coroutines.channels.m0<Unit>> s2Var = z4Var.f31650e;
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
                                    ((kotlinx.coroutines.channels.m0) objArr[(i10 << 3) + i12]).n(Unit.f107790a);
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
                z4Var.f31650e.L();
                unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit n(Set set, z4 z4Var, Object obj) {
        Object objP;
        if (set.contains(obj) && (objP = z4Var.f31648c.p(obj)) != null) {
            if (objP instanceof androidx.collection.s2) {
                androidx.collection.s2 s2Var = (androidx.collection.s2) objP;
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
                                    z4Var.f31650e.C((kotlinx.coroutines.channels.m0) objArr[(i10 << 3) + i12]);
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
            } else {
                z4Var.f31650e.C((kotlinx.coroutines.channels.m0) objP);
            }
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.runtime.a8
    public void a(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var) {
        this.f31649d.add(new b(m0Var));
    }

    @Override // androidx.compose.runtime.a8
    public void b() {
        synchronized (d()) {
            try {
                List<c> list = this.f31649d;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    c cVar = list.get(i10);
                    if (cVar instanceof a) {
                        androidx.compose.runtime.collection.i.a(this.f31648c, ((a) cVar).b(), ((a) cVar).a());
                    } else {
                        if (!(cVar instanceof b)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        androidx.compose.runtime.collection.i.x(this.f31648c, ((b) cVar).a());
                    }
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f31649d.clear();
    }

    @Override // androidx.compose.runtime.a8
    public void c() {
        this.f31652g.dispose();
        this.f31649d.clear();
        this.f31651f.K();
        synchronized (d()) {
            this.f31648c.K();
            Unit unit = Unit.f107790a;
        }
    }

    @Override // androidx.compose.runtime.a8
    @qd.l
    public Function1<Object, Unit> e(@qd.l final kotlinx.coroutines.channels.m0<? super Unit> m0Var) {
        Function1<Object, Unit> function1 = (Function1) this.f31651f.p(m0Var);
        if (function1 != null) {
            return function1;
        }
        Function1<Object, Unit> function12 = new Function1() { // from class: androidx.compose.runtime.w4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                this.f31523a.h(m0Var, obj);
                return Unit.f107790a;
            }
        };
        this.f31651f.f0(m0Var, function12);
        return function12;
    }

    @Override // androidx.compose.runtime.a8
    public void f(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var) {
        this.f31651f.l0(m0Var);
        a(m0Var);
        b();
    }

    @Override // androidx.compose.runtime.a8
    public void h(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var, @qd.l Object obj) {
        this.f31649d.add(new a(obj, m0Var));
    }
}