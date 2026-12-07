package com.google.android.material.divider;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.l;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.camera.camera2.internal.y4;
import androidx.core.content.e;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.c0;
import com.google.android.material.resources.c;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialDividerItemDecoration extends RecyclerView.o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f79236i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f79237j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f79238k = a.n.lk;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private Drawable f79239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private int f79241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f79244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f79245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f79246h;

    public MaterialDividerItemDecoration(@o0 Context context, int i10) {
        this(context, null, i10);
    }

    private void f(@o0 Canvas canvas, @o0 RecyclerView recyclerView) {
        int height;
        int paddingTop;
        int i10;
        int i11;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int i12 = paddingTop + this.f79243e;
        int i13 = height - this.f79244f;
        boolean z10 = recyclerView.getLayoutDirection() == 1;
        int childCount = recyclerView.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = recyclerView.getChildAt(i14);
            if (y(recyclerView, childAt)) {
                recyclerView.M0().c0(childAt, this.f79246h);
                int iRound = Math.round(childAt.getTranslationX());
                if (z10) {
                    i11 = this.f79246h.left + iRound;
                    i10 = this.f79240b + i11;
                } else {
                    i10 = iRound + this.f79246h.right;
                    i11 = i10 - this.f79240b;
                }
                this.f79239a.setBounds(i11, i12, i10, i13);
                this.f79239a.setAlpha(Math.round(childAt.getAlpha() * 255.0f));
                this.f79239a.draw(canvas);
            }
        }
        canvas.restore();
    }

    private void g(@o0 Canvas canvas, @o0 RecyclerView recyclerView) {
        int width;
        int paddingLeft;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        boolean z10 = recyclerView.getLayoutDirection() == 1;
        int i10 = paddingLeft + (z10 ? this.f79244f : this.f79243e);
        int i11 = width - (z10 ? this.f79243e : this.f79244f);
        int childCount = recyclerView.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = recyclerView.getChildAt(i12);
            if (y(recyclerView, childAt)) {
                recyclerView.M0().c0(childAt, this.f79246h);
                int iRound = Math.round(childAt.getTranslationY()) + this.f79246h.bottom;
                this.f79239a.setBounds(i10, iRound - this.f79240b, i11, iRound);
                this.f79239a.setAlpha(Math.round(childAt.getAlpha() * 255.0f));
                this.f79239a.draw(canvas);
            }
        }
        canvas.restore();
    }

    private boolean y(@o0 RecyclerView recyclerView, @o0 View view) {
        int iW0 = recyclerView.w0(view);
        RecyclerView.h hVarT0 = recyclerView.t0();
        return iW0 != -1 && (!(hVarT0 != null && iW0 == hVarT0.getItemCount() - 1) || this.f79245g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void getItemOffsets(@o0 Rect rect, @o0 View view, @o0 RecyclerView recyclerView, @o0 RecyclerView.a0 a0Var) {
        rect.set(0, 0, 0, 0);
        if (y(recyclerView, view)) {
            if (this.f79242d == 1) {
                rect.bottom = this.f79240b;
            } else if (recyclerView.getLayoutDirection() == 1) {
                rect.left = this.f79240b;
            } else {
                rect.right = this.f79240b;
            }
        }
    }

    @l
    public int h() {
        return this.f79241c;
    }

    @u0
    public int i() {
        return this.f79244f;
    }

    @u0
    public int j() {
        return this.f79243e;
    }

    @u0
    public int k() {
        return this.f79240b;
    }

    public int l() {
        return this.f79242d;
    }

    public boolean m() {
        return this.f79245g;
    }

    public void n(@l int i10) {
        this.f79241c = i10;
        Drawable drawable = this.f79239a;
        this.f79239a = drawable;
        drawable.setTint(i10);
    }

    public void o(@o0 Context context, @n int i10) {
        n(e.getColor(context, i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDraw(@o0 Canvas canvas, @o0 RecyclerView recyclerView, @o0 RecyclerView.a0 a0Var) {
        if (recyclerView.M0() == null) {
            return;
        }
        if (this.f79242d == 1) {
            g(canvas, recyclerView);
        } else {
            f(canvas, recyclerView);
        }
    }

    public void p(@u0 int i10) {
        this.f79244f = i10;
    }

    public void q(@o0 Context context, @q int i10) {
        p(context.getResources().getDimensionPixelOffset(i10));
    }

    public void r(@u0 int i10) {
        this.f79243e = i10;
    }

    public void s(@o0 Context context, @q int i10) {
        r(context.getResources().getDimensionPixelOffset(i10));
    }

    public void t(@u0 int i10) {
        this.f79240b = i10;
    }

    public void u(@o0 Context context, @q int i10) {
        t(context.getResources().getDimensionPixelSize(i10));
    }

    public void v(boolean z10) {
        this.f79245g = z10;
    }

    public void w(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(y4.a("Invalid orientation: ", i10, ". It should be either HORIZONTAL or VERTICAL"));
        }
        this.f79242d = i10;
    }

    protected boolean x(int i10, @q0 RecyclerView.h<?> hVar) {
        return true;
    }

    public MaterialDividerItemDecoration(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        this(context, attributeSet, a.c.U8, i10);
    }

    public MaterialDividerItemDecoration(@o0 Context context, @q0 AttributeSet attributeSet, int i10, int i11) {
        this.f79246h = new Rect();
        TypedArray typedArrayK = c0.k(context, attributeSet, a.o.F7, i10, f79238k, new int[0]);
        this.f79241c = c.a(context, typedArrayK, a.o.G7).getDefaultColor();
        this.f79240b = typedArrayK.getDimensionPixelSize(a.o.J7, context.getResources().getDimensionPixelSize(a.f.Td));
        this.f79243e = typedArrayK.getDimensionPixelOffset(a.o.I7, 0);
        this.f79244f = typedArrayK.getDimensionPixelOffset(a.o.H7, 0);
        this.f79245g = typedArrayK.getBoolean(a.o.K7, true);
        typedArrayK.recycle();
        this.f79239a = new ShapeDrawable();
        n(this.f79241c);
        w(i11);
    }
}