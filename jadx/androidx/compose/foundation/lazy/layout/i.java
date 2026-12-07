package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.t1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: CacheWindowLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b!\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\b*\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u0011\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JK\u0010\u001f\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 JG\u0010#\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020\u0017*\u00020\u000b2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020-2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0001H\u0002¢\u0006\u0004\b.\u0010/J'\u00100\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u0017H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0002¢\u0006\u0004\b2\u0010+J\u001f\u00105\u001a\u00020\b2\u0006\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u0017H\u0002¢\u0006\u0004\b5\u0010+J#\u00107\u001a\u00020\b*\u00020\u000b2\u0006\u0010%\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u0017H\u0002¢\u0006\u0004\b7\u00108J\u0013\u00109\u001a\u00020\b*\u00020\u000bH\u0002¢\u0006\u0004\b9\u0010\rJ\u0019\u0010:\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b:\u0010\u0012J\u0011\u0010;\u001a\u00020\b*\u00020\u000b¢\u0006\u0004\b;\u0010\rJ\r\u0010<\u001a\u00020\u0004¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\b¢\u0006\u0004\b>\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR \u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020-0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010GR\u0016\u0010T\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00109R\u0016\u0010V\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010.R\u0016\u0010X\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010BR$\u0010]\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u00178\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bZ\u0010.\u001a\u0004\b[\u0010\\R$\u0010_\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u00178\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b*\u0010.\u001a\u0004\b^\u0010\\R\u0016\u0010`\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u0010a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u0010b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010BR\u0016\u0010\"\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010.¨\u0006c"}, d2 = {"Landroidx/compose/foundation/lazy/layout/i;", "", "Landroidx/compose/foundation/lazy/layout/b0;", "cacheWindow", "", "enableInitialPrefetch", "<init>", "(Landroidx/compose/foundation/lazy/layout/b0;Z)V", "", "H", "()V", "Landroidx/compose/foundation/lazy/layout/k;", "v", "(Landroidx/compose/foundation/lazy/layout/k;)V", "w", "", "delta", "n", "(Landroidx/compose/foundation/lazy/layout/k;F)V", "o", "refillForward", "C", "(Landroidx/compose/foundation/lazy/layout/k;Z)V", "", "visibleWindowStart", "visibleWindowEnd", "prefetchForwardWindow", "mainAxisExtraSpaceEnd", "mainAxisExtraSpaceStart", "scrollDelta", "applyForwardPrefetch", "z", "(Landroidx/compose/foundation/lazy/layout/k;IIIIIFZ)V", "keepAroundWindow", "itemsCount", "y", "(IIIIIFI)V", "index", "isUrgent", "p", "(Landroidx/compose/foundation/lazy/layout/k;IZ)I", "size", "k", "(II)V", "key", "Landroidx/compose/foundation/lazy/layout/l;", "I", "(IILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/l;", "l", "(ILjava/lang/Object;I)V", "m", "startLine", "endLine", "D", "itemSize", "x", "(Landroidx/compose/foundation/lazy/layout/k;II)V", "F", "A", "B", "u", "()Z", "E", "a", "Landroidx/compose/foundation/lazy/layout/b0;", "b", "Z", "Landroidx/collection/a2;", "", "Landroidx/compose/foundation/lazy/layout/t1$b;", "c", "Landroidx/collection/a2;", "prefetchWindowHandles", "Landroidx/collection/b2;", "d", "Landroidx/collection/b2;", "indicesToRemove", "Landroidx/collection/x1;", "e", "Landroidx/collection/x1;", "windowCache", "f", "windowCacheWithItems", "g", "previousPassDelta", "h", "previousPassItemCount", "i", "hasUpdatedVisibleItemsOnce", "value", "j", "t", "()I", "prefetchWindowStartLine", "s", "prefetchWindowEndLine", "prefetchWindowStartExtraSpace", "prefetchWindowEndExtraSpace", "shouldRefillWindow", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nCacheWindowLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogic\n+ 2 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogicKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 5 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 8 IntIntMap.kt\nandroidx/collection/IntIntMap\n+ 9 IntSet.kt\nandroidx/collection/IntSet\n*L\n1#1,667:1\n654#2,4:668\n654#2,4:672\n654#2,4:676\n642#2,4:681\n654#2,4:685\n654#2,4:689\n654#2,4:693\n654#2,4:697\n654#2,4:701\n654#2,4:735\n654#2,4:739\n654#2,4:743\n654#2,4:747\n654#2,4:756\n654#2,4:765\n654#2,4:769\n654#2,4:778\n654#2,4:787\n654#2,4:796\n654#2,4:877\n654#2,4:911\n654#2,4:915\n1#3:680\n747#4:705\n749#4:719\n750#4,3:725\n753#4:734\n354#5,6:706\n364#5,3:713\n367#5,2:717\n370#5,6:728\n390#5,3:805\n354#5,6:808\n364#5,3:815\n367#5,9:819\n393#5:828\n390#5,3:853\n354#5,6:856\n364#5,3:863\n367#5,9:867\n393#5:876\n1399#6:712\n1270#6:716\n1399#6:814\n1270#6:818\n1399#6:838\n1270#6:842\n1399#6:862\n1270#6:866\n1399#6:892\n1270#6:896\n35#7,5:720\n35#7,5:751\n35#7,5:760\n35#7,5:773\n35#7,5:782\n35#7,5:791\n35#7,5:800\n35#7,5:899\n395#8,3:829\n359#8,6:832\n369#8,3:839\n372#8,9:843\n398#8:852\n255#9,4:881\n225#9,7:885\n236#9,3:893\n239#9,2:897\n242#9,6:904\n259#9:910\n*S KotlinDebug\n*F\n+ 1 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogic\n*L\n91#1:668,4\n97#1:672,4\n113#1:676,4\n140#1:681,4\n149#1:685,4\n163#1:689,4\n185#1:693,4\n209#1:697,4\n236#1:701,4\n337#1:735,4\n375#1:739,4\n457#1:743,4\n461#1:747,4\n466#1:756,4\n476#1:765,4\n480#1:769,4\n485#1:778,4\n530#1:787,4\n547#1:796,4\n567#1:877,4\n581#1:911,4\n598#1:915,4\n284#1:705\n284#1:719\n284#1:725,3\n284#1:734\n284#1:706,6\n284#1:713,3\n284#1:717,2\n284#1:728,6\n562#1:805,3\n562#1:808,6\n562#1:815,3\n562#1:819,9\n562#1:828\n565#1:853,3\n565#1:856,6\n565#1:863,3\n565#1:867,9\n565#1:876\n284#1:712\n284#1:716\n562#1:814\n562#1:818\n564#1:838\n564#1:842\n565#1:862\n565#1:866\n569#1:892\n569#1:896\n285#1:720,5\n462#1:751,5\n471#1:760,5\n481#1:773,5\n490#1:782,5\n543#1:791,5\n556#1:800,5\n570#1:899,5\n564#1:829,3\n564#1:832,6\n564#1:839,3\n564#1:843,9\n564#1:852\n569#1:881,4\n569#1:885,7\n569#1:893,3\n569#1:897,2\n569#1:904,6\n569#1:910\n*E\n"})
public abstract class i {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f11475p = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b0 f11476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f11477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<List<t1.b>> f11478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.collection.b2 f11479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.collection.x1 f11480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<l> f11481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f11482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11488m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f11489n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11490o;

