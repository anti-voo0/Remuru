package androidx.media3.exoplayer;

/* JADX INFO: compiled from: RendererConfiguration.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class k5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k5 f52111c = new k5(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f52113b;

    public k5(boolean z10) {
        this.f52112a = 0;
        this.f52113b = z10;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k5.class == obj.getClass()) {
            k5 k5Var = (k5) obj;
            if (this.f52112a == k5Var.f52112a && this.f52113b == k5Var.f52113b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f52112a << 1) + (this.f52113b ? 1 : 0);
    }

    public k5(int i10, boolean z10) {
        this.f52112a = i10;
        this.f52113b = z10;
    }
}