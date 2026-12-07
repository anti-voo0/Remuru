package androidx.compose.ui.graphics.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.media.Image;
import android.media.ImageReader;
import android.os.Looper;
import android.view.Surface;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j2;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayerSnapshot.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/layer/i0;", "Landroidx/compose/ui/graphics/layer/g0;", "<init>", "()V", "Landroidx/compose/ui/graphics/layer/c;", "graphicsLayer", "Landroid/graphics/Bitmap;", "a", "(Landroidx/compose/ui/graphics/layer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@androidx.annotation.x0(22)
@SourceDebugExtension({"SMAP\nLayerSnapshot.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayerSnapshot.android.kt\nandroidx/compose/ui/graphics/layer/LayerSnapshotV22\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,220:1\n54#2:221\n59#2:223\n85#3:222\n90#3:224\n351#4,11:225\n*S KotlinDebug\n*F\n+ 1 LayerSnapshot.android.kt\nandroidx/compose/ui/graphics/layer/LayerSnapshotV22\n*L\n83#1:221\n84#1:223\n83#1:222\n84#1:224\n89#1:225,11\n*E\n"})
public final class i0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final i0 f32712a = new i0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f32713b = 0;

    /* JADX INFO: compiled from: LayerSnapshot.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.graphics.layer.LayerSnapshotV22", f = "LayerSnapshot.android.kt", i = {0, 0, 0, 0}, l = {225}, m = "toBitmap", n = {"graphicsLayer", "looper", "reader", "$completion$iv"}, s = {"L$0", "L$1", "L$3", "L$4"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f32714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f32715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f32716c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f32717d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f32718e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f32719f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f32721h;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f32719f = obj;
            this.f32721h |= Integer.MIN_VALUE;
            return i0.this.a(null, this);
        }
    }

    /* JADX INFO: compiled from: LayerSnapshot.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/media/ImageReader;", "kotlin.jvm.PlatformType", "onImageAvailable"}, k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements ImageReader.OnImageAvailableListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<Image> f32722a;

        /* JADX WARN: Multi-variable type inference failed */
        b(kotlinx.coroutines.n<? super Image> nVar) {
            this.f32722a = nVar;
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public final void onImageAvailable(ImageReader imageReader) {
            kotlinx.coroutines.n<Image> nVar = this.f32722a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(imageReader.acquireLatestImage());
        }
    }

    private i0() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.graphics.layer.g0
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@qd.l c cVar, @qd.l Continuation<? super Bitmap> continuation) {
        a aVar;
        AutoCloseable autoCloseable;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f32721h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f32721h = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objX = aVar.f32719f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f32721h;
        if (i11 == 0) {
            ResultKt.n(objX);
            long jF = cVar.F();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = Looper.getMainLooper();
            }
            ImageReader imageReaderNewInstance = ImageReader.newInstance((int) (jF >> 32), (int) (jF & 4294967295L), 1, 1);
            try {
                aVar.f32714a = cVar;
                aVar.f32715b = looperMyLooper;
                aVar.f32716c = imageReaderNewInstance;
                aVar.f32717d = imageReaderNewInstance;
                aVar.f32718e = aVar;
                aVar.f32721h = 1;
                kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(aVar), 1);
                pVar.j0();
                imageReaderNewInstance.setOnImageAvailableListener(new b(pVar), androidx.core.os.k.a(looperMyLooper));
                Surface surface = imageReaderNewInstance.getSurface();
                Canvas canvasB = u0.f32736a.b(surface);
                try {
                    h2.f32494b.getClass();
                    canvasB.drawColor(j2.t(h2.a()), PorterDuff.Mode.CLEAR);
                    cVar.h(androidx.compose.ui.graphics.h0.b(canvasB), null);
                    surface.unlockCanvasAndPost(canvasB);
                    objX = pVar.x();
                    if (objX == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    autoCloseable = imageReaderNewInstance;
                } catch (Throwable th) {
                    surface.unlockCanvasAndPost(canvasB);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                autoCloseable = imageReaderNewInstance;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) aVar.f32716c;
            try {
                ResultKt.n(objX);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    AutoCloseableKt.c(autoCloseable, th);
                    throw th4;
                }
            }
        }
        Bitmap bitmapB = l0.b((Image) objX);
        AutoCloseableKt.c(autoCloseable, null);
        return bitmapB;
    }
}