package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.a3;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t3;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTableBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB!\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u000bJA\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\n\u0010\u000f\u001a\u00060\fj\u0002`\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u00132\n\u0010\u0018\u001a\u00060\fj\u0002`\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u0017J\u000f\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\u0019\u0010!\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\f2\n\u0010#\u001a\u00060\fj\u0002`\u001b¢\u0006\u0004\b$\u0010\u001aJ\u001b\u0010%\u001a\u0004\u0018\u00010\u00012\n\u0010#\u001a\u00060\fj\u0002`\u001b¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u0004\u0018\u00010\u00012\n\u0010#\u001a\u00060\fj\u0002`\u001b¢\u0006\u0004\b'\u0010&J\u0019\u0010)\u001a\u00020\f2\n\u0010#\u001a\u00060\fj\u0002`(¢\u0006\u0004\b)\u0010\u001aJ\r\u0010*\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+J\u0011\u0010.\u001a\u00060,j\u0002`-¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\f2\n\u0010#\u001a\u00060\fj\u0002`\u001b¢\u0006\u0004\b0\u0010\u001aJ\r\u00101\u001a\u00020\u0013¢\u0006\u0004\b1\u0010\u0017J\r\u00102\u001a\u00020\u0013¢\u0006\u0004\b2\u0010\u0017J\r\u00103\u001a\u00020\u0013¢\u0006\u0004\b3\u0010\u0017J$\u00104\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0086\b¢\u0006\u0004\b4\u00105J,\u00106\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0086\b¢\u0006\u0004\b6\u00107J,\u00108\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0086\b¢\u0006\u0004\b8\u00107J\r\u00109\u001a\u00020\f¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b;\u0010\"J\u0017\u0010<\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b<\u0010\"J\u0019\u0010=\u001a\u00020\u00132\n\u0010\u000f\u001a\u00060\fj\u0002`\u000e¢\u0006\u0004\b=\u0010\u001dJ!\u0010A\u001a\u00020\u00132\u0006\u0010?\u001a\u00020>2\n\u0010@\u001a\u00060,j\u0002`-¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\u00132\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u001d\u0010G\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\u0013¢\u0006\u0004\bI\u0010\u0017J\r\u0010J\u001a\u00020\u0013¢\u0006\u0004\bJ\u0010\u0017J\r\u0010K\u001a\u00020\u0002¢\u0006\u0004\bK\u0010LR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010LR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010P\u001a\u0004\bQ\u0010+\"\u0004\bR\u0010SR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010P\u001a\u0004\bT\u0010+\"\u0004\bU\u0010SR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010VR\u0016\u0010W\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010YR\u001a\u0010[\u001a\u00060\fj\u0002`\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010\u0019R\u0014\u0010\\\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010YR\u0016\u0010]\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u0019R\u001e\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010_R\u0016\u0010a\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0019R\u0016\u0010c\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010\u0019R\u0016\u0010e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010\u0019R\u0016\u0010g\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010PR\u0016\u0010h\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010\u0019R\u0016\u0010i\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010\u0019R\u0016\u0010k\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010\u0019R$\u0010m\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bl\u0010+R\u0011\u0010o\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bn\u0010+R\u0011\u0010p\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bd\u0010:R\u0011\u0010s\u001a\u00020q8F¢\u0006\u0006\u001a\u0004\bb\u0010rR\u0011\u0010t\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bj\u0010:R\u0015\u0010u\u001a\u00060,j\u0002`-8F¢\u0006\u0006\u001a\u0004\bf\u0010/¨\u0006v"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/u;", "", "Landroidx/compose/runtime/composer/linkbuffer/r;", "table", "", "recordSourceInformation", "recordCallByInformation", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;ZZ)V", "Landroidx/compose/runtime/composer/linkbuffer/t;", "addressSpace", "(Landroidx/compose/runtime/composer/linkbuffer/t;ZZ)V", "", "key", "Landroidx/compose/runtime/composer/linkbuffer/GroupFlags;", "flags", "objectKey", "aux", "node", "", "P", "(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "e", "()V", "group", "I", "(I)I", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "G", "(I)V", "F", "H", "value", "L", "(Ljava/lang/Object;)V", "address", "t", "u", "(I)Ljava/lang/Object;", "s", "Landroidx/compose/runtime/composer/linkbuffer/SlotAddress;", "k", "y", "()Z", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "z", "()J", "B", "f", "i", "h", "N", "(ILjava/lang/Object;)V", "Q", "(ILjava/lang/Object;Ljava/lang/Object;)V", "M", "j", "()I", "c", "v", "b", "Landroidx/compose/runtime/composer/linkbuffer/w;", "sourceEditor", "sourceHandle", "A", "(Landroidx/compose/runtime/composer/linkbuffer/w;J)V", "", "sourceInformation", "C", "(Ljava/lang/String;)V", "E", "(ILjava/lang/String;)V", "D", "g", "d", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "a", "Landroidx/compose/runtime/composer/linkbuffer/r;", "r", "Z", "p", "K", "(Z)V", "o", "J", "Landroidx/compose/runtime/composer/linkbuffer/t;", "parent", "Landroidx/compose/runtime/a3;", "Landroidx/compose/runtime/a3;", "parentStack", "previousSibling", "previousSiblingStack", "nodeCount", "", "[Ljava/lang/Object;", "slots", "slotStart", "l", "slotCurrent", "m", "slotEnd", "n", "inReservedRange", "slotReserveStart", "slotReserveEnd", "q", "slotReserveUsedUpTo", "w", "isClosed", "x", "isEmpty", "parentGroup", "Landroidx/compose/runtime/composer/linkbuffer/k;", "()Landroidx/compose/runtime/composer/linkbuffer/k;", "parentAnchor", "slotIndex", "parentHandle", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTableBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilder\n+ 2 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 5 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 6 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n+ 7 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,556:1\n550#2,4:557\n554#2,2:568\n529#2:574\n529#2:579\n529#2:586\n529#2:614\n529#2:615\n529#2:616\n529#2:631\n529#2:637\n529#2:662\n529#2:689\n494#3,5:561\n500#3:567\n506#3,2:587\n508#3,5:590\n191#3,6:597\n527#3,10:648\n537#3,2:659\n539#3,3:665\n542#3:672\n528#3:673\n530#3,7:692\n537#3,2:700\n539#3,3:705\n542#3:712\n709#3:723\n710#3:725\n711#3:727\n712#3:729\n949#4:566\n946#4:572\n958#4:573\n961#4:575\n1077#4:576\n958#4:578\n961#4:580\n1077#4:581\n958#4:583\n958#4:585\n949#4:589\n952#4:596\n976#4,2:603\n968#4,2:605\n990#4:607\n958#4:608\n991#4:610\n980#4,2:611\n992#4:613\n996#4,2:617\n990#4:619\n958#4:620\n991#4:622\n980#4,2:623\n992#4:625\n955#4:626\n949#4:627\n984#4:628\n958#4:629\n987#4:633\n958#4:634\n958#4:636\n980#4,2:642\n958#4:645\n980#4,2:646\n952#4:658\n958#4:661\n980#4,2:663\n976#4,2:678\n968#4,2:680\n972#4,2:682\n968#4,2:684\n984#4:686\n958#4:687\n958#4:691\n952#4:699\n958#4:702\n980#4,2:703\n1082#4:717\n996#4,2:718\n996#4,2:720\n961#4:722\n1080#4:724\n1077#4:726\n1082#4:728\n84#5:570\n70#6:571\n70#6:595\n169#7:577\n162#7:582\n133#7:609\n133#7:621\n114#7:630\n124#7:632\n124#7:635\n162#7:644\n114#7:688\n124#7:690\n1#8:584\n1409#9,4:638\n1395#9,4:668\n1409#9,4:674\n1395#9,4:708\n1409#9,4:713\n*S KotlinDebug\n*F\n+ 1 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilder\n*L\n45#1:557,4\n45#1:568,2\n122#1:574\n130#1:579\n138#1:586\n246#1:614\n247#1:615\n248#1:616\n280#1:631\n305#1:637\n341#1:662\n373#1:689\n45#1:561,5\n45#1:567\n144#1:587,2\n144#1:590,5\n215#1:597,6\n339#1:648,10\n339#1:659,2\n339#1:665,3\n339#1:672\n339#1:673\n378#1:692,7\n378#1:700,2\n378#1:705,3\n378#1:712\n477#1:723\n477#1:725\n477#1:727\n477#1:729\n45#1:566\n117#1:572\n121#1:573\n123#1:575\n123#1:576\n129#1:578\n131#1:580\n131#1:581\n135#1:583\n138#1:585\n144#1:589\n153#1:596\n222#1:603,2\n225#1:605,2\n234#1:607\n234#1:608\n234#1:610\n234#1:611,2\n234#1:613\n254#1:617,2\n270#1:619\n270#1:620\n270#1:622\n270#1:623,2\n270#1:625\n277#1:626\n278#1:627\n280#1:628\n280#1:629\n281#1:633\n281#1:634\n303#1:636\n310#1:642,2\n335#1:645\n336#1:646,2\n339#1:658\n340#1:661\n342#1:663,2\n365#1:678,2\n368#1:680,2\n370#1:682,2\n371#1:684,2\n373#1:686\n373#1:687\n375#1:691\n378#1:699\n379#1:702\n382#1:703,2\n450#1:717\n454#1:718,2\n468#1:720,2\n475#1:722\n477#1:724\n477#1:726\n477#1:728\n113#1:570\n112#1:571\n150#1:595\n123#1:577\n131#1:582\n234#1:609\n270#1:621\n280#1:630\n280#1:632\n281#1:635\n317#1:644\n373#1:688\n373#1:690\n305#1:638,4\n339#1:668,4\n348#1:674,4\n378#1:708,4\n417#1:713,4\n*E\n"})
public final class u {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f30188s = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r f30189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f30191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final t f30192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final a3 f30194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final a3 f30196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private Object[] f30198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f30199k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f30200l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f30201m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f30202n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f30203o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f30204p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f30205q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f30206r;

