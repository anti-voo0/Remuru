package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.c1;
import androidx.appcompat.app.b;
import d.a;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatSpinner extends Spinner implements androidx.core.view.t1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f2366j = 15;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f2368l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f2369m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f2370n = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f2371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x0 f2373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SpinnerAdapter f2374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f2376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f2377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Rect f2378h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f2367k = "AppCompatSpinner";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SuppressLint({"ResourceType"})
    @androidx.annotation.i1
    private static final int[] f2365i = {R.attr.spinnerMode};

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f2379a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f2379a ? (byte) 1 : (byte) 0);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f2379a = parcel.readByte() != 0;
        }
    }

    class a extends x0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ f f2380j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, f fVar) {
            super(view);
            this.f2380j = fVar;
        }

        @Override // androidx.appcompat.widget.x0
        public androidx.appcompat.view.menu.r b() {
            return this.f2380j;
        }

        @Override // androidx.appcompat.widget.x0
        public boolean c() {
            if (AppCompatSpinner.this.b().c()) {
                return true;
            }
            AppCompatSpinner.this.c();
            return true;
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.b().c()) {
                AppCompatSpinner.this.c();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    @androidx.annotation.x0(23)
    private static final class c {
        private c() {
        }

        @androidx.annotation.u
        static void a(@androidx.annotation.o0 ThemedSpinnerAdapter themedSpinnerAdapter, @androidx.annotation.q0 Resources.Theme theme) {
            if (Objects.equals(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    @androidx.annotation.m1
    class d implements g, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.m1
        androidx.appcompat.app.b f2383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f2384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f2385c;

        d() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void b(Drawable drawable) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public boolean c() {
            androidx.appcompat.app.b bVar = this.f2383a;
            if (bVar != null) {
                return bVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void dismiss() {
            androidx.appcompat.app.b bVar = this.f2383a;
            if (bVar != null) {
                bVar.dismiss();
                this.f2383a = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public Drawable e() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void f(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void g(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void h(int i10, int i11) {
            if (this.f2384b == null) {
                return;
            }
            b.a aVar = new b.a(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.f2385c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            aVar.D(this.f2384b, AppCompatSpinner.this.getSelectedItemPosition(), this);
            androidx.appcompat.app.b bVarCreate = aVar.create();
            this.f2383a = bVarCreate;
            ListView listViewU = bVarCreate.u();
            listViewU.setTextDirection(i10);
            listViewU.setTextAlignment(i11);
            this.f2383a.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public int i() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public int l() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void m(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public CharSequence n() {
            return this.f2385c;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void o(CharSequence charSequence) {
            this.f2385c = charSequence;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AppCompatSpinner.this.setSelection(i10);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i10, this.f2384b.getItemId(i10));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public int p() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void q(ListAdapter listAdapter) {
            this.f2384b = listAdapter;
        }
    }

    private static class e implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SpinnerAdapter f2387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ListAdapter f2388b;

        public e(@androidx.annotation.q0 SpinnerAdapter spinnerAdapter, @androidx.annotation.q0 Resources.Theme theme) {
            this.f2387a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f2388b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    c.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof s1) {
                    s1 s1Var = (s1) spinnerAdapter;
                    if (s1Var.getDropDownViewTheme() == null) {
                        s1Var.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f2388b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f2387a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f2387a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f2387a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f2387a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f2387a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f2388b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f2387a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f2387a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    @androidx.annotation.m1
    class f extends ListPopupWindow implements g {

        /* JADX INFO: renamed from: w2, reason: collision with root package name */
        private CharSequence f2389w2;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        ListAdapter f2390x2;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        private final Rect f2391y2;

        /* JADX INFO: renamed from: z2, reason: collision with root package name */
        private int f2392z2;

        class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AppCompatSpinner f2393a;

            a(AppCompatSpinner appCompatSpinner) {
                this.f2393a = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                AppCompatSpinner.this.setSelection(i10);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    f fVar = f.this;
                    AppCompatSpinner.this.performItemClick(view, i10, fVar.f2390x2.getItemId(i10));
                }
                f.this.dismiss();
            }
        }

        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                f fVar = f.this;
                if (!fVar.r0(AppCompatSpinner.this)) {
                    f.this.dismiss();
                } else {
                    f.this.q0();
                    f.super.a();
                }
            }
        }

        class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f2396a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f2396a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f2396a);
                }
            }
        }

        public f(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f2391y2 = new Rect();
            S(AppCompatSpinner.this);
            d0(true);
            j0(0);
            f0(new a(AppCompatSpinner.this));
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void g(int i10) {
            this.f2392z2 = i10;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void h(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean zC = c();
            q0();
            a0(2);
            super.a();
            ListView listViewK = k();
            listViewK.setChoiceMode(1);
            listViewK.setTextDirection(i10);
            listViewK.setTextAlignment(i11);
            l0(AppCompatSpinner.this.getSelectedItemPosition());
            if (zC || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            e0(new c(bVar));
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public CharSequence n() {
            return this.f2389w2;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public void o(CharSequence charSequence) {
            this.f2389w2 = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.g
        public int p() {
            return this.f2392z2;
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.widget.AppCompatSpinner.g
        public void q(ListAdapter listAdapter) {
            super.q(listAdapter);
            this.f2390x2 = listAdapter;
        }

        void q0() {
            int i10;
            Drawable drawableE = e();
            if (drawableE != null) {
                drawableE.getPadding(AppCompatSpinner.this.f2378h);
                i10 = k2.b(AppCompatSpinner.this) ? AppCompatSpinner.this.f2378h.right : -AppCompatSpinner.this.f2378h.left;
            } else {
                Rect rect = AppCompatSpinner.this.f2378h;
                rect.right = 0;
                rect.left = 0;
                i10 = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            int i11 = appCompatSpinner.f2377g;
            if (i11 == -2) {
                int iA = appCompatSpinner.a((SpinnerAdapter) this.f2390x2, e());
                int i12 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.f2378h;
                int i13 = (i12 - rect2.left) - rect2.right;
                if (iA > i13) {
                    iA = i13;
                }
                U(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                U((width - paddingLeft) - paddingRight);
            } else {
                U(i11);
            }
            m(k2.b(AppCompatSpinner.this) ? (((width - paddingRight) - H()) - p()) + i10 : paddingLeft + p() + i10);
        }

        boolean r0(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.f2391y2);
        }
    }

    @androidx.annotation.m1
    interface g {
        void b(Drawable drawable);

        boolean c();

        void dismiss();

        Drawable e();

        void f(int i10);

        void g(int i10);

        void h(int i10, int i11);

        int i();

        int l();

        void m(int i10);

        CharSequence n();

        void o(CharSequence charSequence);

        int p();

        void q(ListAdapter listAdapter);
    }

    public AppCompatSpinner(@androidx.annotation.o0 Context context) {
        this(context, (AttributeSet) null);
    }

    int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f2378h);
        Rect rect = this.f2378h;
        return rect.left + rect.right + iMax2;
    }

    @androidx.annotation.m1
    final g b() {
        return this.f2376f;
    }

    void c() {
        this.f2376f.h(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        i iVar = this.f2371a;
        if (iVar != null) {
            iVar.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        g gVar = this.f2376f;
        return gVar != null ? gVar.l() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        g gVar = this.f2376f;
        return gVar != null ? gVar.i() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f2376f != null ? this.f2377g : super.getDropDownWidth();
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        g gVar = this.f2376f;
        return gVar != null ? gVar.e() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f2372b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        g gVar = this.f2376f;
        return gVar != null ? gVar.n() : super.getPrompt();
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void j(@androidx.annotation.q0 PorterDuff.Mode mode) {
        i iVar = this.f2371a;
        if (iVar != null) {
            iVar.j(mode);
        }
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public ColorStateList m() {
        i iVar = this.f2371a;
        if (iVar != null) {
            return iVar.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g gVar = this.f2376f;
        if (gVar == null || !gVar.c()) {
            return;
        }
        this.f2376f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f2376f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f2379a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        g gVar = this.f2376f;
        savedState.f2379a = gVar != null && gVar.c();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        x0 x0Var = this.f2373c;
        if (x0Var == null || !x0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void p(@androidx.annotation.q0 ColorStateList colorStateList) {
        i iVar = this.f2371a;
        if (iVar != null) {
            iVar.i(colorStateList);
        }
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        g gVar = this.f2376f;
        if (gVar == null) {
            return super.performClick();
        }
        if (gVar.c()) {
            return true;
        }
        c();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@androidx.annotation.q0 Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i iVar = this.f2371a;
        if (iVar != null) {
            iVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@androidx.annotation.v int i10) {
        super.setBackgroundResource(i10);
        i iVar = this.f2371a;
        if (iVar != null) {
            iVar.g(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        g gVar = this.f2376f;
        if (gVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            gVar.g(i10);
            this.f2376f.m(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        g gVar = this.f2376f;
        if (gVar != null) {
            gVar.f(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f2376f != null) {
            this.f2377g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        g gVar = this.f2376f;
        if (gVar != null) {
            gVar.b(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(@androidx.annotation.v int i10) {
        setPopupBackgroundDrawable(e.a.b(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        g gVar = this.f2376f;
        if (gVar != null) {
            gVar.o(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode t() {
        i iVar = this.f2371a;
        if (iVar != null) {
            return iVar.d();
        }
        return null;
    }

    public AppCompatSpinner(@androidx.annotation.o0 Context context, int i10) {
        this(context, null, a.b.Y2, i10, null);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f2375e) {
            this.f2374d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f2376f != null) {
            Context context = this.f2372b;
            if (context == null) {
                context = getContext();
            }
            this.f2376f.q(new e(spinnerAdapter, context.getTheme()));
        }
    }

    public AppCompatSpinner(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.Y2);
    }

    public AppCompatSpinner(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1, null);
    }

    public AppCompatSpinner(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AppCompatSpinner(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrY;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.f2378h = new Rect();
        r1.a(this, getContext());
        w1 w1VarG = w1.G(context, attributeSet, a.m.H5, i10, 0);
        this.f2371a = new i(this);
        if (theme != null) {
            this.f2372b = new androidx.appcompat.view.d(context, theme);
        } else {
            int iU = w1VarG.u(a.m.M5, 0);
            if (iU != 0) {
                this.f2372b = new androidx.appcompat.view.d(context, iU);
            } else {
                this.f2372b = context;
            }
        }
        TypedArray typedArray = null;
        if (i11 == -1) {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2365i, i10, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception unused) {
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i11 != 0) {
                    }
                    charSequenceArrY = w1VarG.y(a.m.I5);
                    if (charSequenceArrY != null) {
                    }
                    w1VarG.I();
                    this.f2375e = true;
                    spinnerAdapter = this.f2374d;
                    if (spinnerAdapter != null) {
                    }
                    this.f2371a.e(attributeSet, i10);
                } catch (Throwable th) {
                    th = th;
                    typedArray = typedArrayObtainStyledAttributes;
                    if (typedArray != null) {
                        typedArray.recycle();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                typedArrayObtainStyledAttributes = null;
            } catch (Throwable th2) {
                th = th2;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (i11 != 0) {
            d dVar = new d();
            this.f2376f = dVar;
            dVar.o(w1VarG.w(a.m.K5));
        } else if (i11 == 1) {
            f fVar = new f(this.f2372b, attributeSet, i10);
            w1 w1VarG2 = w1.G(this.f2372b, attributeSet, a.m.H5, i10, 0);
            this.f2377g = w1VarG2.q(a.m.L5, -2);
            fVar.b(w1VarG2.h(a.m.J5));
            fVar.o(w1VarG.w(a.m.K5));
            w1VarG2.I();
            this.f2376f = fVar;
            this.f2373c = new a(this, fVar);
        }
        charSequenceArrY = w1VarG.y(a.m.I5);
        if (charSequenceArrY != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrY);
            arrayAdapter.setDropDownViewResource(a.j.F);
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        w1VarG.I();
        this.f2375e = true;
        spinnerAdapter = this.f2374d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f2374d = null;
        }
        this.f2371a.e(attributeSet, i10);
    }
}