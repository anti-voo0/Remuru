package com.google.android.libraries.places.internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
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
public final class zzbea {
    public static final zzbea zza;
    public static final zzbea zzb;
    public static final zzbea zzc;
    public static final zzbea zzd;
    public static final zzbea zze;
    public static final zzbea zzf;
    public static final zzbea zzg;
    public static final zzbea zzh;
    public static final zzbea zzi;
    public static final zzbea zzj;
    private static final /* synthetic */ zzbea[] zzl;
    private final Class zzk;

    static {
        zzbea zzbeaVar = new zzbea("VOID", 0, Void.class, Void.class, null);
        zza = zzbeaVar;
        Class cls = Integer.TYPE;
        zzbea zzbeaVar2 = new zzbea("INT", 1, cls, Integer.class, 0);
        zzb = zzbeaVar2;
        zzbea zzbeaVar3 = new zzbea("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzbeaVar3;
        zzbea zzbeaVar4 = new zzbea("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzbeaVar4;
        zzbea zzbeaVar5 = new zzbea("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzbeaVar5;
        zzbea zzbeaVar6 = new zzbea("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzbeaVar6;
        zzbea zzbeaVar7 = new zzbea("STRING", 6, String.class, String.class, "");
        zzg = zzbeaVar7;
        zzbea zzbeaVar8 = new zzbea("BYTE_STRING", 7, zzbch.class, zzbch.class, zzbch.zzb);
        zzh = zzbeaVar8;
        zzbea zzbeaVar9 = new zzbea("ENUM", 8, cls, Integer.class, null);
        zzi = zzbeaVar9;
        zzbea zzbeaVar10 = new zzbea("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzbeaVar10;
        zzl = new zzbea[]{zzbeaVar, zzbeaVar2, zzbeaVar3, zzbeaVar4, zzbeaVar5, zzbeaVar6, zzbeaVar7, zzbeaVar8, zzbeaVar9, zzbeaVar10};
    }

    private zzbea(String str, int i10, Class cls, Class cls2, Object obj) {
        this.zzk = cls2;
    }

    public static zzbea[] values() {
        return (zzbea[]) zzl.clone();
    }

    public final Class zza() {
        return this.zzk;
    }
}