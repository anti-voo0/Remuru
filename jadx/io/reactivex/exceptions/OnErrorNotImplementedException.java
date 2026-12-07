package io.reactivex.exceptions;

import pb.f;

/* JADX INFO: loaded from: classes7.dex */
public final class OnErrorNotImplementedException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f98604a = -6298857009889503852L;

    public OnErrorNotImplementedException(String str, @f Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }

    public OnErrorNotImplementedException(@f Throwable th) {
        this("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + th, th);
    }
}