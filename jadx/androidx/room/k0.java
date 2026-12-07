package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.c1;
import androidx.room.j0;
import kotlin.text.Typography;

/* JADX INFO: compiled from: IMultiInstanceInvalidationService.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
public interface k0 extends IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f62397e = "androidx$room$IMultiInstanceInvalidationService".replace(Typography.f108788c, org.apache.commons.io.j.f116242a);

    /* JADX INFO: compiled from: IMultiInstanceInvalidationService.java */
    public static class a implements k0 {
        @Override // androidx.room.k0
        public void E(j0 j0Var, int i10) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.room.k0
        public void v(int i10, String[] strArr) throws RemoteException {
        }

        @Override // androidx.room.k0
        public int w(j0 j0Var, String str) throws RemoteException {
            return 0;
        }
    }

    /* JADX INFO: compiled from: IMultiInstanceInvalidationService.java */
    public static abstract class b extends Binder implements k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f62398a = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f62399j = 2;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final int f62400k = 3;

        /* JADX INFO: compiled from: IMultiInstanceInvalidationService.java */
        private static class a implements k0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f62401a;

            a(IBinder iBinder) {
                this.f62401a = iBinder;
            }

            @Override // androidx.room.k0
            public void E(j0 j0Var, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(k0.f62397e);
                    parcelObtain.writeStrongInterface(j0Var);
                    parcelObtain.writeInt(i10);
                    this.f62401a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String F() {
                return k0.f62397e;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f62401a;
            }

            @Override // androidx.room.k0
            public void v(int i10, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(k0.f62397e);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStringArray(strArr);
                    this.f62401a.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.k0
            public int w(j0 j0Var, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(k0.f62397e);
                    parcelObtain.writeStrongInterface(j0Var);
                    parcelObtain.writeString(str);
                    this.f62401a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, k0.f62397e);
        }

        public static k0 F(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(k0.f62397e);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof k0)) ? new a(iBinder) : (k0) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = k0.f62397e;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 == 1) {
                int iW = w(j0.b.F(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iW);
            } else if (i10 == 2) {
                E(j0.b.F(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                v(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }
    }

    void E(j0 j0Var, int i10) throws RemoteException;

    void v(int i10, String[] strArr) throws RemoteException;

    int w(j0 j0Var, String str) throws RemoteException;
}