package com.google.crypto.tink.subtle.prf;

import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.prf.g;
import com.google.crypto.tink.prf.m;
import com.google.crypto.tink.subtle.u;
import com.google.crypto.tink.subtle.w;
import com.google.crypto.tink.u0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import y5.j;

/* JADX INFO: compiled from: HkdfStreamingPrf.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
@j
public class a implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h<w.a, m.c> f87949d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w.a f87950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87952c;

    /* JADX INFO: renamed from: com.google.crypto.tink.subtle.prf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HkdfStreamingPrf.java */
    static /* synthetic */ class C0932a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87953a;

        static {
            int[] iArr = new int[w.a.values().length];
            f87953a = iArr;
            try {
                iArr[w.a.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87953a[w.a.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87953a[w.a.SHA384.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87953a[w.a.SHA512.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        h.b bVarA = h.a();
        bVarA.a(w.a.SHA1, m.c.f86552b);
        bVarA.a(w.a.SHA224, m.c.f86553c);
        bVarA.a(w.a.SHA256, m.c.f86554d);
        bVarA.a(w.a.SHA384, m.c.f86555e);
        bVarA.a(w.a.SHA512, m.c.f86556f);
        f87949d = bVarA.b();
    }

    public a(final w.a hashType, final byte[] ikm, final byte[] salt) {
        this.f87950a = hashType;
        this.f87951b = Arrays.copyOf(ikm, ikm.length);
        this.f87952c = Arrays.copyOf(salt, salt.length);
    }

    public static c f(g key) throws GeneralSecurityException {
        x5.a aVarE = key.g().e();
        return new a((w.a) f87949d.c(key.g().c()), key.f().e(u0.a()), aVarE == null ? new byte[0] : aVarE.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(w.a hashType) throws GeneralSecurityException {
        int i10 = C0932a.f87953a[hashType.ordinal()];
        if (i10 == 1) {
            return "HmacSha1";
        }
        if (i10 == 2) {
            return "HmacSha256";
        }
        if (i10 == 3) {
            return "HmacSha384";
        }
        if (i10 == 4) {
            return "HmacSha512";
        }
        throw new GeneralSecurityException("No getJavaxHmacName for given hash " + hashType + " known");
    }

    @Override // com.google.crypto.tink.subtle.prf.c
    public InputStream a(final byte[] input) {
        return new b(input);
    }

    /* JADX INFO: compiled from: HkdfStreamingPrf.java */
    private class b extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f87954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Mac f87955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f87956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ByteBuffer f87957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f87958e = -1;

        public b(final byte[] input) {
            this.f87954a = Arrays.copyOf(input, input.length);
        }

        private void a() throws GeneralSecurityException, IOException {
            try {
                this.f87955b = u.f88026c.a(a.g(a.this.f87950a));
                if (a.this.f87952c == null || a.this.f87952c.length == 0) {
                    this.f87955b.init(new SecretKeySpec(new byte[this.f87955b.getMacLength()], a.g(a.this.f87950a)));
                } else {
                    this.f87955b.init(new SecretKeySpec(a.this.f87952c, a.g(a.this.f87950a)));
                }
                this.f87955b.update(a.this.f87951b);
                this.f87956c = this.f87955b.doFinal();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
                this.f87957d = byteBufferAllocate;
                byteBufferAllocate.mark();
                this.f87958e = 0;
            } catch (GeneralSecurityException e10) {
                throw new IOException("Creating HMac failed", e10);
            }
        }

        private void b() throws GeneralSecurityException, IOException {
            this.f87955b.init(new SecretKeySpec(this.f87956c, a.g(a.this.f87950a)));
            this.f87957d.reset();
            this.f87955b.update(this.f87957d);
            this.f87955b.update(this.f87954a);
            int i10 = this.f87958e + 1;
            this.f87958e = i10;
            this.f87955b.update((byte) i10);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f87955b.doFinal());
            this.f87957d = byteBufferWrap;
            byteBufferWrap.mark();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            byte[] bArr = new byte[1];
            int i10 = read(bArr, 0, 1);
            if (i10 == 1) {
                return bArr[0] & 255;
            }
            if (i10 == -1) {
                return i10;
            }
            throw new IOException("Reading failed");
        }

        @Override // java.io.InputStream
        public int read(byte[] dst) throws IOException {
            return read(dst, 0, dst.length);
        }

        @Override // java.io.InputStream
        public int read(byte[] b10, int off, int len) throws IOException {
            try {
                if (this.f87958e == -1) {
                    a();
                }
                int i10 = 0;
                while (i10 < len) {
                    if (!this.f87957d.hasRemaining()) {
                        if (this.f87958e == 255) {
                            break;
                        }
                        b();
                    }
                    int iMin = Math.min(len - i10, this.f87957d.remaining());
                    this.f87957d.get(b10, off, iMin);
                    off += iMin;
                    i10 += iMin;
                }
                return i10;
            } catch (GeneralSecurityException e10) {
                this.f87955b = null;
                throw new IOException("HkdfInputStream failed", e10);
            }
        }
    }
}