    public u(@qd.l r rVar, boolean z10, boolean z11) {
        int i10;
        this.f30189a = rVar;
        this.f30190b = z10;
        this.f30191c = z11;
        t tVarQ0 = rVar.q0();
        this.f30192d = tVarQ0;
        int i11 = -1;
        this.f30193e = -1;
        this.f30194f = new a3();
        int iX0 = rVar.x0();
        if (iX0 != -1) {
            int[] iArrP = tVarQ0.p();
            while (true) {
                i10 = i11;
                i11 = iX0;
                if (i11 < 0) {
                    break;
                } else {
                    iX0 = iArrP[i11 + 1];
                }
            }
            i11 = i10;
        }
        this.f30195g = i11;
        this.f30196h = new a3();
        this.f30198j = this.f30192d.r();
    }

    private final void F() {
        long jF = this.f30192d.F();
        int i10 = (int) jF;
        this.f30203o = i10;
        this.f30205q = i10;
        this.f30204p = (int) (jF >>> 32);
    }

    private final void G(int i10) {
        int i11 = this.f30192d.p()[i10 + 5];
        if (i11 == -1) {
            int i12 = this.f30205q;
            this.f30199k = i12;
            this.f30200l = i12;
            this.f30201m = this.f30204p;
            this.f30202n = true;
            return;
        }
        t tVar = this.f30192d;
        int iN = (i11 & 15) + 1;
        int i13 = i11 >> 4;
        if (iN > 15) {
            iN = tVar.q().n(i13);
        }
        this.f30199k = i13;
        int i14 = i13 + iN;
        this.f30201m = i14;
        this.f30200l = i14;
        this.f30202n = false;
    }

