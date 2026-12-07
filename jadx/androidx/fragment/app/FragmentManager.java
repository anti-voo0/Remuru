package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.annotation.c1;
import androidx.camera.camera2.internal.q2;
import androidx.compose.runtime.l2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w0;
import androidx.lifecycle.d0;
import androidx.lifecycle.n2;
import androidx.lifecycle.o2;
import androidx.savedstate.j;
import b.b;
import b2.a;
import c2.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentManager implements r0 {
    private static boolean Y = false;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    static boolean f46061a0 = true;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f46062b0 = 1;

    @androidx.annotation.q0
    Fragment A;
    private androidx.activity.result.i<Intent> F;
    private androidx.activity.result.i<IntentSenderRequest> G;
    private androidx.activity.result.i<String[]> H;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private ArrayList<androidx.fragment.app.b> O;
    private ArrayList<Boolean> P;
    private ArrayList<Fragment> Q;
    private n0 R;
    private c.C0681c S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f46065b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<Fragment> f46068e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.activity.j1 f46070g;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private z<?> f46087x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private w f46088y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Fragment f46089z;
    private static final String U = "android:support:fragments";
    private static final String V = "state";
    private static final String W = "result_";
    private static final String X = "fragment_";

    @androidx.annotation.c1({c1.a.LIBRARY})
    public static final String Z = "FragmentManager";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f46063c0 = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<q> f46064a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u0 f46066c = new u0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<androidx.fragment.app.b> f46067d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c0 f46069f = new c0(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    androidx.fragment.app.b f46071h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f46072i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.activity.f1 f46073j = new b(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f46074k = new AtomicInteger();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, BackStackState> f46075l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<String, Bundle> f46076m = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map<String, o> f46077n = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList<p> f46078o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final d0 f46079p = new d0(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArrayList<o0> f46080q = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final androidx.core.util.e<Configuration> f46081r = new androidx.core.util.e() { // from class: androidx.fragment.app.e0
        @Override // androidx.core.util.e
        public final void accept(Object obj) {
            FragmentManager.j(this.f46222a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final androidx.core.util.e<Integer> f46082s = new androidx.core.util.e() { // from class: androidx.fragment.app.f0
        @Override // androidx.core.util.e
        public final void accept(Object obj) {
            FragmentManager.e(this.f46273a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final androidx.core.util.e<androidx.core.app.s> f46083t = new androidx.core.util.e() { // from class: androidx.fragment.app.g0
        @Override // androidx.core.util.e
        public final void accept(Object obj) {
            FragmentManager.i(this.f46277a, (androidx.core.app.s) obj);
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final androidx.core.util.e<androidx.core.app.l0> f46084u = new androidx.core.util.e() { // from class: androidx.fragment.app.h0
        @Override // androidx.core.util.e
        public final void accept(Object obj) {
            FragmentManager.h(this.f46283a, (androidx.core.app.l0) obj);
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final androidx.core.view.t0 f46085v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f46086w = -1;
    private y B = null;
    private y C = new d();
    private j1 D = null;
    private j1 E = new e();
    ArrayDeque<LaunchedFragmentInfo> I = new ArrayDeque<>();
    private Runnable T = new f();

    class a implements androidx.activity.result.a<Map<String, Boolean>> {
        a() {
        }

        @Override // androidx.activity.result.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.I.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfoPollFirst.f46090a;
            int i11 = launchedFragmentInfoPollFirst.f46091b;
            Fragment fragmentI = FragmentManager.this.f46066c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onRequestPermissionsResult(i11, strArr, iArr);
        }
    }

    class b extends androidx.activity.f1 {
        b(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.f1
        public void handleOnBackCancelled() {
            if (FragmentManager.b1(3)) {
                Objects.toString(FragmentManager.this);
            }
            if (FragmentManager.f46061a0) {
                FragmentManager.this.x();
            }
        }

        @Override // androidx.activity.f1
        public void handleOnBackPressed() {
            if (FragmentManager.b1(3)) {
                Objects.toString(FragmentManager.this);
            }
            FragmentManager.this.X0();
        }

        @Override // androidx.activity.f1
        public void handleOnBackProgressed(@androidx.annotation.o0 androidx.activity.m mVar) {
            if (FragmentManager.b1(2)) {
                Objects.toString(FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.f46071h != null) {
                int i10 = 0;
                Iterator it = ((HashSet) fragmentManager.F(new ArrayList<>(Collections.singletonList(FragmentManager.this.f46071h)), 0, 1)).iterator();
                while (it.hasNext()) {
                    ((i1) it.next()).A(mVar);
                }
                ArrayList<p> arrayList = FragmentManager.this.f46078o;
                int size = arrayList.size();
                while (i10 < size) {
                    p pVar = arrayList.get(i10);
                    i10++;
                    pVar.getClass();
                }
            }
        }

        @Override // androidx.activity.f1
        public void handleOnBackStarted(@androidx.annotation.o0 androidx.activity.m mVar) {
            if (FragmentManager.b1(3)) {
                Objects.toString(FragmentManager.this);
            }
            if (FragmentManager.f46061a0) {
                FragmentManager.this.k0();
                FragmentManager.this.B1();
            }
        }
    }

    class c implements androidx.core.view.t0 {
        c() {
        }

        @Override // androidx.core.view.t0
        public void a(@androidx.annotation.o0 Menu menu, @androidx.annotation.o0 MenuInflater menuInflater) {
            FragmentManager.this.N(menu, menuInflater);
        }

        @Override // androidx.core.view.t0
        public void b(@androidx.annotation.o0 Menu menu) {
            FragmentManager.this.V(menu);
        }

        @Override // androidx.core.view.t0
        public void c(@androidx.annotation.o0 Menu menu) {
            FragmentManager.this.Z(menu);
        }

        @Override // androidx.core.view.t0
        public boolean d(@androidx.annotation.o0 MenuItem menuItem) {
            return FragmentManager.this.U(menuItem);
        }
    }

    class d extends y {
        d() {
        }

        @Override // androidx.fragment.app.y
        @androidx.annotation.o0
        public Fragment instantiate(@androidx.annotation.o0 ClassLoader classLoader, @androidx.annotation.o0 String str) {
            return FragmentManager.this.O0().b(FragmentManager.this.O0().f(), str, null);
        }
    }

    class e implements j1 {
        e() {
        }

        @Override // androidx.fragment.app.j1
        @androidx.annotation.o0
        public i1 a(@androidx.annotation.o0 ViewGroup viewGroup) {
            return new androidx.fragment.app.f(viewGroup);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.n0(true);
        }
    }

    class g implements androidx.lifecycle.j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f46098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q0 f46099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.d0 f46100c;

        g(String str, q0 q0Var, androidx.lifecycle.d0 d0Var) {
            this.f46098a = str;
            this.f46099b = q0Var;
            this.f46100c = d0Var;
        }

        @Override // androidx.lifecycle.j0
        public void k(@androidx.annotation.o0 androidx.lifecycle.o0 o0Var, @androidx.annotation.o0 d0.a aVar) {
            Bundle bundle;
            if (aVar == d0.a.ON_START && (bundle = (Bundle) FragmentManager.this.f46076m.get(this.f46098a)) != null) {
                this.f46099b.a(this.f46098a, bundle);
                FragmentManager.this.d(this.f46098a);
            }
            if (aVar == d0.a.ON_DESTROY) {
                this.f46100c.g(this);
                FragmentManager.this.f46077n.remove(this.f46098a);
            }
        }
    }

    class h implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f46102a;

        h(Fragment fragment) {
            this.f46102a = fragment;
        }

        @Override // androidx.fragment.app.o0
        public void a(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment) {
            this.f46102a.onAttachFragment(fragment);
        }
    }

    class i implements androidx.activity.result.a<ActivityResult> {
        i() {
        }

        @Override // androidx.activity.result.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollLast = FragmentManager.this.I.pollLast();
            if (launchedFragmentInfoPollLast == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfoPollLast.f46090a;
            int i10 = launchedFragmentInfoPollLast.f46091b;
            Fragment fragmentI = FragmentManager.this.f46066c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onActivityResult(i10, activityResult.b(), activityResult.a());
        }
    }

    class j implements androidx.activity.result.a<ActivityResult> {
        j() {
        }

        @Override // androidx.activity.result.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.I.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfoPollFirst.f46090a;
            int i10 = launchedFragmentInfoPollFirst.f46091b;
            Fragment fragmentI = FragmentManager.this.f46066c.i(str);
            if (fragmentI == null) {
                return;
            }
            fragmentI.onActivityResult(i10, activityResult.b(), activityResult.a());
        }
    }

    public interface k {
        @androidx.annotation.q0
        @Deprecated
        CharSequence b();

        @androidx.annotation.q0
        @Deprecated
        CharSequence c();

        @androidx.annotation.g1
        @Deprecated
        int d();

        @androidx.annotation.g1
        @Deprecated
        int e();

        int getId();

        @androidx.annotation.q0
        String getName();
    }

    private class l implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f46106a;

        l(@androidx.annotation.o0 String str) {
            this.f46106a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.q
        public boolean a(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.C(arrayList, arrayList2, this.f46106a);
        }
    }

    static class m extends b.a<IntentSenderRequest, ActivityResult> {
        m() {
        }

        @Override // b.a
        @androidx.annotation.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(@androidx.annotation.o0 Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = intentSenderRequest.a();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    IntentSenderRequest.a aVar = new IntentSenderRequest.a(intentSenderRequest.d());
                    aVar.b(null);
                    aVar.c(intentSenderRequest.c(), intentSenderRequest.b());
                    intentSenderRequest = aVar.a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.b1(2)) {
                intent.toString();
            }
            return intent;
        }

        @Override // b.a
        @androidx.annotation.o0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult c(int i10, @androidx.annotation.q0 Intent intent) {
            return new ActivityResult(i10, intent);
        }
    }

    public static abstract class n {
        @Deprecated
        public void a(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.q0 Bundle bundle) {
        }

        public void b(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 Context context) {
        }

        public void c(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.q0 Bundle bundle) {
        }

        public void d(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment) {
        }

        public void e(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment) {
        }

        public void f(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment) {
        }

        public void g(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 Context context) {
        }

        public void h(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.q0 Bundle bundle) {
        }

        public void i(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment) {
        }

        public void j(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 Bundle bundle) {
        }

        public void k(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment) {
        }

        public void l(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment) {
        }

        public void m(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 View view, @androidx.annotation.q0 Bundle bundle) {
        }

        public void n(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment) {
        }
    }

    private static class o implements q0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.lifecycle.d0 f46108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q0 f46109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.lifecycle.j0 f46110c;

        o(@androidx.annotation.o0 androidx.lifecycle.d0 d0Var, @androidx.annotation.o0 q0 q0Var, @androidx.annotation.o0 androidx.lifecycle.j0 j0Var) {
            this.f46108a = d0Var;
            this.f46109b = q0Var;
            this.f46110c = j0Var;
        }

        @Override // androidx.fragment.app.q0
        public void a(@androidx.annotation.o0 String str, @androidx.annotation.o0 Bundle bundle) {
            this.f46109b.a(str, bundle);
        }

        public boolean b(d0.b bVar) {
            return this.f46108a.d().c(bVar);
        }

        public void c() {
            this.f46108a.g(this.f46110c);
        }
    }

    public interface p {
        @androidx.annotation.l0
        default void a(@androidx.annotation.o0 Fragment fragment, boolean z10) {
        }

        @androidx.annotation.l0
        default void b() {
        }

        @androidx.annotation.l0
        void c();

        @androidx.annotation.l0
        default void d(@androidx.annotation.o0 androidx.activity.m mVar) {
        }

        @androidx.annotation.l0
        default void e(@androidx.annotation.o0 Fragment fragment, boolean z10) {
        }
    }

    interface q {
        boolean a(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2);
    }

    private class r implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f46111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f46112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f46113c;

        r(@androidx.annotation.q0 String str, int i10, int i11) {
            this.f46111a = str;
            this.f46112b = i10;
            this.f46113c = i11;
        }

        @Override // androidx.fragment.app.FragmentManager.q
        public boolean a(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.A;
            if (fragment == null || this.f46112b >= 0 || this.f46111a != null || !fragment.getChildFragmentManager().v1()) {
                return FragmentManager.this.z1(arrayList, arrayList2, this.f46111a, this.f46112b, this.f46113c);
            }
            return false;
        }
    }

    class s implements q {
        s() {
        }

        @Override // androidx.fragment.app.FragmentManager.q
        public boolean a(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2) {
            boolean zA1 = FragmentManager.this.A1(arrayList, arrayList2);
            if (!FragmentManager.this.f46078o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = arrayList2.get(arrayList.size() - 1).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size = arrayList.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size) {
                    androidx.fragment.app.b bVar = arrayList.get(i11);
                    i11++;
                    linkedHashSet.addAll(FragmentManager.this.B0(bVar));
                }
                ArrayList<p> arrayList3 = FragmentManager.this.f46078o;
                int size2 = arrayList3.size();
                while (i10 < size2) {
                    p pVar = arrayList3.get(i10);
                    i10++;
                    p pVar2 = pVar;
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        pVar2.a((Fragment) it.next(), zBooleanValue);
                    }
                }
            }
            return zA1;
        }
    }

    private class t implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f46116a;

        t(@androidx.annotation.o0 String str) {
            this.f46116a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.q
        public boolean a(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.M1(arrayList, arrayList2, this.f46116a);
        }
    }

    private class u implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f46118a;

        u(@androidx.annotation.o0 String str) {
            this.f46118a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.q
        public boolean a(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.U1(arrayList, arrayList2, this.f46118a);
        }
    }

    private void A() {
        this.f46065b = false;
        this.P.clear();
        this.O.clear();
    }

    private void A0() {
        Iterator it = ((HashSet) E()).iterator();
        while (it.hasNext()) {
            ((i1) it.next()).r();
        }
    }

    private boolean C0(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2) {
        synchronized (this.f46064a) {
            if (this.f46064a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f46064a.size();
                boolean zA = false;
                for (int i10 = 0; i10 < size; i10++) {
                    zA |= this.f46064a.get(i10).a(arrayList, arrayList2);
                }
                return zA;
            } finally {
                this.f46064a.clear();
                this.f46087x.h().removeCallbacks(this.T);
            }
        }
    }

    private void D() {
        z<?> zVar = this.f46087x;
        if (zVar instanceof o2 ? this.f46066c.q().l() : zVar.f() instanceof Activity ? !((Activity) this.f46087x.f()).isChangingConfigurations() : true) {
            Iterator<BackStackState> it = this.f46075l.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().f46012a.iterator();
                while (it2.hasNext()) {
                    this.f46066c.q().d(it2.next(), false);
                }
            }
        }
    }

    private Set<i1> E() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = (ArrayList) this.f46066c.l();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ViewGroup viewGroup = ((s0) obj).k().mContainer;
            if (viewGroup != null) {
                hashSet.add(i1.f46288g.b(viewGroup, T0()));
            }
        }
        return hashSet;
    }

    @androidx.annotation.o0
    private n0 H0(@androidx.annotation.o0 Fragment fragment) {
        return this.R.g(fragment);
    }

    private void H1(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!arrayList.get(i10).f46426r) {
                if (i11 != i10) {
                    q0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f46426r) {
                        i11++;
                    }
                }
                q0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            q0(arrayList, arrayList2, i11, size);
        }
    }

    private void J1() {
        for (int i10 = 0; i10 < this.f46078o.size(); i10++) {
            this.f46078o.get(i10).getClass();
        }
    }

    private ViewGroup K0(@androidx.annotation.o0 Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f46088y.d()) {
            View viewC = this.f46088y.c(fragment.mContainerId);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    static int Q1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return w0.I;
        }
        if (i10 == 8197) {
            return w0.L;
        }
        if (i10 == 4099) {
            return w0.K;
        }
        if (i10 != 4100) {
            return 0;
        }
        return w0.M;
    }

    @androidx.annotation.q0
    static Fragment V0(@androidx.annotation.o0 View view) {
        Object tag = view.getTag(a.c.f66092a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    private void W(@androidx.annotation.q0 Fragment fragment) {
        if (fragment == null || !fragment.equals(s0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public static boolean b1(int i10) {
        return Y || Log.isLoggable("FragmentManager", i10);
    }

    private boolean c1(@androidx.annotation.o0 Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.y();
    }

    private void d0(int i10) {
        try {
            this.f46065b = true;
            this.f46066c.d(i10);
            m1(i10, false);
            Iterator it = ((HashSet) E()).iterator();
            while (it.hasNext()) {
                ((i1) it.next()).q();
            }
            this.f46065b = false;
            n0(true);
        } catch (Throwable th) {
            this.f46065b = false;
            throw th;
        }
    }

    private boolean d1() {
        Fragment fragment = this.f46089z;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f46089z.getParentFragmentManager().d1();
    }

    private void d2(@androidx.annotation.o0 Fragment fragment) {
        ViewGroup viewGroupK0 = K0(fragment);
        if (viewGroupK0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupK0.getTag(a.c.f66094c) == null) {
            viewGroupK0.setTag(a.c.f66094c, fragment);
        }
        ((Fragment) viewGroupK0.getTag(a.c.f66094c)).setPopDirection(fragment.getPopDirection());
    }

    public static /* synthetic */ void e(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.d1() && num.intValue() == 80) {
            fragmentManager.Q(false);
        }
    }

    private void f2() {
        ArrayList arrayList = (ArrayList) this.f46066c.l();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            q1((s0) obj);
        }
    }

    public static /* synthetic */ void g(FragmentManager fragmentManager) {
        ArrayList<p> arrayList = fragmentManager.f46078o;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            p pVar = arrayList.get(i10);
            i10++;
            pVar.getClass();
        }
    }

    private void g0() {
        if (this.N) {
            this.N = false;
            f2();
        }
    }

    private void g2(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new e1("FragmentManager"));
        z<?> zVar = this.f46087x;
        try {
            if (zVar != null) {
                zVar.i("  ", null, printWriter, new String[0]);
            } else {
                h0("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    public static /* synthetic */ void h(FragmentManager fragmentManager, androidx.core.app.l0 l0Var) {
        if (fragmentManager.d1()) {
            fragmentManager.Y(l0Var.b(), false);
        }
    }

    public static /* synthetic */ void i(FragmentManager fragmentManager, androidx.core.app.s sVar) {
        if (fragmentManager.d1()) {
            fragmentManager.R(sVar.b(), false);
        }
    }

    @Deprecated
    public static void i0(boolean z10) {
        Y = z10;
    }

    private void i2() {
        synchronized (this.f46064a) {
            try {
                if (!this.f46064a.isEmpty()) {
                    this.f46073j.setEnabled(true);
                    if (b1(3)) {
                        toString();
                    }
                } else {
                    boolean z10 = G0() > 0 && g1(this.f46089z);
                    if (b1(3)) {
                        toString();
                    }
                    this.f46073j.setEnabled(z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void j(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.d1()) {
            fragmentManager.K(configuration, false);
        }
    }

    @f1
    public static void j0(boolean z10) {
        f46061a0 = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0() {
        Iterator it = ((HashSet) E()).iterator();
        while (it.hasNext()) {
            ((i1) it.next()).q();
        }
    }

    private void m0(boolean z10) {
        if (this.f46065b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f46087x == null) {
            if (!this.M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f46087x.h().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            z();
        }
        if (this.O == null) {
            this.O = new ArrayList<>();
            this.P = new ArrayList<>();
        }
    }

    private static void p0(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2, int i10, int i11) {
        while (i10 < i11) {
            androidx.fragment.app.b bVar = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                bVar.V(-1);
                bVar.b0();
            } else {
                bVar.V(1);
                bVar.a0();
            }
            i10++;
        }
    }

    private void q0(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2, int i10, int i11) {
        boolean z10 = arrayList.get(i10).f46426r;
        ArrayList<Fragment> arrayList3 = this.Q;
        if (arrayList3 == null) {
            this.Q = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.Q.addAll(this.f46066c.p());
        Fragment fragmentS0 = S0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            androidx.fragment.app.b bVar = arrayList.get(i12);
            fragmentS0 = !arrayList2.get(i12).booleanValue() ? bVar.c0(this.Q, fragmentS0) : bVar.e0(this.Q, fragmentS0);
            z11 = z11 || bVar.f46417i;
        }
        this.Q.clear();
        if (!z10 && this.f46086w >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                ArrayList<w0.a> arrayList4 = arrayList.get(i13).f46411c;
                int size = arrayList4.size();
                int i14 = 0;
                while (i14 < size) {
                    w0.a aVar = arrayList4.get(i14);
                    i14++;
                    Fragment fragment = aVar.f46429b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f46066c.s(G(fragment));
                    }
                }
            }
        }
        p0(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue = arrayList2.get(i11 - 1).booleanValue();
        if (z11 && !this.f46078o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i15 = 0;
            while (i15 < size2) {
                androidx.fragment.app.b bVar2 = arrayList.get(i15);
                i15++;
                linkedHashSet.addAll(B0(bVar2));
            }
            if (this.f46071h == null) {
                ArrayList<p> arrayList5 = this.f46078o;
                int size3 = arrayList5.size();
                int i16 = 0;
                while (i16 < size3) {
                    p pVar = arrayList5.get(i16);
                    i16++;
                    p pVar2 = pVar;
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        pVar2.a((Fragment) it.next(), zBooleanValue);
                    }
                }
                ArrayList<p> arrayList6 = this.f46078o;
                int size4 = arrayList6.size();
                int i17 = 0;
                while (i17 < size4) {
                    p pVar3 = arrayList6.get(i17);
                    i17++;
                    p pVar4 = pVar3;
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        pVar4.e((Fragment) it2.next(), zBooleanValue);
                    }
                }
            }
        }
        for (int i18 = i10; i18 < i11; i18++) {
            androidx.fragment.app.b bVar3 = arrayList.get(i18);
            if (zBooleanValue) {
                for (int size5 = bVar3.f46411c.size() - 1; size5 >= 0; size5--) {
                    Fragment fragment2 = bVar3.f46411c.get(size5).f46429b;
                    if (fragment2 != null) {
                        G(fragment2).m();
                    }
                }
            } else {
                ArrayList<w0.a> arrayList7 = bVar3.f46411c;
                int size6 = arrayList7.size();
                int i19 = 0;
                while (i19 < size6) {
                    w0.a aVar2 = arrayList7.get(i19);
                    i19++;
                    Fragment fragment3 = aVar2.f46429b;
                    if (fragment3 != null) {
                        G(fragment3).m();
                    }
                }
            }
        }
        m1(this.f46086w, true);
        for (i1 i1Var : (HashSet) F(arrayList, i10, i11)) {
            i1Var.D(zBooleanValue);
            i1Var.z();
            i1Var.n();
        }
        while (i10 < i11) {
            androidx.fragment.app.b bVar4 = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue() && bVar4.P >= 0) {
                bVar4.P = -1;
            }
            bVar4.d0();
            i10++;
        }
        if (z11) {
            J1();
        }
    }

    private int t0(@androidx.annotation.q0 String str, int i10, boolean z10) {
        if (this.f46067d.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f46067d.size() - 1;
        }
        int size = this.f46067d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.b bVar = this.f46067d.get(size);
            if ((str != null && str.equals(bVar.f46419k)) || (i10 >= 0 && i10 == bVar.P)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f46067d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.b bVar2 = this.f46067d.get(size - 1);
            if ((str == null || !str.equals(bVar2.f46419k)) && (i10 < 0 || i10 != bVar2.P)) {
                break;
            }
            size--;
        }
        return size;
    }

    @androidx.annotation.o0
    public static <F extends Fragment> F u0(@androidx.annotation.o0 View view) {
        F f10 = (F) z0(view);
        if (f10 != null) {
            return f10;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    @androidx.annotation.o0
    public static FragmentManager y0(@androidx.annotation.o0 View view) {
        FragmentActivity fragmentActivity;
        Fragment fragmentZ0 = z0(view);
        if (fragmentZ0 != null) {
            if (fragmentZ0.isAdded()) {
                return fragmentZ0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentZ0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    private boolean y1(@androidx.annotation.q0 String str, int i10, int i11) {
        n0(false);
        m0(true);
        Fragment fragment = this.A;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().v1()) {
            return true;
        }
        boolean zZ1 = z1(this.O, this.P, str, i10, i11);
        if (zZ1) {
            this.f46065b = true;
            try {
                H1(this.O, this.P);
            } finally {
                A();
            }
        }
        i2();
        g0();
        this.f46066c.b();
        return zZ1;
    }

    private void z() {
        if (i1()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    @androidx.annotation.q0
    static Fragment z0(@androidx.annotation.o0 View view) {
        while (view != null) {
            Fragment fragmentV0 = V0(view);
            if (fragmentV0 != null) {
                return fragmentV0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    boolean A1(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2) {
        if (b1(2)) {
            Objects.toString(this.f46064a);
        }
        int i10 = 0;
        if (this.f46067d.isEmpty()) {
            return false;
        }
        androidx.fragment.app.b bVar = (androidx.fragment.app.b) l2.a(this.f46067d, 1);
        this.f46071h = bVar;
        ArrayList<w0.a> arrayList3 = bVar.f46411c;
        int size = arrayList3.size();
        while (i10 < size) {
            w0.a aVar = arrayList3.get(i10);
            i10++;
            Fragment fragment = aVar.f46429b;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        return z1(arrayList, arrayList2, null, -1, 0);
    }

    public void B(@androidx.annotation.o0 String str) {
        l0(new l(str), false);
    }

    Set<Fragment> B0(@androidx.annotation.o0 androidx.fragment.app.b bVar) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < bVar.f46411c.size(); i10++) {
            Fragment fragment = bVar.f46411c.get(i10).f46429b;
            if (fragment != null && bVar.f46417i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    void B1() {
        l0(new s(), false);
    }

    boolean C(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2, @androidx.annotation.o0 String str) {
        if (M1(arrayList, arrayList2, str)) {
            return z1(arrayList, arrayList2, str, -1, 1);
        }
        return false;
    }

    public void C1(@androidx.annotation.o0 Bundle bundle, @androidx.annotation.o0 String str, @androidx.annotation.o0 Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
        } else {
            g2(new IllegalStateException(androidx.fragment.app.q.a("Fragment ", fragment, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    int D0() {
        return this.f46066c.k();
    }

    public void D1(@androidx.annotation.o0 n nVar, boolean z10) {
        this.f46079p.o(nVar, z10);
    }

    @androidx.annotation.o0
    List<Fragment> E0() {
        return this.f46066c.m();
    }

    void E1(@androidx.annotation.o0 Fragment fragment) {
        if (b1(2)) {
            Objects.toString(fragment);
            int i10 = fragment.mBackStackNesting;
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f46066c.v(fragment);
        if (c1(fragment)) {
            this.J = true;
        }
        fragment.mRemoving = true;
        d2(fragment);
    }

    Set<i1> F(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            ArrayList<w0.a> arrayList2 = arrayList.get(i10).f46411c;
            int size = arrayList2.size();
            int i12 = 0;
            while (i12 < size) {
                w0.a aVar = arrayList2.get(i12);
                i12++;
                Fragment fragment = aVar.f46429b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(i1.f46288g.a(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    @androidx.annotation.o0
    public k F0(int i10) {
        if (i10 != this.f46067d.size()) {
            return this.f46067d.get(i10);
        }
        androidx.fragment.app.b bVar = this.f46071h;
        if (bVar != null) {
            return bVar;
        }
        throw new IndexOutOfBoundsException();
    }

    public void F1(@androidx.annotation.o0 o0 o0Var) {
        this.f46080q.remove(o0Var);
    }

    @androidx.annotation.o0
    s0 G(@androidx.annotation.o0 Fragment fragment) {
        s0 s0VarO = this.f46066c.o(fragment.mWho);
        if (s0VarO != null) {
            return s0VarO;
        }
        s0 s0Var = new s0(this.f46079p, this.f46066c, fragment);
        s0Var.o(this.f46087x.f().getClassLoader());
        s0Var.t(this.f46086w);
        return s0Var;
    }

    public int G0() {
        return this.f46067d.size() + (this.f46071h != null ? 1 : 0);
    }

    public void G1(@androidx.annotation.o0 p pVar) {
        this.f46078o.remove(pVar);
    }

    void H(@androidx.annotation.o0 Fragment fragment) {
        if (b1(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (b1(2)) {
                fragment.toString();
            }
            this.f46066c.v(fragment);
            if (c1(fragment)) {
                this.J = true;
            }
            d2(fragment);
        }
    }

    void I() {
        this.K = false;
        this.L = false;
        this.R.o(false);
        d0(4);
    }

    @androidx.annotation.o0
    w I0() {
        return this.f46088y;
    }

    void I1(@androidx.annotation.o0 Fragment fragment) {
        this.R.m(fragment);
    }

    void J() {
        this.K = false;
        this.L = false;
        this.R.o(false);
        d0(0);
    }

    @androidx.annotation.q0
    public Fragment J0(@androidx.annotation.o0 Bundle bundle, @androidx.annotation.o0 String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentS0 = s0(string);
        if (fragmentS0 != null) {
            return fragmentS0;
        }
        g2(new IllegalStateException(androidx.camera.core.impl.utils.m.a("Fragment no longer exists for key ", str, ": unique id ", string)));
        throw null;
    }

    void K(@androidx.annotation.o0 Configuration configuration, boolean z10) {
        if (z10 && (this.f46087x instanceof androidx.core.content.d0)) {
            g2(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f46066c.p()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z10) {
                    fragment.mChildFragmentManager.K(configuration, true);
                }
            }
        }
    }

    void K1(@androidx.annotation.q0 Parcelable parcelable, @androidx.annotation.q0 m0 m0Var) {
        if (this.f46087x instanceof o2) {
            g2(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
            throw null;
        }
        this.R.n(m0Var);
        O1(parcelable);
    }

    boolean L(@androidx.annotation.o0 MenuItem menuItem) {
        if (this.f46086w < 1) {
            return false;
        }
        for (Fragment fragment : this.f46066c.p()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.o0
    public y L0() {
        y yVar = this.B;
        if (yVar != null) {
            return yVar;
        }
        Fragment fragment = this.f46089z;
        return fragment != null ? fragment.mFragmentManager.L0() : this.C;
    }

    public void L1(@androidx.annotation.o0 String str) {
        l0(new t(str), false);
    }

    void M() {
        this.K = false;
        this.L = false;
        this.R.o(false);
        d0(1);
    }

    @androidx.annotation.o0
    u0 M0() {
        return this.f46066c;
    }

    boolean M1(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2, @androidx.annotation.o0 String str) {
        BackStackState backStackStateRemove = this.f46075l.remove(str);
        boolean z10 = false;
        if (backStackStateRemove == null) {
            return false;
        }
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.fragment.app.b bVar = arrayList.get(i10);
            i10++;
            androidx.fragment.app.b bVar2 = bVar;
            if (bVar2.Q) {
                ArrayList<w0.a> arrayList3 = bVar2.f46411c;
                int size2 = arrayList3.size();
                int i11 = 0;
                while (i11 < size2) {
                    w0.a aVar = arrayList3.get(i11);
                    i11++;
                    Fragment fragment = aVar.f46429b;
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        ArrayList arrayList4 = (ArrayList) backStackStateRemove.a(this, map);
        int size3 = arrayList4.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj = arrayList4.get(i12);
            i12++;
            ((androidx.fragment.app.b) obj).a(arrayList, arrayList2);
            z10 = true;
        }
        return z10;
    }

    boolean N(@androidx.annotation.o0 Menu menu, @androidx.annotation.o0 MenuInflater menuInflater) {
        if (this.f46086w < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.f46066c.p()) {
            if (fragment != null && f1(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.f46068e != null) {
            for (int i10 = 0; i10 < this.f46068e.size(); i10++) {
                Fragment fragment2 = this.f46068e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f46068e = arrayList;
        return z10;
    }

    @androidx.annotation.o0
    public List<Fragment> N0() {
        return this.f46066c.p();
    }

    void N1(@androidx.annotation.q0 Parcelable parcelable) {
        if (this.f46087x instanceof androidx.savedstate.m) {
            g2(new IllegalStateException("You cannot use restoreSaveState when your FragmentHostCallback implements SavedStateRegistryOwner."));
            throw null;
        }
        O1(parcelable);
    }

    void O() throws Exception {
        this.M = true;
        n0(true);
        k0();
        D();
        d0(-1);
        Object obj = this.f46087x;
        if (obj instanceof androidx.core.content.e0) {
            ((androidx.core.content.e0) obj).removeOnTrimMemoryListener(this.f46082s);
        }
        Object obj2 = this.f46087x;
        if (obj2 instanceof androidx.core.content.d0) {
            ((androidx.core.content.d0) obj2).removeOnConfigurationChangedListener(this.f46081r);
        }
        Object obj3 = this.f46087x;
        if (obj3 instanceof androidx.core.app.e0) {
            ((androidx.core.app.e0) obj3).removeOnMultiWindowModeChangedListener(this.f46083t);
        }
        Object obj4 = this.f46087x;
        if (obj4 instanceof androidx.core.app.g0) {
            ((androidx.core.app.g0) obj4).removeOnPictureInPictureModeChangedListener(this.f46084u);
        }
        Object obj5 = this.f46087x;
        if ((obj5 instanceof androidx.core.view.n0) && this.f46089z == null) {
            ((androidx.core.view.n0) obj5).removeMenuProvider(this.f46085v);
        }
        this.f46087x = null;
        this.f46088y = null;
        this.f46089z = null;
        if (this.f46070g != null) {
            this.f46073j.remove();
            this.f46070g = null;
        }
        androidx.activity.result.i<Intent> iVar = this.F;
        if (iVar != null) {
            iVar.d();
            this.G.d();
            this.H.d();
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    @androidx.annotation.o0
    public z<?> O0() {
        return this.f46087x;
    }

    void O1(@androidx.annotation.q0 Parcelable parcelable) {
        s0 s0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f46087x.f().getClassLoader());
                this.f46076m.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> map = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f46087x.f().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f46066c.y(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.f46066c.w();
        ArrayList<String> arrayList = fragmentManagerState.f46120a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            String str3 = arrayList.get(i10);
            i10++;
            Bundle bundleC = this.f46066c.C(str3, null);
            if (bundleC != null) {
                Fragment fragmentF = this.R.f(((FragmentState) bundleC.getParcelable("state")).f46129b);
                if (fragmentF != null) {
                    if (b1(2)) {
                        fragmentF.toString();
                    }
                    s0Var = new s0(this.f46079p, this.f46066c, fragmentF, bundleC);
                } else {
                    s0Var = new s0(this.f46079p, this.f46066c, this.f46087x.f().getClassLoader(), L0(), bundleC);
                }
                Fragment fragmentK = s0Var.k();
                fragmentK.mSavedFragmentState = bundleC;
                fragmentK.mFragmentManager = this;
                if (b1(2)) {
                    fragmentK.toString();
                }
                s0Var.o(this.f46087x.f().getClassLoader());
                this.f46066c.s(s0Var);
                s0Var.t(this.f46086w);
            }
        }
        ArrayList arrayList2 = (ArrayList) this.R.i();
        int size2 = arrayList2.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj = arrayList2.get(i11);
            i11++;
            Fragment fragment = (Fragment) obj;
            if (!this.f46066c.c(fragment.mWho)) {
                if (b1(2)) {
                    fragment.toString();
                    Objects.toString(fragmentManagerState.f46120a);
                }
                this.R.m(fragment);
                fragment.mFragmentManager = this;
                s0 s0Var2 = new s0(this.f46079p, this.f46066c, fragment);
                s0Var2.t(1);
                s0Var2.m();
                fragment.mRemoving = true;
                s0Var2.m();
            }
        }
        this.f46066c.x(fragmentManagerState.f46121b);
        if (fragmentManagerState.f46122c != null) {
            this.f46067d = new ArrayList<>(fragmentManagerState.f46122c.length);
            int i12 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f46122c;
                if (i12 >= backStackRecordStateArr.length) {
                    break;
                }
                androidx.fragment.app.b bVarB = backStackRecordStateArr[i12].b(this);
                if (b1(2)) {
                    bVarB.toString();
                    PrintWriter printWriter = new PrintWriter(new e1("FragmentManager"));
                    bVarB.Z("  ", printWriter, false);
                    printWriter.close();
                }
                this.f46067d.add(bVarB);
                i12++;
            }
        } else {
            this.f46067d = new ArrayList<>();
        }
        this.f46074k.set(fragmentManagerState.f46123d);
        String str4 = fragmentManagerState.f46124e;
        if (str4 != null) {
            Fragment fragmentS0 = s0(str4);
            this.A = fragmentS0;
            W(fragmentS0);
        }
        ArrayList<String> arrayList3 = fragmentManagerState.f46125f;
        if (arrayList3 != null) {
            for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                this.f46075l.put(arrayList3.get(i13), fragmentManagerState.f46126g.get(i13));
            }
        }
        this.I = new ArrayDeque<>(fragmentManagerState.f46127h);
    }

    void P() {
        d0(1);
    }

    @androidx.annotation.o0
    LayoutInflater.Factory2 P0() {
        return this.f46069f;
    }

    @Deprecated
    m0 P1() {
        if (!(this.f46087x instanceof o2)) {
            return this.R.j();
        }
        g2(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
        throw null;
    }

    void Q(boolean z10) {
        if (z10 && (this.f46087x instanceof androidx.core.content.e0)) {
            g2(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f46066c.p()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z10) {
                    fragment.mChildFragmentManager.Q(true);
                }
            }
        }
    }

    @androidx.annotation.o0
    d0 Q0() {
        return this.f46079p;
    }

    void R(boolean z10, boolean z11) {
        if (z11 && (this.f46087x instanceof androidx.core.app.e0)) {
            g2(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f46066c.p()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.R(z10, true);
                }
            }
        }
    }

    @androidx.annotation.q0
    Fragment R0() {
        return this.f46089z;
    }

    Parcelable R1() {
        if (this.f46087x instanceof androidx.savedstate.m) {
            g2(new IllegalStateException("You cannot use saveAllState when your FragmentHostCallback implements SavedStateRegistryOwner."));
            throw null;
        }
        Bundle bundleS1 = S1();
        if (bundleS1.isEmpty()) {
            return null;
        }
        return bundleS1;
    }

    void S(@androidx.annotation.o0 Fragment fragment) {
        Iterator<o0> it = this.f46080q.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    @androidx.annotation.q0
    public Fragment S0() {
        return this.A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @androidx.annotation.o0
    public Bundle S1() {
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        A0();
        k0();
        n0(true);
        this.K = true;
        this.R.o(true);
        ArrayList<String> arrayListZ = this.f46066c.z();
        HashMap<String, Bundle> mapN = this.f46066c.n();
        if (mapN.isEmpty()) {
            b1(2);
            return bundle;
        }
        ArrayList<String> arrayListA = this.f46066c.A();
        int size = this.f46067d.size();
        if (size > 0) {
            backStackRecordStateArr = new BackStackRecordState[size];
            for (int i10 = 0; i10 < size; i10++) {
                backStackRecordStateArr[i10] = new BackStackRecordState(this.f46067d.get(i10));
                if (b1(2)) {
                    Objects.toString(this.f46067d.get(i10));
                }
            }
        } else {
            backStackRecordStateArr = null;
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f46120a = arrayListZ;
        fragmentManagerState.f46121b = arrayListA;
        fragmentManagerState.f46122c = backStackRecordStateArr;
        fragmentManagerState.f46123d = this.f46074k.get();
        Fragment fragment = this.A;
        if (fragment != null) {
            fragmentManagerState.f46124e = fragment.mWho;
        }
        fragmentManagerState.f46125f.addAll(this.f46075l.keySet());
        fragmentManagerState.f46126g.addAll(this.f46075l.values());
        fragmentManagerState.f46127h = new ArrayList<>(this.I);
        bundle.putParcelable("state", fragmentManagerState);
        for (String str : this.f46076m.keySet()) {
            bundle.putBundle(q2.a("result_", str), this.f46076m.get(str));
        }
        for (String str2 : mapN.keySet()) {
            bundle.putBundle(q2.a("fragment_", str2), mapN.get(str2));
        }
        return bundle;
    }

    void T() {
        ArrayList arrayList = (ArrayList) this.f46066c.m();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Fragment fragment = (Fragment) obj;
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.T();
            }
        }
    }

    @androidx.annotation.o0
    j1 T0() {
        j1 j1Var = this.D;
        if (j1Var != null) {
            return j1Var;
        }
        Fragment fragment = this.f46089z;
        return fragment != null ? fragment.mFragmentManager.T0() : this.E;
    }

    public void T1(@androidx.annotation.o0 String str) {
        l0(new u(str), false);
    }

    boolean U(@androidx.annotation.o0 MenuItem menuItem) {
        if (this.f46086w < 1) {
            return false;
        }
        for (Fragment fragment : this.f46066c.p()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.q0
    public c.C0681c U0() {
        return this.S;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean U1(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2, @androidx.annotation.o0 String str) throws Throwable {
        int i10;
        int i11;
        int iT0 = t0(str, -1, true);
        int i12 = 0;
        if (iT0 < 0) {
            return false;
        }
        int i13 = iT0;
        while (true) {
            Throwable th = null;
            if (i13 >= this.f46067d.size()) {
                HashSet hashSet = new HashSet();
                int i14 = iT0;
                while (i14 < this.f46067d.size()) {
                    androidx.fragment.app.b bVar = this.f46067d.get(i14);
                    HashSet hashSet2 = new HashSet();
                    HashSet hashSet3 = new HashSet();
                    ArrayList<w0.a> arrayList3 = bVar.f46411c;
                    int size = arrayList3.size();
                    int i15 = i12;
                    while (i15 < size) {
                        w0.a aVar = arrayList3.get(i15);
                        i15++;
                        w0.a aVar2 = aVar;
                        Fragment fragment = aVar2.f46429b;
                        if (fragment != null) {
                            Throwable th2 = th;
                            if (aVar2.f46430c) {
                                int i16 = aVar2.f46428a;
                                i10 = i14;
                                if (i16 == 1 || i16 == 2 || i16 == 8) {
                                }
                                i11 = aVar2.f46428a;
                                if (i11 != 1 || i11 == 2) {
                                    hashSet3.add(fragment);
                                }
                                th = th2;
                                i14 = i10;
                            } else {
                                i10 = i14;
                            }
                            hashSet.add(fragment);
                            hashSet2.add(fragment);
                            i11 = aVar2.f46428a;
                            if (i11 != 1) {
                                hashSet3.add(fragment);
                                th = th2;
                                i14 = i10;
                            }
                        }
                    }
                    int i17 = i14;
                    Throwable th3 = th;
                    hashSet2.removeAll(hashSet3);
                    if (!hashSet2.isEmpty()) {
                        StringBuilder sbA = androidx.appcompat.view.g.a("saveBackStack(\"", str, "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                        sbA.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                        sbA.append(" in ");
                        sbA.append(bVar);
                        sbA.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                        g2(new IllegalArgumentException(sbA.toString()));
                        throw th3;
                    }
                    i14 = i17 + 1;
                    th = th3;
                    i12 = 0;
                }
                Throwable th4 = th;
                ArrayDeque arrayDeque = new ArrayDeque(hashSet);
                while (!arrayDeque.isEmpty()) {
                    Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
                    if (fragment2.mRetainInstance) {
                        StringBuilder sbA2 = androidx.appcompat.view.g.a("saveBackStack(\"", str, "\") must not contain retained fragments. Found ");
                        sbA2.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                        sbA2.append("fragment ");
                        sbA2.append(fragment2);
                        g2(new IllegalArgumentException(sbA2.toString()));
                        throw th4;
                    }
                    for (Fragment fragment3 : fragment2.mChildFragmentManager.E0()) {
                        if (fragment3 != null) {
                            arrayDeque.addLast(fragment3);
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((Fragment) it.next()).mWho);
                }
                ArrayList arrayList5 = new ArrayList(this.f46067d.size() - iT0);
                for (int i18 = iT0; i18 < this.f46067d.size(); i18++) {
                    arrayList5.add(th4);
                }
                BackStackState backStackState = new BackStackState(arrayList4, arrayList5);
                for (int size2 = this.f46067d.size() - 1; size2 >= iT0; size2--) {
                    androidx.fragment.app.b bVarRemove = this.f46067d.remove(size2);
                    androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(bVarRemove);
                    bVar2.W();
                    arrayList5.set(size2 - iT0, new BackStackRecordState(bVar2));
                    bVarRemove.Q = true;
                    arrayList.add(bVarRemove);
                    arrayList2.add(Boolean.TRUE);
                }
                this.f46075l.put(str, backStackState);
                return true;
            }
            androidx.fragment.app.b bVar3 = this.f46067d.get(i13);
            if (!bVar3.f46426r) {
                g2(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + bVar3 + " that did not use setReorderingAllowed(true)."));
                throw null;
            }
            i13++;
        }
    }

    void V(@androidx.annotation.o0 Menu menu) {
        if (this.f46086w < 1) {
            return;
        }
        for (Fragment fragment : this.f46066c.p()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    @androidx.annotation.q0
    public Fragment.SavedState V1(@androidx.annotation.o0 Fragment fragment) {
        s0 s0VarO = this.f46066c.o(fragment.mWho);
        if (s0VarO != null && s0VarO.k().equals(fragment)) {
            return s0VarO.q();
        }
        g2(new IllegalStateException(androidx.fragment.app.q.a("Fragment ", fragment, " is not currently in the FragmentManager")));
        throw null;
    }

    @androidx.annotation.o0
    n2 W0(@androidx.annotation.o0 Fragment fragment) {
        return this.R.k(fragment);
    }

    void W1() {
        synchronized (this.f46064a) {
            try {
                if (this.f46064a.size() == 1) {
                    this.f46087x.h().removeCallbacks(this.T);
                    this.f46087x.h().post(this.T);
                    i2();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void X() {
        d0(5);
    }

    void X0() {
        this.f46072i = true;
        n0(true);
        int i10 = 0;
        this.f46072i = false;
        if (!f46061a0 || this.f46071h == null) {
            if (this.f46073j.isEnabled()) {
                b1(3);
                v1();
                return;
            } else {
                b1(3);
                this.f46070g.n();
                return;
            }
        }
        if (!this.f46078o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(B0(this.f46071h));
            ArrayList<p> arrayList = this.f46078o;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                p pVar = arrayList.get(i11);
                i11++;
                p pVar2 = pVar;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    pVar2.e((Fragment) it.next(), true);
                }
            }
        }
        ArrayList<w0.a> arrayList2 = this.f46071h.f46411c;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            w0.a aVar = arrayList2.get(i12);
            i12++;
            Fragment fragment = aVar.f46429b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator it2 = ((HashSet) F(new ArrayList<>(Collections.singletonList(this.f46071h)), 0, 1)).iterator();
        while (it2.hasNext()) {
            ((i1) it2.next()).f();
        }
        ArrayList<w0.a> arrayList3 = this.f46071h.f46411c;
        int size3 = arrayList3.size();
        while (i10 < size3) {
            w0.a aVar2 = arrayList3.get(i10);
            i10++;
            Fragment fragment2 = aVar2.f46429b;
            if (fragment2 != null && fragment2.mContainer == null) {
                G(fragment2).m();
            }
        }
        this.f46071h = null;
        i2();
        if (b1(3)) {
            this.f46073j.isEnabled();
            toString();
        }
    }

    void X1(@androidx.annotation.o0 Fragment fragment, boolean z10) {
        ViewGroup viewGroupK0 = K0(fragment);
        if (viewGroupK0 == null || !(viewGroupK0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupK0).c(!z10);
    }

    void Y(boolean z10, boolean z11) {
        if (z11 && (this.f46087x instanceof androidx.core.app.g0)) {
            g2(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f46066c.p()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.Y(z10, true);
                }
            }
        }
    }

    void Y0(@androidx.annotation.o0 Fragment fragment) {
        if (b1(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        d2(fragment);
    }

    public void Y1(@androidx.annotation.o0 y yVar) {
        this.B = yVar;
    }

    boolean Z(@androidx.annotation.o0 Menu menu) {
        boolean z10 = false;
        if (this.f46086w < 1) {
            return false;
        }
        for (Fragment fragment : this.f46066c.p()) {
            if (fragment != null && f1(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    void Z0(@androidx.annotation.o0 Fragment fragment) {
        if (fragment.mAdded && c1(fragment)) {
            this.J = true;
        }
    }

    void Z1(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 d0.b bVar) {
        if (fragment.equals(s0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    @Override // androidx.fragment.app.r0
    public final void a(@androidx.annotation.o0 String str, @androidx.annotation.o0 Bundle bundle) {
        o oVar = this.f46077n.get(str);
        if (oVar == null || !oVar.b(d0.b.STARTED)) {
            this.f46076m.put(str, bundle);
        } else {
            oVar.a(str, bundle);
        }
        if (b1(2)) {
            Objects.toString(bundle);
        }
    }

    void a0() {
        i2();
        W(this.A);
    }

    public boolean a1() {
        return this.M;
    }

    void a2(@androidx.annotation.q0 Fragment fragment) {
        if (fragment == null || (fragment.equals(s0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.A;
            this.A = fragment;
            W(fragment2);
            W(this.A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    @Override // androidx.fragment.app.r0
    public final void b(@androidx.annotation.o0 String str) {
        o oVarRemove = this.f46077n.remove(str);
        if (oVarRemove != null) {
            oVarRemove.c();
        }
        b1(2);
    }

    void b0() {
        this.K = false;
        this.L = false;
        this.R.o(false);
        d0(7);
    }

    void b2(@androidx.annotation.o0 j1 j1Var) {
        this.D = j1Var;
    }

    @Override // androidx.fragment.app.r0
    public final void c(@androidx.annotation.o0 String str, @androidx.annotation.o0 androidx.lifecycle.o0 o0Var, @androidx.annotation.o0 q0 q0Var) {
        androidx.lifecycle.d0 lifecycle = o0Var.getLifecycle();
        if (lifecycle.d() == d0.b.DESTROYED) {
            return;
        }
        g gVar = new g(str, q0Var, lifecycle);
        o oVarPut = this.f46077n.put(str, new o(lifecycle, q0Var, gVar));
        if (oVarPut != null) {
            oVarPut.c();
        }
        if (b1(2)) {
            lifecycle.toString();
            Objects.toString(q0Var);
        }
        lifecycle.c(gVar);
    }

    void c0() {
        this.K = false;
        this.L = false;
        this.R.o(false);
        d0(5);
    }

    public void c2(@androidx.annotation.q0 c.C0681c c0681c) {
        this.S = c0681c;
    }

    @Override // androidx.fragment.app.r0
    public final void d(@androidx.annotation.o0 String str) {
        this.f46076m.remove(str);
        b1(2);
    }

    void e0() {
        this.L = true;
        this.R.o(true);
        d0(4);
    }

    boolean e1(@androidx.annotation.q0 Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    void e2(@androidx.annotation.o0 Fragment fragment) {
        if (b1(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    void f0() {
        d0(2);
    }

    boolean f1(@androidx.annotation.q0 Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    boolean g1(@androidx.annotation.q0 Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.S0()) && g1(fragmentManager.f46089z);
    }

    public void h0(@androidx.annotation.o0 String str, @androidx.annotation.q0 FileDescriptor fileDescriptor, @androidx.annotation.o0 PrintWriter printWriter, @androidx.annotation.q0 String[] strArr) {
        int size;
        String strA = androidx.camera.core.k.a(str, "    ");
        this.f46066c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f46068e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = this.f46068e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.f46067d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size2; i11++) {
                androidx.fragment.app.b bVar = this.f46067d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(bVar.toString());
                bVar.Z(strA, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f46074k.get());
        synchronized (this.f46064a) {
            try {
                int size3 = this.f46064a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        q qVar = this.f46064a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(qVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f46087x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f46088y);
        if (this.f46089z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f46089z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f46086w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.K);
        printWriter.print(" mStopped=");
        printWriter.print(this.L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.M);
        if (this.J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.J);
        }
    }

    boolean h1(int i10) {
        return this.f46086w >= i10;
    }

    public void h2(@androidx.annotation.o0 n nVar) {
        this.f46079p.p(nVar);
    }

    public boolean i1() {
        return this.K || this.L;
    }

    void j1(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 String[] strArr, int i10) {
        if (this.H == null) {
            this.f46087x.n(fragment, strArr, i10);
            return;
        }
        this.I.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        this.H.b(strArr);
    }

    void k1(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 Intent intent, int i10, @androidx.annotation.q0 Bundle bundle) {
        if (this.F == null) {
            this.f46087x.r(fragment, intent, i10, bundle);
            return;
        }
        this.I.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.F.b(intent);
    }

    void l0(@androidx.annotation.o0 q qVar, boolean z10) {
        if (!z10) {
            if (this.f46087x == null) {
                if (!this.M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            z();
        }
        synchronized (this.f46064a) {
            try {
                if (this.f46087x == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f46064a.add(qVar);
                    W1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void l1(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 IntentSender intentSender, int i10, @androidx.annotation.q0 Intent intent, int i11, int i12, int i13, @androidx.annotation.q0 Bundle bundle) throws IntentSender.SendIntentException {
        if (this.G == null) {
            this.f46087x.s(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (b1(2)) {
                bundle.toString();
                intent.toString();
                Objects.toString(fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        IntentSenderRequest.a aVar = new IntentSenderRequest.a(intentSender);
        aVar.b(intent);
        aVar.c(i12, i11);
        IntentSenderRequest intentSenderRequestA = aVar.a();
        this.I.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        if (b1(2)) {
            fragment.toString();
        }
        this.G.b(intentSenderRequestA);
    }

    void m1(int i10, boolean z10) {
        z<?> zVar;
        if (this.f46087x == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f46086w) {
            this.f46086w = i10;
            this.f46066c.u();
            f2();
            if (this.J && (zVar = this.f46087x) != null && this.f46086w == 7) {
                zVar.t();
                this.J = false;
            }
        }
    }

    boolean n0(boolean z10) {
        androidx.fragment.app.b bVar;
        m0(z10);
        boolean z11 = false;
        if (!this.f46072i && (bVar = this.f46071h) != null) {
            bVar.O = false;
            bVar.W();
            if (b1(3)) {
                Objects.toString(this.f46071h);
                Objects.toString(this.f46064a);
            }
            this.f46071h.X(false, false);
            this.f46064a.add(0, this.f46071h);
            ArrayList<w0.a> arrayList = this.f46071h.f46411c;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                w0.a aVar = arrayList.get(i10);
                i10++;
                Fragment fragment = aVar.f46429b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f46071h = null;
        }
        while (C0(this.O, this.P)) {
            z11 = true;
            this.f46065b = true;
            try {
                H1(this.O, this.P);
            } finally {
                A();
            }
        }
        i2();
        g0();
        this.f46066c.b();
        return z11;
    }

    void n1() {
        if (this.f46087x == null) {
            return;
        }
        this.K = false;
        this.L = false;
        this.R.o(false);
        for (Fragment fragment : this.f46066c.p()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    void o(androidx.fragment.app.b bVar) {
        this.f46067d.add(bVar);
    }

    void o0(@androidx.annotation.o0 q qVar, boolean z10) {
        if (z10 && (this.f46087x == null || this.M)) {
            return;
        }
        m0(z10);
        androidx.fragment.app.b bVar = this.f46071h;
        boolean z11 = false;
        if (bVar != null) {
            bVar.O = false;
            bVar.W();
            if (b1(3)) {
                Objects.toString(this.f46071h);
                Objects.toString(qVar);
            }
            this.f46071h.X(false, false);
            this.f46071h.a(this.O, this.P);
            ArrayList<w0.a> arrayList = this.f46071h.f46411c;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                w0.a aVar = arrayList.get(i10);
                i10++;
                Fragment fragment = aVar.f46429b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f46071h = null;
            z11 = true;
        }
        boolean zA = qVar.a(this.O, this.P);
        if (z11 || zA) {
            this.f46065b = true;
            try {
                H1(this.O, this.P);
            } finally {
                A();
            }
        }
        i2();
        g0();
        this.f46066c.b();
    }

    public final void o1(@androidx.annotation.o0 FragmentContainerView fragmentContainerView) {
        View view;
        ArrayList arrayList = (ArrayList) this.f46066c.l();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            s0 s0Var = (s0) obj;
            Fragment fragmentK = s0Var.k();
            if (fragmentK.mContainerId == fragmentContainerView.getId() && (view = fragmentK.mView) != null && view.getParent() == null) {
                fragmentK.mContainer = fragmentContainerView;
                s0Var.b();
                s0Var.m();
            }
        }
    }

    s0 p(@androidx.annotation.o0 Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            c2.c.i(fragment, str);
        }
        if (b1(2)) {
            fragment.toString();
        }
        s0 s0VarG = G(fragment);
        fragment.mFragmentManager = this;
        this.f46066c.s(s0VarG);
        if (!fragment.mDetached) {
            this.f46066c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (c1(fragment)) {
                this.J = true;
            }
        }
        return s0VarG;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @androidx.annotation.o0
    @Deprecated
    public w0 p1() {
        return w();
    }

    public void q(@androidx.annotation.o0 o0 o0Var) {
        this.f46080q.add(o0Var);
    }

    void q1(@androidx.annotation.o0 s0 s0Var) {
        Fragment fragmentK = s0Var.k();
        if (fragmentK.mDeferStart) {
            if (this.f46065b) {
                this.N = true;
            } else {
                fragmentK.mDeferStart = false;
                s0Var.m();
            }
        }
    }

    public void r(@androidx.annotation.o0 p pVar) {
        this.f46078o.add(pVar);
    }

    @androidx.annotation.l0
    public boolean r0() {
        boolean zN0 = n0(true);
        A0();
        return zN0;
    }

    public void r1() {
        l0(new r(null, -1, 0), false);
    }

    void s(@androidx.annotation.o0 Fragment fragment) {
        this.R.b(fragment);
    }

    @androidx.annotation.q0
    Fragment s0(@androidx.annotation.o0 String str) {
        return this.f46066c.f(str);
    }

    public void s1(int i10, int i11) {
        t1(i10, i11, false);
    }

    int t() {
        return this.f46074k.getAndIncrement();
    }

    void t1(int i10, int i11, boolean z10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Bad id: ", i10));
        }
        l0(new r(null, i10, i11), z10);
    }

    @androidx.annotation.o0
    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "FragmentManager{");
        sbA.append(Integer.toHexString(System.identityHashCode(this)));
        sbA.append(" in ");
        Fragment fragment = this.f46089z;
        if (fragment != null) {
            sbA.append(fragment.getClass().getSimpleName());
            sbA.append("{");
            sbA.append(Integer.toHexString(System.identityHashCode(this.f46089z)));
            sbA.append("}");
        } else {
            z<?> zVar = this.f46087x;
            if (zVar != null) {
                sbA.append(zVar.getClass().getSimpleName());
                sbA.append("{");
                sbA.append(Integer.toHexString(System.identityHashCode(this.f46087x)));
                sbA.append("}");
            } else {
                sbA.append("null");
            }
        }
        sbA.append("}}");
        return sbA.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void u(@androidx.annotation.o0 z<?> zVar, @androidx.annotation.o0 w wVar, @androidx.annotation.q0 Fragment fragment) {
        if (this.f46087x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f46087x = zVar;
        this.f46088y = wVar;
        this.f46089z = fragment;
        if (fragment != null) {
            q(new h(fragment));
        } else if (zVar instanceof o0) {
            q((o0) zVar);
        }
        if (this.f46089z != null) {
            i2();
        }
        if (zVar instanceof androidx.activity.l1) {
            androidx.activity.l1 l1Var = (androidx.activity.l1) zVar;
            androidx.activity.j1 onBackPressedDispatcher = l1Var.getOnBackPressedDispatcher();
            this.f46070g = onBackPressedDispatcher;
            androidx.lifecycle.o0 o0Var = l1Var;
            if (fragment != null) {
                o0Var = fragment;
            }
            onBackPressedDispatcher.f(o0Var, this.f46073j);
        }
        if (fragment != null) {
            this.R = fragment.mFragmentManager.R.g(fragment);
        } else if (zVar instanceof o2) {
            this.R = n0.h(((o2) zVar).getViewModelStore());
        } else {
            this.R = new n0(false);
        }
        this.R.o(i1());
        this.f46066c.B(this.R);
        Object obj = this.f46087x;
        if ((obj instanceof androidx.savedstate.m) && fragment == null) {
            androidx.savedstate.j savedStateRegistry = ((androidx.savedstate.m) obj).getSavedStateRegistry();
            savedStateRegistry.d("android:support:fragments", new j.b() { // from class: androidx.fragment.app.i0
                @Override // androidx.savedstate.j.b
                public final Bundle saveState() {
                    return this.f46287a.S1();
                }
            });
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                O1(bundleA);
            }
        }
        Object obj2 = this.f46087x;
        if (obj2 instanceof androidx.activity.result.n) {
            androidx.activity.result.m activityResultRegistry = ((androidx.activity.result.n) obj2).getActivityResultRegistry();
            String strA = q2.a("FragmentManager:", fragment != null ? android.support.v4.media.c.a(new StringBuilder(), fragment.mWho, ":") : "");
            this.F = activityResultRegistry.o(androidx.camera.core.k.a(strA, "StartActivityForResult"), new b.m(), new i());
            this.G = activityResultRegistry.o(androidx.camera.core.k.a(strA, "StartIntentSenderForResult"), new m(), new j());
            this.H = activityResultRegistry.o(androidx.camera.core.k.a(strA, "RequestPermissions"), new b.k(), new a());
        }
        Object obj3 = this.f46087x;
        if (obj3 instanceof androidx.core.content.d0) {
            ((androidx.core.content.d0) obj3).addOnConfigurationChangedListener(this.f46081r);
        }
        Object obj4 = this.f46087x;
        if (obj4 instanceof androidx.core.content.e0) {
            ((androidx.core.content.e0) obj4).addOnTrimMemoryListener(this.f46082s);
        }
        Object obj5 = this.f46087x;
        if (obj5 instanceof androidx.core.app.e0) {
            ((androidx.core.app.e0) obj5).addOnMultiWindowModeChangedListener(this.f46083t);
        }
        Object obj6 = this.f46087x;
        if (obj6 instanceof androidx.core.app.g0) {
            ((androidx.core.app.g0) obj6).addOnPictureInPictureModeChangedListener(this.f46084u);
        }
        Object obj7 = this.f46087x;
        if ((obj7 instanceof androidx.core.view.n0) && fragment == null) {
            ((androidx.core.view.n0) obj7).addMenuProvider(this.f46085v);
        }
    }

    public void u1(@androidx.annotation.q0 String str, int i10) {
        l0(new r(str, -1, i10), false);
    }

    void v(@androidx.annotation.o0 Fragment fragment) {
        if (b1(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f46066c.a(fragment);
            if (b1(2)) {
                fragment.toString();
            }
            if (c1(fragment)) {
                this.J = true;
            }
        }
    }

    @androidx.annotation.q0
    public Fragment v0(@androidx.annotation.d0 int i10) {
        return this.f46066c.g(i10);
    }

    @androidx.annotation.l0
    public boolean v1() {
        return y1(null, -1, 0);
    }

    @androidx.annotation.o0
    public w0 w() {
        return new androidx.fragment.app.b(this);
    }

    @androidx.annotation.q0
    public Fragment w0(@androidx.annotation.q0 String str) {
        return this.f46066c.h(str);
    }

    public boolean w1(int i10, int i11) {
        if (i10 >= 0) {
            return y1(null, i10, i11);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Bad id: ", i10));
    }

    void x() {
        if (b1(3)) {
            Objects.toString(this.f46071h);
        }
        androidx.fragment.app.b bVar = this.f46071h;
        if (bVar != null) {
            bVar.O = false;
            bVar.W();
            this.f46071h.H(true, new Runnable() { // from class: androidx.fragment.app.j0
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentManager.g(this.f46314a);
                }
            });
            this.f46071h.q();
            this.f46072i = true;
            r0();
            this.f46072i = false;
            this.f46071h = null;
        }
    }

    Fragment x0(@androidx.annotation.o0 String str) {
        return this.f46066c.i(str);
    }

    @androidx.annotation.l0
    public boolean x1(@androidx.annotation.q0 String str, int i10) {
        return y1(str, -1, i10);
    }

    boolean y() {
        ArrayList arrayList = (ArrayList) this.f46066c.m();
        int size = arrayList.size();
        boolean zC1 = false;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Fragment fragment = (Fragment) obj;
            if (fragment != null) {
                zC1 = c1(fragment);
            }
            if (zC1) {
                return true;
            }
        }
        return false;
    }

    boolean z1(@androidx.annotation.o0 ArrayList<androidx.fragment.app.b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2, @androidx.annotation.q0 String str, int i10, int i11) {
        int iT0 = t0(str, i10, (i11 & 1) != 0);
        if (iT0 < 0) {
            return false;
        }
        for (int size = this.f46067d.size() - 1; size >= iT0; size--) {
            arrayList.add(this.f46067d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    @SuppressLint({"BanParcelableUsage"})
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f46090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f46091b;

        class a implements Parcelable.Creator<LaunchedFragmentInfo> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i10) {
                return new LaunchedFragmentInfo[i10];
            }
        }

        LaunchedFragmentInfo(@androidx.annotation.o0 String str, int i10) {
            this.f46090a = str;
            this.f46091b = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f46090a);
            parcel.writeInt(this.f46091b);
        }

        LaunchedFragmentInfo(@androidx.annotation.o0 Parcel parcel) {
            this.f46090a = parcel.readString();
            this.f46091b = parcel.readInt();
        }
    }
}