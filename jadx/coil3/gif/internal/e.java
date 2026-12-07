package coil3.gif.internal;

import android.graphics.Canvas;
import android.graphics.PostProcessor;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import androidx.annotation.x0;
import androidx.vectordrawable.graphics.drawable.b;
import coil3.gif.h;
import coil3.gif.n;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a/\u0010\t\u001a\u00020\b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\"\u0018\u0010\u0016\u001a\u00020\u0013*\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcoil3/gif/h;", "Landroid/graphics/PostProcessor;", "d", "(Lcoil3/gif/h;)Landroid/graphics/PostProcessor;", "Lkotlin/Function0;", "", "onStart", "onEnd", "Landroid/graphics/drawable/Animatable2$AnimationCallback;", "b", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroid/graphics/drawable/Animatable2$AnimationCallback;", "Landroidx/vectordrawable/graphics/drawable/b$a;", "c", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/vectordrawable/graphics/drawable/b$a;", "Lokio/n;", "Ljava/nio/ByteBuffer;", "g", "(Lokio/n;)Ljava/nio/ByteBuffer;", "Lcoil3/gif/n;", "", "f", "(Lcoil3/gif/n;)I", "flag", "coil-gif_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f69088a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.UNCHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.TRANSLUCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n.OPAQUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f69088a = iArr;
        }
    }

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"coil3/gif/internal/e$b", "Landroid/graphics/drawable/Animatable2$AnimationCallback;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "onAnimationStart", "(Landroid/graphics/drawable/Drawable;)V", "onAnimationEnd", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends Animatable2.AnimationCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f69089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f69090b;

        b(Function0<Unit> function0, Function0<Unit> function02) {
            this.f69089a = function0;
            this.f69090b = function02;
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            Function0<Unit> function0 = this.f69090b;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationStart(Drawable drawable) {
            Function0<Unit> function0 = this.f69089a;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"coil3/gif/internal/e$c", "Landroidx/vectordrawable/graphics/drawable/b$a;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "c", "(Landroid/graphics/drawable/Drawable;)V", "b", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends b.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f69091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f69092c;

        c(Function0<Unit> function0, Function0<Unit> function02) {
            this.f69091b = function0;
            this.f69092c = function02;
        }

        @Override // androidx.vectordrawable.graphics.drawable.b.a
        public void b(Drawable drawable) {
            Function0<Unit> function0 = this.f69092c;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.b.a
        public void c(Drawable drawable) {
            Function0<Unit> function0 = this.f69091b;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @l
    @x0(23)
    public static final Animatable2.AnimationCallback b(@m Function0<Unit> function0, @m Function0<Unit> function02) {
        return new b(function0, function02);
    }

    @l
    public static final b.a c(@m Function0<Unit> function0, @m Function0<Unit> function02) {
        return new c(function0, function02);
    }

    @l
    @x0(28)
    public static final PostProcessor d(@l h hVar) {
        return new d(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(h hVar, Canvas canvas) {
        return f(hVar.a(canvas));
    }

    public static final int f(@l n nVar) {
        int i10 = a.f69088a[nVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return -3;
        }
        if (i10 == 3) {
            return -1;
        }
        throw new NoWhenBranchMatchedException();
    }

    @l
    public static final ByteBuffer g(@l okio.n nVar) throws IOException {
        nVar.request(Long.MAX_VALUE);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) nVar.getBuffer().size());
        while (!nVar.getBuffer().c4()) {
            nVar.getBuffer().read(byteBufferAllocateDirect);
        }
        byteBufferAllocateDirect.flip();
        return byteBufferAllocateDirect;
    }
}