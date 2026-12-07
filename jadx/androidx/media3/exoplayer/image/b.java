package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.image.c;
import com.google.common.base.j0;
import com.google.common.util.concurrent.t1;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: ExternallyLoadedImageDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b implements androidx.media3.exoplayer.image.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0441b f52063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DecoderInputBuffer f52064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f52065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private t1<Bitmap> f52066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f52067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f52068f;

    /* JADX INFO: compiled from: ExternallyLoadedImageDecoder.java */
    class a extends e {
        a() {
        }

        @Override // androidx.media3.decoder.e
        public void p() {
            f();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.image.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExternallyLoadedImageDecoder.java */
    public interface InterfaceC0441b {
        t1<Bitmap> a(c cVar);
    }

    /* JADX INFO: compiled from: ExternallyLoadedImageDecoder.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f52070a;

        public c(Uri uri) {
            this.f52070a = uri;
        }
    }

    /* JADX INFO: compiled from: ExternallyLoadedImageDecoder.java */
    public static final class d implements c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0441b f52071b;

        public d(InterfaceC0441b interfaceC0441b) {
            this.f52071b = interfaceC0441b;
        }

        @Override // androidx.media3.exoplayer.image.c.a
        public int a(m0 m0Var) {
            return i5.l(Objects.equals(m0Var.f48328p, "application/x-image-uri") ? 4 : androidx.media3.common.h1.t(m0Var.f48328p) ? 1 : 0, 0, 0, 0);
        }

        @Override // androidx.media3.exoplayer.image.c.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b b() {
            return new b(this.f52071b, null);
        }
    }

    /* synthetic */ b(InterfaceC0441b interfaceC0441b, a aVar) {
        this(interfaceC0441b);
    }

    private void h() {
        t1<Bitmap> t1Var = this.f52066d;
        if (t1Var != null) {
            t1Var.cancel(false);
            this.f52066d = null;
        }
        this.f52068f = false;
        this.f52064b.f();
        this.f52065c.p();
    }

    @Override // androidx.media3.decoder.d
    public void c(long j10) {
    }

    @Override // androidx.media3.exoplayer.image.c, androidx.media3.decoder.d
    /* JADX INFO: renamed from: e */
    public void b(DecoderInputBuffer decoderInputBuffer) {
        if (decoderInputBuffer.j()) {
            this.f52068f = true;
            decoderInputBuffer.f();
            return;
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f50212d;
        byteBuffer.getClass();
        j0.g0(byteBuffer.hasArray());
        this.f52066d = this.f52063a.a(new c(Uri.parse(new String(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.remaining(), StandardCharsets.UTF_8))));
        this.f52067e = decoderInputBuffer.f50214f;
        decoderInputBuffer.f();
    }

    @Override // androidx.media3.decoder.d
    public void flush() {
        h();
    }

    @Override // androidx.media3.decoder.d
    @q0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public DecoderInputBuffer d() {
        if (this.f52066d == null) {
            return this.f52064b;
        }
        return null;
    }

    @Override // androidx.media3.decoder.d
    public String getName() {
        return "externallyLoadedImageDecoder";
    }

    @Override // androidx.media3.decoder.d
    public void release() {
        h();
    }

    private b(InterfaceC0441b interfaceC0441b) {
        this.f52063a = interfaceC0441b;
        this.f52064b = new DecoderInputBuffer(1, 0);
        this.f52065c = new a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.media3.exoplayer.image.c, androidx.media3.decoder.d
    @q0
    public e a() throws ImageDecoderException {
        if (this.f52068f) {
            this.f52065c.e(4);
            this.f52068f = false;
            return this.f52065c;
        }
        t1<Bitmap> t1Var = this.f52066d;
        if (t1Var != null) {
            try {
                if (t1Var.isDone()) {
                    try {
                        this.f52065c.f52073e = (Bitmap) com.google.common.util.concurrent.h1.j(this.f52066d);
                        e eVar = this.f52065c;
                        eVar.f50233b = this.f52067e;
                        return eVar;
                    } catch (CancellationException e10) {
                        throw new ImageDecoderException(e10);
                    } catch (ExecutionException e11) {
                        throw new ImageDecoderException(e11.getCause());
                    }
                }
            } finally {
                this.f52066d = null;
            }
        }
        return null;
    }
}