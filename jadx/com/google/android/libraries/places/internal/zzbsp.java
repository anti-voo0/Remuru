package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.j0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
final class zzbsp implements zzblv {
    zzbsp() {
    }

    @Override // com.google.android.libraries.places.internal.zzblv
    public final /* bridge */ /* synthetic */ Object zza(String str) {
        j0.e(str.length() > 0, "empty timeout");
        j0.e(str.length() <= 9, "bad timeout format");
        long j10 = Long.parseLong(str.substring(0, str.length() - 1));
        char cCharAt = str.charAt(str.length() - 1);
        if (cCharAt == 'H') {
            return Long.valueOf(TimeUnit.HOURS.toNanos(j10));
        }
        if (cCharAt == 'M') {
            return Long.valueOf(TimeUnit.MINUTES.toNanos(j10));
        }
        if (cCharAt == 'S') {
            return Long.valueOf(TimeUnit.SECONDS.toNanos(j10));
        }
        if (cCharAt == 'u') {
            return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j10));
        }
        if (cCharAt == 'm') {
            return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j10));
        }
        if (cCharAt == 'n') {
            return Long.valueOf(j10);
        }
        throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(cCharAt)));
    }

    @Override // com.google.android.libraries.places.internal.zzblv
    public final /* bridge */ /* synthetic */ String zzb(Object obj) {
        long jMax = Math.max(1L, ((Long) obj).longValue());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (jMax < 100000000) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(jMax).length() + 1);
            sb2.append(jMax);
            sb2.append("n");
            return sb2.toString();
        }
        if (jMax < 100000000000L) {
            long micros = timeUnit.toMicros(jMax);
            StringBuilder sb3 = new StringBuilder(String.valueOf(micros).length() + 1);
            sb3.append(micros);
            sb3.append("u");
            return sb3.toString();
        }
        if (jMax < 100000000000000L) {
            long millis = timeUnit.toMillis(jMax);
            StringBuilder sb4 = new StringBuilder(String.valueOf(millis).length() + 1);
            sb4.append(millis);
            sb4.append("m");
            return sb4.toString();
        }
        if (jMax < 100000000000000000L) {
            long seconds = timeUnit.toSeconds(jMax);
            StringBuilder sb5 = new StringBuilder(String.valueOf(seconds).length() + 1);
            sb5.append(seconds);
            sb5.append("S");
            return sb5.toString();
        }
        if (jMax < 6000000000000000000L) {
            long minutes = timeUnit.toMinutes(jMax);
            StringBuilder sb6 = new StringBuilder(String.valueOf(minutes).length() + 1);
            sb6.append(minutes);
            sb6.append("M");
            return sb6.toString();
        }
        long hours = timeUnit.toHours(jMax);
        StringBuilder sb7 = new StringBuilder(String.valueOf(hours).length() + 1);
        sb7.append(hours);
        sb7.append("H");
        return sb7.toString();
    }
}