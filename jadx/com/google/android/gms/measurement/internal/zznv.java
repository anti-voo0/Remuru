package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.m1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzgn;
import com.google.android.gms.internal.measurement.zzlc;
import com.google.android.gms.internal.measurement.zzox;
import com.google.android.gms.internal.measurement.zzpd;
import com.google.android.gms.internal.measurement.zzpo;
import com.google.android.gms.internal.measurement.zzpv;
import com.google.android.gms.internal.measurement.zzqn;
import com.google.android.gms.internal.measurement.zzqs;
import com.google.android.gms.internal.measurement.zzqt;
import com.google.android.gms.internal.measurement.zzqy;
import com.google.android.gms.internal.measurement.zzqz;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.internal.measurement.zzrq;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.android.gms.measurement.internal.zzjc;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zznv implements zzja {
    private static volatile zznv zza;
    private List<Long> zzaa;
    private long zzab;
    private final Map<String, zzjc> zzac;
    private final Map<String, zzaz> zzad;
    private final Map<String, zzb> zzae;
    private zzlh zzaf;
    private String zzag;
    private final zzoo zzah;
    private zzhg zzb;
    private zzgp zzc;
    private zzam zzd;
    private zzgs zze;
    private zznm zzf;
    private zzv zzg;
    private final zzol zzh;
    private zzlf zzi;
    private zzms zzj;
    private final zznq zzk;
    private zzhd zzl;
    private final zzhw zzm;
    private boolean zzn;
    private boolean zzo;

    @m1
    private long zzp;
    private List<Runnable> zzq;
    private final Set<String> zzr;
    private int zzs;
    private int zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private FileLock zzx;
    private FileChannel zzy;
    private List<Long> zzz;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
    private class zza implements zzat {
        zzgn.zzk zza;
        List<Long> zzb;
        List<zzgn.zzf> zzc;
        private long zzd;

        private static long zza(zzgn.zzf zzfVar) {
            return ((zzfVar.zzd() / 1000) / 60) / 60;
        }

        private zza() {
        }

        @Override // com.google.android.gms.measurement.internal.zzat
        public final void zza(zzgn.zzk zzkVar) {
            Preconditions.checkNotNull(zzkVar);
            this.zza = zzkVar;
        }

        @Override // com.google.android.gms.measurement.internal.zzat
        public final boolean zza(long j10, zzgn.zzf zzfVar) {
            Preconditions.checkNotNull(zzfVar);
            if (this.zzc == null) {
                this.zzc = new ArrayList();
            }
            if (this.zzb == null) {
                this.zzb = new ArrayList();
            }
            if (!this.zzc.isEmpty() && zza(this.zzc.get(0)) != zza(zzfVar)) {
                return false;
            }
            long jZzcb = this.zzd + ((long) zzfVar.zzcb());
            zznv.this.zze();
            if (jZzcb >= Math.max(0, zzbj.zzi.zza(null).intValue())) {
                return false;
            }
            this.zzd = jZzcb;
            this.zzc.add(zzfVar);
            this.zzb.add(Long.valueOf(j10));
            int size = this.zzc.size();
            zznv.this.zze();
            return size < Math.max(1, zzbj.zzj.zza(null).intValue());
        }
    }

    private zznv(zzoh zzohVar) {
        this(zzohVar, null);
    }

    @n1
    private final void zzaa() {
        zzl().zzt();
        if (this.zzu || this.zzv || this.zzw) {
            zzj().zzp().zza("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzu), Boolean.valueOf(this.zzv), Boolean.valueOf(this.zzw));
            return;
        }
        zzj().zzp().zza("Stopping uploading service(s)");
        List<Runnable> list = this.zzq;
        if (list == null) {
            return;
        }
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        ((List) Preconditions.checkNotNull(this.zzq)).clear();
    }

    @n1
    private final void zzab() {
        zzl().zzt();
        for (String str : this.zzr) {
            if (zzrl.zza() && zze().zze(str, zzbj.zzcg)) {
                zzj().zzc().zza("Notifying app that trigger URIs are available. App ID", str);
                Intent intent = new Intent();
                intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                intent.setPackage(str);
                this.zzm.zza().sendBroadcast(intent);
            }
        }
        this.zzr.clear();
    }

    @n1
    private final void zzac() {
        long jMax;
        long jMax2;
        zzl().zzt();
        zzs();
        if (this.zzp > 0) {
            long jAbs = 3600000 - Math.abs(zzb().elapsedRealtime() - this.zzp);
            if (jAbs > 0) {
                zzj().zzp().zza("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                zzy().zzb();
                zzz().zzu();
                return;
            }
            this.zzp = 0L;
        }
        if (!this.zzm.zzaf() || !zzad()) {
            zzj().zzp().zza("Nothing to upload or uploading impossible");
            zzy().zzb();
            zzz().zzu();
            return;
        }
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        zze();
        long jMax3 = Math.max(0L, zzbj.zzab.zza(null).longValue());
        boolean z10 = zzf().zzz() || zzf().zzy();
        if (z10) {
            String strZzu = zze().zzu();
            if (TextUtils.isEmpty(strZzu) || ".none.".equals(strZzu)) {
                zze();
                jMax = Math.max(0L, zzbj.zzv.zza(null).longValue());
            } else {
                zze();
                jMax = Math.max(0L, zzbj.zzw.zza(null).longValue());
            }
        } else {
            zze();
            jMax = Math.max(0L, zzbj.zzu.zza(null).longValue());
        }
        long jZza = this.zzj.zzd.zza();
        long jZza2 = this.zzj.zze.zza();
        long j10 = 0;
        long jMax4 = Math.max(zzf().c_(), zzf().d_());
        if (jMax4 == 0) {
            jMax2 = 0;
        } else {
            long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
            long jAbs3 = jCurrentTimeMillis - Math.abs(jZza - jCurrentTimeMillis);
            long jAbs4 = jCurrentTimeMillis - Math.abs(jZza2 - jCurrentTimeMillis);
            long jMax5 = Math.max(jAbs3, jAbs4);
            long jMin = jAbs2 + jMax3;
            if (z10 && jMax5 > 0) {
                jMin = Math.min(jAbs2, jMax5) + jMax;
            }
            jMax2 = !zzp().zza(jMax5, jMax) ? jMax5 + jMax : jMin;
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i10 = 0;
                while (true) {
                    zze();
                    if (i10 >= Math.min(20, Math.max(0, zzbj.zzad.zza(null).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    zze();
                    jMax2 += Math.max(j10, zzbj.zzac.zza(null).longValue()) * (1 << i10);
                    if (jMax2 > jAbs4) {
                        break;
                    }
                    i10++;
                    j10 = 0;
                }
            }
            j10 = 0;
        }
        if (jMax2 == j10) {
            zzj().zzp().zza("Next upload time is 0");
            zzy().zzb();
            zzz().zzu();
            return;
        }
        if (!zzh().zzu()) {
            zzj().zzp().zza("No network");
            zzy().zza();
            zzz().zzu();
            return;
        }
        long jZza3 = this.zzj.zzc.zza();
        zze();
        long jMax6 = Math.max(0L, zzbj.zzs.zza(null).longValue());
        if (!zzp().zza(jZza3, jMax6)) {
            jMax2 = Math.max(jMax2, jZza3 + jMax6);
        }
        zzy().zzb();
        long jCurrentTimeMillis2 = jMax2 - zzb().currentTimeMillis();
        if (jCurrentTimeMillis2 <= 0) {
            zze();
            jCurrentTimeMillis2 = Math.max(0L, zzbj.zzx.zza(null).longValue());
            this.zzj.zzd.zza(zzb().currentTimeMillis());
        }
        zzj().zzp().zza("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis2));
        zzz().zza(jCurrentTimeMillis2);
    }

    private final boolean zzad() {
        zzl().zzt();
        zzs();
        return zzf().zzx() || !TextUtils.isEmpty(zzf().f_());
    }

    @n1
    @m1
    private final boolean zzae() {
        zzl().zzt();
        return this.zzz != null;
    }

    @n1
    @m1
    private final boolean zzaf() {
        zzl().zzt();
        FileLock fileLock = this.zzx;
        if (fileLock != null && fileLock.isValid()) {
            zzj().zzp().zza("Storage concurrent access okay");
            return true;
        }
        try {
            FileChannel channel = new RandomAccessFile(new File(com.google.android.gms.internal.measurement.zzcf.zza().zza(this.zzm.zza().getFilesDir(), "google_app_measurement.db")), "rw").getChannel();
            this.zzy = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.zzx = fileLockTryLock;
            if (fileLockTryLock != null) {
                zzj().zzp().zza("Storage concurrent access okay");
                return true;
            }
            zzj().zzg().zza("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e10) {
            zzj().zzg().zza("Failed to acquire storage lock", e10);
            return false;
        } catch (IOException e11) {
            zzj().zzg().zza("Failed to access storage lock file", e11);
            return false;
        } catch (OverlappingFileLockException e12) {
            zzj().zzu().zza("Storage lock already acquired", e12);
            return false;
        }
    }

    @n1
    private final zzp zzc(String str) {
        zzh zzhVarZze = zzf().zze(str);
        if (zzhVarZze == null || TextUtils.isEmpty(zzhVarZze.zzaf())) {
            zzj().zzc().zza("No app data available; dropping", str);
            return null;
        }
        Boolean boolZza = zza(zzhVarZze);
        if (boolZza == null || boolZza.booleanValue()) {
            return new zzp(str, zzhVarZze.zzah(), zzhVarZze.zzaf(), zzhVarZze.zze(), zzhVarZze.zzae(), zzhVarZze.zzq(), zzhVarZze.zzn(), (String) null, zzhVarZze.zzar(), false, zzhVarZze.zzag(), zzhVarZze.zzd(), 0L, 0, zzhVarZze.zzaq(), false, zzhVarZze.zzaa(), zzhVarZze.zzx(), zzhVarZze.zzo(), zzhVarZze.zzan(), (String) null, zzb(str).zzh(), "", (String) null, zzhVarZze.zzat(), zzhVarZze.zzw(), zzb(str).zza(), zzd(str).zzf(), zzhVarZze.zza(), zzhVarZze.zzf(), zzhVarZze.zzam(), zzhVarZze.zzak());
        }
        zzj().zzg().zza("App version does not match; dropping. appId", zzgi.zza(str));
        return null;
    }

    private final long zzx() {
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        zzms zzmsVar = this.zzj;
        zzmsVar.zzal();
        zzmsVar.zzt();
        long jZza = zzmsVar.zzf.zza();
        if (jZza == 0) {
            jZza = ((long) zzmsVar.zzq().zzv().nextInt(86400000)) + 1;
            zzmsVar.zzf.zza(jZza);
        }
        return ((((jCurrentTimeMillis + jZza) / 1000) / 60) / 60) / 24;
    }

    private final zzgs zzy() {
        zzgs zzgsVar = this.zze;
        if (zzgsVar != null) {
            return zzgsVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    private final zznm zzz() {
        return (zznm) zza(this.zzf);
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    public final Clock zzb() {
        return ((zzhw) Preconditions.checkNotNull(this.zzm)).zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    public final zzac zzd() {
        return this.zzm.zzd();
    }

    public final zzah zze() {
        return ((zzhw) Preconditions.checkNotNull(this.zzm)).zzf();
    }

    public final zzam zzf() {
        return (zzam) zza(this.zzd);
    }

    public final zzgh zzg() {
        return this.zzm.zzk();
    }

    public final zzgp zzh() {
        return (zzgp) zza(this.zzc);
    }

    public final zzhg zzi() {
        return (zzhg) zza(this.zzb);
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    public final zzgi zzj() {
        return ((zzhw) Preconditions.checkNotNull(this.zzm)).zzj();
    }

    final zzhw zzk() {
        return this.zzm;
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    public final zzhp zzl() {
        return ((zzhw) Preconditions.checkNotNull(this.zzm)).zzl();
    }

    public final zzlf zzm() {
        return (zzlf) zza(this.zzi);
    }

    public final zzms zzn() {
        return this.zzj;
    }

    public final zznq zzo() {
        return this.zzk;
    }

    public final zzol zzp() {
        return (zzol) zza(this.zzh);
    }

    public final zzop zzq() {
        return ((zzhw) Preconditions.checkNotNull(this.zzm)).zzt();
    }

    @n1
    final void zzr() {
        zzl().zzt();
        zzs();
        if (this.zzo) {
            return;
        }
        this.zzo = true;
        if (zzaf()) {
            int iZza = zza(this.zzy);
            int iZzab = this.zzm.zzh().zzab();
            zzl().zzt();
            if (iZza > iZzab) {
                zzj().zzg().zza("Panic: can't downgrade version. Previous, current version", Integer.valueOf(iZza), Integer.valueOf(iZzab));
            } else if (iZza < iZzab) {
                if (zza(iZzab, this.zzy)) {
                    zzj().zzp().zza("Storage version upgraded. Previous, current version", Integer.valueOf(iZza), Integer.valueOf(iZzab));
                } else {
                    zzj().zzg().zza("Storage version upgrade failed. Previous, current version", Integer.valueOf(iZza), Integer.valueOf(iZzab));
                }
            }
        }
    }

    final void zzs() {
        if (!this.zzn) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    final void zzt() {
        this.zzt++;
    }

    final void zzu() {
        this.zzs++;
    }

    @n1
    protected final void zzv() {
        int iDelete;
        zzl().zzt();
        zzf().zzv();
        zzam zzamVarZzf = zzf();
        zzamVarZzf.zzt();
        zzamVarZzf.zzal();
        if (zzamVarZzf.zzaa()) {
            zzfz<Long> zzfzVar = zzbj.zzbh;
            if (zzfzVar.zza(null).longValue() != 0 && (iDelete = zzamVarZzf.e_().delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(zzamVarZzf.zzb().currentTimeMillis()), String.valueOf(zzfzVar.zza(null))})) > 0) {
                zzamVarZzf.zzj().zzp().zza("Deleted stale trigger uris. rowsDeleted", Integer.valueOf(iDelete));
            }
        }
        if (this.zzj.zzd.zza() == 0) {
            this.zzj.zzd.zza(zzb().currentTimeMillis());
        }
        zzac();
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x0559  */
    @n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzw() throws Throwable {
        boolean z10;
        Boolean boolZzab;
        zzh zzhVarZze;
        Object obj;
        String string;
        zzns zznsVar;
        boolean z11;
        List<Pair<zzgn.zzk, Long>> list;
        int i10;
        String strZzan;
        zzl().zzt();
        zzs();
        this.zzw = true;
        boolean z12 = false;
        try {
            boolZzab = this.zzm.zzr().zzab();
        } catch (Throwable th) {
            th = th;
            z10 = false;
        }
        try {
            if (boolZzab == null) {
                zzj().zzu().zza("Upload data called on the client side before use of service was decided");
                this.zzw = false;
                zzaa();
                return;
            }
            if (boolZzab.booleanValue()) {
                zzj().zzg().zza("Upload called in the client side when service should be used");
                this.zzw = false;
                zzaa();
                return;
            }
            if (this.zzp > 0) {
                zzac();
                this.zzw = false;
                zzaa();
                return;
            }
            if (zzae()) {
                zzj().zzp().zza("Uploading requested multiple times");
                this.zzw = false;
                zzaa();
                return;
            }
            if (!zzh().zzu()) {
                zzj().zzp().zza("Network not connected, ignoring upload request");
                zzac();
                this.zzw = false;
                zzaa();
                return;
            }
            long jCurrentTimeMillis = zzb().currentTimeMillis();
            int iZzb = zze().zzb((String) null, zzbj.zzau);
            zze();
            long jZzh = jCurrentTimeMillis - zzah.zzh();
            for (int i11 = 0; i11 < iZzb && zza((String) null, jZzh); i11++) {
            }
            if (zzrl.zza()) {
                zzab();
            }
            long jZza = this.zzj.zzd.zza();
            if (jZza != 0) {
                zzj().zzc().zza("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jCurrentTimeMillis - jZza)));
            }
            String strF_ = zzf().f_();
            if (TextUtils.isEmpty(strF_)) {
                this.zzab = -1L;
                zzam zzamVarZzf = zzf();
                zze();
                String strZza = zzamVarZzf.zza(jCurrentTimeMillis - zzah.zzh());
                if (!TextUtils.isEmpty(strZza) && (zzhVarZze = zzf().zze(strZza)) != null) {
                    zzb(zzhVarZze);
                }
            } else {
                if (this.zzab == -1) {
                    this.zzab = zzf().b_();
                }
                List<Pair<zzgn.zzk, Long>> listZza = zzf().zza(strF_, zze().zzb(strF_, zzbj.zzg), Math.max(0, zze().zzb(strF_, zzbj.zzh)));
                if (!listZza.isEmpty()) {
                    if (zzb(strF_).zzi()) {
                        Iterator<Pair<zzgn.zzk, Long>> it = listZza.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                strZzan = null;
                                break;
                            }
                            zzgn.zzk zzkVar = (zzgn.zzk) it.next().first;
                            if (!zzkVar.zzan().isEmpty()) {
                                strZzan = zzkVar.zzan();
                                break;
                            }
                        }
                        if (strZzan != null) {
                            int i12 = 0;
                            while (true) {
                                if (i12 >= listZza.size()) {
                                    break;
                                }
                                zzgn.zzk zzkVar2 = (zzgn.zzk) listZza.get(i12).first;
                                if (!zzkVar2.zzan().isEmpty() && !zzkVar2.zzan().equals(strZzan)) {
                                    listZza = listZza.subList(0, i12);
                                    break;
                                }
                                i12++;
                            }
                        }
                    }
                    zzgn.zzj.zza zzaVarZzb = zzgn.zzj.zzb();
                    int size = listZza.size();
                    ArrayList arrayList = new ArrayList(listZza.size());
                    boolean z13 = zze().zzj(strF_) && zzb(strF_).zzi();
                    boolean zZzi = zzb(strF_).zzi();
                    boolean zZzj = zzb(strF_).zzj();
                    boolean z14 = zzrq.zza() && zze().zze(strF_, zzbj.zzbv);
                    zzns zznsVarZza = this.zzk.zza(strF_);
                    int i13 = 0;
                    while (i13 < size) {
                        zzgn.zzk.zza zzaVar = (zzgn.zzk.zza) ((zzgn.zzk) listZza.get(i13).first).zzcd();
                        arrayList.add((Long) listZza.get(i13).second);
                        zze();
                        boolean z15 = z13;
                        boolean z16 = zZzi;
                        zzaVar.zzl(102001L).zzk(jCurrentTimeMillis).zzd(z12);
                        if (!z15) {
                            zzaVar.zzk();
                        }
                        if (!z16) {
                            zzaVar.zzq();
                            zzaVar.zzn();
                        }
                        if (!zZzj) {
                            zzaVar.zzh();
                        }
                        zza(strF_, zzaVar);
                        if (!z14) {
                            zzaVar.zzr();
                        }
                        if (zzpd.zza() && zze().zza(zzbj.zzdd) && !zZzj) {
                            zzaVar.zzi();
                        }
                        if (zzpo.zza() && zze().zza(zzbj.zzcr)) {
                            String strZzz = zzaVar.zzz();
                            if (TextUtils.isEmpty(strZzz) || strZzz.equals("00000000-0000-0000-0000-000000000000")) {
                                ArrayList arrayList2 = new ArrayList(zzaVar.zzaa());
                                Iterator it2 = arrayList2.iterator();
                                z11 = z15;
                                boolean z17 = z12;
                                boolean z18 = z17;
                                Long lValueOf = null;
                                Long lValueOf2 = null;
                                while (it2.hasNext()) {
                                    List<Pair<zzgn.zzk, Long>> list2 = listZza;
                                    zzgn.zzf zzfVar = (zzgn.zzf) it2.next();
                                    int i14 = size;
                                    Iterator it3 = it2;
                                    if ("_fx".equals(zzfVar.zzg())) {
                                        it3.remove();
                                        size = i14;
                                        listZza = list2;
                                        it2 = it3;
                                        z17 = true;
                                        z18 = true;
                                    } else {
                                        if ("_f".equals(zzfVar.zzg())) {
                                            if (zze().zza(zzbj.zzcz)) {
                                                zzp();
                                                zzgn.zzh zzhVarZza = zzol.zza(zzfVar, "_pfo");
                                                if (zzhVarZza != null) {
                                                    lValueOf2 = Long.valueOf(zzhVarZza.zzd());
                                                }
                                                zzp();
                                                zzgn.zzh zzhVarZza2 = zzol.zza(zzfVar, "_uwa");
                                                if (zzhVarZza2 != null) {
                                                    lValueOf = Long.valueOf(zzhVarZza2.zzd());
                                                }
                                            }
                                            z18 = true;
                                        }
                                        size = i14;
                                        listZza = list2;
                                        it2 = it3;
                                    }
                                }
                                list = listZza;
                                i10 = size;
                                if (z17) {
                                    zzaVar.zzl();
                                    zzaVar.zzb(arrayList2);
                                }
                                if (z18) {
                                    zza(zzaVar.zzt(), true, lValueOf2, lValueOf);
                                }
                            } else {
                                z11 = z15;
                                list = listZza;
                                i10 = size;
                            }
                            if (zzaVar.zzc() == 0) {
                                i13++;
                                zZzi = z16;
                                z13 = z11;
                                size = i10;
                                listZza = list;
                                z12 = false;
                            }
                        } else {
                            z11 = z15;
                            list = listZza;
                            i10 = size;
                        }
                        if (zze().zze(strF_, zzbj.zzbl)) {
                            zzaVar.zza(zzp().zza(((zzgn.zzk) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai())).zzca()));
                        }
                        if (zzrw.zza() && zze().zza(zzbj.zzbw)) {
                            zzq();
                            if (zzop.zzf(strF_) && zznsVarZza.zza() == zznt.SGTM) {
                                zzaVar.zzk();
                            }
                        }
                        zzaVarZzb.zza(zzaVar);
                        i13++;
                        zZzi = z16;
                        z13 = z11;
                        size = i10;
                        listZza = list;
                        z12 = false;
                    }
                    int i15 = size;
                    if (zzpo.zza() && zze().zza(zzbj.zzcr) && zzaVarZzb.zza() == 0) {
                        zza(arrayList);
                        zza(false, 204, null, null, strF_, Collections.EMPTY_LIST);
                        this.zzw = false;
                        zzaa();
                        return;
                    }
                    zzgn.zzj zzjVar = (zzgn.zzj) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZzb.zzai());
                    ArrayList arrayList3 = new ArrayList();
                    if (zze().zza(zzbj.zzbw)) {
                        zzq();
                        if (zzop.zzf(strF_) && zznsVarZza.zza() == zznt.SGTM) {
                            Iterator it4 = ((zzgn.zzj) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZzb.zzai())).zzf().iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    if (((zzgn.zzk) it4.next()).zzbh()) {
                                        string = UUID.randomUUID().toString();
                                        break;
                                    }
                                } else {
                                    string = null;
                                    break;
                                }
                            }
                            zzgn.zzj zzjVar2 = (zzgn.zzj) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZzb.zzai());
                            zzl().zzt();
                            zzs();
                            zzgn.zzj.zza zzaVarZza = zzgn.zzj.zza(zzjVar2);
                            if (!TextUtils.isEmpty(string)) {
                                zzaVarZza.zza(string);
                            }
                            String strZzf = zzi().zzf(strF_);
                            if (!TextUtils.isEmpty(strZzf)) {
                                zzaVarZza.zzb(strZzf);
                            }
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it5 = zzjVar2.zzf().iterator();
                            while (it5.hasNext()) {
                                zzgn.zzk.zza zzaVarZza2 = zzgn.zzk.zza((zzgn.zzk) it5.next());
                                zzaVarZza2.zzk();
                                arrayList4.add((zzgn.zzk) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZza2.zzai()));
                            }
                            zzaVarZza.zzb();
                            zzaVarZza.zza(arrayList4);
                            zzj().zzp().zza("Processed MeasurementBatch for sGTM with sgtmJoinId", zzaVarZza.zzc());
                            zzgn.zzj zzjVar3 = (zzgn.zzj) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZza.zzai());
                            if (TextUtils.isEmpty(string) || !zze().zza(zzbj.zzca)) {
                                obj = null;
                            } else {
                                zzgn.zzj zzjVar4 = (zzgn.zzj) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZzb.zzai());
                                zzl().zzt();
                                zzs();
                                zzgn.zzj.zza zzaVarZzb2 = zzgn.zzj.zzb();
                                zzj().zzp().zza("Processing Google Signal, sgtmJoinId", zzjVar4.zzd());
                                zzaVarZzb2.zza(string);
                                for (zzgn.zzk zzkVar3 : zzjVar4.zzf()) {
                                    zzaVarZzb2.zza(zzgn.zzk.zzw().zzj(zzkVar3.zzah()).zzg(zzkVar3.zzd()));
                                }
                                zzgn.zzj zzjVar5 = (zzgn.zzj) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZzb2.zzai());
                                String strZzf2 = this.zzk.zzm().zzf(strF_);
                                if (TextUtils.isEmpty(strZzf2)) {
                                    obj = null;
                                    zznsVar = new zzns(zzbj.zzr.zza(null), zznt.GOOGLE_SIGNAL);
                                } else {
                                    Uri uri = Uri.parse(zzbj.zzr.zza(null));
                                    Uri.Builder builderBuildUpon = uri.buildUpon();
                                    builderBuildUpon.authority(strZzf2 + "." + uri.getAuthority());
                                    zznsVar = new zzns(builderBuildUpon.build().toString(), zznt.GOOGLE_SIGNAL);
                                    obj = null;
                                }
                                arrayList3.add(Pair.create(zzjVar5, zznsVar));
                            }
                            zzjVar = zzjVar3;
                        } else {
                            obj = null;
                        }
                        Object objZza = zzj().zza(2) ? zzp().zza(zzjVar) : obj;
                        zzp();
                        byte[] bArrZzca = zzjVar.zzca();
                        try {
                            zza(arrayList);
                            this.zzj.zze.zza(jCurrentTimeMillis);
                            zzj().zzp().zza("Uploading data. app, uncompressed size, data", i15 > 0 ? zzaVarZzb.zza(0).zzz() : "?", Integer.valueOf(bArrZzca.length), objZza);
                            this.zzv = true;
                            try {
                                zzh().zza(strF_, new URL(zznsVarZza.zzb()), bArrZzca, zznsVarZza.zzc(), new zznw(this, strF_, arrayList3));
                            } catch (MalformedURLException unused) {
                                strF_ = strF_;
                                zzj().zzg().zza("Failed to parse upload URL. Not uploading. appId", zzgi.zza(strF_), zznsVarZza.zzb());
                            }
                        } catch (MalformedURLException unused2) {
                        }
                    }
                }
            }
            this.zzw = false;
            zzaa();
        } catch (Throwable th2) {
            th = th2;
            z10 = false;
            this.zzw = z10;
            zzaa();
            throw th;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
    private class zzb {
        final String zza;
        long zzb;

        private zzb(zznv zznvVar) {
            this(zznvVar, zznvVar.zzq().zzp());
        }

        private zzb(zznv zznvVar, String str) {
            this.zza = str;
            this.zzb = zznvVar.zzb().elapsedRealtime();
        }
    }

    private zznv(zzoh zzohVar, zzhw zzhwVar) {
        this.zzn = false;
        this.zzr = new HashSet();
        this.zzah = new zzoa(this);
        Preconditions.checkNotNull(zzohVar);
        this.zzm = zzhw.zza(zzohVar.zza, null, null);
        this.zzab = -1L;
        this.zzk = new zznq(this);
        zzol zzolVar = new zzol(this);
        zzolVar.zzam();
        this.zzh = zzolVar;
        zzgp zzgpVar = new zzgp(this);
        zzgpVar.zzam();
        this.zzc = zzgpVar;
        zzhg zzhgVar = new zzhg(this);
        zzhgVar.zzam();
        this.zzb = zzhgVar;
        this.zzac = new HashMap();
        this.zzad = new HashMap();
        this.zzae = new HashMap();
        zzl().zzb(new zznx(this, zzohVar));
    }

    private final int zza(String str, zzai zzaiVar) {
        zzh zzhVarZze;
        if (this.zzb.zzb(str) == null) {
            zzaiVar.zza(zzjc.zza.AD_PERSONALIZATION, zzal.FAILSAFE);
            return 1;
        }
        if (zzox.zza() && zze().zza(zzbj.zzcw) && (zzhVarZze = zzf().zze(str)) != null && zzd.zza(zzhVarZze.zzak()).zza() == zzjb.POLICY) {
            zzhg zzhgVar = this.zzb;
            zzjc.zza zzaVar = zzjc.zza.AD_PERSONALIZATION;
            zzjb zzjbVarZza = zzhgVar.zza(str, zzaVar);
            if (zzjbVarZza != zzjb.UNINITIALIZED) {
                zzaiVar.zza(zzaVar, zzal.REMOTE_ENFORCED_DEFAULT);
                return zzjbVarZza == zzjb.GRANTED ? 0 : 1;
            }
        }
        zzjc.zza zzaVar2 = zzjc.zza.AD_PERSONALIZATION;
        zzaiVar.zza(zzaVar2, zzal.REMOTE_DEFAULT);
        return this.zzb.zzc(str, zzaVar2) ? 0 : 1;
    }

    @n1
    private final zzaz zzd(String str) {
        zzl().zzt();
        zzs();
        zzaz zzazVar = this.zzad.get(str);
        if (zzazVar != null) {
            return zzazVar;
        }
        zzaz zzazVarZzg = zzf().zzg(str);
        this.zzad.put(str, zzazVarZzg);
        return zzazVarZzg;
    }

    private final Boolean zzh(zzp zzpVar) {
        Boolean bool = zzpVar.zzq;
        if (zzox.zza() && zze().zza(zzbj.zzcw) && !TextUtils.isEmpty(zzpVar.zzad)) {
            int i10 = zzoc.zza[zzd.zza(zzpVar.zzad).zza().ordinal()];
            if (i10 == 1) {
                return null;
            }
            if (i10 == 2) {
                return Boolean.FALSE;
            }
            if (i10 == 3) {
                return Boolean.TRUE;
            }
            if (i10 == 4) {
                return null;
            }
        }
        return bool;
    }

    private static boolean zzi(zzp zzpVar) {
        return (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzp)) ? false : true;
    }

    @n1
    final zzjc zzb(String str) {
        zzl().zzt();
        zzs();
        zzjc zzjcVarZzi = this.zzac.get(str);
        if (zzjcVarZzi == null) {
            zzjcVarZzi = zzf().zzi(str);
            if (zzjcVarZzi == null) {
                zzjcVarZzi = zzjc.zza;
            }
            zza(str, zzjcVarZzi);
        }
        return zzjcVarZzi;
    }

    @n1
    @m1(otherwise = 4)
    final void zze(zzp zzpVar) {
        if (this.zzz != null) {
            ArrayList arrayList = new ArrayList();
            this.zzaa = arrayList;
            arrayList.addAll(this.zzz);
        }
        zzam zzamVarZzf = zzf();
        String str = (String) Preconditions.checkNotNull(zzpVar.zza);
        Preconditions.checkNotEmpty(str);
        zzamVarZzf.zzt();
        zzamVarZzf.zzal();
        try {
            SQLiteDatabase sQLiteDatabaseE_ = zzamVarZzf.e_();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseE_.delete("apps", "app_id=?", strArr) + sQLiteDatabaseE_.delete("events", "app_id=?", strArr) + sQLiteDatabaseE_.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseE_.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseE_.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseE_.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseE_.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseE_.delete("queue", "app_id=?", strArr) + sQLiteDatabaseE_.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseE_.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseE_.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseE_.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseE_.delete("upload_queue", "app_id=?", strArr);
            if (iDelete > 0) {
                zzamVarZzf.zzj().zzp().zza("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e10) {
            zzamVarZzf.zzj().zzg().zza("Error resetting analytics data. appId, error", zzgi.zza(str), e10);
        }
        if (zzpVar.zzh) {
            zzd(zzpVar);
        }
    }

    @n1
    final void zzf(zzp zzpVar) {
        zzl().zzt();
        zzs();
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzaz zzazVarZza = zzaz.zza(zzpVar.zzz);
        zzj().zzp().zza("Setting DMA consent for package", zzpVar.zza, zzazVarZza);
        String str = zzpVar.zza;
        zzl().zzt();
        zzs();
        zzjb zzjbVarZzc = zzaz.zza(zza(str), 100).zzc();
        this.zzad.put(str, zzazVarZza);
        zzf().zza(str, zzazVarZza);
        zzjb zzjbVarZzc2 = zzaz.zza(zza(str), 100).zzc();
        zzl().zzt();
        zzs();
        zzjb zzjbVar = zzjb.DENIED;
        boolean z10 = zzjbVarZzc == zzjbVar && zzjbVarZzc2 == zzjb.GRANTED;
        boolean z11 = zzjbVarZzc == zzjb.GRANTED && zzjbVarZzc2 == zzjbVar;
        if (zze().zza(zzbj.zzcp)) {
            z10 = z10 || z11;
        }
        if (z10) {
            zzj().zzp().zza("Generated _dcu event for", str);
            Bundle bundle = new Bundle();
            if (zzf().zza(zzx(), str, false, false, false, false, false, false).zzf < zze().zzb(str, zzbj.zzay)) {
                bundle.putLong("_r", 1L);
                zzj().zzp().zza("_dcu realtime event count", str, Long.valueOf(zzf().zza(zzx(), str, false, false, false, false, false, true).zzf));
            }
            this.zzah.zza(str, "_dcu", bundle);
        }
    }

    @n1
    final void zzg(zzp zzpVar) {
        zzl().zzt();
        zzs();
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzjc zzjcVarZza = zzjc.zza(zzpVar.zzt, zzpVar.zzy);
        zzjc zzjcVarZzb = zzb(zzpVar.zza);
        zzj().zzp().zza("Setting storage consent for package", zzpVar.zza, zzjcVarZza);
        zza(zzpVar.zza, zzjcVarZza);
        if (!(zzpd.zza() && zze().zza(zzbj.zzdc)) && zzjcVarZza.zzc(zzjcVarZzb)) {
            zze(zzpVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0200 A[Catch: all -> 0x00c1, TryCatch #1 {all -> 0x00c1, blocks: (B:24:0x00a6, B:26:0x00b6, B:43:0x00f7, B:45:0x0109, B:47:0x011e, B:48:0x0144, B:50:0x01a1, B:53:0x01b4, B:56:0x01c8, B:58:0x01d3, B:63:0x01e4, B:66:0x01f2, B:70:0x01fd, B:72:0x0200, B:73:0x0221, B:75:0x0226, B:80:0x0245, B:84:0x025d, B:86:0x0281, B:89:0x0289, B:91:0x0298, B:120:0x037e, B:122:0x03aa, B:123:0x03ad, B:125:0x03d5, B:163:0x0499, B:164:0x049c, B:174:0x051c, B:127:0x03ea, B:132:0x040f, B:134:0x0417, B:136:0x041d, B:140:0x042f, B:144:0x043d, B:148:0x0448, B:141:0x0435, B:149:0x0455, B:154:0x047a, B:156:0x0482, B:158:0x048a, B:160:0x0490, B:152:0x0466, B:130:0x03fb, B:92:0x02a9, B:94:0x02d4, B:95:0x02e5, B:97:0x02ec, B:99:0x02f2, B:101:0x02fc, B:103:0x0302, B:105:0x0308, B:107:0x030e, B:108:0x0313, B:114:0x0337, B:116:0x033b, B:117:0x034f, B:118:0x035f, B:119:0x036f, B:167:0x04b7, B:169:0x04e5, B:170:0x04e8, B:171:0x04fe, B:173:0x0502, B:77:0x0235, B:32:0x00c6, B:36:0x00d5, B:38:0x00e4, B:40:0x00ee, B:42:0x00f4), top: B:181:0x00a6, inners: #0, #2, #3, #4 }] */
    @n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzd(zzp zzpVar) {
        zzbd zzbdVarZzd;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        long j10;
        boolean z10;
        long j11;
        boolean z11;
        String strZzaf;
        zzl().zzt();
        zzs();
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        if (zzi(zzpVar)) {
            zzh zzhVarZze = zzf().zze(zzpVar.zza);
            if (zzhVarZze != null && TextUtils.isEmpty(zzhVarZze.zzah()) && !TextUtils.isEmpty(zzpVar.zzb)) {
                zzhVarZze.zzd(0L);
                zzf().zza(zzhVarZze, false, false);
                zzi().zzj(zzpVar.zza);
            }
            if (!zzpVar.zzh) {
                zza(zzpVar);
                return;
            }
            long jCurrentTimeMillis = zzpVar.zzl;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = zzb().currentTimeMillis();
            }
            long j12 = jCurrentTimeMillis;
            this.zzm.zzg().zzm();
            int i10 = zzpVar.zzm;
            if (i10 != 0 && i10 != 1) {
                zzj().zzu().zza("Incorrect app type, assuming installed app. appId, appType", zzgi.zza(zzpVar.zza), Integer.valueOf(i10));
                i10 = 0;
            }
            zzf().zzp();
            try {
                zzom zzomVarZze = zzf().zze(zzpVar.zza, "_npa");
                Boolean boolZzh = zzh(zzpVar);
                if (zzomVarZze == null || "auto".equals(zzomVarZze.zzb)) {
                    if (boolZzh != null) {
                        zzok zzokVar = new zzok("_npa", j12, Long.valueOf(boolZzh.booleanValue() ? 1L : 0L), "auto");
                        if (zzomVarZze == null || !zzomVarZze.zze.equals(zzokVar.zzc)) {
                            zza(zzokVar, zzpVar);
                        }
                    } else if (zzomVarZze != null) {
                        zza("_npa", zzpVar);
                    }
                }
                zzh zzhVarZze2 = zzf().zze((String) Preconditions.checkNotNull(zzpVar.zza));
                if (zzhVarZze2 != null) {
                    zzq();
                    if (zzop.zza(zzpVar.zzb, zzhVarZze2.zzah(), zzpVar.zzp, zzhVarZze2.zzaa())) {
                        zzj().zzu().zza("New GMP App Id passed in. Removing cached database data. appId", zzgi.zza(zzhVarZze2.zzac()));
                        zzam zzamVarZzf = zzf();
                        String strZzac = zzhVarZze2.zzac();
                        zzamVarZzf.zzal();
                        zzamVarZzf.zzt();
                        Preconditions.checkNotEmpty(strZzac);
                        try {
                            SQLiteDatabase sQLiteDatabaseE_ = zzamVarZzf.e_();
                            String[] strArr = {strZzac};
                            int iDelete = sQLiteDatabaseE_.delete("events", "app_id=?", strArr) + sQLiteDatabaseE_.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseE_.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseE_.delete("apps", "app_id=?", strArr) + sQLiteDatabaseE_.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseE_.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseE_.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseE_.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseE_.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseE_.delete("consent_settings", "app_id=?", strArr) + sQLiteDatabaseE_.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseE_.delete("trigger_uris", "app_id=?", strArr);
                            if (iDelete > 0) {
                                zzamVarZzf.zzj().zzp().zza("Deleted application data. app, records", strZzac, Integer.valueOf(iDelete));
                            }
                        } catch (SQLiteException e10) {
                            zzamVarZzf.zzj().zzg().zza("Error deleting application data. appId, error", zzgi.zza(strZzac), e10);
                        }
                        zzhVarZze2 = null;
                    }
                }
                if (zzhVarZze2 != null) {
                    if (zzhVarZze2.zze() != -2147483648L) {
                        j11 = -2147483648L;
                        z11 = zzhVarZze2.zze() != zzpVar.zzj;
                        strZzaf = zzhVarZze2.zzaf();
                        if (((zzhVarZze2.zze() == j11 || strZzaf == null || strZzaf.equals(zzpVar.zzc)) ? false : true) | z11) {
                            Bundle bundle = new Bundle();
                            bundle.putString("_pv", strZzaf);
                            zzbh zzbhVar = new zzbh("_au", new zzbc(bundle), "auto", j12);
                            j12 = j12;
                            zza(zzbhVar, zzpVar);
                        }
                    } else {
                        j11 = -2147483648L;
                    }
                    strZzaf = zzhVarZze2.zzaf();
                    if (zzhVarZze2.zze() == j11) {
                        if (((zzhVarZze2.zze() == j11 || strZzaf == null || strZzaf.equals(zzpVar.zzc)) ? false : true) | z11) {
                        }
                    }
                }
                zza(zzpVar);
                if (i10 == 0) {
                    zzbdVarZzd = zzf().zzd(zzpVar.zza, "_f");
                } else {
                    zzbdVarZzd = i10 == 1 ? zzf().zzd(zzpVar.zza, "_v") : null;
                }
                if (zzbdVarZzd == null) {
                    long j13 = ((j12 / 3600000) + 1) * 3600000;
                    if (i10 == 0) {
                        zza(new zzok("_fot", j12, Long.valueOf(j13), "auto"), zzpVar);
                        zzl().zzt();
                        zzhd zzhdVar = (zzhd) Preconditions.checkNotNull(this.zzl);
                        String str = zzpVar.zza;
                        if (str != null && !str.isEmpty()) {
                            zzhdVar.zza.zzl().zzt();
                            if (!zzhdVar.zza()) {
                                zzhdVar.zza.zzj().zzn().zza("Install Referrer Reporter is not available");
                            } else {
                                zzhc zzhcVar = new zzhc(zzhdVar, str);
                                zzhdVar.zza.zzl().zzt();
                                Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                PackageManager packageManager = zzhdVar.zza.zza().getPackageManager();
                                if (packageManager == null) {
                                    zzhdVar.zza.zzj().zzw().zza("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                } else {
                                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                    if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
                                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                        if (serviceInfo != null) {
                                            String str2 = serviceInfo.packageName;
                                            if (serviceInfo.name != null && "com.android.vending".equals(str2) && zzhdVar.zza()) {
                                                try {
                                                    zzhdVar.zza.zzj().zzp().zza("Install Referrer Service is", ConnectionTracker.getInstance().bindService(zzhdVar.zza.zza(), new Intent(intent), zzhcVar, 1) ? "available" : "not available");
                                                } catch (RuntimeException e11) {
                                                    zzhdVar.zza.zzj().zzg().zza("Exception occurred while binding to Install Referrer Service", e11.getMessage());
                                                }
                                            } else {
                                                zzhdVar.zza.zzj().zzu().zza("Play Store version 8.3.73 or higher required for Install Referrer");
                                            }
                                        }
                                    } else {
                                        zzhdVar.zza.zzj().zzn().zza("Play Service for fetching Install Referrer is unavailable on device");
                                    }
                                }
                            }
                        } else {
                            zzhdVar.zza.zzj().zzw().zza("Install Referrer Reporter was called with invalid app package name");
                        }
                        zzl().zzt();
                        zzs();
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("_c", 1L);
                        bundle2.putLong("_r", 1L);
                        bundle2.putLong("_uwa", 0L);
                        bundle2.putLong("_pfo", 0L);
                        bundle2.putLong("_sys", 0L);
                        bundle2.putLong("_sysu", 0L);
                        bundle2.putLong("_et", 1L);
                        if (zzpVar.zzo) {
                            bundle2.putLong("_dac", 1L);
                        }
                        String str3 = (String) Preconditions.checkNotNull(zzpVar.zza);
                        zzam zzamVarZzf2 = zzf();
                        Preconditions.checkNotEmpty(str3);
                        zzamVarZzf2.zzt();
                        zzamVarZzf2.zzal();
                        long jZzb = zzamVarZzf2.zzb(str3, "first_open_count");
                        if (this.zzm.zza().getPackageManager() == null) {
                            zzj().zzg().zza("PackageManager is null, first open report might be inaccurate. appId", zzgi.zza(str3));
                        } else {
                            try {
                                packageInfo = Wrappers.packageManager(this.zzm.zza()).getPackageInfo(str3, 0);
                            } catch (PackageManager.NameNotFoundException e12) {
                                zzj().zzg().zza("Package info is null, first open report might be inaccurate. appId", zzgi.zza(str3), e12);
                                packageInfo = null;
                            }
                            if (packageInfo != null) {
                                long j14 = packageInfo.firstInstallTime;
                                if (j14 != 0) {
                                    if (j14 != packageInfo.lastUpdateTime) {
                                        if (!zze().zza(zzbj.zzbr) || jZzb == 0) {
                                            bundle2.putLong("_uwa", 1L);
                                        }
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                    zza(new zzok("_fi", j12, Long.valueOf(z10 ? 1L : 0L), "auto"), zzpVar);
                                }
                            }
                            try {
                                applicationInfo = Wrappers.packageManager(this.zzm.zza()).getApplicationInfo(str3, 0);
                            } catch (PackageManager.NameNotFoundException e13) {
                                zzj().zzg().zza("Application info is null, first open report might be inaccurate. appId", zzgi.zza(str3), e13);
                                applicationInfo = null;
                            }
                            if (applicationInfo != null) {
                                if ((applicationInfo.flags & 1) != 0) {
                                    j10 = 1;
                                    bundle2.putLong("_sys", 1L);
                                } else {
                                    j10 = 1;
                                }
                                if ((applicationInfo.flags & 128) != 0) {
                                    bundle2.putLong("_sysu", j10);
                                }
                            }
                        }
                        if (jZzb >= 0) {
                            bundle2.putLong("_pfo", jZzb);
                        }
                        zzb(new zzbh("_f", new zzbc(bundle2), "auto", j12), zzpVar);
                    } else if (i10 == 1) {
                        zza(new zzok("_fvt", j12, Long.valueOf(j13), "auto"), zzpVar);
                        zzl().zzt();
                        zzs();
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("_c", 1L);
                        bundle3.putLong("_r", 1L);
                        bundle3.putLong("_et", 1L);
                        if (zzpVar.zzo) {
                            bundle3.putLong("_dac", 1L);
                        }
                        zzb(new zzbh("_v", new zzbc(bundle3), "auto", j12), zzpVar);
                    }
                } else if (zzpVar.zzi) {
                    zzb(new zzbh("_cd", new zzbc(new Bundle()), "auto", j12), zzpVar);
                }
                zzf().zzw();
                zzf().zzu();
            } catch (Throwable th) {
                zzf().zzu();
                throw th;
            }
        }
    }

    final String zzb(zzp zzpVar) {
        try {
            return (String) zzl().zza(new zzob(this, zzpVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            zzj().zzg().zza("Failed to get app instance id. appId", zzgi.zza(zzpVar.zza), e10);
            return null;
        }
    }

    @n1
    private final void zzb(zzh zzhVar) {
        zzl().zzt();
        if (TextUtils.isEmpty(zzhVar.zzah()) && TextUtils.isEmpty(zzhVar.zzaa())) {
            zza((String) Preconditions.checkNotNull(zzhVar.zzac()), 204, null, null, null);
            return;
        }
        androidx.collection.a aVar = null;
        if (zzqt.zza() && zze().zza(zzbj.zzcc)) {
            String str = (String) Preconditions.checkNotNull(zzhVar.zzac());
            zzj().zzp().zza("Fetching remote configuration", str);
            zzfx.zzd zzdVarZzc = zzi().zzc(str);
            String strZze = zzi().zze(str);
            if (zzdVarZzc != null) {
                if (!TextUtils.isEmpty(strZze)) {
                    aVar = new androidx.collection.a();
                    aVar.put("If-Modified-Since", strZze);
                }
                String strZzd = zzi().zzd(str);
                if (!TextUtils.isEmpty(strZzd)) {
                    if (aVar == null) {
                        aVar = new androidx.collection.a();
                    }
                    aVar.put("If-None-Match", strZzd);
                }
            }
            androidx.collection.a aVar2 = aVar;
            this.zzu = true;
            zzgp zzgpVarZzh = zzh();
            zzgo zzgoVar = new zzgo() { // from class: com.google.android.gms.measurement.internal.zznu
                @Override // com.google.android.gms.measurement.internal.zzgo
                public final void zza(String str2, int i10, Throwable th, byte[] bArr, Map map) {
                    this.zza.zza(str2, i10, th, bArr, map);
                }
            };
            zzgpVarZzh.zzt();
            zzgpVarZzh.zzal();
            Preconditions.checkNotNull(zzhVar);
            Preconditions.checkNotNull(zzgoVar);
            String strZza = zzgpVarZzh.zzo().zza(zzhVar);
            try {
                zzgpVarZzh.zzl().zza(new zzgt(zzgpVarZzh, zzhVar.zzac(), new URI(strZza).toURL(), null, aVar2, zzgoVar));
                return;
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                zzgpVarZzh.zzj().zzg().zza("Failed to parse config URL. Not fetching. appId", zzgi.zza(zzhVar.zzac()), strZza);
                return;
            }
        }
        String strZza2 = this.zzk.zza(zzhVar);
        try {
            String str2 = (String) Preconditions.checkNotNull(zzhVar.zzac());
            URL url = new URL(strZza2);
            zzj().zzp().zza("Fetching remote configuration", str2);
            zzfx.zzd zzdVarZzc2 = zzi().zzc(str2);
            String strZze2 = zzi().zze(str2);
            if (zzdVarZzc2 != null) {
                if (!TextUtils.isEmpty(strZze2)) {
                    aVar = new androidx.collection.a();
                    aVar.put("If-Modified-Since", strZze2);
                }
                String strZzd2 = zzi().zzd(str2);
                if (!TextUtils.isEmpty(strZzd2)) {
                    if (aVar == null) {
                        aVar = new androidx.collection.a();
                    }
                    aVar.put("If-None-Match", strZzd2);
                }
            }
            this.zzu = true;
            zzgp zzgpVarZzh2 = zzh();
            zzny zznyVar = new zzny(this);
            zzgpVarZzh2.zzt();
            zzgpVarZzh2.zzal();
            Preconditions.checkNotNull(url);
            Preconditions.checkNotNull(zznyVar);
            zzgpVarZzh2.zzl().zza(new zzgt(zzgpVarZzh2, str2, url, null, aVar, zznyVar));
        } catch (MalformedURLException unused2) {
            zzj().zzg().zza("Failed to parse config URL. Not fetching. appId", zzgi.zza(zzhVar.zzac()), strZza2);
        }
    }

    @n1
    @m1
    private final int zza(FileChannel fileChannel) {
        zzl().zzt();
        if (fileChannel != null && fileChannel.isOpen()) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            try {
                fileChannel.position(0L);
                int i10 = fileChannel.read(byteBufferAllocate);
                if (i10 == 4) {
                    byteBufferAllocate.flip();
                    return byteBufferAllocate.getInt();
                }
                if (i10 != -1) {
                    zzj().zzu().zza("Unexpected data length. Bytes read", Integer.valueOf(i10));
                }
                return 0;
            } catch (IOException e10) {
                zzj().zzg().zza("Failed to read from channel", e10);
                return 0;
            }
        }
        zzj().zzg().zza("Bad channel to read from");
        return 0;
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    public final Context zza() {
        return this.zzm.zza();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @n1
    final Bundle zza(String str) {
        ?? Zza;
        zzl().zzt();
        zzs();
        if (zzi().zzb(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        zzjc zzjcVarZzb = zzb(str);
        bundle.putAll(zzjcVarZzb.zzb());
        bundle.putAll(zza(str, zzd(str), zzjcVarZzb, new zzai()).zzb());
        if (zzp().zzc(str)) {
            Zza = 1;
        } else {
            zzom zzomVarZze = zzf().zze(str, "_npa");
            if (zzomVarZze != null) {
                Zza = zzomVarZze.zze.equals(1L);
            } else {
                Zza = zza(str, new zzai());
            }
        }
        bundle.putString("ad_personalization", Zza == 1 ? "denied" : "granted");
        return bundle;
    }

    @n1
    private final void zze(String str) {
        String str2;
        zzl().zzt();
        zzs();
        this.zzw = true;
        try {
            Boolean boolZzab = this.zzm.zzr().zzab();
            if (boolZzab == null) {
                zzj().zzu().zza("Upload data called on the client side before use of service was decided");
                this.zzw = false;
                zzaa();
                return;
            }
            if (boolZzab.booleanValue()) {
                zzj().zzg().zza("Upload called in the client side when service should be used");
                this.zzw = false;
                zzaa();
                return;
            }
            if (this.zzp > 0) {
                zzac();
                this.zzw = false;
                zzaa();
                return;
            }
            if (zzae()) {
                zzj().zzp().zza("Uploading requested multiple times");
                this.zzw = false;
                zzaa();
                return;
            }
            if (!zzh().zzu()) {
                zzj().zzp().zza("Network not connected, ignoring upload request");
                zzac();
                this.zzw = false;
                zzaa();
                return;
            }
            if (!zzf().zzs(str)) {
                zzj().zzp().zza("Upload queue has no batches for appId", str);
                this.zzw = false;
                zzaa();
                return;
            }
            zzog zzogVarZzj = zzf().zzj(str);
            if (zzogVarZzj == null) {
                this.zzw = false;
                zzaa();
                return;
            }
            zzgn.zzj zzjVarZzb = zzogVarZzj.zzb();
            if (zzjVarZzb == null) {
                this.zzw = false;
                zzaa();
                return;
            }
            String strZza = zzp().zza(zzjVarZzb);
            byte[] bArrZzca = zzjVarZzb.zzca();
            zzj().zzp().zza("Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(bArrZzca.length), strZza);
            try {
                this.zzv = true;
                str2 = str;
            } catch (MalformedURLException unused) {
                str2 = str;
            }
            try {
                zzh().zza(str2, new URL(zzogVarZzj.zzc()), bArrZzca, zzogVarZzj.zzd(), new zznz(this, str, zzogVarZzj));
            } catch (MalformedURLException unused2) {
                zzj().zzg().zza("Failed to parse URL. Not uploading MeasurementBatch. appId", zzgi.zza(str2), zzogVarZzj.zzc());
            }
            this.zzw = false;
            zzaa();
        } catch (Throwable th) {
            this.zzw = false;
            zzaa();
            throw th;
        }
    }

    public final zzv zzc() {
        return (zzv) zza(this.zzg);
    }

    @n1
    final void zzc(zzp zzpVar) {
        zzl().zzt();
        zzs();
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        if (zze().zza(zzbj.zzdg)) {
            int i10 = 0;
            if (zze().zza(zzbj.zzbi)) {
                long jCurrentTimeMillis = zzb().currentTimeMillis();
                int iZzb = zze().zzb((String) null, zzbj.zzau);
                zze();
                long jZzh = jCurrentTimeMillis - zzah.zzh();
                while (i10 < iZzb && zza((String) null, jZzh)) {
                    i10++;
                }
            } else {
                zze();
                long jZzn = zzah.zzn();
                while (i10 < jZzn && zza(zzpVar.zza, 0L)) {
                    i10++;
                }
            }
            if (zze().zza(zzbj.zzbj)) {
                zzab();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f3  */
    @n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final zzh zza(zzp zzpVar) {
        String strZza;
        boolean z10;
        long j10;
        String str;
        zzl().zzt();
        zzs();
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        if (!zzpVar.zzu.isEmpty()) {
            this.zzae.put(zzpVar.zza, new zzb(zzpVar.zzu));
        }
        zzh zzhVarZze = zzf().zze(zzpVar.zza);
        zzjc zzjcVarZza = zzb(zzpVar.zza).zza(zzjc.zzb(zzpVar.zzt));
        if (zzjcVarZza.zzi()) {
            strZza = this.zzj.zza(zzpVar.zza, zzpVar.zzn);
        } else {
            strZza = "";
        }
        if (zzhVarZze == null) {
            zzhVarZze = new zzh(this.zzm, zzpVar.zza);
            if (zzjcVarZza.zzj()) {
                zzhVarZze.zzb(zza(zzjcVarZza));
            }
            if (zzjcVarZza.zzi()) {
                zzhVarZze.zzh(strZza);
            }
        } else if (zzjcVarZza.zzi() && strZza != null && !strZza.equals(zzhVarZze.zzaj())) {
            boolean zIsEmpty = TextUtils.isEmpty(zzhVarZze.zzaj());
            zzhVarZze.zzh(strZza);
            if (zzpVar.zzn && !"00000000-0000-0000-0000-000000000000".equals(this.zzj.zza(zzpVar.zza, zzjcVarZza).first) && !zIsEmpty) {
                if (zzpd.zza() && zze().zza(zzbj.zzdc) && !zzjcVarZza.zzj()) {
                    z10 = true;
                } else {
                    zzhVarZze.zzb(zza(zzjcVarZza));
                    z10 = false;
                }
                if (zzf().zze(zzpVar.zza, "_id") != null && zzf().zze(zzpVar.zza, "_lair") == null) {
                    zzf().zza(new zzom(zzpVar.zza, "auto", "_lair", zzb().currentTimeMillis(), 1L));
                }
                zzhVarZze.zzf(zzpVar.zzb);
                zzhVarZze.zza(zzpVar.zzp);
                if (!TextUtils.isEmpty(zzpVar.zzk)) {
                    zzhVarZze.zze(zzpVar.zzk);
                }
                j10 = zzpVar.zze;
                if (j10 != 0) {
                    zzhVarZze.zzn(j10);
                }
                if (!TextUtils.isEmpty(zzpVar.zzc)) {
                    zzhVarZze.zzd(zzpVar.zzc);
                }
                zzhVarZze.zzb(zzpVar.zzj);
                str = zzpVar.zzd;
                if (str != null) {
                    zzhVarZze.zzc(str);
                }
                zzhVarZze.zzk(zzpVar.zzf);
                zzhVarZze.zzb(zzpVar.zzh);
                if (!TextUtils.isEmpty(zzpVar.zzg)) {
                    zzhVarZze.zzg(zzpVar.zzg);
                }
                zzhVarZze.zza(zzpVar.zzn);
                zzhVarZze.zza(zzpVar.zzq);
                zzhVarZze.zzl(zzpVar.zzr);
                zzhVarZze.zzj(zzpVar.zzv);
                if (!zzpv.zza() && zze().zza(zzbj.zzbu)) {
                    zzhVarZze.zza(zzpVar.zzs);
                } else if (zzpv.zza() && zze().zza(zzbj.zzbt)) {
                    zzhVarZze.zza((List<String>) null);
                }
                if (zzrw.zza() && zze().zza(zzbj.zzbw)) {
                    zzq();
                    if (zzop.zzf(zzhVarZze.zzac())) {
                        zzhVarZze.zzc(zzpVar.zzw);
                        if (zze().zza(zzbj.zzbx)) {
                            zzhVarZze.zzk(zzpVar.zzac);
                        }
                    }
                }
                if (zzrl.zza() && zze().zza(zzbj.zzcg)) {
                    zzhVarZze.zza(zzpVar.zzaa);
                }
                zzhVarZze.zzt(zzpVar.zzx);
                if (zzox.zza() && zze().zza(zzbj.zzcw)) {
                    zzhVarZze.zzi(zzpVar.zzad);
                }
                if (!zzpd.zza() && zze().zza(zzbj.zzdc)) {
                    if (zzhVarZze.zzas() || z10) {
                        zzf().zza(zzhVarZze, z10, false);
                        return zzhVarZze;
                    }
                } else if (zzhVarZze.zzas()) {
                    zzf().zza(zzhVarZze, false, false);
                }
                return zzhVarZze;
            }
            if (TextUtils.isEmpty(zzhVarZze.zzad()) && zzjcVarZza.zzj()) {
                zzhVarZze.zzb(zza(zzjcVarZza));
            }
        } else if (TextUtils.isEmpty(zzhVarZze.zzad()) && zzjcVarZza.zzj()) {
            zzhVarZze.zzb(zza(zzjcVarZza));
        }
        z10 = false;
        zzhVarZze.zzf(zzpVar.zzb);
        zzhVarZze.zza(zzpVar.zzp);
        if (!TextUtils.isEmpty(zzpVar.zzk)) {
        }
        j10 = zzpVar.zze;
        if (j10 != 0) {
        }
        if (!TextUtils.isEmpty(zzpVar.zzc)) {
        }
        zzhVarZze.zzb(zzpVar.zzj);
        str = zzpVar.zzd;
        if (str != null) {
        }
        zzhVarZze.zzk(zzpVar.zzf);
        zzhVarZze.zzb(zzpVar.zzh);
        if (!TextUtils.isEmpty(zzpVar.zzg)) {
        }
        zzhVarZze.zza(zzpVar.zzn);
        zzhVarZze.zza(zzpVar.zzq);
        zzhVarZze.zzl(zzpVar.zzr);
        zzhVarZze.zzj(zzpVar.zzv);
        if (!zzpv.zza()) {
            if (zzpv.zza()) {
                zzhVarZze.zza((List<String>) null);
            }
        }
        if (zzrw.zza()) {
            zzq();
            if (zzop.zzf(zzhVarZze.zzac())) {
            }
        }
        if (zzrl.zza()) {
            zzhVarZze.zza(zzpVar.zzaa);
        }
        zzhVarZze.zzt(zzpVar.zzx);
        if (zzox.zza()) {
            zzhVarZze.zzi(zzpVar.zzad);
        }
        if (!zzpd.zza()) {
            if (zzhVarZze.zzas()) {
            }
        }
        return zzhVarZze;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0828  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0a06 A[Catch: all -> 0x01b6, TryCatch #1 {all -> 0x01b6, blocks: (B:54:0x0192, B:57:0x01a1, B:59:0x01ab, B:66:0x01ba, B:107:0x0338, B:109:0x0383, B:111:0x0388, B:112:0x039f, B:116:0x03b0, B:118:0x03c9, B:120:0x03ce, B:121:0x03e5, B:127:0x040d, B:131:0x0431, B:132:0x0448, B:135:0x0457, B:138:0x0476, B:139:0x048e, B:141:0x0498, B:143:0x04a4, B:145:0x04aa, B:146:0x04b3, B:148:0x04bf, B:150:0x04c9, B:152:0x04d3, B:154:0x04db, B:156:0x04df, B:157:0x04eb, B:159:0x04f7, B:160:0x050c, B:162:0x0534, B:165:0x054b, B:168:0x0589, B:170:0x05b0, B:172:0x05ef, B:173:0x05f4, B:175:0x05fc, B:176:0x0601, B:178:0x0609, B:179:0x060e, B:181:0x0616, B:182:0x061b, B:184:0x0624, B:185:0x0628, B:187:0x0635, B:188:0x063a, B:190:0x0661, B:192:0x0669, B:193:0x066e, B:195:0x0674, B:197:0x0682, B:199:0x068d, B:203:0x06a0, B:208:0x06ad, B:210:0x06b4, B:214:0x06c1, B:218:0x06ce, B:222:0x06db, B:226:0x06e8, B:230:0x06f5, B:234:0x0700, B:238:0x070d, B:239:0x071b, B:241:0x0721, B:242:0x0724, B:244:0x0733, B:245:0x0736, B:247:0x0752, B:249:0x0756, B:251:0x0760, B:253:0x076a, B:255:0x076e, B:257:0x0779, B:258:0x0782, B:260:0x0788, B:262:0x0794, B:264:0x079c, B:266:0x07a8, B:268:0x07b4, B:270:0x07ba, B:273:0x07d3, B:275:0x07d9, B:277:0x07e9, B:279:0x07ef, B:284:0x081d, B:286:0x082a, B:288:0x0871, B:290:0x087a, B:291:0x087d, B:293:0x0889, B:295:0x08ab, B:296:0x08b8, B:298:0x08f0, B:300:0x08f6, B:302:0x0900, B:303:0x090d, B:305:0x0917, B:306:0x0924, B:307:0x092f, B:309:0x0935, B:311:0x0973, B:313:0x097b, B:315:0x098d, B:317:0x0993, B:318:0x09a3, B:320:0x09ab, B:321:0x09af, B:323:0x09b5, B:332:0x0a00, B:334:0x0a06, B:337:0x0a1f, B:326:0x09c3, B:328:0x09ed, B:336:0x0a0a, B:281:0x07fb, B:283:0x0809, B:169:0x05a2, B:72:0x01d3, B:74:0x01dd, B:76:0x01f4, B:81:0x020d, B:88:0x0249, B:90:0x024f, B:92:0x025d, B:94:0x0275, B:97:0x0285, B:104:0x0302, B:106:0x030c, B:98:0x02b0, B:99:0x02c9, B:103:0x02ed, B:102:0x02dc, B:84:0x021b, B:87:0x023f), top: B:345:0x0192, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x027b  */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.CharSequence, java.lang.Long, java.lang.Object, java.lang.String] */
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
    @n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzc(zzbh zzbhVar, zzp zzpVar) {
        long jLongValue;
        long j10;
        String str;
        Object obj;
        int i10;
        zzom zzomVar;
        ?? r52;
        long j11;
        zzbd zzbdVarZza;
        zzjc zzjcVar;
        zzjc zzjcVar2;
        int i11;
        boolean z10;
        Pair<String, Boolean> pairZza;
        zzh zzhVarZze;
        String str2;
        Object obj2;
        zzom zzomVarZze;
        zzh zzhVarZze2;
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        long jNanoTime = System.nanoTime();
        zzl().zzt();
        zzs();
        String str3 = zzpVar.zza;
        zzp();
        if (zzol.zza(zzbhVar, zzpVar)) {
            if (!zzpVar.zzh) {
                zza(zzpVar);
                return;
            }
            if (zzi().zzd(str3, zzbhVar.zza)) {
                zzj().zzu().zza("Dropping blocked event. appId", zzgi.zza(str3), this.zzm.zzk().zza(zzbhVar.zza));
                boolean z11 = zzi().zzm(str3) || zzi().zzo(str3);
                if (!z11 && !"_err".equals(zzbhVar.zza)) {
                    zzq();
                    zzop.zza(this.zzah, str3, 11, "_ev", zzbhVar.zza, 0);
                }
                if (!z11 || (zzhVarZze2 = zzf().zze(str3)) == null) {
                    return;
                }
                long jAbs = Math.abs(zzb().currentTimeMillis() - Math.max(zzhVarZze2.zzp(), zzhVarZze2.zzg()));
                zze();
                if (jAbs > zzbj.zzaa.zza(null).longValue()) {
                    zzj().zzc().zza("Fetching config for blocked app");
                    zzb(zzhVarZze2);
                    return;
                }
                return;
            }
            zzgm zzgmVarZza = zzgm.zza(zzbhVar);
            zzq().zza(zzgmVarZza, zze().zzb(str3));
            int iZza = (zzqz.zza() && zze().zza(zzbj.zzcf)) ? zze().zza(str3, zzbj.zzas, 10, 35) : 0;
            for (String str4 : new TreeSet(zzgmVarZza.zzd.keySet())) {
                if ("items".equals(str4)) {
                    zzq().zza(zzgmVarZza.zzd.getParcelableArray(str4), iZza, zzqz.zza() && zze().zza(zzbj.zzcf));
                }
            }
            zzbh zzbhVarZza = zzgmVarZza.zza();
            if (zzj().zza(2)) {
                zzj().zzp().zza("Logging event", this.zzm.zzk().zza(zzbhVarZza));
            }
            if (zzqs.zza()) {
                zze().zza(zzbj.zzcb);
            }
            zzf().zzp();
            try {
                zza(zzpVar);
                boolean z12 = "ecommerce_purchase".equals(zzbhVarZza.zza) || "purchase".equals(zzbhVarZza.zza) || "refund".equals(zzbhVarZza.zza);
                if ("_iap".equals(zzbhVarZza.zza) || z12) {
                    String strZzd = zzbhVarZza.zzb.zzd("currency");
                    if (z12) {
                        double dDoubleValue = zzbhVarZza.zzb.zza("value").doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            dDoubleValue = zzbhVarZza.zzb.zzb("value").longValue() * 1000000.0d;
                        }
                        if (dDoubleValue <= 9.223372036854776E18d && dDoubleValue >= -9.223372036854776E18d) {
                            jLongValue = Math.round(dDoubleValue);
                            if ("refund".equals(zzbhVarZza.zza)) {
                                jLongValue = -jLongValue;
                            }
                        } else {
                            zzj().zzu().zza("Data lost. Currency value is too big. appId", zzgi.zza(str3), Double.valueOf(dDoubleValue));
                            zzf().zzw();
                            zzf().zzu();
                            return;
                        }
                    } else {
                        jLongValue = zzbhVarZza.zzb.zzb("value").longValue();
                    }
                    if (!TextUtils.isEmpty(strZzd)) {
                        String upperCase = strZzd.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            String str5 = "_ltv_" + upperCase;
                            zzom zzomVarZze2 = zzf().zze(str3, str5);
                            if (zzomVarZze2 != null) {
                                Object obj3 = zzomVarZze2.zze;
                                if (obj3 instanceof Long) {
                                    j10 = jNanoTime;
                                    obj = null;
                                    str = "value";
                                    i10 = 1;
                                    zzomVar = new zzom(str3, zzbhVarZza.zzc, str5, zzb().currentTimeMillis(), Long.valueOf(((Long) obj3).longValue() + jLongValue));
                                } else {
                                    j10 = jNanoTime;
                                    str = "value";
                                    obj = null;
                                    i10 = 1;
                                    zzam zzamVarZzf = zzf();
                                    int iZzb = zze().zzb(str3, zzbj.zzag) - 1;
                                    Preconditions.checkNotEmpty(str3);
                                    zzamVarZzf.zzt();
                                    zzamVarZzf.zzal();
                                    try {
                                        zzamVarZzf.e_().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str3, str3, String.valueOf(iZzb)});
                                    } catch (SQLiteException e10) {
                                        zzamVarZzf.zzj().zzg().zza("Error pruning currencies. appId", zzgi.zza(str3), e10);
                                    }
                                    zzomVar = new zzom(str3, zzbhVarZza.zzc, str5, zzb().currentTimeMillis(), Long.valueOf(jLongValue));
                                }
                                r52 = obj;
                                if (!zzf().zza(zzomVar)) {
                                    zzj().zzg().zza("Too many unique user properties are set. Ignoring user property. appId", zzgi.zza(str3), this.zzm.zzk().zzc(zzomVar.zzc), zzomVar.zze);
                                    zzq();
                                    zzop.zza(this.zzah, str3, 9, (String) null, (String) null, 0);
                                    r52 = obj;
                                }
                            }
                        } else {
                            j10 = jNanoTime;
                            str = "value";
                            r52 = 0;
                            i10 = 1;
                        }
                    }
                }
                boolean zZzh = zzop.zzh(zzbhVarZza.zza);
                boolean zEquals = "_err".equals(zzbhVarZza.zza);
                zzq();
                zzar zzarVarZza = zzf().zza(zzx(), str3, zzop.zza(zzbhVarZza.zzb) + 1, true, zZzh, false, zEquals, false, false);
                long j12 = zzarVarZza.zzb;
                zze();
                long jZzn = j12 - zzah.zzn();
                if (jZzn > 0) {
                    if (jZzn % 1000 == 1) {
                        zzj().zzg().zza("Data loss. Too many events logged. appId, count", zzgi.zza(str3), Long.valueOf(zzarVarZza.zzb));
                    }
                    zzf().zzw();
                    zzf().zzu();
                    return;
                }
                if (zZzh) {
                    long j13 = zzarVarZza.zza;
                    zze();
                    j11 = 0;
                    long jIntValue = j13 - ((long) ((Integer) zzbj.zzm.zza(r52)).intValue());
                    if (jIntValue > 0) {
                        if (jIntValue % 1000 == 1) {
                            zzj().zzg().zza("Data loss. Too many public events logged. appId, count", zzgi.zza(str3), Long.valueOf(zzarVarZza.zza));
                        }
                        zzq();
                        zzop.zza(this.zzah, str3, 16, "_ev", zzbhVarZza.zza, 0);
                        zzf().zzw();
                        zzf().zzu();
                        return;
                    }
                } else {
                    j11 = 0;
                }
                if (zEquals) {
                    long jMax = zzarVarZza.zzd - ((long) Math.max(0, Math.min(1000000, zze().zzb(zzpVar.zza, zzbj.zzl))));
                    if (jMax > j11) {
                        if (jMax == 1) {
                            zzj().zzg().zza("Too many error events logged. appId, count", zzgi.zza(str3), Long.valueOf(zzarVarZza.zzd));
                        }
                        zzf().zzw();
                        zzf().zzu();
                        return;
                    }
                }
                Bundle bundleZzb = zzbhVarZza.zzb.zzb();
                zzq().zza(bundleZzb, "_o", zzbhVarZza.zzc);
                if (zzq().zzd(str3, zzpVar.zzac)) {
                    zzq().zza(bundleZzb, "_dbg", (Object) 1L);
                    zzq().zza(bundleZzb, "_r", (Object) 1L);
                }
                if ("_s".equals(zzbhVarZza.zza) && (zzomVarZze = zzf().zze(zzpVar.zza, "_sno")) != null && (zzomVarZze.zze instanceof Long)) {
                    zzq().zza(bundleZzb, "_sno", zzomVarZze.zze);
                }
                if (zze().zza(zzbj.zzdn) && Objects.equals(zzbhVarZza.zzc, "am") && Objects.equals(zzbhVarZza.zza, "_ai") && (obj2 = bundleZzb.get((str2 = str))) != null && (obj2 instanceof String)) {
                    try {
                        double d10 = Double.parseDouble((String) obj2);
                        bundleZzb.remove(str2);
                        bundleZzb.putDouble(str2, d10);
                    } catch (NumberFormatException unused) {
                    }
                }
                long jZza = zzf().zza(str3);
                if (jZza > j11) {
                    zzj().zzu().zza("Data lost. Too many events stored on disk, deleted. appId", zzgi.zza(str3), Long.valueOf(jZza));
                }
                long j14 = j11;
                zzba zzbaVar = new zzba(this.zzm, zzbhVarZza.zzc, str3, zzbhVarZza.zza, zzbhVarZza.zzd, 0L, bundleZzb);
                zzbd zzbdVarZzd = zzf().zzd(str3, zzbaVar.zzb);
                if (zzbdVarZzd == null) {
                    if (zzf().zzc(str3) >= zze().zza(str3) && zZzh) {
                        zzj().zzg().zza("Too many event names used, ignoring event. appId, name, supported count", zzgi.zza(str3), this.zzm.zzk().zza(zzbaVar.zzb), Integer.valueOf(zze().zza(str3)));
                        zzq();
                        zzop.zza(this.zzah, str3, 8, (String) null, (String) null, 0);
                        zzf().zzu();
                        return;
                    }
                    zzbdVarZza = new zzbd(str3, zzbaVar.zzb, 0L, 0L, zzbaVar.zzd, 0L, null, null, null, null);
                } else {
                    zzbaVar = zzbaVar.zza(this.zzm, zzbdVarZzd.zzf);
                    zzbdVarZza = zzbdVarZzd.zza(zzbaVar.zzd);
                }
                zzf().zza(zzbdVarZza);
                zzl().zzt();
                zzs();
                Preconditions.checkNotNull(zzbaVar);
                Preconditions.checkNotNull(zzpVar);
                Preconditions.checkNotEmpty(zzbaVar.zza);
                Preconditions.checkArgument(zzbaVar.zza.equals(zzpVar.zza));
                int i12 = i10;
                zzgn.zzk.zza zzaVarZzp = zzgn.zzk.zzw().zzh(i12).zzp("android");
                if (!TextUtils.isEmpty(zzpVar.zza)) {
                    zzaVarZzp.zzb(zzpVar.zza);
                }
                if (!TextUtils.isEmpty(zzpVar.zzd)) {
                    zzaVarZzp.zzd(zzpVar.zzd);
                }
                if (!TextUtils.isEmpty(zzpVar.zzc)) {
                    zzaVarZzp.zze(zzpVar.zzc);
                }
                if (!TextUtils.isEmpty(zzpVar.zzv)) {
                    zzaVarZzp.zzr(zzpVar.zzv);
                }
                long j15 = zzpVar.zzj;
                if (j15 != -2147483648L) {
                    zzaVarZzp.zze((int) j15);
                }
                zzaVarZzp.zzf(zzpVar.zze);
                if (!TextUtils.isEmpty(zzpVar.zzb)) {
                    zzaVarZzp.zzm(zzpVar.zzb);
                }
                zzjc zzjcVarZza = zzb((String) Preconditions.checkNotNull(zzpVar.zza)).zza(zzjc.zzb(zzpVar.zzt));
                zzaVarZzp.zzg(zzjcVarZza.zzg());
                if (zzaVarZzp.zzx().isEmpty() && !TextUtils.isEmpty(zzpVar.zzp)) {
                    zzaVarZzp.zza(zzpVar.zzp);
                }
                if (zzrl.zza() && zze().zze(zzpVar.zza, zzbj.zzcg)) {
                    zzq();
                    if (zzop.zzd(zzpVar.zza)) {
                        zzaVarZzp.zzd(zzpVar.zzaa);
                        long j16 = zzpVar.zzab;
                        if (!zzjcVarZza.zzi() && j16 != j14) {
                            j16 = (j16 & (-2)) | 32;
                        }
                        zzaVarZzp.zza(j16 == 1 ? i12 : 0);
                        if (j16 != j14) {
                            zzgn.zzc.zza zzaVarZza = zzgn.zzc.zza();
                            zzaVarZza.zzc((j16 & 1) != j14 ? i12 : 0);
                            zzaVarZza.zze((2 & j16) != j14 ? i12 : 0);
                            zzaVarZza.zzf((4 & j16) != j14 ? i12 : 0);
                            zzaVarZza.zzg((8 & j16) != j14 ? i12 : 0);
                            zzaVarZza.zzb((16 & j16) != j14 ? i12 : 0);
                            zzaVarZza.zza((32 & j16) != j14 ? i12 : 0);
                            zzaVarZza.zzd((j16 & 64) != j14 ? i12 : 0);
                            zzaVarZzp.zza((zzgn.zzc) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZza.zzai()));
                        }
                    }
                }
                long j17 = zzpVar.zzf;
                if (j17 != j14) {
                    zzaVarZzp.zzc(j17);
                }
                zzaVarZzp.zzd(zzpVar.zzr);
                List<Integer> listZzu = zzp().zzu();
                if (listZzu != null) {
                    zzaVarZzp.zzc(listZzu);
                }
                zzjc zzjcVarZza2 = zzb((String) Preconditions.checkNotNull(zzpVar.zza)).zza(zzjc.zzb(zzpVar.zzt));
                if (zzjcVarZza2.zzi() && zzpVar.zzn && (pairZza = this.zzj.zza(zzpVar.zza, zzjcVarZza2)) != null && !TextUtils.isEmpty((CharSequence) pairZza.first) && zzpVar.zzn) {
                    zzaVarZzp.zzq((String) pairZza.first);
                    Object obj4 = pairZza.second;
                    if (obj4 != null) {
                        zzaVarZzp.zzc(((Boolean) obj4).booleanValue());
                    }
                    if (zzpo.zza() && zze().zza(zzbj.zzcr) && !zzbaVar.zzb.equals("_fx") && !((String) pairZza.first).equals("00000000-0000-0000-0000-000000000000") && (zzhVarZze = zzf().zze(zzpVar.zza)) != null && zzhVarZze.zzau()) {
                        zza(zzpVar.zza, false, (Long) r52, (Long) r52);
                        Bundle bundle = new Bundle();
                        if (zze().zza(zzbj.zzcz)) {
                            Long lZzy = zzhVarZze.zzy();
                            if (lZzy != null) {
                                zzjcVar = zzjcVarZza2;
                                bundle.putLong("_pfo", Math.max(j14, lZzy.longValue()));
                            } else {
                                zzjcVar = zzjcVarZza2;
                            }
                            Long lZzz = zzhVarZze.zzz();
                            if (lZzz != null) {
                                bundle.putLong("_uwa", lZzz.longValue());
                            }
                        } else {
                            zzjcVar = zzjcVarZza2;
                            if (zze().zza(zzbj.zzcy)) {
                                bundle.putLong("_pfo", Math.max(j14, zzf().zzb(zzpVar.zza) - 1));
                            }
                        }
                        bundle.putLong("_r", 1L);
                        this.zzah.zza(zzpVar.zza, "_fx", bundle);
                    }
                } else {
                    zzjcVar = zzjcVarZza2;
                }
                this.zzm.zzg().zzac();
                zzgn.zzk.zza zzaVarZzi = zzaVarZzp.zzi(Build.MODEL);
                this.zzm.zzg().zzac();
                zzaVarZzi.zzo(Build.VERSION.RELEASE).zzj((int) this.zzm.zzg().zzg()).zzs(this.zzm.zzg().zzh());
                zzaVarZzp.zzj(zzpVar.zzx);
                if (this.zzm.zzac()) {
                    zzaVarZzp.zzt();
                    if (!TextUtils.isEmpty(r52)) {
                        zzaVarZzp.zzj((String) r52);
                    }
                }
                zzh zzhVarZze3 = zzf().zze(zzpVar.zza);
                if (zzhVarZze3 == null) {
                    zzhVarZze3 = new zzh(this.zzm, zzpVar.zza);
                    zzjcVar2 = zzjcVar;
                    zzhVarZze3.zzb(zza(zzjcVar2));
                    zzhVarZze3.zze(zzpVar.zzk);
                    zzhVarZze3.zzf(zzpVar.zzb);
                    if (zzjcVar2.zzi()) {
                        zzhVarZze3.zzh(this.zzj.zza(zzpVar.zza, zzpVar.zzn));
                    }
                    zzhVarZze3.zzq(j14);
                    zzhVarZze3.zzr(j14);
                    zzhVarZze3.zzp(j14);
                    zzhVarZze3.zzd(zzpVar.zzc);
                    zzhVarZze3.zzb(zzpVar.zzj);
                    zzhVarZze3.zzc(zzpVar.zzd);
                    zzhVarZze3.zzn(zzpVar.zze);
                    zzhVarZze3.zzk(zzpVar.zzf);
                    zzhVarZze3.zzb(zzpVar.zzh);
                    zzhVarZze3.zzl(zzpVar.zzr);
                    i11 = 0;
                    zzf().zza(zzhVarZze3, false, false);
                } else {
                    zzjcVar2 = zzjcVar;
                    i11 = 0;
                }
                if (zzjcVar2.zzj() && !TextUtils.isEmpty(zzhVarZze3.zzad())) {
                    zzaVarZzp.zzc((String) Preconditions.checkNotNull(zzhVarZze3.zzad()));
                }
                if (!TextUtils.isEmpty(zzhVarZze3.zzag())) {
                    zzaVarZzp.zzl((String) Preconditions.checkNotNull(zzhVarZze3.zzag()));
                }
                List<zzom> listZzl = zzf().zzl(zzpVar.zza);
                for (int i13 = i11; i13 < listZzl.size(); i13++) {
                    zzgn.zzo.zza zzaVarZzb = zzgn.zzo.zze().zza(listZzl.get(i13).zzc).zzb(listZzl.get(i13).zzd);
                    zzp().zza(zzaVarZzb, listZzl.get(i13).zze);
                    zzaVarZzp.zza(zzaVarZzb);
                    if ("_sid".equals(listZzl.get(i13).zzc) && zzhVarZze3.zzv() != j14 && zzp().zza(zzpVar.zzv) != zzhVarZze3.zzv()) {
                        zzaVarZzp.zzr();
                    }
                }
                try {
                    long jZza2 = zzf().zza((zzgn.zzk) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZzp.zzai()));
                    zzam zzamVarZzf2 = zzf();
                    zzbc zzbcVar = zzbaVar.zzf;
                    if (zzbcVar != null) {
                        Iterator<String> it = zzbcVar.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if ("_r".equals(it.next())) {
                                    break;
                                }
                            } else {
                                boolean zZzc = zzi().zzc(zzbaVar.zza, zzbaVar.zzb);
                                zzar zzarVarZza2 = zzf().zza(zzx(), zzbaVar.zza, false, false, false, false, false, false);
                                if (zZzc && zzarVarZza2.zze < zze().zzc(zzbaVar.zza)) {
                                }
                            }
                        }
                        z10 = 1;
                        if (zzamVarZzf2.zza(zzbaVar, jZza2, z10)) {
                            this.zzp = j14;
                        }
                    } else {
                        z10 = i11;
                        if (zzamVarZzf2.zza(zzbaVar, jZza2, z10)) {
                        }
                    }
                } catch (IOException e11) {
                    zzj().zzg().zza("Data loss. Failed to insert raw event metadata. appId", zzgi.zza(zzaVarZzp.zzt()), e11);
                }
                zzf().zzw();
                zzf().zzu();
                zzac();
                zzj().zzp().zza("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j10) + 500000) / 1000000));
            } catch (Throwable th) {
                zzf().zzu();
                throw th;
            }
        }
    }

    @n1
    private final void zzb(zzbh zzbhVar, zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzgm zzgmVarZza = zzgm.zza(zzbhVar);
        zzq().zza(zzgmVarZza.zzd, zzf().zzd(zzpVar.zza));
        zzq().zza(zzgmVarZza, zze().zzb(zzpVar.zza));
        zzbh zzbhVarZza = zzgmVarZza.zza();
        if ("_cmp".equals(zzbhVarZza.zza) && "referrer API v2".equals(zzbhVarZza.zzb.zzd("_cis"))) {
            String strZzd = zzbhVarZza.zzb.zzd("gclid");
            if (!TextUtils.isEmpty(strZzd)) {
                zza(new zzok("_lgclid", zzbhVarZza.zzd, strZzd, "auto"), zzpVar);
            }
        }
        zza(zzbhVarZza, zzpVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @n1
    @m1
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void zza(String str, int i10, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        zzl().zzt();
        zzs();
        Preconditions.checkNotEmpty(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.zzu = false;
                zzaa();
                throw th2;
            }
        }
        zzj().zzp().zza("onConfigFetched. Response size", Integer.valueOf(bArr.length));
        zzf().zzp();
        try {
            zzh zzhVarZze = zzf().zze(str);
            boolean z10 = (i10 == 200 || i10 == 204 || i10 == 304) && th == null;
            if (zzhVarZze == null) {
                zzj().zzu().zza("App does not exist in onConfigFetched. appId", zzgi.zza(str));
            } else if (!z10 && i10 != 404) {
                zzhVarZze.zzm(zzb().currentTimeMillis());
                zzf().zza(zzhVarZze, false, false);
                zzj().zzp().zza("Fetching config failed. code, error", Integer.valueOf(i10), th);
                zzi().zzi(str);
                this.zzj.zze.zza(zzb().currentTimeMillis());
                if (i10 == 503 || i10 == 429) {
                    this.zzj.zzc.zza(zzb().currentTimeMillis());
                }
                zzac();
            } else {
                List<String> list = map != null ? map.get("Last-Modified") : null;
                String str2 = (list == null || list.isEmpty()) ? null : list.get(0);
                List<String> list2 = map != null ? map.get("ETag") : null;
                String str3 = (list2 == null || list2.isEmpty()) ? null : list2.get(0);
                if (i10 != 404 && i10 != 304) {
                    if (!zzi().zza(str, bArr, str2, str3)) {
                        zzf().zzu();
                        this.zzu = false;
                        zzaa();
                        return;
                    }
                } else if (zzi().zzc(str) == null && !zzi().zza(str, null, null, null)) {
                    zzf().zzu();
                    this.zzu = false;
                    zzaa();
                    return;
                }
                zzhVarZze.zzd(zzb().currentTimeMillis());
                zzf().zza(zzhVarZze, false, false);
                if (i10 == 404) {
                    zzj().zzv().zza("Config not found. Using empty config. appId", str);
                } else {
                    zzj().zzp().zza("Successfully fetched config. Got network response. code, size", Integer.valueOf(i10), Integer.valueOf(bArr.length));
                }
                if (zzh().zzu() && zzad()) {
                    zzw();
                } else if (zze().zza(zzbj.zzbz) && zzh().zzu() && zzf().zzs(zzhVarZze.zzac())) {
                    zze(zzhVarZze.zzac());
                } else {
                    zzac();
                }
            }
            zzf().zzw();
            zzf().zzu();
            this.zzu = false;
            zzaa();
        } catch (Throwable th3) {
            zzf().zzu();
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    @n1
    @m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final zzaz zza(String str, zzaz zzazVar, zzjc zzjcVar, zzai zzaiVar) {
        zzjb zzjbVar;
        int iZza = 90;
        if (zzi().zzb(str) == null) {
            if (zzazVar.zzc() == zzjb.DENIED) {
                iZza = zzazVar.zza();
                zzaiVar.zza(zzjc.zza.AD_USER_DATA, iZza);
            } else {
                zzaiVar.zza(zzjc.zza.AD_USER_DATA, zzal.FAILSAFE);
            }
            return new zzaz(Boolean.FALSE, iZza, Boolean.TRUE, "-");
        }
        zzjb zzjbVarZzc = zzazVar.zzc();
        zzjb zzjbVar2 = zzjb.GRANTED;
        if (zzjbVarZzc != zzjbVar2 && zzjbVarZzc != (zzjbVar = zzjb.DENIED)) {
            boolean z10 = true;
            if (zzox.zza() && zze().zza(zzbj.zzcw)) {
                if (zzjbVarZzc == zzjb.POLICY) {
                    zzhg zzhgVar = this.zzb;
                    zzjc.zza zzaVar = zzjc.zza.AD_USER_DATA;
                    zzjb zzjbVarZza = zzhgVar.zza(str, zzaVar);
                    if (zzjbVarZza != zzjb.UNINITIALIZED) {
                        zzaiVar.zza(zzaVar, zzal.REMOTE_ENFORCED_DEFAULT);
                        zzjbVarZzc = zzjbVarZza;
                    } else {
                        zzhg zzhgVar2 = this.zzb;
                        zzjc.zza zzaVar2 = zzjc.zza.AD_USER_DATA;
                        zzjc.zza zzaVarZzb = zzhgVar2.zzb(str, zzaVar2);
                        zzjb zzjbVarZzc2 = zzjcVar.zzc();
                        if (zzjbVarZzc2 != zzjbVar2 && zzjbVarZzc2 != zzjbVar) {
                            z10 = false;
                        }
                        if (zzaVarZzb == zzjc.zza.AD_STORAGE && z10) {
                            zzaiVar.zza(zzaVar2, zzal.REMOTE_DELEGATION);
                            zzjbVarZzc = zzjbVarZzc2;
                        } else {
                            zzaiVar.zza(zzaVar2, zzal.REMOTE_DEFAULT);
                            zzjbVarZzc = this.zzb.zzc(str, zzaVar2) ? zzjbVar2 : zzjbVar;
                        }
                    }
                }
            } else {
                zzjb zzjbVar3 = zzjb.UNINITIALIZED;
                if (zzjbVarZzc != zzjbVar3 && zzjbVarZzc != zzjb.POLICY) {
                    z10 = false;
                }
                Preconditions.checkArgument(z10);
                zzhg zzhgVar3 = this.zzb;
                zzjc.zza zzaVar3 = zzjc.zza.AD_USER_DATA;
                zzjc.zza zzaVarZzb2 = zzhgVar3.zzb(str, zzaVar3);
                Boolean boolZze = zzjcVar.zze();
                if (zzaVarZzb2 == zzjc.zza.AD_STORAGE && boolZze != null) {
                    zzjbVarZzc = boolZze.booleanValue() ? zzjbVar2 : zzjbVar;
                    zzaiVar.zza(zzaVar3, zzal.REMOTE_DELEGATION);
                }
                if (zzjbVarZzc == zzjbVar3) {
                    if (!this.zzb.zzc(str, zzaVar3)) {
                        zzjbVar2 = zzjbVar;
                    }
                    zzaiVar.zza(zzaVar3, zzal.REMOTE_DEFAULT);
                }
            }
        } else {
            iZza = zzazVar.zza();
            zzaiVar.zza(zzjc.zza.AD_USER_DATA, iZza);
        }
        boolean zZzn = this.zzb.zzn(str);
        SortedSet<String> sortedSetZzh = zzi().zzh(str);
        if (zzjbVarZzc != zzjb.DENIED && !sortedSetZzh.isEmpty()) {
            return new zzaz(Boolean.TRUE, iZza, Boolean.valueOf(zZzn), zZzn ? TextUtils.join("", sortedSetZzh) : "");
        }
        return new zzaz(Boolean.FALSE, iZza, Boolean.valueOf(zZzn), "-");
    }

    @n1
    final void zzb(zzh zzhVar, zzgn.zzk.zza zzaVar) {
        zzl().zzt();
        zzs();
        zzgn.zza.C0823zza c0823zzaZzc = zzgn.zza.zzc();
        byte[] bArrZzav = zzhVar.zzav();
        if (bArrZzav != null) {
            try {
                c0823zzaZzc = (zzgn.zza.C0823zza) zzol.zza(c0823zzaZzc, bArrZzav);
            } catch (com.google.android.gms.internal.measurement.zzlk unused) {
                zzj().zzu().zza("Failed to parse locally stored ad campaign info. appId", zzgi.zza(zzhVar.zzac()));
            }
        }
        for (zzgn.zzf zzfVar : zzaVar.zzaa()) {
            if (zzfVar.zzg().equals("_cmp")) {
                String str = (String) zzol.zza(zzfVar, "gclid", "");
                String str2 = (String) zzol.zza(zzfVar, "gbraid", "");
                String str3 = (String) zzol.zza(zzfVar, "gad_source", "");
                if (!str.isEmpty() || !str2.isEmpty()) {
                    long jLongValue = ((Long) zzol.zza(zzfVar, "click_timestamp", (Object) 0L)).longValue();
                    if (jLongValue <= 0) {
                        jLongValue = zzfVar.zzd();
                    }
                    if ("referrer API v2".equals(zzol.zzb(zzfVar, "_cis"))) {
                        if (jLongValue > c0823zzaZzc.zzb()) {
                            if (str.isEmpty()) {
                                c0823zzaZzc.zzh();
                            } else {
                                c0823zzaZzc.zzf(str);
                            }
                            if (str2.isEmpty()) {
                                c0823zzaZzc.zzg();
                            } else {
                                c0823zzaZzc.zze(str2);
                            }
                            if (str3.isEmpty()) {
                                c0823zzaZzc.zzf();
                            } else {
                                c0823zzaZzc.zzd(str3);
                            }
                            c0823zzaZzc.zzb(jLongValue);
                        }
                    } else if (jLongValue > c0823zzaZzc.zza()) {
                        if (str.isEmpty()) {
                            c0823zzaZzc.zze();
                        } else {
                            c0823zzaZzc.zzc(str);
                        }
                        if (str2.isEmpty()) {
                            c0823zzaZzc.zzd();
                        } else {
                            c0823zzaZzc.zzb(str2);
                        }
                        if (str3.isEmpty()) {
                            c0823zzaZzc.zzc();
                        } else {
                            c0823zzaZzc.zza(str3);
                        }
                        c0823zzaZzc.zza(jLongValue);
                    }
                }
            }
        }
        if (!((zzgn.zza) ((com.google.android.gms.internal.measurement.zzlc) c0823zzaZzc.zzai())).equals(zzgn.zza.zze())) {
            zzaVar.zza((zzgn.zza) ((com.google.android.gms.internal.measurement.zzlc) c0823zzaZzc.zzai()));
        }
        zzhVar.zza(((zzgn.zza) ((com.google.android.gms.internal.measurement.zzlc) c0823zzaZzc.zzai())).zzca());
        if (zzhVar.zzas()) {
            zzf().zza(zzhVar, false, false);
        }
    }

    private static zznr zza(zznr zznrVar) {
        if (zznrVar != null) {
            if (zznrVar.zzan()) {
                return zznrVar;
            }
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(zznrVar.getClass())));
        }
        throw new IllegalStateException("Upload Component not created");
    }

    public static zznv zza(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zza == null) {
            synchronized (zznv.class) {
                try {
                    if (zza == null) {
                        zza = new zznv((zzoh) Preconditions.checkNotNull(new zzoh(context)));
                    }
                } finally {
                }
            }
        }
        return zza;
    }

    @n1
    private final Boolean zza(zzh zzhVar) {
        try {
            if (zzhVar.zze() != -2147483648L) {
                if (zzhVar.zze() == Wrappers.packageManager(this.zzm.zza()).getPackageInfo(zzhVar.zzac(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = Wrappers.packageManager(this.zzm.zza()).getPackageInfo(zzhVar.zzac(), 0).versionName;
                String strZzaf = zzhVar.zzaf();
                if (strZzaf != null && strZzaf.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @n1
    final void zzb(zzaf zzafVar) {
        zzp zzpVarZzc = zzc((String) Preconditions.checkNotNull(zzafVar.zza));
        if (zzpVarZzc != null) {
            zzb(zzafVar, zzpVarZzc);
        }
    }

    @n1
    final void zzb(zzaf zzafVar, zzp zzpVar) {
        boolean z10;
        Preconditions.checkNotNull(zzafVar);
        Preconditions.checkNotEmpty(zzafVar.zza);
        Preconditions.checkNotNull(zzafVar.zzb);
        Preconditions.checkNotNull(zzafVar.zzc);
        Preconditions.checkNotEmpty(zzafVar.zzc.zza);
        zzl().zzt();
        zzs();
        if (zzi(zzpVar)) {
            if (!zzpVar.zzh) {
                zza(zzpVar);
                return;
            }
            zzaf zzafVar2 = new zzaf(zzafVar);
            boolean z11 = false;
            zzafVar2.zze = false;
            zzf().zzp();
            try {
                zzaf zzafVarZzc = zzf().zzc((String) Preconditions.checkNotNull(zzafVar2.zza), zzafVar2.zzc.zza);
                if (zzafVarZzc != null && !zzafVarZzc.zzb.equals(zzafVar2.zzb)) {
                    zzj().zzu().zza("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzm.zzk().zzc(zzafVar2.zzc.zza), zzafVar2.zzb, zzafVarZzc.zzb);
                }
                if (zzafVarZzc != null && (z10 = zzafVarZzc.zze)) {
                    zzafVar2.zzb = zzafVarZzc.zzb;
                    zzafVar2.zzd = zzafVarZzc.zzd;
                    zzafVar2.zzh = zzafVarZzc.zzh;
                    zzafVar2.zzf = zzafVarZzc.zzf;
                    zzafVar2.zzi = zzafVarZzc.zzi;
                    zzafVar2.zze = z10;
                    zzok zzokVar = zzafVar2.zzc;
                    zzafVar2.zzc = new zzok(zzokVar.zza, zzafVarZzc.zzc.zzb, zzokVar.zza(), zzafVarZzc.zzc.zze);
                } else if (TextUtils.isEmpty(zzafVar2.zzf)) {
                    zzok zzokVar2 = zzafVar2.zzc;
                    zzafVar2.zzc = new zzok(zzokVar2.zza, zzafVar2.zzd, zzokVar2.zza(), zzafVar2.zzc.zze);
                    z11 = true;
                    zzafVar2.zze = true;
                }
                if (zzafVar2.zze) {
                    zzok zzokVar3 = zzafVar2.zzc;
                    zzom zzomVar = new zzom((String) Preconditions.checkNotNull(zzafVar2.zza), zzafVar2.zzb, zzokVar3.zza, zzokVar3.zzb, Preconditions.checkNotNull(zzokVar3.zza()));
                    if (zzf().zza(zzomVar)) {
                        zzj().zzc().zza("User property updated immediately", zzafVar2.zza, this.zzm.zzk().zzc(zzomVar.zzc), zzomVar.zze);
                    } else {
                        zzj().zzg().zza("(2)Too many active user properties, ignoring", zzgi.zza(zzafVar2.zza), this.zzm.zzk().zzc(zzomVar.zzc), zzomVar.zze);
                    }
                    if (z11 && zzafVar2.zzi != null) {
                        zzc(new zzbh(zzafVar2.zzi, zzafVar2.zzd), zzpVar);
                    }
                }
                if (zzf().zza(zzafVar2)) {
                    zzj().zzc().zza("Conditional property added", zzafVar2.zza, this.zzm.zzk().zzc(zzafVar2.zzc.zza), zzafVar2.zzc.zza());
                } else {
                    zzj().zzg().zza("Too many conditional properties, ignoring", zzgi.zza(zzafVar2.zza), this.zzm.zzk().zzc(zzafVar2.zzc.zza), zzafVar2.zzc.zza());
                }
                zzf().zzw();
                zzf().zzu();
            } catch (Throwable th) {
                zzf().zzu();
                throw th;
            }
        }
    }

    @n1
    private final String zza(zzjc zzjcVar) {
        if (!zzjcVar.zzj()) {
            return null;
        }
        byte[] bArr = new byte[16];
        zzq().zzv().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    static /* synthetic */ void zza(zznv zznvVar, zzoh zzohVar) {
        zznvVar.zzl().zzt();
        zznvVar.zzl = new zzhd(zznvVar);
        zzam zzamVar = new zzam(zznvVar);
        zzamVar.zzam();
        zznvVar.zzd = zzamVar;
        zznvVar.zze().zza((zzaj) Preconditions.checkNotNull(zznvVar.zzb));
        zzms zzmsVar = new zzms(zznvVar);
        zzmsVar.zzam();
        zznvVar.zzj = zzmsVar;
        zzv zzvVar = new zzv(zznvVar);
        zzvVar.zzam();
        zznvVar.zzg = zzvVar;
        zzlf zzlfVar = new zzlf(zznvVar);
        zzlfVar.zzam();
        zznvVar.zzi = zzlfVar;
        zznm zznmVar = new zznm(zznvVar);
        zznmVar.zzam();
        zznvVar.zzf = zznmVar;
        zznvVar.zze = new zzgs(zznvVar);
        if (zznvVar.zzs != zznvVar.zzt) {
            zznvVar.zzj().zzg().zza("Not all upload components initialized", Integer.valueOf(zznvVar.zzs), Integer.valueOf(zznvVar.zzt));
        }
        zznvVar.zzn = true;
    }

    @n1
    final void zza(Runnable runnable) {
        zzl().zzt();
        if (this.zzq == null) {
            this.zzq = new ArrayList();
        }
        this.zzq.add(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zza(String str, zzgn.zzk.zza zzaVar) {
        int iZza;
        int iIndexOf;
        Set<String> setZzg = zzi().zzg(str);
        if (setZzg != null) {
            zzaVar.zzd(setZzg);
        }
        if (zzi().zzq(str)) {
            zzaVar.zzj();
        }
        if (zzi().zzt(str)) {
            String strZzy = zzaVar.zzy();
            if (!TextUtils.isEmpty(strZzy) && (iIndexOf = strZzy.indexOf(".")) != -1) {
                zzaVar.zzo(strZzy.substring(0, iIndexOf));
            }
        }
        if (zzi().zzu(str) && (iZza = zzol.zza(zzaVar, "_id")) != -1) {
            zzaVar.zzc(iZza);
        }
        if (zzi().zzs(str)) {
            zzaVar.zzk();
        }
        if (zzi().zzp(str)) {
            zzaVar.zzh();
            if (!zzpd.zza() || !zze().zza(zzbj.zzdc) || zzb(str).zzj()) {
                zzb zzbVar = this.zzae.get(str);
                if (zzbVar != null) {
                    if (zze().zzc(str, zzbj.zzaw) + zzbVar.zzb < zzb().elapsedRealtime()) {
                        zzbVar = new zzb();
                        this.zzae.put(str, zzbVar);
                    }
                    zzaVar.zzk(zzbVar.zza);
                }
            }
        }
        if (zzi().zzr(str)) {
            zzaVar.zzr();
        }
    }

    @n1
    final void zza(zzh zzhVar, zzgn.zzk.zza zzaVar) {
        zzgn.zzo zzoVar;
        zzl().zzt();
        zzs();
        zzai zzaiVarZza = zzai.zza(zzaVar.zzv());
        if (zzox.zza() && zze().zza(zzbj.zzcw)) {
            String strZzac = zzhVar.zzac();
            zzl().zzt();
            zzs();
            zzjc zzjcVarZzb = zzb(strZzac);
            int[] iArr = zzoc.zza;
            int i10 = iArr[zzjcVarZzb.zzc().ordinal()];
            if (i10 == 1) {
                zzaiVarZza.zza(zzjc.zza.AD_STORAGE, zzal.REMOTE_ENFORCED_DEFAULT);
            } else if (i10 != 2 && i10 != 3) {
                zzaiVarZza.zza(zzjc.zza.AD_STORAGE, zzal.FAILSAFE);
            } else {
                zzaiVarZza.zza(zzjc.zza.AD_STORAGE, zzjcVarZzb.zza());
            }
            int i11 = iArr[zzjcVarZzb.zzd().ordinal()];
            if (i11 == 1) {
                zzaiVarZza.zza(zzjc.zza.ANALYTICS_STORAGE, zzal.REMOTE_ENFORCED_DEFAULT);
            } else if (i11 != 2 && i11 != 3) {
                zzaiVarZza.zza(zzjc.zza.ANALYTICS_STORAGE, zzal.FAILSAFE);
            } else {
                zzaiVarZza.zza(zzjc.zza.ANALYTICS_STORAGE, zzjcVarZzb.zza());
            }
        } else {
            String strZzac2 = zzhVar.zzac();
            zzl().zzt();
            zzs();
            zzjc zzjcVarZzb2 = zzb(strZzac2);
            if (zzjcVarZzb2.zze() != null) {
                zzaiVarZza.zza(zzjc.zza.AD_STORAGE, zzjcVarZzb2.zza());
            } else {
                zzaiVarZza.zza(zzjc.zza.AD_STORAGE, zzal.FAILSAFE);
            }
            if (zzjcVarZzb2.zzf() != null) {
                zzaiVarZza.zza(zzjc.zza.ANALYTICS_STORAGE, zzjcVarZzb2.zza());
            } else {
                zzaiVarZza.zza(zzjc.zza.ANALYTICS_STORAGE, zzal.FAILSAFE);
            }
        }
        String strZzac3 = zzhVar.zzac();
        zzl().zzt();
        zzs();
        zzaz zzazVarZza = zza(strZzac3, zzd(strZzac3), zzb(strZzac3), zzaiVarZza);
        zzaVar.zzb(((Boolean) Preconditions.checkNotNull(zzazVarZza.zzd())).booleanValue());
        if (!TextUtils.isEmpty(zzazVarZza.zze())) {
            zzaVar.zzh(zzazVarZza.zze());
        }
        zzl().zzt();
        zzs();
        Iterator it = zzaVar.zzab().iterator();
        while (true) {
            if (it.hasNext()) {
                zzoVar = (zzgn.zzo) it.next();
                if ("_npa".equals(zzoVar.zzg())) {
                    break;
                }
            } else {
                zzoVar = null;
                break;
            }
        }
        if (zzoVar != null) {
            zzjc.zza zzaVar2 = zzjc.zza.AD_PERSONALIZATION;
            if (zzaiVarZza.zza(zzaVar2) == zzal.UNSET) {
                zzom zzomVarZze = zzf().zze(zzhVar.zzac(), "_npa");
                if (zzomVarZze != null) {
                    if ("tcf".equals(zzomVarZze.zzb)) {
                        zzaiVarZza.zza(zzaVar2, zzal.TCF);
                    } else if ("app".equals(zzomVarZze.zzb)) {
                        zzaiVarZza.zza(zzaVar2, zzal.API);
                    } else {
                        zzaiVarZza.zza(zzaVar2, zzal.MANIFEST);
                    }
                } else {
                    Boolean boolZzx = zzhVar.zzx();
                    if (boolZzx != null && ((boolZzx != Boolean.TRUE || zzoVar.zzc() == 1) && (boolZzx != Boolean.FALSE || zzoVar.zzc() == 0))) {
                        zzaiVarZza.zza(zzaVar2, zzal.MANIFEST);
                    } else {
                        zzaiVarZza.zza(zzaVar2, zzal.API);
                    }
                }
            }
        } else {
            int iZza = zza(zzhVar.zzac(), zzaiVarZza);
            zzaVar.zza((zzgn.zzo) ((com.google.android.gms.internal.measurement.zzlc) zzgn.zzo.zze().zza("_npa").zzb(zzb().currentTimeMillis()).zza(iZza).zzai()));
            zzj().zzp().zza("Setting user property", "non_personalized_ads(_npa)", Integer.valueOf(iZza));
        }
        zzaVar.zzf(zzaiVarZza.toString());
        boolean zZzn = this.zzb.zzn(zzhVar.zzac());
        List listZzaa = zzaVar.zzaa();
        int i12 = 0;
        for (int i13 = 0; i13 < listZzaa.size(); i13++) {
            if ("_tcf".equals(((zzgn.zzf) listZzaa.get(i13)).zzg())) {
                zzgn.zzf.zza zzaVar3 = (zzgn.zzf.zza) ((zzgn.zzf) listZzaa.get(i13)).zzcd();
                List listZzf = zzaVar3.zzf();
                while (true) {
                    if (i12 >= listZzf.size()) {
                        break;
                    }
                    if ("_tcfd".equals(((zzgn.zzh) listZzf.get(i12)).zzg())) {
                        zzaVar3.zza(i12, zzgn.zzh.zze().zza("_tcfd").zzb(zzni.zza(((zzgn.zzh) listZzf.get(i12)).zzh(), zZzn)));
                        break;
                    }
                    i12++;
                }
                zzaVar.zza(i13, zzaVar3);
                return;
            }
        }
    }

    @m1
    private static void zza(zzgn.zzf.zza zzaVar, int i10, String str) {
        List listZzf = zzaVar.zzf();
        for (int i11 = 0; i11 < listZzf.size(); i11++) {
            if ("_err".equals(((zzgn.zzh) listZzf.get(i11)).zzg())) {
                return;
            }
        }
        zzaVar.zza((zzgn.zzh) ((com.google.android.gms.internal.measurement.zzlc) zzgn.zzh.zze().zza("_err").zza(i10).zzai())).zza((zzgn.zzh) ((com.google.android.gms.internal.measurement.zzlc) zzgn.zzh.zze().zza("_ev").zzb(str).zzai()));
    }

    @n1
    final void zza(zzbh zzbhVar, zzp zzpVar) {
        zzbh zzbhVar2;
        List<zzaf> listZza;
        List<zzaf> listZza2;
        List<zzaf> listZza3;
        String str;
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzl().zzt();
        zzs();
        String str2 = zzpVar.zza;
        long j10 = zzbhVar.zzd;
        zzgm zzgmVarZza = zzgm.zza(zzbhVar);
        zzl().zzt();
        int i10 = 0;
        zzop.zza((this.zzaf == null || (str = this.zzag) == null || !str.equals(str2)) ? null : this.zzaf, zzgmVarZza.zzd, false);
        zzbh zzbhVarZza = zzgmVarZza.zza();
        zzp();
        if (zzol.zza(zzbhVarZza, zzpVar)) {
            if (!zzpVar.zzh) {
                zza(zzpVar);
                return;
            }
            List<String> list = zzpVar.zzs;
            if (list == null) {
                zzbhVar2 = zzbhVarZza;
            } else if (list.contains(zzbhVarZza.zza)) {
                Bundle bundleZzb = zzbhVarZza.zzb.zzb();
                bundleZzb.putLong("ga_safelisted", 1L);
                zzbhVar2 = new zzbh(zzbhVarZza.zza, new zzbc(bundleZzb), zzbhVarZza.zzc, zzbhVarZza.zzd);
            } else {
                zzj().zzc().zza("Dropping non-safelisted event. appId, event name, origin", str2, zzbhVarZza.zza, zzbhVarZza.zzc);
                return;
            }
            zzf().zzp();
            try {
                zzam zzamVarZzf = zzf();
                Preconditions.checkNotEmpty(str2);
                zzamVarZzf.zzt();
                zzamVarZzf.zzal();
                if (j10 < 0) {
                    zzamVarZzf.zzj().zzu().zza("Invalid time querying timed out conditional properties", zzgi.zza(str2), Long.valueOf(j10));
                    listZza = Collections.EMPTY_LIST;
                } else {
                    listZza = zzamVarZzf.zza("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j10)});
                }
                for (zzaf zzafVar : listZza) {
                    if (zzafVar != null) {
                        zzj().zzp().zza("User property timed out", zzafVar.zza, this.zzm.zzk().zzc(zzafVar.zzc.zza), zzafVar.zzc.zza());
                        if (zzafVar.zzg != null) {
                            zzc(new zzbh(zzafVar.zzg, j10), zzpVar);
                        }
                        zzf().zza(str2, zzafVar.zzc.zza);
                    }
                }
                zzam zzamVarZzf2 = zzf();
                Preconditions.checkNotEmpty(str2);
                zzamVarZzf2.zzt();
                zzamVarZzf2.zzal();
                if (j10 < 0) {
                    zzamVarZzf2.zzj().zzu().zza("Invalid time querying expired conditional properties", zzgi.zza(str2), Long.valueOf(j10));
                    listZza2 = Collections.EMPTY_LIST;
                } else {
                    listZza2 = zzamVarZzf2.zza("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j10)});
                }
                ArrayList arrayList = new ArrayList(listZza2.size());
                for (zzaf zzafVar2 : listZza2) {
                    if (zzafVar2 != null) {
                        zzj().zzp().zza("User property expired", zzafVar2.zza, this.zzm.zzk().zzc(zzafVar2.zzc.zza), zzafVar2.zzc.zza());
                        zzf().zzh(str2, zzafVar2.zzc.zza);
                        zzbh zzbhVar3 = zzafVar2.zzk;
                        if (zzbhVar3 != null) {
                            arrayList.add(zzbhVar3);
                        }
                        zzf().zza(str2, zzafVar2.zzc.zza);
                    }
                }
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    zzc(new zzbh((zzbh) obj, j10), zzpVar);
                }
                zzam zzamVarZzf3 = zzf();
                String str3 = zzbhVar2.zza;
                Preconditions.checkNotEmpty(str2);
                Preconditions.checkNotEmpty(str3);
                zzamVarZzf3.zzt();
                zzamVarZzf3.zzal();
                if (j10 < 0) {
                    zzamVarZzf3.zzj().zzu().zza("Invalid time querying triggered conditional properties", zzgi.zza(str2), zzamVarZzf3.zzi().zza(str3), Long.valueOf(j10));
                    listZza3 = Collections.EMPTY_LIST;
                } else {
                    listZza3 = zzamVarZzf3.zza("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j10)});
                }
                ArrayList arrayList2 = new ArrayList(listZza3.size());
                for (zzaf zzafVar3 : listZza3) {
                    if (zzafVar3 != null) {
                        zzok zzokVar = zzafVar3.zzc;
                        zzom zzomVar = new zzom((String) Preconditions.checkNotNull(zzafVar3.zza), zzafVar3.zzb, zzokVar.zza, j10, Preconditions.checkNotNull(zzokVar.zza()));
                        if (zzf().zza(zzomVar)) {
                            zzj().zzp().zza("User property triggered", zzafVar3.zza, this.zzm.zzk().zzc(zzomVar.zzc), zzomVar.zze);
                        } else {
                            zzj().zzg().zza("Too many active user properties, ignoring", zzgi.zza(zzafVar3.zza), this.zzm.zzk().zzc(zzomVar.zzc), zzomVar.zze);
                        }
                        zzbh zzbhVar4 = zzafVar3.zzi;
                        if (zzbhVar4 != null) {
                            arrayList2.add(zzbhVar4);
                        }
                        zzafVar3.zzc = new zzok(zzomVar);
                        zzafVar3.zze = true;
                        zzf().zza(zzafVar3);
                    }
                }
                zzc(zzbhVar2, zzpVar);
                int size2 = arrayList2.size();
                while (i10 < size2) {
                    Object obj2 = arrayList2.get(i10);
                    i10++;
                    zzc(new zzbh((zzbh) obj2, j10), zzpVar);
                }
                zzf().zzw();
                zzf().zzu();
            } catch (Throwable th) {
                zzf().zzu();
                throw th;
            }
        }
    }

    @n1
    final void zza(zzbh zzbhVar, String str) {
        zzh zzhVarZze = zzf().zze(str);
        if (zzhVarZze != null && !TextUtils.isEmpty(zzhVarZze.zzaf())) {
            Boolean boolZza = zza(zzhVarZze);
            if (boolZza == null) {
                if (!"_ui".equals(zzbhVar.zza)) {
                    zzj().zzu().zza("Could not find package. appId", zzgi.zza(str));
                }
            } else if (!boolZza.booleanValue()) {
                zzj().zzg().zza("App version does not match; dropping event. appId", zzgi.zza(str));
                return;
            }
            zzb(zzbhVar, new zzp(str, zzhVarZze.zzah(), zzhVarZze.zzaf(), zzhVarZze.zze(), zzhVarZze.zzae(), zzhVarZze.zzq(), zzhVarZze.zzn(), (String) null, zzhVarZze.zzar(), false, zzhVarZze.zzag(), zzhVarZze.zzd(), 0L, 0, zzhVarZze.zzaq(), false, zzhVarZze.zzaa(), zzhVarZze.zzx(), zzhVarZze.zzo(), zzhVarZze.zzan(), (String) null, zzb(str).zzh(), "", (String) null, zzhVarZze.zzat(), zzhVarZze.zzw(), zzb(str).zza(), zzd(str).zzf(), zzhVarZze.zza(), zzhVarZze.zzf(), zzhVarZze.zzam(), zzhVarZze.zzak()));
            return;
        }
        zzj().zzc().zza("No app data available; dropping event", str);
    }

    @m1
    private final void zza(zzgn.zzk.zza zzaVar, long j10, boolean z10) {
        String str;
        zzom zzomVar;
        String str2;
        if (z10) {
            str = "_se";
        } else {
            str = "_lte";
        }
        String str3 = str;
        zzom zzomVarZze = zzf().zze(zzaVar.zzt(), str3);
        if (zzomVarZze != null && zzomVarZze.zze != null) {
            zzomVar = new zzom(zzaVar.zzt(), "auto", str3, zzb().currentTimeMillis(), Long.valueOf(((Long) zzomVarZze.zze).longValue() + j10));
        } else {
            zzomVar = new zzom(zzaVar.zzt(), "auto", str3, zzb().currentTimeMillis(), Long.valueOf(j10));
        }
        zzgn.zzo zzoVar = (zzgn.zzo) ((com.google.android.gms.internal.measurement.zzlc) zzgn.zzo.zze().zza(str3).zzb(zzb().currentTimeMillis()).zza(((Long) zzomVar.zze).longValue()).zzai());
        int iZza = zzol.zza(zzaVar, str3);
        if (iZza >= 0) {
            zzaVar.zza(iZza, zzoVar);
        } else {
            zzaVar.zza(zzoVar);
        }
        if (j10 > 0) {
            zzf().zza(zzomVar);
            if (z10) {
                str2 = "session-scoped";
            } else {
                str2 = "lifetime";
            }
            zzj().zzp().zza("Updated engagement user property. scope, value", str2, zzomVar.zze);
        }
    }

    final void zza(boolean z10) {
        zzac();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6 A[Catch: all -> 0x0010, SQLiteException -> 0x0054, TryCatch #1 {SQLiteException -> 0x0054, blocks: (B:18:0x003f, B:20:0x0045, B:27:0x0067, B:29:0x0079, B:33:0x0088, B:35:0x008e, B:37:0x0098, B:39:0x00bc, B:70:0x0166, B:72:0x0179, B:74:0x017f, B:83:0x01ae, B:75:0x0183, B:77:0x018f, B:79:0x0199, B:81:0x01a3, B:82:0x01a7, B:84:0x01b1, B:85:0x01b8, B:38:0x00a6, B:26:0x0058), top: B:98:0x003f, outer: #0 }] */
    @n1
    @m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zza(boolean z10, int i10, Throwable th, byte[] bArr, String str, List<Pair<zzgn.zzj, zzns>> list) {
        byte[] bArr2;
        zzl().zzt();
        zzs();
        if (bArr == null) {
            try {
                bArr2 = new byte[0];
            } catch (Throwable th2) {
                this.zzv = false;
                zzaa();
                throw th2;
            }
        } else {
            bArr2 = bArr;
        }
        List<Long> list2 = (List) Preconditions.checkNotNull(this.zzz);
        this.zzz = null;
        if ((zzpo.zza() && zze().zza(zzbj.zzcr) && !z10) || ((i10 == 200 || i10 == 204) && th == null)) {
            try {
                if (!zzpo.zza() || !zze().zza(zzbj.zzcr) || z10) {
                    this.zzj.zzd.zza(zzb().currentTimeMillis());
                }
                this.zzj.zze.zza(0L);
                zzac();
                if (zzpo.zza()) {
                    zzah zzahVarZze = zze();
                    zzfz<Boolean> zzfzVar = zzbj.zzcr;
                    if (zzahVarZze.zza(zzfzVar) && !z10) {
                        if (zzpo.zza() && zze().zza(zzfzVar)) {
                            zzj().zzp().zza("Purged empty bundles");
                        }
                    } else {
                        zzj().zzp().zza("Successful upload. Got network response. code, size", Integer.valueOf(i10), Integer.valueOf(bArr2.length));
                    }
                    zzf().zzp();
                    try {
                        if (zze().zza(zzbj.zzbz)) {
                            for (Pair<zzgn.zzj, zzns> pair : list) {
                                zzgn.zzj zzjVar = (zzgn.zzj) pair.first;
                                zzns zznsVar = (zzns) pair.second;
                                zzf().zza(str, zzjVar, zznsVar.zzb(), zznsVar.zzc(), zznsVar.zza());
                            }
                        }
                        for (Long l10 : list2) {
                            try {
                                zzam zzamVarZzf = zzf();
                                long jLongValue = l10.longValue();
                                zzamVarZzf.zzt();
                                zzamVarZzf.zzal();
                                try {
                                    if (zzamVarZzf.e_().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) != 1) {
                                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                                    }
                                } catch (SQLiteException e10) {
                                    zzamVarZzf.zzj().zzg().zza("Failed to delete a bundle in a queue table", e10);
                                    throw e10;
                                }
                            } catch (SQLiteException e11) {
                                List<Long> list3 = this.zzaa;
                                if (list3 != null) {
                                    if (!list3.contains(l10)) {
                                        throw e11;
                                    }
                                } else {
                                    throw e11;
                                }
                            }
                        }
                        zzf().zzw();
                        zzf().zzu();
                        this.zzaa = null;
                        if (zzh().zzu() && zzad()) {
                            zzw();
                        } else if (zze().zza(zzbj.zzbz) && zzh().zzu() && zzf().zzs(str)) {
                            zze(str);
                        } else {
                            this.zzab = -1L;
                            zzac();
                        }
                        this.zzp = 0L;
                    } catch (Throwable th3) {
                        zzf().zzu();
                        throw th3;
                    }
                }
            } catch (SQLiteException e12) {
                zzj().zzg().zza("Database error while trying to delete uploaded bundles", e12);
                this.zzp = zzb().elapsedRealtime();
                zzj().zzp().zza("Disable upload, time", Long.valueOf(this.zzp));
            }
        } else {
            zzj().zzp().zza("Network upload failed. Will retry later. code, error", Integer.valueOf(i10), th);
            this.zzj.zze.zza(zzb().currentTimeMillis());
            if (i10 == 503 || i10 == 429) {
                this.zzj.zzc.zza(zzb().currentTimeMillis());
            }
            zzf().zza(list2);
            zzac();
        }
        this.zzv = false;
        zzaa();
    }

    @n1
    @m1
    final void zza(@o0 String str, int i10, Throwable th, byte[] bArr, zzog zzogVar) {
        zzl().zzt();
        zzs();
        try {
            if ((i10 == 200 || i10 == 204) && th == null) {
                if (zzogVar != null) {
                    zzam zzamVarZzf = zzf();
                    Long lValueOf = Long.valueOf(zzogVar.zza());
                    zzamVarZzf.zzt();
                    zzamVarZzf.zzal();
                    Preconditions.checkNotNull(lValueOf);
                    if (!zzrw.zza() || zzamVarZzf.zze().zza(zzbj.zzbz)) {
                        try {
                            if (zzamVarZzf.e_().delete("upload_queue", "rowid=?", new String[]{String.valueOf(lValueOf)}) != 1) {
                                zzamVarZzf.zzj().zzu().zza("Deleted fewer rows from upload_queue than expected");
                            }
                        } catch (SQLiteException e10) {
                            zzamVarZzf.zzj().zzg().zza("Failed to delete a MeasurementBatch in a upload_queue table", e10);
                            throw e10;
                        }
                    }
                }
                zzj().zzp().zza("Successfully uploaded batch from upload queue. appId, status", str, Integer.valueOf(i10));
                if (zze().zza(zzbj.zzbz) && zzh().zzu() && zzf().zzs(str)) {
                    zze(str);
                } else {
                    zzac();
                }
            } else {
                zzj().zzp().zza("Network upload failed. Will retry later. appId, status", str, Integer.valueOf(i10));
                if (zzogVar != null) {
                    zzf().zza(Long.valueOf(zzogVar.zza()));
                }
                zzac();
            }
            this.zzv = false;
            zzaa();
        } catch (Throwable th2) {
            this.zzv = false;
            zzaa();
            throw th2;
        }
    }

    @n1
    final void zza(zzaf zzafVar) {
        zzp zzpVarZzc = zzc((String) Preconditions.checkNotNull(zzafVar.zza));
        if (zzpVarZzc != null) {
            zza(zzafVar, zzpVarZzc);
        }
    }

    @n1
    final void zza(zzaf zzafVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzafVar);
        Preconditions.checkNotEmpty(zzafVar.zza);
        Preconditions.checkNotNull(zzafVar.zzc);
        Preconditions.checkNotEmpty(zzafVar.zzc.zza);
        zzl().zzt();
        zzs();
        if (zzi(zzpVar)) {
            if (!zzpVar.zzh) {
                zza(zzpVar);
                return;
            }
            zzf().zzp();
            try {
                zza(zzpVar);
                String str = (String) Preconditions.checkNotNull(zzafVar.zza);
                zzaf zzafVarZzc = zzf().zzc(str, zzafVar.zzc.zza);
                if (zzafVarZzc != null) {
                    zzj().zzc().zza("Removing conditional user property", zzafVar.zza, this.zzm.zzk().zzc(zzafVar.zzc.zza));
                    zzf().zza(str, zzafVar.zzc.zza);
                    if (zzafVarZzc.zze) {
                        zzf().zzh(str, zzafVar.zzc.zza);
                    }
                    zzbh zzbhVar = zzafVar.zzk;
                    if (zzbhVar != null) {
                        zzbc zzbcVar = zzbhVar.zzb;
                        zzc((zzbh) Preconditions.checkNotNull(zzq().zza(str, ((zzbh) Preconditions.checkNotNull(zzafVar.zzk)).zza, zzbcVar != null ? zzbcVar.zzb() : null, zzafVarZzc.zzb, zzafVar.zzk.zzd, true, true)), zzpVar);
                    }
                } else {
                    zzj().zzu().zza("Conditional user property doesn't exist", zzgi.zza(zzafVar.zza), this.zzm.zzk().zzc(zzafVar.zzc.zza));
                }
                zzf().zzw();
                zzf().zzu();
            } catch (Throwable th) {
                zzf().zzu();
                throw th;
            }
        }
    }

    @m1
    private static void zza(zzgn.zzf.zza zzaVar, @o0 String str) {
        List listZzf = zzaVar.zzf();
        for (int i10 = 0; i10 < listZzf.size(); i10++) {
            if (str.equals(((zzgn.zzh) listZzf.get(i10)).zzg())) {
                zzaVar.zza(i10);
                return;
            }
        }
    }

    @n1
    final void zza(String str, zzp zzpVar) {
        zzl().zzt();
        zzs();
        if (zzi(zzpVar)) {
            if (!zzpVar.zzh) {
                zza(zzpVar);
                return;
            }
            Boolean boolZzh = zzh(zzpVar);
            if ("_npa".equals(str) && boolZzh != null) {
                zzj().zzc().zza("Falling back to manifest metadata value for ad personalization");
                zza(new zzok("_npa", zzb().currentTimeMillis(), Long.valueOf(boolZzh.booleanValue() ? 1L : 0L), "auto"), zzpVar);
                return;
            }
            zzj().zzc().zza("Removing user property", this.zzm.zzk().zzc(str));
            zzf().zzp();
            try {
                zza(zzpVar);
                if ("_id".equals(str)) {
                    zzf().zzh((String) Preconditions.checkNotNull(zzpVar.zza), "_lair");
                }
                zzf().zzh((String) Preconditions.checkNotNull(zzpVar.zza), str);
                zzf().zzw();
                zzj().zzc().zza("User property removed", this.zzm.zzk().zzc(str));
                zzf().zzu();
            } catch (Throwable th) {
                zzf().zzu();
                throw th;
            }
        }
    }

    @n1
    public final void zza(String str, zzlh zzlhVar) {
        zzl().zzt();
        String str2 = this.zzag;
        if (str2 == null || str2.equals(str) || zzlhVar != null) {
            this.zzag = str;
            this.zzaf = zzlhVar;
        }
    }

    @m1
    private final void zza(List<Long> list) {
        Preconditions.checkArgument(!list.isEmpty());
        if (this.zzz != null) {
            zzj().zzg().zza("Set uploading progress before finishing the previous upload");
        } else {
            this.zzz = new ArrayList(list);
        }
    }

    @n1
    private final void zza(String str, zzjc zzjcVar) {
        zzl().zzt();
        zzs();
        this.zzac.put(str, zzjcVar);
        zzf().zzb(str, zzjcVar);
    }

    @n1
    private final void zza(String str, boolean z10, Long l10, Long l11) {
        zzh zzhVarZze = zzf().zze(str);
        if (zzhVarZze != null) {
            zzhVarZze.zzd(z10);
            zzhVarZze.zza(l10);
            zzhVarZze.zzb(l11);
            if (zzhVarZze.zzas()) {
                zzf().zza(zzhVarZze, false, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d4  */
    @n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zza(zzok zzokVar, zzp zzpVar) {
        zzom zzomVarZze;
        long jLongValue;
        zzl().zzt();
        zzs();
        if (zzi(zzpVar)) {
            if (!zzpVar.zzh) {
                zza(zzpVar);
                return;
            }
            int iZzb = zzq().zzb(zzokVar.zza);
            if (iZzb != 0) {
                zzq();
                String str = zzokVar.zza;
                zze();
                String strZza = zzop.zza(str, 24, true);
                String str2 = zzokVar.zza;
                length = str2 != null ? str2.length() : 0;
                zzq();
                zzop.zza(this.zzah, zzpVar.zza, iZzb, "_ev", strZza, length);
                return;
            }
            int iZza = zzq().zza(zzokVar.zza, zzokVar.zza());
            if (iZza != 0) {
                zzq();
                String str3 = zzokVar.zza;
                zze();
                String strZza2 = zzop.zza(str3, 24, true);
                Object objZza = zzokVar.zza();
                if (objZza != null && ((objZza instanceof String) || (objZza instanceof CharSequence))) {
                    length = String.valueOf(objZza).length();
                }
                zzq();
                zzop.zza(this.zzah, zzpVar.zza, iZza, "_ev", strZza2, length);
                return;
            }
            Object objZzc = zzq().zzc(zzokVar.zza, zzokVar.zza());
            if (objZzc == null) {
                return;
            }
            if ("_sid".equals(zzokVar.zza)) {
                long j10 = zzokVar.zzb;
                String str4 = zzokVar.zze;
                String str5 = (String) Preconditions.checkNotNull(zzpVar.zza);
                zzom zzomVarZze2 = zzf().zze(str5, "_sno");
                if (zzomVarZze2 != null) {
                    Object obj = zzomVarZze2.zze;
                    if (obj instanceof Long) {
                        jLongValue = ((Long) obj).longValue();
                    } else {
                        if (zzomVarZze2 != null) {
                            zzj().zzu().zza("Retrieved last session number from database does not contain a valid (long) value", zzomVarZze2.zze);
                        }
                        zzbd zzbdVarZzd = zzf().zzd(str5, "_s");
                        if (zzbdVarZzd != null) {
                            jLongValue = zzbdVarZzd.zzc;
                            zzj().zzp().zza("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                        } else {
                            jLongValue = 0;
                        }
                    }
                    zza(new zzok("_sno", j10, Long.valueOf(jLongValue + 1), str4), zzpVar);
                }
            }
            zzom zzomVar = new zzom((String) Preconditions.checkNotNull(zzpVar.zza), (String) Preconditions.checkNotNull(zzokVar.zze), zzokVar.zza, zzokVar.zzb, objZzc);
            zzj().zzp().zza("Setting user property", this.zzm.zzk().zzc(zzomVar.zzc), objZzc);
            zzf().zzp();
            try {
                if ("_id".equals(zzomVar.zzc) && (zzomVarZze = zzf().zze(zzpVar.zza, "_id")) != null && !zzomVar.zze.equals(zzomVarZze.zze)) {
                    zzf().zzh(zzpVar.zza, "_lair");
                }
                zza(zzpVar);
                boolean zZza = zzf().zza(zzomVar);
                if ("_sid".equals(zzokVar.zza)) {
                    long jZza = zzp().zza(zzpVar.zzv);
                    zzh zzhVarZze = zzf().zze(zzpVar.zza);
                    if (zzhVarZze != null) {
                        zzhVarZze.zzs(jZza);
                        if (zzhVarZze.zzas()) {
                            zzf().zza(zzhVarZze, false, false);
                        }
                    }
                }
                zzf().zzw();
                if (!zZza) {
                    zzj().zzg().zza("Too many unique user properties are set. Ignoring user property", this.zzm.zzk().zzc(zzomVar.zzc), zzomVar.zze);
                    zzq();
                    zzop.zza(this.zzah, zzpVar.zza, 9, (String) null, (String) null, 0);
                }
                zzf().zzu();
            } catch (Throwable th) {
                zzf().zzu();
                throw th;
            }
        }
    }

    @m1
    private final void zza(String str, zzgn.zzh.zza zzaVar, Bundle bundle, String str2) {
        int iZzb;
        List listListOf = CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"});
        if (!zzop.zzg(zzaVar.zzf()) && !zzop.zzg(str)) {
            iZzb = zze().zza(str2, true);
        } else {
            iZzb = zze().zzb(str2, true);
        }
        long j10 = iZzb;
        long jCodePointCount = zzaVar.zzg().codePointCount(0, zzaVar.zzg().length());
        zzq();
        String strZzf = zzaVar.zzf();
        zze();
        String strZza = zzop.zza(strZzf, 40, true);
        if (jCodePointCount <= j10 || listListOf.contains(zzaVar.zzf())) {
            return;
        }
        if ("_ev".equals(zzaVar.zzf())) {
            zzq();
            bundle.putString("_ev", zzop.zza(zzaVar.zzg(), zze().zzb(str2, true), true));
            return;
        }
        zzj().zzv().zza("Param value is too long; discarded. Name, value length", strZza, Long.valueOf(jCodePointCount));
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", strZza);
                bundle.putLong("_el", jCodePointCount);
            }
        }
        bundle.remove(zzaVar.zzf());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0588 A[Catch: all -> 0x007e, TryCatch #12 {all -> 0x007e, blocks: (B:3:0x000d, B:23:0x0079, B:100:0x0223, B:102:0x0227, B:105:0x022f, B:106:0x0242, B:109:0x0258, B:112:0x027e, B:114:0x02b3, B:117:0x02c4, B:119:0x02ce, B:289:0x0839, B:122:0x02f6, B:124:0x0304, B:127:0x0320, B:129:0x0326, B:131:0x0338, B:133:0x0346, B:135:0x0356, B:136:0x0363, B:137:0x0368, B:139:0x037e, B:193:0x0588, B:194:0x0594, B:197:0x05a2, B:203:0x05c5, B:200:0x05b4, B:206:0x05cf, B:208:0x05db, B:210:0x05e7, B:224:0x062a, B:227:0x064e, B:229:0x065a, B:232:0x066d, B:234:0x067f, B:236:0x068d, B:252:0x06f0, B:254:0x06f6, B:256:0x0702, B:258:0x0708, B:259:0x0714, B:261:0x071a, B:263:0x0728, B:265:0x0732, B:266:0x0745, B:268:0x074b, B:269:0x0764, B:271:0x076a, B:272:0x0788, B:273:0x0796, B:277:0x07c1, B:274:0x079e, B:276:0x07ae, B:278:0x07cb, B:279:0x07e3, B:281:0x07e9, B:283:0x07fd, B:284:0x080c, B:286:0x0813, B:288:0x0823, B:240:0x069d, B:242:0x06a9, B:245:0x06bc, B:247:0x06ce, B:249:0x06dc, B:216:0x0607, B:220:0x061a, B:222:0x0620, B:225:0x0643, B:142:0x0394, B:149:0x03ab, B:152:0x03b5, B:154:0x03c3, B:159:0x0414, B:155:0x03e5, B:157:0x03f5, B:163:0x041f, B:166:0x0452, B:167:0x047e, B:169:0x04b3, B:171:0x04b9, B:174:0x04c5, B:176:0x04fa, B:177:0x0515, B:179:0x051b, B:181:0x052b, B:185:0x0540, B:182:0x0535, B:188:0x0547, B:190:0x054e, B:191:0x056d, B:292:0x084b, B:294:0x0859, B:296:0x0862, B:308:0x0896, B:298:0x086c, B:300:0x0875, B:302:0x087b, B:305:0x0887, B:307:0x088f, B:309:0x0899, B:310:0x08a5, B:313:0x08ad, B:315:0x08bf, B:316:0x08ca, B:318:0x08d2, B:322:0x08f7, B:324:0x0918, B:326:0x092d, B:328:0x0933, B:330:0x093f, B:332:0x0959, B:333:0x096b, B:334:0x096e, B:335:0x097d, B:337:0x0983, B:339:0x0993, B:340:0x099a, B:342:0x09a6, B:343:0x09ad, B:344:0x09b0, B:346:0x09bb, B:348:0x09c7, B:350:0x0a00, B:352:0x0a06, B:358:0x0a2d, B:360:0x0a33, B:361:0x0a3c, B:363:0x0a42, B:353:0x0a14, B:355:0x0a1a, B:357:0x0a20, B:364:0x0a48, B:366:0x0a4e, B:368:0x0a60, B:370:0x0a6f, B:372:0x0a7f, B:375:0x0a88, B:377:0x0a8e, B:378:0x0aa0, B:380:0x0aa6, B:382:0x0ab6, B:384:0x0ace, B:386:0x0ae0, B:388:0x0b03, B:390:0x0b2e, B:391:0x0b5b, B:392:0x0b66, B:393:0x0b6a, B:395:0x0b70, B:397:0x0b7c, B:399:0x0bdb, B:401:0x0beb, B:402:0x0bfe, B:404:0x0c04, B:407:0x0c1c, B:409:0x0c37, B:411:0x0c4d, B:413:0x0c52, B:415:0x0c56, B:417:0x0c5a, B:419:0x0c64, B:420:0x0c6c, B:422:0x0c70, B:424:0x0c76, B:425:0x0c84, B:426:0x0c8f, B:486:0x0e94, B:428:0x0c9b, B:430:0x0ccc, B:431:0x0cd4, B:433:0x0cda, B:435:0x0cea, B:442:0x0d12, B:443:0x0d37, B:445:0x0d43, B:447:0x0d57, B:449:0x0d98, B:455:0x0db4, B:457:0x0dc1, B:459:0x0dc5, B:461:0x0dc9, B:463:0x0dcd, B:464:0x0dd9, B:465:0x0dde, B:467:0x0de4, B:469:0x0dfc, B:470:0x0e05, B:485:0x0e91, B:471:0x0e1b, B:473:0x0e1f, B:477:0x0e3d, B:479:0x0e63, B:480:0x0e6e, B:484:0x0e84, B:474:0x0e28, B:440:0x0cfe, B:487:0x0e9e, B:489:0x0eaa, B:490:0x0eb1, B:491:0x0eb9, B:493:0x0ebf, B:495:0x0ed5, B:497:0x0ee5, B:525:0x0f86, B:527:0x0f8c, B:529:0x0f9c, B:532:0x0fa3, B:537:0x0fd4, B:533:0x0fab, B:535:0x0fb7, B:536:0x0fbd, B:538:0x0fe5, B:539:0x0ffc, B:542:0x1004, B:543:0x1009, B:544:0x1019, B:546:0x1033, B:547:0x104c, B:548:0x1054, B:552:0x1070, B:551:0x105f, B:498:0x0efe, B:500:0x0f04, B:502:0x0f0c, B:504:0x0f13, B:510:0x0f21, B:512:0x0f28, B:514:0x0f2e, B:516:0x0f3a, B:518:0x0f47, B:520:0x0f5b, B:522:0x0f77, B:524:0x0f7e, B:523:0x0f7b, B:519:0x0f58, B:511:0x0f25, B:503:0x0f10, B:398:0x0bb0, B:325:0x092a, B:319:0x08d7, B:321:0x08dd, B:555:0x1081, B:57:0x0110, B:72:0x0193, B:79:0x01ca, B:85:0x01e6, B:89:0x01fc, B:99:0x0220, B:559:0x1094, B:560:0x1097, B:51:0x00d3, B:60:0x0119), top: B:579:0x000d, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x065a A[Catch: all -> 0x007e, TryCatch #12 {all -> 0x007e, blocks: (B:3:0x000d, B:23:0x0079, B:100:0x0223, B:102:0x0227, B:105:0x022f, B:106:0x0242, B:109:0x0258, B:112:0x027e, B:114:0x02b3, B:117:0x02c4, B:119:0x02ce, B:289:0x0839, B:122:0x02f6, B:124:0x0304, B:127:0x0320, B:129:0x0326, B:131:0x0338, B:133:0x0346, B:135:0x0356, B:136:0x0363, B:137:0x0368, B:139:0x037e, B:193:0x0588, B:194:0x0594, B:197:0x05a2, B:203:0x05c5, B:200:0x05b4, B:206:0x05cf, B:208:0x05db, B:210:0x05e7, B:224:0x062a, B:227:0x064e, B:229:0x065a, B:232:0x066d, B:234:0x067f, B:236:0x068d, B:252:0x06f0, B:254:0x06f6, B:256:0x0702, B:258:0x0708, B:259:0x0714, B:261:0x071a, B:263:0x0728, B:265:0x0732, B:266:0x0745, B:268:0x074b, B:269:0x0764, B:271:0x076a, B:272:0x0788, B:273:0x0796, B:277:0x07c1, B:274:0x079e, B:276:0x07ae, B:278:0x07cb, B:279:0x07e3, B:281:0x07e9, B:283:0x07fd, B:284:0x080c, B:286:0x0813, B:288:0x0823, B:240:0x069d, B:242:0x06a9, B:245:0x06bc, B:247:0x06ce, B:249:0x06dc, B:216:0x0607, B:220:0x061a, B:222:0x0620, B:225:0x0643, B:142:0x0394, B:149:0x03ab, B:152:0x03b5, B:154:0x03c3, B:159:0x0414, B:155:0x03e5, B:157:0x03f5, B:163:0x041f, B:166:0x0452, B:167:0x047e, B:169:0x04b3, B:171:0x04b9, B:174:0x04c5, B:176:0x04fa, B:177:0x0515, B:179:0x051b, B:181:0x052b, B:185:0x0540, B:182:0x0535, B:188:0x0547, B:190:0x054e, B:191:0x056d, B:292:0x084b, B:294:0x0859, B:296:0x0862, B:308:0x0896, B:298:0x086c, B:300:0x0875, B:302:0x087b, B:305:0x0887, B:307:0x088f, B:309:0x0899, B:310:0x08a5, B:313:0x08ad, B:315:0x08bf, B:316:0x08ca, B:318:0x08d2, B:322:0x08f7, B:324:0x0918, B:326:0x092d, B:328:0x0933, B:330:0x093f, B:332:0x0959, B:333:0x096b, B:334:0x096e, B:335:0x097d, B:337:0x0983, B:339:0x0993, B:340:0x099a, B:342:0x09a6, B:343:0x09ad, B:344:0x09b0, B:346:0x09bb, B:348:0x09c7, B:350:0x0a00, B:352:0x0a06, B:358:0x0a2d, B:360:0x0a33, B:361:0x0a3c, B:363:0x0a42, B:353:0x0a14, B:355:0x0a1a, B:357:0x0a20, B:364:0x0a48, B:366:0x0a4e, B:368:0x0a60, B:370:0x0a6f, B:372:0x0a7f, B:375:0x0a88, B:377:0x0a8e, B:378:0x0aa0, B:380:0x0aa6, B:382:0x0ab6, B:384:0x0ace, B:386:0x0ae0, B:388:0x0b03, B:390:0x0b2e, B:391:0x0b5b, B:392:0x0b66, B:393:0x0b6a, B:395:0x0b70, B:397:0x0b7c, B:399:0x0bdb, B:401:0x0beb, B:402:0x0bfe, B:404:0x0c04, B:407:0x0c1c, B:409:0x0c37, B:411:0x0c4d, B:413:0x0c52, B:415:0x0c56, B:417:0x0c5a, B:419:0x0c64, B:420:0x0c6c, B:422:0x0c70, B:424:0x0c76, B:425:0x0c84, B:426:0x0c8f, B:486:0x0e94, B:428:0x0c9b, B:430:0x0ccc, B:431:0x0cd4, B:433:0x0cda, B:435:0x0cea, B:442:0x0d12, B:443:0x0d37, B:445:0x0d43, B:447:0x0d57, B:449:0x0d98, B:455:0x0db4, B:457:0x0dc1, B:459:0x0dc5, B:461:0x0dc9, B:463:0x0dcd, B:464:0x0dd9, B:465:0x0dde, B:467:0x0de4, B:469:0x0dfc, B:470:0x0e05, B:485:0x0e91, B:471:0x0e1b, B:473:0x0e1f, B:477:0x0e3d, B:479:0x0e63, B:480:0x0e6e, B:484:0x0e84, B:474:0x0e28, B:440:0x0cfe, B:487:0x0e9e, B:489:0x0eaa, B:490:0x0eb1, B:491:0x0eb9, B:493:0x0ebf, B:495:0x0ed5, B:497:0x0ee5, B:525:0x0f86, B:527:0x0f8c, B:529:0x0f9c, B:532:0x0fa3, B:537:0x0fd4, B:533:0x0fab, B:535:0x0fb7, B:536:0x0fbd, B:538:0x0fe5, B:539:0x0ffc, B:542:0x1004, B:543:0x1009, B:544:0x1019, B:546:0x1033, B:547:0x104c, B:548:0x1054, B:552:0x1070, B:551:0x105f, B:498:0x0efe, B:500:0x0f04, B:502:0x0f0c, B:504:0x0f13, B:510:0x0f21, B:512:0x0f28, B:514:0x0f2e, B:516:0x0f3a, B:518:0x0f47, B:520:0x0f5b, B:522:0x0f77, B:524:0x0f7e, B:523:0x0f7b, B:519:0x0f58, B:511:0x0f25, B:503:0x0f10, B:398:0x0bb0, B:325:0x092a, B:319:0x08d7, B:321:0x08dd, B:555:0x1081, B:57:0x0110, B:72:0x0193, B:79:0x01ca, B:85:0x01e6, B:89:0x01fc, B:99:0x0220, B:559:0x1094, B:560:0x1097, B:51:0x00d3, B:60:0x0119), top: B:579:0x000d, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x069d A[Catch: all -> 0x007e, TryCatch #12 {all -> 0x007e, blocks: (B:3:0x000d, B:23:0x0079, B:100:0x0223, B:102:0x0227, B:105:0x022f, B:106:0x0242, B:109:0x0258, B:112:0x027e, B:114:0x02b3, B:117:0x02c4, B:119:0x02ce, B:289:0x0839, B:122:0x02f6, B:124:0x0304, B:127:0x0320, B:129:0x0326, B:131:0x0338, B:133:0x0346, B:135:0x0356, B:136:0x0363, B:137:0x0368, B:139:0x037e, B:193:0x0588, B:194:0x0594, B:197:0x05a2, B:203:0x05c5, B:200:0x05b4, B:206:0x05cf, B:208:0x05db, B:210:0x05e7, B:224:0x062a, B:227:0x064e, B:229:0x065a, B:232:0x066d, B:234:0x067f, B:236:0x068d, B:252:0x06f0, B:254:0x06f6, B:256:0x0702, B:258:0x0708, B:259:0x0714, B:261:0x071a, B:263:0x0728, B:265:0x0732, B:266:0x0745, B:268:0x074b, B:269:0x0764, B:271:0x076a, B:272:0x0788, B:273:0x0796, B:277:0x07c1, B:274:0x079e, B:276:0x07ae, B:278:0x07cb, B:279:0x07e3, B:281:0x07e9, B:283:0x07fd, B:284:0x080c, B:286:0x0813, B:288:0x0823, B:240:0x069d, B:242:0x06a9, B:245:0x06bc, B:247:0x06ce, B:249:0x06dc, B:216:0x0607, B:220:0x061a, B:222:0x0620, B:225:0x0643, B:142:0x0394, B:149:0x03ab, B:152:0x03b5, B:154:0x03c3, B:159:0x0414, B:155:0x03e5, B:157:0x03f5, B:163:0x041f, B:166:0x0452, B:167:0x047e, B:169:0x04b3, B:171:0x04b9, B:174:0x04c5, B:176:0x04fa, B:177:0x0515, B:179:0x051b, B:181:0x052b, B:185:0x0540, B:182:0x0535, B:188:0x0547, B:190:0x054e, B:191:0x056d, B:292:0x084b, B:294:0x0859, B:296:0x0862, B:308:0x0896, B:298:0x086c, B:300:0x0875, B:302:0x087b, B:305:0x0887, B:307:0x088f, B:309:0x0899, B:310:0x08a5, B:313:0x08ad, B:315:0x08bf, B:316:0x08ca, B:318:0x08d2, B:322:0x08f7, B:324:0x0918, B:326:0x092d, B:328:0x0933, B:330:0x093f, B:332:0x0959, B:333:0x096b, B:334:0x096e, B:335:0x097d, B:337:0x0983, B:339:0x0993, B:340:0x099a, B:342:0x09a6, B:343:0x09ad, B:344:0x09b0, B:346:0x09bb, B:348:0x09c7, B:350:0x0a00, B:352:0x0a06, B:358:0x0a2d, B:360:0x0a33, B:361:0x0a3c, B:363:0x0a42, B:353:0x0a14, B:355:0x0a1a, B:357:0x0a20, B:364:0x0a48, B:366:0x0a4e, B:368:0x0a60, B:370:0x0a6f, B:372:0x0a7f, B:375:0x0a88, B:377:0x0a8e, B:378:0x0aa0, B:380:0x0aa6, B:382:0x0ab6, B:384:0x0ace, B:386:0x0ae0, B:388:0x0b03, B:390:0x0b2e, B:391:0x0b5b, B:392:0x0b66, B:393:0x0b6a, B:395:0x0b70, B:397:0x0b7c, B:399:0x0bdb, B:401:0x0beb, B:402:0x0bfe, B:404:0x0c04, B:407:0x0c1c, B:409:0x0c37, B:411:0x0c4d, B:413:0x0c52, B:415:0x0c56, B:417:0x0c5a, B:419:0x0c64, B:420:0x0c6c, B:422:0x0c70, B:424:0x0c76, B:425:0x0c84, B:426:0x0c8f, B:486:0x0e94, B:428:0x0c9b, B:430:0x0ccc, B:431:0x0cd4, B:433:0x0cda, B:435:0x0cea, B:442:0x0d12, B:443:0x0d37, B:445:0x0d43, B:447:0x0d57, B:449:0x0d98, B:455:0x0db4, B:457:0x0dc1, B:459:0x0dc5, B:461:0x0dc9, B:463:0x0dcd, B:464:0x0dd9, B:465:0x0dde, B:467:0x0de4, B:469:0x0dfc, B:470:0x0e05, B:485:0x0e91, B:471:0x0e1b, B:473:0x0e1f, B:477:0x0e3d, B:479:0x0e63, B:480:0x0e6e, B:484:0x0e84, B:474:0x0e28, B:440:0x0cfe, B:487:0x0e9e, B:489:0x0eaa, B:490:0x0eb1, B:491:0x0eb9, B:493:0x0ebf, B:495:0x0ed5, B:497:0x0ee5, B:525:0x0f86, B:527:0x0f8c, B:529:0x0f9c, B:532:0x0fa3, B:537:0x0fd4, B:533:0x0fab, B:535:0x0fb7, B:536:0x0fbd, B:538:0x0fe5, B:539:0x0ffc, B:542:0x1004, B:543:0x1009, B:544:0x1019, B:546:0x1033, B:547:0x104c, B:548:0x1054, B:552:0x1070, B:551:0x105f, B:498:0x0efe, B:500:0x0f04, B:502:0x0f0c, B:504:0x0f13, B:510:0x0f21, B:512:0x0f28, B:514:0x0f2e, B:516:0x0f3a, B:518:0x0f47, B:520:0x0f5b, B:522:0x0f77, B:524:0x0f7e, B:523:0x0f7b, B:519:0x0f58, B:511:0x0f25, B:503:0x0f10, B:398:0x0bb0, B:325:0x092a, B:319:0x08d7, B:321:0x08dd, B:555:0x1081, B:57:0x0110, B:72:0x0193, B:79:0x01ca, B:85:0x01e6, B:89:0x01fc, B:99:0x0220, B:559:0x1094, B:560:0x1097, B:51:0x00d3, B:60:0x0119), top: B:579:0x000d, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x086c A[Catch: all -> 0x007e, TryCatch #12 {all -> 0x007e, blocks: (B:3:0x000d, B:23:0x0079, B:100:0x0223, B:102:0x0227, B:105:0x022f, B:106:0x0242, B:109:0x0258, B:112:0x027e, B:114:0x02b3, B:117:0x02c4, B:119:0x02ce, B:289:0x0839, B:122:0x02f6, B:124:0x0304, B:127:0x0320, B:129:0x0326, B:131:0x0338, B:133:0x0346, B:135:0x0356, B:136:0x0363, B:137:0x0368, B:139:0x037e, B:193:0x0588, B:194:0x0594, B:197:0x05a2, B:203:0x05c5, B:200:0x05b4, B:206:0x05cf, B:208:0x05db, B:210:0x05e7, B:224:0x062a, B:227:0x064e, B:229:0x065a, B:232:0x066d, B:234:0x067f, B:236:0x068d, B:252:0x06f0, B:254:0x06f6, B:256:0x0702, B:258:0x0708, B:259:0x0714, B:261:0x071a, B:263:0x0728, B:265:0x0732, B:266:0x0745, B:268:0x074b, B:269:0x0764, B:271:0x076a, B:272:0x0788, B:273:0x0796, B:277:0x07c1, B:274:0x079e, B:276:0x07ae, B:278:0x07cb, B:279:0x07e3, B:281:0x07e9, B:283:0x07fd, B:284:0x080c, B:286:0x0813, B:288:0x0823, B:240:0x069d, B:242:0x06a9, B:245:0x06bc, B:247:0x06ce, B:249:0x06dc, B:216:0x0607, B:220:0x061a, B:222:0x0620, B:225:0x0643, B:142:0x0394, B:149:0x03ab, B:152:0x03b5, B:154:0x03c3, B:159:0x0414, B:155:0x03e5, B:157:0x03f5, B:163:0x041f, B:166:0x0452, B:167:0x047e, B:169:0x04b3, B:171:0x04b9, B:174:0x04c5, B:176:0x04fa, B:177:0x0515, B:179:0x051b, B:181:0x052b, B:185:0x0540, B:182:0x0535, B:188:0x0547, B:190:0x054e, B:191:0x056d, B:292:0x084b, B:294:0x0859, B:296:0x0862, B:308:0x0896, B:298:0x086c, B:300:0x0875, B:302:0x087b, B:305:0x0887, B:307:0x088f, B:309:0x0899, B:310:0x08a5, B:313:0x08ad, B:315:0x08bf, B:316:0x08ca, B:318:0x08d2, B:322:0x08f7, B:324:0x0918, B:326:0x092d, B:328:0x0933, B:330:0x093f, B:332:0x0959, B:333:0x096b, B:334:0x096e, B:335:0x097d, B:337:0x0983, B:339:0x0993, B:340:0x099a, B:342:0x09a6, B:343:0x09ad, B:344:0x09b0, B:346:0x09bb, B:348:0x09c7, B:350:0x0a00, B:352:0x0a06, B:358:0x0a2d, B:360:0x0a33, B:361:0x0a3c, B:363:0x0a42, B:353:0x0a14, B:355:0x0a1a, B:357:0x0a20, B:364:0x0a48, B:366:0x0a4e, B:368:0x0a60, B:370:0x0a6f, B:372:0x0a7f, B:375:0x0a88, B:377:0x0a8e, B:378:0x0aa0, B:380:0x0aa6, B:382:0x0ab6, B:384:0x0ace, B:386:0x0ae0, B:388:0x0b03, B:390:0x0b2e, B:391:0x0b5b, B:392:0x0b66, B:393:0x0b6a, B:395:0x0b70, B:397:0x0b7c, B:399:0x0bdb, B:401:0x0beb, B:402:0x0bfe, B:404:0x0c04, B:407:0x0c1c, B:409:0x0c37, B:411:0x0c4d, B:413:0x0c52, B:415:0x0c56, B:417:0x0c5a, B:419:0x0c64, B:420:0x0c6c, B:422:0x0c70, B:424:0x0c76, B:425:0x0c84, B:426:0x0c8f, B:486:0x0e94, B:428:0x0c9b, B:430:0x0ccc, B:431:0x0cd4, B:433:0x0cda, B:435:0x0cea, B:442:0x0d12, B:443:0x0d37, B:445:0x0d43, B:447:0x0d57, B:449:0x0d98, B:455:0x0db4, B:457:0x0dc1, B:459:0x0dc5, B:461:0x0dc9, B:463:0x0dcd, B:464:0x0dd9, B:465:0x0dde, B:467:0x0de4, B:469:0x0dfc, B:470:0x0e05, B:485:0x0e91, B:471:0x0e1b, B:473:0x0e1f, B:477:0x0e3d, B:479:0x0e63, B:480:0x0e6e, B:484:0x0e84, B:474:0x0e28, B:440:0x0cfe, B:487:0x0e9e, B:489:0x0eaa, B:490:0x0eb1, B:491:0x0eb9, B:493:0x0ebf, B:495:0x0ed5, B:497:0x0ee5, B:525:0x0f86, B:527:0x0f8c, B:529:0x0f9c, B:532:0x0fa3, B:537:0x0fd4, B:533:0x0fab, B:535:0x0fb7, B:536:0x0fbd, B:538:0x0fe5, B:539:0x0ffc, B:542:0x1004, B:543:0x1009, B:544:0x1019, B:546:0x1033, B:547:0x104c, B:548:0x1054, B:552:0x1070, B:551:0x105f, B:498:0x0efe, B:500:0x0f04, B:502:0x0f0c, B:504:0x0f13, B:510:0x0f21, B:512:0x0f28, B:514:0x0f2e, B:516:0x0f3a, B:518:0x0f47, B:520:0x0f5b, B:522:0x0f77, B:524:0x0f7e, B:523:0x0f7b, B:519:0x0f58, B:511:0x0f25, B:503:0x0f10, B:398:0x0bb0, B:325:0x092a, B:319:0x08d7, B:321:0x08dd, B:555:0x1081, B:57:0x0110, B:72:0x0193, B:79:0x01ca, B:85:0x01e6, B:89:0x01fc, B:99:0x0220, B:559:0x1094, B:560:0x1097, B:51:0x00d3, B:60:0x0119), top: B:579:0x000d, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0d12 A[Catch: all -> 0x007e, TryCatch #12 {all -> 0x007e, blocks: (B:3:0x000d, B:23:0x0079, B:100:0x0223, B:102:0x0227, B:105:0x022f, B:106:0x0242, B:109:0x0258, B:112:0x027e, B:114:0x02b3, B:117:0x02c4, B:119:0x02ce, B:289:0x0839, B:122:0x02f6, B:124:0x0304, B:127:0x0320, B:129:0x0326, B:131:0x0338, B:133:0x0346, B:135:0x0356, B:136:0x0363, B:137:0x0368, B:139:0x037e, B:193:0x0588, B:194:0x0594, B:197:0x05a2, B:203:0x05c5, B:200:0x05b4, B:206:0x05cf, B:208:0x05db, B:210:0x05e7, B:224:0x062a, B:227:0x064e, B:229:0x065a, B:232:0x066d, B:234:0x067f, B:236:0x068d, B:252:0x06f0, B:254:0x06f6, B:256:0x0702, B:258:0x0708, B:259:0x0714, B:261:0x071a, B:263:0x0728, B:265:0x0732, B:266:0x0745, B:268:0x074b, B:269:0x0764, B:271:0x076a, B:272:0x0788, B:273:0x0796, B:277:0x07c1, B:274:0x079e, B:276:0x07ae, B:278:0x07cb, B:279:0x07e3, B:281:0x07e9, B:283:0x07fd, B:284:0x080c, B:286:0x0813, B:288:0x0823, B:240:0x069d, B:242:0x06a9, B:245:0x06bc, B:247:0x06ce, B:249:0x06dc, B:216:0x0607, B:220:0x061a, B:222:0x0620, B:225:0x0643, B:142:0x0394, B:149:0x03ab, B:152:0x03b5, B:154:0x03c3, B:159:0x0414, B:155:0x03e5, B:157:0x03f5, B:163:0x041f, B:166:0x0452, B:167:0x047e, B:169:0x04b3, B:171:0x04b9, B:174:0x04c5, B:176:0x04fa, B:177:0x0515, B:179:0x051b, B:181:0x052b, B:185:0x0540, B:182:0x0535, B:188:0x0547, B:190:0x054e, B:191:0x056d, B:292:0x084b, B:294:0x0859, B:296:0x0862, B:308:0x0896, B:298:0x086c, B:300:0x0875, B:302:0x087b, B:305:0x0887, B:307:0x088f, B:309:0x0899, B:310:0x08a5, B:313:0x08ad, B:315:0x08bf, B:316:0x08ca, B:318:0x08d2, B:322:0x08f7, B:324:0x0918, B:326:0x092d, B:328:0x0933, B:330:0x093f, B:332:0x0959, B:333:0x096b, B:334:0x096e, B:335:0x097d, B:337:0x0983, B:339:0x0993, B:340:0x099a, B:342:0x09a6, B:343:0x09ad, B:344:0x09b0, B:346:0x09bb, B:348:0x09c7, B:350:0x0a00, B:352:0x0a06, B:358:0x0a2d, B:360:0x0a33, B:361:0x0a3c, B:363:0x0a42, B:353:0x0a14, B:355:0x0a1a, B:357:0x0a20, B:364:0x0a48, B:366:0x0a4e, B:368:0x0a60, B:370:0x0a6f, B:372:0x0a7f, B:375:0x0a88, B:377:0x0a8e, B:378:0x0aa0, B:380:0x0aa6, B:382:0x0ab6, B:384:0x0ace, B:386:0x0ae0, B:388:0x0b03, B:390:0x0b2e, B:391:0x0b5b, B:392:0x0b66, B:393:0x0b6a, B:395:0x0b70, B:397:0x0b7c, B:399:0x0bdb, B:401:0x0beb, B:402:0x0bfe, B:404:0x0c04, B:407:0x0c1c, B:409:0x0c37, B:411:0x0c4d, B:413:0x0c52, B:415:0x0c56, B:417:0x0c5a, B:419:0x0c64, B:420:0x0c6c, B:422:0x0c70, B:424:0x0c76, B:425:0x0c84, B:426:0x0c8f, B:486:0x0e94, B:428:0x0c9b, B:430:0x0ccc, B:431:0x0cd4, B:433:0x0cda, B:435:0x0cea, B:442:0x0d12, B:443:0x0d37, B:445:0x0d43, B:447:0x0d57, B:449:0x0d98, B:455:0x0db4, B:457:0x0dc1, B:459:0x0dc5, B:461:0x0dc9, B:463:0x0dcd, B:464:0x0dd9, B:465:0x0dde, B:467:0x0de4, B:469:0x0dfc, B:470:0x0e05, B:485:0x0e91, B:471:0x0e1b, B:473:0x0e1f, B:477:0x0e3d, B:479:0x0e63, B:480:0x0e6e, B:484:0x0e84, B:474:0x0e28, B:440:0x0cfe, B:487:0x0e9e, B:489:0x0eaa, B:490:0x0eb1, B:491:0x0eb9, B:493:0x0ebf, B:495:0x0ed5, B:497:0x0ee5, B:525:0x0f86, B:527:0x0f8c, B:529:0x0f9c, B:532:0x0fa3, B:537:0x0fd4, B:533:0x0fab, B:535:0x0fb7, B:536:0x0fbd, B:538:0x0fe5, B:539:0x0ffc, B:542:0x1004, B:543:0x1009, B:544:0x1019, B:546:0x1033, B:547:0x104c, B:548:0x1054, B:552:0x1070, B:551:0x105f, B:498:0x0efe, B:500:0x0f04, B:502:0x0f0c, B:504:0x0f13, B:510:0x0f21, B:512:0x0f28, B:514:0x0f2e, B:516:0x0f3a, B:518:0x0f47, B:520:0x0f5b, B:522:0x0f77, B:524:0x0f7e, B:523:0x0f7b, B:519:0x0f58, B:511:0x0f25, B:503:0x0f10, B:398:0x0bb0, B:325:0x092a, B:319:0x08d7, B:321:0x08dd, B:555:0x1081, B:57:0x0110, B:72:0x0193, B:79:0x01ca, B:85:0x01e6, B:89:0x01fc, B:99:0x0220, B:559:0x1094, B:560:0x1097, B:51:0x00d3, B:60:0x0119), top: B:579:0x000d, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0d37 A[Catch: all -> 0x007e, TryCatch #12 {all -> 0x007e, blocks: (B:3:0x000d, B:23:0x0079, B:100:0x0223, B:102:0x0227, B:105:0x022f, B:106:0x0242, B:109:0x0258, B:112:0x027e, B:114:0x02b3, B:117:0x02c4, B:119:0x02ce, B:289:0x0839, B:122:0x02f6, B:124:0x0304, B:127:0x0320, B:129:0x0326, B:131:0x0338, B:133:0x0346, B:135:0x0356, B:136:0x0363, B:137:0x0368, B:139:0x037e, B:193:0x0588, B:194:0x0594, B:197:0x05a2, B:203:0x05c5, B:200:0x05b4, B:206:0x05cf, B:208:0x05db, B:210:0x05e7, B:224:0x062a, B:227:0x064e, B:229:0x065a, B:232:0x066d, B:234:0x067f, B:236:0x068d, B:252:0x06f0, B:254:0x06f6, B:256:0x0702, B:258:0x0708, B:259:0x0714, B:261:0x071a, B:263:0x0728, B:265:0x0732, B:266:0x0745, B:268:0x074b, B:269:0x0764, B:271:0x076a, B:272:0x0788, B:273:0x0796, B:277:0x07c1, B:274:0x079e, B:276:0x07ae, B:278:0x07cb, B:279:0x07e3, B:281:0x07e9, B:283:0x07fd, B:284:0x080c, B:286:0x0813, B:288:0x0823, B:240:0x069d, B:242:0x06a9, B:245:0x06bc, B:247:0x06ce, B:249:0x06dc, B:216:0x0607, B:220:0x061a, B:222:0x0620, B:225:0x0643, B:142:0x0394, B:149:0x03ab, B:152:0x03b5, B:154:0x03c3, B:159:0x0414, B:155:0x03e5, B:157:0x03f5, B:163:0x041f, B:166:0x0452, B:167:0x047e, B:169:0x04b3, B:171:0x04b9, B:174:0x04c5, B:176:0x04fa, B:177:0x0515, B:179:0x051b, B:181:0x052b, B:185:0x0540, B:182:0x0535, B:188:0x0547, B:190:0x054e, B:191:0x056d, B:292:0x084b, B:294:0x0859, B:296:0x0862, B:308:0x0896, B:298:0x086c, B:300:0x0875, B:302:0x087b, B:305:0x0887, B:307:0x088f, B:309:0x0899, B:310:0x08a5, B:313:0x08ad, B:315:0x08bf, B:316:0x08ca, B:318:0x08d2, B:322:0x08f7, B:324:0x0918, B:326:0x092d, B:328:0x0933, B:330:0x093f, B:332:0x0959, B:333:0x096b, B:334:0x096e, B:335:0x097d, B:337:0x0983, B:339:0x0993, B:340:0x099a, B:342:0x09a6, B:343:0x09ad, B:344:0x09b0, B:346:0x09bb, B:348:0x09c7, B:350:0x0a00, B:352:0x0a06, B:358:0x0a2d, B:360:0x0a33, B:361:0x0a3c, B:363:0x0a42, B:353:0x0a14, B:355:0x0a1a, B:357:0x0a20, B:364:0x0a48, B:366:0x0a4e, B:368:0x0a60, B:370:0x0a6f, B:372:0x0a7f, B:375:0x0a88, B:377:0x0a8e, B:378:0x0aa0, B:380:0x0aa6, B:382:0x0ab6, B:384:0x0ace, B:386:0x0ae0, B:388:0x0b03, B:390:0x0b2e, B:391:0x0b5b, B:392:0x0b66, B:393:0x0b6a, B:395:0x0b70, B:397:0x0b7c, B:399:0x0bdb, B:401:0x0beb, B:402:0x0bfe, B:404:0x0c04, B:407:0x0c1c, B:409:0x0c37, B:411:0x0c4d, B:413:0x0c52, B:415:0x0c56, B:417:0x0c5a, B:419:0x0c64, B:420:0x0c6c, B:422:0x0c70, B:424:0x0c76, B:425:0x0c84, B:426:0x0c8f, B:486:0x0e94, B:428:0x0c9b, B:430:0x0ccc, B:431:0x0cd4, B:433:0x0cda, B:435:0x0cea, B:442:0x0d12, B:443:0x0d37, B:445:0x0d43, B:447:0x0d57, B:449:0x0d98, B:455:0x0db4, B:457:0x0dc1, B:459:0x0dc5, B:461:0x0dc9, B:463:0x0dcd, B:464:0x0dd9, B:465:0x0dde, B:467:0x0de4, B:469:0x0dfc, B:470:0x0e05, B:485:0x0e91, B:471:0x0e1b, B:473:0x0e1f, B:477:0x0e3d, B:479:0x0e63, B:480:0x0e6e, B:484:0x0e84, B:474:0x0e28, B:440:0x0cfe, B:487:0x0e9e, B:489:0x0eaa, B:490:0x0eb1, B:491:0x0eb9, B:493:0x0ebf, B:495:0x0ed5, B:497:0x0ee5, B:525:0x0f86, B:527:0x0f8c, B:529:0x0f9c, B:532:0x0fa3, B:537:0x0fd4, B:533:0x0fab, B:535:0x0fb7, B:536:0x0fbd, B:538:0x0fe5, B:539:0x0ffc, B:542:0x1004, B:543:0x1009, B:544:0x1019, B:546:0x1033, B:547:0x104c, B:548:0x1054, B:552:0x1070, B:551:0x105f, B:498:0x0efe, B:500:0x0f04, B:502:0x0f0c, B:504:0x0f13, B:510:0x0f21, B:512:0x0f28, B:514:0x0f2e, B:516:0x0f3a, B:518:0x0f47, B:520:0x0f5b, B:522:0x0f77, B:524:0x0f7e, B:523:0x0f7b, B:519:0x0f58, B:511:0x0f25, B:503:0x0f10, B:398:0x0bb0, B:325:0x092a, B:319:0x08d7, B:321:0x08dd, B:555:0x1081, B:57:0x0110, B:72:0x0193, B:79:0x01ca, B:85:0x01e6, B:89:0x01fc, B:99:0x0220, B:559:0x1094, B:560:0x1097, B:51:0x00d3, B:60:0x0119), top: B:579:0x000d, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0f58 A[Catch: all -> 0x007e, TryCatch #12 {all -> 0x007e, blocks: (B:3:0x000d, B:23:0x0079, B:100:0x0223, B:102:0x0227, B:105:0x022f, B:106:0x0242, B:109:0x0258, B:112:0x027e, B:114:0x02b3, B:117:0x02c4, B:119:0x02ce, B:289:0x0839, B:122:0x02f6, B:124:0x0304, B:127:0x0320, B:129:0x0326, B:131:0x0338, B:133:0x0346, B:135:0x0356, B:136:0x0363, B:137:0x0368, B:139:0x037e, B:193:0x0588, B:194:0x0594, B:197:0x05a2, B:203:0x05c5, B:200:0x05b4, B:206:0x05cf, B:208:0x05db, B:210:0x05e7, B:224:0x062a, B:227:0x064e, B:229:0x065a, B:232:0x066d, B:234:0x067f, B:236:0x068d, B:252:0x06f0, B:254:0x06f6, B:256:0x0702, B:258:0x0708, B:259:0x0714, B:261:0x071a, B:263:0x0728, B:265:0x0732, B:266:0x0745, B:268:0x074b, B:269:0x0764, B:271:0x076a, B:272:0x0788, B:273:0x0796, B:277:0x07c1, B:274:0x079e, B:276:0x07ae, B:278:0x07cb, B:279:0x07e3, B:281:0x07e9, B:283:0x07fd, B:284:0x080c, B:286:0x0813, B:288:0x0823, B:240:0x069d, B:242:0x06a9, B:245:0x06bc, B:247:0x06ce, B:249:0x06dc, B:216:0x0607, B:220:0x061a, B:222:0x0620, B:225:0x0643, B:142:0x0394, B:149:0x03ab, B:152:0x03b5, B:154:0x03c3, B:159:0x0414, B:155:0x03e5, B:157:0x03f5, B:163:0x041f, B:166:0x0452, B:167:0x047e, B:169:0x04b3, B:171:0x04b9, B:174:0x04c5, B:176:0x04fa, B:177:0x0515, B:179:0x051b, B:181:0x052b, B:185:0x0540, B:182:0x0535, B:188:0x0547, B:190:0x054e, B:191:0x056d, B:292:0x084b, B:294:0x0859, B:296:0x0862, B:308:0x0896, B:298:0x086c, B:300:0x0875, B:302:0x087b, B:305:0x0887, B:307:0x088f, B:309:0x0899, B:310:0x08a5, B:313:0x08ad, B:315:0x08bf, B:316:0x08ca, B:318:0x08d2, B:322:0x08f7, B:324:0x0918, B:326:0x092d, B:328:0x0933, B:330:0x093f, B:332:0x0959, B:333:0x096b, B:334:0x096e, B:335:0x097d, B:337:0x0983, B:339:0x0993, B:340:0x099a, B:342:0x09a6, B:343:0x09ad, B:344:0x09b0, B:346:0x09bb, B:348:0x09c7, B:350:0x0a00, B:352:0x0a06, B:358:0x0a2d, B:360:0x0a33, B:361:0x0a3c, B:363:0x0a42, B:353:0x0a14, B:355:0x0a1a, B:357:0x0a20, B:364:0x0a48, B:366:0x0a4e, B:368:0x0a60, B:370:0x0a6f, B:372:0x0a7f, B:375:0x0a88, B:377:0x0a8e, B:378:0x0aa0, B:380:0x0aa6, B:382:0x0ab6, B:384:0x0ace, B:386:0x0ae0, B:388:0x0b03, B:390:0x0b2e, B:391:0x0b5b, B:392:0x0b66, B:393:0x0b6a, B:395:0x0b70, B:397:0x0b7c, B:399:0x0bdb, B:401:0x0beb, B:402:0x0bfe, B:404:0x0c04, B:407:0x0c1c, B:409:0x0c37, B:411:0x0c4d, B:413:0x0c52, B:415:0x0c56, B:417:0x0c5a, B:419:0x0c64, B:420:0x0c6c, B:422:0x0c70, B:424:0x0c76, B:425:0x0c84, B:426:0x0c8f, B:486:0x0e94, B:428:0x0c9b, B:430:0x0ccc, B:431:0x0cd4, B:433:0x0cda, B:435:0x0cea, B:442:0x0d12, B:443:0x0d37, B:445:0x0d43, B:447:0x0d57, B:449:0x0d98, B:455:0x0db4, B:457:0x0dc1, B:459:0x0dc5, B:461:0x0dc9, B:463:0x0dcd, B:464:0x0dd9, B:465:0x0dde, B:467:0x0de4, B:469:0x0dfc, B:470:0x0e05, B:485:0x0e91, B:471:0x0e1b, B:473:0x0e1f, B:477:0x0e3d, B:479:0x0e63, B:480:0x0e6e, B:484:0x0e84, B:474:0x0e28, B:440:0x0cfe, B:487:0x0e9e, B:489:0x0eaa, B:490:0x0eb1, B:491:0x0eb9, B:493:0x0ebf, B:495:0x0ed5, B:497:0x0ee5, B:525:0x0f86, B:527:0x0f8c, B:529:0x0f9c, B:532:0x0fa3, B:537:0x0fd4, B:533:0x0fab, B:535:0x0fb7, B:536:0x0fbd, B:538:0x0fe5, B:539:0x0ffc, B:542:0x1004, B:543:0x1009, B:544:0x1019, B:546:0x1033, B:547:0x104c, B:548:0x1054, B:552:0x1070, B:551:0x105f, B:498:0x0efe, B:500:0x0f04, B:502:0x0f0c, B:504:0x0f13, B:510:0x0f21, B:512:0x0f28, B:514:0x0f2e, B:516:0x0f3a, B:518:0x0f47, B:520:0x0f5b, B:522:0x0f77, B:524:0x0f7e, B:523:0x0f7b, B:519:0x0f58, B:511:0x0f25, B:503:0x0f10, B:398:0x0bb0, B:325:0x092a, B:319:0x08d7, B:321:0x08dd, B:555:0x1081, B:57:0x0110, B:72:0x0193, B:79:0x01ca, B:85:0x01e6, B:89:0x01fc, B:99:0x0220, B:559:0x1094, B:560:0x1097, B:51:0x00d3, B:60:0x0119), top: B:579:0x000d, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0f77 A[Catch: all -> 0x007e, TryCatch #12 {all -> 0x007e, blocks: (B:3:0x000d, B:23:0x0079, B:100:0x0223, B:102:0x0227, B:105:0x022f, B:106:0x0242, B:109:0x0258, B:112:0x027e, B:114:0x02b3, B:117:0x02c4, B:119:0x02ce, B:289:0x0839, B:122:0x02f6, B:124:0x0304, B:127:0x0320, B:129:0x0326, B:131:0x0338, B:133:0x0346, B:135:0x0356, B:136:0x0363, B:137:0x0368, B:139:0x037e, B:193:0x0588, B:194:0x0594, B:197:0x05a2, B:203:0x05c5, B:200:0x05b4, B:206:0x05cf, B:208:0x05db, B:210:0x05e7, B:224:0x062a, B:227:0x064e, B:229:0x065a, B:232:0x066d, B:234:0x067f, B:236:0x068d, B:252:0x06f0, B:254:0x06f6, B:256:0x0702, B:258:0x0708, B:259:0x0714, B:261:0x071a, B:263:0x0728, B:265:0x0732, B:266:0x0745, B:268:0x074b, B:269:0x0764, B:271:0x076a, B:272:0x0788, B:273:0x0796, B:277:0x07c1, B:274:0x079e, B:276:0x07ae, B:278:0x07cb, B:279:0x07e3, B:281:0x07e9, B:283:0x07fd, B:284:0x080c, B:286:0x0813, B:288:0x0823, B:240:0x069d, B:242:0x06a9, B:245:0x06bc, B:247:0x06ce, B:249:0x06dc, B:216:0x0607, B:220:0x061a, B:222:0x0620, B:225:0x0643, B:142:0x0394, B:149:0x03ab, B:152:0x03b5, B:154:0x03c3, B:159:0x0414, B:155:0x03e5, B:157:0x03f5, B:163:0x041f, B:166:0x0452, B:167:0x047e, B:169:0x04b3, B:171:0x04b9, B:174:0x04c5, B:176:0x04fa, B:177:0x0515, B:179:0x051b, B:181:0x052b, B:185:0x0540, B:182:0x0535, B:188:0x0547, B:190:0x054e, B:191:0x056d, B:292:0x084b, B:294:0x0859, B:296:0x0862, B:308:0x0896, B:298:0x086c, B:300:0x0875, B:302:0x087b, B:305:0x0887, B:307:0x088f, B:309:0x0899, B:310:0x08a5, B:313:0x08ad, B:315:0x08bf, B:316:0x08ca, B:318:0x08d2, B:322:0x08f7, B:324:0x0918, B:326:0x092d, B:328:0x0933, B:330:0x093f, B:332:0x0959, B:333:0x096b, B:334:0x096e, B:335:0x097d, B:337:0x0983, B:339:0x0993, B:340:0x099a, B:342:0x09a6, B:343:0x09ad, B:344:0x09b0, B:346:0x09bb, B:348:0x09c7, B:350:0x0a00, B:352:0x0a06, B:358:0x0a2d, B:360:0x0a33, B:361:0x0a3c, B:363:0x0a42, B:353:0x0a14, B:355:0x0a1a, B:357:0x0a20, B:364:0x0a48, B:366:0x0a4e, B:368:0x0a60, B:370:0x0a6f, B:372:0x0a7f, B:375:0x0a88, B:377:0x0a8e, B:378:0x0aa0, B:380:0x0aa6, B:382:0x0ab6, B:384:0x0ace, B:386:0x0ae0, B:388:0x0b03, B:390:0x0b2e, B:391:0x0b5b, B:392:0x0b66, B:393:0x0b6a, B:395:0x0b70, B:397:0x0b7c, B:399:0x0bdb, B:401:0x0beb, B:402:0x0bfe, B:404:0x0c04, B:407:0x0c1c, B:409:0x0c37, B:411:0x0c4d, B:413:0x0c52, B:415:0x0c56, B:417:0x0c5a, B:419:0x0c64, B:420:0x0c6c, B:422:0x0c70, B:424:0x0c76, B:425:0x0c84, B:426:0x0c8f, B:486:0x0e94, B:428:0x0c9b, B:430:0x0ccc, B:431:0x0cd4, B:433:0x0cda, B:435:0x0cea, B:442:0x0d12, B:443:0x0d37, B:445:0x0d43, B:447:0x0d57, B:449:0x0d98, B:455:0x0db4, B:457:0x0dc1, B:459:0x0dc5, B:461:0x0dc9, B:463:0x0dcd, B:464:0x0dd9, B:465:0x0dde, B:467:0x0de4, B:469:0x0dfc, B:470:0x0e05, B:485:0x0e91, B:471:0x0e1b, B:473:0x0e1f, B:477:0x0e3d, B:479:0x0e63, B:480:0x0e6e, B:484:0x0e84, B:474:0x0e28, B:440:0x0cfe, B:487:0x0e9e, B:489:0x0eaa, B:490:0x0eb1, B:491:0x0eb9, B:493:0x0ebf, B:495:0x0ed5, B:497:0x0ee5, B:525:0x0f86, B:527:0x0f8c, B:529:0x0f9c, B:532:0x0fa3, B:537:0x0fd4, B:533:0x0fab, B:535:0x0fb7, B:536:0x0fbd, B:538:0x0fe5, B:539:0x0ffc, B:542:0x1004, B:543:0x1009, B:544:0x1019, B:546:0x1033, B:547:0x104c, B:548:0x1054, B:552:0x1070, B:551:0x105f, B:498:0x0efe, B:500:0x0f04, B:502:0x0f0c, B:504:0x0f13, B:510:0x0f21, B:512:0x0f28, B:514:0x0f2e, B:516:0x0f3a, B:518:0x0f47, B:520:0x0f5b, B:522:0x0f77, B:524:0x0f7e, B:523:0x0f7b, B:519:0x0f58, B:511:0x0f25, B:503:0x0f10, B:398:0x0bb0, B:325:0x092a, B:319:0x08d7, B:321:0x08dd, B:555:0x1081, B:57:0x0110, B:72:0x0193, B:79:0x01ca, B:85:0x01e6, B:89:0x01fc, B:99:0x0220, B:559:0x1094, B:560:0x1097, B:51:0x00d3, B:60:0x0119), top: B:579:0x000d, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0f7b A[Catch: all -> 0x007e, TryCatch #12 {all -> 0x007e, blocks: (B:3:0x000d, B:23:0x0079, B:100:0x0223, B:102:0x0227, B:105:0x022f, B:106:0x0242, B:109:0x0258, B:112:0x027e, B:114:0x02b3, B:117:0x02c4, B:119:0x02ce, B:289:0x0839, B:122:0x02f6, B:124:0x0304, B:127:0x0320, B:129:0x0326, B:131:0x0338, B:133:0x0346, B:135:0x0356, B:136:0x0363, B:137:0x0368, B:139:0x037e, B:193:0x0588, B:194:0x0594, B:197:0x05a2, B:203:0x05c5, B:200:0x05b4, B:206:0x05cf, B:208:0x05db, B:210:0x05e7, B:224:0x062a, B:227:0x064e, B:229:0x065a, B:232:0x066d, B:234:0x067f, B:236:0x068d, B:252:0x06f0, B:254:0x06f6, B:256:0x0702, B:258:0x0708, B:259:0x0714, B:261:0x071a, B:263:0x0728, B:265:0x0732, B:266:0x0745, B:268:0x074b, B:269:0x0764, B:271:0x076a, B:272:0x0788, B:273:0x0796, B:277:0x07c1, B:274:0x079e, B:276:0x07ae, B:278:0x07cb, B:279:0x07e3, B:281:0x07e9, B:283:0x07fd, B:284:0x080c, B:286:0x0813, B:288:0x0823, B:240:0x069d, B:242:0x06a9, B:245:0x06bc, B:247:0x06ce, B:249:0x06dc, B:216:0x0607, B:220:0x061a, B:222:0x0620, B:225:0x0643, B:142:0x0394, B:149:0x03ab, B:152:0x03b5, B:154:0x03c3, B:159:0x0414, B:155:0x03e5, B:157:0x03f5, B:163:0x041f, B:166:0x0452, B:167:0x047e, B:169:0x04b3, B:171:0x04b9, B:174:0x04c5, B:176:0x04fa, B:177:0x0515, B:179:0x051b, B:181:0x052b, B:185:0x0540, B:182:0x0535, B:188:0x0547, B:190:0x054e, B:191:0x056d, B:292:0x084b, B:294:0x0859, B:296:0x0862, B:308:0x0896, B:298:0x086c, B:300:0x0875, B:302:0x087b, B:305:0x0887, B:307:0x088f, B:309:0x0899, B:310:0x08a5, B:313:0x08ad, B:315:0x08bf, B:316:0x08ca, B:318:0x08d2, B:322:0x08f7, B:324:0x0918, B:326:0x092d, B:328:0x0933, B:330:0x093f, B:332:0x0959, B:333:0x096b, B:334:0x096e, B:335:0x097d, B:337:0x0983, B:339:0x0993, B:340:0x099a, B:342:0x09a6, B:343:0x09ad, B:344:0x09b0, B:346:0x09bb, B:348:0x09c7, B:350:0x0a00, B:352:0x0a06, B:358:0x0a2d, B:360:0x0a33, B:361:0x0a3c, B:363:0x0a42, B:353:0x0a14, B:355:0x0a1a, B:357:0x0a20, B:364:0x0a48, B:366:0x0a4e, B:368:0x0a60, B:370:0x0a6f, B:372:0x0a7f, B:375:0x0a88, B:377:0x0a8e, B:378:0x0aa0, B:380:0x0aa6, B:382:0x0ab6, B:384:0x0ace, B:386:0x0ae0, B:388:0x0b03, B:390:0x0b2e, B:391:0x0b5b, B:392:0x0b66, B:393:0x0b6a, B:395:0x0b70, B:397:0x0b7c, B:399:0x0bdb, B:401:0x0beb, B:402:0x0bfe, B:404:0x0c04, B:407:0x0c1c, B:409:0x0c37, B:411:0x0c4d, B:413:0x0c52, B:415:0x0c56, B:417:0x0c5a, B:419:0x0c64, B:420:0x0c6c, B:422:0x0c70, B:424:0x0c76, B:425:0x0c84, B:426:0x0c8f, B:486:0x0e94, B:428:0x0c9b, B:430:0x0ccc, B:431:0x0cd4, B:433:0x0cda, B:435:0x0cea, B:442:0x0d12, B:443:0x0d37, B:445:0x0d43, B:447:0x0d57, B:449:0x0d98, B:455:0x0db4, B:457:0x0dc1, B:459:0x0dc5, B:461:0x0dc9, B:463:0x0dcd, B:464:0x0dd9, B:465:0x0dde, B:467:0x0de4, B:469:0x0dfc, B:470:0x0e05, B:485:0x0e91, B:471:0x0e1b, B:473:0x0e1f, B:477:0x0e3d, B:479:0x0e63, B:480:0x0e6e, B:484:0x0e84, B:474:0x0e28, B:440:0x0cfe, B:487:0x0e9e, B:489:0x0eaa, B:490:0x0eb1, B:491:0x0eb9, B:493:0x0ebf, B:495:0x0ed5, B:497:0x0ee5, B:525:0x0f86, B:527:0x0f8c, B:529:0x0f9c, B:532:0x0fa3, B:537:0x0fd4, B:533:0x0fab, B:535:0x0fb7, B:536:0x0fbd, B:538:0x0fe5, B:539:0x0ffc, B:542:0x1004, B:543:0x1009, B:544:0x1019, B:546:0x1033, B:547:0x104c, B:548:0x1054, B:552:0x1070, B:551:0x105f, B:498:0x0efe, B:500:0x0f04, B:502:0x0f0c, B:504:0x0f13, B:510:0x0f21, B:512:0x0f28, B:514:0x0f2e, B:516:0x0f3a, B:518:0x0f47, B:520:0x0f5b, B:522:0x0f77, B:524:0x0f7e, B:523:0x0f7b, B:519:0x0f58, B:511:0x0f25, B:503:0x0f10, B:398:0x0bb0, B:325:0x092a, B:319:0x08d7, B:321:0x08dd, B:555:0x1081, B:57:0x0110, B:72:0x0193, B:79:0x01ca, B:85:0x01e6, B:89:0x01fc, B:99:0x0220, B:559:0x1094, B:560:0x1097, B:51:0x00d3, B:60:0x0119), top: B:579:0x000d, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ff A[Catch: all -> 0x008d, SQLiteException -> 0x0091, TRY_LEAVE, TryCatch #4 {all -> 0x008d, blocks: (B:21:0x0073, B:27:0x0081, B:28:0x0085, B:54:0x00df, B:56:0x00ff, B:59:0x0115, B:60:0x0119, B:61:0x012b, B:63:0x0131, B:64:0x0142, B:66:0x014c, B:69:0x0162, B:71:0x0182, B:74:0x0198, B:75:0x01a1, B:77:0x01ac, B:83:0x01e0, B:82:0x01cf, B:68:0x015b, B:88:0x01eb, B:97:0x020d, B:49:0x00cd, B:53:0x00d8), top: B:570:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0115 A[Catch: all -> 0x008d, SQLiteException -> 0x0091, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x008d, blocks: (B:21:0x0073, B:27:0x0081, B:28:0x0085, B:54:0x00df, B:56:0x00ff, B:59:0x0115, B:60:0x0119, B:61:0x012b, B:63:0x0131, B:64:0x0142, B:66:0x014c, B:69:0x0162, B:71:0x0182, B:74:0x0198, B:75:0x01a1, B:77:0x01ac, B:83:0x01e0, B:82:0x01cf, B:68:0x015b, B:88:0x01eb, B:97:0x020d, B:49:0x00cd, B:53:0x00d8), top: B:570:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0220 A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #12 {all -> 0x007e, blocks: (B:3:0x000d, B:23:0x0079, B:100:0x0223, B:102:0x0227, B:105:0x022f, B:106:0x0242, B:109:0x0258, B:112:0x027e, B:114:0x02b3, B:117:0x02c4, B:119:0x02ce, B:289:0x0839, B:122:0x02f6, B:124:0x0304, B:127:0x0320, B:129:0x0326, B:131:0x0338, B:133:0x0346, B:135:0x0356, B:136:0x0363, B:137:0x0368, B:139:0x037e, B:193:0x0588, B:194:0x0594, B:197:0x05a2, B:203:0x05c5, B:200:0x05b4, B:206:0x05cf, B:208:0x05db, B:210:0x05e7, B:224:0x062a, B:227:0x064e, B:229:0x065a, B:232:0x066d, B:234:0x067f, B:236:0x068d, B:252:0x06f0, B:254:0x06f6, B:256:0x0702, B:258:0x0708, B:259:0x0714, B:261:0x071a, B:263:0x0728, B:265:0x0732, B:266:0x0745, B:268:0x074b, B:269:0x0764, B:271:0x076a, B:272:0x0788, B:273:0x0796, B:277:0x07c1, B:274:0x079e, B:276:0x07ae, B:278:0x07cb, B:279:0x07e3, B:281:0x07e9, B:283:0x07fd, B:284:0x080c, B:286:0x0813, B:288:0x0823, B:240:0x069d, B:242:0x06a9, B:245:0x06bc, B:247:0x06ce, B:249:0x06dc, B:216:0x0607, B:220:0x061a, B:222:0x0620, B:225:0x0643, B:142:0x0394, B:149:0x03ab, B:152:0x03b5, B:154:0x03c3, B:159:0x0414, B:155:0x03e5, B:157:0x03f5, B:163:0x041f, B:166:0x0452, B:167:0x047e, B:169:0x04b3, B:171:0x04b9, B:174:0x04c5, B:176:0x04fa, B:177:0x0515, B:179:0x051b, B:181:0x052b, B:185:0x0540, B:182:0x0535, B:188:0x0547, B:190:0x054e, B:191:0x056d, B:292:0x084b, B:294:0x0859, B:296:0x0862, B:308:0x0896, B:298:0x086c, B:300:0x0875, B:302:0x087b, B:305:0x0887, B:307:0x088f, B:309:0x0899, B:310:0x08a5, B:313:0x08ad, B:315:0x08bf, B:316:0x08ca, B:318:0x08d2, B:322:0x08f7, B:324:0x0918, B:326:0x092d, B:328:0x0933, B:330:0x093f, B:332:0x0959, B:333:0x096b, B:334:0x096e, B:335:0x097d, B:337:0x0983, B:339:0x0993, B:340:0x099a, B:342:0x09a6, B:343:0x09ad, B:344:0x09b0, B:346:0x09bb, B:348:0x09c7, B:350:0x0a00, B:352:0x0a06, B:358:0x0a2d, B:360:0x0a33, B:361:0x0a3c, B:363:0x0a42, B:353:0x0a14, B:355:0x0a1a, B:357:0x0a20, B:364:0x0a48, B:366:0x0a4e, B:368:0x0a60, B:370:0x0a6f, B:372:0x0a7f, B:375:0x0a88, B:377:0x0a8e, B:378:0x0aa0, B:380:0x0aa6, B:382:0x0ab6, B:384:0x0ace, B:386:0x0ae0, B:388:0x0b03, B:390:0x0b2e, B:391:0x0b5b, B:392:0x0b66, B:393:0x0b6a, B:395:0x0b70, B:397:0x0b7c, B:399:0x0bdb, B:401:0x0beb, B:402:0x0bfe, B:404:0x0c04, B:407:0x0c1c, B:409:0x0c37, B:411:0x0c4d, B:413:0x0c52, B:415:0x0c56, B:417:0x0c5a, B:419:0x0c64, B:420:0x0c6c, B:422:0x0c70, B:424:0x0c76, B:425:0x0c84, B:426:0x0c8f, B:486:0x0e94, B:428:0x0c9b, B:430:0x0ccc, B:431:0x0cd4, B:433:0x0cda, B:435:0x0cea, B:442:0x0d12, B:443:0x0d37, B:445:0x0d43, B:447:0x0d57, B:449:0x0d98, B:455:0x0db4, B:457:0x0dc1, B:459:0x0dc5, B:461:0x0dc9, B:463:0x0dcd, B:464:0x0dd9, B:465:0x0dde, B:467:0x0de4, B:469:0x0dfc, B:470:0x0e05, B:485:0x0e91, B:471:0x0e1b, B:473:0x0e1f, B:477:0x0e3d, B:479:0x0e63, B:480:0x0e6e, B:484:0x0e84, B:474:0x0e28, B:440:0x0cfe, B:487:0x0e9e, B:489:0x0eaa, B:490:0x0eb1, B:491:0x0eb9, B:493:0x0ebf, B:495:0x0ed5, B:497:0x0ee5, B:525:0x0f86, B:527:0x0f8c, B:529:0x0f9c, B:532:0x0fa3, B:537:0x0fd4, B:533:0x0fab, B:535:0x0fb7, B:536:0x0fbd, B:538:0x0fe5, B:539:0x0ffc, B:542:0x1004, B:543:0x1009, B:544:0x1019, B:546:0x1033, B:547:0x104c, B:548:0x1054, B:552:0x1070, B:551:0x105f, B:498:0x0efe, B:500:0x0f04, B:502:0x0f0c, B:504:0x0f13, B:510:0x0f21, B:512:0x0f28, B:514:0x0f2e, B:516:0x0f3a, B:518:0x0f47, B:520:0x0f5b, B:522:0x0f77, B:524:0x0f7e, B:523:0x0f7b, B:519:0x0f58, B:511:0x0f25, B:503:0x0f10, B:398:0x0bb0, B:325:0x092a, B:319:0x08d7, B:321:0x08dd, B:555:0x1081, B:57:0x0110, B:72:0x0193, B:79:0x01ca, B:85:0x01e6, B:89:0x01fc, B:99:0x0220, B:559:0x1094, B:560:0x1097, B:51:0x00d3, B:60:0x0119), top: B:579:0x000d, inners: #5, #7 }] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v114 */
    /* JADX WARN: Type inference failed for: r10v125, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean zza(String str, long j10) {
        long j11;
        String string;
        boolean z10;
        int i10;
        long j12;
        String strZzab;
        long j13;
        int iZzb;
        long j14;
        SecureRandom secureRandom;
        int i11;
        long jZza;
        int i12;
        String strZzp;
        String str2;
        boolean z11;
        boolean z12;
        int i13;
        int i14;
        int i15;
        zza zzaVar;
        zzgn.zzf.zza zzaVar2;
        zza zzaVar3;
        int i16;
        zzgn.zzf.zza zzaVar4;
        int i17;
        zza zzaVar5;
        String[] strArr;
        String string2;
        Cursor cursorQuery;
        String str3;
        String[] strArr2;
        zzgn.zzf.zza zzaVar6;
        String[] strArr3;
        zznv zznvVar = this;
        String str4 = "_ai";
        zznvVar.zzf().zzp();
        try {
            ?? r52 = 0;
            zza zzaVar7 = new zza();
            zzam zzamVarZzf = zznvVar.zzf();
            long j15 = zznvVar.zzab;
            Preconditions.checkNotNull(zzaVar7);
            zzamVarZzf.zzt();
            zzamVarZzf.zzal();
            ?? RawQuery = -1;
            try {
                try {
                    try {
                        SQLiteDatabase sQLiteDatabaseE_ = zzamVarZzf.e_();
                        try {
                            try {
                                try {
                                    if (TextUtils.isEmpty(str)) {
                                        if (j15 != -1) {
                                            j11 = -1;
                                            strArr3 = new String[]{String.valueOf(j15), String.valueOf(j10)};
                                        } else {
                                            j11 = -1;
                                            strArr3 = new String[]{String.valueOf(j10)};
                                        }
                                        RawQuery = sQLiteDatabaseE_.rawQuery("select app_id, metadata_fingerprint from raw_events where " + (j15 != -1 ? "rowid <= ? and " : "") + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", strArr3);
                                        try {
                                            if (!RawQuery.moveToFirst()) {
                                                RawQuery.close();
                                            } else {
                                                string = RawQuery.getString(0);
                                                string2 = RawQuery.getString(1);
                                                RawQuery.close();
                                                cursorQuery = sQLiteDatabaseE_.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string, string2}, null, null, "rowid", "2");
                                                if (cursorQuery.moveToFirst()) {
                                                    zzamVarZzf.zzj().zzg().zza("Raw event metadata record is missing. appId", zzgi.zza(string));
                                                    cursorQuery.close();
                                                } else {
                                                    try {
                                                        zzgn.zzk zzkVar = (zzgn.zzk) ((com.google.android.gms.internal.measurement.zzlc) ((zzgn.zzk.zza) zzol.zza(zzgn.zzk.zzw(), cursorQuery.getBlob(0))).zzai());
                                                        if (cursorQuery.moveToNext()) {
                                                            zzamVarZzf.zzj().zzu().zza("Get multiple raw event metadata records, expected one. appId", zzgi.zza(string));
                                                        }
                                                        cursorQuery.close();
                                                        zzaVar7.zza(zzkVar);
                                                        if (j15 != j11) {
                                                            str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                                            strArr2 = new String[]{string, string2, String.valueOf(j15)};
                                                        } else {
                                                            str3 = "app_id = ? and metadata_fingerprint = ?";
                                                            strArr2 = new String[]{string, string2};
                                                        }
                                                        Cursor cursorQuery2 = sQLiteDatabaseE_.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str3, strArr2, null, null, "rowid", null);
                                                        if (cursorQuery2.moveToFirst()) {
                                                            while (true) {
                                                                long j16 = cursorQuery2.getLong(0);
                                                                try {
                                                                    zzaVar6 = (zzgn.zzf.zza) zzol.zza(zzgn.zzf.zze(), cursorQuery2.getBlob(3));
                                                                    zzaVar6.zza(cursorQuery2.getString(1)).zzb(cursorQuery2.getLong(2));
                                                                } catch (IOException e10) {
                                                                    zzamVarZzf.zzj().zzg().zza("Data loss. Failed to merge raw event. appId", zzgi.zza(string), e10);
                                                                }
                                                                if (!zzaVar7.zza(j16, (zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar6.zzai()))) {
                                                                    cursorQuery2.close();
                                                                    break;
                                                                }
                                                                if (!cursorQuery2.moveToNext()) {
                                                                    cursorQuery2.close();
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            zzamVarZzf.zzj().zzu().zza("Raw event data disappeared while in transaction. appId", zzgi.zza(string));
                                                            cursorQuery2.close();
                                                        }
                                                    } catch (IOException e11) {
                                                        zzamVarZzf.zzj().zzg().zza("Data loss. Failed to merge raw event metadata. appId", zzgi.zza(string), e11);
                                                        cursorQuery.close();
                                                    }
                                                }
                                            }
                                        } catch (SQLiteException e12) {
                                            e = e12;
                                            string = str;
                                            zzamVarZzf.zzj().zzg().zza("Data loss. Error selecting raw event. appId", zzgi.zza(string), e);
                                            if (RawQuery != 0) {
                                                RawQuery.close();
                                            }
                                        }
                                    } else {
                                        j11 = -1;
                                        if (j15 != -1) {
                                            string = str;
                                            try {
                                                strArr = new String[]{string, String.valueOf(j15)};
                                            } catch (SQLiteException e13) {
                                                e = e13;
                                                RawQuery = 0;
                                                zzamVarZzf.zzj().zzg().zza("Data loss. Error selecting raw event. appId", zzgi.zza(string), e);
                                                if (RawQuery != 0) {
                                                }
                                            }
                                        } else {
                                            string = str;
                                            try {
                                                strArr = new String[]{string};
                                            } catch (SQLiteException e14) {
                                                e = e14;
                                                RawQuery = 0;
                                                zzamVarZzf.zzj().zzg().zza("Data loss. Error selecting raw event. appId", zzgi.zza(string), e);
                                                if (RawQuery != 0) {
                                                }
                                            }
                                        }
                                        Cursor cursorRawQuery = sQLiteDatabaseE_.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (j15 != -1 ? " and rowid <= ?" : "") + " order by rowid limit 1;", strArr);
                                        if (!cursorRawQuery.moveToFirst()) {
                                            cursorRawQuery.close();
                                        } else {
                                            string2 = cursorRawQuery.getString(0);
                                            cursorRawQuery.close();
                                            cursorQuery = sQLiteDatabaseE_.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string, string2}, null, null, "rowid", "2");
                                            if (cursorQuery.moveToFirst()) {
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    if (r52 != 0) {
                                        r52.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e15) {
                                e = e15;
                                string = str;
                            }
                        } catch (SQLiteException e16) {
                            e = e16;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r52 = 0;
                    }
                } catch (SQLiteException e17) {
                    e = e17;
                    j11 = -1;
                    string = str;
                }
                List<zzgn.zzf> list = zzaVar7.zzc;
                if (list != null && !list.isEmpty()) {
                    zzgn.zzk.zza zzaVarZzl = ((zzgn.zzk.zza) zzaVar7.zza.zzcd()).zzl();
                    int i18 = 0;
                    boolean z13 = false;
                    int i19 = 0;
                    zzgn.zzf.zza zzaVar8 = null;
                    zzgn.zzf.zza zzaVar9 = null;
                    int i20 = -1;
                    int i21 = -1;
                    while (true) {
                        zzgn.zzf.zza zzaVar10 = zzaVar8;
                        z10 = z13;
                        i10 = i19;
                        if (i18 >= zzaVar7.zzc.size()) {
                            break;
                        }
                        zzgn.zzf.zza zzaVar11 = (zzgn.zzf.zza) zzaVar7.zzc.get(i18).zzcd();
                        zzgn.zzf.zza zzaVar12 = zzaVar9;
                        if (zznvVar.zzi().zzd(zzaVar7.zza.zzz(), zzaVar11.zze())) {
                            zznvVar.zzj().zzu().zza("Dropping blocked raw event. appId", zzgi.zza(zzaVar7.zza.zzz()), zznvVar.zzm.zzk().zza(zzaVar11.zze()));
                            if (!zznvVar.zzi().zzm(zzaVar7.zza.zzz()) && !zznvVar.zzi().zzo(zzaVar7.zza.zzz()) && !"_err".equals(zzaVar11.zze())) {
                                zznvVar.zzq();
                                zzop.zza(zznvVar.zzah, zzaVar7.zza.zzz(), 11, "_ev", zzaVar11.zze(), 0);
                            }
                            i19 = i10;
                            str2 = str4;
                            i16 = i18;
                            zzaVar3 = zzaVar7;
                        } else {
                            if (zzaVar11.zze().equals(zzjf.zza(str4))) {
                                zzaVar11.zza(str4);
                                zznvVar.zzj().zzp().zza("Renaming ad_impression to _ai");
                                if (zznvVar.zzj().zza(5)) {
                                    int i22 = 0;
                                    while (i22 < zzaVar11.zza()) {
                                        String str5 = str4;
                                        if ("ad_platform".equals(zzaVar11.zzb(i22).zzg()) && !zzaVar11.zzb(i22).zzh().isEmpty() && "admob".equalsIgnoreCase(zzaVar11.zzb(i22).zzh())) {
                                            zznvVar.zzj().zzv().zza("AdMob ad impression logged from app. Potentially duplicative.");
                                        }
                                        i22++;
                                        str4 = str5;
                                    }
                                }
                            }
                            str2 = str4;
                            boolean zZzc = zznvVar.zzi().zzc(zzaVar7.zza.zzz(), zzaVar11.zze());
                            if (zZzc) {
                                z11 = zZzc;
                            } else {
                                zznvVar.zzp();
                                String strZze = zzaVar11.zze();
                                Preconditions.checkNotEmpty(strZze);
                                z11 = zZzc;
                                if (strZze.hashCode() == 95027 && strZze.equals("_ui")) {
                                }
                                i14 = i18;
                                i13 = i20;
                                boolean z14 = z10;
                                if (z11) {
                                    zzaVar = zzaVar7;
                                    z10 = z14;
                                } else {
                                    ArrayList arrayList = new ArrayList(zzaVar11.zzf());
                                    int i23 = 0;
                                    int i24 = -1;
                                    int i25 = -1;
                                    while (true) {
                                        z10 = z14;
                                        zzaVar = zzaVar7;
                                        if (i23 >= arrayList.size()) {
                                            break;
                                        }
                                        if ("value".equals(((zzgn.zzh) arrayList.get(i23)).zzg())) {
                                            i24 = i23;
                                        } else if ("currency".equals(((zzgn.zzh) arrayList.get(i23)).zzg())) {
                                            i25 = i23;
                                        }
                                        i23++;
                                        z14 = z10;
                                        zzaVar7 = zzaVar;
                                    }
                                    if (i24 != -1) {
                                        if (!((zzgn.zzh) arrayList.get(i24)).zzl() && !((zzgn.zzh) arrayList.get(i24)).zzj()) {
                                            zznvVar.zzj().zzv().zza("Value must be specified with a numeric type.");
                                            zzaVar11.zza(i24);
                                            zza(zzaVar11, "_c");
                                            zza(zzaVar11, 18, "value");
                                        } else {
                                            if (i25 != -1) {
                                                String strZzh = ((zzgn.zzh) arrayList.get(i25)).zzh();
                                                if (strZzh.length() == 3) {
                                                    int iCharCount = 0;
                                                    while (iCharCount < strZzh.length()) {
                                                        int iCodePointAt = strZzh.codePointAt(iCharCount);
                                                        if (Character.isLetter(iCodePointAt)) {
                                                            iCharCount += Character.charCount(iCodePointAt);
                                                        }
                                                    }
                                                }
                                            }
                                            zznvVar.zzj().zzv().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                            zzaVar11.zza(i24);
                                            zza(zzaVar11, "_c");
                                            zza(zzaVar11, 19, "currency");
                                            break;
                                        }
                                    }
                                    if ("_e".equals(zzaVar11.zze())) {
                                        zznvVar.zzp();
                                        if (zzol.zza((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar11.zzai()), "_fr") == null) {
                                            if (zzaVar12 != null && Math.abs(zzaVar12.zzc() - zzaVar11.zzc()) <= 1000) {
                                                zzgn.zzf.zza zzaVar13 = (zzgn.zzf.zza) ((zzlc.zzb) zzaVar12.clone());
                                                if (zznvVar.zza(zzaVar11, zzaVar13)) {
                                                    zzaVarZzl.zza(i21, zzaVar13);
                                                    i20 = i13;
                                                    zzaVar2 = null;
                                                    zzaVar12 = null;
                                                }
                                            }
                                            i20 = i10;
                                            zzaVar2 = zzaVar11;
                                        } else {
                                            zzaVar2 = zzaVar10;
                                            i20 = i13;
                                        }
                                        if (zzqy.zza() || !zznvVar.zze().zza(zzbj.zzcu) || zzaVar11.zza() == 0) {
                                            zzaVar10 = zzaVar2;
                                            zzaVar3 = zzaVar;
                                        } else {
                                            zznvVar.zzp();
                                            Bundle bundleZza = zzol.zza((List<zzgn.zzh>) zzaVar11.zzf());
                                            int i26 = 0;
                                            while (i26 < zzaVar11.zza()) {
                                                zzgn.zzh zzhVarZzb = zzaVar11.zzb(i26);
                                                if (zzhVarZzb.zzg().equals("items") && !zzhVarZzb.zzi().isEmpty()) {
                                                    zzaVar5 = zzaVar;
                                                    String strZzz = zzaVar5.zza.zzz();
                                                    List listZzi = zzhVarZzb.zzi();
                                                    Bundle[] bundleArr = new Bundle[listZzi.size()];
                                                    int i27 = 0;
                                                    while (i27 < listZzi.size()) {
                                                        zzgn.zzh zzhVar = (zzgn.zzh) listZzi.get(i27);
                                                        zznvVar.zzp();
                                                        Bundle bundleZza2 = zzol.zza((List<zzgn.zzh>) zzhVar.zzi());
                                                        Iterator it = zzhVar.zzi().iterator();
                                                        while (it.hasNext()) {
                                                            zznvVar.zza(zzaVar11.zze(), (zzgn.zzh.zza) ((zzgn.zzh) it.next()).zzcd(), bundleZza2, strZzz);
                                                            zzaVar2 = zzaVar2;
                                                            i26 = i26;
                                                        }
                                                        bundleArr[i27] = bundleZza2;
                                                        i27++;
                                                        zzaVar2 = zzaVar2;
                                                        i26 = i26;
                                                    }
                                                    zzaVar4 = zzaVar2;
                                                    i17 = i26;
                                                    bundleZza.putParcelableArray("items", bundleArr);
                                                } else {
                                                    zzaVar4 = zzaVar2;
                                                    i17 = i26;
                                                    zzaVar5 = zzaVar;
                                                    if (!zzhVarZzb.zzg().equals("items")) {
                                                        zznvVar.zza(zzaVar11.zze(), (zzgn.zzh.zza) zzhVarZzb.zzcd(), bundleZza, zzaVar5.zza.zzz());
                                                    }
                                                }
                                                i26 = i17 + 1;
                                                zzaVar2 = zzaVar4;
                                                zzaVar = zzaVar5;
                                            }
                                            zzaVar10 = zzaVar2;
                                            zzaVar3 = zzaVar;
                                            zzaVar11.zzd();
                                            zzol zzolVarZzp = zznvVar.zzp();
                                            ArrayList arrayList2 = new ArrayList();
                                            for (String str6 : bundleZza.keySet()) {
                                                zzgn.zzh.zza zzaVarZza = zzgn.zzh.zze().zza(str6);
                                                Object obj = bundleZza.get(str6);
                                                if (obj != null) {
                                                    zzolVarZzp.zza(zzaVarZza, obj);
                                                    arrayList2.add((zzgn.zzh) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZza.zzai()));
                                                }
                                            }
                                            int size = arrayList2.size();
                                            int i28 = 0;
                                            while (i28 < size) {
                                                Object obj2 = arrayList2.get(i28);
                                                i28++;
                                                zzaVar11.zza((zzgn.zzh) obj2);
                                            }
                                        }
                                        i16 = i14;
                                        zzaVar3.zzc.set(i16, (zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar11.zzai()));
                                        i19 = i10 + 1;
                                        zzaVarZzl.zza(zzaVar11);
                                    } else if ("_vs".equals(zzaVar11.zze())) {
                                        zznvVar.zzp();
                                        if (zzol.zza((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar11.zzai()), "_et") == null) {
                                            if (zzaVar10 != null && Math.abs(zzaVar10.zzc() - zzaVar11.zzc()) <= 1000) {
                                                zzgn.zzf.zza zzaVar14 = (zzgn.zzf.zza) ((zzlc.zzb) zzaVar10.clone());
                                                if (zznvVar.zza(zzaVar14, zzaVar11)) {
                                                    int i29 = i13;
                                                    zzaVarZzl.zza(i29, zzaVar14);
                                                    i20 = i29;
                                                    zzaVar2 = null;
                                                    zzaVar12 = null;
                                                }
                                            }
                                            zzaVar2 = zzaVar10;
                                            i21 = i10;
                                            i20 = i13;
                                            zzaVar12 = zzaVar11;
                                        }
                                        if (zzqy.zza()) {
                                            zzaVar10 = zzaVar2;
                                            zzaVar3 = zzaVar;
                                            i16 = i14;
                                            zzaVar3.zzc.set(i16, (zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar11.zzai()));
                                            i19 = i10 + 1;
                                            zzaVarZzl.zza(zzaVar11);
                                        }
                                    }
                                }
                                if ("_e".equals(zzaVar11.zze())) {
                                }
                            }
                            int i30 = 0;
                            boolean z15 = false;
                            boolean z16 = false;
                            while (true) {
                                z12 = z15;
                                if (i30 >= zzaVar11.zza()) {
                                    break;
                                }
                                if ("_c".equals(zzaVar11.zzb(i30).zzg())) {
                                    i15 = i20;
                                    zzaVar11.zza(i30, (zzgn.zzh) ((com.google.android.gms.internal.measurement.zzlc) ((zzgn.zzh.zza) zzaVar11.zzb(i30).zzcd()).zza(1L).zzai()));
                                    z15 = z12;
                                    z16 = true;
                                } else {
                                    i15 = i20;
                                    if ("_r".equals(zzaVar11.zzb(i30).zzg())) {
                                        zzaVar11.zza(i30, (zzgn.zzh) ((com.google.android.gms.internal.measurement.zzlc) ((zzgn.zzh.zza) zzaVar11.zzb(i30).zzcd()).zza(1L).zzai()));
                                        z15 = true;
                                    } else {
                                        z15 = z12;
                                    }
                                }
                                i30++;
                                i20 = i15;
                            }
                            i13 = i20;
                            if (z16 || !z11) {
                                i14 = i18;
                            } else {
                                i14 = i18;
                                zznvVar.zzj().zzp().zza("Marking event as conversion", zznvVar.zzm.zzk().zza(zzaVar11.zze()));
                                zzaVar11.zza(zzgn.zzh.zze().zza("_c").zza(1L));
                            }
                            if (!z12) {
                                zznvVar.zzj().zzp().zza("Marking event as real-time", zznvVar.zzm.zzk().zza(zzaVar11.zze()));
                                zzaVar11.zza(zzgn.zzh.zze().zza("_r").zza(1L));
                            }
                            if (zznvVar.zzf().zza(zznvVar.zzx(), zzaVar7.zza.zzz(), false, false, false, false, true, false).zze > zznvVar.zze().zzc(zzaVar7.zza.zzz())) {
                                zza(zzaVar11, "_r");
                            } else {
                                z10 = true;
                            }
                            if (zzop.zzh(zzaVar11.zze()) && z11 && zznvVar.zzf().zza(zznvVar.zzx(), zzaVar7.zza.zzz(), false, false, true, false, false, false).zzc > zznvVar.zze().zzb(zzaVar7.zza.zzz(), zzbj.zzn)) {
                                zznvVar.zzj().zzu().zza("Too many conversions. Not logging as conversion. appId", zzgi.zza(zzaVar7.zza.zzz()));
                                int i31 = -1;
                                int i32 = 0;
                                zzgn.zzh.zza zzaVar15 = null;
                                boolean z17 = false;
                                while (i32 < zzaVar11.zza()) {
                                    zzgn.zzh zzhVarZzb2 = zzaVar11.zzb(i32);
                                    int i33 = i32;
                                    if ("_c".equals(zzhVarZzb2.zzg())) {
                                        zzaVar15 = (zzgn.zzh.zza) zzhVarZzb2.zzcd();
                                        i31 = i33;
                                    } else if ("_err".equals(zzhVarZzb2.zzg())) {
                                        z17 = true;
                                    }
                                    i32 = i33 + 1;
                                }
                                if (z17 && zzaVar15 != null) {
                                    zzaVar11.zza(i31);
                                } else if (zzaVar15 != null) {
                                    zzaVar11.zza(i31, (zzgn.zzh) ((com.google.android.gms.internal.measurement.zzlc) ((zzgn.zzh.zza) ((zzlc.zzb) zzaVar15.clone())).zza("_err").zza(10L).zzai()));
                                } else {
                                    zznvVar.zzj().zzg().zza("Did not find conversion parameter. appId", zzgi.zza(zzaVar7.zza.zzz()));
                                }
                            }
                            boolean z142 = z10;
                            if (z11) {
                            }
                            if ("_e".equals(zzaVar11.zze())) {
                            }
                        }
                        zzaVar8 = zzaVar10;
                        z13 = z10;
                        zzaVar9 = zzaVar12;
                        zzaVar7 = zzaVar3;
                        i18 = i16 + 1;
                        str4 = str2;
                    }
                    zza zzaVar16 = zzaVar7;
                    long j17 = 0;
                    int i34 = i10;
                    long jLongValue = 0;
                    int i35 = 0;
                    while (i35 < i34) {
                        zzgn.zzf zzfVarZza = zzaVarZzl.zza(i35);
                        if ("_e".equals(zzfVarZza.zzg())) {
                            zznvVar.zzp();
                            if (zzol.zza(zzfVarZza, "_fr") != null) {
                                zzaVarZzl.zzb(i35);
                                i34--;
                                i35--;
                            } else {
                                zznvVar.zzp();
                                zzgn.zzh zzhVarZza = zzol.zza(zzfVarZza, "_et");
                                if (zzhVarZza != null) {
                                    Long lValueOf = zzhVarZza.zzl() ? Long.valueOf(zzhVarZza.zzd()) : null;
                                    if (lValueOf != null && lValueOf.longValue() > 0) {
                                        jLongValue += lValueOf.longValue();
                                    }
                                }
                            }
                        }
                        i35++;
                    }
                    zznvVar.zza(zzaVarZzl, jLongValue, false);
                    Iterator it2 = zzaVarZzl.zzaa().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if ("_s".equals(((zzgn.zzf) it2.next()).zzg())) {
                            zznvVar.zzf().zzh(zzaVarZzl.zzt(), "_se");
                            break;
                        }
                    }
                    if (zzol.zza(zzaVarZzl, "_sid") >= 0) {
                        zznvVar.zza(zzaVarZzl, jLongValue, true);
                    } else {
                        int iZza = zzol.zza(zzaVarZzl, "_se");
                        if (iZza >= 0) {
                            zzaVarZzl.zzc(iZza);
                            zznvVar.zzj().zzg().zza("Session engagement user property is in the bundle without session ID. appId", zzgi.zza(zzaVar16.zza.zzz()));
                        }
                    }
                    zznvVar.zzp().zza(zzaVarZzl);
                    String strZzz2 = zzaVar16.zza.zzz();
                    zznvVar.zzl().zzt();
                    zznvVar.zzs();
                    zzh zzhVarZze = zznvVar.zzf().zze(strZzz2);
                    if (zzhVarZze == null) {
                        zznvVar.zzj().zzg().zza("Cannot fix consent fields without appInfo. appId", zzgi.zza(strZzz2));
                    } else {
                        zznvVar.zza(zzhVarZze, zzaVarZzl);
                    }
                    if (zzqn.zza() && zznvVar.zze().zza(zzbj.zzct)) {
                        String strZzz3 = zzaVar16.zza.zzz();
                        zznvVar.zzl().zzt();
                        zznvVar.zzs();
                        zzh zzhVarZze2 = zznvVar.zzf().zze(strZzz3);
                        if (zzhVarZze2 == null) {
                            zznvVar.zzj().zzu().zza("Cannot populate ad_campaign_info without appInfo. appId", zzgi.zza(strZzz3));
                        } else {
                            zznvVar.zzb(zzhVarZze2, zzaVarZzl);
                        }
                    }
                    zzaVarZzl.zzi(Long.MAX_VALUE).zze(Long.MIN_VALUE);
                    for (int i36 = 0; i36 < zzaVarZzl.zzc(); i36++) {
                        zzgn.zzf zzfVarZza2 = zzaVarZzl.zza(i36);
                        if (zzfVarZza2.zzd() < zzaVarZzl.zzf()) {
                            zzaVarZzl.zzi(zzfVarZza2.zzd());
                        }
                        if (zzfVarZza2.zzd() > zzaVarZzl.zze()) {
                            zzaVarZzl.zze(zzfVarZza2.zzd());
                        }
                    }
                    zzaVarZzl.zzs();
                    zzjc zzjcVarZza = zzjc.zza;
                    if (zzpd.zza() && zznvVar.zze().zza(zzbj.zzdc)) {
                        zzjcVarZza = zznvVar.zzb(zzaVar16.zza.zzz()).zza(zzjc.zzb(zzaVar16.zza.zzae()));
                        zzjc zzjcVarZzh = zznvVar.zzf().zzh(zzaVar16.zza.zzz());
                        zznvVar.zzf().zza(zzaVar16.zza.zzz(), zzjcVarZza);
                        if (!zzjcVarZza.zzj() && zzjcVarZzh.zzj()) {
                            zznvVar.zzf().zzq(zzaVar16.zza.zzz());
                        } else if (zzjcVarZza.zzj() && !zzjcVarZzh.zzj()) {
                            zznvVar.zzf().zzr(zzaVar16.zza.zzz());
                        }
                        if (!zzjcVarZza.zzi()) {
                            zzaVarZzl.zzq();
                            zzaVarZzl.zzn();
                            zzaVarZzl.zzk();
                        }
                        if (!zzjcVarZza.zzj()) {
                            zzaVarZzl.zzh();
                            zzaVarZzl.zzr();
                        }
                    }
                    if (zzrl.zza() && zznvVar.zze().zze(zzaVar16.zza.zzz(), zzbj.zzcg)) {
                        zznvVar.zzq();
                        if (zzop.zzd(zzaVar16.zza.zzz()) && zznvVar.zzb(zzaVar16.zza.zzz()).zzi() && zzaVar16.zza.zzat()) {
                            for (int i37 = 0; i37 < zzaVarZzl.zzc(); i37++) {
                                zzgn.zzf.zza zzaVar17 = (zzgn.zzf.zza) zzaVarZzl.zza(i37).zzcd();
                                Iterator it3 = zzaVar17.zzf().iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    if ("_c".equals(((zzgn.zzh) it3.next()).zzg())) {
                                        if (zzaVar16.zza.zza() >= zznvVar.zze().zzb(zzaVar16.zza.zzz(), zzbj.zzax)) {
                                            if (zznvVar.zze().zze(zzaVar16.zza.zzz(), zzbj.zzci)) {
                                                strZzp = zznvVar.zzq().zzp();
                                                zzaVar17.zza((zzgn.zzh) ((com.google.android.gms.internal.measurement.zzlc) zzgn.zzh.zze().zza("_tu").zzb(strZzp).zzai()));
                                            } else {
                                                strZzp = null;
                                            }
                                            zzaVar17.zza((zzgn.zzh) ((com.google.android.gms.internal.measurement.zzlc) zzgn.zzh.zze().zza("_tr").zza(1L).zzai()));
                                            zznk zznkVarZza = zznvVar.zzp().zza(zzaVar16.zza.zzz(), zzaVarZzl, zzaVar17, strZzp);
                                            if (zznkVarZza != null) {
                                                zznvVar.zzj().zzp().zza("Generated trigger URI. appId, uri", zzaVar16.zza.zzz(), zznkVarZza.zza);
                                                zznvVar.zzf().zza(zzaVar16.zza.zzz(), zznkVarZza);
                                                zznvVar.zzr.add(zzaVar16.zza.zzz());
                                            }
                                        }
                                        zzaVarZzl.zza(i37, (zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar17.zzai()));
                                    }
                                }
                            }
                        }
                    }
                    if (zzpd.zza() && zznvVar.zze().zza(zzbj.zzdc)) {
                        zzaVarZzl.zzi().zza(zznvVar.zzc().zza(zzaVarZzl.zzt(), zzaVarZzl.zzaa(), zzaVarZzl.zzab(), Long.valueOf(zzaVarZzl.zzf()), Long.valueOf(zzaVarZzl.zze()), !zzjcVarZza.zzj()));
                    } else {
                        zzaVarZzl.zzi().zza(zznvVar.zzc().zza(zzaVarZzl.zzt(), zzaVarZzl.zzaa(), zzaVarZzl.zzab(), Long.valueOf(zzaVarZzl.zzf()), Long.valueOf(zzaVarZzl.zze())));
                    }
                    if (zznvVar.zze().zzk(zzaVar16.zza.zzz())) {
                        HashMap map = new HashMap();
                        ArrayList arrayList3 = new ArrayList();
                        SecureRandom secureRandomZzv = zznvVar.zzq().zzv();
                        int i38 = 0;
                        zznv zznvVar2 = zznvVar;
                        while (i38 < zzaVarZzl.zzc()) {
                            zzgn.zzf.zza zzaVar18 = (zzgn.zzf.zza) zzaVarZzl.zza(i38).zzcd();
                            if (zzaVar18.zze().equals("_ep")) {
                                zznvVar2.zzp();
                                String str7 = (String) zzol.zzb((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar18.zzai()), "_en");
                                zzbd zzbdVarZzd = (zzbd) map.get(str7);
                                if (zzbdVarZzd == null && (zzbdVarZzd = zznvVar2.zzf().zzd(zzaVar16.zza.zzz(), (String) Preconditions.checkNotNull(str7))) != null) {
                                    map.put(str7, zzbdVarZzd);
                                }
                                if (zzbdVarZzd != null && zzbdVarZzd.zzi == null) {
                                    Long l10 = zzbdVarZzd.zzj;
                                    if (l10 != null && l10.longValue() > 1) {
                                        zznvVar2.zzp();
                                        zzol.zza(zzaVar18, "_sr", zzbdVarZzd.zzj);
                                    }
                                    Boolean bool = zzbdVarZzd.zzk;
                                    if (bool != null && bool.booleanValue()) {
                                        zznvVar2.zzp();
                                        zzol.zza(zzaVar18, "_efs", (Object) 1L);
                                    }
                                    arrayList3.add((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar18.zzai()));
                                }
                                zzaVarZzl.zza(i38, zzaVar18);
                                j13 = j17;
                            } else {
                                long jZza2 = zznvVar2.zzi().zza(zzaVar16.zza.zzz());
                                zznvVar2.zzq();
                                long jZza3 = zzop.zza(zzaVar18.zzc(), jZza2);
                                zzgn.zzf zzfVar = (zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar18.zzai());
                                j13 = j17;
                                Long l11 = 1L;
                                if (!TextUtils.isEmpty("_dbg")) {
                                    Iterator it4 = zzfVar.zzh().iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        zzgn.zzh zzhVar2 = (zzgn.zzh) it4.next();
                                        if ("_dbg".equals(zzhVar2.zzg())) {
                                            if (l11.equals(Long.valueOf(zzhVar2.zzd()))) {
                                                iZzb = 1;
                                            }
                                        }
                                    }
                                    iZzb = zzi().zzb(zzaVar16.zza.zzz(), zzaVar18.zze());
                                    if (iZzb > 0) {
                                        zzj().zzu().zza("Sample rate must be positive. event, rate", zzaVar18.zze(), Integer.valueOf(iZzb));
                                        arrayList3.add((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar18.zzai()));
                                        zzaVarZzl.zza(i38, zzaVar18);
                                    } else {
                                        zzbd zzbdVarZza = (zzbd) map.get(zzaVar18.zze());
                                        if (zzbdVarZza == null && (zzbdVarZza = zzf().zzd(zzaVar16.zza.zzz(), zzaVar18.zze())) == null) {
                                            j14 = jZza2;
                                            zzj().zzu().zza("Event being bundled has no eventAggregate. appId, eventName", zzaVar16.zza.zzz(), zzaVar18.zze());
                                            zzbdVarZza = new zzbd(zzaVar16.zza.zzz(), zzaVar18.zze(), 1L, 1L, 1L, zzaVar18.zzc(), 0L, null, null, null, null);
                                        } else {
                                            j14 = jZza2;
                                        }
                                        zzp();
                                        Long l12 = (Long) zzol.zzb((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar18.zzai()), "_eid");
                                        boolean z18 = l12 != null;
                                        if (iZzb == 1) {
                                            arrayList3.add((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar18.zzai()));
                                            if (z18 && (zzbdVarZza.zzi != null || zzbdVarZza.zzj != null || zzbdVarZza.zzk != null)) {
                                                map.put(zzaVar18.zze(), zzbdVarZza.zza(null, null, null));
                                            }
                                            zzaVarZzl.zza(i38, zzaVar18);
                                        } else {
                                            if (secureRandomZzv.nextInt(iZzb) == 0) {
                                                zzp();
                                                long j18 = iZzb;
                                                zzol.zza(zzaVar18, "_sr", Long.valueOf(j18));
                                                arrayList3.add((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar18.zzai()));
                                                if (z18) {
                                                    zzbdVarZza = zzbdVarZza.zza(null, Long.valueOf(j18), null);
                                                }
                                                map.put(zzaVar18.zze(), zzbdVarZza.zza(zzaVar18.zzc(), jZza3));
                                                secureRandom = secureRandomZzv;
                                                i12 = i38;
                                            } else {
                                                Long l13 = zzbdVarZza.zzh;
                                                if (l13 != null) {
                                                    jZza = l13.longValue();
                                                    secureRandom = secureRandomZzv;
                                                    i11 = i38;
                                                } else {
                                                    zzq();
                                                    secureRandom = secureRandomZzv;
                                                    i11 = i38;
                                                    jZza = zzop.zza(zzaVar18.zzb(), j14);
                                                }
                                                if (jZza != jZza3) {
                                                    zzp();
                                                    zzol.zza(zzaVar18, "_efs", (Object) 1L);
                                                    zzp();
                                                    long j19 = iZzb;
                                                    zzol.zza(zzaVar18, "_sr", Long.valueOf(j19));
                                                    arrayList3.add((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar18.zzai()));
                                                    if (z18) {
                                                        zzbdVarZza = zzbdVarZza.zza(null, Long.valueOf(j19), Boolean.TRUE);
                                                    }
                                                    map.put(zzaVar18.zze(), zzbdVarZza.zza(zzaVar18.zzc(), jZza3));
                                                } else if (z18) {
                                                    map.put(zzaVar18.zze(), zzbdVarZza.zza(l12, null, null));
                                                }
                                                i12 = i11;
                                            }
                                            zzaVarZzl.zza(i12, zzaVar18);
                                        }
                                    }
                                } else {
                                    iZzb = zzi().zzb(zzaVar16.zza.zzz(), zzaVar18.zze());
                                    if (iZzb > 0) {
                                    }
                                }
                                i38 = i12 + 1;
                                zznvVar2 = this;
                                j17 = j13;
                                secureRandomZzv = secureRandom;
                            }
                            secureRandom = secureRandomZzv;
                            i12 = i38;
                            i38 = i12 + 1;
                            zznvVar2 = this;
                            j17 = j13;
                            secureRandomZzv = secureRandom;
                        }
                        j12 = j17;
                        if (arrayList3.size() < zzaVarZzl.zzc()) {
                            zzaVarZzl.zzl().zzb(arrayList3);
                        }
                        Iterator it5 = map.entrySet().iterator();
                        while (it5.hasNext()) {
                            zzf().zza((zzbd) ((Map.Entry) it5.next()).getValue());
                        }
                    } else {
                        j12 = 0;
                    }
                    String strZzz4 = zzaVar16.zza.zzz();
                    zzh zzhVarZze3 = zzf().zze(strZzz4);
                    if (zzhVarZze3 == null) {
                        zzj().zzg().zza("Bundling raw events w/o app info. appId", zzgi.zza(zzaVar16.zza.zzz()));
                    } else if (zzaVarZzl.zzc() > 0) {
                        long jZzs = zzhVarZze3.zzs();
                        if (jZzs != j12) {
                            zzaVarZzl.zzg(jZzs);
                        } else {
                            zzaVarZzl.zzo();
                        }
                        long jZzu = zzhVarZze3.zzu();
                        if (jZzu != j12) {
                            jZzs = jZzu;
                        }
                        if (jZzs != j12) {
                            zzaVarZzl.zzh(jZzs);
                        } else {
                            zzaVarZzl.zzp();
                        }
                        if (zzrw.zza() && zze().zza(zzbj.zzbw)) {
                            zzq();
                            if (zzop.zzf(zzhVarZze3.zzac())) {
                                zzhVarZze3.zza(zzaVarZzl.zzc());
                                zzaVarZzl.zzg((int) zzhVarZze3.zzr());
                            }
                            zzaVarZzl.zzf((int) zzhVarZze3.zzt());
                            zzhVarZze3.zzr(zzaVarZzl.zzf());
                            zzhVarZze3.zzp(zzaVarZzl.zze());
                            strZzab = zzhVarZze3.zzab();
                            if (strZzab == null) {
                            }
                            zzf().zza(zzhVarZze3, false, false);
                        } else {
                            zzhVarZze3.zzap();
                            zzaVarZzl.zzf((int) zzhVarZze3.zzt());
                            zzhVarZze3.zzr(zzaVarZzl.zzf());
                            zzhVarZze3.zzp(zzaVarZzl.zze());
                            strZzab = zzhVarZze3.zzab();
                            if (strZzab == null) {
                                zzaVarZzl.zzn(strZzab);
                            } else {
                                zzaVarZzl.zzm();
                            }
                            zzf().zza(zzhVarZze3, false, false);
                        }
                    }
                    if (zzaVarZzl.zzc() > 0) {
                        zzfx.zzd zzdVarZzc = zzi().zzc(zzaVar16.zza.zzz());
                        if (zzdVarZzc != null && zzdVarZzc.zzs()) {
                            zzaVarZzl.zzb(zzdVarZzc.zzc());
                        } else if (zzaVar16.zza.zzaj().isEmpty()) {
                            zzaVarZzl.zzb(j11);
                        } else {
                            zzj().zzu().zza("Did not find measurement config or missing version info. appId", zzgi.zza(zzaVar16.zza.zzz()));
                        }
                        zzf().zza((zzgn.zzk) ((com.google.android.gms.internal.measurement.zzlc) zzaVarZzl.zzai()), z10);
                    }
                    zzam zzamVarZzf2 = zzf();
                    List<Long> list2 = zzaVar16.zzb;
                    Preconditions.checkNotNull(list2);
                    zzamVarZzf2.zzt();
                    zzamVarZzf2.zzal();
                    StringBuilder sb2 = new StringBuilder("rowid in (");
                    for (int i39 = 0; i39 < list2.size(); i39++) {
                        if (i39 != 0) {
                            sb2.append(",");
                        }
                        sb2.append(list2.get(i39).longValue());
                    }
                    sb2.append(")");
                    int iDelete = zzamVarZzf2.e_().delete("raw_events", sb2.toString(), null);
                    if (iDelete != list2.size()) {
                        zzamVarZzf2.zzj().zzg().zza("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list2.size()));
                    }
                    zzam zzamVarZzf3 = zzf();
                    try {
                        zzamVarZzf3.e_().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strZzz4, strZzz4});
                    } catch (SQLiteException e18) {
                        zzamVarZzf3.zzj().zzg().zza("Failed to remove unused event metadata. appId", zzgi.zza(strZzz4), e18);
                    }
                    zzf().zzw();
                    zzf().zzu();
                    return true;
                }
                zzf().zzw();
                zzf().zzu();
                return false;
            } catch (Throwable th3) {
                th = th3;
                r52 = -1;
            }
        } catch (Throwable th4) {
            zzf().zzu();
            throw th4;
        }
    }

    private final boolean zza(zzgn.zzf.zza zzaVar, zzgn.zzf.zza zzaVar2) {
        Preconditions.checkArgument("_e".equals(zzaVar.zze()));
        zzp();
        zzgn.zzh zzhVarZza = zzol.zza((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai()), "_sc");
        String strZzh = zzhVarZza == null ? null : zzhVarZza.zzh();
        zzp();
        zzgn.zzh zzhVarZza2 = zzol.zza((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar2.zzai()), "_pc");
        String strZzh2 = zzhVarZza2 != null ? zzhVarZza2.zzh() : null;
        if (strZzh2 == null || !strZzh2.equals(strZzh)) {
            return false;
        }
        Preconditions.checkArgument("_e".equals(zzaVar.zze()));
        zzp();
        zzgn.zzh zzhVarZza3 = zzol.zza((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar.zzai()), "_et");
        if (zzhVarZza3 == null || !zzhVarZza3.zzl() || zzhVarZza3.zzd() <= 0) {
            return true;
        }
        long jZzd = zzhVarZza3.zzd();
        zzp();
        zzgn.zzh zzhVarZza4 = zzol.zza((zzgn.zzf) ((com.google.android.gms.internal.measurement.zzlc) zzaVar2.zzai()), "_et");
        if (zzhVarZza4 != null && zzhVarZza4.zzd() > 0) {
            jZzd += zzhVarZza4.zzd();
        }
        zzp();
        zzol.zza(zzaVar2, "_et", Long.valueOf(jZzd));
        zzp();
        zzol.zza(zzaVar, "_fr", (Object) 1L);
        return true;
    }

    @n1
    @m1
    private final boolean zza(int i10, FileChannel fileChannel) {
        zzl().zzt();
        if (fileChannel != null && fileChannel.isOpen()) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.putInt(i10);
            byteBufferAllocate.flip();
            try {
                fileChannel.truncate(0L);
                fileChannel.write(byteBufferAllocate);
                fileChannel.force(true);
                if (fileChannel.size() != 4) {
                    zzj().zzg().zza("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
                }
                return true;
            } catch (IOException e10) {
                zzj().zzg().zza("Failed to write to channel", e10);
                return false;
            }
        }
        zzj().zzg().zza("Bad channel to read from");
        return false;
    }
}