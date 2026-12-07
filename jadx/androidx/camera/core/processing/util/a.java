package androidx.camera.core.processing.util;

import androidx.annotation.o0;
import androidx.camera.core.k;
import androidx.camera.core.processing.util.g;

/* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5390d;

    /* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
    static final class b extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f5391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f5393c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f5394d;

        b() {
        }

        @Override // androidx.camera.core.processing.util.g.a
        public g a() {
            String strA = this.f5391a == null ? " glVersion" : "";
            if (this.f5392b == null) {
                strA = k.a(strA, " eglVersion");
            }
            if (this.f5393c == null) {
                strA = k.a(strA, " glExtensions");
            }
            if (this.f5394d == null) {
                strA = k.a(strA, " eglExtensions");
            }
            if (strA.isEmpty()) {
                return new a(this.f5391a, this.f5392b, this.f5393c, this.f5394d);
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // androidx.camera.core.processing.util.g.a
        public g.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglExtensions");
            }
            this.f5394d = str;
            return this;
        }

        @Override // androidx.camera.core.processing.util.g.a
        public g.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            this.f5392b = str;
            return this;
        }

        @Override // androidx.camera.core.processing.util.g.a
        public g.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null glExtensions");
            }
            this.f5393c = str;
            return this;
        }

        @Override // androidx.camera.core.processing.util.g.a
        public g.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null glVersion");
            }
            this.f5391a = str;
            return this;
        }
    }

    @Override // androidx.camera.core.processing.util.g
    @o0
    public String b() {
        return this.f5390d;
    }

    @Override // androidx.camera.core.processing.util.g
    @o0
    public String c() {
        return this.f5388b;
    }

    @Override // androidx.camera.core.processing.util.g
    @o0
    public String d() {
        return this.f5389c;
    }

    @Override // androidx.camera.core.processing.util.g
    @o0
    public String e() {
        return this.f5387a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f5387a.equals(gVar.e()) && this.f5388b.equals(gVar.c()) && this.f5389c.equals(gVar.d()) && this.f5390d.equals(gVar.b());
    }

    public int hashCode() {
        return ((((((this.f5387a.hashCode() ^ 1000003) * 1000003) ^ this.f5388b.hashCode()) * 1000003) ^ this.f5389c.hashCode()) * 1000003) ^ this.f5390d.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicDeviceInfo{glVersion=");
        sb2.append(this.f5387a);
        sb2.append(", eglVersion=");
        sb2.append(this.f5388b);
        sb2.append(", glExtensions=");
        sb2.append(this.f5389c);
        sb2.append(", eglExtensions=");
        return android.support.v4.media.c.a(sb2, this.f5390d, "}");
    }

    private a(String str, String str2, String str3, String str4) {
        this.f5387a = str;
        this.f5388b = str2;
        this.f5389c = str3;
        this.f5390d = str4;
    }
}