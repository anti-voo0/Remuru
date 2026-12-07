package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.Window;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.o;

/* JADX INFO: compiled from: DecorContentParent.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public interface n0 {
    boolean a();

    boolean c();

    boolean d();

    void e(Window.Callback callback);

    boolean f();

    boolean g();

    CharSequence getTitle();

    void h(Menu menu, o.a aVar);

    void i(CharSequence charSequence);

    void j();

    void k(int i10);

    boolean l();

    boolean m();

    void n(SparseArray<Parcelable> sparseArray);

    void q(int i10);

    void r(SparseArray<Parcelable> sparseArray);

    void setIcon(int i10);

    void setIcon(Drawable drawable);

    void t(int i10);

    void v();
}