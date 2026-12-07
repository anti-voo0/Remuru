package androidx.core.os;

import java.lang.Throwable;

/* JADX INFO: compiled from: OutcomeReceiverCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public interface u<R, E extends Throwable> {
    default void onError(E e10) {
    }

    void onResult(R r10);
}