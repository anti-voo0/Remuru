package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.c1;
import kotlin.text.Typography;
import org.apache.commons.io.j;

/* JADX INFO: compiled from: IWorkManagerImplCallback.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public interface c extends IInterface {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f65947h = "androidx$work$multiprocess$IWorkManagerImplCallback".replace(Typography.f108788c, j.f116242a);

    /* JADX INFO: compiled from: IWorkManagerImplCallback.java */
    public static class a implements c {
        @Override // androidx.work.multiprocess.c
        public void A(String error) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.work.multiprocess.c
        public void m(byte[] response) throws RemoteException {
        }
    }

    /* JADX INFO: compiled from: IWorkManagerImplCallback.java */
    public static abstract class b extends Binder implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f65948a = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f65949j = 2;

        /* JADX INFO: compiled from: IWorkManagerImplCallback.java */
        private static class a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f65950a;

            a(IBinder remote) {
                this.f65950a = remote;
            }

            @Override // androidx.work.multiprocess.c
            public void A(String error) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(c.f65947h);
                    parcelObtain.writeString(error);
                    this.f65950a.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String F() {
                return c.f65947h;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f65950a;
            }

            @Override // androidx.work.multiprocess.c
            public void m(byte[] response) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(c.f65947h);
                    parcelObtain.writeByteArray(response);
                    this.f65950a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, c.f65947h);
        }

        public static c F(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(c.f65947h);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) ? new a(obj) : (c) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            String str = c.f65947h;
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(str);
            }
            if (code == 1598968902) {
                reply.writeString(str);
                return true;
            }
            if (code == 1) {
                m(data.createByteArray());
            } else {
                if (code != 2) {
                    return super.onTransact(code, data, reply, flags);
                }
                A(data.readString());
            }
            return true;
        }
    }

    void A(String error) throws RemoteException;

    void m(byte[] response) throws RemoteException;
}