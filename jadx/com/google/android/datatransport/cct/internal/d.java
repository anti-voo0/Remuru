package com.google.android.datatransport.cct.internal;

import androidx.annotation.o0;
import java.util.List;
import m6.a;

/* JADX INFO: compiled from: AutoValue_BatchedLogRequest.java */
/* JADX INFO: loaded from: classes3.dex */
final class d extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<u> f77345a;

    d(List<u> list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f77345a = list;
    }

    @Override // com.google.android.datatransport.cct.internal.n
    @o0
    @a.InterfaceC1212a(name = "logRequest")
    public List<u> c() {
        return this.f77345a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            return this.f77345a.equals(((n) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f77345a.hashCode() ^ 1000003;
    }

    public String toString() {
        return androidx.camera.camera2.internal.d.a(new StringBuilder("BatchedLogRequest{logRequests="), this.f77345a, "}");
    }
}