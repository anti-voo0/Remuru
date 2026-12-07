package coil3.decode;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Size;
import androidx.annotation.x0;
import coil3.decode.k;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: StaticImageDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcoil3/decode/c0;", "Lcoil3/decode/k;", "Landroid/graphics/ImageDecoder$Source;", "source", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Lcoil3/request/p;", "options", "Lkotlinx/coroutines/sync/h;", "parallelismLock", "<init>", "(Landroid/graphics/ImageDecoder$Source;Ljava/lang/AutoCloseable;Lcoil3/request/p;Lkotlinx/coroutines/sync/h;)V", "Landroid/graphics/ImageDecoder;", "", "d", "(Landroid/graphics/ImageDecoder;)V", "Lcoil3/decode/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/ImageDecoder$Source;", "b", "Ljava/lang/AutoCloseable;", "c", "Lcoil3/request/p;", "Lkotlinx/coroutines/sync/h;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@x0(29)
@SourceDebugExtension({"SMAP\nStaticImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticImageDecoder.kt\ncoil3/decode/StaticImageDecoder\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n+ 3 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt\n*L\n1#1,166:1\n81#2,3:167\n85#2,2:171\n38#3:170\n*S KotlinDebug\n*F\n+ 1 StaticImageDecoder.kt\ncoil3/decode/StaticImageDecoder\n*L\n41#1:167,3\n41#1:171,2\n44#1:170\n*E\n"})
public final class c0 implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ImageDecoder.Source f68897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final AutoCloseable f68898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final coil3.request.p f68899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.h f68900d;

    /* JADX INFO: compiled from: StaticImageDecoder.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcoil3/decode/c0$a;", "Lcoil3/decode/k$a;", "Lkotlinx/coroutines/sync/h;", "parallelismLock", "<init>", "(Lkotlinx/coroutines/sync/h;)V", "Lcoil3/request/p;", "options", "", "b", "(Lcoil3/request/p;)Z", "Lcoil3/fetch/o;", "result", "Lcoil3/t;", "imageLoader", "Lcoil3/decode/k;", "a", "(Lcoil3/fetch/o;Lcoil3/request/p;Lcoil3/t;)Lcoil3/decode/k;", "Lkotlinx/coroutines/sync/h;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.sync.h f68901a;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        private final boolean b(coil3.request.p pVar) {
            Bitmap.Config configF = coil3.request.k.F(pVar);
            return configF == Bitmap.Config.ARGB_8888 || configF == Bitmap.Config.HARDWARE;
        }

        @Override // coil3.decode.k.a
        @qd.m
        public k a(@qd.l coil3.fetch.o oVar, @qd.l coil3.request.p pVar, @qd.l coil3.t tVar) {
            ImageDecoder.Source sourceB;
            if (b(pVar) && (sourceB = l0.b(oVar.c(), pVar, false)) != null) {
                return new c0(sourceB, oVar.c(), pVar, this.f68901a);
            }
            return null;
        }

        public a(@qd.l kotlinx.coroutines.sync.h hVar) {
            this.f68901a = hVar;
        }

        public /* synthetic */ a(kotlinx.coroutines.sync.h hVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? kotlinx.coroutines.sync.l.b(4, 0, 2, null) : hVar);
        }
    }

    /* JADX INFO: compiled from: StaticImageDecoder.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.decode.StaticImageDecoder", f = "StaticImageDecoder.kt", i = {0, 0}, l = {org.objectweb.asm.w.f117646b3}, m = "decode", n = {"this", "$this$withPermit$iv"}, s = {"L$0", "L$1"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f68902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f68903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f68904c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f68906e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f68904c = obj;
            this.f68906e |= Integer.MIN_VALUE;
            return c0.this.a(this);
        }
    }

    /* JADX INFO: compiled from: ImageDecoder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/graphics/ImageDecoder;", "decoder", "Landroid/graphics/ImageDecoder$ImageInfo;", "info", "Landroid/graphics/ImageDecoder$Source;", "source", "", "onHeaderDecoded", "(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$ImageInfo;Landroid/graphics/ImageDecoder$Source;)V", "androidx/core/graphics/l$a", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt$decodeBitmap$1\n+ 2 StaticImageDecoder.kt\ncoil3/decode/StaticImageDecoder\n+ 3 Size.kt\nandroidx/core/util/SizeKt\n+ 4 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,56:1\n46#2:57\n48#2,5:60\n47#2:65\n54#2,24:69\n37#3:58\n49#3:59\n23#4,3:66\n*S KotlinDebug\n*F\n+ 1 StaticImageDecoder.kt\ncoil3/decode/StaticImageDecoder\n*L\n46#1:58\n46#1:59\n47#1:66,3\n*E\n"})
    public static final class c implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f68908b;

        public c(Ref.BooleanRef booleanRef) {
            this.f68908b = booleanRef;
        }

        public final void onHeaderDecoded(@qd.l ImageDecoder imageDecoder, @qd.l ImageDecoder.ImageInfo imageInfo, @qd.l ImageDecoder.Source source) {
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            long jB = j.b(width, height, c0.this.f68899c.l(), c0.this.f68899c.k(), coil3.request.g.j(c0.this.f68899c));
            int i10 = (int) (jB >> 32);
            int i11 = (int) (jB & 4294967295L);
            if (width > 0 && height > 0 && (width != i10 || height != i11)) {
                double d10 = j.d(width, height, i10, i11, c0.this.f68899c.k());
                Ref.BooleanRef booleanRef = this.f68908b;
                boolean z10 = d10 < 1.0d;
                booleanRef.f108329a = z10;
                if (z10 || c0.this.f68899c.j() == coil3.size.c.EXACT) {
                    imageDecoder.setTargetSize(MathKt.K0(((double) width) * d10), MathKt.K0(d10 * ((double) height)));
                }
            }
            c0.this.d(imageDecoder);
        }
    }

    public c0(@qd.l ImageDecoder.Source source, @qd.l AutoCloseable autoCloseable, @qd.l coil3.request.p pVar, @qd.l kotlinx.coroutines.sync.h hVar) {
        this.f68897a = source;
        this.f68898b = autoCloseable;
        this.f68899c = pVar;
        this.f68900d = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(ImageDecoder imageDecoder) {
        imageDecoder.setAllocator(coil3.util.b.e(coil3.request.k.F(this.f68899c)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!coil3.request.k.D(this.f68899c) ? 1 : 0);
        if (coil3.request.k.I(this.f68899c) != null) {
            imageDecoder.setTargetColorSpace(coil3.request.k.I(this.f68899c));
        }
        imageDecoder.setUnpremultipliedRequired(!coil3.request.k.Q(this.f68899c));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil3.decode.k
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@qd.l Continuation<? super i> continuation) {
        b bVar;
        c0 c0Var;
        kotlinx.coroutines.sync.h hVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f68906e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f68906e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f68904c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f68906e;
        if (i11 == 0) {
            ResultKt.n(obj);
            kotlinx.coroutines.sync.h hVar2 = this.f68900d;
            bVar.f68902a = this;
            bVar.f68903b = hVar2;
            bVar.f68906e = 1;
            if (hVar2.g(bVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            c0Var = this;
            hVar = hVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (kotlinx.coroutines.sync.h) bVar.f68903b;
            c0Var = (c0) bVar.f68902a;
            ResultKt.n(obj);
        }
        try {
            AutoCloseable autoCloseable = c0Var.f68898b;
            try {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                i iVar = new i(coil3.x.g(androidx.core.graphics.k.a(c0Var.f68897a, androidx.core.graphics.i.a(c0Var.new c(booleanRef))), false, 1, null), booleanRef.f108329a);
                AutoCloseableKt.c(autoCloseable, null);
                return iVar;
            } finally {
            }
        } finally {
            hVar.release();
        }
    }
}