package androidx.media3.common;

import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SharedMemory;
import android.system.OsConstants;
import com.google.common.collect.k6;
import com.google.common.collect.n7;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: BundleableByteArray.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f48536e = "BundleableByteArray";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f48537f = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f48538g = Integer.toString(1, 36);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f48539h = Integer.toString(2, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f48540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f48541b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    c f48542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    d f48543d;

    /* JADX INFO: compiled from: BundleableByteArray.java */
    private final class b extends Binder {
        private b() {
        }

        static byte[] a(b bVar) {
            return p.this.f48540a;
        }

        private byte[] b() {
            return p.this.f48540a;
        }
    }

    /* JADX INFO: compiled from: BundleableByteArray.java */
    @androidx.annotation.x0(27)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SharedMemory f48545a;

        private c(SharedMemory sharedMemory) {
            this.f48545a = sharedMemory;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.annotation.q0
        public static c d(byte[] bArr) {
            SharedMemory sharedMemoryCreate;
            try {
                sharedMemoryCreate = SharedMemory.create("BundleableByteArray", bArr.length);
            } catch (Exception e10) {
                e = e10;
                sharedMemoryCreate = null;
            }
            try {
                ByteBuffer byteBufferMapReadWrite = sharedMemoryCreate.mapReadWrite();
                byteBufferMapReadWrite.put(bArr);
                SharedMemory.unmap(byteBufferMapReadWrite);
                sharedMemoryCreate.setProtect(OsConstants.PROT_READ);
                return new c(sharedMemoryCreate);
            } catch (Exception e11) {
                e = e11;
                androidx.media3.common.util.c0.o("BundleableByteArray", "Failed to allocate shared memory for byte array, size=" + bArr.length, e);
                if (sharedMemoryCreate != null) {
                    sharedMemoryCreate.close();
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.annotation.q0
        public static byte[] e(Bundle bundle) throws Throwable {
            ByteBuffer byteBufferMapReadOnly;
            SharedMemory sharedMemoryA = q.a(bundle.getParcelable(p.f48538g));
            try {
                if (sharedMemoryA == null) {
                    return null;
                }
                try {
                    byteBufferMapReadOnly = sharedMemoryA.mapReadOnly();
                    try {
                        byte[] bArr = new byte[sharedMemoryA.getSize()];
                        byteBufferMapReadOnly.get(bArr);
                        SharedMemory.unmap(byteBufferMapReadOnly);
                        sharedMemoryA.close();
                        return bArr;
                    } catch (Exception e10) {
                        e = e10;
                        androidx.media3.common.util.c0.o("BundleableByteArray", "Failed to read byte array from shared memory", e);
                        if (byteBufferMapReadOnly != null) {
                            SharedMemory.unmap(byteBufferMapReadOnly);
                        }
                        sharedMemoryA.close();
                        return null;
                    }
                } catch (Exception e11) {
                    e = e11;
                    byteBufferMapReadOnly = null;
                } catch (Throwable th) {
                    th = th;
                    if (0 != 0) {
                        SharedMemory.unmap(null);
                    }
                    sharedMemoryA.close();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Bundle bundle) {
            bundle.putParcelable(p.f48538g, this.f48545a);
        }
    }

    /* JADX INFO: compiled from: BundleableByteArray.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f48548a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f48547c = "bytes";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f48546b = z.f49283r;

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.annotation.q0
        public static byte[] c(Bundle bundle) {
            IBinder binder = bundle.getBinder(p.f48539h);
            if (binder == null) {
                return null;
            }
            try {
                k6<Bundle> k6VarA = o.a(binder);
                if (k6VarA.isEmpty()) {
                    return androidx.media3.common.util.r1.f48988f;
                }
                byte[] byteArray = ((Bundle) n7.w(k6VarA)).getByteArray("bytes");
                if (byteArray == null) {
                    return null;
                }
                int size = k6VarA.size() - 1;
                int i10 = f48546b;
                byte[] bArr = new byte[(size * i10) + byteArray.length];
                System.arraycopy(byteArray, 0, bArr, i10 * size, byteArray.length);
                for (int i11 = 0; i11 < size; i11++) {
                    byte[] byteArray2 = k6VarA.get(i11).getByteArray("bytes");
                    if (byteArray2 != null) {
                        int length = byteArray2.length;
                        int i12 = f48546b;
                        if (length == i12) {
                            System.arraycopy(byteArray2, 0, bArr, i11 * i12, i12);
                        }
                    }
                    return null;
                }
                return bArr;
            } catch (RuntimeException e10) {
                androidx.media3.common.util.c0.o("BundleableByteArray", "Failed to read byte array from bundle list retriever", e10);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Bundle bundle) {
            bundle.putBinder(p.f48539h, this.f48548a);
        }

        private d(byte[] bArr) {
            k6.a aVarS = k6.s();
            int iQ = androidx.media3.common.util.r1.q(bArr.length, f48546b);
            for (int i10 = 0; i10 < iQ; i10++) {
                Bundle bundle = new Bundle();
                int i11 = f48546b;
                int i12 = i10 * i11;
                bundle.putByteArray("bytes", Arrays.copyOfRange(bArr, i12, Math.min(i11 + i12, bArr.length)));
                aVarS.j(bundle);
            }
            this.f48548a = new o(aVarS.e());
        }
    }

    public p(byte[] bArr) {
        this.f48540a = bArr;
    }

    @androidx.annotation.q0
    public static byte[] d(Bundle bundle) {
        byte[] bArrE;
        IBinder binder = bundle.getBinder(f48537f);
        if (binder == null) {
            return null;
        }
        return binder instanceof b ? b.a((b) binder) : (Build.VERSION.SDK_INT < 27 || (bArrE = c.e(bundle)) == null) ? d.c(bundle) : bArrE;
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBinder(f48537f, this.f48541b);
        if (Build.VERSION.SDK_INT >= 27) {
            byte[] bArr = this.f48540a;
            if (bArr.length > 0) {
                if (this.f48542c == null) {
                    this.f48542c = c.d(bArr);
                }
                c cVar = this.f48542c;
                if (cVar != null) {
                    cVar.f(bundle);
                    return bundle;
                }
            }
        }
        if (this.f48543d == null) {
            this.f48543d = new d(this.f48540a);
        }
        this.f48543d.d(bundle);
        return bundle;
    }
}