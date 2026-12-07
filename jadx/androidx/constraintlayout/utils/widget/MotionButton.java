package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.o0;
import androidx.annotation.x0;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.h;

/* JADX INFO: loaded from: classes2.dex */
public class MotionButton extends AppCompatButton {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f40825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f40826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Path f40827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ViewOutlineProvider f40828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    RectF f40829h;

    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), (Math.min(r3, r4) * MotionButton.this.f40825d) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), MotionButton.this.f40826e);
        }
    }

    public MotionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40825d = 0.0f;
        this.f40826e = Float.NaN;
        u(context, attributeSet);
    }

    private void u(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.Y8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.f41731j9) {
                    v(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == h.c.f41746k9) {
                    w(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(@o0 Canvas canvas) {
        super.draw(canvas);
    }

    public float q() {
        return this.f40826e;
    }

    public float r() {
        return this.f40825d;
    }

    @x0(21)
    public void v(float f10) {
        if (Float.isNaN(f10)) {
            this.f40826e = f10;
            float f11 = this.f40825d;
            this.f40825d = -1.0f;
            w(f11);
            return;
        }
        boolean z10 = this.f40826e != f10;
        this.f40826e = f10;
        if (f10 != 0.0f) {
            if (this.f40827f == null) {
                this.f40827f = new Path();
            }
            if (this.f40829h == null) {
                this.f40829h = new RectF();
            }
            if (this.f40828g == null) {
                b bVar = new b();
                this.f40828g = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f40829h.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f40827f.reset();
            Path path = this.f40827f;
            RectF rectF = this.f40829h;
            float f12 = this.f40826e;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    @x0(21)
    public void w(float f10) {
        boolean z10 = this.f40825d != f10;
        this.f40825d = f10;
        if (f10 != 0.0f) {
            if (this.f40827f == null) {
                this.f40827f = new Path();
            }
            if (this.f40829h == null) {
                this.f40829h = new RectF();
            }
            if (this.f40828g == null) {
                a aVar = new a();
                this.f40828g = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f40825d) / 2.0f;
            this.f40829h.set(0.0f, 0.0f, width, height);
            this.f40827f.reset();
            this.f40827f.addRoundRect(this.f40829h, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public MotionButton(Context context) {
        super(context, null);
        this.f40825d = 0.0f;
        this.f40826e = Float.NaN;
        setPadding(0, 0, 0, 0);
    }

    public MotionButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40825d = 0.0f;
        this.f40826e = Float.NaN;
        u(context, attributeSet);
    }
}