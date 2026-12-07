package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbpp extends zzbny {
    private static final zzbpn zze = new zzbpi();
    private static final zzbpn zzf = new zzbpj();
    private static final zzbpn zzg = new zzbpk();
    private static final zzbpn zzh = new zzbpl();
    private static final zzbpo zzi = new zzbpm();
    private final Deque zza;
    private Deque zzb;
    private int zzc;
    private boolean zzd;

    public zzbpp() {
        new ArrayDeque(2);
        this.zza = new ArrayDeque();
    }

    private final int zzm(zzbpo zzbpoVar, int i10, Object obj, int i11) throws IOException {
        zzd(i10);
        Deque deque = this.zza;
        if (!deque.isEmpty()) {
            zzo();
        }
        while (i10 > 0 && !deque.isEmpty()) {
            zzbxf zzbxfVar = (zzbxf) deque.peek();
            int iMin = Math.min(i10, zzbxfVar.zzf());
            i11 = zzbpoVar.zza(zzbxfVar, iMin, obj, i11);
            i10 -= iMin;
            this.zzc -= iMin;
            zzo();
        }
        if (i10 <= 0) {
            return i11;
        }
        throw new AssertionError("Failed executing read operation");
    }

    private final int zzn(zzbpn zzbpnVar, int i10, Object obj, int i11) {
        try {
            return zzm(zzbpnVar, i10, obj, i11);
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    private final void zzo() {
        if (((zzbxf) this.zza.peek()).zzf() == 0) {
            zzp();
        }
    }

    private final void zzp() {
        if (!this.zzd) {
            ((zzbxf) this.zza.remove()).close();
            return;
        }
        Deque deque = this.zzb;
        Deque deque2 = this.zza;
        deque.add((zzbxf) deque2.remove());
        zzbxf zzbxfVar = (zzbxf) deque2.peek();
        if (zzbxfVar != null) {
            zzbxfVar.zzb();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbny, com.google.android.libraries.places.internal.zzbxf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        while (true) {
            Deque deque = this.zza;
            if (deque.isEmpty()) {
                break;
            } else {
                ((zzbxf) deque.remove()).close();
            }
        }
        if (this.zzb != null) {
            while (!this.zzb.isEmpty()) {
                ((zzbxf) this.zzb.remove()).close();
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbny, com.google.android.libraries.places.internal.zzbxf
    public final boolean zza() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            if (!((zzbxf) it.next()).zza()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzbny, com.google.android.libraries.places.internal.zzbxf
    public final void zzb() {
        if (this.zzb == null) {
            this.zzb = new ArrayDeque(Math.min(this.zza.size(), 16));
        }
        while (!this.zzb.isEmpty()) {
            ((zzbxf) this.zzb.remove()).close();
        }
        this.zzd = true;
        zzbxf zzbxfVar = (zzbxf) this.zza.peek();
        if (zzbxfVar != null) {
            zzbxfVar.zzb();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbny, com.google.android.libraries.places.internal.zzbxf
    public final void zzc() {
        if (!this.zzd) {
            throw new InvalidMarkException();
        }
        Deque deque = this.zza;
        zzbxf zzbxfVar = (zzbxf) deque.peek();
        if (zzbxfVar != null) {
            int iZzf = zzbxfVar.zzf();
            zzbxfVar.zzc();
            this.zzc = (zzbxfVar.zzf() - iZzf) + this.zzc;
        }
        while (true) {
            zzbxf zzbxfVar2 = (zzbxf) this.zzb.pollLast();
            if (zzbxfVar2 == null) {
                return;
            }
            zzbxfVar2.zzc();
            deque.addFirst(zzbxfVar2);
            this.zzc = zzbxfVar2.zzf() + this.zzc;
        }
    }

    public final void zze(zzbxf zzbxfVar) {
        boolean z10 = this.zzd && this.zza.isEmpty();
        if (zzbxfVar instanceof zzbpp) {
            zzbpp zzbppVar = (zzbpp) zzbxfVar;
            while (true) {
                Deque deque = zzbppVar.zza;
                if (deque.isEmpty()) {
                    break;
                } else {
                    this.zza.add((zzbxf) deque.remove());
                }
            }
            this.zzc += zzbppVar.zzc;
            zzbppVar.zzc = 0;
            zzbppVar.close();
        } else {
            this.zza.add(zzbxfVar);
            this.zzc = zzbxfVar.zzf() + this.zzc;
        }
        if (z10) {
            ((zzbxf) this.zza.peek()).zzb();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final int zzf() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final int zzg() {
        return zzn(zze, 1, null, 0);
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzh(int i10) {
        zzn(zzf, i10, null, 0);
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzi(byte[] bArr, int i10, int i11) {
        zzn(zzg, i11, bArr, i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzj(ByteBuffer byteBuffer) {
        zzn(zzh, byteBuffer.remaining(), byteBuffer, 0);
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzk(OutputStream outputStream, int i10) throws IOException {
        zzm(zzi, i10, outputStream, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.libraries.places.internal.zzbxf] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.android.libraries.places.internal.zzbxf] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.libraries.places.internal.zzbpp] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.libraries.places.internal.zzbpp] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // com.google.android.libraries.places.internal.zzbxf
    public final zzbxf zzl(int i10) {
        zzbxf zzbxfVarZzl;
        int i11;
        zzbxf zzbxfVarZzl2;
        ?? r12;
        ?? r02;
        if (i10 <= 0) {
            return zzbxi.zza();
        }
        zzd(i10);
        this.zzc -= i10;
        ?? r03 = 0;
        ?? zzbppVar = 0;
        while (true) {
            Deque deque = this.zza;
            zzbxf zzbxfVar = (zzbxf) deque.peek();
            int iZzf = zzbxfVar.zzf();
            if (iZzf > i10) {
                zzbxfVarZzl2 = zzbxfVar.zzl(i10);
                i11 = 0;
            } else {
                if (this.zzd) {
                    zzbxfVarZzl = zzbxfVar.zzl(iZzf);
                    zzp();
                } else {
                    zzbxfVarZzl = (zzbxf) deque.poll();
                }
                zzbxf zzbxfVar2 = zzbxfVarZzl;
                i11 = i10 - iZzf;
                zzbxfVarZzl2 = zzbxfVar2;
            }
            if (r03 == 0) {
                r02 = zzbxfVarZzl2;
                r12 = zzbppVar;
            } else {
                if (zzbppVar == 0) {
                    zzbppVar = new zzbpp(i11 != 0 ? Math.min(deque.size() + 2, 16) : 2);
                    zzbppVar.zze(r03);
                    r03 = zzbppVar;
                }
                zzbppVar.zze(zzbxfVarZzl2);
                r02 = r03;
                r12 = zzbppVar;
            }
            if (i11 <= 0) {
                return r02;
            }
            i10 = i11;
            r03 = r02;
            zzbppVar = r12;
        }
    }

    public zzbpp(int i10) {
        new ArrayDeque(2);
        this.zza = new ArrayDeque(i10);
    }
}