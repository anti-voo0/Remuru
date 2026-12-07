package com.airbnb.lottie;

import androidx.annotation.c1;
import androidx.annotation.m1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TextDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
public class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f70371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final LottieAnimationView f70372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final w0 f70373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f70374d;

    @m1
    l1() {
        this.f70371a = new HashMap();
        this.f70374d = true;
        this.f70372b = null;
        this.f70373c = null;
    }

    private void d() {
        LottieAnimationView lottieAnimationView = this.f70372b;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
        w0 w0Var = this.f70373c;
        if (w0Var != null) {
            w0Var.invalidateSelf();
        }
    }

    public String a(String str) {
        return str;
    }

    public String b(String str, String str2) {
        return a(str2);
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public final String c(String str, String str2) {
        if (this.f70374d && this.f70371a.containsKey(str2)) {
            return this.f70371a.get(str2);
        }
        String strB = b(str, str2);
        if (this.f70374d) {
            this.f70371a.put(str2, strB);
        }
        return strB;
    }

    public void e() {
        this.f70371a.clear();
        d();
    }

    public void f(String str) {
        this.f70371a.remove(str);
        d();
    }

    public void g(boolean z10) {
        this.f70374d = z10;
    }

    public void h(String str, String str2) {
        this.f70371a.put(str, str2);
        d();
    }

    public l1(LottieAnimationView lottieAnimationView) {
        this.f70371a = new HashMap();
        this.f70374d = true;
        this.f70372b = lottieAnimationView;
        this.f70373c = null;
    }

    public l1(w0 w0Var) {
        this.f70371a = new HashMap();
        this.f70374d = true;
        this.f70373c = w0Var;
        this.f70372b = null;
    }
}