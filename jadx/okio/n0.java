package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\u0005*\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u0010\u001a\u00020\u0001*\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0001*\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0005*\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u001a\u001a\u00020\u0001*\u00020\u00162\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001c\u001a\u00020\u0005*\u00020\u00162\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010!\u001a\u00020 *\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"\u001a\u0019\u0010$\u001a\u00020#*\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010)\u001a\u00020(*\u00020\u00012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010,\u001a\u00020+*\u00020\u00052\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b,\u0010-\u001a\u0019\u00100\u001a\u00020(*\u00020\u00012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101\u001a\u0019\u00102\u001a\u00020+*\u00020\u00052\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b2\u00103\u001a\u0011\u00106\u001a\u000205*\u000204¢\u0006\u0004\b6\u00107\"\u001c\u0010<\u001a\n 9*\u0004\u0018\u000108088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;\"\u001c\u0010A\u001a\u00020\u000e*\u00060=j\u0002`>8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Ljava/io/OutputStream;", "Lokio/a1;", "m", "(Ljava/io/OutputStream;)Lokio/a1;", "Ljava/io/InputStream;", "Lokio/c1;", "r", "(Ljava/io/InputStream;)Lokio/c1;", "Ljava/net/Socket;", "n", "(Ljava/net/Socket;)Lokio/a1;", "s", "(Ljava/net/Socket;)Lokio/c1;", "Ljava/io/File;", "", "append", "l", "(Ljava/io/File;Z)Lokio/a1;", "b", "(Ljava/io/File;)Lokio/a1;", "q", "(Ljava/io/File;)Lokio/c1;", "Ljava/nio/file/Path;", "", "Ljava/nio/file/OpenOption;", "options", "o", "(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Lokio/a1;", "t", "(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Lokio/c1;", "Ljavax/crypto/Cipher;", "cipher", "Lokio/p;", "d", "(Lokio/a1;Ljavax/crypto/Cipher;)Lokio/p;", "Lokio/q;", "e", "(Lokio/c1;Ljavax/crypto/Cipher;)Lokio/q;", "Ljavax/crypto/Mac;", "mac", "Lokio/c0;", "g", "(Lokio/a1;Ljavax/crypto/Mac;)Lokio/c0;", "Lokio/d0;", "i", "(Lokio/c1;Ljavax/crypto/Mac;)Lokio/d0;", "Ljava/security/MessageDigest;", "digest", "f", "(Lokio/a1;Ljava/security/MessageDigest;)Lokio/c0;", "h", "(Lokio/c1;Ljava/security/MessageDigest;)Lokio/d0;", "Ljava/lang/ClassLoader;", "Lokio/v;", "c", "(Ljava/lang/ClassLoader;)Lokio/v;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "Ljava/lang/AssertionError;", "Lkotlin/AssertionError;", "j", "(Ljava/lang/AssertionError;)Z", "isAndroidGetsocknameError", "okio"}, k = 5, mv = {1, 9, 0}, xi = 48, xs = "okio/Okio")
public final /* synthetic */ class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f115903a = Logger.getLogger("okio.Okio");

    @qd.l
    public static final a1 b(@qd.l File file) throws FileNotFoundException {
        Intrinsics.p(file, "<this>");
        return m(new FileOutputStream(file, true));
    }

    @qd.l
    public static final v c(@qd.l ClassLoader classLoader) {
        Intrinsics.p(classLoader, "<this>");
        return new okio.internal.k(classLoader, true, null, 4, null);
    }

    @qd.l
    public static final p d(@qd.l a1 a1Var, @qd.l Cipher cipher) {
        Intrinsics.p(a1Var, "<this>");
        Intrinsics.p(cipher, "cipher");
        return new p(o0.b(a1Var), cipher);
    }

    @qd.l
    public static final q e(@qd.l c1 c1Var, @qd.l Cipher cipher) {
        Intrinsics.p(c1Var, "<this>");
        Intrinsics.p(cipher, "cipher");
        return new q(o0.c(c1Var), cipher);
    }

    @qd.l
    public static final c0 f(@qd.l a1 a1Var, @qd.l MessageDigest digest) {
        Intrinsics.p(a1Var, "<this>");
        Intrinsics.p(digest, "digest");
        return new c0(a1Var, digest);
    }

    @qd.l
    public static final c0 g(@qd.l a1 a1Var, @qd.l Mac mac) {
        Intrinsics.p(a1Var, "<this>");
        Intrinsics.p(mac, "mac");
        return new c0(a1Var, mac);
    }

    @qd.l
    public static final d0 h(@qd.l c1 c1Var, @qd.l MessageDigest digest) {
        Intrinsics.p(c1Var, "<this>");
        Intrinsics.p(digest, "digest");
        return new d0(c1Var, digest);
    }

    @qd.l
    public static final d0 i(@qd.l c1 c1Var, @qd.l Mac mac) {
        Intrinsics.p(c1Var, "<this>");
        Intrinsics.p(mac, "mac");
        return new d0(c1Var, mac);
    }

    public static final boolean j(@qd.l AssertionError assertionError) {
        Intrinsics.p(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? StringsKt.n3(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    @JvmOverloads
    @qd.l
    public static final a1 k(@qd.l File file) throws FileNotFoundException {
        Intrinsics.p(file, "<this>");
        return p(file, false, 1, null);
    }

    @JvmOverloads
    @qd.l
    public static final a1 l(@qd.l File file, boolean z10) throws FileNotFoundException {
        Intrinsics.p(file, "<this>");
        return m(new FileOutputStream(file, z10));
    }

    @qd.l
    public static final a1 m(@qd.l OutputStream outputStream) {
        Intrinsics.p(outputStream, "<this>");
        return new r0(outputStream, new f1());
    }

    @qd.l
    public static final a1 n(@qd.l Socket socket) throws IOException {
        Intrinsics.p(socket, "<this>");
        b1 b1Var = new b1(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.o(outputStream, "getOutputStream(...)");
        return b1Var.E(new r0(outputStream, b1Var));
    }

    @qd.l
    public static final a1 o(@qd.l Path path, @qd.l OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(outputStreamNewOutputStream, "newOutputStream(...)");
        return m(outputStreamNewOutputStream);
    }

    public static a1 p(File file, boolean z10, int i10, Object obj) throws FileNotFoundException {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return l(file, z10);
    }

    @qd.l
    public static final c1 q(@qd.l File file) throws FileNotFoundException {
        Intrinsics.p(file, "<this>");
        return new f0(new FileInputStream(file), f1.f115747f);
    }

    @qd.l
    public static final c1 r(@qd.l InputStream inputStream) {
        Intrinsics.p(inputStream, "<this>");
        return new f0(inputStream, new f1());
    }

    @qd.l
    public static final c1 s(@qd.l Socket socket) throws IOException {
        Intrinsics.p(socket, "<this>");
        b1 b1Var = new b1(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.o(inputStream, "getInputStream(...)");
        return b1Var.F(new f0(inputStream, b1Var));
    }

    @qd.l
    public static final c1 t(@qd.l Path path, @qd.l OpenOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        InputStream inputStreamNewInputStream = Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(inputStreamNewInputStream, "newInputStream(...)");
        return r(inputStreamNewInputStream);
    }
}