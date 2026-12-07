package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: compiled from: AgeFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f116071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f116072b;

    public b(long j10, boolean z10) {
        this.f116072b = z10;
        this.f116071a = j10;
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        boolean zO = org.apache.commons.io.i.O(file, this.f116071a);
        return this.f116072b ? !zO : zO;
    }

    @Override // org.apache.commons.io.filefilter.a
    public String toString() {
        String str = this.f116072b ? "<=" : ">";
        StringBuilder sb2 = new StringBuilder();
        androidx.concurrent.futures.a.a(sb2, super.toString(), "(", str);
        return android.support.v4.media.session.b.a(sb2, this.f116071a, ")");
    }

    public b(long j10) {
        this(j10, true);
    }

    public b(Date date) {
        this(date, true);
    }

    public b(Date date, boolean z10) {
        this(date.getTime(), z10);
    }

    public b(File file) {
        this(file, true);
    }

    public b(File file, boolean z10) {
        this(file.lastModified(), z10);
    }
}