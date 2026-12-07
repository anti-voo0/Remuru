package com.qiniu.android.http.dns;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SystemDns.java */
/* JADX INFO: loaded from: classes5.dex */
public class l extends com.qiniu.android.http.dns.a implements b {

    /* JADX INFO: compiled from: SystemDns.java */
    class a implements Callable<List<InetAddress>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f93739a;

        a(String str) {
            this.f93739a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<InetAddress> call() throws Exception {
            return Arrays.asList(InetAddress.getAllByName(this.f93739a));
        }
    }

    public l() {
    }

    public List<InetAddress> a(String str) throws UnknownHostException {
        if (str == null) {
            throw new UnknownHostException("hostname is null");
        }
        try {
            return (List) com.qiniu.android.http.dns.a.f93699b.submit(new a(str)).get(this.f93700a, TimeUnit.SECONDS);
        } catch (Exception e10) {
            UnknownHostException unknownHostException = new UnknownHostException("dns broken when lookup of ".concat(str));
            unknownHostException.initCause(e10);
            throw unknownHostException;
        }
    }

    @Override // com.qiniu.android.http.dns.b
    public List<k> lookup(String str) throws UnknownHostException {
        long time = new Date().getTime() / 1000;
        long j10 = com.qiniu.android.storage.g.d().f94125d;
        ArrayList arrayList = new ArrayList();
        for (InetAddress inetAddress : a(str)) {
            arrayList.add(new e(inetAddress.getHostName(), inetAddress.getHostAddress(), Long.valueOf(j10), "system", Long.valueOf(time)));
        }
        return arrayList;
    }

    public l(int i10) {
        this.f93700a = i10;
    }
}