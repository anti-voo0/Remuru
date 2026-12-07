package okhttp3;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Protocol.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lokhttp3/c0;", "", "", "protocol", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "Companion", "a", "HTTP_1_0", "HTTP_1_1", "SPDY_3", "HTTP_2", "H2_PRIOR_KNOWLEDGE", "QUIC", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum c0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");


    @qd.l
    public static final a Companion = new a();

    @qd.l
    private final String protocol;

    /* JADX INFO: compiled from: Protocol.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/c0$a;", "", "<init>", "()V", "", "protocol", "Lokhttp3/c0;", "a", "(Ljava/lang/String;)Lokhttp3/c0;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final c0 a(@qd.l String protocol) throws IOException {
            Intrinsics.p(protocol, "protocol");
            c0 c0Var = c0.HTTP_1_0;
            if (protocol.equals(c0Var.protocol)) {
                return c0Var;
            }
            c0 c0Var2 = c0.HTTP_1_1;
            if (protocol.equals(c0Var2.protocol)) {
                return c0Var2;
            }
            c0 c0Var3 = c0.H2_PRIOR_KNOWLEDGE;
            if (protocol.equals(c0Var3.protocol)) {
                return c0Var3;
            }
            c0 c0Var4 = c0.HTTP_2;
            if (protocol.equals(c0Var4.protocol)) {
                return c0Var4;
            }
            c0 c0Var5 = c0.SPDY_3;
            if (protocol.equals(c0Var5.protocol)) {
                return c0Var5;
            }
            c0 c0Var6 = c0.QUIC;
            if (protocol.equals(c0Var6.protocol)) {
                return c0Var6;
            }
            throw new IOException("Unexpected protocol: ".concat(protocol));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    c0(String str) {
        this.protocol = str;
    }

    @JvmStatic
    @qd.l
    public static final c0 c(@qd.l String str) throws IOException {
        return Companion.a(str);
    }

    @Override // java.lang.Enum
    @qd.l
    public String toString() {
        return this.protocol;
    }
}