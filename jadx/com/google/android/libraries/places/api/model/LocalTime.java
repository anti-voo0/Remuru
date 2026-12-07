package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.g0;
import com.google.common.base.j0;
import com.google.common.collect.e9;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class LocalTime implements Parcelable, Comparable<LocalTime> {
    @RecentlyNonNull
    public static LocalTime newInstance(@g0(from = 0, to = 23) int i10, @g0(from = 0, to = 59) int i11) {
        try {
            zzam zzamVar = new zzam();
            zzamVar.zza(i10);
            zzamVar.zzb(i11);
            LocalTime localTimeZzc = zzamVar.zzc();
            int hours = localTimeZzc.getHours();
            j0.n0(e9.f(0, 23).i(Integer.valueOf(hours)), "Hours must not be out-of-range: 0 to 23, but was: %s.", hours);
            int minutes = localTimeZzc.getMinutes();
            j0.n0(e9.f(0, 59).i(Integer.valueOf(minutes)), "Minutes must not be out-of-range: 0 to 59, but was: %s.", minutes);
            return localTimeZzc;
        } catch (IllegalStateException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@RecentlyNonNull LocalTime localTime) {
        int hours;
        int hours2;
        j0.F(localTime, "compare must not be null.");
        if (this == localTime) {
            return 0;
        }
        if (getHours() == localTime.getHours()) {
            hours = getMinutes();
            hours2 = localTime.getMinutes();
        } else {
            hours = getHours();
            hours2 = localTime.getHours();
        }
        return hours - hours2;
    }

    @g0(from = 0, to = 23)
    public abstract int getHours();

    @g0(from = 0, to = 59)
    public abstract int getMinutes();
}