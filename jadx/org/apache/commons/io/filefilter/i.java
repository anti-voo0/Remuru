package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: EmptyFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class i extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f116083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f116084b;

    static {
        i iVar = new i();
        f116083a = iVar;
        f116084b = new q(iVar);
    }

    protected i() {
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        if (!file.isDirectory()) {
            return file.length() == 0;
        }
        File[] fileArrListFiles = file.listFiles();
        return fileArrListFiles == null || fileArrListFiles.length == 0;
    }
}