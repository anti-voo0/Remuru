package org.jsoup.helper;

import java.net.Authenticator;
import java.net.PasswordAuthentication;
import org.jsoup.helper.e;

/* JADX INFO: compiled from: AuthenticationHandler.java */
/* JADX INFO: loaded from: classes7.dex */
class a extends Authenticator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f116718c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static InterfaceC1281a f116719d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f116720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f116721b = 0;

    /* JADX INFO: renamed from: org.jsoup.helper.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AuthenticationHandler.java */
    interface InterfaceC1281a {
        a a(a aVar);

        void b(e eVar, Object obj);

        void remove();
    }

    /* JADX INFO: compiled from: AuthenticationHandler.java */
    static class b implements InterfaceC1281a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static ThreadLocal<a> f116722a = new ThreadLocal<>();

        static {
            Authenticator.setDefault(new a());
        }

        b() {
        }

        @Override // org.jsoup.helper.a.InterfaceC1281a
        public a a(a aVar) {
            return f116722a.get();
        }

        @Override // org.jsoup.helper.a.InterfaceC1281a
        public void b(e eVar, Object obj) {
            f116722a.set(new a(eVar));
        }

        @Override // org.jsoup.helper.a.InterfaceC1281a
        public void remove() {
            f116722a.remove();
        }
    }

    static {
        try {
            f116719d = (InterfaceC1281a) Class.forName("org.jsoup.helper.RequestAuthHandler").getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused) {
            f116719d = new b();
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    a() {
    }

    @Override // java.net.Authenticator
    public final PasswordAuthentication getPasswordAuthentication() {
        a aVarA = f116719d.a(this);
        if (aVarA == null) {
            return null;
        }
        int i10 = aVarA.f116721b + 1;
        aVarA.f116721b = i10;
        if (i10 > 3 || aVarA.f116720a == null) {
            return null;
        }
        return aVarA.f116720a.a(new e.a(getRequestingURL(), getRequestorType(), getRequestingPrompt()));
    }

    a(e eVar) {
        this.f116720a = eVar;
    }
}