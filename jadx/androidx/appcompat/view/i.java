package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.c1;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import java.util.ArrayList;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f1988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m2 f1989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1990e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1987b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n2 f1991f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<l2> f1986a = new ArrayList<>();

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
    class a extends n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1992a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1993b = 0;

        a() {
        }

        @Override // androidx.core.view.n2, androidx.core.view.m2
        public void b(View view) {
            int i10 = this.f1993b + 1;
            this.f1993b = i10;
            if (i10 == i.this.f1986a.size()) {
                m2 m2Var = i.this.f1989d;
                if (m2Var != null) {
                    m2Var.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.n2, androidx.core.view.m2
        public void c(View view) {
            if (this.f1992a) {
                return;
            }
            this.f1992a = true;
            m2 m2Var = i.this.f1989d;
            if (m2Var != null) {
                m2Var.c(null);
            }
        }

        void d() {
            this.f1993b = 0;
            this.f1992a = false;
            i.this.b();
        }
    }

    public void a() {
        if (this.f1990e) {
            ArrayList<l2> arrayList = this.f1986a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                l2 l2Var = arrayList.get(i10);
                i10++;
                l2Var.d();
            }
            this.f1990e = false;
        }
    }

    void b() {
        this.f1990e = false;
    }

    public i c(l2 l2Var) {
        if (!this.f1990e) {
            this.f1986a.add(l2Var);
        }
        return this;
    }

    public i d(l2 l2Var, l2 l2Var2) {
        this.f1986a.add(l2Var);
        l2Var2.v(l2Var.e());
        this.f1986a.add(l2Var2);
        return this;
    }

    public i e(long j10) {
        if (!this.f1990e) {
            this.f1987b = j10;
        }
        return this;
    }

    public i f(Interpolator interpolator) {
        if (!this.f1990e) {
            this.f1988c = interpolator;
        }
        return this;
    }

    public i g(m2 m2Var) {
        if (!this.f1990e) {
            this.f1989d = m2Var;
        }
        return this;
    }

    public void h() {
        if (this.f1990e) {
            return;
        }
        ArrayList<l2> arrayList = this.f1986a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            l2 l2Var = arrayList.get(i10);
            i10++;
            l2 l2Var2 = l2Var;
            long j10 = this.f1987b;
            if (j10 >= 0) {
                l2Var2.r(j10);
            }
            Interpolator interpolator = this.f1988c;
            if (interpolator != null) {
                l2Var2.s(interpolator);
            }
            if (this.f1989d != null) {
                l2Var2.t(this.f1991f);
            }
            l2Var2.x();
        }
        this.f1990e = true;
    }
}