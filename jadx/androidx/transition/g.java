package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.y1;
import androidx.transition.p;
import java.util.ArrayList;

/* JADX INFO: compiled from: GhostViewHolder.java */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
class g extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f63592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f63593b;

    /* JADX INFO: compiled from: GhostViewHolder.java */
    @androidx.annotation.x0(21)
    static class a {
        private a() {
        }

        static float a(View view) {
            return view.getZ();
        }
    }

    g(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        setClipChildren(false);
        this.f63592a = viewGroup;
        viewGroup.setTag(p.a.f63656b, this);
        y1.g(this.f63592a, this);
        this.f63593b = true;
    }

    static g b(ViewGroup viewGroup) {
        return (g) viewGroup.getTag(p.a.f63656b);
    }

    private int c(ArrayList<View> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int childCount = getChildCount() - 1;
        int i10 = 0;
        while (i10 <= childCount) {
            int i11 = (i10 + childCount) / 2;
            d(((i) getChildAt(i11)).f63611c, arrayList2);
            if (f(arrayList, arrayList2)) {
                i10 = i11 + 1;
            } else {
                childCount = i11 - 1;
            }
            arrayList2.clear();
        }
        return i10;
    }

    private static void d(View view, ArrayList<View> arrayList) {
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            d((View) parent, arrayList);
        }
        arrayList.add(view);
    }

    private static boolean e(View view, View view2) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int childCount = viewGroup.getChildCount();
        if (view.getZ() != view2.getZ()) {
            return view.getZ() > view2.getZ();
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(k0.a(viewGroup, i10));
            if (childAt == view) {
                return false;
            }
            if (childAt == view2) {
                return true;
            }
        }
        return true;
    }

    private static boolean f(ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        if (arrayList.isEmpty() || arrayList2.isEmpty() || arrayList.get(0) != arrayList2.get(0)) {
            return true;
        }
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        for (int i10 = 1; i10 < iMin; i10++) {
            View view = arrayList.get(i10);
            View view2 = arrayList2.get(i10);
            if (view != view2) {
                return e(view, view2);
            }
        }
        return arrayList2.size() == iMin;
    }

    void a(i iVar) {
        ArrayList<View> arrayList = new ArrayList<>();
        d(iVar.f63611c, arrayList);
        int iC = c(arrayList);
        if (iC < 0 || iC >= getChildCount()) {
            addView(iVar);
        } else {
            addView(iVar, iC);
        }
    }

    void g() {
        if (!this.f63593b) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        this.f63592a.getOverlay().remove(this);
        this.f63592a.getOverlay().add(this);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (!this.f63593b) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((getChildCount() == 1 && getChildAt(0) == view) || getChildCount() == 0) {
            this.f63592a.setTag(p.a.f63656b, null);
            this.f63592a.getOverlay().remove(this);
            this.f63593b = false;
        }
    }
}