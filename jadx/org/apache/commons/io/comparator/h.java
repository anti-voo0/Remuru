package org.apache.commons.io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.apache.commons.io.l;

/* JADX INFO: compiled from: PathFileComparator.java */
/* JADX INFO: loaded from: classes7.dex */
public class h extends a implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator<File> f116049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Comparator<File> f116050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Comparator<File> f116051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Comparator<File> f116052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Comparator<File> f116053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Comparator<File> f116054g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f116055a;

    static {
        h hVar = new h();
        f116049b = hVar;
        f116050c = new i(hVar);
        h hVar2 = new h(l.f116252d);
        f116051d = hVar2;
        f116052e = new i(hVar2);
        h hVar3 = new h(l.f116253e);
        f116053f = hVar3;
        f116054g = new i(hVar3);
    }

    public h() {
        this.f116055a = l.f116251c;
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
        return this.f116055a.a(file.getPath(), file2.getPath());
    }

    @Override // org.apache.commons.io.comparator.a
    public String toString() {
        return super.toString() + "[caseSensitivity=" + this.f116055a + "]";
    }

    public h(l lVar) {
        this.f116055a = lVar == null ? l.f116251c : lVar;
    }
}