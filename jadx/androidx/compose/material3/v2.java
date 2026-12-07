package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R+\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\nR$\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u000f\u0010\rR\u0014\u0010\u0019\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u001a"}, d2 = {"Landroidx/compose/material3/v2;", "Landroidx/compose/material3/u2;", "", "initialHeightOffsetLimit", "initialHeightOffset", "initialContentOffset", "<init>", "(FFF)V", "<set-?>", "b", "Landroidx/compose/runtime/b5;", "()F", "g", "(F)V", "heightOffsetLimit", "c", "e", "f", "contentOffset", "Landroidx/compose/runtime/b5;", "d", "_heightOffset", "newOffset", "heightOffset", "a", "collapsedFraction", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/BottomAppBarStateImpl\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,3517:1\n81#2:3518\n114#2,2:3519\n81#2:3521\n114#2,2:3522\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/BottomAppBarStateImpl\n*L\n2325#1:3518\n2325#1:3519,2\n2334#1:3521\n2334#1:3522,2\n*E\n"})
final class v2 implements u2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f28073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f28074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.b5 f28075d;

    public v2(float f10, float f11, float f12) {
        this.f28073b = androidx.compose.runtime.a6.b(f10);
        this.f28074c = androidx.compose.runtime.a6.b(f12);
        this.f28075d = androidx.compose.runtime.a6.b(f11);
    }

    @Override // androidx.compose.material3.u2
    public float a() {
        if (this.f28073b.d() == 0.0f) {
            return 0.0f;
        }
        return this.f28075d.d() / this.f28073b.d();
    }

    @Override // androidx.compose.material3.u2
    public float b() {
        return this.f28073b.d();
    }

    @Override // androidx.compose.material3.u2
    public void c(float f10) {
        this.f28075d.A(RangesKt.H(f10, this.f28073b.d(), 0.0f));
    }

    @Override // androidx.compose.material3.u2
    public float d() {
        return this.f28075d.d();
    }

    @Override // androidx.compose.material3.u2
    public float e() {
        return this.f28074c.d();
    }

    @Override // androidx.compose.material3.u2
    public void f(float f10) {
        this.f28074c.A(f10);
    }

    @Override // androidx.compose.material3.u2
    public void g(float f10) {
        this.f28073b.A(f10);
    }
}