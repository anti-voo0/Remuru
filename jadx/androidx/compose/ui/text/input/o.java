package androidx.compose.ui.text.input;

import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/text/t4;", "target", "deleted", "a", "(JJ)J", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class o {
    public static final long a(long j10, long j11) {
        int iJ;
        int iL = t4.l(j10);
        int iK = t4.k(j10);
        if (t4.p(j11, j10)) {
            if (t4.d(j11, j10)) {
                iL = t4.l(j11);
                iK = iL;
            } else {
                if (t4.d(j10, j11)) {
                    iJ = t4.j(j11);
                } else if (t4.e(j11, iL)) {
                    iL = t4.l(j11);
                    iJ = t4.j(j11);
                } else {
                    iK = t4.l(j11);
                }
                iK -= iJ;
            }
        } else if (iK > t4.l(j11)) {
            iL -= t4.j(j11);
            iJ = t4.j(j11);
            iK -= iJ;
        }
        return u4.b(iL, iK);
    }
}