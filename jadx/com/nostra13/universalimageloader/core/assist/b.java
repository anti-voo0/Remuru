package com.nostra13.universalimageloader.core.assist;

/* JADX INFO: compiled from: FailReason.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f93114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f93115b;

    /* JADX INFO: compiled from: FailReason.java */
    public enum a {
        IO_ERROR,
        DECODING_ERROR,
        NETWORK_DENIED,
        OUT_OF_MEMORY,
        UNKNOWN
    }

    public b(a aVar, Throwable th) {
        this.f93114a = aVar;
        this.f93115b = th;
    }

    public Throwable a() {
        return this.f93115b;
    }

    public a b() {
        return this.f93114a;
    }
}