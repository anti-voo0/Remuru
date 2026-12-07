package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import androidx.collection.j0;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public final class VSockAddress extends SocketAddress {
    public static final int VMADDR_CID_ANY = -1;
    public static final int VMADDR_CID_HOST = 2;
    public static final int VMADDR_CID_HYPERVISOR = 0;
    public static final int VMADDR_CID_LOCAL = 1;
    public static final int VMADDR_PORT_ANY = -1;
    private static final long serialVersionUID = 8600894096347158429L;
    private final int cid;
    private final int port;

    public VSockAddress(int i10, int i11) {
        this.cid = i10;
        this.port = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VSockAddress)) {
            return false;
        }
        VSockAddress vSockAddress = (VSockAddress) obj;
        return this.cid == vSockAddress.cid && this.port == vSockAddress.port;
    }

    public int getCid() {
        return this.cid;
    }

    public int getPort() {
        return this.port;
    }

    public int hashCode() {
        return (this.cid * 31) + this.port;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VSockAddress{cid=");
        sb2.append(this.cid);
        sb2.append(", port=");
        return j0.a(sb2, this.port, '}');
    }
}