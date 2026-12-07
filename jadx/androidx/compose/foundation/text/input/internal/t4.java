package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.ExtractedText;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RecordingInputConnection.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\n\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0002\u0010\t\"\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/input/y0;", "Landroid/view/inputmethod/ExtractedText;", "b", "(Landroidx/compose/ui/text/input/y0;)Landroid/view/inputmethod/ExtractedText;", "", "a", "Z", "DEBUG", "", "Ljava/lang/String;", "TAG", "c", "DEBUG_CLASS", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f14456a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f14457b = "RecordingIC";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f14458c = "RecordingInputConnection";

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExtractedText b(androidx.compose.ui.text.input.y0 y0Var) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = y0Var.m();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = y0Var.m().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = androidx.compose.ui.text.t4.l(y0Var.l());
        extractedText.selectionEnd = androidx.compose.ui.text.t4.k(y0Var.l());
        extractedText.flags = !StringsKt.m3(y0Var.m(), '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }
}