    public i(@qd.l b0 b0Var, boolean z10) {
        this.f11476a = b0Var;
        this.f11477b = z10;
        this.f11478c = androidx.collection.r0.j();
        this.f11479d = androidx.collection.t0.k();
        this.f11480e = androidx.collection.i0.j();
        this.f11481f = androidx.collection.r0.j();
        this.f11483h = -1;
        this.f11485j = Integer.MAX_VALUE;
        this.f11486k = Integer.MIN_VALUE;
    }

    private final void C(k kVar, boolean z10) {
        if (kVar.b()) {
            int iF = kVar.f();
            b0 b0Var = this.f11476a;
            androidx.compose.ui.unit.e eVarA = kVar.a();
            z(kVar, kVar.h(), kVar.l(), eVarA != null ? b0Var.b(eVarA, iF) : 0, kVar.n(), kVar.m(), 0.0f, z10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void D(int i10, int i11) {
        char c10;
        long j10;
        long j11;
        long j12;
        int i12;
        int i13;
        char c11;
        long j13;
        this.f11479d.K();
        androidx.collection.a2<List<t1.b>> a2Var = this.f11478c;
        int[] iArr = a2Var.f6156b;
        long[] jArr = a2Var.f6155a;
        int length = jArr.length - 2;
        char c12 = 7;
        long j14 = -9187201950435737472L;
        if (length >= 0) {
            int i14 = 0;
            j11 = 128;
            while (true) {
                long j15 = jArr[i14];
                j12 = 255;
                if ((((~j15) << c12) & j15 & j14) != j14) {
                    int i15 = 8 - ((~(i14 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j15 & 255) < 128) {
                            c11 = c12;
                            int i17 = iArr[(i14 << 3) + i16];
                            if (i10 <= i17 && i17 <= i11) {
                                j13 = j14;
                                this.f11479d.G(i17);
                            }
                            j15 >>= 8;
                            i16++;
                            c12 = c11;
                            j14 = j13;
                        } else {
                            c11 = c12;
                        }
                        j13 = j14;
                        j15 >>= 8;
                        i16++;
                        c12 = c11;
                        j14 = j13;
                    }
                    c10 = c12;
                    j10 = j14;
                    if (i15 != 8) {
                        break;
                    }
                } else {
                    c10 = c12;
                    j10 = j14;
                }
                if (i14 == length) {
                    break;
                }
                i14++;
                c12 = c10;
                j14 = j10;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
        }
        androidx.collection.x1 x1Var = this.f11480e;
        int[] iArr2 = x1Var.f5993b;
        long[] jArr2 = x1Var.f5992a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i18 = 0;
            while (true) {
                long j16 = jArr2[i18];
                if ((((~j16) << c10) & j16 & j10) != j10) {
                    int i19 = 8 - ((~(i18 - length2)) >>> 31);
                    for (int i20 = 0; i20 < i19; i20++) {
                        if ((j16 & j12) < j11 && i10 <= (i13 = iArr2[(i18 << 3) + i20]) && i13 <= i11) {
                            this.f11479d.G(i13);
                        }
                        j16 >>= 8;
                    }
                    if (i19 != 8) {
                        break;
                    } else if (i18 == length2) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
        }
        androidx.collection.a2<l> a2Var2 = this.f11481f;
        int[] iArr3 = a2Var2.f6156b;
        long[] jArr3 = a2Var2.f6155a;
        int length3 = jArr3.length - 2;
        if (length3 >= 0) {
            int i21 = 0;
            while (true) {
                long j17 = jArr3[i21];
                if ((((~j17) << c10) & j17 & j10) != j10) {
                    int i22 = 8 - ((~(i21 - length3)) >>> 31);
                    for (int i23 = 0; i23 < i22; i23++) {
                        if ((j17 & j12) < j11 && i10 <= (i12 = iArr3[(i21 << 3) + i23]) && i12 <= i11) {
                            this.f11479d.G(i12);
                        }
                        j17 >>= 8;
                    }
                    if (i22 != 8) {
                        break;
                    } else if (i21 == length3) {
                        break;
                    } else {
                        i21++;
                    }
                }
            }
        }
        androidx.collection.b2 b2Var = this.f11479d;
        int[] iArr4 = b2Var.f6188b;
        long[] jArr4 = b2Var.f6187a;
        int length4 = jArr4.length - 2;
        if (length4 < 0) {
            return;
        }
        int i24 = 0;
        while (true) {
            long j18 = jArr4[i24];
            if ((((~j18) << c10) & j18 & j10) != j10) {
                int i25 = 8 - ((~(i24 - length4)) >>> 31);
                for (int i26 = 0; i26 < i25; i26++) {
                    if ((j18 & j12) < j11) {
                        int i27 = iArr4[(i24 << 3) + i26];
                        List list = (List) this.f11478c.e0(i27);
                        if (list != null) {
                            int size = list.size();
                            for (int i28 = 0; i28 < size; i28++) {
                                ((t1.b) list.get(i28)).cancel();
                            }
                        }
                        this.f11480e.f0(i27);
                        this.f11481f.e0(i27);
                    }
                    j18 >>= 8;
                }
                if (i25 != 8) {
                    return;
                }
            }
            if (i24 == length4) {
                return;
            } else {
                i24++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void F(final k kVar) {
        int i10;
        if (Math.signum(this.f11482g) <= 0.0f) {
            i10 = this.f11488m > 0 ? this.f11486k + 1 : -1;
        } else if (Math.signum(this.f11482g) > 0.0f && this.f11487l > 0) {
            i10 = this.f11485j - 1;
        }
        if (i10 <= 0 || kVar.k(i10) == -1 || kVar.k(i10) >= this.f11490o) {
            return;
        }
        this.f11478c.j0(i10, kVar.c(i10, new Function2() { // from class: androidx.compose.foundation.lazy.layout.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return i.i(this.f11470a, kVar, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }));
    }

    private static final Unit G(i iVar, k kVar, int i10, int i11) {
        iVar.x(kVar, i10, i11);
        return Unit.f107790a;
    }

    private final void H() {
        androidx.compose.ui.util.b.b("prefetchWindowStartExtraSpace", this.f11487l);
        androidx.compose.ui.util.b.b("prefetchWindowEndExtraSpace", this.f11488m);
        androidx.compose.ui.util.b.b("prefetchWindowStartIndex", this.f11485j);
        androidx.compose.ui.util.b.b("prefetchWindowEndIndex", this.f11486k);
    }

    private final l I(int i10, int i11, Object obj) {
        l lVar = (l) this.f11481f.n(i10);
        if (lVar == null) {
            return new l(obj, i11);
        }
        lVar.d(i11);
        lVar.c(obj);
        return lVar;
    }

    public static Unit h(i iVar, k kVar, int i10, int i11) {
        iVar.x(kVar, i10, i11);
        return Unit.f107790a;
    }

    public static Unit i(i iVar, k kVar, int i10, int i11) {
        iVar.x(kVar, i10, i11);
        return Unit.f107790a;
    }

    public static Unit j(i iVar, k kVar, int i10, int i11) {
        iVar.x(kVar, i10, i11);
        return Unit.f107790a;
    }

    private final void k(int i10, int i11) {
        if (androidx.compose.foundation.k2.f9696h) {
            this.f11481f.j0(i10, I(i10, i11, l.f11550c));
        } else {
            this.f11480e.k0(i10, i11);
        }
        if (i10 > this.f11486k) {
            this.f11486k = i10;
            this.f11488m -= i11;
        } else if (i10 < this.f11485j) {
            this.f11485j = i10;
            this.f11487l -= i11;
        }
    }

    private final void l(int i10, Object obj, int i11) {
        if (this.f11481f.e(i10)) {
            Object objN = this.f11481f.n(i10);
            Intrinsics.m(objN);
            int iB = ((l) objN).b();
            Object objN2 = this.f11481f.n(i10);
            Intrinsics.m(objN2);
            Object objA = ((l) objN2).a();
            if (iB != i11 || !Intrinsics.g(objA, obj)) {
                this.f11489n = true;
            }
        }
        this.f11481f.j0(i10, I(i10, i11, obj));
        this.f11485j = Math.min(this.f11485j, i10);
        this.f11486k = Math.max(this.f11486k, i10);
        List list = (List) this.f11478c.e0(i10);
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                ((t1.b) list.get(i12)).cancel();
            }
        }
    }

    private final void m(int i10, int i11) {
        if (this.f11480e.e(i10) && this.f11480e.n(i10) != i11) {
            this.f11489n = true;
        }
        this.f11480e.k0(i10, i11);
        this.f11485j = Math.min(this.f11485j, i10);
        this.f11486k = Math.max(this.f11486k, i10);
        List list = (List) this.f11478c.e0(i10);
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                ((t1.b) list.get(i12)).cancel();
            }
        }
    }

    private final void n(k kVar, float f10) {
        if (kVar.b()) {
            int iF = kVar.f();
            b0 b0Var = this.f11476a;
            androidx.compose.ui.unit.e eVarA = kVar.a();
            int iA = eVarA != null ? b0Var.a(eVarA, iF) : 0;
            this.f11490o = kVar.d();
            y(kVar.h(), kVar.l(), kVar.n(), kVar.m(), iA, f10, kVar.d());
        }
    }

    private final void o(k kVar, float f10) {
        if (kVar.b()) {
            int iF = kVar.f();
            b0 b0Var = this.f11476a;
            androidx.compose.ui.unit.e eVarA = kVar.a();
            int iB = eVarA != null ? b0Var.b(eVarA, iF) : 0;
            z(kVar, kVar.h(), kVar.l(), iB, kVar.n(), kVar.m(), f10, f10 <= 0.0f);
        }
    }

    private final int p(final k kVar, int i10, boolean z10) {
        List list;
        List list2;
        List list3;
        List list4;
        int i11 = 0;
        if (!androidx.compose.foundation.k2.f9696h) {
            if (this.f11480e.e(i10)) {
                return this.f11480e.n(i10);
            }
            if (this.f11478c.e(i10)) {
                if (!z10 || (list2 = (List) this.f11478c.n(i10)) == null) {
                    return -1;
                }
                int size = list2.size();
                while (i11 < size) {
                    ((t1.b) list2.get(i11)).c();
                    i11++;
                }
                return -1;
            }
            this.f11478c.j0(i10, kVar.c(i10, new Function2() { // from class: androidx.compose.foundation.lazy.layout.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i.h(this.f11465a, kVar, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            }));
            if (!z10 || (list = (List) this.f11478c.n(i10)) == null) {
                return -1;
            }
            int size2 = list.size();
            while (i11 < size2) {
                ((t1.b) list.get(i11)).c();
                i11++;
            }
            return -1;
        }
        if (this.f11481f.e(i10)) {
            Object objN = this.f11481f.n(i10);
            Intrinsics.m(objN);
            return ((l) objN).b();
        }
        if (this.f11478c.e(i10)) {
            if (!z10 || (list4 = (List) this.f11478c.n(i10)) == null) {
                return -1;
            }
            int size3 = list4.size();
            while (i11 < size3) {
                ((t1.b) list4.get(i11)).c();
                i11++;
            }
            return -1;
        }
        this.f11478c.j0(i10, kVar.c(i10, new Function2() { // from class: androidx.compose.foundation.lazy.layout.f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return i.j(this.f11417a, kVar, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }));
        if (!z10 || (list3 = (List) this.f11478c.n(i10)) == null) {
            return -1;
        }
        int size4 = list3.size();
        while (i11 < size4) {
            ((t1.b) list3.get(i11)).c();
            i11++;
        }
        return -1;
    }

    private static final Unit q(i iVar, k kVar, int i10, int i11) {
        iVar.x(kVar, i10, i11);
        return Unit.f107790a;
    }

    private static final Unit r(i iVar, k kVar, int i10, int i11) {
        iVar.x(kVar, i10, i11);
        return Unit.f107790a;
    }

    private final void v(k kVar) {
        this.f11489n = true;
        if (kVar.b()) {
            int i10 = this.f11485j;
            if (i10 < 0) {
                i10 = 0;
            }
            this.f11485j = i10;
            int iG = kVar.g();
            if (iG != -1) {
                int i11 = this.f11486k;
                if (i11 <= iG) {
                    iG = i11;
                }
                this.f11486k = iG;
            }
            if (this.f11482g <= 0.0f) {
                D(kVar.l(), this.f11490o - 1);
            } else {
                D(0, kVar.h());
            }
        }
    }

    private final void w(k kVar) {
        this.f11489n = true;
        int i10 = this.f11485j;
        if (i10 < 0) {
            i10 = 0;
        }
        this.f11485j = i10;
        int iG = kVar.g();
        if (iG != -1) {
            int i11 = this.f11486k;
            if (i11 <= iG) {
                iG = i11;
            }
            this.f11486k = iG;
        }
        D(this.f11486k, this.f11490o - 1);
    }

    private final void x(k kVar, int i10, int i11) {
        k(i10, i11);
        F(kVar);
        H();
    }

    private final void y(int i10, int i11, int i12, int i13, int i14, float f10, int i15) {
        int i16;
        int iN;
        int i17;
        int iN2;
        if (f10 <= 0.0f) {
            this.f11487l = i14 - i13;
            this.f11485j = i10;
            while (this.f11487l > 0 && (i17 = this.f11485j) > 0) {
                if (!androidx.compose.foundation.k2.f9696h) {
                    if (!this.f11480e.e(i17 - 1)) {
                        break;
                    }
                    iN2 = this.f11480e.n(this.f11485j - 1);
                    this.f11485j--;
                    this.f11487l -= iN2;
                } else {
                    if (!this.f11481f.e(i17 - 1)) {
                        break;
                    }
                    Object objN = this.f11481f.n(this.f11485j - 1);
                    Intrinsics.m(objN);
                    iN2 = ((l) objN).b();
                    this.f11485j--;
                    this.f11487l -= iN2;
                }
            }
            D(0, this.f11485j - 1);
            return;
        }
        this.f11488m = i14 - i12;
        this.f11486k = i11;
        while (this.f11488m > 0 && (i16 = this.f11486k) < i15 - 1) {
            if (!androidx.compose.foundation.k2.f9696h) {
                if (!this.f11480e.e(i16 + 1)) {
                    break;
                }
                iN = this.f11480e.n(this.f11486k + 1);
                this.f11486k++;
                this.f11488m -= iN;
            } else {
                if (!this.f11481f.e(i16 + 1)) {
                    break;
                }
                Object objN2 = this.f11481f.n(this.f11486k + 1);
                Intrinsics.m(objN2);
                iN = ((l) objN2).b();
                this.f11486k++;
                this.f11488m -= iN;
            }
        }
        D(this.f11486k + 1, i15 - 1);
    }

    private final void z(k kVar, int i10, int i11, int i12, int i13, int i14, float f10, boolean z10) {
        int i15;
        boolean z11 = Math.signum(f10) == Math.signum(this.f11482g);
        if (!z10) {
            if (!z11 || this.f11489n) {
                this.f11487l = i12 - i14;
                this.f11485j = i10;
            } else {
                int iL0 = MathKt.L0(Math.abs(f10)) + this.f11487l;
                int i16 = i12 - i14;
                if (iL0 > i16) {
                    iL0 = i16;
                }
                this.f11487l = iL0;
            }
            while (this.f11487l > 0 && (i15 = this.f11485j) > 0) {
                int iP = p(kVar, this.f11485j - 1, i15 + (-1) == i10 + (-1) && (!androidx.compose.foundation.k2.f9696h || (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1)) != 0) && Math.abs(f10) >= ((float) i14));
                if (iP == -1) {
                    return;
                }
                this.f11485j--;
                this.f11487l -= iP;
            }
            return;
        }
        if (!z11 || this.f11489n) {
            this.f11488m = i12 - i13;
            this.f11486k = i11;
        } else {
            int iL02 = MathKt.L0(Math.abs(f10)) + this.f11488m;
            int i17 = i12 - i13;
            if (iL02 > i17) {
                iL02 = i17;
            }
            this.f11488m = iL02;
        }
        while (this.f11488m > 0 && kVar.k(this.f11486k) != -1 && kVar.k(this.f11486k) < this.f11490o - 1) {
            int iP2 = p(kVar, this.f11486k + 1, this.f11486k + 1 == i11 + 1 && (!androidx.compose.foundation.k2.f9696h || (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1)) != 0) && Math.abs(f10) >= ((float) i13));
            if (iP2 == -1) {
                return;
            }
            this.f11486k++;
            this.f11488m -= iP2;
        }
    }

    public final void A(@qd.l k kVar, float f10) {
        H();
        n(kVar, f10);
        o(kVar, f10);
        this.f11482g = f10;
        H();
    }

    public final void B(@qd.l k kVar) {
        if (!this.f11484i && this.f11477b) {
            b0 b0Var = this.f11476a;
            androidx.compose.ui.unit.e eVarA = kVar.a();
            if ((eVarA != null ? b0Var.b(eVarA, kVar.f()) : 0) != 0) {
                this.f11489n = true;
            }
            this.f11484i = true;
        }
        int i10 = this.f11483h;
        if (i10 != -1 && i10 != kVar.d()) {
            if (androidx.compose.foundation.k2.f9696h) {
                v(kVar);
            } else {
                w(kVar);
            }
        }
        this.f11490o = kVar.d();
        if (kVar.b()) {
            int iJ = kVar.j();
            for (int i11 = 0; i11 < iJ; i11++) {
                int i12 = kVar.i(i11);
                Object objO = kVar.o(i11);
                int iE = kVar.e(i11);
                if (androidx.compose.foundation.k2.f9696h) {
                    if (i12 != -1) {
                        l(i12, objO, iE);
                    }
                } else if (i12 != -1) {
                    m(i12, iE);
                }
            }
            if (this.f11489n) {
                C(kVar, this.f11482g <= 0.0f);
                this.f11489n = false;
            }
        } else {
            E();
        }
        this.f11483h = kVar.d();
    }

    public final void E() {
        this.f11485j = Integer.MAX_VALUE;
        this.f11486k = Integer.MIN_VALUE;
        this.f11487l = 0;
        this.f11488m = 0;
        this.f11489n = false;
        this.f11480e.P();
        this.f11481f.P();
        androidx.collection.a2<List<t1.b>> a2Var = this.f11478c;
        long[] jArr = a2Var.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        int i14 = a2Var.f6156b[i13];
                        List list = (List) a2Var.f6157c[i13];
                        int size = list.size();
                        for (int i15 = 0; i15 < size; i15++) {
                            ((t1.b) list.get(i15)).cancel();
                        }
                        a2Var.h0(i13);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final int s() {
        return this.f11486k;
    }

    public final int t() {
        return this.f11485j;
    }

    public final boolean u() {
        return (this.f11485j == Integer.MAX_VALUE || this.f11486k == Integer.MIN_VALUE) ? false : true;
    }

    public /* synthetic */ i(b0 b0Var, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(b0Var, (i10 & 2) != 0 ? true : z10);
    }
}