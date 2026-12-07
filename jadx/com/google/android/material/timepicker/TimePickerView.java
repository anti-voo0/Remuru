package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.g1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.y1;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.timepicker.ClockFaceView;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Locale;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
class TimePickerView extends ConstraintLayout implements k {

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    static final String f81339w2 = "android.view.View";
    private final Chip H;
    private final Chip I;
    private final ClockHandView L;
    private final ClockFaceView M;
    private final MaterialButtonToggleGroup Q;
    private f Q1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final View.OnClickListener f81340p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private e f81341p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private d f81342p2;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.Q1 != null) {
                TimePickerView.this.Q1.f(((Integer) view.getTag(a.h.A2)).intValue());
            }
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            d dVar = TimePickerView.this.f81342p2;
            if (dVar == null) {
                return false;
            }
            dVar.b();
            return true;
        }
    }

    class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GestureDetector f81345a;

        c(GestureDetector gestureDetector) {
            this.f81345a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f81345a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    interface d {
        void b();
    }

    interface e {
        void e(int i10);
    }

    interface f {
        void f(int i10);
    }

    public TimePickerView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void b0(TimePickerView timePickerView, MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
        if (!z10) {
            timePickerView.getClass();
            return;
        }
        e eVar = timePickerView.f81341p1;
        if (eVar != null) {
            eVar.e(i10 == a.h.D0 ? 1 : 0);
        }
    }

    public static /* synthetic */ void c0(TimePickerView timePickerView) {
        f fVar;
        if (!timePickerView.I.isChecked() || (fVar = timePickerView.Q1) == null) {
            return;
        }
        fVar.f(12);
    }

    private void q0() {
        this.H.setTag(a.h.A2, 12);
        this.I.setTag(a.h.A2, 10);
        this.H.setOnClickListener(this.f81340p0);
        this.I.setOnClickListener(this.f81340p0);
        this.H.x0("android.view.View");
        this.I.x0("android.view.View");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void r0() {
        c cVar = new c(new GestureDetector(getContext(), new b()));
        this.H.setOnTouchListener(cVar);
        this.I.setOnTouchListener(cVar);
    }

    private void t0(Chip chip, boolean z10) {
        chip.setChecked(z10);
        chip.setAccessibilityLiveRegion(z10 ? 2 : 0);
    }

    @Override // com.google.android.material.timepicker.k
    public void a(int i10) {
        t0(this.H, i10 == 12);
        t0(this.I, i10 == 10);
    }

    @Override // com.google.android.material.timepicker.k
    @SuppressLint({"DefaultLocale"})
    public void b(int i10, int i11, int i12) {
        this.Q.c0(i10 == 1 ? a.h.D0 : a.h.C0);
        Locale locale = getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(i12));
        String str2 = String.format(locale, "%02d", Integer.valueOf(i11));
        if (!TextUtils.equals(this.H.getText(), str)) {
            this.H.setText(str);
        }
        if (TextUtils.equals(this.I.getText(), str2)) {
            return;
        }
        this.I.setText(str2);
    }

    @Override // com.google.android.material.timepicker.k
    public void c(String[] strArr, @g1 int i10) {
        this.M.c(strArr, i10);
    }

    @Override // com.google.android.material.timepicker.k
    public void d(float f10) {
        this.L.q(f10);
    }

    public void f0(ClockHandView.c cVar) {
        this.L.b(cVar);
    }

    int g0() {
        return this.M.n0();
    }

    public void h0(boolean z10) {
        this.L.n(z10);
    }

    void i0(int i10) {
        this.M.s0(i10);
    }

    public void j0(float f10, boolean z10) {
        this.L.r(f10, z10);
    }

    public void k0(androidx.core.view.a aVar) {
        y1.I1(this.H, aVar);
    }

    public void l0(androidx.core.view.a aVar) {
        y1.I1(this.I, aVar);
    }

    public void m0(ClockHandView.b bVar) {
        this.L.u(bVar);
    }

    void n0(@q0 d dVar) {
        this.f81342p2 = dVar;
    }

    void o0(e eVar) {
        this.f81341p1 = eVar;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@o0 View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.I.sendAccessibilityEvent(8);
        }
    }

    void p0(f fVar) {
        this.Q1 = fVar;
    }

    public void s0() {
        this.Q.setVisibility(0);
    }

    public TimePickerView(Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f81340p0 = new a();
        LayoutInflater.from(context).inflate(a.k.L, this);
        ClockFaceView clockFaceView = (ClockFaceView) findViewById(a.h.f105762z0);
        this.M = clockFaceView;
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(a.h.E0);
        this.Q = materialButtonToggleGroup;
        materialButtonToggleGroup.b0(new MaterialButtonToggleGroup.b() { // from class: com.google.android.material.timepicker.q
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.b
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i11, boolean z10) {
                TimePickerView.b0(this.f81446a, materialButtonToggleGroup2, i11, z10);
            }
        });
        this.H = (Chip) findViewById(a.h.J0);
        this.I = (Chip) findViewById(a.h.G0);
        this.L = (ClockHandView) findViewById(a.h.A0);
        clockFaceView.t0(new ClockFaceView.c() { // from class: com.google.android.material.timepicker.r
            @Override // com.google.android.material.timepicker.ClockFaceView.c
            public final void a() {
                TimePickerView.c0(this.f81447a);
            }
        });
        r0();
        q0();
    }
}