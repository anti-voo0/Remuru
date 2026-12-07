package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridMeasuredItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J_\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0011\u0010$\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010(\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/foundation/lazy/grid/y0;", "Landroidx/compose/foundation/lazy/layout/m1;", "Landroidx/compose/foundation/lazy/grid/w0;", "Landroidx/compose/foundation/lazy/grid/z;", "itemProvider", "Landroidx/compose/foundation/lazy/layout/g1;", "measureScope", "", "defaultMainAxisSpacing", "<init>", "(Landroidx/compose/foundation/lazy/grid/z;Landroidx/compose/foundation/lazy/layout/g1;I)V", "index", "lane", "span", "Landroidx/compose/ui/unit/c;", "constraints", "d", "(IIIJ)Landroidx/compose/foundation/lazy/grid/w0;", "mainAxisSpacing", "e", "(IJIII)Landroidx/compose/foundation/lazy/grid/w0;", "", "key", "contentType", "crossAxisSize", "", "Landroidx/compose/ui/layout/t2;", "placeables", "c", "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Landroidx/compose/foundation/lazy/grid/w0;", "Landroidx/compose/foundation/lazy/grid/z;", "Landroidx/compose/foundation/lazy/layout/g1;", "I", "Landroidx/compose/foundation/lazy/layout/w0;", "g", "()Landroidx/compose/foundation/lazy/layout/w0;", "keyIndexMap", "Landroidx/collection/m0;", "f", "()Landroidx/collection/m0;", "headerIndices", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyGridMeasuredItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,105:1\n97#2,4:106\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasuredItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider\n*L\n67#1:106,4\n*E\n"})
public abstract class y0 extends androidx.compose.foundation.lazy.layout.m1<w0> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f11176f = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final z f11177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.g1 f11178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f11179e;

    public y0(@qd.l z zVar, @qd.l androidx.compose.foundation.lazy.layout.g1 g1Var, int i10) {
        this.f11177c = zVar;
        this.f11178d = g1Var;
        this.f11179e = i10;
    }

    @qd.l
    public abstract w0 c(int i10, @qd.l Object obj, @qd.m Object obj2, int i11, int i12, @qd.l List<? extends t2> list, long j10, int i13, int i14);

    @Override // androidx.compose.foundation.lazy.layout.m1
    @qd.l
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public w0 a(int i10, int i11, int i12, long j10) {
        return e(i10, j10, i11, i12, this.f11179e);
    }

    @qd.l
    public final w0 e(int i10, long j10, int i11, int i12, int i13) {
        int iQ;
        Object objG0 = this.f11177c.g0(i10);
        Object objI0 = this.f11177c.i0(i10);
        List<t2> listB = b(this.f11178d, i10, j10);
        if (androidx.compose.ui.unit.c.n(j10)) {
            iQ = androidx.compose.ui.unit.c.r(j10);
        } else {
            if (!androidx.compose.ui.unit.c.l(j10)) {
                androidx.compose.foundation.internal.g.g("does not have fixed height");
            }
            iQ = androidx.compose.ui.unit.c.q(j10);
        }
        return c(i10, objG0, objI0, iQ, i13, listB, j10, i11, i12);
    }

    @qd.l
    public final androidx.collection.m0 f() {
        return this.f11177c.c();
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.w0 g() {
        return this.f11177c.b();
    }
}