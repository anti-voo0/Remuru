package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: AndFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class c extends a implements f, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n> f116073a;

    public c() {
        this.f116073a = new ArrayList();
    }

    @Override // org.apache.commons.io.filefilter.f
    public void a(n nVar) {
        this.f116073a.add(nVar);
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        if (this.f116073a.isEmpty()) {
            return false;
        }
        Iterator<n> it = this.f116073a.iterator();
        while (it.hasNext()) {
            if (!it.next().accept(file)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.commons.io.filefilter.f
    public boolean b(n nVar) {
        return this.f116073a.remove(nVar);
    }

    @Override // org.apache.commons.io.filefilter.f
    public void c(List<n> list) {
        this.f116073a.clear();
        this.f116073a.addAll(list);
    }

    @Override // org.apache.commons.io.filefilter.f
    public List<n> d() {
        return Collections.unmodifiableList(this.f116073a);
    }

    @Override // org.apache.commons.io.filefilter.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("(");
        if (this.f116073a != null) {
            for (int i10 = 0; i10 < this.f116073a.size(); i10++) {
                if (i10 > 0) {
                    sb2.append(",");
                }
                n nVar = this.f116073a.get(i10);
                sb2.append(nVar == null ? "null" : nVar.toString());
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    public c(List<n> list) {
        if (list == null) {
            this.f116073a = new ArrayList();
        } else {
            this.f116073a = new ArrayList(list);
        }
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        if (this.f116073a.isEmpty()) {
            return false;
        }
        Iterator<n> it = this.f116073a.iterator();
        while (it.hasNext()) {
            if (!it.next().accept(file, str)) {
                return false;
            }
        }
        return true;
    }

    public c(n nVar, n nVar2) {
        if (nVar != null && nVar2 != null) {
            this.f116073a = new ArrayList(2);
            a(nVar);
            a(nVar2);
            return;
        }
        throw new IllegalArgumentException("The filters must not be null");
    }
}