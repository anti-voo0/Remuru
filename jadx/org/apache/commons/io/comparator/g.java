package org.apache.commons.io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.apache.commons.io.l;

/* JADX INFO: compiled from: NameFileComparator.java */
/* JADX INFO: loaded from: classes7.dex */
public class g extends a implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator<File> f116042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Comparator<File> f116043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Comparator<File> f116044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Comparator<File> f116045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Comparator<File> f116046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Comparator<File> f116047g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f116048a;

    static {
        g gVar = new g();
        f116042b = gVar;
        f116043c = new i(gVar);
        g gVar2 = new g(l.f116252d);
        f116044d = gVar2;
        f116045e = new i(gVar2);
        g gVar3 = new g(l.f116253e);
        f116046f = gVar3;
        f116047g = new i(gVar3);
    }

    public g() {
        this.f116048a = l.f116251c;
    }

    @Override // org.apache.commons.io.comparator.a
    public List a(List list) {
        if (list != null) {
            Collections.sort(list, this);
        }
        return list;
    }

    @Override // org.apache.commons.io.comparator.a
    public File[] d(File[] fileArr) {
        if (fileArr != null) {
            Arrays.sort(fileArr, this);
        }
        return fileArr;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        return this.f116048a.a(file.getName(), file2.getName());
    }

    @Override // org.apache.commons.io.comparator.a
    public String toString() {
        return super.toString() + "[caseSensitivity=" + this.f116048a + "]";
    }

    public g(l lVar) {
        this.f116048a = lVar == null ? l.f116251c : lVar;
    }
}