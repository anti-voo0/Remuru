package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: SupportRequestManagerFragment.java */
/* JADX INFO: loaded from: classes3.dex */
public class o extends Fragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f75921g = "SupportRMFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.manager.a f75922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f75923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<o> f75924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private o f75925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private com.bumptech.glide.k f75926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private Fragment f75927f;

    /* JADX INFO: compiled from: SupportRequestManagerFragment.java */
    private class a implements m {
        a() {
        }

        @Override // com.bumptech.glide.manager.m
        @o0
        public Set<com.bumptech.glide.k> a() {
            Set<o> setF = o.this.f();
            HashSet hashSet = new HashSet(setF.size());
            for (o oVar : setF) {
                if (oVar.i() != null) {
                    hashSet.add(oVar.i());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + o.this + "}";
        }
    }

    public o() {
        this(new com.bumptech.glide.manager.a());
    }

    private void e(o oVar) {
        this.f75924c.add(oVar);
    }

    @q0
    private Fragment h() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f75927f;
    }

    @q0
    private static FragmentManager k(@o0 Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    private boolean l(@o0 Fragment fragment) {
        Fragment fragmentH = h();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(fragmentH)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void m(@o0 Context context, @o0 FragmentManager fragmentManager) {
        q();
        o oVarR = com.bumptech.glide.b.d(context).n().r(context, fragmentManager);
        this.f75925d = oVarR;
        if (equals(oVarR)) {
            return;
        }
        this.f75925d.e(this);
    }

    private void n(o oVar) {
        this.f75924c.remove(oVar);
    }

    private void q() {
        o oVar = this.f75925d;
        if (oVar != null) {
            oVar.n(this);
            this.f75925d = null;
        }
    }

    @o0
    Set<o> f() {
        o oVar = this.f75925d;
        if (oVar == null) {
            return Collections.EMPTY_SET;
        }
        if (equals(oVar)) {
            return Collections.unmodifiableSet(this.f75924c);
        }
        HashSet hashSet = new HashSet();
        for (o oVar2 : this.f75925d.f()) {
            if (l(oVar2.h())) {
                hashSet.add(oVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @o0
    com.bumptech.glide.manager.a g() {
        return this.f75922a;
    }

    @q0
    public com.bumptech.glide.k i() {
        return this.f75926e;
    }

    @o0
    public m j() {
        return this.f75923b;
    }

    void o(@q0 Fragment fragment) {
        FragmentManager fragmentManagerK;
        this.f75927f = fragment;
        if (fragment == null || fragment.getContext() == null || (fragmentManagerK = k(fragment)) == null) {
            return;
        }
        m(fragment.getContext(), fragmentManagerK);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager fragmentManagerK = k(this);
        if (fragmentManagerK == null) {
            Log.isLoggable("SupportRMFragment", 5);
            return;
        }
        try {
            m(getContext(), fragmentManagerK);
        } catch (IllegalStateException unused) {
            Log.isLoggable("SupportRMFragment", 5);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f75922a.c();
        q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f75927f = null;
        q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f75922a.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f75922a.e();
    }

    public void p(@q0 com.bumptech.glide.k kVar) {
        this.f75926e = kVar;
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + h() + "}";
    }

    @SuppressLint({"ValidFragment"})
    @m1
    public o(@o0 com.bumptech.glide.manager.a aVar) {
        this.f75923b = new a();
        this.f75924c = new HashSet();
        this.f75922a = aVar;
    }
}