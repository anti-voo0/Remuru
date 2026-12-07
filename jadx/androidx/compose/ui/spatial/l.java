package androidx.compose.ui.spatial;

import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.v3;
import androidx.compose.ui.unit.r;
import androidx.compose.ui.unit.t;
import androidx.compose.ui.unit.u;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RelativeLayoutBounds.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001BC\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0017H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010*R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010*R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0011\u00101\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00103\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b2\u00100R\u0011\u00105\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b4\u00100R\u0011\u00107\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b6\u0010)R\u0011\u00109\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b8\u0010)R\u0011\u0010;\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b+\u0010:R\u0011\u0010=\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b<\u0010:R\u0011\u0010>\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b-\u0010:¨\u0006?"}, d2 = {"Landroidx/compose/ui/spatial/l;", "", "", "topLeft", "bottomRight", "Landroidx/compose/ui/unit/r;", "windowOffset", "screenOffset", "windowSize", "Landroidx/compose/ui/graphics/v3;", "viewToWindowMatrix", "Landroidx/compose/ui/node/j;", "node", "<init>", "(JJJJJ[FLandroidx/compose/ui/node/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/ui/unit/t;", "a", "()Ljava/util/List;", "viewport", "", "b", "(Landroidx/compose/ui/spatial/l;)F", "", "left", "top", "right", "bottom", "c", "(IIII)F", "d", "()F", "topLeftInset", "bottomRightInset", "e", "(JJ)F", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "J", "f", "[F", "g", "Landroidx/compose/ui/node/j;", "j", "()J", "positionInRoot", "l", "positionInWindow", "k", "positionInScreen", "m", "width", "i", "height", "()Landroidx/compose/ui/unit/t;", "boundsInRoot", "h", "boundsInWindow", "boundsInScreen", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRelativeLayoutBounds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RelativeLayoutBounds.kt\nandroidx/compose/ui/spatial/RelativeLayoutBounds\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 RectList.kt\nandroidx/compose/ui/spatial/RectList\n*L\n1#1,306:1\n1137#2:307\n1139#2:308\n1137#2:311\n1139#2:312\n1137#2:315\n1137#2:316\n1139#2:317\n1139#2:318\n1137#2:319\n1139#2:320\n1137#2:321\n1139#2:322\n1137#2:323\n1139#2:324\n1137#2:325\n1139#2:326\n1137#2:327\n1139#2:328\n1137#2:329\n1139#2:330\n1160#2,2:347\n1137#2:351\n1139#2:353\n1137#2:355\n1139#2:357\n1072#2:359\n1137#2:363\n1139#2:364\n1137#2:365\n1139#2:366\n1137#2:367\n1139#2:368\n1137#2:369\n1139#2:370\n1137#2,3:371\n1137#2:374\n1139#2:375\n32#3:309\n32#3:313\n80#4:310\n80#4:314\n782#5,16:331\n798#5,2:349\n800#5:352\n801#5:354\n802#5:356\n803#5:358\n806#5,3:360\n*S KotlinDebug\n*F\n+ 1 RelativeLayoutBounds.kt\nandroidx/compose/ui/spatial/RelativeLayoutBounds\n*L\n58#1:307\n59#1:308\n68#1:311\n69#1:312\n76#1:315\n77#1:316\n84#1:317\n85#1:318\n94#1:319\n95#1:320\n96#1:321\n97#1:322\n104#1:323\n105#1:324\n106#1:325\n107#1:326\n134#1:327\n135#1:328\n136#1:329\n137#1:330\n174#1:347,2\n174#1:351\n174#1:353\n174#1:355\n174#1:357\n174#1:359\n197#1:363\n198#1:364\n199#1:365\n200#1:366\n216#1:367\n219#1:368\n222#1:369\n225#1:370\n248#1:371,3\n273#1:374\n274#1:375\n60#1:309\n70#1:313\n60#1:310\n70#1:314\n174#1:331,16\n174#1:349,2\n174#1:352\n174#1:354\n174#1:356\n174#1:358\n174#1:360,3\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f36111h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f36112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f36113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f36114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f36115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f36116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final float[] f36117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.j f36118g;

    public /* synthetic */ l(long j10, long j11, long j12, long j13, long j14, float[] fArr, androidx.compose.ui.node.j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, fArr, jVar);
    }

    @qd.l
    public final List<t> a() {
        int i10;
        int i11;
        j jVarM0 = androidx.compose.ui.node.k.A(this.f36118g).m0();
        int iZ = androidx.compose.ui.node.k.z(this.f36118g).Z();
        e eVarF = jVarM0.f();
        int iQ = eVarF.q(iZ);
        if (iQ < 0) {
            return EmptyList.f107855a;
        }
        List listJ = CollectionsKt.j();
        long[] jArr = eVarF.f36066a;
        int i12 = eVarF.f36068c;
        long j10 = jArr[iQ];
        long j11 = jArr[iQ + 1];
        int i13 = 0;
        while (i13 < jArr.length - 2 && i13 < i12) {
            if (i13 == iQ) {
                i13 += 3;
            } else {
                long j12 = jArr[i13];
                long j13 = jArr[i13 + 1];
                if (((((j11 - j12) - o0.d.f114482g) | ((j13 - j10) - o0.d.f114482g)) & (-9223372034707292160L)) == 0) {
                    i10 = i12;
                    i11 = iQ;
                    int i14 = (int) (j12 >> 32);
                    int i15 = (int) j12;
                    int i16 = (int) (j13 >> 32);
                    int i17 = (int) j13;
                    if (jVarM0.p(iZ, ((int) jArr[i13 + 2]) & 33554431)) {
                        ((ListBuilder) listJ).add(new t(i14, i15, i16, i17));
                    }
                } else {
                    i10 = i12;
                    i11 = iQ;
                }
                i13 += 3;
                iQ = i11;
                i12 = i10;
            }
        }
        return CollectionsKt.b(listJ);
    }

    public final float b(@qd.l l lVar) {
        long j10 = lVar.f36112a;
        long j11 = lVar.f36113b;
        return c((int) (j10 >> 32), (int) j10, (int) (j11 >> 32), (int) j11);
    }

    public final float c(int i10, int i11, int i12, int i13) {
        int iMin = Math.min(Math.max((int) (this.f36112a >> 32), i10), i12);
        int iMin2 = Math.min(Math.max((int) this.f36112a, i11), i13);
        int iMax = Math.max(Math.min((int) (this.f36113b >> 32), i12), i10);
        int iMax2 = Math.max(Math.min((int) this.f36113b, i13), i11);
        return Math.max((iMax2 - iMin2) * (iMax - iMin), 0) / Math.min((i13 - i11) * (i12 - i10), (r6 - r3) * (r2 - r0));
    }

    public final float d() {
        long j10 = this.f36116e;
        return c(0, 0, (int) (j10 >> 32), (int) j10);
    }

    public final float e(long j10, long j11) {
        long j12 = this.f36116e;
        long j13 = this.f36114c;
        int i10 = (int) (j13 >> 32);
        int i11 = (int) (j13 & 4294967295L);
        return c(((int) (j10 >> 32)) + i10, ((int) (j10 & 4294967295L)) + i11, (i10 + ((int) (j12 >> 32))) - ((int) (j11 >> 32)), (i11 + ((int) j12)) - ((int) (j11 & 4294967295L)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(@qd.m Object obj) {
        boolean zG;
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f36112a != lVar.f36112a || this.f36113b != lVar.f36113b || this.f36116e != lVar.f36116e || !r.k(this.f36114c, lVar.f36114c) || !r.k(this.f36115d, lVar.f36115d)) {
            return false;
        }
        float[] fArr = this.f36117f;
        float[] fArr2 = lVar.f36117f;
        if (fArr == null) {
            zG = fArr2 == null;
        } else if (fArr2 != null) {
            zG = Intrinsics.g(fArr, fArr2);
        }
        return zG && Intrinsics.g(this.f36118g, lVar.f36118g);
    }

    @qd.l
    public final t f() {
        long j10 = this.f36112a;
        long j11 = this.f36113b;
        return new t((int) (j10 >> 32), (int) j10, (int) (j11 >> 32), (int) j11);
    }

    @qd.l
    public final t g() {
        if (this.f36117f != null) {
            t tVarH = h();
            long j10 = this.f36114c;
            int i10 = (int) (j10 >> 32);
            int i11 = (int) (4294967295L & j10);
            return new t(tVarH.t() + i10, tVarH.B() + i11, tVarH.x() + i10, tVarH.j() + i11);
        }
        long j11 = this.f36112a;
        int i12 = (int) (j11 >> 32);
        long j12 = this.f36113b;
        int i13 = (int) (j12 >> 32);
        long j13 = this.f36115d;
        int i14 = (int) (j13 >> 32);
        int i15 = (int) (4294967295L & j13);
        return new t(i12 + i14, ((int) j11) + i15, i13 + i14, ((int) j12) + i15);
    }

    @qd.l
    public final t h() {
        long j10 = this.f36112a;
        int i10 = (int) (j10 >> 32);
        int i11 = (int) j10;
        long j11 = this.f36113b;
        int i12 = (int) (j11 >> 32);
        int i13 = (int) j11;
        float[] fArr = this.f36117f;
        if (fArr != null) {
            return u.e(v3.k(fArr, new o0.j(i10, i11, i12, i13)));
        }
        long j12 = this.f36115d;
        long j13 = this.f36114c;
        int i14 = ((int) (j12 >> 32)) - ((int) (j13 >> 32));
        int i15 = ((int) (j12 & 4294967295L)) - ((int) (j13 & 4294967295L));
        return new t(i10 + i14, i11 + i15, i12 + i14, i13 + i15);
    }

    public int hashCode() {
        int iA = h4.a(this.f36115d, h4.a(this.f36114c, h4.a(this.f36116e, h4.a(this.f36113b, Long.hashCode(this.f36112a) * 31, 31), 31), 31), 31);
        float[] fArr = this.f36117f;
        return this.f36118g.hashCode() + ((iA + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }

    public final int i() {
        return ((int) this.f36113b) - ((int) this.f36112a);
    }

    public final long j() {
        return this.f36112a;
    }

    public final long k() {
        long j10 = this.f36115d;
        int i10 = (int) (j10 >> 32);
        long j11 = this.f36112a;
        return (((long) (((int) (j11 >> 32)) + i10)) << 32) | (((long) (((int) j11) + ((int) (j10 & 4294967295L)))) & 4294967295L);
    }

    public final long l() {
        long j10 = this.f36115d;
        long j11 = this.f36114c;
        int i10 = ((int) (j10 >> 32)) - ((int) (j11 >> 32));
        int i11 = ((int) (j10 & 4294967295L)) - ((int) (j11 & 4294967295L));
        long j12 = this.f36112a;
        return (((long) (((int) (j12 >> 32)) + i10)) << 32) | (((long) (((int) j12) + i11)) & 4294967295L);
    }

    public final int m() {
        return ((int) (this.f36113b >> 32)) - ((int) (this.f36112a >> 32));
    }

    private l(long j10, long j11, long j12, long j13, long j14, float[] fArr, androidx.compose.ui.node.j jVar) {
        this.f36112a = j10;
        this.f36113b = j11;
        this.f36114c = j12;
        this.f36115d = j13;
        this.f36116e = j14;
        this.f36117f = fArr;
        this.f36118g = jVar;
    }
}