package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.widget.w1;
import d.a;

/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class ListMenuItemView extends LinearLayout implements p.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f2013r = "ListMenuItemView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f2014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f2015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RadioButton f2016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f2017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CheckBox f2018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f2019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f2020g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f2021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f2022i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f2023j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2024k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f2025l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2026m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f2027n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2028o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LayoutInflater f2029p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2030q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.Y1);
    }

    private void c(View view) {
        d(view, -1);
    }

    private void d(View view, int i10) {
        LinearLayout linearLayout = this.f2022i;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private LayoutInflater e() {
        if (this.f2029p == null) {
            this.f2029p = LayoutInflater.from(getContext());
        }
        return this.f2029p;
    }

    private void g() {
        CheckBox checkBox = (CheckBox) e().inflate(a.j.f95883o, (ViewGroup) this, false);
        this.f2018e = checkBox;
        d(checkBox, -1);
    }

    private void i() {
        ImageView imageView = (ImageView) e().inflate(a.j.f95884p, (ViewGroup) this, false);
        this.f2015b = imageView;
        d(imageView, 0);
    }

    private void j() {
        RadioButton radioButton = (RadioButton) e().inflate(a.j.f95886r, (ViewGroup) this, false);
        this.f2016c = radioButton;
        d(radioButton, -1);
    }

    private void o(boolean z10) {
        ImageView imageView = this.f2020g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f2021h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2021h.getLayoutParams();
        rect.top = this.f2021h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // androidx.appcompat.view.menu.p.a
    public boolean f() {
        return false;
    }

    public void k(boolean z10) {
        this.f2030q = z10;
        this.f2026m = z10;
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void l(boolean z10, char c10) {
        int i10 = (z10 && this.f2014a.D()) ? 0 : 8;
        if (i10 == 0) {
            this.f2019f.setText(this.f2014a.k());
        }
        if (this.f2019f.getVisibility() != i10) {
            this.f2019f.setVisibility(i10);
        }
    }

    public void m(boolean z10) {
        ImageView imageView = this.f2021h;
        if (imageView != null) {
            imageView.setVisibility((this.f2028o || !z10) ? 8 : 0);
        }
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void n(k kVar, int i10) {
        this.f2014a = kVar;
        setVisibility(kVar.isVisible() ? 0 : 8);
        setTitle(kVar.l(this));
        setCheckable(kVar.isCheckable());
        l(kVar.D(), kVar.j());
        setIcon(kVar.getIcon());
        setEnabled(kVar.isEnabled());
        o(kVar.hasSubMenu());
        setContentDescription(kVar.getContentDescription());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f2023j);
        TextView textView = (TextView) findViewById(a.g.f95843s0);
        this.f2017d = textView;
        int i10 = this.f2024k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f2025l, i10);
        }
        this.f2019f = (TextView) findViewById(a.g.f95821h0);
        ImageView imageView = (ImageView) findViewById(a.g.f95833n0);
        this.f2020g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f2027n);
        }
        this.f2021h = (ImageView) findViewById(a.g.C);
        this.f2022i = (LinearLayout) findViewById(a.g.f95844t);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f2015b != null && this.f2026m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2015b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public k r() {
        return this.f2014a;
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f2016c == null && this.f2018e == null) {
            return;
        }
        if (this.f2014a.p()) {
            if (this.f2016c == null) {
                j();
            }
            compoundButton = this.f2016c;
            view = this.f2018e;
        } else {
            if (this.f2018e == null) {
                g();
            }
            compoundButton = this.f2018e;
            view = this.f2016c;
        }
        if (z10) {
            compoundButton.setChecked(this.f2014a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f2018e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f2016c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f2014a.p()) {
            if (this.f2016c == null) {
                j();
            }
            compoundButton = this.f2016c;
        } else {
            if (this.f2018e == null) {
                g();
            }
            compoundButton = this.f2018e;
        }
        compoundButton.setChecked(z10);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setIcon(Drawable drawable) {
        boolean z10 = this.f2014a.f2146y.D() || this.f2030q;
        if (z10 || this.f2026m) {
            ImageView imageView = this.f2015b;
            if (imageView == null && drawable == null && !this.f2026m) {
                return;
            }
            if (imageView == null) {
                i();
            }
            if (drawable == null && !this.f2026m) {
                this.f2015b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f2015b;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f2015b.getVisibility() != 0) {
                this.f2015b.setVisibility(0);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f2017d.getVisibility() != 8) {
                this.f2017d.setVisibility(8);
            }
        } else {
            this.f2017d.setText(charSequence);
            if (this.f2017d.getVisibility() != 0) {
                this.f2017d.setVisibility(0);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.p.a
    public boolean u() {
        return this.f2030q;
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        w1 w1VarG = w1.G(getContext(), attributeSet, a.m.I4, i10, 0);
        this.f2023j = w1VarG.h(a.m.O4);
        this.f2024k = w1VarG.u(a.m.K4, -1);
        this.f2026m = w1VarG.a(a.m.Q4, false);
        this.f2025l = context;
        this.f2027n = w1VarG.h(a.m.R4);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, a.b.f95595p1, 0);
        this.f2028o = typedArrayObtainStyledAttributes.hasValue(0);
        w1VarG.I();
        typedArrayObtainStyledAttributes.recycle();
    }
}