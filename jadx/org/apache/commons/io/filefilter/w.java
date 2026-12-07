package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: TrueFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class w implements n, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f116106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f116107b;

    static {
        w wVar = new w();
        f116106a = wVar;
        f116107b = wVar;
    }

    protected w() {
    }

    @Override // org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        return true;
    }

    @Override // org.apache.commons.io.filefilter.n, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return true;
    }
}