package com.yqritc.recyclerviewflexibledivider;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.n;
import androidx.annotation.q;
import androidx.annotation.v;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: FlexibleDividerDecoration.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends RecyclerView.o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f95435j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f95436k = {R.attr.listDivider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected f f95437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected j f95438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected h f95439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f95440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected g f95441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected i f95442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f95443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f95444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f95445i;

    /* JADX INFO: renamed from: com.yqritc.recyclerviewflexibledivider.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
    class C1038a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Drawable f95446a;

        C1038a(final Drawable val$divider) {
            this.f95446a = val$divider;
        }

        @Override // com.yqritc.recyclerviewflexibledivider.a.g
        public Drawable a(int position, RecyclerView parent) {
            return this.f95446a;
        }
    }

    /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
    class b implements i {
        b() {
        }

        @Override // com.yqritc.recyclerviewflexibledivider.a.i
        public int a(int position, RecyclerView parent) {
            return 2;
        }
    }

    /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f95449a;

        static {
            int[] iArr = new int[f.values().length];
            f95449a = iArr;
            try {
                iArr[f.DRAWABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f95449a[f.PAINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f95449a[f.COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
    public static class d<T extends d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f95450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected Resources f95451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f95452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e f95453d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private g f95454e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private i f95455f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private j f95456g = new C1039a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f95457h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f95458i = false;

        /* JADX INFO: renamed from: com.yqritc.recyclerviewflexibledivider.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
        class C1039a implements j {
            C1039a() {
            }

            @Override // com.yqritc.recyclerviewflexibledivider.a.j
            public boolean a(int position, RecyclerView parent) {
                return false;
            }
        }

        /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
        class b implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Paint f95460a;

            b(final Paint val$paint) {
                this.f95460a = val$paint;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.a.h
            public Paint a(int position, RecyclerView parent) {
                return this.f95460a;
            }
        }

        /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
        class c implements e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f95462a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Integer f95463b;

            c(final int val$color, final Integer val$backgroundColor) {
                this.f95462a = val$color;
                this.f95463b = val$backgroundColor;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.a.e
            public int a(int position, RecyclerView parent) {
                return this.f95462a;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.a.e
            public Integer b(int position, RecyclerView parent) {
                return this.f95463b;
            }
        }

        /* JADX INFO: renamed from: com.yqritc.recyclerviewflexibledivider.a$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
        class C1040d implements g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Drawable f95465a;

            C1040d(final Drawable val$drawable) {
                this.f95465a = val$drawable;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.a.g
            public Drawable a(int position, RecyclerView parent) {
                return this.f95465a;
            }
        }

        /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
        class e implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f95467a;

            e(final int val$size) {
                this.f95467a = val$size;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.a.i
            public int a(int position, RecyclerView parent) {
                return this.f95467a;
            }
        }

        public d(Context context) {
            this.f95450a = context;
            this.f95451b = context.getResources();
        }

        protected void i() {
            if (this.f95452c != null) {
                if (this.f95453d != null) {
                    throw new IllegalArgumentException("Use setColor method of Paint class to specify line color. Do not provider ColorProvider if you set PaintProvider.");
                }
                if (this.f95455f != null) {
                    throw new IllegalArgumentException("Use setStrokeWidth method of Paint class to specify line size. Do not provider SizeProvider if you set PaintProvider.");
                }
            }
        }

        public T j(int i10, Integer num) {
            return (T) k(new c(i10, num));
        }

        public T k(e provider) {
            this.f95453d = provider;
            return this;
        }

        public T l(@n int i10) {
            return (T) j(androidx.core.content.e.getColor(this.f95450a, i10), null);
        }

        public T m(@n int i10, @n int i11) {
            return (T) j(androidx.core.content.e.getColor(this.f95450a, i10), Integer.valueOf(androidx.core.content.e.getColor(this.f95450a, i11)));
        }

        public T n(@v int i10) {
            return (T) o(androidx.core.content.e.getDrawable(this.f95450a, i10));
        }

        public T o(Drawable drawable) {
            return (T) p(new C1040d(drawable));
        }

        public T p(g provider) {
            this.f95454e = provider;
            return this;
        }

        public T q(Paint paint) {
            return (T) r(new b(paint));
        }

        public T r(h provider) {
            this.f95452c = provider;
            return this;
        }

        public T s(boolean positionInsideItem) {
            this.f95458i = positionInsideItem;
            return this;
        }

        public T t() {
            this.f95457h = true;
            return this;
        }

        public T u(int i10) {
            return (T) v(new e(i10));
        }

        public T v(i provider) {
            this.f95455f = provider;
            return this;
        }

        public T w(@q int i10) {
            return (T) u(this.f95451b.getDimensionPixelSize(i10));
        }

        public T x(j provider) {
            this.f95456g = provider;
            return this;
        }
    }

    /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
    public interface e {
        int a(int position, RecyclerView parent);

        Integer b(int position, RecyclerView parent);
    }

    /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
    protected enum f {
        DRAWABLE,
        PAINT,
        COLOR
    }

    /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
    public interface g {
        Drawable a(int position, RecyclerView parent);
    }

    /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
    public interface h {
        Paint a(int position, RecyclerView parent);
    }

    /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
    public interface i {
        int a(int position, RecyclerView parent);
    }

    /* JADX INFO: compiled from: FlexibleDividerDecoration.java */
    public interface j {
        boolean a(int position, RecyclerView parent);
    }

    protected a(d builder) {
        f fVar = f.DRAWABLE;
        this.f95437a = fVar;
        if (builder.f95452c != null) {
            this.f95437a = f.PAINT;
            this.f95439c = builder.f95452c;
        } else if (builder.f95453d != null) {
            this.f95437a = f.COLOR;
            this.f95440d = builder.f95453d;
            this.f95445i = new Paint();
            l(builder);
        } else {
            this.f95437a = fVar;
            if (builder.f95454e == null) {
                TypedArray typedArrayObtainStyledAttributes = builder.f95450a.obtainStyledAttributes(f95436k);
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
                this.f95441e = new C1038a(drawable);
            } else {
                this.f95441e = builder.f95454e;
            }
            this.f95442f = builder.f95455f;
        }
        this.f95438b = builder.f95456g;
        this.f95443g = builder.f95457h;
        this.f95444h = builder.f95458i;
    }

    private int h(int position, RecyclerView parent) {
        if (!(parent.M0() instanceof GridLayoutManager)) {
            return position;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) parent.M0();
        return gridLayoutManager.L3().getSpanGroupIndex(position, gridLayoutManager.H3());
    }

    private int i(RecyclerView parent) {
        if (!(parent.M0() instanceof GridLayoutManager)) {
            return 1;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) parent.M0();
        GridLayoutManager.b bVarL3 = gridLayoutManager.L3();
        int iH3 = gridLayoutManager.H3();
        int itemCount = parent.t0().getItemCount();
        for (int i10 = itemCount - 1; i10 >= 0; i10--) {
            if (bVarL3.getSpanIndex(i10, iH3) == 0) {
                return itemCount - i10;
            }
        }
        return 1;
    }

    private void l(d builder) {
        i iVar = builder.f95455f;
        this.f95442f = iVar;
        if (iVar == null) {
            this.f95442f = new b();
        }
    }

    private boolean m(int position, RecyclerView parent) {
        if (!(parent.M0() instanceof GridLayoutManager)) {
            return false;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) parent.M0();
        return gridLayoutManager.L3().getSpanIndex(position, gridLayoutManager.H3()) > 0;
    }

    protected abstract Rect f(int position, RecyclerView parent, View child);

    protected abstract Rect g(int position, RecyclerView parent, View child);

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void getItemOffsets(Rect rect, View v10, RecyclerView parent, RecyclerView.a0 state) {
        int iW0 = parent.w0(v10);
        int itemCount = parent.t0().getItemCount();
        int i10 = i(parent);
        if (this.f95443g || iW0 < itemCount - i10) {
            int iH = h(iW0, parent);
            this.f95438b.getClass();
            k(rect, iH, parent);
        }
    }

    protected boolean j(RecyclerView parent) {
        RecyclerView.LayoutManager layoutManagerM0 = parent.M0();
        if (layoutManagerM0 instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManagerM0).S2();
        }
        return false;
    }

    protected abstract void k(Rect outRect, int position, RecyclerView parent);

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDraw(Canvas c10, RecyclerView parent, RecyclerView.a0 state) {
        RecyclerView.h hVarT0 = parent.t0();
        if (hVarT0 == null) {
            return;
        }
        int itemCount = hVarT0.getItemCount();
        int i10 = i(parent);
        int childCount = parent.getChildCount();
        int i11 = -1;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = parent.getChildAt(i12);
            int iW0 = parent.w0(childAt);
            if (iW0 >= i11) {
                if ((this.f95443g || iW0 < itemCount - i10) && !m(iW0, parent)) {
                    int iH = h(iW0, parent);
                    this.f95438b.getClass();
                    Rect rectG = g(iH, parent, childAt);
                    int i13 = c.f95449a[this.f95437a.ordinal()];
                    if (i13 != 1) {
                        if (i13 == 2) {
                            Paint paintA = this.f95439c.a(iH, parent);
                            this.f95445i = paintA;
                            c10.drawLine(rectG.left, rectG.top, rectG.right, rectG.bottom, paintA);
                        } else if (i13 == 3) {
                            Integer numB = this.f95440d.b(iH, parent);
                            if (numB != null) {
                                Rect rectF = f(iH, parent, childAt);
                                this.f95445i.setColor(numB.intValue());
                                c10.drawLine(rectF.left, rectF.top, rectF.right, rectF.bottom, this.f95445i);
                            }
                            this.f95445i.setColor(this.f95440d.a(iH, parent));
                            this.f95445i.setStrokeWidth(this.f95442f.a(iH, parent));
                            c10.drawLine(rectG.left, rectG.top, rectG.right, rectG.bottom, this.f95445i);
                        }
                        i11 = iW0;
                    } else {
                        Drawable drawableA = this.f95441e.a(iH, parent);
                        drawableA.setBounds(rectG);
                        drawableA.draw(c10);
                        i11 = iW0;
                    }
                } else {
                    i11 = iW0;
                }
            }
        }
    }
}