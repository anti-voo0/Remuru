package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: NestedScrollingParentHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f43859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f43860b;

    public c1(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f43859a | this.f43860b;
    }

    public void b(View view, View view2, int i10) {
        c(view, view2, i10, 0);
    }

    public void c(View view, View view2, int i10, int i11) {
        if (i11 == 1) {
            this.f43860b = i10;
        } else {
            this.f43859a = i10;
        }
    }

    public void d(View view) {
        e(view, 0);
    }

    public void e(View view, int i10) {
        if (i10 == 1) {
            this.f43860b = 0;
        } else {
            this.f43859a = 0;
        }
    }
}