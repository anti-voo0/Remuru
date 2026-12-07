package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.ui.u0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f57830e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f57831f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f57832g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f57833h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f57834i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f57835j = 0.01f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f57836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private b f57837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f57838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f57839d;

    public interface b {
        void a(float f10, float f11, boolean z10);
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f57840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f57841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f57842c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f57843d;

        private c() {
        }

        public void a(float f10, float f11, boolean z10) {
            this.f57840a = f10;
            this.f57841b = f11;
            this.f57842c = z10;
            if (this.f57843d) {
                return;
            }
            this.f57843d = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f57843d = false;
            if (AspectRatioFrameLayout.this.f57837b == null) {
                return;
            }
            AspectRatioFrameLayout.this.f57837b.a(this.f57840a, this.f57841b, this.f57842c);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public int b() {
        return this.f57839d;
    }

    public void c(float f10) {
        if (this.f57838c != f10) {
            this.f57838c = f10;
            requestLayout();
        }
    }

    public void d(@androidx.annotation.q0 b bVar) {
        this.f57837b = bVar;
    }

    public void e(int i10) {
        if (this.f57839d != i10) {
            this.f57839d = i10;
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        float f10;
        float f11;
        super.onMeasure(i10, i11);
        if (this.f57838c <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth;
        float f13 = measuredHeight;
        float f14 = f12 / f13;
        float f15 = (this.f57838c / f14) - 1.0f;
        if (Math.abs(f15) <= 0.01f) {
            this.f57836a.a(this.f57838c, f14, false);
            return;
        }
        int i12 = this.f57839d;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    f10 = this.f57838c;
                } else if (i12 == 4) {
                    if (f15 > 0.0f) {
                        f10 = this.f57838c;
                    } else {
                        f11 = this.f57838c;
                    }
                }
                measuredWidth = (int) (f13 * f10);
            } else {
                f11 = this.f57838c;
            }
            measuredHeight = (int) (f12 / f11);
        } else if (f15 > 0.0f) {
            f11 = this.f57838c;
            measuredHeight = (int) (f12 / f11);
        } else {
            f10 = this.f57838c;
            measuredWidth = (int) (f13 * f10);
        }
        this.f57836a.a(this.f57838c, f14, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public AspectRatioFrameLayout(Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57839d = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, u0.m.f58473a, 0, 0);
            try {
                this.f57839d = typedArrayObtainStyledAttributes.getInt(u0.m.f58476b, 0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f57836a = new c();
    }
}