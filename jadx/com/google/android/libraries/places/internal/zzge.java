package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.android.volley.VolleyError;
import com.android.volley.l;
import com.android.volley.o;
import com.android.volley.q;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzge {
    private final o zza;

    zzge(o oVar) {
        this.zza = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zzd(TaskCompletionSource taskCompletionSource, VolleyError volleyError) {
        ApiException apiExceptionZza;
        try {
            l lVar = volleyError.f72485a;
            if (lVar != null) {
                int i10 = lVar.f72573a;
                apiExceptionZza = i10 != 400 ? i10 != 403 ? zzfs.zza(volleyError) : new ApiException(new Status(9011, "The provided API key is invalid.")) : new ApiException(new Status(9012, "The provided parameters are invalid (did you include a max width or height?)."));
            }
            taskCompletionSource.trySetException(apiExceptionZza);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zze(zzki zzkiVar, TaskCompletionSource taskCompletionSource, Bitmap bitmap) {
        try {
            zzkiVar.zzb(bitmap);
            taskCompletionSource.trySetResult(zzkiVar.zza());
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    public final Task zzb(zzgg zzggVar, final zzki zzkiVar) {
        String strZzd = zzggVar.zzd();
        Map mapZzc = zzggVar.zzc();
        CancellationToken cancellationTokenZzb = zzggVar.zzb();
        final TaskCompletionSource taskCompletionSource = cancellationTokenZzb != null ? new TaskCompletionSource(cancellationTokenZzb) : new TaskCompletionSource();
        final zzga zzgaVar = new zzga(this, strZzd, new q.b() { // from class: com.google.android.libraries.places.internal.zzgc
            @Override // com.android.volley.q.b
            public final /* synthetic */ void onResponse(Object obj) {
                zzge.zze(zzkiVar, taskCompletionSource, (Bitmap) obj);
            }
        }, 0, 0, ImageView.ScaleType.CENTER, Bitmap.Config.ARGB_8888, new q.a() { // from class: com.google.android.libraries.places.internal.zzgb
            @Override // com.android.volley.q.a
            public final /* synthetic */ void onErrorResponse(VolleyError volleyError) {
                zzge.zzd(taskCompletionSource, volleyError);
            }
        }, mapZzc);
        if (cancellationTokenZzb != null) {
            cancellationTokenZzb.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzgd
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    zzgaVar.cancel();
                }
            });
        }
        this.zza.a(zzgaVar);
        return taskCompletionSource.getTask();
    }
}