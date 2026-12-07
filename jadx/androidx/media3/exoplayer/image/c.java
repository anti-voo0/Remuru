package androidx.media3.exoplayer.image;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.image.a;

/* JADX INFO: compiled from: ImageDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface c extends androidx.media3.decoder.d<DecoderInputBuffer, e, ImageDecoderException> {

    /* JADX INFO: compiled from: ImageDecoder.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Deprecated
        public static final a f52072a = new a.b();

        int a(m0 m0Var);

        c b();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.media3.decoder.d
    @q0
    e a() throws ImageDecoderException;

    @Override // androidx.media3.decoder.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    void b(DecoderInputBuffer decoderInputBuffer) throws ImageDecoderException;
}