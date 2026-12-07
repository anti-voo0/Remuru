package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: FalseFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class j implements n, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f116085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f116086b;

    static {
        j jVar = new j();
        f116085a = jVar;
        f116086b = jVar;
    }

    protected j() {
    }

    @Override // org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        return false;
    }

    @Override // org.apache.commons.io.filefilter.n, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return false;
    }
}