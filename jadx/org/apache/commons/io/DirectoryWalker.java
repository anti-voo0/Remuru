package org.apache.commons.io;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collection;
import org.apache.commons.io.filefilter.w;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DirectoryWalker<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileFilter f116003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f116004b;

    public static class CancelException extends IOException {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f116005c = 1347339620135041008L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f116006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f116007b;

        public CancelException(File file, int i10) {
            this("Operation Cancelled", file, i10);
        }

        public int a() {
            return this.f116007b;
        }

        public File b() {
            return this.f116006a;
        }

        public CancelException(String str, File file, int i10) {
            super(str);
            this.f116006a = file;
            this.f116007b = i10;
        }
    }

    protected DirectoryWalker() {
        this(null, -1);
    }

    private void l(File file, int i10, Collection<T> collection) throws IOException {
        int i11 = i10 + 1;
        int i12 = this.f116004b;
        if (i12 < 0 || i11 <= i12) {
            FileFilter fileFilter = this.f116003a;
            File[] fileArrB = b(file, i10, fileFilter == null ? file.listFiles() : file.listFiles(fileFilter));
            if (fileArrB == null) {
                return;
            }
            for (File file2 : fileArrB) {
                if (file2.isDirectory()) {
                    l(file2, i11, collection);
                }
            }
        }
    }

    protected final void a(File file, int i10, Collection<T> collection) throws IOException {
    }

    protected File[] b(File file, int i10, File[] fileArr) throws IOException {
        return fileArr;
    }

    protected void c(File file, Collection<T> collection, CancelException cancelException) throws IOException {
        throw cancelException;
    }

    protected boolean d(File file, int i10, Collection<T> collection) throws IOException {
        return true;
    }

    protected void e(File file, int i10, Collection<T> collection) throws IOException {
    }

    protected void f(File file, int i10, Collection<T> collection) throws IOException {
    }

    protected void g(Collection<T> collection) throws IOException {
    }

    protected void h(File file, int i10, Collection<T> collection) throws IOException {
    }

    protected boolean i(File file, int i10, Collection<T> collection) throws IOException {
        return false;
    }

    protected void j(File file, int i10, Collection<T> collection) throws IOException {
    }

    protected void k(File file, Collection<T> collection) throws IOException {
    }

    protected final void m(File file, Collection<T> collection) throws IOException {
        if (file == null) {
            throw new NullPointerException("Start Directory is null");
        }
        try {
            l(file, 0, collection);
        } catch (CancelException e10) {
            c(file, collection, e10);
            throw null;
        }
    }

    protected DirectoryWalker(FileFilter fileFilter, int i10) {
        this.f116003a = fileFilter;
        this.f116004b = i10;
    }

    protected DirectoryWalker(org.apache.commons.io.filefilter.n nVar, org.apache.commons.io.filefilter.n nVar2, int i10) {
        if (nVar == null && nVar2 == null) {
            this.f116003a = null;
        } else {
            this.f116003a = org.apache.commons.io.filefilter.l.F(org.apache.commons.io.filefilter.l.z(nVar == null ? w.f116106a : nVar), org.apache.commons.io.filefilter.l.A(nVar2 == null ? w.f116106a : nVar2));
        }
        this.f116004b = i10;
    }
}