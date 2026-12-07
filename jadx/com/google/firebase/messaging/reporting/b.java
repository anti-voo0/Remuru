package com.google.firebase.messaging.reporting;

import com.google.firebase.encoders.proto.d;
import com.google.firebase.messaging.q0;
import java.io.IOException;
import java.io.OutputStream;
import m6.a;

/* JADX INFO: compiled from: MessagingClientEventExtension.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f90050b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.messaging.reporting.a f90051a;

    /* JADX INFO: compiled from: MessagingClientEventExtension.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.firebase.messaging.reporting.a f90052a = null;

        a() {
        }

        public b a() {
            return new b(this.f90052a);
        }

        public a b(com.google.firebase.messaging.reporting.a aVar) {
            this.f90052a = aVar;
            return this;
        }
    }

    b(com.google.firebase.messaging.reporting.a aVar) {
        this.f90051a = aVar;
    }

    public static b a() {
        return f90050b;
    }

    public static a d() {
        return new a();
    }

    @a.b
    public com.google.firebase.messaging.reporting.a b() {
        com.google.firebase.messaging.reporting.a aVar = this.f90051a;
        return aVar == null ? com.google.firebase.messaging.reporting.a.f() : aVar;
    }

    @d(tag = 1)
    @a.InterfaceC1212a(name = "messagingClientEvent")
    public com.google.firebase.messaging.reporting.a c() {
        return this.f90051a;
    }

    public byte[] e() {
        return q0.b(this);
    }

    public void f(OutputStream outputStream) throws IOException {
        q0.a(this, outputStream);
    }
}