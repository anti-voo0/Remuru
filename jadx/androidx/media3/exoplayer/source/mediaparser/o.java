package androidx.media3.exoplayer.source.mediaparser;

import android.media.DrmInitData;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.MediaParser$InputReader;
import android.media.MediaParser$OutputConsumer;
import android.util.Pair;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.b0;
import androidx.media3.common.m0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.c1;
import androidx.media3.common.util.g0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.source.j0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.p0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t0;
import androidx.media3.extractor.u;
import com.google.common.collect.k6;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: OutputConsumerAdapterV30.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@x0(30)
public final class o implements MediaParser$OutputConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<a1> f53387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<m0> f53388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<MediaCodec.CryptoInfo> f53389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<a1.a> f53390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f53391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f53392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f53393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private final m0 f53394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u f53395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private MediaParser.SeekMap f53396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private MediaParser.SeekMap f53397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private String f53398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private androidx.media3.extractor.g f53399m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private c1 f53400n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<m0> f53401o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f53402p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f53403q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f53404r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f53405s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f53406t;
    private static final String A = "chunk-index-long-us-times";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f53381u = "OConsumerAdapterV30";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f53383w = "track-type-string";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f53384x = "chunk-index-int-sizes";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f53385y = "chunk-index-long-offsets";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f53386z = "chunk-index-long-us-durations";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> f53382v = Pair.create(MediaParser.SeekPoint.START, MediaParser.SeekPoint.START);
    private static final Pattern B = Pattern.compile("pattern \\(encrypt: (\\d+), skip: (\\d+)\\)");

    /* JADX INFO: compiled from: OutputConsumerAdapterV30.java */
    private static final class b implements b0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        public MediaParser$InputReader f53407b;

        private b() {
        }

        @Override // androidx.media3.common.b0
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            MediaParser$InputReader mediaParser$InputReader = this.f53407b;
            r1.o(mediaParser$InputReader);
            return p.a(mediaParser$InputReader).read(bArr, i10, i11);
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: OutputConsumerAdapterV30.java */
    private static final class c implements s0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaParser.SeekMap f53408a;

        public c(MediaParser.SeekMap seekMap) {
            this.f53408a = seekMap;
        }

        private static t0 c(MediaParser.SeekPoint seekPoint) {
            return new t0(seekPoint.timeMicros, seekPoint.position);
        }

        @Override // androidx.media3.extractor.s0
        public s0.a b(long j10) {
            Pair pairA = androidx.media3.exoplayer.source.chunk.p.a(this.f53408a, j10);
            Object obj = pairA.first;
            if (obj != pairA.second) {
                return new s0.a(c(j0.a(obj)), c(j0.a(pairA.second)));
            }
            t0 t0VarC = c(j0.a(obj));
            return new s0.a(t0VarC, t0VarC);
        }

        @Override // androidx.media3.extractor.s0
        public boolean d() {
            return this.f53408a.isSeekable();
        }

        @Override // androidx.media3.extractor.s0
        public long k() {
            long durationMicros = this.f53408a.getDurationMicros();
            if (durationMicros != -2147483648L) {
                return durationMicros;
            }
            return -9223372036854775807L;
        }
    }

    public o() {
        this(null, -2, false);
    }

    private void b(int i10) {
        for (int size = this.f53387a.size(); size <= i10; size++) {
            this.f53387a.add(null);
            this.f53388b.add(null);
            this.f53389c.add(null);
            this.f53390d.add(null);
        }
    }

    private static int e(MediaFormat mediaFormat, String str, int i10) {
        if (mediaFormat.getInteger(str, 0) != 0) {
            return i10;
        }
        return 0;
    }

    private static List<byte[]> f(MediaFormat mediaFormat) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            StringBuilder sb2 = new StringBuilder("csd-");
            int i11 = i10 + 1;
            sb2.append(i10);
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer(sb2.toString());
            if (byteBuffer == null) {
                return arrayList;
            }
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            arrayList.add(bArr);
            i10 = i11;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static String g(String str) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -2063506020:
                if (str.equals("android.media.mediaparser.Mp4Parser")) {
                    b10 = 0;
                }
                break;
            case -1870824006:
                if (str.equals("android.media.mediaparser.OggParser")) {
                    b10 = 1;
                }
                break;
            case -1566427438:
                if (str.equals("android.media.mediaparser.TsParser")) {
                    b10 = 2;
                }
                break;
            case -900207883:
                if (str.equals("android.media.mediaparser.AdtsParser")) {
                    b10 = 3;
                }
                break;
            case -589864617:
                if (str.equals("android.media.mediaparser.WavParser")) {
                    b10 = 4;
                }
                break;
            case 52265814:
                if (str.equals("android.media.mediaparser.PsParser")) {
                    b10 = 5;
                }
                break;
            case 116768877:
                if (str.equals("android.media.mediaparser.FragmentedMp4Parser")) {
                    b10 = 6;
                }
                break;
            case 376876796:
                if (str.equals("android.media.mediaparser.Ac3Parser")) {
                    b10 = 7;
                }
                break;
            case 703268017:
                if (str.equals("android.media.mediaparser.AmrParser")) {
                    b10 = 8;
                }
                break;
            case 768643067:
                if (str.equals("android.media.mediaparser.FlacParser")) {
                    b10 = 9;
                }
                break;
            case 965962719:
                if (str.equals("android.media.mediaparser.MatroskaParser")) {
                    b10 = 10;
                }
                break;
            case 1264380477:
                if (str.equals("android.media.mediaparser.Ac4Parser")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case 1343957595:
                if (str.equals("android.media.mediaparser.Mp3Parser")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 2063134683:
                if (str.equals("android.media.mediaparser.FlvParser")) {
                    b10 = 13;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 6:
                return "video/mp4";
            case 1:
                return "audio/ogg";
            case 2:
                return "video/mp2t";
            case 3:
                return "audio/mp4a-latm";
            case 4:
                return "audio/raw";
            case 5:
                return "video/mp2p";
            case 7:
                return "audio/ac3";
            case 8:
                return "audio/amr";
            case 9:
                return "audio/flac";
            case 10:
                return "video/webm";
            case 11:
                return "audio/ac4";
            case 12:
                return "audio/mpeg";
            case 13:
                return "video/x-flv";
            default:
                throw new IllegalArgumentException("Illegal parser name: ".concat(str));
        }
    }

    private static int j(MediaFormat mediaFormat) {
        return e(mediaFormat, "is-autoselect", 4) | (mediaFormat.getInteger("is-default", 0) != 0 ? 1 : 0) | (mediaFormat.getInteger("is-forced-subtitle", 0) != 0 ? 2 : 0);
    }

    private void k() {
        if (!this.f53404r || this.f53405s) {
            return;
        }
        int size = this.f53387a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f53387a.get(i10) == null) {
                return;
            }
        }
        this.f53395i.o();
        this.f53405s = true;
    }

    private boolean l(MediaFormat mediaFormat) {
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("chunk-index-int-sizes");
        if (byteBuffer == null) {
            return false;
        }
        IntBuffer intBufferAsIntBuffer = byteBuffer.asIntBuffer();
        ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("chunk-index-long-offsets");
        byteBuffer2.getClass();
        LongBuffer longBufferAsLongBuffer = byteBuffer2.asLongBuffer();
        ByteBuffer byteBuffer3 = mediaFormat.getByteBuffer("chunk-index-long-us-durations");
        byteBuffer3.getClass();
        LongBuffer longBufferAsLongBuffer2 = byteBuffer3.asLongBuffer();
        ByteBuffer byteBuffer4 = mediaFormat.getByteBuffer("chunk-index-long-us-times");
        byteBuffer4.getClass();
        LongBuffer longBufferAsLongBuffer3 = byteBuffer4.asLongBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        long[] jArr = new long[longBufferAsLongBuffer.remaining()];
        long[] jArr2 = new long[longBufferAsLongBuffer2.remaining()];
        long[] jArr3 = new long[longBufferAsLongBuffer3.remaining()];
        intBufferAsIntBuffer.get(iArr);
        longBufferAsLongBuffer.get(jArr);
        longBufferAsLongBuffer2.get(jArr2);
        longBufferAsLongBuffer3.get(jArr3);
        androidx.media3.extractor.g gVar = new androidx.media3.extractor.g(iArr, jArr, jArr2, jArr3);
        this.f53399m = gVar;
        this.f53395i.t(gVar);
        return true;
    }

    @q0
    private a1.a r(int i10, @q0 MediaCodec.CryptoInfo cryptoInfo) {
        int i11;
        int i12;
        if (cryptoInfo == null) {
            return null;
        }
        if (this.f53389c.get(i10) == cryptoInfo) {
            a1.a aVar = this.f53390d.get(i10);
            aVar.getClass();
            return aVar;
        }
        try {
            Matcher matcher = B.matcher(cryptoInfo.toString());
            matcher.find();
            String strGroup = matcher.group(1);
            r1.o(strGroup);
            i11 = Integer.parseInt(strGroup);
            i12 = Integer.parseInt(matcher.group(2));
        } catch (RuntimeException e10) {
            c0.e("OConsumerAdapterV30", "Unexpected error while parsing CryptoInfo: " + cryptoInfo, e10);
            i11 = 0;
            i12 = 0;
        }
        a1.a aVar2 = new a1.a(cryptoInfo.mode, cryptoInfo.key, i11, i12);
        this.f53389c.set(i10, cryptoInfo);
        this.f53390d.set(i10, aVar2);
        return aVar2;
    }

    @q0
    private static DrmInitData s(@q0 String str, @q0 android.media.DrmInitData drmInitData) {
        if (drmInitData == null) {
            return null;
        }
        int schemeInitDataCount = drmInitData.getSchemeInitDataCount();
        DrmInitData.SchemeData[] schemeDataArr = new DrmInitData.SchemeData[schemeInitDataCount];
        for (int i10 = 0; i10 < schemeInitDataCount; i10++) {
            DrmInitData.SchemeInitData schemeInitDataAt = drmInitData.getSchemeInitDataAt(i10);
            schemeDataArr[i10] = new DrmInitData.SchemeData(schemeInitDataAt.uuid, null, schemeInitDataAt.mimeType, schemeInitDataAt.data);
        }
        return new androidx.media3.common.DrmInitData(str, schemeDataArr);
    }

    private m0 t(MediaParser.TrackData trackData) {
        MediaFormat mediaFormat = trackData.mediaFormat;
        String string = mediaFormat.getString("mime");
        int integer = mediaFormat.getInteger("caption-service-number", -1);
        m0.b bVar = new m0.b();
        bVar.d0(s(mediaFormat.getString("crypto-mode-fourcc"), trackData.drmInitData));
        bVar.X(this.f53398l);
        bVar.u0(mediaFormat.getInteger("bitrate", -1));
        bVar.U(mediaFormat.getInteger("channel-count", -1));
        bVar.W(g0.e(mediaFormat));
        bVar.A0(string);
        bVar.V(mediaFormat.getString("codecs-string"));
        bVar.g0(mediaFormat.getFloat("frame-rate", -1.0f));
        bVar.H0(mediaFormat.getInteger("width", -1));
        bVar.i0(mediaFormat.getInteger("height", -1));
        bVar.l0(f(mediaFormat));
        bVar.o0(mediaFormat.getString("language"));
        bVar.p0(mediaFormat.getInteger("max-input-size", -1));
        bVar.t0(mediaFormat.getInteger("exo-pcm-encoding", -1));
        int i10 = 0;
        bVar.z0(mediaFormat.getInteger("rotation-degrees", 0));
        bVar.B0(mediaFormat.getInteger("sample-rate", -1));
        bVar.C0(j(mediaFormat));
        bVar.e0(mediaFormat.getInteger("encoder-delay", 0));
        bVar.f0(mediaFormat.getInteger("encoder-padding", 0));
        bVar.v0(mediaFormat.getFloat("pixel-width-height-ratio-float", 1.0f));
        bVar.E0(mediaFormat.getLong("subsample-offset-us-long", Long.MAX_VALUE));
        bVar.R(integer);
        while (true) {
            if (i10 >= this.f53401o.size()) {
                break;
            }
            m0 m0Var = this.f53401o.get(i10);
            if (Objects.equals(m0Var.f48328p, string) && m0Var.M == integer) {
                bVar.o0(m0Var.f48316d);
                bVar.y0(m0Var.f48318f);
                bVar.C0(m0Var.f48317e);
                bVar.m0(m0Var.f48314b);
                bVar.n0(m0Var.f48315c);
                bVar.s0(m0Var.f48324l);
                break;
            }
            i10++;
        }
        return bVar.Q();
    }

    private static int u(@q0 String str) {
        if (str == null) {
            return -1;
        }
        switch (str) {
            case "metadata":
                return 5;
            case "unknown":
                return -1;
            case "text":
                return 3;
            case "audio":
                return 1;
            case "video":
                return 2;
            default:
                return androidx.media3.common.h1.n(str);
        }
    }

    public void a() {
        this.f53406t = true;
    }

    @q0
    public androidx.media3.extractor.g c() {
        return this.f53399m;
    }

    @q0
    public MediaParser.SeekMap d() {
        return this.f53396j;
    }

    @q0
    public m0[] h() {
        if (!this.f53404r) {
            return null;
        }
        m0[] m0VarArr = new m0[this.f53388b.size()];
        for (int i10 = 0; i10 < this.f53388b.size(); i10++) {
            m0 m0Var = this.f53388b.get(i10);
            m0Var.getClass();
            m0VarArr[i10] = m0Var;
        }
        return m0VarArr;
    }

    public Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> i(long j10) {
        MediaParser.SeekMap seekMap = this.f53397k;
        return seekMap != null ? androidx.media3.exoplayer.source.chunk.p.a(seekMap, j10) : f53382v;
    }

    public void m(u uVar) {
        this.f53395i = uVar;
    }

    public void n(List<m0> list) {
        this.f53401o = list;
    }

    public void o(long j10) {
        this.f53403q = j10;
    }

    public void onSampleCompleted(int i10, long j10, int i11, int i12, int i13, @q0 MediaCodec.CryptoInfo cryptoInfo) {
        long j11 = this.f53403q;
        if (j11 == -9223372036854775807L || j10 < j11) {
            c1 c1Var = this.f53400n;
            if (c1Var != null) {
                j10 = c1Var.a(j10);
            }
            a1 a1Var = this.f53387a.get(i10);
            a1Var.getClass();
            a1Var.g(j10, i11, i12, i13, r(i10, cryptoInfo));
        }
    }

    public void onSampleDataFound(int i10, MediaParser$InputReader mediaParser$InputReader) throws IOException {
        b(i10);
        this.f53391e.f53407b = mediaParser$InputReader;
        a1 a1VarB = this.f53387a.get(i10);
        if (a1VarB == null) {
            a1VarB = this.f53395i.b(i10, -1);
            this.f53387a.set(i10, a1VarB);
        }
        a1VarB.f(this.f53391e, (int) mediaParser$InputReader.getLength(), true);
    }

    public void onSeekMapFound(MediaParser.SeekMap seekMap) {
        s0 cVar;
        if (this.f53392f && this.f53396j == null) {
            this.f53396j = seekMap;
            return;
        }
        this.f53397k = seekMap;
        long durationMicros = seekMap.getDurationMicros();
        u uVar = this.f53395i;
        if (this.f53406t) {
            if (durationMicros == -2147483648L) {
                durationMicros = -9223372036854775807L;
            }
            cVar = new s0.b(durationMicros);
        } else {
            cVar = new c(seekMap);
        }
        uVar.t(cVar);
    }

    public void onTrackCountFound(int i10) {
        this.f53404r = true;
        k();
    }

    public void onTrackDataFound(int i10, MediaParser.TrackData trackData) {
        if (l(trackData.mediaFormat)) {
            return;
        }
        b(i10);
        a1 a1Var = this.f53387a.get(i10);
        if (a1Var == null) {
            String string = trackData.mediaFormat.getString("track-type-string");
            int iU = u(string != null ? string : trackData.mediaFormat.getString("mime"));
            if (iU == this.f53393g) {
                this.f53402p = i10;
            }
            a1 a1VarB = this.f53395i.b(i10, iU);
            this.f53387a.set(i10, a1VarB);
            if (string != null) {
                return;
            } else {
                a1Var = a1VarB;
            }
        }
        if (trackData.mediaFormat.containsKey("durationUs")) {
            a1Var.c(trackData.mediaFormat.getLong("durationUs"));
        }
        m0 m0VarT = t(trackData);
        m0 m0Var = this.f53394h;
        a1Var.e((m0Var == null || i10 != this.f53402p) ? m0VarT : m0VarT.m(m0Var));
        this.f53388b.set(i10, m0VarT);
        k();
    }

    public void p(String str) {
        this.f53398l = g(str);
    }

    public void q(c1 c1Var) {
        this.f53400n = c1Var;
    }

    public o(@q0 m0 m0Var, int i10, boolean z10) {
        this.f53392f = z10;
        this.f53394h = m0Var;
        this.f53393g = i10;
        this.f53387a = new ArrayList<>();
        this.f53388b = new ArrayList<>();
        this.f53389c = new ArrayList<>();
        this.f53390d = new ArrayList<>();
        this.f53391e = new b();
        this.f53395i = new p0();
        this.f53403q = -9223372036854775807L;
        this.f53401o = k6.I();
    }
}