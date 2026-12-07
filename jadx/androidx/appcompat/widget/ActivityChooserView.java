package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.appcompat.widget.d;
import d.a;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class ActivityChooserView extends ViewGroup implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final f f2289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f2290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f2291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Drawable f2292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final FrameLayout f2293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ImageView f2294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final FrameLayout f2295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ImageView f2296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f2297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.core.view.b f2298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final DataSetObserver f2299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f2300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ListPopupWindow f2301m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    PopupWindow.OnDismissListener f2302n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f2303o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f2304p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2305q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2306r;

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static class InnerLayout extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int[] f2307a = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            w1 w1VarF = w1.F(context, attributeSet, f2307a);
            setBackgroundDrawable(w1VarF.h(0));
            w1VarF.I();
        }
    }

    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.f2289a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.f2289a.notifyDataSetInvalidated();
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ActivityChooserView.this.e()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.d().dismiss();
                    return;
                }
                ActivityChooserView.this.d().a();
                androidx.core.view.b bVar = ActivityChooserView.this.f2298j;
                if (bVar != null) {
                    bVar.m(true);
                }
            }
        }
    }

    class c extends View.AccessibilityDelegate {
        c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            androidx.core.view.accessibility.b0.t2(accessibilityNodeInfo).h1(true);
        }
    }

    class d extends x0 {
        d(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.x0
        public androidx.appcompat.view.menu.r b() {
            return ActivityChooserView.this.d();
        }

        @Override // androidx.appcompat.widget.x0
        protected boolean c() {
            ActivityChooserView.this.l();
            return true;
        }

        @Override // androidx.appcompat.widget.x0
        protected boolean d() {
            ActivityChooserView.this.b();
            return true;
        }
    }

    class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.n();
        }
    }

    private class f extends BaseAdapter {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f2313g = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f2314h = 4;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f2315i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f2316j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f2317k = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.appcompat.widget.d f2318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2319b = 4;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2320c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2321d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f2322e;

        f() {
        }

        public int a() {
            return this.f2318a.f();
        }

        public androidx.appcompat.widget.d b() {
            return this.f2318a;
        }

        public ResolveInfo c() {
            return this.f2318a.h();
        }

        public int d() {
            return this.f2318a.j();
        }

        public boolean e() {
            return this.f2320c;
        }

        public int f() {
            int i10 = this.f2319b;
            this.f2319b = Integer.MAX_VALUE;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = getCount();
            int iMax = 0;
            View view = null;
            for (int i11 = 0; i11 < count; i11++) {
                view = getView(i11, view, null);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, view.getMeasuredWidth());
            }
            this.f2319b = i10;
            return iMax;
        }

        public void g(androidx.appcompat.widget.d dVar) {
            androidx.appcompat.widget.d dVarB = ActivityChooserView.this.f2289a.b();
            if (dVarB != null && ActivityChooserView.this.isShown()) {
                dVarB.unregisterObserver(ActivityChooserView.this.f2299k);
            }
            this.f2318a = dVar;
            if (dVar != null && ActivityChooserView.this.isShown()) {
                dVar.registerObserver(ActivityChooserView.this.f2299k);
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int iF = this.f2318a.f();
            if (!this.f2320c && this.f2318a.h() != null) {
                iF--;
            }
            int iMin = Math.min(iF, this.f2319b);
            return this.f2322e ? iMin + 1 : iMin;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (!this.f2320c && this.f2318a.h() != null) {
                i10++;
            }
            return this.f2318a.e(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i10) {
            return (this.f2322e && i10 == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View viewInflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(a.j.f95876h, viewGroup, false);
                viewInflate.setId(1);
                ((TextView) viewInflate.findViewById(a.g.f95843s0)).setText(ActivityChooserView.this.getContext().getString(a.k.f95899e));
                return viewInflate;
            }
            if (view == null || view.getId() != a.g.H) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(a.j.f95876h, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(a.g.E);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i10);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(a.g.f95843s0)).setText(resolveInfo.loadLabel(packageManager));
            if (this.f2320c && i10 == 0 && this.f2321d) {
                view.setActivated(true);
                return view;
            }
            view.setActivated(false);
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        public void h(int i10) {
            if (this.f2319b != i10) {
                this.f2319b = i10;
                notifyDataSetChanged();
            }
        }

        public void i(boolean z10, boolean z11) {
            if (this.f2320c == z10 && this.f2321d == z11) {
                return;
            }
            this.f2320c = z10;
            this.f2321d = z11;
            notifyDataSetChanged();
        }

        public void j(boolean z10) {
            if (this.f2322e != z10) {
                this.f2322e = z10;
                notifyDataSetChanged();
            }
        }
    }

    private class g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        g() {
        }

        private void a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f2302n;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f2295g) {
                if (view != activityChooserView.f2293e) {
                    throw new IllegalArgumentException();
                }
                activityChooserView.f2303o = false;
                activityChooserView.m(activityChooserView.f2304p);
                return;
            }
            activityChooserView.b();
            Intent intentB = ActivityChooserView.this.f2289a.b().b(ActivityChooserView.this.f2289a.b().g(ActivityChooserView.this.f2289a.c()));
            if (intentB != null) {
                intentB.addFlags(524288);
                ActivityChooserView.this.getContext().startActivity(intentB);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            a();
            androidx.core.view.b bVar = ActivityChooserView.this.f2298j;
            if (bVar != null) {
                bVar.m(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            int itemViewType = ((f) adapterView.getAdapter()).getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.m(Integer.MAX_VALUE);
                return;
            }
            ActivityChooserView.this.b();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (activityChooserView.f2303o) {
                if (i10 > 0) {
                    activityChooserView.f2289a.b().r(i10);
                    return;
                }
                return;
            }
            if (!activityChooserView.f2289a.e()) {
                i10++;
            }
            Intent intentB = ActivityChooserView.this.f2289a.b().b(i10);
            if (intentB != null) {
                intentB.addFlags(524288);
                ActivityChooserView.this.getContext().startActivity(intentB);
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f2295g) {
                throw new IllegalArgumentException();
            }
            if (activityChooserView.f2289a.getCount() > 0) {
                ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                activityChooserView2.f2303o = true;
                activityChooserView2.m(activityChooserView2.f2304p);
            }
            return true;
        }
    }

    public ActivityChooserView(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.d.a
    @androidx.annotation.c1({c1.a.LIBRARY})
    public void a(androidx.appcompat.widget.d dVar) {
        this.f2289a.g(dVar);
        if (e()) {
            b();
            l();
        }
    }

    public boolean b() {
        if (!e()) {
            return true;
        }
        d().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f2300l);
        return true;
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public androidx.appcompat.widget.d c() {
        return this.f2289a.b();
    }

    ListPopupWindow d() {
        if (this.f2301m == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext());
            this.f2301m = listPopupWindow;
            listPopupWindow.q(this.f2289a);
            this.f2301m.S(this);
            this.f2301m.d0(true);
            this.f2301m.f0(this.f2290b);
            this.f2301m.e0(this.f2290b);
        }
        return this.f2301m;
    }

    public boolean e() {
        return d().c();
    }

    public void f(int i10) {
        this.f2306r = i10;
    }

    public void g(int i10) {
        this.f2294f.setContentDescription(getContext().getString(i10));
    }

    public void h(Drawable drawable) {
        this.f2294f.setImageDrawable(drawable);
    }

    public void i(int i10) {
        this.f2304p = i10;
    }

    public void j(PopupWindow.OnDismissListener onDismissListener) {
        this.f2302n = onDismissListener;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void k(androidx.core.view.b bVar) {
        this.f2298j = bVar;
    }

    public boolean l() {
        if (e() || !this.f2305q) {
            return false;
        }
        this.f2303o = false;
        m(this.f2304p);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void m(int i10) {
        if (this.f2289a.b() == null) {
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.f2300l);
        ?? r02 = this.f2295g.getVisibility() == 0 ? 1 : 0;
        int iA = this.f2289a.a();
        if (i10 == Integer.MAX_VALUE || iA <= i10 + r02) {
            this.f2289a.j(false);
            this.f2289a.h(i10);
        } else {
            this.f2289a.j(true);
            this.f2289a.h(i10 - 1);
        }
        ListPopupWindow listPopupWindowD = d();
        if (listPopupWindowD.c()) {
            return;
        }
        if (this.f2303o || r02 == 0) {
            this.f2289a.i(true, r02);
        } else {
            this.f2289a.i(false, false);
        }
        listPopupWindowD.U(Math.min(this.f2289a.f(), this.f2297i));
        listPopupWindowD.a();
        androidx.core.view.b bVar = this.f2298j;
        if (bVar != null) {
            bVar.m(true);
        }
        listPopupWindowD.k().setContentDescription(getContext().getString(a.k.f95900f));
        listPopupWindowD.k().setSelector(new ColorDrawable(0));
    }

    void n() {
        if (this.f2289a.getCount() > 0) {
            this.f2293e.setEnabled(true);
        } else {
            this.f2293e.setEnabled(false);
        }
        int iA = this.f2289a.a();
        int iD = this.f2289a.d();
        if (iA == 1 || (iA > 1 && iD > 0)) {
            this.f2295g.setVisibility(0);
            ResolveInfo resolveInfoC = this.f2289a.c();
            PackageManager packageManager = getContext().getPackageManager();
            this.f2296h.setImageDrawable(resolveInfoC.loadIcon(packageManager));
            if (this.f2306r != 0) {
                this.f2295g.setContentDescription(getContext().getString(this.f2306r, resolveInfoC.loadLabel(packageManager)));
            }
        } else {
            this.f2295g.setVisibility(8);
        }
        if (this.f2295g.getVisibility() == 0) {
            this.f2291c.setBackgroundDrawable(this.f2292d);
        } else {
            this.f2291c.setBackgroundDrawable(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        androidx.appcompat.widget.d dVarB = this.f2289a.b();
        if (dVarB != null) {
            dVarB.registerObserver(this.f2299k);
        }
        this.f2305q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.d dVarB = this.f2289a.b();
        if (dVarB != null) {
            dVarB.unregisterObserver(this.f2299k);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f2300l);
        }
        if (e()) {
            b();
        }
        this.f2305q = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f2291c.layout(0, 0, i12 - i10, i13 - i11);
        if (e()) {
            return;
        }
        b();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        View view = this.f2291c;
        if (this.f2295g.getVisibility() != 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11), 1073741824);
        }
        measureChild(view, i10, i11);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public ActivityChooserView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2299k = new a();
        this.f2300l = new b();
        this.f2304p = 4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.Q, i10, 0);
        androidx.core.view.y1.G1(this, context, a.m.Q, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        this.f2304p = typedArrayObtainStyledAttributes.getInt(a.m.S, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(a.m.R);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(a.j.f95875g, (ViewGroup) this, true);
        g gVar = new g();
        this.f2290b = gVar;
        View viewFindViewById = findViewById(a.g.f95832n);
        this.f2291c = viewFindViewById;
        this.f2292d = viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(a.g.f95854y);
        this.f2295g = frameLayout;
        frameLayout.setOnClickListener(gVar);
        frameLayout.setOnLongClickListener(gVar);
        this.f2296h = (ImageView) frameLayout.findViewById(a.g.F);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(a.g.A);
        frameLayout2.setOnClickListener(gVar);
        frameLayout2.setAccessibilityDelegate(new c());
        frameLayout2.setOnTouchListener(new d(frameLayout2));
        this.f2293e = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(a.g.F);
        this.f2294f = imageView;
        imageView.setImageDrawable(drawable);
        f fVar = new f();
        this.f2289a = fVar;
        fVar.registerDataSetObserver(new e());
        Resources resources = context.getResources();
        this.f2297i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(a.e.f95748x));
    }
}