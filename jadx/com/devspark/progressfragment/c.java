package com.devspark.progressfragment;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.devspark.progressfragment.b;

/* JADX INFO: compiled from: SherlockGridFragment.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f77120a = new Handler();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f77121b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f77122c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ListAdapter f77123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GridView f77124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f77125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f77126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f77127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f77128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f77129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f77130k;

    /* JADX INFO: compiled from: SherlockGridFragment.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f77124e.focusableViewAvailable(c.this.f77124e);
        }
    }

    /* JADX INFO: compiled from: SherlockGridFragment.java */
    class b implements AdapterView.OnItemClickListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            c.this.getClass();
        }
    }

    private void f() {
        if (this.f77124e != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof GridView) {
            this.f77124e = (GridView) view;
        } else {
            View viewFindViewById = view.findViewById(R.id.empty);
            if (viewFindViewById == null) {
                this.f77126g.setVisibility(8);
            } else if (viewFindViewById instanceof TextView) {
                this.f77126g = (TextView) viewFindViewById;
            } else {
                this.f77125f = viewFindViewById;
            }
            this.f77127h = view.findViewById(b.g.f76600p0);
            this.f77128i = view.findViewById(b.g.T);
            View viewFindViewById2 = view.findViewById(b.g.S);
            if (!(viewFindViewById2 instanceof GridView)) {
                throw new RuntimeException("Content has view with id attribute 'R.id.grid' that is not a GridView class");
            }
            GridView gridView = (GridView) viewFindViewById2;
            this.f77124e = gridView;
            if (gridView == null) {
                throw new RuntimeException("Your content must have a GridView whose id attribute is 'R.id.grid'");
            }
            View view2 = this.f77125f;
            if (view2 != null) {
                gridView.setEmptyView(view2);
            } else {
                CharSequence charSequence = this.f77129j;
                if (charSequence != null) {
                    this.f77126g.setText(charSequence);
                    this.f77124e.setEmptyView(this.f77126g);
                }
            }
        }
        this.f77130k = true;
        this.f77124e.setOnItemClickListener(this.f77122c);
        ListAdapter listAdapter = this.f77123d;
        if (listAdapter != null) {
            this.f77123d = null;
            m(listAdapter);
        } else if (this.f77127h != null) {
            o(false, false);
        }
        this.f77120a.post(this.f77121b);
    }

    private void o(boolean z10, boolean z11) {
        f();
        View view = this.f77127h;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.f77130k == z10) {
            return;
        }
        this.f77130k = z10;
        if (z10) {
            if (z11) {
                view.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.fade_out));
                this.f77128i.startAnimation(AnimationUtils.loadAnimation(getActivity(), 17432576));
            } else {
                view.clearAnimation();
                this.f77128i.clearAnimation();
            }
            this.f77127h.setVisibility(8);
            this.f77128i.setVisibility(0);
            return;
        }
        if (z11) {
            view.startAnimation(AnimationUtils.loadAnimation(getActivity(), 17432576));
            this.f77128i.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.f77128i.clearAnimation();
        }
        this.f77127h.setVisibility(0);
        this.f77128i.setVisibility(8);
    }

    public ListAdapter g() {
        return this.f77123d;
    }

    public GridView h() {
        f();
        return this.f77124e;
    }

    public long i() {
        f();
        return this.f77124e.getSelectedItemId();
    }

    public int j() {
        f();
        return this.f77124e.getSelectedItemPosition();
    }

    public void k(GridView gridView, View view, int i10, long j10) {
    }

    public void l(CharSequence charSequence) {
        f();
        TextView textView = this.f77126g;
        if (textView == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        textView.setText(charSequence);
        if (this.f77129j == null) {
            this.f77124e.setEmptyView(this.f77126g);
        }
        this.f77129j = charSequence;
    }

    public void m(ListAdapter listAdapter) {
        boolean z10 = this.f77123d != null;
        this.f77123d = listAdapter;
        GridView gridView = this.f77124e;
        if (gridView != null) {
            gridView.setAdapter(listAdapter);
            if (this.f77130k || z10) {
                return;
            }
            o(true, getView().getWindowToken() != null);
        }
    }

    public void n(boolean z10) {
        o(z10, true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(b.i.D, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f77120a.removeCallbacks(this.f77121b);
        this.f77124e = null;
        this.f77130k = false;
        this.f77128i = null;
        this.f77127h = null;
        this.f77125f = null;
        this.f77126g = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        f();
    }

    public void p(boolean z10) {
        o(z10, false);
    }

    public void q(int i10) {
        f();
        this.f77124e.setSelection(i10);
    }
}