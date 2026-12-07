package okio;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HashingSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\rB!\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0018¨\u0006 "}, d2 = {"Lokio/d0;", "Lokio/y;", "Lokio/c1;", "source", "Ljava/security/MessageDigest;", "digest", "<init>", "(Lokio/c1;Ljava/security/MessageDigest;)V", "", "algorithm", "(Lokio/c1;Ljava/lang/String;)V", "Ljavax/crypto/Mac;", "mac", "(Lokio/c1;Ljavax/crypto/Mac;)V", "Lokio/o;", "key", "(Lokio/c1;Lokio/o;Ljava/lang/String;)V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "c", "()Lokio/o;", "b", "Ljava/security/MessageDigest;", "messageDigest", "Ljavax/crypto/Mac;", "d", "hash", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d0 extends y implements c1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f115728d = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final MessageDigest f115729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Mac f115730c;

    /* JADX INFO: compiled from: HashingSource.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lokio/d0$a;", "", "<init>", "()V", "Lokio/c1;", "source", "Lokio/d0;", "d", "(Lokio/c1;)Lokio/d0;", "e", "f", "g", "Lokio/o;", "key", "a", "(Lokio/c1;Lokio/o;)Lokio/d0;", "b", "c", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final d0 a(@qd.l c1 source, @qd.l o key) {
            Intrinsics.p(source, "source");
            Intrinsics.p(key, "key");
            return new d0(source, key, "HmacSHA1");
        }

        @JvmStatic
        @qd.l
        public final d0 b(@qd.l c1 source, @qd.l o key) {
            Intrinsics.p(source, "source");
            Intrinsics.p(key, "key");
            return new d0(source, key, "HmacSHA256");
        }

        @JvmStatic
        @qd.l
        public final d0 c(@qd.l c1 source, @qd.l o key) {
            Intrinsics.p(source, "source");
            Intrinsics.p(key, "key");
            return new d0(source, key, "HmacSHA512");
        }

        @JvmStatic
        @qd.l
        public final d0 d(@qd.l c1 source) {
            Intrinsics.p(source, "source");
            return new d0(source, "MD5");
        }

        @JvmStatic
        @qd.l
        public final d0 e(@qd.l c1 source) {
            Intrinsics.p(source, "source");
            return new d0(source, "SHA-1");
        }

        @JvmStatic
        @qd.l
        public final d0 f(@qd.l c1 source) {
            Intrinsics.p(source, "source");
            return new d0(source, "SHA-256");
        }

        @JvmStatic
        @qd.l
        public final d0 g(@qd.l c1 source) {
            Intrinsics.p(source, "source");
            return new d0(source, "SHA-512");
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(@qd.l c1 source, @qd.l MessageDigest digest) {
        super(source);
        Intrinsics.p(source, "source");
        Intrinsics.p(digest, "digest");
        this.f115729b = digest;
        this.f115730c = null;
    }

    @JvmStatic
    @qd.l
    public static final d0 e(@qd.l c1 c1Var, @qd.l o oVar) {
        return f115728d.a(c1Var, oVar);
    }

    @JvmStatic
    @qd.l
    public static final d0 f(@qd.l c1 c1Var, @qd.l o oVar) {
        return f115728d.b(c1Var, oVar);
    }

    @JvmStatic
    @qd.l
    public static final d0 g(@qd.l c1 c1Var, @qd.l o oVar) {
        return f115728d.c(c1Var, oVar);
    }

    @JvmStatic
    @qd.l
    public static final d0 h(@qd.l c1 c1Var) {
        return f115728d.d(c1Var);
    }

    @JvmStatic
    @qd.l
    public static final d0 i(@qd.l c1 c1Var) {
        return f115728d.e(c1Var);
    }

    @JvmStatic
    @qd.l
    public static final d0 k(@qd.l c1 c1Var) {
        return f115728d.f(c1Var);
    }

    @JvmStatic
    @qd.l
    public static final d0 o(@qd.l c1 c1Var) {
        return f115728d.g(c1Var);
    }

    @Override // okio.y, okio.c1
    public long D4(@qd.l l sink, long j10) throws IOException {
        Intrinsics.p(sink, "sink");
        long jD4 = super.D4(sink, j10);
        if (jD4 != -1) {
            long size = sink.size() - jD4;
            long size2 = sink.size();
            x0 x0Var = sink.f115892a;
            Intrinsics.m(x0Var);
            while (size2 > size) {
                x0Var = x0Var.f115993g;
                Intrinsics.m(x0Var);
                size2 -= (long) (x0Var.f115989c - x0Var.f115988b);
            }
            while (size2 < sink.size()) {
                int i10 = (int) ((((long) x0Var.f115988b) + size) - size2);
                MessageDigest messageDigest = this.f115729b;
                if (messageDigest != null) {
                    messageDigest.update(x0Var.f115987a, i10, x0Var.f115989c - i10);
                } else {
                    Mac mac = this.f115730c;
                    Intrinsics.m(mac);
                    mac.update(x0Var.f115987a, i10, x0Var.f115989c - i10);
                }
                size2 += (long) (x0Var.f115989c - x0Var.f115988b);
                x0Var = x0Var.f115992f;
                Intrinsics.m(x0Var);
                size = size2;
            }
        }
        return jD4;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "hash", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_hash")
    public final o c() {
        return d();
    }

    @qd.l
    @JvmName(name = "hash")
    public final o d() {
        byte[] bArrDoFinal;
        MessageDigest messageDigest = this.f115729b;
        if (messageDigest != null) {
            bArrDoFinal = messageDigest.digest();
        } else {
            Mac mac = this.f115730c;
            Intrinsics.m(mac);
            bArrDoFinal = mac.doFinal();
        }
        Intrinsics.m(bArrDoFinal);
        return new o(bArrDoFinal);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d0(@qd.l c1 source, @qd.l String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.p(source, "source");
        Intrinsics.p(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        Intrinsics.o(messageDigest, "getInstance(...)");
        this(source, messageDigest);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(@qd.l c1 source, @qd.l Mac mac) {
        super(source);
        Intrinsics.p(source, "source");
        Intrinsics.p(mac, "mac");
        this.f115730c = mac;
        this.f115729b = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d0(@qd.l c1 source, @qd.l o key, @qd.l String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.p(source, "source");
        Intrinsics.p(key, "key");
        Intrinsics.p(algorithm, "algorithm");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.r0(), algorithm));
            Unit unit = Unit.f107790a;
            this(source, mac);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}