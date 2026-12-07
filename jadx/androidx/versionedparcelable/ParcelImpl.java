package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.c1;

/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f63892a;

    static class a implements Parcelable.Creator<ParcelImpl> {
        a() {
        }

        public ParcelImpl a(Parcel parcel) {
            return new ParcelImpl(parcel);
        }

        public ParcelImpl[] b(int i10) {
            return new ParcelImpl[i10];
        }

        @Override // android.os.Parcelable.Creator
        public ParcelImpl createFromParcel(Parcel parcel) {
            return new ParcelImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ParcelImpl[] newArray(int i10) {
            return new ParcelImpl[i10];
        }
    }

    public ParcelImpl(g gVar) {
        this.f63892a = gVar;
    }

    public <T extends g> T a() {
        return (T) this.f63892a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        new e(parcel).l1(this.f63892a);
    }

    protected ParcelImpl(Parcel parcel) {
        this.f63892a = new e(parcel).g0();
    }
}