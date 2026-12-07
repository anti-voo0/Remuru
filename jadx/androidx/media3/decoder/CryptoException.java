package androidx.media3.decoder;

import androidx.media3.common.util.h1;

/* JADX INFO: loaded from: classes3.dex */
@h1
public class CryptoException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50206a;

    public CryptoException(int i10, String str) {
        super(str);
        this.f50206a = i10;
    }
}