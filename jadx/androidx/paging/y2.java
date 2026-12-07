package androidx.paging;

import androidx.paging.r2;
import kotlin.Metadata;

/* JADX INFO: compiled from: PagedListConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "pageSize", "prefetchDistance", "", "enablePlaceholders", "initialLoadSizeHint", "maxSize", "Landroidx/paging/r2$e;", "a", "(IIZII)Landroidx/paging/r2$e;", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class y2 {
    public static final /* synthetic */ r2.e a(int i10, int i11, boolean z10, int i12, int i13) {
        r2.e.a aVar = new r2.e.a();
        aVar.e(i10);
        aVar.f(i11);
        aVar.b(z10);
        aVar.c(i12);
        aVar.d(i13);
        return aVar.a();
    }

    public static /* synthetic */ r2.e b(int i10, int i11, boolean z10, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = i10;
        }
        if ((i14 & 4) != 0) {
            z10 = true;
        }
        if ((i14 & 8) != 0) {
            i12 = i10 * 3;
        }
        if ((i14 & 16) != 0) {
            i13 = Integer.MAX_VALUE;
        }
        return a(i10, i11, z10, i12, i13);
    }
}