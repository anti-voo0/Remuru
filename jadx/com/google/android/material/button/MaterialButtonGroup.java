package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.v;
import androidx.appcompat.widget.i1;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.shape.a0;
import com.google.android.material.shape.b0;
import com.google.android.material.shape.c0;
import com.google.android.material.shape.q;
import com.google.android.material.shape.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialButtonGroup extends LinearLayout {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f78316t = "MButtonGroup";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f78317u = a.n.Pg;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Object f78318v = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f78319w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f78320x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f78321y = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f78322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<q> f78323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f78324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator<MaterialButton> f78325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer[] f78326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    a0 f78327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private b0 f78328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @u0
    private int f78329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private c0 f78330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f78331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f78332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f78333l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MaterialButton f78334m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i1 f78335n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<Integer, Button> f78336o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map<Button, MenuItem> f78337p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<Button> f78338q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List<Button> f78339r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List<Integer> f78340s;

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static class c {
        private c() {
        }

        @q0
        public static CharSequence a(@o0 View view, @q0 CharSequence charSequence) {
            if (!TextUtils.isEmpty(charSequence)) {
                return charSequence;
            }
            if (view instanceof MaterialButton) {
                MaterialButton materialButton = (MaterialButton) view;
                if (!TextUtils.isEmpty(materialButton.getText())) {
                    return materialButton.getText();
                }
            }
            return view.getContentDescription();
        }
    }

    private class d implements MaterialButton.d {
        private d() {
        }

        @Override // com.google.android.material.button.MaterialButton.d
        public void a(@o0 MaterialButton materialButton, boolean z10) {
            MaterialButtonGroup.this.invalidate();
        }
    }

    public MaterialButtonGroup(@o0 Context context) {
        this(context, null);
    }

    private boolean E(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    private void G(int i10, int i11) {
        if (this.f78333l) {
            if (this.f78322a != 1) {
                this.f78334m.setVisibility(8);
                return;
            }
            boolean z10 = getOrientation() == 0;
            this.f78338q.clear();
            int size = z10 ? View.MeasureSpec.getSize(i10) : View.MeasureSpec.getSize(i11);
            int iJ = J(z10, this.f78334m, i10, i11);
            int i12 = 0;
            int iJ2 = 0;
            while (true) {
                if (i12 >= getChildCount() - 1) {
                    this.f78334m.setVisibility(8);
                    this.f78338q.clear();
                    break;
                }
                MaterialButton materialButtonN = n(i12);
                iJ2 += J(z10, materialButtonN, i10, i11);
                if (iJ2 + iJ > size) {
                    this.f78338q.add(materialButtonN);
                }
                if (iJ2 > size) {
                    for (int i13 = i12 + 1; i13 < getChildCount() - 1; i13++) {
                        this.f78338q.add(n(i13));
                    }
                    this.f78334m.setVisibility(0);
                } else {
                    i12++;
                }
            }
            H();
        }
    }

    private void H() {
        if (this.f78338q.equals(this.f78339r)) {
            return;
        }
        for (int i10 = 0; i10 < getChildCount() - 1; i10++) {
            MaterialButton materialButtonN = n(i10);
            if (this.f78337p.containsKey(materialButtonN)) {
                materialButtonN.setVisibility(0);
            }
        }
        this.f78339r.clear();
        this.f78339r.addAll(this.f78338q);
        Menu menuD = this.f78335n.d();
        this.f78336o.clear();
        this.f78337p.clear();
        menuD.clear();
        for (Button button : this.f78339r) {
            MenuItem menuItemD = d(menuD, button);
            if (menuItemD != null) {
                this.f78336o.put(Integer.valueOf(menuItemD.getItemId()), button);
                this.f78337p.put(button, menuItemD);
                button.setVisibility(8);
            }
        }
        Z();
    }

    private int I(int i10, int i11) {
        this.f78340s.clear();
        int size = View.MeasureSpec.getSize(i10);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i12 = 0;
        int iMax = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            if (E(i14)) {
                MaterialButton materialButtonN = n(i14);
                measureChild(materialButtonN, i10, i11);
                int measuredWidth = materialButtonN.getMeasuredWidth();
                int measuredHeight = materialButtonN.getMeasuredHeight();
                if (measuredWidth > 0) {
                    LinearLayout.LayoutParams layoutParamsH = h(materialButtonN);
                    if (i12 + measuredWidth + (arrayList.isEmpty() ? 0 : this.f78329h) > size || arrayList.isEmpty()) {
                        if (!arrayList.isEmpty()) {
                            arrayList2.add(Integer.valueOf(i12));
                        }
                        i13 += iMax + (this.f78340s.isEmpty() ? 0 : this.f78329h);
                        this.f78340s.add(Integer.valueOf(i14));
                        layoutParamsH.setMarginStart(-i12);
                        arrayList.clear();
                        i12 = 0;
                        iMax = 0;
                    }
                    i12 += measuredWidth + (i12 == 0 ? 0 : this.f78329h);
                    iMax = Math.max(iMax, measuredHeight);
                    arrayList.add(Integer.valueOf(i14));
                    layoutParamsH.topMargin += i13;
                    materialButtonN.setLayoutParams(layoutParamsH);
                }
            }
        }
        arrayList2.add(Integer.valueOf(i12));
        int iIntValue = ((Integer) Collections.max(arrayList2)).intValue();
        int i15 = 0;
        for (int i16 = 0; i16 < this.f78340s.size(); i16++) {
            int iIntValue2 = this.f78340s.get(i16).intValue();
            int iIntValue3 = ((Integer) arrayList2.get(i16)).intValue();
            MaterialButton materialButtonN2 = n(iIntValue2);
            LinearLayout.LayoutParams layoutParamsH2 = h(materialButtonN2);
            int i17 = layoutParamsH2.gravity & 8388615;
            int absoluteGravity = Gravity.getAbsoluteGravity(i17, getLayoutDirection());
            int i18 = iIntValue - iIntValue3;
            if (i17 != 8388611) {
                if (absoluteGravity == 1) {
                    i18 /= 2;
                }
                layoutParamsH2.setMarginStart((layoutParamsH2.getMarginStart() + i18) - i15);
                materialButtonN2.setLayoutParams(layoutParamsH2);
                i15 = i18;
            }
        }
        return getPaddingBottom() + getPaddingTop() + i13 + iMax;
    }

    private int J(boolean z10, Button button, int i10, int i11) {
        int i12;
        int i13;
        measureChild(button, i10, i11);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        int measuredWidth = z10 ? button.getMeasuredWidth() : button.getMeasuredHeight();
        if (z10) {
            i12 = layoutParams.leftMargin;
            i13 = layoutParams.rightMargin;
        } else {
            i12 = layoutParams.topMargin;
            i13 = layoutParams.bottomMargin;
        }
        int i14 = i12 + i13;
        if (measuredWidth == 0) {
            measuredWidth = z10 ? button.getMinimumWidth() : button.getMinimumHeight();
        }
        return measuredWidth + i14;
    }

    private void L() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            n(i10).z0();
        }
    }

    private void M(int i10) {
        if (getChildCount() == 0 || i10 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParamsH = h(n(i10));
        if (getOrientation() == 1) {
            layoutParamsH.topMargin = 0;
            layoutParamsH.bottomMargin = 0;
        } else {
            layoutParamsH.setMarginEnd(0);
            layoutParamsH.setMarginStart(0);
            layoutParamsH.leftMargin = 0;
            layoutParamsH.rightMargin = 0;
        }
    }

    private void O(@o0 MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    private void X() {
        TreeMap treeMap = new TreeMap(this.f78325d);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put(n(i10), Integer.valueOf(i10));
        }
        this.f78326e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void Z() {
        for (Map.Entry<Button, MenuItem> entry : this.f78337p.entrySet()) {
            Button key = entry.getKey();
            MenuItem value = entry.getValue();
            if (entry.getKey() instanceof MaterialButton) {
                MaterialButton materialButton = (MaterialButton) key;
                value.setCheckable(materialButton.l0());
                value.setChecked(materialButton.isChecked());
            }
            value.setEnabled(key.isEnabled());
        }
    }

    public static /* synthetic */ boolean a(Button button, MenuItem menuItem) {
        button.performClick();
        return true;
    }

    public static /* synthetic */ int b(MaterialButtonGroup materialButtonGroup, MaterialButton materialButton, MaterialButton materialButton2) {
        materialButtonGroup.getClass();
        int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
        return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(materialButtonGroup.indexOfChild(materialButton), materialButtonGroup.indexOfChild(materialButton2));
    }

    public static /* synthetic */ void c(MaterialButtonGroup materialButtonGroup, View view) {
        materialButtonGroup.Z();
        materialButtonGroup.f78335n.l();
    }

    @q0
    private MenuItem d(@o0 Menu menu, @o0 final Button button) {
        if (!(button.getLayoutParams() instanceof LayoutParams)) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) button.getLayoutParams();
        CharSequence charSequenceA = c.a(button, layoutParams.f78342b);
        Drawable drawable = layoutParams.f78341a;
        MenuItem menuItemAdd = menu.add(charSequenceA);
        if (drawable != null) {
            int i10 = this.f78332k;
            menuItemAdd.setIcon(new InsetDrawable(drawable, i10, 0, i10, 0));
        }
        menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.google.android.material.button.j
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                MaterialButtonGroup.a(button, menuItem);
                return true;
            }
        });
        return menuItemAdd;
    }

    private void e() {
        int iMin;
        int iP = p();
        if (iP == -1) {
            return;
        }
        for (int i10 = iP + 1; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            View childAt2 = getChildAt(i10 - 1);
            if ((childAt instanceof MaterialButton) && (childAt2 instanceof MaterialButton)) {
                MaterialButton materialButton = (MaterialButton) childAt;
                MaterialButton materialButton2 = (MaterialButton) childAt2;
                if (this.f78329h <= 0) {
                    iMin = Math.min(materialButton.f0(), materialButton2.f0());
                    materialButton.h1(true);
                    materialButton2.h1(true);
                } else {
                    materialButton.h1(false);
                    materialButton2.h1(false);
                    iMin = 0;
                }
            } else {
                iMin = 0;
            }
            LinearLayout.LayoutParams layoutParamsH = h(childAt);
            if (getOrientation() == 0) {
                layoutParamsH.setMarginEnd(0);
                layoutParamsH.setMarginStart(this.f78329h - iMin);
                layoutParamsH.topMargin = 0;
            } else {
                layoutParamsH.bottomMargin = 0;
                layoutParamsH.topMargin = this.f78329h - iMin;
                layoutParamsH.setMarginStart(0);
            }
            childAt.setLayoutParams(layoutParamsH);
        }
        M(iP);
    }

    private void f() {
        int iP = p();
        int iS = s();
        if (iP == -1 || this.f78330i == null) {
            return;
        }
        if (this.f78322a != 2) {
            g(iP, iS);
            return;
        }
        int i10 = 0;
        while (i10 < this.f78340s.size()) {
            g(this.f78340s.get(i10).intValue(), (i10 == this.f78340s.size() + (-1) ? getChildCount() : this.f78340s.get(i10 + 1).intValue()) - 1);
            i10++;
        }
    }

    private void g(int i10, int i11) {
        if (i10 == i11) {
            n(i10).o1(MaterialButton.e.NONE);
            return;
        }
        int iMin = Integer.MAX_VALUE;
        int i12 = i10;
        while (i12 <= i11) {
            if (E(i12)) {
                n(i12).o1(i12 == i10 ? MaterialButton.e.END : i12 == i11 ? MaterialButton.e.START : MaterialButton.e.BOTH);
                int iL = l(i12);
                if (i12 != i10 && i12 != i11) {
                    iL /= 2;
                }
                iMin = Math.min(iMin, iL);
            }
            i12++;
        }
        while (i10 <= i11) {
            if (E(i10)) {
                MaterialButton materialButtonN = n(i10);
                materialButtonN.i1(this.f78330i);
                materialButtonN.p1(iMin * 2);
            }
            i10++;
        }
    }

    private int l(int i10) {
        if (!E(i10) || this.f78330i == null) {
            return 0;
        }
        int iMax = Math.max(0, this.f78330i.d(n(i10).getWidth()));
        MaterialButton materialButtonZ = z(i10, true);
        int iG = materialButtonZ == null ? 0 : materialButtonZ.G();
        MaterialButton materialButtonU = u(i10, true);
        return Math.min(iMax, iG + (materialButtonU != null ? materialButtonU.G() : 0));
    }

    private int p() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (E(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int s() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (E(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    @q0
    private MaterialButton t(int i10) {
        return u(i10, false);
    }

    @q0
    private MaterialButton u(int i10, boolean z10) {
        int childCount = getChildCount();
        int i11 = i10 + 1;
        while (true) {
            if (i11 >= childCount) {
                i11 = -1;
                break;
            }
            if (E(i11)) {
                break;
            }
            i11++;
        }
        if (z10 && !this.f78340s.isEmpty()) {
            int i12 = 0;
            while (i12 < this.f78340s.size()) {
                int iIntValue = this.f78340s.get(i12).intValue();
                int iIntValue2 = i12 == this.f78340s.size() + (-1) ? childCount - 1 : this.f78340s.get(i12 + 1).intValue() - 1;
                if (i10 >= iIntValue && i10 <= iIntValue2 && (i11 < iIntValue || i11 > iIntValue2)) {
                    return null;
                }
                i12++;
            }
        }
        if (i11 == -1) {
            return null;
        }
        return n(i11);
    }

    @o0
    private b0.b v(boolean z10, boolean z11, int i10) {
        q qVar = this.f78328g;
        if (qVar == null || (!z10 && !z11)) {
            qVar = this.f78323b.get(i10);
        }
        return !(qVar instanceof b0) ? new b0.b((r) this.f78323b.get(i10)) : ((b0) qVar).n();
    }

    @q0
    private MaterialButton y(int i10) {
        return z(i10, false);
    }

    @q0
    private MaterialButton z(int i10, boolean z10) {
        int childCount = getChildCount();
        int i11 = i10 - 1;
        while (true) {
            if (i11 < 0) {
                i11 = -1;
                break;
            }
            if (E(i11)) {
                break;
            }
            i11--;
        }
        if (z10 && !this.f78340s.isEmpty()) {
            int i12 = 0;
            while (i12 < this.f78340s.size()) {
                int iIntValue = this.f78340s.get(i12).intValue();
                int iIntValue2 = i12 == this.f78340s.size() + (-1) ? childCount : this.f78340s.get(i12 + 1).intValue();
                if (i10 >= iIntValue && i10 < iIntValue2 && (i11 < iIntValue || i11 >= iIntValue2)) {
                    return null;
                }
                i12++;
            }
        }
        if (i11 == -1) {
            return null;
        }
        return n(i11);
    }

    @q0
    public r A() {
        b0 b0Var = this.f78328g;
        if (b0Var == null) {
            return null;
        }
        return b0Var.i(true);
    }

    @u0
    public int B() {
        return this.f78329h;
    }

    @q0
    @c1({c1.a.LIBRARY_GROUP})
    public b0 C() {
        return this.f78328g;
    }

    void D(@o0 Context context, @o0 TypedArray typedArray) {
        Drawable drawable = typedArray.getDrawable(a.o.f106549o6);
        MaterialButton materialButton = (MaterialButton) LayoutInflater.from(context).inflate(a.k.f105856t, (ViewGroup) this, false);
        this.f78334m = materialButton;
        materialButton.setTag(f78318v);
        R(drawable);
        if (this.f78334m.getContentDescription() == null) {
            this.f78334m.setContentDescription(getResources().getString(a.m.f105929v0));
        }
        this.f78334m.setVisibility(8);
        i1 i1Var = new i1(getContext(), this.f78334m, 17, 0, com.google.android.material.resources.b.n(this, a.c.f104670r8).data);
        this.f78335n = i1Var;
        i1Var.h(true);
        this.f78334m.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.button.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MaterialButtonGroup.c(this.f78359a, view);
            }
        });
        addView(this.f78334m);
        this.f78333l = true;
    }

    boolean F() {
        return !(this instanceof MaterialButtonToggleGroup);
    }

    void K(@o0 MaterialButton materialButton, int i10) {
        int iIndexOfChild = indexOfChild(materialButton);
        if (iIndexOfChild < 0) {
            return;
        }
        MaterialButton materialButtonZ = z(iIndexOfChild, true);
        MaterialButton materialButtonU = u(iIndexOfChild, true);
        if (materialButtonZ == null && materialButtonU == null) {
            return;
        }
        if (materialButtonZ == null) {
            materialButtonU.H0(i10);
        }
        if (materialButtonU == null) {
            materialButtonZ.H0(i10);
        }
        if (materialButtonZ == null || materialButtonU == null) {
            return;
        }
        materialButtonZ.H0(i10 / 2);
        materialButtonU.H0((i10 + 1) / 2);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void N(@o0 c0 c0Var) {
        if (this.f78330i != c0Var) {
            this.f78330i = c0Var;
            f();
            requestLayout();
            invalidate();
        }
    }

    public void P(@o0 com.google.android.material.shape.e eVar) {
        this.f78327f = a0.c(eVar);
        this.f78331j = true;
        Y();
        invalidate();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void Q(@o0 a0 a0Var) {
        this.f78327f = a0Var;
        this.f78331j = true;
        Y();
        invalidate();
    }

    public void R(@q0 Drawable drawable) {
        this.f78334m.J0(drawable);
    }

    public void S(@v int i10) {
        this.f78334m.M0(i10);
    }

    public void T(int i10) {
        if (this.f78322a != i10) {
            this.f78322a = i10;
            requestLayout();
            invalidate();
        }
    }

    public void U(@q0 r rVar) {
        this.f78328g = new b0.b(rVar).j();
        this.f78331j = true;
        Y();
        invalidate();
    }

    public void V(@u0 int i10) {
        this.f78329h = i10;
        invalidate();
        requestLayout();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void W(@q0 b0 b0Var) {
        this.f78328g = b0Var;
        this.f78331j = true;
        Y();
        invalidate();
    }

    @m1
    void Y() {
        int iM;
        if (!(this.f78327f == null && this.f78328g == null) && this.f78331j) {
            this.f78331j = false;
            int childCount = getChildCount();
            int iP = p();
            int iS = s();
            int i10 = 0;
            while (i10 < childCount) {
                MaterialButton materialButtonN = n(i10);
                if (materialButtonN.getVisibility() != 8) {
                    boolean z10 = i10 == iP;
                    boolean z11 = i10 == iS;
                    b0.b bVarV = v(z10, z11, i10);
                    boolean z12 = getOrientation() == 0;
                    boolean z13 = getLayoutDirection() == 1;
                    if (z12) {
                        iM = z10 ? 5 : 0;
                        if (z11) {
                            iM |= 10;
                        }
                        if (z13) {
                            iM = b0.m(iM);
                        }
                    } else {
                        iM = z10 ? 3 : 0;
                        if (z11) {
                            iM |= 12;
                        }
                    }
                    bVarV.m(this.f78327f, ~iM);
                    b0 b0VarJ = bVarV.j();
                    boolean zF = b0VarJ.f();
                    b0 b0VarI = b0VarJ;
                    if (!zF) {
                        b0VarI = b0VarJ.i(true);
                    }
                    materialButtonN.g1(b0VarI);
                }
                i10++;
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(@o0 View view, int i10, @q0 ViewGroup.LayoutParams layoutParams) {
        if (view instanceof MaterialButton) {
            L();
            this.f78331j = true;
            int iIndexOfChild = indexOfChild(this.f78334m);
            if (iIndexOfChild < 0 || i10 != -1) {
                super.addView(view, i10, layoutParams);
            } else {
                super.addView(view, iIndexOfChild, layoutParams);
            }
            MaterialButton materialButton = (MaterialButton) view;
            O(materialButton);
            materialButton.W0(this.f78324c);
            this.f78323b.add(materialButton.d0());
            materialButton.setEnabled(isEnabled());
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(@o0 ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@o0 Canvas canvas) {
        X();
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f78326e;
        return (numArr == null || i11 >= numArr.length) ? i11 : numArr[i11].intValue();
    }

    @o0
    LinearLayout.LayoutParams h(@o0 View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LayoutParams(layoutParams.width, layoutParams.height);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    @o0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    @o0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(@q0 AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    @o0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(@o0 ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new LayoutParams((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @q0
    @c1({c1.a.LIBRARY_GROUP})
    public c0 m() {
        return this.f78330i;
    }

    @o0
    MaterialButton n(int i10) {
        return (MaterialButton) getChildAt(i10);
    }

    @o0
    public r o(int i10) {
        return this.f78323b.get(i10).d();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            L();
            f();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int I;
        e();
        if (this.f78322a != 2) {
            I = 0;
        } else {
            if (getOrientation() == 1) {
                throw new IllegalArgumentException("The wrap overflow mode is not compatible to the vertical orientation.");
            }
            if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
                throw new IllegalArgumentException("The wrap overflow mode is not compatible with wrap_content layout width.");
            }
            I = I(i10, i11);
        }
        G(i10, i11);
        Y();
        super.onMeasure(i10, i11);
        if (this.f78322a != 2 || I == getMeasuredHeight()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), I);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).W0(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f78323b.remove(iIndexOfChild);
        }
        this.f78331j = true;
        Y();
        L();
        e();
    }

    @o0
    public com.google.android.material.shape.e q() {
        return this.f78327f.e();
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public a0 r() {
        return this.f78327f;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            n(i10).setEnabled(z10);
        }
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (getOrientation() != i10) {
            this.f78331j = true;
        }
        super.setOrientation(i10);
    }

    @q0
    public Drawable w() {
        return this.f78334m.L();
    }

    public int x() {
        return this.f78322a;
    }

    public MaterialButtonGroup(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104685s8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonGroup(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = f78317u;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f78322a = 0;
        this.f78323b = new ArrayList();
        this.f78324c = new d();
        this.f78325d = new Comparator() { // from class: com.google.android.material.button.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MaterialButtonGroup.b(this.f78360a, (MaterialButton) obj, (MaterialButton) obj2);
            }
        };
        this.f78331j = true;
        this.f78336o = new HashMap();
        this.f78337p = new HashMap();
        this.f78338q = new ArrayList();
        this.f78339r = new ArrayList();
        this.f78340s = new ArrayList();
        Context context2 = getContext();
        TypedArray typedArrayK = com.google.android.material.internal.c0.k(context2, attributeSet, a.o.f106474j6, i10, i11, new int[0]);
        if (typedArrayK.hasValue(a.o.f106519m6)) {
            this.f78330i = c0.b(context2, typedArrayK, a.o.f106519m6);
        }
        if (typedArrayK.hasValue(a.o.f106579q6)) {
            b0 b0VarH = b0.h(context2, typedArrayK, a.o.f106579q6);
            this.f78328g = b0VarH;
            if (b0VarH == null) {
                this.f78328g = new b0.b(r.h(context2, typedArrayK.getResourceId(a.o.f106579q6, 0), typedArrayK.getResourceId(a.o.f106594r6, 0)).m()).j();
            }
        }
        if (typedArrayK.hasValue(a.o.f106534n6)) {
            this.f78327f = a0.b(context2, typedArrayK, a.o.f106534n6, new com.google.android.material.shape.a(0.0f));
        }
        this.f78329h = typedArrayK.getDimensionPixelSize(a.o.f106504l6, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayK.getBoolean(a.o.f106489k6, true));
        T(typedArrayK.getInt(a.o.f106564p6, 0));
        this.f78332k = getResources().getDimensionPixelOffset(a.f.f105231d1);
        if (F()) {
            D(context2, typedArrayK);
        }
        typedArrayK.recycle();
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        public Drawable f78341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        public CharSequence f78342b;

        public LayoutParams(@o0 Context context, @q0 AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f78341a = null;
            this.f78342b = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.f106609s6);
            this.f78341a = typedArrayObtainStyledAttributes.getDrawable(a.o.f106624t6);
            this.f78342b = typedArrayObtainStyledAttributes.getText(a.o.f106639u6);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f78341a = null;
            this.f78342b = null;
        }

        public LayoutParams(int i10, int i11, float f10) {
            super(i10, i11, f10);
            this.f78341a = null;
            this.f78342b = null;
        }

        public LayoutParams(int i10, int i11, float f10, @q0 Drawable drawable, @q0 CharSequence charSequence) {
            super(i10, i11, f10);
            this.f78341a = drawable;
            this.f78342b = charSequence;
        }

        public LayoutParams(@o0 ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f78341a = null;
            this.f78342b = null;
        }

        public LayoutParams(@o0 ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f78341a = null;
            this.f78342b = null;
        }

        public LayoutParams(@o0 LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f78341a = null;
            this.f78342b = null;
        }

        public LayoutParams(@o0 LayoutParams layoutParams) {
            super((LinearLayout.LayoutParams) layoutParams);
            this.f78341a = null;
            this.f78342b = null;
            this.f78342b = layoutParams.f78342b;
            this.f78341a = layoutParams.f78341a;
        }
    }
}