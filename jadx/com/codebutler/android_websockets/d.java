package com.codebutler.android_websockets;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.codebutler.android_websockets.HybiParser;
import com.sand.common.Pref;
import com.sand.common.SSLHelper;
import com.sand.common.TlsCompatibleSocketFactory;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.URI;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.Header;
import org.apache.http.NameValuePair;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpResponseException;
import org.apache.http.message.BasicLineParser;
import org.apache.http.message.BasicNameValuePair;
import org.apache.log4j.Logger;
import org.apache.log4j.Priority;

/* JADX INFO: compiled from: WebSocketClient.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static X509Certificate[] f76219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Context f76220m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final X509TrustManager f76221n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static TrustManager[] f76222o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private URI f76223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f76224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Socket f76225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Thread f76226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<BasicNameValuePair> f76227e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f76218k = "ssl_certificate_vertify";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Logger f76217j = Logger.getLogger("WebSocketClient");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f76229g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f76230h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f76231i = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HybiParser f76228f = new HybiParser(this);

    /* JADX INFO: compiled from: WebSocketClient.java */
    class a implements X509TrustManager {
        a() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            if (x509CertificateArr == null || x509CertificateArr.length == 0) {
                throw new CertificateException("Certificate chain is invalid.");
            }
            if (str == null || str.length() == 0) {
                throw new CertificateException("Authentication type is invalid.");
            }
            if (d.f76220m == null || Pref.iGetInt("ssl_certificate_vertify", d.f76220m, -1) != 1) {
                return;
            }
            boolean z10 = false;
            for (X509Certificate x509Certificate : x509CertificateArr) {
                if (x509Certificate.getSubjectDN().toString().contains("*.airdroid.com")) {
                    d.f76219l = new X509Certificate[]{x509Certificate};
                    x509Certificate.checkValidity();
                    z10 = true;
                }
            }
            if (!z10) {
                throw new CertificateException("Authentication is failed");
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return d.f76219l;
        }
    }

    /* JADX INFO: compiled from: WebSocketClient.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger logger;
            StringBuilder sb2;
            try {
                try {
                    try {
                        try {
                            int port = d.this.f76223a.getPort() != -1 ? d.this.f76223a.getPort() : d.this.f76223a.getScheme().equals("wss") ? 443 : 80;
                            String path = TextUtils.isEmpty(d.this.f76223a.getPath()) ? "/" : d.this.f76223a.getPath();
                            if (!TextUtils.isEmpty(d.this.f76223a.getQuery())) {
                                path = path + "?" + d.this.f76223a.getQuery();
                            }
                            URI uri = new URI(d.this.f76223a.getScheme().equals("wss") ? "https" : "http", d.this.f76223a.getSchemeSpecificPart(), null);
                            d.this.f76225c = (d.this.f76223a.getScheme().equals("wss") ? d.this.t() : SocketFactory.getDefault()).createSocket();
                            if (d.this.f76230h == 0) {
                                d.this.f76230h = Priority.WARN_INT;
                            }
                            d.this.f76225c.connect(new InetSocketAddress(d.this.f76223a.getHost(), port), d.this.f76230h);
                            d.this.f76225c.setKeepAlive(true);
                            d.f76217j.info(Integer.toHexString(d.this.hashCode()) + " socket create " + d.this.f76225c);
                            PrintWriter printWriter = new PrintWriter(d.this.f76225c.getOutputStream());
                            printWriter.print("GET " + path + " HTTP/1.1\r\n");
                            printWriter.print("Upgrade: websocket\r\n");
                            printWriter.print("Connection: Upgrade\r\n");
                            printWriter.print("Host: " + d.this.f76223a.getHost() + "\r\n");
                            printWriter.print("Origin: " + uri.toString() + "\r\n");
                            printWriter.print("Sec-WebSocket-Key: " + d.this.q() + "\r\n");
                            printWriter.print("Sec-WebSocket-Version: 13\r\n");
                            if (d.this.f76227e != null) {
                                for (NameValuePair nameValuePair : d.this.f76227e) {
                                    printWriter.print(String.format("%s: %s\r\n", nameValuePair.getName(), nameValuePair.getValue()));
                                }
                            }
                            printWriter.print("\r\n");
                            printWriter.flush();
                            HybiParser.a aVar = new HybiParser.a(d.this.f76225c.getInputStream());
                            d dVar = d.this;
                            StatusLine statusLineW = dVar.w(dVar.x(aVar));
                            if (statusLineW.getStatusCode() != 101) {
                                throw new HttpResponseException(statusLineW.getStatusCode(), statusLineW.getReasonPhrase());
                            }
                            while (true) {
                                String strX = d.this.x(aVar);
                                if (TextUtils.isEmpty(strX)) {
                                    break;
                                } else {
                                    d.this.v(strX).getName().equals("Sec-WebSocket-Accept");
                                }
                            }
                            if (d.this.f76224b != null) {
                                d.this.f76224b.a();
                            }
                            d.this.f76228f.t(aVar);
                            try {
                                if (d.this.f76225c != null) {
                                    d.this.f76225c.close();
                                    d.this.f76225c = null;
                                }
                            } catch (IOException e10) {
                                e = e10;
                                logger = d.f76217j;
                                sb2 = new StringBuilder();
                                sb2.append(Integer.toHexString(d.this.hashCode()));
                                sb2.append(" ");
                                sb2.append(Log.getStackTraceString(e));
                                logger.error(sb2.toString());
                            }
                        } catch (SocketException e11) {
                            d.f76217j.error(Integer.toHexString(d.this.hashCode()) + " Websocket close!" + e11);
                            if (d.this.f76224b != null) {
                                if (d.this.f76231i) {
                                    d.this.f76224b.c(0, "Disconnect " + e11);
                                } else {
                                    d.this.f76224b.f(0, e11);
                                }
                            }
                            try {
                                if (d.this.f76225c != null) {
                                    d.this.f76225c.close();
                                    d.this.f76225c = null;
                                }
                            } catch (IOException e12) {
                                e = e12;
                                logger = d.f76217j;
                                sb2 = new StringBuilder();
                                sb2.append(Integer.toHexString(d.this.hashCode()));
                                sb2.append(" ");
                                sb2.append(Log.getStackTraceString(e));
                                logger.error(sb2.toString());
                            }
                        }
                    } catch (EOFException e13) {
                        d.f76217j.error(Integer.toHexString(d.this.hashCode()) + " WebSocket EOF! " + e13);
                        if (d.this.f76224b != null) {
                            if (d.this.f76231i) {
                                d.this.f76224b.c(0, "Disconnect " + e13.getClass().getSimpleName());
                            } else {
                                d.this.f76224b.f(0, e13);
                            }
                        }
                        try {
                            if (d.this.f76225c != null) {
                                d.this.f76225c.close();
                                d.this.f76225c = null;
                            }
                        } catch (IOException e14) {
                            e = e14;
                            logger = d.f76217j;
                            sb2 = new StringBuilder();
                            sb2.append(Integer.toHexString(d.this.hashCode()));
                            sb2.append(" ");
                            sb2.append(Log.getStackTraceString(e));
                            logger.error(sb2.toString());
                        }
                    }
                } catch (SSLException e15) {
                    d.f76217j.error(Integer.toHexString(d.this.hashCode()) + " Websocket SSL error!" + e15);
                    if (d.this.f76224b != null) {
                        if (d.this.f76231i) {
                            d.this.f76224b.c(0, "Disconnect " + e15);
                        } else {
                            d.this.f76224b.f(0, e15);
                        }
                    }
                    try {
                        if (d.this.f76225c != null) {
                            d.this.f76225c.close();
                            d.this.f76225c = null;
                        }
                    } catch (IOException e16) {
                        e = e16;
                        logger = d.f76217j;
                        sb2 = new StringBuilder();
                        sb2.append(Integer.toHexString(d.this.hashCode()));
                        sb2.append(" ");
                        sb2.append(Log.getStackTraceString(e));
                        logger.error(sb2.toString());
                    }
                } catch (Exception e17) {
                    d.f76217j.error(Integer.toHexString(d.this.hashCode()) + " WebSocket error " + e17);
                    if (d.this.f76224b != null) {
                        d.this.f76224b.d(e17);
                    }
                    try {
                        if (d.this.f76225c != null) {
                            d.this.f76225c.close();
                            d.this.f76225c = null;
                        }
                    } catch (IOException e18) {
                        e = e18;
                        logger = d.f76217j;
                        sb2 = new StringBuilder();
                        sb2.append(Integer.toHexString(d.this.hashCode()));
                        sb2.append(" ");
                        sb2.append(Log.getStackTraceString(e));
                        logger.error(sb2.toString());
                    }
                }
            } catch (Throwable th) {
                try {
                    if (d.this.f76225c != null) {
                        d.this.f76225c.close();
                        d.this.f76225c = null;
                    }
                } catch (IOException e19) {
                    d.f76217j.error(Integer.toHexString(d.this.hashCode()) + " " + Log.getStackTraceString(e19));
                }
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: WebSocketClient.java */
    public interface c {
        void a();

        void b(String str);

        void c(int i10, String str);

        void d(Exception exc);

        void e(byte[] bArr);

        void f(int i10, Exception exc);
    }

    static {
        a aVar = new a();
        f76221n = aVar;
        f76222o = new X509TrustManager[]{aVar};
    }

    public d(URI uri, c cVar, List<BasicNameValuePair> list, Context context) {
        this.f76223a = uri;
        this.f76224b = cVar;
        this.f76227e = list;
        f76220m = context;
    }

    public static void D(TrustManager[] trustManagerArr) {
        f76222o = trustManagerArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String q() {
        byte[] bArr = new byte[16];
        for (int i10 = 0; i10 < 16; i10++) {
            bArr[i10] = (byte) (Math.random() * 256.0d);
        }
        return com.codebutler.android_websockets.a.f(bArr, 0).trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SSLSocketFactory t() throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance(SSLHelper.getSSLAlgorithm());
        sSLContext.init(null, f76222o, null);
        return new TlsCompatibleSocketFactory(sSLContext.getSocketFactory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Header v(String str) {
        return BasicLineParser.parseHeader(str, new BasicLineParser());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StatusLine w(String str) {
        return BasicLineParser.parseStatusLine(str, new BasicLineParser());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String x(HybiParser.a aVar) throws IOException {
        int i10 = aVar.read();
        if (i10 == -1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("");
        while (i10 != 10) {
            if (i10 != 13) {
                sb2.append((char) i10);
            }
            i10 = aVar.read();
            if (i10 == -1) {
                return null;
            }
        }
        return sb2.toString();
    }

    boolean A(byte[] bArr) {
        try {
            synchronized (this.f76229g) {
                try {
                    Socket socket = this.f76225c;
                    if (socket == null) {
                        f76217j.info("sendFrame socket null");
                        return false;
                    }
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write(bArr);
                    outputStream.flush();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IOException e10) {
            c cVar = this.f76224b;
            if (cVar != null) {
                cVar.d(e10);
            }
            return false;
        }
    }

    public void B(c cVar) {
        this.f76224b = cVar;
    }

    public void C(int i10) {
        this.f76230h = i10;
    }

    public void E(URI uri) {
        this.f76223a = uri;
    }

    public void p() {
        Thread thread = this.f76226d;
        if (thread != null && thread.isAlive()) {
            f76217j.error("Thread is alive.");
            return;
        }
        Thread thread2 = new Thread(new b());
        this.f76226d = thread2;
        thread2.start();
    }

    public void r() throws IOException {
        Socket socket = this.f76225c;
        if (socket != null) {
            this.f76231i = true;
            socket.close();
            this.f76225c = null;
            this.f76231i = false;
        }
    }

    public c s() {
        if (this.f76225c != null) {
            return this.f76224b;
        }
        f76217j.warn("socket is closed, handler return null");
        return null;
    }

    public Socket u() {
        return this.f76225c;
    }

    public boolean y(String str) {
        return A(this.f76228f.h(str));
    }

    public boolean z(byte[] bArr) {
        return A(this.f76228f.j(bArr));
    }
}