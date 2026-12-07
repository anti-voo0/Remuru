package com.google.android.libraries.places.internal;

import com.android.volley.VolleyError;
import com.android.volley.o;
import com.android.volley.q;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfy {
    private final o zza;
    private final zzky zzb;

    zzfy(o oVar, zzky zzkyVar) {
        this.zza = oVar;
        this.zzb = zzkyVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zzd(TaskCompletionSource taskCompletionSource, VolleyError volleyError) {
        try {
            taskCompletionSource.trySetException(zzfs.zza(volleyError));
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzb(Class cls, TaskCompletionSource taskCompletionSource, JSONObject jSONObject) {
        try {
            try {
                taskCompletionSource.trySetResult((zzgh) this.zzb.zza(jSONObject.toString(), cls));
            } catch (zzgi e10) {
                taskCompletionSource.trySetException(new ApiException(new Status(8, e10.getMessage())));
            }
        } catch (Error | RuntimeException e11) {
            zzmx.zzb(e11);
            throw e11;
        }
    }

    public final Task zza(zzgg zzggVar, final Class cls) {
        String strZzd = zzggVar.zzd();
        Map mapZzc = zzggVar.zzc();
        CancellationToken cancellationTokenZzb = zzggVar.zzb();
        final TaskCompletionSource taskCompletionSource = cancellationTokenZzb != null ? new TaskCompletionSource(cancellationTokenZzb) : new TaskCompletionSource();
        final zzfu zzfuVar = new zzfu(this, 0, strZzd, null, new q.b() { // from class: com.google.android.libraries.places.internal.zzfw
            @Override // com.android.volley.q.b
            public final /* synthetic */ void onResponse(Object obj) {
                this.zza.zzb(cls, taskCompletionSource, (JSONObject) obj);
            }
        }, new q.a() { // from class: com.google.android.libraries.places.internal.zzfv
            @Override // com.android.volley.q.a
            public final /* synthetic */ void onErrorResponse(VolleyError volleyError) {
                zzfy.zzd(taskCompletionSource, volleyError);
            }
        }, mapZzc);
        if (cancellationTokenZzb != null) {
            cancellationTokenZzb.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzfx
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    zzfuVar.cancel();
                }
            });
        }
        this.zza.a(zzfuVar);
        return taskCompletionSource.getTask();
    }
}