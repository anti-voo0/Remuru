package androidx.media3.common;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: BundleListRetriever.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class o extends Binder {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f48470j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f48471k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f48472l = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k6<Bundle> f48473a;

    public o(List<Bundle> list) {
        this.f48473a = k6.z(list);
    }

    public static k6<Bundle> a(IBinder iBinder) {
        return iBinder instanceof o ? ((o) iBinder).f48473a : b(iBinder);
    }

    @androidx.annotation.m1
    static k6<Bundle> b(IBinder iBinder) {
        int i10;
        k6.a aVarS = k6.s();
        int i11 = 0;
        int i12 = 1;
        while (i12 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i11);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i10 = parcelObtain2.readInt();
                        if (i10 == 1) {
                            Bundle bundle = parcelObtain2.readBundle();
                            bundle.getClass();
                            aVarS.j(bundle);
                            i11++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i12 = i10;
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return aVarS.e();
    }

    @Override // android.os.Binder
    protected boolean onTransact(int i10, Parcel parcel, @androidx.annotation.q0 Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.f48473a.size();
        int i12 = parcel.readInt();
        while (i12 < size && parcel2.dataSize() < z.f49283r) {
            parcel2.writeInt(1);
            parcel2.writeBundle(this.f48473a.get(i12));
            i12++;
        }
        parcel2.writeInt(i12 < size ? 2 : 0);
        return true;
    }
}