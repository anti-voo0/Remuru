package org.apache.commons.io.input;

import androidx.camera.camera2.internal.q2;
import androidx.camera.camera2.internal.y4;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: XmlStreamReader.java */
/* JADX INFO: loaded from: classes7.dex */
public class x extends Reader implements AutoCloseable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f116220d = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Reader f116239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f116240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f116241c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f116221e = "UTF-8";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f116222f = "US-ASCII";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f116223g = "UTF-16BE";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f116224h = "UTF-16LE";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f116225i = "UTF-32BE";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f116226j = "UTF-32LE";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f116227k = "UTF-16";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f116228l = "UTF-32";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f116229m = "CP1047";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f116234r = "Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f116235s = "Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] unknown BOM";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f116236t = "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], BOM must be NULL";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f116237u = "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], encoding mismatch";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f116238v = "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], Invalid MIME";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final org.apache.commons.io.a[] f116230n = {org.apache.commons.io.a.f116013d, org.apache.commons.io.a.f116014e, org.apache.commons.io.a.f116015f, org.apache.commons.io.a.f116016g, org.apache.commons.io.a.f116017h};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final org.apache.commons.io.a[] f116231o = {new org.apache.commons.io.a("UTF-8", 60, 63, 120, 109), new org.apache.commons.io.a("UTF-16BE", 0, 60, 0, 63), new org.apache.commons.io.a("UTF-16LE", 60, 0, 63, 0), new org.apache.commons.io.a("UTF-32BE", 0, 0, 0, 60, 0, 0, 0, 63, 0, 0, 0, 120, 0, 0, 0, 109), new org.apache.commons.io.a("UTF-32LE", 60, 0, 0, 0, 63, 0, 0, 0, 120, 0, 0, 0, 109, 0, 0, 0), new org.apache.commons.io.a("CP1047", 76, org.objectweb.asm.w.X1, org.objectweb.asm.w.f117646b3, org.objectweb.asm.w.I2)};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pattern f116232p = Pattern.compile("charset=[\"']?([.[^; \"']]*)[\"']?");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f116233q = Pattern.compile("<\\?xml.*encoding[\\s]*=[\\s]*((?:\".[^\"]*\")|(?:'.[^']*'))", 8);

    public x(File file) throws IOException {
        this(new FileInputStream(file));
    }

    private String c(b bVar, b bVar2, String str, boolean z10) throws IOException {
        String strF = bVar.f();
        String strF2 = bVar2.f();
        try {
            return a(str, strF, strF2, k(bVar2, strF2), z10);
        } catch (XmlStreamReaderException e10) {
            if (z10) {
                return d(str, e10);
            }
            throw e10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String d(String str, XmlStreamReaderException xmlStreamReaderException) throws IOException {
        x xVar;
        String strD;
        if (str == null || !str.startsWith("text/html")) {
            xVar = this;
        } else {
            try {
                xVar = this;
                try {
                    return xVar.a(q2.a("text/xml", str.substring(9)), xmlStreamReaderException.a(), xmlStreamReaderException.e(), xmlStreamReaderException.d(), true);
                } catch (XmlStreamReaderException e10) {
                    e = e10;
                    xmlStreamReaderException = e;
                    strD = xmlStreamReaderException.d();
                    if (strD == null) {
                    }
                    if (strD == null) {
                    }
                }
            } catch (XmlStreamReaderException e11) {
                e = e11;
                xVar = this;
            }
        }
        strD = xmlStreamReaderException.d();
        if (strD == null) {
            strD = xmlStreamReaderException.b();
        }
        if (strD == null) {
            return strD;
        }
        String str2 = xVar.f116241c;
        return str2 == null ? "UTF-8" : str2;
    }

    private String e(b bVar, b bVar2, boolean z10) throws IOException {
        String strF = bVar.f();
        String strF2 = bVar2.f();
        try {
            return b(strF, strF2, k(bVar2, strF2));
        } catch (XmlStreamReaderException e10) {
            if (z10) {
                return d(null, e10);
            }
            throw e10;
        }
    }

    static String f(String str) {
        int iIndexOf;
        if (str != null && (iIndexOf = str.indexOf(";")) > -1) {
            Matcher matcher = f116232p.matcher(str.substring(iIndexOf + 1));
            String strGroup = matcher.find() ? matcher.group(1) : null;
            if (strGroup != null) {
                return strGroup.toUpperCase(Locale.US);
            }
        }
        return null;
    }

    static String g(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(";");
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        return str.trim();
    }

    private static String k(InputStream inputStream, String str) throws IOException {
        if (str != null) {
            byte[] bArr = new byte[4096];
            inputStream.mark(4096);
            int i10 = inputStream.read(bArr, 0, 4096);
            String str2 = null;
            int i11 = 4096;
            int i12 = 0;
            int iIndexOf = -1;
            while (i10 != -1 && iIndexOf == -1 && i12 < 4096) {
                i12 += i10;
                i11 -= i10;
                i10 = inputStream.read(bArr, i12, i11);
                str2 = new String(bArr, 0, i12, str);
                iIndexOf = str2.indexOf(62);
            }
            if (iIndexOf == -1) {
                if (i10 == -1) {
                    throw new IOException("Unexpected end of XML stream");
                }
                throw new IOException(y4.a("XML prolog or ROOT element not found on first ", i12, " bytes"));
            }
            if (i12 > 0) {
                inputStream.reset();
                BufferedReader bufferedReader = new BufferedReader(new StringReader(str2.substring(0, iIndexOf + 1)));
                StringBuffer stringBuffer = new StringBuffer();
                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                    stringBuffer.append(line);
                }
                Matcher matcher = f116233q.matcher(stringBuffer);
                if (matcher.find()) {
                    return androidx.core.content.g.a(matcher.group(1).toUpperCase(), 1, 1);
                }
            }
        }
        return null;
    }

    static boolean o(String str) {
        if (str == null) {
            return false;
        }
        if (str.equals("application/xml") || str.equals("application/xml-dtd") || str.equals("application/xml-external-parsed-entity")) {
            return true;
        }
        return str.startsWith("application/") && str.endsWith("+xml");
    }

    static boolean p(String str) {
        if (str == null) {
            return false;
        }
        if (str.equals("text/xml") || str.equals("text/xml-external-parsed-entity")) {
            return true;
        }
        return str.startsWith("text/") && str.endsWith("+xml");
    }

    String a(String str, String str2, String str3, String str4, boolean z10) throws IOException {
        if (z10 && str4 != null) {
            return str4;
        }
        String strG = g(str);
        String strF = f(str);
        boolean zO = o(strG);
        boolean zP = p(strG);
        if (!zO && !zP) {
            throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], Invalid MIME", strG, strF, str2, str3, str4), strG, strF, str2, str3, str4);
        }
        if (strF == null) {
            if (zO) {
                return b(str2, str3, str4);
            }
            String str5 = this.f116241c;
            return str5 == null ? "US-ASCII" : str5;
        }
        if (strF.equals("UTF-16BE") || strF.equals("UTF-16LE")) {
            if (str2 != null) {
                throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], BOM must be NULL", strG, strF, str2, str3, str4), strG, strF, str2, str3, str4);
            }
        } else {
            if (strF.equals("UTF-16")) {
                if (str2 == null || !str2.startsWith("UTF-16")) {
                    throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], encoding mismatch", strG, strF, str2, str3, str4), strG, strF, str2, str3, str4);
                }
                return str2;
            }
            if (strF.equals("UTF-32BE") || strF.equals("UTF-32LE")) {
                if (str2 != null) {
                    throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], BOM must be NULL", strG, strF, str2, str3, str4), strG, strF, str2, str3, str4);
                }
            } else if (strF.equals("UTF-32")) {
                if (str2 == null || !str2.startsWith("UTF-32")) {
                    throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], encoding mismatch", strG, strF, str2, str3, str4), strG, strF, str2, str3, str4);
                }
                return str2;
            }
        }
        return strF;
    }

    String b(String str, String str2, String str3) throws IOException {
        if (str == null) {
            if (str2 != null && str3 != null) {
                return (str3.equals("UTF-16") && (str2.equals("UTF-16BE") || str2.equals("UTF-16LE"))) ? str2 : str3;
            }
            String str4 = this.f116241c;
            return str4 == null ? "UTF-8" : str4;
        }
        if (str.equals("UTF-8")) {
            if (str2 != null && !str2.equals("UTF-8")) {
                throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
            }
            if (str3 != null && !str3.equals("UTF-8")) {
                throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
            }
        } else if (str.equals("UTF-16BE") || str.equals("UTF-16LE")) {
            if (str2 != null && !str2.equals(str)) {
                throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
            }
            if (str3 != null && !str3.equals("UTF-16") && !str3.equals(str)) {
                throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
            }
        } else {
            if (!str.equals("UTF-32BE") && !str.equals("UTF-32LE")) {
                throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] unknown BOM", str, str2, str3), str, str2, str3);
            }
            if (str2 != null && !str2.equals(str)) {
                throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
            }
            if (str3 != null && !str3.equals("UTF-32") && !str3.equals(str)) {
                throw new XmlStreamReaderException(MessageFormat.format("Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch", str, str2, str3), str, str2, str3);
            }
        }
        return str;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f116239a.close();
    }

    public String h() {
        return this.f116241c;
    }

    public String i() {
        return this.f116240b;
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) throws IOException {
        return this.f116239a.read(cArr, i10, i11);
    }

    public x(InputStream inputStream) throws IOException {
        this(inputStream, true, (String) null);
    }

    public x(InputStream inputStream, boolean z10) throws IOException {
        this(inputStream, z10, (String) null);
    }

    public x(InputStream inputStream, boolean z10, String str) throws IOException {
        this.f116241c = str;
        b bVar = new b(new BufferedInputStream(inputStream, 4096), false, f116230n);
        b bVar2 = new b(bVar, true, f116231o);
        String strE = e(bVar, bVar2, z10);
        this.f116240b = strE;
        this.f116239a = new InputStreamReader(bVar2, strE);
    }

    public x(URL url) throws IOException {
        this(url.openConnection(), (String) null);
    }

    public x(URLConnection uRLConnection, String str) throws IOException {
        this.f116241c = str;
        String contentType = uRLConnection.getContentType();
        b bVar = new b(new BufferedInputStream(uRLConnection.getInputStream(), 4096), false, f116230n);
        b bVar2 = new b(bVar, true, f116231o);
        if (!(uRLConnection instanceof HttpURLConnection) && contentType == null) {
            this.f116240b = e(bVar, bVar2, true);
        } else {
            this.f116240b = c(bVar, bVar2, contentType, true);
        }
        this.f116239a = new InputStreamReader(bVar2, this.f116240b);
    }

    public x(InputStream inputStream, String str, boolean z10, String str2) throws IOException {
        this.f116241c = str2;
        b bVar = new b(new BufferedInputStream(inputStream, 4096), false, f116230n);
        b bVar2 = new b(bVar, true, f116231o);
        String strC = c(bVar, bVar2, str, z10);
        this.f116240b = strC;
        this.f116239a = new InputStreamReader(bVar2, strC);
    }

    public x(InputStream inputStream, String str) throws IOException {
        this(inputStream, str, true, null);
    }

    public x(InputStream inputStream, String str, boolean z10) throws IOException {
        this(inputStream, str, z10, null);
    }
}