package okhttp3.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.c0;
import okhttp3.f0;
import qd.l;

/* JADX INFO: compiled from: StatusLine.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \u00122\u00020\u0001:\u0001\fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lokhttp3/internal/http/k;", "", "Lokhttp3/c0;", "protocol", "", "code", "", "message", "<init>", "(Lokhttp3/c0;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Lokhttp3/c0;", "b", "I", "c", "Ljava/lang/String;", "d", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    public static final a f115097d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f115098e = 307;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f115099f = 308;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f115100g = 421;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f115101h = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    @JvmField
    public final c0 f115102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public final int f115103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    @JvmField
    public final String f115104c;

    /* JADX INFO: compiled from: StatusLine.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lokhttp3/internal/http/k$a;", "", "<init>", "()V", "Lokhttp3/f0;", "response", "Lokhttp3/internal/http/k;", "a", "(Lokhttp3/f0;)Lokhttp3/internal/http/k;", "", "statusLine", "b", "(Ljava/lang/String;)Lokhttp3/internal/http/k;", "", "HTTP_CONTINUE", "I", "HTTP_MISDIRECTED_REQUEST", "HTTP_PERM_REDIRECT", "HTTP_TEMP_REDIRECT", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final k a(@l f0 response) {
            Intrinsics.p(response, "response");
            return new k(response.W(), response.y(), response.P());
        }

        @l
        public final k b(@l String statusLine) throws IOException {
            c0 c0Var;
            int i10;
            String strSubstring;
            Intrinsics.p(statusLine, "statusLine");
            if (StringsKt.J2(statusLine, "HTTP/1.", false, 2, null)) {
                i10 = 9;
                if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                int iCharAt = statusLine.charAt(7) - '0';
                if (iCharAt == 0) {
                    c0Var = c0.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                    }
                    c0Var = c0.HTTP_1_1;
                }
            } else {
                if (!StringsKt.J2(statusLine, "ICY ", false, 2, null)) {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                c0Var = c0.HTTP_1_0;
                i10 = 4;
            }
            int i11 = i10 + 3;
            if (statusLine.length() < i11) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            try {
                String strSubstring2 = statusLine.substring(i10, i11);
                Intrinsics.o(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i12 = Integer.parseInt(strSubstring2);
                if (statusLine.length() <= i11) {
                    strSubstring = "";
                } else {
                    if (statusLine.charAt(i11) != ' ') {
                        throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                    }
                    strSubstring = statusLine.substring(i10 + 4);
                    Intrinsics.o(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                return new k(c0Var, i12, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public k(@l c0 protocol, int i10, @l String message) {
        Intrinsics.p(protocol, "protocol");
        Intrinsics.p(message, "message");
        this.f115102a = protocol;
        this.f115103b = i10;
        this.f115104c = message;
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f115102a == c0.HTTP_1_0) {
            sb2.append("HTTP/1.0");
        } else {
            sb2.append("HTTP/1.1");
        }
        sb2.append(' ');
        sb2.append(this.f115103b);
        sb2.append(' ');
        sb2.append(this.f115104c);
        String string = sb2.toString();
        Intrinsics.o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}