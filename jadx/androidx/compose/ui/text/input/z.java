package androidx.compose.ui.text.input;

import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.text.t4;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: InputState.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/input/y0;", "Landroid/view/inputmethod/ExtractedText;", "a", "(Landroidx/compose/ui/text/input/y0;)Landroid/view/inputmethod/ExtractedText;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class z {
    @qd.l
    public static final ExtractedText a(@qd.l y0 y0Var) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = y0Var.m();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = y0Var.m().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = t4.l(y0Var.l());
        extractedText.selectionEnd = t4.k(y0Var.l());
        extractedText.flags = !StringsKt.m3(y0Var.m(), '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }
}