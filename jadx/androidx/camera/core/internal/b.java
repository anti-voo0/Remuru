package androidx.camera.core.internal;

/* JADX INFO: compiled from: AutoValue_ImmutableZoomState.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f5017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f5018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f5019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f5020d;

    b(float f10, float f11, float f12, float f13) {
        this.f5017a = f10;
        this.f5018b = f11;
        this.f5019c = f12;
        this.f5020d = f13;
    }

    @Override // androidx.camera.core.internal.g, androidx.camera.core.w3
    public float a() {
        return this.f5018b;
    }

    @Override // androidx.camera.core.internal.g, androidx.camera.core.w3
    public float b() {
        return this.f5020d;
    }

    @Override // androidx.camera.core.internal.g, androidx.camera.core.w3
    public float c() {
        return this.f5019c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.floatToIntBits(this.f5017a) == Float.floatToIntBits(gVar.getZoomRatio()) && Float.floatToIntBits(this.f5018b) == Float.floatToIntBits(gVar.a()) && Float.floatToIntBits(this.f5019c) == Float.floatToIntBits(gVar.c()) && Float.floatToIntBits(this.f5020d) == Float.floatToIntBits(gVar.b());
    }

    @Override // androidx.camera.core.internal.g, androidx.camera.core.w3
    public float getZoomRatio() {
        return this.f5017a;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f5017a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f5018b)) * 1000003) ^ Float.floatToIntBits(this.f5019c)) * 1000003) ^ Float.floatToIntBits(this.f5020d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f5017a + ", maxZoomRatio=" + this.f5018b + ", minZoomRatio=" + this.f5019c + ", linearZoom=" + this.f5020d + "}";
    }
}