package androidx.media3.exoplayer.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f52833b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f52834c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f52835d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f52836e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f52837f = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f52838a;

    class a implements Parcelable.Creator<Requirements> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Requirements[] newArray(int i10) {
            return new Requirements[i10];
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public Requirements(int i10) {
        this.f52838a = (i10 & 2) != 0 ? i10 | 1 : i10;
    }

    private int c(Context context) {
        if (!k()) {
            return 0;
        }
        Object systemService = context.getSystemService("connectivity");
        systemService.getClass();
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo != null && activeNetworkInfo.isConnected() && j(connectivityManager)) ? (n() && connectivityManager.isActiveNetworkMetered()) ? 2 : 0 : this.f52838a & 3;
    }

    private boolean g(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    private boolean h(Context context) {
        Object systemService = context.getSystemService("power");
        systemService.getClass();
        return ((PowerManager) systemService).isDeviceIdleMode();
    }

    private static boolean j(ConnectivityManager connectivityManager) {
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException unused) {
            return true;
        }
    }

    private boolean l(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    public boolean a(Context context) {
        return d(context) == 0;
    }

    public Requirements b(int i10) {
        int i11 = this.f52838a;
        int i12 = i10 & i11;
        return i12 == i11 ? this : new Requirements(i12);
    }

    public int d(Context context) {
        int iC = c(context);
        if (f() && !g(context)) {
            iC |= 8;
        }
        if (i() && !h(context)) {
            iC |= 4;
        }
        return (!m() || l(context)) ? iC : iC | 16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f52838a;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Requirements.class == obj.getClass() && this.f52838a == ((Requirements) obj).f52838a;
    }

    public boolean f() {
        return (this.f52838a & 8) != 0;
    }

    public int hashCode() {
        return this.f52838a;
    }

    public boolean i() {
        return (this.f52838a & 4) != 0;
    }

    public boolean k() {
        return (this.f52838a & 1) != 0;
    }

    public boolean m() {
        return (this.f52838a & 16) != 0;
    }

    public boolean n() {
        return (this.f52838a & 2) != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f52838a);
    }
}