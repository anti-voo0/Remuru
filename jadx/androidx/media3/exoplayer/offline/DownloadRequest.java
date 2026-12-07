package androidx.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.z0;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f52463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final String f52464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<StreamKey> f52465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public final byte[] f52466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    public final String f52467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f52468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    public final ByteRange f52469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    public final TimeRange f52470i;

    public static class UnsupportedRequestException extends IOException {
    }

    class a implements Parcelable.Creator<DownloadRequest> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DownloadRequest[] newArray(int i10) {
            return new DownloadRequest[i10];
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f52475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f52476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private String f52477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private List<StreamKey> f52478d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        private byte[] f52479e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        private String f52480f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        private byte[] f52481g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @q0
        private ByteRange f52482h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @q0
        private TimeRange f52483i = null;

        public b(String str, Uri uri) {
            this.f52475a = str;
            this.f52476b = uri;
        }

        public DownloadRequest a() {
            String str = this.f52475a;
            Uri uri = this.f52476b;
            String str2 = this.f52477c;
            List listI = this.f52478d;
            if (listI == null) {
                listI = k6.I();
            }
            return new DownloadRequest(str, uri, str2, listI, this.f52479e, this.f52480f, this.f52481g, this.f52482h, this.f52483i, null);
        }

        @y5.a
        public b b(long j10, long j11) {
            this.f52482h = new ByteRange(j10, j11);
            return this;
        }

        @y5.a
        public b c(@q0 String str) {
            this.f52480f = str;
            return this;
        }

        @y5.a
        public b d(@q0 byte[] bArr) {
            this.f52481g = bArr;
            return this;
        }

        @y5.a
        public b e(@q0 byte[] bArr) {
            this.f52479e = bArr;
            return this;
        }

        @y5.a
        public b f(@q0 String str) {
            this.f52477c = androidx.media3.common.h1.x(str);
            return this;
        }

        @y5.a
        public b g(@q0 List<StreamKey> list) {
            this.f52478d = list;
            return this;
        }

        @y5.a
        public b h(long j10, long j11) {
            this.f52483i = new TimeRange(j10, j11);
            return this;
        }
    }

    /* synthetic */ DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2, ByteRange byteRange, TimeRange timeRange, a aVar) {
        this(str, uri, str2, list, bArr, str3, bArr2, byteRange, timeRange);
    }

    public DownloadRequest a(String str) {
        return new DownloadRequest(str, this.f52463b, this.f52464c, this.f52465d, this.f52466e, this.f52467f, this.f52468g, this.f52469h, this.f52470i);
    }

    public DownloadRequest b(@q0 byte[] bArr) {
        return new DownloadRequest(this.f52462a, this.f52463b, this.f52464c, this.f52465d, bArr, this.f52467f, this.f52468g, this.f52469h, this.f52470i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    public DownloadRequest c(DownloadRequest downloadRequest) {
        ?? arrayList;
        j0.d(this.f52462a.equals(downloadRequest.f52462a));
        if (this.f52465d.isEmpty() || downloadRequest.f52465d.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList(this.f52465d);
            for (int i10 = 0; i10 < downloadRequest.f52465d.size(); i10++) {
                StreamKey streamKey = downloadRequest.f52465d.get(i10);
                if (!arrayList.contains(streamKey)) {
                    arrayList.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.f52462a, downloadRequest.f52463b, downloadRequest.f52464c, arrayList, downloadRequest.f52466e, downloadRequest.f52467f, downloadRequest.f52468g, downloadRequest.f52469h, downloadRequest.f52470i);
    }

    public z0 d() {
        return e(new z0.c());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public z0 e(z0.c cVar) {
        cVar.E(this.f52462a);
        cVar.M(this.f52463b);
        cVar.l(this.f52467f);
        cVar.G(this.f52464c);
        cVar.I(this.f52465d);
        return cVar.a();
    }

    public boolean equals(@q0 Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f52462a.equals(downloadRequest.f52462a) && this.f52463b.equals(downloadRequest.f52463b) && Objects.equals(this.f52464c, downloadRequest.f52464c) && this.f52465d.equals(downloadRequest.f52465d) && Arrays.equals(this.f52466e, downloadRequest.f52466e) && Objects.equals(this.f52467f, downloadRequest.f52467f) && Arrays.equals(this.f52468g, downloadRequest.f52468g) && Objects.equals(this.f52469h, downloadRequest.f52469h) && Objects.equals(this.f52470i, downloadRequest.f52470i);
    }

    public int hashCode() {
        int iHashCode = (this.f52463b.hashCode() + (this.f52462a.hashCode() * 961)) * 31;
        String str = this.f52464c;
        int iHashCode2 = (Arrays.hashCode(this.f52466e) + ((this.f52465d.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        String str2 = this.f52467f;
        int iHashCode3 = (Arrays.hashCode(this.f52468g) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31;
        ByteRange byteRange = this.f52469h;
        int iHashCode4 = (iHashCode3 + (byteRange != null ? byteRange.hashCode() : 0)) * 31;
        TimeRange timeRange = this.f52470i;
        return iHashCode4 + (timeRange != null ? timeRange.hashCode() : 0);
    }

    public String toString() {
        return this.f52464c + ":" + this.f52462a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f52462a);
        parcel.writeString(this.f52463b.toString());
        parcel.writeString(this.f52464c);
        parcel.writeInt(this.f52465d.size());
        for (int i11 = 0; i11 < this.f52465d.size(); i11++) {
            parcel.writeParcelable(this.f52465d.get(i11), 0);
        }
        parcel.writeByteArray(this.f52466e);
        parcel.writeString(this.f52467f);
        parcel.writeByteArray(this.f52468g);
        parcel.writeParcelable(this.f52469h, 0);
        parcel.writeParcelable(this.f52470i, 0);
    }

    private DownloadRequest(String str, Uri uri, @q0 String str2, List<StreamKey> list, @q0 byte[] bArr, @q0 String str3, @q0 byte[] bArr2, @q0 ByteRange byteRange, @q0 TimeRange timeRange) {
        int iI1 = r1.i1(uri, str2);
        if (iI1 == 0 || iI1 == 2 || iI1 == 1) {
            j0.k(str3 == null, "customCacheKey must be null for type: %s", iI1);
            this.f52469h = null;
            this.f52470i = timeRange;
        } else {
            this.f52469h = byteRange;
            this.f52470i = null;
        }
        this.f52462a = str;
        this.f52463b = uri;
        this.f52464c = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f52465d = Collections.unmodifiableList(arrayList);
        this.f52466e = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f52467f = str3;
        this.f52468g = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : r1.f48988f;
    }

    public static final class TimeRange implements Parcelable {
        public static final Parcelable.Creator<TimeRange> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f52473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f52474b;

        class a implements Parcelable.Creator<TimeRange> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public TimeRange createFromParcel(Parcel parcel) {
                return new TimeRange(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public TimeRange[] newArray(int i10) {
                return new TimeRange[i10];
            }
        }

        TimeRange(long j10, long j11) {
            j0.d(j11 >= 0 || j11 == -9223372036854775807L);
            this.f52473a = j10;
            this.f52474b = j11;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@q0 Object obj) {
            if (!(obj instanceof TimeRange)) {
                return false;
            }
            TimeRange timeRange = (TimeRange) obj;
            return this.f52473a == timeRange.f52473a && this.f52474b == timeRange.f52474b;
        }

        public int hashCode() {
            return (((int) this.f52473a) * 961) + ((int) this.f52474b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f52473a);
            parcel.writeLong(this.f52474b);
        }

        TimeRange(Parcel parcel) {
            this(parcel.readLong(), parcel.readLong());
        }
    }

    public static final class ByteRange implements Parcelable {
        public static final Parcelable.Creator<ByteRange> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f52471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f52472b;

        class a implements Parcelable.Creator<ByteRange> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ByteRange createFromParcel(Parcel parcel) {
                return new ByteRange(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ByteRange[] newArray(int i10) {
                return new ByteRange[i10];
            }
        }

        ByteRange(long j10, long j11) {
            j0.d(j10 >= 0);
            j0.d(j11 >= 0 || j11 == -1);
            this.f52471a = j10;
            this.f52472b = j11;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@q0 Object obj) {
            if (!(obj instanceof ByteRange)) {
                return false;
            }
            ByteRange byteRange = (ByteRange) obj;
            return this.f52471a == byteRange.f52471a && this.f52472b == byteRange.f52472b;
        }

        public int hashCode() {
            return (((int) this.f52471a) * 961) + ((int) this.f52472b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f52471a);
            parcel.writeLong(this.f52472b);
        }

        ByteRange(Parcel parcel) {
            this(parcel.readLong(), parcel.readLong());
        }
    }

    DownloadRequest(Parcel parcel) {
        String string = parcel.readString();
        r1.o(string);
        this.f52462a = string;
        this.f52463b = Uri.parse(parcel.readString());
        this.f52464c = parcel.readString();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f52465d = Collections.unmodifiableList(arrayList);
        this.f52466e = parcel.createByteArray();
        this.f52467f = parcel.readString();
        this.f52468g = parcel.createByteArray();
        this.f52469h = (ByteRange) parcel.readParcelable(ByteRange.class.getClassLoader());
        this.f52470i = (TimeRange) parcel.readParcelable(TimeRange.class.getClassLoader());
    }
}