    private final void H() {
        int i10 = this.f30203o;
        int i11 = this.f30204p;
        if (i10 != i11) {
            this.f30192d.I(this.f30205q, i11);
            this.f30203o = 0;
            this.f30205q = 0;
            this.f30204p = 0;
        }
    }

    private final int I(int i10) {
        if (i10 < 0) {
            return 0;
        }
        int[] iArrP = this.f30192d.p();
        int i11 = this.f30200l;
        int i12 = this.f30199k;
        if (i11 <= i12) {
            iArrP[i10 + 5] = -1;
            return 0;
        }
        if (!this.f30202n) {
            int i13 = i11 - i12;
            int i14 = this.f30201m - i12;
            if (i14 != i13) {
                this.f30192d.H(i10, i14, i13);
            }
            return i13;
        }
        int i15 = i11 - i12;
        int iF = s.F(i12, i15);
        if (i15 > 15) {
            this.f30192d.B(i12, i15);
        }
        this.f30205q = i11;
        iArrP[i10 + 5] = iF;
        return i15;
    }

    private final void L(Object obj) {
        int i10 = this.f30193e;
        int I = I(i10);
        H();
        this.f30192d.h0(i10, I, obj);
        this.f30198j = this.f30192d.r();
        F();
        G(i10);
    }

