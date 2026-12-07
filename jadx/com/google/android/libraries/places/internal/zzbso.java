package com.google.android.libraries.places.internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zza' uses external variables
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
public final class zzbso {
    public static final zzbso zza;
    public static final zzbso zzb;
    public static final zzbso zzc;
    public static final zzbso zzd;
    public static final zzbso zze;
    public static final zzbso zzf;
    public static final zzbso zzg;
    public static final zzbso zzh;
    public static final zzbso zzi;
    public static final zzbso zzj;
    public static final zzbso zzk;
    public static final zzbso zzl;
    public static final zzbso zzm;
    public static final zzbso zzn;
    private static final zzbso[] zzo;
    private static final /* synthetic */ zzbso[] zzr;
    private final int zzp;
    private final zzbng zzq;

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.checkArrayForEach(LoopRegionVisitor.java:227)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.checkForIndexedLoop(LoopRegionVisitor.java:141)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.processLoopRegion(LoopRegionVisitor.java:78)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.enterRegion(LoopRegionVisitor.java:62)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:55)
        */
    static {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbso.<clinit>():void");
    }

    private zzbso(String str, int i10, int i11, zzbng zzbngVar) {
        this.zzp = i11;
        String strConcat = "HTTP/2 error code: ".concat(String.valueOf(name()));
        if (zzbngVar.zzh() != null) {
            String strZzh = zzbngVar.zzh();
            int length = strConcat.length();
            strConcat = androidx.fragment.app.c.a(new StringBuilder(String.valueOf(strZzh).length() + length + 2 + 1), strConcat, " (", strZzh, ")");
        }
        this.zzq = zzbngVar.zze(strConcat);
    }

    public static zzbso[] values() {
        return (zzbso[]) zzr.clone();
    }

    public static zzbng zza(long j10) {
        zzbso[] zzbsoVarArr = zzo;
        zzbso zzbsoVar = null;
        if (j10 < zzbsoVarArr.length && j10 >= 0) {
            zzbsoVar = zzbsoVarArr[(int) j10];
        }
        if (zzbsoVar != null) {
            return zzbsoVar.zzq;
        }
        zzbng zzbngVarZza = zzbng.zza(zzc.zzq.zzg().zza());
        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 32);
        sb2.append("Unrecognized HTTP/2 error code: ");
        sb2.append(j10);
        return zzbngVarZza.zze(sb2.toString());
    }
}