package com.androidquery.util;

import android.app.Activity;
import android.app.Dialog;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.Gallery;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: Common.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements Comparator<File>, Runnable, View.OnClickListener, View.OnLongClickListener, AdapterView.OnItemClickListener, AbsListView.OnScrollListener, AdapterView.OnItemSelectedListener, TextWatcher {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final int f72888l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected static final int f72889m = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f72890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f72892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f72893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Class<?>[] f72894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f72895f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AbsListView.OnScrollListener f72897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f72898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f72899j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f72896g = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f72900k = false;

    private void A(ExpandableListView expandableListView, int i10) {
        ExpandableListView expandableListView2 = expandableListView;
        expandableListView2.setTag(d.f72925y, Integer.valueOf(i10));
        if (i10 == 0) {
            int firstVisiblePosition = expandableListView2.getFirstVisiblePosition();
            int lastVisiblePosition = expandableListView2.getLastVisiblePosition() - firstVisiblePosition;
            ExpandableListAdapter expandableListAdapter = expandableListView2.getExpandableListAdapter();
            int i11 = 0;
            while (i11 <= lastVisiblePosition) {
                long expandableListPosition = expandableListView2.getExpandableListPosition(i11 + firstVisiblePosition);
                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(expandableListPosition);
                int packedPositionChild = ExpandableListView.getPackedPositionChild(expandableListPosition);
                if (packedPositionGroup >= 0) {
                    View childAt = expandableListView2.getChildAt(i11);
                    Long l10 = (Long) childAt.getTag(d.f72925y);
                    if (l10 != null && l10.longValue() == expandableListPosition) {
                        if (packedPositionChild == -1) {
                            expandableListAdapter.getGroupView(packedPositionGroup, expandableListView2.isGroupExpanded(packedPositionGroup), childAt, expandableListView2);
                        } else {
                            expandableListAdapter.getChildView(packedPositionGroup, packedPositionChild, packedPositionChild == expandableListAdapter.getChildrenCount(packedPositionGroup) - 1, childAt, expandableListView2);
                        }
                        childAt.setTag(d.f72925y, null);
                    }
                }
                i11++;
                expandableListView2 = expandableListView;
            }
        }
    }

    private void C(AbsListView absListView, int i10) {
        absListView.setTag(d.f72925y, Integer.valueOf(i10));
        if (i10 == 0) {
            int firstVisiblePosition = absListView.getFirstVisiblePosition();
            int lastVisiblePosition = absListView.getLastVisiblePosition() - firstVisiblePosition;
            ListAdapter listAdapter = (ListAdapter) absListView.getAdapter();
            for (int i11 = 0; i11 <= lastVisiblePosition; i11++) {
                long j10 = i11 + firstVisiblePosition;
                View childAt = absListView.getChildAt(i11);
                if (((Number) childAt.getTag(d.f72925y)) != null) {
                    listAdapter.getView((int) j10, childAt, absListView);
                    childAt.setTag(d.f72925y, null);
                }
            }
        }
    }

    public static boolean D(int i10, int i11, View view, ViewGroup viewGroup, String str) {
        if (str != null && !com.androidquery.callback.d.Q1(str)) {
            AbsListView absListView = (AbsListView) viewGroup;
            if (((AbsListView.OnScrollListener) viewGroup.getTag(d.f72923w)) == null) {
                c cVar = new c();
                absListView.setOnScrollListener(cVar);
                viewGroup.setTag(d.f72923w, cVar);
            }
            Integer num = (Integer) absListView.getTag(d.f72925y);
            if (num != null && num.intValue() != 0 && num.intValue() != 1) {
                long packedPositionForChild = i11;
                if (viewGroup instanceof ExpandableListView) {
                    packedPositionForChild = ExpandableListView.getPackedPositionForChild(i10, i11);
                }
                view.setTag(d.f72925y, Long.valueOf(packedPositionForChild));
                return true;
            }
        }
        return false;
    }

    public static boolean L(int i10, View view, ViewGroup viewGroup, String str) {
        return viewGroup instanceof Gallery ? Q(i10, view, viewGroup, str) : D(-2, i10, view, viewGroup, str);
    }

    public static boolean P(View view, ViewGroup viewGroup, String str, float f10, boolean z10) {
        return L(-1, view, viewGroup, str);
    }

    private static boolean Q(int i10, View view, ViewGroup viewGroup, String str) {
        Integer num = 0;
        if (str == null || com.androidquery.callback.d.Q1(str)) {
            return false;
        }
        Gallery gallery = (Gallery) viewGroup;
        Integer num2 = (Integer) gallery.getTag(d.f72925y);
        if (num2 == null) {
            gallery.setTag(d.f72925y, num);
            gallery.setCallbackDuringFling(false);
            new c().r(gallery);
        } else {
            num = num2;
        }
        int lastVisiblePosition = ((gallery.getLastVisiblePosition() - gallery.getFirstVisiblePosition()) / 2) + 1;
        int iIntValue = num.intValue() - lastVisiblePosition;
        int iIntValue2 = num.intValue() + lastVisiblePosition;
        if (iIntValue < 0) {
            iIntValue2 -= iIntValue;
            iIntValue = 0;
        }
        if (i10 < iIntValue || i10 > iIntValue2) {
            view.setTag(d.f72925y, null);
            return true;
        }
        view.setTag(d.f72925y, Integer.valueOf(i10));
        return false;
    }

    public static void R(Object obj, String str, boolean z10) {
        if (obj != null) {
            if (!(obj instanceof View)) {
                if (obj instanceof Dialog) {
                    Dialog dialog = (Dialog) obj;
                    com.androidquery.a aVar = new com.androidquery.a(dialog.getContext());
                    if (z10) {
                        aVar.y1(dialog);
                        return;
                    } else {
                        aVar.C(dialog);
                        return;
                    }
                }
                if (obj instanceof Activity) {
                    Activity activity = (Activity) obj;
                    activity.setProgressBarIndeterminateVisibility(z10);
                    activity.setProgressBarVisibility(z10);
                    if (z10) {
                        activity.setProgress(0);
                        return;
                    }
                    return;
                }
                return;
            }
            View view = (View) obj;
            ProgressBar progressBar = obj instanceof ProgressBar ? (ProgressBar) obj : null;
            if (z10) {
                view.setTag(d.f72922v, str);
                view.setVisibility(0);
                if (progressBar != null) {
                    progressBar.setProgress(0);
                    progressBar.setMax(100);
                    return;
                }
                return;
            }
            Object tag = view.getTag(d.f72922v);
            if (tag == null || tag.equals(str)) {
                view.setTag(d.f72922v, null);
                if (progressBar == null || progressBar.isIndeterminate()) {
                    view.setVisibility(8);
                }
            }
        }
    }

    private void a(AbsListView absListView, int i10) {
        int count = absListView.getCount();
        int lastVisiblePosition = absListView.getLastVisiblePosition();
        if (i10 != 0 || count != lastVisiblePosition + 1) {
            this.f72898i = -1;
        } else if (lastVisiblePosition != this.f72898i) {
            this.f72898i = lastVisiblePosition;
            p(absListView, Integer.valueOf(i10));
        }
    }

    private Object p(Object... objArr) {
        String str = this.f72891b;
        if (str != null) {
            Object[] objArr2 = this.f72892c;
            Object[] objArr3 = objArr2 != null ? objArr2 : objArr;
            Object obj = this.f72890a;
            return a.C(obj == null ? this : obj, str, this.f72893d, true, this.f72894e, objArr3);
        }
        int i10 = this.f72895f;
        if (i10 == 0) {
            return null;
        }
        if (i10 == 1) {
            Object[] objArr4 = this.f72892c;
            a.X((File) objArr4[0], (byte[]) objArr4[1]);
            return null;
        }
        if (i10 != 2) {
            return null;
        }
        Object[] objArr5 = this.f72892c;
        a.b((File) objArr5[0], ((Long) objArr5[1]).longValue(), ((Long) this.f72892c[2]).longValue());
        return null;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        long jLastModified = file.lastModified();
        long jLastModified2 = file2.lastModified();
        if (jLastModified2 > jLastModified) {
            return 1;
        }
        return jLastModified2 == jLastModified ? 0 : -1;
    }

    public c g(Object obj, String str, boolean z10, Class<?>[] clsArr) {
        this.f72890a = obj;
        this.f72891b = str;
        this.f72893d = z10;
        this.f72894e = clsArr;
        return this;
    }

    public void h(AbsListView.OnScrollListener onScrollListener) {
        this.f72897h = onScrollListener;
    }

    public int k() {
        return this.f72896g;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        p(view);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        p(adapterView, view, Integer.valueOf(i10), Long.valueOf(j10));
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        int i11;
        p(adapterView, view, Integer.valueOf(i10), Long.valueOf(j10));
        AdapterView.OnItemSelectedListener onItemSelectedListener = this.f72899j;
        if (onItemSelectedListener != null) {
            i11 = i10;
            onItemSelectedListener.onItemSelected(adapterView, view, i11, j10);
        } else {
            i11 = i10;
        }
        if (!this.f72900k || ((Integer) adapterView.getTag(d.f72925y)).intValue() == i11) {
            return;
        }
        Adapter adapter = adapterView.getAdapter();
        adapterView.setTag(d.f72925y, Integer.valueOf(i11));
        int childCount = adapterView.getChildCount();
        int firstVisiblePosition = adapterView.getFirstVisiblePosition();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = adapterView.getChildAt(i12);
            int i13 = firstVisiblePosition + i12;
            Integer num = (Integer) childAt.getTag(d.f72925y);
            if (num == null || num.intValue() != i13) {
                adapter.getView(i13, childAt, adapterView);
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        Object objP = p(view);
        if (objP instanceof Boolean) {
            return ((Boolean) objP).booleanValue();
        }
        return false;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
        AdapterView.OnItemSelectedListener onItemSelectedListener = this.f72899j;
        if (onItemSelectedListener != null) {
            onItemSelectedListener.onNothingSelected(adapterView);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        a(absListView, this.f72896g);
        AbsListView.OnScrollListener onScrollListener = this.f72897h;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i10, i11, i12);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i10) {
        this.f72896g = i10;
        a(absListView, i10);
        if (absListView instanceof ExpandableListView) {
            A((ExpandableListView) absListView, i10);
        } else {
            C(absListView, i10);
        }
        AbsListView.OnScrollListener onScrollListener = this.f72897h;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i10);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        p(charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public void r(Gallery gallery) {
        this.f72899j = gallery.getOnItemSelectedListener();
        this.f72900k = true;
        gallery.setOnItemSelectedListener(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        p(new Object[0]);
    }

    public c u(int i10, Object... objArr) {
        this.f72895f = i10;
        this.f72892c = objArr;
        return this;
    }
}