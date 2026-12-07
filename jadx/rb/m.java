package rb;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ScalarCallable.java */
/* JADX INFO: loaded from: classes7.dex */
public interface m<T> extends Callable<T> {
    @Override // java.util.concurrent.Callable
    T call();
}