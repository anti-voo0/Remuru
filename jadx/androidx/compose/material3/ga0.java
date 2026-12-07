package androidx.compose.material3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R$\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\rR\u0011\u0010\u001d\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000bR\u0011\u0010\u001f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000b¨\u0006!"}, d2 = {"Landroidx/compose/material3/ga0;", "", "", "initialHeightOffsetLimit", "initialHeightOffset", "initialContentOffset", "<init>", "(FFF)V", "a", "F", "i", "()F", "m", "(F)V", "heightOffsetLimit", "<set-?>", "b", "Landroidx/compose/runtime/b5;", "g", "k", "contentOffset", "Landroidx/compose/runtime/b5;", "c", "_heightOffset", "newOffset", "h", "l", "heightOffset", "f", "collapsedFraction", "j", "overlappedFraction", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,3517:1\n81#2:3518\n114#2,2:3519\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarState\n*L\n1912#1:3518\n1912#1:3519,2\n*E\n"})
public final class ga0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f22196e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f22198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f22199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.b5 f22200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f22195d = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<ga0, ?> f22197f = androidx.compose.runtime.saveable.b.b(new ea0(), new fa0());

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/material3/ga0$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/ga0;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<ga0, ?> a() {
            return ga0.f22197f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public ga0(float f10, float f11, float f12) {
        this.f22198a = f10;
        this.f22199b = androidx.compose.runtime.a6.b(f12);
        this.f22200c = androidx.compose.runtime.a6.b(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(androidx.compose.runtime.saveable.h0 h0Var, ga0 ga0Var) {
        return CollectionsKt.Q(Float.valueOf(ga0Var.f22198a), Float.valueOf(ga0Var.f22200c.d()), Float.valueOf(ga0Var.f22199b.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ga0 d(List list) {
        return new ga0(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue());
    }

    public final float f() {
        if (this.f22198a == 0.0f) {
            return 0.0f;
        }
        return this.f22200c.d() / this.f22198a;
    }

    public final float g() {
        return this.f22199b.d();
    }

    public final float h() {
        return this.f22200c.d();
    }

    public final float i() {
        return this.f22198a;
    }

    public final float j() {
        float f10 = this.f22198a;
        if (f10 == 0.0f) {
            return 0.0f;
        }
        return 1 - (RangesKt.H(f10 - this.f22199b.d(), this.f22198a, 0.0f) / this.f22198a);
    }

    public final void k(float f10) {
        this.f22199b.A(f10);
    }

    public final void l(float f10) {
        this.f22200c.A(RangesKt.H(f10, this.f22198a, 0.0f));
    }

    public final void m(float f10) {
        this.f22198a = f10;
    }
}