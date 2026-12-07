package coil3.gif;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Size;
import androidx.activity.c1;
import androidx.annotation.x0;
import coil3.decode.a0;
import coil3.decode.d0;
import coil3.decode.e0;
import coil3.decode.j0;
import coil3.decode.k;
import coil3.decode.l0;
import coil3.decode.u;
import coil3.decode.y;
import coil3.decode.z;
import coil3.request.p;
import coil3.t;
import coil3.x;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.j2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w2;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: AnimatedImageDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcoil3/gif/f;", "Lcoil3/decode/k;", "Lcoil3/decode/u;", "source", "Lcoil3/request/p;", "options", "", "enforceMinimumFrameDelay", "<init>", "(Lcoil3/decode/u;Lcoil3/request/p;Z)V", "Landroid/graphics/ImageDecoder;", "", "f", "(Landroid/graphics/ImageDecoder;)V", "Landroid/graphics/drawable/Drawable;", "baseDrawable", "h", "(Landroid/graphics/drawable/Drawable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/decode/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/decode/u;", "b", "Lcoil3/request/p;", "c", "Z", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@x0(28)
@SourceDebugExtension({"SMAP\nAnimatedImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt\n*L\n1#1,162:1\n1#2:163\n52#3:164\n*S KotlinDebug\n*F\n+ 1 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n*L\n61#1:164\n*E\n"})
public final class f implements coil3.decode.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u f69052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p f69053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f69054c;

    /* JADX INFO: compiled from: AnimatedImageDecoder.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcoil3/gif/f$a;", "Lcoil3/decode/k$a;", "", "enforceMinimumFrameDelay", "<init>", "(Z)V", "Lokio/n;", "source", "b", "(Lokio/n;)Z", "Lcoil3/fetch/o;", "result", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/decode/k;", "a", "(Lcoil3/fetch/o;Lcoil3/request/p;Lcoil3/t;)Lcoil3/decode/k;", "Z", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f69055a;

        public a() {
            this(false, 1, null);
        }

        private final boolean b(okio.n nVar) {
            coil3.decode.j jVar = coil3.decode.j.f68918a;
            if (i.c(jVar, nVar) || i.b(jVar, nVar)) {
                return true;
            }
            return Build.VERSION.SDK_INT >= 30 && i.a(jVar, nVar);
        }

        @Override // coil3.decode.k.a
        @qd.m
        public coil3.decode.k a(@qd.l coil3.fetch.o oVar, @qd.l p pVar, @qd.l t tVar) {
            if (b(oVar.c().source())) {
                return new f(oVar.c(), pVar, this.f69055a);
            }
            return null;
        }

        public a(boolean z10) {
            this.f69055a = z10;
        }

        public /* synthetic */ a(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? Build.VERSION.SDK_INT < 34 : z10);
        }
    }

    /* JADX INFO: compiled from: AnimatedImageDecoder.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.gif.AnimatedImageDecoder", f = "AnimatedImageDecoder.kt", i = {0, 0, 1}, l = {57, w.K1}, m = "decode", n = {"this", "isSampled", "isSampled"}, s = {"L$0", "L$1", "L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f69058c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f69060e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f69058c = obj;
            this.f69060e |= Integer.MIN_VALUE;
            return f.this.a(this);
        }
    }

    /* JADX INFO: compiled from: ImageDecoder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/graphics/ImageDecoder;", "decoder", "Landroid/graphics/ImageDecoder$ImageInfo;", "info", "Landroid/graphics/ImageDecoder$Source;", "source", "", "onHeaderDecoded", "(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$ImageInfo;Landroid/graphics/ImageDecoder$Source;)V", "androidx/core/graphics/l$b", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt$decodeDrawable$1\n+ 2 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n+ 3 Size.kt\nandroidx/core/util/SizeKt\n+ 4 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,56:1\n63#2:57\n65#2,5:60\n64#2:65\n71#2,24:69\n37#3:58\n49#3:59\n23#4,3:66\n*S KotlinDebug\n*F\n+ 1 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n*L\n63#1:58\n63#1:59\n64#1:66,3\n*E\n"})
    public static final class c implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f69062b;

        public c(Ref.BooleanRef booleanRef) {
            this.f69062b = booleanRef;
        }

        public final void onHeaderDecoded(@qd.l ImageDecoder imageDecoder, @qd.l ImageDecoder.ImageInfo imageInfo, @qd.l ImageDecoder.Source source) {
            Size sizeA = d0.a(imageInfo);
            int width = sizeA.getWidth();
            int height = sizeA.getHeight();
            long jB = coil3.decode.j.b(width, height, f.this.f69053b.l(), f.this.f69053b.k(), coil3.request.g.j(f.this.f69053b));
            int i10 = (int) (jB >> 32);
            int i11 = (int) (jB & 4294967295L);
            if (width > 0 && height > 0 && (width != i10 || height != i11)) {
                double d10 = coil3.decode.j.d(width, height, i10, i11, f.this.f69053b.k());
                Ref.BooleanRef booleanRef = this.f69062b;
                boolean z10 = d10 < 1.0d;
                booleanRef.f108329a = z10;
                if (z10 || f.this.f69053b.j() == coil3.size.c.EXACT) {
                    e0.a(imageDecoder, MathKt.K0(((double) width) * d10), MathKt.K0(d10 * ((double) height)));
                }
            }
            f.this.f(imageDecoder);
        }
    }

    /* JADX INFO: compiled from: AnimatedImageDecoder.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.gif.AnimatedImageDecoder", f = "AnimatedImageDecoder.kt", i = {0, 0}, l = {132}, m = "wrapDrawable", n = {"this", "baseDrawable"}, s = {"L$0", "L$1"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f69065c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f69067e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f69065c = obj;
            this.f69067e |= Integer.MIN_VALUE;
            return f.this.h(null, this);
        }
    }

    /* JADX INFO: compiled from: AnimatedImageDecoder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.gif.AnimatedImageDecoder$wrapDrawable$2", f = "AnimatedImageDecoder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Drawable f69069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f69070c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f69071d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Drawable drawable, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f69069b = drawable;
            this.f69070c = function0;
            this.f69071d = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f69069b, this.f69070c, this.f69071d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f69068a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            coil3.gif.c.a(this.f69069b).registerAnimationCallback(coil3.gif.internal.e.b(this.f69070c, this.f69071d));
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public f(@qd.l u uVar, @qd.l p pVar, boolean z10) {
        this.f69052a = uVar;
        this.f69053b = pVar;
        this.f69054c = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(ImageDecoder imageDecoder) {
        y.a(imageDecoder, coil3.util.b.e(coil3.request.k.F(this.f69053b)) ? 3 : 1);
        z.a(imageDecoder, !coil3.request.k.D(this.f69053b) ? 1 : 0);
        if (coil3.request.k.I(this.f69053b) != null) {
            a0.a(imageDecoder, coil3.request.k.I(this.f69053b));
        }
        h hVarD = l.d(this.f69053b);
        coil3.gif.a.a(imageDecoder, hVarD != null ? new coil3.gif.internal.d(hVarD) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable g(f fVar, Ref.BooleanRef booleanRef) throws Exception {
        u uVarA = coil3.gif.internal.b.a(fVar.f69052a, fVar.f69054c);
        try {
            ImageDecoder.Source sourceB = l0.b(uVarA, fVar.f69053b, true);
            if (sourceB == null) {
                okio.n nVarSource = uVarA.source();
                try {
                    ByteBuffer byteBufferG = coil3.gif.internal.e.g(nVarSource);
                    nVarSource.close();
                    sourceB = j0.a(byteBufferG);
                } finally {
                }
            }
            Drawable drawableA = androidx.core.graphics.j.a(sourceB, androidx.core.graphics.i.a(fVar.new c(booleanRef)));
            c1.a(uVarA);
            return drawableA;
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Drawable drawable, Continuation<? super Drawable> continuation) {
        d dVar;
        f fVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f69067e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f69067e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f69065c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f69067e;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (!coil3.gif.b.a(drawable)) {
                return drawable;
            }
            coil3.gif.d.a(coil3.gif.c.a(drawable), l.l(this.f69053b));
            Function0<Unit> function0J = l.j(this.f69053b);
            Function0<Unit> function0G = l.g(this.f69053b);
            if (function0J != null || function0G != null) {
                w2 w2VarU0 = j1.e().U0();
                e eVar = new e(drawable, function0J, function0G, null);
                dVar.f69063a = this;
                dVar.f69064b = drawable;
                dVar.f69067e = 1;
                if (kotlinx.coroutines.i.h(w2VarU0, eVar, dVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            fVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            drawable = (Drawable) dVar.f69064b;
            fVar = (f) dVar.f69063a;
            ResultKt.n(obj);
        }
        return new coil3.size.h(drawable, fVar.f69053b.k());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil3.decode.k
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@qd.l Continuation<? super coil3.decode.i> continuation) {
        b bVar;
        Ref.BooleanRef booleanRef;
        f fVar;
        Ref.BooleanRef booleanRef2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f69060e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f69060e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objH = bVar.f69058c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f69060e;
        if (i11 == 0) {
            ResultKt.n(objH);
            final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
            Function0 function0 = new Function0() { // from class: coil3.gif.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f.g(this.f69050a, booleanRef3);
                }
            };
            bVar.f69056a = this;
            bVar.f69057b = booleanRef3;
            bVar.f69060e = 1;
            Object objC = j2.c(null, function0, bVar, 1, null);
            if (objC != coroutineSingletons) {
                booleanRef = booleanRef3;
                objH = objC;
                fVar = this;
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef2 = (Ref.BooleanRef) bVar.f69056a;
            ResultKt.n(objH);
            return new coil3.decode.i(x.e((Drawable) objH), booleanRef2.f108329a);
        }
        booleanRef = (Ref.BooleanRef) bVar.f69057b;
        fVar = (f) bVar.f69056a;
        ResultKt.n(objH);
        bVar.f69056a = booleanRef;
        bVar.f69057b = null;
        bVar.f69060e = 2;
        objH = fVar.h((Drawable) objH, bVar);
        if (objH != coroutineSingletons) {
            booleanRef2 = booleanRef;
            return new coil3.decode.i(x.e((Drawable) objH), booleanRef2.f108329a);
        }
        return coroutineSingletons;
    }

    public /* synthetic */ f(u uVar, p pVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uVar, pVar, (i10 & 4) != 0 ? Build.VERSION.SDK_INT < 34 : z10);
    }
}