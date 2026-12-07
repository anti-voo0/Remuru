package com.google.android.libraries.places.api.model;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzfu implements Comparator {
    static final /* synthetic */ zzfu zza = new zzfu();

    private /* synthetic */ zzfu() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i10 = zzfv.zza;
        TimeOfWeek open = ((Period) obj).getOpen();
        open.getClass();
        TimeOfWeek open2 = ((Period) obj2).getOpen();
        open2.getClass();
        LocalDate date = open.getDate();
        date.getClass();
        LocalDate date2 = open2.getDate();
        date2.getClass();
        return date.compareTo(date2);
    }
}