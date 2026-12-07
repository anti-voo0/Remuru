package androidx.compose.runtime.composer.linkbuffer;

import androidx.collection.b2;
import androidx.collection.t0;
import androidx.compose.runtime.t3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTableAddresSpace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b#\u001a \u0010\u0004\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\u0006\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0005\u001a \u0010\u0007\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\b¢\u0006\u0004\b\u0007\u0010\u0005\u001a \u0010\b\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\b¢\u0006\u0004\b\b\u0010\u0005\u001a \u0010\t\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\b¢\u0006\u0004\b\t\u0010\u0005\u001a \u0010\n\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\b¢\u0006\u0004\b\n\u0010\u0005\u001a(\u0010\r\u001a\u00020\f*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\r\u0010\u000e\u001a(\u0010\u000f\u001a\u00020\f*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u000f\u0010\u000e\u001a(\u0010\u0010\u001a\u00020\f*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0010\u0010\u000e\u001a(\u0010\u0011\u001a\u00020\f*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0011\u0010\u000e\u001a(\u0010\u0012\u001a\u00020\f*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0012\u0010\u000e\u001a \u0010\u0013\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\b¢\u0006\u0004\b\u0013\u0010\u0005\u001a \u0010\u0014\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\b¢\u0006\u0004\b\u0014\u0010\u0005\u001a(\u0010\u0015\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a(\u0010\u0017\u001a\u00020\f*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0017\u0010\u000e\u001a4\u0010\u001d\u001a\u00020\f*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\n\u0010\u001b\u001a\u00060\u0001j\u0002`\u001a2\n\u0010\u001c\u001a\u00060\u0001j\u0002`\u001aH\u0082\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b \u0010!\u001a\u001d\u0010#\u001a\u00020\f*\u0004\u0018\u00010\u00002\u0006\u0010\"\u001a\u00020\u0001H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010\u001f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b%\u0010&\u001a9\u0010+\u001a\u00060\u0001j\u0002`\u0002*\u0004\u0018\u00010\u00002\u0006\u0010'\u001a\u00020\u00012\n\u0010(\u001a\u00060\u0001j\u0002`\u00022\n\u0010*\u001a\u00060\u0001j\u0002`)H\u0002¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010-\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b-\u0010.\u001a\u001c\u00101\u001a\u00020\u00012\n\u00100\u001a\u00060\u0001j\u0002`/H\u0080\b¢\u0006\u0004\b1\u00102\u001a\u001c\u00103\u001a\u00020\u00012\n\u00100\u001a\u00060\u0001j\u0002`/H\u0080\b¢\u0006\u0004\b3\u00102\u001a\u0018\u00106\u001a\u0002052\u0006\u00104\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b6\u00107\u001a#\u00108\u001a\u00020\u00012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u001a2\u0006\u00104\u001a\u00020\u0001H\u0000¢\u0006\u0004\b8\u00109\u001a7\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?*\u00020:2\n\u0010;\u001a\u00060\u0001j\u0002`\u00022\b\u0010<\u001a\u0004\u0018\u00010\u00192\u0006\u0010>\u001a\u00020=H\u0000¢\u0006\u0004\bA\u0010B\u001a,\u0010C\u001a\u000205*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u0001H\u0082\b¢\u0006\u0004\bC\u0010D\u001a\u0019\u0010E\u001a\u0002052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\bE\u0010F\"\u0014\u0010I\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\bG\u0010H\"\u0014\u0010K\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\bJ\u0010H\"\u0014\u0010M\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\bL\u0010H\"\u0014\u0010O\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bN\u0010H\"\u0014\u0010Q\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bP\u0010H\"\u0014\u0010S\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bR\u0010H\"\u0014\u0010T\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010H\"\u0014\u0010U\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010H\"\u0014\u0010V\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010H\"\u0014\u0010W\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b+\u0010H\"\u0014\u0010X\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010H\"\u0014\u0010Y\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010H\"\u0014\u0010Z\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010H\"\u0014\u0010[\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010H\"\u0014\u0010\\\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010H\"\u0014\u0010]\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010H\"\u0014\u0010_\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010^*\f\b\u0000\u0010`\"\u00020\u00012\u00020\u0001*\f\b\u0000\u0010a\"\u00020\u00012\u00020\u0001*\f\b\u0000\u0010b\"\u00020\u00012\u00020\u0001¨\u0006c"}, d2 = {"", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "address", "q", "([II)I", "s", "v", "k", "o", "x", "value", "", "r", "([III)V", "t", "w", "l", "p", "u", "m", "n", "([III)I", "y", "", "", "Landroidx/compose/runtime/composer/linkbuffer/SlotAddress;", "start", "end", "i", "([Ljava/lang/Object;II)V", "capacity", "C", "(I)[I", "offset", "z", "([II)V", "D", "(I)[Ljava/lang/Object;", "key", "parent", "Landroidx/compose/runtime/composer/linkbuffer/GroupFlags;", "flags", "j", "([IIII)I", "H", "([I)I", "Landroidx/compose/runtime/composer/linkbuffer/SlotRange;", "slotRange", "E", "(I)I", "G", "size", "", "A", "(I)Z", "F", "(II)I", "Landroidx/compose/runtime/composer/linkbuffer/t;", "group", "child", "Landroidx/compose/runtime/tooling/b;", "traceBuilder", "", "Landroidx/compose/runtime/tooling/d;", "h", "(Landroidx/compose/runtime/composer/linkbuffer/t;ILjava/lang/Object;Landroidx/compose/runtime/tooling/b;)Ljava/util/List;", "g", "([Ljava/lang/Object;II)Z", "B", "(Ljava/lang/Object;)Z", "a", "I", "NULL_ADDRESS", "b", "LAZY_ADDRESS", "c", "SLOT_TABLE_GROUP_SIZE", "d", "SLOT_TABLE_GROUP_KEY_OFFSET", "e", "SLOT_TABLE_GROUP_NEXT_OFFSET", "f", "SLOT_TABLE_GROUP_PARENT_OFFSET", "SLOT_TABLE_GROUP_CHILD_OFFSET", "SLOT_TABLE_GROUP_FLAGS_OFFSET", "SLOT_TABLE_GROUP_SLOTS_OFFSET", "SLOT_TABLE_SLOT_SHIFT", "SLOT_TABLE_SLOT_SMALL_SIZE_MASK", "SLOT_TABLE_SLOT_LARGE_SENTINEL", "SLOT_TABLE_SLOT_MAX_SMALL_SIZE", "SLOT_TABLE_SLOT_MOVE_BUFFER_SIZE", "SLOT_TABLE_INITIAL_GROUPS_SIZE", "SLOT_TABLE_INITIAL_SLOTS_SIZE", "Ljava/lang/Object;", "Unallocated", "GroupAddress", "SlotAddress", "SlotRange", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTableAddresSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 2 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 3 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1132:1\n958#1:1133\n958#1:1137\n958#1:1139\n980#1,2:1141\n968#1,2:1143\n968#1,2:1145\n976#1,2:1147\n955#1:1150\n949#1:1151\n949#1:1152\n968#1,2:1153\n976#1,2:1155\n964#1,2:1157\n972#1,2:1159\n968#1,2:1161\n976#1,2:1163\n980#1,2:1165\n996#1,2:1167\n949#1:1169\n949#1:1170\n952#1:1178\n958#1:1181\n961#1:1183\n1077#1:1184\n946#1:1186\n952#1:1188\n114#2:1134\n124#2:1136\n124#2:1138\n133#2:1140\n169#2:1185\n529#3:1135\n529#3:1182\n1#4:1149\n530#5,7:1171\n537#5,2:1179\n539#5:1187\n541#5:1189\n542#5:1194\n1395#6,4:1190\n*S KotlinDebug\n*F\n+ 1 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n984#1:1133\n987#1:1137\n990#1:1139\n991#1:1141,2\n1006#1:1143,2\n1015#1:1145,2\n1016#1:1147,2\n1042#1:1150\n1044#1:1151\n1046#1:1152\n1046#1:1153,2\n1049#1:1155,2\n1053#1:1157,2\n1054#1:1159,2\n1055#1:1161,2\n1056#1:1163,2\n1057#1:1165,2\n1058#1:1167,2\n1063#1:1169\n1068#1:1170\n1098#1:1178\n1099#1:1181\n1103#1:1183\n1103#1:1184\n1107#1:1186\n1098#1:1188\n984#1:1134\n984#1:1136\n987#1:1138\n990#1:1140\n1103#1:1185\n984#1:1135\n1101#1:1182\n1098#1:1171,7\n1098#1:1179,2\n1098#1:1187\n1098#1:1189\n1098#1:1194\n1098#1:1190,4\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f30158a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30159b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30160c = 6;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f30161d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f30162e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f30163f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f30164g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f30165h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f30166i = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f30167j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f30168k = 15;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f30169l = 15;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f30170m = 15;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f30171n = 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f30172o = 768;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f30173p = 256;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final Object f30174q = new a();

    /* JADX INFO: compiled from: SlotTableAddresSpace.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/runtime/composer/linkbuffer/s$a", "", "", "toString", "()Ljava/lang/String;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        a() {
        }

        public String toString() {
            return "Unallocated";
        }
    }

    public static final boolean A(int i10) {
        return i10 > 15;
    }

    public static final boolean B(@qd.m Object obj) {
        return Intrinsics.g(obj, f30174q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int[] C(int i10) {
        int[] iArr = new int[i10];
        iArr[1] = -1;
        z(iArr, 6);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] D(int i10) {
        Object[] objArr = new Object[i10];
        ArraysKt.V1(objArr, f30174q, 0, 0, 6, null);
        return objArr;
    }

    public static final int E(int i10) {
        return i10 >> 4;
    }

    public static final int F(int i10, int i11) {
        return (i10 << 4) | (i11 <= 15 ? i11 - 1 : 15);
    }

    public static final int G(int i10) {
        return (i10 & 15) + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int H(int[] iArr) {
        int i10 = iArr[1];
        b2 b2VarK = t0.k();
        while (i10 >= 1) {
            if (!b2VarK.d(i10)) {
                b2VarK.G(i10);
                int i11 = iArr[i10 + 1];
                if (i11 == -1) {
                    break;
                }
                if (i11 % 6 != 0 || i11 < 0) {
                    throw new IllegalStateException(("Invalid free link at " + i10).toString());
                }
                i10 = i11;
            } else {
                throw new IllegalStateException(("Loop at " + i10).toString());
            }
        }
        return b2VarK.f6190d;
    }

    private static final boolean g(Object[] objArr, int i10, int i11) {
        int i12 = i11 + i10;
        if (i12 >= objArr.length) {
            return false;
        }
        while (i10 < i12) {
            if (objArr[i10] != f30174q) {
                return false;
            }
            i10++;
        }
        return true;
    }

    @qd.l
    public static final List<androidx.compose.runtime.tooling.d> h(@qd.l t tVar, int i10, @qd.m Object obj, @qd.l androidx.compose.runtime.tooling.b bVar) {
        int[] iArrP = tVar.p();
        int i11 = i10;
        while (i11 > 0) {
            int i12 = tVar.p()[i11 + 4];
            bVar.f(tVar.p()[i11], (i12 & 16777216) == 16777216 ? tVar.r()[Integer.bitCount(i12 & 8388608) + (tVar.p()[i11 + 5] >> 4)] : null, tVar.R(i11), obj);
            obj = tVar.e(i11);
            i11 = iArrP[i11 + 2];
        }
        if (!(i11 != 0)) {
            t3.a("Traversing parent of group not in the slot table: ", i10);
        }
        return bVar.i();
    }

    private static final void i(Object[] objArr, int i10, int i11) {
        if (i11 == i10 + 1) {
            objArr[i10] = f30174q;
        } else {
            ArraysKt.M1(objArr, f30174q, i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(int[] iArr, int i10, int i11, int i12) {
        if (iArr == null || iArr.length < 6) {
            return -1;
        }
        int i13 = iArr[3];
        if (i13 >= iArr.length) {
            i13 = iArr[1];
            if (i13 < 0) {
                return -1;
            }
            iArr[1] = iArr[i13 + 1];
        } else {
            iArr[3] = i13 + 6;
        }
        iArr[i13] = i10;
        iArr[i13 + 2] = i11;
        iArr[i13 + 1] = -1;
        iArr[i13 + 3] = -1;
        iArr[i13 + 4] = i12;
        iArr[i13 + 5] = -1;
        return i13;
    }

    public static final int k(@qd.l int[] iArr, int i10) {
        return iArr[i10 + 3];
    }

    public static final void l(@qd.l int[] iArr, int i10, int i11) {
        iArr[i10 + 3] = i11;
    }

    public static final int m(@qd.l int[] iArr, int i10) {
        return iArr[i10 + 4] & g.f30058e;
    }

    public static final int n(@qd.l int[] iArr, int i10, int i11) {
        int i12 = i10 + 4;
        int i13 = i11 | (iArr[i12] & (-8388608));
        iArr[i12] = i13;
        return i13;
    }

    public static final int o(@qd.l int[] iArr, int i10) {
        return iArr[i10 + 4];
    }

    public static final void p(@qd.l int[] iArr, int i10, int i11) {
        iArr[i10 + 4] = i11;
    }

    public static final int q(@qd.l int[] iArr, int i10) {
        return iArr[i10];
    }

    public static final void r(@qd.l int[] iArr, int i10, int i11) {
        iArr[i10] = i11;
    }

    public static final int s(@qd.l int[] iArr, int i10) {
        return iArr[i10 + 1];
    }

    public static final void t(@qd.l int[] iArr, int i10, int i11) {
        iArr[i10 + 1] = i11;
    }

    public static final int u(@qd.l int[] iArr, int i10) {
        int i11 = iArr[i10 + 4];
        if ((i11 & 8388608) == 8388608) {
            return 1;
        }
        return i11 & g.f30058e;
    }

    public static final int v(@qd.l int[] iArr, int i10) {
        return iArr[i10 + 2];
    }

    public static final void w(@qd.l int[] iArr, int i10, int i11) {
        iArr[i10 + 2] = i11;
    }

    public static final int x(@qd.l int[] iArr, int i10) {
        return iArr[i10 + 5];
    }

    public static final void y(@qd.l int[] iArr, int i10, int i11) {
        iArr[i10 + 5] = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(int[] iArr, int i10) {
        if (iArr == null) {
            return;
        }
        iArr[1] = -1;
        iArr[3] = i10;
    }
}