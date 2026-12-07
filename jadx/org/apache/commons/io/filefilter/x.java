package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: WildcardFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class x extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f116108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.apache.commons.io.l f116109b;

    public x(String str, org.apache.commons.io.l lVar) {
        if (str == null) {
            throw new IllegalArgumentException("The wildcard must not be null");
        }
        this.f116108a = new String[]{str};
        this.f116109b = lVar == null ? org.apache.commons.io.l.f116251c : lVar;
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        for (String str2 : this.f116108a) {
            if (org.apache.commons.io.j.K(str, str2, this.f116109b)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.commons.io.filefilter.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("(");
        if (this.f116108a != null) {
            for (int i10 = 0; i10 < this.f116108a.length; i10++) {
                if (i10 > 0) {
                    sb2.append(",");
                }
                sb2.append(this.f116108a[i10]);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        String name = file.getName();
        for (String str : this.f116108a) {
            if (org.apache.commons.io.j.K(name, str, this.f116109b)) {
                return true;
            }
        }
        return false;
    }

    public x(List<String> list, org.apache.commons.io.l lVar) {
        if (list != null) {
            this.f116108a = (String[]) list.toArray(new String[list.size()]);
            this.f116109b = lVar == null ? org.apache.commons.io.l.f116251c : lVar;
            return;
        }
        throw new IllegalArgumentException("The wildcard list must not be null");
    }

    public x(String[] strArr, org.apache.commons.io.l lVar) {
        if (strArr != null) {
            String[] strArr2 = new String[strArr.length];
            this.f116108a = strArr2;
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            this.f116109b = lVar == null ? org.apache.commons.io.l.f116251c : lVar;
            return;
        }
        throw new IllegalArgumentException("The wildcard array must not be null");
    }

    public x(String str) {
        this(str, (org.apache.commons.io.l) null);
    }

    public x(String[] strArr) {
        this(strArr, (org.apache.commons.io.l) null);
    }

    public x(List<String> list) {
        this(list, (org.apache.commons.io.l) null);
    }
}