package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzbdg;
import com.google.android.libraries.places.internal.zzbdm;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbdm<MessageType extends zzbdm<MessageType, BuilderType>, BuilderType extends zzbdg<MessageType, BuilderType>> extends zzbbu<MessageType, BuilderType> {
    public static final /* synthetic */ int zzd = 0;
    private static final Map zze = new ConcurrentHashMap();
    private int zzb = -1;
    protected zzbfv zzc = zzbfv.zza();

    static Object zzbA(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static zzbdu zzbB() {
        return zzbdn.zzd();
    }

    protected static zzbdu zzbC(zzbdu zzbduVar) {
        int size = zzbduVar.size();
        return zzbduVar.zzg(size + size);
    }

    protected static zzbdv zzbD() {
        return zzbei.zzd();
    }

    protected static zzbdw zzbE() {
        return zzbfe.zzd();
    }

    protected static zzbdw zzbF(zzbdw zzbdwVar) {
        int size = zzbdwVar.size();
        return zzbdwVar.zzg(size + size);
    }

    static zzbdm zzbw(Class cls) {
        Map map = zze;
        zzbdm zzbdmVar = (zzbdm) map.get(cls);
        if (zzbdmVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzbdmVar = (zzbdm) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (zzbdmVar != null) {
            return zzbdmVar;
        }
        zzbdm zzbdmVar2 = (zzbdm) ((zzbdm) zzbgb.zzc(cls)).zzb(6, null, null);
        if (zzbdmVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzbdmVar2);
        return zzbdmVar2;
    }

    protected static void zzbx(Class cls, zzbdm zzbdmVar) {
        zzbdmVar.zzbo();
        zze.put(cls, zzbdmVar);
    }

    protected static Object zzby(zzbet zzbetVar, String str, Object[] objArr) {
        return new zzbff(zzbetVar, str, objArr);
    }

    public static zzbdl zzbz(zzbet zzbetVar, Object obj, zzbet zzbetVar2, zzbdr zzbdrVar, int i10, zzbgf zzbgfVar, Class cls) {
        return new zzbdl(zzbetVar, obj, zzbetVar2, new zzbdk(null, 525004180, zzbgfVar, false, false), cls);
    }

    private final int zzc(zzbfh zzbfhVar) {
        return zzbfd.zza().zzb(getClass()).zze(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zze(zzbdm zzbdmVar, boolean z10) {
        byte bByteValue = ((Byte) zzbdmVar.zzb(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzi = zzbfd.zza().zzb(zzbdmVar.getClass()).zzi(zzbdmVar);
        if (z10) {
            zzbdmVar.zzb(2, true != zZzi ? null : zzbdmVar, null);
        }
        return zZzi;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzbfd.zza().zzb(getClass()).zzb(this, (zzbdm) obj);
    }

    public final int hashCode() {
        if (zzbn()) {
            return zzbr();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iZzbr = zzbr();
        this.zza = iZzbr;
        return iZzbr;
    }

    public final String toString() {
        return zzbev.zza(this, super.toString());
    }

    protected abstract Object zzb(int i10, Object obj, Object obj2);

    @Override // com.google.android.libraries.places.internal.zzbet
    public final /* synthetic */ zzbes zzbH() {
        zzbdg zzbdgVar = (zzbdg) zzb(5, null, null);
        zzbdgVar.zzE(this);
        return zzbdgVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbet
    public final /* synthetic */ zzbes zzbI() {
        return (zzbdg) zzb(5, null, null);
    }

    @Override // com.google.android.libraries.places.internal.zzbet
    public final void zzbJ(zzbcq zzbcqVar) throws IOException {
        zzbfd.zza().zzb(getClass()).zzf(this, zzbcr.zza(zzbcqVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbeu
    public final boolean zzbK() {
        return zze(this, true);
    }

    @Override // com.google.android.libraries.places.internal.zzbeu
    public final /* synthetic */ zzbet zzbL() {
        return (zzbdm) zzb(6, null, null);
    }

    @Override // com.google.android.libraries.places.internal.zzbbu
    final int zzbl(zzbfh zzbfhVar) {
        if (zzbn()) {
            int iZze = zzbfhVar.zze(this);
            if (iZze >= 0) {
                return iZze;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(iZze).length() + 42);
            sb2.append("serialized size must be non-negative, was ");
            sb2.append(iZze);
            throw new IllegalStateException(sb2.toString());
        }
        int i10 = this.zzb & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iZze2 = zzbfhVar.zze(this);
        if (iZze2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZze2;
            return iZze2;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(iZze2).length() + 42);
        sb3.append("serialized size must be non-negative, was ");
        sb3.append(iZze2);
        throw new IllegalStateException(sb3.toString());
    }

    final boolean zzbn() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    final void zzbo() {
        this.zzb &= Integer.MAX_VALUE;
    }

    @Override // com.google.android.libraries.places.internal.zzbet
    public final zzbfb zzbp() {
        return (zzbfb) zzb(7, null, null);
    }

    final zzbdm zzbq() {
        return (zzbdm) zzb(4, null, null);
    }

    final int zzbr() {
        return zzbfd.zza().zzb(getClass()).zzc(this);
    }

    protected final void zzbs() {
        zzbfd.zza().zzb(getClass()).zzh(this);
        zzbo();
    }

    protected final zzbdg zzbt() {
        return (zzbdg) zzb(5, null, null);
    }

    final void zzbu(int i10) {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.libraries.places.internal.zzbet
    public final int zzbv() {
        if (zzbn()) {
            int iZzc = zzc(null);
            if (iZzc >= 0) {
                return iZzc;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(iZzc).length() + 42);
            sb2.append("serialized size must be non-negative, was ");
            sb2.append(iZzc);
            throw new IllegalStateException(sb2.toString());
        }
        int i10 = this.zzb & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iZzc2 = zzc(null);
        if (iZzc2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZzc2;
            return iZzc2;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(iZzc2).length() + 42);
        sb3.append("serialized size must be non-negative, was ");
        sb3.append(iZzc2);
        throw new IllegalStateException(sb3.toString());
    }
}