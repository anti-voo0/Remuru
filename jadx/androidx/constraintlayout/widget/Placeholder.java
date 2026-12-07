package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.o0;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.h;

/* JADX INFO: loaded from: classes2.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f41027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f41028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41029c;

    public Placeholder(Context context) {
        super(context);
        this.f41027a = -1;
        this.f41028b = null;
        this.f41029c = 4;
        c(null);
    }

    private void c(AttributeSet attributeSet) {
        super.setVisibility(this.f41029c);
        this.f41027a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.Y3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.Z3) {
                    this.f41027a = typedArrayObtainStyledAttributes.getResourceId(index, this.f41027a);
                } else if (index == h.c.f41590a4) {
                    this.f41029c = typedArrayObtainStyledAttributes.getInt(index, this.f41029c);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public View a() {
        return this.f41028b;
    }

    public int b() {
        return this.f41029c;
    }

    public void d(int i10) {
        View viewFindViewById;
        if (this.f41027a == i10) {
            return;
        }
        View view = this.f41028b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.LayoutParams) this.f41028b.getLayoutParams()).f40942j0 = false;
            this.f41028b = null;
        }
        this.f41027a = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void e(int i10) {
        this.f41029c = i10;
    }

    public void f(ConstraintLayout constraintLayout) {
        if (this.f41028b == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f41028b.getLayoutParams();
        layoutParams2.f40966v0.c2(0);
        e.b bVarH = layoutParams.f40966v0.H();
        e.b bVar = e.b.FIXED;
        if (bVarH != bVar) {
            layoutParams.f40966v0.d2(layoutParams2.f40966v0.m0());
        }
        if (layoutParams.f40966v0.j0() != bVar) {
            layoutParams.f40966v0.z1(layoutParams2.f40966v0.D());
        }
        layoutParams2.f40966v0.c2(8);
    }

    public void g(ConstraintLayout constraintLayout) {
        if (this.f41027a == -1 && !isInEditMode()) {
            setVisibility(this.f41029c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f41027a);
        this.f41028b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams()).f40942j0 = true;
            this.f41028b.setVisibility(0);
            setVisibility(0);
        }
    }

    @Override // android.view.View
    public void onDraw(@o0 Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41027a = -1;
        this.f41028b = null;
        this.f41029c = 4;
        c(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41027a = -1;
        this.f41028b = null;
        this.f41029c = 4;
        c(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.f41027a = -1;
        this.f41028b = null;
        this.f41029c = 4;
        c(attributeSet);
    }
}