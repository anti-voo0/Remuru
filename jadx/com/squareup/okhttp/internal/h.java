package com.squareup.okhttp.internal;

import com.squareup.okhttp.x;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;
import okio.l;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f95009a = e();

    /* JADX INFO: compiled from: Platform.java */
    private static class a extends h {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f95010h = 4000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g<Socket> f95011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g<Socket> f95012c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Method f95013d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Method f95014e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final g<Socket> f95015f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final g<Socket> f95016g;

        public a(g<Socket> gVar, g<Socket> gVar2, Method method, Method method2, g<Socket> gVar3, g<Socket> gVar4) {
            this.f95011b = gVar;
            this.f95012c = gVar2;
            this.f95013d = method;
            this.f95014e = method2;
            this.f95015f = gVar3;
            this.f95016g = gVar4;
        }

        @Override // com.squareup.okhttp.internal.h
        public void c(SSLSocket sSLSocket, String str, List<x> list) {
            if (str != null) {
                this.f95011b.e(sSLSocket, Boolean.TRUE);
                this.f95012c.e(sSLSocket, str);
            }
            g<Socket> gVar = this.f95016g;
            if (gVar == null || !gVar.g(sSLSocket)) {
                return;
            }
            this.f95016g.f(sSLSocket, h.b(list));
        }

        @Override // com.squareup.okhttp.internal.h
        public void d(Socket socket, InetSocketAddress inetSocketAddress, int i10) throws IOException {
            try {
                socket.connect(inetSocketAddress, i10);
            } catch (AssertionError e10) {
                if (!j.p(e10)) {
                    throw e10;
                }
                throw new IOException(e10);
            } catch (SecurityException e11) {
                IOException iOException = new IOException("Exception in connect");
                iOException.initCause(e11);
                throw iOException;
            }
        }

        @Override // com.squareup.okhttp.internal.h
        public String h(SSLSocket sSLSocket) {
            byte[] bArr;
            g<Socket> gVar = this.f95015f;
            if (gVar == null || !gVar.g(sSLSocket) || (bArr = (byte[]) this.f95015f.f(sSLSocket, new Object[0])) == null) {
                return null;
            }
            return new String(bArr, j.f95172c);
        }

        @Override // com.squareup.okhttp.internal.h
        public void i(String str) {
            int iMin;
            int length = str.length();
            int i10 = 0;
            while (i10 < length) {
                int iIndexOf = str.indexOf(10, i10);
                if (iIndexOf == -1) {
                    iIndexOf = length;
                }
                while (true) {
                    iMin = Math.min(iIndexOf, i10 + 4000);
                    str.substring(i10, iMin);
                    if (iMin >= iIndexOf) {
                        break;
                    } else {
                        i10 = iMin;
                    }
                }
                i10 = iMin + 1;
            }
        }

        @Override // com.squareup.okhttp.internal.h
        public void k(Socket socket) throws SocketException {
            Method method = this.f95013d;
            if (method == null) {
                return;
            }
            try {
                method.invoke(null, socket);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(e11.getCause());
            }
        }

        @Override // com.squareup.okhttp.internal.h
        public void l(Socket socket) throws SocketException {
            Method method = this.f95014e;
            if (method == null) {
                return;
            }
            try {
                method.invoke(null, socket);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(e11.getCause());
            }
        }
    }

    /* JADX INFO: compiled from: Platform.java */
    private static class b extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f95017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f95018c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Method f95019d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Class<?> f95020e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Class<?> f95021f;

        public b(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
            this.f95017b = method;
            this.f95018c = method2;
            this.f95019d = method3;
            this.f95020e = cls;
            this.f95021f = cls2;
        }

        @Override // com.squareup.okhttp.internal.h
        public void a(SSLSocket sSLSocket) {
            try {
                this.f95019d.invoke(null, sSLSocket);
            } catch (IllegalAccessException | InvocationTargetException unused) {
                throw new AssertionError();
            }
        }

        @Override // com.squareup.okhttp.internal.h
        public void c(SSLSocket sSLSocket, String str, List<x> list) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                x xVar = list.get(i10);
                if (xVar != x.HTTP_1_0) {
                    arrayList.add(xVar.toString());
                }
            }
            try {
                this.f95017b.invoke(null, sSLSocket, Proxy.newProxyInstance(h.class.getClassLoader(), new Class[]{this.f95020e, this.f95021f}, new c(arrayList)));
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new AssertionError(e10);
            }
        }

        @Override // com.squareup.okhttp.internal.h
        public String h(SSLSocket sSLSocket) {
            try {
                c cVar = (c) Proxy.getInvocationHandler(this.f95018c.invoke(null, sSLSocket));
                if (!cVar.f95023b && cVar.f95024c == null) {
                    d.f94784a.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                    return null;
                }
                if (cVar.f95023b) {
                    return null;
                }
                return cVar.f95024c;
            } catch (IllegalAccessException | InvocationTargetException unused) {
                throw new AssertionError();
            }
        }
    }

    /* JADX INFO: compiled from: Platform.java */
    private static class c implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f95022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f95023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f95024c;

        public c(List<String> list) {
            this.f95022a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = j.f95171b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f95023b = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.f95022a;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    int size = list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f95022a.contains(list.get(i10))) {
                            String str = (String) list.get(i10);
                            this.f95024c = str;
                            return str;
                        }
                    }
                    String str2 = this.f95022a.get(0);
                    this.f95024c = str2;
                    return str2;
                }
            }
            if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            }
            this.f95024c = (String) objArr[0];
            return null;
        }
    }

    static byte[] b(List<x> list) {
        l lVar = new l();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            x xVar = list.get(i10);
            if (xVar != x.HTTP_1_0) {
                lVar.p0(xVar.toString().length());
                lVar.h1(xVar.toString());
            }
        }
        return lVar.L1();
    }

    private static h e() {
        Method method;
        g gVar;
        Method method2;
        try {
            try {
                Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            } catch (ClassNotFoundException unused) {
                try {
                    Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    return new b(cls.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
                } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                    return new h();
                }
            }
        } catch (ClassNotFoundException unused3) {
            Class.forName("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
        }
        g gVar2 = new g(null, "setUseSessionTickets", Boolean.TYPE);
        g gVar3 = null;
        g gVar4 = new g(null, "setHostname", String.class);
        try {
            Class<?> cls2 = Class.forName("android.net.TrafficStats");
            method2 = cls2.getMethod("tagSocket", Socket.class);
            try {
                method = cls2.getMethod("untagSocket", Socket.class);
                try {
                    Class.forName("android.net.Network");
                    gVar = new g(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                    try {
                        gVar3 = new g(null, "setAlpnProtocols", byte[].class);
                    } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused5) {
                    gVar = null;
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused6) {
                method = null;
                gVar = null;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused7) {
            method = null;
            gVar = null;
            method2 = null;
        }
        return new a(gVar2, gVar4, method2, method, gVar, gVar3);
    }

    public static h f() {
        return f95009a;
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void c(SSLSocket sSLSocket, String str, List<x> list) {
    }

    public void d(Socket socket, InetSocketAddress inetSocketAddress, int i10) throws IOException {
        socket.connect(inetSocketAddress, i10);
    }

    public String g() {
        return "OkHttp";
    }

    public String h(SSLSocket sSLSocket) {
        return null;
    }

    public void i(String str) {
        System.out.println(str);
    }

    public void j(String str) {
        System.out.println(str);
    }

    public void k(Socket socket) throws SocketException {
    }

    public void l(Socket socket) throws SocketException {
    }
}