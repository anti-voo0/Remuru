package m5;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.annotation.e;
import androidx.annotation.f;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.v;
import androidx.appcompat.app.b;
import androidx.appcompat.view.d;
import com.google.android.material.color.u;
import com.google.android.material.shape.k;
import d.a;
import k5.a;

/* JADX INFO: compiled from: MaterialAlertDialogBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends b.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @f
    private static final int f111272e = a.b.M;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @h1
    private static final int f111273f = a.n.W1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @f
    private static final int f111274g = a.c.f104580l8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private Drawable f111275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final Rect f111276d;

    public b(@o0 Context context) {
        this(context, 0);
    }

    private static Context J(@o0 Context context) {
        int iL = L(context);
        Context contextD = q5.a.d(context, null, f111272e, f111273f);
        return iL == 0 ? contextD : new d(contextD, iL);
    }

    private static int L(@o0 Context context) {
        TypedValue typedValueA = com.google.android.material.resources.b.a(context, f111274g);
        if (typedValueA == null) {
            return 0;
        }
        return typedValueA.data;
    }

    private static int M(@o0 Context context, int i10) {
        return i10 == 0 ? L(context) : i10;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public b setView(@q0 View view) {
        return (b) super.setView(view);
    }

    @q0
    public Drawable K() {
        return this.f111275c;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public b a(@q0 ListAdapter listAdapter, @q0 DialogInterface.OnClickListener onClickListener) {
        super.a(listAdapter, onClickListener);
        return this;
    }

    @o0
    @y5.a
    public b O(@q0 Drawable drawable) {
        this.f111275c = drawable;
        return this;
    }

    @o0
    @y5.a
    public b P(@u0 int i10) {
        this.f111276d.bottom = i10;
        return this;
    }

    @o0
    @y5.a
    public b Q(@u0 int i10) {
        if (getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.f111276d.left = i10;
            return this;
        }
        this.f111276d.right = i10;
        return this;
    }

    @o0
    @y5.a
    public b R(@u0 int i10) {
        if (getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.f111276d.right = i10;
            return this;
        }
        this.f111276d.left = i10;
        return this;
    }

    @o0
    @y5.a
    public b S(@u0 int i10) {
        this.f111276d.top = i10;
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public b b(boolean z10) {
        super.b(z10);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public b c(@q0 Cursor cursor, @q0 DialogInterface.OnClickListener onClickListener, @o0 String str) {
        super.c(cursor, onClickListener, str);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b d(@q0 View view) {
        super.d(view);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public b e(@v int i10) {
        super.e(i10);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b f(@q0 Drawable drawable) {
        super.f(drawable);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public b g(@f int i10) {
        super.g(i10);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public b i(@e int i10, @q0 DialogInterface.OnClickListener onClickListener) {
        super.i(i10, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public b j(@q0 CharSequence[] charSequenceArr, @q0 DialogInterface.OnClickListener onClickListener) {
        super.j(charSequenceArr, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public b k(@g1 int i10) {
        super.k(i10);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public b l(@q0 CharSequence charSequence) {
        super.l(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    public androidx.appcompat.app.b create() {
        androidx.appcompat.app.b bVarCreate = super.create();
        Window window = bVarCreate.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.f111275c;
        if (drawable instanceof k) {
            ((k) drawable).C0(decorView.getElevation());
        }
        window.setBackgroundDrawable(c.b(this.f111275c, this.f111276d));
        decorView.setOnTouchListener(new a(bVarCreate, this.f111276d));
        return bVarCreate;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public b m(@e int i10, @q0 boolean[] zArr, @q0 DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        super.m(i10, zArr, onMultiChoiceClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public b n(@q0 Cursor cursor, @o0 String str, @o0 String str2, @q0 DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        super.n(cursor, str, str2, onMultiChoiceClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public b o(@q0 CharSequence[] charSequenceArr, @q0 boolean[] zArr, @q0 DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        super.o(charSequenceArr, zArr, onMultiChoiceClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public b setNegativeButton(@g1 int i10, @q0 DialogInterface.OnClickListener onClickListener) {
        return (b) super.setNegativeButton(i10, onClickListener);
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public b p(@q0 CharSequence charSequence, @q0 DialogInterface.OnClickListener onClickListener) {
        super.p(charSequence, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public b q(@q0 Drawable drawable) {
        super.q(drawable);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public b r(@g1 int i10, @q0 DialogInterface.OnClickListener onClickListener) {
        super.r(i10, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public b s(@q0 CharSequence charSequence, @q0 DialogInterface.OnClickListener onClickListener) {
        super.s(charSequence, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public b t(@q0 Drawable drawable) {
        super.t(drawable);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public b u(@q0 DialogInterface.OnCancelListener onCancelListener) {
        super.u(onCancelListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public b v(@q0 DialogInterface.OnDismissListener onDismissListener) {
        super.v(onDismissListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public b w(@q0 AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.w(onItemSelectedListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public b x(@q0 DialogInterface.OnKeyListener onKeyListener) {
        super.x(onKeyListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public b setPositiveButton(@g1 int i10, @q0 DialogInterface.OnClickListener onClickListener) {
        return (b) super.setPositiveButton(i10, onClickListener);
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public b y(@q0 CharSequence charSequence, @q0 DialogInterface.OnClickListener onClickListener) {
        super.y(charSequence, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public b z(@q0 Drawable drawable) {
        super.z(drawable);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public b B(@e int i10, int i11, @q0 DialogInterface.OnClickListener onClickListener) {
        super.B(i10, i11, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public b C(@q0 Cursor cursor, int i10, @o0 String str, @q0 DialogInterface.OnClickListener onClickListener) {
        super.C(cursor, i10, str, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public b D(@q0 ListAdapter listAdapter, int i10, @q0 DialogInterface.OnClickListener onClickListener) {
        super.D(listAdapter, i10, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public b E(@q0 CharSequence[] charSequenceArr, int i10, @q0 DialogInterface.OnClickListener onClickListener) {
        super.E(charSequenceArr, i10, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public b F(@g1 int i10) {
        super.F(i10);
        return this;
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public b setTitle(@q0 CharSequence charSequence) {
        return (b) super.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.b.a
    @o0
    @y5.a
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public b G(int i10) {
        super.G(i10);
        return this;
    }

    public b(@o0 Context context, int i10) {
        super(J(context), M(context, i10));
        Context context2 = getContext();
        Resources.Theme theme = context2.getTheme();
        int i11 = f111272e;
        int i12 = f111273f;
        this.f111276d = c.a(context2, i11, i12);
        int iC = u.c(context2, a.c.f104679s2, getClass().getCanonicalName());
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, a.o.f106503l5, i11, i12);
        int color = typedArrayObtainStyledAttributes.getColor(a.o.f106578q5, iC);
        typedArrayObtainStyledAttributes.recycle();
        k kVar = new k(context2, null, i11, i12);
        kVar.m0(context2);
        kVar.D0(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(getContext().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                kVar.y0(dimension);
            }
        }
        this.f111275c = kVar;
    }
}