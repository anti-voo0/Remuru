package androidx.compose.foundation.text.input.internal;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntIntervalTree.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0001\u0018\u0000 8*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\fB\u0019\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u0011H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014J6\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u0011H\u0082\b¢\u0006\u0004\b\u0015\u0010\u0014J'\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\u001cJ\u000f\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010\u0010J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\u001fJ\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010&J\u0017\u0010\u0001\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0001\u0010&J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010&J\u0011\u0010)\u001a\u00020\u000b*\u00020\u000b¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u00020\u000b*\u00020\u000b¢\u0006\u0004\b+\u0010*J!\u0010,\u001a\u00020\u0019*\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-Jj\u00101\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062K\u0010\u0012\u001aG\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u000e0.¢\u0006\u0004\b1\u00102JZ\u00103\u001a\u00020\u000e2K\u0010\u0012\u001aG\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u000e0.¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u000e¢\u0006\u0004\b5\u0010\u0010J4\u00107\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0011H\u0086\b¢\u0006\u0004\b7\u0010\u0014J%\u00108\u001a\u00020\u00192\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b8\u00109J%\u0010:\u001a\u00020\u00192\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b:\u00109J\u001a\u0010<\u001a\u00020\u00192\b\u0010;\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010?J\u0013\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0019¢\u0006\u0004\bB\u0010CJ\u001d\u0010F\u001a\u00020\u000e*\u00060Dj\u0002`E2\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\bF\u0010GJ\u0015\u0010H\u001a\u00020\u000b*\u00060Dj\u0002`E¢\u0006\u0004\bH\u0010IR\u001c\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010)R\"\u0010V\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010)\u001a\u0004\bT\u0010?\"\u0004\bU\u0010&R\u0017\u0010Y\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bW\u0010)\u001a\u0004\bX\u0010?R\u001e\u0010[\u001a\n\u0018\u00010Dj\u0004\u0018\u0001`E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ZR\u001a\u0010\t\u001a\u0004\u0018\u00018\u0000*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010?R\u0018\u0010b\u001a\u00060Dj\u0002`E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR0\u0010\n\u001a\u00060\u0006j\u0002`c*\u00020\u000b2\n\u0010d\u001a\u00060\u0006j\u0002`c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010*\"\u0004\bf\u0010\u001fR(\u0010i\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010d\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010*\"\u0004\bh\u0010\u001fR(\u0010l\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010d\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010*\"\u0004\bk\u0010\u001fR(\u0010o\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010d\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010*\"\u0004\bn\u0010\u001fR(\u0010\u0007\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010d\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bp\u0010*\"\u0004\bq\u0010\u001fR(\u0010\b\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010d\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010*\"\u0004\bs\u0010\u001fR(\u0010v\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010d\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010*\"\u0004\bu\u0010\u001fR(\u0010y\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010d\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u0010*\"\u0004\bx\u0010\u001f¨\u0006z"}, d2 = {"Landroidx/compose/foundation/text/input/internal/w3;", "T", "", "source", "<init>", "(Landroidx/compose/foundation/text/input/internal/w3;)V", "", "start", "end", "item", "color", "Landroidx/compose/foundation/text/input/internal/m4;", "a", "(IILjava/lang/Object;I)I", "", "h", "()V", "Lkotlin/Function1;", "block", "q", "(IILkotlin/jvm/functions/Function1;)V", "s", "n", "(Ljava/lang/Object;II)I", "target", "", "cleanUp", "Q", "(IZ)V", "replacement", "d0", "(II)V", "node", "m", "j", "targetParent", "N", "O", "(I)V", "S", "e0", "I", "(I)I", "K", "L", "(III)Z", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "p", "(IILkotlin/jvm/functions/Function3;)V", "o", "(Lkotlin/jvm/functions/Function3;)V", "k", "mapper", "J", "g", "(Ljava/lang/Object;II)Z", "P", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "l", "()Landroidx/compose/foundation/text/input/internal/w3;", "H", "()Z", "Landroidx/collection/y1;", "Landroidx/compose/foundation/text/input/internal/NodeList;", "f", "(Landroidx/collection/y1;I)V", "M", "(Landroidx/collection/y1;)I", "", "Ljava/util/List;", "items", "Landroidx/collection/f2;", "b", "Landroidx/collection/f2;", "nodeInfo", "c", "deletedNodeCount", "d", "C", "b0", "root", "e", "F", "terminator", "Landroidx/collection/y1;", "_tempArray", "w", "(I)Ljava/lang/Object;", "G", "totalNodeCount", "E", "()Landroidx/collection/y1;", "tempArray", "Landroidx/compose/foundation/text/input/internal/TreeColor;", "value", "u", "U", "A", "Z", "parent", "x", "W", "left", "B", "a0", "right", "D", "c0", "v", "V", "z", "Y", "min", "y", "X", "max", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nIntIntervalTree.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntIntervalTree.kt\nandroidx/compose/foundation/text/input/internal/IntIntervalTree\n+ 2 LongList.kt\nandroidx/collection/LongList\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 LongList.kt\nandroidx/collection/MutableLongList\n+ 5 LongList.kt\nandroidx/collection/LongListKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,1049:1\n373#1:1083\n396#1,20:1084\n374#1,5:1104\n419#1,21:1109\n379#1:1130\n396#1,44:1155\n396#1,44:1199\n65#2:1050\n65#2:1078\n65#2:1082\n65#2:1137\n65#2:1138\n65#2:1140\n65#2:1154\n65#2:1250\n65#2:1253\n1#3:1051\n655#4:1052\n908#5:1053\n85#6:1054\n90#6:1055\n80#6:1056\n90#6:1057\n85#6:1058\n80#6:1059\n85#6:1060\n90#6:1061\n80#6:1062\n90#6:1063\n85#6:1064\n80#6:1065\n85#6:1066\n90#6:1067\n80#6:1068\n90#6:1069\n85#6:1070\n80#6:1071\n85#6:1072\n90#6:1073\n80#6:1074\n90#6:1075\n85#6:1076\n80#6:1077\n80#6:1079\n80#6:1080\n80#6:1081\n85#6:1139\n85#6:1141\n85#6:1142\n90#6:1143\n80#6:1144\n85#6:1145\n90#6:1146\n80#6:1147\n85#6:1148\n90#6:1149\n80#6:1150\n85#6:1151\n90#6:1152\n80#6:1153\n85#6:1251\n85#6:1252\n237#7,6:1131\n237#7,6:1243\n366#7:1249\n65#7:1254\n*S KotlinDebug\n*F\n+ 1 IntIntervalTree.kt\nandroidx/compose/foundation/text/input/internal/IntIntervalTree\n*L\n253#1:1083\n253#1:1084,20\n253#1:1104,5\n253#1:1109,21\n253#1:1130\n373#1:1155,44\n467#1:1199,44\n229#1:1050\n181#1:1078\n202#1:1082\n277#1:1137\n295#1:1138\n321#1:1140\n357#1:1154\n933#1:1250\n960#1:1253\n229#1:1052\n235#1:1053\n82#1:1054\n85#1:1055\n85#1:1056\n90#1:1057\n93#1:1058\n93#1:1059\n98#1:1060\n101#1:1061\n101#1:1062\n106#1:1063\n109#1:1064\n109#1:1065\n114#1:1066\n116#1:1067\n116#1:1068\n121#1:1069\n123#1:1070\n123#1:1071\n128#1:1072\n130#1:1073\n130#1:1074\n135#1:1075\n137#1:1076\n137#1:1077\n183#1:1079\n187#1:1080\n189#1:1081\n308#1:1139\n322#1:1141\n329#1:1142\n330#1:1143\n331#1:1144\n334#1:1145\n335#1:1146\n336#1:1147\n344#1:1148\n345#1:1149\n346#1:1150\n349#1:1151\n350#1:1152\n351#1:1153\n934#1:1251\n939#1:1252\n256#1:1131,6\n482#1:1243,6\n557#1:1249\n990#1:1254\n*E\n"})
public final class w3<T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f14535g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f14536h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f14537i = 64;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f14538j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f14539k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f14540l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f14541m = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f14542n = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<T> f14543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.collection.f2 f14544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f14547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private androidx.collection.y1 f14548f;

    /* JADX INFO: compiled from: IntIntervalTree.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/text/input/internal/w3$a;", "", "<init>", "()V", "", "NODE_CLEANUP_SIZE_THRESHOLD", "I", "COLOR_PARENT", "LEFT_RIGHT", "START_END", "MIN_MAX", "STRIDE", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w3() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.collection.y1 E() {
        androidx.collection.y1 y1Var = this.f14548f;
        if (y1Var != null) {
            return y1Var;
        }
        androidx.collection.y1 y1Var2 = new androidx.collection.y1(0, 1, null);
        this.f14548f = y1Var2;
        return y1Var2;
    }

    private final int G() {
        return this.f14544b.f6295b / 4;
    }

    private final void N(int i10, int i11) {
        int iA;
        while (i10 != this.f14546d && u(i10) == 1) {
            if (i10 == x(i11)) {
                int iB = B(i11);
                if (u(iB) == 0) {
                    U(iB, 1);
                    U(i11, 0);
                    S(i11);
                    iB = B(i11);
                }
                if (u(x(iB)) == 1 && u(B(iB)) == 1) {
                    U(iB, 0);
                    iA = A(i11);
                    int i12 = i11;
                    i11 = iA;
                    i10 = i12;
                } else {
                    if (u(B(iB)) == 1) {
                        U(x(iB), 1);
                        U(iB, 0);
                        T(iB);
                        iB = B(i11);
                    }
                    U(iB, u(i11));
                    U(i11, 1);
                    U(B(iB), 1);
                    S(i11);
                    i10 = this.f14546d;
                }
            } else {
                int iX = x(i11);
                if (u(iX) == 0) {
                    U(iX, 1);
                    U(i11, 0);
                    T(i11);
                    iX = x(i11);
                }
                if (u(B(iX)) == 1 && u(x(iX)) == 1) {
                    U(iX, 0);
                    iA = A(i11);
                    int i122 = i11;
                    i11 = iA;
                    i10 = i122;
                } else {
                    if (u(x(iX)) == 1) {
                        U(B(iX), 1);
                        U(iX, 0);
                        S(iX);
                        iX = x(i11);
                    }
                    U(iX, u(i11));
                    U(i11, 1);
                    U(x(iX), 1);
                    T(i11);
                    i10 = this.f14546d;
                }
            }
        }
        U(i10, 1);
    }

    private final void O(int i10) {
        while (i10 != this.f14546d && u(A(i10)) == 0) {
            int iA = A(A(i10));
            if (A(i10) == x(iA)) {
                int iB = B(iA);
                if (u(iB) == 0) {
                    U(iB, 1);
                    U(A(i10), 1);
                    U(iA, 0);
                    i10 = iA;
                } else {
                    if (i10 == B(A(i10))) {
                        i10 = A(i10);
                        S(i10);
                    }
                    U(A(i10), 1);
                    U(iA, 0);
                    T(iA);
                }
            } else {
                int iX = x(iA);
                if (u(iX) == 0) {
                    U(iX, 1);
                    U(A(i10), 1);
                    U(iA, 0);
                    i10 = iA;
                } else {
                    if (i10 == x(A(i10))) {
                        i10 = A(i10);
                        T(i10);
                    }
                    U(A(i10), 1);
                    U(iA, 0);
                    S(iA);
                }
            }
        }
        U(this.f14546d, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(int i10, boolean z10) {
        int iA;
        int iX;
        int iA2;
        int iU = u(i10);
        if (x(i10) == this.f14547e) {
            iX = B(i10);
            iA2 = A(i10);
            d0(i10, B(i10));
        } else if (B(i10) == this.f14547e) {
            iX = x(i10);
            iA2 = A(i10);
            d0(i10, x(i10));
        } else {
            int I = I(B(i10));
            int iU2 = u(I);
            int iB = B(I);
            if (A(I) == i10) {
                iA = I;
            } else {
                iA = A(I);
                d0(I, B(I));
                a0(I, B(i10));
                Z(B(I), I);
            }
            d0(i10, I);
            W(I, x(i10));
            Z(x(I), I);
            U(I, u(i10));
            Y(I, z(i10));
            X(I, y(i10));
            iU = iU2;
            iX = iB;
            iA2 = iA;
        }
        e0(iA2);
        if (iU == 1) {
            N(iX, iA2);
        }
        m(i10, z10);
    }

    static /* synthetic */ void R(w3 w3Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        w3Var.Q(i10, z10);
    }

    private final void S(int i10) {
        int iB = B(i10);
        a0(i10, x(iB));
        if (x(iB) != this.f14547e) {
            Z(x(iB), i10);
        }
        Z(iB, A(i10));
        if (A(i10) == this.f14547e) {
            this.f14546d = iB;
        } else if (x(A(i10)) == i10) {
            W(A(i10), iB);
        } else {
            a0(A(i10), iB);
        }
        W(iB, i10);
        Z(i10, iB);
        e0(i10);
    }

    private final void T(int i10) {
        int iX = x(i10);
        W(i10, B(iX));
        if (B(iX) != this.f14547e) {
            Z(B(iX), i10);
        }
        Z(iX, A(i10));
        if (A(i10) == this.f14547e) {
            this.f14546d = iX;
        } else if (B(A(i10)) == i10) {
            a0(A(i10), iX);
        } else {
            W(A(i10), iX);
        }
        a0(iX, i10);
        Z(i10, iX);
        e0(i10);
    }

    private final int a(int i10, int i11, T t10, int i12) {
        androidx.collection.f2 f2Var = this.f14544b;
        int i13 = f2Var.f6295b;
        f2Var.b0((((long) i12) << 32) | (((long) 0) & 4294967295L));
        this.f14544b.b0(0L);
        long j10 = (((long) i11) & 4294967295L) | (((long) i10) << 32);
        this.f14544b.b0(j10);
        this.f14544b.b0(j10);
        this.f14543a.add(t10);
        return i13;
    }

    static /* synthetic */ int b(w3 w3Var, int i10, int i11, Object obj, int i12, int i13, Object obj2) {
        if ((i13 & 8) != 0) {
            i12 = 0;
        }
        return w3Var.a(i10, i11, obj, i12);
    }

    private final void d0(int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (A(i10) == this.f14547e) {
            this.f14546d = i11;
        } else if (i10 == x(A(i10))) {
            W(A(i10), i11);
        } else {
            a0(A(i10), i11);
        }
        if (i11 == this.f14547e) {
            return;
        }
        Z(i11, A(i10));
    }

    private final void e0(int i10) {
        while (i10 != this.f14547e) {
            Y(i10, Math.min(D(i10), Math.min(z(x(i10)), z(B(i10)))));
            X(i10, Math.max(v(i10), Math.max(y(x(i10)), y(B(i10)))));
            i10 = A(i10);
        }
    }

    private final void h() {
        int i10;
        char c10;
        int i11;
        char c11;
        int i12;
        if (this.f14545c == 0) {
            return;
        }
        androidx.collection.y1 y1VarE = E();
        y1VarE.h0(G());
        int iG = G();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i10 = 2;
            c10 = StringUtil.SPACE;
            i11 = 4;
            if (i13 >= iG) {
                break;
            }
            if (((int) (this.f14544b.w(i13 * 4) >> 32)) == 2) {
                i14++;
            }
            y1VarE.b0((i13 - i14) * 4);
            i13++;
        }
        this.f14546d = y1VarE.w(this.f14546d / 4);
        int i15 = 4;
        int i16 = 4;
        while (true) {
            androidx.collection.f2 f2Var = this.f14544b;
            int i17 = f2Var.f6295b;
            if (i15 >= i17) {
                f2Var.t0(i16, i17);
                List<T> list = this.f14543a;
                list.subList(list.size() - this.f14545c, this.f14543a.size()).clear();
                this.f14545c = 0;
                y1VarE.f6066b = 0;
                return;
            }
            if (((int) (f2Var.w(i15) >> c10)) == i10) {
                i15 += 4;
            } else {
                if (i16 != i15) {
                    long jW = this.f14544b.w(i15);
                    c11 = c10;
                    this.f14544b.w0(i16, (((long) y1VarE.w(((int) (jW & 4294967295L)) / i11)) & 4294967295L) | (((long) ((int) (jW >> c10))) << c10));
                    long jW2 = this.f14544b.w(i15 + 1);
                    i12 = i11;
                    this.f14544b.w0(i16 + 1, (((long) y1VarE.w(((int) (jW2 & 4294967295L)) / i11)) & 4294967295L) | (((long) y1VarE.w(((int) (jW2 >> c11)) / i11)) << c11));
                    androidx.collection.f2 f2Var2 = this.f14544b;
                    f2Var2.w0(i16 + 2, f2Var2.w(i15 + 2));
                    androidx.collection.f2 f2Var3 = this.f14544b;
                    f2Var3.w0(i16 + 3, f2Var3.w(i15 + 3));
                    List<T> list2 = this.f14543a;
                    list2.set(i16 / 4, list2.get(i15 / 4));
                } else {
                    c11 = c10;
                    i12 = i11;
                    long jW3 = this.f14544b.w(i15);
                    this.f14544b.w0(i16, (((long) ((int) (jW3 >> c11))) << c11) | (((long) y1VarE.w(((int) (jW3 & 4294967295L)) / i12)) & 4294967295L));
                    long jW4 = this.f14544b.w(i15 + 1);
                    this.f14544b.w0(i16 + 1, (((long) y1VarE.w(((int) (jW4 >> c11)) / i12)) << c11) | (((long) y1VarE.w(((int) (jW4 & 4294967295L)) / i12)) & 4294967295L));
                }
                i15 += 4;
                i16 += 4;
                i11 = i12;
                c10 = c11;
                i10 = 2;
            }
        }
    }

    private static final int i(androidx.collection.y1 y1Var, int i10) {
        return y1Var.w(i10 / 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (G() <= 64 || this.f14545c < G() / 2) {
            return;
        }
        h();
    }

    private final void m(int i10, boolean z10) {
        U(i10, 2);
        this.f14545c++;
        if (z10) {
            j();
        }
    }

    private final int n(T t10, int i10, int i11) {
        int iB;
        int iX;
        int i12 = this.f14546d;
        if (i12 == this.f14547e || y(i12) < i11 || z(this.f14546d) > i10) {
            return this.f14547e;
        }
        androidx.collection.y1 y1VarE = E();
        y1VarE.b0(this.f14546d);
        while (true) {
            int i13 = y1VarE.f6066b;
            if (i13 == 0) {
                return this.f14547e;
            }
            int iS0 = y1VarE.s0(i13 - 1);
            if (D(iS0) == i10 && v(iS0) == i11 && Intrinsics.g(w(iS0), t10)) {
                y1VarE.f6066b = 0;
                return iS0;
            }
            if (D(iS0) >= i10 && (iX = x(iS0)) != this.f14547e && y(iX) >= i11) {
                y1VarE.b0(iX);
            }
            if (D(iS0) <= i10 && (iB = B(iS0)) != this.f14547e && z(iB) <= i10 && y(iB) >= i11) {
                y1VarE.b0(iB);
            }
        }
    }

    private final void q(int i10, int i11, Function1<? super Integer, Unit> function1) {
        int i12 = this.f14546d;
        if (i12 != this.f14547e && y(i12) >= i10 && z(this.f14546d) <= i11) {
            int iA = this.f14546d;
            while (true) {
                char c10 = 0;
                while (iA != this.f14547e) {
                    if (c10 != 0) {
                        if (c10 == 1) {
                            if (L(iA, i10, i11)) {
                                function1.invoke(Integer.valueOf(iA));
                            }
                            if (B(iA) != this.f14547e && y(B(iA)) >= i10 && z(B(iA)) <= i11) {
                                iA = B(iA);
                            } else {
                                c10 = 2;
                            }
                        } else if (c10 == 2) {
                            if (A(iA) != this.f14547e) {
                                c10 = iA == x(A(iA)) ? (char) 1 : (char) 2;
                            }
                            iA = A(iA);
                        }
                    } else if (x(iA) != this.f14547e && y(x(iA)) >= i10) {
                        iA = x(iA);
                    } else {
                        c10 = 1;
                    }
                }
                return;
            }
        }
    }

    static void r(w3 w3Var, int i10, int i11, Function1 function1, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = i10;
        }
        int i13 = w3Var.f14546d;
        if (i13 != w3Var.f14547e && w3Var.y(i13) >= i10 && w3Var.z(w3Var.f14546d) <= i11) {
            int iA = w3Var.f14546d;
            while (true) {
                char c10 = 0;
                while (iA != w3Var.f14547e) {
                    if (c10 != 0) {
                        if (c10 == 1) {
                            if (w3Var.L(iA, i10, i11)) {
                                function1.invoke(Integer.valueOf(iA));
                            }
                            if (w3Var.B(iA) != w3Var.f14547e && w3Var.y(w3Var.B(iA)) >= i10 && w3Var.z(w3Var.B(iA)) <= i11) {
                                iA = w3Var.B(iA);
                            } else {
                                c10 = 2;
                            }
                        } else if (c10 == 2) {
                            if (w3Var.A(iA) != w3Var.f14547e) {
                                c10 = iA == w3Var.x(w3Var.A(iA)) ? (char) 1 : (char) 2;
                            }
                            iA = w3Var.A(iA);
                        }
                    } else if (w3Var.x(iA) != w3Var.f14547e && w3Var.y(w3Var.x(iA)) >= i10) {
                        iA = w3Var.x(iA);
                    } else {
                        c10 = 1;
                    }
                }
                return;
            }
        }
    }

    private final void s(int i10, int i11, Function1<? super Integer, Unit> function1) {
        int i12 = this.f14546d;
        if (i12 != this.f14547e && y(i12) >= i10 && z(this.f14546d) <= i11) {
            int iA = this.f14546d;
            while (true) {
                char c10 = 0;
                while (iA != this.f14547e) {
                    if (c10 != 0) {
                        if (c10 == 1) {
                            function1.invoke(Integer.valueOf(iA));
                            if (B(iA) != this.f14547e && y(B(iA)) >= i10 && z(B(iA)) <= i11) {
                                iA = B(iA);
                            } else {
                                c10 = 2;
                            }
                        } else if (c10 == 2) {
                            if (A(iA) != this.f14547e) {
                                c10 = iA == x(A(iA)) ? (char) 1 : (char) 2;
                            }
                            iA = A(iA);
                        }
                    } else if (x(iA) != this.f14547e && y(x(iA)) >= i10) {
                        iA = x(iA);
                    } else {
                        c10 = 1;
                    }
                }
                return;
            }
        }
    }

    static void t(w3 w3Var, int i10, int i11, Function1 function1, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = i10;
        }
        int i13 = w3Var.f14546d;
        if (i13 != w3Var.f14547e && w3Var.y(i13) >= i10 && w3Var.z(w3Var.f14546d) <= i11) {
            int iA = w3Var.f14546d;
            while (true) {
                char c10 = 0;
                while (iA != w3Var.f14547e) {
                    if (c10 != 0) {
                        if (c10 == 1) {
                            function1.invoke(Integer.valueOf(iA));
                            if (w3Var.B(iA) != w3Var.f14547e && w3Var.y(w3Var.B(iA)) >= i10 && w3Var.z(w3Var.B(iA)) <= i11) {
                                iA = w3Var.B(iA);
                            } else {
                                c10 = 2;
                            }
                        } else if (c10 == 2) {
                            if (w3Var.A(iA) != w3Var.f14547e) {
                                c10 = iA == w3Var.x(w3Var.A(iA)) ? (char) 1 : (char) 2;
                            }
                            iA = w3Var.A(iA);
                        }
                    } else if (w3Var.x(iA) != w3Var.f14547e && w3Var.y(w3Var.x(iA)) >= i10) {
                        iA = w3Var.x(iA);
                    } else {
                        c10 = 1;
                    }
                }
                return;
            }
        }
    }

    private final T w(int i10) {
        return this.f14543a.get(i10 / 4);
    }

    public final int A(int i10) {
        return (int) (this.f14544b.w(i10) & 4294967295L);
    }

    public final int B(int i10) {
        return (int) (this.f14544b.w(i10 + 1) & 4294967295L);
    }

    public final int C() {
        return this.f14546d;
    }

    public final int D(int i10) {
        return (int) (this.f14544b.w(i10 + 2) >> 32);
    }

    public final int F() {
        return this.f14547e;
    }

    public final boolean H() {
        return this.f14546d == this.f14547e;
    }

    public final int I(int i10) {
        while (x(i10) != this.f14547e) {
            i10 = x(i10);
        }
        return i10;
    }

    public final void J(int i10, int i11, @qd.l Function1<? super Integer, Integer> function1) {
        androidx.collection.y1 y1VarE = E();
        int i12 = this.f14546d;
        if (i12 != this.f14547e && y(i12) >= i10 && z(this.f14546d) <= i11) {
            int iA = this.f14546d;
            loop0: while (true) {
                char c10 = 0;
                while (iA != this.f14547e) {
                    if (c10 != 0) {
                        if (c10 == 1) {
                            c0(iA, function1.invoke(Integer.valueOf(D(iA))).intValue());
                            V(iA, function1.invoke(Integer.valueOf(v(iA))).intValue());
                            Y(iA, function1.invoke(Integer.valueOf(z(iA))).intValue());
                            X(iA, function1.invoke(Integer.valueOf(y(iA))).intValue());
                            if (v(iA) <= D(iA)) {
                                y1VarE.b0(iA);
                            }
                            if (B(iA) != this.f14547e && y(B(iA)) >= i10 && z(B(iA)) <= i11) {
                                iA = B(iA);
                            } else {
                                c10 = 2;
                            }
                        } else if (c10 == 2) {
                            if (A(iA) != this.f14547e) {
                                c10 = iA == x(A(iA)) ? (char) 1 : (char) 2;
                            }
                            iA = A(iA);
                        }
                    } else if (x(iA) != this.f14547e && y(x(iA)) >= i10) {
                        iA = x(iA);
                    } else {
                        c10 = 1;
                    }
                }
                break loop0;
            }
        }
        int[] iArr = y1VarE.f6065a;
        int i13 = y1VarE.f6066b;
        for (int i14 = 0; i14 < i13; i14++) {
            Q(iArr[i14], false);
        }
        y1VarE.f6066b = 0;
        j();
    }

    public final int K(int i10) {
        if (B(i10) != this.f14547e) {
            return I(B(i10));
        }
        int iA = A(i10);
        while (true) {
            int i11 = iA;
            int i12 = i10;
            i10 = i11;
            if (i10 == this.f14547e) {
                return i10;
            }
            if (i12 != B(i10)) {
                return i10;
            }
            iA = A(i10);
        }
    }

    public final boolean L(int i10, int i11, int i12) {
        return x3.a(i11, i12, D(i10), v(i10));
    }

    public final int M(@qd.l androidx.collection.y1 y1Var) {
        return y1Var.s0(y1Var.f6066b - 1);
    }

    public final boolean P(T t10, int i10, int i11) {
        int iN;
        if (i10 >= i11 || (iN = n(t10, i10, i11)) == this.f14547e) {
            return false;
        }
        R(this, iN, false, 2, null);
        return true;
    }

    public final void U(int i10, int i11) {
        androidx.collection.f2 f2Var = this.f14544b;
        f2Var.w0(i10, (((long) ((int) (f2Var.w(i10) & 4294967295L))) & 4294967295L) | (((long) i11) << 32));
    }

    public final void V(int i10, int i11) {
        androidx.collection.f2 f2Var = this.f14544b;
        int i12 = i10 + 2;
        f2Var.w0(i12, (((long) ((int) (f2Var.w(i12) >> 32))) << 32) | (((long) i11) & 4294967295L));
    }

    public final void W(int i10, int i11) {
        androidx.collection.f2 f2Var = this.f14544b;
        int i12 = i10 + 1;
        f2Var.w0(i12, (((long) ((int) (f2Var.w(i12) & 4294967295L))) & 4294967295L) | (((long) i11) << 32));
    }

    public final void X(int i10, int i11) {
        androidx.collection.f2 f2Var = this.f14544b;
        int i12 = i10 + 3;
        f2Var.w0(i12, (((long) ((int) (f2Var.w(i12) >> 32))) << 32) | (((long) i11) & 4294967295L));
    }

    public final void Y(int i10, int i11) {
        androidx.collection.f2 f2Var = this.f14544b;
        int i12 = i10 + 3;
        f2Var.w0(i12, (((long) ((int) (f2Var.w(i12) & 4294967295L))) & 4294967295L) | (((long) i11) << 32));
    }

    public final void Z(int i10, int i11) {
        androidx.collection.f2 f2Var = this.f14544b;
        f2Var.w0(i10, (((long) ((int) (f2Var.w(i10) >> 32))) << 32) | (((long) i11) & 4294967295L));
    }

    public final void a0(int i10, int i11) {
        androidx.collection.f2 f2Var = this.f14544b;
        int i12 = i10 + 1;
        f2Var.w0(i12, (((long) ((int) (f2Var.w(i12) >> 32))) << 32) | (((long) i11) & 4294967295L));
    }

    public final void b0(int i10) {
        this.f14546d = i10;
    }

    public final void c0(int i10, int i11) {
        androidx.collection.f2 f2Var = this.f14544b;
        int i12 = i10 + 2;
        f2Var.w0(i12, (((long) ((int) (f2Var.w(i12) & 4294967295L))) & 4294967295L) | (((long) i11) << 32));
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) obj;
        if (this.f14544b.w(this.f14546d + 3) != w3Var.f14544b.w(w3Var.f14546d + 3) || G() - this.f14545c != w3Var.G() - w3Var.f14545c) {
            return false;
        }
        int i10 = 4;
        int i11 = 4;
        while (true) {
            androidx.collection.f2 f2Var = this.f14544b;
            if (i10 >= f2Var.f6295b || i11 >= w3Var.f14544b.f6295b) {
                break;
            }
            if (((int) (f2Var.w(i10) >> 32)) == 2) {
                i10 += 4;
            } else {
                if (((int) (w3Var.f14544b.w(i11) >> 32)) != 2) {
                    if (this.f14544b.w(i10 + 2) != w3Var.f14544b.w(i11 + 2) || !Intrinsics.g(this.f14543a.get(i10 / 4), w3Var.f14543a.get(i11 / 4))) {
                        return false;
                    }
                    i10 += 4;
                }
                i11 += 4;
            }
        }
    }

    public final void f(@qd.l androidx.collection.y1 y1Var, int i10) {
        y1Var.b0(i10);
    }

    public final boolean g(T t10, int i10, int i11) {
        if (i10 >= i11 || n(t10, i10, i11) != this.f14547e) {
            return false;
        }
        int iA = a(i10, i11, t10, 0);
        int iX = this.f14546d;
        int i12 = this.f14547e;
        while (iX != this.f14547e) {
            i12 = iX;
            iX = D(iA) <= D(iX) ? x(iX) : B(iX);
        }
        Z(iA, i12);
        if (i12 == this.f14547e) {
            this.f14546d = iA;
        } else if (D(iA) <= D(i12)) {
            W(i12, iA);
        } else {
            a0(i12, iA);
        }
        e0(i12);
        O(iA);
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (int i10 = 4; i10 < this.f14544b.f6295b; i10 += 4) {
            if (u(i10) != 2) {
                int iV = (v(i10) + ((D(i10) + (iHashCode * 31)) * 31)) * 31;
                T tW = w(i10);
                iHashCode = iV + (tW != null ? tW.hashCode() : 0);
            }
        }
        return iHashCode;
    }

    public final void k() {
        this.f14546d = this.f14547e;
        androidx.collection.f2 f2Var = this.f14544b;
        f2Var.t0(4, f2Var.f6295b);
        List<T> list = this.f14543a;
        list.subList(1, list.size()).clear();
        this.f14545c = 0;
    }

    @qd.l
    public final w3<T> l() {
        h();
        return new w3<>(this);
    }

    public final void o(@qd.l Function3<? super T, ? super Integer, ? super Integer, Unit> function3) {
        if (this.f14546d == this.f14547e) {
            return;
        }
        for (int i10 = 4; i10 < this.f14544b.f6295b; i10 += 4) {
            if (u(i10) != 2) {
                int iD = D(i10);
                int iV = v(i10);
                T tW = w(i10);
                if (tW != null) {
                    function3.r(tW, Integer.valueOf(iD), Integer.valueOf(iV));
                }
            }
        }
    }

    public final void p(int i10, int i11, @qd.l Function3<? super T, ? super Integer, ? super Integer, Unit> function3) {
        androidx.collection.y1 y1VarE = E();
        int i12 = this.f14546d;
        if (i12 != this.f14547e && y(i12) >= i10 && z(this.f14546d) <= i11) {
            int iA = this.f14546d;
            loop0: while (true) {
                char c10 = 0;
                while (iA != this.f14547e) {
                    if (c10 != 0) {
                        if (c10 == 1) {
                            if (L(iA, i10, i11)) {
                                y1VarE.b0(iA);
                            }
                            if (B(iA) != this.f14547e && y(B(iA)) >= i10 && z(B(iA)) <= i11) {
                                iA = B(iA);
                            } else {
                                c10 = 2;
                            }
                        } else if (c10 == 2) {
                            if (A(iA) != this.f14547e) {
                                c10 = iA == x(A(iA)) ? (char) 1 : (char) 2;
                            }
                            iA = A(iA);
                        }
                    } else if (x(iA) != this.f14547e && y(x(iA)) >= i10) {
                        iA = x(iA);
                    } else {
                        c10 = 1;
                    }
                }
                break loop0;
            }
        }
        y1VarE.x0();
        int[] iArr = y1VarE.f6065a;
        int i13 = y1VarE.f6066b;
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = iArr[i14];
            T tW = w(i15);
            if (tW != null) {
                function3.r(tW, Integer.valueOf(D(i15)), Integer.valueOf(v(i15)));
            }
        }
        y1VarE.f6066b = 0;
    }

    public final int u(int i10) {
        return (int) (this.f14544b.w(i10) >> 32);
    }

    public final int v(int i10) {
        return (int) (this.f14544b.w(i10 + 2) & 4294967295L);
    }

    public final int x(int i10) {
        return (int) (this.f14544b.w(i10 + 1) >> 32);
    }

    public final int y(int i10) {
        return (int) (this.f14544b.w(i10 + 3) & 4294967295L);
    }

    public final int z(int i10) {
        return (int) (this.f14544b.w(i10 + 3) >> 32);
    }

    public w3(@qd.m w3<T> w3Var) {
        if (w3Var == null) {
            this.f14543a = new ArrayList();
            this.f14544b = new androidx.collection.f2(0, 1, null);
            int iA = a(Integer.MAX_VALUE, Integer.MIN_VALUE, null, 1);
            this.f14547e = iA;
            this.f14546d = iA;
            this.f14545c = 0;
            return;
        }
        this.f14543a = CollectionsKt.d6(w3Var.f14543a);
        androidx.collection.f2 f2Var = new androidx.collection.f2(w3Var.f14544b.f6295b, null);
        f2Var.c0(f2Var.f6295b, w3Var.f14544b);
        this.f14544b = f2Var;
        this.f14547e = w3Var.f14547e;
        this.f14546d = w3Var.f14546d;
        this.f14545c = w3Var.f14545c;
    }

    public /* synthetic */ w3(w3 w3Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : w3Var);
    }
}