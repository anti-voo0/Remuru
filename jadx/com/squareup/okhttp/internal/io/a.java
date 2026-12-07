package com.squareup.okhttp.internal.io;

import androidx.core.content.h;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.a1;
import okio.c1;
import okio.m0;

/* JADX INFO: compiled from: FileSystem.java */
/* JADX INFO: loaded from: classes7.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f95157a = new C1037a();

    /* JADX INFO: renamed from: com.squareup.okhttp.internal.io.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FileSystem.java */
    static class C1037a implements a {
        C1037a() {
        }

        @Override // com.squareup.okhttp.internal.io.a
        public void a(File file) throws IOException {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException(h.a("not a readable directory: ", file));
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    a(file2);
                }
                if (!file2.delete()) {
                    throw new IOException(h.a("failed to delete ", file2));
                }
            }
        }

        @Override // com.squareup.okhttp.internal.io.a
        public void b(File file, File file2) throws IOException {
            c(file2);
            if (file.renameTo(file2)) {
                return;
            }
            throw new IOException("failed to rename " + file + " to " + file2);
        }

        @Override // com.squareup.okhttp.internal.io.a
        public void c(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException(h.a("failed to delete ", file));
            }
        }

        @Override // com.squareup.okhttp.internal.io.a
        public boolean d(File file) throws IOException {
            return file.exists();
        }

        @Override // com.squareup.okhttp.internal.io.a
        public a1 e(File file) throws FileNotFoundException {
            try {
                return m0.a(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return m0.a(file);
            }
        }

        @Override // com.squareup.okhttp.internal.io.a
        public long f(File file) {
            return file.length();
        }

        @Override // com.squareup.okhttp.internal.io.a
        public c1 g(File file) throws FileNotFoundException {
            return m0.t(file);
        }

        @Override // com.squareup.okhttp.internal.io.a
        public a1 h(File file) throws FileNotFoundException {
            try {
                return m0.n(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return m0.n(file);
            }
        }
    }

    void a(File file) throws IOException;

    void b(File file, File file2) throws IOException;

    void c(File file) throws IOException;

    boolean d(File file) throws IOException;

    a1 e(File file) throws FileNotFoundException;

    long f(File file);

    c1 g(File file) throws FileNotFoundException;

    a1 h(File file) throws FileNotFoundException;
}