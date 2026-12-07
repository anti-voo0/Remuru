package com.qiniu.android.dns.local;

import androidx.camera.camera2.internal.q2;
import com.qiniu.android.dns.DnsException;

/* JADX INFO: loaded from: classes5.dex */
public class DnshijackingException extends DnsException {
    public DnshijackingException(String str, String str2) {
        super(str, q2.a("has hijacked by ", str2));
    }

    public DnshijackingException(String str, String str2, int i10) {
        super(str, "has hijacked by " + str2 + " ttl " + i10);
    }
}