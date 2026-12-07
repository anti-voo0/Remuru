package com.google.android.material.circularreveal;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.circularreveal.c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: CircularRevealHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final boolean f78624k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f78625l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f78626m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f78627n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f78628o = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f78629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final View f78630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final Path f78631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final Paint f78632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final Paint f78633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private c.e f78634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private Drawable f78635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Paint f78636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f78637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f78638j;

    /* JADX INFO: compiled from: CircularRevealHelper.java */
    public interface a {
        void e(Canvas canvas);

        boolean h();
    }

    /* JADX INFO: renamed from: com.google.android.material.circularreveal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircularRevealHelper.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0832b {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f78629a = aVar;
        View view = (View) aVar;
        this.f78630b = view;
        view.setWillNotDraw(false);
        this.f78631c = new Path();
        this.f78632d = new Paint(7);
        Paint paint = new Paint(1);
        this.f78633e = paint;
        paint.setColor(0);
    }

    private void d(@o0 Canvas canvas, int i10, float f10) {
        this.f78636h.setColor(i10);
        this.f78636h.setStrokeWidth(f10);
        c.e eVar = this.f78634f;
        canvas.drawCircle(eVar.f78644a, eVar.f78645b, eVar.f78646c - (f10 / 2.0f), this.f78636h);
    }

    private void e(@o0 Canvas canvas) {
        this.f78629a.e(canvas);
        if (r()) {
            c.e eVar = this.f78634f;
            canvas.drawCircle(eVar.f78644a, eVar.f78645b, eVar.f78646c, this.f78633e);
        }
        if (p()) {
            d(canvas, -16777216, 10.0f);
            d(canvas, -65536, 5.0f);
        }
        f(canvas);
    }

    private void f(@o0 Canvas canvas) {
        if (q()) {
            Rect bounds = this.f78635g.getBounds();
            float fWidth = this.f78634f.f78644a - (bounds.width() / 2.0f);
            float fHeight = this.f78634f.f78645b - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.f78635g.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    private float i(@o0 c.e eVar) {
        return p5.a.c(eVar.f78644a, eVar.f78645b, 0.0f, 0.0f, this.f78630b.getWidth(), this.f78630b.getHeight());
    }

    private void k() {
        this.f78630b.invalidate();
    }

    private boolean p() {
        c.e eVar = this.f78634f;
        return !(eVar == null || eVar.a());
    }

    private boolean q() {
        return (this.f78637i || this.f78635g == null || this.f78634f == null) ? false : true;
    }

    private boolean r() {
        return (this.f78637i || Color.alpha(this.f78633e.getColor()) == 0) ? false : true;
    }

    public void a() {
    }

    public void b() {
    }

    public void c(@o0 Canvas canvas) {
        Canvas canvas2;
        if (p()) {
            this.f78629a.e(canvas);
            if (r()) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, this.f78630b.getWidth(), this.f78630b.getHeight(), this.f78633e);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            this.f78629a.e(canvas2);
            if (r()) {
                canvas2.drawRect(0.0f, 0.0f, this.f78630b.getWidth(), this.f78630b.getHeight(), this.f78633e);
            }
        }
        f(canvas2);
    }

    @q0
    public Drawable g() {
        return this.f78635g;
    }

    @l
    public int h() {
        return this.f78633e.getColor();
    }

    @q0
    public c.e j() {
        c.e eVar = this.f78634f;
        if (eVar == null) {
            return null;
        }
        c.e eVar2 = new c.e(eVar);
        if (eVar2.a()) {
            eVar2.f78646c = i(eVar2);
        }
        return eVar2;
    }

    public boolean l() {
        return this.f78629a.h() && !p();
    }

    public void m(@q0 Drawable drawable) {
        this.f78635g = drawable;
        this.f78630b.invalidate();
    }

    public void n(@l int i10) {
        this.f78633e.setColor(i10);
        this.f78630b.invalidate();
    }

    public void o(@q0 c.e eVar) {
        if (eVar == null) {
            this.f78634f = null;
        } else {
            c.e eVar2 = this.f78634f;
            if (eVar2 == null) {
                this.f78634f = new c.e(eVar);
            } else {
                eVar2.c(eVar);
            }
            if (p5.a.f(eVar.f78646c, i(eVar), 1.0E-4f)) {
                this.f78634f.f78646c = Float.MAX_VALUE;
            }
        }
        k();
    }
}