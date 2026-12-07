package androidx.compose.foundation.layout;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Arrangement.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b8\bÇ\u0002\u0018\u00002\u00020\u0001:\u0006;B\u001bO<\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u000b\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0082\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0005H\u0000¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0005H\u0000¢\u0006\u0004\b%\u0010&J/\u0010'\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0005H\u0000¢\u0006\u0004\b'\u0010$J/\u0010(\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0005H\u0000¢\u0006\u0004\b(\u0010$J/\u0010)\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0005H\u0000¢\u0006\u0004\b)\u0010$J/\u0010*\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0005H\u0000¢\u0006\u0004\b*\u0010$R \u00100\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b/\u0010\u0003\u001a\u0004\b-\u0010.R \u00104\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010,\u0012\u0004\b3\u0010\u0003\u001a\u0004\b2\u0010.R \u0010:\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00106\u0012\u0004\b9\u0010\u0003\u001a\u0004\b7\u00108R \u0010>\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u00106\u0012\u0004\b=\u0010\u0003\u001a\u0004\b<\u00108R \u0010C\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010?\u0012\u0004\bB\u0010\u0003\u001a\u0004\b@\u0010AR \u0010F\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010?\u0012\u0004\bE\u0010\u0003\u001a\u0004\bD\u0010AR \u0010J\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010?\u0012\u0004\bI\u0010\u0003\u001a\u0004\bH\u0010AR \u0010N\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bK\u0010?\u0012\u0004\bM\u0010\u0003\u001a\u0004\bL\u0010A¨\u0006P"}, d2 = {"Landroidx/compose/foundation/layout/t;", "", "<init>", "()V", "", "", "reversed", "Lkotlin/Function2;", "", "", "action", "j", "([IZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/unit/i;", "space", "Landroidx/compose/foundation/layout/t$f;", "G", "(F)Landroidx/compose/foundation/layout/t$f;", "Landroidx/compose/ui/e$b;", "alignment", "Landroidx/compose/foundation/layout/t$e;", "H", "(FLandroidx/compose/ui/e$b;)Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/foundation/layout/t$n;", "I", "(FLandroidx/compose/ui/e$c;)Landroidx/compose/foundation/layout/t$n;", "f", "(Landroidx/compose/ui/e$b;)Landroidx/compose/foundation/layout/t$e;", "g", "(Landroidx/compose/ui/e$c;)Landroidx/compose/foundation/layout/t$n;", "totalSize", "size", "outPosition", "reverseInput", "C", "(I[I[IZ)V", "B", "([I[IZ)V", "A", "F", "E", "D", "b", "Landroidx/compose/foundation/layout/t$e;", "w", "()Landroidx/compose/foundation/layout/t$e;", "x", "Start", "c", "o", "p", "End", "d", "Landroidx/compose/foundation/layout/t$n;", "y", "()Landroidx/compose/foundation/layout/t$n;", "z", "Top", "e", "k", "l", "Bottom", "Landroidx/compose/foundation/layout/t$f;", "m", "()Landroidx/compose/foundation/layout/t$f;", "n", "Center", "u", "v", "SpaceEvenly", "h", "s", "t", "SpaceBetween", "i", "q", "r", "SpaceAround", "a", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,733:1\n724#1,2:739\n727#1,5:744\n724#1,2:749\n727#1,5:754\n724#1,2:762\n727#1,5:768\n724#1,2:776\n727#1,5:782\n724#1,2:790\n727#1,5:796\n724#1,2:804\n727#1,5:810\n118#2:734\n118#2:735\n12925#3,3:736\n13567#3,3:741\n13567#3,3:751\n12925#3,3:759\n13567#3,2:764\n13569#3:767\n12925#3,3:773\n13567#3,2:778\n13569#3:781\n12925#3,3:787\n13567#3,2:792\n13569#3:795\n12925#3,3:801\n13567#3,2:806\n13569#3:809\n13567#3,3:815\n27#4:766\n27#4:780\n27#4:794\n27#4:808\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement\n*L\n636#1:739,2\n636#1:744,5\n644#1:749,2\n644#1:754,5\n658#1:762,2\n658#1:768,5\n673#1:776,2\n673#1:782,5\n697#1:790,2\n697#1:796,5\n717#1:804,2\n717#1:810,5\n339#1:734\n351#1:735\n634#1:736,3\n636#1:741,3\n644#1:751,3\n656#1:759,3\n658#1:764,2\n658#1:767\n670#1:773,3\n673#1:778,2\n673#1:781\n687#1:787,3\n697#1:792,2\n697#1:795\n709#1:801,3\n717#1:806,2\n717#1:809\n725#1:815,3\n659#1:766\n674#1:780\n698#1:794\n718#1:808\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final t f10416a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final e f10417b = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final e f10418c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final n f10419d = new m();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final n f10420e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final f f10421f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final f f10422g = new i();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final f f10423h = new h();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final f f10424i = new g();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f10425j = 0;

    /* JADX INFO: compiled from: Arrangement.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0019\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017R \u0010\u001d\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001b\u0010\u0017R \u0010 \u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0015\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001e\u0010\u0017R \u0010$\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u0015\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\"\u0010\u0017R \u0010'\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u0012\u0004\b&\u0010\u0003\u001a\u0004\b%\u0010\u0017R \u0010*\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u0012\u0004\b)\u0010\u0003\u001a\u0004\b(\u0010\u0017¨\u0006+"}, d2 = {"Landroidx/compose/foundation/layout/t$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "space", "Landroidx/compose/foundation/layout/t$f;", "r", "(F)Landroidx/compose/foundation/layout/t$f;", "Landroidx/compose/ui/e$b;", "alignment", "Landroidx/compose/foundation/layout/t$e;", "s", "(FLandroidx/compose/ui/e$b;)Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/foundation/layout/t$n;", "t", "(FLandroidx/compose/ui/e$c;)Landroidx/compose/foundation/layout/t$n;", "d", "(Landroidx/compose/ui/e$b;)Landroidx/compose/foundation/layout/t$e;", "b", "Landroidx/compose/foundation/layout/t$e;", "h", "()Landroidx/compose/foundation/layout/t$e;", "i", "Left", "c", "f", "g", "Center", "j", "k", "Right", "e", "n", "o", "SpaceBetween", "p", "q", "SpaceEvenly", "l", "m", "SpaceAround", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Absolute\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,733:1\n118#2:734\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Absolute\n*L\n554#1:734\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f10426a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final e f10427b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final e f10428c = new C0075a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final e f10429d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final e f10430e = new e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private static final e f10431f = new f();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private static final e f10432g = new d();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f10433h = 0;

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Arrangement.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/t$a$a", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0075a implements e {
            C0075a() {
            }

            @Override // androidx.compose.foundation.layout.t.e
            public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
                t.f10416a.A(i10, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Center";
            }
        }

        /* JADX INFO: compiled from: Arrangement.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/t$a$b", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b implements e {
            b() {
            }

            @Override // androidx.compose.foundation.layout.t.e
            public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
                t.f10416a.B(iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Left";
            }
        }

        /* JADX INFO: compiled from: Arrangement.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/t$a$c", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c implements e {
            c() {
            }

            @Override // androidx.compose.foundation.layout.t.e
            public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
                t.f10416a.C(i10, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Right";
            }
        }

        /* JADX INFO: compiled from: Arrangement.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/t$a$d", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class d implements e {
            d() {
            }

            @Override // androidx.compose.foundation.layout.t.e
            public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
                t.f10416a.D(i10, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceAround";
            }
        }

        /* JADX INFO: compiled from: Arrangement.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/t$a$e", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class e implements e {
            e() {
            }

            @Override // androidx.compose.foundation.layout.t.e
            public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
                t.f10416a.E(i10, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceBetween";
            }
        }

        /* JADX INFO: compiled from: Arrangement.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/t$a$f", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class f implements e {
            f() {
            }

            @Override // androidx.compose.foundation.layout.t.e
            public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
                t.f10416a.F(i10, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceEvenly";
            }
        }

        private a() {
        }

        public static int a(e.b bVar, int i10, androidx.compose.ui.unit.x xVar) {
            return bVar.a(0, i10, xVar);
        }

        public static int b(e.c cVar, int i10, androidx.compose.ui.unit.x xVar) {
            return cVar.a(0, i10);
        }

        public static int c(e.b bVar, int i10, androidx.compose.ui.unit.x xVar) {
            return bVar.a(0, i10, xVar);
        }

        private static final int e(e.b bVar, int i10, androidx.compose.ui.unit.x xVar) {
            return bVar.a(0, i10, xVar);
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void g() {
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void i() {
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void k() {
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void m() {
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void o() {
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void q() {
        }

        private static final int u(e.b bVar, int i10, androidx.compose.ui.unit.x xVar) {
            return bVar.a(0, i10, xVar);
        }

        private static final int v(e.c cVar, int i10, androidx.compose.ui.unit.x xVar) {
            return cVar.a(0, i10);
        }

        @androidx.compose.runtime.a9
        @qd.l
        public final e d(@qd.l final e.b bVar) {
            return new j(0, false, new k() { // from class: androidx.compose.foundation.layout.r
                @Override // androidx.compose.foundation.layout.t.k
                public final int a(int i10, androidx.compose.ui.unit.x xVar) {
                    return bVar.a(0, i10, xVar);
                }
            }, null);
        }

        @qd.l
        public final e f() {
            return f10428c;
        }

        @qd.l
        public final e h() {
            return f10427b;
        }

        @qd.l
        public final e j() {
            return f10429d;
        }

        @qd.l
        public final e l() {
            return f10432g;
        }

        @qd.l
        public final e n() {
            return f10430e;
        }

        @qd.l
        public final e p() {
            return f10431f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @androidx.compose.runtime.a9
        @qd.l
        public final f r(float f10) {
            return new j(f10, false, null, 0 == true ? 1 : 0);
        }

        @androidx.compose.runtime.a9
        @qd.l
        public final e s(float f10, @qd.l final e.b bVar) {
            return new j(f10, false, new k() { // from class: androidx.compose.foundation.layout.s
                @Override // androidx.compose.foundation.layout.t.k
                public final int a(int i10, androidx.compose.ui.unit.x xVar) {
                    return bVar.a(0, i10, xVar);
                }
            }, null);
        }

        @androidx.compose.runtime.a9
        @qd.l
        public final n t(float f10, @qd.l final e.c cVar) {
            return new j(f10, false, new k() { // from class: androidx.compose.foundation.layout.q
                @Override // androidx.compose.foundation.layout.t.k
                public final int a(int i10, androidx.compose.ui.unit.x xVar) {
                    return cVar.a(0, i10);
                }
            }, null);
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/foundation/layout/t$b", "Landroidx/compose/foundation/layout/t$n;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "outPositions", "", "f", "(Landroidx/compose/ui/unit/e;I[I[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements n {
        b() {
        }

        @Override // androidx.compose.foundation.layout.t.n
        public void f(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, int[] iArr2) {
            t.f10416a.C(i10, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Bottom";
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"androidx/compose/foundation/layout/t$c", "Landroidx/compose/foundation/layout/t$f;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "f", "(Landroidx/compose/ui/unit/e;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/i;", "a", "F", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Center$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,733:1\n118#2:734\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Center$1\n*L\n182#1:734\n*E\n"})
    public static final class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f10434a = 0;

        c() {
        }

        @Override // androidx.compose.foundation.layout.t.f, androidx.compose.foundation.layout.t.e, androidx.compose.foundation.layout.t.n
        public float a() {
            return this.f10434a;
        }

        @Override // androidx.compose.foundation.layout.t.e
        public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
            if (xVar == androidx.compose.ui.unit.x.Ltr) {
                t.f10416a.A(i10, iArr, iArr2, false);
            } else {
                t.f10416a.A(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.t.n
        public void f(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, int[] iArr2) {
            t.f10416a.A(i10, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Center";
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/t$d", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements e {
        d() {
        }

        @Override // androidx.compose.foundation.layout.t.e
        public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
            if (xVar == androidx.compose.ui.unit.x.Ltr) {
                t.f10416a.C(i10, iArr, iArr2, false);
            } else {
                t.f10416a.B(iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#End";
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @androidx.compose.runtime.a9
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/t$e;", "", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "Landroidx/compose/ui/unit/i;", "a", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Horizontal\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,733:1\n118#2:734\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Horizontal\n*L\n50#1:734\n*E\n"})
    public interface e {

        /* JADX INFO: compiled from: Arrangement.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            @Deprecated
            public static float a(@qd.l e eVar) {
                eVar.getClass();
                return 0;
            }
        }

        static float b(e eVar) {
            eVar.getClass();
            return 0;
        }

        default float a() {
            return 0;
        }

        void c(@qd.l androidx.compose.ui.unit.e eVar, int i10, @qd.l int[] iArr, @qd.l androidx.compose.ui.unit.x xVar, @qd.l int[] iArr2);
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @androidx.compose.runtime.a9
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u00012\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/t$f;", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/foundation/layout/t$n;", "Landroidx/compose/ui/unit/i;", "a", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,733:1\n118#2:734\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical\n*L\n101#1:734\n*E\n"})
    public interface f extends e, n {

        /* JADX INFO: compiled from: Arrangement.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            @Deprecated
            public static float a(@qd.l f fVar) {
                fVar.getClass();
                return 0;
            }
        }

        static float d(f fVar) {
            fVar.getClass();
            return 0;
        }

        @Override // androidx.compose.foundation.layout.t.e, androidx.compose.foundation.layout.t.n
        default float a() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"androidx/compose/foundation/layout/t$g", "Landroidx/compose/foundation/layout/t$f;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "f", "(Landroidx/compose/ui/unit/e;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/i;", "a", "F", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceAround$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,733:1\n118#2:734\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceAround$1\n*L\n265#1:734\n*E\n"})
    public static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f10435a = 0;

        g() {
        }

        @Override // androidx.compose.foundation.layout.t.f, androidx.compose.foundation.layout.t.e, androidx.compose.foundation.layout.t.n
        public float a() {
            return this.f10435a;
        }

        @Override // androidx.compose.foundation.layout.t.e
        public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
            if (xVar == androidx.compose.ui.unit.x.Ltr) {
                t.f10416a.D(i10, iArr, iArr2, false);
            } else {
                t.f10416a.D(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.t.n
        public void f(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, int[] iArr2) {
            t.f10416a.D(i10, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#SpaceAround";
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"androidx/compose/foundation/layout/t$h", "Landroidx/compose/foundation/layout/t$f;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "f", "(Landroidx/compose/ui/unit/e;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/i;", "a", "F", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceBetween$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,733:1\n118#2:734\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceBetween$1\n*L\n237#1:734\n*E\n"})
    public static final class h implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f10436a = 0;

        h() {
        }

        @Override // androidx.compose.foundation.layout.t.f, androidx.compose.foundation.layout.t.e, androidx.compose.foundation.layout.t.n
        public float a() {
            return this.f10436a;
        }

        @Override // androidx.compose.foundation.layout.t.e
        public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
            if (xVar == androidx.compose.ui.unit.x.Ltr) {
                t.f10416a.E(i10, iArr, iArr2, false);
            } else {
                t.f10416a.E(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.t.n
        public void f(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, int[] iArr2) {
            t.f10416a.E(i10, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#SpaceBetween";
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"androidx/compose/foundation/layout/t$i", "Landroidx/compose/foundation/layout/t$f;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "f", "(Landroidx/compose/ui/unit/e;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/i;", "a", "F", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceEvenly$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,733:1\n118#2:734\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceEvenly$1\n*L\n210#1:734\n*E\n"})
    public static final class i implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f10437a = 0;

        i() {
        }

        @Override // androidx.compose.foundation.layout.t.f, androidx.compose.foundation.layout.t.e, androidx.compose.foundation.layout.t.n
        public float a() {
            return this.f10437a;
        }

        @Override // androidx.compose.foundation.layout.t.e
        public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
            if (xVar == androidx.compose.ui.unit.x.Ltr) {
                t.f10416a.F(i10, iArr, iArr2, false);
            } else {
                t.f10416a.F(i10, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.t.n
        public void f(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, int[] iArr2) {
            t.f10416a.F(i10, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#SpaceEvenly";
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0013\u001a\u00020\u0012*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\u00020\u0012*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ0\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\b/\u0010\u001fR\u001a\u00101\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b(\u0010\u001b¨\u00062"}, d2 = {"Landroidx/compose/foundation/layout/t$j;", "Landroidx/compose/foundation/layout/t$f;", "Landroidx/compose/ui/unit/i;", "space", "", "rtlMirror", "Landroidx/compose/foundation/layout/t$k;", "alignment", "<init>", "(FZLandroidx/compose/foundation/layout/t$k;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "f", "(Landroidx/compose/ui/unit/e;I[I[I)V", "", "toString", "()Ljava/lang/String;", "g", "()F", "h", "()Z", "i", "()Landroidx/compose/foundation/layout/t$k;", "j", "(FZLandroidx/compose/foundation/layout/t$k;)Landroidx/compose/foundation/layout/t$j;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "F", "n", "b", "Z", "m", "Landroidx/compose/foundation/layout/t$k;", "l", "d", "spacing", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpacedAligned\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,733:1\n13567#2,3:734\n13567#2,3:737\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpacedAligned\n*L\n589#1:734,3\n597#1:737,3\n*E\n"})
    public static final class j implements f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f10438e = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f10439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f10440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final k f10441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f10442d;

        public /* synthetic */ j(float f10, boolean z10, k kVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, z10, kVar);
        }

        public static j k(j jVar, float f10, boolean z10, k kVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = jVar.f10439a;
            }
            if ((i10 & 2) != 0) {
                z10 = jVar.f10440b;
            }
            if ((i10 & 4) != 0) {
                kVar = jVar.f10441c;
            }
            jVar.getClass();
            return new j(f10, z10, kVar);
        }

        @Override // androidx.compose.foundation.layout.t.f, androidx.compose.foundation.layout.t.e, androidx.compose.foundation.layout.t.n
        public float a() {
            return this.f10442d;
        }

        @Override // androidx.compose.foundation.layout.t.e
        public void c(@qd.l androidx.compose.ui.unit.e eVar, int i10, @qd.l int[] iArr, @qd.l androidx.compose.ui.unit.x xVar, @qd.l int[] iArr2) {
            int i11;
            if (iArr.length == 0) {
                return;
            }
            int iF8 = eVar.f8(this.f10439a);
            boolean z10 = this.f10440b && xVar == androidx.compose.ui.unit.x.Rtl;
            if (z10) {
                int length = iArr.length;
                int i12 = 0;
                int iMin = 0;
                int i13 = 0;
                while (i12 < length) {
                    int iMax = Math.max(0, i10 - iArr[i12]);
                    iArr2[i13] = iMax;
                    iMin = Math.min(iF8, iMax);
                    i10 = iArr2[i13] - iMin;
                    i12++;
                    i13++;
                }
                i11 = i10 + iMin;
            } else {
                int length2 = iArr.length;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                while (i14 < length2) {
                    int i18 = iArr[i14];
                    int iMin2 = Math.min(i15, i10 - i18);
                    iArr2[i17] = iMin2;
                    int iMin3 = Math.min(iF8, (i10 - iMin2) - i18);
                    int i19 = iArr2[i17] + i18 + iMin3;
                    i14++;
                    i16 = iMin3;
                    i15 = i19;
                    i17++;
                }
                i11 = i10 - (i15 - i16);
            }
            k kVar = this.f10441c;
            if (kVar == null || i11 <= 0) {
                return;
            }
            int iA = kVar.a(i11, xVar);
            if (z10) {
                iA -= i11;
            }
            if (iA != 0) {
                int length3 = iArr2.length;
                for (int i20 = 0; i20 < length3; i20++) {
                    iArr2[i20] = iArr2[i20] + iA;
                }
            }
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return androidx.compose.ui.unit.i.l(this.f10439a, jVar.f10439a) && this.f10440b == jVar.f10440b && Intrinsics.g(this.f10441c, jVar.f10441c);
        }

        @Override // androidx.compose.foundation.layout.t.n
        public void f(@qd.l androidx.compose.ui.unit.e eVar, int i10, @qd.l int[] iArr, @qd.l int[] iArr2) {
            c(eVar, i10, iArr, androidx.compose.ui.unit.x.Ltr, iArr2);
        }

        public final float g() {
            return this.f10439a;
        }

        public final boolean h() {
            return this.f10440b;
        }

        public int hashCode() {
            int iA = androidx.compose.animation.y2.a(this.f10440b, Float.hashCode(this.f10439a) * 31, 31);
            k kVar = this.f10441c;
            return iA + (kVar == null ? 0 : kVar.hashCode());
        }

        @qd.m
        public final k i() {
            return this.f10441c;
        }

        @qd.l
        public final j j(float f10, boolean z10, @qd.m k kVar) {
            return new j(f10, z10, kVar);
        }

        @qd.m
        public final k l() {
            return this.f10441c;
        }

        public final boolean m() {
            return this.f10440b;
        }

        public final float n() {
            return this.f10439a;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f10440b ? "" : "Absolute");
            sb2.append("Arrangement#spacedAligned(");
            androidx.compose.foundation.j1.a(this.f10439a, sb2, ", ");
            sb2.append(this.f10441c);
            sb2.append(')');
            return sb2.toString();
        }

        private j(float f10, boolean z10, k kVar) {
            this.f10439a = f10;
            this.f10440b = z10;
            this.f10441c = kVar;
            this.f10442d = f10;
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/t$k;", "", "", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "a", "(ILandroidx/compose/ui/unit/x;)I", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface k {
        int a(int i10, @qd.l androidx.compose.ui.unit.x xVar);
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/t$l", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "outPositions", "", "c", "(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class l implements e {
        l() {
        }

        @Override // androidx.compose.foundation.layout.t.e
        public void c(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, androidx.compose.ui.unit.x xVar, int[] iArr2) {
            if (xVar == androidx.compose.ui.unit.x.Ltr) {
                t.f10416a.B(iArr, iArr2, false);
            } else {
                t.f10416a.C(i10, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#Start";
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/foundation/layout/t$m", "Landroidx/compose/foundation/layout/t$n;", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "outPositions", "", "f", "(Landroidx/compose/ui/unit/e;I[I[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class m implements n {
        m() {
        }

        @Override // androidx.compose.foundation.layout.t.n
        public void f(androidx.compose.ui.unit.e eVar, int i10, int[] iArr, int[] iArr2) {
            t.f10416a.B(iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Top";
        }
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @androidx.compose.runtime.a9
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/t$n;", "", "Landroidx/compose/ui/unit/e;", "", "totalSize", "", "sizes", "outPositions", "", "f", "(Landroidx/compose/ui/unit/e;I[I[I)V", "Landroidx/compose/ui/unit/i;", "a", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Vertical\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,733:1\n118#2:734\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Vertical\n*L\n78#1:734\n*E\n"})
    public interface n {

        /* JADX INFO: compiled from: Arrangement.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            @Deprecated
            public static float a(@qd.l n nVar) {
                nVar.getClass();
                return 0;
            }
        }

        static float e(n nVar) {
            nVar.getClass();
            return 0;
        }

        default float a() {
            return 0;
        }

        void f(@qd.l androidx.compose.ui.unit.e eVar, int i10, @qd.l int[] iArr, @qd.l int[] iArr2);
    }

    private t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int J(int i10, androidx.compose.ui.unit.x xVar) {
        return androidx.compose.ui.e.f31990a.u().a(0, i10, xVar);
    }

    private static final int K(e.b bVar, int i10, androidx.compose.ui.unit.x xVar) {
        return bVar.a(0, i10, xVar);
    }

    private static final int L(e.c cVar, int i10, androidx.compose.ui.unit.x xVar) {
        return cVar.a(0, i10);
    }

    public static int a(e.c cVar, int i10, androidx.compose.ui.unit.x xVar) {
        return cVar.a(0, i10);
    }

    public static int b(e.b bVar, int i10, androidx.compose.ui.unit.x xVar) {
        return bVar.a(0, i10, xVar);
    }

    public static int c(e.b bVar, int i10, androidx.compose.ui.unit.x xVar) {
        return bVar.a(0, i10, xVar);
    }

    public static int d(e.c cVar, int i10, androidx.compose.ui.unit.x xVar) {
        return cVar.a(0, i10);
    }

    private static final int h(e.b bVar, int i10, androidx.compose.ui.unit.x xVar) {
        return bVar.a(0, i10, xVar);
    }

    private static final int i(e.c cVar, int i10, androidx.compose.ui.unit.x xVar) {
        return cVar.a(0, i10);
    }

    private final void j(int[] iArr, boolean z10, Function2<? super Integer, ? super Integer, Unit> function2) {
        if (!z10) {
            int length = iArr.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                function2.invoke(Integer.valueOf(i11), Integer.valueOf(iArr[i10]));
                i10++;
                i11++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            } else {
                function2.invoke(Integer.valueOf(length2), Integer.valueOf(iArr[length2]));
            }
        }
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void l() {
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void n() {
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void p() {
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void r() {
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void t() {
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void v() {
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void x() {
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void z() {
    }

    public final void A(int i10, @qd.l int[] iArr, @qd.l int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float f10 = (i10 - i12) / 2;
        if (!z10) {
            int length = iArr.length;
            int i14 = 0;
            while (i11 < length) {
                int i15 = iArr[i11];
                iArr2[i14] = Math.round(f10);
                f10 += i15;
                i11++;
                i14++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i16 = iArr[length2];
            iArr2[length2] = Math.round(f10);
            f10 += i16;
        }
    }

    public final void B(@qd.l int[] iArr, @qd.l int[] iArr2, boolean z10) {
        int i10 = 0;
        if (!z10) {
            int length = iArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i10 < length) {
                int i13 = iArr[i10];
                iArr2[i11] = i12;
                i12 += i13;
                i10++;
                i11++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i14 = iArr[length2];
            iArr2[length2] = i10;
            i10 += i14;
        }
    }

    public final void C(int i10, @qd.l int[] iArr, @qd.l int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        int i14 = i10 - i12;
        if (!z10) {
            int length = iArr.length;
            int i15 = 0;
            while (i11 < length) {
                int i16 = iArr[i11];
                iArr2[i15] = i14;
                i14 += i16;
                i11++;
                i15++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i17 = iArr[length2];
            iArr2[length2] = i14;
            i14 += i17;
        }
    }

    public final void D(int i10, @qd.l int[] iArr, @qd.l int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = !(iArr.length == 0) ? (i10 - i12) / iArr.length : 0.0f;
        float f10 = length / 2;
        if (z10) {
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i14 = iArr[length2];
                iArr2[length2] = Math.round(f10);
                f10 += i14 + length;
            }
            return;
        }
        int length3 = iArr.length;
        int i15 = 0;
        while (i11 < length3) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f10);
            f10 += i16 + length;
            i11++;
            i15++;
        }
    }

    public final void E(int i10, @qd.l int[] iArr, @qd.l int[] iArr2, boolean z10) {
        if (iArr.length == 0) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float fMax = (i10 - i12) / Math.max(ArraysKt.Me(iArr), 1);
        float f10 = (z10 && iArr.length == 1) ? fMax : 0.0f;
        if (z10) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i14 = iArr[length];
                iArr2[length] = Math.round(f10);
                f10 += i14 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i15 = 0;
        while (i11 < length2) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f10);
            f10 += i16 + fMax;
            i11++;
            i15++;
        }
    }

    public final void F(int i10, @qd.l int[] iArr, @qd.l int[] iArr2, boolean z10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = (i10 - i12) / (iArr.length + 1);
        if (z10) {
            float f10 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i14 = iArr[length2];
                iArr2[length2] = Math.round(f10);
                f10 += i14 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f11 = length;
        int i15 = 0;
        while (i11 < length3) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f11);
            f11 += i16 + length;
            i11++;
            i15++;
        }
    }

    @androidx.compose.runtime.a9
    @qd.l
    public final f G(float f10) {
        return new j(f10, true, new p(), null);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public final e H(float f10, @qd.l final e.b bVar) {
        return new j(f10, true, new k() { // from class: androidx.compose.foundation.layout.l
            @Override // androidx.compose.foundation.layout.t.k
            public final int a(int i10, androidx.compose.ui.unit.x xVar) {
                return t.b(bVar, i10, xVar);
            }
        }, null);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public final n I(float f10, @qd.l final e.c cVar) {
        return new j(f10, false, new k() { // from class: androidx.compose.foundation.layout.m
            @Override // androidx.compose.foundation.layout.t.k
            public final int a(int i10, androidx.compose.ui.unit.x xVar) {
                return t.a(cVar, i10, xVar);
            }
        }, null);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public final e f(@qd.l final e.b bVar) {
        return new j(0, true, new k() { // from class: androidx.compose.foundation.layout.n
            @Override // androidx.compose.foundation.layout.t.k
            public final int a(int i10, androidx.compose.ui.unit.x xVar) {
                return t.c(bVar, i10, xVar);
            }
        }, null);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public final n g(@qd.l final e.c cVar) {
        return new j(0, false, new k() { // from class: androidx.compose.foundation.layout.o
            @Override // androidx.compose.foundation.layout.t.k
            public final int a(int i10, androidx.compose.ui.unit.x xVar) {
                return t.d(cVar, i10, xVar);
            }
        }, null);
    }

    @qd.l
    public final n k() {
        return f10420e;
    }

    @qd.l
    public final f m() {
        return f10421f;
    }

    @qd.l
    public final e o() {
        return f10418c;
    }

    @qd.l
    public final f q() {
        return f10424i;
    }

    @qd.l
    public final f s() {
        return f10423h;
    }

    @qd.l
    public final f u() {
        return f10422g;
    }

    @qd.l
    public final e w() {
        return f10417b;
    }

    @qd.l
    public final n y() {
        return f10419d;
    }
}