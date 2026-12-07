package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: CanWriteFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class e extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f116077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f116078b;

    static {
        e eVar = new e();
        f116077a = eVar;
        f116078b = new q(eVar);
    }

    protected e() {
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        return file.canWrite();
    }
}