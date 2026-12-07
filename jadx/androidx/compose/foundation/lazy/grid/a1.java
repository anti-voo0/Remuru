package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.p1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridMeasuredLineProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJ;\u0010#\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\"\u001a\u00020\u0006H&¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010)R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0011\u0010-\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b(\u0010,¨\u0006."}, d2 = {"Landroidx/compose/foundation/lazy/grid/a1;", "", "", "isVertical", "Landroidx/compose/foundation/lazy/grid/l1;", "slots", "", "gridItemsCount", "spaceBetweenLines", "Landroidx/compose/foundation/lazy/grid/y0;", "measuredItemProvider", "Landroidx/compose/foundation/lazy/grid/p1;", "spanLayoutProvider", "<init>", "(ZLandroidx/compose/foundation/lazy/grid/l1;IILandroidx/compose/foundation/lazy/grid/y0;Landroidx/compose/foundation/lazy/grid/p1;)V", "startSlot", "span", "Landroidx/compose/ui/unit/c;", "a", "(II)J", "index", "f", "(I)I", "lineIndex", "Landroidx/compose/foundation/lazy/grid/z0;", "c", "(I)Landroidx/compose/foundation/lazy/grid/z0;", "e", "", "Landroidx/compose/foundation/lazy/grid/w0;", "items", "", "Landroidx/compose/foundation/lazy/grid/c;", "spans", "mainAxisSpacing", "b", "(I[Landroidx/compose/foundation/lazy/grid/w0;Ljava/util/List;I)Landroidx/compose/foundation/lazy/grid/z0;", "Z", "Landroidx/compose/foundation/lazy/grid/l1;", "I", "d", "Landroidx/compose/foundation/lazy/grid/y0;", "Landroidx/compose/foundation/lazy/grid/p1;", "Landroidx/compose/foundation/lazy/layout/w0;", "()Landroidx/compose/foundation/lazy/layout/w0;", "keyIndexMap", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyGridMeasuredLineProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredLineProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public abstract class a1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f10873g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f10874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final l1 f10875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final y0 f10878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final p1 f10879f;

    public a1(boolean z10, @qd.l l1 l1Var, int i10, int i11, @qd.l y0 y0Var, @qd.l p1 p1Var) {
        this.f10874a = z10;
        this.f10875b = l1Var;
        this.f10876c = i10;
        this.f10877d = i11;
        this.f10878e = y0Var;
        this.f10879f = p1Var;
    }

    public final long a(int i10, int i11) {
        int i12;
        if (i11 == 1) {
            i12 = this.f10875b.b()[i10];
        } else {
            int i13 = (i11 + i10) - 1;
            i12 = (this.f10875b.a()[i13] + this.f10875b.b()[i13]) - this.f10875b.a()[i10];
        }
        if (i12 < 0) {
            i12 = 0;
        }
        return this.f10874a ? androidx.compose.ui.unit.c.f37204b.e(i12) : androidx.compose.ui.unit.c.f37204b.d(i12);
    }

    @qd.l
    public abstract z0 b(int i10, @qd.l w0[] w0VarArr, @qd.l List<c> list, int i11);

    @qd.l
    public final z0 c(int i10) {
        p1.c cVarD = this.f10879f.d(i10);
        int size = cVarD.b().size();
        int i11 = (size == 0 || cVarD.a() + size == this.f10876c) ? 0 : this.f10877d;
        w0[] w0VarArr = new w0[size];
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            int iH = (int) cVarD.b().get(i13).h();
            w0 w0VarE = this.f10878e.e(cVarD.a() + i13, a(i12, iH), i12, iH, i11);
            i12 += iH;
            Unit unit = Unit.f107790a;
            w0VarArr[i13] = w0VarE;
        }
        return b(i10, w0VarArr, cVarD.b(), i11);
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.w0 d() {
        return this.f10878e.g();
    }

    @qd.l
    public final z0 e(int i10) {
        return c(i10);
    }

    public final int f(int i10) {
        p1 p1Var = this.f10879f;
        return p1Var.k(i10, p1Var.g());
    }
}