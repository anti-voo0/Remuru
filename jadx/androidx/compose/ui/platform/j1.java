package androidx.compose.ui.platform;

import android.content.ClipboardManager;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: ClipboardManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use Clipboard instead, which supports suspend functions.", replaceWith = @ReplaceWith(expression = "Clipboard", imports = {"androidx.compose.ui.platform.Clipboard"}))
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u00060\u0012j\u0002`\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/j1;", "", "Landroidx/compose/ui/text/f;", "annotatedString", "", "f", "(Landroidx/compose/ui/text/f;)V", "b", "()Landroidx/compose/ui/text/f;", "", "c", "()Z", "Landroidx/compose/ui/platform/f1;", "d", "()Landroidx/compose/ui/platform/f1;", "clipEntry", "e", "(Landroidx/compose/ui/platform/f1;)V", "Landroid/content/ClipboardManager;", "Landroidx/compose/ui/platform/NativeClipboard;", "a", "()Landroid/content/ClipboardManager;", "nativeClipboard", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface j1 {
    @qd.l
    default ClipboardManager a() {
        throw new UnsupportedOperationException("This platform does not offer a native Clipboard");
    }

    @qd.m
    androidx.compose.ui.text.f b();

    default boolean c() {
        androidx.compose.ui.text.f fVarB = b();
        return fVarB != null && fVarB.length() > 0;
    }

    @qd.m
    default f1 d() {
        return null;
    }

    default void e(@qd.m f1 f1Var) {
    }

    void f(@qd.l androidx.compose.ui.text.f fVar);
}