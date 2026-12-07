package androidx.core.location;

import android.location.LocationManager;
import androidx.core.location.j;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocationManager f43121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j.C0345j f43122b;

    public /* synthetic */ i(LocationManager locationManager, j.C0345j c0345j) {
        this.f43121a = locationManager;
        this.f43122b = c0345j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Boolean.valueOf(this.f43121a.addGpsStatusListener(this.f43122b));
    }
}