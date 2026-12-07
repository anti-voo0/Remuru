package androidx.core.app.unusedapprestrictions;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.c1;
import kotlin.text.Typography;
import org.apache.commons.io.j;

/* JADX INFO: compiled from: IUnusedAppRestrictionsBackportCallback.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
public interface a extends IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f42354b = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportCallback".replace(Typography.f108788c, j.f116242a);

    /* JADX INFO: renamed from: androidx.core.app.unusedapprestrictions.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IUnusedAppRestrictionsBackportCallback.java */
    public static class C0329a implements a {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.core.app.unusedapprestrictions.a
        public void u(boolean z10, boolean z11) throws RemoteException {
        }
    }

    /* JADX INFO: compiled from: IUnusedAppRestrictionsBackportCallback.java */
    public static abstract class b extends Binder implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f42355a = 1;

        /* JADX INFO: renamed from: androidx.core.app.unusedapprestrictions.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IUnusedAppRestrictionsBackportCallback.java */
        private static class C0330a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f42356a;

            C0330a(IBinder iBinder) {
                this.f42356a = iBinder;
            }

            public String F() {
                return a.f42354b;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f42356a;
            }

            @Override // androidx.core.app.unusedapprestrictions.a
            public void u(boolean z10, boolean z11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f42354b);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    this.f42356a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a.f42354b);
        }

        public static a F(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a.f42354b);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0330a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = a.f42354b;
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
            u(parcel.readInt() != 0, parcel.readInt() != 0);
            return true;
        }
    }

    void u(boolean z10, boolean z11) throws RemoteException;
}