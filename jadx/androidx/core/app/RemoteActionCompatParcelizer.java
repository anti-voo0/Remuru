package androidx.core.app;

import android.app.PendingIntent;
import androidx.annotation.c1;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f42097a = (IconCompat) versionedParcel.h0(remoteActionCompat.f42097a, 1);
        remoteActionCompat.f42098b = versionedParcel.w(remoteActionCompat.f42098b, 2);
        remoteActionCompat.f42099c = versionedParcel.w(remoteActionCompat.f42099c, 3);
        remoteActionCompat.f42100d = (PendingIntent) versionedParcel.W(remoteActionCompat.f42100d, 4);
        remoteActionCompat.f42101e = versionedParcel.m(remoteActionCompat.f42101e, 5);
        remoteActionCompat.f42102f = versionedParcel.m(remoteActionCompat.f42102f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.j0(false, false);
        versionedParcel.m1(remoteActionCompat.f42097a, 1);
        versionedParcel.z0(remoteActionCompat.f42098b, 2);
        versionedParcel.z0(remoteActionCompat.f42099c, 3);
        versionedParcel.X0(remoteActionCompat.f42100d, 4);
        versionedParcel.n0(remoteActionCompat.f42101e, 5);
        versionedParcel.n0(remoteActionCompat.f42102f, 6);
    }
}