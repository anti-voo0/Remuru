package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: RegexFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class t extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f116101a;

    public t(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Pattern is missing");
        }
        this.f116101a = Pattern.compile(str);
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return this.f116101a.matcher(str).matches();
    }

    public t(String str, int i10) {
        if (str != null) {
            this.f116101a = Pattern.compile(str, i10);
            return;
        }
        throw new IllegalArgumentException("Pattern is missing");
    }

    public t(String str, org.apache.commons.io.l lVar) {
        if (str != null) {
            this.f116101a = Pattern.compile(str, (lVar == null || lVar.i()) ? 0 : 2);
            return;
        }
        throw new IllegalArgumentException("Pattern is missing");
    }

    public t(Pattern pattern) {
        if (pattern != null) {
            this.f116101a = pattern;
            return;
        }
        throw new IllegalArgumentException("Pattern is missing");
    }
}