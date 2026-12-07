package org.java_websocket_new;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.NotYetConnectedException;
import org.java_websocket_new.framing.d;

/* JADX INFO: compiled from: WebSocket.java */
/* JADX INFO: loaded from: classes7.dex */
public interface d {

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public static final int f116572o2 = 80;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public static final int f116573q2 = 443;

    /* JADX INFO: compiled from: WebSocket.java */
    public enum a {
        NOT_YET_CONNECTED,
        CONNECTING,
        OPEN,
        CLOSING,
        CLOSED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static a[] valuesCustom() {
            a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            a[] aVarArr = new a[length];
            System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    /* JADX INFO: compiled from: WebSocket.java */
    public enum b {
        CLIENT,
        SERVER;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static b[] valuesCustom() {
            b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            b[] bVarArr = new b[length];
            System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    void A(int i10);

    void B(d.a aVar, ByteBuffer byteBuffer, boolean z10);

    boolean G();

    void I(int i10, String str);

    void a(String str) throws NotYetConnectedException;

    void b(int i10, String str);

    void c(byte[] bArr) throws NotYetConnectedException, IllegalArgumentException;

    void close();

    String d();

    boolean f();

    boolean isClosed();

    boolean isConnecting();

    boolean isOpen();

    InetSocketAddress m();

    void o(org.java_websocket_new.framing.d dVar);

    boolean p();

    org.java_websocket_new.drafts.a r();

    void t(ByteBuffer byteBuffer) throws NotYetConnectedException, IllegalArgumentException;

    InetSocketAddress x();

    a z();
}