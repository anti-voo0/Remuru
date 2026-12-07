package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: DirectoryFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class h extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f116081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f116082b;

    static {
        h hVar = new h();
        f116081a = hVar;
        f116082b = hVar;
    }

    protected h() {
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        return file.isDirectory();
    }
}