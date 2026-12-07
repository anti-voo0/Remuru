package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.d0;
import androidx.work.impl.c1;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f65103a = d0.i("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        d0 d0VarE = d0.e();
        Objects.toString(intent);
        d0VarE.getClass();
        try {
            c1.O(context).b0(goAsync());
        } catch (IllegalStateException unused) {
            d0.e().getClass();
        }
    }
}