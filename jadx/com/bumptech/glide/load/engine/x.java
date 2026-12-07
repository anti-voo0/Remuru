package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: ResourceRecycler.java */
/* JADX INFO: loaded from: classes3.dex */
class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f75477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f75478b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: ResourceRecycler.java */
    private static final class a implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f75479a = 1;

        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((u) message.obj).a();
            return true;
        }
    }

    x() {
    }

    synchronized void a(u<?> uVar, boolean z10) {
        try {
            if (this.f75477a || z10) {
                this.f75478b.obtainMessage(1, uVar).sendToTarget();
            } else {
                this.f75477a = true;
                uVar.a();
                this.f75477a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}