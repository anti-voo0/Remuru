package com.qiniu.android.dns;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* JADX INFO: compiled from: Network.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f93575a = "";

    public static String a() {
        try {
            DatagramSocket datagramSocket = new DatagramSocket();
            datagramSocket.connect(InetAddress.getByName("114.114.114.114"), 53);
            InetAddress localAddress = datagramSocket.getLocalAddress();
            datagramSocket.close();
            return localAddress.getHostAddress();
        } catch (IOException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static synchronized boolean b() {
        String strA = a();
        if (strA.equals(f93575a)) {
            return false;
        }
        f93575a = strA;
        return true;
    }
}