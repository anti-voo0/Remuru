package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.o;

/* JADX INFO: compiled from: DecorToolbar.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public interface o0 {
    void A(Drawable drawable);

    void B(Drawable drawable);

    void C(SparseArray<Parcelable> sparseArray);

    void D(int i10);

    int E();

    void F(View view);

    void G();

    void H(Drawable drawable);

    void I(CharSequence charSequence);

    void J(int i10);

    Menu K();

    androidx.core.view.l2 L(int i10, long j10);

    ViewGroup M();

    void N(boolean z10);

    void O(int i10);

    void P(ScrollingTabContainerView scrollingTabContainerView);

    boolean Q();

    void R(int i10);

    void S(o.a aVar, h.a aVar2);

    void T(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener);

    void U(SparseArray<Parcelable> sparseArray);

    CharSequence V();

    boolean a();

    void b(Drawable drawable);

    boolean c();

    void collapseActionView();

    boolean d();

    void e(Window.Callback callback);

    boolean f();

    boolean g();

    Context getContext();

    int getHeight();

    CharSequence getTitle();

    int getVisibility();

    void h(Menu menu, o.a aVar);

    void i(CharSequence charSequence);

    void j();

    void k(int i10);

    boolean l();

    boolean m();

    boolean n();

    boolean o();

    void p(int i10);

    void q(CharSequence charSequence);

    int r();

    void s(int i10);

    void setIcon(int i10);

    void setIcon(Drawable drawable);

    void setTitle(CharSequence charSequence);

    void setVisibility(int i10);

    int t();

    void u(int i10);

    void v();

    int w();

    void x(boolean z10);

    void y();

    View z();
}