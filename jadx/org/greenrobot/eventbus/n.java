package org.greenrobot.eventbus;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: SubscriberMethod.java */
/* JADX INFO: loaded from: classes7.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f116492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f116493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class<?> f116494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f116495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f116496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f116497f;

    public n(Method method, Class<?> cls, ThreadMode threadMode, int i10, boolean z10) {
        this.f116492a = method;
        this.f116493b = threadMode;
        this.f116494c = cls;
        this.f116495d = i10;
        this.f116496e = z10;
    }

    private synchronized void a() {
        if (this.f116497f == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f116492a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f116492a.getName());
            sb2.append('(');
            sb2.append(this.f116494c.getName());
            this.f116497f = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        a();
        n nVar = (n) obj;
        nVar.a();
        return this.f116497f.equals(nVar.f116497f);
    }

    public int hashCode() {
        return this.f116492a.hashCode();
    }
}