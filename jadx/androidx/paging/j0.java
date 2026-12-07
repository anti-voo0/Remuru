package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlaceholderPaddedListDiffHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0013\u001a\u00020\f\"\b\b\u0000\u0010\u000f*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/paging/j0;", "", "<init>", "()V", "Landroidx/recyclerview/widget/v;", "callback", "", "startBoundary", "endBoundary", "start", "end", "payload", "", "a", "(Landroidx/recyclerview/widget/v;IIIILjava/lang/Object;)V", "T", "Landroidx/paging/a4;", "oldList", "newList", "b", "(Landroidx/recyclerview/widget/v;Landroidx/paging/a4;Landroidx/paging/a4;)V", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final j0 f60211a = new j0();

    private j0() {
    }

    private final void a(androidx.recyclerview.widget.v vVar, int i10, int i11, int i12, int i13, Object obj) {
        int i14 = i10 - i12;
        if (i14 > 0) {
            vVar.a(i12, i14, obj);
        }
        int i15 = i13 - i11;
        if (i15 > 0) {
            vVar.a(i11, i15, obj);
        }
    }

    public final <T> void b(@qd.l androidx.recyclerview.widget.v callback, @qd.l a4<T> oldList, @qd.l a4<T> newList) {
        Intrinsics.p(callback, "callback");
        Intrinsics.p(oldList, "oldList");
        Intrinsics.p(newList, "newList");
        int iMax = Math.max(oldList.c(), newList.c());
        int iMin = Math.min(oldList.b() + oldList.c(), newList.b() + newList.c());
        int i10 = iMin - iMax;
        if (i10 > 0) {
            callback.g(iMax, i10);
            callback.d(iMax, i10);
        }
        int iMin2 = Math.min(iMax, iMin);
        int iMax2 = Math.max(iMax, iMin);
        int iC = oldList.c();
        int iM = newList.m();
        int i11 = iC > iM ? iM : iC;
        int iB = oldList.b() + oldList.c();
        int iM2 = newList.m();
        a(callback, iMin2, iMax2, i11, iB > iM2 ? iM2 : iB, i0.ITEM_TO_PLACEHOLDER);
        int iC2 = newList.c();
        int iM3 = oldList.m();
        int i12 = iC2 > iM3 ? iM3 : iC2;
        int iB2 = newList.b() + newList.c();
        int iM4 = oldList.m();
        a(callback, iMin2, iMax2, i12, iB2 > iM4 ? iM4 : iB2, i0.PLACEHOLDER_TO_ITEM);
        int iM5 = newList.m() - oldList.m();
        if (iM5 > 0) {
            callback.d(oldList.m(), iM5);
        } else if (iM5 < 0) {
            callback.g(oldList.m() + iM5, -iM5);
        }
    }
}