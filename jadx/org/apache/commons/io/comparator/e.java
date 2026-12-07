package org.apache.commons.io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.apache.commons.io.l;

/* JADX INFO: compiled from: ExtensionFileComparator.java */
/* JADX INFO: loaded from: classes7.dex */
public class e extends a implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator<File> f116033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Comparator<File> f116034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Comparator<File> f116035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Comparator<File> f116036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Comparator<File> f116037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Comparator<File> f116038g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f116039a;

    static {
        e eVar = new e();
        f116033b = eVar;
        f116034c = new i(eVar);
        e eVar2 = new e(l.f116252d);
        f116035d = eVar2;
        f116036e = new i(eVar2);
        e eVar3 = new e(l.f116253e);
        f116037f = eVar3;
        f116038g = new i(eVar3);
    }

    public e() {
        this.f116039a = l.f116251c;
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
        return this.f116039a.a(org.apache.commons.io.j.l(file.getName()), org.apache.commons.io.j.l(file2.getName()));
    }

    @Override // org.apache.commons.io.comparator.a
    public String toString() {
        return super.toString() + "[caseSensitivity=" + this.f116039a + "]";
    }

    public e(l lVar) {
        this.f116039a = lVar == null ? l.f116251c : lVar;
    }
}