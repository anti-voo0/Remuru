package androidx.core.app;

import android.app.Dialog;
import android.os.Build;
import android.view.View;
import androidx.annotation.x0;

/* JADX INFO: compiled from: DialogCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: compiled from: DialogCompat.java */
    @x0(28)
    static class a {
        private a() {
        }

        static <T> T a(Dialog dialog, int i10) {
            return (T) dialog.requireViewById(i10);
        }
    }

    private o() {
    }

    public static View a(Dialog dialog, int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (View) a.a(dialog, i10);
        }
        View viewFindViewById = dialog.findViewById(i10);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Dialog");
    }
}