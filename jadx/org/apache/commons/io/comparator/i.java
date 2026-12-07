package org.apache.commons.io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: ReverseComparator.java */
/* JADX INFO: loaded from: classes7.dex */
class i extends a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator<File> f116056a;

    public i(Comparator<File> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Delegate comparator is missing");
        }
        this.f116056a = comparator;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        return this.f116056a.compare(file2, file);
    }

    @Override // org.apache.commons.io.comparator.a
    public String toString() {
        return super.toString() + "[" + this.f116056a.toString() + "]";
    }
}