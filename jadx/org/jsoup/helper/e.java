package org.jsoup.helper;

import java.net.Authenticator;
import java.net.PasswordAuthentication;
import java.net.URL;

/* JADX INFO: compiled from: RequestAuthenticator.java */
/* JADX INFO: loaded from: classes7.dex */
@FunctionalInterface
public interface e {

    /* JADX INFO: compiled from: RequestAuthenticator.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final URL f116792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Authenticator.RequestorType f116793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f116794c;

        a(URL url, Authenticator.RequestorType requestorType, String str) {
            this.f116792a = url;
            this.f116793b = requestorType;
            this.f116794c = str;
        }

        public PasswordAuthentication a(String str, String str2) {
            return new PasswordAuthentication(str, str2.toCharArray());
        }

        public boolean b() {
            return this.f116793b == Authenticator.RequestorType.PROXY;
        }

        public boolean c() {
            return this.f116793b == Authenticator.RequestorType.SERVER;
        }

        public String d() {
            return this.f116794c;
        }

        public Authenticator.RequestorType e() {
            return this.f116793b;
        }

        public URL f() {
            return this.f116792a;
        }
    }

    PasswordAuthentication a(a aVar);
}