package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: compiled from: ListFragment.java */
/* JADX INFO: loaded from: classes2.dex */
public class d1 extends Fragment {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f46203l = 16711681;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f46204m = 16711682;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f46205n = 16711683;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f46206a = new Handler();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f46207b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f46208c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ListAdapter f46209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ListView f46210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    View f46211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f46212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f46213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View f46214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    CharSequence f46215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f46216k;

    /* JADX INFO: compiled from: ListFragment.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListView listView = d1.this.f46210e;
            listView.focusableViewAvailable(listView);
        }
    }

    /* JADX INFO: compiled from: ListFragment.java */
    class b implements AdapterView.OnItemClickListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            d1.this.getClass();
        }
    }

    private void e() {
        if (this.f46210e != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.f46210e = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(f46203l);
            this.f46212g = textView;
            if (textView == null) {
                this.f46211f = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.f46213h = view.findViewById(f46204m);
            this.f46214i = view.findViewById(f46205n);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            ListView listView = (ListView) viewFindViewById;
            this.f46210e = listView;
            View view2 = this.f46211f;
            if (view2 != null) {
                listView.setEmptyView(view2);
            } else {
                CharSequence charSequence = this.f46215j;
                if (charSequence != null) {
                    this.f46212g.setText(charSequence);
                    this.f46210e.setEmptyView(this.f46212g);
                }
            }
        }
        this.f46216k = true;
        this.f46210e.setOnItemClickListener(this.f46208c);
        ListAdapter listAdapter = this.f46209d;
        if (listAdapter != null) {
            this.f46209d = null;
            m(listAdapter);
        } else if (this.f46213h != null) {
            o(false, false);
        }
        this.f46206a.post(this.f46207b);
    }

    private void o(boolean z10, boolean z11) {
        e();
        View view = this.f46213h;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.f46216k == z10) {
            return;
        }
        this.f46216k = z10;
        if (z10) {
            if (z11) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
                this.f46214i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
            } else {
                view.clearAnimation();
                this.f46214i.clearAnimation();
            }
            this.f46213h.setVisibility(8);
            this.f46214i.setVisibility(0);
            return;
        }
        if (z11) {
            view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
            this.f46214i.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.f46214i.clearAnimation();
        }
        this.f46213h.setVisibility(0);
        this.f46214i.setVisibility(8);
    }

    @androidx.annotation.q0
    public ListAdapter f() {
        return this.f46209d;
    }

    @androidx.annotation.o0
    public ListView g() {
        e();
        return this.f46210e;
    }

    public long h() {
        e();
        return this.f46210e.getSelectedItemId();
    }

    public int i() {
        e();
        return this.f46210e.getSelectedItemPosition();
    }

    public void j(@androidx.annotation.o0 ListView listView, @androidx.annotation.o0 View view, int i10, long j10) {
    }

    @androidx.annotation.o0
    public final ListAdapter k() {
        ListAdapter listAdapterF = f();
        if (listAdapterF != null) {
            return listAdapterF;
        }
        throw new IllegalStateException("ListFragment " + this + " does not have a ListAdapter.");
    }

    public void l(@androidx.annotation.q0 CharSequence charSequence) {
        e();
        TextView textView = this.f46212g;
        if (textView == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        textView.setText(charSequence);
        if (this.f46215j == null) {
            this.f46210e.setEmptyView(this.f46212g);
        }
        this.f46215j = charSequence;
    }

    public void m(@androidx.annotation.q0 ListAdapter listAdapter) {
        boolean z10 = this.f46209d != null;
        this.f46209d = listAdapter;
        ListView listView = this.f46210e;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (this.f46216k || z10) {
                return;
            }
            o(true, requireView().getWindowToken() != null);
        }
    }

    public void n(boolean z10) {
        o(z10, true);
    }

    @Override // androidx.fragment.app.Fragment
    @androidx.annotation.q0
    public View onCreateView(@androidx.annotation.o0 LayoutInflater layoutInflater, @androidx.annotation.q0 ViewGroup viewGroup, @androidx.annotation.q0 Bundle bundle) {
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setId(f46204m);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextRequireContext, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
        frameLayout2.setId(f46205n);
        TextView textView = new TextView(contextRequireContext);
        textView.setId(f46203l);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextRequireContext);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f46206a.removeCallbacks(this.f46207b);
        this.f46210e = null;
        this.f46216k = false;
        this.f46214i = null;
        this.f46213h = null;
        this.f46211f = null;
        this.f46212g = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@androidx.annotation.o0 View view, @androidx.annotation.q0 Bundle bundle) {
        super.onViewCreated(view, bundle);
        e();
    }

    public void p(boolean z10) {
        o(z10, false);
    }

    public void q(int i10) {
        e();
        this.f46210e.setSelection(i10);
    }
}