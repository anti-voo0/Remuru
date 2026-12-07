package com.google.android.libraries.places.internal;

import androidx.constraintlayout.core.dsl.p;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbjr implements Comparable {
    public static final /* synthetic */ int zza = 0;
    private static final zzbjq zzb = new zzbjp(null);
    private static final long zzc;
    private static final long zzd;
    private static final long zze;
    private final zzbjq zzf;
    private final long zzg;
    private volatile boolean zzh;

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        zzc = nanos;
        zzd = -nanos;
        zze = TimeUnit.SECONDS.toNanos(1L);
    }

    private zzbjr(zzbjq zzbjqVar, long j10, long j11, boolean z10) {
        this.zzf = zzbjqVar;
        long jMin = Math.min(zzc, Math.max(zzd, j11));
        this.zzg = j10 + jMin;
        this.zzh = jMin <= 0;
    }

    public static zzbjr zza(long j10, TimeUnit timeUnit) {
        zzbjq zzbjqVar = zzb;
        Objects.requireNonNull(timeUnit, "units");
        return new zzbjr(zzbjqVar, System.nanoTime(), timeUnit.toNanos(j10), true);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbjr)) {
            return false;
        }
        zzbjr zzbjrVar = (zzbjr) obj;
        return this.zzf == zzbjrVar.zzf && this.zzg == zzbjrVar.zzg;
    }

    public final int hashCode() {
        return Objects.hash(this.zzf, Long.valueOf(this.zzg));
    }

    public final String toString() {
        long jZzc = zzc(TimeUnit.NANOSECONDS);
        long jAbs = Math.abs(jZzc);
        long j10 = zze;
        long j11 = jAbs / j10;
        long jAbs2 = Math.abs(jZzc) % j10;
        StringBuilder sb2 = new StringBuilder();
        if (jZzc < 0) {
            sb2.append(org.objectweb.asm.signature.b.f117578c);
        }
        sb2.append(j11);
        if (jAbs2 > 0) {
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb2.append("s from now");
        zzbjq zzbjqVar = this.zzf;
        if (zzbjqVar != zzb) {
            String string = zzbjqVar.toString();
            StringBuilder sb3 = new StringBuilder(string.length() + 10);
            sb3.append(" (ticker=");
            sb3.append(string);
            sb3.append(")");
            sb2.append(sb3.toString());
        }
        return sb2.toString();
    }

    public final boolean zzb() {
        if (!this.zzh) {
            if (this.zzg - System.nanoTime() > 0) {
                return false;
            }
            this.zzh = true;
        }
        return true;
    }

    public final long zzc(TimeUnit timeUnit) {
        long jNanoTime = System.nanoTime();
        if (!this.zzh && this.zzg - jNanoTime <= 0) {
            this.zzh = true;
        }
        return timeUnit.convert(this.zzg - jNanoTime, TimeUnit.NANOSECONDS);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzbjr zzbjrVar) {
        zzbjq zzbjqVar = this.zzf;
        zzbjq zzbjqVar2 = zzbjrVar.zzf;
        if (zzbjqVar == zzbjqVar2) {
            return Long.compare(this.zzg, zzbjrVar.zzg);
        }
        String string = zzbjqVar.toString();
        String string2 = zzbjqVar2.toString();
        StringBuilder sb2 = new StringBuilder(string2.length() + string.length() + 14 + 58);
        p.a(sb2, "Tickers (", string, " and ", string2);
        sb2.append(") don't match. Custom Ticker should only be used in tests!");
        throw new AssertionError(sb2.toString());
    }
}