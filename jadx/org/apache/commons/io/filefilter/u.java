package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: SizeFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class u extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f116102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f116103b;

    public u(long j10, boolean z10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("The size must be non-negative");
        }
        this.f116102a = j10;
        this.f116103b = z10;
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        boolean z10 = file.length() < this.f116102a;
        return this.f116103b ? !z10 : z10;
    }

    @Override // org.apache.commons.io.filefilter.a
    public String toString() {
        String str = this.f116103b ? ">=" : "<";
        StringBuilder sb2 = new StringBuilder();
        androidx.concurrent.futures.a.a(sb2, super.toString(), "(", str);
        return android.support.v4.media.session.b.a(sb2, this.f116102a, ")");
    }

    public u(long j10) {
        this(j10, true);
    }
}