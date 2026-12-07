package kb;

import android.text.TextUtils;
import com.sand.common.SSLHelper;
import com.sand.server.http.HttpException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

/* JADX INFO: compiled from: SSLSocketFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f107718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private char[] f107719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char[] f107720c;

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.server.http.HttpException */
    public b(InputStream inputStream, String str, String str2) throws HttpException {
        if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new HttpException("Illegal Params.");
        }
        try {
            this.f107718a = c(inputStream);
            this.f107719b = str.toCharArray();
            this.f107720c = str2.toCharArray();
        } catch (IOException e10) {
            e10.printStackTrace();
            throw new HttpException("CreateCopyStream err:" + e10.getMessage());
        }
    }

    private InputStream c(InputStream inputStream) throws IOException {
        int iAvailable = inputStream.available();
        byte[] bArr = new byte[iAvailable];
        int i10 = 0;
        while (i10 < iAvailable) {
            int i11 = inputStream.read(bArr, i10, iAvailable - i10);
            if (i11 <= 0) {
                break;
            }
            i10 += i11;
        }
        if (i10 == iAvailable) {
            return new ByteArrayInputStream(bArr);
        }
        throw new IOException("Can't Copy Stream!");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.server.http.HttpException */
    private KeyManager[] d() throws HttpException {
        try {
            KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance("X509");
            keyManagerFactory.init(g(), this.f107720c);
            return keyManagerFactory.getKeyManagers();
        } catch (KeyStoreException e10) {
            e10.printStackTrace();
            throw new HttpException("getKeyManagers");
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            throw new HttpException("getKeyManagers");
        } catch (UnrecoverableKeyException e12) {
            e12.printStackTrace();
            throw new HttpException("getKeyManagers");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.server.http.HttpException */
    private SSLContext e() throws HttpException {
        try {
            SSLContext sSLContext = SSLContext.getInstance(SSLHelper.getSSLAlgorithm());
            sSLContext.init(d(), f(), null);
            return sSLContext;
        } catch (KeyManagementException e10) {
            e10.printStackTrace();
            throw new HttpException("getSSLContext");
        } catch (HttpException e11) {
            e11.printStackTrace();
            throw new HttpException("getSSLContext");
        } catch (NoSuchAlgorithmException e12) {
            e12.printStackTrace();
            throw new HttpException("getSSLContext");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.server.http.HttpException */
    private TrustManager[] f() throws HttpException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            trustManagerFactory.init(h());
            return trustManagerFactory.getTrustManagers();
        } catch (KeyStoreException e10) {
            e10.printStackTrace();
            throw new HttpException("getTrustManagers");
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            throw new HttpException("getTrustManagers");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.server.http.HttpException */
    private KeyStore g() throws HttpException {
        try {
            KeyStore keyStore = KeyStore.getInstance("bks");
            this.f107718a.mark(2048);
            keyStore.load(this.f107718a, this.f107719b);
            return keyStore;
        } catch (Exception e10) {
            throw new HttpException("loadKeyManagerStore: " + e10.getMessage());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.server.http.HttpException */
    private KeyStore h() throws HttpException {
        try {
            KeyStore keyStore = KeyStore.getInstance("bks");
            this.f107718a.reset();
            keyStore.load(this.f107718a, this.f107719b);
            return keyStore;
        } catch (Exception e10) {
            throw new HttpException("loadTrustManagerStore: " + e10.getMessage());
        }
    }

    @Override // kb.c
    public Socket a(ServerSocket serverSocket) throws IOException {
        SSLSocket sSLSocket = (SSLSocket) serverSocket.accept();
        sSLSocket.setTcpNoDelay(true);
        sSLSocket.setSoLinger(false, 0);
        sSLSocket.startHandshake();
        return sSLSocket;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.server.http.HttpException */
    @Override // kb.c
    public ServerSocket b(int i10) throws HttpException {
        try {
            return e().getServerSocketFactory().createServerSocket(i10, 0);
        } catch (IOException e10) {
            e10.printStackTrace();
            throw new HttpException("createServerSocket: " + e10.getMessage());
        }
    }
}