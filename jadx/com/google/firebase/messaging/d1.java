package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SharedPreferencesQueue.java */
/* JADX INFO: loaded from: classes5.dex */
final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f89758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f89760c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f89762e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("internalQueue")
    @androidx.annotation.m1
    final ArrayDeque<String> f89761d = new ArrayDeque<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("internalQueue")
    private boolean f89763f = false;

    private d1(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f89758a = sharedPreferences;
        this.f89759b = str;
        this.f89760c = str2;
        this.f89762e = executor;
    }

    @androidx.annotation.b0("internalQueue")
    private String e(String str) {
        f(str != null);
        return str;
    }

    @androidx.annotation.b0("internalQueue")
    private boolean f(boolean z10) {
        if (z10 && !this.f89763f) {
            s();
        }
        return z10;
    }

    @androidx.annotation.n1
    static d1 j(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        d1 d1Var = new d1(sharedPreferences, str, str2, executor);
        d1Var.k();
        return d1Var;
    }

    @androidx.annotation.n1
    private void k() {
        synchronized (this.f89761d) {
            try {
                this.f89761d.clear();
                String string = this.f89758a.getString(this.f89759b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f89760c)) {
                    String[] strArrSplit = string.split(this.f89760c, -1);
                    int length = strArrSplit.length;
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f89761d.add(str);
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.n1
    public void r() {
        synchronized (this.f89761d) {
            this.f89758a.edit().putString(this.f89759b, o()).commit();
        }
    }

    private void s() {
        this.f89762e.execute(new Runnable() { // from class: com.google.firebase.messaging.c1
            @Override // java.lang.Runnable
            public final void run() {
                this.f89742a.r();
            }
        });
    }

    public boolean b(@androidx.annotation.o0 String str) {
        boolean zAdd;
        if (TextUtils.isEmpty(str) || str.contains(this.f89760c)) {
            return false;
        }
        synchronized (this.f89761d) {
            zAdd = this.f89761d.add(str);
            f(zAdd);
        }
        return zAdd;
    }

    @androidx.annotation.b0("internalQueue")
    public void c() {
        this.f89763f = true;
    }

    @androidx.annotation.m1
    void d() {
        synchronized (this.f89761d) {
            this.f89763f = true;
        }
    }

    public void g() {
        synchronized (this.f89761d) {
            this.f89761d.clear();
            f(true);
        }
    }

    @androidx.annotation.b0("internalQueue")
    public void h() {
        this.f89763f = false;
        s();
    }

    @androidx.annotation.m1
    void i() {
        synchronized (this.f89761d) {
            h();
        }
    }

    @androidx.annotation.q0
    public String l() {
        String strPeek;
        synchronized (this.f89761d) {
            strPeek = this.f89761d.peek();
        }
        return strPeek;
    }

    public String m() {
        String strRemove;
        synchronized (this.f89761d) {
            strRemove = this.f89761d.remove();
            e(strRemove);
        }
        return strRemove;
    }

    public boolean n(@androidx.annotation.q0 Object obj) {
        boolean zRemove;
        synchronized (this.f89761d) {
            zRemove = this.f89761d.remove(obj);
            f(zRemove);
        }
        return zRemove;
    }

    @androidx.annotation.b0("internalQueue")
    @androidx.annotation.o0
    public String o() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = this.f89761d.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(this.f89760c);
        }
        return sb2.toString();
    }

    @androidx.annotation.m1
    public String p() {
        String strO;
        synchronized (this.f89761d) {
            strO = o();
        }
        return strO;
    }

    public int q() {
        int size;
        synchronized (this.f89761d) {
            size = this.f89761d.size();
        }
        return size;
    }

    @androidx.annotation.o0
    public List<String> t() {
        ArrayList arrayList;
        synchronized (this.f89761d) {
            arrayList = new ArrayList(this.f89761d);
        }
        return arrayList;
    }
}