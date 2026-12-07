package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbdc {
    private static final zzbdc zzd = new zzbdc(true);
    final zzbfo zza = new zzbfk();
    boolean zzb;
    boolean zzc;

    private zzbdc() {
    }

    public static zzbdc zza() {
        return zzd;
    }

    public static int zzj(zzbdb zzbdbVar, Object obj) {
        int iZzc;
        int iZzy;
        zzbgf zzbgfVarZzb = zzbdbVar.zzb();
        zzbdbVar.zza();
        zzbdbVar.zzd();
        int iZzy2 = zzbcq.zzy(-94933856);
        if (zzbgfVarZzb == zzbgf.zzj) {
            iZzy2 += iZzy2;
        }
        zzbgg zzbggVar = zzbgg.INT;
        int iZzz = 4;
        switch (zzbgfVarZzb.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iZzz = 8;
                return iZzy2 + iZzz;
            case 1:
                ((Float) obj).getClass();
                return iZzy2 + iZzz;
            case 2:
                iZzz = zzbcq.zzz(((Long) obj).longValue());
                return iZzy2 + iZzz;
            case 3:
                iZzz = zzbcq.zzz(((Long) obj).longValue());
                return iZzy2 + iZzz;
            case 4:
                iZzz = zzbcq.zzz(((Integer) obj).intValue());
                return iZzy2 + iZzz;
            case 5:
                ((Long) obj).getClass();
                iZzz = 8;
                return iZzy2 + iZzz;
            case 6:
                ((Integer) obj).getClass();
                return iZzy2 + iZzz;
            case 7:
                ((Boolean) obj).getClass();
                iZzz = 1;
                return iZzy2 + iZzz;
            case 8:
                if (!(obj instanceof zzbch)) {
                    iZzz = zzbcq.zzA((String) obj);
                    return iZzy2 + iZzz;
                }
                iZzc = ((zzbch) obj).zzc();
                iZzy = zzbcq.zzy(iZzc);
                iZzz = iZzy + iZzc;
                return iZzy2 + iZzz;
            case 9:
                iZzz = ((zzbet) obj).zzbv();
                return iZzy2 + iZzz;
            case 10:
                if (!(obj instanceof zzbed)) {
                    iZzz = zzbcq.zzB((zzbet) obj);
                    return iZzy2 + iZzz;
                }
                iZzc = ((zzbed) obj).zzb();
                iZzy = zzbcq.zzy(iZzc);
                iZzz = iZzy + iZzc;
                return iZzy2 + iZzz;
            case 11:
                if (obj instanceof zzbch) {
                    iZzc = ((zzbch) obj).zzc();
                    iZzy = zzbcq.zzy(iZzc);
                } else {
                    iZzc = ((byte[]) obj).length;
                    iZzy = zzbcq.zzy(iZzc);
                }
                iZzz = iZzy + iZzc;
                return iZzy2 + iZzz;
            case 12:
                iZzz = zzbcq.zzy(((Integer) obj).intValue());
                return iZzy2 + iZzz;
            case 13:
                iZzz = obj instanceof zzbdq ? zzbcq.zzz(((zzbdq) obj).zza()) : zzbcq.zzz(((Integer) obj).intValue());
                return iZzy2 + iZzz;
            case 14:
                ((Integer) obj).getClass();
                return iZzy2 + iZzz;
            case 15:
                ((Long) obj).getClass();
                iZzz = 8;
                return iZzy2 + iZzz;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iZzz = zzbcq.zzy((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iZzy2 + iZzz;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iZzz = zzbcq.zzz((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iZzy2 + iZzz;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static boolean zzk(Map.Entry entry) {
        zzbdb zzbdbVar = (zzbdb) entry.getKey();
        if (zzbdbVar.zzc() != zzbgg.MESSAGE) {
            return true;
        }
        zzbdbVar.zzd();
        Object value = entry.getValue();
        if (value instanceof zzbeu) {
            return ((zzbeu) value).zzbK();
        }
        if (value instanceof zzbed) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static Object zzl(Object obj) {
        if (obj instanceof zzbey) {
            return ((zzbey) obj).zzc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void zzm(Map.Entry entry) {
        zzbdb zzbdbVar = (zzbdb) entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof zzbed;
        zzbdbVar.zzd();
        if (zzbdbVar.zzc() != zzbgg.MESSAGE) {
            if (z10) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.zza.put(zzbdbVar, zzl(value));
            return;
        }
        Object objZze = zze(zzbdbVar);
        if (objZze == null) {
            this.zza.put(zzbdbVar, zzl(value));
            if (z10) {
                this.zzc = true;
                return;
            }
            return;
        }
        if (z10) {
            throw null;
        }
        if (!zzbdbVar.zzf(objZze)) {
            zzbdbVar.zzg(objZze, value);
            return;
        }
        zzbes zzbesVarZzbH = ((zzbet) objZze).zzbH();
        zzbdbVar.zzg(zzbesVarZzbH, value);
        this.zza.put(zzbdbVar, zzbesVarZzbH.zzG());
    }

    private static final int zzn(Map.Entry entry) {
        zzbdb zzbdbVar = (zzbdb) entry.getKey();
        Object value = entry.getValue();
        if (zzbdbVar.zzc() != zzbgg.MESSAGE) {
            return zzj(zzbdbVar, value);
        }
        zzbdbVar.zzd();
        zzbdbVar.zze();
        if (!(value instanceof zzbed)) {
            ((zzbdb) entry.getKey()).zza();
            int iZzy = zzbcq.zzy(8);
            int iZzy2 = zzbcq.zzy(525004180) + zzbcq.zzy(16);
            return iZzy + iZzy + iZzy2 + zzbcq.zzB((zzbet) value) + zzbcq.zzy(24);
        }
        ((zzbdb) entry.getKey()).zza();
        int iZzy3 = zzbcq.zzy(8);
        int iZzy4 = zzbcq.zzy(525004180) + zzbcq.zzy(16);
        int iZzy5 = zzbcq.zzy(24);
        int iZzb = ((zzbed) value).zzb();
        return iZzy3 + iZzy3 + iZzy4 + a.a(iZzb, iZzb, iZzy5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbdc) {
            return this.zza.equals(((zzbdc) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        zzbfo zzbfoVar = this.zza;
        int iZzc = zzbfoVar.zzc();
        for (int i10 = 0; i10 < iZzc; i10++) {
            Object value = zzbfoVar.zzd(i10).getValue();
            if (value instanceof zzbdm) {
                ((zzbdm) value).zzbs();
            }
        }
        Iterator it = zzbfoVar.zze().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzbdm) {
                ((zzbdm) value2).zzbs();
            }
        }
        zzbfoVar.zza();
        this.zzb = true;
    }

    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzbdc clone() {
        zzbdc zzbdcVar = new zzbdc();
        zzbfo zzbfoVar = this.zza;
        int iZzc = zzbfoVar.zzc();
        for (int i10 = 0; i10 < iZzc; i10++) {
            Map.Entry entryZzd = zzbfoVar.zzd(i10);
            zzbdcVar.zzf((zzbdb) ((zzbfl) entryZzd).zza(), entryZzd.getValue());
        }
        for (Map.Entry entry : zzbfoVar.zze()) {
            zzbdcVar.zzf((zzbdb) entry.getKey(), entry.getValue());
        }
        zzbdcVar.zzc = this.zzc;
        return zzbdcVar;
    }

    public final Iterator zzd() {
        zzbfo zzbfoVar = this.zza;
        return zzbfoVar.isEmpty() ? Collections.emptyIterator() : this.zzc ? new zzbec(zzbfoVar.entrySet().iterator()) : zzbfoVar.entrySet().iterator();
    }

    public final Object zze(zzbdb zzbdbVar) {
        Object obj = this.zza.get(zzbdbVar);
        if (obj instanceof zzbed) {
            throw null;
        }
        return obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if ((r4 instanceof com.google.android.libraries.places.internal.zzbdq) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if ((r4 instanceof com.google.android.libraries.places.internal.zzbed) == false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzf(zzbdb zzbdbVar, Object obj) {
        boolean z10;
        zzbdbVar.zzd();
        zzbgf zzbgfVarZzb = zzbdbVar.zzb();
        byte[] bArr = zzbdx.zzb;
        obj.getClass();
        zzbgf zzbgfVar = zzbgf.zza;
        zzbgg zzbggVar = zzbgg.INT;
        switch (zzbgfVarZzb.zza().ordinal()) {
            case 0:
                z10 = obj instanceof Integer;
                break;
            case 1:
                z10 = obj instanceof Long;
                break;
            case 2:
                z10 = obj instanceof Float;
                break;
            case 3:
                z10 = obj instanceof Double;
                break;
            case 4:
                z10 = obj instanceof Boolean;
                break;
            case 5:
                z10 = obj instanceof String;
                break;
            case 6:
                if (!(obj instanceof zzbch)) {
                    break;
                }
                if (obj instanceof zzbed) {
                    this.zzc = true;
                }
                this.zza.put(zzbdbVar, obj);
                return;
            case 7:
                if (!(obj instanceof Integer)) {
                    break;
                }
                if (obj instanceof zzbed) {
                }
                this.zza.put(zzbdbVar, obj);
                return;
            case 8:
                if (!(obj instanceof zzbet)) {
                    break;
                }
                if (obj instanceof zzbed) {
                }
                this.zza.put(zzbdbVar, obj);
                return;
            default:
                zzbdbVar.zza();
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", 525004180, zzbdbVar.zzb().zza(), obj.getClass().getName()));
        }
    }

    public final boolean zzg() {
        zzbfo zzbfoVar = this.zza;
        int iZzc = zzbfoVar.zzc();
        for (int i10 = 0; i10 < iZzc; i10++) {
            if (!zzk(zzbfoVar.zzd(i10))) {
                return false;
            }
        }
        Iterator it = zzbfoVar.zze().iterator();
        while (it.hasNext()) {
            if (!zzk((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void zzh(zzbdc zzbdcVar) {
        zzbfo zzbfoVar = zzbdcVar.zza;
        int iZzc = zzbfoVar.zzc();
        for (int i10 = 0; i10 < iZzc; i10++) {
            zzm(zzbfoVar.zzd(i10));
        }
        Iterator it = zzbfoVar.zze().iterator();
        while (it.hasNext()) {
            zzm((Map.Entry) it.next());
        }
    }

    public final int zzi() {
        zzbfo zzbfoVar = this.zza;
        int iZzc = zzbfoVar.zzc();
        int iZzn = 0;
        for (int i10 = 0; i10 < iZzc; i10++) {
            iZzn += zzn(zzbfoVar.zzd(i10));
        }
        Iterator it = zzbfoVar.zze().iterator();
        while (it.hasNext()) {
            iZzn += zzn((Map.Entry) it.next());
        }
        return iZzn;
    }

    private zzbdc(boolean z10) {
        zzb();
        zzb();
    }
}