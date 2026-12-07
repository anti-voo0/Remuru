package org.apache.commons.io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: SizeFileComparator.java */
/* JADX INFO: loaded from: classes7.dex */
public class j extends a implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator<File> f116057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Comparator<File> f116058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Comparator<File> f116059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Comparator<File> f116060e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f116061a;

    static {
        j jVar = new j();
        f116057b = jVar;
        f116058c = new i(jVar);
        j jVar2 = new j(true);
        f116059d = jVar2;
        f116060e = new i(jVar2);
    }

    public j() {
        this.f116061a = false;
    }

    @Override // org.apache.commons.io.comparator.a
    public List a(List list) {
        if (list != null) {
            Collections.sort(list, this);
        }
        return list;
    }

    @Override // org.apache.commons.io.comparator.a
    public File[] d(File[] fileArr) {
        if (fileArr != null) {
            Arrays.sort(fileArr, this);
        }
        return fileArr;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        long jW0 = (file.isDirectory() ? (this.f116061a && file.exists()) ? org.apache.commons.io.i.w0(file) : 0L : file.length()) - (file2.isDirectory() ? (this.f116061a && file2.exists()) ? org.apache.commons.io.i.w0(file2) : 0L : file2.length());
        if (jW0 < 0) {
            return -1;
        }
        return jW0 > 0 ? 1 : 0;
    }

    @Override // org.apache.commons.io.comparator.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[sumDirectoryContents=");
        return androidx.appcompat.app.h.a(sb2, this.f116061a, "]");
    }

    public j(boolean z10) {
        this.f116061a = z10;
    }
}