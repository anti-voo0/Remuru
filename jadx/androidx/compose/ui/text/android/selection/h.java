package androidx.compose.ui.text.android.selection;

import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: WordBoundary.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/text/android/selection/i;", "", "offset", "b", "(Landroidx/compose/ui/text/android/selection/i;I)I", "a", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class h {
    public static final int a(@l i iVar, int i10) {
        int iH = iVar.j(iVar.q(i10)) ? iVar.h(i10) : iVar.e(i10);
        return iH == -1 ? i10 : iH;
    }

    public static final int b(@l i iVar, int i10) {
        int iG = iVar.n(iVar.r(i10)) ? iVar.g(i10) : iVar.f(i10);
        return iG == -1 ? i10 : iG;
    }
}