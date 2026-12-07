package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.c1;
import kotlin.text.Typography;

/* JADX INFO: compiled from: IMultiInstanceInvalidationCallback.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
public interface j0 extends IInterface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f62376d = "androidx$room$IMultiInstanceInvalidationCallback".replace(Typography.f108788c, org.apache.commons.io.j.f116242a);

    /* JADX INFO: compiled from: IMultiInstanceInvalidationCallback.java */
    public static class a implements j0 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.room.j0
        public void c(String[] strArr) throws RemoteException {
        }
    }

    /* JADX INFO: compiled from: IMultiInstanceInvalidationCallback.java */
    public static abstract class b extends Binder implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f62377a = 1;

        /* JADX INFO: compiled from: IMultiInstanceInvalidationCallback.java */
        private static class a implements j0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f62378a;

            a(IBinder iBinder) {
                this.f62378a = iBinder;
            }

            public String F() {
                return j0.f62376d;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f62378a;
            }

            @Override // androidx.room.j0
            public void c(String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(j0.f62376d);
                    parcelObtain.writeStringArray(strArr);
                    this.f62378a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, j0.f62376d);
        }

        public static j0 F(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(j0.f62376d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof j0)) ? new a(iBinder) : (j0) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = j0.f62376d;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            c(parcel.createStringArray());
            return true;
        }
    }

    void c(String[] strArr) throws RemoteException;
}