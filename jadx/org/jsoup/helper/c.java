package org.jsoup.helper;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.SeekableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.jsoup.internal.o;
import org.jsoup.internal.w;
import org.jsoup.nodes.c0;
import org.jsoup.nodes.v;
import org.jsoup.parser.r;
import org.jsoup.parser.s;
import org.jsoup.select.t;

/* JADX INFO: compiled from: DataUtil.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f116727a = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f116728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f116729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f116730d = 5120;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f116731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f116732f = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final org.jsoup.select.k f116733g;

    /* JADX INFO: compiled from: DataUtil.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Charset f116734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        InputStream f116735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.jsoup.nodes.f f116736c;

        a(Charset charset, org.jsoup.nodes.f fVar, InputStream inputStream) {
            this.f116734a = charset;
            this.f116735b = inputStream;
            this.f116736c = fVar;
        }
    }

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        f116728b = charsetForName;
        f116729c = charsetForName.name();
        f116731e = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        f116733g = t.C("meta[http-equiv=content-type], meta[charset]");
    }

    private c() {
    }

    static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static a b(org.jsoup.internal.a aVar, String str, String str2, r rVar) throws IOException {
        c0 c0VarL1;
        String strC = c(aVar);
        if (strC != null) {
            str = strC;
        }
        org.jsoup.nodes.f fVar = null;
        if (str == null) {
            int iF = aVar.f();
            aVar.g(f116730d);
            aVar.mark(f116730d);
            aVar.a(false);
            try {
                try {
                    o oVar = new o(aVar, f116728b);
                    try {
                        org.jsoup.nodes.f fVarO = rVar.o(oVar, str2);
                        aVar.reset();
                        aVar.g(iF);
                        oVar.close();
                        aVar.a(true);
                        org.jsoup.select.h hVarA3 = fVarO.A3(f116733g);
                        int size = hVarA3.size();
                        String strL = null;
                        int i10 = 0;
                        while (i10 < size) {
                            T t10 = hVarA3.get(i10);
                            i10++;
                            org.jsoup.nodes.o oVar2 = (org.jsoup.nodes.o) t10;
                            if (oVar2.e0("http-equiv")) {
                                strL = e(oVar2.l("content"));
                            }
                            if (strL == null && oVar2.e0("charset")) {
                                strL = oVar2.l("charset");
                            }
                            if (strL != null) {
                                break;
                            }
                        }
                        if (strL == null && fVarO.x() > 0) {
                            v vVarW = fVarO.w(0);
                            if (vVarW instanceof c0) {
                                c0VarL1 = (c0) vVarW;
                            } else if (vVarW instanceof org.jsoup.nodes.d) {
                                org.jsoup.nodes.d dVar = (org.jsoup.nodes.d) vVarW;
                                c0VarL1 = dVar.o1() ? dVar.l1() : null;
                            }
                            if (c0VarL1 != null && c0VarL1.o1().equalsIgnoreCase("xml")) {
                                strL = c0VarL1.l("encoding");
                            }
                        }
                        String strR = r(strL);
                        if (strR != null && !strR.equalsIgnoreCase(f116729c)) {
                            str = strR.trim().replaceAll("[\"']", "");
                        } else if (aVar.b()) {
                            aVar.close();
                            fVar = fVarO;
                        }
                    } catch (Throwable th) {
                        try {
                            oVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (UncheckedIOException e10) {
                    throw e10.getCause();
                }
            } catch (Throwable th3) {
                aVar.a(true);
                throw th3;
            }
        } else {
            k.o(str, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
        }
        if (str == null) {
            str = f116729c;
        }
        return new a(str.equals(f116729c) ? f116728b : Charset.forName(str), fVar, aVar);
    }

    private static String c(org.jsoup.internal.a aVar) throws IOException {
        byte[] bArr = new byte[4];
        aVar.mark(4);
        aVar.read(bArr, 0, 4);
        aVar.reset();
        byte b10 = bArr[0];
        if (b10 == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) {
            return "UTF-32";
        }
        if (b10 == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0) {
            return "UTF-32";
        }
        if (b10 == -2 && bArr[1] == -1) {
            return "UTF-16";
        }
        if (b10 == -1 && bArr[1] == -2) {
            return "UTF-16";
        }
        if (b10 != -17 || bArr[1] != -69 || bArr[2] != -65) {
            return null;
        }
        aVar.read(bArr, 0, 3);
        return "UTF-8";
    }

    static ByteBuffer d() {
        return ByteBuffer.allocate(0);
    }

    static String e(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f116727a.matcher(str);
        if (matcher.find()) {
            return r(matcher.group(1).trim().replace("charset=", ""));
        }
        return null;
    }

    public static org.jsoup.nodes.f f(File file, String str, String str2) throws IOException {
        return j(file.toPath(), str, str2);
    }

    public static org.jsoup.nodes.f g(File file, String str, String str2, r rVar) throws IOException {
        return k(file.toPath(), str, str2, rVar);
    }

    public static org.jsoup.nodes.f h(InputStream inputStream, String str, String str2) throws IOException {
        return o(org.jsoup.internal.a.o(inputStream, 0), str, str2, r.e());
    }

    public static org.jsoup.nodes.f i(InputStream inputStream, String str, String str2, r rVar) throws IOException {
        return o(org.jsoup.internal.a.o(inputStream, 0), str, str2, rVar);
    }

    public static org.jsoup.nodes.f j(Path path, String str, String str2) throws IOException {
        return k(path, str, str2, r.e());
    }

    public static org.jsoup.nodes.f k(Path path, String str, String str2, r rVar) throws IOException {
        return o(m(path), str, str2, rVar);
    }

    static String l() {
        StringBuilder sbE = w.e();
        Random random = new Random();
        for (int i10 = 0; i10 < 32; i10++) {
            char[] cArr = f116731e;
            sbE.append(cArr[random.nextInt(cArr.length)]);
        }
        return w.x(sbE);
    }

    private static org.jsoup.internal.a m(Path path) throws IOException {
        SeekableByteChannel seekableByteChannelNewByteChannel = Files.newByteChannel(path, new OpenOption[0]);
        InputStream inputStreamNewInputStream = Channels.newInputStream(seekableByteChannelNewByteChannel);
        String strA = org.jsoup.internal.g.a(path.getFileName().toString());
        if (strA.endsWith(".gz") || strA.endsWith(".z")) {
            try {
                boolean z10 = inputStreamNewInputStream.read() == 31 && inputStreamNewInputStream.read() == 139;
                seekableByteChannelNewByteChannel.position(0L);
                if (z10) {
                    inputStreamNewInputStream = new GZIPInputStream(inputStreamNewInputStream);
                }
            } catch (IOException e10) {
                inputStreamNewInputStream.close();
                throw e10;
            }
        }
        return org.jsoup.internal.a.o(inputStreamNewInputStream, 0);
    }

    static org.jsoup.nodes.f n(a aVar, String str, r rVar) throws IOException {
        org.jsoup.nodes.f fVar = aVar.f116736c;
        if (fVar != null) {
            return fVar;
        }
        InputStream inputStream = aVar.f116735b;
        k.q(inputStream);
        Charset charset = aVar.f116734a;
        o oVar = new o(inputStream, charset);
        try {
            try {
                org.jsoup.nodes.f fVarO = rVar.o(oVar, str);
                fVarO.E4().c(charset);
                if (!charset.canEncode()) {
                    fVarO.p4(f116728b);
                }
                oVar.close();
                return fVarO;
            } catch (UncheckedIOException e10) {
                throw e10.getCause();
            }
        } catch (Throwable th) {
            try {
                oVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static org.jsoup.nodes.f o(org.jsoup.internal.a aVar, String str, String str2, r rVar) throws IOException {
        a aVarB;
        if (aVar == null) {
            return new org.jsoup.nodes.f(str2);
        }
        try {
            aVarB = b(aVar, str, str2, rVar);
            try {
                org.jsoup.nodes.f fVarN = n(aVarB, str2, rVar);
                aVarB.f116735b.close();
                return fVarN;
            } catch (Throwable th) {
                th = th;
                if (aVarB != null) {
                    aVarB.f116735b.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            aVarB = null;
        }
    }

    public static ByteBuffer p(InputStream inputStream, int i10) throws IOException {
        return org.jsoup.internal.a.i(inputStream, i10);
    }

    public static s q(Path path, Charset charset, String str, r rVar) throws IOException {
        s sVar = new s(rVar);
        try {
            a aVarB = b(m(path), charset != null ? charset.name() : null, str, rVar);
            sVar.i(new o(aVarB.f116735b, aVarB.f116734a), str);
            return sVar;
        } catch (IOException e10) {
            sVar.close();
            throw e10;
        }
    }

    private static String r(String str) {
        if (str != null && str.length() != 0) {
            String strReplaceAll = str.trim().replaceAll("[\"']", "");
            try {
                if (Charset.isSupported(strReplaceAll)) {
                    return strReplaceAll;
                }
                String upperCase = strReplaceAll.toUpperCase(Locale.ENGLISH);
                if (Charset.isSupported(upperCase)) {
                    return upperCase;
                }
            } catch (IllegalCharsetNameException unused) {
            }
        }
        return null;
    }
}