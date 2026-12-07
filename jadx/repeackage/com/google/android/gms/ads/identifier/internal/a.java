package repeackage.com.google.android.gms.ads.identifier.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: IAdvertisingIdService.java */
/* JADX INFO: loaded from: classes8.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: repeackage.com.google.android.gms.ads.identifier.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IAdvertisingIdService.java */
    public static class C1305a implements a {
        @Override // repeackage.com.google.android.gms.ads.identifier.internal.a
        public boolean a(boolean boo) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // repeackage.com.google.android.gms.ads.identifier.internal.a
        public String getId() throws RemoteException {
            return null;
        }
    }

    /* JADX INFO: compiled from: IAdvertisingIdService.java */
    public static abstract class b extends Binder implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f118289a = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f118290j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final int f118291k = 2;

        /* JADX INFO: renamed from: repeackage.com.google.android.gms.ads.identifier.internal.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IAdvertisingIdService.java */
        private static class C1306a implements a {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public static a f118292j;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f118293a;

            C1306a(IBinder remote) {
                this.f118293a = remote;
            }

            public String F() {
                return "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
            }

            @Override // repeackage.com.google.android.gms.ads.identifier.internal.a
            public boolean a(boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    if (!this.f118293a.transact(2, parcelObtain, parcelObtain2, 0) && b.G() != null) {
                        return f118292j.a(z10);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f118293a;
            }

            @Override // repeackage.com.google.android.gms.ads.identifier.internal.a
            public String getId() throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    if (this.f118293a.transact(1, parcelObtain, parcelObtain2, 0) || b.G() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = f118292j.getId();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        }

        public static a F(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C1306a(obj) : (a) iInterfaceQueryLocalInterface;
        }

        public static a G() {
            return C1306a.f118292j;
        }

        public static boolean H(a impl) {
            if (C1306a.f118292j != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            C1306a.f118292j = impl;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                parcel.enforceInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                String id2 = getId();
                parcel2.writeNoException();
                parcel2.writeString(id2);
                return true;
            }
            if (i10 != 2) {
                if (i10 != 1598968902) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeString("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                return true;
            }
            parcel.enforceInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            boolean zA = a(parcel.readInt() != 0);
            parcel2.writeNoException();
            parcel2.writeInt(zA ? 1 : 0);
            return true;
        }
    }

    boolean a(boolean boo) throws RemoteException;

    String getId() throws RemoteException;
}