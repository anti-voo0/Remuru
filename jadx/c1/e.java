package c1;

import android.graphics.Paint;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.graphics.o5;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: DrawStyleSpan.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/o5;", "Landroid/graphics/Paint$Join;", "b", "(I)Landroid/graphics/Paint$Join;", "Landroidx/compose/ui/graphics/n5;", "Landroid/graphics/Paint$Cap;", "a", "(I)Landroid/graphics/Paint$Cap;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e {
    @l
    public static final Paint.Cap a(int i10) {
        n5.a aVar = n5.f32807b;
        aVar.getClass();
        if (i10 == n5.a()) {
            return Paint.Cap.BUTT;
        }
        aVar.getClass();
        if (i10 == n5.b()) {
            return Paint.Cap.ROUND;
        }
        aVar.getClass();
        return i10 == n5.c() ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    @l
    public static final Paint.Join b(int i10) {
        o5.a aVar = o5.f32819b;
        aVar.getClass();
        if (i10 == o5.b()) {
            return Paint.Join.MITER;
        }
        aVar.getClass();
        if (i10 == o5.c()) {
            return Paint.Join.ROUND;
        }
        aVar.getClass();
        return i10 == o5.a() ? Paint.Join.BEVEL : Paint.Join.MITER;
    }
}