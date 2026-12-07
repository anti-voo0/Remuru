package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
public final class zzbng {
    public static final zzbng zza;
    public static final zzbng zzb;
    public static final zzbng zzc;
    public static final zzbng zzd;
    public static final zzbng zze;
    public static final zzbng zzf;
    public static final zzbng zzg;
    public static final zzbng zzh;
    public static final zzbng zzi;
    static final zzblw zzj;
    static final zzblw zzk;
    private static final List zzl;
    private static final zzblz zzm;
    private final zzbnd zzn;
    private final String zzo;
    private final Throwable zzp;

    static {
        TreeMap treeMap = new TreeMap();
        zzbnd[] zzbndVarArrValues = zzbnd.values();
        int length = zzbndVarArrValues.length;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            byte[] bArr = null;
            if (i10 >= length) {
                zzl = Collections.unmodifiableList(new ArrayList(treeMap.values()));
                zza = zzbnd.OK.zzb();
                zzb = zzbnd.CANCELLED.zzb();
                zzc = zzbnd.UNKNOWN.zzb();
                zzbnd.INVALID_ARGUMENT.zzb();
                zzd = zzbnd.DEADLINE_EXCEEDED.zzb();
                zzbnd.NOT_FOUND.zzb();
                zzbnd.ALREADY_EXISTS.zzb();
                zze = zzbnd.PERMISSION_DENIED.zzb();
                zzbnd.UNAUTHENTICATED.zzb();
                zzf = zzbnd.RESOURCE_EXHAUSTED.zzb();
                zzg = zzbnd.FAILED_PRECONDITION.zzb();
                zzbnd.ABORTED.zzb();
                zzbnd.OUT_OF_RANGE.zzb();
                zzbnd.UNIMPLEMENTED.zzb();
                zzh = zzbnd.INTERNAL.zzb();
                zzi = zzbnd.UNAVAILABLE.zzb();
                zzbnd.DATA_LOSS.zzb();
                zzbne zzbneVar = new zzbne(bArr);
                int i11 = zzblw.zza;
                zzj = new zzbly("grpc-status", z10, zzbneVar, bArr);
                zzbnf zzbnfVar = new zzbnf(bArr);
                zzm = zzbnfVar;
                zzk = new zzbly("grpc-message", z10, zzbnfVar, bArr);
                return;
            }
            zzbnd zzbndVar = zzbndVarArrValues[i10];
            zzbng zzbngVar = (zzbng) treeMap.put(Integer.valueOf(zzbndVar.zza()), new zzbng(zzbndVar, null, null));
            if (zzbngVar != null) {
                String strName = zzbngVar.zzn.name();
                String strName2 = zzbndVar.name();
                throw new IllegalStateException(androidx.fragment.app.c.a(new StringBuilder(String.valueOf(strName).length() + 34 + String.valueOf(strName2).length()), "Code value duplication between ", strName, " & ", strName2));
            }
            i10++;
        }
    }

    private zzbng(zzbnd zzbndVar, @h String str, @h Throwable th) {
        j0.F(zzbndVar, "code");
        this.zzn = zzbndVar;
        this.zzo = str;
        this.zzp = th;
    }

    public static zzbng zza(int i10) {
        if (i10 >= 0) {
            List list = zzl;
            if (i10 < list.size()) {
                return (zzbng) list.get(i10);
            }
        }
        zzbng zzbngVar = zzc;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 13);
        sb2.append("Unknown code ");
        sb2.append(i10);
        return zzbngVar.zze(sb2.toString());
    }

    public static zzbng zzb(Throwable th) {
        j0.F(th, "t");
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof zzbnh) {
                return ((zzbnh) cause).zza();
            }
            if (cause instanceof zzbnj) {
                return ((zzbnj) cause).zza();
            }
        }
        return zzc.zzd(th);
    }

    static String zzc(zzbng zzbngVar) {
        String str = zzbngVar.zzo;
        zzbnd zzbndVar = zzbngVar.zzn;
        if (str == null) {
            return zzbndVar.toString();
        }
        String strValueOf = String.valueOf(zzbndVar);
        return v0.a(new StringBuilder(strValueOf.length() + 2 + str.length()), strValueOf, ": ", str);
    }

    static /* synthetic */ zzbng zzk(byte[] bArr) {
        int i10;
        byte b10;
        int length = bArr.length;
        char c10 = 0;
        if (length == 1) {
            if (bArr[0] == 48) {
                return zza;
            }
            length = 1;
        }
        if (length != 1) {
            if (length == 2 && (b10 = bArr[0]) >= 48 && b10 <= 57) {
                i10 = (b10 - 48) * 10;
                c10 = 1;
            }
            return zzc.zze("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
        }
        i10 = 0;
        byte b11 = bArr[c10];
        if (b11 >= 48 && b11 <= 57) {
            int i11 = (b11 - 48) + i10;
            List list = zzl;
            if (i11 < list.size()) {
                return (zzbng) list.get(i11);
            }
        }
        return zzc.zze("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("code", this.zzn.name());
        bVarC.f("description", this.zzo);
        Throwable th = this.zzp;
        Object objL = th;
        if (th != null) {
            objL = com.google.common.base.v0.l(th);
        }
        bVarC.f("cause", objL);
        return bVarC.toString();
    }

    public final zzbng zzd(Throwable th) {
        return d0.a(this.zzp, th) ? this : new zzbng(this.zzn, this.zzo, th);
    }

    public final zzbng zze(String str) {
        return d0.a(this.zzo, str) ? this : new zzbng(this.zzn, str, this.zzp);
    }

    public final zzbng zzf(String str) {
        String str2 = this.zzo;
        return str2 == null ? new zzbng(this.zzn, str, this.zzp) : new zzbng(this.zzn, v0.a(new StringBuilder(str2.length() + 1 + str.length()), str2, "\n", str), this.zzp);
    }

    public final zzbnd zzg() {
        return this.zzn;
    }

    @h
    public final String zzh() {
        return this.zzo;
    }

    @h
    public final Throwable zzi() {
        return this.zzp;
    }

    public final boolean zzj() {
        return zzbnd.OK == this.zzn;
    }
}