package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RequestManagerFragment.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class k extends Fragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f75895g = "RMFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.manager.a f75896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f75897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<k> f75898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private com.bumptech.glide.k f75899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private k f75900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private Fragment f75901f;

    /* JADX INFO: compiled from: RequestManagerFragment.java */
    private class a implements m {
        a() {
        }

        @Override // com.bumptech.glide.manager.m
        @o0
        public Set<com.bumptech.glide.k> a() {
            Set<k> setB = k.this.b();
            HashSet hashSet = new HashSet(setB.size());
            for (k kVar : setB) {
                if (kVar.e() != null) {
                    hashSet.add(kVar.e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + k.this + "}";
        }
    }

    public k() {
        this(new com.bumptech.glide.manager.a());
    }

    private void a(k kVar) {
        this.f75898c.add(kVar);
    }

    @q0
    @TargetApi(17)
    private Fragment d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f75901f;
    }

    @TargetApi(17)
    private boolean g(@o0 Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void h(@o0 Activity activity) {
        l();
        k kVarP = com.bumptech.glide.b.d(activity).n().p(activity);
        this.f75900e = kVarP;
        if (equals(kVarP)) {
            return;
        }
        this.f75900e.a(this);
    }

    private void i(k kVar) {
        this.f75898c.remove(kVar);
    }

    private void l() {
        k kVar = this.f75900e;
        if (kVar != null) {
            kVar.i(this);
            this.f75900e = null;
        }
    }

    @o0
    @TargetApi(17)
    Set<k> b() {
        if (equals(this.f75900e)) {
            return Collections.unmodifiableSet(this.f75898c);
        }
        if (this.f75900e == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        for (k kVar : this.f75900e.b()) {
            if (g(kVar.getParentFragment())) {
                hashSet.add(kVar);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @o0
    com.bumptech.glide.manager.a c() {
        return this.f75896a;
    }

    @q0
    public com.bumptech.glide.k e() {
        return this.f75899d;
    }

    @o0
    public m f() {
        return this.f75897b;
    }

    void j(@q0 Fragment fragment) {
        this.f75901f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        h(fragment.getActivity());
    }

    public void k(@q0 com.bumptech.glide.k kVar) {
        this.f75899d = kVar;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            h(activity);
        } catch (IllegalStateException unused) {
            Log.isLoggable("RMFragment", 5);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f75896a.c();
        l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f75896a.d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f75896a.e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }

    @SuppressLint({"ValidFragment"})
    @m1
    k(@o0 com.bumptech.glide.manager.a aVar) {
        this.f75897b = new a();
        this.f75898c = new HashSet();
        this.f75896a = aVar;
    }
}