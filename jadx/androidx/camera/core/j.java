package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.x2;

/* JADX INFO: compiled from: AutoValue_ResolutionInfo_ResolutionInfoInternal.java */
/* JADX INFO: loaded from: classes.dex */
final class j extends x2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f5078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f5079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5080c;

    /* JADX INFO: compiled from: AutoValue_ResolutionInfo_ResolutionInfoInternal.java */
    static final class b extends x2.a.AbstractC0023a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Size f5081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Rect f5082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f5083c;

        b() {
        }

        @Override // androidx.camera.core.x2.a.AbstractC0023a
        x2.a a() {
            String strA = this.f5081a == null ? " resolution" : "";
            if (this.f5082b == null) {
                strA = k.a(strA, " cropRect");
            }
            if (this.f5083c == null) {
                strA = k.a(strA, " rotationDegrees");
            }
            if (strA.isEmpty()) {
                return new j(this.f5081a, this.f5082b, this.f5083c.intValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // androidx.camera.core.x2.a.AbstractC0023a
        x2.a.AbstractC0023a b(Rect rect) {
            if (rect == null) {
                throw new NullPointerException("Null cropRect");
            }
            this.f5082b = rect;
            return this;
        }

        @Override // androidx.camera.core.x2.a.AbstractC0023a
        x2.a.AbstractC0023a c(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f5081a = size;
            return this;
        }

        @Override // androidx.camera.core.x2.a.AbstractC0023a
        x2.a.AbstractC0023a d(int i10) {
            this.f5083c = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // androidx.camera.core.x2.a
    @androidx.annotation.o0
    Rect a() {
        return this.f5079b;
    }

    @Override // androidx.camera.core.x2.a
    @androidx.annotation.o0
    Size b() {
        return this.f5078a;
    }

    @Override // androidx.camera.core.x2.a
    int c() {
        return this.f5080c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x2.a)) {
            return false;
        }
        x2.a aVar = (x2.a) obj;
        return this.f5078a.equals(aVar.b()) && this.f5079b.equals(aVar.a()) && this.f5080c == aVar.c();
    }

    public int hashCode() {
        return ((((this.f5078a.hashCode() ^ 1000003) * 1000003) ^ this.f5079b.hashCode()) * 1000003) ^ this.f5080c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ResolutionInfoInternal{resolution=");
        sb2.append(this.f5078a);
        sb2.append(", cropRect=");
        sb2.append(this.f5079b);
        sb2.append(", rotationDegrees=");
        return android.support.v4.media.b.a(sb2, this.f5080c, "}");
    }

    private j(Size size, Rect rect, int i10) {
        this.f5078a = size;
        this.f5079b = rect;
        this.f5080c = i10;
    }
}