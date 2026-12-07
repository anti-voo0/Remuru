package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Placeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J:\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n¢\u0006\u0002\b\fH$¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R*\u0010%\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u001e8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010*\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020&8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R$\u0010-\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"R\u0014\u0010/\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0019R\u0014\u00101\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0019¨\u00062"}, d2 = {"Landroidx/compose/ui/layout/t2;", "Landroidx/compose/ui/layout/j1;", "<init>", "()V", "", "A1", "Landroidx/compose/ui/unit/r;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "C1", "(JFLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/layer/c;", "layer", "B1", "(JFLandroidx/compose/ui/graphics/layer/c;)V", "", "value", "a", "I", "w1", "()I", "width", "b", "t1", "height", "Landroidx/compose/ui/unit/v;", "c", "J", "u1", "()J", "H1", "(J)V", "measuredSize", "Landroidx/compose/ui/unit/c;", "d", "v1", "J1", "measurementConstraints", "e", "q1", "apparentToRealOffset", "Z", "measuredWidth", "t0", "measuredHeight", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPlaceable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,586:1\n30#2:587\n80#3:588\n85#3:590\n90#3:592\n85#3:594\n90#3:596\n85#3:598\n90#3:600\n80#3:602\n54#4:589\n59#4:591\n54#4:593\n59#4:595\n54#4:597\n59#4:599\n32#5:601\n*S KotlinDebug\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable\n*L\n68#1:587\n68#1:588\n61#1:590\n65#1:592\n78#1:594\n83#1:596\n88#1:598\n88#1:600\n88#1:602\n61#1:589\n65#1:591\n78#1:593\n83#1:595\n88#1:597\n88#1:599\n88#1:601\n*E\n"})
public abstract class t2 implements j1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f34308f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f34309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f34310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f34311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f34312d = u2.f34321b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f34313e;

    /* JADX INFO: compiled from: Placeable.kt */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0015\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0016J#\u0010\u0018\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0011J>\u0010\u001d\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b\u001d\u0010\u001eJF\u0010\u001f\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b\u001f\u0010 JF\u0010!\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b!\u0010 J>\u0010\"\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b\"\u0010\u001eJ3\u0010%\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b%\u0010&J+\u0010'\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b'\u0010(J3\u0010)\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b)\u0010&J+\u0010*\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b*\u0010(JA\u0010+\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u001b\b\b\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019¢\u0006\u0002\b\u001bH\u0080\b¢\u0006\u0004\b+\u0010\u001eJ,\u0010,\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010$\u001a\u00020#H\u0080\b¢\u0006\u0004\b,\u0010-JA\u0010.\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u001b\b\b\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019¢\u0006\u0002\b\u001bH\u0080\b¢\u0006\u0004\b.\u0010\u001eJ,\u0010/\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010$\u001a\u00020#H\u0080\b¢\u0006\u0004\b/\u0010-J&\u00101\u001a\u00020\u00052\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b1\u00102R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010,R\u0014\u00107\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00106R\u0014\u00109\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00106R\u0014\u0010<\u001a\u00020\u00128$X¤\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8$X¤\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0016\u0010D\u001a\u0004\u0018\u00010A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/unit/e;", "<init>", "()V", "Landroidx/compose/ui/layout/t2;", "", "M", "(Landroidx/compose/ui/layout/t2;)V", "Landroidx/compose/ui/layout/d3;", "", "defaultValue", "z", "(Landroidx/compose/ui/layout/d3;F)F", "Landroidx/compose/ui/unit/r;", "position", "zIndex", "h0", "(Landroidx/compose/ui/layout/t2;JF)V", "", "x", "y", "c0", "(Landroidx/compose/ui/layout/t2;IIF)V", "O", "S", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "w0", "(Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;)V", "l0", "(Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;)V", "C0", "K0", "Landroidx/compose/ui/graphics/layer/c;", "layer", "E0", "(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/graphics/layer/c;F)V", "L0", "(Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;F)V", "q0", "x0", "b0", "Z", "(Landroidx/compose/ui/layout/t2;JFLandroidx/compose/ui/graphics/layer/c;)V", "Y", "W", "block", "Q0", "(Lkotlin/jvm/functions/Function1;)V", "", "a", "motionFrameOfReferencePlacement", "()F", "density", "s0", "fontScale", "L", "()I", "parentWidth", "Landroidx/compose/ui/unit/x;", "G", "()Landroidx/compose/ui/unit/x;", "parentLayoutDirection", "Landroidx/compose/ui/layout/j0;", "X", "()Landroidx/compose/ui/layout/j0;", "coordinates", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    @v2
    @SourceDebugExtension({"SMAP\nPlaceable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,586:1\n435#1,2:587\n469#1,3:589\n438#1,2:592\n440#1,2:596\n469#1,3:598\n444#1:601\n435#1,2:604\n469#1,3:606\n438#1,4:609\n469#1,3:613\n444#1:616\n469#1,3:619\n469#1,3:622\n435#1,2:625\n469#1,3:627\n438#1,2:630\n440#1,2:634\n469#1,3:636\n444#1:639\n435#1,2:642\n469#1,3:644\n438#1,4:647\n469#1,3:651\n444#1:654\n469#1,3:657\n469#1,3:660\n479#1,3:665\n479#1,3:668\n452#1,2:673\n479#1,3:675\n455#1,4:678\n479#1,3:682\n461#1:685\n452#1,2:686\n479#1,3:688\n455#1,2:691\n457#1,2:695\n479#1,3:697\n461#1:700\n469#1,3:701\n469#1,3:706\n479#1,3:709\n479#1,3:714\n32#2:594\n32#2:602\n32#2:617\n32#2:632\n32#2:640\n32#2:655\n32#2:663\n32#2:671\n32#2:693\n32#2:704\n32#2:712\n80#3:595\n80#3:603\n80#3:618\n80#3:633\n80#3:641\n80#3:656\n80#3:664\n80#3:672\n80#3:694\n80#3:705\n80#3:713\n*S KotlinDebug\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n*L\n215#1:587,2\n215#1:589,3\n215#1:592,2\n215#1:596,2\n215#1:598,3\n215#1:601\n232#1:604,2\n232#1:606,3\n232#1:609,4\n232#1:613,3\n232#1:616\n246#1:619,3\n259#1:622,3\n281#1:625,2\n281#1:627,3\n281#1:630,2\n281#1:634,2\n281#1:636,3\n281#1:639\n305#1:642,2\n305#1:644,3\n305#1:647,4\n305#1:651,3\n305#1:654\n326#1:657,3\n345#1:660,3\n362#1:665,3\n381#1:668,3\n405#1:673,2\n405#1:675,3\n405#1:678,4\n405#1:682,3\n405#1:685\n427#1:686,2\n427#1:688,3\n427#1:691,2\n427#1:695,2\n427#1:697,3\n427#1:700\n436#1:701,3\n438#1:706,3\n453#1:709,3\n455#1:714,3\n215#1:594\n232#1:602\n246#1:617\n281#1:632\n305#1:640\n326#1:655\n362#1:663\n405#1:671\n427#1:693\n439#1:704\n456#1:712\n215#1:595\n232#1:603\n246#1:618\n281#1:633\n305#1:641\n326#1:656\n362#1:664\n405#1:672\n427#1:694\n439#1:705\n456#1:713\n*E\n"})
    public static abstract class a implements androidx.compose.ui.unit.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f34314b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f34315a;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void F0(a aVar, t2 t2Var, int i10, int i11, float f10, Function1 function1, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i12 & 8) != 0) {
                function1 = u2.f34320a;
            }
            aVar.C0(t2Var, i10, i11, f11, function1);
        }

        public static /* synthetic */ void H0(a aVar, t2 t2Var, int i10, int i11, androidx.compose.ui.graphics.layer.c cVar, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i12 & 8) != 0) {
                f10 = 0.0f;
            }
            aVar.E0(t2Var, i10, i11, cVar, f10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void M(t2 t2Var) {
            if (t2Var instanceof androidx.compose.ui.node.h1) {
                ((androidx.compose.ui.node.h1) t2Var).Y(this.f34315a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void M0(a aVar, t2 t2Var, long j10, float f10, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i10 & 4) != 0) {
                function1 = u2.f34320a;
            }
            aVar.K0(t2Var, j10, f11, function1);
        }

        public static /* synthetic */ void P(a aVar, t2 t2Var, int i10, int i11, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            aVar.O(t2Var, i10, i11, f10);
        }

        public static /* synthetic */ void P0(a aVar, t2 t2Var, long j10, androidx.compose.ui.graphics.layer.c cVar, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i10 & 4) != 0) {
                f10 = 0.0f;
            }
            aVar.L0(t2Var, j10, cVar, f10);
        }

        public static /* synthetic */ void T(a aVar, t2 t2Var, long j10, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            aVar.S(t2Var, j10, f10);
        }

        public static /* synthetic */ void e0(a aVar, t2 t2Var, int i10, int i11, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            aVar.c0(t2Var, i10, i11, f10);
        }

        public static /* synthetic */ void j0(a aVar, t2 t2Var, long j10, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            aVar.h0(t2Var, j10, f10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void r0(a aVar, t2 t2Var, int i10, int i11, float f10, Function1 function1, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i12 & 8) != 0) {
                function1 = u2.f34320a;
            }
            aVar.l0(t2Var, i10, i11, f11, function1);
        }

        public static /* synthetic */ void t0(a aVar, t2 t2Var, int i10, int i11, androidx.compose.ui.graphics.layer.c cVar, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i12 & 8) != 0) {
                f10 = 0.0f;
            }
            aVar.q0(t2Var, i10, i11, cVar, f10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void y0(a aVar, t2 t2Var, long j10, float f10, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i10 & 4) != 0) {
                function1 = u2.f34320a;
            }
            aVar.w0(t2Var, j10, f11, function1);
        }

        public static /* synthetic */ void z0(a aVar, t2 t2Var, long j10, androidx.compose.ui.graphics.layer.c cVar, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i10 & 4) != 0) {
                f10 = 0.0f;
            }
            aVar.x0(t2Var, j10, cVar, f10);
        }

        public final void C0(@qd.l t2 t2Var, int i10, int i11, float f10, @qd.l Function1<? super androidx.compose.ui.graphics.j3, Unit> function1) {
            M(t2Var);
            t2Var.C1(androidx.compose.ui.unit.r.s((((long) i11) & 4294967295L) | (((long) i10) << 32), t2Var.f34313e), f10, function1);
        }

        public final void E0(@qd.l t2 t2Var, int i10, int i11, @qd.l androidx.compose.ui.graphics.layer.c cVar, float f10) {
            M(t2Var);
            t2Var.B1(androidx.compose.ui.unit.r.s((((long) i11) & 4294967295L) | (((long) i10) << 32), t2Var.f34313e), f10, cVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @qd.l
        public abstract androidx.compose.ui.unit.x G();

        public final void K0(@qd.l t2 t2Var, long j10, float f10, @qd.l Function1<? super androidx.compose.ui.graphics.j3, Unit> function1) {
            M(t2Var);
            t2Var.C1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, function1);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract int L();

        public final void L0(@qd.l t2 t2Var, long j10, @qd.l androidx.compose.ui.graphics.layer.c cVar, float f10) {
            M(t2Var);
            t2Var.B1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, cVar);
        }

        public final void O(@qd.l t2 t2Var, int i10, int i11, float f10) {
            M(t2Var);
            t2Var.C1(androidx.compose.ui.unit.r.s((((long) i11) & 4294967295L) | (((long) i10) << 32), t2Var.f34313e), f10, null);
        }

        public final void Q0(@qd.l Function1<? super a, Unit> function1) {
            this.f34315a = true;
            function1.invoke(this);
            this.f34315a = false;
        }

        public final void S(@qd.l t2 t2Var, long j10, float f10) {
            M(t2Var);
            t2Var.C1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, null);
        }

        public final void W(@qd.l t2 t2Var, long j10, float f10, @qd.l androidx.compose.ui.graphics.layer.c cVar) {
            M(t2Var);
            t2Var.B1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, cVar);
        }

        @qd.m
        public j0 X() {
            return null;
        }

        public final void Y(@qd.l t2 t2Var, long j10, float f10, @qd.m Function1<? super androidx.compose.ui.graphics.j3, Unit> function1) {
            M(t2Var);
            t2Var.C1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, function1);
        }

        public final void Z(@qd.l t2 t2Var, long j10, float f10, @qd.l androidx.compose.ui.graphics.layer.c cVar) {
            if (G() == androidx.compose.ui.unit.x.Ltr || L() == 0) {
                M(t2Var);
                t2Var.B1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, cVar);
            } else {
                int iL = (L() - t2Var.w1()) - ((int) (j10 >> 32));
                M(t2Var);
                t2Var.B1(androidx.compose.ui.unit.r.s((((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iL) << 32), t2Var.f34313e), f10, cVar);
            }
        }

        @Override // androidx.compose.ui.unit.e
        public float a() {
            return 1.0f;
        }

        public final void b0(@qd.l t2 t2Var, long j10, float f10, @qd.m Function1<? super androidx.compose.ui.graphics.j3, Unit> function1) {
            if (G() == androidx.compose.ui.unit.x.Ltr || L() == 0) {
                M(t2Var);
                t2Var.C1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, function1);
            } else {
                int iL = (L() - t2Var.w1()) - ((int) (j10 >> 32));
                M(t2Var);
                t2Var.C1(androidx.compose.ui.unit.r.s((((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iL) << 32), t2Var.f34313e), f10, function1);
            }
        }

        public final void c0(@qd.l t2 t2Var, int i10, int i11, float f10) {
            long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
            if (G() == androidx.compose.ui.unit.x.Ltr || L() == 0) {
                M(t2Var);
                t2Var.C1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, null);
            } else {
                int iL = (L() - t2Var.w1()) - ((int) (j10 >> 32));
                M(t2Var);
                t2Var.C1(androidx.compose.ui.unit.r.s((((long) iL) << 32) | (((long) ((int) (j10 & 4294967295L))) & 4294967295L), t2Var.f34313e), f10, null);
            }
        }

        public final void h0(@qd.l t2 t2Var, long j10, float f10) {
            if (G() == androidx.compose.ui.unit.x.Ltr || L() == 0) {
                M(t2Var);
                t2Var.C1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, null);
            } else {
                int iL = (L() - t2Var.w1()) - ((int) (j10 >> 32));
                M(t2Var);
                t2Var.C1(androidx.compose.ui.unit.r.s((((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iL) << 32), t2Var.f34313e), f10, null);
            }
        }

        public final void l0(@qd.l t2 t2Var, int i10, int i11, float f10, @qd.l Function1<? super androidx.compose.ui.graphics.j3, Unit> function1) {
            long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
            if (G() == androidx.compose.ui.unit.x.Ltr || L() == 0) {
                M(t2Var);
                t2Var.C1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, function1);
            } else {
                int iL = (L() - t2Var.w1()) - ((int) (j10 >> 32));
                M(t2Var);
                t2Var.C1(androidx.compose.ui.unit.r.s((((long) iL) << 32) | (((long) ((int) (j10 & 4294967295L))) & 4294967295L), t2Var.f34313e), f10, function1);
            }
        }

        public final void q0(@qd.l t2 t2Var, int i10, int i11, @qd.l androidx.compose.ui.graphics.layer.c cVar, float f10) {
            long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
            if (G() == androidx.compose.ui.unit.x.Ltr || L() == 0) {
                M(t2Var);
                t2Var.B1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, cVar);
            } else {
                int iL = (L() - t2Var.w1()) - ((int) (j10 >> 32));
                M(t2Var);
                t2Var.B1(androidx.compose.ui.unit.r.s((((long) iL) << 32) | (((long) ((int) (j10 & 4294967295L))) & 4294967295L), t2Var.f34313e), f10, cVar);
            }
        }

        @Override // androidx.compose.ui.unit.o
        public float s0() {
            return 1.0f;
        }

        public final void w0(@qd.l t2 t2Var, long j10, float f10, @qd.l Function1<? super androidx.compose.ui.graphics.j3, Unit> function1) {
            if (G() == androidx.compose.ui.unit.x.Ltr || L() == 0) {
                M(t2Var);
                t2Var.C1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, function1);
            } else {
                int iL = (L() - t2Var.w1()) - ((int) (j10 >> 32));
                M(t2Var);
                t2Var.C1(androidx.compose.ui.unit.r.s((((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iL) << 32), t2Var.f34313e), f10, function1);
            }
        }

        public final void x0(@qd.l t2 t2Var, long j10, @qd.l androidx.compose.ui.graphics.layer.c cVar, float f10) {
            if (G() == androidx.compose.ui.unit.x.Ltr || L() == 0) {
                M(t2Var);
                t2Var.B1(androidx.compose.ui.unit.r.s(j10, t2Var.f34313e), f10, cVar);
            } else {
                int iL = (L() - t2Var.w1()) - ((int) (j10 >> 32));
                M(t2Var);
                t2Var.B1(androidx.compose.ui.unit.r.s((((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iL) << 32), t2Var.f34313e), f10, cVar);
            }
        }

        public float z(@qd.l d3 d3Var, float f10) {
            return f10;
        }
    }

    public t2() {
        long j10 = 0;
        this.f34311c = (j10 & 4294967295L) | (j10 << 32);
        androidx.compose.ui.unit.r.f37255b.getClass();
        this.f34313e = androidx.compose.ui.unit.r.f37256c;
    }

    private final void A1() {
        this.f34309a = RangesKt.I((int) (this.f34311c >> 32), androidx.compose.ui.unit.c.r(this.f34312d), androidx.compose.ui.unit.c.p(this.f34312d));
        int I = RangesKt.I((int) (this.f34311c & 4294967295L), androidx.compose.ui.unit.c.q(this.f34312d), androidx.compose.ui.unit.c.o(this.f34312d));
        this.f34310b = I;
        int i10 = this.f34309a;
        long j10 = this.f34311c;
        this.f34313e = (((long) ((i10 - ((int) (j10 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((I - ((int) (j10 & 4294967295L))) / 2)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void B1(long j10, float f10, @qd.l androidx.compose.ui.graphics.layer.c cVar) {
        C1(j10, f10, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void C1(long j10, float f10, @qd.m Function1<? super androidx.compose.ui.graphics.j3, Unit> function1);

    protected final void H1(long j10) {
        if (androidx.compose.ui.unit.v.h(this.f34311c, j10)) {
            return;
        }
        this.f34311c = j10;
        A1();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void J1(long j10) {
        if (androidx.compose.ui.unit.c.g(this.f34312d, j10)) {
            return;
        }
        this.f34312d = j10;
        A1();
    }

    @Override // androidx.compose.ui.layout.j1
    public int Z() {
        return (int) (this.f34311c >> 32);
    }

    protected final long q1() {
        return this.f34313e;
    }

    @Override // androidx.compose.ui.layout.j1
    public int t0() {
        return (int) (this.f34311c & 4294967295L);
    }

    public final int t1() {
        return this.f34310b;
    }

    protected final long u1() {
        return this.f34311c;
    }

    protected final long v1() {
        return this.f34312d;
    }

    public final int w1() {
        return this.f34309a;
    }
}