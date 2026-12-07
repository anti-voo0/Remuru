package androidx.media3.exoplayer.source.ads;

import androidx.annotation.q0;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.util.h1;
import androidx.media3.common.z0;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import java.io.IOException;

/* JADX INFO: compiled from: AdsLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.ads.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdsLoader.java */
    @h1
    public interface InterfaceC0447a {
        default void a() {
        }

        default void b() {
        }

        default void c(androidx.media3.common.b bVar) {
        }

        default void d(AdsMediaSource.AdLoadException adLoadException, v vVar) {
        }
    }

    /* JADX INFO: compiled from: AdsLoader.java */
    public interface b {
        @q0
        a a(z0.b bVar);
    }

    @h1
    void a(AdsMediaSource adsMediaSource, v vVar, Object obj, androidx.media3.common.c cVar, InterfaceC0447a interfaceC0447a);

    @h1
    void b(AdsMediaSource adsMediaSource, InterfaceC0447a interfaceC0447a);

    @h1
    void c(int... iArr);

    @h1
    void d(AdsMediaSource adsMediaSource, int i10, int i11);

    void e(@q0 m1 m1Var);

    @h1
    default boolean f(AdsMediaSource adsMediaSource, o4 o4Var) {
        return false;
    }

    @h1
    void g(AdsMediaSource adsMediaSource, int i10, int i11, IOException iOException);

    void release();
}