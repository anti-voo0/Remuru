package org.apache.commons.io;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.camera.camera2.internal.u;
import androidx.collection.n3;
import androidx.compose.runtime.snapshots.p0;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.CharArrayWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.Selector;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: IOUtils.java */
/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f116257a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char f116258b = '/';

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char f116259c = '\\';

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f116263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f116264h = 4096;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f116265i = 2048;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static char[] f116266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static byte[] f116267k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f116261e = "\n";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f116262f = "\r\n";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char f116260d = File.separatorChar;

    static {
        org.apache.commons.io.output.n nVar = new org.apache.commons.io.output.n(4);
        PrintWriter printWriter = new PrintWriter(nVar);
        printWriter.println();
        f116263g = nVar.toString();
        printWriter.close();
    }

    public static long A(Reader reader, Writer writer, long j10, long j11, char[] cArr) throws IOException {
        long j12 = 0;
        if (j10 > 0) {
            U(reader, j10);
        }
        if (j11 == 0) {
            return 0L;
        }
        int length = cArr.length;
        if (j11 > 0 && j11 < cArr.length) {
            length = (int) j11;
        }
        while (length > 0) {
            int i10 = reader.read(cArr, 0, length);
            if (-1 == i10) {
                break;
            }
            writer.write(cArr, 0, i10);
            j12 += (long) i10;
            if (j11 > 0) {
                length = (int) Math.min(j11 - j12, cArr.length);
            }
        }
        return j12;
    }

    public static String A0(URL url, Charset charset) throws IOException {
        InputStream inputStreamOpenStream = url.openStream();
        try {
            return t0(inputStreamOpenStream, charset);
        } finally {
            inputStreamOpenStream.close();
        }
    }

    public static long B(Reader reader, Writer writer, char[] cArr) throws IOException {
        long j10 = 0;
        while (true) {
            int i10 = reader.read(cArr);
            if (-1 == i10) {
                return j10;
            }
            writer.write(cArr, 0, i10);
            j10 += (long) i10;
        }
    }

    @Deprecated
    public static String B0(byte[] bArr) throws IOException {
        return new String(bArr);
    }

    public static n C(InputStream inputStream, String str) throws IOException {
        return D(inputStream, b.a(str));
    }

    public static String C0(byte[] bArr, String str) throws IOException {
        return new String(bArr, b.a(str));
    }

    public static n D(InputStream inputStream, Charset charset) throws IOException {
        return new n(new InputStreamReader(inputStream, b.b(charset)));
    }

    public static void D0(CharSequence charSequence, OutputStream outputStream) throws IOException {
        F0(charSequence, outputStream, Charset.defaultCharset());
    }

    public static n E(Reader reader) {
        return new n(reader);
    }

    public static void E0(CharSequence charSequence, OutputStream outputStream, String str) throws IOException {
        F0(charSequence, outputStream, b.a(str));
    }

    public static int F(InputStream inputStream, byte[] bArr) throws IOException {
        return G(inputStream, bArr, 0, bArr.length);
    }

    public static void F0(CharSequence charSequence, OutputStream outputStream, Charset charset) throws IOException {
        if (charSequence != null) {
            J0(charSequence.toString(), outputStream, charset);
        }
    }

    public static int G(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
        if (i11 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Length must not be negative: ", i11));
        }
        int i12 = i11;
        while (i12 > 0) {
            int i13 = inputStream.read(bArr, (i11 - i12) + i10, i12);
            if (-1 == i13) {
                break;
            }
            i12 -= i13;
        }
        return i11 - i12;
    }

    public static void G0(CharSequence charSequence, Writer writer) throws IOException {
        if (charSequence != null) {
            K0(charSequence.toString(), writer);
        }
    }

    public static int H(Reader reader, char[] cArr) throws IOException {
        return I(reader, cArr, 0, cArr.length);
    }

    public static void H0(String str, OutputStream outputStream) throws IOException {
        J0(str, outputStream, Charset.defaultCharset());
    }

    public static int I(Reader reader, char[] cArr, int i10, int i11) throws IOException {
        if (i11 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Length must not be negative: ", i11));
        }
        int i12 = i11;
        while (i12 > 0) {
            int i13 = reader.read(cArr, (i11 - i12) + i10, i12);
            if (-1 == i13) {
                break;
            }
            i12 -= i13;
        }
        return i11 - i12;
    }

    public static void I0(String str, OutputStream outputStream, String str2) throws IOException {
        J0(str, outputStream, b.a(str2));
    }

    public static void J(InputStream inputStream, byte[] bArr) throws IOException {
        K(inputStream, bArr, 0, bArr.length);
    }

    public static void J0(String str, OutputStream outputStream, Charset charset) throws IOException {
        if (str != null) {
            outputStream.write(str.getBytes(b.b(charset)));
        }
    }

    public static void K(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
        int iG = G(inputStream, bArr, i10, i11);
        if (iG != i11) {
            throw new EOFException(androidx.compose.foundation.text.input.j.a("Length to read: ", i11, " actual: ", iG));
        }
    }

    public static void K0(String str, Writer writer) throws IOException {
        if (str != null) {
            writer.write(str);
        }
    }

    public static void L(Reader reader, char[] cArr) throws IOException {
        M(reader, cArr, 0, cArr.length);
    }

    @Deprecated
    public static void L0(StringBuffer stringBuffer, OutputStream outputStream) throws IOException {
        M0(stringBuffer, outputStream, null);
    }

    public static void M(Reader reader, char[] cArr, int i10, int i11) throws IOException {
        int I = I(reader, cArr, i10, i11);
        if (I != i11) {
            throw new EOFException(androidx.compose.foundation.text.input.j.a("Length to read: ", i11, " actual: ", I));
        }
    }

    @Deprecated
    public static void M0(StringBuffer stringBuffer, OutputStream outputStream, String str) throws IOException {
        if (stringBuffer != null) {
            outputStream.write(stringBuffer.toString().getBytes(b.a(str)));
        }
    }

    public static List<String> N(InputStream inputStream) throws IOException {
        return P(inputStream, Charset.defaultCharset());
    }

    @Deprecated
    public static void N0(StringBuffer stringBuffer, Writer writer) throws IOException {
        if (stringBuffer != null) {
            writer.write(stringBuffer.toString());
        }
    }

    public static List<String> O(InputStream inputStream, String str) throws IOException {
        return P(inputStream, b.a(str));
    }

    public static void O0(byte[] bArr, OutputStream outputStream) throws IOException {
        if (bArr != null) {
            outputStream.write(bArr);
        }
    }

    public static List<String> P(InputStream inputStream, Charset charset) throws IOException {
        return Q(new InputStreamReader(inputStream, b.b(charset)));
    }

    public static void P0(byte[] bArr, Writer writer) throws IOException {
        R0(bArr, writer, Charset.defaultCharset());
    }

    public static List<String> Q(Reader reader) throws IOException {
        BufferedReader bufferedReaderW = W(reader);
        ArrayList arrayList = new ArrayList();
        for (String line = bufferedReaderW.readLine(); line != null; line = bufferedReaderW.readLine()) {
            arrayList.add(line);
        }
        return arrayList;
    }

    public static void Q0(byte[] bArr, Writer writer, String str) throws IOException {
        R0(bArr, writer, b.a(str));
    }

    public static long R(InputStream inputStream, long j10) throws IOException {
        if (j10 < 0) {
            throw new IllegalArgumentException(u.a("Skip count must be non-negative, actual: ", j10));
        }
        if (f116267k == null) {
            f116267k = new byte[2048];
        }
        long j11 = j10;
        while (j11 > 0) {
            long j12 = inputStream.read(f116267k, 0, (int) Math.min(j11, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH));
            if (j12 < 0) {
                break;
            }
            j11 -= j12;
        }
        return j10 - j11;
    }

    public static void R0(byte[] bArr, Writer writer, Charset charset) throws IOException {
        if (bArr != null) {
            writer.write(new String(bArr, b.b(charset)));
        }
    }

    public static long S(Reader reader, long j10) throws IOException {
        if (j10 < 0) {
            throw new IllegalArgumentException(u.a("Skip count must be non-negative, actual: ", j10));
        }
        if (f116266j == null) {
            f116266j = new char[2048];
        }
        long j11 = j10;
        while (j11 > 0) {
            long j12 = reader.read(f116266j, 0, (int) Math.min(j11, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH));
            if (j12 < 0) {
                break;
            }
            j11 -= j12;
        }
        return j10 - j11;
    }

    public static void S0(char[] cArr, OutputStream outputStream) throws IOException {
        U0(cArr, outputStream, Charset.defaultCharset());
    }

    public static void T(InputStream inputStream, long j10) throws IOException {
        if (j10 < 0) {
            throw new IllegalArgumentException(u.a("Bytes to skip must not be negative: ", j10));
        }
        long jR = R(inputStream, j10);
        if (jR == j10) {
            return;
        }
        StringBuilder sbA = p0.a("Bytes to skip: ", j10, " actual: ");
        sbA.append(jR);
        throw new EOFException(sbA.toString());
    }

    public static void T0(char[] cArr, OutputStream outputStream, String str) throws IOException {
        U0(cArr, outputStream, b.a(str));
    }

    public static void U(Reader reader, long j10) throws IOException {
        long jS = S(reader, j10);
        if (jS == j10) {
            return;
        }
        StringBuilder sbA = p0.a("Chars to skip: ", j10, " actual: ");
        sbA.append(jS);
        throw new EOFException(sbA.toString());
    }

    public static void U0(char[] cArr, OutputStream outputStream, Charset charset) throws IOException {
        if (cArr != null) {
            outputStream.write(new String(cArr).getBytes(b.b(charset)));
        }
    }

    public static InputStream V(InputStream inputStream) throws IOException {
        return org.apache.commons.io.output.b.d(inputStream);
    }

    public static void V0(char[] cArr, Writer writer) throws IOException {
        if (cArr != null) {
            writer.write(cArr);
        }
    }

    public static BufferedReader W(Reader reader) {
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader);
    }

    public static void W0(Collection<?> collection, String str, OutputStream outputStream) throws IOException {
        Y0(collection, str, outputStream, Charset.defaultCharset());
    }

    public static byte[] X(InputStream inputStream) throws IOException {
        org.apache.commons.io.output.b bVar = new org.apache.commons.io.output.b();
        m(inputStream, bVar);
        return bVar.e();
    }

    public static void X0(Collection<?> collection, String str, OutputStream outputStream, String str2) throws IOException {
        Y0(collection, str, outputStream, b.a(str2));
    }

    public static byte[] Y(InputStream inputStream, int i10) throws IOException {
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Size must be equal or greater than zero: ", i10));
        }
        int i11 = 0;
        if (i10 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i10];
        while (i11 < i10) {
            int i12 = inputStream.read(bArr, i11, i10 - i11);
            if (i12 == -1) {
                break;
            }
            i11 += i12;
        }
        if (i11 == i10) {
            return bArr;
        }
        throw new IOException(androidx.compose.foundation.text.input.j.a("Unexpected readed size. current: ", i11, ", excepted: ", i10));
    }

    public static void Y0(Collection<?> collection, String str, OutputStream outputStream, Charset charset) throws IOException {
        if (collection == null) {
            return;
        }
        if (str == null) {
            str = f116263g;
        }
        Charset charsetB = b.b(charset);
        for (Object obj : collection) {
            if (obj != null) {
                outputStream.write(obj.toString().getBytes(charsetB));
            }
            outputStream.write(str.getBytes(charsetB));
        }
    }

    public static byte[] Z(InputStream inputStream, long j10) throws IOException {
        if (j10 <= n3.f6103c) {
            return Y(inputStream, (int) j10);
        }
        throw new IllegalArgumentException(u.a("Size cannot be greater than Integer max value: ", j10));
    }

    public static void Z0(Collection<?> collection, String str, Writer writer) throws IOException {
        if (collection == null) {
            return;
        }
        if (str == null) {
            str = f116263g;
        }
        for (Object obj : collection) {
            if (obj != null) {
                writer.write(obj.toString());
            }
            writer.write(str);
        }
    }

    public static void a(URLConnection uRLConnection) {
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).disconnect();
        }
    }

    public static byte[] a0(Reader reader) throws IOException {
        return c0(reader, Charset.defaultCharset());
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[] b0(Reader reader, String str) throws IOException {
        return c0(reader, b.a(str));
    }

    public static void c(InputStream inputStream) {
        b(inputStream);
    }

    public static byte[] c0(Reader reader, Charset charset) throws IOException {
        org.apache.commons.io.output.b bVar = new org.apache.commons.io.output.b();
        t(reader, bVar, charset);
        return bVar.e();
    }

    public static void d(OutputStream outputStream) {
        b(outputStream);
    }

    @Deprecated
    public static byte[] d0(String str) throws IOException {
        return str.getBytes();
    }

    public static void e(Reader reader) {
        b(reader);
    }

    public static byte[] e0(URI uri) throws IOException {
        return f0(uri.toURL());
    }

    public static void f(Writer writer) {
        b(writer);
    }

    public static byte[] f0(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        try {
            return g0(uRLConnectionOpenConnection);
        } finally {
            a(uRLConnectionOpenConnection);
        }
    }

    public static void g(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[] g0(URLConnection uRLConnection) throws IOException {
        InputStream inputStream = uRLConnection.getInputStream();
        try {
            return X(inputStream);
        } finally {
            inputStream.close();
        }
    }

    public static void h(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
    }

    public static char[] h0(InputStream inputStream) throws IOException {
        return j0(inputStream, Charset.defaultCharset());
    }

    public static void i(Selector selector) {
        if (selector != null) {
            try {
                selector.close();
            } catch (IOException unused) {
            }
        }
    }

    public static char[] i0(InputStream inputStream, String str) throws IOException {
        return j0(inputStream, b.a(str));
    }

    public static boolean j(InputStream inputStream, InputStream inputStream2) throws IOException {
        if (!(inputStream instanceof BufferedInputStream)) {
            inputStream = new BufferedInputStream(inputStream);
        }
        if (!(inputStream2 instanceof BufferedInputStream)) {
            inputStream2 = new BufferedInputStream(inputStream2);
        }
        for (int i10 = inputStream.read(); -1 != i10; i10 = inputStream.read()) {
            if (i10 != inputStream2.read()) {
                return false;
            }
        }
        return inputStream2.read() == -1;
    }

    public static char[] j0(InputStream inputStream, Charset charset) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        q(inputStream, charArrayWriter, charset);
        return charArrayWriter.toCharArray();
    }

    public static boolean k(Reader reader, Reader reader2) throws IOException {
        BufferedReader bufferedReaderW = W(reader);
        BufferedReader bufferedReaderW2 = W(reader2);
        for (int i10 = bufferedReaderW.read(); -1 != i10; i10 = bufferedReaderW.read()) {
            if (i10 != bufferedReaderW2.read()) {
                return false;
            }
        }
        return bufferedReaderW2.read() == -1;
    }

    public static char[] k0(Reader reader) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        n(reader, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    public static boolean l(Reader reader, Reader reader2) throws IOException {
        BufferedReader bufferedReaderW = W(reader);
        BufferedReader bufferedReaderW2 = W(reader2);
        String line = bufferedReaderW.readLine();
        String line2 = bufferedReaderW2.readLine();
        while (line != null && line2 != null && line.equals(line2)) {
            line = bufferedReaderW.readLine();
            line2 = bufferedReaderW2.readLine();
        }
        return line == null ? line2 == null : line.equals(line2);
    }

    public static InputStream l0(CharSequence charSequence) {
        return n0(charSequence, Charset.defaultCharset());
    }

    public static int m(InputStream inputStream, OutputStream outputStream) throws IOException {
        long jU = u(inputStream, outputStream);
        if (jU > n3.f6103c) {
            return -1;
        }
        return (int) jU;
    }

    public static InputStream m0(CharSequence charSequence, String str) throws IOException {
        return n0(charSequence, b.a(str));
    }

    public static int n(Reader reader, Writer writer) throws IOException {
        long jY = y(reader, writer);
        if (jY > n3.f6103c) {
            return -1;
        }
        return (int) jY;
    }

    public static InputStream n0(CharSequence charSequence, Charset charset) {
        return q0(charSequence.toString(), charset);
    }

    public static void o(InputStream inputStream, Writer writer) throws IOException {
        q(inputStream, writer, Charset.defaultCharset());
    }

    public static InputStream o0(String str) {
        return q0(str, Charset.defaultCharset());
    }

    public static void p(InputStream inputStream, Writer writer, String str) throws IOException {
        q(inputStream, writer, b.a(str));
    }

    public static InputStream p0(String str, String str2) throws IOException {
        return new ByteArrayInputStream(str.getBytes(b.a(str2)));
    }

    public static void q(InputStream inputStream, Writer writer, Charset charset) throws IOException {
        n(new InputStreamReader(inputStream, b.b(charset)), writer);
    }

    public static InputStream q0(String str, Charset charset) {
        return new ByteArrayInputStream(str.getBytes(b.b(charset)));
    }

    public static void r(Reader reader, OutputStream outputStream) throws IOException {
        t(reader, outputStream, Charset.defaultCharset());
    }

    public static String r0(InputStream inputStream) throws IOException {
        return t0(inputStream, Charset.defaultCharset());
    }

    public static void s(Reader reader, OutputStream outputStream, String str) throws IOException {
        t(reader, outputStream, b.a(str));
    }

    public static String s0(InputStream inputStream, String str) throws IOException {
        return t0(inputStream, b.a(str));
    }

    public static void t(Reader reader, OutputStream outputStream, Charset charset) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, b.b(charset));
        n(reader, outputStreamWriter);
        outputStreamWriter.flush();
    }

    public static String t0(InputStream inputStream, Charset charset) throws IOException {
        org.apache.commons.io.output.n nVar = new org.apache.commons.io.output.n();
        q(inputStream, nVar, charset);
        return nVar.toString();
    }

    public static long u(InputStream inputStream, OutputStream outputStream) throws IOException {
        return x(inputStream, outputStream, new byte[4096]);
    }

    public static String u0(Reader reader) throws IOException {
        org.apache.commons.io.output.n nVar = new org.apache.commons.io.output.n();
        n(reader, nVar);
        return nVar.toString();
    }

    public static long v(InputStream inputStream, OutputStream outputStream, long j10, long j11) throws IOException {
        return w(inputStream, outputStream, j10, j11, new byte[4096]);
    }

    public static String v0(URI uri) throws IOException {
        return x0(uri, Charset.defaultCharset());
    }

    public static long w(InputStream inputStream, OutputStream outputStream, long j10, long j11, byte[] bArr) throws IOException {
        long j12 = 0;
        if (j10 > 0) {
            T(inputStream, j10);
        }
        if (j11 == 0) {
            return 0L;
        }
        int length = bArr.length;
        int iMin = (j11 <= 0 || j11 >= ((long) length)) ? length : (int) j11;
        while (iMin > 0) {
            int i10 = inputStream.read(bArr, 0, iMin);
            if (-1 == i10) {
                break;
            }
            outputStream.write(bArr, 0, i10);
            j12 += (long) i10;
            if (j11 > 0) {
                iMin = (int) Math.min(j11 - j12, length);
            }
        }
        return j12;
    }

    public static String w0(URI uri, String str) throws IOException {
        return x0(uri, b.a(str));
    }

    public static long x(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArr);
            if (-1 == i10) {
                return j10;
            }
            outputStream.write(bArr, 0, i10);
            j10 += (long) i10;
        }
    }

    public static String x0(URI uri, Charset charset) throws IOException {
        return A0(uri.toURL(), b.b(charset));
    }

    public static long y(Reader reader, Writer writer) throws IOException {
        return B(reader, writer, new char[4096]);
    }

    public static String y0(URL url) throws IOException {
        return A0(url, Charset.defaultCharset());
    }

    public static long z(Reader reader, Writer writer, long j10, long j11) throws IOException {
        return A(reader, writer, j10, j11, new char[4096]);
    }

    public static String z0(URL url, String str) throws IOException {
        return A0(url, b.a(str));
    }
}