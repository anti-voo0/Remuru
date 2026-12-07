package com.google.android.libraries.places.api.model;

import androidx.annotation.m1;
import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.Period;
import com.google.android.libraries.places.api.model.Place;
import com.google.common.collect.e9;
import com.google.common.collect.m6;
import com.google.common.collect.n7;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfv {
    public static final /* synthetic */ int zza = 0;
    private static final m6 zzb;
    private static final LocalTime zzc;

    static {
        m6.b bVar = new m6.b();
        bVar.i(java.time.DayOfWeek.SUNDAY, DayOfWeek.SUNDAY);
        bVar.i(java.time.DayOfWeek.MONDAY, DayOfWeek.MONDAY);
        bVar.i(java.time.DayOfWeek.TUESDAY, DayOfWeek.TUESDAY);
        bVar.i(java.time.DayOfWeek.WEDNESDAY, DayOfWeek.WEDNESDAY);
        bVar.i(java.time.DayOfWeek.THURSDAY, DayOfWeek.THURSDAY);
        bVar.i(java.time.DayOfWeek.FRIDAY, DayOfWeek.FRIDAY);
        bVar.i(java.time.DayOfWeek.SATURDAY, DayOfWeek.SATURDAY);
        zzb = bVar.d();
        zzc = LocalTime.newInstance(23, 59);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    @q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Boolean zza(Place place, long j10) {
        ZoneOffset zoneOffsetZzc;
        LocalDate date;
        LocalDate date2;
        Place.BusinessStatus businessStatus = place.getBusinessStatus();
        Integer utcOffsetMinutes = place.getUtcOffsetMinutes();
        if (businessStatus != null && businessStatus != Place.BusinessStatus.OPERATIONAL) {
            return Boolean.FALSE;
        }
        if (utcOffsetMinutes != null && (zoneOffsetZzc = zzc(utcOffsetMinutes.intValue())) != null) {
            OpeningHours currentOpeningHours = place.getCurrentOpeningHours();
            if (currentOpeningHours == null) {
                currentOpeningHours = place.getOpeningHours();
                if (currentOpeningHours != null) {
                    List<Period> periods = currentOpeningHours.getPeriods();
                    if (periods.isEmpty()) {
                        return Boolean.FALSE;
                    }
                    if (periods.size() == 1) {
                        Period period = (Period) periods.get(0);
                        TimeOfWeek open = period.getOpen();
                        if (period.getClose() == null && open != null && open.getDay() == DayOfWeek.SUNDAY && open.getTime().getHours() == 0 && open.getTime().getMinutes() == 0) {
                            return Boolean.TRUE;
                        }
                    }
                    for (Period period2 : periods) {
                        if (period2.getOpen() == null || period2.getClose() == null) {
                        }
                    }
                    OffsetDateTime offsetDateTimeAtOffset = Instant.ofEpochMilli(j10).atOffset(zoneOffsetZzc);
                    DayOfWeek dayOfWeek = (DayOfWeek) zzb.get(offsetDateTimeAtOffset.getDayOfWeek());
                    LocalTime localTimeNewInstance = LocalTime.newInstance(offsetDateTimeAtOffset.getHour(), offsetDateTimeAtOffset.getMinute());
                    EnumMap enumMap = new EnumMap(DayOfWeek.class);
                    if (!periods.isEmpty()) {
                        Period periodBuild = (Period) periods.get(0);
                        int i10 = 0;
                        while (periodBuild != null) {
                            TimeOfWeek open2 = periodBuild.getOpen();
                            TimeOfWeek close = periodBuild.getClose();
                            if (open2 == null || close == null) {
                                i10++;
                                periodBuild = i10 >= periods.size() ? null : (Period) periods.get(i10);
                            } else {
                                DayOfWeek day = open2.getDay();
                                LocalTime time = open2.getTime();
                                if (open2.getDay() != close.getDay()) {
                                    LocalTime localTime = zzc;
                                    List list = (List) enumMap.getOrDefault(day, new ArrayList());
                                    list.add(e9.f(time, localTime));
                                    enumMap.put(day, list);
                                    TimeOfWeek timeOfWeekNewInstance = TimeOfWeek.newInstance(DayOfWeek.values()[(day.ordinal() + 1) % 7], LocalTime.newInstance(0, 0));
                                    TimeOfWeek close2 = periodBuild.getClose();
                                    Period.Builder builder = Period.builder();
                                    builder.setOpen(timeOfWeekNewInstance);
                                    builder.setClose(close2);
                                    periodBuild = builder.build();
                                } else {
                                    i10++;
                                    LocalTime time2 = close.getTime();
                                    List list2 = (List) enumMap.getOrDefault(day, new ArrayList());
                                    list2.add(e9.g(time, time2));
                                    enumMap.put(day, list2);
                                    if (i10 < periods.size()) {
                                        periodBuild = (Period) periods.get(i10);
                                    }
                                }
                            }
                        }
                    }
                    List list3 = (List) enumMap.get(dayOfWeek);
                    if (list3 == null) {
                        return Boolean.FALSE;
                    }
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        if (((e9) it.next()).i(localTimeNewInstance)) {
                            return Boolean.TRUE;
                        }
                    }
                    return Boolean.FALSE;
                }
            } else {
                ArrayList arrayList = new ArrayList(currentOpeningHours.getPeriods());
                if (!arrayList.isEmpty()) {
                    try {
                        Collections.sort(arrayList, zzfu.zza);
                        TimeOfWeek open3 = ((Period) arrayList.get(0)).getOpen();
                        open3.getClass();
                        date = open3.getDate();
                        TimeOfWeek close3 = ((Period) n7.w(arrayList)).getClose();
                        close3.getClass();
                        date2 = close3.getDate();
                    } catch (NullPointerException unused) {
                    }
                    if (date != null && date2 != null) {
                        if (!e9.f(Long.valueOf(zzb(zoneOffsetZzc, date, 0, 0)), Long.valueOf(zzb(zoneOffsetZzc, date2, 23, 59))).i(Long.valueOf(j10))) {
                        }
                        if (currentOpeningHours != null) {
                        }
                    }
                }
            }
        }
        return null;
    }

    @m1
    static long zzb(ZoneOffset zoneOffset, LocalDate localDate, int i10, int i11) {
        return OffsetDateTime.of(java.time.LocalDate.of(localDate.getYear(), localDate.getMonth(), localDate.getDay()), java.time.LocalTime.of(i10, i11), zoneOffset).toInstant().toEpochMilli();
    }

    @q0
    private static ZoneOffset zzc(int i10) {
        try {
            return ZoneOffset.ofTotalSeconds(i10 * 60);
        } catch (DateTimeException unused) {
            String.format("Cannot find timezone that associates with utcOffsetMinutes %d from Place object.", Integer.valueOf(i10));
            return null;
        }
    }
}