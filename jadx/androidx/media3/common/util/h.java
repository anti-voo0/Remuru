package androidx.media3.common.util;

import android.graphics.Bitmap;
import android.net.Uri;

/* JADX INFO: compiled from: BitmapLoader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface h {
    com.google.common.util.concurrent.t1<Bitmap> a(byte[] bArr);

    boolean b(String str);

    @androidx.annotation.q0
    default com.google.common.util.concurrent.t1<Bitmap> c(androidx.media3.common.f1 f1Var) {
        byte[] bArr = f1Var.f47942k;
        if (bArr != null) {
            return a(bArr);
        }
        Uri uri = f1Var.f47945n;
        if (uri != null) {
            return d(uri);
        }
        return null;
    }

    com.google.common.util.concurrent.t1<Bitmap> d(Uri uri);
}