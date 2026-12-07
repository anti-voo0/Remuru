package com.google.crypto.tink.internal;

/* JADX INFO: compiled from: MonitoringClient.java */
/* JADX INFO: loaded from: classes5.dex */
@u5.a
public interface v {

    /* JADX INFO: compiled from: MonitoringClient.java */
    public interface a {
        void a();

        void b(int keyId, long numBytesAsInput);
    }

    a a(q keysetInfo, u annotations, String primitive, String api);
}