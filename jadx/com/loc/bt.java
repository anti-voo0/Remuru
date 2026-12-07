package com.loc;

import android.content.Context;
import android.net.SSLSessionCache;
import android.os.Build;
import com.loc.n;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: MySSLSocketFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public final class bt extends SSLSocketFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLSocketFactory f91773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f91774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SSLContext f91775c;

    public bt(Context context, SSLContext sSLContext) {
        if (context != null) {
            try {
                this.f91774b = context.getApplicationContext();
            } catch (Throwable th) {
                try {
                    aw.b(th, "myssl", "<init>");
                    try {
                        if (this.f91775c == null) {
                            this.f91775c = SSLContext.getDefault();
                        }
                    } catch (Throwable th2) {
                        aw.b(th2, "myssl", "<init2>");
                    }
                    try {
                        if (this.f91773a == null) {
                            this.f91773a = (SSLSocketFactory) SSLSocketFactory.getDefault();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        aw.b(th3, "myssl", "<init3>");
                        return;
                    }
                } finally {
                }
            }
        }
        this.f91775c = sSLContext;
        if (sSLContext != null) {
            this.f91773a = sSLContext.getSocketFactory();
        }
        try {
            if (this.f91775c == null) {
                this.f91775c = SSLContext.getDefault();
            }
        } catch (Throwable th4) {
            aw.b(th4, "myssl", "<init2>");
        }
        try {
            if (this.f91773a == null) {
                this.f91773a = (SSLSocketFactory) SSLSocketFactory.getDefault();
            }
        } catch (Throwable th5) {
            aw.b(th5, "myssl", "<init3>");
        }
    }

    private static Socket a(Socket socket) {
        try {
            if (n.f.f92700b && (socket instanceof SSLSocket)) {
                ((SSLSocket) socket).setEnabledProtocols(new String[]{"TLSv1.2"});
                return socket;
            }
        } catch (Throwable th) {
            aw.b(th, "myssl", "stlv2");
        }
        return socket;
    }

    private static void b(Socket socket) {
        int i10 = Build.VERSION.SDK_INT;
        if (n.f.f92701c && n.f.f92703e && (socket instanceof SSLSocket)) {
            int i11 = n.f.f92704f;
            int i12 = n.f.f92702d;
            if (i11 > i12) {
                i11 = i12;
            }
            if (i11 <= 17 || i10 <= i11) {
                try {
                    socket.getClass().getMethod(y.c("Cc2V0VXNlU2Vzc2lvblRpY2tldHM"), Boolean.TYPE).invoke(socket, Boolean.TRUE);
                } catch (Throwable th) {
                    aw.b(th, "myssl", "sust");
                }
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() throws IOException {
        boolean z10;
        IOException iOException;
        try {
            SSLSocketFactory sSLSocketFactory = this.f91773a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketA = a(sSLSocketFactory.createSocket());
            b(socketA);
            return socketA;
        } finally {
            if (!z10) {
            }
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        try {
            SSLSocketFactory sSLSocketFactory = this.f91773a;
            if (sSLSocketFactory != null) {
                return sSLSocketFactory.getDefaultCipherSuites();
            }
        } catch (Throwable th) {
            aw.b(th, "myssl", "gdcs");
        }
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        try {
            SSLSocketFactory sSLSocketFactory = this.f91773a;
            if (sSLSocketFactory != null) {
                return sSLSocketFactory.getSupportedCipherSuites();
            }
        } catch (Throwable th) {
            aw.b(th, "myssl", "gscs");
        }
        return new String[0];
    }

    public final void a() {
        int i10 = Build.VERSION.SDK_INT;
        if (!n.f.f92701c || this.f91774b == null || this.f91775c == null) {
            return;
        }
        int i11 = n.f.f92702d;
        if (i11 <= 17 || i10 <= i11) {
            SSLSessionCache sSLSessionCache = new SSLSessionCache(this.f91774b);
            if (i10 >= 28) {
                a(sSLSessionCache);
                return;
            }
            try {
                sSLSessionCache.getClass().getMethod(y.c("MaW5zdGFsbA"), SSLSessionCache.class, SSLContext.class).invoke(sSLSessionCache, sSLSessionCache, this.f91775c);
            } catch (Throwable th) {
                aw.b(th, "myssl", "isc1");
                a(sSLSessionCache);
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10) throws IOException {
        try {
            SSLSocketFactory sSLSocketFactory = this.f91773a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketA = a(sSLSocketFactory.createSocket(str, i10));
            b(socketA);
            return socketA;
        } catch (Throwable th) {
            aw.b(th, "myssl", "cs3");
            if (th instanceof UnknownHostException) {
                throw th;
            }
            if (th instanceof IOException) {
                throw th;
            }
            return null;
        }
    }

    private void a(SSLSessionCache sSLSessionCache) {
        SSLContext sSLContext = this.f91775c;
        if (sSLContext == null) {
            return;
        }
        try {
            SSLSessionContext clientSessionContext = sSLContext.getClientSessionContext();
            Field declaredField = sSLSessionCache.getClass().getDeclaredField(y.c("UbVNlc3Npb25DYWNoZQ"));
            declaredField.setAccessible(true);
            Object obj = declaredField.get(sSLSessionCache);
            Method[] methods = clientSessionContext.getClass().getMethods();
            String strC = y.c("Yc2V0UGVyc2lzdGVudENhY2hl");
            for (Method method : methods) {
                if (method.getName().equals(strC)) {
                    method.invoke(clientSessionContext, obj);
                    return;
                }
            }
        } catch (Throwable th) {
            aw.b(th, "myssl", "isc2");
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) throws IOException {
        try {
            SSLSocketFactory sSLSocketFactory = this.f91773a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketA = a(sSLSocketFactory.createSocket(str, i10, inetAddress, i11));
            b(socketA);
            return socketA;
        } catch (Throwable th) {
            aw.b(th, "myssl", "cs4");
            if (th instanceof UnknownHostException) {
                throw th;
            }
            if (th instanceof IOException) {
                throw th;
            }
            return null;
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10) throws IOException {
        boolean z10;
        IOException iOException;
        try {
            SSLSocketFactory sSLSocketFactory = this.f91773a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketA = a(sSLSocketFactory.createSocket(inetAddress, i10));
            b(socketA);
            return socketA;
        } finally {
            if (!z10) {
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) throws IOException {
        boolean z10;
        IOException iOException;
        try {
            SSLSocketFactory sSLSocketFactory = this.f91773a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketA = a(sSLSocketFactory.createSocket(inetAddress, i10, inetAddress2, i11));
            b(socketA);
            return socketA;
        } finally {
            if (!z10) {
            }
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i10, boolean z10) throws IOException {
        boolean z11;
        IOException iOException;
        try {
            SSLSocketFactory sSLSocketFactory = this.f91773a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketA = a(sSLSocketFactory.createSocket(socket, str, i10, z10));
            b(socketA);
            return socketA;
        } finally {
            if (!z11) {
            }
        }
    }
}