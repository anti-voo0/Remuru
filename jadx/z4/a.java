package z4;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.applandeo.materialcalendarview.n;
import java.util.ArrayList;

/* JADX INFO: compiled from: AppearanceUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private a() {
    }

    public static void a(View view, int i10) {
        if (i10 == 0) {
            return;
        }
        view.findViewById(n.i.f73947a).setBackgroundColor(i10);
    }

    public static void b(View view, int i10) {
        ((LinearLayout) view.findViewById(n.i.f73947a)).setVisibility(i10);
    }

    public static void c(View view, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((TextView) view.findViewById(n.i.f73990o0));
        arrayList.add((TextView) view.findViewById(n.i.C1));
        arrayList.add((TextView) view.findViewById(n.i.H1));
        arrayList.add((TextView) view.findViewById(n.i.f74009u1));
        arrayList.add((TextView) view.findViewById(n.i.X));
        arrayList.add((TextView) view.findViewById(n.i.K0));
        arrayList.add((TextView) view.findViewById(n.i.f73982l1));
        String[] stringArray = view.getContext().getResources().getStringArray(n.b.f73586a);
        for (int i12 = 0; i12 < 7; i12++) {
            TextView textView = (TextView) arrayList.get(i12);
            textView.setText(stringArray[((i12 + i11) - 1) % 7]);
            if (i10 != 0) {
                textView.setTextColor(i10);
            }
        }
    }

    public static void d(View view, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        ((ImageButton) view.findViewById(n.i.W)).setImageDrawable(drawable);
    }

    public static void e(View view, int i10) {
        if (i10 == 0) {
            return;
        }
        ((ConstraintLayout) view.findViewById(n.i.C)).setBackgroundColor(i10);
    }

    public static void f(View view, int i10) {
        if (i10 == 0) {
            return;
        }
        ((TextView) view.findViewById(n.i.J)).setTextColor(i10);
    }

    public static void g(View view, int i10) {
        ((ConstraintLayout) view.findViewById(n.i.C)).setVisibility(i10);
    }

    public static void h(View view, int i10) {
        view.findViewById(n.i.C0).setVisibility(i10);
        view.findViewById(n.i.W).setVisibility(i10);
    }

    public static void i(View view, int i10) {
        if (i10 == 0) {
            return;
        }
        view.findViewById(n.i.D).setBackgroundColor(i10);
    }

    public static void j(View view, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        ((ImageButton) view.findViewById(n.i.C0)).setImageDrawable(drawable);
    }
}