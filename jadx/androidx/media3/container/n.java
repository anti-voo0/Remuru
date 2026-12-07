package androidx.media3.container;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.util.Arrays;

/* JADX INFO: compiled from: XmpData.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class n implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f49758a;

    public n(byte[] bArr) {
        this.f49758a = bArr;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f49758a, ((n) obj).f49758a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f49758a);
    }

    public String toString() {
        return "XMP: " + r1.L2(this.f49758a);
    }
}