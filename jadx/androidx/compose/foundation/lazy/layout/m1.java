package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.j1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutMeasuredItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/layout/m1;", "Landroidx/compose/foundation/lazy/layout/j1;", "T", "", "<init>", "()V", "", "index", "lane", "span", "Landroidx/compose/ui/unit/c;", "constraints", "a", "(IIIJ)Landroidx/compose/foundation/lazy/layout/j1;", "Landroidx/compose/foundation/lazy/layout/g1;", "", "Landroidx/compose/ui/layout/t2;", "b", "(Landroidx/compose/foundation/lazy/layout/g1;IJ)Ljava/util/List;", "Landroidx/collection/a2;", "Landroidx/collection/a2;", "placeablesCache", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyLayoutMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutMeasuredItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItemProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
public abstract class m1<T extends j1> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f11561b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<List<androidx.compose.ui.layout.t2>> f11562a = androidx.collection.r0.j();

    @qd.l
    public abstract T a(int i10, int i11, int i12, long j10);

    @qd.l
    public final List<androidx.compose.ui.layout.t2> b(@qd.l g1 g1Var, int i10, long j10) {
        List<androidx.compose.ui.layout.t2> list = (List) this.f11562a.n(i10);
        if (list != null) {
            return list;
        }
        List<androidx.compose.ui.layout.e1> listNa = g1Var.Na(i10);
        int size = listNa.size();
        ArrayList arrayList = new ArrayList(size);
        int iA = 0;
        while (iA < size) {
            iA = h1.a(listNa.get(iA), j10, arrayList, iA, 1);
        }
        this.f11562a.j0(i10, arrayList);
        return arrayList;
    }
}