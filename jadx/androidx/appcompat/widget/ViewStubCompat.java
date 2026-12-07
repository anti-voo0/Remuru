package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.c1;
import d.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public final class ViewStubCompat extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeakReference<View> f2646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LayoutInflater f2647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f2648e;

    public interface a {
        void a(ViewStubCompat viewStubCompat, View view);
    }

    public ViewStubCompat(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int a() {
        return this.f2645b;
    }

    public LayoutInflater b() {
        return this.f2647d;
    }

    public int c() {
        return this.f2644a;
    }

    public View d() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.f2644a == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterFrom = this.f2647d;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(getContext());
        }
        View viewInflate = layoutInflaterFrom.inflate(this.f2644a, viewGroup, false);
        int i10 = this.f2645b;
        if (i10 != -1) {
            viewInflate.setId(i10);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewInflate, iIndexOfChild);
        }
        this.f2646c = new WeakReference<>(viewInflate);
        a aVar = this.f2648e;
        if (aVar != null) {
            aVar.a(this, viewInflate);
        }
        return viewInflate;
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@androidx.annotation.o0 Canvas canvas) {
    }

    public void e(int i10) {
        this.f2645b = i10;
    }

    public void f(LayoutInflater layoutInflater) {
        this.f2647d = layoutInflater;
    }

    public void g(int i10) {
        this.f2644a = i10;
    }

    public void h(a aVar) {
        this.f2648e = aVar;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        WeakReference<View> weakReference = this.f2646c;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i10);
            return;
        }
        super.setVisibility(i10);
        if (i10 == 0 || i10 == 4) {
            d();
        }
    }

    public ViewStubCompat(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2644a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.f96183i7, i10, 0);
        this.f2645b = typedArrayObtainStyledAttributes.getResourceId(a.m.f96210l7, -1);
        this.f2644a = typedArrayObtainStyledAttributes.getResourceId(a.m.f96201k7, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(a.m.f96192j7, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }
}