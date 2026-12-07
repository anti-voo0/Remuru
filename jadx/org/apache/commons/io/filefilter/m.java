package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: HiddenFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class m extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f116090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f116091b;

    static {
        m mVar = new m();
        f116090a = mVar;
        f116091b = new q(mVar);
    }

    protected m() {
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        return file.isHidden();
    }
}