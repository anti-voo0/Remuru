package z4;

import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.applandeo.materialcalendarview.n;
import java.util.Calendar;

/* JADX INFO: compiled from: DayColorsUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {
    public static void b(Calendar calendar, Calendar calendar2, TextView textView, f fVar) {
        if (textView == null) {
            return;
        }
        if (calendar2.equals(calendar)) {
            l(textView, fVar);
            return;
        }
        if (n.d(calendar, fVar)) {
            f(calendar, textView, fVar);
        } else if (fVar.x().contains(calendar)) {
            g(textView, fVar);
        } else {
            h(textView, fVar);
        }
    }

    private static void c(TextView textView, int i10) {
        Drawable background;
        if (textView == null || (background = textView.getBackground()) == null) {
            return;
        }
        Drawable drawableMutate = background.mutate();
        textView.setBackground(drawableMutate);
        drawableMutate.setColorFilter(i10, PorterDuff.Mode.MULTIPLY);
    }

    public static void d(TextView textView, int i10, int i11, int i12) {
        if (textView == null) {
            return;
        }
        textView.setTypeface(null, i11);
        textView.setTextColor(i10);
        textView.setBackgroundResource(i12);
    }

    public static void e(TextView textView, int i10, Typeface typeface, int i11) {
        if (textView == null) {
            return;
        }
        textView.setTypeface(typeface);
        textView.setTextColor(i10);
        textView.setBackgroundResource(i11);
    }

    private static void f(Calendar calendar, final TextView textView, f fVar) {
        n.c(calendar, fVar).d(new com.annimon.stream.function.h() { // from class: z4.j
            @Override // com.annimon.stream.function.h
            public final void accept(Object obj) {
                k.d(textView, ((com.applandeo.materialcalendarview.m) obj).c(), 0, n.g.f73936v0);
            }
        });
    }

    private static void g(TextView textView, f fVar) {
        d(textView, fVar.y(), 0, n.g.f73936v0);
    }

    private static void h(TextView textView, f fVar) {
        d(textView, fVar.m(), 0, n.g.f73936v0);
    }

    public static void i(TextView textView, f fVar) {
        if (textView == null) {
            return;
        }
        d(textView, fVar.U(), 0, fVar.S());
        c(textView, fVar.T());
    }

    public static void j(TextView textView, f fVar, Typeface typeface) {
        if (textView == null) {
            return;
        }
        e(textView, fVar.U(), typeface, fVar.S());
        c(textView, fVar.T());
    }

    public static void k(TextView textView, f fVar, Typeface typeface) {
        if (textView == null) {
            return;
        }
        e(textView, fVar.U(), typeface, fVar.S());
        c(textView, fVar.V());
    }

    private static void l(TextView textView, f fVar) {
        if (textView == null) {
            return;
        }
        d(textView, fVar.Z(), 0, n.g.f73936v0);
        if (fVar.Y() == 0 && fVar.X() == 0) {
            return;
        }
        d(textView, fVar.Z(), 0, fVar.X());
        c(textView, fVar.Y());
    }
}