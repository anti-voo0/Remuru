package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DirectExecutor.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
enum m0 implements Executor {
    INSTANCE;

    private static /* synthetic */ m0[] a() {
        return new m0[]{INSTANCE};
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        command.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }
}