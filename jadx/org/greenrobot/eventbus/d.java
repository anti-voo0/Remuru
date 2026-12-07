package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.f;

/* JADX INFO: compiled from: EventBusBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ExecutorService f116452n = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f116457e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f116459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f116460h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    List<Class<?>> f116462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List<org.greenrobot.eventbus.meta.d> f116463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    f f116464l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    g f116465m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f116453a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f116454b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f116455c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f116456d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f116458f = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ExecutorService f116461i = f116452n;

    d() {
    }

    public d a(org.greenrobot.eventbus.meta.d dVar) {
        if (this.f116463k == null) {
            this.f116463k = new ArrayList();
        }
        this.f116463k.add(dVar);
        return this;
    }

    public c b() {
        return new c(this);
    }

    public d c(boolean z10) {
        this.f116458f = z10;
        return this;
    }

    public d d(ExecutorService executorService) {
        this.f116461i = executorService;
        return this;
    }

    f e() {
        f fVar = this.f116464l;
        return fVar != null ? fVar : f.a.a();
    }

    g f() {
        g gVar = this.f116465m;
        if (gVar != null) {
            return gVar;
        }
        if (od.a.a()) {
            return od.a.b().f114556b;
        }
        return null;
    }

    public d g(boolean z10) {
        this.f116459g = z10;
        return this;
    }

    public c h() {
        c cVar;
        synchronized (c.class) {
            try {
                if (c.f116423t != null) {
                    throw new EventBusException("Default instance already exists. It may be only set once before it's used the first time to ensure consistent behavior.");
                }
                c.f116423t = b();
                cVar = c.f116423t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public d i(boolean z10) {
        this.f116454b = z10;
        return this;
    }

    public d j(boolean z10) {
        this.f116453a = z10;
        return this;
    }

    public d k(f fVar) {
        this.f116464l = fVar;
        return this;
    }

    public d l(boolean z10) {
        this.f116456d = z10;
        return this;
    }

    public d m(boolean z10) {
        this.f116455c = z10;
        return this;
    }

    public d n(Class<?> cls) {
        if (this.f116462j == null) {
            this.f116462j = new ArrayList();
        }
        this.f116462j.add(cls);
        return this;
    }

    public d o(boolean z10) {
        this.f116460h = z10;
        return this;
    }

    public d p(boolean z10) {
        this.f116457e = z10;
        return this;
    }
}