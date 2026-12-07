package com.google.android.datatransport.runtime.firebase.transport;

import com.google.android.datatransport.runtime.o;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m6.a;

/* JADX INFO: compiled from: ClientMetrics.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f77500e = new C0816a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f77501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f77502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f77503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f77504d;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.firebase.transport.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClientMetrics.java */
    public static final class C0816a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f77505a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<d> f77506b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f77507c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f77508d = "";

        C0816a() {
        }

        public C0816a a(d dVar) {
            this.f77506b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f77505a, Collections.unmodifiableList(this.f77506b), this.f77507c, this.f77508d);
        }

        public C0816a c(String str) {
            this.f77508d = str;
            return this;
        }

        public C0816a d(b bVar) {
            this.f77507c = bVar;
            return this;
        }

        public C0816a e(List<d> list) {
            this.f77506b = list;
            return this;
        }

        public C0816a f(f fVar) {
            this.f77505a = fVar;
            return this;
        }
    }

    a(f fVar, List<d> list, b bVar, String str) {
        this.f77501a = fVar;
        this.f77502b = list;
        this.f77503c = bVar;
        this.f77504d = str;
    }

    public static a b() {
        return f77500e;
    }

    public static C0816a h() {
        return new C0816a();
    }

    @com.google.firebase.encoders.proto.d(tag = 4)
    public String a() {
        return this.f77504d;
    }

    @a.b
    public b c() {
        b bVar = this.f77503c;
        return bVar == null ? b.a() : bVar;
    }

    @com.google.firebase.encoders.proto.d(tag = 3)
    @a.InterfaceC1212a(name = "globalMetrics")
    public b d() {
        return this.f77503c;
    }

    @com.google.firebase.encoders.proto.d(tag = 2)
    @a.InterfaceC1212a(name = "logSourceMetrics")
    public List<d> e() {
        return this.f77502b;
    }

    @a.b
    public f f() {
        f fVar = this.f77501a;
        return fVar == null ? f.a() : fVar;
    }

    @com.google.firebase.encoders.proto.d(tag = 1)
    @a.InterfaceC1212a(name = "window")
    public f g() {
        return this.f77501a;
    }

    public byte[] i() {
        return o.b(this);
    }

    public void j(OutputStream outputStream) throws IOException {
        o.a(this, outputStream);
    }
}