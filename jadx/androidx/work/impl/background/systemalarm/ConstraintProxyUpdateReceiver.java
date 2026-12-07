package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.work.d0;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.impl.c1;
import androidx.work.impl.utils.f0;

/* JADX INFO: loaded from: classes3.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f65094b = "androidx.work.impl.background.systemalarm.UpdateProxies";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f65095c = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f65096d = "KEY_BATTERY_CHARGING_PROXY_ENABLED";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f65097e = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f65098f = "KEY_NETWORK_STATE_PROXY_ENABLED";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f65093a = d0.i("ConstrntProxyUpdtRecvr");

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f65099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f65100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f65101c;

        a(final Intent val$intent, final Context val$context, final BroadcastReceiver.PendingResult val$pendingResult) {
            this.f65099a = val$intent;
            this.f65100b = val$context;
            this.f65101c = val$pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f65099a.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f65099a.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f65099a.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f65099a.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                d0 d0VarE = d0.e();
                String str = ConstraintProxyUpdateReceiver.f65093a;
                d0VarE.getClass();
                f0.e(this.f65100b, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                f0.e(this.f65100b, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                f0.e(this.f65100b, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                f0.e(this.f65100b, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f65101c.finish();
            }
        }
    }

    @o0
    public static Intent a(@o0 Context context, boolean batteryNotLowProxyEnabled, boolean batteryChargingProxyEnabled, boolean storageNotLowProxyEnabled, boolean networkStateProxyEnabled) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", batteryNotLowProxyEnabled).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", batteryChargingProxyEnabled).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", storageNotLowProxyEnabled).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", networkStateProxyEnabled);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@o0 final Context context, @q0 final Intent intent) {
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(intent != null ? intent.getAction() : null)) {
            c1.O(context).X().b(new a(intent, context, goAsync()));
        } else {
            d0.e().getClass();
        }
    }
}