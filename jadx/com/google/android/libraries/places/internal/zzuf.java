package com.google.android.libraries.places.internal;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzuf {
    public static final zzuf zza;
    public static final zzuf zzb;
    public static final zzuf zzc;
    public static final zzuf zzd;
    public static final zzuf zze;
    public static final zzuf zzf;
    public static final zzuf zzg;
    public static final zzuf zzh;
    public static final zzuf zzi;
    public static final zzuf zzj;
    private static final zzuf[] zzk;
    private static final /* synthetic */ zzuf[] zzp;
    private final char zzl;
    private final zzuh zzm;
    private final int zzn;
    private final String zzo;

    static {
        zzuf zzufVar = new zzuf("STRING", 0, 's', zzuh.GENERAL, "-#", true);
        zza = zzufVar;
        zzuf zzufVar2 = new zzuf("BOOLEAN", 1, 'b', zzuh.BOOLEAN, "-", true);
        zzb = zzufVar2;
        zzuf zzufVar3 = new zzuf("CHAR", 2, 'c', zzuh.CHARACTER, "-", true);
        zzc = zzufVar3;
        zzuh zzuhVar = zzuh.INTEGRAL;
        zzuf zzufVar4 = new zzuf("DECIMAL", 3, 'd', zzuhVar, "-0+ ,(", false);
        zzd = zzufVar4;
        zzuf zzufVar5 = new zzuf("OCTAL", 4, 'o', zzuhVar, "-#0(", false);
        zze = zzufVar5;
        zzuf zzufVar6 = new zzuf("HEX", 5, 'x', zzuhVar, "-#0(", true);
        zzf = zzufVar6;
        zzuh zzuhVar2 = zzuh.FLOAT;
        zzuf zzufVar7 = new zzuf("FLOAT", 6, 'f', zzuhVar2, "-#0+ ,(", false);
        zzg = zzufVar7;
        zzuf zzufVar8 = new zzuf("EXPONENT", 7, 'e', zzuhVar2, "-#0+ (", true);
        zzh = zzufVar8;
        zzuf zzufVar9 = new zzuf("GENERAL", 8, 'g', zzuhVar2, "-0+ ,(", true);
        zzi = zzufVar9;
        zzuf zzufVar10 = new zzuf("EXPONENT_HEX", 9, 'a', zzuhVar2, "-#0+ ", true);
        zzj = zzufVar10;
        zzp = new zzuf[]{zzufVar, zzufVar2, zzufVar3, zzufVar4, zzufVar5, zzufVar6, zzufVar7, zzufVar8, zzufVar9, zzufVar10};
        zzk = new zzuf[26];
        for (zzuf zzufVar11 : values()) {
            zzk[zzf(zzufVar11.zzl)] = zzufVar11;
        }
    }

    private zzuf(String str, int i10, char c10, zzuh zzuhVar, String str2, boolean z10) {
        this.zzl = c10;
        this.zzm = zzuhVar;
        this.zzn = zzug.zzc(str2, z10);
        this.zzo = bc.a(new StringBuilder(String.valueOf(c10).length() + 1), "%", c10);
    }

    public static zzuf[] values() {
        return (zzuf[]) zzp.clone();
    }

    public static zzuf zza(char c10) {
        zzuf zzufVar = zzk[zzf(c10)];
        if ((c10 & StringUtil.SPACE) != 0) {
            return zzufVar;
        }
        if (zzufVar == null || (zzufVar.zzn & 128) == 0) {
            return null;
        }
        return zzufVar;
    }

    private static int zzf(char c10) {
        return (c10 | StringUtil.SPACE) - 97;
    }

    public final char zzb() {
        return this.zzl;
    }

    public final zzuh zzc() {
        return this.zzm;
    }

    final int zzd() {
        return this.zzn;
    }

    public final String zze() {
        return this.zzo;
    }
}