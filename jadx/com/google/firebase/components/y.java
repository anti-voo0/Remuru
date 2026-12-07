package com.google.firebase.components;

import androidx.annotation.o0;
import r6.a;

/* JADX INFO: compiled from: OptionalProvider.java */
/* JADX INFO: loaded from: classes5.dex */
class y<T> implements r6.b<T>, r6.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a.InterfaceC1304a<Object> f88287c = new v();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final r6.b<Object> f88288d = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private a.InterfaceC1304a<T> f88289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile r6.b<T> f88290b;

    private y(a.InterfaceC1304a<T> interfaceC1304a, r6.b<T> bVar) {
        this.f88289a = interfaceC1304a;
        this.f88290b = bVar;
    }

    public static /* synthetic */ Object b() {
        return null;
    }

    public static /* synthetic */ void c(a.InterfaceC1304a interfaceC1304a, a.InterfaceC1304a interfaceC1304a2, r6.b bVar) {
        interfaceC1304a.a(bVar);
        interfaceC1304a2.a(bVar);
    }

    public static /* synthetic */ void d(r6.b bVar) {
    }

    static <T> y<T> e() {
        return new y<>(f88287c, f88288d);
    }

    private static /* synthetic */ void f(r6.b bVar) {
    }

    private static /* synthetic */ Object g() {
        return null;
    }

    static <T> y<T> h(r6.b<T> bVar) {
        return new y<>(null, bVar);
    }

    @Override // r6.a
    public void a(@o0 final a.InterfaceC1304a<T> interfaceC1304a) {
        r6.b<T> bVar;
        r6.b<T> bVar2;
        r6.b<T> bVar3 = this.f88290b;
        r6.b<Object> bVar4 = f88288d;
        if (bVar3 != bVar4) {
            interfaceC1304a.a(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f88290b;
            if (bVar != bVar4) {
                bVar2 = bVar;
            } else {
                final a.InterfaceC1304a<T> interfaceC1304a2 = this.f88289a;
                this.f88289a = new a.InterfaceC1304a() { // from class: com.google.firebase.components.x
                    @Override // r6.a.InterfaceC1304a
                    public final void a(r6.b bVar5) {
                        y.c(interfaceC1304a2, interfaceC1304a, bVar5);
                    }
                };
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            interfaceC1304a.a(bVar);
        }
    }

    @Override // r6.b
    public T get() {
        return this.f88290b.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(r6.b<T> bVar) {
        a.InterfaceC1304a<T> interfaceC1304a;
        if (this.f88290b != f88288d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            interfaceC1304a = this.f88289a;
            this.f88289a = null;
            this.f88290b = bVar;
        }
        interfaceC1304a.a(bVar);
    }
}