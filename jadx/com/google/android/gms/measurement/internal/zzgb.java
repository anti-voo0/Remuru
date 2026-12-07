package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.q0;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface zzgb extends IInterface {
    zzak zza(zzp zzpVar) throws RemoteException;

    List<zznk> zza(zzp zzpVar, Bundle bundle) throws RemoteException;

    @q0
    List<zzok> zza(zzp zzpVar, boolean z10) throws RemoteException;

    List<zzaf> zza(@q0 String str, @q0 String str2, zzp zzpVar) throws RemoteException;

    List<zzaf> zza(String str, @q0 String str2, @q0 String str3) throws RemoteException;

    List<zzok> zza(String str, @q0 String str2, @q0 String str3, boolean z10) throws RemoteException;

    List<zzok> zza(@q0 String str, @q0 String str2, boolean z10, zzp zzpVar) throws RemoteException;

    void zza(long j10, @q0 String str, @q0 String str2, String str3) throws RemoteException;

    void zza(Bundle bundle, zzp zzpVar) throws RemoteException;

    void zza(zzaf zzafVar) throws RemoteException;

    void zza(zzaf zzafVar, zzp zzpVar) throws RemoteException;

    void zza(zzbh zzbhVar, zzp zzpVar) throws RemoteException;

    void zza(zzbh zzbhVar, String str, @q0 String str2) throws RemoteException;

    void zza(zzok zzokVar, zzp zzpVar) throws RemoteException;

    @q0
    byte[] zza(zzbh zzbhVar, String str) throws RemoteException;

    @q0
    String zzb(zzp zzpVar) throws RemoteException;

    void zzb(Bundle bundle, zzp zzpVar) throws RemoteException;

    void zzc(zzp zzpVar) throws RemoteException;

    void zzd(zzp zzpVar) throws RemoteException;

    void zze(zzp zzpVar) throws RemoteException;

    void zzf(zzp zzpVar) throws RemoteException;

    void zzg(zzp zzpVar) throws RemoteException;

    void zzh(zzp zzpVar) throws RemoteException;

    void zzi(zzp zzpVar) throws RemoteException;
}