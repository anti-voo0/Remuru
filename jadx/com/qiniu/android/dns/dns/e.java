package com.qiniu.android.dns.dns;

import com.qiniu.android.dns.dns.c;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: DnsUdpResolver.java */
/* JADX INFO: loaded from: classes5.dex */
public class e extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f93622h = 53;

    /* JADX INFO: compiled from: DnsUdpResolver.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DatagramSocket f93623a;

        a(DatagramSocket datagramSocket) {
            this.f93623a = datagramSocket;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f93623a.disconnect();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            try {
                this.f93623a.close();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public e(String str) {
        super(str);
    }

    @Override // com.qiniu.android.dns.dns.c
    d d(c.C1003c c1003c, String str, String str2, int i10) throws Throwable {
        b bVar = new b((short) (Math.random() * 65535.0d), i10, str2);
        byte[] bArrG = bVar.g();
        InetAddress byName = InetAddress.getByName(str);
        DatagramSocket datagramSocket = null;
        try {
            DatagramSocket datagramSocket2 = new DatagramSocket();
            try {
                DatagramPacket datagramPacket = new DatagramPacket(bArrG, bArrG.length, byName, 53);
                datagramSocket2.setSoTimeout(this.f93591e * 1000);
                c1003c.a(new a(datagramSocket2));
                datagramSocket2.send(datagramPacket);
                DatagramPacket datagramPacket2 = new DatagramPacket(new byte[1500], 1500);
                datagramSocket2.receive(datagramPacket2);
                d dVar = new d(str, 4, bVar, datagramPacket2.getData());
                datagramSocket2.close();
                return dVar;
            } catch (Throwable th) {
                th = th;
                datagramSocket = datagramSocket2;
                if (datagramSocket != null) {
                    datagramSocket.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public e(String str, int i10, int i11) {
        super(str, i10, i11);
    }

    public e(String[] strArr, int i10, int i11) {
        super(strArr, i10, i11);
    }

    public e(String[] strArr, int i10, int i11, ExecutorService executorService) {
        super(strArr, i10, i11, executorService);
    }

    public e(String str, int i10) {
        super(str, 1, i10);
    }
}