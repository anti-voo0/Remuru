package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.io.Serializable;

/* JADX INFO: compiled from: DelegateFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class g extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FilenameFilter f116079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileFilter f116080b;

    public g(FileFilter fileFilter) {
        if (fileFilter == null) {
            throw new IllegalArgumentException("The FileFilter must not be null");
        }
        this.f116080b = fileFilter;
        this.f116079a = null;
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        FileFilter fileFilter = this.f116080b;
        return fileFilter != null ? fileFilter.accept(file) : super.accept(file);
    }

    @Override // org.apache.commons.io.filefilter.a
    public String toString() {
        Object obj = this.f116080b;
        if (obj == null) {
            obj = this.f116079a;
        }
        return androidx.fragment.app.c.a(new StringBuilder(), super.toString(), "(", obj.toString(), ")");
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        FilenameFilter filenameFilter = this.f116079a;
        if (filenameFilter != null) {
            return filenameFilter.accept(file, str);
        }
        return super.accept(file, str);
    }

    public g(FilenameFilter filenameFilter) {
        if (filenameFilter != null) {
            this.f116079a = filenameFilter;
            this.f116080b = null;
            return;
        }
        throw new IllegalArgumentException("The FilenameFilter must not be null");
    }
}