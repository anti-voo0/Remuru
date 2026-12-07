package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.u0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformTypefaces.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/font/q1;", "", "<init>", "()V", "Landroid/graphics/Typeface;", "typeface", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "Landroid/content/Context;", "context", "a", "(Landroid/graphics/Typeface;Landroidx/compose/ui/text/font/u0$e;Landroid/content/Context;)Landroid/graphics/Typeface;", "Ljava/lang/ThreadLocal;", "Landroid/graphics/Paint;", "b", "Ljava/lang/ThreadLocal;", "threadLocalPaint", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(26)
final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final q1 f36511a = new q1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static ThreadLocal<Paint> f36512b = new ThreadLocal<>();

    private q1() {
    }

    @androidx.compose.ui.text.x
    @qd.m
    public final Typeface a(@qd.m Typeface typeface, @qd.l u0.e eVar, @qd.l Context context) {
        if (typeface == null) {
            return null;
        }
        if (eVar.b().isEmpty()) {
            return typeface;
        }
        Paint paint = f36512b.get();
        if (paint == null) {
            paint = new Paint();
            f36512b.set(paint);
        }
        paint.setFontVariationSettings(null);
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(f1.e(eVar, context));
        return paint.getTypeface();
    }
}