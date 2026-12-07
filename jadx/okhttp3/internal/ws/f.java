package okhttp3.internal.ws;

import androidx.camera.core.impl.r3;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.u;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: WebSocketExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u000fBG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010JP\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!¨\u0006#"}, d2 = {"Lokhttp3/internal/ws/f;", "", "", "perMessageDeflate", "", "clientMaxWindowBits", "clientNoContextTakeover", "serverMaxWindowBits", "serverNoContextTakeover", "unknownValues", "<init>", "(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)V", "clientOriginated", "i", "(Z)Z", "a", "()Z", "b", "()Ljava/lang/Integer;", "c", "d", "e", "f", "g", "(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)Lokhttp3/internal/ws/f;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Ljava/lang/Integer;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public final boolean f115500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    @JvmField
    public final Integer f115501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public final boolean f115502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    @JvmField
    public final Integer f115503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    public final boolean f115504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @JvmField
    public final boolean f115505f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private static final String f115499h = "Sec-WebSocket-Extensions";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    public static final a f115498g = new a();

    /* JADX INFO: compiled from: WebSocketExtensions.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lokhttp3/internal/ws/f$a;", "", "<init>", "()V", "Lokhttp3/u;", "responseHeaders", "Lokhttp3/internal/ws/f;", "a", "(Lokhttp3/u;)Lokhttp3/internal/ws/f;", "", "HEADER_WEB_SOCKET_EXTENSION", "Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final f a(@l u responseHeaders) throws IOException {
            Intrinsics.p(responseHeaders, "responseHeaders");
            int size = responseHeaders.size();
            boolean z10 = false;
            Integer numP1 = null;
            boolean z11 = false;
            Integer numP12 = null;
            boolean z12 = false;
            boolean z13 = false;
            for (int i10 = 0; i10 < size; i10++) {
                if (StringsKt.c2(responseHeaders.l(i10), "Sec-WebSocket-Extensions", true)) {
                    String strS = responseHeaders.s(i10);
                    int i11 = 0;
                    while (i11 < strS.length()) {
                        int i12 = i11;
                        int iU = gc.f.u(strS, ',', i12, 0, 4, null);
                        int iS = gc.f.s(strS, ';', i12, iU);
                        String strL0 = gc.f.l0(strS, i12, iS);
                        int i13 = iS + 1;
                        if (StringsKt.c2(strL0, "permessage-deflate", true)) {
                            if (!z10) {
                                z13 = true;
                                while (i13 < iU) {
                                    int iS2 = gc.f.s(strS, ';', i13, iU);
                                    int iS3 = gc.f.s(strS, org.objectweb.asm.signature.b.f117579d, i13, iS2);
                                    String strL02 = gc.f.l0(strS, i13, iS3);
                                    String strG4 = iS3 < iS2 ? StringsKt.G4(gc.f.l0(strS, iS3 + 1, iS2), "\"") : null;
                                    int i14 = iS2 + 1;
                                    if (StringsKt.c2(strL02, "client_max_window_bits", true)) {
                                        if (numP1 != null) {
                                            z13 = true;
                                        }
                                        numP1 = strG4 != null ? StringsKt.p1(strG4) : null;
                                        i13 = numP1 == null ? i14 : i14;
                                    } else if (StringsKt.c2(strL02, "client_no_context_takeover", true)) {
                                        if (z11) {
                                            z13 = true;
                                        }
                                        if (strG4 != null) {
                                            z13 = true;
                                        }
                                        i13 = i14;
                                        z11 = true;
                                    } else if (StringsKt.c2(strL02, "server_max_window_bits", true)) {
                                        if (numP12 != null) {
                                            z13 = true;
                                        }
                                        numP12 = strG4 != null ? StringsKt.p1(strG4) : null;
                                        if (numP12 == null) {
                                        }
                                    } else if (StringsKt.c2(strL02, "server_no_context_takeover", true)) {
                                        if (z12) {
                                            z13 = true;
                                        }
                                        if (strG4 != null) {
                                            z13 = true;
                                        }
                                        i13 = i14;
                                        z12 = true;
                                    }
                                }
                                i11 = i13;
                                z10 = true;
                            }
                            z13 = true;
                        } else {
                            i11 = i13;
                            z13 = true;
                        }
                    }
                }
            }
            return new f(z10, numP1, z11, numP12, z12, z13);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public f() {
        this(false, null, false, null, false, false, 63, null);
    }

    public static f h(f fVar, boolean z10, Integer num, boolean z11, Integer num2, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = fVar.f115500a;
        }
        if ((i10 & 2) != 0) {
            num = fVar.f115501b;
        }
        if ((i10 & 4) != 0) {
            z11 = fVar.f115502c;
        }
        if ((i10 & 8) != 0) {
            num2 = fVar.f115503d;
        }
        if ((i10 & 16) != 0) {
            z12 = fVar.f115504e;
        }
        if ((i10 & 32) != 0) {
            z13 = fVar.f115505f;
        }
        boolean z14 = z13;
        fVar.getClass();
        boolean z15 = z12;
        boolean z16 = z11;
        return new f(z10, num, z16, num2, z15, z14);
    }

    public final boolean a() {
        return this.f115500a;
    }

    @m
    public final Integer b() {
        return this.f115501b;
    }

    public final boolean c() {
        return this.f115502c;
    }

    @m
    public final Integer d() {
        return this.f115503d;
    }

    public final boolean e() {
        return this.f115504e;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f115500a == fVar.f115500a && Intrinsics.g(this.f115501b, fVar.f115501b) && this.f115502c == fVar.f115502c && Intrinsics.g(this.f115503d, fVar.f115503d) && this.f115504e == fVar.f115504e && this.f115505f == fVar.f115505f;
    }

    public final boolean f() {
        return this.f115505f;
    }

    @l
    public final f g(boolean z10, @m Integer num, boolean z11, @m Integer num2, boolean z12, boolean z13) {
        return new f(z10, num, z11, num2, z12, z13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean z10 = this.f115500a;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        Integer num = this.f115501b;
        int iHashCode = (i10 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z11 = this.f115502c;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int i11 = (iHashCode + r22) * 31;
        Integer num2 = this.f115503d;
        int iHashCode2 = (i11 + (num2 != null ? num2.hashCode() : 0)) * 31;
        boolean z12 = this.f115504e;
        ?? r23 = z12;
        if (z12) {
            r23 = 1;
        }
        int i12 = (iHashCode2 + r23) * 31;
        boolean z13 = this.f115505f;
        return i12 + (z13 ? 1 : z13);
    }

    public final boolean i(boolean z10) {
        return z10 ? this.f115502c : this.f115504e;
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("WebSocketExtensions(perMessageDeflate=");
        sb2.append(this.f115500a);
        sb2.append(", clientMaxWindowBits=");
        sb2.append(this.f115501b);
        sb2.append(", clientNoContextTakeover=");
        sb2.append(this.f115502c);
        sb2.append(", serverMaxWindowBits=");
        sb2.append(this.f115503d);
        sb2.append(", serverNoContextTakeover=");
        sb2.append(this.f115504e);
        sb2.append(", unknownValues=");
        return r3.a(sb2, this.f115505f, ')');
    }

    public f(boolean z10, @m Integer num, boolean z11, @m Integer num2, boolean z12, boolean z13) {
        this.f115500a = z10;
        this.f115501b = num;
        this.f115502c = z11;
        this.f115503d = num2;
        this.f115504e = z12;
        this.f115505f = z13;
    }

    public /* synthetic */ f(boolean z10, Integer num, boolean z11, Integer num2, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? null : num2, (i10 & 16) != 0 ? false : z12, (i10 & 32) != 0 ? false : z13);
    }
}