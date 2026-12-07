package com.github.gzuliyujiang.oaid.impl;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.github.gzuliyujiang.oaid.OAIDException;

/* JADX INFO: compiled from: NubiaImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class k implements com.github.gzuliyujiang.oaid.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77188a;

    public k(Context context) {
        this.f77188a = context;
    }

    @Override // com.github.gzuliyujiang.oaid.f
    @SuppressLint({"AnnotateVersionCheck"})
    public boolean a() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public void b(final com.github.gzuliyujiang.oaid.e getter) {
        if (this.f77188a == null || getter == null) {
            return;
        }
        if (!a()) {
            com.github.gzuliyujiang.oaid.g.b("Only supports Android 10.0 and above for Nubia");
            getter.b(new OAIDException("Only supports Android 10.0 and above for Nubia"));
            return;
        }
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f77188a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (contentProviderClientAcquireContentProviderClient == null) {
                return;
            }
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            if (bundleCall == null) {
                throw new OAIDException("OAID query failed: bundle is null");
            }
            String string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : null;
            if (string == null || string.length() == 0) {
                throw new OAIDException("OAID query failed: " + bundleCall.getString("message"));
            }
            com.github.gzuliyujiang.oaid.g.b("OAID query success: ".concat(string));
            getter.a(string);
        } catch (Exception e10) {
            com.github.gzuliyujiang.oaid.g.b(e10);
            getter.b(e10);
        }
    }
}