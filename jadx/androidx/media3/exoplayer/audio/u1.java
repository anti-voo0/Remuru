package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.audio.AudioSink;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ForwardingAudioSink.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class u1 implements AudioSink {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AudioSink f51146h;

    public u1(AudioSink audioSink) {
        this.f51146h = audioSink;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void A(AudioOutputProvider audioOutputProvider) {
        this.f51146h.A(audioOutputProvider);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean B(ByteBuffer byteBuffer, long j10, int i10) throws AudioSink.WriteException, AudioSink.InitializationException {
        return this.f51146h.B(byteBuffer, j10, i10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void C() throws AudioSink.WriteException {
        this.f51146h.C();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public long D(boolean z10) {
        return this.f51146h.D(z10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void E(long j10) {
        this.f51146h.E(j10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void F() {
        this.f51146h.F();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean a(androidx.media3.common.m0 m0Var) {
        return this.f51146h.a(m0Var);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean b() {
        return this.f51146h.b();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void c(androidx.media3.common.l1 l1Var) {
        this.f51146h.c(l1Var);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public androidx.media3.common.l1 d() {
        return this.f51146h.d();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void e(@androidx.annotation.q0 j4 j4Var) {
        this.f51146h.e(j4Var);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    @androidx.annotation.q0
    public androidx.media3.common.h f() {
        return this.f51146h.f();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() {
        this.f51146h.flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void g(float f10) {
        this.f51146h.g(f10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void h(androidx.media3.common.util.k kVar) {
        this.f51146h.h(kVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void i(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
        this.f51146h.i(audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void j(int i10) {
        this.f51146h.j(i10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    @androidx.annotation.x0(29)
    public void k(int i10, int i11) {
        this.f51146h.k(i10, i11);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void l(androidx.media3.common.h hVar) {
        this.f51146h.l(hVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean m() {
        return this.f51146h.m();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void n(androidx.media3.common.m mVar) {
        this.f51146h.n(mVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void o(int i10) {
        this.f51146h.o(i10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public long p() {
        return this.f51146h.p();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void pause() {
        this.f51146h.pause();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void play() {
        this.f51146h.play();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void q(AudioSink.b bVar) {
        this.f51146h.q(bVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    @androidx.annotation.x0(29)
    public void r(int i10) {
        this.f51146h.r(i10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void release() {
        this.f51146h.release();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void reset() {
        this.f51146h.reset();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void s() {
        this.f51146h.s();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void t(boolean z10) {
        this.f51146h.t(z10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void u(androidx.media3.common.m0 m0Var, int i10, @androidx.annotation.q0 int[] iArr) throws AudioSink.ConfigurationException {
        this.f51146h.u(m0Var, i10, iArr);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void v() {
        this.f51146h.v();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    @androidx.annotation.q0
    public e w() {
        return this.f51146h.w();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public int x(androidx.media3.common.m0 m0Var) {
        return this.f51146h.x(m0Var);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public q y(androidx.media3.common.m0 m0Var) {
        return this.f51146h.y(m0Var);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean z() {
        return this.f51146h.z();
    }
}