package com.lyft.kronos.internal.ntp;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import u7.b;
import u7.c;

/* JADX INFO: compiled from: SntpClient.java */
/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f92860e = 48;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f92861f = 123;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f92862g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f92863h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f92864i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f92865j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f92866k = 15;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f92867l = 2208988800L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f92868m = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s7.c f92869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f92870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.lyft.kronos.internal.ntp.a f92871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u7.c f92872d = new c.a();

    /* JADX INFO: compiled from: SntpClient.java */
    private static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: SntpClient.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f92873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f92874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f92875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final s7.c f92876d;

        b(long j10, long j11, long j12, s7.c cVar) {
            this.f92873a = j10;
            this.f92874b = j11;
            this.f92875c = j12;
            this.f92876d = cVar;
        }

        public long a() {
            return e() + this.f92873a + this.f92875c;
        }

        long b() {
            return this.f92873a;
        }

        long c() {
            return this.f92874b;
        }

        public long d() {
            return this.f92875c;
        }

        public long e() {
            return this.f92876d.f() - this.f92874b;
        }

        boolean f() {
            return Math.abs((this.f92873a - this.f92874b) - (this.f92876d.a() - this.f92876d.f())) < 1000;
        }
    }

    public e(s7.c cVar, c cVar2, com.lyft.kronos.internal.ntp.a aVar) {
        this.f92869a = cVar;
        this.f92870b = cVar2;
        this.f92871c = aVar;
    }

    private static void a(byte b10, byte b11, int i10, long j10) throws a {
        if (b10 == 3) {
            throw new a("unsynchronized server");
        }
        if (b11 != 4 && b11 != 5) {
            throw new a(android.support.v4.media.a.a("untrusted mode: ", b11));
        }
        if (i10 == 0 || i10 > 15) {
            throw new a(android.support.v4.media.a.a("untrusted stratum: ", i10));
        }
        if (j10 == 0) {
            throw new a("zero transmitTime");
        }
    }

    private static long b(byte[] bArr, int i10) {
        int i11 = bArr[i10];
        int i12 = bArr[i10 + 1];
        int i13 = bArr[i10 + 2];
        int i14 = bArr[i10 + 3];
        if ((i11 & 128) == 128) {
            i11 = (i11 & 127) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & 127) + 128;
        }
        if ((i13 & 128) == 128) {
            i13 = (i13 & 127) + 128;
        }
        if ((i14 & 128) == 128) {
            i14 = (i14 & 127) + 128;
        }
        return (((long) i11) << 24) + (((long) i12) << 16) + (((long) i13) << 8) + ((long) i14);
    }

    static long c(byte[] bArr, int i10) {
        long jB = b(bArr, i10);
        return ((b(bArr, i10 + 4) * 1000) / 4294967296L) + ((jB - f92867l) * 1000);
    }

    public b d(String str, Long l10) throws IOException {
        DatagramSocket datagramSocketA = null;
        try {
            InetAddress inetAddressResolve = this.f92870b.resolve(str);
            datagramSocketA = this.f92871c.a();
            datagramSocketA.setSoTimeout(l10.intValue());
            long jA = this.f92869a.a();
            long jF = this.f92869a.f();
            datagramSocketA.send(this.f92871c.c(this.f92872d.a(new u7.b((byte) 0, (byte) 3, b.a.Client.c(), (byte) 0, (byte) 0, (byte) 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, TimeUnit.MILLISECONDS.toSeconds(jA) + f92867l)).array(), inetAddressResolve, 123));
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(48);
            datagramSocketA.receive(this.f92871c.b(byteBufferAllocate.array()));
            long jF2 = this.f92869a.f();
            long j10 = (jF2 - jF) + jA;
            u7.b bVarB = this.f92872d.b(byteBufferAllocate);
            byte bZ = bVarB.z();
            byte bR = bVarB.r();
            byte bX = bVarB.x();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long millis = timeUnit.toMillis(((long) bVarB.p()) - f92867l);
            long millis2 = timeUnit.toMillis(((long) bVarB.t()) - f92867l);
            long millis3 = timeUnit.toMillis(((long) bVarB.y()) - f92867l);
            a(bZ, bR, bX, millis3);
            b bVar = new b(j10, jF2, ((millis3 - j10) + (millis2 - millis)) / 2, this.f92869a);
            datagramSocketA.close();
            return bVar;
        } catch (Throwable th) {
            if (datagramSocketA != null) {
                datagramSocketA.close();
            }
            throw th;
        }
    }
}