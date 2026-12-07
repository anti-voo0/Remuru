package com.lyft.kronos.internal.ntp;

import java.net.InetAddress;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: DnsResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/lyft/kronos/internal/ntp/d;", "Lcom/lyft/kronos/internal/ntp/c;", "<init>", "()V", "", "host", "Ljava/net/InetAddress;", "resolve", "(Ljava/lang/String;)Ljava/net/InetAddress;", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements c {
    @Override // com.lyft.kronos.internal.ntp.c
    @l
    public InetAddress resolve(@l String host) throws UnknownHostException {
        Intrinsics.p(host, "host");
        InetAddress byName = InetAddress.getByName(host);
        Intrinsics.o(byName, "getByName(...)");
        return byName;
    }
}