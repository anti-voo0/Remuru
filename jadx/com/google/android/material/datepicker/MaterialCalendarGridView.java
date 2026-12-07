package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.accessibility.b0;
import androidx.core.view.y1;
import com.google.android.material.datepicker.j;
import com.google.android.material.focus.FocusRingDrawable;
import java.util.ArrayList;
import java.util.Calendar;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f79015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f79016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private j.o f79017c;

    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.m1(null);
        }
    }

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }

    public static void a(MaterialCalendarGridView materialCalendarGridView) {
        materialCalendarGridView.b((s) super.getAdapter());
    }

    private void b(s sVar) {
        Drawable selector = getSelector();
        if (selector instanceof FocusRingDrawable) {
            return;
        }
        Drawable drawableI0 = FocusRingDrawable.i0(getContext(), selector);
        if (drawableI0 instanceof FocusRingDrawable) {
            FocusRingDrawable focusRingDrawable = (FocusRingDrawable) drawableI0;
            b bVar = sVar.f79204d;
            if (bVar != null) {
                focusRingDrawable.X(bVar.f79058a.c());
            }
            setDrawSelectorOnTop(true);
            setSelector(focusRingDrawable);
        }
    }

    private void c(int i10, Rect rect) {
        int iC = (i10 == 33 || i10 == 1) ? ((s) super.getAdapter()).c() : (i10 == 130 || i10 == 2) ? ((s) super.getAdapter()).b() : -1;
        if (iC != -1) {
            setSelection(iC);
        } else {
            super.onFocusChanged(true, i10, rect);
        }
    }

    private View e(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    private boolean f(int i10, boolean z10) {
        j.o oVar;
        j.o oVar2;
        int iE = z10 ? ((s) super.getAdapter()).e(i10) : ((s) super.getAdapter()).f(i10);
        if (iE != -1) {
            setSelection(iE);
            return true;
        }
        if (!z10 && (oVar2 = this.f79017c) != null) {
            return oVar2.b();
        }
        if (!z10 || (oVar = this.f79017c) == null) {
            return true;
        }
        return oVar.a();
    }

    private boolean g(int i10, KeyEvent keyEvent) {
        int iF = keyEvent.isShiftPressed() ? ((s) super.getAdapter()).f(i10) : ((s) super.getAdapter()).e(i10);
        if (iF == -1) {
            return false;
        }
        setSelection(iF);
        return true;
    }

    private static int i(@o0 View view) {
        return (view.getWidth() / 2) + view.getLeft();
    }

    private static boolean k(@q0 Long l10, @q0 Long l11, @q0 Long l12, @q0 Long l13) {
        return l10 == null || l11 == null || l12 == null || l13 == null || l12.longValue() > l11.longValue() || l13.longValue() < l10.longValue();
    }

    private boolean l(int i10) {
        int iD = ((s) super.getAdapter()).d(i10);
        if (iD == -1) {
            return false;
        }
        setSelection(iD);
        return true;
    }

    @o0
    public s d() {
        return (s) super.getAdapter();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @o0
    public Adapter getAdapter() {
        return (s) super.getAdapter();
    }

    @m1
    @y5.a
    boolean h(int i10, int i11) {
        s sVar = (s) super.getAdapter();
        if (l(i11)) {
            return true;
        }
        if (19 == i10) {
            int numColumns = getNumColumns();
            while (true) {
                i11 -= numColumns;
                if (i11 < sVar.g()) {
                    return false;
                }
                if (l(i11)) {
                    return true;
                }
                numColumns = getNumColumns();
            }
        } else {
            if (i10 != 20) {
                return false;
            }
            int numColumns2 = getNumColumns();
            while (true) {
                numColumns2 += i11;
                if (numColumns2 > sVar.s()) {
                    return false;
                }
                if (l(numColumns2)) {
                    return true;
                }
                i11 = getNumColumns();
            }
        }
    }

    void j(@q0 j.o oVar) {
        this.f79017c = oVar;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((s) super.getAdapter()).notifyDataSetChanged();
        post(new Runnable() { // from class: com.google.android.material.datepicker.k
            @Override // java.lang.Runnable
            public final void run() {
                MaterialCalendarGridView.a(this.f79127a);
            }
        });
    }

    @Override // android.view.View
    protected final void onDraw(@o0 Canvas canvas) {
        int iA;
        int i10;
        int iA2;
        int i11;
        int i12;
        int width;
        int i13;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        s sVar = (s) super.getAdapter();
        DateSelector<?> dateSelector = sVar.f79202b;
        b bVar = sVar.f79204d;
        int iMax = Math.max(sVar.g(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(sVar.s(), materialCalendarGridView.getLastVisiblePosition());
        Long item = sVar.getItem(iMax);
        Long item2 = sVar.getItem(iMin);
        ArrayList arrayList = (ArrayList) dateSelector.A3();
        int size = arrayList.size();
        int i14 = 0;
        while (i14 < size) {
            Object obj = arrayList.get(i14);
            i14++;
            androidx.core.util.p pVar = (androidx.core.util.p) obj;
            Object obj2 = pVar.f43661a;
            if (obj2 == null) {
                materialCalendarGridView = this;
            } else if (pVar.f43662b != null) {
                Long l10 = (Long) obj2;
                long jLongValue = l10.longValue();
                Long l11 = (Long) pVar.f43662b;
                long jLongValue2 = l11.longValue();
                if (!k(item, item2, l10, l11)) {
                    boolean z10 = materialCalendarGridView.getLayoutDirection() == 1;
                    if (jLongValue < item.longValue()) {
                        i10 = sVar.n(iMax) ? 0 : !z10 ? materialCalendarGridView.e(iMax - 1).getRight() : materialCalendarGridView.e(iMax - 1).getLeft();
                        iA = iMax;
                    } else {
                        materialCalendarGridView.f79015a.setTimeInMillis(jLongValue);
                        iA = sVar.a(materialCalendarGridView.f79015a.get(5));
                        i10 = i(materialCalendarGridView.e(iA));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        i12 = iMin;
                        i11 = sVar.o(iMin) ? materialCalendarGridView.getWidth() : !z10 ? materialCalendarGridView.e(iMin).getRight() : materialCalendarGridView.e(iMin).getLeft();
                        iA2 = i12;
                    } else {
                        materialCalendarGridView.f79015a.setTimeInMillis(jLongValue2);
                        iA2 = sVar.a(materialCalendarGridView.f79015a.get(5));
                        i11 = i(materialCalendarGridView.e(iA2));
                        i12 = iMin;
                    }
                    int i15 = iMax;
                    int itemId = (int) sVar.getItemId(iA);
                    int itemId2 = (int) sVar.getItemId(iA2);
                    int i16 = itemId;
                    while (i16 <= itemId2) {
                        s sVar2 = sVar;
                        int numColumns = materialCalendarGridView.getNumColumns() * i16;
                        ArrayList arrayList2 = arrayList;
                        int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                        View viewE = materialCalendarGridView.e(numColumns);
                        int top = viewE.getTop() + bVar.f79058a.f();
                        int i17 = itemId2;
                        int bottom = viewE.getBottom() - bVar.f79058a.b();
                        if (z10) {
                            int i18 = iA2 > numColumns2 ? 0 : i11;
                            width = numColumns > iA ? getWidth() : i10;
                            i13 = i18;
                        } else {
                            i13 = numColumns > iA ? 0 : i10;
                            width = iA2 > numColumns2 ? getWidth() : i11;
                        }
                        canvas.drawRect(i13, top, width, bottom, bVar.f79065h);
                        i16++;
                        materialCalendarGridView = this;
                        sVar = sVar2;
                        arrayList = arrayList2;
                        itemId2 = i17;
                    }
                    materialCalendarGridView = this;
                    iMax = i15;
                    iMin = i12;
                }
                i14 = i14;
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (z10) {
            c(i10, rect);
        } else {
            super.onFocusChanged(false, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    @y5.a
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition == -1) {
            return super.onKeyDown(i10, keyEvent);
        }
        boolean z10 = getLayoutDirection() == 1;
        if (i10 == 21) {
            return f(selectedItemPosition, z10);
        }
        if (i10 == 22) {
            return f(selectedItemPosition, !z10);
        }
        if (i10 == 61) {
            return g(selectedItemPosition, keyEvent);
        }
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        s sVar = (s) super.getAdapter();
        int selectedItemPosition2 = getSelectedItemPosition();
        if (selectedItemPosition2 == -1 || sVar.l(selectedItemPosition2)) {
            return true;
        }
        return h(i10, selectedItemPosition2);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (!this.f79016b) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i10) {
        super.setSelection(Math.max(i10, ((s) super.getAdapter()).b()));
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @o0
    public ListAdapter getAdapter() {
        return (s) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof s)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), s.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f79015a = z.x();
        if (o.G(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(a.h.f105717o);
            setNextFocusRightId(a.h.f105753x);
        }
        this.f79016b = o.G(getContext(), a.c.f104672ra);
        y1.I1(this, new a());
    }
}