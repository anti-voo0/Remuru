package androidx.camera.core.processing.util;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.o0;
import java.util.UUID;

/* JADX INFO: compiled from: AutoValue_OutConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f5395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f5398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f5399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f5401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f5402h;

    b(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f5395a = uuid;
        this.f5396b = i10;
        this.f5397c = i11;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f5398d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f5399e = size;
        this.f5400f = i12;
        this.f5401g = z10;
        this.f5402h = z11;
    }

    @Override // androidx.camera.core.processing.util.h
    @o0
    public Rect a() {
        return this.f5398d;
    }

    @Override // androidx.camera.core.processing.util.h
    public int b() {
        return this.f5397c;
    }

    @Override // androidx.camera.core.processing.util.h
    public int c() {
        return this.f5400f;
    }

    @Override // androidx.camera.core.processing.util.h
    @o0
    public Size d() {
        return this.f5399e;
    }

    @Override // androidx.camera.core.processing.util.h
    public int e() {
        return this.f5396b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f5395a.equals(hVar.f()) && this.f5396b == hVar.e() && this.f5397c == hVar.b() && this.f5398d.equals(hVar.a()) && this.f5399e.equals(hVar.d()) && this.f5400f == hVar.c() && this.f5401g == hVar.g() && this.f5402h == hVar.k();
    }

    @Override // androidx.camera.core.processing.util.h
    @o0
    UUID f() {
        return this.f5395a;
    }

    @Override // androidx.camera.core.processing.util.h
    public boolean g() {
        return this.f5401g;
    }

    public int hashCode() {
        return ((((((((((((((this.f5395a.hashCode() ^ 1000003) * 1000003) ^ this.f5396b) * 1000003) ^ this.f5397c) * 1000003) ^ this.f5398d.hashCode()) * 1000003) ^ this.f5399e.hashCode()) * 1000003) ^ this.f5400f) * 1000003) ^ (this.f5401g ? 1231 : 1237)) * 1000003) ^ (this.f5402h ? 1231 : 1237);
    }

    @Override // androidx.camera.core.processing.util.h
    public boolean k() {
        return this.f5402h;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OutConfig{getUuid=");
        sb2.append(this.f5395a);
        sb2.append(", getTargets=");
        sb2.append(this.f5396b);
        sb2.append(", getFormat=");
        sb2.append(this.f5397c);
        sb2.append(", getCropRect=");
        sb2.append(this.f5398d);
        sb2.append(", getSize=");
        sb2.append(this.f5399e);
        sb2.append(", getRotationDegrees=");
        sb2.append(this.f5400f);
        sb2.append(", isMirroring=");
        sb2.append(this.f5401g);
        sb2.append(", shouldRespectInputCropRect=");
        return androidx.appcompat.app.h.a(sb2, this.f5402h, "}");
    }
}