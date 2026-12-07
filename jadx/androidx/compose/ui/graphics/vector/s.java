package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.f4;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.graphics.o1;
import androidx.compose.ui.graphics.o5;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Vector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\r*\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0015\u001a\u00020\u000f*\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0018\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017\"\u0014\u0010\u001b\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a\"\u0014\u0010\u001f\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a\"\u0014\u0010!\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001a\"\u0014\u0010#\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001a\"\u0014\u0010%\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u001a\"\u0014\u0010'\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u001a\"\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b&\u0010)\"\u0014\u0010+\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017\"\u0014\u0010,\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a\"\u0014\u0010.\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u001a\"\u0014\u00100\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u001a\"\u0014\u00102\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u001a\"\u0014\u00104\u001a\u00020\u00198\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u001a\"\u0017\u00109\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b\u001e\u00108\"\u0017\u0010<\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b \u00108\"\u0017\u0010?\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b\"\u00108\"\u0017\u0010C\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b$\u0010B\"\u0017\u0010F\u001a\u00020D8\u0006¢\u0006\f\n\u0004\bE\u00107\u001a\u0004\b\u001c\u00108¨\u0006G"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/graphics/vector/f;", "", "Lkotlin/ExtensionFunctionType;", "block", "", "Landroidx/compose/ui/graphics/vector/h;", "a", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "pathStr", "b", "(Ljava/lang/String;)Ljava/util/List;", "Landroidx/compose/ui/graphics/h2;", "other", "", "i", "(JJ)Z", "k", "(J)J", "Landroidx/compose/ui/graphics/i2;", "j", "(Landroidx/compose/ui/graphics/i2;)Z", "Ljava/lang/String;", "DefaultGroupName", "", "F", "DefaultRotation", "c", "DefaultPivotX", "d", "DefaultPivotY", "e", "DefaultScaleX", "f", "DefaultScaleY", "g", "DefaultTranslationX", "h", "DefaultTranslationY", "Ljava/util/List;", "()Ljava/util/List;", "EmptyPath", "DefaultPathName", "DefaultStrokeLineWidth", "l", "DefaultStrokeLineMiter", "m", "DefaultTrimPathStart", "n", "DefaultTrimPathEnd", "o", "DefaultTrimPathOffset", "Landroidx/compose/ui/graphics/n5;", "p", "I", "()I", "DefaultStrokeLineCap", "Landroidx/compose/ui/graphics/o5;", "q", "DefaultStrokeLineJoin", "Landroidx/compose/ui/graphics/n1;", "r", "DefaultTintBlendMode", "s", "J", "()J", "DefaultTintColor", "Landroidx/compose/ui/graphics/f4;", "t", "DefaultFillType", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f33356b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f33357c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f33358d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f33359e = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f33360f = 1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f33361g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f33362h = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f33365k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f33366l = 4.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f33367m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float f33368n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final float f33369o = 0.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f33370p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f33371q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f33372r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f33373s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f33374t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f33355a = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final String f33364j = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final List<h> f33363i = EmptyList.f107855a;

    static {
        n5.f32807b.getClass();
        f33370p = n5.f32808c;
        o5.f32819b.getClass();
        f33371q = o5.f32820c;
        n1.f32781b.getClass();
        f33372r = n1.f32787h;
        h2.f32494b.getClass();
        f33373s = h2.f32506n;
        f4.f32474b.getClass();
        f33374t = f4.f32475c;
    }

    @qd.l
    public static final List<h> a(@qd.l Function1<? super f, Unit> function1) {
        f fVar = new f();
        function1.invoke(fVar);
        return fVar.f();
    }

    @qd.l
    public static final List<h> b(@qd.m String str) {
        if (str == null) {
            return f33363i;
        }
        j jVar = new j();
        jVar.c(str);
        return jVar.g();
    }

    public static final int c() {
        return f33374t;
    }

    public static final int d() {
        return f33370p;
    }

    public static final int e() {
        return f33371q;
    }

    public static final int f() {
        return f33372r;
    }

    public static final long g() {
        return f33373s;
    }

    @qd.l
    public static final List<h> h() {
        return f33363i;
    }

    public static final boolean i(long j10, long j11) {
        return h2.I(j10) == h2.I(j11) && h2.G(j10) == h2.G(j11) && h2.C(j10) == h2.C(j11);
    }

    public static final boolean j(@qd.m i2 i2Var) {
        if (!(i2Var instanceof o1)) {
            return i2Var == null;
        }
        o1 o1Var = (o1) i2Var;
        int iB = o1Var.b();
        n1.a aVar = n1.f32781b;
        aVar.getClass();
        if (iB != n1.f32787h) {
            int iB2 = o1Var.b();
            aVar.getClass();
            if (iB2 != n1.f32785f) {
                return false;
            }
        }
        return true;
    }

    public static final long k(long j10) {
        return h2.A(j10) == 1.0f ? j10 : h2.w(j10, 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
    }
}