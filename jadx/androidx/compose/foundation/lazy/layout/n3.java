package androidx.compose.foundation.lazy.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyLayoutStickyItems.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b`\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J'\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJU\u0010\u0013\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/n3;", "", "", "firstVisibleItemIndex", "lastVisibleItemIndex", "Landroidx/collection/m0;", "stickyItems", "b", "(IILandroidx/collection/m0;)Landroidx/collection/m0;", "", "Landroidx/compose/foundation/lazy/layout/j1;", "visibleStickyItems", "itemIndex", "itemSize", "itemOffset", "beforeContentPadding", "afterContentPadding", "layoutWidth", "layoutHeight", "a", "(Ljava/util/List;IIIIIII)I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f11578a = a.f11579a;

    /* JADX INFO: compiled from: LazyLayoutStickyItems.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/lazy/layout/n3$a;", "", "<init>", "()V", "Landroidx/compose/foundation/lazy/layout/n3;", "b", "Landroidx/compose/foundation/lazy/layout/n3;", "a", "()Landroidx/compose/foundation/lazy/layout/n3;", "StickToTopPlacement", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f11579a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final n3 f11580b = new C0085a();

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.n3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyLayoutStickyItems.kt */
        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JU\u0010\r\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"androidx/compose/foundation/lazy/layout/n3$a$a", "Landroidx/compose/foundation/lazy/layout/n3;", "", "Landroidx/compose/foundation/lazy/layout/j1;", "visibleStickyItems", "", "itemIndex", "itemSize", "itemOffset", "beforeContentPadding", "afterContentPadding", "layoutWidth", "layoutHeight", "a", "(Ljava/util/List;IIIIIII)I", "firstVisibleItemIndex", "lastVisibleItemIndex", "Landroidx/collection/m0;", "stickyItems", "b", "(IILandroidx/collection/m0;)Landroidx/collection/m0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nLazyLayoutStickyItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/StickyItemsPlacement$Companion$StickToTopPlacement$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutStickyItemsKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,218:1\n118#2:219\n35#2,5:220\n119#2:225\n155#3,4:226\n155#3,4:230\n155#3,4:235\n363#4:234\n74#4:239\n*S KotlinDebug\n*F\n+ 1 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/StickyItemsPlacement$Companion$StickToTopPlacement$1\n*L\n89#1:219\n89#1:220,5\n89#1:225\n92#1:226,4\n108#1:230,4\n127#1:235,4\n121#1:234\n133#1:239\n*E\n"})
        public static final class C0085a implements n3 {
            C0085a() {
            }

            @Override // androidx.compose.foundation.lazy.layout.n3
            public int a(List<? extends j1> list, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                j1 j1Var;
                int size = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size) {
                        j1Var = null;
                        break;
                    }
                    j1Var = list.get(i17);
                    if (j1Var.getIndex() != i10) {
                        break;
                    }
                    i17++;
                }
                j1 j1Var2 = j1Var;
                int iD = j1Var2 != null ? k2.d(j1Var2) : Integer.MIN_VALUE;
                int iMax = i12 == Integer.MIN_VALUE ? -i13 : Math.max(-i13, i12);
                return iD != Integer.MIN_VALUE ? Math.min(iMax, iD - i11) : iMax;
            }

            @Override // androidx.compose.foundation.lazy.layout.n3
            public androidx.collection.m0 b(int i10, int i11, androidx.collection.m0 m0Var) {
                int i12;
                if (i11 - i10 < 0 || (i12 = m0Var.f6066b) == 0) {
                    return androidx.collection.n0.c();
                }
                IntRange intRangeW1 = RangesKt.W1(0, i12);
                int iJ = intRangeW1.j();
                int iL = intRangeW1.l();
                int iW = -1;
                if (iJ <= iL) {
                    while (m0Var.w(iJ) <= i10) {
                        iW = m0Var.w(iJ);
                        if (iJ == iL) {
                            break;
                        }
                        iJ++;
                    }
                }
                return iW == -1 ? androidx.collection.n0.c() : androidx.collection.n0.e(iW);
            }
        }

        private a() {
        }

        @qd.l
        public final n3 a() {
            return f11580b;
        }
    }

    int a(@qd.l List<? extends j1> list, int i10, int i11, int i12, int i13, int i14, int i15, int i16);

    @qd.l
    androidx.collection.m0 b(int i10, int i11, @qd.l androidx.collection.m0 m0Var);
}