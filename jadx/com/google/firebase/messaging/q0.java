package com.google.firebase.messaging;

import com.google.firebase.encoders.proto.h;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: ProtoEncoderDoNotUse.java */
/* JADX INFO: loaded from: classes5.dex */
@m6.a
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.encoders.proto.h f90007a;

    static {
        h.a aVar = new h.a();
        a.f89692b.a(aVar);
        f90007a = aVar.d();
    }

    private q0() {
    }

    public static void a(Object obj, OutputStream outputStream) throws IOException {
        f90007a.b(obj, outputStream);
    }

    public static byte[] b(Object obj) {
        return f90007a.c(obj);
    }

    public abstract com.google.firebase.messaging.reporting.b c();
}