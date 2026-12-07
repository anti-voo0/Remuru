package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.annotation.o0;

/* JADX INFO: compiled from: MenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public interface o {

    /* JADX INFO: compiled from: MenuPresenter.java */
    public interface a {
        void b(@o0 h hVar, boolean z10);

        boolean c(@o0 h hVar);
    }

    void b(h hVar, boolean z10);

    boolean d(h hVar, k kVar);

    Parcelable e();

    void f(boolean z10);

    boolean g();

    int getId();

    boolean h(h hVar, k kVar);

    void i(Context context, h hVar);

    void j(a aVar);

    void l(Parcelable parcelable);

    boolean m(t tVar);

    p n(ViewGroup viewGroup);
}