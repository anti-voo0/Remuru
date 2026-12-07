package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: EventStream.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.extractor.metadata.emsg.a[] f51524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f51525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f51528e;

    public f(String str, String str2, long j10, long[] jArr, androidx.media3.extractor.metadata.emsg.a[] aVarArr) {
        this.f51526c = str;
        this.f51527d = str2;
        this.f51528e = j10;
        this.f51525b = jArr;
        this.f51524a = aVarArr;
    }

    public String a() {
        return this.f51526c + "/" + this.f51527d;
    }
}