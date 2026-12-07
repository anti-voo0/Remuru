package com.google.android.datatransport.runtime;

import com.google.firebase.encoders.proto.h;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: ProtoEncoderDoNotUse.java */
/* JADX INFO: loaded from: classes3.dex */
@m6.a
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.encoders.proto.h f77551a;

    static {
        h.a aVar = new h.a();
        b.f77406b.a(aVar);
        f77551a = aVar.d();
    }

    private o() {
    }

    public static void a(Object obj, OutputStream outputStream) throws IOException {
        f77551a.b(obj, outputStream);
    }

    public static byte[] b(Object obj) {
        return f77551a.c(obj);
    }

    public abstract com.google.android.datatransport.runtime.firebase.transport.a c();
}