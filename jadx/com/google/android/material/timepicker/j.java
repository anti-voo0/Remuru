package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.accessibility.b0;
import com.google.android.material.timepicker.ClockHandView;
import com.google.android.material.timepicker.TimePickerView;
import k5.a;

/* JADX INFO: compiled from: TimePickerClockPresenter.java */
/* JADX INFO: loaded from: classes4.dex */
class j implements ClockHandView.c, TimePickerView.f, TimePickerView.e, ClockHandView.b, l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f81395f = {"12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f81396g = {"00", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f81397h = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f81398i = 30;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f81399j = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimePickerView f81400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeModel f81401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f81402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f81403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81404e = false;

    /* JADX INFO: compiled from: TimePickerClockPresenter.java */
    class a extends com.google.android.material.timepicker.a {
        a(Context context, int i10) {
            super(context, i10);
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.p1(view.getResources().getString(j.this.f81401b.c(), String.valueOf(j.this.f81401b.d())));
        }
    }

    /* JADX INFO: compiled from: TimePickerClockPresenter.java */
    class b extends com.google.android.material.timepicker.a {
        b(Context context, int i10) {
            super(context, i10);
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.p1(view.getResources().getString(a.m.X, String.valueOf(j.this.f81401b.f81336c)));
        }
    }

    public j(TimePickerView timePickerView, TimeModel timeModel) {
        this.f81400a = timePickerView;
        this.f81401b = timeModel;
        b();
    }

    private String[] i() {
        return this.f81401b.f81334a == 1 ? f81396g : f81395f;
    }

    private int j() {
        return (this.f81401b.d() * 30) % 360;
    }

    private void k(int i10, int i11) {
        TimeModel timeModel = this.f81401b;
        if (timeModel.f81336c == i11 && timeModel.f81335b == i10) {
            return;
        }
        this.f81400a.performHapticFeedback(4);
    }

    private void m() {
        TimeModel timeModel = this.f81401b;
        int i10 = 1;
        if (timeModel.f81337d == 10 && timeModel.f81334a == 1 && timeModel.f81335b >= 12) {
            i10 = 2;
        }
        this.f81400a.i0(i10);
    }

    private void n() {
        TimePickerView timePickerView = this.f81400a;
        TimeModel timeModel = this.f81401b;
        timePickerView.b(timeModel.f81338e, timeModel.d(), this.f81401b.f81336c);
    }

    private void o() {
        p(f81395f, "%d");
        p(f81396g, "%d");
        p(f81397h, "%02d");
    }

    private void p(String[] strArr, String str) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            strArr[i10] = TimeModel.b(this.f81400a.getResources(), strArr[i10], str);
        }
    }

    @Override // com.google.android.material.timepicker.l
    public void a() {
        this.f81400a.setVisibility(0);
    }

    @Override // com.google.android.material.timepicker.l
    public void b() {
        if (this.f81401b.f81334a == 0) {
            this.f81400a.s0();
        }
        this.f81400a.f0(this);
        this.f81400a.p0(this);
        this.f81400a.o0(this);
        this.f81400a.m0(this);
        o();
        invalidate();
    }

    @Override // com.google.android.material.timepicker.l
    public void c() {
        this.f81400a.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void d(float f10, boolean z10) {
        this.f81404e = true;
        TimeModel timeModel = this.f81401b;
        int i10 = timeModel.f81336c;
        int i11 = timeModel.f81335b;
        if (timeModel.f81337d == 10) {
            this.f81400a.j0(this.f81403d, false);
            AccessibilityManager accessibilityManager = (AccessibilityManager) androidx.core.content.e.getSystemService(this.f81400a.getContext(), AccessibilityManager.class);
            if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                l(12, true);
            }
        } else {
            int iRound = Math.round(f10);
            if (!z10) {
                this.f81401b.h(((iRound + 15) / 30) * 5);
                this.f81402c = this.f81401b.f81336c * 6;
            }
            this.f81400a.j0(this.f81402c, z10);
        }
        this.f81404e = false;
        n();
        k(i11, i10);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.e
    public void e(int i10) {
        this.f81401b.i(i10);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.f
    public void f(int i10) {
        l(i10, true);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void g(float f10, boolean z10) {
        if (this.f81404e || z10) {
            return;
        }
        TimeModel timeModel = this.f81401b;
        int i10 = timeModel.f81335b;
        int i11 = timeModel.f81336c;
        int iRound = Math.round(f10);
        TimeModel timeModel2 = this.f81401b;
        if (timeModel2.f81337d == 12) {
            timeModel2.h((iRound + 3) / 6);
            this.f81402c = (float) Math.floor(this.f81401b.f81336c * 6);
        } else {
            int i12 = (iRound + 15) / 30;
            if (timeModel2.f81334a == 1) {
                i12 %= 12;
                if (this.f81400a.g0() == 2) {
                    i12 += 12;
                }
            }
            this.f81401b.f(i12);
            this.f81403d = j();
        }
        n();
        k(i10, i11);
    }

    @Override // com.google.android.material.timepicker.l
    public void invalidate() {
        this.f81403d = j();
        TimeModel timeModel = this.f81401b;
        this.f81402c = timeModel.f81336c * 6;
        l(timeModel.f81337d, false);
        n();
    }

    void l(int i10, boolean z10) {
        boolean z11 = i10 == 12;
        this.f81400a.h0(z11);
        this.f81401b.f81337d = i10;
        this.f81400a.c(z11 ? f81397h : i(), z11 ? a.m.X : this.f81401b.c());
        m();
        this.f81400a.j0(z11 ? this.f81402c : this.f81403d, z10);
        this.f81400a.a(i10);
        this.f81400a.l0(new a(this.f81400a.getContext(), a.m.U));
        this.f81400a.k0(new b(this.f81400a.getContext(), a.m.W));
    }
}