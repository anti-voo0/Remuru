package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzoi implements Parcelable {
    public static final Parcelable.Creator<zzoi> CREATOR = new zzoh();
    private final zzos zza;

    @q0
    private final AutocompleteUiCustomization zzb;

    @q0
    private zzog zzc;
    private final zzon zzd;
    private final AutocompleteActivityMode zze;
    private final AutocompleteSessionToken zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private String zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;
    private int zzt;
    private long zzu;
    private final zzed zzv;

    zzoi(Parcel parcel, byte[] bArr) {
        this.zza = (zzos) parcel.readParcelable(zzos.class.getClassLoader());
        this.zzb = (AutocompleteUiCustomization) parcel.readParcelable(AutocompleteUiCustomization.class.getClassLoader());
        this.zzc = (zzog) parcel.readParcelable(zzog.class.getClassLoader());
        this.zzd = (zzon) parcel.readParcelable(zzon.class.getClassLoader());
        this.zze = (AutocompleteActivityMode) parcel.readParcelable(AutocompleteActivityMode.class.getClassLoader());
        this.zzf = (AutocompleteSessionToken) parcel.readParcelable(AutocompleteSessionToken.class.getClassLoader());
        this.zzn = zzH(parcel);
        this.zzg = zzH(parcel);
        this.zzh = zzH(parcel);
        this.zzm = parcel.readInt();
        this.zzi = parcel.readInt();
        this.zzj = parcel.readInt();
        this.zzk = parcel.readInt();
        this.zzo = zzH(parcel);
        this.zzl = parcel.readInt();
        String string = parcel.readString();
        this.zzp = string == null ? "" : string;
        this.zzq = parcel.readInt();
        this.zzr = parcel.readInt();
        this.zzs = zzH(parcel);
        this.zzt = parcel.readInt();
        this.zzu = parcel.readLong();
        this.zzv = new zzeg();
    }

    private static boolean zzH(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    private final boolean zzI() {
        return this.zzu != -1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.zza, i10);
        parcel.writeParcelable(this.zzb, i10);
        parcel.writeParcelable(this.zzc, i10);
        parcel.writeParcelable(this.zzd, i10);
        parcel.writeParcelable(this.zze, i10);
        parcel.writeParcelable(this.zzf, i10);
        parcel.writeInt(this.zzn ? 1 : 0);
        parcel.writeInt(this.zzg ? 1 : 0);
        parcel.writeInt(this.zzh ? 1 : 0);
        parcel.writeInt(this.zzm);
        parcel.writeInt(this.zzi);
        parcel.writeInt(this.zzj);
        parcel.writeInt(this.zzk);
        parcel.writeInt(this.zzo ? 1 : 0);
        parcel.writeInt(this.zzl);
        parcel.writeString(this.zzp);
        parcel.writeInt(this.zzq);
        parcel.writeInt(this.zzr);
        parcel.writeInt(this.zzs ? 1 : 0);
        parcel.writeInt(this.zzt);
        parcel.writeLong(this.zzu);
    }

    public final void zzA() {
        this.zzo = true;
    }

    public final void zzB() {
        this.zzl++;
    }

    public final void zzC(String str) {
        this.zzq++;
        this.zzp = str;
    }

    public final void zzD() {
        this.zzr++;
    }

    public final void zzE() {
        this.zzs = true;
    }

    public final void zzF() {
        if (zzI()) {
            return;
        }
        this.zzu = this.zzv.zzb();
    }

    public final void zzG() {
        if (zzI()) {
            this.zzt += (int) (this.zzv.zzb() - this.zzu);
            this.zzu = -1L;
        }
    }

    public final zzos zza() {
        return this.zza;
    }

    @q0
    public final AutocompleteUiCustomization zzb() {
        return this.zzb;
    }

    @q0
    public final zzog zzc() {
        return this.zzc;
    }

    public final void zzd(zzog zzogVar) {
        this.zzc = zzogVar;
    }

    public final zzon zze() {
        return this.zzd;
    }

    public final AutocompleteActivityMode zzf() {
        return this.zze;
    }

    public final AutocompleteSessionToken zzg() {
        return this.zzf;
    }

    public final boolean zzh() {
        return this.zzn;
    }

    public final boolean zzi() {
        return this.zzg;
    }

    public final boolean zzj() {
        return this.zzh;
    }

    public final int zzk() {
        return this.zzm;
    }

    public final int zzl() {
        return this.zzi;
    }

    public final int zzm() {
        return this.zzj;
    }

    public final int zzn() {
        return this.zzk;
    }

    public final int zzo() {
        return this.zzl;
    }

    public final String zzp() {
        return this.zzp;
    }

    public final int zzq() {
        return this.zzq;
    }

    public final int zzr() {
        return this.zzr;
    }

    public final boolean zzs() {
        return this.zzs;
    }

    public final int zzt() {
        return this.zzt;
    }

    public final void zzu(int i10) {
        this.zzn = true;
        this.zzm = i10;
    }

    public final void zzv() {
        this.zzg = true;
    }

    public final void zzw() {
        if (this.zzg || this.zzo) {
            return;
        }
        this.zzh = true;
    }

    public final void zzx() {
        this.zzi++;
    }

    public final void zzy() {
        this.zzj++;
    }

    public final void zzz() {
        this.zzk++;
    }

    public zzoi(zzos zzosVar, @q0 AutocompleteUiCustomization autocompleteUiCustomization, zzon zzonVar, AutocompleteActivityMode autocompleteActivityMode, @q0 String str, @q0 AutocompleteSessionToken autocompleteSessionToken, zzed zzedVar) {
        this.zza = zzosVar;
        this.zzb = autocompleteUiCustomization;
        this.zzd = zzonVar;
        this.zze = autocompleteActivityMode;
        if (autocompleteSessionToken == null) {
            this.zzf = AutocompleteSessionToken.newInstance();
        } else {
            this.zzf = autocompleteSessionToken;
        }
        AutocompleteSessionToken.newInstance();
        this.zzp = str == null ? "" : str;
        this.zzm = -1;
        this.zzu = -1L;
        this.zzv = zzedVar;
    }
}