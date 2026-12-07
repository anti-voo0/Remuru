package com.android.volley.toolbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: ByteArrayPool.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Comparator<byte[]> f72676e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<byte[]> f72677a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<byte[]> f72678b = new ArrayList(64);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f72679c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f72680d;

    /* JADX INFO: compiled from: ByteArrayPool.java */
    class a implements Comparator<byte[]> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public h(int i10) {
        this.f72680d = i10;
    }

    private synchronized void c() {
        while (this.f72679c > this.f72680d) {
            byte[] bArrRemove = this.f72677a.remove(0);
            this.f72678b.remove(bArrRemove);
            this.f72679c -= bArrRemove.length;
        }
    }

    public synchronized byte[] a(int i10) {
        for (int i11 = 0; i11 < this.f72678b.size(); i11++) {
            byte[] bArr = this.f72678b.get(i11);
            if (bArr.length >= i10) {
                this.f72679c -= bArr.length;
                this.f72678b.remove(i11);
                this.f72677a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i10];
    }

    public synchronized void b(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f72680d) {
                this.f72677a.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f72678b, bArr, f72676e);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f72678b.add(iBinarySearch, bArr);
                this.f72679c += bArr.length;
                c();
            }
        }
    }
}