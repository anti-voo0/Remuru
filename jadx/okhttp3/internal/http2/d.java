package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.o;

/* JADX INFO: compiled from: Http2.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0011\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0014\u0010 \u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u0014\u0010\"\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0015R\u0014\u0010$\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u0014\u0010&\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0015R\u0014\u0010(\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0015R\u0014\u0010*\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u0015R\u0014\u0010,\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0015R\u0014\u0010.\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0015R\u0014\u00100\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u0015R\u0014\u00102\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0015R\u0014\u00104\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u0015R\u0014\u00106\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010\u0015R\u0014\u00108\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010\u0015R\u0014\u0010:\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010\u0015R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000b0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000b0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010=¨\u0006C"}, d2 = {"Lokhttp3/internal/http2/d;", "", "<init>", "()V", "", "inbound", "", "streamId", "length", "type", "flags", "", "c", "(ZIIII)Ljava/lang/String;", "b", "(I)Ljava/lang/String;", "a", "(II)Ljava/lang/String;", "Lokio/o;", "Lokio/o;", "CONNECTION_PREFACE", "I", "INITIAL_MAX_FRAME_SIZE", "d", "TYPE_DATA", "e", "TYPE_HEADERS", "f", "TYPE_PRIORITY", "g", "TYPE_RST_STREAM", "h", "TYPE_SETTINGS", "i", "TYPE_PUSH_PROMISE", "j", "TYPE_PING", "k", "TYPE_GOAWAY", "l", "TYPE_WINDOW_UPDATE", "m", "TYPE_CONTINUATION", "n", "FLAG_NONE", "o", "FLAG_ACK", "p", "FLAG_END_STREAM", "q", "FLAG_END_HEADERS", "r", "FLAG_END_PUSH_PROMISE", "s", "FLAG_PADDED", "t", "FLAG_PRIORITY", "u", "FLAG_COMPRESSED", "", "v", "[Ljava/lang/String;", "FRAME_NAMES", "w", "FLAGS", "x", "BINARY", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f115187c = 16384;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f115188d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f115189e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f115190f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f115191g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f115192h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f115193i = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f115194j = 6;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f115195k = 7;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f115196l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f115197m = 9;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f115198n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f115199o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f115200p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f115201q = 4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f115202r = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f115203s = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f115204t = 32;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f115205u = 32;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final String[] f115208x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final d f115185a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final o f115186b = o.f115904d.l("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final String[] f115206v = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final String[] f115207w = new String[64];

    static {
        String[] strArr = new String[256];
        for (int i10 = 0; i10 < 256; i10++) {
            String binaryString = Integer.toBinaryString(i10);
            Intrinsics.o(binaryString, "toBinaryString(it)");
            strArr[i10] = StringsKt.y2(gc.f.y("%8s", binaryString), ' ', '0', false, 4, null);
        }
        f115208x = strArr;
        String[] strArr2 = f115207w;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i11 = iArr[0];
        strArr2[i11 | 8] = android.support.v4.media.c.a(new StringBuilder(), strArr2[i11], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            int i14 = iArr[0];
            String[] strArr3 = f115207w;
            int i15 = i14 | i13;
            strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i14]);
            sb2.append('|');
            strArr3[i15 | 8] = android.support.v4.media.c.a(sb2, strArr3[i13], "|PADDED");
        }
        int length = f115207w.length;
        for (int i16 = 0; i16 < length; i16++) {
            String[] strArr4 = f115207w;
            if (strArr4[i16] == null) {
                strArr4[i16] = f115208x[i16];
            }
        }
    }

    private d() {
    }

    @qd.l
    public final String a(int i10, int i11) {
        String str;
        if (i11 == 0) {
            return "";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4 || i10 == 6) {
                return i11 == 1 ? "ACK" : f115208x[i11];
            }
            if (i10 != 7 && i10 != 8) {
                String[] strArr = f115207w;
                if (i11 < strArr.length) {
                    str = strArr[i11];
                    Intrinsics.m(str);
                } else {
                    str = f115208x[i11];
                }
                String str2 = str;
                return (i10 != 5 || (i11 & 4) == 0) ? (i10 != 0 || (i11 & 32) == 0) ? str2 : StringsKt.z2(str2, "PRIORITY", "COMPRESSED", false, 4, null) : StringsKt.z2(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
            }
        }
        return f115208x[i11];
    }

    @qd.l
    public final String b(int i10) {
        String[] strArr = f115206v;
        return i10 < strArr.length ? strArr[i10] : gc.f.y("0x%02x", Integer.valueOf(i10));
    }

    @qd.l
    public final String c(boolean z10, int i10, int i11, int i12, int i13) {
        return gc.f.y("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), b(i12), a(i12, i13));
    }
}