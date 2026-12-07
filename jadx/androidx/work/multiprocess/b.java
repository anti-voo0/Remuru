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

/* JADX INFO: compiled from: IWorkManagerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public interface b extends IInterface {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f65935g = "androidx$work$multiprocess$IWorkManagerImpl".replace(Typography.f108788c, j.f116242a);

    /* JADX INFO: compiled from: IWorkManagerImpl.java */
    public static class a implements b {
        @Override // androidx.work.multiprocess.b
        public void B(byte[] request, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void C(byte[] request, c callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.work.multiprocess.b
        public void b(String name, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void f(String name, byte[] request, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void g(byte[] request, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void h(byte[] request, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void n(String tag, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void o(byte[] request, c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void p(c callback) throws RemoteException {
        }

        @Override // androidx.work.multiprocess.b
        public void s(String id2, c callback) throws RemoteException {
        }
    }

    /* JADX INFO: renamed from: androidx.work.multiprocess.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IWorkManagerImpl.java */
    public static abstract class AbstractBinderC0669b extends Binder implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f65936a = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f65937j = 2;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final int f65938k = 3;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f65939l = 4;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f65940m = 5;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final int f65941n = 6;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final int f65942o = 7;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final int f65943p = 8;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final int f65944q = 9;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final int f65945r = 10;

        /* JADX INFO: renamed from: androidx.work.multiprocess.b$b$a */
        /* JADX INFO: compiled from: IWorkManagerImpl.java */
        private static class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f65946a;

            a(IBinder remote) {
                this.f65946a = remote;
            }

            @Override // androidx.work.multiprocess.b
            public void B(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f65935g);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65946a.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.work.multiprocess.b
            public void C(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f65935g);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65946a.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String F() {
                return b.f65935g;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f65946a;
            }

            @Override // androidx.work.multiprocess.b
            public void b(String name, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f65935g);
                    parcelObtain.writeString(name);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65946a.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.work.multiprocess.b
            public void f(String name, byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f65935g);
                    parcelObtain.writeString(name);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65946a.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.work.multiprocess.b
            public void g(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f65935g);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65946a.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.work.multiprocess.b
            public void h(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f65935g);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65946a.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.work.multiprocess.b
            public void n(String tag, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f65935g);
                    parcelObtain.writeString(tag);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65946a.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.work.multiprocess.b
            public void o(byte[] request, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f65935g);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65946a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.work.multiprocess.b
            public void p(c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f65935g);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65946a.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.work.multiprocess.b
            public void s(String id2, c callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f65935g);
                    parcelObtain.writeString(id2);
                    parcelObtain.writeStrongInterface(callback);
                    this.f65946a.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0669b() {
            attachInterface(this, b.f65935g);
        }

        public static b F(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(b.f65935g);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new a(obj) : (b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            String str = b.f65935g;
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(str);
            }
            if (code == 1598968902) {
                reply.writeString(str);
                return true;
            }
            switch (code) {
                case 1:
                    o(data.createByteArray(), c.b.F(data.readStrongBinder()));
                    return true;
                case 2:
                    f(data.readString(), data.createByteArray(), c.b.F(data.readStrongBinder()));
                    return true;
                case 3:
                    h(data.createByteArray(), c.b.F(data.readStrongBinder()));
                    return true;
                case 4:
                    s(data.readString(), c.b.F(data.readStrongBinder()));
                    return true;
                case 5:
                    n(data.readString(), c.b.F(data.readStrongBinder()));
                    return true;
                case 6:
                    b(data.readString(), c.b.F(data.readStrongBinder()));
                    return true;
                case 7:
                    p(c.b.F(data.readStrongBinder()));
                    return true;
                case 8:
                    B(data.createByteArray(), c.b.F(data.readStrongBinder()));
                    return true;
                case 9:
                    g(data.createByteArray(), c.b.F(data.readStrongBinder()));
                    return true;
                case 10:
                    C(data.createByteArray(), c.b.F(data.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void B(byte[] request, c callback) throws RemoteException;

    void C(byte[] request, c callback) throws RemoteException;

    void b(String name, c callback) throws RemoteException;

    void f(String name, byte[] request, c callback) throws RemoteException;

    void g(byte[] request, c callback) throws RemoteException;

    void h(byte[] request, c callback) throws RemoteException;

    void n(String tag, c callback) throws RemoteException;

    void o(byte[] request, c callback) throws RemoteException;

    void p(c callback) throws RemoteException;

    void s(String id2, c callback) throws RemoteException;
}