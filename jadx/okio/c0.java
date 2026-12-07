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
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HashingSink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001 B\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\rB!\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0019¨\u0006!"}, d2 = {"Lokio/c0;", "Lokio/x;", "Lokio/a1;", "sink", "Ljava/security/MessageDigest;", "digest", "<init>", "(Lokio/a1;Ljava/security/MessageDigest;)V", "", "algorithm", "(Lokio/a1;Ljava/lang/String;)V", "Ljavax/crypto/Mac;", "mac", "(Lokio/a1;Ljavax/crypto/Mac;)V", "Lokio/o;", "key", "(Lokio/a1;Lokio/o;Ljava/lang/String;)V", "Lokio/l;", "source", "", "byteCount", "", "m3", "(Lokio/l;J)V", "c", "()Lokio/o;", "b", "Ljava/security/MessageDigest;", "messageDigest", "Ljavax/crypto/Mac;", "d", "hash", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHashingSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HashingSink.kt\nokio/HashingSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,149:1\n86#2:150\n*S KotlinDebug\n*F\n+ 1 HashingSink.kt\nokio/HashingSink\n*L\n76#1:150\n*E\n"})
public final class c0 extends x implements a1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f115723d = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final MessageDigest f115724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Mac f115725c;

    /* JADX INFO: compiled from: HashingSink.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lokio/c0$a;", "", "<init>", "()V", "Lokio/a1;", "sink", "Lokio/c0;", "d", "(Lokio/a1;)Lokio/c0;", "e", "f", "g", "Lokio/o;", "key", "a", "(Lokio/a1;Lokio/o;)Lokio/c0;", "b", "c", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final c0 a(@qd.l a1 sink, @qd.l o key) {
            Intrinsics.p(sink, "sink");
            Intrinsics.p(key, "key");
            return new c0(sink, key, "HmacSHA1");
        }

        @JvmStatic
        @qd.l
        public final c0 b(@qd.l a1 sink, @qd.l o key) {
            Intrinsics.p(sink, "sink");
            Intrinsics.p(key, "key");
            return new c0(sink, key, "HmacSHA256");
        }

        @JvmStatic
        @qd.l
        public final c0 c(@qd.l a1 sink, @qd.l o key) {
            Intrinsics.p(sink, "sink");
            Intrinsics.p(key, "key");
            return new c0(sink, key, "HmacSHA512");
        }

        @JvmStatic
        @qd.l
        public final c0 d(@qd.l a1 sink) {
            Intrinsics.p(sink, "sink");
            return new c0(sink, "MD5");
        }

        @JvmStatic
        @qd.l
        public final c0 e(@qd.l a1 sink) {
            Intrinsics.p(sink, "sink");
            return new c0(sink, "SHA-1");
        }

        @JvmStatic
        @qd.l
        public final c0 f(@qd.l a1 sink) {
            Intrinsics.p(sink, "sink");
            return new c0(sink, "SHA-256");
        }

        @JvmStatic
        @qd.l
        public final c0 g(@qd.l a1 sink) {
            Intrinsics.p(sink, "sink");
            return new c0(sink, "SHA-512");
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(@qd.l a1 sink, @qd.l MessageDigest digest) {
        super(sink);
        Intrinsics.p(sink, "sink");
        Intrinsics.p(digest, "digest");
        this.f115724b = digest;
        this.f115725c = null;
    }

    @JvmStatic
    @qd.l
    public static final c0 e(@qd.l a1 a1Var, @qd.l o oVar) {
        return f115723d.a(a1Var, oVar);
    }

    @JvmStatic
    @qd.l
    public static final c0 f(@qd.l a1 a1Var, @qd.l o oVar) {
        return f115723d.b(a1Var, oVar);
    }

    @JvmStatic
    @qd.l
    public static final c0 g(@qd.l a1 a1Var, @qd.l o oVar) {
        return f115723d.c(a1Var, oVar);
    }

    @JvmStatic
    @qd.l
    public static final c0 h(@qd.l a1 a1Var) {
        return f115723d.d(a1Var);
    }

    @JvmStatic
    @qd.l
    public static final c0 i(@qd.l a1 a1Var) {
        return f115723d.e(a1Var);
    }

    @JvmStatic
    @qd.l
    public static final c0 k(@qd.l a1 a1Var) {
        return f115723d.f(a1Var);
    }

    @JvmStatic
    @qd.l
    public static final c0 o(@qd.l a1 a1Var) {
        return f115723d.g(a1Var);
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
        MessageDigest messageDigest = this.f115724b;
        if (messageDigest != null) {
            bArrDoFinal = messageDigest.digest();
        } else {
            Mac mac = this.f115725c;
            Intrinsics.m(mac);
            bArrDoFinal = mac.doFinal();
        }
        Intrinsics.m(bArrDoFinal);
        return new o(bArrDoFinal);
    }

    @Override // okio.x, okio.a1
    public void m3(@qd.l l source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        i.e(source.size(), 0L, j10);
        x0 x0Var = source.f115892a;
        Intrinsics.m(x0Var);
        long j11 = 0;
        while (j11 < j10) {
            int iMin = (int) Math.min(j10 - j11, x0Var.f115989c - x0Var.f115988b);
            MessageDigest messageDigest = this.f115724b;
            if (messageDigest != null) {
                messageDigest.update(x0Var.f115987a, x0Var.f115988b, iMin);
            } else {
                Mac mac = this.f115725c;
                Intrinsics.m(mac);
                mac.update(x0Var.f115987a, x0Var.f115988b, iMin);
            }
            j11 += (long) iMin;
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
        }
        super.m3(source, j10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c0(@qd.l a1 sink, @qd.l String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.p(sink, "sink");
        Intrinsics.p(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        Intrinsics.o(messageDigest, "getInstance(...)");
        this(sink, messageDigest);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(@qd.l a1 sink, @qd.l Mac mac) {
        super(sink);
        Intrinsics.p(sink, "sink");
        Intrinsics.p(mac, "mac");
        this.f115725c = mac;
        this.f115724b = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c0(@qd.l a1 sink, @qd.l o key, @qd.l String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.p(sink, "sink");
        Intrinsics.p(key, "key");
        Intrinsics.p(algorithm, "algorithm");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.r0(), algorithm));
            Unit unit = Unit.f107790a;
            this(sink, mac);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}