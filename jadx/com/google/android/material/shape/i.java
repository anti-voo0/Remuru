package com.google.android.material.shape;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import androidx.annotation.o0;

/* JADX INFO: compiled from: InterpolateOnScrollPositionChangeHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f80517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f80518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ScrollView f80519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f80520d = new int[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f80521e = new int[2];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewTreeObserver.OnScrollChangedListener f80522f = new a();

    /* JADX INFO: compiled from: InterpolateOnScrollPositionChangeHelper.java */
    class a implements ViewTreeObserver.OnScrollChangedListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            i.this.e();
        }
    }

    public i(View view, k kVar, ScrollView scrollView) {
        this.f80517a = view;
        this.f80518b = kVar;
        this.f80519c = scrollView;
    }

    public void a(ScrollView scrollView) {
        this.f80519c = scrollView;
    }

    public void b(k kVar) {
        this.f80518b = kVar;
    }

    public void c(@o0 ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.addOnScrollChangedListener(this.f80522f);
    }

    public void d(@o0 ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.removeOnScrollChangedListener(this.f80522f);
    }

    public void e() {
        ScrollView scrollView = this.f80519c;
        if (scrollView == null) {
            return;
        }
        if (scrollView.getChildCount() == 0) {
            throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
        }
        this.f80519c.getLocationInWindow(this.f80520d);
        this.f80519c.getChildAt(0).getLocationInWindow(this.f80521e);
        int top = (this.f80517a.getTop() - this.f80520d[1]) + this.f80521e[1];
        int height = this.f80517a.getHeight();
        int height2 = this.f80519c.getHeight();
        if (top < 0) {
            this.f80518b.E0(Math.max(0.0f, Math.min(1.0f, (top / height) + 1.0f)));
            this.f80517a.invalidate();
            return;
        }
        if (top + height > height2) {
            this.f80518b.E0(Math.max(0.0f, Math.min(1.0f, 1.0f - ((r0 - height2) / height))));
            this.f80517a.invalidate();
        } else if (this.f80518b.K() != 1.0f) {
            this.f80518b.E0(1.0f);
            this.f80517a.invalidate();
        }
    }
}