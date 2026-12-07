package com.google.android.libraries.places.internal;

import android.content.Context;
import androidx.annotation.h1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzps {

    @l
    private final zzana zza;

    @l
    private final List zzb;
    private final boolean zzc;
    private final boolean zzd;

    @l
    private final zzamv zze;

    @l
    private final zzanf zzf;

    @m
    private zzpq zzg;

    @l
    private final zzaow zzh;

    @l
    private zzanc zzi;

    public zzps(@l zzana orientation, @l List content, boolean z10, boolean z11, @l zzamv mediaSize, @l zzanf attributionPosition, @l Context context, @h1 int i10) {
        Intrinsics.p(orientation, "orientation");
        Intrinsics.p(content, "content");
        Intrinsics.p(mediaSize, "mediaSize");
        Intrinsics.p(attributionPosition, "attributionPosition");
        Intrinsics.p(context, "context");
        this.zza = orientation;
        this.zzb = content;
        this.zzc = z10;
        this.zzd = z11;
        this.zze = mediaSize;
        this.zzf = attributionPosition;
        this.zzh = zzot.zza(context, i10);
        this.zzi = zzanc.UNDEFINED;
    }

    private final void zzg(int i10) {
        zzamt zzamtVarZza = zzand.zza();
        zzamtVarZza.zzi(i10);
        zzamtVarZza.zza(this.zza);
        zzamtVarZza.zzb(this.zzb);
        zzamtVarZza.zzc(this.zzi);
        zzamtVarZza.zzd(this.zzc);
        zzamtVarZza.zze(this.zzd);
        zzamtVarZza.zzf(this.zze);
        zzamtVarZza.zzg(this.zzf);
        zzamtVarZza.zzh(this.zzh);
        zzbdm zzbdmVarZzG = zzamtVarZza.zzG();
        Intrinsics.o(zzbdmVarZzG, "build(...)");
        zzand zzandVar = (zzand) zzbdmVarZzG;
        zzpq zzpqVar = this.zzg;
        if (zzpqVar != null) {
            zzpqVar.zzc(zzandVar);
        }
    }

    public final void zza(@m zzpq zzpqVar) {
        this.zzg = zzpqVar;
    }

    public final void zzb(@l zzanc zzancVar) {
        Intrinsics.p(zzancVar, "<set-?>");
        this.zzi = zzancVar;
    }

    public final void zzc() {
        zzg(2);
    }

    public final void zzd() {
        zzg(3);
    }

    public final void zze() {
        zzg(4);
    }

    public final void zzf() {
        zzg(5);
    }
}