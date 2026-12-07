package androidx.media3.exoplayer;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaDataSource;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.PersistableBundle;
import androidx.media3.common.DrmInitData;
import androidx.media3.datasource.o;
import androidx.media3.datasource.w;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: MediaExtractorCompat.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@Deprecated
public final class y3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f55057b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f55058c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f55059d = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b4 f55060a;

    /* JADX INFO: compiled from: MediaExtractorCompat.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public y3(Context context) {
        this(new androidx.media3.extractor.n(), new w.a(context));
    }

    public void A(String str, @androidx.annotation.q0 Map<String, String> map) throws IOException {
        this.f55060a.P(str, map);
    }

    @androidx.annotation.x0(31)
    public void B(LogSessionId logSessionId) {
        this.f55060a.Q(logSessionId);
    }

    public void C(int i10) {
        this.f55060a.S(i10);
    }

    public boolean a() {
        return this.f55060a.h();
    }

    @androidx.annotation.m1(otherwise = 5)
    public androidx.media3.exoplayer.upstream.b b() {
        return this.f55060a.k();
    }

    public long c() {
        return this.f55060a.l();
    }

    @androidx.annotation.q0
    public DrmInitData d() {
        return this.f55060a.m();
    }

    @androidx.annotation.x0(31)
    public LogSessionId e() {
        return this.f55060a.n();
    }

    @androidx.annotation.x0(26)
    public PersistableBundle f() {
        return this.f55060a.o();
    }

    @androidx.annotation.q0
    public Map<UUID, byte[]> g() {
        return this.f55060a.p();
    }

    public boolean h(MediaCodec.CryptoInfo cryptoInfo) {
        return this.f55060a.q(cryptoInfo);
    }

    public int i() {
        return this.f55060a.r();
    }

    public long j() {
        return this.f55060a.s();
    }

    public long k() {
        return this.f55060a.t();
    }

    public int l() {
        return this.f55060a.u();
    }

    public int m() {
        return this.f55060a.v();
    }

    public MediaFormat n(int i10) {
        return this.f55060a.w(i10);
    }

    public boolean o() {
        return this.f55060a.x();
    }

    public int p(ByteBuffer byteBuffer, int i10) {
        return this.f55060a.D(byteBuffer, i10);
    }

    public void q() {
        this.f55060a.E();
    }

    public void r(long j10, int i10) {
        this.f55060a.G(j10, i10);
    }

    public void s(int i10) {
        this.f55060a.H(i10);
    }

    public void t(Context context, Uri uri, @androidx.annotation.q0 Map<String, String> map) throws IOException {
        this.f55060a.I(context, uri, map);
    }

    public void u(AssetFileDescriptor assetFileDescriptor) throws IOException {
        this.f55060a.J(assetFileDescriptor);
    }

    public void v(MediaDataSource mediaDataSource) throws IOException {
        this.f55060a.K(mediaDataSource);
    }

    public void w(Uri uri, long j10) throws IOException {
        this.f55060a.L(uri, j10);
    }

    public void x(FileDescriptor fileDescriptor) throws IOException {
        this.f55060a.M(fileDescriptor);
    }

    public void y(FileDescriptor fileDescriptor, long j10, long j11) throws IOException {
        this.f55060a.N(fileDescriptor, j10, j11);
    }

    public void z(String str) throws IOException {
        this.f55060a.O(str);
    }

    public y3(androidx.media3.extractor.x xVar, o.a aVar) {
        this.f55060a = new b4(new androidx.media3.exoplayer.source.c(xVar), aVar);
    }
}