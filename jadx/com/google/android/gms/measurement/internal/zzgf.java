package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.m1;
import androidx.annotation.n1;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.List;
import md.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgf extends zzf {
    private final zzge zza;
    private boolean zzb;

    zzgf(zzhw zzhwVar) {
        super(zzhwVar);
        this.zza = new zzge(this, zza(), "google_app_measurement_local.db");
    }

    private static long zza(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return -1L;
            }
            long j10 = cursorQuery.getLong(0);
            cursorQuery.close();
            return j10;
        } finally {
        }
    }

    @n1
    @m1
    private final SQLiteDatabase zzad() throws SQLiteException {
        if (this.zzb) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.zza.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.zzb = true;
        return null;
    }

    @m1
    private final boolean zzae() {
        return zza().getDatabasePath("google_app_measurement_local.db").exists();
    }

    @n1
    public final void zzaa() {
        int iDelete;
        zzt();
        try {
            SQLiteDatabase sQLiteDatabaseZzad = zzad();
            if (sQLiteDatabaseZzad == null || (iDelete = sQLiteDatabaseZzad.delete("messages", null, null)) <= 0) {
                return;
            }
            zzj().zzp().zza("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e10) {
            zzj().zzg().zza("Error resetting local analytics data. error", e10);
        }
    }

    @n1
    public final boolean zzab() {
        return zza(3, new byte[0]);
    }

    @n1
    public final boolean zzac() {
        zzt();
        if (this.zzb || !zzae()) {
            return false;
        }
        int i10 = 5;
        for (int i11 = 0; i11 < 5; i11++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseZzad = zzad();
                    if (sQLiteDatabaseZzad == null) {
                        this.zzb = true;
                        if (sQLiteDatabaseZzad != null) {
                            sQLiteDatabaseZzad.close();
                        }
                        return false;
                    }
                    sQLiteDatabaseZzad.beginTransaction();
                    sQLiteDatabaseZzad.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                    sQLiteDatabaseZzad.setTransactionSuccessful();
                    sQLiteDatabaseZzad.endTransaction();
                    sQLiteDatabaseZzad.close();
                    return true;
                } catch (SQLiteFullException e10) {
                    zzj().zzg().zza("Error deleting app launch break from local database", e10);
                    this.zzb = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep(i10);
                i10 += 20;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteException e11) {
                if (0 != 0) {
                    try {
                        if (sQLiteDatabase.inTransaction()) {
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                        throw th;
                    }
                }
                zzj().zzg().zza("Error deleting app launch break from local database", e11);
                this.zzb = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        zzj().zzu().zza("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zza zzc() {
        return super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ zzac zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzah zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzbb zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzgc zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzgf zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzgh zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ zzgi zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzgu zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ zzhp zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzjk zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzlg zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzlp zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zznb zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzop zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzr() {
        super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzs() {
        super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzz() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<AbstractSafeParcelable> zza(int i10) throws Throwable {
        SQLiteDatabase sQLiteDatabaseZzad;
        Cursor cursorQuery;
        String str;
        String[] strArr;
        Parcel parcelObtain;
        zzok zzokVarCreateFromParcel;
        zzaf zzafVarCreateFromParcel;
        zzt();
        Cursor cursor = null;
        if (this.zzb) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (zzae()) {
            int i11 = 5;
            for (int i12 = 0; i12 < 5; i12++) {
                try {
                    sQLiteDatabaseZzad = zzad();
                    if (sQLiteDatabaseZzad == null) {
                        this.zzb = true;
                        if (sQLiteDatabaseZzad != null) {
                            sQLiteDatabaseZzad.close();
                        }
                        return null;
                    }
                    try {
                        sQLiteDatabaseZzad.beginTransaction();
                        long jZza = zza(sQLiteDatabaseZzad);
                        long j10 = -1;
                        if (jZza != -1) {
                            strArr = new String[]{String.valueOf(jZza)};
                            str = "rowid<?";
                        } else {
                            str = null;
                            strArr = null;
                        }
                        cursorQuery = sQLiteDatabaseZzad.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                        while (cursorQuery.moveToNext()) {
                            try {
                                j10 = cursorQuery.getLong(0);
                                int i13 = cursorQuery.getInt(1);
                                byte[] blob = cursorQuery.getBlob(2);
                                if (i13 == 0) {
                                    parcelObtain = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                            parcelObtain.setDataPosition(0);
                                            zzbh zzbhVarCreateFromParcel = zzbh.CREATOR.createFromParcel(parcelObtain);
                                            if (zzbhVarCreateFromParcel != null) {
                                                arrayList.add(zzbhVarCreateFromParcel);
                                            }
                                        } catch (SafeParcelReader.ParseException unused) {
                                            zzj().zzg().zza("Failed to load event from local database");
                                            parcelObtain.recycle();
                                        }
                                    } finally {
                                    }
                                } else if (i13 == 1) {
                                    parcelObtain = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                            parcelObtain.setDataPosition(0);
                                            zzokVarCreateFromParcel = zzok.CREATOR.createFromParcel(parcelObtain);
                                        } catch (SafeParcelReader.ParseException unused2) {
                                            zzj().zzg().zza("Failed to load user property from local database");
                                            parcelObtain.recycle();
                                            zzokVarCreateFromParcel = null;
                                        }
                                        if (zzokVarCreateFromParcel != null) {
                                            arrayList.add(zzokVarCreateFromParcel);
                                        }
                                    } finally {
                                    }
                                } else if (i13 == 2) {
                                    parcelObtain = Parcel.obtain();
                                    try {
                                        try {
                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                            parcelObtain.setDataPosition(0);
                                            zzafVarCreateFromParcel = zzaf.CREATOR.createFromParcel(parcelObtain);
                                        } catch (SafeParcelReader.ParseException unused3) {
                                            zzj().zzg().zza("Failed to load conditional user property from local database");
                                            parcelObtain.recycle();
                                            zzafVarCreateFromParcel = null;
                                        }
                                        if (zzafVarCreateFromParcel != null) {
                                            arrayList.add(zzafVarCreateFromParcel);
                                        }
                                    } finally {
                                    }
                                } else if (i13 == 3) {
                                    zzj().zzu().zza("Skipping app launch break");
                                } else {
                                    zzj().zzg().zza("Unknown record type in local database");
                                }
                            } catch (SQLiteDatabaseLockedException unused4) {
                                SystemClock.sleep(i11);
                                i11 += 20;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseZzad != null) {
                                    sQLiteDatabaseZzad.close();
                                }
                            } catch (SQLiteFullException e10) {
                                e = e10;
                                zzj().zzg().zza("Error reading entries from local database", e);
                                this.zzb = true;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseZzad != null) {
                                    sQLiteDatabaseZzad.close();
                                }
                            } catch (SQLiteException e11) {
                                e = e11;
                                if (sQLiteDatabaseZzad != null) {
                                    try {
                                        if (sQLiteDatabaseZzad.inTransaction()) {
                                            sQLiteDatabaseZzad.endTransaction();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseZzad != null) {
                                            sQLiteDatabaseZzad.close();
                                        }
                                        throw th;
                                    }
                                }
                                zzj().zzg().zza("Error reading entries from local database", e);
                                this.zzb = true;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (sQLiteDatabaseZzad != null) {
                                    sQLiteDatabaseZzad.close();
                                }
                            }
                        }
                        if (sQLiteDatabaseZzad.delete("messages", "rowid <= ?", new String[]{Long.toString(j10)}) < arrayList.size()) {
                            zzj().zzg().zza("Fewer entries removed from local database than expected");
                        }
                        sQLiteDatabaseZzad.setTransactionSuccessful();
                        sQLiteDatabaseZzad.endTransaction();
                        cursorQuery.close();
                        sQLiteDatabaseZzad.close();
                    } catch (SQLiteDatabaseLockedException unused5) {
                        cursorQuery = null;
                    } catch (SQLiteFullException e12) {
                        e = e12;
                        cursorQuery = null;
                    } catch (SQLiteException e13) {
                        e = e13;
                        cursorQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor != null) {
                        }
                        if (sQLiteDatabaseZzad != null) {
                        }
                        throw th;
                    }
                } catch (SQLiteDatabaseLockedException unused6) {
                    sQLiteDatabaseZzad = null;
                    cursorQuery = null;
                } catch (SQLiteFullException e14) {
                    e = e14;
                    sQLiteDatabaseZzad = null;
                    cursorQuery = null;
                } catch (SQLiteException e15) {
                    e = e15;
                    sQLiteDatabaseZzad = null;
                    cursorQuery = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabaseZzad = null;
                }
            }
            zzj().zzu().zza("Failed to read events from database in reasonable time");
            return null;
        }
        return arrayList;
    }

    public final boolean zza(zzaf zzafVar) {
        zzq();
        byte[] bArrZza = zzop.zza((Parcelable) zzafVar);
        if (bArrZza.length > 131072) {
            zzj().zzm().zza("Conditional user property too long for local database. Sending directly to service");
            return false;
        }
        return zza(2, bArrZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015b  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v27 */
    /* JADX WARN: Type inference failed for: r16v28 */
    /* JADX WARN: Type inference failed for: r16v29 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v30 */
    /* JADX WARN: Type inference failed for: r16v31 */
    /* JADX WARN: Type inference failed for: r16v32 */
    /* JADX WARN: Type inference failed for: r16v33 */
    /* JADX WARN: Type inference failed for: r16v34 */
    /* JADX WARN: Type inference failed for: r16v35 */
    /* JADX WARN: Type inference failed for: r16v36 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    @n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean zza(int i10, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseZzad;
        ?? r16;
        boolean z10;
        ?? RawQuery;
        ?? r162;
        ?? r10;
        ?? r163;
        ?? r102;
        ?? r164;
        ?? r165;
        zzt();
        ?? r22 = 0;
        if (this.zzb) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i10));
        contentValues.put("entry", bArr);
        int i11 = 0;
        int i12 = 5;
        for (int i13 = 5; i11 < i13; i13 = 5) {
            ?? r72 = 0;
             = 0;
             = 0;
            r72 = 0;
             = 0;
            ?? r73 = 0;
            ?? r74 = 0;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseZzad = zzad();
            } catch (SQLiteDatabaseLockedException unused) {
                r16 = r22;
                sQLiteDatabaseZzad = null;
            } catch (SQLiteFullException e10) {
                e = e10;
                r16 = r22;
                sQLiteDatabaseZzad = null;
            } catch (SQLiteException e11) {
                e = e11;
                r16 = r22;
                z10 = true;
                RawQuery = 0;
            } catch (Throwable th) {
                th = th;
                sQLiteDatabaseZzad = null;
            }
            if (sQLiteDatabaseZzad == null) {
                try {
                    try {
                        this.zzb = true;
                        if (sQLiteDatabaseZzad != null) {
                            sQLiteDatabaseZzad.close();
                        }
                        return r22;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (SQLiteFullException e12) {
                    e = e12;
                    r16 = r22;
                    zzj().zzg().zza("Error writing entry; local database full", e);
                    this.zzb = true;
                    if (r74 != 0) {
                    }
                    if (sQLiteDatabaseZzad == null) {
                    }
                    i11++;
                    r22 = r16;
                } catch (SQLiteException e13) {
                    e = e13;
                    r162 = r22;
                    r10 = 0;
                    z10 = true;
                    r102 = r10;
                    r163 = r162;
                    sQLiteDatabase = sQLiteDatabaseZzad;
                    RawQuery = r102;
                    r16 = r163;
                    if (sQLiteDatabase != null) {
                    }
                    zzj().zzg().zza("Error writing entry to local database", e);
                    this.zzb = z10;
                    if (RawQuery != 0) {
                    }
                    if (sQLiteDatabase != null) {
                    }
                    i11++;
                    r22 = r16;
                }
            } else {
                try {
                    try {
                        sQLiteDatabaseZzad.beginTransaction();
                        RawQuery = sQLiteDatabaseZzad.rawQuery("select count(1) from messages", null);
                        if (RawQuery != 0) {
                            try {
                                try {
                                    try {
                                        long j10 = RawQuery.moveToFirst() ? RawQuery.getLong(r22) : 0L;
                                        if (j10 >= 100000) {
                                            try {
                                                zzj().zzg().zza("Data loss, local db full");
                                                long j11 = 100001 - j10;
                                                long jDelete = sQLiteDatabaseZzad.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j11)});
                                                if (jDelete != j11) {
                                                    r164 = r22;
                                                    try {
                                                        try {
                                                            z10 = true;
                                                        } catch (SQLiteDatabaseLockedException unused2) {
                                                            r73 = RawQuery;
                                                            r16 = r164;
                                                            SystemClock.sleep(i12);
                                                            i12 += 20;
                                                            if (r73 != 0) {
                                                                r73.close();
                                                            }
                                                            if (sQLiteDatabaseZzad == null) {
                                                                sQLiteDatabaseZzad.close();
                                                            }
                                                            i11++;
                                                            r22 = r16;
                                                        }
                                                        try {
                                                            zzj().zzg().zza("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(jDelete), Long.valueOf(j11 - jDelete));
                                                            r164 = r164;
                                                        } catch (SQLiteFullException e14) {
                                                            e = e14;
                                                            r165 = r164;
                                                            r74 = RawQuery;
                                                            r16 = r165;
                                                            zzj().zzg().zza("Error writing entry; local database full", e);
                                                            this.zzb = true;
                                                            if (r74 != 0) {
                                                            }
                                                            if (sQLiteDatabaseZzad == null) {
                                                            }
                                                            i11++;
                                                            r22 = r16;
                                                        } catch (SQLiteException e15) {
                                                            e = e15;
                                                            r102 = RawQuery;
                                                            r163 = r164;
                                                            sQLiteDatabase = sQLiteDatabaseZzad;
                                                            RawQuery = r102;
                                                            r16 = r163;
                                                            if (sQLiteDatabase != null) {
                                                            }
                                                            zzj().zzg().zza("Error writing entry to local database", e);
                                                            this.zzb = z10;
                                                            if (RawQuery != 0) {
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                            }
                                                            i11++;
                                                            r22 = r16;
                                                        }
                                                    } catch (SQLiteFullException e16) {
                                                        e = e16;
                                                        r165 = r164;
                                                        r74 = RawQuery;
                                                        r16 = r165;
                                                        zzj().zzg().zza("Error writing entry; local database full", e);
                                                        this.zzb = true;
                                                        if (r74 != 0) {
                                                        }
                                                        if (sQLiteDatabaseZzad == null) {
                                                        }
                                                        i11++;
                                                        r22 = r16;
                                                    } catch (SQLiteException e17) {
                                                        e = e17;
                                                        r10 = RawQuery;
                                                        r162 = r164;
                                                        z10 = true;
                                                        r102 = r10;
                                                        r163 = r162;
                                                        sQLiteDatabase = sQLiteDatabaseZzad;
                                                        RawQuery = r102;
                                                        r16 = r163;
                                                        if (sQLiteDatabase != null) {
                                                        }
                                                        zzj().zzg().zza("Error writing entry to local database", e);
                                                        this.zzb = z10;
                                                        if (RawQuery != 0) {
                                                        }
                                                        if (sQLiteDatabase != null) {
                                                        }
                                                        i11++;
                                                        r22 = r16;
                                                    }
                                                } else {
                                                    r164 = r22;
                                                    z10 = true;
                                                }
                                            } catch (SQLiteFullException e18) {
                                                e = e18;
                                                r164 = r22;
                                            }
                                        }
                                        sQLiteDatabaseZzad.insertOrThrow("messages", null, contentValues);
                                        sQLiteDatabaseZzad.setTransactionSuccessful();
                                        sQLiteDatabaseZzad.endTransaction();
                                        if (RawQuery != 0) {
                                            RawQuery.close();
                                        }
                                        sQLiteDatabaseZzad.close();
                                        return z10;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r72 = RawQuery;
                                        if (r72 != 0) {
                                        }
                                        if (sQLiteDatabaseZzad != null) {
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteFullException e19) {
                                    e = e19;
                                    r165 = r22;
                                    r74 = RawQuery;
                                    r16 = r165;
                                    zzj().zzg().zza("Error writing entry; local database full", e);
                                    this.zzb = true;
                                    if (r74 != 0) {
                                        r74.close();
                                    }
                                    if (sQLiteDatabaseZzad == null) {
                                        sQLiteDatabaseZzad.close();
                                    }
                                    i11++;
                                    r22 = r16;
                                }
                            } catch (SQLiteDatabaseLockedException unused3) {
                                r164 = r22;
                                r73 = RawQuery;
                                r16 = r164;
                                SystemClock.sleep(i12);
                                i12 += 20;
                                if (r73 != 0) {
                                }
                                if (sQLiteDatabaseZzad == null) {
                                }
                                i11++;
                                r22 = r16;
                            } catch (SQLiteException e20) {
                                e = e20;
                                r162 = r22;
                                r10 = RawQuery;
                                z10 = true;
                                r102 = r10;
                                r163 = r162;
                                sQLiteDatabase = sQLiteDatabaseZzad;
                                RawQuery = r102;
                                r16 = r163;
                                if (sQLiteDatabase != null) {
                                }
                                zzj().zzg().zza("Error writing entry to local database", e);
                                this.zzb = z10;
                                if (RawQuery != 0) {
                                }
                                if (sQLiteDatabase != null) {
                                }
                                i11++;
                                r22 = r16;
                            }
                        }
                    } catch (SQLiteDatabaseLockedException unused4) {
                        r16 = r22;
                    }
                } catch (SQLiteFullException e21) {
                    e = e21;
                    r16 = r22;
                } catch (SQLiteException e22) {
                    e = e22;
                    r163 = r22;
                    z10 = true;
                    r102 = 0;
                }
                if (r72 != 0) {
                    r72.close();
                }
                if (sQLiteDatabaseZzad != null) {
                    sQLiteDatabaseZzad.close();
                }
                throw th;
            }
            if (sQLiteDatabase != null) {
                try {
                    if (sQLiteDatabase.inTransaction()) {
                        sQLiteDatabase.endTransaction();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteDatabaseZzad = sQLiteDatabase;
                    r72 = RawQuery;
                    if (r72 != 0) {
                    }
                    if (sQLiteDatabaseZzad != null) {
                    }
                    throw th;
                }
            }
            zzj().zzg().zza("Error writing entry to local database", e);
            this.zzb = z10;
            if (RawQuery != 0) {
                RawQuery.close();
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
            }
            i11++;
            r22 = r16;
        }
        ?? r166 = r22;
        zzj().zzp().zza("Failed to write entry to local database");
        return r166;
    }

    public final boolean zza(zzbh zzbhVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzbhVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length > 131072) {
            zzj().zzm().zza("Event is too long for local database. Sending event directly to service");
            return false;
        }
        return zza(0, bArrMarshall);
    }

    public final boolean zza(zzok zzokVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzokVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length > 131072) {
            zzj().zzm().zza("User property too long for local database. Sending directly to service");
            return false;
        }
        return zza(1, bArrMarshall);
    }
}