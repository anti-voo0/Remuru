package coil3.gif;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.vectordrawable.graphics.drawable.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MovieDrawable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 m2\u00020\u00012\u00020\u0002:\u0001\u0011B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u000f\u0010&\u001a\u00020\u0018H\u0017¢\u0006\u0004\b&\u0010\u001dJ\u0019\u0010)\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0018H\u0016¢\u0006\u0004\b+\u0010\u001dJ\u000f\u0010,\u001a\u00020\u0018H\u0016¢\u0006\u0004\b,\u0010\u001dJ\u000f\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010\rJ\u000f\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00103\u001a\u00020\u00102\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u000b2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u0010/R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00108R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b5\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u0002010B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010CR\u0014\u0010G\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010LR\u0016\u0010P\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010OR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010OR\u0016\u0010R\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010OR\u0016\u0010S\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010OR\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010k\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010UR\u0018\u0010\u0014\u001a\u00020\u0013*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010l¨\u0006n"}, d2 = {"Lcoil3/gif/m;", "Landroid/graphics/drawable/Drawable;", "Landroidx/vectordrawable/graphics/drawable/b;", "Landroid/graphics/Movie;", "movie", "Landroid/graphics/Bitmap$Config;", "config", "Lcoil3/size/f;", "scale", "<init>", "(Landroid/graphics/Movie;Landroid/graphics/Bitmap$Config;Lcoil3/size/f;)V", "", "m", "()Z", "Landroid/graphics/Canvas;", "canvas", "", "a", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Rect;", "bounds", "l", "(Landroid/graphics/Rect;)V", "draw", "", "repeatCount", "k", "(I)V", "h", "()I", "Lcoil3/gif/h;", "animatedTransformation", "j", "(Lcoil3/gif/h;)V", "e", "()Lcoil3/gif/h;", "alpha", "setAlpha", "getOpacity", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getIntrinsicWidth", "getIntrinsicHeight", "isRunning", "start", "()V", "stop", "Landroidx/vectordrawable/graphics/drawable/b$a;", "callback", "c", "(Landroidx/vectordrawable/graphics/drawable/b$a;)V", "b", "(Landroidx/vectordrawable/graphics/drawable/b$a;)Z", "d", "Landroid/graphics/Movie;", "Landroid/graphics/Bitmap$Config;", "g", "()Landroid/graphics/Bitmap$Config;", "Lcoil3/size/f;", "i", "()Lcoil3/size/f;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "", "Ljava/util/List;", "callbacks", "f", "Landroid/graphics/Rect;", "currentBounds", "tempCanvasBounds", "Landroid/graphics/Canvas;", "softwareCanvas", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "softwareBitmap", "", "F", "softwareScale", "hardwareScale", "hardwareDx", "hardwareDy", "n", "Z", "", "o", "J", "startTimeMillis", "p", "frameTimeMillis", "q", "I", "r", "loopIteration", "s", "Lcoil3/gif/h;", "Landroid/graphics/Picture;", "t", "Landroid/graphics/Picture;", "animatedTransformationPicture", "Lcoil3/gif/n;", "u", "Lcoil3/gif/n;", "pixelOpacity", "v", "isSoftwareScalingEnabled", "(Landroid/graphics/Canvas;)Landroid/graphics/Rect;", "w", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMovieDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MovieDrawable.kt\ncoil3/gif/MovieDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n+ 4 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,289:1\n1#2:290\n30#3,7:291\n30#3,7:298\n30#3,7:305\n95#4:312\n*S KotlinDebug\n*F\n+ 1 MovieDrawable.kt\ncoil3/gif/MovieDrawable\n*L\n75#1:291,7\n127#1:298,7\n134#1:305,7\n226#1:312\n*E\n"})
public final class m extends Drawable implements androidx.vectordrawable.graphics.drawable.b {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    public static final a f69102w = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f69103x = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Movie f69104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Bitmap.Config f69105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final coil3.size.f f69106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Paint f69107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<b.a> f69108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Rect f69109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Rect f69110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private Canvas f69111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private Bitmap f69112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f69113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f69114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f69115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f69116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f69117n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f69118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f69119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f69120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f69121r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private h f69122s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private Picture f69123t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private n f69124u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f69125v;

