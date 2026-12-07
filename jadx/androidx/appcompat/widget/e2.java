package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: compiled from: TooltipCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class e2 {

    /* JADX INFO: compiled from: TooltipCompat.java */
    @androidx.annotation.x0(26)
    static class a {
        private a() {
        }

        @androidx.annotation.u
        static void a(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    private e2() {
    }

    public static void a(@androidx.annotation.o0 View view, @androidx.annotation.q0 CharSequence charSequence) {
        a.a(view, charSequence);
    }
}