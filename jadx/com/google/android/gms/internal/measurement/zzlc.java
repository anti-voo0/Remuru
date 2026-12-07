package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzlc;
import com.google.android.gms.internal.measurement.zzlc.zzb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzlc<MessageType extends zzlc<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzji<MessageType, BuilderType> {
    private static Map<Class<?>, zzlc<?, ?>> zzc = new ConcurrentHashMap();
    private int zzd = -1;
    protected zznw zzb = zznw.zzc();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
    protected static class zza<T extends zzlc<T, ?>> extends zzjj<T> {
        public zza(T t10) {
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
    public static abstract class zzb<MessageType extends zzlc<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzjh<MessageType, BuilderType> {
        protected MessageType zza;
        private final MessageType zzb;

        protected zzb(MessageType messagetype) {
            this.zzb = messagetype;
            if (messagetype.zzco()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.zza = (MessageType) messagetype.zzce();
        }

        private final BuilderType zzb(byte[] bArr, int i10, int i11, zzkp zzkpVar) throws zzlk {
            if (!this.zza.zzco()) {
                zzal();
            }
            try {
                zzmz.zza().zza(this.zza).zza(this.zza, bArr, 0, i11, new zzjn(zzkpVar));
                return this;
            } catch (zzlk e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
            } catch (IndexOutOfBoundsException unused) {
                throw zzlk.zzi();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.google.android.gms.internal.measurement.zzjh
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public final BuilderType zzb(zzkg zzkgVar, zzkp zzkpVar) throws IOException {
            if (!this.zza.zzco()) {
                zzal();
            }
            try {
                zzmz.zza().zza(this.zza).zza(this.zza, zzkk.zza(zzkgVar), zzkpVar);
                return this;
            } catch (RuntimeException e10) {
                if (e10.getCause() instanceof IOException) {
                    throw ((IOException) e10.getCause());
                }
                throw e10;
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjh
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zzb zzbVar = (zzb) this.zzb.zza(zze.zze, null, null);
            zzbVar.zza = (MessageType) zzaj();
            return zzbVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzjh
        /* JADX INFO: renamed from: zza */
        public final /* synthetic */ zzjh zzb(zzkg zzkgVar, zzkp zzkpVar) throws IOException {
            return (zzb) zzb(zzkgVar, zzkpVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzjh
        /* JADX INFO: renamed from: zzaf */
        public final /* synthetic */ zzjh clone() {
            return (zzb) clone();
        }

        @Override // com.google.android.gms.internal.measurement.zzmk
        /* JADX INFO: renamed from: zzag, reason: merged with bridge method [inline-methods] */
        public final MessageType zzai() {
            MessageType messagetype = (MessageType) zzaj();
            if (zzlc.zza(messagetype, true)) {
                return messagetype;
            }
            throw new zznu(messagetype);
        }

        @Override // com.google.android.gms.internal.measurement.zzmk
        /* JADX INFO: renamed from: zzah, reason: merged with bridge method [inline-methods] */
        public MessageType zzaj() {
            if (!this.zza.zzco()) {
                return this.zza;
            }
            this.zza.zzcl();
            return this.zza;
        }

        protected final void zzak() {
            if (this.zza.zzco()) {
                return;
            }
            zzal();
        }

        protected void zzal() {
            MessageType messagetype = (MessageType) this.zzb.zzce();
            zza(messagetype, this.zza);
            this.zza = messagetype;
        }

        @Override // com.google.android.gms.internal.measurement.zzmn
        public final /* synthetic */ zzml zzck() {
            return this.zzb;
        }

        @Override // com.google.android.gms.internal.measurement.zzmn
        public final boolean zzcn() {
            return zzlc.zza(this.zza, false);
        }

        @Override // com.google.android.gms.internal.measurement.zzjh
        public final /* synthetic */ zzjh zza(byte[] bArr, int i10, int i11) throws zzlk {
            return zzb(bArr, 0, i11, zzkp.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzjh
        public final /* synthetic */ zzjh zza(byte[] bArr, int i10, int i11, zzkp zzkpVar) throws zzlk {
            return zzb(bArr, 0, i11, zzkpVar);
        }

        public final BuilderType zza(MessageType messagetype) {
            if (this.zzb.equals(messagetype)) {
                return this;
            }
            if (!this.zza.zzco()) {
                zzal();
            }
            zza(this.zza, messagetype);
            return this;
        }

        private static <MessageType> void zza(MessageType messagetype, MessageType messagetype2) {
            zzmz.zza().zza(messagetype).zza(messagetype, messagetype2);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
    static final class zzc implements zzkx<zzc> {
        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkx
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkx
        public final zzof zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkx
        public final zzop zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkx
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkx
        public final boolean zze() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkx
        public final zzmk zza(zzmk zzmkVar, zzml zzmlVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkx
        public final zzmq zza(zzmq zzmqVar, zzmq zzmqVar2) {
            throw new NoSuchMethodError();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
    public static abstract class zzd<MessageType extends zzd<MessageType, BuilderType>, BuilderType> extends zzlc<MessageType, BuilderType> implements zzmn {
        protected zzkv<zzc> zzc = zzkv.zzb();

        final zzkv<zzc> zza() {
            if (this.zzc.zzf()) {
                this.zzc = (zzkv) this.zzc.clone();
            }
            return this.zzc;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
    public enum zze {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        private static final /* synthetic */ int[] zzh = {1, 2, 3, 4, 5, 6, 7};

        public static int[] zza() {
            return (int[]) zzh.clone();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
    public static class zzf<ContainingType extends zzml, Type> extends zzkq<ContainingType, Type> {
    }

    private final int zza() {
        return zzmz.zza().zza(this).zzb(this);
    }

    private final int zzb(zznd<?> zzndVar) {
        return zzndVar == null ? zzmz.zza().zza(this).zza(this) : zzndVar.zza(this);
    }

    protected static zzlj zzcf() {
        return zzlf.zzd();
    }

    protected static zzli zzcg() {
        return zzlw.zzd();
    }

    protected static <E> zzll<E> zzch() {
        return zzmy.zzd();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzmz.zza().zza(this).zzb(this, (zzlc) obj);
        }
        return false;
    }

    public int hashCode() {
        if (zzco()) {
            return zza();
        }
        if (this.zza == 0) {
            this.zza = zza();
        }
        return this.zza;
    }

    public String toString() {
        return zzmm.zza(this, super.toString());
    }

    protected abstract Object zza(int i10, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.zzji
    final int zzby() {
        return this.zzd & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzji
    final void zzc(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(android.support.v4.media.a.a("serialized size must be non-negative, was ", i10));
        }
        this.zzd = (i10 & Integer.MAX_VALUE) | (this.zzd & Integer.MIN_VALUE);
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    public final int zzcb() {
        return zza((zznd) null);
    }

    protected final <MessageType extends zzlc<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zzcc() {
        return (BuilderType) zza(zze.zze, (Object) null, (Object) null);
    }

    public final BuilderType zzcd() {
        return (BuilderType) ((zzb) zza(zze.zze, (Object) null, (Object) null)).zza(this);
    }

    final MessageType zzce() {
        return (MessageType) zza(zze.zzd, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    public final /* synthetic */ zzmk zzci() {
        return (zzb) zza(zze.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    public final /* synthetic */ zzmk zzcj() {
        return ((zzb) zza(zze.zze, (Object) null, (Object) null)).zza(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final /* synthetic */ zzml zzck() {
        return (zzlc) zza(zze.zzf, (Object) null, (Object) null);
    }

    protected final void zzcl() {
        zzmz.zza().zza(this).zzd(this);
        zzcm();
    }

    final void zzcm() {
        this.zzd &= Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final boolean zzcn() {
        return zza(this, true);
    }

    final boolean zzco() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzji
    final int zza(zznd zzndVar) {
        if (zzco()) {
            int iZzb = zzb(zzndVar);
            if (iZzb >= 0) {
                return iZzb;
            }
            throw new IllegalStateException(android.support.v4.media.a.a("serialized size must be non-negative, was ", iZzb));
        }
        if (zzby() != Integer.MAX_VALUE) {
            return zzby();
        }
        int iZzb2 = zzb(zzndVar);
        zzc(iZzb2);
        return iZzb2;
    }

    protected final <MessageType extends zzlc<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zza(MessageType messagetype) {
        return (BuilderType) zzcc().zza(messagetype);
    }

    static <T extends zzlc<?, ?>> T zza(Class<T> cls) {
        T t10 = (T) zzc.get(cls);
        if (t10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t10 = (T) zzc.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t10 != null) {
            return t10;
        }
        T t11 = (T) ((zzlc) zzny.zza(cls)).zza(zze.zzf, (Object) null, (Object) null);
        if (t11 != null) {
            zzc.put((Class<?>) cls, t11);
            return t11;
        }
        throw new IllegalStateException();
    }

    protected static zzli zza(zzli zzliVar) {
        int size = zzliVar.size();
        return zzliVar.zza(size == 0 ? 10 : size << 1);
    }

    protected static <E> zzll<E> zza(zzll<E> zzllVar) {
        int size = zzllVar.size();
        return zzllVar.zza(size == 0 ? 10 : size << 1);
    }

    static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    protected static Object zza(zzml zzmlVar, String str, Object[] objArr) {
        return new zznb(zzmlVar, str, objArr);
    }

    protected static <T extends zzlc<?, ?>> void zza(Class<T> cls, T t10) {
        t10.zzcm();
        zzc.put(cls, t10);
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    public final void zza(zzkl zzklVar) throws IOException {
        zzmz.zza().zza(this).zza(this, zzko.zza(zzklVar));
    }

    protected static final <T extends zzlc<T, ?>> boolean zza(T t10, boolean z10) {
        byte bByteValue = ((Byte) t10.zza(zze.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZze = zzmz.zza().zza(t10).zze(t10);
        if (z10) {
            t10.zza(zze.zzb, zZze ? t10 : null, null);
        }
        return zZze;
    }
}