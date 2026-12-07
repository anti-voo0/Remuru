package org.ocpsoft.prettytime.units;

import java.io.Serializable;
import java.util.Comparator;
import org.ocpsoft.prettytime.TimeUnit;

/* JADX INFO: compiled from: TimeUnitComparator.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements Comparator<TimeUnit>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f117942a = 1;

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(TimeUnit timeUnit, TimeUnit timeUnit2) {
        if (timeUnit.a() < timeUnit2.a()) {
            return -1;
        }
        return timeUnit.a() > timeUnit2.a() ? 1 : 0;
    }
}