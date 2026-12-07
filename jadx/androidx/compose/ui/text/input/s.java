package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GapBuffer.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "", "destination", "", "destinationOffset", "startIndex", "endIndex", "", "a", "(Ljava/lang/String;[CIII)V", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s {
    public static final void a(@qd.l String str, @qd.l char[] cArr, int i10, int i11, int i12) {
        Intrinsics.n(str, "null cannot be cast to non-null type java.lang.String");
        str.getChars(i11, i12, cArr, i10);
    }
}