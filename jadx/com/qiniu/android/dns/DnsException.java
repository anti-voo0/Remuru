package com.qiniu.android.dns;

import androidx.camera.core.impl.utils.i;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class DnsException extends IOException {
    public DnsException(String str, String str2) {
        super(i.a(str, ": ", str2));
    }
}