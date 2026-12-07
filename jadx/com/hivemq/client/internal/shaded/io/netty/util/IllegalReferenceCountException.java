package com.hivemq.client.internal.shaded.io.netty.util;

import android.support.v4.media.a;
import androidx.camera.camera2.internal.o3;

/* JADX INFO: loaded from: classes5.dex */
public class IllegalReferenceCountException extends IllegalStateException {
    private static final long serialVersionUID = -2507492394288153468L;

    public IllegalReferenceCountException() {
    }

    public IllegalReferenceCountException(int i10) {
        this(a.a("refCnt: ", i10));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalReferenceCountException(int i10, int i11) {
        String strA;
        StringBuilder sbA = o3.a("refCnt: ", i10, ", ");
        if (i11 > 0) {
            strA = a.a("increment: ", i11);
        } else {
            strA = "decrement: " + (-i11);
        }
        sbA.append(strA);
        this(sbA.toString());
    }

    public IllegalReferenceCountException(String str) {
        super(str);
    }

    public IllegalReferenceCountException(String str, Throwable th) {
        super(str, th);
    }

    public IllegalReferenceCountException(Throwable th) {
        super(th);
    }
}