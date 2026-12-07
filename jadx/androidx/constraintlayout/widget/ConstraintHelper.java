package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.o0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import androidx.constraintlayout.widget.h;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ConstraintHelper extends View {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected static final String f40884j = "CONSTRAINT_LAYOUT_HELPER_CHILD";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int[] f40885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f40886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f40887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected androidx.constraintlayout.core.widgets.i f40888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f40889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f40890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f40891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View[] f40892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected HashMap<Integer, String> f40893i;

    public ConstraintHelper(Context context) {
        super(context);
        this.f40885a = new int[32];
        this.f40889e = false;
        this.f40892h = null;
        this.f40893i = new HashMap<>();
        this.f40887c = context;
        C(null);
    }

    public static boolean D(View view) {
        return "CONSTRAINT_LAYOUT_HELPER_CHILD" == view.getTag();
    }

    private void n(String str) {
        String strTrim;
        int iY;
        if (str == null || str.length() == 0 || this.f40887c == null || (iY = y((strTrim = str.trim()))) == 0) {
            return;
        }
        this.f40893i.put(Integer.valueOf(iY), strTrim);
        o(iY);
    }

    private void o(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f40886b + 1;
        int[] iArr = this.f40885a;
        if (i11 > iArr.length) {
            this.f40885a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f40885a;
        int i12 = this.f40886b;
        iArr2[i12] = i10;
        this.f40886b = i12 + 1;
    }

    private void p(String str) {
        if (str == null || str.length() == 0 || this.f40887c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && strTrim.equals(((ConstraintLayout.LayoutParams) layoutParams).f40928c0) && childAt.getId() != -1) {
                o(childAt.getId());
            }
        }
    }

    private int[] w(String str) {
        String[] strArrSplit = str.split(",");
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        for (String str2 : strArrSplit) {
            int iY = y(str2.trim());
            if (iY != 0) {
                iArr[i10] = iY;
                i10++;
            }
        }
        return i10 != strArrSplit.length ? Arrays.copyOf(iArr, i10) : iArr;
    }

    private int x(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f40887c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int y(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iX = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objQ = constraintLayout.q(0, str);
            if (objQ instanceof Integer) {
                iX = ((Integer) objQ).intValue();
            }
        }
        if (iX == 0 && constraintLayout != null) {
            iX = x(constraintLayout, str);
        }
        if (iX == 0) {
            try {
                iX = h.b.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iX == 0 ? this.f40887c.getResources().getIdentifier(str, "id", this.f40887c.getPackageName()) : iX;
    }

    protected View[] A(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f40892h;
        if (viewArr == null || viewArr.length != this.f40886b) {
            this.f40892h = new View[this.f40886b];
        }
        for (int i10 = 0; i10 < this.f40886b; i10++) {
            this.f40892h[i10] = constraintLayout.E(this.f40885a[i10]);
        }
        return this.f40892h;
    }

    public int B(int i10) {
        int i11 = -1;
        for (int i12 : this.f40885a) {
            i11++;
            if (i12 == i10) {
                return i11;
            }
        }
        return i11;
    }

    protected void C(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.H1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.f41844r2) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f40890f = string;
                    H(string);
                } else if (index == h.c.f41859s2) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f40891g = string2;
                    I(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void E(e.a aVar, androidx.constraintlayout.core.widgets.j jVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<androidx.constraintlayout.core.widgets.e> sparseArray) {
        e.b bVar = aVar.f41177e;
        int[] iArr = bVar.f41253k0;
        if (iArr != null) {
            J(iArr);
        } else {
            String str = bVar.f41255l0;
            if (str != null) {
                if (str.length() > 0) {
                    e.b bVar2 = aVar.f41177e;
                    bVar2.f41253k0 = w(bVar2.f41255l0);
                } else {
                    aVar.f41177e.f41253k0 = null;
                }
            }
        }
        if (jVar == null) {
            return;
        }
        jVar.b();
        if (aVar.f41177e.f41253k0 == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            int[] iArr2 = aVar.f41177e.f41253k0;
            if (i10 >= iArr2.length) {
                return;
            }
            androidx.constraintlayout.core.widgets.e eVar = sparseArray.get(iArr2[i10]);
            if (eVar != null) {
                jVar.a(eVar);
            }
            i10++;
        }
    }

    public int F(View view) {
        int i10;
        int id2 = view.getId();
        int i11 = -1;
        if (id2 == -1) {
            return -1;
        }
        this.f40890f = null;
        int i12 = 0;
        while (true) {
            if (i12 >= this.f40886b) {
                break;
            }
            if (this.f40885a[i12] == id2) {
                int i13 = i12;
                while (true) {
                    i10 = this.f40886b;
                    if (i13 >= i10 - 1) {
                        break;
                    }
                    int[] iArr = this.f40885a;
                    int i14 = i13 + 1;
                    iArr[i13] = iArr[i14];
                    i13 = i14;
                }
                this.f40885a[i10 - 1] = 0;
                this.f40886b = i10 - 1;
                i11 = i12;
            } else {
                i12++;
            }
        }
        requestLayout();
        return i11;
    }

    public void G(androidx.constraintlayout.core.widgets.e eVar, boolean z10) {
    }

    protected void H(String str) {
        this.f40890f = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f40886b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                n(str.substring(i10));
                return;
            } else {
                n(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    protected void I(String str) {
        this.f40891g = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f40886b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                p(str.substring(i10));
                return;
            } else {
                p(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void J(int[] iArr) {
        this.f40890f = null;
        this.f40886b = 0;
        for (int i10 : iArr) {
            o(i10);
        }
    }

    public void K(ConstraintLayout constraintLayout) {
    }

    public void L(ConstraintLayout constraintLayout) {
    }

    public void M(ConstraintLayout constraintLayout) {
    }

    public void N(ConstraintLayout constraintLayout) {
    }

    public void O(androidx.constraintlayout.core.widgets.f fVar, androidx.constraintlayout.core.widgets.i iVar, SparseArray<androidx.constraintlayout.core.widgets.e> sparseArray) {
        iVar.b();
        for (int i10 = 0; i10 < this.f40886b; i10++) {
            iVar.a(sparseArray.get(this.f40885a[i10]));
        }
    }

    public void P(ConstraintLayout constraintLayout) {
        String str;
        int iX;
        if (isInEditMode()) {
            H(this.f40890f);
        }
        androidx.constraintlayout.core.widgets.i iVar = this.f40888d;
        if (iVar == null) {
            return;
        }
        iVar.b();
        for (int i10 = 0; i10 < this.f40886b; i10++) {
            int i11 = this.f40885a[i10];
            View viewE = constraintLayout.E(i11);
            if (viewE == null && (iX = x(constraintLayout, (str = this.f40893i.get(Integer.valueOf(i11))))) != 0) {
                this.f40885a[i10] = iX;
                this.f40893i.put(Integer.valueOf(iX), str);
                viewE = constraintLayout.E(iX);
            }
            if (viewE != null) {
                this.f40888d.a(constraintLayout.F(viewE));
            }
        }
        this.f40888d.c(constraintLayout.f40897c);
    }

    public void Q() {
        if (this.f40888d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).f40966v0 = (androidx.constraintlayout.core.widgets.e) this.f40888d;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f40890f;
        if (str != null) {
            H(str);
        }
        String str2 = this.f40891g;
        if (str2 != null) {
            I(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(@o0 Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f40889e) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void q(View view) {
        if (view == this || view.getId() == -1 || view.getParent() == null) {
            return;
        }
        this.f40890f = null;
        o(view.getId());
        requestLayout();
    }

    public void r() {
    }

    protected void s() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        t((ConstraintLayout) parent);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f40890f == null) {
            o(i10);
        }
    }

    protected void t(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f40886b; i10++) {
            View viewE = constraintLayout.E(this.f40885a[i10]);
            if (viewE != null) {
                viewE.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewE.setTranslationZ(viewE.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected void u(ConstraintLayout constraintLayout) {
    }

    public boolean v(int i10) {
        for (int i11 : this.f40885a) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public int[] z() {
        return Arrays.copyOf(this.f40885a, this.f40886b);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40885a = new int[32];
        this.f40889e = false;
        this.f40892h = null;
        this.f40893i = new HashMap<>();
        this.f40887c = context;
        C(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40885a = new int[32];
        this.f40889e = false;
        this.f40892h = null;
        this.f40893i = new HashMap<>();
        this.f40887c = context;
        C(attributeSet);
    }
}