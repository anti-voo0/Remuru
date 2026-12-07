package com.qiniu.android.dns.local;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import com.qiniu.android.dns.e;
import com.qiniu.android.dns.f;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: AndroidDnsServer.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: com.qiniu.android.dns.local.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidDnsServer.java */
    static class C1004a implements com.qiniu.android.dns.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<InetAddress> f93659b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f93660c = false;

        /* JADX INFO: renamed from: com.qiniu.android.dns.local.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidDnsServer.java */
        class C1005a extends ConnectivityManager.NetworkCallback {
            C1005a() {
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                if (linkProperties != null) {
                    C1004a.this.f93659b.addAll(linkProperties.getDnsServers());
                }
                C1004a.this.f93660c = true;
            }
        }

        @TargetApi(21)
        C1004a(Context context) {
            List<InetAddress> listC = a.c();
            listC = listC == null ? a.b() : listC;
            if (listC != null) {
                this.f93659b.addAll(listC);
                return;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            if (connectivityManager != null) {
                try {
                    connectivityManager.registerNetworkCallback(builder.build(), new C1005a());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }

        @Override // com.qiniu.android.dns.c
        public f[] a(com.qiniu.android.dns.b bVar, e eVar) throws IOException {
            if (this.f93659b.isEmpty() && !this.f93660c) {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            List<InetAddress> list = this.f93659b;
            if (list == null || list.isEmpty()) {
                throw new IOException("cant get local dns server");
            }
            InetAddress inetAddress = this.f93659b.get(0);
            f[] fVarArrA = new b(new com.qiniu.android.dns.dns.e(inetAddress.getHostName())).a(bVar, eVar);
            if (bVar.f93571b) {
                for (f fVar : fVarArrA) {
                    if (!fVar.c()) {
                    }
                }
                throw new DnshijackingException(bVar.f93570a, inetAddress.getHostAddress());
            }
            if (bVar.f93572c != 0) {
                for (f fVar2 : fVarArrA) {
                    if (!fVar2.c() && fVar2.f93648c > bVar.f93572c) {
                        throw new DnshijackingException(bVar.f93570a, inetAddress.getHostAddress(), fVar2.f93648c);
                    }
                }
            }
            return fVarArrA;
        }
    }

    public static com.qiniu.android.dns.c a(Context context) {
        return new C1004a(context);
    }

    public static List<InetAddress> b() {
        int i10;
        String hostAddress;
        try {
            LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(Runtime.getRuntime().exec("getprop").getInputStream()));
            ArrayList arrayList = new ArrayList(5);
            while (true) {
                String line = lineNumberReader.readLine();
                if (line == null) {
                    break;
                }
                int iIndexOf = line.indexOf("]: [");
                if (iIndexOf > 1 && line.length() - 1 > (i10 = iIndexOf + 4)) {
                    String strSubstring = line.substring(1, iIndexOf);
                    String strSubstring2 = line.substring(i10, line.length() - 1);
                    if (strSubstring.endsWith(".dns") || strSubstring.endsWith(".dns1") || strSubstring.endsWith(".dns2") || strSubstring.endsWith(".dns3") || strSubstring.endsWith(".dns4")) {
                        InetAddress byName = InetAddress.getByName(strSubstring2);
                        if (byName != null && (hostAddress = byName.getHostAddress()) != null && hostAddress.length() != 0) {
                            arrayList.add(byName);
                        }
                    }
                }
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
            return null;
        } catch (IOException e10) {
            Logger.getLogger("AndroidDnsServer").log(Level.WARNING, "Exception in findDNSByExec", (Throwable) e10);
            return null;
        }
    }

    public static List<InetAddress> c() {
        ArrayList arrayList;
        InetAddress byName;
        String hostAddress;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            arrayList = new ArrayList(5);
            String[] strArr = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};
            for (int i10 = 0; i10 < 4; i10++) {
                String str = (String) method.invoke(null, strArr[i10]);
                if (str != null && str.length() != 0 && (byName = InetAddress.getByName(str)) != null && (hostAddress = byName.getHostAddress()) != null && hostAddress.length() != 0 && !arrayList.contains(byName)) {
                    arrayList.add(byName);
                }
            }
        } catch (Exception e10) {
            Logger.getLogger("AndroidDnsServer").log(Level.WARNING, "Exception in findDNSByReflection", (Throwable) e10);
        }
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }
}