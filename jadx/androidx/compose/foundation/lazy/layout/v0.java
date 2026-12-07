package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.o3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/layout/v0;", "Landroidx/compose/ui/layout/o3;", "Landroidx/compose/foundation/lazy/layout/p0;", "factory", "<init>", "(Landroidx/compose/foundation/lazy/layout/p0;)V", "Landroidx/compose/ui/layout/o3$a;", "slotIds", "", "a", "(Landroidx/compose/ui/layout/o3$a;)V", "", "slotId", "reusableSlotId", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Landroidx/compose/foundation/lazy/layout/p0;", "Landroidx/collection/m2;", "Landroidx/collection/m2;", "countPerType", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemReusePolicy\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet\n+ 3 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 4 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,174:1\n493#2:175\n301#3,7:176\n308#3,4:184\n1123#4:183\n*S KotlinDebug\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemReusePolicy\n*L\n154#1:175\n154#1:176,7\n154#1:184,4\n154#1:183\n*E\n"})
final class v0 implements androidx.compose.ui.layout.o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p0 f11672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.collection.m2<Object> f11673b = androidx.collection.y2.d();

    public v0(@qd.l p0 p0Var) {
        this.f11672a = p0Var;
    }

    @Override // androidx.compose.ui.layout.o3
    public void a(@qd.l o3.a aVar) {
        this.f11673b.P();
        androidx.collection.p2<Object> p2VarI = aVar.i();
        Object[] objArr = p2VarI.f5947b;
        long[] jArr = p2VarI.f5948c;
        int i10 = p2VarI.f5950e;
        while (i10 != Integer.MAX_VALUE) {
            int i11 = (int) ((jArr[i10] >> 31) & 2147483647L);
            Object obj = objArr[i10];
            Object objC = this.f11672a.c(obj);
            int iR = this.f11673b.r(objC, 0);
            if (iR == 7) {
                aVar.remove(obj);
            } else {
                this.f11673b.l0(objC, iR + 1);
            }
            i10 = i11;
        }
    }

    @Override // androidx.compose.ui.layout.o3
    public boolean b(@qd.m Object obj, @qd.m Object obj2) {
        return Intrinsics.g(this.f11672a.c(obj), this.f11672a.c(obj2));
    }
}