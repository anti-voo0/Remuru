package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.g0;
import com.google.common.base.j0;
import com.google.common.collect.e9;
import java.util.Arrays;
import java.util.Locale;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class LocalDate implements Parcelable, Comparable<LocalDate> {
    @RecentlyNonNull
    public static LocalDate newInstance(int i10, @g0(from = 1, to = 12) int i11, @g0(from = 1, to = 31) int i12) {
        zzak zzakVar = new zzak();
        zzakVar.zza(i10);
        zzakVar.zzb(i11);
        zzakVar.zzc(i12);
        LocalDate localDateZzd = zzakVar.zzd();
        int month = localDateZzd.getMonth();
        e9 e9VarF = e9.f(1, 12);
        Integer numValueOf = Integer.valueOf(month);
        j0.k(e9VarF.i(numValueOf), "Month must not be out of range of 1 to 12, but was: %s.", month);
        int day = localDateZzd.getDay();
        e9 e9VarF2 = e9.f(1, 31);
        Integer numValueOf2 = Integer.valueOf(day);
        j0.k(e9VarF2.i(numValueOf2), "Day must not be out of range of 1 to 31, but was: %s.", day);
        if (Arrays.asList(4, 6, 9, 11).contains(numValueOf)) {
            j0.m(e9.f(1, 30).i(numValueOf2), "%s is not a valid day for month %s.", day, month);
        }
        if (month == 2) {
            int year = localDateZzd.getYear();
            j0.z(e9.f(1, Integer.valueOf(year % 4 == 0 ? 29 : 28)).i(numValueOf2), "%s is not a valid day for month %s in year %s.", numValueOf2, 2, Integer.valueOf(year));
        }
        return localDateZzd;
    }

    @Override // java.lang.Comparable
    public int compareTo(@RecentlyNonNull LocalDate localDate) {
        int day;
        int day2;
        j0.F(localDate, "dateToCompare must not be null.");
        if (this == localDate) {
            return 0;
        }
        if (getYear() != localDate.getYear()) {
            day = getYear();
            day2 = localDate.getYear();
        } else if (getMonth() != localDate.getMonth()) {
            day = getMonth();
            day2 = localDate.getMonth();
        } else {
            day = getDay();
            day2 = localDate.getDay();
        }
        return day - day2;
    }

    @g0(from = 1, to = 31)
    public abstract int getDay();

    @g0(from = 1, to = 12)
    public abstract int getMonth();

    public abstract int getYear();

    @RecentlyNonNull
    public final String toString() {
        return String.format(Locale.getDefault(), "%s-%s-%s", Integer.valueOf(getYear()), String.format(Locale.getDefault(), "%02d", Integer.valueOf(getMonth())), String.format(Locale.getDefault(), "%02d", Integer.valueOf(getDay())));
    }
}