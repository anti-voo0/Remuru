package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridCells.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0003\t\u0007\nJ#\u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/e1;", "", "Landroidx/compose/ui/unit/e;", "", "availableSize", "spacing", "", "a", "(Landroidx/compose/ui/unit/e;II)[I", "b", "c", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface e1 {

    /* JADX INFO: compiled from: LazyStaggeredGridCells.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/e1$a;", "Landroidx/compose/foundation/lazy/staggeredgrid/e1;", "Landroidx/compose/ui/unit/i;", "minSize", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "", "availableSize", "spacing", "", "a", "(Landroidx/compose/ui/unit/e;II)[I", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridCells.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridCells.kt\nandroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells$Adaptive\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,155:1\n118#2:156\n97#3,4:157\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridCells.kt\nandroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells$Adaptive\n*L\n88#1:156\n88#1:157,4\n*E\n"})
    public static final class a implements e1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f11959b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f11960a;

        public /* synthetic */ a(float f10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10);
        }

        @Override // androidx.compose.foundation.lazy.staggeredgrid.e1
        @qd.l
        public int[] a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11) {
            return d.a(i10, Math.max((i10 + i11) / (eVar.f8(this.f11960a) + i11), 1), i11);
        }

        public boolean equals(@qd.m Object obj) {
            return (obj instanceof a) && androidx.compose.ui.unit.i.l(this.f11960a, ((a) obj).f11960a);
        }

        public int hashCode() {
            return Float.hashCode(this.f11960a);
        }

        private a(float f10) {
            this.f11960a = f10;
            if (androidx.compose.ui.unit.i.f(f10, (float) 0) > 0) {
                return;
            }
            androidx.compose.foundation.internal.g.g("invalid minSize");
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridCells.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/e1$b;", "Landroidx/compose/foundation/lazy/staggeredgrid/e1;", "", "count", "<init>", "(I)V", "Landroidx/compose/ui/unit/e;", "availableSize", "spacing", "", "a", "(Landroidx/compose/ui/unit/e;II)[I", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridCells.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridCells.kt\nandroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells$Fixed\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,155:1\n97#2,4:156\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridCells.kt\nandroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells$Fixed\n*L\n58#1:156,4\n*E\n"})
    public static final class b implements e1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f11961b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11962a;

        public b(int i10) {
            this.f11962a = i10;
            if (i10 > 0) {
                return;
            }
            androidx.compose.foundation.internal.g.g("grid with no rows/columns");
        }

        @Override // androidx.compose.foundation.lazy.staggeredgrid.e1
        @qd.l
        public int[] a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11) {
            return d.a(i10, this.f11962a, i11);
        }

        public boolean equals(@qd.m Object obj) {
            return (obj instanceof b) && this.f11962a == ((b) obj).f11962a;
        }

        public int hashCode() {
            return -this.f11962a;
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridCells.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/e1$c;", "Landroidx/compose/foundation/lazy/staggeredgrid/e1;", "Landroidx/compose/ui/unit/i;", "size", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "", "availableSize", "spacing", "", "a", "(Landroidx/compose/ui/unit/e;II)[I", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class c implements e1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f11963b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f11964a;

        public /* synthetic */ c(float f10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10);
        }

        @Override // androidx.compose.foundation.lazy.staggeredgrid.e1
        @qd.l
        public int[] a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11) {
            int iF8 = eVar.f8(this.f11964a);
            int i12 = iF8 + i11;
            int i13 = i11 + i10;
            if (i12 >= i13) {
                return new int[]{i10};
            }
            int i14 = i13 / i12;
            int[] iArr = new int[i14];
            for (int i15 = 0; i15 < i14; i15++) {
                iArr[i15] = iF8;
            }
            return iArr;
        }

        public boolean equals(@qd.m Object obj) {
            return (obj instanceof c) && androidx.compose.ui.unit.i.l(this.f11964a, ((c) obj).f11964a);
        }

        public int hashCode() {
            return Float.hashCode(this.f11964a);
        }

        private c(float f10) {
            this.f11964a = f10;
        }
    }

    @qd.l
    int[] a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11);
}