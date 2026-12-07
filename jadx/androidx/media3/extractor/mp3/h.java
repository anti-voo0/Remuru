package androidx.media3.extractor.mp3;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: compiled from: Mp3InfoReplayGain.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f55990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public a f55991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public a f55992c;

    /* JADX INFO: compiled from: Mp3InfoReplayGain.java */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f55993d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f55994e = 2;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f55995f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f55996g = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f55997h = 2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f55998i = 3;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f55999j = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f56002c;

        /* JADX INFO: renamed from: androidx.media3.extractor.mp3.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Mp3InfoReplayGain.java */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC0465a {
        }

        /* JADX INFO: compiled from: Mp3InfoReplayGain.java */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface b {
        }

        private a(int i10, int i11, float f10) {
            this.f56000a = i10;
            this.f56001b = i11;
            this.f56002c = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @q0
        public static a b(int i10) {
            int i11 = (i10 >> 13) & 7;
            if (i11 == 0) {
                return null;
            }
            return new a(i11, (i10 >> 10) & 7, ((i10 & 511) * ((i10 & 512) != 0 ? -1 : 1)) / 10.0f);
        }

        public boolean equals(@q0 Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f56000a == aVar.f56000a && this.f56001b == aVar.f56001b && Float.compare(this.f56002c, aVar.f56002c) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.f56002c) + (((this.f56000a * 31) + this.f56001b) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("GainField{name=");
            sb2.append(this.f56000a);
            sb2.append(", originator=");
            sb2.append(this.f56001b);
            sb2.append(", gain=");
            return androidx.compose.animation.e.a(sb2, this.f56002c, '}');
        }
    }

    private h(float f10, @q0 a aVar, @q0 a aVar2) {
        this.f55990a = f10;
        this.f55991b = aVar;
        this.f55992c = aVar2;
    }

    @q0
    public static h d(float f10, int i10, int i11) {
        a aVarB = a.b(i10);
        a aVarB2 = a.b(i11);
        if (f10 <= 0.0f && aVarB == null && aVarB2 == null) {
            return null;
        }
        return new h(f10, aVarB, aVarB2);
    }

    public boolean equals(@q0 Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f55990a, hVar.f55990a) == 0 && Objects.equals(this.f55991b, hVar.f55991b) && Objects.equals(this.f55992c, hVar.f55992c);
    }

    public int hashCode() {
        int iHashCode = Float.hashCode(this.f55990a) * 31;
        a aVar = this.f55991b;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        a aVar2 = this.f55992c;
        return iHashCode2 + (aVar2 != null ? aVar2.hashCode() : 0);
    }

    public String toString() {
        return "ReplayGain Xing/Info: peak=" + this.f55990a + ", field 1=" + this.f55991b + ", field 2=" + this.f55992c;
    }
}