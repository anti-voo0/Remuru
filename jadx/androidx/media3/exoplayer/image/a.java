package androidx.media3.exoplayer.image;

import android.content.Context;
import android.graphics.Point;
import androidx.annotation.q0;
import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.image.c;
import com.google.common.base.j0;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a extends androidx.media3.decoder.g<DecoderInputBuffer, e, ImageDecoderException> implements c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private final Context f52058o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f52059p;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.image.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    class C0440a extends e {
        C0440a() {
        }

        @Override // androidx.media3.decoder.e
        public void p() {
            a.this.t(this);
        }
    }

    /* synthetic */ a(Context context, int i10, C0440a c0440a) {
        this(context, i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.decoder.g
    @q0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException l(DecoderInputBuffer decoderInputBuffer, e eVar, boolean z10) {
        ByteBuffer byteBuffer = decoderInputBuffer.f50212d;
        byteBuffer.getClass();
        j0.g0(byteBuffer.hasArray());
        j0.d(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.f52059p;
            if (iMax == -1) {
                Context context = this.f52058o;
                if (context != null) {
                    Point pointQ0 = r1.q0(context);
                    int i10 = pointQ0.x;
                    int i11 = pointQ0.y;
                    m0 m0Var = decoderInputBuffer.f50210b;
                    if (m0Var != null) {
                        int i12 = m0Var.O;
                        if (i12 != -1) {
                            i10 *= i12;
                        }
                        int i13 = m0Var.P;
                        if (i13 != -1) {
                            i11 *= i13;
                        }
                    }
                    iMax = (Math.max(i10, i11) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            eVar.f52073e = androidx.media3.datasource.f.a(byteBuffer.array(), byteBuffer.remaining(), null, iMax);
            eVar.f50233b = decoderInputBuffer.f50214f;
            return null;
        } catch (ParserException e10) {
            return new ImageDecoderException("Could not decode image data with BitmapFactory.", e10);
        } catch (IOException e11) {
            return new ImageDecoderException(e11);
        }
    }

    @Override // androidx.media3.decoder.g, androidx.media3.decoder.d
    @q0
    public /* bridge */ /* synthetic */ e a() throws ImageDecoderException {
        return (e) a();
    }

    @Override // androidx.media3.decoder.d
    public String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // androidx.media3.decoder.g
    protected DecoderInputBuffer i() {
        return new DecoderInputBuffer(1, 0);
    }

    @Override // androidx.media3.decoder.g
    protected androidx.media3.decoder.e j() {
        return new C0440a();
    }

    protected e y() {
        return new C0440a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.decoder.g
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException k(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    private a(@q0 Context context, int i10) {
        super(new DecoderInputBuffer[1], new e[1]);
        this.f52058o = context;
        this.f52059p = i10;
    }

    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    public static final class b implements c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private final Context f52061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f52062c;

        @Deprecated
        public b() {
            this.f52061b = null;
            this.f52062c = -1;
        }

        @Override // androidx.media3.exoplayer.image.c.a
        public int a(m0 m0Var) {
            String str = m0Var.f48328p;
            return (str == null || !androidx.media3.common.h1.t(str)) ? i5.l(0, 0, 0, 0) : r1.n1(m0Var.f48328p) ? i5.l(4, 0, 0, 0) : i5.l(1, 0, 0, 0);
        }

        @Override // androidx.media3.exoplayer.image.c.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a(this.f52061b, this.f52062c, null);
        }

        @y5.a
        public b d(int i10) {
            j0.d(i10 == -1 || i10 > 0);
            this.f52062c = i10;
            return this;
        }

        public b(Context context) {
            context.getClass();
            this.f52061b = context;
            this.f52062c = -1;
        }
    }
}