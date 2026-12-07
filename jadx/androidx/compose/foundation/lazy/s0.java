package androidx.compose.foundation.lazy;

import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyListMeasuredItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0017\u0010%\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b#\u0010$R\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010-\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Landroidx/compose/foundation/lazy/s0;", "Landroidx/compose/foundation/lazy/layout/m1;", "Landroidx/compose/foundation/lazy/q0;", "Landroidx/compose/ui/unit/c;", "constraints", "", "isVertical", "Landroidx/compose/foundation/lazy/y;", "itemProvider", "Landroidx/compose/foundation/lazy/layout/g1;", "measureScope", "<init>", "(JZLandroidx/compose/foundation/lazy/y;Landroidx/compose/foundation/lazy/layout/g1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "index", "lane", "span", "d", "(IIIJ)Landroidx/compose/foundation/lazy/q0;", "e", "(IJ)Landroidx/compose/foundation/lazy/q0;", "", "j", "(I)V", "", "key", "contentType", "", "Landroidx/compose/ui/layout/t2;", "placeables", "c", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/q0;", "Landroidx/compose/foundation/lazy/y;", "Landroidx/compose/foundation/lazy/layout/g1;", "J", "g", "()J", "childConstraints", "Landroidx/compose/foundation/lazy/layout/w0;", "i", "()Landroidx/compose/foundation/lazy/layout/w0;", "keyIndexMap", "Landroidx/collection/m0;", "h", "()Landroidx/collection/m0;", "headerIndexes", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class s0 extends androidx.compose.foundation.lazy.layout.m1<q0> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f11850f = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final y f11851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.g1 f11852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f11853e;

    public /* synthetic */ s0(long j10, boolean z10, y yVar, androidx.compose.foundation.lazy.layout.g1 g1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, z10, yVar, g1Var);
    }

    public static /* synthetic */ q0 f(s0 s0Var, int i10, long j10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAndMeasure-0kLqBqw");
        }
        if ((i11 & 2) != 0) {
            j10 = s0Var.f11853e;
        }
        return s0Var.e(i10, j10);
    }

    @qd.l
    public abstract q0 c(int i10, @qd.l Object obj, @qd.m Object obj2, @qd.l List<? extends t2> list, long j10);

    @Override // androidx.compose.foundation.lazy.layout.m1
    @qd.l
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public q0 a(int i10, int i11, int i12, long j10) {
        return e(i10, j10);
    }

    @qd.l
    public final q0 e(int i10, long j10) {
        return c(i10, this.f11851c.g0(i10), this.f11851c.i0(i10), b(this.f11852d, i10, j10), j10);
    }

    public final long g() {
        return this.f11853e;
    }

    @qd.l
    public final androidx.collection.m0 h() {
        return this.f11851c.c();
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.w0 i() {
        return this.f11851c.b();
    }

    public final void j(int i10) {
        if (i10 < 0 || i10 >= this.f11851c.a()) {
            return;
        }
        this.f11852d.Na(i10);
    }

    private s0(long j10, boolean z10, y yVar, androidx.compose.foundation.lazy.layout.g1 g1Var) {
        this.f11851c = yVar;
        this.f11852d = g1Var;
        this.f11853e = androidx.compose.ui.unit.d.b(0, z10 ? androidx.compose.ui.unit.c.p(j10) : Integer.MAX_VALUE, 0, z10 ? Integer.MAX_VALUE : androidx.compose.ui.unit.c.o(j10), 5, null);
    }
}