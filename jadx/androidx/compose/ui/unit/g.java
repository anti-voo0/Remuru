package androidx.compose.ui.unit;

import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: Density.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "density", "fontScale", "Landroidx/compose/ui/unit/e;", "a", "(FF)Landroidx/compose/ui/unit/e;", "ui-unit"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class g {
    @a9
    @qd.l
    public static final e a(float f10, float f11) {
        return new f(f10, f11);
    }

    public static e b(float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 1.0f;
        }
        return new f(f10, f11);
    }
}