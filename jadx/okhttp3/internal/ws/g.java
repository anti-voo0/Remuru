package okhttp3.internal.ws;

import androidx.camera.camera2.internal.y4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.l;
import okio.o;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: WebSocketProtocol.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\t\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\r8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u0014\u0010 \u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016R\u0014\u0010\"\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u0014\u0010$\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u0014\u0010&\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0014\u0010(\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b'\u0010\u0016R\u0014\u0010*\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b)\u0010\u0016R\u0014\u0010,\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b+\u0010\u0016R\u0014\u0010.\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b-\u0010\u0016R\u0014\u00100\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b/\u0010\u0016R\u0014\u00104\u001a\u0002018\u0000X\u0080T¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u0002018\u0000X\u0080T¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00108\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b7\u0010\u0016R\u0014\u0010:\u001a\u0002018\u0000X\u0080T¢\u0006\u0006\n\u0004\b9\u00103R\u0014\u0010<\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b;\u0010\u0016R\u0014\u0010>\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b=\u0010\u0016R\u0014\u0010@\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b?\u0010\u0016¨\u0006A"}, d2 = {"Lokhttp3/internal/ws/g;", "", "<init>", "()V", "Lokio/l$a;", "cursor", "", "key", "", "c", "(Lokio/l$a;[B)V", "", "code", "", "b", "(I)Ljava/lang/String;", "d", "(I)V", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "ACCEPT_MAGIC", "I", "B0_FLAG_FIN", "B0_FLAG_RSV1", "e", "B0_FLAG_RSV2", "f", "B0_FLAG_RSV3", "g", "B0_MASK_OPCODE", "h", "OPCODE_FLAG_CONTROL", "i", "B1_FLAG_MASK", "j", "B1_MASK_LENGTH", "k", "OPCODE_CONTINUATION", "l", "OPCODE_TEXT", "m", "OPCODE_BINARY", "n", "OPCODE_CONTROL_CLOSE", "o", "OPCODE_CONTROL_PING", "p", "OPCODE_CONTROL_PONG", "", "q", "J", "PAYLOAD_BYTE_MAX", "r", "CLOSE_MESSAGE_MAX", "s", "PAYLOAD_SHORT", "t", "PAYLOAD_SHORT_MAX", "u", "PAYLOAD_LONG", "v", "CLOSE_CLIENT_GOING_AWAY", "w", "CLOSE_NO_STATUS_CODE", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebSocketProtocol.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebSocketProtocol.kt\nokhttp3/internal/ws/WebSocketProtocol\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f115508c = 128;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f115509d = 64;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f115510e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f115511f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f115512g = 15;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f115513h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f115514i = 128;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f115515j = 127;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f115516k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f115517l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f115518m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f115519n = 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f115520o = 9;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f115521p = 10;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final long f115522q = 125;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final long f115523r = 123;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f115524s = 126;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final long f115525t = 65535;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f115526u = 127;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f115527v = 1001;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f115528w = 1005;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final String f115507b = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final g f115506a = new g();

    private g() {
    }

    @l
    public final String a(@l String key) {
        Intrinsics.p(key, "key");
        return o.f115904d.l(key.concat("258EAFA5-E914-47DA-95CA-C5AB0DC85B11")).k("SHA-1").d();
    }

    @m
    public final String b(int i10) {
        if (i10 < 1000 || i10 >= 5000) {
            return android.support.v4.media.a.a("Code must be in range [1000,5000): ", i10);
        }
        if ((1004 > i10 || i10 >= 1007) && (1015 > i10 || i10 >= 3000)) {
            return null;
        }
        return y4.a("Code ", i10, " is reserved and may not be used.");
    }

    public final void c(@l l.a cursor, @qd.l byte[] key) {
        Intrinsics.p(cursor, "cursor");
        Intrinsics.p(key, "key");
        int length = key.length;
        int i10 = 0;
        do {
            byte[] bArr = cursor.f115898e;
            int i11 = cursor.f115899f;
            int i12 = cursor.f115900g;
            if (bArr != null) {
                while (i11 < i12) {
                    int i13 = i10 % length;
                    bArr[i11] = (byte) (bArr[i11] ^ key[i13]);
                    i11++;
                    i10 = i13 + 1;
                }
            }
        } while (cursor.c() != -1);
    }

    public final void d(int i10) {
        String strB = b(i10);
        if (strB == null) {
            return;
        }
        Intrinsics.m(strB);
        throw new IllegalArgumentException(strB.toString());
    }
}