package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.q6;
import androidx.compose.ui.text.style.z;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LayoutUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u001a/\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0012\u001a\u00020\u0002*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/unit/c;", "constraints", "", "softWrap", "Landroidx/compose/ui/text/style/z;", "overflow", "", "maxIntrinsicWidth", "a", "(JZIF)J", "", "c", "(JZIF)I", "maxLinesIn", "b", "(ZII)I", "d", "(I)Z", "isEllipsis", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final long a(long j10, boolean z10, int i10, float f10) {
        return androidx.compose.ui.unit.c.f37204b.b(0, c(j10, z10, i10, f10), 0, androidx.compose.ui.unit.c.o(j10));
    }

    public static final int b(boolean z10, int i10, int i11) {
        if ((z10 || !d(i10)) && i11 >= 1) {
            return i11;
        }
        return 1;
    }

    public static final int c(long j10, boolean z10, int i10, float f10) {
        int iP = ((z10 || d(i10)) && androidx.compose.ui.unit.c.j(j10)) ? androidx.compose.ui.unit.c.p(j10) : Integer.MAX_VALUE;
        return androidx.compose.ui.unit.c.r(j10) == iP ? iP : RangesKt.I(q6.a(f10), androidx.compose.ui.unit.c.r(j10), iP);
    }

    public static final boolean d(int i10) {
        z.a aVar = androidx.compose.ui.text.style.z.f37097b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.z.f37099d) {
            return true;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.z.f37101f) {
            return true;
        }
        aVar.getClass();
        return i10 == androidx.compose.ui.text.style.z.f37102g;
    }
}