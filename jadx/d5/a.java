package d5;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import com.devspark.progressfragment.b;
import com.devspark.progressfragment.states.b;
import com.devspark.progressfragment.states.c;
import com.devspark.progressfragment.states.d;
import com.devspark.progressfragment.states.e;
import com.devspark.progressfragment.states.f;
import com.devspark.progressfragment.states.g;

/* JADX INFO: compiled from: ExProgressFragment.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f96417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f96418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f96419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f96420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f96421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animation f96422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Animation f96423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f96424h = new e();

    private void e(g gVar) {
        gVar.d(this.f96422f);
        gVar.a(this.f96423g);
        gVar.e(this.f96417a);
    }

    private void f() {
        c cVar = new c();
        this.f96418b = cVar;
        this.f96419c = new f();
        this.f96420d = new d();
        this.f96421e = new b();
        e(cVar);
        e(this.f96419c);
        e(this.f96420d);
        e(this.f96421e);
    }

    private void m(ViewGroup viewGroup, int i10, View view) {
        if (view == null) {
            return;
        }
        view.setId(i10);
        View viewFindViewById = viewGroup.findViewById(i10);
        int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
        viewGroup.removeView(viewFindViewById);
        viewGroup.addView(view, iIndexOfChild);
        view.setVisibility(8);
    }

    public Animation g() {
        return AnimationUtils.loadAnimation(getActivity(), 17432576);
    }

    public Animation h() {
        return AnimationUtils.loadAnimation(getActivity(), R.anim.fade_out);
    }

    public View i(LayoutInflater layoutInflater) {
        return null;
    }

    public View j(LayoutInflater layoutInflater) {
        return null;
    }

    public View k(LayoutInflater layoutInflater) {
        return null;
    }

    public View l(LayoutInflater layoutInflater) {
        return null;
    }

    public void n(boolean z10) {
        g gVar = this.f96424h;
        g gVar2 = this.f96421e;
        if (gVar == gVar2) {
            return;
        }
        gVar2.b(z10);
        this.f96424h.c(z10);
        this.f96424h = this.f96421e;
    }

    public void o(boolean z10) {
        g gVar = this.f96424h;
        g gVar2 = this.f96418b;
        if (gVar == gVar2) {
            return;
        }
        gVar2.b(z10);
        this.f96424h.c(z10);
        this.f96424h = this.f96418b;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(b.i.C, viewGroup, false);
        this.f96417a = viewGroup2;
        this.f96422f = g();
        this.f96423g = h();
        f();
        return viewGroup2;
    }

    public void p(boolean z10) {
        g gVar = this.f96424h;
        g gVar2 = this.f96420d;
        if (gVar == gVar2) {
            return;
        }
        gVar2.b(z10);
        this.f96424h.c(z10);
        this.f96424h = this.f96420d;
    }

    public void q(boolean z10) {
        g gVar = this.f96424h;
        g gVar2 = this.f96419c;
        if (gVar == gVar2) {
            return;
        }
        gVar2.b(z10);
        this.f96424h.c(z10);
        this.f96424h = this.f96419c;
    }
}