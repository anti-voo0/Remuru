package androidx.media3.datasource;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: ByteArrayDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class i extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f50074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private Uri f50075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private byte[] f50076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f50077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f50078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f50079k;

    /* JADX INFO: compiled from: ByteArrayDataSource.java */
    public interface a {
        byte[] a(Uri uri) throws IOException;
    }

    public i(final byte[] bArr) {
        this(new a() { // from class: androidx.media3.datasource.h
            @Override // androidx.media3.datasource.i.a
            public final byte[] a(Uri uri) {
                return bArr;
            }
        });
        com.google.common.base.j0.d(bArr.length > 0);
    }

    public static /* synthetic */ byte[] y(byte[] bArr, Uri uri) {
        return bArr;
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws IOException {
        w(vVar);
        Uri uri = vVar.f50129a;
        this.f50075g = uri;
        byte[] bArrA = this.f50074f.a(uri);
        this.f50076h = bArrA;
        long j10 = vVar.f50135g;
        if (j10 > bArrA.length) {
            throw new DataSourceException(2008);
        }
        int i10 = (int) j10;
        this.f50077i = i10;
        int length = bArrA.length - i10;
        this.f50078j = length;
        long j11 = vVar.f50136h;
        if (j11 != -1) {
            this.f50078j = (int) Math.min(length, j11);
        }
        this.f50079k = true;
        x(vVar);
        long j12 = vVar.f50136h;
        return j12 != -1 ? j12 : this.f50078j;
    }

    @Override // androidx.media3.datasource.o
    public void close() {
        if (this.f50079k) {
            this.f50079k = false;
            v();
        }
        this.f50075g = null;
        this.f50076h = null;
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f50075g;
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f50078j;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        byte[] bArr2 = this.f50076h;
        bArr2.getClass();
        System.arraycopy(bArr2, this.f50077i, bArr, i10, iMin);
        this.f50077i += iMin;
        this.f50078j -= iMin;
        u(iMin);
        return iMin;
    }

    public i(a aVar) {
        super(false);
        aVar.getClass();
        this.f50074f = aVar;
    }
}