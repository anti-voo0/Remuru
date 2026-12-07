package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.collection.o3;
import androidx.lifecycle.o2;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FragmentController.java */
/* JADX INFO: loaded from: classes2.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z<?> f46437a;

    private x(z<?> zVar) {
        this.f46437a = zVar;
    }

    @androidx.annotation.o0
    public static x b(@androidx.annotation.o0 z<?> zVar) {
        androidx.core.util.t.m(zVar, "callbacks == null");
        return new x(zVar);
    }

    @androidx.annotation.q0
    public Fragment A(@androidx.annotation.o0 String str) {
        return this.f46437a.g().x0(str);
    }

    @androidx.annotation.o0
    public List<Fragment> B(@SuppressLint({"UnknownNullness"}) List<Fragment> list) {
        return this.f46437a.g().E0();
    }

    public int C() {
        return this.f46437a.g().D0();
    }

    @androidx.annotation.o0
    public FragmentManager D() {
        return this.f46437a.g();
    }

    @SuppressLint({"UnknownNullness"})
    @Deprecated
    public androidx.loader.app.a E() {
        throw new UnsupportedOperationException("Loaders are managed separately from FragmentController, use LoaderManager.getInstance() to obtain a LoaderManager.");
    }

    public void F() {
        this.f46437a.g().n1();
    }

    @androidx.annotation.q0
    public View G(@androidx.annotation.q0 View view, @androidx.annotation.o0 String str, @androidx.annotation.o0 Context context, @androidx.annotation.o0 AttributeSet attributeSet) {
        return this.f46437a.g().P0().onCreateView(view, str, context, attributeSet);
    }

    @Deprecated
    public void H() {
    }

    @Deprecated
    public void I(@androidx.annotation.q0 Parcelable parcelable, @androidx.annotation.q0 m0 m0Var) {
        this.f46437a.g().K1(parcelable, m0Var);
    }

    @Deprecated
    public void J(@androidx.annotation.q0 Parcelable parcelable, @androidx.annotation.q0 List<Fragment> list) {
        this.f46437a.g().K1(parcelable, new m0(list, null, null));
    }

    @Deprecated
    public void K(@SuppressLint({"UnknownNullness"}) o3<String, androidx.loader.app.a> o3Var) {
    }

    @Deprecated
    public void L(@androidx.annotation.q0 Parcelable parcelable) {
        z<?> zVar = this.f46437a;
        if (!(zVar instanceof o2)) {
            throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
        }
        zVar.g().N1(parcelable);
    }

    @androidx.annotation.q0
    @Deprecated
    public o3<String, androidx.loader.app.a> M() {
        return null;
    }

    @androidx.annotation.q0
    @Deprecated
    public m0 N() {
        return this.f46437a.g().P1();
    }

    @androidx.annotation.q0
    @Deprecated
    public List<Fragment> O() {
        m0 m0VarP1 = this.f46437a.g().P1();
        if (m0VarP1 == null || m0VarP1.b() == null) {
            return null;
        }
        return new ArrayList(m0VarP1.b());
    }

    @androidx.annotation.q0
    @Deprecated
    public Parcelable P() {
        return this.f46437a.g().R1();
    }

    public void a(@androidx.annotation.q0 Fragment fragment) {
        FragmentManager fragmentManagerG = this.f46437a.g();
        z<?> zVar = this.f46437a;
        fragmentManagerG.u(zVar, zVar, fragment);
    }

    public void c() {
        this.f46437a.g().I();
    }

    @Deprecated
    public void d(@androidx.annotation.o0 Configuration configuration) {
        this.f46437a.g().K(configuration, true);
    }

    public boolean e(@androidx.annotation.o0 MenuItem menuItem) {
        return this.f46437a.g().L(menuItem);
    }

    public void f() {
        this.f46437a.g().M();
    }

    @Deprecated
    public boolean g(@androidx.annotation.o0 Menu menu, @androidx.annotation.o0 MenuInflater menuInflater) {
        return this.f46437a.g().N(menu, menuInflater);
    }

    public void h() {
        this.f46437a.g().O();
    }

    public void i() {
        this.f46437a.g().P();
    }

    @Deprecated
    public void j() {
        this.f46437a.g().Q(true);
    }

    @Deprecated
    public void k(boolean z10) {
        this.f46437a.g().R(z10, true);
    }

    @Deprecated
    public boolean l(@androidx.annotation.o0 MenuItem menuItem) {
        return this.f46437a.g().U(menuItem);
    }

    @Deprecated
    public void m(@androidx.annotation.o0 Menu menu) {
        this.f46437a.g().V(menu);
    }

    public void n() {
        this.f46437a.g().X();
    }

    @Deprecated
    public void o(boolean z10) {
        this.f46437a.g().Y(z10, true);
    }

    @Deprecated
    public boolean p(@androidx.annotation.o0 Menu menu) {
        return this.f46437a.g().Z(menu);
    }

    @Deprecated
    public void q() {
    }

    public void r() {
        this.f46437a.g().b0();
    }

    public void s() {
        this.f46437a.g().c0();
    }

    public void t() {
        this.f46437a.g().e0();
    }

    @Deprecated
    public void u() {
    }

    @Deprecated
    public void v() {
    }

    @Deprecated
    public void w() {
    }

    @Deprecated
    public void x(boolean z10) {
    }

    @Deprecated
    public void y(@androidx.annotation.o0 String str, @androidx.annotation.q0 FileDescriptor fileDescriptor, @androidx.annotation.o0 PrintWriter printWriter, @androidx.annotation.q0 String[] strArr) {
    }

    public boolean z() {
        return this.f46437a.g().n0(true);
    }
}