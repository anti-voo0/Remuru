package x5;

import com.google.crypto.tink.subtle.x;
import java.util.Arrays;
import y5.j;

/* JADX INFO: compiled from: Bytes.java */
/* JADX INFO: loaded from: classes5.dex */
@j
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f119657a;

    private a(final byte[] buf, final int start, final int len) {
        byte[] bArr = new byte[len];
        this.f119657a = bArr;
        System.arraycopy(buf, start, bArr, 0, len);
    }

    public static a a(final byte[] data) {
        if (data != null) {
            return b(data, 0, data.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    public static a b(byte[] data, int start, int len) {
        if (data == null) {
            throw new NullPointerException("data must be non-null");
        }
        if (start + len > data.length) {
            len = data.length - start;
        }
        return new a(data, start, len);
    }

    public int c() {
        return this.f119657a.length;
    }

    public byte[] d() {
        byte[] bArr = this.f119657a;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public boolean equals(Object o10) {
        if (o10 instanceof a) {
            return Arrays.equals(((a) o10).f119657a, this.f119657a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f119657a);
    }

    public String toString() {
        return "Bytes(" + x.b(this.f119657a) + ")";
    }
}