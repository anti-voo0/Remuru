package com.google.firebase.heartbeatinfo;

/* JADX INFO: compiled from: SdkHeartBeatResult.java */
/* JADX INFO: loaded from: classes5.dex */
@r5.c
public abstract class n implements Comparable<n> {
    public static n b(String str, long j10) {
        return new b(str, j10);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(n nVar) {
        return c() < nVar.c() ? -1 : 1;
    }

    public abstract long c();

    public abstract String d();
}