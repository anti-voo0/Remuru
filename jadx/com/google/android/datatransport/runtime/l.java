package com.google.android.datatransport.runtime;

import android.annotation.SuppressLint;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: ExecutionModule.java */
/* JADX INFO: loaded from: classes3.dex */
@f5.e
abstract class l {
    l() {
    }

    @SuppressLint({"ThreadPoolCreation"})
    @f5.f
    @wb.f
    static Executor a() {
        return new q(Executors.newSingleThreadExecutor());
    }
}