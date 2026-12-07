package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.audio.AudioOutput;
import androidx.media3.exoplayer.audio.AudioOutputProvider;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ForwardingAudioOutput.java */
/* JADX INFO: loaded from: classes3.dex */
public class s1 implements AudioOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioOutput f51140a;

    public s1(AudioOutput audioOutput) {
        this.f51140a = audioOutput;
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void c(androidx.media3.common.l1 l1Var) {
        this.f51140a.c(l1Var);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public androidx.media3.common.l1 d() {
        return this.f51140a.d();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    @androidx.media3.common.util.h1
    public void e(j4 j4Var) {
        this.f51140a.e(j4Var);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void flush() {
        this.f51140a.flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void g(float f10) {
        this.f51140a.g(f10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void i(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
        this.f51140a.i(audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public long j() {
        return this.f51140a.j();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void k(int i10, int i11) {
        this.f51140a.k(i10, i11);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public boolean l() {
        return this.f51140a.l();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    @androidx.media3.common.util.h1
    public boolean m(AudioOutputProvider.e eVar, AudioOutputProvider.b bVar, AudioOutputProvider.e eVar2) {
        return this.f51140a.m(eVar, bVar, eVar2);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void n(int i10) {
        this.f51140a.n(i10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void o() {
        this.f51140a.o();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public boolean p(ByteBuffer byteBuffer, int i10, long j10) throws AudioOutput.WriteException {
        return this.f51140a.p(byteBuffer, i10, j10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void pause() {
        this.f51140a.pause();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void play() {
        this.f51140a.play();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void q(AudioOutput.a aVar) {
        this.f51140a.q(aVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void r(AudioOutput.a aVar) {
        this.f51140a.r(aVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void release() {
        this.f51140a.release();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public int s() {
        return this.f51140a.s();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void stop() {
        this.f51140a.stop();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public int t() {
        return this.f51140a.t();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void u(float f10) {
        this.f51140a.u(f10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public boolean v() {
        return this.f51140a.v();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public long w() {
        return this.f51140a.w();
    }
}