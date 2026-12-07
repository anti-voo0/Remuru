package org.apache.commons.io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CompositeFileComparator.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends a implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator<?>[] f116027b = new Comparator[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator<File>[] f116028a;

    /* JADX WARN: Multi-variable type inference failed */
    public b(Iterable<Comparator<File>> iterable) {
        if (iterable == null) {
            this.f116028a = f116027b;
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Comparator<File>> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.f116028a = (Comparator[]) arrayList.toArray(new Comparator[arrayList.size()]);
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
        int iCompare = 0;
        for (Comparator<File> comparator : this.f116028a) {
            iCompare = comparator.compare(file, file2);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return iCompare;
    }

    @Override // org.apache.commons.io.comparator.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append('{');
        for (int i10 = 0; i10 < this.f116028a.length; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            sb2.append(this.f116028a[i10]);
        }
        sb2.append('}');
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(Comparator<File>... comparatorArr) {
        if (comparatorArr == null) {
            this.f116028a = f116027b;
            return;
        }
        Comparator<File>[] comparatorArr2 = new Comparator[comparatorArr.length];
        this.f116028a = comparatorArr2;
        System.arraycopy(comparatorArr, 0, comparatorArr2, 0, comparatorArr.length);
    }
}