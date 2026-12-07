package androidx.media3.exoplayer;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaDataSource;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.c1;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.o;
import androidx.media3.datasource.v;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.mp4.u;
import androidx.media3.extractor.s0;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: MediaExtractorCompatInternal.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class b4 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f51234u = 10000;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f51235v = "MediaExtractorCompatInt";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.exoplayer.source.e1 f51236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.a f51237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.extractor.q0 f51238c = new androidx.media3.extractor.q0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f51239d = new androidx.media3.exoplayer.upstream.i(true, 65536, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<d> f51240e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseArray<c> f51241f = new SparseArray<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f51242g = new e();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s3 f51243h = new s3();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final DecoderInputBuffer f51244i = DecoderInputBuffer.t();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final DecoderInputBuffer f51245j = new DecoderInputBuffer(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Set<Integer> f51246k = new HashSet();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f51247l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f51248m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.datasource.o f51249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.extractor.t0 f51250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.extractor.s0 f51251p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f51252q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f51253r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.q0
    private Map<String, String> f51254s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.q0
    private LogSessionId f51255t;

    /* JADX INFO: compiled from: MediaExtractorCompatInternal.java */
    private final class b implements androidx.media3.extractor.u {
        private b() {
        }

        @Override // androidx.media3.extractor.u
        public androidx.media3.extractor.a1 b(int i10, int i11) {
            c cVar = (c) b4.this.f51241f.get(i10);
            if (cVar != null) {
                return cVar;
            }
            if (b4.this.f51252q) {
                return new androidx.media3.extractor.o();
            }
            b4 b4Var = b4.this;
            c cVar2 = b4Var.new c(b4Var.f51239d, i10);
            b4.this.f51241f.put(i10, cVar2);
            return cVar2;
        }

        @Override // androidx.media3.extractor.u
        public void o() {
            b4.this.f51252q = true;
        }

        @Override // androidx.media3.extractor.u
        public void t(androidx.media3.extractor.s0 s0Var) {
            b4.this.f51251p = s0Var;
        }
    }

    /* JADX INFO: compiled from: MediaExtractorCompatInternal.java */
    private final class c extends androidx.media3.exoplayer.source.p1 {
        public final int O;
        public long P;
        private int Q;
        private int R;

        public c(androidx.media3.exoplayer.upstream.b bVar, int i10) {
            super(bVar, null, null);
            this.O = i10;
            this.P = -9223372036854775807L;
            this.Q = -1;
            this.R = -1;
        }

        private void n0(long j10, int i10) {
            int i11 = ((1073741824 & i10) != 0 ? 2 : 0) | ((i10 & 1) != 0 ? 1 : 0);
            if (this.R != -1) {
                b4.this.f51242g.a(j10, i11, this.R);
            }
            b4.this.f51242g.a(j10, i11, this.Q);
        }

        @Override // androidx.media3.exoplayer.source.p1
        public androidx.media3.common.m0 B(androidx.media3.common.m0 m0Var) {
            if (K() == null) {
                b4.this.z(this, m0Var);
            }
            return super.B(m0Var);
        }

        @Override // androidx.media3.extractor.a1
        public void c(long j10) {
            this.P = j10;
        }

        @Override // androidx.media3.exoplayer.source.p1, androidx.media3.extractor.a1
        public void g(long j10, int i10, int i11, int i12, @androidx.annotation.q0 a1.a aVar) {
            int i13 = i10 & (-536870913);
            com.google.common.base.j0.g0(this.Q != -1);
            int iL = L();
            super.g(j10, i13, i11, i12, aVar);
            if (L() == iL + 1) {
                n0(j10, i13);
            }
        }

        public void o0(int i10) {
            this.R = i10;
        }

        public void p0(int i10) {
            this.Q = i10;
        }

        public String toString() {
            return String.format("trackId: %s, mainTrackIndex: %s, compatibilityTrackIndex: %s", Integer.valueOf(this.O), Integer.valueOf(this.Q), Integer.valueOf(this.R));
        }
    }

    /* JADX INFO: compiled from: MediaExtractorCompatInternal.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f51257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f51258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f51259c;

        /* JADX INFO: Access modifiers changed from: private */
        public androidx.media3.common.m0 d(s3 s3Var, DecoderInputBuffer decoderInputBuffer) {
            s3Var.a();
            this.f51257a.X(s3Var, decoderInputBuffer, 2, false);
            androidx.media3.common.m0 m0Var = s3Var.f52820b;
            m0Var.getClass();
            s3Var.a();
            return m0Var;
        }

        public MediaFormat b(s3 s3Var, DecoderInputBuffer decoderInputBuffer) {
            androidx.media3.common.m0 m0VarD = d(s3Var, decoderInputBuffer);
            MediaFormat mediaFormatB = androidx.media3.common.util.g0.b(m0VarD);
            if (this.f51259c != null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    mediaFormatB.removeKey("codecs-string");
                }
                mediaFormatB.setString("mime", this.f51259c);
            }
            Pair pairZ = androidx.media3.common.util.m.z(m0VarD);
            if (pairZ != null) {
                mediaFormatB.setInteger("profile", ((Integer) pairZ.first).intValue());
                mediaFormatB.setInteger("level", ((Integer) pairZ.second).intValue());
            }
            return mediaFormatB;
        }

        public void c() {
            this.f51257a.k0(1);
            this.f51257a.v();
        }

        public int e() {
            return this.f51257a.O;
        }

        public String toString() {
            return String.format("MediaExtractorSampleQueue: %s, isCompatibilityTrack: %s, compatibilityTrackMimeType: %s", this.f51257a, Boolean.valueOf(this.f51258b), this.f51259c);
        }

        private d(c cVar, boolean z10, @androidx.annotation.q0 String str) {
            this.f51257a = cVar;
            this.f51258b = z10;
            this.f51259c = str;
        }
    }

    /* JADX INFO: compiled from: MediaExtractorCompatInternal.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque<a> f51260a = new ArrayDeque<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayDeque<a> f51261b = new ArrayDeque<>();

        /* JADX INFO: compiled from: MediaExtractorCompatInternal.java */
        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f51262a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public long f51263b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f51264c;

            public a(long j10, int i10, int i11) {
                a(j10, i10, i11);
            }

            public void a(long j10, int i10, int i11) {
                this.f51263b = j10;
                this.f51262a = i10;
                this.f51264c = i11;
            }
        }

        private a d(long j10, int i10, int i11) {
            a aVar = this.f51260a.isEmpty() ? new a(j10, i10, i11) : this.f51260a.pop();
            aVar.a(j10, i10, i11);
            return aVar;
        }

        public void a(long j10, int i10, int i11) {
            this.f51261b.addLast(d(j10, i10, i11));
        }

        public void b() {
            Iterator<a> it = this.f51261b.iterator();
            while (it.hasNext()) {
                this.f51260a.push(it.next());
            }
            this.f51261b.clear();
        }

        public boolean c() {
            return this.f51261b.isEmpty();
        }

        @androidx.annotation.q0
        public a e() {
            return this.f51261b.peekFirst();
        }

        public a f() {
            a aVarRemoveFirst = this.f51261b.removeFirst();
            this.f51260a.push(aVarRemoveFirst);
            return aVarRemoveFirst;
        }
    }

    public b4(androidx.media3.exoplayer.source.e1 e1Var, o.a aVar) {
        this.f51236a = e1Var;
        this.f51237b = aVar;
    }

    private void A(DecoderInputBuffer decoderInputBuffer) {
        ArrayList<d> arrayList = this.f51240e;
        e.a aVarE = this.f51242g.e();
        aVarE.getClass();
        c cVar = arrayList.get(aVarE.f51264c).f51257a;
        int iX = cVar.X(this.f51243h, decoderInputBuffer, 1, false);
        if (iX == -5) {
            iX = cVar.X(this.f51243h, decoderInputBuffer, 1, false);
        }
        this.f51243h.a();
        com.google.common.base.j0.g0(iX == -4);
    }

    private void B(MediaCodec.CryptoInfo cryptoInfo) {
        androidx.media3.decoder.c cVar = this.f51245j.f50211c;
        cVar.getClass();
        MediaCodec.CryptoInfo cryptoInfoA = cVar.a();
        cryptoInfo.numSubSamples = cryptoInfoA.numSubSamples;
        cryptoInfo.numBytesOfClearData = cryptoInfoA.numBytesOfClearData;
        cryptoInfo.numBytesOfEncryptedData = cryptoInfoA.numBytesOfEncryptedData;
        cryptoInfo.key = cryptoInfoA.key;
        cryptoInfo.iv = cryptoInfoA.iv;
        cryptoInfo.mode = cryptoInfoA.mode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void C(androidx.media3.datasource.o oVar, androidx.media3.datasource.v vVar) throws IOException {
        int iF;
        com.google.common.base.j0.g0(!this.f51247l);
        this.f51247l = true;
        this.f51248m = vVar.f50135g;
        this.f51249n = oVar;
        long jA = oVar.a(vVar);
        androidx.media3.exoplayer.source.e1 e1Var = this.f51236a;
        androidx.media3.datasource.o oVar2 = this.f51249n;
        Uri uri = oVar2.getUri();
        uri.getClass();
        Throwable th = null;
        e1Var.b(oVar2, uri, this.f51249n.b(), 0L, jA, new b());
        boolean z10 = true;
        while (z10) {
            try {
                iF = this.f51236a.f(this.f51238c);
            } catch (Exception | OutOfMemoryError e10) {
                th = e10;
                iF = -1;
            }
            boolean z11 = !this.f51252q || this.f51253r < this.f51241f.size() || this.f51251p == null;
            if (th != null || (z11 && iF == -1)) {
                E();
                throw ParserException.a(th != null ? "Exception encountered while parsing input media." : "Reached end of input before preparation completed.", th);
            }
            if (iF == 1) {
                F(this.f51238c.f56481a);
            }
            z10 = z11;
        }
    }

    private void F(long j10) throws IOException {
        androidx.media3.datasource.o oVar = this.f51249n;
        oVar.getClass();
        Uri uri = oVar.getUri();
        uri.getClass();
        androidx.media3.datasource.u.a(oVar);
        long jA = oVar.a(j(uri, this.f51248m + j10));
        if (jA != -1) {
            jA += j10;
        }
        this.f51236a.b(oVar, uri, oVar.b(), j10, jA, new b());
    }

    private void R() {
        d dVar = this.f51240e.get(this.f51242g.f().f51264c);
        if (dVar.f51258b) {
            return;
        }
        dVar.c();
    }

    @xc.e(expression = {"sampleMetadataQueue.peekFirst()"}, result = true)
    private boolean i() {
        int iF;
        try {
            y();
            boolean z10 = false;
            while (true) {
                if (!this.f51242g.c()) {
                    Set<Integer> set = this.f51246k;
                    e.a aVarE = this.f51242g.e();
                    aVarE.getClass();
                    if (set.contains(Integer.valueOf(aVarE.f51264c))) {
                        return true;
                    }
                    R();
                } else {
                    if (z10) {
                        return false;
                    }
                    try {
                        iF = this.f51236a.f(this.f51238c);
                    } catch (Exception | OutOfMemoryError e10) {
                        androidx.media3.common.util.c0.o("MediaExtractorCompatInt", "Treating exception as the end of input.", e10);
                    }
                    if (iF == -1) {
                        z10 = true;
                    } else if (iF == 1) {
                        F(this.f51238c.f56481a);
                    }
                }
            }
        } catch (IOException e11) {
            androidx.media3.common.util.c0.o("MediaExtractorCompatInt", "Treating exception as the end of input.", e11);
            return false;
        }
    }

    private androidx.media3.datasource.v j(Uri uri, long j10) {
        v.b bVar = new v.b();
        bVar.j(uri);
        bVar.i(j10);
        bVar.c(6);
        Map<String, String> map = this.f51254s;
        if (map != null) {
            bVar.f(map);
        }
        return bVar.a();
    }

    private void y() throws IOException {
        androidx.media3.extractor.t0 t0Var = this.f51250o;
        if (t0Var == null) {
            return;
        }
        t0Var.getClass();
        this.f51236a.a(t0Var.f56492b, t0Var.f56491a);
        F(t0Var.f56492b);
        this.f51250o = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void z(c cVar, androidx.media3.common.m0 m0Var) {
        boolean z10 = true;
        this.f51253r++;
        cVar.p0(this.f51240e.size());
        Object[] objArr = 0;
        this.f51240e.add(new d(cVar, false, null));
        String strJ = MediaCodecUtil.j(m0Var);
        if (strJ != null) {
            cVar.o0(this.f51240e.size());
            this.f51240e.add(new d(cVar, z10, strJ));
        }
    }

    public int D(ByteBuffer byteBuffer, int i10) {
        if (!i()) {
            return -1;
        }
        byteBuffer.position(i10);
        byteBuffer.limit(byteBuffer.capacity());
        DecoderInputBuffer decoderInputBuffer = this.f51244i;
        decoderInputBuffer.f50212d = byteBuffer;
        A(decoderInputBuffer);
        byteBuffer.flip();
        byteBuffer.position(i10);
        this.f51244i.f50212d = null;
        return byteBuffer.remaining();
    }

    public void E() {
        for (int i10 = 0; i10 < this.f51241f.size(); i10++) {
            this.f51241f.valueAt(i10).Y();
        }
        this.f51241f.clear();
        this.f51236a.release();
        this.f51250o = null;
        androidx.media3.datasource.u.a(this.f51249n);
        this.f51249n = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void G(long j10, int i10) {
        s0.a aVarB;
        androidx.media3.extractor.t0 t0Var;
        if (this.f51251p == null) {
            return;
        }
        if (this.f51246k.size() == 1) {
            androidx.media3.extractor.s0 s0Var = this.f51251p;
            if (s0Var instanceof androidx.media3.extractor.z0) {
                androidx.media3.extractor.z0 z0Var = (androidx.media3.extractor.z0) s0Var;
                int i11 = this.f51240e.get(this.f51246k.iterator().next().intValue()).f51257a.O;
                aVarB = z0Var.e(i11) ? z0Var.i(j10, i11) : z0Var.b(j10);
            } else {
                aVarB = this.f51251p.b(j10);
            }
        }
        if (i10 == 0) {
            t0Var = aVarB.f56486a;
        } else if (i10 == 1) {
            t0Var = aVarB.f56487b;
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            t0Var = Math.abs(j10 - aVarB.f56487b.f56491a) < Math.abs(j10 - aVarB.f56486a.f56491a) ? aVarB.f56487b : aVarB.f56486a;
        }
        this.f51242g.b();
        for (int i12 = 0; i12 < this.f51241f.size(); i12++) {
            this.f51241f.valueAt(i12).b0(false);
        }
        this.f51250o = t0Var;
    }

    public void H(int i10) {
        this.f51246k.add(Integer.valueOf(i10));
    }

    public void I(Context context, Uri uri, @androidx.annotation.q0 Map<String, String> map) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        if (androidx.media3.common.util.r1.s1(uri)) {
            String path = uri.getPath();
            path.getClass();
            O(path);
            return;
        }
        try {
            assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
        } catch (FileNotFoundException | SecurityException unused) {
        }
        if (assetFileDescriptorOpenAssetFileDescriptor == null) {
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                assetFileDescriptorOpenAssetFileDescriptor.close();
            }
            P(uri.toString(), map);
            return;
        }
        try {
            J(assetFileDescriptorOpenAssetFileDescriptor);
            assetFileDescriptorOpenAssetFileDescriptor.close();
        } catch (Throwable th) {
            try {
                assetFileDescriptorOpenAssetFileDescriptor.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void J(AssetFileDescriptor assetFileDescriptor) throws IOException {
        if (assetFileDescriptor.getDeclaredLength() == -1) {
            M(assetFileDescriptor.getFileDescriptor());
        } else {
            N(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getDeclaredLength());
        }
    }

    public void K(MediaDataSource mediaDataSource) throws IOException {
        C(new androidx.media3.datasource.d1(mediaDataSource, false), j(Uri.EMPTY, 0L));
    }

    public void L(Uri uri, long j10) throws IOException {
        C(this.f51237b.a(), j(uri, j10));
    }

    public void M(FileDescriptor fileDescriptor) throws IOException {
        N(fileDescriptor, 0L, -1L);
    }

    public void N(FileDescriptor fileDescriptor, long j10, long j11) throws IOException {
        C(new androidx.media3.datasource.c0(fileDescriptor, j10, j11), j(Uri.EMPTY, 0L));
    }

    public void O(String str) throws IOException {
        P(str, null);
    }

    public void P(String str, @androidx.annotation.q0 Map<String, String> map) throws IOException {
        this.f51254s = map;
        C(this.f51237b.a(), j(Uri.parse(str), 0L));
    }

    @androidx.annotation.x0(31)
    public void Q(LogSessionId logSessionId) {
        if (a4.a(logSessionId, LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.f51255t = logSessionId;
    }

    public void S(int i10) {
        this.f51246k.remove(Integer.valueOf(i10));
    }

    public boolean h() {
        if (!i()) {
            return false;
        }
        R();
        return i();
    }

    public androidx.media3.exoplayer.upstream.b k() {
        return this.f51239d;
    }

    public long l() {
        if (!i()) {
            return 0L;
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MIN_VALUE;
        for (int i10 = 0; i10 < this.f51240e.size(); i10++) {
            c cVar = this.f51240e.get(i10).f51257a;
            jMax2 = Math.max(jMax2, cVar.F());
            jMax = Math.max(jMax, cVar.E());
        }
        com.google.common.base.j0.g0(jMax != Long.MIN_VALUE);
        if (jMax2 == jMax) {
            return 0L;
        }
        return (jMax - (jMax2 != Long.MIN_VALUE ? jMax2 : 0L)) + 10000;
    }

    @androidx.annotation.q0
    public DrmInitData m() {
        for (int i10 = 0; i10 < this.f51240e.size(); i10++) {
            DrmInitData drmInitData = this.f51240e.get(i10).d(this.f51243h, this.f51244i).f48332t;
            if (drmInitData != null) {
                return drmInitData;
            }
        }
        return null;
    }

    @androidx.annotation.x0(31)
    public LogSessionId n() {
        LogSessionId logSessionId = this.f51255t;
        return logSessionId != null ? logSessionId : LogSessionId.LOG_SESSION_ID_NONE;
    }

    @androidx.annotation.x0(26)
    public PersistableBundle o() {
        String str;
        PersistableBundle persistableBundle = new PersistableBundle();
        String strD = this.f51236a.d();
        if (strD != null) {
            persistableBundle.putString("android.media.mediaextractor.fmt", strD);
        }
        if (!this.f51240e.isEmpty() && (str = this.f51240e.get(0).d(this.f51243h, this.f51244i).f48327o) != null) {
            persistableBundle.putString("android.media.mediaextractor.mime", str);
        }
        persistableBundle.putInt("android.media.mediaextractor.ntrk", this.f51240e.size());
        return persistableBundle;
    }

    @androidx.annotation.q0
    public Map<UUID, byte[]> p() {
        u.a aVarD;
        DrmInitData drmInitDataM = m();
        if (drmInitDataM == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < drmInitDataM.f47514d; i10++) {
            byte[] bArr = drmInitDataM.k(i10).f47519e;
            if (bArr != null && (aVarD = androidx.media3.extractor.mp4.u.d(bArr)) != null) {
                map.put(aVarD.f56251a, aVarD.f56253c);
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public boolean q(MediaCodec.CryptoInfo cryptoInfo) {
        if (!i() || (this.f51242g.e().f51262a & 2) == 0) {
            return false;
        }
        A(this.f51245j);
        B(cryptoInfo);
        return true;
    }

    public int r() {
        if (i()) {
            return this.f51242g.e().f51262a;
        }
        return -1;
    }

    public long s() {
        if (!i()) {
            return -1L;
        }
        A(this.f51245j);
        ByteBuffer byteBuffer = this.f51245j.f50212d;
        byteBuffer.getClass();
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        return iPosition;
    }

    public long t() {
        if (i()) {
            return this.f51242g.e().f51263b;
        }
        return -1L;
    }

    public int u() {
        if (i()) {
            return this.f51242g.e().f51264c;
        }
        return -1;
    }

    public int v() {
        return this.f51240e.size();
    }

    public MediaFormat w(int i10) {
        d dVar = this.f51240e.get(i10);
        MediaFormat mediaFormatB = dVar.b(this.f51243h, this.f51244i);
        long j10 = dVar.f51257a.P;
        if (j10 != -9223372036854775807L) {
            mediaFormatB.setLong("durationUs", j10);
            return mediaFormatB;
        }
        androidx.media3.extractor.s0 s0Var = this.f51251p;
        if (s0Var != null && s0Var.k() != -9223372036854775807L) {
            mediaFormatB.setLong("durationUs", this.f51251p.k());
        }
        return mediaFormatB;
    }

    public boolean x() {
        return l() == 0;
    }
}