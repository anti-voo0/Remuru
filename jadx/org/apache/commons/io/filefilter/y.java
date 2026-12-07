package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: WildcardFilter.java */
/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class y extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f116110a;

    public y(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The wildcard must not be null");
        }
        this.f116110a = new String[]{str};
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        if (file != null && new File(file, str).isDirectory()) {
            return false;
        }
        for (String str2 : this.f116110a) {
            if (org.apache.commons.io.j.J(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public y(List<String> list) {
        if (list != null) {
            this.f116110a = (String[]) list.toArray(new String[list.size()]);
            return;
        }
        throw new IllegalArgumentException("The wildcard list must not be null");
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) {
        if (file.isDirectory()) {
            return false;
        }
        for (String str : this.f116110a) {
            if (org.apache.commons.io.j.J(file.getName(), str)) {
                return true;
            }
        }
        return false;
    }

    public y(String[] strArr) {
        if (strArr != null) {
            String[] strArr2 = new String[strArr.length];
            this.f116110a = strArr2;
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            return;
        }
        throw new IllegalArgumentException("The wildcard array must not be null");
    }
}