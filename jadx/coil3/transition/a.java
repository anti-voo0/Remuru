package coil3.transition;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.compose.animation.core.o2;
import androidx.vectordrawable.graphics.drawable.b;
import coil3.decode.j;
import coil3.size.f;
import coil3.size.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CrossfadeDrawable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\b\u000e\u0018\u0000 o2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0011BE\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0017¢\u0006\u0004\b\u001f\u0010\u001bJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&H\u0014¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\bH\u0014¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020-H\u0014¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u001bJ\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u001bJ\u001f\u00106\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u00012\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0001H\u0016¢\u0006\u0004\b8\u00109J'\u0010<\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u00012\u0006\u00105\u001a\u0002042\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010\u001eJ\u0019\u0010B\u001a\u00020\u00132\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\u00132\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010J\u001a\u00020\u00132\b\u0010I\u001a\u0004\u0018\u00010HH\u0017¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\nH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010\u0004\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0004\u0010\u0015J\u000f\u0010N\u001a\u00020\u0013H\u0016¢\u0006\u0004\bN\u0010\u0015J\u0017\u0010Q\u001a\u00020\u00132\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\n2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0013H\u0016¢\u0006\u0004\bU\u0010\u0015J\u001f\u0010X\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\u00012\u0006\u0010W\u001a\u00020&H\u0001¢\u0006\u0004\bX\u0010YR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010Z\u001a\u0004\b[\u0010\\R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bS\u0010]\u001a\u0004\b^\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bQ\u0010_\u001a\u0004\b`\u0010MR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bU\u0010_\u001a\u0004\ba\u0010MR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020O0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010cR\u0014\u0010f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010]R\u0014\u0010g\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010]R\u0016\u0010i\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010hR\u0016\u0010j\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010]R\u0016\u0010.\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010]R(\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010l\u001a\u0004\u0018\u00010\u00018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010m\u001a\u0004\bk\u0010nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\bX\u0010m\u001a\u0004\be\u0010n¨\u0006p"}, d2 = {"Lcoil3/transition/a;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable$Callback;", "Landroidx/vectordrawable/graphics/drawable/b;", "start", "end", "Lcoil3/size/f;", "scale", "", "durationMillis", "", "fadeStart", "preferExactIntrinsicSize", "<init>", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lcoil3/size/f;IZZ)V", "startSize", "endSize", "a", "(Ljava/lang/Integer;Ljava/lang/Integer;)I", "", "k", "()V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "getAlpha", "()I", "alpha", "setAlpha", "(I)V", "getOpacity", "Landroid/graphics/ColorFilter;", "getColorFilter", "()Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "level", "onLevelChange", "(I)Z", "", "state", "onStateChange", "([I)Z", "getIntrinsicWidth", "getIntrinsicHeight", "who", "Ljava/lang/Runnable;", "what", "unscheduleDrawable", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V", "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)V", "", "when", "scheduleDrawable", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V", "tintColor", "setTint", "Landroid/content/res/ColorStateList;", "tint", "setTintList", "(Landroid/content/res/ColorStateList;)V", "Landroid/graphics/PorterDuff$Mode;", "tintMode", "setTintMode", "(Landroid/graphics/PorterDuff$Mode;)V", "Landroid/graphics/BlendMode;", "blendMode", "setTintBlendMode", "(Landroid/graphics/BlendMode;)V", "isRunning", "()Z", "stop", "Landroidx/vectordrawable/graphics/drawable/b$a;", "callback", "c", "(Landroidx/vectordrawable/graphics/drawable/b$a;)V", "b", "(Landroidx/vectordrawable/graphics/drawable/b$a;)Z", "d", "drawable", "targetBounds", "l", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/Rect;)V", "Lcoil3/size/f;", "i", "()Lcoil3/size/f;", "I", "e", "Z", "g", "h", "", "Ljava/util/List;", "callbacks", "f", "intrinsicWidth", "intrinsicHeight", "J", "startTimeMillis", "maxAlpha", "j", "value", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "m", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrossfadeDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrossfadeDrawable.kt\ncoil3/transition/CrossfadeDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n+ 4 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,280:1\n1#2:281\n30#3,7:282\n30#3,7:289\n30#3,7:296\n30#3,7:303\n43#4,4:310\n43#4,4:314\n*S KotlinDebug\n*F\n+ 1 CrossfadeDrawable.kt\ncoil3/transition/CrossfadeDrawable\n*L\n72#1:282,7\n80#1:289,7\n94#1:296,7\n101#1:303,7\n212#1:310,4\n270#1:314,4\n*E\n"})
public final class a extends Drawable implements Drawable.Callback, androidx.vectordrawable.graphics.drawable.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @l
    public static final C0701a f69586m = new C0701a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f69587n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f69588o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f69589p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f69590q = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final f f69591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f69592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f69593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f69594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final List<b.a> f69595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f69596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f69597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f69598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f69599i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f69600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @m
    private Drawable f69601k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @m
    private final Drawable f69602l;

    /* JADX INFO: renamed from: coil3.transition.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CrossfadeDrawable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcoil3/transition/a$a;", "", "<init>", "()V", "", "STATE_START", "I", "STATE_RUNNING", "STATE_DONE", "DEFAULT_DURATION", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0701a {
        private C0701a() {
        }

        public C0701a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmOverloads
    public a(@m Drawable drawable, @m Drawable drawable2) {
        this(drawable, drawable2, null, 0, false, false, 60, null);
    }

    private final int a(Integer num, Integer num2) {
        if (this.f69594d || ((num == null || num.intValue() != -1) && (num2 == null || num2.intValue() != -1))) {
            return Math.max(num != null ? num.intValue() : -1, num2 != null ? num2.intValue() : -1);
        }
        return -1;
    }

    private final void k() {
        this.f69600j = 2;
        this.f69601k = null;
        List<b.a> list = this.f69595e;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).b(this);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public boolean b(@l b.a aVar) {
        return this.f69595e.remove(aVar);
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public void c(@l b.a aVar) {
        this.f69595e.add(aVar);
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public void d() {
        this.f69595e.clear();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@l Canvas canvas) {
        int iSave;
        Drawable drawable;
        int i10 = this.f69600j;
        if (i10 == 0) {
            Drawable drawable2 = this.f69601k;
            if (drawable2 != null) {
                drawable2.setAlpha(this.f69599i);
                iSave = canvas.save();
                try {
                    drawable2.draw(canvas);
                    return;
                } finally {
                }
            }
            return;
        }
        if (i10 == 2) {
            Drawable drawable3 = this.f69602l;
            if (drawable3 != null) {
                drawable3.setAlpha(this.f69599i);
                iSave = canvas.save();
                try {
                    drawable3.draw(canvas);
                    return;
                } finally {
                }
            }
            return;
        }
        double dUptimeMillis = (SystemClock.uptimeMillis() - this.f69598h) / ((double) this.f69592b);
        double dG = RangesKt.G(dUptimeMillis, 0.0d, 1.0d);
        int i11 = this.f69599i;
        int i12 = (int) (dG * ((double) i11));
        if (this.f69593c) {
            i11 -= i12;
        }
        boolean z10 = dUptimeMillis >= 1.0d;
        if (!z10 && (drawable = this.f69601k) != null) {
            drawable.setAlpha(i11);
            iSave = canvas.save();
            try {
                drawable.draw(canvas);
            } finally {
            }
        }
        Drawable drawable4 = this.f69602l;
        if (drawable4 != null) {
            drawable4.setAlpha(i12);
            iSave = canvas.save();
            try {
                drawable4.draw(canvas);
            } finally {
            }
        }
        if (z10) {
            k();
        } else {
            invalidateSelf();
        }
    }

    public final int e() {
        return this.f69592b;
    }

    @m
    public final Drawable f() {
        return this.f69602l;
    }

    public final boolean g() {
        return this.f69593c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f69599i;
    }

    @Override // android.graphics.drawable.Drawable
    @m
    public ColorFilter getColorFilter() {
        ColorFilter colorFilter;
        Drawable drawable;
        int i10 = this.f69600j;
        if (i10 == 0) {
            Drawable drawable2 = this.f69601k;
            if (drawable2 != null) {
                return drawable2.getColorFilter();
            }
            return null;
        }
        if (i10 != 1) {
            if (i10 == 2 && (drawable = this.f69602l) != null) {
                return drawable.getColorFilter();
            }
            return null;
        }
        Drawable drawable3 = this.f69602l;
        if (drawable3 != null && (colorFilter = drawable3.getColorFilter()) != null) {
            return colorFilter;
        }
        Drawable drawable4 = this.f69601k;
        if (drawable4 != null) {
            return drawable4.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f69597g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f69596f;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        Drawable drawable = this.f69601k;
        Drawable drawable2 = this.f69602l;
        int i10 = this.f69600j;
        if (i10 == 0) {
            if (drawable != null) {
                return drawable.getOpacity();
            }
            return -2;
        }
        if (i10 == 2) {
            if (drawable2 != null) {
                return drawable2.getOpacity();
            }
            return -2;
        }
        if (drawable != null && drawable2 != null) {
            return Drawable.resolveOpacity(drawable.getOpacity(), drawable2.getOpacity());
        }
        if (drawable != null) {
            return drawable.getOpacity();
        }
        if (drawable2 != null) {
            return drawable2.getOpacity();
        }
        return -2;
    }

    public final boolean h() {
        return this.f69594d;
    }

    @l
    public final f i() {
        return this.f69591a;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@l Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f69600j == 1;
    }

    @m
    public final Drawable j() {
        return this.f69601k;
    }

    @m1
    public final void l(@l Drawable drawable, @l Rect rect) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(rect);
            return;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        double d10 = j.d(intrinsicWidth, intrinsicHeight, iWidth, iHeight, this.f69591a);
        double d11 = 2;
        int iK0 = MathKt.K0((((double) iWidth) - (((double) intrinsicWidth) * d10)) / d11);
        int iK02 = MathKt.K0(o2.a(d10, intrinsicHeight, iHeight, d11));
        drawable.setBounds(rect.left + iK0, rect.top + iK02, rect.right - iK0, rect.bottom - iK02);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(@l Rect rect) {
        Drawable drawable = this.f69601k;
        if (drawable != null) {
            l(drawable, rect);
        }
        Drawable drawable2 = this.f69602l;
        if (drawable2 != null) {
            l(drawable2, rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        Drawable drawable = this.f69601k;
        boolean level = drawable != null ? drawable.setLevel(i10) : false;
        Drawable drawable2 = this.f69602l;
        return level || (drawable2 != null ? drawable2.setLevel(i10) : false);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(@l int[] iArr) {
        Drawable drawable = this.f69601k;
        boolean state = drawable != null ? drawable.setState(iArr) : false;
        Drawable drawable2 = this.f69602l;
        return state || (drawable2 != null ? drawable2.setState(iArr) : false);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@l Drawable drawable, @l Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 < 0 || i10 >= 256) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid alpha: ", i10).toString());
        }
        this.f69599i = i10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@m ColorFilter colorFilter) {
        Drawable drawable = this.f69601k;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        Drawable drawable2 = this.f69602l;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f69601k;
        if (drawable != null) {
            drawable.setTint(i10);
        }
        Drawable drawable2 = this.f69602l;
        if (drawable2 != null) {
            drawable2.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @x0(29)
    public void setTintBlendMode(@m BlendMode blendMode) {
        Drawable drawable = this.f69601k;
        if (drawable != null) {
            g.a(drawable, blendMode);
        }
        Drawable drawable2 = this.f69602l;
        if (drawable2 != null) {
            g.a(drawable2, blendMode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(@m ColorStateList colorStateList) {
        Drawable drawable = this.f69601k;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
        Drawable drawable2 = this.f69602l;
        if (drawable2 != null) {
            drawable2.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@m PorterDuff.Mode mode) {
        Drawable drawable = this.f69601k;
        if (drawable != null) {
            drawable.setTintMode(mode);
        }
        Drawable drawable2 = this.f69602l;
        if (drawable2 != null) {
            drawable2.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Object obj = this.f69601k;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.start();
        }
        Object obj2 = this.f69602l;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.start();
        }
        if (this.f69600j != 0) {
            return;
        }
        this.f69600j = 1;
        this.f69598h = SystemClock.uptimeMillis();
        List<b.a> list = this.f69595e;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).c(this);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Object obj = this.f69601k;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.stop();
        }
        Object obj2 = this.f69602l;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.stop();
        }
        if (this.f69600j != 2) {
            k();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@l Drawable drawable, @l Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @JvmOverloads
    public a(@m Drawable drawable, @m Drawable drawable2, @l f fVar) {
        this(drawable, drawable2, fVar, 0, false, false, 56, null);
    }

    @JvmOverloads
    public a(@m Drawable drawable, @m Drawable drawable2, @l f fVar, int i10) {
        this(drawable, drawable2, fVar, i10, false, false, 48, null);
    }

    @JvmOverloads
    public a(@m Drawable drawable, @m Drawable drawable2, @l f fVar, int i10, boolean z10) {
        this(drawable, drawable2, fVar, i10, z10, false, 32, null);
    }

    public /* synthetic */ a(Drawable drawable, Drawable drawable2, f fVar, int i10, boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, drawable2, (i11 & 4) != 0 ? f.FIT : fVar, (i11 & 8) != 0 ? 200 : i10, (i11 & 16) != 0 ? true : z10, (i11 & 32) != 0 ? false : z11);
    }

    @JvmOverloads
    public a(@m Drawable drawable, @m Drawable drawable2, @l f fVar, int i10, boolean z10, boolean z11) {
        this.f69591a = fVar;
        this.f69592b = i10;
        this.f69593c = z10;
        this.f69594d = z11;
        this.f69595e = new ArrayList();
        this.f69596f = a(drawable != null ? Integer.valueOf(drawable.getIntrinsicWidth()) : null, drawable2 != null ? Integer.valueOf(drawable2.getIntrinsicWidth()) : null);
        this.f69597g = a(drawable != null ? Integer.valueOf(drawable.getIntrinsicHeight()) : null, drawable2 != null ? Integer.valueOf(drawable2.getIntrinsicHeight()) : null);
        this.f69599i = 255;
        this.f69601k = drawable != null ? drawable.mutate() : null;
        Drawable drawableMutate = drawable2 != null ? drawable2.mutate() : null;
        this.f69602l = drawableMutate;
        if (i10 > 0) {
            Drawable drawable3 = this.f69601k;
            if (drawable3 != null) {
                drawable3.setCallback(this);
            }
            if (drawableMutate != null) {
                drawableMutate.setCallback(this);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("durationMillis must be > 0.");
    }
}