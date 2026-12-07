package com.google.common.util.concurrent;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: OverflowAvoidingLockSupport.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.d
@o0
final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f84823a = 2147483647999999999L;

    private c2() {
    }

    static void a(@tb.a Object blocker, long nanos) {
        LockSupport.parkNanos(blocker, Math.min(nanos, f84823a));
    }
}