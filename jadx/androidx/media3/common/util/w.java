package androidx.media3.common.util;

/* JADX INFO: compiled from: GlRect.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f49075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f49076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49077d;

    public w(int i10, int i11) {
        this(0, 0, i10, i11);
    }

    public w(int i10, int i11, int i12, int i13) {
        com.google.common.base.j0.d(i10 <= i12 && i11 <= i13);
        this.f49074a = i10;
        this.f49075b = i11;
        this.f49076c = i12;
        this.f49077d = i13;
    }
}