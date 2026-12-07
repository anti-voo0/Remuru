package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.streamingaead.h;
import com.google.crypto.tink.streamingaead.q;

/* JADX INFO: compiled from: PredefinedStreamingAeadParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f87633a = (h) TinkBugException.a(new s());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f87634b = (h) TinkBugException.a(new t());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f87635c = (h) TinkBugException.a(new u());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f87636d = (h) TinkBugException.a(new v());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f87637e = (q) TinkBugException.a(new w());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f87638f = (q) TinkBugException.a(new x());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final q f87639g = (q) TinkBugException.a(new y());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q f87640h = (q) TinkBugException.a(new z());

    private a0() {
    }

    public static q a() {
        q.b bVar = new q.b();
        bVar.e(16);
        bVar.c(16);
        bVar.d(q.c.f87719c);
        bVar.b(1048576);
        return bVar.a();
    }

    public static q b() {
        q.b bVar = new q.b();
        bVar.e(32);
        bVar.c(32);
        bVar.d(q.c.f87719c);
        bVar.b(4096);
        return bVar.a();
    }

    public static q c() {
        q.b bVar = new q.b();
        bVar.e(16);
        bVar.c(16);
        bVar.d(q.c.f87719c);
        bVar.b(4096);
        return bVar.a();
    }

    public static h d() {
        h.b bVar = new h.b();
        bVar.g(16);
        bVar.c(16);
        h.c cVar = h.c.f87676c;
        bVar.d(cVar);
        bVar.e(cVar);
        bVar.f(32);
        bVar.b(4096);
        return bVar.a();
    }

    public static h e() {
        h.b bVar = new h.b();
        bVar.g(16);
        bVar.c(16);
        h.c cVar = h.c.f87676c;
        bVar.d(cVar);
        bVar.e(cVar);
        bVar.f(32);
        bVar.b(1048576);
        return bVar.a();
    }

    public static q f() {
        q.b bVar = new q.b();
        bVar.e(32);
        bVar.c(32);
        bVar.d(q.c.f87719c);
        bVar.b(1048576);
        return bVar.a();
    }

    public static h g() {
        h.b bVar = new h.b();
        bVar.g(32);
        bVar.c(32);
        h.c cVar = h.c.f87676c;
        bVar.d(cVar);
        bVar.e(cVar);
        bVar.f(32);
        bVar.b(1048576);
        return bVar.a();
    }

    public static h h() {
        h.b bVar = new h.b();
        bVar.g(32);
        bVar.c(32);
        h.c cVar = h.c.f87676c;
        bVar.d(cVar);
        bVar.e(cVar);
        bVar.f(32);
        bVar.b(4096);
        return bVar.a();
    }
}