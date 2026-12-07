package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.annotation.d0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.accessibility.b0;
import androidx.core.view.y1;
import com.google.android.material.internal.c0;
import com.google.android.material.shape.a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialButtonToggleGroup extends MaterialButtonGroup {
    private static final String F = "MButtonToggleGroup";
    private static final int G = a.n.Mj;
    private boolean A;
    private boolean B;
    private boolean C;

    @d0
    private final int D;
    private Set<Integer> E;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final LinkedHashSet<b> f78344z;

    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.n1(b0.g.j(0, 1, MaterialButtonToggleGroup.this.k0(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    public interface b {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, @d0 int i10, boolean z10);
    }

    public MaterialButtonToggleGroup(@o0 Context context) {
        this(context, null);
    }

    private boolean E(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    private void d0(@d0 int i10, boolean z10) {
        if (i10 == -1) {
            return;
        }
        HashSet hashSet = new HashSet(this.E);
        if (z10 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.B && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i10))) {
                return;
            }
            if (!this.C || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        }
        w0(hashSet);
    }

    private void g0(@d0 int i10, boolean z10) {
        Iterator<b> it = this.f78344z.iterator();
        while (it.hasNext()) {
            it.next().a(this, i10, z10);
        }
    }

    @o0
    private String j0() {
        return (this.B ? RadioButton.class : ToggleButton.class).getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int k0(@q0 View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) == view) {
                return i10;
            }
            if ((getChildAt(i11) instanceof MaterialButton) && E(i11)) {
                i10++;
            }
        }
        return -1;
    }

    private int l0() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && E(i11)) {
                i10++;
            }
        }
        return i10;
    }

    private void q0(@d0 int i10, boolean z10) {
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById instanceof MaterialButton) {
            this.A = true;
            ((MaterialButton) viewFindViewById).setChecked(z10);
            this.A = false;
        }
    }

    private void u0(@o0 MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.C0(true);
        materialButton.B0(j0());
    }

    private void w0(Set<Integer> set) {
        Set<Integer> set2 = this.E;
        this.E = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = n(i10).getId();
            q0(id2, set.contains(Integer.valueOf(id2)));
            if (set2.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                g0(id2, set.contains(Integer.valueOf(id2)));
            }
        }
        invalidate();
    }

    private void x0() {
        String strJ0 = j0();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            n(i10).B0(strJ0);
        }
    }

    @Override // com.google.android.material.button.MaterialButtonGroup, android.view.ViewGroup
    public void addView(@o0 View view, int i10, @o0 ViewGroup.LayoutParams layoutParams) {
        if (view instanceof MaterialButton) {
            super.addView(view, i10, layoutParams);
            MaterialButton materialButton = (MaterialButton) view;
            u0(materialButton);
            d0(materialButton.getId(), materialButton.isChecked());
            y1.I1(materialButton, new a());
        }
    }

    public void b0(@o0 b bVar) {
        this.f78344z.add(bVar);
    }

    public void c0(@d0 int i10) {
        d0(i10, true);
    }

    public void e0() {
        w0(new HashSet());
    }

    public void f0() {
        this.f78344z.clear();
    }

    @d0
    public int h0() {
        if (!this.B || this.E.isEmpty()) {
            return -1;
        }
        return this.E.iterator().next().intValue();
    }

    @o0
    public List<Integer> i0() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = n(i10).getId();
            if (this.E.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    public boolean m0() {
        return this.C;
    }

    public boolean n0() {
        return this.B;
    }

    void o0(@o0 MaterialButton materialButton, boolean z10) {
        if (this.A) {
            return;
        }
        d0(materialButton.getId(), z10);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.D;
        if (i10 != -1) {
            w0(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        b0.t2(accessibilityNodeInfo).m1(b0.f.h(1, l0(), false, n0() ? 1 : 2));
    }

    public void p0(@o0 b bVar) {
        this.f78344z.remove(bVar);
    }

    public void r0(boolean z10) {
        this.C = z10;
    }

    public void s0(@androidx.annotation.h int i10) {
        t0(getResources().getBoolean(i10));
    }

    public void t0(boolean z10) {
        if (this.B != z10) {
            this.B = z10;
            e0();
        }
        x0();
    }

    public void v0(@d0 int i10) {
        d0(i10, false);
    }

    public MaterialButtonToggleGroup(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104730v8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = G;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f78344z = new LinkedHashSet<>();
        this.A = false;
        this.E = new HashSet();
        TypedArray typedArrayK = c0.k(getContext(), attributeSet, a.o.f106654v6, i10, i11, new int[0]);
        t0(typedArrayK.getBoolean(a.o.D6, false));
        this.D = typedArrayK.getResourceId(a.o.f106698y6, -1);
        this.C = typedArrayK.getBoolean(a.o.A6, false);
        if (this.f78327f == null) {
            this.f78327f = a0.c(new com.google.android.material.shape.a(0.0f));
        }
        setEnabled(typedArrayK.getBoolean(a.o.f106669w6, true));
        typedArrayK.recycle();
        setImportantForAccessibility(1);
    }
}