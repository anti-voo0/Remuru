package x9;

import androidx.compose.foundation.e4;
import androidx.compose.material3.ht;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import com.sand.airdroidkid.common.f;
import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "bounded", "Landroidx/compose/foundation/e4;", "a", "(ZLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/e4;", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {
    @k0(endOffset = 454, key = -1554942362, startOffset = 282)
    @l
    @q
    public static final e4 a(boolean z10, @m h0 h0Var, int i10, int i11) {
        boolean z11 = (i11 & 1) != 0 ? true : z10;
        if (j0.G()) {
            j0.Q(-1554942362, i10, -1, "com.sand.airdroidkid.common.ui.theme.getDefaultRipple (Ripple.kt:9)");
        }
        e4 e4VarE = ht.e(z11, 0.0f, w0.a.a(f.f.ny, h0Var, 0), 2, null);
        if (j0.G()) {
            j0.P();
        }
        return e4VarE;
    }
}