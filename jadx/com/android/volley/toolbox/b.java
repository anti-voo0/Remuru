package com.android.volley.toolbox;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerFuture;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.m1;
import com.android.volley.AuthFailureError;

/* JADX INFO: compiled from: AndroidAuthenticator.java */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"MissingPermission"})
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccountManager f72636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Account f72637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f72638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f72639d;

    public b(Context context, Account account, String str) {
        this(context, account, str, false);
    }

    @Override // com.android.volley.toolbox.d
    public void a(String str) {
        this.f72636a.invalidateAuthToken(this.f72637b.type, str);
    }

    @Override // com.android.volley.toolbox.d
    public String b() throws AuthFailureError {
        String string;
        AccountManagerFuture<Bundle> authToken = this.f72636a.getAuthToken(this.f72637b, this.f72638c, this.f72639d, null, null);
        try {
            Bundle result = authToken.getResult();
            if (!authToken.isDone() || authToken.isCancelled()) {
                string = null;
            } else {
                if (result.containsKey("intent")) {
                    throw new AuthFailureError((Intent) result.getParcelable("intent"));
                }
                string = result.getString("authtoken");
            }
            if (string != null) {
                return string;
            }
            throw new AuthFailureError("Got null auth token for type: " + this.f72638c);
        } catch (Exception e10) {
            throw new AuthFailureError("Error while retrieving auth token", (Throwable) e10);
        }
    }

    public Account c() {
        return this.f72637b;
    }

    public String d() {
        return this.f72638c;
    }

    public b(Context context, Account account, String str, boolean z10) {
        this(AccountManager.get(context), account, str, z10);
    }

    @m1
    b(AccountManager accountManager, Account account, String str, boolean z10) {
        this.f72636a = accountManager;
        this.f72637b = account;
        this.f72638c = str;
        this.f72639d = z10;
    }
}