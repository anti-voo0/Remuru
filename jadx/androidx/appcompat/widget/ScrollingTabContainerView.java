package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.e2;
import com.google.android.material.navigation.NavigationBarView;
import d.a;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f2495l = "ScrollingTabContainerView";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Interpolator f2496m = new DecelerateInterpolator();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f2497n = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f2498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f2499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LinearLayoutCompat f2500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Spinner f2501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f2503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f2504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected ViewPropertyAnimator f2507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final e f2508k;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f2509a;

        a(View view) {
            this.f2509a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.f2509a.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.f2509a.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.f2498a = null;
        }
    }

    private class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f2500c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return ((d) ScrollingTabContainerView.this.f2500c.getChildAt(i10)).b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.g((ActionBar.e) getItem(i10), true);
            }
            ((d) view).a((ActionBar.e) getItem(i10));
            return view;
        }
    }

    private class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).b().g();
            int childCount = ScrollingTabContainerView.this.f2500c.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = ScrollingTabContainerView.this.f2500c.getChildAt(i10);
                childAt.setSelected(childAt == view);
            }
        }
    }

    private class d extends LinearLayout {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f2513g = "androidx.appcompat.app.ActionBar$Tab";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f2514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ActionBar.e f2515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f2516c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ImageView f2517d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f2518e;

        public d(Context context, ActionBar.e eVar, boolean z10) {
            super(context, null, a.b.f95547h);
            int[] iArr = {R.attr.background};
            this.f2514a = iArr;
            this.f2515b = eVar;
            w1 w1VarG = w1.G(context, null, iArr, a.b.f95547h, 0);
            if (w1VarG.C(0)) {
                setBackgroundDrawable(w1VarG.h(0));
            }
            w1VarG.I();
            if (z10) {
                setGravity(NavigationBarView.f79952q);
            }
            c();
        }

        public void a(ActionBar.e eVar) {
            this.f2515b = eVar;
            c();
        }

        public ActionBar.e b() {
            return this.f2515b;
        }

        public void c() {
            ActionBar.e eVar = this.f2515b;
            View viewB = eVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f2518e = viewB;
                TextView textView = this.f2516c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f2517d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f2517d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f2518e;
            if (view != null) {
                removeView(view);
                this.f2518e = null;
            }
            Drawable drawableC = eVar.c();
            CharSequence charSequenceF = eVar.f();
            if (drawableC != null) {
                if (this.f2517d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext(), null);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f2517d = appCompatImageView;
                }
                this.f2517d.setImageDrawable(drawableC);
                this.f2517d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f2517d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f2517d.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceF);
            if (zIsEmpty) {
                TextView textView2 = this.f2516c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f2516c.setText((CharSequence) null);
                }
            } else {
                if (this.f2516c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, a.b.f95553i);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f2516c = appCompatTextView;
                }
                this.f2516c.setText(charSequenceF);
                this.f2516c.setVisibility(0);
            }
            ImageView imageView3 = this.f2517d;
            if (imageView3 != null) {
                imageView3.setContentDescription(eVar.a());
            }
            e2.a.a(this, zIsEmpty ? eVar.a() : null);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (ScrollingTabContainerView.this.f2503f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = ScrollingTabContainerView.this.f2503f;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            boolean z11 = isSelected() != z10;
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }
    }

    protected class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2520a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2521b;

        protected e() {
        }

        public e a(ViewPropertyAnimator viewPropertyAnimator, int i10) {
            this.f2521b = i10;
            ScrollingTabContainerView.this.f2507j = viewPropertyAnimator;
            return this;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2520a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f2520a) {
                return;
            }
            ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
            scrollingTabContainerView.f2507j = null;
            scrollingTabContainerView.setVisibility(this.f2521b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.f2520a = false;
        }
    }

    public ScrollingTabContainerView(@androidx.annotation.o0 Context context) {
        super(context);
        this.f2508k = new e();
        setHorizontalScrollBarEnabled(false);
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        n(aVarB.f());
        this.f2504g = aVarB.e();
        LinearLayoutCompat linearLayoutCompatF = f();
        this.f2500c = linearLayoutCompatF;
        addView(linearLayoutCompatF, new ViewGroup.LayoutParams(-2, -1));
    }

    private Spinner e() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, a.b.f95577m);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    private LinearLayoutCompat f() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, a.b.f95541g);
        linearLayoutCompat.a0(true);
        linearLayoutCompat.Y(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        return linearLayoutCompat;
    }

    private boolean h() {
        Spinner spinner = this.f2501d;
        return spinner != null && spinner.getParent() == this;
    }

    private void i() {
        if (h()) {
            return;
        }
        if (this.f2501d == null) {
            this.f2501d = e();
        }
        removeView(this.f2500c);
        addView(this.f2501d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f2501d.getAdapter() == null) {
            this.f2501d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f2498a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f2498a = null;
        }
        this.f2501d.setSelection(this.f2506i);
    }

    private boolean j() {
        if (!h()) {
            return false;
        }
        removeView(this.f2501d);
        addView(this.f2500c, new ViewGroup.LayoutParams(-2, -1));
        o(this.f2501d.getSelectedItemPosition());
        return false;
    }

    public void a(ActionBar.e eVar, int i10, boolean z10) {
        d dVarG = g(eVar, false);
        this.f2500c.addView(dVarG, i10, new LinearLayoutCompat.LayoutParams(0, -1, 1.0f));
        Spinner spinner = this.f2501d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z10) {
            dVarG.setSelected(true);
        }
        if (this.f2502e) {
            requestLayout();
        }
    }

    public void b(ActionBar.e eVar, boolean z10) {
        d dVarG = g(eVar, false);
        this.f2500c.addView(dVarG, new LinearLayoutCompat.LayoutParams(0, -1, 1.0f));
        Spinner spinner = this.f2501d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z10) {
            dVarG.setSelected(true);
        }
        if (this.f2502e) {
            requestLayout();
        }
    }

    public void c(int i10) {
        View childAt = this.f2500c.getChildAt(i10);
        Runnable runnable = this.f2498a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f2498a = aVar;
        post(aVar);
    }

    public void d(int i10) {
        ViewPropertyAnimator viewPropertyAnimator = this.f2507j;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        if (i10 != 0) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = animate().alpha(0.0f);
            viewPropertyAnimatorAlpha.setDuration(200L);
            viewPropertyAnimatorAlpha.setInterpolator(f2496m);
            viewPropertyAnimatorAlpha.setListener(this.f2508k.a(viewPropertyAnimatorAlpha, i10));
            viewPropertyAnimatorAlpha.start();
            return;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAlpha2 = animate().alpha(1.0f);
        viewPropertyAnimatorAlpha2.setDuration(200L);
        viewPropertyAnimatorAlpha2.setInterpolator(f2496m);
        viewPropertyAnimatorAlpha2.setListener(this.f2508k.a(viewPropertyAnimatorAlpha2, i10));
        viewPropertyAnimatorAlpha2.start();
    }

    d g(ActionBar.e eVar, boolean z10) {
        d dVar = new d(getContext(), eVar, z10);
        if (z10) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f2505h));
            return dVar;
        }
        dVar.setFocusable(true);
        if (this.f2499b == null) {
            this.f2499b = new c();
        }
        dVar.setOnClickListener(this.f2499b);
        return dVar;
    }

    public void k() {
        this.f2500c.removeAllViews();
        Spinner spinner = this.f2501d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f2502e) {
            requestLayout();
        }
    }

    public void l(int i10) {
        this.f2500c.removeViewAt(i10);
        Spinner spinner = this.f2501d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f2502e) {
            requestLayout();
        }
    }

    public void m(boolean z10) {
        this.f2502e = z10;
    }

    public void n(int i10) {
        this.f2505h = i10;
        requestLayout();
    }

    public void o(int i10) {
        this.f2506i = i10;
        int childCount = this.f2500c.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.f2500c.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                c(i10);
            }
            i11++;
        }
        Spinner spinner = this.f2501d;
        if (spinner == null || i10 < 0) {
            return;
        }
        spinner.setSelection(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f2498a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(getContext());
        n(aVarB.f());
        this.f2504g = aVarB.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f2498a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((d) view).b().g();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        int childCount = this.f2500c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f2503f = -1;
        } else {
            if (childCount > 2) {
                this.f2503f = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f2503f = View.MeasureSpec.getSize(i10) / 2;
            }
            this.f2503f = Math.min(this.f2503f, this.f2504g);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f2505h, 1073741824);
        if (z10 || !this.f2502e) {
            j();
        } else {
            this.f2500c.measure(0, iMakeMeasureSpec);
            if (this.f2500c.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                i();
            } else {
                j();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        o(this.f2506i);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void p(int i10) {
        ((d) this.f2500c.getChildAt(i10)).c();
        Spinner spinner = this.f2501d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f2502e) {
            requestLayout();
        }
    }
}