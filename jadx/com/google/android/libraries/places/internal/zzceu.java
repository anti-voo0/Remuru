package com.google.android.libraries.places.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzceu implements Cloneable, ByteChannel, zzcew, zzcev, AutoCloseable {

    @m
    @JvmField
    public zzcff zza;
    private long zzb;

    public final /* synthetic */ Object clone() {
        zzceu zzceuVar = new zzceu();
        if (this.zzb == 0) {
            return zzceuVar;
        }
        zzcff zzcffVar = this.zza;
        Intrinsics.m(zzcffVar);
        zzcff zzcffVarZza = zzcffVar.zza();
        zzceuVar.zza = zzcffVarZza;
        zzcffVarZza.zzg = zzcffVarZza;
        zzcffVarZza.zzf = zzcffVarZza;
        for (zzcff zzcffVar2 = zzcffVar.zzf; zzcffVar2 != zzcffVar; zzcffVar2 = zzcffVar2.zzf) {
            zzcff zzcffVar3 = zzcffVarZza.zzg;
            Intrinsics.m(zzcffVar3);
            Intrinsics.m(zzcffVar2);
            zzcffVar3.zzc(zzcffVar2.zza());
        }
        zzceuVar.zzb = this.zzb;
        return zzceuVar;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, com.google.android.libraries.places.internal.zzcfk
    public final void close() {
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzceu)) {
            return false;
        }
        long j10 = this.zzb;
        zzceu zzceuVar = (zzceu) obj;
        if (j10 != zzceuVar.zzb) {
            return false;
        }
        if (j10 == 0) {
            return true;
        }
        zzcff zzcffVar = this.zza;
        Intrinsics.m(zzcffVar);
        zzcff zzcffVar2 = zzceuVar.zza;
        Intrinsics.m(zzcffVar2);
        int i10 = zzcffVar.zzb;
        int i11 = zzcffVar2.zzb;
        long j11 = 0;
        while (j11 < this.zzb) {
            long jMin = Math.min(zzcffVar.zzc - i10, zzcffVar2.zzc - i11);
            long j12 = 0;
            while (j12 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (zzcffVar.zza[i10] != zzcffVar2.zza[i11]) {
                    return false;
                }
                j12++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == zzcffVar.zzc) {
                zzcffVar = zzcffVar.zzf;
                Intrinsics.m(zzcffVar);
                i10 = zzcffVar.zzb;
            }
            if (i11 == zzcffVar2.zzc) {
                zzcffVar2 = zzcffVar2.zzf;
                Intrinsics.m(zzcffVar2);
                i11 = zzcffVar2.zzb;
            }
            j11 += jMin;
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzcev, com.google.android.libraries.places.internal.zzcfi, java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        zzcff zzcffVar = this.zza;
        if (zzcffVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = zzcffVar.zzc;
            for (int i12 = zzcffVar.zzb; i12 < i11; i12++) {
                i10 = (i10 * 31) + zzcffVar.zza[i12];
            }
            zzcffVar = zzcffVar.zzf;
            Intrinsics.m(zzcffVar);
        } while (zzcffVar != this.zza);
        return i10;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(@l ByteBuffer sink) throws IOException {
        Intrinsics.p(sink, "sink");
        zzcff zzcffVar = this.zza;
        if (zzcffVar == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), zzcffVar.zzc - zzcffVar.zzb);
        sink.put(zzcffVar.zza, zzcffVar.zzb, iMin);
        int i10 = zzcffVar.zzb + iMin;
        zzcffVar.zzb = i10;
        this.zzb -= (long) iMin;
        if (i10 == zzcffVar.zzc) {
            this.zza = zzcffVar.zzb();
            zzcfg.zzb(zzcffVar);
        }
        return iMin;
    }

    @l
    public final String toString() {
        return zzF().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(@l ByteBuffer source) throws IOException {
        Intrinsics.p(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            zzcff zzcffVarZzE = zzE(1);
            int iMin = Math.min(i10, 8192 - zzcffVarZzE.zzc);
            source.get(zzcffVarZzE.zza, zzcffVarZzE.zzc, iMin);
            i10 -= iMin;
            zzcffVarZzE.zzc += iMin;
        }
        this.zzb += (long) iRemaining;
        return iRemaining;
    }

    @l
    public final zzceu zzA(int i10) {
        zzcff zzcffVarZzE = zzE(1);
        byte[] bArr = zzcffVarZzE.zza;
        int i11 = zzcffVarZzE.zzc;
        zzcffVarZzE.zzc = i11 + 1;
        bArr[i11] = (byte) i10;
        this.zzb++;
        return this;
    }

    @l
    public final zzceu zzB(int i10) {
        zzcff zzcffVarZzE = zzE(2);
        byte[] bArr = zzcffVarZzE.zza;
        int i11 = zzcffVarZzE.zzc;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        zzcffVarZzE.zzc = i11 + 2;
        this.zzb += 2;
        return this;
    }

    @l
    public final zzceu zzC(int i10) {
        zzcff zzcffVarZzE = zzE(4);
        byte[] bArr = zzcffVarZzE.zza;
        int i11 = zzcffVarZzE.zzc;
        bArr[i11] = (byte) (i10 >> 24);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        zzcffVarZzE.zzc = i11 + 4;
        this.zzb += 4;
        return this;
    }

    @l
    public final zzceu zzD(long j10) {
        if (j10 == 0) {
            zzA(48);
            return this;
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 - ((j14 >>> 1) & 6148914691236517205L);
        long j16 = ((j15 >>> 2) & 3689348814741910323L) + (j15 & 3689348814741910323L);
        long j17 = ((j16 >>> 4) + j16) & 1085102592571150095L;
        long j18 = j17 + (j17 >>> 8);
        long j19 = j18 + (j18 >>> 16);
        int i10 = (int) ((((j19 & 63) + ((j19 >>> 32) & 63)) + 3) >> 2);
        zzcff zzcffVarZzE = zzE(i10);
        byte[] bArr = zzcffVarZzE.zza;
        int i11 = zzcffVarZzE.zzc;
        int i12 = i11 + i10;
        while (true) {
            i12--;
            if (i12 < i11) {
                zzcffVarZzE.zzc += i10;
                this.zzb += (long) i10;
                return this;
            }
            bArr[i12] = zzcfo.zza()[(int) (15 & j10)];
            j10 >>>= 4;
        }
    }

    @l
    public final zzcff zzE(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        zzcff zzcffVar = this.zza;
        if (zzcffVar == null) {
            zzcff zzcffVarZza = zzcfg.zza();
            this.zza = zzcffVarZza;
            zzcffVarZza.zzg = zzcffVarZza;
            zzcffVarZza.zzf = zzcffVarZza;
            return zzcffVarZza;
        }
        zzcff zzcffVar2 = zzcffVar.zzg;
        Intrinsics.m(zzcffVar2);
        if (zzcffVar2.zzc + i10 <= 8192 && zzcffVar2.zze) {
            return zzcffVar2;
        }
        zzcff zzcffVarZza2 = zzcfg.zza();
        zzcffVar2.zzc(zzcffVarZza2);
        return zzcffVarZza2;
    }

    @l
    public final zzcey zzF() {
        long j10 = this.zzb;
        if (j10 <= 2147483647L) {
            return zzG((int) j10);
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 22);
        sb2.append("size > Int.MAX_VALUE: ");
        sb2.append(j10);
        throw new IllegalStateException(sb2.toString());
    }

    @l
    public final zzcey zzG(int i10) {
        if (i10 == 0) {
            return zzcey.zza;
        }
        zzceq.zza(this.zzb, 0L, i10);
        zzcff zzcffVar = this.zza;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Intrinsics.m(zzcffVar);
            int i14 = zzcffVar.zzc;
            int i15 = zzcffVar.zzb;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            zzcffVar = zzcffVar.zzf;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 + i13];
        zzcff zzcffVar2 = this.zza;
        int i16 = 0;
        while (i11 < i10) {
            Intrinsics.m(zzcffVar2);
            bArr[i16] = zzcffVar2.zza;
            i11 += zzcffVar2.zzc - zzcffVar2.zzb;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = zzcffVar2.zzb;
            zzcffVar2.zzd = true;
            i16++;
            zzcffVar2 = zzcffVar2.zzf;
        }
        return new zzcfh(bArr, iArr);
    }

    @Override // com.google.android.libraries.places.internal.zzcev
    public final /* bridge */ /* synthetic */ zzcev zzH(String str) {
        zzv(str);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzcev
    public final /* bridge */ /* synthetic */ zzcev zzI(byte[] bArr) {
        zzy(bArr);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzcev
    public final /* bridge */ /* synthetic */ zzcev zzJ(int i10) {
        zzA(i10);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzcev
    public final /* bridge */ /* synthetic */ zzcev zzK(int i10) {
        zzB(i10);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzcev
    public final /* bridge */ /* synthetic */ zzcev zzL(int i10) {
        zzC(i10);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzcfk
    public final long zza(@l zzceu sink, long j10) {
        Intrinsics.p(sink, "sink");
        if (j10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 15);
            sb2.append("byteCount < 0: ");
            sb2.append(j10);
            throw new IllegalArgumentException(sb2.toString());
        }
        long j11 = this.zzb;
        if (j11 == 0) {
            return -1L;
        }
        if (j10 > j11) {
            j10 = j11;
        }
        sink.zzc(this, j10);
        return j10;
    }

    @JvmName(name = "size")
    public final long zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzcfi
    public final void zzc(@l zzceu source, long j10) {
        Intrinsics.p(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        zzceq.zza(source.zzb, 0L, j10);
        while (j10 > 0) {
            zzcff zzcffVar = source.zza;
            Intrinsics.m(zzcffVar);
            int i10 = zzcffVar.zzc;
            zzcff zzcffVar2 = source.zza;
            Intrinsics.m(zzcffVar2);
            long j11 = i10 - zzcffVar2.zzb;
            int i11 = 0;
            if (j10 < j11) {
                zzcff zzcffVar3 = this.zza;
                zzcff zzcffVar4 = zzcffVar3 != null ? zzcffVar3.zzg : null;
                int i12 = (int) j10;
                if (zzcffVar4 != null && zzcffVar4.zze) {
                    if ((((long) zzcffVar4.zzc) + j10) - ((long) (zzcffVar4.zzd ? 0 : zzcffVar4.zzb)) <= 8192) {
                        zzcff zzcffVar5 = source.zza;
                        Intrinsics.m(zzcffVar5);
                        zzcffVar5.zze(zzcffVar4, i12);
                        source.zzb -= j10;
                        this.zzb += j10;
                        return;
                    }
                }
                zzcff zzcffVar6 = source.zza;
                Intrinsics.m(zzcffVar6);
                source.zza = zzcffVar6.zzd(i12);
            }
            zzcff zzcffVar7 = source.zza;
            Intrinsics.m(zzcffVar7);
            int i13 = zzcffVar7.zzc - zzcffVar7.zzb;
            source.zza = zzcffVar7.zzb();
            zzcff zzcffVar8 = this.zza;
            if (zzcffVar8 == null) {
                this.zza = zzcffVar7;
                zzcffVar7.zzg = zzcffVar7;
                zzcffVar7.zzf = zzcffVar7;
            } else {
                zzcff zzcffVar9 = zzcffVar8.zzg;
                Intrinsics.m(zzcffVar9);
                zzcffVar9.zzc(zzcffVar7);
                zzcff zzcffVar10 = zzcffVar7.zzg;
                if (zzcffVar10 == zzcffVar7) {
                    throw new IllegalStateException("cannot compact");
                }
                Intrinsics.m(zzcffVar10);
                if (zzcffVar10.zze) {
                    int i14 = zzcffVar7.zzc - zzcffVar7.zzb;
                    zzcff zzcffVar11 = zzcffVar7.zzg;
                    Intrinsics.m(zzcffVar11);
                    int i15 = 8192 - zzcffVar11.zzc;
                    zzcff zzcffVar12 = zzcffVar7.zzg;
                    Intrinsics.m(zzcffVar12);
                    if (!zzcffVar12.zzd) {
                        zzcff zzcffVar13 = zzcffVar7.zzg;
                        Intrinsics.m(zzcffVar13);
                        i11 = zzcffVar13.zzb;
                    }
                    if (i14 <= i15 + i11) {
                        zzcff zzcffVar14 = zzcffVar7.zzg;
                        Intrinsics.m(zzcffVar14);
                        zzcffVar7.zze(zzcffVar14, i14);
                        zzcffVar7.zzb();
                        zzcfg.zzb(zzcffVar7);
                    }
                }
            }
            long j12 = i13;
            source.zzb -= j12;
            this.zzb += j12;
            j10 -= j12;
        }
    }

    public final void zzd(long j10) {
        this.zzb = j10;
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    @l
    public final zzceu zze() {
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final boolean zzf() {
        return this.zzb == 0;
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final void zzg(long j10) throws EOFException {
        if (this.zzb < j10) {
            throw new EOFException();
        }
    }

    @JvmOverloads
    @l
    public final zzceu zzh(@l OutputStream out, long j10) throws IOException {
        Intrinsics.p(out, "out");
        zzceq.zza(this.zzb, 0L, j10);
        zzcff zzcffVar = this.zza;
        long j11 = j10;
        while (j11 > 0) {
            Intrinsics.m(zzcffVar);
            int iMin = (int) Math.min(j11, zzcffVar.zzc - zzcffVar.zzb);
            out.write(zzcffVar.zza, zzcffVar.zzb, iMin);
            int i10 = zzcffVar.zzb + iMin;
            zzcffVar.zzb = i10;
            long j12 = iMin;
            this.zzb -= j12;
            j11 -= j12;
            if (i10 == zzcffVar.zzc) {
                zzcff zzcffVarZzb = zzcffVar.zzb();
                this.zza = zzcffVarZzb;
                zzcfg.zzb(zzcffVar);
                zzcffVar = zzcffVarZzb;
            }
        }
        return this;
    }

    public final long zzi() {
        long j10 = this.zzb;
        if (j10 == 0) {
            return 0L;
        }
        zzcff zzcffVar = this.zza;
        Intrinsics.m(zzcffVar);
        zzcff zzcffVar2 = zzcffVar.zzg;
        Intrinsics.m(zzcffVar2);
        int i10 = zzcffVar2.zzc;
        return (i10 >= 8192 || !zzcffVar2.zze) ? j10 : j10 - ((long) (i10 - zzcffVar2.zzb));
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final byte zzj() throws EOFException {
        if (this.zzb == 0) {
            throw new EOFException();
        }
        zzcff zzcffVar = this.zza;
        Intrinsics.m(zzcffVar);
        int i10 = zzcffVar.zzb;
        int i11 = zzcffVar.zzc;
        int i12 = i10 + 1;
        byte b10 = zzcffVar.zza[i10];
        this.zzb--;
        if (i12 != i11) {
            zzcffVar.zzb = i12;
            return b10;
        }
        this.zza = zzcffVar.zzb();
        zzcfg.zzb(zzcffVar);
        return b10;
    }

    @JvmName(name = "getByte")
    public final byte zzk(long j10) {
        zzceq.zza(this.zzb, j10, 1L);
        zzcff zzcffVar = this.zza;
        if (zzcffVar == null) {
            Intrinsics.m(null);
            throw null;
        }
        long j11 = this.zzb;
        if (j11 - j10 < j10) {
            while (j11 > j10) {
                zzcffVar = zzcffVar.zzg;
                Intrinsics.m(zzcffVar);
                j11 -= (long) (zzcffVar.zzc - zzcffVar.zzb);
            }
            return zzcffVar.zza[(int) ((((long) zzcffVar.zzb) + j10) - j11)];
        }
        long j12 = 0;
        while (true) {
            int i10 = zzcffVar.zzc;
            int i11 = zzcffVar.zzb;
            long j13 = ((long) (i10 - i11)) + j12;
            if (j13 > j10) {
                return zzcffVar.zza[(int) ((((long) i11) + j10) - j12)];
            }
            zzcffVar = zzcffVar.zzf;
            Intrinsics.m(zzcffVar);
            j12 = j13;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final short zzl() throws EOFException {
        int iZzj;
        if (this.zzb < 2) {
            throw new EOFException();
        }
        zzcff zzcffVar = this.zza;
        Intrinsics.m(zzcffVar);
        int i10 = zzcffVar.zzb;
        int i11 = zzcffVar.zzc;
        if (i11 - i10 < 2) {
            iZzj = ((zzj() & 255) << 8) | (zzj() & 255);
        } else {
            byte[] bArr = zzcffVar.zza;
            int i12 = (bArr[i10] & 255) << 8;
            int i13 = bArr[i10 + 1] & 255;
            this.zzb -= 2;
            int i14 = i10 + 2;
            if (i14 == i11) {
                this.zza = zzcffVar.zzb();
                zzcfg.zzb(zzcffVar);
            } else {
                zzcffVar.zzb = i14;
            }
            iZzj = i12 | i13;
        }
        return (short) iZzj;
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final int zzm() throws EOFException {
        if (this.zzb < 4) {
            throw new EOFException();
        }
        zzcff zzcffVar = this.zza;
        Intrinsics.m(zzcffVar);
        int i10 = zzcffVar.zzb;
        int i11 = zzcffVar.zzc;
        if (i11 - i10 < 4) {
            return ((zzj() & 255) << 24) | ((zzj() & 255) << 16) | ((zzj() & 255) << 8) | (zzj() & 255);
        }
        byte[] bArr = zzcffVar.zza;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = (bArr[i10 + 1] & 255) << 16;
        int i14 = (bArr[i10 + 2] & 255) << 8;
        this.zzb -= 4;
        int i15 = (bArr[i10 + 3] & 255) | i13 | i12 | i14;
        int i16 = i10 + 4;
        if (i16 != i11) {
            zzcffVar.zzb = i16;
            return i15;
        }
        this.zza = zzcffVar.zzb();
        zzcfg.zzb(zzcffVar);
        return i15;
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    @l
    public final zzcey zzn(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 11);
            sb2.append("byteCount: ");
            sb2.append(j10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (this.zzb < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new zzcey(zzr(j10));
        }
        zzcey zzceyVarZzG = zzG((int) j10);
        zzt(j10);
        return zzceyVarZzG;
    }

    @l
    public final String zzo() {
        return zzp(this.zzb, Charsets.f108688b);
    }

    @l
    public final String zzp(long j10, @l Charset charset) throws EOFException {
        Intrinsics.p(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 11);
            sb2.append("byteCount: ");
            sb2.append(j10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (this.zzb < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        zzcff zzcffVar = this.zza;
        Intrinsics.m(zzcffVar);
        int i10 = zzcffVar.zzb;
        int i11 = zzcffVar.zzc;
        if (((long) i10) + j10 > i11) {
            return new String(zzr(j10), charset);
        }
        int i12 = (int) j10;
        String str = new String(zzcffVar.zza, i10, i12, charset);
        int i13 = i10 + i12;
        zzcffVar.zzb = i13;
        this.zzb -= j10;
        if (i13 == i11) {
            this.zza = zzcffVar.zzb();
            zzcfg.zzb(zzcffVar);
        }
        return str;
    }

    @l
    public final String zzq(long j10) throws EOFException {
        zzcff zzcffVar;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15 = this.zzb;
        long j16 = j15 < Long.MAX_VALUE ? j15 : Long.MAX_VALUE;
        long j17 = 0;
        if (j16 == 0 || (zzcffVar = this.zza) == null) {
            j11 = 0;
            j14 = -1;
            j12 = -1;
        } else if (j15 < 0) {
            while (j15 > 0) {
                zzcffVar = zzcffVar.zzg;
                Intrinsics.m(zzcffVar);
                j15 -= (long) (zzcffVar.zzc - zzcffVar.zzb);
            }
            long j18 = 0;
            loop3: while (j15 < j16) {
                byte[] bArr = zzcffVar.zza;
                j11 = j17;
                j12 = -1;
                int iMin = (int) Math.min(zzcffVar.zzc, (((long) zzcffVar.zzb) + j16) - j15);
                for (int i10 = (int) ((((long) zzcffVar.zzb) + j18) - j15); i10 < iMin; i10++) {
                    if (bArr[i10] == 10) {
                        j13 = i10 - zzcffVar.zzb;
                        j14 = j13 + j15;
                        break loop3;
                    }
                }
                j18 = j15 + ((long) (zzcffVar.zzc - zzcffVar.zzb));
                zzcffVar = zzcffVar.zzf;
                Intrinsics.m(zzcffVar);
                j17 = j11;
                j15 = j18;
            }
            j11 = j17;
            j12 = -1;
            j14 = j12;
        } else {
            j11 = 0;
            j12 = -1;
            j15 = 0;
            while (true) {
                long j19 = ((long) (zzcffVar.zzc - zzcffVar.zzb)) + j15;
                if (j19 > 0) {
                    break;
                }
                zzcffVar = zzcffVar.zzf;
                Intrinsics.m(zzcffVar);
                j15 = j19;
            }
            long j20 = 0;
            loop6: while (j15 < j16) {
                byte[] bArr2 = zzcffVar.zza;
                int iMin2 = (int) Math.min(zzcffVar.zzc, (((long) zzcffVar.zzb) + j16) - j15);
                for (int i11 = (int) ((((long) zzcffVar.zzb) + j20) - j15); i11 < iMin2; i11++) {
                    if (bArr2[i11] == 10) {
                        j13 = i11 - zzcffVar.zzb;
                        j14 = j13 + j15;
                        break loop3;
                    }
                }
                j20 = ((long) (zzcffVar.zzc - zzcffVar.zzb)) + j15;
                zzcffVar = zzcffVar.zzf;
                Intrinsics.m(zzcffVar);
                j15 = j20;
            }
            j14 = j12;
        }
        if (j14 != j12) {
            int i12 = zzcfo.zza;
            if (j14 > j11) {
                long j21 = j14 + j12;
                if (zzk(j21) == 13) {
                    String strZzp = zzp(j21, Charsets.f108688b);
                    zzt(2L);
                    return strZzp;
                }
            }
            String strZzp2 = zzp(j14, Charsets.f108688b);
            zzt(1L);
            return strZzp2;
        }
        zzceu zzceuVar = new zzceu();
        long jMin = Math.min(32L, this.zzb);
        zzceq.zza(this.zzb, 0L, jMin);
        if (jMin != j11) {
            zzceuVar.zzb += jMin;
            zzcff zzcffVar2 = this.zza;
            long j22 = j11;
            while (true) {
                Intrinsics.m(zzcffVar2);
                long j23 = zzcffVar2.zzc - zzcffVar2.zzb;
                if (j22 < j23) {
                    break;
                }
                zzcffVar2 = zzcffVar2.zzf;
                j22 -= j23;
            }
            while (jMin > j11) {
                Intrinsics.m(zzcffVar2);
                zzcff zzcffVarZza = zzcffVar2.zza();
                int i13 = zzcffVarZza.zzb + ((int) j22);
                zzcffVarZza.zzb = i13;
                zzcffVarZza.zzc = Math.min(i13 + ((int) jMin), zzcffVarZza.zzc);
                zzcff zzcffVar3 = zzceuVar.zza;
                if (zzcffVar3 == null) {
                    zzcffVarZza.zzg = zzcffVarZza;
                    zzcffVarZza.zzf = zzcffVarZza;
                    zzceuVar.zza = zzcffVarZza;
                } else {
                    zzcff zzcffVar4 = zzcffVar3.zzg;
                    Intrinsics.m(zzcffVar4);
                    zzcffVar4.zzc(zzcffVarZza);
                }
                jMin -= (long) (zzcffVarZza.zzc - zzcffVarZza.zzb);
                zzcffVar2 = zzcffVar2.zzf;
                j22 = j11;
            }
        }
        long jMin2 = Math.min(this.zzb, Long.MAX_VALUE);
        String strZzg = zzceuVar.zzn(zzceuVar.zzb).zzg();
        StringBuilder sb2 = new StringBuilder(androidx.media3.ui.a.a(String.valueOf(strZzg), String.valueOf(jMin2).length() + 29, 1));
        sb2.append("\\n not found: limit=");
        sb2.append(jMin2);
        sb2.append(" content=");
        throw new EOFException(android.support.v4.media.c.a(sb2, strZzg, "…"));
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    @l
    public final byte[] zzr(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 11);
            sb2.append("byteCount: ");
            sb2.append(j10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (this.zzb < j10) {
            throw new EOFException();
        }
        int i10 = (int) j10;
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int iZzs = zzs(bArr, i11, i10 - i11);
            if (iZzs == -1) {
                throw new EOFException();
            }
            i11 += iZzs;
        }
        return bArr;
    }

    public final int zzs(@l byte[] sink, int i10, int i11) {
        Intrinsics.p(sink, "sink");
        zzceq.zza(sink.length, i10, i11);
        zzcff zzcffVar = this.zza;
        if (zzcffVar == null) {
            return -1;
        }
        int iMin = Math.min(i11, zzcffVar.zzc - zzcffVar.zzb);
        int i12 = zzcffVar.zzb;
        ArraysKt.v0(zzcffVar.zza, sink, i10, i12, i12 + iMin);
        int i13 = zzcffVar.zzb + iMin;
        zzcffVar.zzb = i13;
        this.zzb -= (long) iMin;
        if (i13 != zzcffVar.zzc) {
            return iMin;
        }
        this.zza = zzcffVar.zzb();
        zzcfg.zzb(zzcffVar);
        return iMin;
    }

    @Override // com.google.android.libraries.places.internal.zzcew
    public final void zzt(long j10) throws EOFException {
        while (j10 > 0) {
            zzcff zzcffVar = this.zza;
            if (zzcffVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, zzcffVar.zzc - zzcffVar.zzb);
            long j11 = iMin;
            this.zzb -= j11;
            j10 -= j11;
            int i10 = zzcffVar.zzb + iMin;
            zzcffVar.zzb = i10;
            if (i10 == zzcffVar.zzc) {
                this.zza = zzcffVar.zzb();
                zzcfg.zzb(zzcffVar);
            }
        }
    }

    @l
    public final zzceu zzu(@l zzcey byteString) {
        Intrinsics.p(byteString, "byteString");
        byteString.zzm(this, 0, byteString.zzj());
        return this;
    }

    @l
    public final zzceu zzv(@l String string) {
        Intrinsics.p(string, "string");
        zzw(string, 0, string.length());
        return this;
    }

    @l
    public final zzceu zzw(@l String string, int i10, int i11) {
        Intrinsics.p(string, "string");
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 27);
            sb2.append("endIndex < beginIndex: ");
            sb2.append(i11);
            sb2.append(" < 0");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i11 > string.length()) {
            int length = string.length();
            StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 29 + String.valueOf(length).length());
            sb3.append("endIndex > string.length: ");
            sb3.append(i11);
            sb3.append(" > ");
            sb3.append(length);
            throw new IllegalArgumentException(sb3.toString());
        }
        int i12 = 0;
        while (i12 < i11) {
            int i13 = i12 + 1;
            char cCharAt = string.charAt(i12);
            if (cCharAt < 128) {
                zzcff zzcffVarZzE = zzE(1);
                byte[] bArr = zzcffVarZzE.zza;
                int i14 = zzcffVarZzE.zzc - i12;
                int iMin = Math.min(i11, 8192 - i14);
                bArr[i12 + i14] = (byte) cCharAt;
                i12 = i13;
                while (i12 < iMin) {
                    char cCharAt2 = string.charAt(i12);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i12 + i14] = (byte) cCharAt2;
                    i12++;
                }
                int i15 = zzcffVarZzE.zzc;
                int i16 = (i14 + i12) - i15;
                zzcffVarZzE.zzc = i15 + i16;
                this.zzb += (long) i16;
            } else {
                if (cCharAt < 2048) {
                    zzcff zzcffVarZzE2 = zzE(2);
                    byte[] bArr2 = zzcffVarZzE2.zza;
                    int i17 = zzcffVarZzE2.zzc;
                    bArr2[i17] = (byte) ((cCharAt >> 6) | 192);
                    bArr2[i17 + 1] = (byte) ((cCharAt & '?') | 128);
                    zzcffVarZzE2.zzc = i17 + 2;
                    this.zzb += 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    zzcff zzcffVarZzE3 = zzE(3);
                    byte[] bArr3 = zzcffVarZzE3.zza;
                    int i18 = zzcffVarZzE3.zzc;
                    bArr3[i18] = (byte) ((cCharAt >> '\f') | 224);
                    bArr3[i18 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    bArr3[i18 + 2] = (byte) ((cCharAt & '?') | 128);
                    zzcffVarZzE3.zzc = i18 + 3;
                    this.zzb += 3;
                } else {
                    char cCharAt3 = i13 < i11 ? string.charAt(i13) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 >= 57344) {
                        zzA(63);
                    } else {
                        zzcff zzcffVarZzE4 = zzE(4);
                        byte[] bArr4 = zzcffVarZzE4.zza;
                        int i19 = zzcffVarZzE4.zzc;
                        int i20 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        bArr4[i19] = (byte) ((i20 >> 18) | 240);
                        bArr4[i19 + 1] = (byte) (((i20 >> 12) & 63) | 128);
                        bArr4[i19 + 2] = (byte) (((i20 >> 6) & 63) | 128);
                        bArr4[i19 + 3] = (byte) ((i20 & 63) | 128);
                        zzcffVarZzE4.zzc = i19 + 4;
                        this.zzb += 4;
                        i12 += 2;
                    }
                }
                i12 = i13;
            }
        }
        return this;
    }

    @l
    public final zzceu zzx(int i10) {
        if (i10 < 128) {
            zzA(i10);
            return this;
        }
        if (i10 < 2048) {
            zzcff zzcffVarZzE = zzE(2);
            byte[] bArr = zzcffVarZzE.zza;
            int i11 = zzcffVarZzE.zzc;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            zzcffVarZzE.zzc = i11 + 2;
            this.zzb += 2;
            return this;
        }
        if (i10 >= 55296 && i10 < 57344) {
            zzA(63);
            return this;
        }
        if (i10 < 65536) {
            zzcff zzcffVarZzE2 = zzE(3);
            byte[] bArr2 = zzcffVarZzE2.zza;
            int i12 = zzcffVarZzE2.zzc;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            zzcffVarZzE2.zzc = i12 + 3;
            this.zzb += 3;
            return this;
        }
        if (i10 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(String.valueOf(zzceq.zzc(i10))));
        }
        zzcff zzcffVarZzE3 = zzE(4);
        byte[] bArr3 = zzcffVarZzE3.zza;
        int i13 = zzcffVarZzE3.zzc;
        bArr3[i13] = (byte) ((i10 >> 18) | 240);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
        zzcffVarZzE3.zzc = i13 + 4;
        this.zzb += 4;
        return this;
    }

    @l
    public final zzceu zzy(@l byte[] source) {
        Intrinsics.p(source, "source");
        zzz(source, 0, source.length);
        return this;
    }

    @l
    public final zzceu zzz(@l byte[] source, int i10, int i11) {
        Intrinsics.p(source, "source");
        long j10 = i11;
        zzceq.zza(source.length, i10, j10);
        int i12 = i10;
        while (true) {
            int i13 = i10 + i11;
            if (i12 >= i13) {
                this.zzb += j10;
                return this;
            }
            zzcff zzcffVarZzE = zzE(1);
            int iMin = Math.min(i13 - i12, 8192 - zzcffVarZzE.zzc);
            int i14 = i12 + iMin;
            ArraysKt.v0(source, zzcffVarZzE.zza, zzcffVarZzE.zzc, i12, i14);
            zzcffVarZzE.zzc += iMin;
            i12 = i14;
        }
    }
}