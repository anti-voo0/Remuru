package androidx.compose.ui.text.font;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FontWeight.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/text/font/v0;", "", "", "weight", "<init>", "(I)V", "other", "t", "(Landroidx/compose/ui/text/font/v0;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "u", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontWeight.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontWeight.kt\nandroidx/compose/ui/text/font/FontWeight\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,120:1\n118#2,4:121\n*S KotlinDebug\n*F\n+ 1 FontWeight.kt\nandroidx/compose/ui/text/font/FontWeight\n*L\n78#1:121,4\n*E\n"})
public final class v0 implements Comparable<v0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f36556b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36557c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final v0 f36558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final v0 f36559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final v0 f36560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final v0 f36561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final v0 f36562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final v0 f36563i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final v0 f36564j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final v0 f36565k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final v0 f36566l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final v0 f36567m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final v0 f36568n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final v0 f36569o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final v0 f36570p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final v0 f36571q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final v0 f36572r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final v0 f36573s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final v0 f36574t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final v0 f36575u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final List<v0> f36576v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36577a;

    /* JADX INFO: compiled from: FontWeight.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR \u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR \u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR \u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\bR \u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\bR \u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\bR \u0010\"\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u0012\u0004\b$\u0010\u0003\u001a\u0004\b#\u0010\bR \u0010%\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0006\u0012\u0004\b'\u0010\u0003\u001a\u0004\b&\u0010\bR \u0010(\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010\u0006\u0012\u0004\b*\u0010\u0003\u001a\u0004\b)\u0010\bR \u0010+\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\u0006\u0012\u0004\b-\u0010\u0003\u001a\u0004\b,\u0010\bR \u0010.\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010\u0006\u0012\u0004\b0\u0010\u0003\u001a\u0004\b/\u0010\bR \u00101\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010\u0006\u0012\u0004\b3\u0010\u0003\u001a\u0004\b2\u0010\bR \u00104\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010\u0006\u0012\u0004\b6\u0010\u0003\u001a\u0004\b5\u0010\bR \u00107\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010\u0006\u0012\u0004\b9\u0010\u0003\u001a\u0004\b8\u0010\bR \u0010:\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010\u0006\u0012\u0004\b<\u0010\u0003\u001a\u0004\b;\u0010\bR \u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A¨\u0006B"}, d2 = {"Landroidx/compose/ui/text/font/v0$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/v0;", "W100", "Landroidx/compose/ui/text/font/v0;", "t", "()Landroidx/compose/ui/text/font/v0;", "u", "W200", "v", "w", "W300", "x", "y", "W400", "z", "A", "W500", "B", "C", "W600", "D", "E", "W700", "F", "G", "W800", "H", "I", "W900", "J", "K", "Thin", "q", "r", "ExtraLight", "g", "h", "Light", "i", "j", "Normal", "m", "n", "Medium", "k", "l", "SemiBold", "o", "p", "Bold", "c", "d", "ExtraBold", "e", "f", "Black", "a", "b", "", "values", "Ljava/util/List;", "s", "()Ljava/util/List;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void A() {
        }

        @a9
        public static /* synthetic */ void C() {
        }

        @a9
        public static /* synthetic */ void E() {
        }

        @a9
        public static /* synthetic */ void G() {
        }

        @a9
        public static /* synthetic */ void I() {
        }

        @a9
        public static /* synthetic */ void K() {
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @a9
        public static /* synthetic */ void d() {
        }

        @a9
        public static /* synthetic */ void f() {
        }

        @a9
        public static /* synthetic */ void h() {
        }

        @a9
        public static /* synthetic */ void j() {
        }

        @a9
        public static /* synthetic */ void l() {
        }

        @a9
        public static /* synthetic */ void n() {
        }

        @a9
        public static /* synthetic */ void p() {
        }

        @a9
        public static /* synthetic */ void r() {
        }

        @a9
        public static /* synthetic */ void u() {
        }

        @a9
        public static /* synthetic */ void w() {
        }

        @a9
        public static /* synthetic */ void y() {
        }

        @qd.l
        public final v0 B() {
            return v0.f36562h;
        }

        @qd.l
        public final v0 D() {
            return v0.f36563i;
        }

        @qd.l
        public final v0 F() {
            return v0.f36564j;
        }

        @qd.l
        public final v0 H() {
            return v0.f36565k;
        }

        @qd.l
        public final v0 J() {
            return v0.f36566l;
        }

        @qd.l
        public final v0 a() {
            return v0.f36575u;
        }

        @qd.l
        public final v0 c() {
            return v0.f36573s;
        }

        @qd.l
        public final v0 e() {
            return v0.f36574t;
        }

        @qd.l
        public final v0 g() {
            return v0.f36568n;
        }

        @qd.l
        public final v0 i() {
            return v0.f36569o;
        }

        @qd.l
        public final v0 k() {
            return v0.f36571q;
        }

        @qd.l
        public final v0 m() {
            return v0.f36570p;
        }

        @qd.l
        public final v0 o() {
            return v0.f36572r;
        }

        @qd.l
        public final v0 q() {
            return v0.f36567m;
        }

        @qd.l
        public final List<v0> s() {
            return v0.f36576v;
        }

        @qd.l
        public final v0 t() {
            return v0.f36558d;
        }

        @qd.l
        public final v0 v() {
            return v0.f36559e;
        }

        @qd.l
        public final v0 x() {
            return v0.f36560f;
        }

        @qd.l
        public final v0 z() {
            return v0.f36561g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        v0 v0Var = new v0(100);
        f36558d = v0Var;
        v0 v0Var2 = new v0(200);
        f36559e = v0Var2;
        v0 v0Var3 = new v0(300);
        f36560f = v0Var3;
        v0 v0Var4 = new v0(400);
        f36561g = v0Var4;
        v0 v0Var5 = new v0(500);
        f36562h = v0Var5;
        v0 v0Var6 = new v0(600);
        f36563i = v0Var6;
        v0 v0Var7 = new v0(700);
        f36564j = v0Var7;
        v0 v0Var8 = new v0(800);
        f36565k = v0Var8;
        v0 v0Var9 = new v0(900);
        f36566l = v0Var9;
        f36567m = v0Var;
        f36568n = v0Var2;
        f36569o = v0Var3;
        f36570p = v0Var4;
        f36571q = v0Var5;
        f36572r = v0Var6;
        f36573s = v0Var7;
        f36574t = v0Var8;
        f36575u = v0Var9;
        f36576v = CollectionsKt.Q(v0Var, v0Var2, v0Var3, v0Var4, v0Var5, v0Var6, v0Var7, v0Var8, v0Var9);
    }

    public v0(int i10) {
        this.f36577a = i10;
        boolean z10 = false;
        if (1 <= i10 && i10 < 1001) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        z0.a.e("Font weight can be in range [1, 1000]. Current value: " + i10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v0) && this.f36577a == ((v0) obj).f36577a;
    }

    public int hashCode() {
        return this.f36577a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public int compareTo(@qd.l v0 v0Var) {
        return Intrinsics.t(this.f36577a, v0Var.f36577a);
    }

    @qd.l
    public String toString() {
        return androidx.collection.j0.a(new StringBuilder("FontWeight(weight="), this.f36577a, ')');
    }

    public final int u() {
        return this.f36577a;
    }
}