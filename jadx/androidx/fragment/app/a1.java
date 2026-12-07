package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.core.view.y1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FragmentTransitionImpl.java */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SuppressLint({"UnknownNullness"})
public abstract class a1 {

    /* JADX INFO: compiled from: FragmentTransitionImpl.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f46158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f46159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList f46160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f46161d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ArrayList f46162e;

        a(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f46158a = i10;
            this.f46159b = arrayList;
            this.f46160c = arrayList2;
            this.f46161d = arrayList3;
            this.f46162e = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i10 = 0; i10 < this.f46158a; i10++) {
                y1.E2((View) this.f46159b.get(i10), (String) this.f46160c.get(i10));
                y1.E2((View) this.f46161d.get(i10), (String) this.f46162e.get(i10));
            }
        }
    }

    protected static void f(List<View> list, View view) {
        int size = list.size();
        if (i(list, view, size)) {
            return;
        }
        if (y1.C0(view) != null) {
            list.add(view);
        }
        for (int i10 = size; i10 < list.size(); i10++) {
            View view2 = list.get(i10);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    if (!i(list, childAt, size) && y1.C0(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    private static boolean i(List<View> list, View view, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (list.get(i11) == view) {
                return true;
            }
        }
        return false;
    }

    protected static boolean l(List list) {
        return list == null || list.isEmpty();
    }

    void A(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = arrayList.get(i10);
            String strC0 = y1.C0(view2);
            arrayList4.add(strC0);
            if (strC0 != null) {
                y1.E2(view2, null);
                String str = map.get(strC0);
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        break;
                    }
                    if (str.equals(arrayList3.get(i11))) {
                        y1.E2(arrayList2.get(i11), strC0);
                        break;
                    }
                    i11++;
                }
            }
        }
        androidx.core.view.g1.a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    public abstract void B(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 View view, @androidx.annotation.o0 ArrayList<View> arrayList);

    public abstract void C(@androidx.annotation.q0 Object obj, @androidx.annotation.q0 ArrayList<View> arrayList, @androidx.annotation.q0 ArrayList<View> arrayList2);

    public abstract Object D(@androidx.annotation.q0 Object obj);

    public abstract void a(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 View view);

    public abstract void b(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 ArrayList<View> arrayList);

    public void c(@androidx.annotation.o0 Object obj) {
    }

    public void d(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 Runnable runnable) {
    }

    public abstract void e(@androidx.annotation.o0 ViewGroup viewGroup, @androidx.annotation.q0 Object obj);

    public abstract boolean g(@androidx.annotation.o0 Object obj);

    public abstract Object h(@androidx.annotation.q0 Object obj);

    @androidx.annotation.q0
    public Object j(@androidx.annotation.o0 ViewGroup viewGroup, @androidx.annotation.o0 Object obj) {
        return null;
    }

    protected void k(View view, Rect rect) {
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            view.getRootView().getLocationOnScreen(new int[2]);
            rectF.offset(r1[0], r1[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    public boolean m() {
        FragmentManager.b1(4);
        return false;
    }

    public boolean n(@androidx.annotation.o0 Object obj) {
        return false;
    }

    public abstract Object o(@androidx.annotation.q0 Object obj, @androidx.annotation.q0 Object obj2, @androidx.annotation.q0 Object obj3);

    public abstract Object p(@androidx.annotation.q0 Object obj, @androidx.annotation.q0 Object obj2, @androidx.annotation.q0 Object obj3);

    ArrayList<String> q(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = arrayList.get(i10);
            arrayList2.add(y1.C0(view));
            y1.E2(view, null);
        }
        return arrayList2;
    }

    public abstract void r(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 View view);

    public abstract void s(@androidx.annotation.o0 Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2);

    public abstract void t(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 View view, @androidx.annotation.o0 ArrayList<View> arrayList);

    public abstract void u(@androidx.annotation.o0 Object obj, @androidx.annotation.q0 Object obj2, @androidx.annotation.q0 ArrayList<View> arrayList, @androidx.annotation.q0 Object obj3, @androidx.annotation.q0 ArrayList<View> arrayList2, @androidx.annotation.q0 Object obj4, @androidx.annotation.q0 ArrayList<View> arrayList3);

    public void v(@androidx.annotation.o0 Object obj, float f10) {
    }

    public abstract void w(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 Rect rect);

    public abstract void x(@androidx.annotation.o0 Object obj, @androidx.annotation.q0 View view);

    public void y(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 Object obj, @androidx.annotation.o0 androidx.core.os.f fVar, @androidx.annotation.o0 Runnable runnable) {
        z(fragment, obj, fVar, null, runnable);
    }

    public void z(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 Object obj, @androidx.annotation.o0 androidx.core.os.f fVar, @androidx.annotation.q0 Runnable runnable, @androidx.annotation.o0 Runnable runnable2) {
        runnable2.run();
    }
}