    public static /* synthetic */ void O(u uVar, int i10, Object obj, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            obj = androidx.compose.runtime.h0.f30440a.a();
        }
        Object obj3 = obj;
        uVar.P(i10, obj3 == androidx.compose.runtime.h0.f30440a.a() ? 0 : 16777216, obj3, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(int i10, int i11, Object obj, Object obj2, Object obj3) {
        int i12 = this.f30193e;
        t tVar = this.f30192d;
        int iJ = s.j(tVar.p(), i10, i12, i11);
        if (iJ < 0) {
            tVar.u();
            iJ = s.j(tVar.p(), i10, i12, i11);
        }
        int[] iArrP = this.f30192d.p();
        int i13 = this.f30195g;
        if (i13 != -1) {
            iArrP[i13 + 1] = iJ;
        } else if (i12 == -1) {
            this.f30189a.X0(iJ);
        } else {
            iArrP[i12 + 3] = iJ;
        }
        this.f30194f.l(i12);
        this.f30196h.l(i13);
        this.f30193e = iJ;
        this.f30195g = -1;
        if (i12 != -1) {
            int i14 = i12 + 4;
            iArrP[i14] = this.f30197i | (iArrP[i14] & (-8388608));
        }
        this.f30197i = 0;
        I(i12);
        int i15 = this.f30205q;
        this.f30199k = i15;
        this.f30200l = i15;
        this.f30201m = this.f30204p;
        this.f30202n = true;
        if ((i11 & 8388608) == 8388608) {
            c(obj3);
        }
        if ((i11 & 16777216) == 16777216) {
            c(obj);
        }
        if ((i11 & f.f30044c) == 33554432) {
            c(obj2);
        }
        int i16 = this.f30200l;
        int i17 = this.f30199k;
        if (i16 > i17) {
            iArrP[iJ + 5] = s.F(i17, i16 - i17);
        }
        if (!this.f30190b || i12 < 0) {
            return;
        }
        this.f30192d.D(i12, null, iJ).m(this.f30192d.e(iJ));
    }

    private final void e() {
        int i10 = this.f30193e;
        if (i10 != -1) {
            I(i10);
        }
        H();
    }

    public final void A(@qd.l w wVar, long j10) {
        Intrinsics.g(wVar.l(), this.f30192d);
        long jU = wVar.u();
        wVar.T(j10);
        wVar.Q(false);
        wVar.T(jU);
        int i10 = (int) j10;
        int[] iArrP = this.f30192d.p();
        int i11 = this.f30193e;
        int i12 = this.f30195g;
        if (i12 != -1) {
            iArrP[i12 + 1] = i10;
        } else if (i11 == -1) {
            this.f30189a.X0(i10);
        } else {
            iArrP[i11 + 3] = i10;
        }
        iArrP[i10 + 2] = i11;
        iArrP[i10 + 1] = -1;
        this.f30195g = i10;
        int i13 = this.f30197i;
        int i14 = iArrP[i10 + 4];
        this.f30197i = i13 + ((i14 & 8388608) == 8388608 ? 1 : 8388607 & i14);
        int iH = f.h(i14);
        if (iH != 0) {
            int[] iArrP2 = this.f30192d.p();
            int i15 = i11;
            while (i15 > 0) {
                int i16 = i15 + 4;
                int i17 = iArrP[i16];
                if ((i17 & iH) == iH) {
                    return;
                }
                iArrP[i16] = i17 | iH;
                i15 = iArrP2[i15 + 2];
            }
            if (i15 != 0) {
                return;
            }
            t3.a("Traversing parent of group not in the slot table: ", i11);
        }
    }

    public final int B(int i10) {
        return this.f30192d.p()[i10 + 2];
    }

    public final void C(@qd.l String str) {
        if (this.f30190b) {
            this.f30192d.D(this.f30193e, str, -1);
        }
    }

    public final void D() {
        if (this.f30190b) {
            this.f30192d.D(this.f30193e, null, -1).i(this.f30200l - this.f30199k);
        }
    }

    public final void E(int i10, @qd.l String str) {
        if (this.f30191c) {
            this.f30192d.A(i10, t(this.f30193e));
        }
        if (this.f30190b) {
            this.f30192d.D(this.f30193e, null, -1).q(i10, str, this.f30200l - this.f30199k);
        }
    }

    public final void J(boolean z10) {
        this.f30191c = z10;
    }

    public final void K(boolean z10) {
        this.f30190b = z10;
    }

    public final void M(int i10, @qd.m Object obj, @qd.m Object obj2) {
        P(i10, obj == androidx.compose.runtime.h0.f30440a.a() ? f.f30044c : 50331648, obj, obj2, null);
    }

    public final void N(int i10, @qd.m Object obj) {
        P(i10, obj == androidx.compose.runtime.h0.f30440a.a() ? 0 : 16777216, obj, null, null);
    }

    public final void Q(int i10, @qd.m Object obj, @qd.m Object obj2) {
        P(i10, obj == androidx.compose.runtime.h0.f30440a.a() ? 8388608 : 25165824, obj, null, obj2);
    }

    public final void b(int i10) {
        int[] iArrP = this.f30192d.p();
        int i11 = this.f30193e;
        int i12 = i10 | iArrP[i11 + 4];
        iArrP[i11 + 4] = i12;
        int iH = f.h(i12);
        if (iH != 0) {
            t tVar = this.f30192d;
            int i13 = this.f30193e;
            int[] iArrP2 = tVar.p();
            int i14 = iArrP2[i13 + 2];
            while (i14 > 0) {
                int i15 = i14 + 4;
                int i16 = iArrP[i15];
                if ((iH & i16) == iH) {
                    return;
                }
                iArrP[i15] = i16 | iH;
                i14 = iArrP2[i14 + 2];
            }
            if (i14 != 0) {
                return;
            }
            t3.a("Traversing parent of group not in the slot table: ", i13);
        }
    }

    public final void c(@qd.m Object obj) {
        int i10 = this.f30200l;
        if (i10 >= this.f30201m) {
            L(obj);
            return;
        }
        Object[] objArr = this.f30198j;
        this.f30200l = i10 + 1;
        objArr[i10] = obj;
    }

    @qd.l
    public final r d() {
        e();
        this.f30206r = true;
        return this.f30189a;
    }

    public final void f() {
        F();
    }

    public final void g() {
        this.f30206r = true;
    }

    public final void h() {
        this.f30191c = true;
        this.f30189a.U0(true);
    }

    public final void i() {
        this.f30190b = true;
        this.f30189a.W0(true);
    }

    public final int j() {
        int i10 = this.f30193e;
        int[] iArrP = this.f30192d.p();
        int i11 = i10 + 4;
        iArrP[i11] = this.f30197i | (iArrP[i11] & (-8388608));
        I(i10);
        int iJ = this.f30194f.j();
        this.f30193e = iJ;
        int iJ2 = this.f30196h.j();
        this.f30195g = iJ2 == -1 ? iJ == -1 ? this.f30189a.x0() : iArrP[iJ + 3] : iArrP[iJ2 + 1];
        G(this.f30193e);
        int i12 = iArrP[i11];
        int i13 = (i12 & 8388608) != 8388608 ? i12 & g.f30058e : 1;
        this.f30197i = (iArrP[this.f30193e + 4] & g.f30058e) + i13;
        return i13;
    }

    public final int k(int i10) {
        return this.f30192d.p()[i10 + 4];
    }

    @qd.l
    public final k l() {
        return this.f30192d.e(this.f30193e);
    }

    public final int m() {
        return this.f30193e;
    }

    public final long n() {
        a3 a3Var = this.f30196h;
        int iF = a3Var.f29555b == 0 ? -1 : a3Var.f();
        int i10 = this.f30193e;
        long j10 = ((long) iF) << 32;
        UInt.h(i10);
        return (((long) i10) & 4294967295L) | j10;
    }

    public final boolean o() {
        return this.f30191c;
    }

    public final boolean p() {
        return this.f30190b;
    }

    public final int q() {
        return this.f30200l - this.f30199k;
    }

    @qd.l
    public final r r() {
        return this.f30189a;
    }

    @qd.m
    public final Object s(int i10) {
        int[] iArrP = this.f30192d.p();
        int i11 = iArrP[i10 + 4];
        if ((i11 & f.f30044c) != 33554432) {
            return androidx.compose.runtime.h0.f30440a.a();
        }
        return this.f30198j[Integer.bitCount(25165824 & i11) + (iArrP[i10 + 5] >> 4)];
    }

    public final int t(int i10) {
        return this.f30192d.p()[i10];
    }

    @qd.m
    public final Object u(int i10) {
        int[] iArrP = this.f30192d.p();
        int i11 = iArrP[i10 + 4];
        if ((i11 & 16777216) != 16777216) {
            return null;
        }
        return this.f30198j[Integer.bitCount(8388608 & i11) + (iArrP[i10 + 5] >> 4)];
    }

    public final void v(@qd.m Object obj) {
        int i10 = this.f30193e;
        int[] iArrP = this.f30192d.p();
        int i11 = i10 + 4;
        int i12 = iArrP[i11] | f.f30044c;
        iArrP[i11] = i12;
        c(obj);
        int iBitCount = Integer.bitCount(25165824 & i12) + this.f30199k;
        int i13 = iBitCount + 1;
        if (i13 != this.f30200l) {
            Object[] objArrR = this.f30192d.r();
            ArraysKt.B0(objArrR, objArrR, i13, iBitCount, this.f30200l - 1);
            objArrR[iBitCount] = obj;
        }
    }

    public final boolean w() {
        return this.f30206r;
    }

    public final boolean x() {
        return this.f30193e == -1;
    }

    public final boolean y() {
        int i10 = this.f30193e;
        return i10 != -1 && (this.f30192d.p()[i10 + 4] & 8388608) == 8388608;
    }

    public final long z() {
        int i10;
        int iX0 = this.f30189a.x0();
        int i11 = -1;
        if (iX0 != -1) {
            t tVar = this.f30192d;
            int iX02 = this.f30189a.x0();
            int[] iArrP = tVar.p();
            int i12 = iArrP[iX02 + 1];
            while (true) {
                i10 = i11;
                i11 = iX0;
                iX0 = i12;
                if (iX0 < 0) {
                    break;
                }
                i12 = iArrP[iX0 + 1];
            }
            iX0 = i11;
            i11 = i10;
        }
        UInt.h(iX0);
        return (((long) i11) << 32) | (((long) iX0) & 4294967295L);
    }

    public u(@qd.l t tVar, boolean z10, boolean z11) {
        this(new r(0, tVar, z10, z11, 1, null), z10, z11);
    }
}