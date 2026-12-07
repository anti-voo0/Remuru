package o0;

import androidx.compose.animation.v0;
import androidx.compose.foundation.h4;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RoundRect.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u00010BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0010\u0010#\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0010\u0010&\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b&\u0010$J\u0010\u0010'\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b'\u0010$J`\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\u00182\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u00101\u001a\u0004\b3\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u00101\u001a\u0004\b4\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u00101\u001a\u0004\b5\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u00106\u001a\u0004\b7\u0010$R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u00106\u001a\u0004\b8\u0010$R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u00106\u001a\u0004\b9\u0010$R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u00106\u001a\u0004\b:\u0010$R\u0018\u0010<\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010;R\u0011\u0010>\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b=\u0010\u001fR\u0011\u0010@\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b?\u0010\u001f¨\u0006A"}, d2 = {"Lo0/l;", "", "", "left", "top", "right", "bottom", "Lo0/a;", "topLeftCornerRadius", "topRightCornerRadius", "bottomRightCornerRadius", "bottomLeftCornerRadius", "<init>", "(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "y", "()Lo0/l;", "min", "radius1", "radius2", "limit", "x", "(FFFF)F", "Lo0/g;", "point", "", "j", "(J)Z", "", "toString", "()Ljava/lang/String;", "b", "()F", "c", "d", "e", "f", "()J", "g", "h", "i", "k", "(FFFFJJJJ)Lo0/l;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "F", "q", "s", "r", "m", "J", "t", "u", "o", "n", "Lo0/l;", "_scaledRadiiRect", "v", "width", "p", "height", "ui-geometry"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRect\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,423:1\n53#2:424\n48#2:427\n53#2:430\n48#2:433\n48#2:436\n53#2:439\n48#2:446\n53#2:449\n48#2:456\n53#2:459\n48#2:466\n53#2:469\n48#2:484\n53#2:488\n48#2:492\n53#2:496\n48#2:497\n53#2:500\n48#2:506\n53#2:510\n48#2:514\n53#2:518\n48#2:519\n53#2:522\n48#2:528\n53#2:532\n48#2:536\n53#2:540\n48#2:541\n53#2:544\n48#2:550\n53#2:554\n48#2:558\n53#2:562\n48#2:563\n53#2:566\n48#2:569\n53#2:572\n48#2:574\n48#2:577\n53#2:580\n70#3:425\n60#3:428\n70#3:431\n60#3:434\n60#3:437\n70#3:440\n53#3,3:443\n60#3:447\n70#3:450\n53#3,3:453\n60#3:457\n70#3:460\n53#3,3:463\n60#3:467\n70#3:470\n53#3,3:473\n60#3:477\n70#3:480\n60#3:482\n70#3:486\n60#3:490\n70#3:494\n60#3:498\n70#3:501\n60#3:504\n70#3:508\n60#3:512\n70#3:516\n60#3:520\n70#3:523\n60#3:526\n70#3:530\n60#3:534\n70#3:538\n60#3:542\n70#3:545\n60#3:548\n70#3:552\n60#3:556\n70#3:560\n60#3:564\n70#3:567\n60#3:570\n70#3:573\n60#3:575\n60#3:578\n70#3:581\n23#4:426\n23#4:429\n23#4:432\n23#4:435\n23#4:438\n23#4:441\n23#4:448\n23#4:451\n23#4:458\n23#4:461\n23#4:468\n23#4:471\n23#4:478\n23#4:483\n23#4:487\n23#4:491\n23#4:495\n23#4:499\n23#4:502\n23#4:505\n23#4:509\n23#4:513\n23#4:517\n23#4:521\n23#4:524\n23#4:527\n23#4:531\n23#4:535\n23#4:539\n23#4:543\n23#4:546\n23#4:549\n23#4:553\n23#4:557\n23#4:561\n23#4:565\n23#4:568\n23#4:571\n23#4:576\n23#4:579\n23#4:582\n33#5:442\n33#5:452\n33#5:462\n33#5:472\n65#6:476\n69#6:479\n65#6:481\n69#6:485\n65#6:489\n69#6:493\n65#6:503\n69#6:507\n65#6:511\n69#6:515\n65#6:525\n69#6:529\n65#6:533\n69#6:537\n65#6:547\n69#6:551\n65#6:555\n69#6:559\n*S KotlinDebug\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRect\n*L\n73#1:424\n74#1:427\n76#1:430\n78#1:433\n87#1:436\n88#1:439\n92#1:446\n93#1:449\n97#1:456\n98#1:459\n102#1:466\n103#1:469\n149#1:484\n150#1:488\n152#1:492\n153#1:496\n154#1:497\n155#1:500\n157#1:506\n158#1:510\n160#1:514\n161#1:518\n162#1:519\n163#1:522\n165#1:528\n166#1:532\n168#1:536\n169#1:540\n170#1:541\n171#1:544\n173#1:550\n174#1:554\n176#1:558\n177#1:562\n178#1:563\n179#1:566\n203#1:569\n203#1:572\n204#1:574\n206#1:577\n207#1:580\n73#1:425\n74#1:428\n76#1:431\n78#1:434\n87#1:437\n88#1:440\n86#1:443,3\n92#1:447\n93#1:450\n91#1:453,3\n97#1:457\n98#1:460\n96#1:463,3\n102#1:467\n103#1:470\n101#1:473,3\n135#1:477\n135#1:480\n149#1:482\n150#1:486\n152#1:490\n153#1:494\n154#1:498\n155#1:501\n157#1:504\n158#1:508\n160#1:512\n161#1:516\n162#1:520\n163#1:523\n165#1:526\n166#1:530\n168#1:534\n169#1:538\n170#1:542\n171#1:545\n173#1:548\n174#1:552\n176#1:556\n177#1:560\n178#1:564\n179#1:567\n203#1:570\n203#1:573\n204#1:575\n206#1:578\n207#1:581\n73#1:426\n74#1:429\n76#1:432\n78#1:435\n87#1:438\n88#1:441\n92#1:448\n93#1:451\n97#1:458\n98#1:461\n102#1:468\n103#1:471\n135#1:478\n149#1:483\n150#1:487\n152#1:491\n153#1:495\n154#1:499\n155#1:502\n157#1:505\n158#1:509\n160#1:513\n161#1:517\n162#1:521\n163#1:524\n165#1:527\n166#1:531\n168#1:535\n169#1:539\n170#1:543\n171#1:546\n173#1:549\n174#1:553\n176#1:557\n177#1:561\n178#1:565\n179#1:568\n203#1:571\n204#1:576\n206#1:579\n207#1:582\n86#1:442\n91#1:452\n96#1:462\n101#1:472\n135#1:476\n135#1:479\n149#1:481\n150#1:485\n152#1:489\n153#1:493\n157#1:503\n158#1:507\n160#1:511\n161#1:515\n165#1:525\n166#1:529\n168#1:533\n169#1:537\n173#1:547\n174#1:551\n176#1:555\n177#1:559\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final a f114502j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f114503k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final l f114504l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f114505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f114506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f114507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f114508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f114509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f114510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f114511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f114512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private l f114513i;

    /* JADX INFO: compiled from: RoundRect.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lo0/l$a;", "", "<init>", "()V", "Lo0/l;", "Zero", "Lo0/l;", "a", "()Lo0/l;", "b", "ui-geometry"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        public static /* synthetic */ void b() {
        }

        @qd.l
        public final l a() {
            return l.f114504l;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        o0.a.f114473b.getClass();
        f114504l = m.e(0.0f, 0.0f, 0.0f, 0.0f, o0.a.a());
    }

    public /* synthetic */ l(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, j10, j11, j12, j13);
    }

    public static l l(l lVar, float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = lVar.f114505a;
        }
        if ((i10 & 2) != 0) {
            f11 = lVar.f114506b;
        }
        if ((i10 & 4) != 0) {
            f12 = lVar.f114507c;
        }
        if ((i10 & 8) != 0) {
            f13 = lVar.f114508d;
        }
        if ((i10 & 16) != 0) {
            j10 = lVar.f114509e;
        }
        if ((i10 & 32) != 0) {
            j11 = lVar.f114510f;
        }
        if ((i10 & 64) != 0) {
            j12 = lVar.f114511g;
        }
        if ((i10 & 128) != 0) {
            j13 = lVar.f114512h;
        }
        long j14 = j13;
        lVar.getClass();
        long j15 = j12;
        long j16 = j11;
        long j17 = j10;
        float f14 = f12;
        return new l(f10, f11, f14, f13, j17, j16, j15, j14);
    }

    @qd.l
    public static final l w() {
        f114502j.getClass();
        return f114504l;
    }

    private final float x(float f10, float f11, float f12, float f13) {
        float f14 = f11 + f12;
        return (f14 <= f13 || f14 == 0.0f) ? f10 : Math.min(f10, f13 / f14);
    }

    private final l y() {
        l lVar = this.f114513i;
        if (lVar != null) {
            return lVar;
        }
        float fX = x(x(x(x(1.0f, Float.intBitsToFloat((int) (this.f114512h & 4294967295L)), Float.intBitsToFloat((int) (this.f114509e & 4294967295L)), p()), Float.intBitsToFloat((int) (this.f114509e >> 32)), Float.intBitsToFloat((int) (this.f114510f >> 32)), v()), Float.intBitsToFloat((int) (this.f114510f & 4294967295L)), Float.intBitsToFloat((int) (this.f114511g & 4294967295L)), p()), Float.intBitsToFloat((int) (this.f114511g >> 32)), Float.intBitsToFloat((int) (this.f114512h >> 32)), v());
        float f10 = this.f114505a * fX;
        float f11 = this.f114506b * fX;
        float f12 = this.f114507c * fX;
        float f13 = this.f114508d * fX;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f114509e >> 32)) * fX;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f114509e & 4294967295L)) * fX)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f114510f >> 32)) * fX;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f114510f & 4294967295L)) * fX)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32);
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.f114511g >> 32)) * fX;
        l lVar2 = new l(f10, f11, f12, f13, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f114511g & 4294967295L)) * fX)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f114512h >> 32)) * fX)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f114512h & 4294967295L)) * fX)) & 4294967295L));
        this.f114513i = lVar2;
        return lVar2;
    }

    public final float b() {
        return this.f114505a;
    }

    public final float c() {
        return this.f114506b;
    }

    public final float d() {
        return this.f114507c;
    }

    public final float e() {
        return this.f114508d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f114505a, lVar.f114505a) == 0 && Float.compare(this.f114506b, lVar.f114506b) == 0 && Float.compare(this.f114507c, lVar.f114507c) == 0 && Float.compare(this.f114508d, lVar.f114508d) == 0 && o0.a.j(this.f114509e, lVar.f114509e) && o0.a.j(this.f114510f, lVar.f114510f) && o0.a.j(this.f114511g, lVar.f114511g) && o0.a.j(this.f114512h, lVar.f114512h);
    }

    public final long f() {
        return this.f114509e;
    }

    public final long g() {
        return this.f114510f;
    }

    public final long h() {
        return this.f114511g;
    }

    public int hashCode() {
        return Long.hashCode(this.f114512h) + h4.a(this.f114511g, h4.a(this.f114510f, h4.a(this.f114509e, v0.a(this.f114508d, v0.a(this.f114507c, v0.a(this.f114506b, Float.hashCode(this.f114505a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f114512h;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(long j10) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        float fIntBitsToFloat3;
        float fIntBitsToFloat4;
        int i10 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i10) >= this.f114505a && Float.intBitsToFloat(i10) < this.f114507c) {
            int i11 = (int) (j10 & 4294967295L);
            if (Float.intBitsToFloat(i11) >= this.f114506b && Float.intBitsToFloat(i11) < this.f114508d) {
                l lVarY = y();
                if (Float.intBitsToFloat(i10) < Float.intBitsToFloat((int) (lVarY.f114509e >> 32)) + this.f114505a) {
                    if (Float.intBitsToFloat(i11) < Float.intBitsToFloat((int) (lVarY.f114509e & 4294967295L)) + this.f114506b) {
                        fIntBitsToFloat = (Float.intBitsToFloat(i10) - this.f114505a) - Float.intBitsToFloat((int) (lVarY.f114509e >> 32));
                        fIntBitsToFloat2 = (Float.intBitsToFloat(i11) - this.f114506b) - Float.intBitsToFloat((int) (lVarY.f114509e & 4294967295L));
                        fIntBitsToFloat3 = Float.intBitsToFloat((int) (lVarY.f114509e >> 32));
                        fIntBitsToFloat4 = Float.intBitsToFloat((int) (4294967295L & lVarY.f114509e));
                    } else if (Float.intBitsToFloat(i10) > this.f114507c - Float.intBitsToFloat((int) (lVarY.f114510f >> 32))) {
                        if (Float.intBitsToFloat(i11) < Float.intBitsToFloat((int) (lVarY.f114510f & 4294967295L)) + this.f114506b) {
                            fIntBitsToFloat = (Float.intBitsToFloat(i10) - this.f114507c) + Float.intBitsToFloat((int) (lVarY.f114510f >> 32));
                            fIntBitsToFloat2 = (Float.intBitsToFloat(i11) - this.f114506b) - Float.intBitsToFloat((int) (lVarY.f114510f & 4294967295L));
                            fIntBitsToFloat3 = Float.intBitsToFloat((int) (lVarY.f114510f >> 32));
                            fIntBitsToFloat4 = Float.intBitsToFloat((int) (4294967295L & lVarY.f114510f));
                        } else if (Float.intBitsToFloat(i10) <= this.f114507c - Float.intBitsToFloat((int) (lVarY.f114511g >> 32)) || Float.intBitsToFloat(i11) <= this.f114508d - Float.intBitsToFloat((int) (lVarY.f114511g & 4294967295L))) {
                            if (Float.intBitsToFloat(i10) >= Float.intBitsToFloat((int) (lVarY.f114512h >> 32)) + this.f114505a || Float.intBitsToFloat(i11) <= this.f114508d - Float.intBitsToFloat((int) (lVarY.f114512h & 4294967295L))) {
                                return true;
                            }
                            fIntBitsToFloat = (Float.intBitsToFloat(i10) - this.f114505a) - Float.intBitsToFloat((int) (lVarY.f114512h >> 32));
                            fIntBitsToFloat2 = (Float.intBitsToFloat(i11) - this.f114508d) + Float.intBitsToFloat((int) (lVarY.f114512h & 4294967295L));
                            fIntBitsToFloat3 = Float.intBitsToFloat((int) (lVarY.f114512h >> 32));
                            fIntBitsToFloat4 = Float.intBitsToFloat((int) (4294967295L & lVarY.f114512h));
                        } else {
                            fIntBitsToFloat = (Float.intBitsToFloat(i10) - this.f114507c) + Float.intBitsToFloat((int) (lVarY.f114511g >> 32));
                            fIntBitsToFloat2 = (Float.intBitsToFloat(i11) - this.f114508d) + Float.intBitsToFloat((int) (lVarY.f114511g & 4294967295L));
                            fIntBitsToFloat3 = Float.intBitsToFloat((int) (lVarY.f114511g >> 32));
                            fIntBitsToFloat4 = Float.intBitsToFloat((int) (4294967295L & lVarY.f114511g));
                        }
                    }
                }
                float f10 = fIntBitsToFloat / fIntBitsToFloat3;
                float f11 = fIntBitsToFloat2 / fIntBitsToFloat4;
                return (f11 * f11) + (f10 * f10) <= 1.0f;
            }
        }
        return false;
    }

    @qd.l
    public final l k(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        return new l(f10, f11, f12, f13, j10, j11, j12, j13);
    }

    public final float m() {
        return this.f114508d;
    }

    public final long n() {
        return this.f114512h;
    }

    public final long o() {
        return this.f114511g;
    }

    public final float p() {
        return this.f114508d - this.f114506b;
    }

    public final float q() {
        return this.f114505a;
    }

    public final float r() {
        return this.f114507c;
    }

    public final float s() {
        return this.f114506b;
    }

    public final long t() {
        return this.f114509e;
    }

    @qd.l
    public String toString() {
        long j10 = this.f114509e;
        long j11 = this.f114510f;
        long j12 = this.f114511g;
        long j13 = this.f114512h;
        String str = c.a(this.f114505a, 1) + ", " + c.a(this.f114506b, 1) + ", " + c.a(this.f114507c, 1) + ", " + c.a(this.f114508d, 1);
        if (!o0.a.j(j10, j11) || !o0.a.j(j11, j12) || !o0.a.j(j12, j13)) {
            StringBuilder sbA = androidx.appcompat.view.g.a("RoundRect(rect=", str, ", topLeft=");
            sbA.append((Object) o0.a.v(j10));
            sbA.append(", topRight=");
            sbA.append((Object) o0.a.v(j11));
            sbA.append(", bottomRight=");
            sbA.append((Object) o0.a.v(j12));
            sbA.append(", bottomLeft=");
            sbA.append((Object) o0.a.v(j13));
            sbA.append(')');
            return sbA.toString();
        }
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            StringBuilder sbA2 = androidx.appcompat.view.g.a("RoundRect(rect=", str, ", radius=");
            sbA2.append(c.a(Float.intBitsToFloat(i10), 1));
            sbA2.append(')');
            return sbA2.toString();
        }
        StringBuilder sbA3 = androidx.appcompat.view.g.a("RoundRect(rect=", str, ", x=");
        sbA3.append(c.a(Float.intBitsToFloat(i10), 1));
        sbA3.append(", y=");
        sbA3.append(c.a(Float.intBitsToFloat(i11), 1));
        sbA3.append(')');
        return sbA3.toString();
    }

    public final long u() {
        return this.f114510f;
    }

    public final float v() {
        return this.f114507c - this.f114505a;
    }

    private l(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        this.f114505a = f10;
        this.f114506b = f11;
        this.f114507c = f12;
        this.f114508d = f13;
        this.f114509e = j10;
        this.f114510f = j11;
        this.f114511g = j12;
        this.f114512h = j13;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long jA;
        long jA2;
        long jA3;
        long jA4;
        if ((i10 & 16) != 0) {
            o0.a.f114473b.getClass();
            jA = o0.a.a();
        } else {
            jA = j10;
        }
        if ((i10 & 32) != 0) {
            o0.a.f114473b.getClass();
            jA2 = o0.a.a();
        } else {
            jA2 = j11;
        }
        if ((i10 & 64) != 0) {
            o0.a.f114473b.getClass();
            jA3 = o0.a.a();
        } else {
            jA3 = j12;
        }
        if ((i10 & 128) != 0) {
            o0.a.f114473b.getClass();
            jA4 = o0.a.a();
        } else {
            jA4 = j13;
        }
        this(f10, f11, f12, f13, jA, jA2, jA3, jA4);
    }
}