package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.ui.text.font.u0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformTypefaces.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a'\u0010\b\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/font/h1;", "a", "()Landroidx/compose/ui/text/font/h1;", "Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "Landroid/content/Context;", "context", "c", "(Landroid/graphics/Typeface;Landroidx/compose/ui/text/font/u0$e;Landroid/content/Context;)Landroid/graphics/Typeface;", "", "name", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "b", "(Ljava/lang/String;Landroidx/compose/ui/text/font/v0;)Ljava/lang/String;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class l1 {
    @qd.l
    public static final h1 a() {
        return Build.VERSION.SDK_INT >= 28 ? new j1() : new k1();
    }

    @qd.l
    @androidx.annotation.m1
    public static final String b(@qd.l String str, @qd.l v0 v0Var) {
        int iU = v0Var.u() / 100;
        return (iU < 0 || iU >= 2) ? (2 > iU || iU >= 4) ? iU == 4 ? str : iU == 5 ? androidx.camera.core.k.a(str, "-medium") : ((6 > iU || iU >= 8) && 8 <= iU && iU < 11) ? androidx.camera.core.k.a(str, "-black") : str : androidx.camera.core.k.a(str, "-light") : androidx.camera.core.k.a(str, "-thin");
    }

    @androidx.compose.ui.text.x
    @qd.m
    public static final Typeface c(@qd.m Typeface typeface, @qd.l u0.e eVar, @qd.l Context context) {
        return q1.f36511a.a(typeface, eVar, context);
    }
}