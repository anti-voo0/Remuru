package com.yqritc.recyclerviewflexibledivider;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.q;
import androidx.core.view.y1;
import androidx.recyclerview.widget.RecyclerView;
import com.yqritc.recyclerviewflexibledivider.a;

/* JADX INFO: compiled from: HorizontalDividerItemDecoration.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends com.yqritc.recyclerviewflexibledivider.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC1043b f95469l;

    /* JADX INFO: compiled from: HorizontalDividerItemDecoration.java */
    public static class a extends a.d<a> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private InterfaceC1043b f95470j;

        /* JADX INFO: renamed from: com.yqritc.recyclerviewflexibledivider.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HorizontalDividerItemDecoration.java */
        class C1041a implements InterfaceC1043b {
            C1041a() {
            }

            @Override // com.yqritc.recyclerviewflexibledivider.b.InterfaceC1043b
            public int a(int position, RecyclerView parent) {
                return 0;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.b.InterfaceC1043b
            public int b(int position, RecyclerView parent) {
                return 0;
            }
        }

        /* JADX INFO: renamed from: com.yqritc.recyclerviewflexibledivider.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HorizontalDividerItemDecoration.java */
        class C1042b implements InterfaceC1043b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f95472a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f95473b;

            C1042b(final int val$leftMargin, final int val$rightMargin) {
                this.f95472a = val$leftMargin;
                this.f95473b = val$rightMargin;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.b.InterfaceC1043b
            public int a(int position, RecyclerView parent) {
                return this.f95473b;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.b.InterfaceC1043b
            public int b(int position, RecyclerView parent) {
                return this.f95472a;
            }
        }

        public a(Context context) {
            super(context);
            this.f95470j = new C1041a();
        }

        public a A(int horizontalMargin) {
            return B(horizontalMargin, horizontalMargin);
        }

        public a B(final int leftMargin, final int rightMargin) {
            return C(new C1042b(leftMargin, rightMargin));
        }

        public a C(InterfaceC1043b provider) {
            this.f95470j = provider;
            return this;
        }

        public a D(@q int horizontalMarginId) {
            return E(horizontalMarginId, horizontalMarginId);
        }

        public a E(@q int leftMarginId, @q int rightMarginId) {
            return B(this.f95451b.getDimensionPixelSize(leftMarginId), this.f95451b.getDimensionPixelSize(rightMarginId));
        }

        public b z() {
            i();
            return new b(this);
        }
    }

    /* JADX INFO: renamed from: com.yqritc.recyclerviewflexibledivider.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HorizontalDividerItemDecoration.java */
    public interface InterfaceC1043b {
        int a(int position, RecyclerView parent);

        int b(int position, RecyclerView parent);
    }

    protected b(a builder) {
        super(builder);
        this.f95469l = builder.f95470j;
    }

    private int n(int position, RecyclerView parent) {
        a.h hVar = this.f95439c;
        if (hVar != null) {
            return (int) hVar.a(position, parent).getStrokeWidth();
        }
        a.i iVar = this.f95442f;
        if (iVar != null) {
            return iVar.a(position, parent);
        }
        a.g gVar = this.f95441e;
        if (gVar != null) {
            return gVar.a(position, parent).getIntrinsicHeight();
        }
        throw new RuntimeException("failed to get size");
    }

    @Override // com.yqritc.recyclerviewflexibledivider.a
    protected Rect f(int position, RecyclerView parent, View child) {
        Rect rectG = g(position, parent, child);
        rectG.left -= this.f95469l.b(position, parent);
        rectG.right = this.f95469l.a(position, parent) + rectG.right;
        return rectG;
    }

    @Override // com.yqritc.recyclerviewflexibledivider.a
    protected Rect g(int position, RecyclerView parent, View child) {
        Rect rect = new Rect(0, 0, 0, 0);
        int iD0 = (int) y1.D0(child);
        int translationY = (int) child.getTranslationY();
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) child.getLayoutParams();
        rect.left = this.f95469l.b(position, parent) + parent.getPaddingLeft() + iD0;
        rect.right = ((parent.getWidth() - parent.getPaddingRight()) - this.f95469l.a(position, parent)) + iD0;
        int iN = n(position, parent);
        boolean zJ = j(parent);
        if (this.f95437a != a.f.DRAWABLE) {
            int i10 = iN / 2;
            if (zJ) {
                rect.top = ((child.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - i10) + translationY;
            } else {
                rect.top = child.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i10 + translationY;
            }
            rect.bottom = rect.top;
        } else if (zJ) {
            int top = (child.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + translationY;
            rect.bottom = top;
            rect.top = top - iN;
        } else {
            int bottom = child.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + translationY;
            rect.top = bottom;
            rect.bottom = bottom + iN;
        }
        if (this.f95444h) {
            if (zJ) {
                rect.top += iN;
                rect.bottom += iN;
                return rect;
            }
            rect.top -= iN;
            rect.bottom -= iN;
        }
        return rect;
    }

    @Override // com.yqritc.recyclerviewflexibledivider.a
    protected void k(Rect outRect, int position, RecyclerView parent) {
        if (this.f95444h) {
            outRect.set(0, 0, 0, 0);
        } else if (j(parent)) {
            outRect.set(0, n(position, parent), 0, 0);
        } else {
            outRect.set(0, 0, 0, n(position, parent));
        }
    }
}