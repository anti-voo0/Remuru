package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.c0;
import com.squareup.okhttp.s;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: RouteSelector.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.squareup.okhttp.a f95134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.squareup.okhttp.internal.i f95135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Proxy f95136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InetSocketAddress f95137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<Proxy> f95138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f95139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<InetSocketAddress> f95140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f95141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<c0> f95142i;

    public o(com.squareup.okhttp.a aVar, com.squareup.okhttp.internal.i iVar) {
        List list = Collections.EMPTY_LIST;
        this.f95138e = list;
        this.f95140g = list;
        this.f95142i = new ArrayList();
        this.f95134a = aVar;
        this.f95135b = iVar;
        l(aVar.m(), aVar.g());
    }

    static String b(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    private boolean d() {
        return this.f95141h < this.f95140g.size();
    }

    private boolean e() {
        return !this.f95142i.isEmpty();
    }

    private boolean f() {
        return this.f95139f < this.f95138e.size();
    }

    private InetSocketAddress h() throws IOException {
        if (d()) {
            List<InetSocketAddress> list = this.f95140g;
            int i10 = this.f95141h;
            this.f95141h = i10 + 1;
            return list.get(i10);
        }
        throw new SocketException("No route to " + this.f95134a.k() + "; exhausted inet socket addresses: " + this.f95140g);
    }

    private c0 i() {
        return this.f95142i.remove(0);
    }

    private Proxy j() throws IOException {
        if (!f()) {
            throw new SocketException("No route to " + this.f95134a.k() + "; exhausted proxy configurations: " + this.f95138e);
        }
        List<Proxy> list = this.f95138e;
        int i10 = this.f95139f;
        this.f95139f = i10 + 1;
        Proxy proxy = list.get(i10);
        k(proxy);
        return proxy;
    }

    private void k(Proxy proxy) throws IOException {
        String strK;
        int iL;
        this.f95140g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strK = this.f95134a.k();
            iL = this.f95134a.l();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strK = b(inetSocketAddress);
            iL = inetSocketAddress.getPort();
        }
        if (iL < 1 || iL > 65535) {
            throw new SocketException("No route to " + strK + ":" + iL + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.f95140g.add(InetSocketAddress.createUnresolved(strK, iL));
        } else {
            List<InetAddress> listLookup = this.f95134a.d().lookup(strK);
            int size = listLookup.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f95140g.add(new InetSocketAddress(listLookup.get(i10), iL));
            }
        }
        this.f95141h = 0;
    }

    private void l(s sVar, Proxy proxy) {
        if (proxy != null) {
            this.f95138e = Collections.singletonList(proxy);
        } else {
            this.f95138e = new ArrayList();
            List<Proxy> listSelect = this.f95134a.h().select(sVar.S());
            if (listSelect != null) {
                this.f95138e.addAll(listSelect);
            }
            List<Proxy> list = this.f95138e;
            Proxy proxy2 = Proxy.NO_PROXY;
            list.removeAll(Collections.singleton(proxy2));
            this.f95138e.add(proxy2);
        }
        this.f95139f = 0;
    }

    public void a(c0 c0Var, IOException iOException) {
        if (c0Var.b().type() != Proxy.Type.DIRECT && this.f95134a.h() != null) {
            this.f95134a.h().connectFailed(this.f95134a.m().S(), c0Var.b().address(), iOException);
        }
        this.f95135b.b(c0Var);
    }

    public boolean c() {
        return d() || f() || e();
    }

    public c0 g() throws IOException {
        if (!d()) {
            if (!f()) {
                if (e()) {
                    return i();
                }
                throw new NoSuchElementException();
            }
            this.f95136c = j();
        }
        InetSocketAddress inetSocketAddressH = h();
        this.f95137d = inetSocketAddressH;
        c0 c0Var = new c0(this.f95134a, this.f95136c, inetSocketAddressH);
        if (!this.f95135b.d(c0Var)) {
            return c0Var;
        }
        this.f95142i.add(c0Var);
        return g();
    }
}