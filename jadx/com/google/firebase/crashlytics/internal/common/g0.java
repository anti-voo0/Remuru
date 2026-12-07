package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: compiled from: InstallIdProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public interface g0 {

    /* JADX INFO: compiled from: InstallIdProvider.java */
    @r5.c
    public static abstract class a {
        static a a(String str, e0 e0Var) {
            return new d(str, e0Var.f(), e0Var.e());
        }

        public static a b(String str) {
            return new d(str, null, null);
        }

        @androidx.annotation.o0
        public abstract String c();

        @androidx.annotation.q0
        public abstract String d();

        @androidx.annotation.q0
        public abstract String e();
    }

    a a();
}