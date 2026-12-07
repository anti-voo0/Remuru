package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.v0;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidFontUtils.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0018\u0010\u000f\u001a\u00020\u0000*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "", "c", "(Landroidx/compose/ui/text/font/v0;I)I", "", "isBold", "isItalic", "b", "(ZZ)I", "Landroidx/compose/ui/text/font/v0$a;", "a", "(Landroidx/compose/ui/text/font/v0$a;)Landroidx/compose/ui/text/font/v0;", "AndroidBold", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class j {
    @qd.l
    public static final v0 a(@qd.l v0.a aVar) {
        aVar.getClass();
        return v0.f36563i;
    }

    public static final int b(boolean z10, boolean z11) {
        if (z11 && z10) {
            return 3;
        }
        if (z10) {
            return 1;
        }
        return z11 ? 2 : 0;
    }

    public static final int c(@qd.l v0 v0Var, int i10) {
        boolean z10 = v0Var.compareTo(a(v0.f36556b)) >= 0;
        q0.f36507b.getClass();
        return b(z10, i10 == q0.f36509d);
    }
}