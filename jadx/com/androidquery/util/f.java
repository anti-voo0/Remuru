package com.androidquery.util;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.view.View;
import android.widget.ProgressBar;

/* JADX INFO: compiled from: Progress.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ProgressBar f72927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ProgressDialog f72928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f72929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f72930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f72931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f72932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f72933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72934h;

    public f(Object obj) {
        if (obj instanceof ProgressBar) {
            this.f72927a = (ProgressBar) obj;
            return;
        }
        if (obj instanceof ProgressDialog) {
            this.f72928b = (ProgressDialog) obj;
        } else if (obj instanceof Activity) {
            this.f72929c = (Activity) obj;
        } else if (obj instanceof View) {
            this.f72930d = (View) obj;
        }
    }

    private void a(String str) {
        if (this.f72928b != null) {
            new com.androidquery.a(this.f72928b.getContext()).C(this.f72928b);
        }
        Activity activity = this.f72929c;
        if (activity != null) {
            activity.setProgressBarIndeterminateVisibility(false);
            this.f72929c.setProgressBarVisibility(false);
        }
        ProgressBar progressBar = this.f72927a;
        if (progressBar != null) {
            progressBar.setTag(d.f72922v, str);
            this.f72927a.setVisibility(0);
        }
        View view = this.f72927a;
        if (view == null) {
            view = this.f72930d;
        }
        if (view != null) {
            Object tag = view.getTag(d.f72922v);
            if (tag == null || tag.equals(str)) {
                view.setTag(d.f72922v, null);
                ProgressBar progressBar2 = this.f72927a;
                if (progressBar2 == null || !progressBar2.isIndeterminate()) {
                    return;
                }
                view.setVisibility(8);
            }
        }
    }

    private void h(Object obj, String str, boolean z10) {
        if (obj != null) {
            if (!(obj instanceof View)) {
                if (obj instanceof Dialog) {
                    Dialog dialog = (Dialog) obj;
                    com.androidquery.a aVar = new com.androidquery.a(dialog.getContext());
                    if (z10) {
                        aVar.y1(dialog);
                        return;
                    } else {
                        aVar.C(dialog);
                        return;
                    }
                }
                if (obj instanceof Activity) {
                    Activity activity = (Activity) obj;
                    activity.setProgressBarIndeterminateVisibility(z10);
                    activity.setProgressBarVisibility(z10);
                    if (z10) {
                        activity.setProgress(0);
                        return;
                    }
                    return;
                }
                return;
            }
            View view = (View) obj;
            ProgressBar progressBar = obj instanceof ProgressBar ? (ProgressBar) obj : null;
            if (z10) {
                view.setTag(d.f72922v, str);
                view.setVisibility(0);
                if (progressBar != null) {
                    progressBar.setProgress(0);
                    progressBar.setMax(100);
                    return;
                }
                return;
            }
            Object tag = view.getTag(d.f72922v);
            if (tag == null || tag.equals(str)) {
                view.setTag(d.f72922v, null);
                if (progressBar == null || !progressBar.isIndeterminate()) {
                    return;
                }
                view.setVisibility(8);
            }
        }
    }

    public void b() {
        ProgressBar progressBar = this.f72927a;
        if (progressBar != null) {
            progressBar.setProgress(progressBar.getMax());
        }
        ProgressDialog progressDialog = this.f72928b;
        if (progressDialog != null) {
            progressDialog.setProgress(progressDialog.getMax());
        }
        Activity activity = this.f72929c;
        if (activity != null) {
            activity.setProgress(9999);
        }
    }

    public void c(String str) {
        if (a.F()) {
            a(str);
        } else {
            this.f72934h = str;
            a.L(this);
        }
    }

    public void d(int i10) {
        int i11;
        ProgressBar progressBar = this.f72927a;
        if (progressBar != null) {
            progressBar.incrementProgressBy(this.f72931e ? 1 : i10);
        }
        ProgressDialog progressDialog = this.f72928b;
        if (progressDialog != null) {
            progressDialog.incrementProgressBy(this.f72931e ? 1 : i10);
        }
        Activity activity = this.f72929c;
        if (activity != null) {
            if (this.f72931e) {
                i11 = this.f72933g;
                this.f72933g = i11 + 1;
            } else {
                int i12 = this.f72933g + i10;
                this.f72933g = i12;
                i11 = (i12 * 10000) / this.f72932f;
            }
            if (i11 > 9999) {
                i11 = 9999;
            }
            activity.setProgress(i11);
        }
    }

    public void e() {
        ProgressBar progressBar = this.f72927a;
        if (progressBar != null) {
            progressBar.setProgress(0);
            this.f72927a.setMax(10000);
        }
        ProgressDialog progressDialog = this.f72928b;
        if (progressDialog != null) {
            progressDialog.setProgress(0);
            this.f72928b.setMax(10000);
        }
        Activity activity = this.f72929c;
        if (activity != null) {
            activity.setProgress(0);
        }
        this.f72931e = false;
        this.f72933g = 0;
        this.f72932f = 10000;
    }

    public void f(int i10) {
        if (i10 <= 0) {
            this.f72931e = true;
            i10 = 10000;
        }
        this.f72932f = i10;
        ProgressBar progressBar = this.f72927a;
        if (progressBar != null) {
            progressBar.setProgress(0);
            this.f72927a.setMax(i10);
        }
        ProgressDialog progressDialog = this.f72928b;
        if (progressDialog != null) {
            progressDialog.setProgress(0);
            this.f72928b.setMax(i10);
        }
    }

    public void g(String str) {
        e();
        if (this.f72928b != null) {
            new com.androidquery.a(this.f72928b.getContext()).y1(this.f72928b);
        }
        Activity activity = this.f72929c;
        if (activity != null) {
            activity.setProgressBarIndeterminateVisibility(true);
            this.f72929c.setProgressBarVisibility(true);
        }
        ProgressBar progressBar = this.f72927a;
        if (progressBar != null) {
            progressBar.setTag(d.f72922v, str);
            this.f72927a.setVisibility(0);
        }
        View view = this.f72930d;
        if (view != null) {
            view.setTag(d.f72922v, str);
            this.f72930d.setVisibility(0);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        a(this.f72934h);
    }
}