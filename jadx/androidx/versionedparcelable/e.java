package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.c1;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: VersionedParcelParcel.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
class e extends VersionedParcel {
    private static final boolean B = false;
    private static final String C = "VersionedParcelParcel";
    private int A;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final SparseIntArray f63914t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Parcel f63915u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f63916v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f63917w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f63918x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f63919y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f63920z;

    e(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void C0(double d10) {
        this.f63915u.writeDouble(d10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean F(int i10) {
        while (this.f63920z < this.f63917w) {
            int i11 = this.A;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f63915u.setDataPosition(this.f63920z);
            int i12 = this.f63915u.readInt();
            this.A = this.f63915u.readInt();
            this.f63920z += i12;
        }
        return this.A == i10;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public float G() {
        return this.f63915u.readFloat();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void H0(float f10) {
        this.f63915u.writeFloat(f10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int L() {
        return this.f63915u.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void L0(int i10) {
        this.f63915u.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public long Q() {
        return this.f63915u.readLong();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void Q0(long j10) {
        this.f63915u.writeLong(j10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T V() {
        return (T) this.f63915u.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void W0(Parcelable parcelable) {
        this.f63915u.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        int i10 = this.f63919y;
        if (i10 >= 0) {
            int i11 = this.f63914t.get(i10);
            int iDataPosition = this.f63915u.dataPosition();
            this.f63915u.setDataPosition(i11);
            this.f63915u.writeInt(iDataPosition - i11);
            this.f63915u.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel c() {
        Parcel parcel = this.f63915u;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f63920z;
        if (i10 == this.f63916v) {
            i10 = this.f63917w;
        }
        return new e(parcel, iDataPosition, i10, android.support.v4.media.c.a(new StringBuilder(), this.f63918x, "  "), this.f63909a, this.f63910b, this.f63911c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String c0() {
        return this.f63915u.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public IBinder e0() {
        return this.f63915u.readStrongBinder();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void e1(String str) {
        this.f63915u.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void g1(IBinder iBinder) {
        this.f63915u.writeStrongBinder(iBinder);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void i0(int i10) {
        a();
        this.f63919y = i10;
        this.f63914t.put(i10, this.f63915u.dataPosition());
        L0(0);
        L0(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void i1(IInterface iInterface) {
        this.f63915u.writeStrongInterface(iInterface);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean l() {
        return this.f63915u.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void m0(boolean z10) {
        this.f63915u.writeInt(z10 ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public Bundle p() {
        return this.f63915u.readBundle(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void q0(Bundle bundle) {
        this.f63915u.writeBundle(bundle);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] s() {
        int i10 = this.f63915u.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f63915u.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void t0(byte[] bArr) {
        if (bArr == null) {
            this.f63915u.writeInt(-1);
        } else {
            this.f63915u.writeInt(bArr.length);
            this.f63915u.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence v() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f63915u);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void v0(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            this.f63915u.writeInt(-1);
        } else {
            this.f63915u.writeInt(bArr.length);
            this.f63915u.writeByteArray(bArr, i10, i11);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public double y() {
        return this.f63915u.readDouble();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void y0(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f63915u, 0);
    }

    private e(Parcel parcel, int i10, int i11, String str, androidx.collection.a<String, Method> aVar, androidx.collection.a<String, Method> aVar2, androidx.collection.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f63914t = new SparseIntArray();
        this.f63919y = -1;
        this.A = -1;
        this.f63915u = parcel;
        this.f63916v = i10;
        this.f63917w = i11;
        this.f63920z = i10;
        this.f63918x = str;
    }
}