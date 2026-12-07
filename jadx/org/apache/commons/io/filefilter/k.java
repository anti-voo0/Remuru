package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: FileFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class k extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f116087a = new k();

    protected k() {
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        return file.isFile();
    }
}