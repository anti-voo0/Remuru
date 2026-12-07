package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SchemeData[] f47511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f47512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    public final String f47513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f47514d;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f47515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f47516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f47517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f47518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        public final byte[] f47519e;

        class a implements Parcelable.Creator<SchemeData> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SchemeData[] newArray(int i10) {
                return new SchemeData[i10];
            }
        }

        public SchemeData(UUID uuid, String str, @androidx.annotation.q0 byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean a(SchemeData schemeData) {
            return c() && !schemeData.c() && d(schemeData.f47516b);
        }

        @androidx.annotation.j
        public SchemeData b(@androidx.annotation.q0 byte[] bArr) {
            return new SchemeData(this.f47516b, this.f47517c, this.f47518d, bArr);
        }

        public boolean c() {
            return this.f47519e != null;
        }

        public boolean d(UUID uuid) {
            return z.f49291s2.equals(this.f47516b) || uuid.equals(this.f47516b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return Objects.equals(this.f47517c, schemeData.f47517c) && Objects.equals(this.f47518d, schemeData.f47518d) && Objects.equals(this.f47516b, schemeData.f47516b) && Arrays.equals(this.f47519e, schemeData.f47519e);
        }

        public int hashCode() {
            if (this.f47515a == 0) {
                int iHashCode = this.f47516b.hashCode() * 31;
                String str = this.f47517c;
                this.f47515a = Arrays.hashCode(this.f47519e) + androidx.compose.foundation.text.modifiers.k0.a(this.f47518d, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
            }
            return this.f47515a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f47516b.getMostSignificantBits());
            parcel.writeLong(this.f47516b.getLeastSignificantBits());
            parcel.writeString(this.f47517c);
            parcel.writeString(this.f47518d);
            parcel.writeByteArray(this.f47519e);
        }

        public SchemeData(UUID uuid, @androidx.annotation.q0 String str, String str2, @androidx.annotation.q0 byte[] bArr) {
            uuid.getClass();
            this.f47516b = uuid;
            this.f47517c = str;
            str2.getClass();
            this.f47518d = h1.x(str2);
            this.f47519e = bArr;
        }

        SchemeData(Parcel parcel) {
            this.f47516b = new UUID(parcel.readLong(), parcel.readLong());
            this.f47517c = parcel.readString();
            String string = parcel.readString();
            androidx.media3.common.util.r1.o(string);
            this.f47518d = string;
            this.f47519e = parcel.createByteArray();
        }
    }

    class a implements Parcelable.Creator<DrmInitData> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DrmInitData[] newArray(int i10) {
            return new DrmInitData[i10];
        }
    }

    public DrmInitData(List<SchemeData> list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    private static boolean d(ArrayList<SchemeData> arrayList, int i10, UUID uuid) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (arrayList.get(i11).f47516b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.q0
    public static DrmInitData h(@androidx.annotation.q0 DrmInitData drmInitData, @androidx.annotation.q0 DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f47513c;
            for (SchemeData schemeData : drmInitData.f47511a) {
                if (schemeData.c()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f47513c;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f47511a) {
                if (schemeData2.c() && !d(arrayList, size, schemeData2.f47516b)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = z.f49291s2;
        return uuid.equals(schemeData.f47516b) ? uuid.equals(schemeData2.f47516b) ? 0 : 1 : schemeData.f47516b.compareTo(schemeData2.f47516b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DrmInitData.class == obj.getClass()) {
            DrmInitData drmInitData = (DrmInitData) obj;
            if (Objects.equals(this.f47513c, drmInitData.f47513c) && Arrays.equals(this.f47511a, drmInitData.f47511a)) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.j
    public DrmInitData g(@androidx.annotation.q0 String str) {
        return Objects.equals(this.f47513c, str) ? this : new DrmInitData(str, false, this.f47511a);
    }

    public int hashCode() {
        if (this.f47512b == 0) {
            String str = this.f47513c;
            this.f47512b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f47511a);
        }
        return this.f47512b;
    }

    public SchemeData k(int i10) {
        return this.f47511a[i10];
    }

    public DrmInitData p(DrmInitData drmInitData) {
        String str;
        String str2 = this.f47513c;
        com.google.common.base.j0.g0(str2 == null || (str = drmInitData.f47513c) == null || TextUtils.equals(str2, str));
        String str3 = this.f47513c;
        if (str3 == null) {
            str3 = drmInitData.f47513c;
        }
        return new DrmInitData(str3, true, (SchemeData[]) androidx.media3.common.util.r1.S1(this.f47511a, drmInitData.f47511a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f47513c);
        parcel.writeTypedArray(this.f47511a, 0);
    }

    public DrmInitData(@androidx.annotation.q0 String str, List<SchemeData> list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    public DrmInitData(@androidx.annotation.q0 String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this(null, true, schemeDataArr);
    }

    private DrmInitData(@androidx.annotation.q0 String str, boolean z10, SchemeData... schemeDataArr) {
        this.f47513c = str;
        schemeDataArr = z10 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f47511a = schemeDataArr;
        this.f47514d = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    DrmInitData(Parcel parcel) {
        this.f47513c = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        androidx.media3.common.util.r1.o(schemeDataArr);
        SchemeData[] schemeDataArr2 = schemeDataArr;
        this.f47511a = schemeDataArr2;
        this.f47514d = schemeDataArr2.length;
    }
}