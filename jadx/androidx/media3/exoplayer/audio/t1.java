package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.audio.AudioOutputProvider;

/* JADX INFO: compiled from: ForwardingAudioOutputProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public class t1 implements AudioOutputProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AudioOutputProvider f51143d;

    public t1(AudioOutputProvider audioOutputProvider) {
        this.f51143d = audioOutputProvider;
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    @androidx.media3.common.util.h1
    public void h(androidx.media3.common.util.k kVar) {
        this.f51143d.h(kVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public AudioOutputProvider.c i(AudioOutputProvider.b bVar) {
        return this.f51143d.i(bVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public void j(AudioOutputProvider.d dVar) {
        this.f51143d.j(dVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public AudioOutput k(AudioOutputProvider.e eVar) throws AudioOutputProvider.InitializationException {
        return this.f51143d.k(eVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public AudioOutputProvider.e l(AudioOutputProvider.b bVar) throws AudioOutputProvider.ConfigurationException {
        return this.f51143d.l(bVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public void m(AudioOutputProvider.d dVar) {
        this.f51143d.m(dVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public void release() {
        this.f51143d.release();
    }
}