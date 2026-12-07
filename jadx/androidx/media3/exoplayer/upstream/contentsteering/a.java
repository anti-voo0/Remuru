package androidx.media3.exoplayer.upstream.contentsteering;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: SteeringManifest.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f54109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final Uri f54110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k6<String> f54111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k6<C0451a> f54112e;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.contentsteering.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SteeringManifest.java */
    public static final class C0451a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f54113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f54114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b f54115c;

        public C0451a(String str, String str2, b bVar) {
            this.f54113a = str;
            this.f54114b = str2;
            this.f54115c = bVar;
        }

        public boolean equals(@q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0451a)) {
                return false;
            }
            C0451a c0451a = (C0451a) obj;
            return Objects.equals(this.f54113a, c0451a.f54113a) && Objects.equals(this.f54114b, c0451a.f54114b) && Objects.equals(this.f54115c, c0451a.f54115c);
        }

        public int hashCode() {
            return Objects.hash(this.f54113a, this.f54114b, this.f54115c);
        }
    }

    /* JADX INFO: compiled from: SteeringManifest.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        public final String f54116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m6<String, String> f54117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final m6<String, Uri> f54118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final m6<String, Uri> f54119d;

        public b(@q0 String str, Map<String, String> map, Map<String, Uri> map2, Map<String, Uri> map3) {
            this.f54116a = str;
            this.f54117b = m6.h(map);
            this.f54118c = m6.h(map2);
            this.f54119d = m6.h(map3);
        }

        public boolean equals(@q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.f54116a, bVar.f54116a) && Objects.equals(this.f54117b, bVar.f54117b) && Objects.equals(this.f54118c, bVar.f54118c) && Objects.equals(this.f54119d, bVar.f54119d);
        }

        public int hashCode() {
            return Objects.hash(this.f54116a, this.f54117b, this.f54118c, this.f54119d);
        }
    }

    public a(int i10, long j10, @q0 Uri uri, List<String> list, List<C0451a> list2) {
        this.f54108a = i10;
        this.f54109b = j10;
        this.f54110c = uri;
        this.f54111d = k6.z(list);
        this.f54112e = k6.z(list2);
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f54108a == aVar.f54108a && this.f54109b == aVar.f54109b && Objects.equals(this.f54110c, aVar.f54110c) && Objects.equals(this.f54111d, aVar.f54111d) && Objects.equals(this.f54112e, aVar.f54112e);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f54108a), Long.valueOf(this.f54109b), this.f54110c, this.f54111d, this.f54112e);
    }
}