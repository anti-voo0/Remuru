package androidx.compose.ui.autofill;

import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AutofillUtils.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"", "text", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", "a", "I", "MAX_AUTOFILL_TEXT_LENGTH", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f31751a = 5000;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(String str) {
        return str.length() < 5000 ? str : (Character.isHighSurrogate(str.charAt(4999)) && Character.isLowSurrogate(str.charAt(5000))) ? StringsKt.A9(str, 4999) : StringsKt.A9(str, 5000);
    }
}