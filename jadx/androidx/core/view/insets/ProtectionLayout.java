package androidx.core.view.insets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.h1;
import androidx.core.graphics.m;
import androidx.core.view.insets.e;
import java.util.ArrayList;
import java.util.List;
import k1.a;

/* JADX INFO: loaded from: classes2.dex */
public class ProtectionLayout extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f44042c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<e> f44043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f44044b;

    class a implements e.a.InterfaceC0373a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f44045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f44046b;

        a(FrameLayout.LayoutParams layoutParams, View view) {
            this.f44045a = layoutParams;
            this.f44046b = view;
        }

        @Override // androidx.core.view.insets.e.a.InterfaceC0373a
        public void a(Drawable drawable) {
            this.f44046b.setBackground(drawable);
        }

        @Override // androidx.core.view.insets.e.a.InterfaceC0373a
        public void b(int i10) {
            FrameLayout.LayoutParams layoutParams = this.f44045a;
            layoutParams.height = i10;
            this.f44046b.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.e.a.InterfaceC0373a
        public void c(boolean z10) {
            this.f44046b.setVisibility(z10 ? 0 : 4);
        }

        @Override // androidx.core.view.insets.e.a.InterfaceC0373a
        public void d(m mVar) {
            FrameLayout.LayoutParams layoutParams = this.f44045a;
            layoutParams.leftMargin = mVar.f43020a;
            layoutParams.topMargin = mVar.f43021b;
            layoutParams.rightMargin = mVar.f43022c;
            layoutParams.bottomMargin = mVar.f43023d;
            this.f44046b.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.e.a.InterfaceC0373a
        public void e(float f10) {
            this.f44046b.setAlpha(f10);
        }

        @Override // androidx.core.view.insets.e.a.InterfaceC0373a
        public void f(int i10) {
            FrameLayout.LayoutParams layoutParams = this.f44045a;
            layoutParams.width = i10;
            this.f44046b.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.e.a.InterfaceC0373a
        public void g(float f10) {
            this.f44046b.setTranslationX(f10);
        }

        @Override // androidx.core.view.insets.e.a.InterfaceC0373a
        public void h(float f10) {
            this.f44046b.setTranslationY(f10);
        }
    }

    public ProtectionLayout(Context context) {
        super(context);
        this.f44043a = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(Context context, int i10, e eVar) {
        int iQ;
        int i11;
        int iM;
        e.a aVarJ = eVar.j();
        int iM2 = eVar.m();
        int i12 = -1;
        if (iM2 != 1) {
            if (iM2 == 2) {
                iM = aVarJ.m();
                i11 = 48;
            } else if (iM2 == 4) {
                iQ = aVarJ.q();
                i11 = 5;
            } else {
                if (iM2 != 8) {
                    throw new IllegalArgumentException("Unexpected side: " + eVar.m());
                }
                iM = aVarJ.m();
                i11 = 80;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, iM, i11);
            m mVarN = aVarJ.n();
            layoutParams.leftMargin = mVarN.f43020a;
            layoutParams.topMargin = mVarN.f43021b;
            layoutParams.rightMargin = mVarN.f43022c;
            layoutParams.bottomMargin = mVarN.f43023d;
            View view = new View(context);
            view.setTag(f44042c);
            view.setTranslationX(aVarJ.o());
            view.setTranslationY(aVarJ.p());
            view.setAlpha(aVarJ.k());
            view.setVisibility(aVarJ.r() ? 0 : 4);
            view.setBackground(aVarJ.l());
            aVarJ.t(new a(layoutParams, view));
            addView(view, i10, layoutParams);
        }
        iQ = aVarJ.q();
        i11 = 3;
        i12 = iQ;
        iM = -1;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i12, iM, i11);
        m mVarN2 = aVarJ.n();
        layoutParams2.leftMargin = mVarN2.f43020a;
        layoutParams2.topMargin = mVarN2.f43021b;
        layoutParams2.rightMargin = mVarN2.f43022c;
        layoutParams2.bottomMargin = mVarN2.f43023d;
        View view2 = new View(context);
        view2.setTag(f44042c);
        view2.setTranslationX(aVarJ.o());
        view2.setTranslationY(aVarJ.p());
        view2.setAlpha(aVarJ.k());
        view2.setVisibility(aVarJ.r() ? 0 : 4);
        view2.setBackground(aVarJ.l());
        aVarJ.t(new a(layoutParams2, view2));
        addView(view2, i10, layoutParams2);
    }

    private void b() {
        if (this.f44043a.isEmpty()) {
            return;
        }
        this.f44044b = new f(c(), this.f44043a);
        int childCount = getChildCount();
        int i10 = this.f44044b.i();
        for (int i11 = 0; i11 < i10; i11++) {
            a(getContext(), i11 + childCount, this.f44044b.h(i11));
        }
    }

    private i c() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(a.e.f104286p0);
        if (tag instanceof i) {
            return (i) tag;
        }
        i iVar = new i(viewGroup);
        viewGroup.setTag(a.e.f104286p0, iVar);
        return iVar;
    }

    private void d() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(a.e.f104286p0);
        if (tag instanceof i) {
            i iVar = (i) tag;
            if (iVar.k()) {
                return;
            }
            iVar.h();
            viewGroup.setTag(a.e.f104286p0, null);
        }
    }

    private void e() {
        if (this.f44044b != null) {
            removeViews(getChildCount() - this.f44044b.i(), this.f44044b.i());
            int i10 = this.f44044b.i();
            for (int i11 = 0; i11 < i10; i11++) {
                this.f44044b.h(i11).j().t(null);
            }
            this.f44044b.g();
            this.f44044b = null;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f44042c) {
            f fVar = this.f44044b;
            int childCount = getChildCount() - (fVar != null ? fVar.i() : 0);
            if (i10 > childCount || i10 < 0) {
                i10 = childCount;
            }
        }
        super.addView(view, i10, layoutParams);
    }

    public void f(List<e> list) {
        this.f44043a.clear();
        this.f44043a.addAll(list);
        if (isAttachedToWindow()) {
            e();
            b();
            requestApplyInsets();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f44044b != null) {
            e();
        }
        b();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
        d();
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, @androidx.annotation.f int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11) {
        super(context, attributeSet, i10, i11);
        this.f44043a = new ArrayList();
    }

    public ProtectionLayout(Context context, List<e> list) {
        super(context);
        this.f44043a = new ArrayList();
        f(list);
    }
}