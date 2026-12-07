package com.google.crypto.tink.jwt;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: JwtMac.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public interface f0 {
    b2 a(String compact, z1 validator) throws GeneralSecurityException;

    String b(a2 token) throws GeneralSecurityException;
}