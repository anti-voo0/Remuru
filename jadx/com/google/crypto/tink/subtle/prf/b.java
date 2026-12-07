package com.google.crypto.tink.subtle.prf;

import com.google.crypto.tink.prf.z;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import y5.j;

/* JADX INFO: compiled from: PrfImpl.java */
/* JADX INFO: loaded from: classes5.dex */
@j
public class b implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f87960a;

    private b(c prfStreamer) {
        this.f87960a = prfStreamer;
    }

    private static byte[] b(InputStream stream, int outputLength) throws GeneralSecurityException {
        try {
            byte[] bArr = new byte[outputLength];
            int i10 = 0;
            while (i10 < outputLength) {
                int i11 = stream.read(bArr, i10, outputLength - i10);
                if (i11 <= 0) {
                    throw new GeneralSecurityException("Provided StreamingPrf terminated before providing requested number of bytes.");
                }
                i10 += i11;
            }
            return bArr;
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    public static b c(c prfStreamer) {
        return new b(prfStreamer);
    }

    @Override // com.google.crypto.tink.prf.z
    public byte[] a(byte[] input, int outputLength) throws GeneralSecurityException {
        if (input == null) {
            throw new GeneralSecurityException("Invalid input provided.");
        }
        if (outputLength > 0) {
            return b(this.f87960a.a(input), outputLength);
        }
        throw new GeneralSecurityException("Invalid outputLength specified.");
    }
}