package b1;

import android.text.style.TtsSpan;
import androidx.compose.ui.text.x4;
import androidx.compose.ui.text.z4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import qd.l;

/* JADX INFO: compiled from: TtsAnnotationExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/x4;", "Landroid/text/style/TtsSpan;", "a", "(Landroidx/compose/ui/text/x4;)Landroid/text/style/TtsSpan;", "Landroidx/compose/ui/text/z4;", "b", "(Landroidx/compose/ui/text/z4;)Landroid/text/style/TtsSpan;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class f {
    @l
    public static final TtsSpan a(@l x4 x4Var) {
        if (x4Var instanceof z4) {
            return b((z4) x4Var);
        }
        throw new NoWhenBranchMatchedException();
    }

    @l
    public static final TtsSpan b(@l z4 z4Var) {
        return new TtsSpan.VerbatimBuilder(z4Var.a()).build();
    }
}