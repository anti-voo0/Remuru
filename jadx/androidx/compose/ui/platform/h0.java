package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidFontResourceLoader.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/h0;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "resourceId", "Landroid/graphics/Typeface;", "a", "(Landroid/content/Context;I)Landroid/graphics/Typeface;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(26)
final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final h0 f35319a = new h0();

    private h0() {
    }

    @qd.l
    @androidx.annotation.x0(26)
    public final Typeface a(@qd.l Context context, int i10) {
        return context.getResources().getFont(i10);
    }
}