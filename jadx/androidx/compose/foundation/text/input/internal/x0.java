package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.CursorAnchorInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: LegacyCursorAnchorInfoBuilder.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/input/internal/x0;", "", "<init>", "()V", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "Lo0/j;", "decorationBoxBounds", "a", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Lo0/j;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(33)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final x0 f14557a = new x0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f14558b = 0;

    private x0() {
    }

    @JvmStatic
    @qd.l
    public static final CursorAnchorInfo.Builder a(@qd.l CursorAnchorInfo.Builder builder, @qd.l o0.j jVar) {
        return builder.setEditorBoundsInfo(w0.a().setEditorBounds(androidx.compose.ui.graphics.v4.c(jVar)).setHandwritingBounds(androidx.compose.ui.graphics.v4.c(jVar)).build());
    }
}