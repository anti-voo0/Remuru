package com.android.volley;

import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public class AuthFailureError extends VolleyError {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Intent f72484c;

    public AuthFailureError() {
    }

    public Intent c() {
        return this.f72484c;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f72484c != null ? "User needs to (re)enter credentials." : super.getMessage();
    }

    public AuthFailureError(Intent intent) {
        this.f72484c = intent;
    }

    public AuthFailureError(l lVar) {
        super(lVar);
    }

    public AuthFailureError(String str) {
        super(str);
    }

    public AuthFailureError(String str, Exception exc) {
        super(str, exc);
    }
}