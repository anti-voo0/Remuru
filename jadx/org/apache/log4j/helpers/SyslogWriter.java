package org.apache.log4j.helpers;

import java.io.IOException;
import java.io.Writer;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.URL;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes7.dex */
public class SyslogWriter extends Writer implements AutoCloseable {
    static String syslogHost;
    final int SYSLOG_PORT = 514;
    private InetAddress address;
    private DatagramSocket ds;
    private final int port;

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c A[PHI: r8
      0x005c: PHI (r8v8 java.lang.String) = (r8v2 java.lang.String), (r8v0 java.lang.String), (r8v0 java.lang.String) binds: [B:20:0x005e, B:9:0x0031, B:7:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SyslogWriter(String str) {
        URL url;
        int port;
        syslogHost = str;
        if (str == null) {
            throw new NullPointerException("syslogHost");
        }
        if (str.indexOf("[") != -1 || str.indexOf(58) == str.lastIndexOf(58)) {
            try {
                url = new URL("http://".concat(str));
            } catch (MalformedURLException e10) {
                LogLog.error("Malformed URL: will attempt to interpret as InetAddress.", e10);
            }
            if (url.getHost() != null) {
                str = url.getHost();
                if (str.startsWith("[") && str.charAt(str.length() - 1) == ']') {
                    str = str.substring(1, str.length() - 1);
                }
                port = url.getPort();
            } else {
                port = -1;
            }
        }
        this.port = port != -1 ? port : 514;
        try {
            this.address = InetAddress.getByName(str);
        } catch (UnknownHostException e11) {
            LogLog.error("Could not find " + str + ". All logging will FAIL.", e11);
        }
        try {
            this.ds = new DatagramSocket();
        } catch (SocketException e12) {
            e12.printStackTrace();
            LogLog.error("Could not instantiate DatagramSocket to " + str + ". All logging will FAIL.", e12);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        DatagramSocket datagramSocket = this.ds;
        if (datagramSocket != null) {
            datagramSocket.close();
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) throws IOException {
        write(new String(cArr, i10, i11));
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        if (this.ds == null || this.address == null) {
            return;
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        if (length >= 1024) {
            length = 1024;
        }
        this.ds.send(new DatagramPacket(bytes, length, this.address, this.port));
    }
}