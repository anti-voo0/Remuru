package org.apache.commons.io.monitor;

import java.io.File;
import java.io.FileFilter;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.io.comparator.g;
import org.apache.commons.io.i;
import org.apache.commons.io.l;

/* JADX INFO: compiled from: FileAlterationObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public class d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f116273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f116274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FileFilter f116275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator<File> f116276d;

    public d(String str) {
        this(new File(str), (FileFilter) null, (l) null);
    }

    private void c(e eVar, e[] eVarArr, File[] fileArr) {
        e[] eVarArr2 = fileArr.length > 0 ? new e[fileArr.length] : e.f116277i;
        int i10 = 0;
        for (e eVar2 : eVarArr) {
            while (i10 < fileArr.length && this.f116276d.compare(eVar2.b(), fileArr[i10]) > 0) {
                e eVarD = d(eVar, fileArr[i10]);
                eVarArr2[i10] = eVarD;
                f(eVarD);
                i10++;
            }
            if (i10 >= fileArr.length || this.f116276d.compare(eVar2.b(), fileArr[i10]) != 0) {
                c(eVar2, eVar2.a(), i.f116137p);
                g(eVar2);
            } else {
                h(eVar2, fileArr[i10]);
                c(eVar2, eVar2.a(), m(fileArr[i10]));
                eVarArr2[i10] = eVar2;
                i10++;
            }
        }
        while (i10 < fileArr.length) {
            e eVarD2 = d(eVar, fileArr[i10]);
            eVarArr2[i10] = eVarD2;
            f(eVarD2);
            i10++;
        }
        eVar.l(eVarArr2);
    }

    private e d(e eVar, File file) {
        e eVarJ = eVar.j(file);
        eVarJ.k(file);
        File[] fileArrM = m(file);
        e[] eVarArr = fileArrM.length > 0 ? new e[fileArrM.length] : e.f116277i;
        for (int i10 = 0; i10 < fileArrM.length; i10++) {
            eVarArr[i10] = d(eVarJ, fileArrM[i10]);
        }
        eVarJ.l(eVarArr);
        return eVarJ;
    }

    private void f(e eVar) {
        for (a aVar : this.f116273a) {
            if (eVar.h()) {
                aVar.getClass();
            } else {
                aVar.getClass();
            }
        }
        for (e eVar2 : eVar.a()) {
            f(eVar2);
        }
    }

    private void g(e eVar) {
        for (a aVar : this.f116273a) {
            if (eVar.h()) {
                aVar.getClass();
            } else {
                aVar.getClass();
            }
        }
    }

    private void h(e eVar, File file) {
        if (eVar.k(file)) {
            for (a aVar : this.f116273a) {
                if (eVar.h()) {
                    aVar.getClass();
                } else {
                    aVar.getClass();
                }
            }
        }
    }

    private File[] m(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory()) {
            FileFilter fileFilter = this.f116275c;
            fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        } else {
            fileArrListFiles = null;
        }
        if (fileArrListFiles == null) {
            fileArrListFiles = i.f116137p;
        }
        Comparator<File> comparator = this.f116276d;
        if (comparator != null && fileArrListFiles.length > 1) {
            Arrays.sort(fileArrListFiles, comparator);
        }
        return fileArrListFiles;
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.f116273a.add(aVar);
        }
    }

    public void b() {
        Iterator<a> it = this.f116273a.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        File fileB = this.f116274b.b();
        if (fileB.exists()) {
            e eVar = this.f116274b;
            c(eVar, eVar.a(), m(fileB));
        } else if (this.f116274b.i()) {
            e eVar2 = this.f116274b;
            c(eVar2, eVar2.a(), i.f116137p);
        }
        Iterator<a> it2 = this.f116273a.iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
        }
    }

    public void e() throws Exception {
    }

    public File i() {
        return this.f116274b.b();
    }

    public FileFilter j() {
        return this.f116275c;
    }

    public Iterable<a> k() {
        return this.f116273a;
    }

    public void l() throws Exception {
        e eVar = this.f116274b;
        eVar.k(eVar.b());
        File[] fileArrM = m(this.f116274b.b());
        e[] eVarArr = fileArrM.length > 0 ? new e[fileArrM.length] : e.f116277i;
        for (int i10 = 0; i10 < fileArrM.length; i10++) {
            eVarArr[i10] = d(this.f116274b, fileArrM[i10]);
        }
        this.f116274b.l(eVarArr);
    }

    public void n(a aVar) {
        if (aVar != null) {
            while (this.f116273a.remove(aVar)) {
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("[file='");
        sb2.append(i().getPath());
        sb2.append('\'');
        if (this.f116275c != null) {
            sb2.append(", ");
            sb2.append(this.f116275c.toString());
        }
        sb2.append(", listeners=");
        sb2.append(this.f116273a.size());
        sb2.append("]");
        return sb2.toString();
    }

    public d(String str, FileFilter fileFilter) {
        this(new File(str), fileFilter, (l) null);
    }

    public d(String str, FileFilter fileFilter, l lVar) {
        this(new File(str), fileFilter, lVar);
    }

    public d(File file) {
        this(file, (FileFilter) null, (l) null);
    }

    public d(File file, FileFilter fileFilter) {
        this(file, fileFilter, (l) null);
    }

    public d(File file, FileFilter fileFilter, l lVar) {
        this(new e(null, file), fileFilter, lVar);
    }

    protected d(e eVar, FileFilter fileFilter, l lVar) {
        this.f116273a = new CopyOnWriteArrayList();
        if (eVar != null) {
            if (eVar.b() != null) {
                this.f116274b = eVar;
                this.f116275c = fileFilter;
                if (lVar != null && !lVar.equals(l.f116253e)) {
                    if (lVar.equals(l.f116252d)) {
                        this.f116276d = g.f116044d;
                        return;
                    } else {
                        this.f116276d = g.f116042b;
                        return;
                    }
                }
                this.f116276d = g.f116046f;
                return;
            }
            throw new IllegalArgumentException("Root directory is missing");
        }
        throw new IllegalArgumentException("Root entry is missing");
    }
}