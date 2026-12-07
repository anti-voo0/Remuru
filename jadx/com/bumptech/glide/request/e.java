package com.bumptech.glide.request;

/* JADX INFO: compiled from: RequestCoordinator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface e {

    /* JADX INFO: compiled from: RequestCoordinator.java */
    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        a(boolean z10) {
            this.isComplete = z10;
        }

        boolean a() {
            return this.isComplete;
        }
    }

    boolean a();

    void c(d dVar);

    boolean d(d dVar);

    boolean e(d dVar);

    e getRoot();

    void h(d dVar);

    boolean j(d dVar);
}