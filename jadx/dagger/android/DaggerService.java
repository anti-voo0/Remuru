package dagger.android;

import android.app.Service;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DaggerService extends Service {
    @Override // android.app.Service
    public void onCreate() {
        a.d(this);
        super.onCreate();
    }
}