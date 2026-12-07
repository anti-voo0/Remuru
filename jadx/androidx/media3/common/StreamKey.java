package androidx.media3.common;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f47561d = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f47562e = Integer.toString(1, 36);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f47563f = Integer.toString(2, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47566c;

    class a implements Parcelable.Creator<StreamKey> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int i10) {
            return new StreamKey[i10];
        }
    }

    public StreamKey(int i10, int i11) {
        this(0, i10, i11);
    }

    public static StreamKey b(Bundle bundle) {
        return new StreamKey(bundle.getInt(f47561d, 0), bundle.getInt(f47562e, 0), bundle.getInt(f47563f, 0));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i10 = this.f47564a - streamKey.f47564a;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f47565b - streamKey.f47565b;
        return i11 == 0 ? this.f47566c - streamKey.f47566c : i11;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        int i10 = this.f47564a;
        if (i10 != 0) {
            bundle.putInt(f47561d, i10);
        }
        int i11 = this.f47565b;
        if (i11 != 0) {
            bundle.putInt(f47562e, i11);
        }
        int i12 = this.f47566c;
        if (i12 != 0) {
            bundle.putInt(f47563f, i12);
        }
        return bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StreamKey.class == obj.getClass()) {
            StreamKey streamKey = (StreamKey) obj;
            if (this.f47564a == streamKey.f47564a && this.f47565b == streamKey.f47565b && this.f47566c == streamKey.f47566c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f47564a * 31) + this.f47565b) * 31) + this.f47566c;
    }

    public String toString() {
        return this.f47564a + "." + this.f47565b + "." + this.f47566c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f47564a);
        parcel.writeInt(this.f47565b);
        parcel.writeInt(this.f47566c);
    }

    public StreamKey(int i10, int i11, int i12) {
        this.f47564a = i10;
        this.f47565b = i11;
        this.f47566c = i12;
    }

    StreamKey(Parcel parcel) {
        this.f47564a = parcel.readInt();
        this.f47565b = parcel.readInt();
        this.f47566c = parcel.readInt();
    }
}