    /* JADX INFO: compiled from: MovieDrawable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/gif/m$a;", "", "<init>", "()V", "", "REPEAT_INFINITE", "I", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmOverloads
    public m(@qd.l Movie movie) {
        this(movie, null, null, 6, null);
    }

    private final void a(Canvas canvas) {
        Canvas canvas2 = this.f69111h;
        Bitmap bitmap = this.f69112i;
        if (canvas2 == null || bitmap == null) {
            return;
        }
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        int iSave = canvas2.save();
        try {
            float f10 = this.f69113j;
            canvas2.scale(f10, f10);
            this.f69104a.draw(canvas2, 0.0f, 0.0f, this.f69107d);
            Picture picture = this.f69123t;
            if (picture != null) {
                picture.draw(canvas2);
            }
            canvas2.restoreToCount(iSave);
            int iSave2 = canvas.save();
            try {
                canvas.translate(this.f69115l, this.f69116m);
                float f11 = this.f69114k;
                canvas.scale(f11, f11);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f69107d);
            } finally {
                canvas.restoreToCount(iSave2);
            }
        } catch (Throwable th) {
            canvas2.restoreToCount(iSave);
            throw th;
        }
    }

    private final Rect f(Canvas canvas) {
        Rect rect = this.f69110g;
        rect.set(0, 0, canvas.getWidth(), canvas.getHeight());
        return rect;
    }

    private final void l(Rect rect) {
        if (Intrinsics.g(this.f69109f, rect)) {
            return;
        }
        this.f69109f.set(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iWidth2 = this.f69104a.width();
        int iHeight2 = this.f69104a.height();
        if (iWidth2 <= 0 || iHeight2 <= 0) {
            return;
        }
        double d10 = coil3.decode.j.d(iWidth2, iHeight2, iWidth, iHeight, this.f69106c);
        if (!this.f69125v && d10 > 1.0d) {
            d10 = 1.0d;
        }
        float f10 = (float) d10;
        this.f69113j = f10;
        int i10 = (int) (iWidth2 * f10);
        int i11 = (int) (f10 * iHeight2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, this.f69105b);
        Bitmap bitmap = this.f69112i;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f69112i = bitmapCreateBitmap;
        this.f69111h = new Canvas(bitmapCreateBitmap);
        if (this.f69125v) {
            this.f69114k = 1.0f;
            this.f69115l = 0.0f;
            this.f69116m = 0.0f;
            return;
        }
        float fD = (float) coil3.decode.j.d(i10, i11, iWidth, iHeight, this.f69106c);
        this.f69114k = fD;
        float f11 = iWidth - (i10 * fD);
        float f12 = 2;
        this.f69115l = (f11 / f12) + rect.left;
        this.f69116m = ((iHeight - (fD * i11)) / f12) + rect.top;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean m() {
        boolean z10;
        int iDuration = this.f69104a.duration();
        if (iDuration == 0) {
            z10 = 0;
        } else {
            if (this.f69117n) {
                this.f69119p = SystemClock.uptimeMillis();
            }
            int i10 = (int) (this.f69119p - this.f69118o);
            int i11 = i10 / iDuration;
            this.f69121r = i11;
            int i12 = this.f69120q;
            i = (i12 == -1 || i11 <= i12) ? 1 : 0;
            if (i != 0) {
                iDuration = i10 - (i11 * iDuration);
            }
            int i13 = i;
            i = iDuration;
            z10 = i13;
        }
        this.f69104a.setTime(i);
        return z10;
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public boolean b(@qd.l b.a aVar) {
        return this.f69108e.remove(aVar);
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public void c(@qd.l b.a aVar) {
        this.f69108e.add(aVar);
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public void d() {
        this.f69108e.clear();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@qd.l Canvas canvas) {
        boolean zM = m();
        if (this.f69125v) {
            l(f(canvas));
            int iSave = canvas.save();
            try {
                float f10 = 1 / this.f69113j;
                canvas.scale(f10, f10);
                a(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        } else {
            l(getBounds());
            a(canvas);
        }
        if (this.f69117n && zM) {
            invalidateSelf();
        } else {
            stop();
        }
    }

    @qd.m
    public final h e() {
        return this.f69122s;
    }

    @qd.l
    public final Bitmap.Config g() {
        return this.f69105b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f69104a.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f69104a.width();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        if (this.f69107d.getAlpha() != 255) {
            return -3;
        }
        n nVar = this.f69124u;
        if (nVar != n.OPAQUE) {
            return (nVar == n.UNCHANGED && this.f69104a.isOpaque()) ? -1 : -3;
        }
        return -1;
    }

    public final int h() {
        return this.f69120q;
    }

    @qd.l
    public final coil3.size.f i() {
        return this.f69106c;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f69117n;
    }

    public final void j(@qd.m h hVar) {
        this.f69122s = hVar;
        if (hVar == null || this.f69104a.width() <= 0 || this.f69104a.height() <= 0) {
            this.f69123t = null;
            this.f69124u = n.UNCHANGED;
            this.f69125v = false;
        } else {
            Picture picture = new Picture();
            this.f69124u = hVar.a(picture.beginRecording(this.f69104a.width(), this.f69104a.height()));
            picture.endRecording();
            this.f69123t = picture;
            this.f69125v = true;
        }
        invalidateSelf();
    }

    public final void k(int i10) {
        if (i10 < -1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid repeatCount: ", i10).toString());
        }
        this.f69120q = i10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 < 0 || i10 >= 256) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid alpha: ", i10).toString());
        }
        this.f69107d.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@qd.m ColorFilter colorFilter) {
        this.f69107d.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f69117n) {
            return;
        }
        this.f69117n = true;
        this.f69121r = 0;
        this.f69118o = SystemClock.uptimeMillis();
        int size = this.f69108e.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f69108e.get(i10).c(this);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f69117n) {
            this.f69117n = false;
            int size = this.f69108e.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f69108e.get(i10).b(this);
            }
        }
    }

    @JvmOverloads
    public m(@qd.l Movie movie, @qd.l Bitmap.Config config) {
        this(movie, config, null, 4, null);
    }

    public /* synthetic */ m(Movie movie, Bitmap.Config config, coil3.size.f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(movie, (i10 & 2) != 0 ? Bitmap.Config.ARGB_8888 : config, (i10 & 4) != 0 ? coil3.size.f.FIT : fVar);
    }

    @JvmOverloads
    public m(@qd.l Movie movie, @qd.l Bitmap.Config config, @qd.l coil3.size.f fVar) {
        this.f69104a = movie;
        this.f69105b = config;
        this.f69106c = fVar;
        this.f69107d = new Paint(3);
        this.f69108e = new ArrayList();
        this.f69109f = new Rect();
        this.f69110g = new Rect();
        this.f69113j = 1.0f;
        this.f69114k = 1.0f;
        this.f69120q = -1;
        this.f69124u = n.UNCHANGED;
        if (coil3.util.b.e(config)) {
            throw new IllegalArgumentException("Bitmap config must not be hardware.");
        }
    }
}