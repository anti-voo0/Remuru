package androidx.media3.common;

import androidx.media3.common.util.GlUtil;

/* JADX INFO: compiled from: GlTextureInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class w0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w0 f49155f = new w0(-1, -1, -1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f49157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f49160e;

    public w0(int i10, int i11, int i12, int i13, int i14) {
        this.f49156a = i10;
        this.f49157b = i11;
        this.f49158c = i12;
        this.f49159d = i13;
        this.f49160e = i14;
    }

    public void a() throws GlUtil.GlException {
        int i10 = this.f49156a;
        if (i10 != -1) {
            GlUtil.E(i10);
        }
        int i11 = this.f49157b;
        if (i11 != -1) {
            GlUtil.A(i11);
        }
        int i12 = this.f49158c;
        if (i12 != -1) {
            GlUtil.B(i12);
        }
    }
}