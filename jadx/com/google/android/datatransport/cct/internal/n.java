package com.google.android.datatransport.cct.internal;

import androidx.annotation.o0;
import java.util.List;
import m6.a;

/* JADX INFO: compiled from: BatchedLogRequest.java */
/* JADX INFO: loaded from: classes3.dex */
@m6.a
@r5.c
public abstract class n {
    @o0
    public static n a(@o0 List<u> list) {
        return new d(list);
    }

    @o0
    public static com.google.firebase.encoders.a b() {
        com.google.firebase.encoders.json.e eVar = new com.google.firebase.encoders.json.e();
        b.f77271b.a(eVar);
        eVar.l(true);
        return eVar.j();
    }

    @o0
    @a.InterfaceC1212a(name = "logRequest")
    public abstract List<u> c();
}