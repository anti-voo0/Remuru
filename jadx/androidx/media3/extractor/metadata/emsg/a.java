package androidx.media3.extractor.metadata.emsg;

import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: EventMessage.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements g1.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m1
    public static final String f55583g = "https://aomedia.org/emsg/ID3";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f55584h = "https://developer.apple.com/streaming/emsg-id3";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m1
    public static final String f55585i = "urn:scte:scte35:2014:bin";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final m0 f55586j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final m0 f55587k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f55590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f55591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f55592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55593f;

    static {
        m0.b bVar = new m0.b();
        bVar.A0("application/id3");
        f55586j = bVar.Q();
        m0.b bVar2 = new m0.b();
        bVar2.A0("application/x-scte35");
        f55587k = bVar2.Q();
    }

    public a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f55588a = str;
        this.f55589b = str2;
        this.f55590c = j10;
        this.f55591d = j11;
        this.f55592e = bArr;
    }

    @Override // androidx.media3.common.g1.a
    @q0
    public byte[] a() {
        if (b() != null) {
            return this.f55592e;
        }
        return null;
    }

    @Override // androidx.media3.common.g1.a
    @q0
    public m0 b() {
        String str = this.f55588a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f55587k;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f55586j;
            default:
                return null;
        }
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f55590c == aVar.f55590c && this.f55591d == aVar.f55591d && Objects.equals(this.f55588a, aVar.f55588a) && Objects.equals(this.f55589b, aVar.f55589b) && Arrays.equals(this.f55592e, aVar.f55592e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f55593f == 0) {
            String str = this.f55588a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f55589b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j10 = this.f55590c;
            int i10 = (((iHashCode + iHashCode2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f55591d;
            this.f55593f = Arrays.hashCode(this.f55592e) + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31);
        }
        return this.f55593f;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f55588a + ", id=" + this.f55591d + ", durationMs=" + this.f55590c + ", value=" + this.f55589b;
    }
}