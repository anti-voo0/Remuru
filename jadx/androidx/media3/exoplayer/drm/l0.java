package androidx.media3.exoplayer.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.a4;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.drm.x;
import androidx.media3.extractor.mp4.u;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: FrameworkMediaDrm.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements x {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f51720o = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final UUID f51721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MediaDrm f51722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f51723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f51715j = "FrameworkMediaDrm";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f51717l = "cenc";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f51718m = "https://x";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f51719n = "<LA_URL>https://x</LA_URL>";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @h1
    public static final x.g f51716k = new d0();

    /* JADX INFO: compiled from: FrameworkMediaDrm.java */
    @androidx.annotation.x0(31)
    private static class a {
        private a() {
        }

        public static boolean a(MediaDrm mediaDrm, String str, int i10) {
            return mediaDrm.requiresSecureDecoder(str, i10);
        }

        public static void b(MediaDrm mediaDrm, byte[] bArr, j4 j4Var) {
            LogSessionId logSessionIdA = j4Var.a();
            if (a4.a(logSessionIdA, LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
            playbackComponent.getClass();
            j0.a(playbackComponent).setLogSessionId(logSessionIdA);
        }
    }

    private l0(UUID uuid) throws UnsupportedSchemeException {
        uuid.getClass();
        com.google.common.base.j0.e(!androidx.media3.common.z.f49296t2.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f51721g = uuid;
        MediaDrm mediaDrm = new MediaDrm(F(uuid));
        this.f51722h = mediaDrm;
        this.f51723i = 1;
        if (androidx.media3.common.z.f49306v2.equals(uuid) && M()) {
            I(mediaDrm);
        }
    }

    private static byte[] A(byte[] bArr) {
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(bArr);
        int iF = s0Var.F();
        short sI = s0Var.I();
        short sI2 = s0Var.I();
        if (sI != 1 || sI2 != 1) {
            androidx.media3.common.util.c0.h("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sI3 = s0Var.I();
        Charset charset = StandardCharsets.UTF_16LE;
        String strS = s0Var.S(sI3, charset);
        if (strS.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strS.indexOf("</DATA>");
        if (iIndexOf == -1) {
            androidx.media3.common.util.c0.n("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strS.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strS.substring(iIndexOf);
        int i10 = iF + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i10);
        byteBufferAllocate.putShort(sI);
        byteBufferAllocate.putShort(sI2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private String B(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(str)) {
            String propertyString = this.f51722h.getPropertyString("version");
            if (Objects.equals(propertyString, "1.2") || Objects.equals(propertyString, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    private static byte[] C(UUID uuid, byte[] bArr) {
        return androidx.media3.common.z.f49301u2.equals(uuid) ? androidx.media3.exoplayer.drm.a.a(bArr) : bArr;
    }

    private static byte[] D(UUID uuid, byte[] bArr) {
        byte[] bArrE;
        u.a aVarD;
        UUID uuid2 = androidx.media3.common.z.f49311w2;
        if (uuid2.equals(uuid)) {
            byte[] bArrE2 = androidx.media3.extractor.mp4.u.e(bArr, uuid);
            if (bArrE2 != null) {
                bArr = bArrE2;
            }
            bArr = androidx.media3.extractor.mp4.u.b(uuid2, null, A(bArr));
        }
        if (G(uuid) && (aVarD = androidx.media3.extractor.mp4.u.d(bArr)) != null) {
            bArr = androidx.media3.extractor.mp4.u.b(androidx.media3.common.z.f49296t2, aVarD.f56254d, aVarD.f56253c);
        }
        if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if (("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) && (bArrE = androidx.media3.extractor.mp4.u.e(bArr, uuid)) != null) {
                return bArrE;
            }
        }
        return bArr;
    }

    private static String E(UUID uuid, String str) {
        return str;
    }

    private static UUID F(UUID uuid) {
        return G(uuid) ? androidx.media3.common.z.f49296t2 : uuid;
    }

    private static boolean G(UUID uuid) {
        return Build.VERSION.SDK_INT < 27 && Objects.equals(uuid, androidx.media3.common.z.f49301u2);
    }

    private static void I(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static DrmInitData.SchemeData J(UUID uuid, List<DrmInitData.SchemeData> list) {
        if (!androidx.media3.common.z.f49306v2.equals(uuid)) {
            return list.get(0);
        }
        if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = list.get(0);
            int length = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                DrmInitData.SchemeData schemeData2 = list.get(i10);
                byte[] bArr = schemeData2.f47519e;
                bArr.getClass();
                if (Objects.equals(schemeData2.f47518d, schemeData.f47518d) && Objects.equals(schemeData2.f47517c, schemeData.f47517c) && androidx.media3.extractor.mp4.u.c(bArr)) {
                    length += bArr.length;
                }
            }
            byte[] bArr2 = new byte[length];
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                byte[] bArr3 = list.get(i12).f47519e;
                bArr3.getClass();
                int length2 = bArr3.length;
                System.arraycopy(bArr3, 0, bArr2, i11, length2);
                i11 += length2;
            }
            return schemeData.b(bArr2);
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            DrmInitData.SchemeData schemeData3 = list.get(i13);
            byte[] bArr4 = schemeData3.f47519e;
            bArr4.getClass();
            if (androidx.media3.extractor.mp4.u.g(bArr4) == 1) {
                return schemeData3;
            }
        }
        return list.get(0);
    }

    public static boolean K(UUID uuid) {
        return MediaDrm.isCryptoSchemeSupported(F(uuid));
    }

    @androidx.annotation.x0(31)
    private boolean L() {
        if (!this.f51721g.equals(androidx.media3.common.z.f49306v2)) {
            return this.f51721g.equals(androidx.media3.common.z.f49301u2);
        }
        String propertyString = this.f51722h.getPropertyString("version");
        return (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) ? false : true;
    }

    private static boolean M() {
        return "ASUS_Z00AD".equals(Build.MODEL);
    }

    @h1
    public static l0 N(UUID uuid) throws UnsupportedDrmException {
        try {
            return new l0(uuid);
        } catch (UnsupportedSchemeException e10) {
            throw new UnsupportedDrmException(1, e10);
        } catch (Exception e11) {
            throw new UnsupportedDrmException(2, e11);
        }
    }

    public static /* synthetic */ void w(l0 l0Var, x.e eVar, MediaDrm mediaDrm, byte[] bArr, long j10) {
        l0Var.getClass();
        eVar.a(l0Var, bArr, j10);
    }

    public static x x(UUID uuid) {
        try {
            return N(uuid);
        } catch (UnsupportedDrmException unused) {
            androidx.media3.common.util.c0.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new v();
        }
    }

    public static /* synthetic */ void y(l0 l0Var, x.d dVar, MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
        l0Var.getClass();
        dVar.a(l0Var, bArr, i10, i11, bArr2);
    }

    public static /* synthetic */ void z(l0 l0Var, x.f fVar, MediaDrm mediaDrm, byte[] bArr, List list, boolean z10) {
        l0Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaDrm.KeyStatus keyStatus = (MediaDrm.KeyStatus) it.next();
            arrayList.add(new x.c(keyStatus.getStatusCode(), keyStatus.getKeyId()));
        }
        fVar.a(l0Var, bArr, arrayList, z10);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public y p(byte[] bArr) throws MediaCryptoException {
        return new y(F(this.f51721g), bArr, false);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public synchronized void a() {
        com.google.common.base.j0.g0(this.f51723i > 0);
        this.f51723i++;
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public Map<String, String> b(byte[] bArr) {
        return this.f51722h.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public x.h c() {
        MediaDrm.ProvisionRequest provisionRequest = this.f51722h.getProvisionRequest();
        return new x.h(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    @androidx.annotation.x0(29)
    public List<byte[]> d() {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f51722h.getOfflineLicenseKeySetIds();
        }
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public byte[] e() throws MediaDrmException {
        return this.f51722h.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public void f(byte[] bArr, byte[] bArr2) {
        this.f51722h.restoreKeys(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public void g(String str, String str2) {
        this.f51722h.setPropertyString(str, str2);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @androidx.annotation.q0
    @h1
    public PersistableBundle getMetrics() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        return this.f51722h.getMetrics();
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    @androidx.annotation.x0(29)
    public void h(byte[] bArr) {
        if (Build.VERSION.SDK_INT < 29) {
            throw new UnsupportedOperationException();
        }
        this.f51722h.removeOfflineLicense(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public void i(String str, byte[] bArr) {
        this.f51722h.setPropertyByteArray(str, bArr);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public String j(String str) {
        return this.f51722h.getPropertyString(str);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @androidx.annotation.q0
    @h1
    public byte[] k(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (androidx.media3.common.z.f49301u2.equals(this.f51721g)) {
            bArr2 = androidx.media3.exoplayer.drm.a.b(bArr2);
        }
        return this.f51722h.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public void l(byte[] bArr, j4 j4Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                a.b(this.f51722h, bArr, j4Var);
            } catch (UnsupportedOperationException unused) {
                androidx.media3.common.util.c0.n("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public void m(@androidx.annotation.q0 final x.e eVar) {
        this.f51722h.setOnExpirationUpdateListener(eVar == null ? null : new MediaDrm.OnExpirationUpdateListener() { // from class: androidx.media3.exoplayer.drm.e0
            @Override // android.media.MediaDrm.OnExpirationUpdateListener
            public final void onExpirationUpdate(MediaDrm mediaDrm, byte[] bArr, long j10) {
                l0.w(this.f51694a, eVar, mediaDrm, bArr, j10);
            }
        }, (Handler) null);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public void n(byte[] bArr) throws DeniedByServerException {
        this.f51722h.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public int o() {
        return 2;
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public void q(@androidx.annotation.q0 final x.f fVar) {
        this.f51722h.setOnKeyStatusChangeListener(fVar == null ? null : new MediaDrm.OnKeyStatusChangeListener() { // from class: androidx.media3.exoplayer.drm.g0
            @Override // android.media.MediaDrm.OnKeyStatusChangeListener
            public final void onKeyStatusChange(MediaDrm mediaDrm, byte[] bArr, List list, boolean z10) {
                l0.z(this.f51700a, fVar, mediaDrm, bArr, list, z10);
            }
        }, (Handler) null);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public boolean r(byte[] bArr, String str) throws Throwable {
        MediaCrypto mediaCrypto;
        if (Build.VERSION.SDK_INT >= 31 && L()) {
            MediaDrm mediaDrm = this.f51722h;
            return mediaDrm.requiresSecureDecoder(str, mediaDrm.getSecurityLevel(bArr));
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto(F(this.f51721g), bArr);
            } catch (Throwable th) {
                th = th;
            }
        } catch (MediaCryptoException unused) {
        }
        try {
            boolean zRequiresSecureDecoderComponent = mediaCrypto.requiresSecureDecoderComponent(str);
            mediaCrypto.release();
            return zRequiresSecureDecoderComponent;
        } catch (MediaCryptoException unused2) {
            mediaCrypto2 = mediaCrypto;
            boolean z10 = !this.f51721g.equals(androidx.media3.common.z.f49301u2);
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            return z10;
        } catch (Throwable th2) {
            th = th2;
            mediaCrypto2 = mediaCrypto;
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public synchronized void release() {
        int i10 = this.f51723i - 1;
        this.f51723i = i10;
        if (i10 == 0) {
            this.f51722h.release();
        }
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public void s(byte[] bArr) {
        this.f51722h.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public byte[] t(String str) {
        return this.f51722h.getPropertyByteArray(str);
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    public void u(@androidx.annotation.q0 final x.d dVar) {
        this.f51722h.setOnEventListener(dVar == null ? null : new MediaDrm.OnEventListener() { // from class: androidx.media3.exoplayer.drm.f0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                l0.y(this.f51696a, dVar, mediaDrm, bArr, i10, i11, bArr2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.x
    @h1
    @SuppressLint({"WrongConstant"})
    public x.b v(byte[] bArr, @androidx.annotation.q0 List<DrmInitData.SchemeData> list, int i10, @androidx.annotation.q0 HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataJ;
        byte[] bArrD;
        String str;
        if (list != null) {
            schemeDataJ = J(this.f51721g, list);
            UUID uuid = this.f51721g;
            byte[] bArr2 = schemeDataJ.f47519e;
            bArr2.getClass();
            bArrD = D(uuid, bArr2);
            str = schemeDataJ.f47518d;
        } else {
            schemeDataJ = null;
            bArrD = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f51722h.getKeyRequest(bArr, bArrD, str, i10, map);
        byte[] bArrC = C(this.f51721g, keyRequest.getData());
        String strB = B(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strB) && schemeDataJ != null && !TextUtils.isEmpty(schemeDataJ.f47517c)) {
            strB = schemeDataJ.f47517c;
        }
        return new x.b(bArrC, strB, keyRequest.getRequestType());
    }
}