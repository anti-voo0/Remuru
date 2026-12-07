package com.google.firebase.messaging;

import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class SendException extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f89685b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f89686c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f89687d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f89688e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f89689f = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89690a;

    SendException(String str) {
        super(str);
        this.f89690a = b(str);
    }

    private int b(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        lowerCase.getClass();
        switch (lowerCase) {
        }
        return 0;
    }

    public int a() {
        return this.f89690a;
    }
}