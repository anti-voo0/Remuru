package androidx.media3.datasource;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.r1;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: DataSchemeDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class m extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f50095j = "data";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private v f50096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private byte[] f50097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f50098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f50099i;

    public m() {
        super(false);
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws IOException {
        w(vVar);
        this.f50096f = vVar;
        Uri uriNormalizeScheme = vVar.f50129a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        com.google.common.base.j0.u("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String[] strArrZ2 = r1.z2(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrZ2.length != 2) {
            throw ParserException.b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrZ2[1];
        if (strArrZ2[0].contains(";base64")) {
            try {
                this.f50097g = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw ParserException.b("Error while parsing Base64 encoded string: " + str, e10);
            }
        } else {
            this.f50097g = URLDecoder.decode(str, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        long j10 = vVar.f50135g;
        byte[] bArr = this.f50097g;
        if (j10 > bArr.length) {
            this.f50097g = null;
            throw new DataSourceException(2008);
        }
        int i10 = (int) j10;
        this.f50098h = i10;
        int length = bArr.length - i10;
        this.f50099i = length;
        long j11 = vVar.f50136h;
        if (j11 != -1) {
            this.f50099i = (int) Math.min(length, j11);
        }
        x(vVar);
        long j12 = vVar.f50136h;
        return j12 != -1 ? j12 : this.f50099i;
    }

    @Override // androidx.media3.datasource.o
    public void close() {
        if (this.f50097g != null) {
            this.f50097g = null;
            v();
        }
        this.f50096f = null;
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        v vVar = this.f50096f;
        if (vVar != null) {
            return vVar.f50129a;
        }
        return null;
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f50099i;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        byte[] bArr2 = this.f50097g;
        r1.o(bArr2);
        System.arraycopy(bArr2, this.f50098h, bArr, i10, iMin);
        this.f50098h += iMin;
        this.f50099i -= iMin;
        u(iMin);
        return iMin;
    }
}