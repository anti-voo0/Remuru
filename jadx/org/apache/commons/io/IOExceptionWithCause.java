package org.apache.commons.io;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class IOExceptionWithCause extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f116009a = 1;

    public IOExceptionWithCause(String str, Throwable th) {
        super(str);
        initCause(th);
    }

    public IOExceptionWithCause(Throwable th) {
        super(th == null ? null : th.toString());
        initCause(th);
    }
}