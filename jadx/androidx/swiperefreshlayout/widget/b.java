package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.c1;
import androidx.annotation.o0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: CircularProgressDrawable.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f63337i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f63338j = 11.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f63339k = 3.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f63340l = 12;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f63341m = 6;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f63342n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f63343o = 7.5f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f63344p = 2.5f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f63345q = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f63346r = 5;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f63348t = 0.75f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f63349u = 0.5f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f63350v = 1332;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final float f63351w = 216.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final float f63352x = 0.8f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final float f63353y = 0.01f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final float f63354z = 0.20999998f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f63355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f63356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Resources f63357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animator f63358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f63359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f63360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Interpolator f63335g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Interpolator f63336h = new androidx.interpolator.view.animation.b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f63347s = {-16777216};

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f63361a;

        a(d dVar) {
            this.f63361a = dVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.H(fFloatValue, this.f63361a);
            b.this.e(fFloatValue, this.f63361a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    class C0613b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f63363a;

        C0613b(d dVar) {
            this.f63363a = dVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.e(1.0f, this.f63363a, true);
            this.f63363a.M();
            this.f63363a.v();
            b bVar = b.this;
            if (!bVar.f63360f) {
                bVar.f63359e += 1.0f;
                return;
            }
            bVar.f63360f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f63363a.I(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f63359e = 0.0f;
        }
    }

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final RectF f63365a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Paint f63366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Paint f63367c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Paint f63368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f63369e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f63370f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f63371g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f63372h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int[] f63373i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f63374j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f63375k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f63376l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f63377m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f63378n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Path f63379o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f63380p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f63381q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f63382r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f63383s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f63384t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f63385u;

        d() {
            Paint paint = new Paint();
            this.f63366b = paint;
            Paint paint2 = new Paint();
            this.f63367c = paint2;
            Paint paint3 = new Paint();
            this.f63368d = paint3;
            this.f63369e = 0.0f;
            this.f63370f = 0.0f;
            this.f63371g = 0.0f;
            this.f63372h = 5.0f;
            this.f63380p = 1.0f;
            this.f63384t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A(int i10) {
            this.f63368d.setColor(i10);
        }

        void B(float f10) {
            this.f63381q = f10;
        }

        void C(int i10) {
            this.f63385u = i10;
        }

        void D(ColorFilter colorFilter) {
            this.f63366b.setColorFilter(colorFilter);
        }

        void E(int i10) {
            this.f63374j = i10;
            this.f63385u = this.f63373i[i10];
        }

        void F(@o0 int[] iArr) {
            this.f63373i = iArr;
            E(0);
        }

        void G(float f10) {
            this.f63370f = f10;
        }

        void H(float f10) {
            this.f63371g = f10;
        }

        void I(boolean z10) {
            if (this.f63378n != z10) {
                this.f63378n = z10;
            }
        }

        void J(float f10) {
            this.f63369e = f10;
        }

        void K(Paint.Cap cap) {
            this.f63366b.setStrokeCap(cap);
        }

        void L(float f10) {
            this.f63372h = f10;
            this.f63366b.setStrokeWidth(f10);
        }

        void M() {
            this.f63375k = this.f63369e;
            this.f63376l = this.f63370f;
            this.f63377m = this.f63371g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f63365a;
            float f10 = this.f63381q;
            float fMin = (this.f63372h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f63382r * this.f63380p) / 2.0f, this.f63372h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f63369e;
            float f12 = this.f63371g;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f63370f + f12) * 360.0f) - f13;
            this.f63366b.setColor(this.f63385u);
            this.f63366b.setAlpha(this.f63384t);
            float f15 = this.f63372h / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f63368d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.f63366b);
            b(canvas, f13, f14, rectF);
        }

        void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f63378n) {
                Path path = this.f63379o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f63379o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f63382r * this.f63380p) / 2.0f;
                this.f63379o.moveTo(0.0f, 0.0f);
                this.f63379o.lineTo(this.f63382r * this.f63380p, 0.0f);
                Path path3 = this.f63379o;
                float f13 = this.f63382r;
                float f14 = this.f63380p;
                path3.lineTo((f13 * f14) / 2.0f, this.f63383s * f14);
                this.f63379o.offset((rectF.centerX() + fMin) - f12, (this.f63372h / 2.0f) + rectF.centerY());
                this.f63379o.close();
                this.f63367c.setColor(this.f63385u);
                this.f63367c.setAlpha(this.f63384t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f63379o, this.f63367c);
                canvas.restore();
            }
        }

        int c() {
            return this.f63384t;
        }

        float d() {
            return this.f63383s;
        }

        float e() {
            return this.f63380p;
        }

        float f() {
            return this.f63382r;
        }

        int g() {
            return this.f63368d.getColor();
        }

        float h() {
            return this.f63381q;
        }

        int[] i() {
            return this.f63373i;
        }

        float j() {
            return this.f63370f;
        }

        int k() {
            return this.f63373i[l()];
        }

        int l() {
            return (this.f63374j + 1) % this.f63373i.length;
        }

        float m() {
            return this.f63371g;
        }

        boolean n() {
            return this.f63378n;
        }

        float o() {
            return this.f63369e;
        }

        int p() {
            return this.f63373i[this.f63374j];
        }

        float q() {
            return this.f63376l;
        }

        float r() {
            return this.f63377m;
        }

        float s() {
            return this.f63375k;
        }

        Paint.Cap t() {
            return this.f63366b.getStrokeCap();
        }

        float u() {
            return this.f63372h;
        }

        void v() {
            E(l());
        }

        void w() {
            this.f63375k = 0.0f;
            this.f63376l = 0.0f;
            this.f63377m = 0.0f;
            J(0.0f);
            G(0.0f);
            H(0.0f);
        }

        void x(int i10) {
            this.f63384t = i10;
        }

        void y(float f10, float f11) {
            this.f63382r = (int) f10;
            this.f63383s = (int) f11;
        }

        void z(float f10) {
            if (f10 != this.f63380p) {
                this.f63380p = f10;
            }
        }
    }

    public b(@o0 Context context) {
        context.getClass();
        this.f63357c = context.getResources();
        d dVar = new d();
        this.f63355a = dVar;
        dVar.F(f63347s);
        E(f63344p);
        G();
    }

    private void A(float f10) {
        this.f63356b = f10;
    }

    private void B(float f10, float f11, float f12, float f13) {
        d dVar = this.f63355a;
        float f14 = this.f63357c.getDisplayMetrics().density;
        dVar.L(f11 * f14);
        dVar.B(f10 * f14);
        dVar.E(0);
        dVar.y(f12 * f14, f13 * f14);
    }

    private void G() {
        d dVar = this.f63355a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(dVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f63335g);
        valueAnimatorOfFloat.addListener(new C0613b(dVar));
        this.f63358d = valueAnimatorOfFloat;
    }

    private void a(float f10, d dVar) {
        H(f10, dVar);
        float fFloor = (float) (Math.floor(dVar.r() / f63352x) + 1.0d);
        dVar.J(androidx.appcompat.graphics.drawable.d.a(dVar.q() - 0.01f, dVar.s(), f10, dVar.s()));
        dVar.G(dVar.q());
        dVar.H(androidx.appcompat.graphics.drawable.d.a(fFloor, dVar.r(), f10, dVar.r()));
    }

    private int f(float f10, int i10, int i11) {
        return ((((i10 >> 24) & 255) + ((int) ((((i11 >> 24) & 255) - r0) * f10))) << 24) | ((((i10 >> 16) & 255) + ((int) ((((i11 >> 16) & 255) - r1) * f10))) << 16) | ((((i10 >> 8) & 255) + ((int) ((((i11 >> 8) & 255) - r2) * f10))) << 8) | ((i10 & 255) + ((int) (f10 * ((i11 & 255) - r8))));
    }

    private float p() {
        return this.f63356b;
    }

    public void C(float f10, float f11) {
        this.f63355a.J(f10);
        this.f63355a.G(f11);
        invalidateSelf();
    }

    public void D(@o0 Paint.Cap cap) {
        this.f63355a.K(cap);
        invalidateSelf();
    }

    public void E(float f10) {
        this.f63355a.L(f10);
        invalidateSelf();
    }

    public void F(int i10) {
        if (i10 == 0) {
            B(f63338j, f63339k, 12.0f, 6.0f);
        } else {
            B(f63343o, f63344p, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void H(float f10, d dVar) {
        if (f10 > 0.75f) {
            dVar.C(f((f10 - 0.75f) / 0.25f, dVar.p(), dVar.k()));
        } else {
            dVar.C(dVar.p());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f63356b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f63355a.a(canvas, bounds);
        canvas.restore();
    }

    void e(float f10, d dVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f63360f) {
            a(f10, dVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fR = dVar.r();
            if (f10 < 0.5f) {
                interpolation = dVar.s();
                interpolation2 = (f63336h.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fS = dVar.s() + 0.79f;
                interpolation = fS - (((1.0f - f63336h.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fS;
            }
            float f11 = (f63354z * f10) + fR;
            float f12 = (f10 + this.f63359e) * f63351w;
            dVar.J(interpolation);
            dVar.G(interpolation2);
            dVar.H(f11);
            this.f63356b = f12;
        }
    }

    public boolean g() {
        return this.f63355a.n();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f63355a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float h() {
        return this.f63355a.d();
    }

    public float i() {
        return this.f63355a.e();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f63358d.isRunning();
    }

    public float j() {
        return this.f63355a.f();
    }

    public int k() {
        return this.f63355a.g();
    }

    public float l() {
        return this.f63355a.h();
    }

    @o0
    public int[] m() {
        return this.f63355a.i();
    }

    public float n() {
        return this.f63355a.j();
    }

    public float o() {
        return this.f63355a.m();
    }

    public float q() {
        return this.f63355a.o();
    }

    @o0
    public Paint.Cap r() {
        return this.f63355a.t();
    }

    public float s() {
        return this.f63355a.u();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f63355a.x(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f63355a.D(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f63358d.cancel();
        this.f63355a.M();
        if (this.f63355a.j() != this.f63355a.o()) {
            this.f63360f = true;
            this.f63358d.setDuration(666L);
            this.f63358d.start();
        } else {
            this.f63355a.E(0);
            this.f63355a.w();
            this.f63358d.setDuration(1332L);
            this.f63358d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f63358d.cancel();
        this.f63356b = 0.0f;
        this.f63355a.I(false);
        this.f63355a.E(0);
        this.f63355a.w();
        invalidateSelf();
    }

    public void t(float f10, float f11) {
        this.f63355a.y(f10, f11);
        invalidateSelf();
    }

    public void u(boolean z10) {
        this.f63355a.I(z10);
        invalidateSelf();
    }

    public void v(float f10) {
        this.f63355a.z(f10);
        invalidateSelf();
    }

    public void w(int i10) {
        this.f63355a.A(i10);
        invalidateSelf();
    }

    public void x(float f10) {
        this.f63355a.B(f10);
        invalidateSelf();
    }

    public void y(@o0 int... iArr) {
        this.f63355a.F(iArr);
        this.f63355a.E(0);
        invalidateSelf();
    }

    public void z(float f10) {
        this.f63355a.H(f10);
        invalidateSelf();
    }
}