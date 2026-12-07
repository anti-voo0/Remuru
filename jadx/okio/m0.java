package okio;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"okio/n0", "okio/o0", "okio/p0"}, d2 = {}, k = 4, mv = {1, 9, 0}, xi = 48)
public final class m0 {
    @qd.l
    public static final a1 a(@qd.l File file) throws FileNotFoundException {
        return n0.b(file);
    }

    @qd.l
    public static final v b(@qd.l ClassLoader classLoader) {
        return n0.c(classLoader);
    }

    @qd.l
    @JvmName(name = "blackhole")
    public static final a1 c() {
        return new k();
    }

    @qd.l
    public static final m d(@qd.l a1 a1Var) {
        return o0.b(a1Var);
    }

    @qd.l
    public static final n e(@qd.l c1 c1Var) {
        return o0.c(c1Var);
    }

    @qd.l
    public static final p f(@qd.l a1 a1Var, @qd.l Cipher cipher) {
        return n0.d(a1Var, cipher);
    }

    @qd.l
    public static final q g(@qd.l c1 c1Var, @qd.l Cipher cipher) {
        return n0.e(c1Var, cipher);
    }

    @qd.l
    public static final c0 h(@qd.l a1 a1Var, @qd.l MessageDigest messageDigest) {
        return n0.f(a1Var, messageDigest);
    }

    @qd.l
    public static final c0 i(@qd.l a1 a1Var, @qd.l Mac mac) {
        return n0.g(a1Var, mac);
    }

    @qd.l
    public static final d0 j(@qd.l c1 c1Var, @qd.l MessageDigest messageDigest) {
        return n0.h(c1Var, messageDigest);
    }

    @qd.l
    public static final d0 k(@qd.l c1 c1Var, @qd.l Mac mac) {
        return n0.i(c1Var, mac);
    }

    public static final boolean l(@qd.l AssertionError assertionError) {
        return n0.j(assertionError);
    }

    @qd.l
    public static final v m(@qd.l v vVar, @qd.l s0 s0Var) throws IOException {
        return p0.a(vVar, s0Var);
    }

    @JvmOverloads
    @qd.l
    public static final a1 n(@qd.l File file) throws FileNotFoundException {
        return n0.k(file);
    }

    @JvmOverloads
    @qd.l
    public static final a1 o(@qd.l File file, boolean z10) throws FileNotFoundException {
        return n0.l(file, z10);
    }

    @qd.l
    public static final a1 p(@qd.l OutputStream outputStream) {
        return n0.m(outputStream);
    }

    @qd.l
    public static final a1 q(@qd.l Socket socket) throws IOException {
        return n0.n(socket);
    }

    @qd.l
    public static final a1 r(@qd.l Path path, @qd.l OpenOption... openOptionArr) throws IOException {
        return n0.o(path, openOptionArr);
    }

    @qd.l
    public static final c1 t(@qd.l File file) throws FileNotFoundException {
        return n0.q(file);
    }

    @qd.l
    public static final c1 u(@qd.l InputStream inputStream) {
        return n0.r(inputStream);
    }

    @qd.l
    public static final c1 v(@qd.l Socket socket) throws IOException {
        return n0.s(socket);
    }

    @qd.l
    public static final c1 w(@qd.l Path path, @qd.l OpenOption... openOptionArr) throws IOException {
        return n0.t(path, openOptionArr);
    }

    public static final <T extends Closeable, R> R x(T t10, @qd.l Function1<? super T, ? extends R> function1) {
        return (R) o0.d(t10, function1);
    }
}