package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.a9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0003\t\u0007\nJ)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/grid/b;", "", "Landroidx/compose/ui/unit/e;", "", "availableSize", "spacing", "", "a", "(Landroidx/compose/ui/unit/e;II)Ljava/util/List;", "b", "c", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/grid/b$a;", "Landroidx/compose/foundation/lazy/grid/b;", "Landroidx/compose/ui/unit/i;", "minSize", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "", "availableSize", "spacing", "", "a", "(Landroidx/compose/ui/unit/e;II)Ljava/util/List;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$Adaptive\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,653:1\n118#2:654\n97#3,4:655\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$Adaptive\n*L\n356#1:654\n356#1:655,4\n*E\n"})
    public static final class a implements b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f10883b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f10884a;

        public /* synthetic */ a(float f10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10);
        }

        @Override // androidx.compose.foundation.lazy.grid.b
        @qd.l
        public List<Integer> a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11) {
            return p.p(i10, Math.max((i10 + i11) / (eVar.f8(this.f10884a) + i11), 1), i11);
        }

        public boolean equals(@qd.m Object obj) {
            return (obj instanceof a) && androidx.compose.ui.unit.i.l(this.f10884a, ((a) obj).f10884a);
        }

        public int hashCode() {
            return Float.hashCode(this.f10884a);
        }

        private a(float f10) {
            this.f10884a = f10;
            if (androidx.compose.ui.unit.i.f(f10, (float) 0) > 0) {
                return;
            }
            androidx.compose.foundation.internal.g.g("Provided min size should be larger than zero.");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/lazy/grid/b$b;", "Landroidx/compose/foundation/lazy/grid/b;", "", "count", "<init>", "(I)V", "Landroidx/compose/ui/unit/e;", "availableSize", "spacing", "", "a", "(Landroidx/compose/ui/unit/e;II)Ljava/util/List;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$Fixed\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,653:1\n97#2,4:654\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$Fixed\n*L\n327#1:654,4\n*E\n"})
    public static final class C0077b implements b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f10885b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10886a;

        public C0077b(int i10) {
            this.f10886a = i10;
            if (i10 > 0) {
                return;
            }
            androidx.compose.foundation.internal.g.g("Provided count should be larger than zero");
        }

        @Override // androidx.compose.foundation.lazy.grid.b
        @qd.l
        public List<Integer> a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11) {
            return p.p(i10, this.f10886a, i11);
        }

        public boolean equals(@qd.m Object obj) {
            return (obj instanceof C0077b) && this.f10886a == ((C0077b) obj).f10886a;
        }

        public int hashCode() {
            return -this.f10886a;
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/grid/b$c;", "Landroidx/compose/foundation/lazy/grid/b;", "Landroidx/compose/ui/unit/i;", "size", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "", "availableSize", "spacing", "", "a", "(Landroidx/compose/ui/unit/e;II)Ljava/util/List;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$FixedSize\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,653:1\n118#2:654\n97#3,4:655\n1#4:659\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridCells$FixedSize\n*L\n389#1:654\n389#1:655,4\n*E\n"})
    public static final class c implements b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f10887b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f10888a;

        public /* synthetic */ c(float f10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10);
        }

        @Override // androidx.compose.foundation.lazy.grid.b
        @qd.l
        public List<Integer> a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11) {
            int iF8 = eVar.f8(this.f10888a);
            int i12 = iF8 + i11;
            int i13 = i11 + i10;
            if (i12 >= i13) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(Integer.valueOf(i10));
                return arrayList;
            }
            int i14 = i13 / i12;
            ArrayList arrayList2 = new ArrayList(i14);
            for (int i15 = 0; i15 < i14; i15++) {
                arrayList2.add(Integer.valueOf(iF8));
            }
            return arrayList2;
        }

        public boolean equals(@qd.m Object obj) {
            return (obj instanceof c) && androidx.compose.ui.unit.i.l(this.f10888a, ((c) obj).f10888a);
        }

        public int hashCode() {
            return Float.hashCode(this.f10888a);
        }

        private c(float f10) {
            this.f10888a = f10;
            if (androidx.compose.ui.unit.i.f(f10, (float) 0) > 0) {
                return;
            }
            androidx.compose.foundation.internal.g.g("Provided size should be larger than zero.");
        }
    }

    @qd.l
    List<Integer> a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11);
}