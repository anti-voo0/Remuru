package com.hivemq.client.internal.util;

import com.hivemq.client.internal.shaded.io.netty.util.NetUtil;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes5.dex */
public final class InetSocketAddressUtil {
    private InetSocketAddressUtil() {
    }

    @NotNull
    public static InetSocketAddress create(@NotNull String str, int i10) {
        byte[] bArrCreateByteArrayFromIpAddressString = NetUtil.createByteArrayFromIpAddressString(str);
        if (bArrCreateByteArrayFromIpAddressString != null) {
            try {
                return new InetSocketAddress(InetAddress.getByAddress(bArrCreateByteArrayFromIpAddressString), i10);
            } catch (UnknownHostException unused) {
            }
        }
        return InetSocketAddress.createUnresolved(str, i10);
    }
}