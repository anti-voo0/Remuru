package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.a3;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.z5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b*\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u000eJ\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u000eJ\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u000eJ\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0011J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u0014J\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0011J\u0015\u0010\"\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u0011J\u0015\u0010#\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b#\u0010\u000eJ\u0017\u0010$\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u0014J\u0017\u0010%\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\u0014J\u001f\u0010&\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b(\u0010)J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020*¢\u0006\u0004\b-\u0010,J\r\u0010.\u001a\u00020*¢\u0006\u0004\b.\u0010,J\r\u0010/\u001a\u00020*¢\u0006\u0004\b/\u0010,J\r\u00100\u001a\u00020*¢\u0006\u0004\b0\u0010,J\r\u00101\u001a\u00020\u0007¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020*¢\u0006\u0004\b3\u0010,J\u0015\u00104\u001a\u00020*2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020*2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b6\u00105J\r\u00107\u001a\u00020*¢\u0006\u0004\b7\u0010,J\u0013\u0010:\u001a\b\u0012\u0004\u0012\u00020908¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u001d2\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b?\u0010@R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u001e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010IR\u0014\u0010K\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010&R6\u0010P\u001a\"\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020M\u0018\u00010Lj\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020M\u0018\u0001`N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010OR$\u0010T\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u00104\u001a\u0004\bR\u0010SR\"\u0010W\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010&\u001a\u0004\bU\u00102\"\u0004\bV\u00105R$\u0010Y\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b:\u0010&\u001a\u0004\bX\u00102R$\u0010[\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\bZ\u00102R\u0014\u0010^\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010]R\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010&R\u0016\u0010`\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010&R\u0016\u0010b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010&R$\u0010e\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bc\u00104\u001a\u0004\bd\u0010SR\u0011\u0010g\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bf\u00102R\u0011\u0010i\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bh\u00102R\u0011\u0010k\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bj\u0010SR\u0011\u0010m\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bl\u00102R\u0011\u0010o\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bn\u0010SR\u0011\u0010q\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bp\u0010SR\u0011\u0010s\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\br\u00102R\u0011\u0010t\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bc\u00102R\u0011\u0010v\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bu\u00102R\u0011\u0010x\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bw\u00102R\u0011\u0010z\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\by\u0010SR\u0013\u0010|\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b{\u0010)R\u0013\u0010}\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\ba\u0010)R\u0013\u0010\u007f\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b~\u0010)R\u0013\u0010\u0081\u0001\u001a\u00020\u00078F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u00102R\u0013\u0010\u0083\u0001\u001a\u00020\u00078F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u00102R\u0013\u0010\u0085\u0001\u001a\u00020\u00078F¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u00102¨\u0006\u0086\u0001"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/l;", "", "Landroidx/compose/runtime/composer/gapbuffer/n;", "table", "<init>", "(Landroidx/compose/runtime/composer/gapbuffer/n;)V", "", "", "index", "U", "([II)Ljava/lang/Object;", "c", "W", "X", "(I)I", "", "R", "(I)Z", "V", "T", "(I)Ljava/lang/Object;", "M", "group", "e0", "G", "J", "O", "L", "F", "Landroidx/compose/runtime/composer/gapbuffer/e;", "anchor", "K", "(Landroidx/compose/runtime/composer/gapbuffer/e;)I", "N", "f", "Y", "j", "H", "I", "(II)Ljava/lang/Object;", "S", "()Ljava/lang/Object;", "", "d", "()V", "g", "e", "f0", "g0", "c0", "()I", "d0", "Z", "(I)V", "a0", "h", "", "Landroidx/compose/runtime/composer/gapbuffer/i;", "i", "()Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "a", "(I)Landroidx/compose/runtime/composer/gapbuffer/e;", "Landroidx/compose/runtime/composer/gapbuffer/n;", "E", "()Landroidx/compose/runtime/composer/gapbuffer/n;", "b", "[I", "groups", "groupsSize", "", "[Ljava/lang/Object;", "slots", "slotsSize", "Ljava/util/HashMap;", "Landroidx/compose/runtime/composer/gapbuffer/g;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "sourceInformationMap", "value", "k", "()Z", "closed", "m", "b0", "currentGroup", "l", "currentEnd", "z", "parent", "Landroidx/compose/runtime/a3;", "Landroidx/compose/runtime/a3;", "currentSlotStack", "emptyCount", "currentSlot", "n", "currentSlotEnd", "o", "v", "hadNext", "C", "size", "D", "slot", "Q", "isNode", "y", "nodeCount", "P", "isGroupEnd", "x", "inEmpty", "s", "groupSize", "groupEnd", "p", "groupKey", "u", "groupSlotIndex", "w", "hasObjectKey", "r", "groupObjectKey", "groupAux", "q", "groupNode", "A", "parentNodes", "B", "remainingSlots", "t", "groupSlotCount", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotReader\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,4244:1\n4024#2:4245\n3944#2:4246\n3944#2:4247\n4010#2:4248\n4010#2:4249\n3944#2:4250\n4055#2:4251\n4004#2:4252\n4004#2:4253\n3950#2:4254\n3950#2:4255\n4004#2:4256\n3967#2:4257\n3976#2:4258\n4010#2:4259\n4024#2:4264\n4055#2:4265\n4055#2:4266\n4024#2:4271\n4055#2:4276\n3944#2:4277\n3944#2:4286\n4010#2:4287\n4024#2:4296\n4024#2:4305\n4055#2:4306\n4004#2:4307\n3944#2:4308\n4010#2:4309\n4100#2,6:4310\n3944#2:4316\n3947#2:4317\n3959#2:4318\n3950#2:4319\n34#3,4:4260\n34#3,4:4267\n34#3,4:4272\n34#3,4:4278\n1395#4,4:4282\n1395#4,4:4288\n1395#4,4:4292\n1395#4,4:4297\n1395#4,4:4301\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotReader\n*L\n999#1:4245\n1003#1:4246\n1006#1:4247\n1013#1:4248\n1016#1:4249\n1019#1:4250\n1043#1:4251\n1058#1:4252\n1062#1:4253\n1072#1:4254\n1075#1:4255\n1096#1:4256\n1099#1:4257\n1105#1:4258\n1109#1:4259\n1119#1:4264\n1128#1:4265\n1145#1:4266\n1197#1:4271\n1215#1:4276\n1222#1:4277\n1230#1:4286\n1230#1:4287\n1247#1:4296\n1277#1:4305\n1288#1:4306\n1305#1:4307\n1308#1:4308\n1308#1:4309\n1322#1:4310,6\n1325#1:4316\n1326#1:4317\n1330#1:4318\n1335#1:4319\n1118#1:4260,4\n1178#1:4267,4\n1197#1:4272,4\n1222#1:4278,4\n1229#1:4282,4\n1237#1:4288,4\n1245#1:4292,4\n1262#1:4297,4\n1274#1:4301,4\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f29764p = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f29765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final int[] f29766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Object[] f29768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f29769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private HashMap<e, g> f29770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f29771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f29772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f29773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f29774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final a3 f29775k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f29776l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f29777m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f29778n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f29779o;

    public l(@qd.l n nVar) {
        this.f29765a = nVar;
        this.f29766b = nVar.s0();
        int iU0 = nVar.u0();
        this.f29767c = iU0;
        this.f29768d = nVar.v0();
        this.f29769e = nVar.q();
        this.f29773i = iU0;
        this.f29774j = -1;
        this.f29775k = new a3();
    }

    private final Object U(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return (iArr[i11 + 1] & 1073741824) != 0 ? this.f29768d[iArr[i11 + 4]] : h0.f30440a.a();
    }

    private final Object W(int[] iArr, int i10) {
        if ((iArr[(i10 * 5) + 1] & 536870912) != 0) {
            return this.f29768d[p.g0(iArr, i10)];
        }
        return null;
    }

    public static /* synthetic */ e b(l lVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = lVar.f29772h;
        }
        return lVar.a(i10);
    }

    private final Object c(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 268435456) != 0 ? this.f29768d[p.A(iArr, i10)] : h0.f30440a.a();
    }

    public final int A() {
        int i10 = this.f29774j;
        if (i10 >= 0) {
            return this.f29766b[(i10 * 5) + 1] & 67108863;
        }
        return 0;
    }

    public final int B() {
        return this.f29778n - this.f29777m;
    }

    public final int C() {
        return this.f29767c;
    }

    public final int D() {
        return this.f29777m - p.m0(this.f29766b, this.f29774j);
    }

    @qd.l
    public final n E() {
        return this.f29765a;
    }

    @qd.m
    public final Object F(int i10) {
        return c(this.f29766b, i10);
    }

    public final int G(int i10) {
        return p.Q(this.f29766b, i10) + i10;
    }

    @qd.m
    public final Object H(int i10) {
        return I(this.f29772h, i10);
    }

    @qd.m
    public final Object I(int i10, int i11) {
        int iM0 = p.m0(this.f29766b, i10);
        int i12 = i10 + 1;
        int i13 = iM0 + i11;
        return i13 < (i12 < this.f29767c ? this.f29766b[(i12 * 5) + 4] : this.f29769e) ? this.f29768d[i13] : h0.f30440a.a();
    }

    public final int J(int i10) {
        return this.f29766b[i10 * 5];
    }

    public final int K(@qd.l e eVar) {
        if (eVar.a()) {
            return this.f29766b[this.f29765a.a0(eVar) * 5];
        }
        return 0;
    }

    @qd.m
    public final Object L(int i10) {
        return W(this.f29766b, i10);
    }

    public final int M(int i10) {
        return p.Q(this.f29766b, i10);
    }

    public final boolean N(int i10) {
        return (this.f29766b[(i10 * 5) + 1] & 134217728) != 0;
    }

    public final boolean O(int i10) {
        return (this.f29766b[(i10 * 5) + 1] & 536870912) != 0;
    }

    public final boolean P() {
        return x() || this.f29772h == this.f29773i;
    }

    public final boolean Q() {
        return (this.f29766b[(this.f29772h * 5) + 1] & 1073741824) != 0;
    }

    public final boolean R(int i10) {
        return (this.f29766b[(i10 * 5) + 1] & 1073741824) != 0;
    }

    @qd.m
    public final Object S() {
        int i10;
        if (this.f29776l > 0 || (i10 = this.f29777m) >= this.f29778n) {
            this.f29779o = false;
            return h0.f30440a.a();
        }
        this.f29779o = true;
        Object[] objArr = this.f29768d;
        this.f29777m = i10 + 1;
        return objArr[i10];
    }

    @qd.m
    public final Object T(int i10) {
        int[] iArr = this.f29766b;
        if ((iArr[(i10 * 5) + 1] & 1073741824) != 0) {
            return U(iArr, i10);
        }
        return null;
    }

    public final int V(int i10) {
        return this.f29766b[(i10 * 5) + 1] & 67108863;
    }

    public final int X(int i10) {
        return this.f29766b[(i10 * 5) + 2];
    }

    public final int Y(int i10) {
        if (!(i10 >= 0 && i10 < this.f29767c)) {
            z5.d("Invalid group index " + i10);
        }
        return this.f29766b[(i10 * 5) + 2];
    }

    public final void Z(int i10) {
        if (!(this.f29776l == 0)) {
            j0.d("Cannot reposition while in an empty region");
        }
        this.f29772h = i10;
        int i11 = this.f29767c;
        int i12 = i10 < i11 ? this.f29766b[(i10 * 5) + 2] : -1;
        if (i12 != this.f29774j) {
            this.f29774j = i12;
            if (i12 < 0) {
                this.f29773i = i11;
            } else {
                this.f29773i = p.Q(this.f29766b, i12) + i12;
            }
            this.f29777m = 0;
            this.f29778n = 0;
        }
    }

    @qd.l
    public final e a(int i10) {
        ArrayList<e> arrayListQ0 = this.f29765a.q0();
        int iK0 = p.k0(arrayListQ0, i10, this.f29767c);
        if (iK0 >= 0) {
            return arrayListQ0.get(iK0);
        }
        e eVar = new e(i10);
        arrayListQ0.add(-(iK0 + 1), eVar);
        return eVar;
    }

    public final void a0(int i10) {
        int iQ = p.Q(this.f29766b, i10) + i10;
        int i11 = this.f29772h;
        if (!(i11 >= i10 && i11 <= iQ)) {
            j0.d("Index " + i10 + " is not a parent of " + i11);
        }
        this.f29774j = i10;
        this.f29773i = iQ;
        this.f29777m = 0;
        this.f29778n = 0;
    }

    public final void b0(int i10) {
        this.f29772h = i10;
    }

    public final int c0() {
        if (!(this.f29776l == 0)) {
            j0.d("Cannot skip while in an empty region");
        }
        int[] iArr = this.f29766b;
        int i10 = this.f29772h;
        int i11 = (iArr[(i10 * 5) + 1] & 1073741824) == 0 ? iArr[(i10 * 5) + 1] & 67108863 : 1;
        this.f29772h = p.Q(iArr, i10) + i10;
        return i11;
    }

    public final void d() {
        this.f29776l++;
    }

    public final void d0() {
        if (!(this.f29776l == 0)) {
            j0.d("Cannot skip the enclosing group while in an empty region");
        }
        this.f29772h = this.f29773i;
        this.f29777m = 0;
        this.f29778n = 0;
    }

    public final void e() {
        this.f29771g = true;
        this.f29765a.c0(this, this.f29770f);
        this.f29768d = new Object[0];
    }

    public final int e0(int i10) {
        int iM0 = p.m0(this.f29766b, i10);
        int i11 = i10 + 1;
        return (i11 < this.f29767c ? this.f29766b[(i11 * 5) + 4] : this.f29769e) - iM0;
    }

    public final boolean f(int i10) {
        return (this.f29766b[(i10 * 5) + 1] & 67108864) != 0;
    }

    public final void f0() {
        g gVar;
        if (this.f29776l <= 0) {
            int i10 = this.f29774j;
            int i11 = this.f29772h;
            if (!(this.f29766b[(i11 * 5) + 2] == i10)) {
                z5.d("Invalid slot table detected");
            }
            HashMap<e, g> map = this.f29770f;
            if (map != null && (gVar = map.get(a(i10))) != null) {
                gVar.m(this.f29765a, i11);
            }
            a3 a3Var = this.f29775k;
            int i12 = this.f29777m;
            int i13 = this.f29778n;
            if (i12 == 0 && i13 == 0) {
                a3Var.l(-1);
            } else {
                a3Var.l(i12);
            }
            this.f29774j = i11;
            this.f29773i = p.Q(this.f29766b, i11) + i11;
            int i14 = i11 + 1;
            this.f29772h = i14;
            this.f29777m = p.m0(this.f29766b, i11);
            this.f29778n = i11 >= this.f29767c - 1 ? this.f29769e : this.f29766b[(i14 * 5) + 4];
        }
    }

    public final void g() {
        if (!(this.f29776l > 0)) {
            z5.d("Unbalanced begin/end empty");
        }
        this.f29776l--;
    }

    public final void g0() {
        if (this.f29776l <= 0) {
            if (!((this.f29766b[(this.f29772h * 5) + 1] & 1073741824) != 0)) {
                z5.d("Expected a node group");
            }
            f0();
        }
    }

    public final void h() {
        if (this.f29776l == 0) {
            if (!(this.f29772h == this.f29773i)) {
                j0.d("endGroup() not called at the end of a group");
            }
            int[] iArr = this.f29766b;
            int i10 = iArr[(this.f29774j * 5) + 2];
            this.f29774j = i10;
            this.f29773i = i10 < 0 ? this.f29767c : p.Q(iArr, i10) + i10;
            int iJ = this.f29775k.j();
            if (iJ < 0) {
                this.f29777m = 0;
                this.f29778n = 0;
            } else {
                this.f29777m = iJ;
                this.f29778n = i10 >= this.f29767c - 1 ? this.f29769e : this.f29766b[((i10 + 1) * 5) + 4];
            }
        }
    }

    @qd.l
    public final List<i> i() {
        ArrayList arrayList = new ArrayList();
        if (this.f29776l <= 0) {
            int i10 = 0;
            int iQ = this.f29772h;
            while (true) {
                int i11 = i10;
                if (iQ >= this.f29773i) {
                    break;
                }
                int[] iArr = this.f29766b;
                int i12 = iQ * 5;
                int i13 = iArr[i12];
                Object objW = W(iArr, iQ);
                int i14 = 1;
                int i15 = this.f29766b[i12 + 1];
                if ((1073741824 & i15) == 0) {
                    i14 = i15 & 67108863;
                }
                i10 = i11 + 1;
                arrayList.add(new i(i13, objW, iQ, i14, i11));
                iQ += p.Q(this.f29766b, iQ);
            }
        }
        return arrayList;
    }

    @qd.m
    public final Object j(int i10) {
        int i11 = this.f29777m + i10;
        return i11 < this.f29778n ? this.f29768d[i11] : h0.f30440a.a();
    }

    public final boolean k() {
        return this.f29771g;
    }

    public final int l() {
        return this.f29773i;
    }

    public final int m() {
        return this.f29772h;
    }

    @qd.m
    public final Object n() {
        int i10 = this.f29772h;
        if (i10 < this.f29773i) {
            return c(this.f29766b, i10);
        }
        return 0;
    }

    public final int o() {
        return this.f29773i;
    }

    public final int p() {
        int i10 = this.f29772h;
        if (i10 < this.f29773i) {
            return this.f29766b[i10 * 5];
        }
        return 0;
    }

    @qd.m
    public final Object q() {
        int i10 = this.f29772h;
        if (i10 < this.f29773i) {
            return U(this.f29766b, i10);
        }
        return null;
    }

    @qd.m
    public final Object r() {
        int i10 = this.f29772h;
        if (i10 < this.f29773i) {
            return W(this.f29766b, i10);
        }
        return null;
    }

    public final int s() {
        return p.Q(this.f29766b, this.f29772h);
    }

    public final int t() {
        int i10 = this.f29772h;
        int iM0 = p.m0(this.f29766b, i10);
        int i11 = i10 + 1;
        return (i11 < this.f29767c ? this.f29766b[(i11 * 5) + 4] : this.f29769e) - iM0;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SlotReader(current=");
        sb2.append(this.f29772h);
        sb2.append(", key=");
        sb2.append(p());
        sb2.append(", parent=");
        sb2.append(this.f29774j);
        sb2.append(", end=");
        return androidx.collection.j0.a(sb2, this.f29773i, ')');
    }

    public final int u() {
        return this.f29777m - p.m0(this.f29766b, this.f29774j);
    }

    public final boolean v() {
        return this.f29779o;
    }

    public final boolean w() {
        int i10 = this.f29772h;
        return i10 < this.f29773i && (this.f29766b[(i10 * 5) + 1] & 536870912) != 0;
    }

    public final boolean x() {
        return this.f29776l > 0;
    }

    public final int y() {
        return this.f29766b[(this.f29772h * 5) + 1] & 67108863;
    }

    public final int z() {
        return this.f29774j;
    }
}