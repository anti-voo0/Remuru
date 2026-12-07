package net.time4j.tz.model;

import java.util.Comparator;

/* JADX INFO: compiled from: RuleComparator.java */
/* JADX INFO: loaded from: classes7.dex */
enum k implements Comparator<d> {
    INSTANCE;

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(d dVar, d dVar2) {
        int iCompareTo = dVar.b(2000).compareTo(dVar2.b(2000));
        return iCompareTo == 0 ? dVar.f().compareTo(dVar2.f()) : iCompareTo;
    }
}