package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: CanReadFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class d extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f116074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f116075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f116076c;

    static {
        d dVar = new d();
        f116074a = dVar;
        f116075b = new q(dVar);
        f116076c = new c(dVar, e.f116078b);
    }

    protected d() {
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        return file.canRead();
    }
}