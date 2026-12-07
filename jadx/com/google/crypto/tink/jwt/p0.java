package com.google.crypto.tink.jwt;

import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: compiled from: JwtPublicKeyVerifyInternal.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public interface p0 {
    b2 a(String compact, z1 validator, Optional<String> kid) throws GeneralSecurityException;
}