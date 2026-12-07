package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.a0;
import com.squareup.okhttp.s;
import com.squareup.okhttp.y;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.util.List;

/* JADX INFO: compiled from: AuthenticatorAdapter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements com.squareup.okhttp.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.squareup.okhttp.b f95027a = new a();

    private InetAddress c(Proxy proxy, s sVar) throws IOException {
        return (proxy == null || proxy.type() == Proxy.Type.DIRECT) ? InetAddress.getByName(sVar.u()) : ((InetSocketAddress) proxy.address()).getAddress();
    }

    @Override // com.squareup.okhttp.b
    public y a(Proxy proxy, a0 a0Var) throws IOException {
        List listN = a0Var.n();
        y yVarB = a0Var.B();
        s sVarK = yVarB.k();
        int size = listN.size();
        for (int i10 = 0; i10 < size; i10++) {
            com.squareup.okhttp.h hVar = (com.squareup.okhttp.h) listN.get(i10);
            if ("Basic".equalsIgnoreCase(hVar.b())) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
                PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), c(proxy, sVarK), inetSocketAddress.getPort(), sVarK.R(), hVar.a(), hVar.b(), sVarK.T(), Authenticator.RequestorType.PROXY);
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String strA = com.squareup.okhttp.m.a(passwordAuthenticationRequestPasswordAuthentication.getUserName(), new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()));
                    y.b bVarN = yVarB.n();
                    bVarN.m("Proxy-Authorization", strA);
                    return bVarN.g();
                }
            }
        }
        return null;
    }

    @Override // com.squareup.okhttp.b
    public y b(Proxy proxy, a0 a0Var) throws IOException {
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        List listN = a0Var.n();
        y yVarB = a0Var.B();
        s sVarK = yVarB.k();
        int size = listN.size();
        for (int i10 = 0; i10 < size; i10++) {
            com.squareup.okhttp.h hVar = (com.squareup.okhttp.h) listN.get(i10);
            if ("Basic".equalsIgnoreCase(hVar.b()) && (passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(sVarK.u(), c(proxy, sVarK), sVarK.H(), sVarK.R(), hVar.a(), hVar.b(), sVarK.T(), Authenticator.RequestorType.SERVER)) != null) {
                String strA = com.squareup.okhttp.m.a(passwordAuthenticationRequestPasswordAuthentication.getUserName(), new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()));
                y.b bVarN = yVarB.n();
                bVarN.m("Authorization", strA);
                return bVarN.g();
            }
        }
        return null;
    }
}