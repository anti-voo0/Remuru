package androidx.compose.ui.platform;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LifecycleRetainedValuesStoreOwner.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0007\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u0003R \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/u2;", "Landroidx/lifecycle/g2;", "<init>", "()V", "", "viewId", "Landroidx/compose/ui/platform/u2$b;", "b", "(I)Landroidx/compose/ui/platform/u2$b;", "", "onCleared", "Landroidx/collection/a2;", "Landroidx/collection/n2;", "a", "Landroidx/collection/a2;", "scopes", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLifecycleRetainedValuesStoreOwner.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleRetainedValuesStoreOwner.android.kt\nandroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner\n+ 2 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n+ 5 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,135:1\n679#2:136\n1#3:137\n1#3:147\n215#4,2:138\n287#4,6:140\n217#4:146\n287#4,6:165\n382#5,4:148\n354#5,6:152\n364#5,3:159\n367#5,2:163\n370#5,6:171\n386#5:177\n1399#6:158\n1270#6:162\n*S KotlinDebug\n*F\n+ 1 LifecycleRetainedValuesStoreOwner.android.kt\nandroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner\n*L\n32#1:136\n32#1:137\n34#1:138,2\n34#1:140,6\n34#1:146\n42#1:165,6\n42#1:148,4\n42#1:152,6\n42#1:159,3\n42#1:163,2\n42#1:171,6\n42#1:177\n42#1:158\n42#1:162\n*E\n"})
public final class u2 extends androidx.lifecycle.g2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35693b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<androidx.collection.n2<b>> f35694a = androidx.collection.r0.j();

    /* JADX INFO: compiled from: LifecycleRetainedValuesStoreOwner.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/u2$a;", "", "Lkotlin/Function0;", "", "action", "Landroidx/compose/runtime/m;", "j", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        @qd.l
        androidx.compose.runtime.m j(@qd.l Function0<Unit> function0);
    }

    /* JADX INFO: compiled from: LifecycleRetainedValuesStoreOwner.android.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010!\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\n\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/ui/platform/u2$b;", "", "<init>", "()V", "", "h", "Landroidx/compose/ui/platform/u2$a;", "frameEndScheduler", "i", "(Landroidx/compose/ui/platform/u2$a;)V", "d", "e", "Landroidx/compose/ui/platform/t2;", "a", "Landroidx/compose/ui/platform/t2;", "_retainedValuesStore", "Landroidx/compose/runtime/retain/z;", "b", "Landroidx/compose/runtime/retain/z;", "()Landroidx/compose/runtime/retain/z;", "retainedValuesStore", "", "c", "Z", "()Z", "g", "(Z)V", "isInUse", "Landroidx/compose/runtime/m;", "value", "Landroidx/compose/runtime/m;", "f", "(Landroidx/compose/runtime/m;)V", "endRetainCancellationHandle", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f35695e = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final t2 f35696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.retain.z f35697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f35698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private androidx.compose.runtime.m f35699d;

        /* JADX INFO: compiled from: LifecycleRetainedValuesStoreOwner.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            public final void d() {
                b.this.f35696a.f();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b() {
            t2 t2Var = new t2(null, 1, 0 == true ? 1 : 0);
            this.f35696a = t2Var;
            this.f35697b = t2Var;
        }

        private final void f(androidx.compose.runtime.m mVar) {
            androidx.compose.runtime.m mVar2 = this.f35699d;
            if (mVar2 != null) {
                mVar2.cancel();
            }
            this.f35699d = mVar;
        }

        @qd.l
        public final androidx.compose.runtime.retain.z b() {
            return this.f35697b;
        }

        public final boolean c() {
            return this.f35698c;
        }

        public final void d() {
            f(null);
            this.f35696a.e();
        }

        public final void e() {
            this.f35698c = false;
        }

        public final void g(boolean z10) {
            this.f35698c = z10;
        }

        public final void h() {
            if (this.f35696a.h()) {
                f(null);
            } else {
                this.f35696a.i();
            }
        }

        public final void i(@qd.l a aVar) {
            androidx.compose.runtime.m mVarJ;
            if (this.f35696a.h()) {
                try {
                    mVarJ = aVar.j(new a());
                } catch (CancellationException unused) {
                    this.f35696a.f();
                    mVarJ = null;
                }
                f(mVarJ);
            }
        }
    }

    @qd.l
    public final b b(int i10) {
        androidx.collection.a2<androidx.collection.n2<b>> a2Var = this.f35694a;
        Object objN = a2Var.n(i10);
        Object obj = null;
        if (objN == null) {
            objN = new androidx.collection.n2(1, null);
            a2Var.j0(i10, objN);
        }
        androidx.collection.n2 n2Var = (androidx.collection.n2) objN;
        Object[] objArr = n2Var.f6297a;
        int i11 = n2Var.f6298b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            Object obj2 = objArr[i12];
            if (!((b) obj2).c()) {
                obj = obj2;
                break;
            }
            i12++;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            bVar = new b();
            n2Var.a0(bVar);
        }
        bVar.g(true);
        return bVar;
    }

    @Override // androidx.lifecycle.g2
    protected void onCleared() {
        androidx.collection.a2<androidx.collection.n2<b>> a2Var = this.f35694a;
        int[] iArr = a2Var.f6156b;
        Object[] objArr = a2Var.f6157c;
        long[] jArr = a2Var.f6155a;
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
                        int i14 = iArr[i13];
                        androidx.collection.n2 n2Var = (androidx.collection.n2) objArr[i13];
                        Object[] objArr2 = n2Var.f6297a;
                        int i15 = n2Var.f6298b;
                        for (int i16 = 0; i16 < i15; i16++) {
                            ((b) objArr2[i16]).d();
                        }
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
}