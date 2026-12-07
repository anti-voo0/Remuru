package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.content.e;
import androidx.core.view.y1;

/* JADX INFO: compiled from: CircleImageView.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends ImageView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f63324c = 503316480;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f63325d = 1023410176;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f63326e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f63327f = 1.75f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f63328g = 3.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f63329h = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animation.AnimationListener f63330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f63331b;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircleImageView.java */
    private class C0612a extends OvalShape {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RadialGradient f63332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Paint f63333b = new Paint();

        C0612a(int i10) {
            a.this.f63331b = i10;
            a((int) rect().width());
        }

        private void a(int i10) {
            float f10 = i10 / 2;
            RadialGradient radialGradient = new RadialGradient(f10, f10, a.this.f63331b, new int[]{a.f63325d, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f63332a = radialGradient;
            this.f63333b.setShader(radialGradient);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = a.this.getWidth() / 2;
            float height = a.this.getHeight() / 2;
            canvas.drawCircle(width, height, width, this.f63333b);
            canvas.drawCircle(width, height, r0 - a.this.f63331b, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f10, float f11) {
            super.onResize(f10, f11);
            a((int) f10);
        }
    }

    a(Context context, int i10) {
        super(context);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        this.f63331b = (int) (f63328g * f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        y1.W1(this, f10 * 4.0f);
        shapeDrawable.getPaint().setColor(i10);
        y1.Q1(this, shapeDrawable);
    }

    private boolean a() {
        return true;
    }

    public void b(Animation.AnimationListener animationListener) {
        this.f63330a = animationListener;
    }

    public void c(int i10) {
        setBackgroundColor(e.getColor(getContext(), i10));
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f63330a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f63330a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i10);
        }
    }
}