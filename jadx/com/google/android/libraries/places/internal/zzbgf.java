package com.google.android.libraries.places.internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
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
public final class zzbgf {
    public static final zzbgf zza;
    public static final zzbgf zzb;
    public static final zzbgf zzc;
    public static final zzbgf zzd;
    public static final zzbgf zze;
    public static final zzbgf zzf;
    public static final zzbgf zzg;
    public static final zzbgf zzh;
    public static final zzbgf zzi;
    public static final zzbgf zzj;
    public static final zzbgf zzk;
    public static final zzbgf zzl;
    public static final zzbgf zzm;
    public static final zzbgf zzn;
    public static final zzbgf zzo;
    public static final zzbgf zzp;
    public static final zzbgf zzq;
    public static final zzbgf zzr;
    private static final /* synthetic */ zzbgf[] zzt;
    private final zzbgg zzs;

    static {
        zzbgf zzbgfVar = new zzbgf("DOUBLE", 0, zzbgg.DOUBLE, 1);
        zza = zzbgfVar;
        zzbgf zzbgfVar2 = new zzbgf("FLOAT", 1, zzbgg.FLOAT, 5);
        zzb = zzbgfVar2;
        zzbgg zzbggVar = zzbgg.LONG;
        zzbgf zzbgfVar3 = new zzbgf("INT64", 2, zzbggVar, 0);
        zzc = zzbgfVar3;
        zzbgf zzbgfVar4 = new zzbgf("UINT64", 3, zzbggVar, 0);
        zzd = zzbgfVar4;
        zzbgg zzbggVar2 = zzbgg.INT;
        zzbgf zzbgfVar5 = new zzbgf("INT32", 4, zzbggVar2, 0);
        zze = zzbgfVar5;
        zzbgf zzbgfVar6 = new zzbgf("FIXED64", 5, zzbggVar, 1);
        zzf = zzbgfVar6;
        zzbgf zzbgfVar7 = new zzbgf("FIXED32", 6, zzbggVar2, 5);
        zzg = zzbgfVar7;
        zzbgf zzbgfVar8 = new zzbgf("BOOL", 7, zzbgg.BOOLEAN, 0);
        zzh = zzbgfVar8;
        zzbgf zzbgfVar9 = new zzbgf("STRING", 8, zzbgg.STRING, 2);
        zzi = zzbgfVar9;
        zzbgg zzbggVar3 = zzbgg.MESSAGE;
        zzbgf zzbgfVar10 = new zzbgf("GROUP", 9, zzbggVar3, 3);
        zzj = zzbgfVar10;
        zzbgf zzbgfVar11 = new zzbgf("MESSAGE", 10, zzbggVar3, 2);
        zzk = zzbgfVar11;
        zzbgf zzbgfVar12 = new zzbgf("BYTES", 11, zzbgg.BYTE_STRING, 2);
        zzl = zzbgfVar12;
        zzbgf zzbgfVar13 = new zzbgf("UINT32", 12, zzbggVar2, 0);
        zzm = zzbgfVar13;
        zzbgf zzbgfVar14 = new zzbgf("ENUM", 13, zzbgg.ENUM, 0);
        zzn = zzbgfVar14;
        zzbgf zzbgfVar15 = new zzbgf("SFIXED32", 14, zzbggVar2, 5);
        zzo = zzbgfVar15;
        zzbgf zzbgfVar16 = new zzbgf("SFIXED64", 15, zzbggVar, 1);
        zzp = zzbgfVar16;
        zzbgf zzbgfVar17 = new zzbgf("SINT32", 16, zzbggVar2, 0);
        zzq = zzbgfVar17;
        zzbgf zzbgfVar18 = new zzbgf("SINT64", 17, zzbggVar, 0);
        zzr = zzbgfVar18;
        zzt = new zzbgf[]{zzbgfVar, zzbgfVar2, zzbgfVar3, zzbgfVar4, zzbgfVar5, zzbgfVar6, zzbgfVar7, zzbgfVar8, zzbgfVar9, zzbgfVar10, zzbgfVar11, zzbgfVar12, zzbgfVar13, zzbgfVar14, zzbgfVar15, zzbgfVar16, zzbgfVar17, zzbgfVar18};
    }

    private zzbgf(String str, int i10, zzbgg zzbggVar, int i11) {
        this.zzs = zzbggVar;
    }

    public static zzbgf[] values() {
        return (zzbgf[]) zzt.clone();
    }

    public final zzbgg zza() {
        return this.zzs;
    }
}