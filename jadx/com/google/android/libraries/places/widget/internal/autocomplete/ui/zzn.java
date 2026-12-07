package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.h1;
import androidx.annotation.q0;
import androidx.recyclerview.widget.u;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.internal.zzmx;
import com.google.android.libraries.places.internal.zznm;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzn extends u {
    private final zzp zza;
    private int zzb;
    private boolean zzc;
    private final zznm zzd;

    @h1
    private final int zze;

    public zzn(zzp zzpVar, zznm zznmVar, @h1 int i10) {
        super(new zzm(null));
        this.zzc = true;
        this.zza = zzpVar;
        this.zzd = zznmVar;
        this.zze = i10;
    }

    @Override // androidx.recyclerview.widget.u
    public final void submitList(@q0 List list) {
        try {
            int size = 0;
            this.zzc = (this.zzb != 0 || list == null || list.isEmpty()) ? false : true;
            if (list != null) {
                size = list.size();
            }
            this.zzb = size;
            super.submitList(list);
        } catch (Error e10) {
            e = e10;
            zzmx.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzmx.zzb(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzq onCreateViewHolder(ViewGroup viewGroup, int i10) {
        try {
            return new zzq(this.zza, LayoutInflater.from(viewGroup.getContext()).cloneInContext(new ContextThemeWrapper(viewGroup.getContext(), this.zze)).inflate(R.layout.autocomplete_prediction_item, viewGroup, false), this.zzd);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(zzq zzqVar, int i10) {
        try {
            zzqVar.zza((AutocompletePrediction) getItem(i10), this.zzc);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }
}