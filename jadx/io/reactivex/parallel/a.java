package io.reactivex.parallel;

/* JADX INFO: compiled from: ParallelFailureHandling.java */
/* JADX INFO: loaded from: classes7.dex */
public enum a implements qb.c<Long, Throwable, a> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    public a a(Long l10, Throwable th) {
        return this;
    }

    @Override // qb.c
    public a apply(Long l10, Throwable th) throws Exception {
        return this;
    }
}