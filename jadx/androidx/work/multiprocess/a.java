package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.c1;
import androidx.work.multiprocess.c;
import kotlin.text.Typography;
import org.apache.commons.io.j;

/* JADX INFO: compiled from: IListenableWorkerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public interface a extends IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f65931f = "androidx$work$multiprocess$IListenableWorkerImpl".replace(Typography.f108788c, j.f116242a);

    /* JADX INFO: renamed from: androidx.work.multiprocess.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IListenableWorkerImpl.java */
    public static class C0667a implements a {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.work.multiprocess.a
        public void d(byte[] request, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.a
        public void l(byte[] request, c callback) throws RemoteException {
        }
    }

    /* JADX INFO: compiled from: IListenableWorkerImpl.java */
    public static abstract class b extends Binder implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f65932a = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f65933j = 2;

        /* JADX INFO: renamed from: androidx.work.multiprocess.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IListenableWorkerImpl.java */
        private static class C0668a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f65934a;

            C0668a(IBinder remote) {
                this.f65934a = remote;
            }

            public String F() {
                return a.f65931f;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f65934a;
            }

            @Override // androidx.work.multiprocess.a
            public void d(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f65931f);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65934a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.work.multiprocess.a
            public void l(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f65931f);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65934a.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a.f65931f);
        }

        public static a F(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(a.f65931f);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0668a(obj) : (a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            String str = a.f65931f;
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(str);
            }
            if (code == 1598968902) {
                reply.writeString(str);
                return true;
            }
            if (code == 1) {
                d(data.createByteArray(), c.b.F(data.readStrongBinder()));
            } else {
                if (code != 2) {
                    return super.onTransact(code, data, reply, flags);
                }
                l(data.createByteArray(), c.b.F(data.readStrongBinder()));
            }
            return true;
        }
    }

    void d(byte[] request, c callback) throws RemoteException;

    void l(byte[] request, c callback) throws RemoteException;
}