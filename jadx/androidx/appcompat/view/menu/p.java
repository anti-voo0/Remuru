package androidx.appcompat.view.menu;

import android.graphics.drawable.Drawable;
import androidx.annotation.c1;

/* JADX INFO: compiled from: MenuView.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public interface p {

    /* JADX INFO: compiled from: MenuView.java */
    public interface a {
        boolean f();

        void l(boolean z10, char c10);

        void n(k kVar, int i10);

        k r();

        void setCheckable(boolean z10);

        void setChecked(boolean z10);

        void setEnabled(boolean z10);

        void setIcon(Drawable drawable);

        void setTitle(CharSequence charSequence);

        boolean u();
    }

    void c(h hVar);

    int d();
}