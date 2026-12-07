package coil3.request;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.x0;
import androidx.lifecycle.d0;
import androidx.lifecycle.o0;
import coil3.l;
import coil3.request.f;
import coil3.t;
import coil3.transition.b;
import coil3.transition.d;
import coil3.util.k0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: imageRequests.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\r\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\b\u001a\u001b\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\b\u001a\u001b\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\f\u001a%\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\b\u001a\u0019\u0010\u001c\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010\"\u001a\u00020\u0000*\u00020\u00002\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010$\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010(\u001a\u00020\u0000*\u00020\u00002\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010*\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010.\u001a\u00020\u0000*\u00020\u00002\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/\u001a\u001b\u00100\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b0\u00101\u001a\u0019\u00104\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105\u001a\u0019\u00106\u001a\u00020\u001b*\u00020\u001b2\u0006\u00103\u001a\u000202¢\u0006\u0004\b6\u00107\u001a\u001b\u0010:\u001a\u00020\u0000*\u00020\u00002\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;\u001a\u001b\u0010>\u001a\u00020\u0000*\u00020\u00002\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?\u001a\u0019\u0010@\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u000202¢\u0006\u0004\b@\u00105\u001a\u0019\u0010A\u001a\u00020\u001b*\u00020\u001b2\u0006\u00103\u001a\u000202¢\u0006\u0004\bA\u00107\u001a\u0019\u0010B\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u000202¢\u0006\u0004\bB\u00105\u001a\u0019\u0010C\u001a\u00020\u001b*\u00020\u001b2\u0006\u00103\u001a\u000202¢\u0006\u0004\bC\u00107\u001a\u0019\u0010D\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u000202¢\u0006\u0004\bD\u00105\u001a\u0019\u0010E\u001a\u00020\u001b*\u00020\u001b2\u0006\u00103\u001a\u000202¢\u0006\u0004\bE\u00107\" \u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00160F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H\"\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001e0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010H\"\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020&0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010H\"\u001c\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010H\"\u001a\u0010O\u001a\b\u0012\u0004\u0012\u0002020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010H\"\u001c\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010H\"\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u0002020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010H\"\u001a\u0010R\u001a\b\u0012\u0004\u0012\u0002020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010H\"\u001a\u0010S\u001a\b\u0012\u0004\u0012\u0002020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010H\"\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016*\u00020T8F¢\u0006\u0006\u001a\u0004\bU\u0010V\"\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016*\u00020W8F¢\u0006\u0006\u001a\u0004\bX\u0010Y\"!\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00160F*\u00020Z8F¢\u0006\u0006\u001a\u0004\b[\u0010\\\"\u0015\u0010_\u001a\u00020\u0005*\u00020T8F¢\u0006\u0006\u001a\u0004\b]\u0010^\"\u0015\u0010b\u001a\u00020\u001e*\u00020T8F¢\u0006\u0006\u001a\u0004\b`\u0010a\"\u001b\u0010b\u001a\b\u0012\u0004\u0012\u00020\u001e0F*\u00020Z8F¢\u0006\u0006\u001a\u0004\bc\u0010\\\"\u0015\u0010f\u001a\u00020&*\u00020T8F¢\u0006\u0006\u001a\u0004\bd\u0010e\"\u0015\u0010f\u001a\u00020&*\u00020W8F¢\u0006\u0006\u001a\u0004\bg\u0010h\"\u001b\u0010f\u001a\b\u0012\u0004\u0012\u00020&0F*\u00020Z8F¢\u0006\u0006\u001a\u0004\bi\u0010\\\"\u0017\u0010-\u001a\u0004\u0018\u00010,*\u00020T8G¢\u0006\u0006\u001a\u0004\bj\u0010k\"\u0017\u0010-\u001a\u0004\u0018\u00010,*\u00020W8G¢\u0006\u0006\u001a\u0004\bl\u0010m\"\u001d\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0F*\u00020Z8G¢\u0006\u0006\u001a\u0004\bn\u0010\\\"\u0015\u0010q\u001a\u000202*\u00020T8F¢\u0006\u0006\u001a\u0004\bo\u0010p\"\u0015\u0010q\u001a\u000202*\u00020W8F¢\u0006\u0006\u001a\u0004\br\u0010s\"\u001b\u0010q\u001a\b\u0012\u0004\u0012\u0002020F*\u00020Z8F¢\u0006\u0006\u001a\u0004\bt\u0010\\\"\u0017\u0010=\u001a\u0004\u0018\u00010<*\u00020T8F¢\u0006\u0006\u001a\u0004\bu\u0010v\"\u0017\u0010=\u001a\u0004\u0018\u00010<*\u00020W8F¢\u0006\u0006\u001a\u0004\bw\u0010x\"\u001d\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0F*\u00020Z8F¢\u0006\u0006\u001a\u0004\by\u0010\\\"\u0015\u0010{\u001a\u000202*\u00020T8F¢\u0006\u0006\u001a\u0004\bz\u0010p\"\u0015\u0010{\u001a\u000202*\u00020W8F¢\u0006\u0006\u001a\u0004\b|\u0010s\"\u001b\u0010{\u001a\b\u0012\u0004\u0012\u0002020F*\u00020Z8F¢\u0006\u0006\u001a\u0004\b}\u0010\\\"\u0015\u0010\u007f\u001a\u000202*\u00020T8F¢\u0006\u0006\u001a\u0004\b~\u0010p\"\u0016\u0010\u007f\u001a\u000202*\u00020W8F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010s\"\u001c\u0010\u007f\u001a\b\u0012\u0004\u0012\u0002020F*\u00020Z8F¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\\\"\u0017\u0010\u0083\u0001\u001a\u000202*\u00020T8F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010p\"\u0017\u0010\u0083\u0001\u001a\u000202*\u00020W8F¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010s\"\u001d\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u0002020F*\u00020Z8F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010\\¨\u0006\u0086\u0001"}, d2 = {"Lcoil3/request/f$a;", "Landroid/widget/ImageView;", "imageView", "e0", "(Lcoil3/request/f$a;Landroid/widget/ImageView;)Lcoil3/request/f$a;", "", "drawableResId", "Z", "(Lcoil3/request/f$a;I)Lcoil3/request/f$a;", "Landroid/graphics/drawable/Drawable;", "drawable", "a0", "(Lcoil3/request/f$a;Landroid/graphics/drawable/Drawable;)Lcoil3/request/f$a;", "p", "q", "s", "t", "", "Lq4/c;", "transformations", "g0", "(Lcoil3/request/f$a;[Lq4/c;)Lcoil3/request/f$a;", "", "f0", "(Lcoil3/request/f$a;Ljava/util/List;)Lcoil3/request/f$a;", "durationMillis", "o", "Lcoil3/t$a;", "n", "(Lcoil3/t$a;I)Lcoil3/t$a;", "Lcoil3/transition/d$a;", "Y", "(I)Lcoil3/transition/d$a;", "factory", "i0", "(Lcoil3/request/f$a;Lcoil3/transition/d$a;)Lcoil3/request/f$a;", "h0", "(Lcoil3/t$a;Lcoil3/transition/d$a;)Lcoil3/t$a;", "Landroid/graphics/Bitmap$Config;", "config", "k", "(Lcoil3/request/f$a;Landroid/graphics/Bitmap$Config;)Lcoil3/request/f$a;", "j", "(Lcoil3/t$a;Landroid/graphics/Bitmap$Config;)Lcoil3/t$a;", "Landroid/graphics/ColorSpace;", "colorSpace", "m", "(Lcoil3/request/f$a;Landroid/graphics/ColorSpace;)Lcoil3/request/f$a;", "l", "(Lcoil3/t$a;Landroid/graphics/ColorSpace;)Lcoil3/t$a;", "", "enable", "d0", "(Lcoil3/request/f$a;Z)Lcoil3/request/f$a;", "c0", "(Lcoil3/t$a;Z)Lcoil3/t$a;", "Landroidx/lifecycle/o0;", "owner", "X", "(Lcoil3/request/f$a;Landroidx/lifecycle/o0;)Lcoil3/request/f$a;", "Landroidx/lifecycle/d0;", "lifecycle", "W", "(Lcoil3/request/f$a;Landroidx/lifecycle/d0;)Lcoil3/request/f$a;", "e", "d", "g", "f", "i", "h", "Lcoil3/l$c;", "a", "Lcoil3/l$c;", "transformationsKey", "b", "transitionFactoryKey", "c", "bitmapConfigKey", "colorSpaceKey", "premultipliedAlphaKey", "lifecycleKey", "allowConversionToBitmapKey", "allowHardwareKey", "allowRgb565Key", "Lcoil3/request/f;", "S", "(Lcoil3/request/f;)Ljava/util/List;", "Lcoil3/request/p;", "T", "(Lcoil3/request/p;)Ljava/util/List;", "Lcoil3/l$c$a;", "R", "(Lcoil3/l$c$a;)Lcoil3/l$c;", "K", "(Lcoil3/request/f;)I", "crossfadeMillis", "V", "(Lcoil3/request/f;)Lcoil3/transition/d$a;", "transitionFactory", "U", "E", "(Lcoil3/request/f;)Landroid/graphics/Bitmap$Config;", "bitmapConfig", "F", "(Lcoil3/request/p;)Landroid/graphics/Bitmap$Config;", "G", "H", "(Lcoil3/request/f;)Landroid/graphics/ColorSpace;", "I", "(Lcoil3/request/p;)Landroid/graphics/ColorSpace;", "J", "P", "(Lcoil3/request/f;)Z", "premultipliedAlpha", "Q", "(Lcoil3/request/p;)Z", "O", "L", "(Lcoil3/request/f;)Landroidx/lifecycle/d0;", "M", "(Lcoil3/request/p;)Landroidx/lifecycle/d0;", "N", "w", "allowConversionToBitmap", "x", "v", "z", "allowHardware", "A", "y", "C", "allowRgb565", "D", "B", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final l.c<List<q4.c>> f69507a = new l.c<>(EmptyList.f107855a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final l.c<d.a> f69508b = new l.c<>(d.a.f69612b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final l.c<Bitmap.Config> f69509c = new l.c<>(k0.a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final l.c<ColorSpace> f69510d = new l.c<>(k0.d());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final l.c<Boolean> f69511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final l.c<d0> f69512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final l.c<Boolean> f69513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final l.c<Boolean> f69514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final l.c<Boolean> f69515i;

    static {
        Boolean bool = Boolean.TRUE;
        f69511e = new l.c<>(bool);
        f69512f = new l.c<>(null);
        f69513g = new l.c<>(bool);
        f69514h = new l.c<>(bool);
        f69515i = new l.c<>(Boolean.FALSE);
    }

    public static final boolean A(@qd.l p pVar) {
        return ((Boolean) coil3.m.b(pVar, f69514h)).booleanValue();
    }

    @qd.l
    public static final l.c<Boolean> B(@qd.l l.c.a aVar) {
        return f69515i;
    }

    public static final boolean C(@qd.l f fVar) {
        return ((Boolean) coil3.m.a(fVar, f69515i)).booleanValue();
    }

    public static final boolean D(@qd.l p pVar) {
        return ((Boolean) coil3.m.b(pVar, f69515i)).booleanValue();
    }

    @qd.l
    public static final Bitmap.Config E(@qd.l f fVar) {
        return (Bitmap.Config) coil3.m.a(fVar, f69509c);
    }

    @qd.l
    public static final Bitmap.Config F(@qd.l p pVar) {
        return (Bitmap.Config) coil3.m.b(pVar, f69509c);
    }

    @qd.l
    public static final l.c<Bitmap.Config> G(@qd.l l.c.a aVar) {
        return f69509c;
    }

    @qd.m
    @x0(26)
    public static final ColorSpace H(@qd.l f fVar) {
        return (ColorSpace) coil3.m.a(fVar, f69510d);
    }

    @qd.m
    @x0(26)
    public static final ColorSpace I(@qd.l p pVar) {
        return (ColorSpace) coil3.m.b(pVar, f69510d);
    }

    @qd.l
    @x0(26)
    public static final l.c<ColorSpace> J(@qd.l l.c.a aVar) {
        return f69510d;
    }

    public static final int K(@qd.l f fVar) {
        d.a aVarV = V(fVar);
        b.a aVar = aVarV instanceof b.a ? (b.a) aVarV : null;
        if (aVar != null) {
            return aVar.b();
        }
        return 0;
    }

    @qd.m
    public static final d0 L(@qd.l f fVar) {
        return (d0) coil3.m.a(fVar, f69512f);
    }

    @qd.m
    public static final d0 M(@qd.l p pVar) {
        return (d0) coil3.m.b(pVar, f69512f);
    }

    @qd.l
    public static final l.c<d0> N(@qd.l l.c.a aVar) {
        return f69512f;
    }

    @qd.l
    public static final l.c<Boolean> O(@qd.l l.c.a aVar) {
        return f69511e;
    }

    public static final boolean P(@qd.l f fVar) {
        return ((Boolean) coil3.m.a(fVar, f69511e)).booleanValue();
    }

    public static final boolean Q(@qd.l p pVar) {
        return ((Boolean) coil3.m.b(pVar, f69511e)).booleanValue();
    }

    @qd.l
    public static final l.c<List<q4.c>> R(@qd.l l.c.a aVar) {
        return f69507a;
    }

    @qd.l
    public static final List<q4.c> S(@qd.l f fVar) {
        return (List) coil3.m.a(fVar, f69507a);
    }

    @qd.l
    public static final List<q4.c> T(@qd.l p pVar) {
        return (List) coil3.m.b(pVar, f69507a);
    }

    @qd.l
    public static final l.c<d.a> U(@qd.l l.c.a aVar) {
        return f69508b;
    }

    @qd.l
    public static final d.a V(@qd.l f fVar) {
        return (d.a) coil3.m.a(fVar, f69508b);
    }

    @qd.l
    public static final f.a W(@qd.l f.a aVar, @qd.m d0 d0Var) {
        aVar.v().b(f69512f, d0Var);
        return aVar;
    }

    @qd.l
    public static final f.a X(@qd.l f.a aVar, @qd.m o0 o0Var) {
        W(aVar, o0Var != null ? o0Var.getLifecycle() : null);
        return aVar;
    }

    private static final d.a Y(int i10) {
        if (i10 <= 0) {
            return d.a.f69612b;
        }
        return new b.a(i10, false, 2, null);
    }

    @qd.l
    public static final f.a Z(@qd.l f.a aVar, @androidx.annotation.v final int i10) {
        aVar.I(new Function1() { // from class: coil3.request.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k.b0(i10, (f) obj);
            }
        });
        return aVar;
    }

    @qd.l
    public static final f.a a0(@qd.l f.a aVar, @qd.m Drawable drawable) {
        aVar.H(drawable != null ? coil3.x.e(drawable) : null);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final coil3.n b0(int i10, f fVar) {
        return coil3.x.e(coil3.util.f.c(fVar.c(), i10));
    }

    @qd.l
    public static final t.a c0(@qd.l t.a aVar, boolean z10) {
        aVar.B().b(f69511e, Boolean.valueOf(z10));
        return aVar;
    }

    @qd.l
    public static final t.a d(@qd.l t.a aVar, boolean z10) {
        aVar.B().b(f69513g, Boolean.valueOf(z10));
        return aVar;
    }

    @qd.l
    public static final f.a d0(@qd.l f.a aVar, boolean z10) {
        aVar.v().b(f69511e, Boolean.valueOf(z10));
        return aVar;
    }

    @qd.l
    public static final f.a e(@qd.l f.a aVar, boolean z10) {
        aVar.v().b(f69513g, Boolean.valueOf(z10));
        return aVar;
    }

    @qd.l
    public static final f.a e0(@qd.l f.a aVar, @qd.l ImageView imageView) {
        aVar.T(new coil3.target.b(imageView));
        return aVar;
    }

    @qd.l
    public static final t.a f(@qd.l t.a aVar, boolean z10) {
        aVar.B().b(f69514h, Boolean.valueOf(z10));
        return aVar;
    }

    @qd.l
    public static final f.a f0(@qd.l f.a aVar, @qd.l List<? extends q4.c> list) {
        aVar.v().b(f69507a, coil3.util.e.c(list));
        return aVar;
    }

    @qd.l
    public static final f.a g(@qd.l f.a aVar, boolean z10) {
        aVar.v().b(f69514h, Boolean.valueOf(z10));
        return aVar;
    }

    @qd.l
    public static final f.a g0(@qd.l f.a aVar, @qd.l q4.c... cVarArr) {
        f0(aVar, ArraysKt.cz(cVarArr));
        return aVar;
    }

    @qd.l
    public static final t.a h(@qd.l t.a aVar, boolean z10) {
        aVar.B().b(f69515i, Boolean.valueOf(z10));
        return aVar;
    }

    @qd.l
    public static final t.a h0(@qd.l t.a aVar, @qd.l d.a aVar2) {
        aVar.B().b(f69508b, aVar2);
        return aVar;
    }

    @qd.l
    public static final f.a i(@qd.l f.a aVar, boolean z10) {
        aVar.v().b(f69515i, Boolean.valueOf(z10));
        return aVar;
    }

    @qd.l
    public static final f.a i0(@qd.l f.a aVar, @qd.l d.a aVar2) {
        aVar.v().b(f69508b, aVar2);
        return aVar;
    }

    @qd.l
    public static final t.a j(@qd.l t.a aVar, @qd.l Bitmap.Config config) {
        aVar.B().b(f69509c, config);
        return aVar;
    }

    @qd.l
    public static final f.a k(@qd.l f.a aVar, @qd.l Bitmap.Config config) {
        aVar.v().b(f69509c, config);
        return aVar;
    }

    @qd.l
    @x0(26)
    public static final t.a l(@qd.l t.a aVar, @qd.l ColorSpace colorSpace) {
        aVar.B().b(f69510d, colorSpace);
        return aVar;
    }

    @qd.l
    @x0(26)
    public static final f.a m(@qd.l f.a aVar, @qd.l ColorSpace colorSpace) {
        aVar.v().b(f69510d, colorSpace);
        return aVar;
    }

    @qd.l
    public static final t.a n(@qd.l t.a aVar, int i10) {
        h0(aVar, Y(i10));
        return aVar;
    }

    @qd.l
    public static final f.a o(@qd.l f.a aVar, int i10) {
        i0(aVar, Y(i10));
        return aVar;
    }

    @qd.l
    public static final f.a p(@qd.l f.a aVar, @androidx.annotation.v final int i10) {
        aVar.m(new Function1() { // from class: coil3.request.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k.r(i10, (f) obj);
            }
        });
        return aVar;
    }

    @qd.l
    public static final f.a q(@qd.l f.a aVar, @qd.m Drawable drawable) {
        aVar.l(drawable != null ? coil3.x.e(drawable) : null);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final coil3.n r(int i10, f fVar) {
        return coil3.x.e(coil3.util.f.c(fVar.c(), i10));
    }

    @qd.l
    public static final f.a s(@qd.l f.a aVar, @androidx.annotation.v final int i10) {
        aVar.p(new Function1() { // from class: coil3.request.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k.u(i10, (f) obj);
            }
        });
        return aVar;
    }

    @qd.l
    public static final f.a t(@qd.l f.a aVar, @qd.m Drawable drawable) {
        aVar.o(drawable != null ? coil3.x.e(drawable) : null);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final coil3.n u(int i10, f fVar) {
        return coil3.x.e(coil3.util.f.c(fVar.c(), i10));
    }

    @qd.l
    public static final l.c<Boolean> v(@qd.l l.c.a aVar) {
        return f69513g;
    }

    public static final boolean w(@qd.l f fVar) {
        return ((Boolean) coil3.m.a(fVar, f69513g)).booleanValue();
    }

    public static final boolean x(@qd.l p pVar) {
        return ((Boolean) coil3.m.b(pVar, f69513g)).booleanValue();
    }

    @qd.l
    public static final l.c<Boolean> y(@qd.l l.c.a aVar) {
        return f69514h;
    }

    public static final boolean z(@qd.l f fVar) {
        return ((Boolean) coil3.m.a(fVar, f69514h)).booleanValue();
    }
}