package androidx.core.app.unusedapprestrictions;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.c1;
import androidx.core.app.unusedapprestrictions.a;
import kotlin.text.Typography;
import org.apache.commons.io.j;

/* JADX INFO: compiled from: IUnusedAppRestrictionsBackportService.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
public interface b extends IInterface {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f42357c = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportService".replace(Typography.f108788c, j.f116242a);

    /* JADX INFO: compiled from: IUnusedAppRestrictionsBackportService.java */
    public static class a implements b {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.core.app.unusedapprestrictions.b
        public void x(androidx.core.app.unusedapprestrictions.a aVar) throws RemoteException {
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.unusedapprestrictions.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IUnusedAppRestrictionsBackportService.java */
    public static abstract class AbstractBinderC0331b extends Binder implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f42358a = 1;

        /* JADX INFO: renamed from: androidx.core.app.unusedapprestrictions.b$b$a */
        /* JADX INFO: compiled from: IUnusedAppRestrictionsBackportService.java */
        private static class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f42359a;

            a(IBinder iBinder) {
                this.f42359a = iBinder;
            }

            public String F() {
                return b.f42357c;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f42359a;
            }

            @Override // androidx.core.app.unusedapprestrictions.b
            public void x(androidx.core.app.unusedapprestrictions.a aVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f42357c);
                    parcelObtain.writeStrongInterface(aVar);
                    this.f42359a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0331b() {
            attachInterface(this, b.f42357c);
        }

        public static b F(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(b.f42357c);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = b.f42357c;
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
            x(a.b.F(parcel.readStrongBinder()));
            return true;
        }
    }

    void x(androidx.core.app.unusedapprestrictions.a aVar) throws RemoteException;
}