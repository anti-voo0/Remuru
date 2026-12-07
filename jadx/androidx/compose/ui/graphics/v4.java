package androidx.compose.ui.graphics;

import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: RectHelper.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u0001*\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u000b*\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo0/j;", "Landroid/graphics/Rect;", "b", "(Lo0/j;)Landroid/graphics/Rect;", "Landroid/graphics/RectF;", "c", "(Lo0/j;)Landroid/graphics/RectF;", "e", "(Landroid/graphics/Rect;)Lo0/j;", "f", "(Landroid/graphics/RectF;)Lo0/j;", "Landroidx/compose/ui/unit/t;", "a", "(Landroidx/compose/ui/unit/t;)Landroid/graphics/Rect;", "d", "(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class v4 {
    @qd.l
    public static final Rect a(@qd.l androidx.compose.ui.unit.t tVar) {
        return new Rect(tVar.t(), tVar.B(), tVar.x(), tVar.j());
    }

    @Deprecated(message = "Converting Rect to android.graphics.Rect is lossy, and requires rounding. The behavior of toAndroidRect() truncates to an integral Rect, but you should choose the method of rounding most suitable for your use case.", replaceWith = @ReplaceWith(expression = "android.graphics.Rect(left.toInt(), top.toInt(), right.toInt(), bottom.toInt())", imports = {}))
    @qd.l
    public static final Rect b(@qd.l o0.j jVar) {
        return new Rect((int) jVar.t(), (int) jVar.B(), (int) jVar.x(), (int) jVar.j());
    }

    @qd.l
    public static final RectF c(@qd.l o0.j jVar) {
        return new RectF(jVar.t(), jVar.B(), jVar.x(), jVar.j());
    }

    @qd.l
    public static final androidx.compose.ui.unit.t d(@qd.l Rect rect) {
        return new androidx.compose.ui.unit.t(rect.left, rect.top, rect.right, rect.bottom);
    }

    @qd.l
    public static final o0.j e(@qd.l Rect rect) {
        return new o0.j(rect.left, rect.top, rect.right, rect.bottom);
    }

    @qd.l
    public static final o0.j f(@qd.l RectF rectF) {
        return new o0.j(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}