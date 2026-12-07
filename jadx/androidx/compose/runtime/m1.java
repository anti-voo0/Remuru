package androidx.compose.runtime;

import androidx.compose.runtime.n1;
import androidx.compose.runtime.snapshots.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: DerivedState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00012B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJA\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0019\u0010)\u001a\u0004\u0018\u00018\u00008G¢\u0006\f\u0012\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\u0014\u0010,\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010\u0018\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010&R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Landroidx/compose/runtime/m1;", "T", "Landroidx/compose/runtime/snapshots/d1;", "Landroidx/compose/runtime/n1;", "Lkotlin/Function0;", "calculation", "Landroidx/compose/runtime/r8;", "policy", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/r8;)V", "Landroidx/compose/runtime/m1$a;", "readable", "Landroidx/compose/runtime/snapshots/m;", "snapshot", "", "forceDependencyReads", "b0", "(Landroidx/compose/runtime/m1$a;Landroidx/compose/runtime/snapshots/m;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m1$a;", "", "e0", "()Ljava/lang/String;", "a0", "(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/m1$a;", "Landroidx/compose/runtime/snapshots/e1;", "value", "", "c", "(Landroidx/compose/runtime/snapshots/e1;)V", "toString", "Lkotlin/jvm/functions/Function0;", "d", "Landroidx/compose/runtime/r8;", "g", "()Landroidx/compose/runtime/r8;", "e", "Landroidx/compose/runtime/m1$a;", "first", "f0", "()Ljava/lang/Object;", "g0", "()V", "debuggerDisplayValue", "M", "()Landroidx/compose/runtime/snapshots/e1;", "firstStateRecord", "getValue", "Landroidx/compose/runtime/n1$a;", "W", "()Landroidx/compose/runtime/n1$a;", "currentRecord", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDerivedState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState\n+ 2 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 8 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,410:1\n382#2,2:411\n384#2,2:421\n82#2:423\n81#2,3:425\n387#2,2:453\n82#2:455\n81#2,3:457\n382#2,2:460\n384#2,5:470\n424#3,8:413\n424#3,8:462\n1#4:424\n1#4:456\n395#5,4:428\n367#5,6:432\n377#5,3:439\n380#5,9:443\n399#5:452\n1399#6:438\n1270#6:442\n1941#7:475\n1941#7:477\n2529#7:479\n2529#7:480\n2529#7:481\n33#8:476\n33#8:478\n*S KotlinDebug\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState\n*L\n200#1:411,2\n200#1:421,2\n202#1:423\n202#1:425,3\n200#1:453,2\n216#1:455\n216#1:457,3\n218#1:460,2\n218#1:470,5\n200#1:413,8\n218#1:462,8\n202#1:424\n216#1:456\n204#1:428,4\n204#1:432,6\n204#1:439,3\n204#1:443,9\n204#1:452\n204#1:438\n204#1:442\n243#1:475\n266#1:477\n308#1:479\n318#1:480\n324#1:481\n243#1:476\n266#1:478\n*E\n"})
public final class m1<T> extends androidx.compose.runtime.snapshots.d1 implements n1<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<T> f30868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final r8<T> f30869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private a<T> f30870e = new a<>(androidx.compose.runtime.snapshots.a0.L().p());

    /* JADX INFO: compiled from: DerivedState.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0007\u0018\u0000 =*\u0004\b\u0001\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001+B\u0013\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0016\u001a\u00020\u00152\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00182\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010 \u001a\u00060\u0004j\u0002`\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\bR\"\u0010'\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010/\u001a\b\u0012\u0004\u0012\u00020)0(8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00107\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010;\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\"\u001a\u0004\b9\u0010$\"\u0004\b:\u0010&R\u0014\u0010<\u001a\u00028\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u00104¨\u0006>"}, d2 = {"Landroidx/compose/runtime/m1$a;", "T", "Landroidx/compose/runtime/snapshots/e1;", "Landroidx/compose/runtime/n1$a;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "<init>", "(J)V", "value", "", "b", "(Landroidx/compose/runtime/snapshots/e1;)V", "c", "()Landroidx/compose/runtime/snapshots/e1;", "f", "(J)Landroidx/compose/runtime/snapshots/e1;", "Landroidx/compose/runtime/n1;", "derivedState", "Landroidx/compose/runtime/snapshots/m;", "snapshot", "", "p", "(Landroidx/compose/runtime/n1;Landroidx/compose/runtime/snapshots/m;)Z", "", "q", "(Landroidx/compose/runtime/n1;Landroidx/compose/runtime/snapshots/m;)I", "d", "J", "n", "()J", "u", "validSnapshotId", "e", "I", "o", "()I", "v", "(I)V", "validSnapshotWriteCount", "Landroidx/collection/x2;", "Landroidx/compose/runtime/snapshots/c1;", "Landroidx/collection/x2;", "a", "()Landroidx/collection/x2;", "r", "(Landroidx/collection/x2;)V", "dependencies", "", "g", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "s", "(Ljava/lang/Object;)V", "result", "h", "m", "t", "resultHash", "currentValue", "i", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nDerivedState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState$ResultRecord\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,410:1\n1941#2:411\n1941#2:413\n1941#2:415\n33#3:412\n33#3:414\n33#3:416\n382#4,2:417\n384#4,2:427\n387#4,2:477\n424#5,8:419\n395#6,4:429\n367#6,6:433\n377#6,3:440\n380#6,2:444\n403#6,3:446\n367#6,6:449\n377#6,3:456\n380#6,9:460\n406#6:469\n383#6,6:470\n399#6:476\n1399#7:439\n1270#7:443\n1399#7:455\n1270#7:459\n*S KotlinDebug\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState$ResultRecord\n*L\n117#1:411\n126#1:413\n137#1:415\n117#1:412\n126#1:414\n137#1:416\n139#1:417,2\n139#1:427,2\n139#1:477,2\n139#1:419,8\n140#1:429,4\n140#1:433,6\n140#1:440,3\n140#1:444,2\n157#1:446,3\n157#1:449,6\n157#1:456,3\n157#1:460,9\n157#1:469\n140#1:470,6\n140#1:476\n140#1:439\n140#1:443\n157#1:455\n157#1:459\n*E\n"})
    public static final class a<T> extends androidx.compose.runtime.snapshots.e1 implements n1.a<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f30872j = 8;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f30874d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f30875e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private androidx.collection.x2<androidx.compose.runtime.snapshots.c1> f30876f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private Object f30877g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f30878h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        public static final C0219a f30871i = new C0219a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private static final Object f30873k = new Object();

        /* JADX INFO: renamed from: androidx.compose.runtime.m1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DerivedState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/m1$a$a;", "", "<init>", "()V", "Unset", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0219a {
            private C0219a() {
            }

            @qd.l
            public final Object a() {
                return a.f30873k;
            }

            public C0219a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public a(long j10) {
            super(j10);
            this.f30876f = androidx.collection.y2.c();
            this.f30877g = f30873k;
        }

        @Override // androidx.compose.runtime.n1.a
        @qd.l
        public androidx.collection.x2<androidx.compose.runtime.snapshots.c1> a() {
            return this.f30876f;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        public void b(@qd.l androidx.compose.runtime.snapshots.e1 e1Var) {
            Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            a aVar = (a) e1Var;
            this.f30876f = aVar.f30876f;
            this.f30877g = aVar.f30877g;
            this.f30878h = aVar.f30878h;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        public androidx.compose.runtime.snapshots.e1 c() {
            return new a(androidx.compose.runtime.snapshots.a0.L().p());
        }

        @Override // androidx.compose.runtime.n1.a
        public T d() {
            return (T) this.f30877g;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        public androidx.compose.runtime.snapshots.e1 f(long j10) {
            return new a(j10);
        }

        @qd.m
        public final Object l() {
            return this.f30877g;
        }

        public final int m() {
            return this.f30878h;
        }

        public final long n() {
            return this.f30874d;
        }

        public final int o() {
            return this.f30875e;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean p(@qd.l n1<?> n1Var, @qd.l androidx.compose.runtime.snapshots.m mVar) {
            boolean z10;
            boolean z11;
            synchronized (androidx.compose.runtime.snapshots.a0.O()) {
                z10 = true;
                if (this.f30874d == mVar.p()) {
                    z11 = this.f30875e != mVar.q();
                }
            }
            if (this.f30877g == f30873k || (z11 && this.f30878h != q(n1Var, mVar))) {
                z10 = false;
            }
            if (!z10 || !z11) {
                return z10;
            }
            synchronized (androidx.compose.runtime.snapshots.a0.O()) {
                this.f30874d = mVar.p();
                this.f30875e = mVar.q();
                Unit unit = Unit.f107790a;
            }
            return z10;
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x00d7 A[PHI: r11
          0x00d7: PHI (r11v14 int) = (r11v13 int), (r11v15 int) binds: [B:30:0x00a8, B:40:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int q(@qd.l n1<?> n1Var, @qd.l androidx.compose.runtime.snapshots.m mVar) {
            androidx.collection.x2<androidx.compose.runtime.snapshots.c1> x2Var;
            int iIdentityHashCode;
            long[] jArr;
            int i10;
            Object[] objArr;
            int[] iArr;
            long[] jArr2;
            int i11;
            Object[] objArr2;
            int[] iArr2;
            int i12;
            androidx.compose.runtime.snapshots.e1 e1VarK;
            synchronized (androidx.compose.runtime.snapshots.a0.O()) {
                x2Var = this.f30876f;
            }
            int i13 = 7;
            if (!x2Var.y()) {
                return 7;
            }
            androidx.compose.runtime.collection.d<o1> dVarB = u8.b();
            Object[] objArr3 = dVarB.f29587a;
            int iJ = dVarB.J();
            for (int i14 = 0; i14 < iJ; i14++) {
                ((o1) objArr3[i14]).b(n1Var);
            }
            try {
                Object[] objArr4 = x2Var.f6282b;
                int[] iArr3 = x2Var.f6283c;
                long[] jArr3 = x2Var.f6281a;
                int length = jArr3.length - 2;
                if (length >= 0) {
                    iIdentityHashCode = 7;
                    int i15 = 0;
                    while (true) {
                        long j10 = jArr3[i15];
                        if ((((~j10) << i13) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8;
                            int i17 = 8 - ((~(i15 - length)) >>> 31);
                            i10 = i13;
                            int i18 = 0;
                            while (i18 < i17) {
                                if ((j10 & 255) < 128) {
                                    int i19 = (i15 << 3) + i18;
                                    Object obj = objArr4[i19];
                                    int i20 = iArr3[i19];
                                    int i21 = i16;
                                    androidx.compose.runtime.snapshots.c1 c1Var = (androidx.compose.runtime.snapshots.c1) obj;
                                    if (i20 != 1) {
                                        jArr2 = jArr3;
                                        i11 = i18;
                                        objArr2 = objArr4;
                                        iArr2 = iArr3;
                                    } else {
                                        if (c1Var instanceof m1) {
                                            a<?> aVarA0 = ((m1) c1Var).a0(mVar);
                                            androidx.collection.x2<androidx.compose.runtime.snapshots.c1> x2Var2 = aVarA0.f30876f;
                                            Object[] objArr5 = x2Var2.f6282b;
                                            long[] jArr4 = x2Var2.f6281a;
                                            int length2 = jArr4.length - 2;
                                            jArr2 = jArr3;
                                            i11 = i18;
                                            objArr2 = objArr4;
                                            if (length2 >= 0) {
                                                int i22 = 0;
                                                while (true) {
                                                    long j11 = jArr4[i22];
                                                    iArr2 = iArr3;
                                                    long[] jArr5 = jArr4;
                                                    if ((((~j11) << i10) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i23 = 8 - ((~(i22 - length2)) >>> 31);
                                                        for (int i24 = 0; i24 < i23; i24++) {
                                                            if ((j11 & 255) < 128) {
                                                                iIdentityHashCode = (iIdentityHashCode * 31) + System.identityHashCode((androidx.compose.runtime.snapshots.c1) objArr5[(i22 << 3) + i24]);
                                                            }
                                                            j11 >>= i21;
                                                        }
                                                        if (i23 != i21) {
                                                            break;
                                                        }
                                                        if (i22 == length2) {
                                                            break;
                                                        }
                                                        i22++;
                                                        iArr3 = iArr2;
                                                        jArr4 = jArr5;
                                                        i21 = 8;
                                                    }
                                                }
                                            } else {
                                                iArr2 = iArr3;
                                            }
                                            e1VarK = aVarA0;
                                        } else {
                                            jArr2 = jArr3;
                                            i11 = i18;
                                            objArr2 = objArr4;
                                            iArr2 = iArr3;
                                            e1VarK = androidx.compose.runtime.snapshots.a0.K(c1Var.M(), mVar);
                                        }
                                        iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(e1VarK)) * 31) + Long.hashCode(e1VarK.h());
                                    }
                                    i12 = 8;
                                } else {
                                    jArr2 = jArr3;
                                    i11 = i18;
                                    objArr2 = objArr4;
                                    iArr2 = iArr3;
                                    i12 = i16;
                                }
                                j10 >>= i12;
                                i16 = i12;
                                jArr3 = jArr2;
                                objArr4 = objArr2;
                                iArr3 = iArr2;
                                i18 = i11 + 1;
                            }
                            jArr = jArr3;
                            objArr = objArr4;
                            iArr = iArr3;
                            if (i17 != i16) {
                                break;
                            }
                        } else {
                            jArr = jArr3;
                            i10 = i13;
                            objArr = objArr4;
                            iArr = iArr3;
                        }
                        if (i15 == length) {
                            i13 = iIdentityHashCode;
                            break;
                        }
                        i15++;
                        i13 = i10;
                        jArr3 = jArr;
                        objArr4 = objArr;
                        iArr3 = iArr;
                    }
                }
                iIdentityHashCode = i13;
                Unit unit = Unit.f107790a;
                Object[] objArr6 = dVarB.f29587a;
                int iJ2 = dVarB.J();
                for (int i25 = 0; i25 < iJ2; i25++) {
                    ((o1) objArr6[i25]).a(n1Var);
                }
                return iIdentityHashCode;
            } catch (Throwable th) {
                Object[] objArr7 = dVarB.f29587a;
                int iJ3 = dVarB.J();
                for (int i26 = 0; i26 < iJ3; i26++) {
                    ((o1) objArr7[i26]).a(n1Var);
                }
                throw th;
            }
        }

        public void r(@qd.l androidx.collection.x2<androidx.compose.runtime.snapshots.c1> x2Var) {
            this.f30876f = x2Var;
        }

        public final void s(@qd.m Object obj) {
            this.f30877g = obj;
        }

        public final void t(int i10) {
            this.f30878h = i10;
        }

        public final void u(long j10) {
            this.f30874d = j10;
        }

        public final void v(int i10) {
            this.f30875e = i10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m1(@qd.l Function0<? extends T> function0, @qd.m r8<T> r8Var) {
        this.f30868c = function0;
        this.f30869d = r8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final a<T> b0(a<T> aVar, androidx.compose.runtime.snapshots.m mVar, boolean z10, Function0<? extends T> function0) {
        m.a aVar2;
        r8<T> r8Var;
        int i10;
        a<T> aVar3 = aVar;
        int i11 = 0;
        if (!aVar3.p(this, mVar)) {
            final androidx.collection.m2 m2Var = new androidx.collection.m2(0, 1, null);
            final androidx.compose.runtime.internal.m0 m0Var = (androidx.compose.runtime.internal.m0) u8.f31474a.a();
            if (m0Var == null) {
                m0Var = new androidx.compose.runtime.internal.m0(0);
                u8.f31474a.b(m0Var);
            }
            final int iA = m0Var.a();
            androidx.compose.runtime.collection.d<o1> dVarB = u8.b();
            Object[] objArr = dVarB.f29587a;
            int iJ = dVarB.J();
            for (int i12 = 0; i12 < iJ; i12++) {
                ((o1) objArr[i12]).b(this);
            }
            try {
                m0Var.b(iA + 1);
                Object objO = androidx.compose.runtime.snapshots.m.f31262e.o(new Function1() { // from class: androidx.compose.runtime.l1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return m1.d0(this.f30839a, m0Var, m2Var, iA, obj);
                    }
                }, null, function0);
                m0Var.b(iA);
                Object[] objArr2 = dVarB.f29587a;
                int iJ2 = dVarB.J();
                for (int i13 = 0; i13 < iJ2; i13++) {
                    ((o1) objArr2[i13]).a(this);
                }
                synchronized (androidx.compose.runtime.snapshots.a0.O()) {
                    try {
                        aVar2 = androidx.compose.runtime.snapshots.m.f31262e;
                        aVar2.getClass();
                        androidx.compose.runtime.snapshots.m mVarL = androidx.compose.runtime.snapshots.a0.L();
                        Object objL = aVar3.l();
                        a.f30871i.getClass();
                        if (objL == a.f30873k || (r8Var = this.f30869d) == null || !r8Var.b((T) objO, (T) aVar3.l())) {
                            aVar3 = (a) androidx.compose.runtime.snapshots.a0.Y(this.f30870e, this, mVarL);
                            aVar3.r(m2Var);
                            aVar3.t(aVar3.q(this, mVarL));
                            aVar3.s(objO);
                        } else {
                            aVar3.r(m2Var);
                            aVar3.t(aVar3.q(this, mVarL));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                androidx.compose.runtime.internal.m0 m0Var2 = (androidx.compose.runtime.internal.m0) u8.f31474a.a();
                if (m0Var2 == null || m0Var2.a() != 0) {
                    return aVar3;
                }
                aVar2.n();
                synchronized (androidx.compose.runtime.snapshots.a0.O()) {
                    androidx.compose.runtime.snapshots.m mVarL2 = androidx.compose.runtime.snapshots.a0.L();
                    aVar3.u(mVarL2.p());
                    aVar3.v(mVarL2.q());
                    Unit unit = Unit.f107790a;
                }
                return aVar3;
            } catch (Throwable th2) {
                Object[] objArr3 = dVarB.f29587a;
                int iJ3 = dVarB.J();
                for (int i14 = 0; i14 < iJ3; i14++) {
                    ((o1) objArr3[i14]).a(this);
                }
                throw th2;
            }
        }
        if (z10) {
            androidx.compose.runtime.collection.d<o1> dVarB2 = u8.b();
            Object[] objArr4 = dVarB2.f29587a;
            int iJ4 = dVarB2.J();
            for (int i15 = 0; i15 < iJ4; i15++) {
                ((o1) objArr4[i15]).b(this);
            }
            try {
                androidx.collection.x2<androidx.compose.runtime.snapshots.c1> x2VarA = aVar3.a();
                androidx.compose.runtime.internal.m0 m0Var3 = (androidx.compose.runtime.internal.m0) u8.f31474a.a();
                if (m0Var3 == null) {
                    m0Var3 = new androidx.compose.runtime.internal.m0(0);
                    u8.f31474a.b(m0Var3);
                }
                int iA2 = m0Var3.a();
                Object[] objArr5 = x2VarA.f6282b;
                int[] iArr = x2VarA.f6283c;
                long[] jArr = x2VarA.f6281a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i16 = 0;
                    while (true) {
                        long j10 = jArr[i16];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i17 = 8;
                            int i18 = 8 - ((~(i16 - length)) >>> 31);
                            while (i11 < i18) {
                                if ((j10 & 255) < 128) {
                                    int i19 = (i16 << 3) + i11;
                                    i10 = i17;
                                    androidx.compose.runtime.snapshots.c1 c1Var = (androidx.compose.runtime.snapshots.c1) objArr5[i19];
                                    m0Var3.b(iA2 + iArr[i19]);
                                    Function1<Object, Unit> function1L = mVar.l();
                                    if (function1L != null) {
                                        function1L.invoke(c1Var);
                                    }
                                } else {
                                    i10 = i17;
                                }
                                j10 >>= i10;
                                i11++;
                                i17 = i10;
                            }
                            if (i18 != i17) {
                                break;
                            }
                            if (i16 == length) {
                                break;
                            }
                            i16++;
                            i11 = 0;
                        }
                    }
                }
                m0Var3.b(iA2);
                Unit unit2 = Unit.f107790a;
                Object[] objArr6 = dVarB2.f29587a;
                int iJ5 = dVarB2.J();
                for (int i20 = 0; i20 < iJ5; i20++) {
                    ((o1) objArr6[i20]).a(this);
                }
            } catch (Throwable th3) {
                Object[] objArr7 = dVarB2.f29587a;
                int iJ6 = dVarB2.J();
                for (int i21 = 0; i21 < iJ6; i21++) {
                    ((o1) objArr7[i21]).a(this);
                }
                throw th3;
            }
        }
        return aVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(m1 m1Var, androidx.compose.runtime.internal.m0 m0Var, androidx.collection.m2 m2Var, int i10, Object obj) {
        if (obj == m1Var) {
            throw new IllegalStateException("A derived state calculation cannot read itself");
        }
        if (obj instanceof androidx.compose.runtime.snapshots.c1) {
            m2Var.l0(obj, Math.min(m0Var.a() - i10, m2Var.r(obj, Integer.MAX_VALUE)));
        }
        return Unit.f107790a;
    }

    private final String e0() {
        a aVar = (a) androidx.compose.runtime.snapshots.a0.J(this.f30870e);
        androidx.compose.runtime.snapshots.m.f31262e.getClass();
        return aVar.p(this, androidx.compose.runtime.snapshots.a0.L()) ? String.valueOf(aVar.l()) : "<Not calculated>";
    }

    public static /* synthetic */ void g0() {
    }

    @Override // androidx.compose.runtime.snapshots.c1
    @qd.l
    public androidx.compose.runtime.snapshots.e1 M() {
        return this.f30870e;
    }

    @Override // androidx.compose.runtime.n1
    @qd.l
    public n1.a<T> W() {
        androidx.compose.runtime.snapshots.m.f31262e.getClass();
        androidx.compose.runtime.snapshots.m mVarL = androidx.compose.runtime.snapshots.a0.L();
        return b0((a) androidx.compose.runtime.snapshots.a0.K(this.f30870e, mVarL), mVarL, false, this.f30868c);
    }

    @qd.l
    public final a<?> a0(@qd.l androidx.compose.runtime.snapshots.m mVar) {
        return b0((a) androidx.compose.runtime.snapshots.a0.K(this.f30870e, mVar), mVar, false, this.f30868c);
    }

    @Override // androidx.compose.runtime.snapshots.c1
    public void c(@qd.l androidx.compose.runtime.snapshots.e1 e1Var) {
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f30870e = (a) e1Var;
    }

    @qd.m
    @JvmName(name = "getDebuggerDisplayValue")
    public final T f0() {
        a aVar = (a) androidx.compose.runtime.snapshots.a0.J(this.f30870e);
        androidx.compose.runtime.snapshots.m.f31262e.getClass();
        if (aVar.p(this, androidx.compose.runtime.snapshots.a0.L())) {
            return (T) aVar.l();
        }
        return null;
    }

    @Override // androidx.compose.runtime.n1
    @qd.m
    public r8<T> g() {
        return this.f30869d;
    }

    @Override // androidx.compose.runtime.d9
    public T getValue() {
        androidx.compose.runtime.snapshots.m.f31262e.getClass();
        Function1<Object, Unit> function1L = androidx.compose.runtime.snapshots.a0.L().l();
        if (function1L != null) {
            function1L.invoke(this);
        }
        androidx.compose.runtime.snapshots.m mVarL = androidx.compose.runtime.snapshots.a0.L();
        return (T) b0((a) androidx.compose.runtime.snapshots.a0.K(this.f30870e, mVarL), mVarL, true, this.f30868c).l();
    }

    @qd.l
    public String toString() {
        return "DerivedState(value=" + e0() + ")@" + hashCode();
    }
}