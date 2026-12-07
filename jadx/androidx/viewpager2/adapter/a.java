package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.a1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.s0;
import androidx.camera.camera2.internal.q2;
import androidx.collection.e0;
import androidx.collection.i1;
import androidx.core.util.t;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w0;
import androidx.lifecycle.d0;
import androidx.lifecycle.j0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: FragmentStateAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends RecyclerView.h<androidx.viewpager2.adapter.b> implements androidx.viewpager2.adapter.c {
    private static final long GRACE_WINDOW_TIME_MS = 10000;
    private static final String KEY_PREFIX_FRAGMENT = "f#";
    private static final String KEY_PREFIX_STATE = "s#";
    g mFragmentEventDispatcher;
    final FragmentManager mFragmentManager;
    private h mFragmentMaxLifecycleEnforcer;
    final i1<Fragment> mFragments;
    private boolean mHasStaleFragments;
    boolean mIsInGracePeriod;
    private final i1<Integer> mItemIdToViewHolder;
    final d0 mLifecycle;
    private final i1<Fragment.SavedState> mSavedStates;

    /* JADX INFO: renamed from: androidx.viewpager2.adapter.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentStateAdapter.java */
    class C0620a implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.viewpager2.adapter.b f64028a;

        C0620a(androidx.viewpager2.adapter.b bVar) {
            this.f64028a = bVar;
        }

        @Override // androidx.lifecycle.j0
        public void k(@o0 androidx.lifecycle.o0 o0Var, @o0 d0.a aVar) {
            if (a.this.shouldDelayFragmentTransactions()) {
                return;
            }
            o0Var.getLifecycle().g(this);
            if (((FrameLayout) this.f64028a.itemView).isAttachedToWindow()) {
                a.this.placeFragmentInViewHolder(this.f64028a);
            }
        }
    }

    /* JADX INFO: compiled from: FragmentStateAdapter.java */
    class b extends FragmentManager.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f64030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FrameLayout f64031b;

        b(Fragment fragment, FrameLayout frameLayout) {
            this.f64030a = fragment;
            this.f64031b = frameLayout;
        }

        @Override // androidx.fragment.app.FragmentManager.n
        public void m(@o0 FragmentManager fragmentManager, @o0 Fragment fragment, @o0 View view, @q0 Bundle bundle) {
            if (fragment == this.f64030a) {
                fragmentManager.h2(this);
                a.this.addViewToContainer(view, this.f64031b);
            }
        }
    }

    /* JADX INFO: compiled from: FragmentStateAdapter.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            aVar.mIsInGracePeriod = false;
            aVar.gcFragments();
        }
    }

    /* JADX INFO: compiled from: FragmentStateAdapter.java */
    class d implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f64034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f64035b;

        d(Handler handler, Runnable runnable) {
            this.f64034a = handler;
            this.f64035b = runnable;
        }

        @Override // androidx.lifecycle.j0
        public void k(@o0 androidx.lifecycle.o0 o0Var, @o0 d0.a aVar) {
            if (aVar == d0.a.ON_DESTROY) {
                this.f64034a.removeCallbacks(this.f64035b);
                o0Var.getLifecycle().g(this);
            }
        }
    }

    /* JADX INFO: compiled from: FragmentStateAdapter.java */
    private static abstract class e extends RecyclerView.j {
        private e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void b(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void c(int i10, int i11, @q0 Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void d(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void e(int i10, int i11, int i12) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void f(int i10, int i11) {
            a();
        }

        e(C0620a c0620a) {
        }
    }

    /* JADX INFO: compiled from: FragmentStateAdapter.java */
    @a1(level = a1.a.WARNING)
    public @interface f {
    }

    /* JADX INFO: compiled from: FragmentStateAdapter.java */
    static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<i> f64037a = new CopyOnWriteArrayList();

        g() {
        }

        public List<i.b> a(Fragment fragment, d0.b bVar) {
            ArrayList arrayList = new ArrayList();
            Iterator<i> it = this.f64037a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a(fragment, bVar));
            }
            return arrayList;
        }

        public void b(List<i.b> list) {
            Iterator<i.b> it = list.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }

        public List<i.b> c(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator<i> it = this.f64037a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().b(fragment));
            }
            return arrayList;
        }

        public List<i.b> d(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator<i> it = this.f64037a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().c(fragment));
            }
            return arrayList;
        }

        @s0(markerClass = {f.class})
        public List<i.b> e(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator<i> it = this.f64037a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().d(fragment));
            }
            return arrayList;
        }

        public void f(i iVar) {
            this.f64037a.add(iVar);
        }

        public void g(i iVar) {
            this.f64037a.remove(iVar);
        }
    }

    /* JADX INFO: compiled from: FragmentStateAdapter.java */
    class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ViewPager2.j f64038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView.j f64039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j0 f64040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ViewPager2 f64041d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f64042e = -1;

        /* JADX INFO: renamed from: androidx.viewpager2.adapter.a$h$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FragmentStateAdapter.java */
        class C0621a extends ViewPager2.j {
            C0621a() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.j
            public void onPageScrollStateChanged(int i10) {
                h.this.d(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.j
            public void onPageSelected(int i10) {
                h.this.d(false);
            }
        }

        /* JADX INFO: compiled from: FragmentStateAdapter.java */
        class b extends e {
            b() {
            }

            @Override // androidx.viewpager2.adapter.a.e, androidx.recyclerview.widget.RecyclerView.j
            public void a() {
                h.this.d(true);
            }
        }

        /* JADX INFO: compiled from: FragmentStateAdapter.java */
        class c implements j0 {
            c() {
            }

            @Override // androidx.lifecycle.j0
            public void k(@o0 androidx.lifecycle.o0 o0Var, @o0 d0.a aVar) {
                h.this.d(false);
            }
        }

        h() {
        }

        @o0
        private ViewPager2 a(@o0 RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        void b(@o0 RecyclerView recyclerView) {
            this.f64041d = a(recyclerView);
            C0621a c0621a = new C0621a();
            this.f64038a = c0621a;
            this.f64041d.u(c0621a);
            b bVar = new b();
            this.f64039b = bVar;
            a.this.registerAdapterDataObserver(bVar);
            c cVar = new c();
            this.f64040c = cVar;
            a.this.mLifecycle.c(cVar);
        }

        void c(@o0 RecyclerView recyclerView) {
            a(recyclerView).K(this.f64038a);
            a.this.unregisterAdapterDataObserver(this.f64039b);
            a.this.mLifecycle.g(this.f64040c);
            this.f64041d = null;
        }

        void d(boolean z10) {
            int iH;
            Fragment fragment;
            if (a.this.shouldDelayFragmentTransactions() || this.f64041d.n() != 0 || a.this.mFragments.k() || a.this.getItemCount() == 0 || (iH = this.f64041d.h()) >= a.this.getItemCount()) {
                return;
            }
            long itemId = a.this.getItemId(iH);
            if ((itemId != this.f64042e || z10) && (fragment = (Fragment) a.this.mFragments.g(itemId)) != null && fragment.isAdded()) {
                this.f64042e = itemId;
                w0 w0VarW = a.this.mFragmentManager.w();
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                Fragment fragment2 = null;
                for (int i11 = 0; i11 < a.this.mFragments.v(); i11++) {
                    long jL = a.this.mFragments.l(i11);
                    Fragment fragment3 = (Fragment) a.this.mFragments.w(i11);
                    if (fragment3.isAdded()) {
                        if (jL != this.f64042e) {
                            d0.b bVar = d0.b.STARTED;
                            w0VarW.P(fragment3, bVar);
                            arrayList.add(a.this.mFragmentEventDispatcher.a(fragment3, bVar));
                        } else {
                            fragment2 = fragment3;
                        }
                        fragment3.setMenuVisibility(jL == this.f64042e);
                    }
                }
                if (fragment2 != null) {
                    d0.b bVar2 = d0.b.RESUMED;
                    w0VarW.P(fragment2, bVar2);
                    arrayList.add(a.this.mFragmentEventDispatcher.a(fragment2, bVar2));
                }
                if (w0VarW.A()) {
                    return;
                }
                w0VarW.s();
                Collections.reverse(arrayList);
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    a.this.mFragmentEventDispatcher.b((List) obj);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FragmentStateAdapter.java */
    public static abstract class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private static final b f64047a = new C0622a();

        /* JADX INFO: renamed from: androidx.viewpager2.adapter.a$i$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FragmentStateAdapter.java */
        class C0622a implements b {
            C0622a() {
            }

            @Override // androidx.viewpager2.adapter.a.i.b
            public void a() {
            }
        }

        /* JADX INFO: compiled from: FragmentStateAdapter.java */
        public interface b {
            void a();
        }

        @o0
        public b a(@o0 Fragment fragment, @o0 d0.b bVar) {
            return f64047a;
        }

        @o0
        public b b(@o0 Fragment fragment) {
            return f64047a;
        }

        @o0
        public b c(@o0 Fragment fragment) {
            return f64047a;
        }

        @f
        @o0
        public b d(@o0 Fragment fragment) {
            return f64047a;
        }
    }

    public a(@o0 FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }

    @o0
    private static String createKey(@o0 String str, long j10) {
        return str + j10;
    }

    private void ensureFragment(int i10) {
        long itemId = getItemId(i10);
        if (this.mFragments.d(itemId)) {
            return;
        }
        Fragment fragmentCreateFragment = createFragment(i10);
        fragmentCreateFragment.setInitialSavedState((Fragment.SavedState) this.mSavedStates.g(itemId));
        this.mFragments.m(itemId, fragmentCreateFragment);
    }

    private boolean isFragmentViewBound(long j10) {
        View view;
        if (this.mItemIdToViewHolder.d(j10)) {
            return true;
        }
        Fragment fragment = (Fragment) this.mFragments.g(j10);
        return (fragment == null || (view = fragment.getView()) == null || view.getParent() == null) ? false : true;
    }

    private static boolean isValidKey(@o0 String str, @o0 String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    private Long itemForViewHolder(int i10) {
        Long lValueOf = null;
        for (int i11 = 0; i11 < this.mItemIdToViewHolder.v(); i11++) {
            if (((Integer) this.mItemIdToViewHolder.w(i11)).intValue() == i10) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.mItemIdToViewHolder.l(i11));
            }
        }
        return lValueOf;
    }

    private static long parseIdFromKey(@o0 String str, @o0 String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    private void removeFragment(long j10) {
        ViewParent parent;
        Fragment fragment = (Fragment) this.mFragments.g(j10);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!containsItem(j10)) {
            this.mSavedStates.p(j10);
        }
        if (!fragment.isAdded()) {
            this.mFragments.p(j10);
            return;
        }
        if (shouldDelayFragmentTransactions()) {
            this.mHasStaleFragments = true;
            return;
        }
        if (fragment.isAdded() && containsItem(j10)) {
            List<i.b> listE = this.mFragmentEventDispatcher.e(fragment);
            Fragment.SavedState savedStateV1 = this.mFragmentManager.V1(fragment);
            this.mFragmentEventDispatcher.b(listE);
            this.mSavedStates.m(j10, savedStateV1);
        }
        List<i.b> listD = this.mFragmentEventDispatcher.d(fragment);
        try {
            w0 w0VarW = this.mFragmentManager.w();
            w0VarW.B(fragment);
            w0VarW.s();
            this.mFragments.p(j10);
        } finally {
            this.mFragmentEventDispatcher.b(listD);
        }
    }

    private void scheduleGracePeriodEnd() {
        Handler handler = new Handler(Looper.getMainLooper());
        c cVar = new c();
        this.mLifecycle.c(new d(handler, cVar));
        handler.postDelayed(cVar, 10000L);
    }

    private void scheduleViewAttach(Fragment fragment, @o0 FrameLayout frameLayout) {
        this.mFragmentManager.D1(new b(fragment, frameLayout), false);
    }

    void addViewToContainer(@o0 View view, @o0 FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public boolean containsItem(long j10) {
        return j10 >= 0 && j10 < ((long) getItemCount());
    }

    @o0
    public abstract Fragment createFragment(int i10);

    void gcFragments() {
        if (!this.mHasStaleFragments || shouldDelayFragmentTransactions()) {
            return;
        }
        androidx.collection.d dVar = new androidx.collection.d();
        for (int i10 = 0; i10 < this.mFragments.v(); i10++) {
            long jL = this.mFragments.l(i10);
            if (!containsItem(jL)) {
                dVar.add(Long.valueOf(jL));
                this.mItemIdToViewHolder.p(jL);
            }
        }
        if (!this.mIsInGracePeriod) {
            this.mHasStaleFragments = false;
            for (int i11 = 0; i11 < this.mFragments.v(); i11++) {
                long jL2 = this.mFragments.l(i11);
                if (!isFragmentViewBound(jL2)) {
                    dVar.add(Long.valueOf(jL2));
                }
            }
        }
        Iterator it = dVar.iterator();
        while (true) {
            e0 e0Var = (e0) it;
            if (!e0Var.hasNext()) {
                return;
            } else {
                removeFragment(((Long) e0Var.next()).longValue());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @androidx.annotation.i
    public void onAttachedToRecyclerView(@o0 RecyclerView recyclerView) {
        t.a(this.mFragmentMaxLifecycleEnforcer == null);
        h hVar = new h();
        this.mFragmentMaxLifecycleEnforcer = hVar;
        hVar.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @androidx.annotation.i
    public void onDetachedFromRecyclerView(@o0 RecyclerView recyclerView) {
        this.mFragmentMaxLifecycleEnforcer.c(recyclerView);
        this.mFragmentMaxLifecycleEnforcer = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final boolean onFailedToRecycleView(@o0 androidx.viewpager2.adapter.b bVar) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void onViewRecycled(@o0 androidx.viewpager2.adapter.b bVar) {
        Long lItemForViewHolder = itemForViewHolder(((FrameLayout) bVar.itemView).getId());
        if (lItemForViewHolder != null) {
            removeFragment(lItemForViewHolder.longValue());
            this.mItemIdToViewHolder.p(lItemForViewHolder.longValue());
        }
    }

    void placeFragmentInViewHolder(@o0 androidx.viewpager2.adapter.b bVar) {
        Fragment fragment = (Fragment) this.mFragments.g(bVar.getItemId());
        if (fragment == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayout = (FrameLayout) bVar.itemView;
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (fragment.isAdded() && view == null) {
            scheduleViewAttach(fragment, frameLayout);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                addViewToContainer(view, frameLayout);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            addViewToContainer(view, frameLayout);
            return;
        }
        if (shouldDelayFragmentTransactions()) {
            if (this.mFragmentManager.a1()) {
                return;
            }
            this.mLifecycle.c(new C0620a(bVar));
            return;
        }
        scheduleViewAttach(fragment, frameLayout);
        List<i.b> listC = this.mFragmentEventDispatcher.c(fragment);
        try {
            fragment.setMenuVisibility(false);
            w0 w0VarW = this.mFragmentManager.w();
            w0VarW.k(fragment, "f" + bVar.getItemId());
            w0VarW.P(fragment, d0.b.STARTED);
            w0VarW.s();
            this.mFragmentMaxLifecycleEnforcer.d(false);
        } finally {
            this.mFragmentEventDispatcher.b(listC);
        }
    }

    public void registerFragmentTransactionCallback(@o0 i iVar) {
        this.mFragmentEventDispatcher.f(iVar);
    }

    @Override // androidx.viewpager2.adapter.c
    public final void restoreState(@o0 Parcelable parcelable) {
        if (!this.mSavedStates.k() || !this.mFragments.k()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (isValidKey(str, "f#")) {
                this.mFragments.m(parseIdFromKey(str, "f#"), this.mFragmentManager.J0(bundle, str));
            } else {
                if (!isValidKey(str, "s#")) {
                    throw new IllegalArgumentException(q2.a("Unexpected key in savedState: ", str));
                }
                long idFromKey = parseIdFromKey(str, "s#");
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (containsItem(idFromKey)) {
                    this.mSavedStates.m(idFromKey, savedState);
                }
            }
        }
        if (this.mFragments.k()) {
            return;
        }
        this.mHasStaleFragments = true;
        this.mIsInGracePeriod = true;
        gcFragments();
        scheduleGracePeriodEnd();
    }

    @Override // androidx.viewpager2.adapter.c
    @o0
    public final Parcelable saveState() {
        Bundle bundle = new Bundle(this.mSavedStates.v() + this.mFragments.v());
        for (int i10 = 0; i10 < this.mFragments.v(); i10++) {
            long jL = this.mFragments.l(i10);
            Fragment fragment = (Fragment) this.mFragments.g(jL);
            if (fragment != null && fragment.isAdded()) {
                this.mFragmentManager.C1(bundle, createKey("f#", jL), fragment);
            }
        }
        for (int i11 = 0; i11 < this.mSavedStates.v(); i11++) {
            long jL2 = this.mSavedStates.l(i11);
            if (containsItem(jL2)) {
                bundle.putParcelable(createKey("s#", jL2), (Parcelable) this.mSavedStates.g(jL2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    boolean shouldDelayFragmentTransactions() {
        return this.mFragmentManager.i1();
    }

    public void unregisterFragmentTransactionCallback(@o0 i iVar) {
        this.mFragmentEventDispatcher.g(iVar);
    }

    public a(@o0 Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void onBindViewHolder(@o0 androidx.viewpager2.adapter.b bVar, int i10) {
        long itemId = bVar.getItemId();
        int id2 = ((FrameLayout) bVar.itemView).getId();
        Long lItemForViewHolder = itemForViewHolder(id2);
        if (lItemForViewHolder != null && lItemForViewHolder.longValue() != itemId) {
            removeFragment(lItemForViewHolder.longValue());
            this.mItemIdToViewHolder.p(lItemForViewHolder.longValue());
        }
        this.mItemIdToViewHolder.m(itemId, Integer.valueOf(id2));
        ensureFragment(i10);
        if (((FrameLayout) bVar.itemView).isAttachedToWindow()) {
            placeFragmentInViewHolder(bVar);
        }
        gcFragments();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @o0
    public final androidx.viewpager2.adapter.b onCreateViewHolder(@o0 ViewGroup viewGroup, int i10) {
        return androidx.viewpager2.adapter.b.a(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void onViewAttachedToWindow(@o0 androidx.viewpager2.adapter.b bVar) {
        placeFragmentInViewHolder(bVar);
        gcFragments();
    }

    public a(@o0 FragmentManager fragmentManager, @o0 d0 d0Var) {
        this.mFragments = new i1<>();
        this.mSavedStates = new i1<>();
        this.mItemIdToViewHolder = new i1<>();
        this.mFragmentEventDispatcher = new g();
        this.mIsInGracePeriod = false;
        this.mHasStaleFragments = false;
        this.mFragmentManager = fragmentManager;
        this.mLifecycle = d0Var;
        super.setHasStableIds(true);
    }
}