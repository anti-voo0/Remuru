package androidx.transition;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.p;

/* JADX INFO: compiled from: Scene.java */
/* JADX INFO: loaded from: classes3.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f63669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f63670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewGroup f63671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f63672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f63673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f63674f;

    public r(ViewGroup viewGroup) {
        this.f63670b = -1;
        this.f63671c = viewGroup;
    }

    public static r c(ViewGroup viewGroup) {
        return (r) viewGroup.getTag(p.a.f63661g);
    }

    public static r d(ViewGroup viewGroup, @androidx.annotation.j0 int i10, Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(p.a.f63666l);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(p.a.f63666l, sparseArray);
        }
        r rVar = (r) sparseArray.get(i10);
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(viewGroup, i10, context);
        sparseArray.put(i10, rVar2);
        return rVar2;
    }

    static void g(ViewGroup viewGroup, r rVar) {
        viewGroup.setTag(p.a.f63661g, rVar);
    }

    public void a() {
        if (this.f63670b > 0 || this.f63672d != null) {
            e().removeAllViews();
            if (this.f63670b > 0) {
                LayoutInflater.from(this.f63669a).inflate(this.f63670b, this.f63671c);
            } else {
                this.f63671c.addView(this.f63672d);
            }
        }
        Runnable runnable = this.f63673e;
        if (runnable != null) {
            runnable.run();
        }
        g(this.f63671c, this);
    }

    public void b() {
        Runnable runnable;
        if (c(this.f63671c) != this || (runnable = this.f63674f) == null) {
            return;
        }
        runnable.run();
    }

    public ViewGroup e() {
        return this.f63671c;
    }

    boolean f() {
        return this.f63670b > 0;
    }

    public void h(Runnable runnable) {
        this.f63673e = runnable;
    }

    public void i(Runnable runnable) {
        this.f63674f = runnable;
    }

    private r(ViewGroup viewGroup, int i10, Context context) {
        this.f63669a = context;
        this.f63671c = viewGroup;
        this.f63670b = i10;
    }

    public r(ViewGroup viewGroup, View view) {
        this.f63670b = -1;
        this.f63671c = viewGroup;
        this.f63672d = view;
    }
}