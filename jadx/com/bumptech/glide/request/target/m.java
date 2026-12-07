package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: PreloadTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m<Z> extends e<Z> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f76071e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Handler f76072f = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.k f76073d;

    /* JADX INFO: compiled from: PreloadTarget.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((m) message.obj).a();
            return true;
        }
    }

    private m(com.bumptech.glide.k kVar, int i10, int i11) {
        super(i10, i11);
        this.f76073d = kVar;
    }

    public static <Z> m<Z> b(com.bumptech.glide.k kVar, int i10, int i11) {
        return new m<>(kVar, i10, i11);
    }

    void a() {
        this.f76073d.q(this);
    }

    @Override // com.bumptech.glide.request.target.p
    public void onLoadCleared(@q0 Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.p
    public void onResourceReady(@o0 Z z10, @q0 com.bumptech.glide.request.transition.f<? super Z> fVar) {
        f76072f.obtainMessage(1, this).sendToTarget();
    }
}