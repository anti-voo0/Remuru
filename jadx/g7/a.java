package g7;

import com.google.zxing.common.g;
import com.google.zxing.p;

/* JADX INFO: compiled from: AztecDetectorResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f96950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f96951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f96952e;

    public a(com.google.zxing.common.b bVar, p[] pVarArr, boolean z10, int i10, int i11) {
        super(bVar, pVarArr);
        this.f96950c = z10;
        this.f96951d = i10;
        this.f96952e = i11;
    }

    public int c() {
        return this.f96951d;
    }

    public int d() {
        return this.f96952e;
    }

    public boolean e() {
        return this.f96950c;
    }
}