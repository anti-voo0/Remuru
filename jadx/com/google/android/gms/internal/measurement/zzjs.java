package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.y4;
import androidx.camera.core.k;
import androidx.compose.foundation.text.input.j;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzjs implements Serializable, Iterable<Byte> {
    public static final zzjs zza = new zzkb(zzle.zzb);
    private static final zzjv zzb = new zzke();
    private int zzc = 0;

    static {
        new zzju();
    }

    zzjs() {
    }

    static /* synthetic */ int zza(byte b10) {
        return b10 & 255;
    }

    static zzjs zzb(byte[] bArr) {
        return new zzkb(bArr);
    }

    static zzjx zzc(int i10) {
        return new zzjx(i10);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzb = this.zzc;
        if (iZzb == 0) {
            int iZzb2 = zzb();
            iZzb = zzb(iZzb2, 0, iZzb2);
            if (iZzb == 0) {
                iZzb = 1;
            }
            this.zzc = iZzb;
        }
        return iZzb;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzjr(this);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(zzb()), zzb() <= 50 ? zznt.zza(this) : k.a(zznt.zza(zza(0, 47)), "..."));
    }

    public abstract byte zza(int i10);

    public abstract zzjs zza(int i10, int i11);

    abstract void zza(zzjp zzjpVar) throws IOException;

    abstract byte zzb(int i10);

    public abstract int zzb();

    protected abstract int zzb(int i10, int i11, int i12);

    static int zza(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(y4.a("Beginning index: ", i10, " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(j.a("Beginning index larger than ending index: ", i10, ", ", i11));
        }
        throw new IndexOutOfBoundsException(j.a("End index: ", i11, " >= ", i12));
    }

    protected final int zza() {
        return this.zzc;
    }

    public static zzjs zza(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    public static zzjs zza(byte[] bArr, int i10, int i11) {
        zza(i10, i10 + i11, bArr.length);
        return new zzkb(zzb.zza(bArr, i10, i11));
    }

    public static zzjs zza(String str) {
        return new zzkb(str.getBytes(zzle.zza));
    }
}