package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: PrefixFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class s extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f116099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.apache.commons.io.l f116100b;

    public s(String str, org.apache.commons.io.l lVar) {
        if (str == null) {
            throw new IllegalArgumentException("The prefix must not be null");
        }
        this.f116099a = new String[]{str};
        this.f116100b = lVar == null ? org.apache.commons.io.l.f116251c : lVar;
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        String name = file.getName();
        for (String str : this.f116099a) {
            if (this.f116100b.f(name, str)) {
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
        if (this.f116099a != null) {
            for (int i10 = 0; i10 < this.f116099a.length; i10++) {
                if (i10 > 0) {
                    sb2.append(",");
                }
                sb2.append(this.f116099a[i10]);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        for (String str2 : this.f116099a) {
            if (this.f116100b.f(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public s(List<String> list, org.apache.commons.io.l lVar) {
        if (list != null) {
            this.f116099a = (String[]) list.toArray(new String[list.size()]);
            this.f116100b = lVar == null ? org.apache.commons.io.l.f116251c : lVar;
            return;
        }
        throw new IllegalArgumentException("The list of prefixes must not be null");
    }

    public s(String[] strArr, org.apache.commons.io.l lVar) {
        if (strArr != null) {
            String[] strArr2 = new String[strArr.length];
            this.f116099a = strArr2;
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            this.f116100b = lVar == null ? org.apache.commons.io.l.f116251c : lVar;
            return;
        }
        throw new IllegalArgumentException("The array of prefixes must not be null");
    }

    public s(String str) {
        this(str, org.apache.commons.io.l.f116251c);
    }

    public s(String[] strArr) {
        this(strArr, org.apache.commons.io.l.f116251c);
    }

    public s(List<String> list) {
        this(list, org.apache.commons.io.l.f116251c);
    }
}