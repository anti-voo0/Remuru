package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.shape.s;
import l5.a;

/* JADX INFO: compiled from: ShapeableDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public abstract class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    r f80706c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f80704a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f80705b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    RectF f80707d = new RectF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Path f80708e = new Path();

    @o0
    public static w a(@o0 View view) {
        return Build.VERSION.SDK_INT >= 33 ? new z(view) : new y(view);
    }

    private boolean d() {
        RectF rectF = this.f80707d;
        return rectF.left <= rectF.right && rectF.top <= rectF.bottom;
    }

    private void k() {
        r rVar;
        if (!d() || (rVar = this.f80706c) == null) {
            return;
        }
        s.a.f80654a.d(rVar, 1.0f, this.f80707d, this.f80708e);
    }

    abstract void b(@o0 View view);

    public boolean c() {
        return this.f80704a;
    }

    public void e(@o0 Canvas canvas, @o0 a.InterfaceC1207a interfaceC1207a) {
        if (!j() || this.f80708e.isEmpty()) {
            interfaceC1207a.a(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.f80708e);
        interfaceC1207a.a(canvas);
        canvas.restore();
    }

    public void f(@o0 View view, @o0 RectF rectF) {
        this.f80707d = rectF;
        k();
        b(view);
    }

    public void g(@o0 View view, @o0 r rVar) {
        this.f80706c = rVar;
        k();
        b(view);
    }

    public void h(@o0 View view, boolean z10) {
        if (z10 != this.f80704a) {
            this.f80704a = z10;
            b(view);
        }
    }

    public void i(@o0 View view, boolean z10) {
        this.f80705b = z10;
        b(view);
    }

    abstract boolean j();
}