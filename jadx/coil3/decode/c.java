package coil3.decode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import coil3.decode.k;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.j2;
import okio.c1;
import okio.m0;
import okio.w0;

/* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0003\u0013\u0019\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcoil3/decode/c;", "Lcoil3/decode/k;", "Lcoil3/decode/u;", "source", "Lcoil3/request/p;", "options", "Lkotlinx/coroutines/sync/h;", "parallelismLock", "Lcoil3/decode/q;", "exifOrientationStrategy", "<init>", "(Lcoil3/decode/u;Lcoil3/request/p;Lkotlinx/coroutines/sync/h;Lcoil3/decode/q;)V", "Landroid/graphics/BitmapFactory$Options;", "Lcoil3/decode/i;", "e", "(Landroid/graphics/BitmapFactory$Options;)Lcoil3/decode/i;", "Lcoil3/decode/l;", "exifData", "", "c", "(Landroid/graphics/BitmapFactory$Options;Lcoil3/decode/l;)V", "d", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/decode/u;", "b", "Lcoil3/request/p;", "Lkotlinx/coroutines/sync/h;", "Lcoil3/decode/q;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBitmapFactoryDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapFactoryDecoder.kt\ncoil3/decode/BitmapFactoryDecoder\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 bitmaps.kt\ncoil3/util/BitmapsKt\n+ 5 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n+ 6 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,211:1\n81#2,6:212\n1#3:218\n51#4:219\n28#5:220\n23#6,3:221\n*S KotlinDebug\n*F\n+ 1 BitmapFactoryDecoder.kt\ncoil3/decode/BitmapFactoryDecoder\n*L\n39#1:212,6\n86#1:219\n86#1:220\n127#1:221,3\n*E\n"})
public final class c implements k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f68883e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f68884f = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u f68885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final coil3.request.p f68886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.h f68887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final q f68888d;

    /* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/decode/c$a;", "", "<init>", "()V", "", "DEFAULT_MAX_PARALLELISM", "I", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR4\u0010\u0013\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcoil3/decode/c$b;", "Lokio/y;", "Lokio/c1;", "delegate", "<init>", "(Lokio/c1;)V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "b", "Ljava/lang/Exception;", "c", "()Ljava/lang/Exception;", "exception", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b extends okio.y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private Exception f68889b;

        public b(@qd.l c1 c1Var) {
            super(c1Var);
        }

        @Override // okio.y, okio.c1
        public long D4(@qd.l okio.l lVar, long j10) throws Exception {
            try {
                return super.D4(lVar, j10);
            } catch (Exception e10) {
                this.f68889b = e10;
                throw e10;
            }
        }

        @qd.m
        public final Exception c() {
            return this.f68889b;
        }
    }

    /* JADX INFO: renamed from: coil3.decode.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcoil3/decode/c$c;", "Lcoil3/decode/k$a;", "Lkotlinx/coroutines/sync/h;", "parallelismLock", "Lcoil3/decode/q;", "exifOrientationStrategy", "<init>", "(Lkotlinx/coroutines/sync/h;Lcoil3/decode/q;)V", "Lcoil3/fetch/o;", "result", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/decode/k;", "a", "(Lcoil3/fetch/o;Lcoil3/request/p;Lcoil3/t;)Lcoil3/decode/k;", "Lkotlinx/coroutines/sync/h;", "b", "Lcoil3/decode/q;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0688c implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.sync.h f68890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final q f68891b;

        /* JADX WARN: Multi-variable type inference failed */
        public C0688c() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @Override // coil3.decode.k.a
        @qd.l
        public k a(@qd.l coil3.fetch.o oVar, @qd.l coil3.request.p pVar, @qd.l coil3.t tVar) {
            return new c(oVar.c(), pVar, this.f68890a, this.f68891b);
        }

        public C0688c(@qd.l kotlinx.coroutines.sync.h hVar, @qd.l q qVar) {
            this.f68890a = hVar;
            this.f68891b = qVar;
        }

        public /* synthetic */ C0688c(kotlinx.coroutines.sync.h hVar, q qVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? kotlinx.coroutines.sync.l.b(4, 0, 2, null) : hVar, (i10 & 2) != 0 ? q.f68929c : qVar);
        }
    }

    /* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.decode.BitmapFactoryDecoder", f = "BitmapFactoryDecoder.kt", i = {0, 0, 1}, l = {212, 40}, m = "decode", n = {"this", "$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f68894c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f68896e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f68894c = obj;
            this.f68896e |= Integer.MIN_VALUE;
            return c.this.a(this);
        }
    }

    public c(@qd.l u uVar, @qd.l coil3.request.p pVar, @qd.l kotlinx.coroutines.sync.h hVar, @qd.l q qVar) {
        this.f68885a = uVar;
        this.f68886b = pVar;
        this.f68887c = hVar;
        this.f68888d = qVar;
    }

    private final void c(BitmapFactory.Options options, l lVar) {
        Bitmap.Config configF = coil3.request.k.F(this.f68886b);
        if (lVar.b() || lVar.a() > 0) {
            configF = coil3.util.b.i(configF);
        }
        if (coil3.request.k.D(this.f68886b) && configF == Bitmap.Config.ARGB_8888 && Intrinsics.g(options.outMimeType, "image/jpeg")) {
            configF = Bitmap.Config.RGB_565;
        }
        Bitmap.Config config = options.outConfig;
        Bitmap.Config config2 = Bitmap.Config.RGBA_F16;
        if (config == config2 && configF != Bitmap.Config.HARDWARE) {
            configF = config2;
        }
        options.inPreferredConfig = configF;
    }

    private final void d(BitmapFactory.Options options, l lVar) {
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i10 = s.b(lVar) ? options.outHeight : options.outWidth;
        int i11 = s.b(lVar) ? options.outWidth : options.outHeight;
        long jB = j.b(i10, i11, this.f68886b.l(), this.f68886b.k(), coil3.request.g.j(this.f68886b));
        int i12 = (int) (jB >> 32);
        int i13 = (int) (jB & 4294967295L);
        int iA = j.a(i10, i11, i12, i13, this.f68886b.k());
        options.inSampleSize = iA;
        double dC = j.c(((double) i10) / ((double) iA), ((double) i11) / ((double) iA), i12, i13, this.f68886b.k());
        if (this.f68886b.j() == coil3.size.c.INEXACT && dC > 1.0d) {
            dC = 1.0d;
        }
        boolean z10 = dC == 1.0d;
        options.inScaled = !z10;
        if (z10) {
            return;
        }
        if (dC > 1.0d) {
            options.inDensity = MathKt.K0(((double) Integer.MAX_VALUE) / dC);
            options.inTargetDensity = Integer.MAX_VALUE;
        } else {
            options.inDensity = Integer.MAX_VALUE;
            options.inTargetDensity = MathKt.K0(((double) Integer.MAX_VALUE) * dC);
        }
    }

    private final i e(BitmapFactory.Options options) throws Exception {
        b bVar = new b(this.f68885a.source());
        okio.n nVarE = m0.e(bVar);
        boolean z10 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(((w0) ((w0) nVarE).peek()).r0(), null, options);
        Exception excC = bVar.c();
        if (excC != null) {
            throw excC;
        }
        options.inJustDecodeBounds = false;
        r rVar = r.f68932a;
        l lVarA = rVar.a(options.outMimeType, nVarE, this.f68888d);
        Exception excC2 = bVar.c();
        if (excC2 != null) {
            throw excC2;
        }
        options.inMutable = false;
        if (coil3.request.k.I(this.f68886b) != null) {
            options.inPreferredColorSpace = coil3.request.k.I(this.f68886b);
        }
        options.inPremultiplied = coil3.request.k.Q(this.f68886b);
        c(options, lVarA);
        d(options, lVarA);
        try {
            w0 w0Var = (w0) nVarE;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(w0Var.r0(), null, options);
            w0Var.close();
            Exception excC3 = bVar.c();
            if (excC3 != null) {
                throw excC3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.f68886b.c().getResources().getDisplayMetrics().densityDpi);
            coil3.n nVarE2 = coil3.x.e(new BitmapDrawable(this.f68886b.c().getResources(), rVar.b(bitmapDecodeStream, lVarA)));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z10 = false;
            }
            return new i(nVarE2, z10);
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i f(c cVar) {
        return cVar.e(new BitmapFactory.Options());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil3.decode.k
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@qd.l Continuation<? super i> continuation) throws Throwable {
        d dVar;
        kotlinx.coroutines.sync.h hVar;
        final c cVar;
        kotlinx.coroutines.sync.h hVar2;
        Throwable th;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f68896e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f68896e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f68894c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f68896e;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                hVar = this.f68887c;
                dVar.f68892a = this;
                dVar.f68893b = hVar;
                dVar.f68896e = 1;
                if (hVar.g(dVar) != coroutineSingletons) {
                    cVar = this;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hVar2 = (kotlinx.coroutines.sync.h) dVar.f68892a;
                try {
                    ResultKt.n(obj);
                    i iVar = (i) obj;
                    hVar2.release();
                    return iVar;
                } catch (Throwable th2) {
                    th = th2;
                    hVar2.release();
                    throw th;
                }
            }
            kotlinx.coroutines.sync.h hVar3 = (kotlinx.coroutines.sync.h) dVar.f68893b;
            cVar = (c) dVar.f68892a;
            ResultKt.n(obj);
            hVar = hVar3;
            Function0 function0 = new Function0() { // from class: coil3.decode.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return c.f(this.f68882a);
                }
            };
            dVar.f68892a = hVar;
            dVar.f68893b = null;
            dVar.f68896e = 2;
            Object objC = j2.c(null, function0, dVar, 1, null);
            if (objC != coroutineSingletons) {
                hVar2 = hVar;
                obj = objC;
                i iVar2 = (i) obj;
                hVar2.release();
                return iVar2;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            hVar2 = hVar;
            th = th3;
            hVar2.release();
            throw th;
        }
    }

    public /* synthetic */ c(u uVar, coil3.request.p pVar, kotlinx.coroutines.sync.h hVar, q qVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uVar, pVar, (i10 & 4) != 0 ? kotlinx.coroutines.sync.l.b(Integer.MAX_VALUE, 0, 2, null) : hVar, (i10 & 8) != 0 ? q.f68929c : qVar);
    }
}