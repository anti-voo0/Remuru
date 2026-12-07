package org.apache.commons.io.filefilter;

import androidx.camera.camera2.internal.y4;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: FileFilterUtils.java */
/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n f116088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n f116089b;

    static {
        n nVar = h.f116081a;
        f116088a = new q(g(nVar, C("CVS")));
        f116089b = new q(g(nVar, C(".svn")));
    }

    public static n A(n nVar) {
        return nVar == null ? k.f116087a : new c(k.f116087a, nVar);
    }

    public static n B(n nVar) {
        return nVar == null ? f116089b : g(nVar, f116089b);
    }

    public static n C(String str) {
        return new p(str, (org.apache.commons.io.l) null);
    }

    public static n D(String str, org.apache.commons.io.l lVar) {
        return new p(str, lVar);
    }

    public static n E(n nVar) {
        return new q(nVar);
    }

    public static n F(n... nVarArr) {
        return new r(O(nVarArr));
    }

    @Deprecated
    public static n G(n nVar, n nVar2) {
        return new r(nVar, nVar2);
    }

    public static n H(String str) {
        return new s(str);
    }

    public static n I(String str, org.apache.commons.io.l lVar) {
        return new s(str, lVar);
    }

    public static n J(long j10) {
        return new u(j10, true);
    }

    public static n K(long j10, boolean z10) {
        return new u(j10, z10);
    }

    public static n L(long j10, long j11) {
        return new c(new u(j10, true), new u(j11 + 1, false));
    }

    public static n M(String str) {
        return new v(str);
    }

    public static n N(String str, org.apache.commons.io.l lVar) {
        return new v(str, lVar);
    }

    public static List<n> O(n... nVarArr) {
        if (nVarArr == null) {
            throw new IllegalArgumentException("The filters must not be null");
        }
        ArrayList arrayList = new ArrayList(nVarArr.length);
        for (int i10 = 0; i10 < nVarArr.length; i10++) {
            n nVar = nVarArr[i10];
            if (nVar == null) {
                throw new IllegalArgumentException(y4.a("The filter[", i10, "] is null"));
            }
            arrayList.add(nVar);
        }
        return arrayList;
    }

    public static n P() {
        return w.f116106a;
    }

    public static n a(long j10) {
        return new b(j10, true);
    }

    public static n b(long j10, boolean z10) {
        return new b(j10, z10);
    }

    public static n c(File file) {
        return new b(file, true);
    }

    public static n d(File file, boolean z10) {
        return new b(file, z10);
    }

    public static n e(Date date) {
        return new b(date, true);
    }

    public static n f(Date date, boolean z10) {
        return new b(date, z10);
    }

    public static n g(n... nVarArr) {
        return new c(O(nVarArr));
    }

    @Deprecated
    public static n h(n nVar, n nVar2) {
        return new c(nVar, nVar2);
    }

    public static n i(FileFilter fileFilter) {
        return new g(fileFilter);
    }

    public static n j(FilenameFilter filenameFilter) {
        return new g(filenameFilter);
    }

    public static n k() {
        return h.f116081a;
    }

    public static n l() {
        return j.f116085a;
    }

    public static n m() {
        return k.f116087a;
    }

    private static <T extends Collection<File>> T n(n nVar, Iterable<File> iterable, T t10) {
        if (nVar == null) {
            throw new IllegalArgumentException("file filter is null");
        }
        if (iterable != null) {
            for (File file : iterable) {
                if (file == null) {
                    throw new IllegalArgumentException("file collection contains null");
                }
                if (nVar.accept(file)) {
                    t10.add(file);
                }
            }
        }
        return t10;
    }

    public static File[] o(n nVar, Iterable<File> iterable) {
        List<File> listQ = q(nVar, iterable);
        return (File[]) listQ.toArray(new File[listQ.size()]);
    }

    public static File[] p(n nVar, File... fileArr) {
        if (nVar == null) {
            throw new IllegalArgumentException("file filter is null");
        }
        if (fileArr == null) {
            return new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArr) {
            if (file == null) {
                throw new IllegalArgumentException("file array contains null");
            }
            if (nVar.accept(file)) {
                arrayList.add(file);
            }
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }

    public static List<File> q(n nVar, Iterable<File> iterable) {
        ArrayList arrayList = new ArrayList();
        n(nVar, iterable, arrayList);
        return arrayList;
    }

    public static List<File> r(n nVar, File... fileArr) {
        return Arrays.asList(p(nVar, fileArr));
    }

    public static Set<File> s(n nVar, Iterable<File> iterable) {
        HashSet hashSet = new HashSet();
        n(nVar, iterable, hashSet);
        return hashSet;
    }

    public static Set<File> t(n nVar, File... fileArr) {
        return new HashSet(Arrays.asList(p(nVar, fileArr)));
    }

    public static n u(String str) {
        return new o(str);
    }

    public static n v(String str, long j10) {
        return new o(str, j10);
    }

    public static n w(byte[] bArr) {
        return new o(bArr);
    }

    public static n x(byte[] bArr, long j10) {
        return new o(bArr, j10);
    }

    public static n y(n nVar) {
        return nVar == null ? f116088a : g(nVar, f116088a);
    }

    public static n z(n nVar) {
        return nVar == null ? h.f116081a : new c(h.f116081a, nVar);
    }
}