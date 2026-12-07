package org.apache.commons.io;

import java.io.Serializable;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: ByteOrderMark.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f116012c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f116013d = new a("UTF-8", 239, w.f117746v3, w.f117766z3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f116014e = new a("UTF-16BE", 254, 255);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f116015f = new a("UTF-16LE", 255, 254);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f116016g = new a("UTF-32BE", 0, 0, 254, 255);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f116017h = new a("UTF-32LE", 255, 254, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f116018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f116019b;

    public a(String str, int... iArr) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("No charsetName specified");
        }
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("No bytes specified");
        }
        this.f116018a = str;
        int[] iArr2 = new int[iArr.length];
        this.f116019b = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
    }

    public int a(int i10) {
        return this.f116019b[i10];
    }

    public byte[] b() {
        byte[] bArr = new byte[this.f116019b.length];
        int i10 = 0;
        while (true) {
            int[] iArr = this.f116019b;
            if (i10 >= iArr.length) {
                return bArr;
            }
            bArr[i10] = (byte) iArr[i10];
            i10++;
        }
    }

    public String c() {
        return this.f116018a;
    }

    public int d() {
        return this.f116019b.length;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f116019b.length != aVar.d()) {
            return false;
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f116019b;
            if (i10 >= iArr.length) {
                return true;
            }
            if (iArr[i10] != aVar.a(i10)) {
                return false;
            }
            i10++;
        }
    }

    public int hashCode() {
        int iHashCode = getClass().hashCode();
        for (int i10 : this.f116019b) {
            iHashCode += i10;
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        sb2.append(this.f116018a);
        sb2.append(": ");
        for (int i10 = 0; i10 < this.f116019b.length; i10++) {
            if (i10 > 0) {
                sb2.append(",");
            }
            sb2.append("0x");
            sb2.append(Integer.toHexString(this.f116019b[i10] & 255).toUpperCase());
        }
        sb2.append(']');
        return sb2.toString();
    }
}