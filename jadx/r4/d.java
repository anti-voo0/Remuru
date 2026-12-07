package r4;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import androidx.activity.c1;
import coil3.decode.g;
import coil3.decode.j;
import coil3.decode.k;
import coil3.decode.u;
import coil3.decode.w;
import coil3.fetch.o;
import coil3.n0;
import coil3.request.p;
import coil3.size.a;
import coil3.size.i;
import coil3.t;
import coil3.x;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import okio.v;
import qd.l;
import qd.m;
import r4.b;

/* JADX INFO: compiled from: VideoFrameDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u0019*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 ¨\u0006!"}, d2 = {"Lr4/d;", "Lcoil3/decode/k;", "Lcoil3/decode/u;", "source", "Lcoil3/request/p;", "options", "<init>", "(Lcoil3/decode/u;Lcoil3/request/p;)V", "Landroid/media/MediaMetadataRetriever;", "retriever", "", "b", "(Landroid/media/MediaMetadataRetriever;)J", "Landroid/graphics/Bitmap;", "inBitmap", "Lcoil3/size/i;", "size", "e", "(Landroid/graphics/Bitmap;Lcoil3/size/i;)Landroid/graphics/Bitmap;", "bitmap", "", "c", "(Landroid/graphics/Bitmap;Lcoil3/request/p;)Z", "d", "(Landroid/graphics/Bitmap;Lcoil3/request/p;Lcoil3/size/i;)Z", "", "f", "(Landroid/media/MediaMetadataRetriever;Lcoil3/decode/u;)V", "Lcoil3/decode/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/decode/u;", "Lcoil3/request/p;", "coil-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoFrameDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFrameDecoder.kt\ncoil3/video/VideoFrameDecoder\n+ 2 utils.kt\ncoil3/video/internal/UtilsKt\n+ 3 collections.kt\ncoil3/util/CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n+ 6 Dimension.kt\ncoil3/size/DimensionKt\n+ 7 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,273:1\n11#2,2:274\n15#2,4:281\n23#3,3:276\n1#4:279\n28#5:280\n43#6:285\n43#6:286\n43#6:291\n43#6:292\n95#7:287\n43#7,3:288\n*S KotlinDebug\n*F\n+ 1 VideoFrameDecoder.kt\ncoil3/video/VideoFrameDecoder\n*L\n52#1:274,2\n52#1:281,4\n69#1:276,3\n147#1:280\n178#1:285\n179#1:286\n211#1:291\n212#1:292\n190#1:287\n191#1:288,3\n*E\n"})
public final class d implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final u f118271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final p f118272b;

    /* JADX INFO: compiled from: VideoFrameDecoder.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lr4/d$a;", "Lcoil3/decode/k$a;", "<init>", "()V", "", "mimeType", "", "b", "(Ljava/lang/String;)Z", "Lcoil3/fetch/o;", "result", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/decode/k;", "a", "(Lcoil3/fetch/o;Lcoil3/request/p;Lcoil3/t;)Lcoil3/decode/k;", "coil-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements k.a {
        private final boolean b(String str) {
            return str != null && StringsKt.J2(str, "video/", false, 2, null);
        }

        @Override // coil3.decode.k.a
        @m
        public k a(@l o oVar, @l p pVar, @l t tVar) {
            if (b(oVar.b())) {
                return new d(oVar.c(), pVar);
            }
            return null;
        }
    }

    public d(@l u uVar, @l p pVar) {
        this.f118271a = uVar;
        this.f118272b = pVar;
    }

    private final long b(MediaMetadataRetriever mediaMetadataRetriever) {
        Long lR1;
        long jE = r4.a.e(this.f118272b);
        long jLongValue = 0;
        if (jE >= 0) {
            return jE;
        }
        double dK = r4.a.k(this.f118272b);
        if (dK < 0.0d) {
            return 0L;
        }
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
        if (strExtractMetadata != null && (lR1 = StringsKt.r1(strExtractMetadata)) != null) {
            jLongValue = lR1.longValue();
        }
        return MathKt.M0(dK * jLongValue) * ((long) 1000);
    }

    private final boolean c(Bitmap bitmap, p pVar) {
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        return config != config2 || coil3.request.k.F(pVar) == config2;
    }

    private final boolean d(Bitmap bitmap, p pVar, i iVar) {
        if (pVar.j() == coil3.size.c.INEXACT) {
            return true;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        coil3.size.a aVarF = iVar.f();
        int iH = aVarF instanceof a.C0700a ? ((a.C0700a) aVarF).h() : bitmap.getWidth();
        coil3.size.a aVarE = iVar.e();
        return j.d(width, height, iH, aVarE instanceof a.C0700a ? ((a.C0700a) aVarE).h() : bitmap.getHeight(), pVar.k()) == 1.0d;
    }

    private final Bitmap e(Bitmap bitmap, i iVar) {
        if (c(bitmap, this.f118272b) && d(bitmap, this.f118272b, iVar)) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        coil3.size.a aVarF = iVar.f();
        int iH = aVarF instanceof a.C0700a ? ((a.C0700a) aVarF).h() : bitmap.getWidth();
        coil3.size.a aVarE = iVar.e();
        float fD = (float) j.d(width, height, iH, aVarE instanceof a.C0700a ? ((a.C0700a) aVarE).h() : bitmap.getHeight(), this.f118272b.k());
        int iL0 = MathKt.L0(bitmap.getWidth() * fD);
        int iL02 = MathKt.L0(bitmap.getHeight() * fD);
        Bitmap.Config configF = coil3.request.k.F(this.f118272b) == Bitmap.Config.HARDWARE ? Bitmap.Config.ARGB_8888 : coil3.request.k.F(this.f118272b);
        Paint paint = new Paint(3);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iL0, iL02, configF);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(fD, fD);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    private final void f(MediaMetadataRetriever mediaMetadataRetriever, u uVar) throws IOException {
        u.a metadata = uVar.getMetadata();
        if (metadata instanceof b.c) {
            mediaMetadataRetriever.setDataSource(((b.c) metadata).a());
            return;
        }
        if (!(metadata instanceof coil3.decode.a)) {
            if (metadata instanceof g) {
                mediaMetadataRetriever.setDataSource(this.f118272b.c(), n0.a(((g) metadata).b()));
                return;
            }
            if (!(metadata instanceof w)) {
                if (uVar.X() == v.f115970b) {
                    mediaMetadataRetriever.setDataSource(uVar.file().B().getPath());
                    return;
                } else {
                    mediaMetadataRetriever.setDataSource(new s4.a(uVar.X().F(uVar.file())));
                    return;
                }
            }
            StringBuilder sb2 = new StringBuilder("android.resource://");
            w wVar = (w) metadata;
            sb2.append(wVar.b());
            sb2.append('/');
            sb2.append(wVar.c());
            mediaMetadataRetriever.setDataSource(sb2.toString());
            return;
        }
        AssetFileDescriptor assetFileDescriptorOpenFd = this.f118272b.c().getAssets().openFd(((coil3.decode.a) metadata).a());
        try {
            mediaMetadataRetriever.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            Unit unit = Unit.f107790a;
            assetFileDescriptorOpenFd.close();
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056 A[PHI: r3
      0x0056: PHI (r3v11 int) = (r3v8 int), (r3v8 int), (r3v33 int), (r3v33 int) binds: [B:35:0x0070, B:37:0x0076, B:22:0x0049, B:24:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // coil3.decode.k
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@l Continuation<? super coil3.decode.i> continuation) throws Exception {
        int iIntValue;
        Integer numP1;
        Integer numP12;
        int iIntValue2;
        i iVarA;
        int i10;
        Bitmap bitmapB;
        Integer numP13;
        Integer numP14;
        Integer numP15;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            f(mediaMetadataRetriever, this.f118271a);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
            int iIntValue3 = (strExtractMetadata == null || (numP15 = StringsKt.p1(strExtractMetadata)) == null) ? 0 : numP15.intValue();
            if (iIntValue3 == 90 || iIntValue3 == 270) {
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                iIntValue = (strExtractMetadata2 == null || (numP12 = StringsKt.p1(strExtractMetadata2)) == null) ? 0 : numP12.intValue();
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(18);
                iIntValue2 = (strExtractMetadata3 == null || (numP1 = StringsKt.p1(strExtractMetadata3)) == null) ? 0 : numP1.intValue();
            } else {
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(18);
                iIntValue = (strExtractMetadata4 == null || (numP14 = StringsKt.p1(strExtractMetadata4)) == null) ? 0 : numP14.intValue();
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(19);
                if (strExtractMetadata5 != null && (numP13 = StringsKt.p1(strExtractMetadata5)) != null) {
                    iIntValue2 = numP13.intValue();
                }
            }
            int width = iIntValue;
            int height = iIntValue2;
            if (width <= 0 || height <= 0) {
                iVarA = i.f69563d;
            } else {
                long jB = j.b(width, height, this.f118272b.l(), this.f118272b.k(), coil3.request.g.j(this.f118272b));
                double d10 = j.d(width, height, (int) (jB >> 32), (int) (jB & 4294967295L), this.f118272b.k());
                if (this.f118272b.j() == coil3.size.c.INEXACT && d10 > 1.0d) {
                    d10 = 1.0d;
                }
                iVarA = coil3.size.j.a(MathKt.K0(((double) width) * d10), MathKt.K0(d10 * ((double) height)));
            }
            i iVar = iVarA;
            long jB2 = b(mediaMetadataRetriever);
            coil3.size.a aVarA = iVar.a();
            coil3.size.a aVarB = iVar.b();
            int i11 = Build.VERSION.SDK_INT;
            Bitmap bitmapC = null;
            if (i11 < 28 || r4.a.b(this.f118272b) < 0) {
                if (i11 >= 27 && (aVarA instanceof a.C0700a) && (aVarB instanceof a.C0700a)) {
                    i10 = i11;
                    bitmapC = s4.i.c(mediaMetadataRetriever, jB2, r4.a.h(this.f118272b), ((a.C0700a) aVarA).h(), ((a.C0700a) aVarB).h(), coil3.request.k.F(this.f118272b));
                } else {
                    i10 = i11;
                    bitmapB = s4.i.b(mediaMetadataRetriever, jB2, r4.a.h(this.f118272b), coil3.request.k.F(this.f118272b));
                    if (bitmapB != null) {
                        width = bitmapB.getWidth();
                        height = bitmapB.getHeight();
                    }
                }
                bitmapB = bitmapC;
            } else {
                bitmapB = s4.i.a(mediaMetadataRetriever, r4.a.b(this.f118272b), coil3.request.k.F(this.f118272b));
                if (bitmapB != null) {
                    width = bitmapB.getWidth();
                    height = bitmapB.getHeight();
                    i10 = i11;
                } else {
                    i10 = i11;
                    bitmapB = bitmapC;
                }
            }
            if (bitmapB == null) {
                throw new IllegalStateException(("Failed to decode frame at " + jB2 + " microseconds.").toString());
            }
            Bitmap bitmapE = e(bitmapB, iVar);
            boolean z10 = true;
            if (width > 0 && height > 0 && j.d(width, height, bitmapE.getWidth(), bitmapE.getHeight(), this.f118272b.k()) >= 1.0d) {
                z10 = false;
            }
            coil3.decode.i iVar2 = new coil3.decode.i(x.e(new BitmapDrawable(this.f118272b.c().getResources(), bitmapE)), z10);
            if (i10 >= 29) {
                c1.a(mediaMetadataRetriever);
                return iVar2;
            }
            mediaMetadataRetriever.release();
            return iVar2;
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 29) {
                c1.a(mediaMetadataRetriever);
            } else {
                mediaMetadataRetriever.release();
            }
            throw th;
        }
    }
}