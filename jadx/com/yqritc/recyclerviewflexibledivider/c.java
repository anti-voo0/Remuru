package com.yqritc.recyclerviewflexibledivider;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.q;
import androidx.core.view.y1;
import androidx.recyclerview.widget.RecyclerView;
import com.yqritc.recyclerviewflexibledivider.a;

/* JADX INFO: compiled from: VerticalDividerItemDecoration.java */
/* JADX INFO: loaded from: classes7.dex */
public class c extends com.yqritc.recyclerviewflexibledivider.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f95475l;

    /* JADX INFO: compiled from: VerticalDividerItemDecoration.java */
    public static class a extends a.d<a> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private b f95476j;

        /* JADX INFO: renamed from: com.yqritc.recyclerviewflexibledivider.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VerticalDividerItemDecoration.java */
        class C1044a implements b {
            C1044a() {
            }

            @Override // com.yqritc.recyclerviewflexibledivider.c.b
            public int a(int position, RecyclerView parent) {
                return 0;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.c.b
            public int b(int position, RecyclerView parent) {
                return 0;
            }
        }

        /* JADX INFO: compiled from: VerticalDividerItemDecoration.java */
        class b implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f95478a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f95479b;

            b(final int val$topMargin, final int val$bottomMargin) {
                this.f95478a = val$topMargin;
                this.f95479b = val$bottomMargin;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.c.b
            public int a(int position, RecyclerView parent) {
                return this.f95479b;
            }

            @Override // com.yqritc.recyclerviewflexibledivider.c.b
            public int b(int position, RecyclerView parent) {
                return this.f95478a;
            }
        }

        public a(Context context) {
            super(context);
            this.f95476j = new C1044a();
        }

        public a A(int verticalMargin) {
            return B(verticalMargin, verticalMargin);
        }

        public a B(final int topMargin, final int bottomMargin) {
            return C(new b(topMargin, bottomMargin));
        }

        public a C(b provider) {
            this.f95476j = provider;
            return this;
        }

        public a D(@q int verticalMarginId) {
            return E(verticalMarginId, verticalMarginId);
        }

        public a E(@q int topMarginId, @q int bottomMarginId) {
            return B(this.f95451b.getDimensionPixelSize(topMarginId), this.f95451b.getDimensionPixelSize(bottomMarginId));
        }

        public c z() {
            i();
            return new c(this);
        }
    }

    /* JADX INFO: compiled from: VerticalDividerItemDecoration.java */
    public interface b {
        int a(int position, RecyclerView parent);

        int b(int position, RecyclerView parent);
    }

    protected c(a builder) {
        super(builder);
        this.f95475l = builder.f95476j;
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
            return gVar.a(position, parent).getIntrinsicWidth();
        }
        throw new RuntimeException("failed to get size");
    }

    @Override // com.yqritc.recyclerviewflexibledivider.a
    protected Rect f(int position, RecyclerView parent, View child) {
        Rect rectG = g(position, parent, child);
        rectG.top -= this.f95475l.b(position, parent);
        rectG.bottom = this.f95475l.a(position, parent) + rectG.bottom;
        return rectG;
    }

    @Override // com.yqritc.recyclerviewflexibledivider.a
    protected Rect g(int position, RecyclerView parent, View child) {
        Rect rect = new Rect(0, 0, 0, 0);
        int iD0 = (int) y1.D0(child);
        int translationY = (int) child.getTranslationY();
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) child.getLayoutParams();
        rect.top = this.f95475l.b(position, parent) + parent.getPaddingTop() + translationY;
        rect.bottom = ((parent.getHeight() - parent.getPaddingBottom()) - this.f95475l.a(position, parent)) + translationY;
        int iN = n(position, parent);
        boolean zJ = j(parent);
        if (this.f95437a != a.f.DRAWABLE) {
            int i10 = iN / 2;
            if (zJ) {
                rect.left = ((child.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - i10) + iD0;
            } else {
                rect.left = child.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i10 + iD0;
            }
            rect.right = rect.left;
        } else if (zJ) {
            int left = (child.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + iD0;
            rect.right = left;
            rect.left = left - iN;
        } else {
            int right = child.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + iD0;
            rect.left = right;
            rect.right = right + iN;
        }
        if (this.f95444h) {
            if (zJ) {
                rect.left += iN;
                rect.right += iN;
                return rect;
            }
            rect.left -= iN;
            rect.right -= iN;
        }
        return rect;
    }

    @Override // com.yqritc.recyclerviewflexibledivider.a
    protected void k(Rect outRect, int position, RecyclerView parent) {
        if (this.f95444h) {
            outRect.set(0, 0, 0, 0);
        } else if (j(parent)) {
            outRect.set(n(position, parent), 0, 0, 0);
        } else {
            outRect.set(0, 0, n(position, parent), 0);
        }
    }
}