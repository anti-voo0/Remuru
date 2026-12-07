package com.google.firebase.installations;

import androidx.annotation.o0;
import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseInstallationsException extends FirebaseException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final a f89426a;

    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public FirebaseInstallationsException(@o0 a aVar) {
        this.f89426a = aVar;
    }

    @o0
    public a a() {
        return this.f89426a;
    }

    public FirebaseInstallationsException(@o0 String str, @o0 a aVar) {
        super(str);
        this.f89426a = aVar;
    }

    public FirebaseInstallationsException(@o0 String str, @o0 a aVar, @o0 Throwable th) {
        super(str, th);
        this.f89426a = aVar;
    }
}