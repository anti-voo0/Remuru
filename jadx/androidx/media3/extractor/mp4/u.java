package androidx.media3.extractor.mp4;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: compiled from: PsshAtomUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f56250a = "PsshAtomUtil";

    /* JADX INFO: compiled from: PsshAtomUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f56251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f56253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        public final UUID[] f56254d;

        a(UUID uuid, int i10, byte[] bArr, @q0 UUID[] uuidArr) {
            this.f56251a = uuid;
            this.f56252b = i10;
            this.f56253c = bArr;
            this.f56254d = uuidArr;
        }
    }

    private u() {
    }

    public static byte[] a(UUID uuid, @q0 byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, @q0 UUID[] uuidArr, @q0 byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length = androidx.compose.runtime.composer.gapbuffer.b.a(uuidArr.length, 16, 4, length);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static boolean c(byte[] bArr) {
        return d(bArr) != null;
    }

    @q0
    public static a d(byte[] bArr) {
        UUID[] uuidArr;
        s0 s0Var = new s0(bArr);
        if (s0Var.j() < 32) {
            return null;
        }
        s0Var.j0(0);
        int iA = s0Var.a();
        int iB = s0Var.B();
        if (iB != iA) {
            androidx.media3.common.util.c0.n("PsshAtomUtil", "Advertised atom size (" + iB + ") does not match buffer size: " + iA);
            return null;
        }
        int iB2 = s0Var.B();
        if (iB2 != 1886614376) {
            androidx.media3.common.audio.g.a("Atom type is not pssh: ", iB2, "PsshAtomUtil");
            return null;
        }
        int iQ = b.q(s0Var.B());
        if (iQ > 1) {
            androidx.media3.common.audio.g.a("Unsupported pssh version: ", iQ, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(s0Var.N(), s0Var.N());
        if (iQ == 1) {
            int iY = s0Var.Y();
            uuidArr = new UUID[iY];
            for (int i10 = 0; i10 < iY; i10++) {
                uuidArr[i10] = new UUID(s0Var.N(), s0Var.N());
            }
        } else {
            uuidArr = null;
        }
        int iY2 = s0Var.Y();
        int iA2 = s0Var.a();
        if (iY2 == iA2) {
            byte[] bArr2 = new byte[iY2];
            s0Var.w(bArr2, 0, iY2);
            return new a(uuid, iQ, bArr2, uuidArr);
        }
        androidx.media3.common.util.c0.n("PsshAtomUtil", "Atom data size (" + iY2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    @q0
    public static byte[] e(byte[] bArr, UUID uuid) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        if (uuid.equals(aVarD.f56251a)) {
            return aVarD.f56253c;
        }
        androidx.media3.common.util.c0.n("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarD.f56251a + ".");
        return null;
    }

    @q0
    public static UUID f(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        return aVarD.f56251a;
    }

    public static int g(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.f56252b;
    }
}