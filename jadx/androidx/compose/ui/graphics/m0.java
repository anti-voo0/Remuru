package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.h2;
import kotlin.Metadata;
import kotlin.ULong;

/* JADX INFO: compiled from: AndroidColor.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/h2;", "", "b", "(J)J", "Landroidx/compose/ui/graphics/h2$a;", "colorLong", "a", "(Landroidx/compose/ui/graphics/h2$a;J)J", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class m0 {
    public static final long a(@qd.l h2.a aVar, long j10) {
        long j11 = 63 & j10;
        if (j11 >= 16) {
            j10 = (j10 & (-64)) | (j11 + 1);
        }
        ULong.h(j10);
        h2.t(j10);
        return j10;
    }

    public static final long b(long j10) {
        long j11 = 63 & j10;
        ULong.h(j11);
        return Long.compareUnsigned(j11, 16L) < 0 ? j10 : (j10 & (-64)) | (j11 - 1);
    }
}