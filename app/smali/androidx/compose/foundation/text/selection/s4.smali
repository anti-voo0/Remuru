.class public final Landroidx/compose/foundation/text/selection/s4;
.super Ljava/lang/Object;
.source "TextFieldSelectionManager.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1496:1\n823#1:1512\n853#1:1513\n872#1:1514\n823#1:1515\n853#1:1516\n872#1:1517\n85#2:1497\n117#2,2:1498\n85#2:1500\n117#2,2:1501\n85#2:1503\n117#2,2:1504\n85#2:1506\n117#2,2:1507\n85#2:1509\n117#2,2:1510\n1#3:1518\n30#4:1519\n30#4:1530\n30#4:1537\n53#5,3:1520\n53#5,3:1531\n70#5:1535\n53#5,3:1538\n70#5:1542\n60#5:1545\n60#5:1548\n70#5:1551\n614#6,7:1523\n69#7:1534\n69#7:1541\n65#7:1544\n65#7:1547\n69#7:1550\n23#8:1536\n23#8:1543\n23#8:1546\n23#8:1549\n23#8:1552\n118#9:1553\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n*L\n813#1:1512\n846#1:1513\n861#1:1514\n902#1:1515\n942#1:1516\n981#1:1517\n151#1:1497\n151#1:1498,2\n154#1:1500\n154#1:1501,2\n182#1:1503\n182#1:1504,2\n186#1:1506\n186#1:1507,2\n218#1:1509\n218#1:1510,2\n1047#1:1519\n1201#1:1530\n1211#1:1537\n1047#1:1520,3\n1201#1:1531,3\n1206#1:1535\n1211#1:1538,3\n1216#1:1542\n1218#1:1545\n1219#1:1548\n1222#1:1551\n1067#1:1523,7\n1206#1:1534\n1216#1:1541\n1218#1:1544\n1219#1:1547\n1222#1:1550\n1206#1:1536\n1216#1:1543\n1218#1:1546\n1219#1:1549\n1222#1:1552\n1222#1:1553\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008+\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018JI\u0010$\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000f2\u0008\u0010#\u001a\u0004\u0018\u00010\"H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010(\u001a\u00020\u00082\u0006\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u001f\u0010,\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020.H\u0000\u00a2\u0006\u0004\u00081\u00102J\u0019\u00104\u001a\u00020\u00082\u0008\u0008\u0002\u00103\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u00084\u0010\u0012J\u000f\u00105\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u00085\u00106J\u001b\u00108\u001a\u00020\u00082\n\u0008\u0002\u00107\u001a\u0004\u0018\u00010\u001bH\u0000\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010;\u001a\u00020\u00082\u0006\u0010:\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008;\u0010<J\u0017\u0010=\u001a\u00020\u00082\u0006\u0010:\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008=\u0010<J\u000f\u0010>\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008>\u00106J\u000f\u0010?\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008?\u0010@J\u0010\u0010A\u001a\u00020\u000fH\u0080\u0008\u00a2\u0006\u0004\u0008A\u0010@J\u0010\u0010B\u001a\u00020\u0008H\u0080@\u00a2\u0006\u0004\u0008B\u0010CJ\u000f\u0010D\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008D\u0010@J\u0010\u0010E\u001a\u00020\u000fH\u0080\u0008\u00a2\u0006\u0004\u0008E\u0010@J\u000f\u0010F\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008F\u0010@J\u0010\u0010G\u001a\u00020\u000fH\u0080\u0008\u00a2\u0006\u0004\u0008G\u0010@J\u000f\u0010H\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008H\u0010@J\u000f\u0010I\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008I\u0010@J\u001b\u0010K\u001a\u0004\u0018\u00010\u00132\u0008\u0008\u0002\u0010J\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008K\u0010LJ\u001b\u0010M\u001a\u0004\u0018\u00010*2\u0008\u0008\u0002\u0010J\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008M\u0010NJ\u0011\u0010O\u001a\u0004\u0018\u00010\u0013H\u0000\u00a2\u0006\u0004\u0008O\u0010\u0015J\u0017\u0010Q\u001a\u00020\u00082\u0006\u0010P\u001a\u00020*H\u0000\u00a2\u0006\u0004\u0008Q\u0010RJ\u0011\u0010S\u001a\u0004\u0018\u00010\u0013H\u0000\u00a2\u0006\u0004\u0008S\u0010\u0015J\u0011\u0010T\u001a\u0004\u0018\u00010*H\u0000\u00a2\u0006\u0004\u0008T\u0010UJ\u000f\u0010V\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008V\u00106J\u000f\u0010W\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008W\u00106J\u0017\u0010X\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008X\u0010YJ\u0017\u0010[\u001a\u00020Z2\u0006\u0010\u001e\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008[\u0010\\J\u0017\u0010_\u001a\u00020\u001b2\u0006\u0010^\u001a\u00020]H\u0000\u00a2\u0006\u0004\u0008_\u0010`J\u000f\u0010a\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008a\u00106J\u000f\u0010b\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008b\u00106J\u0015\u0010c\u001a\u00020\u00082\u0006\u00107\u001a\u00020\u001b\u00a2\u0006\u0004\u0008c\u0010<J\u000f\u0010d\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008d\u0010@R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008e\u0010f\u001a\u0004\u0008g\u0010hR\"\u0010p\u001a\u00020i8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008j\u0010k\u001a\u0004\u0008l\u0010m\"\u0004\u0008n\u0010oR.\u0010x\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00080q8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008r\u0010s\u001a\u0004\u0008t\u0010u\"\u0004\u0008v\u0010wR%\u0010\u0080\u0001\u001a\u0004\u0018\u00010y8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008z\u0010{\u001a\u0004\u0008|\u0010}\"\u0004\u0008~\u0010\u007fR\u001e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020\u00190\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0001\u0010\u0083\u0001R*\u0010\u008c\u0001\u001a\u00030\u0085\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0086\u0001\u0010\u0087\u0001\u001a\u0006\u0008\u0088\u0001\u0010\u0089\u0001\"\u0006\u0008\u008a\u0001\u0010\u008b\u0001R2\u0010\u0094\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u008d\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u008e\u0001\u0010\u008f\u0001\u001a\u0006\u0008\u0090\u0001\u0010\u0091\u0001\"\u0006\u0008\u0092\u0001\u0010\u0093\u0001R,\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0096\u0001\u0010\u0097\u0001\u001a\u0006\u0008\u0098\u0001\u0010\u0099\u0001\"\u0006\u0008\u009a\u0001\u0010\u009b\u0001R,\u0010\u00a4\u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u009e\u0001\u0010\u009f\u0001\u001a\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001\"\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R,\u0010\u00ac\u0001\u001a\u0005\u0018\u00010\u00a5\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001\u001a\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001\"\u0006\u0008\u00aa\u0001\u0010\u00ab\u0001R,\u0010\u00b4\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00ae\u0001\u0010\u00af\u0001\u001a\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001\"\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001R,\u0010\u00bc\u0001\u001a\u0005\u0018\u00010\u00b5\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00b6\u0001\u0010\u00b7\u0001\u001a\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001\"\u0006\u0008\u00ba\u0001\u0010\u00bb\u0001R,\u0010\u00c4\u0001\u001a\u0005\u0018\u00010\u00bd\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00be\u0001\u0010\u00bf\u0001\u001a\u0006\u0008\u00c0\u0001\u0010\u00c1\u0001\"\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001R1\u0010\u00c9\u0001\u001a\u00020\u000f2\u0007\u0010\u00c5\u0001\u001a\u00020\u000f8F@FX\u0086\u008e\u0002\u00a2\u0006\u0016\n\u0006\u0008\u00c6\u0001\u0010\u0083\u0001\u001a\u0005\u0008\u00c7\u0001\u0010@\"\u0005\u0008\u00c8\u0001\u0010\u0012R1\u0010\u00cd\u0001\u001a\u00020\u000f2\u0007\u0010\u00c5\u0001\u001a\u00020\u000f8F@FX\u0086\u008e\u0002\u00a2\u0006\u0016\n\u0006\u0008\u00ca\u0001\u0010\u0083\u0001\u001a\u0005\u0008\u00cb\u0001\u0010@\"\u0005\u0008\u00cc\u0001\u0010\u0012R\u0018\u0010\u00cf\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u00ce\u0001\u0010TR\u001b\u0010\u00d2\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001R\u0018\u0010\u00d4\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u00d3\u0001\u0010TR9\u0010\u00db\u0001\u001a\u0005\u0018\u00010\u00d5\u00012\n\u0010\u00c5\u0001\u001a\u0005\u0018\u00010\u00d5\u00018F@BX\u0086\u008e\u0002\u00a2\u0006\u0018\n\u0006\u0008\u00d6\u0001\u0010\u0083\u0001\u001a\u0006\u0008\u00d7\u0001\u0010\u00d8\u0001\"\u0006\u0008\u00d9\u0001\u0010\u00da\u0001R6\u0010\u00e0\u0001\u001a\u0004\u0018\u00010\u001b2\t\u0010\u00c5\u0001\u001a\u0004\u0018\u00010\u001b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0017\n\u0006\u0008\u00dc\u0001\u0010\u0083\u0001\u001a\u0006\u0008\u00dd\u0001\u0010\u00de\u0001\"\u0005\u0008\u00df\u0001\u00109R\u0019\u0010\u00e3\u0001\u001a\u00030\u00e1\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u00e2\u0001\u0010SR\u0018\u0010\u00e5\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008W\u0010\u00e4\u0001R\u001b\u0010\u00e8\u0001\u001a\u0005\u0018\u00010\u00e6\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008I\u0010\u00e7\u0001R)\u0010\u00ec\u0001\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0016\n\u0005\u0008?\u0010\u00d1\u0001\u001a\u0006\u0008\u00e9\u0001\u0010\u00ea\u0001\"\u0005\u0008\u00eb\u0001\u0010\nR0\u0010\u00ef\u0001\u001a\u00020\u000f2\u0007\u0010\u00c5\u0001\u001a\u00020\u000f8B@BX\u0082\u008e\u0002\u00a2\u0006\u0015\n\u0005\u0008F\u0010\u0083\u0001\u001a\u0005\u0008\u00ed\u0001\u0010@\"\u0005\u0008\u00ee\u0001\u0010\u0012R0\u0010\u00f7\u0001\u001a\u00030\u00f0\u00018\u0000@\u0000X\u0081\u000e\u00a2\u0006\u001e\n\u0005\u0008D\u0010\u00f1\u0001\u0012\u0005\u0008\u00f6\u0001\u00106\u001a\u0006\u0008\u00f2\u0001\u0010\u00f3\u0001\"\u0006\u0008\u00f4\u0001\u0010\u00f5\u0001R\u001d\u0010\u00fa\u0001\u001a\u00020.8\u0000X\u0080\u0004\u00a2\u0006\u000e\n\u0005\u0008H\u0010\u00f8\u0001\u001a\u0005\u0008\u00f9\u0001\u00102R\u001f\u0010\u00ff\u0001\u001a\u00030\u00fb\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008>\u0010\u00fc\u0001\u001a\u0006\u0008\u00fd\u0001\u0010\u00fe\u0001R&\u0010\u0082\u0002\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0015\n\u0005\u0008K\u0010\u00c0\u0001\u001a\u0005\u0008\u0080\u0002\u0010@\"\u0005\u0008\u0081\u0002\u0010\u0012R\u001d\u0010\u0085\u0002\u001a\u00020\u000f8@X\u0080\u0004\u00a2\u0006\u000e\u0012\u0005\u0008\u0084\u0002\u00106\u001a\u0005\u0008\u0083\u0002\u0010@R\u0016\u0010\u0087\u0002\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0086\u0002\u0010@R\u0016\u0010\u0089\u0002\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0088\u0002\u0010@R(\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198@@@X\u0080\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u008a\u0002\u0010\u008b\u0002\"\u0006\u0008\u008c\u0002\u0010\u008d\u0002R\u0018\u0010\u008f\u0002\u001a\u0004\u0018\u00010*8@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u008e\u0002\u0010UR\u0015\u0010\u0093\u0002\u001a\u00030\u0090\u00028F\u00a2\u0006\u0008\u001a\u0006\u0008\u0091\u0002\u0010\u0092\u0002\u00a8\u0006\u0094\u0002"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/s4;",
        "",
        "Landroidx/compose/foundation/text/q9;",
        "undoManager",
        "<init>",
        "(Landroidx/compose/foundation/text/q9;)V",
        "Landroidx/compose/ui/text/t4;",
        "selection",
        "",
        "E0",
        "(Landroidx/compose/ui/text/t4;)V",
        "Lkotlin/Pair;",
        "",
        "S",
        "()Lkotlin/Pair;",
        "",
        "show",
        "k1",
        "(Z)V",
        "Lkotlinx/coroutines/m2;",
        "i1",
        "()Lkotlinx/coroutines/m2;",
        "Lo0/j;",
        "Q",
        "()Lo0/j;",
        "Landroidx/compose/ui/text/input/y0;",
        "value",
        "Lo0/g;",
        "currentPosition",
        "isStartOfSelection",
        "isStartHandle",
        "Landroidx/compose/foundation/text/selection/c1;",
        "adjustment",
        "isTouchBasedSelection",
        "Lq0/b;",
        "hapticFeedbackType",
        "l1",
        "(Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J",
        "Landroidx/compose/foundation/text/n4;",
        "handleState",
        "S0",
        "(Landroidx/compose/foundation/text/n4;)V",
        "Landroidx/compose/ui/text/f;",
        "annotatedString",
        "G",
        "(Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;",
        "Landroidx/compose/foundation/text/r6;",
        "x0",
        "(Z)Landroidx/compose/foundation/text/r6;",
        "H",
        "()Landroidx/compose/foundation/text/r6;",
        "showFloatingToolbar",
        "M",
        "O",
        "()V",
        "position",
        "K",
        "(Lo0/g;)V",
        "range",
        "a1",
        "(J)V",
        "N0",
        "B",
        "x",
        "()Z",
        "z0",
        "j1",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "z",
        "C0",
        "y",
        "A0",
        "A",
        "w",
        "cancelSelection",
        "C",
        "(Z)Lkotlinx/coroutines/m2;",
        "E",
        "(Z)Landroidx/compose/ui/text/f;",
        "G0",
        "text",
        "H0",
        "(Landroidx/compose/ui/text/f;)V",
        "I",
        "J",
        "()Landroidx/compose/ui/text/f;",
        "I0",
        "v",
        "b0",
        "(Z)J",
        "",
        "a0",
        "(Z)F",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "V",
        "(Landroidx/compose/ui/unit/e;)J",
        "h1",
        "y0",
        "J0",
        "D0",
        "a",
        "Landroidx/compose/foundation/text/q9;",
        "u0",
        "()Landroidx/compose/foundation/text/q9;",
        "Landroidx/compose/ui/text/input/m0;",
        "b",
        "Landroidx/compose/ui/text/input/m0;",
        "h0",
        "()Landroidx/compose/ui/text/input/m0;",
        "W0",
        "(Landroidx/compose/ui/text/input/m0;)V",
        "offsetMapping",
        "Lkotlin/Function1;",
        "c",
        "Lkotlin/jvm/functions/Function1;",
        "i0",
        "()Lkotlin/jvm/functions/Function1;",
        "X0",
        "(Lkotlin/jvm/functions/Function1;)V",
        "onValueChange",
        "Landroidx/compose/foundation/text/s5;",
        "d",
        "Landroidx/compose/foundation/text/s5;",
        "l0",
        "()Landroidx/compose/foundation/text/s5;",
        "b1",
        "(Landroidx/compose/foundation/text/s5;)V",
        "state",
        "Landroidx/compose/runtime/e5;",
        "e",
        "Landroidx/compose/runtime/e5;",
        "valueState",
        "Landroidx/compose/ui/text/input/j1;",
        "f",
        "Landroidx/compose/ui/text/input/j1;",
        "w0",
        "()Landroidx/compose/ui/text/input/j1;",
        "g1",
        "(Landroidx/compose/ui/text/input/j1;)V",
        "visualTransformation",
        "Lkotlin/Function0;",
        "g",
        "Lkotlin/jvm/functions/Function0;",
        "k0",
        "()Lkotlin/jvm/functions/Function0;",
        "Z0",
        "(Lkotlin/jvm/functions/Function0;)V",
        "requestAutofillAction",
        "Landroidx/compose/ui/platform/h1;",
        "h",
        "Landroidx/compose/ui/platform/h1;",
        "P",
        "()Landroidx/compose/ui/platform/h1;",
        "K0",
        "(Landroidx/compose/ui/platform/h1;)V",
        "clipboard",
        "Lkotlinx/coroutines/r0;",
        "i",
        "Lkotlinx/coroutines/r0;",
        "T",
        "()Lkotlinx/coroutines/r0;",
        "L0",
        "(Lkotlinx/coroutines/r0;)V",
        "coroutineScope",
        "Landroidx/compose/foundation/text/selection/b0;",
        "j",
        "Landroidx/compose/foundation/text/selection/b0;",
        "j0",
        "()Landroidx/compose/foundation/text/selection/b0;",
        "Y0",
        "(Landroidx/compose/foundation/text/selection/b0;)V",
        "platformSelectionBehaviors",
        "Landroidx/compose/ui/platform/b5;",
        "k",
        "Landroidx/compose/ui/platform/b5;",
        "m0",
        "()Landroidx/compose/ui/platform/b5;",
        "c1",
        "(Landroidx/compose/ui/platform/b5;)V",
        "textToolbar",
        "Lq0/a;",
        "l",
        "Lq0/a;",
        "c0",
        "()Lq0/a;",
        "T0",
        "(Lq0/a;)V",
        "hapticFeedBack",
        "Landroidx/compose/ui/focus/k0;",
        "m",
        "Landroidx/compose/ui/focus/k0;",
        "Z",
        "()Landroidx/compose/ui/focus/k0;",
        "R0",
        "(Landroidx/compose/ui/focus/k0;)V",
        "focusRequester",
        "<set-?>",
        "n",
        "X",
        "P0",
        "editable",
        "o",
        "Y",
        "Q0",
        "enabled",
        "p",
        "dragBeginPosition",
        "q",
        "Landroidx/compose/ui/text/t4;",
        "dragBeginSelection",
        "r",
        "dragTotalDistance",
        "Landroidx/compose/foundation/text/m4;",
        "s",
        "W",
        "()Landroidx/compose/foundation/text/m4;",
        "O0",
        "(Landroidx/compose/foundation/text/m4;)V",
        "draggingHandle",
        "t",
        "U",
        "()Lo0/g;",
        "M0",
        "currentDragPosition",
        "",
        "u",
        "previousRawDragOffset",
        "Landroidx/compose/ui/text/input/y0;",
        "oldValue",
        "Landroidx/compose/foundation/text/selection/f2;",
        "Landroidx/compose/foundation/text/selection/f2;",
        "previousSelectionLayout",
        "f0",
        "()Landroidx/compose/ui/text/t4;",
        "V0",
        "latestSelection",
        "d0",
        "U0",
        "hasAvailableTextToPaste",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "q0",
        "()Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "e1",
        "(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V",
        "r0",
        "toolbarRequester",
        "Landroidx/compose/foundation/text/r6;",
        "s0",
        "touchSelectionObserver",
        "Landroidx/compose/foundation/text/selection/v;",
        "Landroidx/compose/foundation/text/selection/v;",
        "g0",
        "()Landroidx/compose/foundation/text/selection/v;",
        "mouseSelectionObserver",
        "p0",
        "d1",
        "textToolbarShownViaProvider",
        "n0",
        "o0",
        "textToolbarShown",
        "B0",
        "isPassword",
        "e0",
        "hasSelection",
        "v0",
        "()Landroidx/compose/ui/text/input/y0;",
        "f1",
        "(Landroidx/compose/ui/text/input/y0;)V",
        "t0",
        "transformedText",
        "Landroidx/compose/ui/g0;",
        "R",
        "()Landroidx/compose/ui/g0;",
        "contextMenuAreaModifier",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1496:1\n823#1:1512\n853#1:1513\n872#1:1514\n823#1:1515\n853#1:1516\n872#1:1517\n85#2:1497\n117#2,2:1498\n85#2:1500\n117#2,2:1501\n85#2:1503\n117#2,2:1504\n85#2:1506\n117#2,2:1507\n85#2:1509\n117#2,2:1510\n1#3:1518\n30#4:1519\n30#4:1530\n30#4:1537\n53#5,3:1520\n53#5,3:1531\n70#5:1535\n53#5,3:1538\n70#5:1542\n60#5:1545\n60#5:1548\n70#5:1551\n614#6,7:1523\n69#7:1534\n69#7:1541\n65#7:1544\n65#7:1547\n69#7:1550\n23#8:1536\n23#8:1543\n23#8:1546\n23#8:1549\n23#8:1552\n118#9:1553\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n*L\n813#1:1512\n846#1:1513\n861#1:1514\n902#1:1515\n942#1:1516\n981#1:1517\n151#1:1497\n151#1:1498,2\n154#1:1500\n154#1:1501,2\n182#1:1503\n182#1:1504,2\n186#1:1506\n186#1:1507,2\n218#1:1509\n218#1:1510,2\n1047#1:1519\n1201#1:1530\n1211#1:1537\n1047#1:1520,3\n1201#1:1531,3\n1206#1:1535\n1211#1:1538,3\n1216#1:1542\n1218#1:1545\n1219#1:1548\n1222#1:1551\n1067#1:1523,7\n1206#1:1534\n1216#1:1541\n1218#1:1544\n1219#1:1547\n1222#1:1550\n1206#1:1536\n1216#1:1543\n1218#1:1546\n1219#1:1549\n1222#1:1552\n1222#1:1553\n*E\n"
    }
.end annotation


# static fields
.field public static final D:I = 0x8


# instance fields
.field private final A:Landroidx/compose/foundation/text/r6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final B:Landroidx/compose/foundation/text/selection/v;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private C:Z

.field private final a:Landroidx/compose/foundation/text/q9;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/text/input/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/input/y0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/compose/foundation/text/s5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/input/y0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Landroidx/compose/ui/text/input/j1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Landroidx/compose/ui/platform/h1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Lkotlinx/coroutines/r0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Landroidx/compose/foundation/text/selection/b0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Landroidx/compose/ui/platform/b5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private l:Lq0/a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private m:Landroidx/compose/ui/focus/k0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final n:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private p:J

.field private q:Landroidx/compose/ui/text/t4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private r:J

.field private final s:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:I

.field private v:Landroidx/compose/ui/text/input/y0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:Landroidx/compose/foundation/text/selection/f2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private x:Landroidx/compose/ui/text/t4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final y:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private z:Landroidx/compose/foundation/text/contextmenu/modifier/u;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/compose/foundation/text/selection/s4;-><init>(Landroidx/compose/foundation/text/q9;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/q9;)V
    .locals 9
    .param p1    # Landroidx/compose/foundation/text/q9;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->a:Landroidx/compose/foundation/text/q9;

    .line 3
    invoke-static {}, Landroidx/compose/foundation/text/u9;->d()Landroidx/compose/ui/text/input/m0;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 4
    new-instance p1, Landroidx/compose/foundation/text/selection/q4;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->c:Lkotlin/jvm/functions/Function1;

    .line 5
    new-instance v0, Landroidx/compose/ui/text/input/y0;

    const/4 v5, 0x7

    const/4 v6, 0x0

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/input/y0;-><init>(Ljava/lang/String;JLandroidx/compose/ui/text/t4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 p1, 0x0

    const/4 v1, 0x2

    invoke-static {v0, p1, v1, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->e:Landroidx/compose/runtime/e5;

    .line 6
    sget-object v0, Landroidx/compose/ui/text/input/j1;->a:Landroidx/compose/ui/text/input/j1$a;

    invoke-virtual {v0}, Landroidx/compose/ui/text/input/j1$a;->c()Landroidx/compose/ui/text/input/j1;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 7
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, p1, v1, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v2

    iput-object v2, p0, Landroidx/compose/foundation/text/selection/s4;->n:Landroidx/compose/runtime/e5;

    .line 8
    invoke-static {v0, p1, v1, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->o:Landroidx/compose/runtime/e5;

    .line 9
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v2

    .line 11
    iput-wide v2, p0, Landroidx/compose/foundation/text/selection/s4;->p:J

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v2

    .line 14
    iput-wide v2, p0, Landroidx/compose/foundation/text/selection/s4;->r:J

    .line 15
    invoke-static {p1, p1, v1, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->s:Landroidx/compose/runtime/e5;

    .line 16
    invoke-static {p1, p1, v1, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->t:Landroidx/compose/runtime/e5;

    const/4 v0, -0x1

    .line 17
    iput v0, p0, Landroidx/compose/foundation/text/selection/s4;->u:I

    .line 18
    new-instance v2, Landroidx/compose/ui/text/input/y0;

    const/4 v7, 0x7

    const/4 v8, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v2 .. v8}, Landroidx/compose/ui/text/input/y0;-><init>(Ljava/lang/String;JLandroidx/compose/ui/text/t4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v2, p0, Landroidx/compose/foundation/text/selection/s4;->v:Landroidx/compose/ui/text/input/y0;

    .line 19
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, p1, v1, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->y:Landroidx/compose/runtime/e5;

    .line 20
    new-instance p1, Landroidx/compose/foundation/text/contextmenu/modifier/v;

    invoke-direct {p1}, Landroidx/compose/foundation/text/contextmenu/modifier/v;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->z:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 21
    new-instance p1, Landroidx/compose/foundation/text/selection/s4$l;

    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/selection/s4$l;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->A:Landroidx/compose/foundation/text/r6;

    .line 22
    new-instance p1, Landroidx/compose/foundation/text/selection/s4$i;

    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/selection/s4$i;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->B:Landroidx/compose/foundation/text/selection/v;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/text/q9;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 23
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;-><init>(Landroidx/compose/foundation/text/q9;)V

    return-void
.end method

.method private final B0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 3
    instance-of v0, v0, Landroidx/compose/ui/text/input/o0;

    .line 5
    return v0
.end method

.method public static synthetic D(Landroidx/compose/foundation/text/selection/s4;ZILjava/lang/Object;)Lkotlinx/coroutines/m2;
    .locals 0

    .prologue
    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 5
    move p1, p3

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->C(Z)Lkotlinx/coroutines/m2;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final E0(Landroidx/compose/ui/text/t4;)V
    .locals 14

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4;->j:Landroidx/compose/foundation/text/selection/b0;

    .line 6
    if-nez v1, :cond_1

    .line 8
    goto :goto_0

    .line 9
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->t0()Landroidx/compose/ui/text/f;

    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_3

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 18
    move-result-object v2

    .line 19
    if-nez v2, :cond_2

    .line 21
    goto :goto_0

    .line 22
    :cond_2
    iget-object v7, p0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 24
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 27
    move-result-wide v3

    .line 28
    const/16 v0, 0x20

    .line 30
    shr-long/2addr v3, v0

    .line 31
    long-to-int v0, v3

    .line 32
    invoke-interface {v7, v0}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 35
    move-result v0

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 39
    move-result-wide v3

    .line 40
    const-wide v5, 0xffffffffL

    .line 45
    and-long/2addr v3, v5

    .line 46
    long-to-int v3, v3

    .line 47
    invoke-interface {v7, v3}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 50
    move-result v3

    .line 51
    invoke-static {v0, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 54
    move-result-wide v3

    .line 55
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 58
    move-result v0

    .line 59
    if-lez v0, :cond_3

    .line 61
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_3

    .line 67
    iget-object v9, p0, Landroidx/compose/foundation/text/selection/s4;->i:Lkotlinx/coroutines/r0;

    .line 69
    if-eqz v9, :cond_3

    .line 71
    new-instance v0, Landroidx/compose/foundation/text/selection/s4$h;

    .line 73
    const/4 v8, 0x0

    .line 74
    move-object v6, p0

    .line 75
    move-object v5, p1

    .line 76
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/text/selection/s4$h;-><init>(Landroidx/compose/foundation/text/selection/b0;Ljava/lang/String;JLandroidx/compose/ui/text/t4;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/m0;Lkotlin/coroutines/Continuation;)V

    .line 79
    const/4 v12, 0x3

    .line 80
    const/4 v13, 0x0

    .line 81
    move-object v8, v9

    .line 82
    const/4 v9, 0x0

    .line 83
    const/4 v10, 0x0

    .line 84
    move-object v11, v0

    .line 85
    invoke-static/range {v8 .. v13}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 88
    :cond_3
    :goto_0
    return-void
.end method

.method public static synthetic F(Landroidx/compose/foundation/text/selection/s4;ZILjava/lang/Object;)Landroidx/compose/ui/text/f;
    .locals 0

    .prologue
    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 5
    move p1, p3

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->E(Z)Landroidx/compose/ui/text/f;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final F0(Landroidx/compose/ui/text/input/y0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private final G(Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/input/y0;

    .line 3
    const/4 v5, 0x4

    .line 4
    const/4 v6, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p1

    .line 7
    move-wide v2, p2

    .line 8
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/input/y0;-><init>(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/t4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    return-object v0
.end method

.method public static synthetic L(Landroidx/compose/foundation/text/selection/s4;Lo0/g;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->K(Lo0/g;)V

    .line 9
    return-void
.end method

.method private final M0(Lo0/g;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->t:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public static synthetic N(Landroidx/compose/foundation/text/selection/s4;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 5
    move p1, p3

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->M(Z)V

    .line 9
    return-void
.end method

.method private final O0(Landroidx/compose/foundation/text/m4;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->s:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final Q()Lo0/j;
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 5
    if-eqz v1, :cond_7

    .line 7
    invoke-virtual {v1}, Landroidx/compose/foundation/text/s5;->E()Z

    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-eqz v1, :cond_7

    .line 17
    iget-object v2, v0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 26
    move-result-wide v3

    .line 27
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 30
    move-result v3

    .line 31
    invoke-interface {v2, v3}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 34
    move-result v2

    .line 35
    iget-object v3, v0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v4}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 44
    move-result-wide v4

    .line 45
    const-wide v6, 0xffffffffL

    .line 50
    and-long/2addr v4, v6

    .line 51
    long-to-int v4, v4

    .line 52
    invoke-interface {v3, v4}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 55
    move-result v3

    .line 56
    iget-object v4, v0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 58
    if-eqz v4, :cond_1

    .line 60
    invoke-virtual {v4}, Landroidx/compose/foundation/text/s5;->m()Landroidx/compose/ui/layout/j0;

    .line 63
    move-result-object v4

    .line 64
    if-eqz v4, :cond_1

    .line 66
    const/4 v5, 0x1

    .line 67
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/selection/s4;->b0(Z)J

    .line 70
    move-result-wide v8

    .line 71
    invoke-interface {v4, v8, v9}, Landroidx/compose/ui/layout/j0;->j0(J)J

    .line 74
    move-result-wide v4

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    sget-object v4, Lo0/g;->b:Lo0/g$a;

    .line 78
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-static {}, Lo0/g;->c()J

    .line 84
    move-result-wide v4

    .line 85
    :goto_1
    iget-object v8, v0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 87
    if-eqz v8, :cond_2

    .line 89
    invoke-virtual {v8}, Landroidx/compose/foundation/text/s5;->m()Landroidx/compose/ui/layout/j0;

    .line 92
    move-result-object v8

    .line 93
    if-eqz v8, :cond_2

    .line 95
    const/4 v9, 0x0

    .line 96
    invoke-virtual {v0, v9}, Landroidx/compose/foundation/text/selection/s4;->b0(Z)J

    .line 99
    move-result-wide v9

    .line 100
    invoke-interface {v8, v9, v10}, Landroidx/compose/ui/layout/j0;->j0(J)J

    .line 103
    move-result-wide v8

    .line 104
    goto :goto_2

    .line 105
    :cond_2
    sget-object v8, Lo0/g;->b:Lo0/g$a;

    .line 107
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    invoke-static {}, Lo0/g;->c()J

    .line 113
    move-result-wide v8

    .line 114
    :goto_2
    iget-object v10, v0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 116
    const/16 v11, 0x20

    .line 118
    const/4 v12, 0x0

    .line 119
    if-eqz v10, :cond_4

    .line 121
    invoke-virtual {v10}, Landroidx/compose/foundation/text/s5;->m()Landroidx/compose/ui/layout/j0;

    .line 124
    move-result-object v10

    .line 125
    if-eqz v10, :cond_4

    .line 127
    invoke-virtual {v1}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 130
    move-result-object v13

    .line 131
    if-eqz v13, :cond_3

    .line 133
    invoke-virtual {v13}, Landroidx/compose/foundation/text/r8;->i()Landroidx/compose/ui/text/m4;

    .line 136
    move-result-object v13

    .line 137
    if-eqz v13, :cond_3

    .line 139
    invoke-virtual {v13, v2}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v2}, Lo0/j;->B()F

    .line 146
    move-result v2

    .line 147
    goto :goto_3

    .line 148
    :cond_3
    move v2, v12

    .line 149
    :goto_3
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 152
    move-result v13

    .line 153
    int-to-long v13, v13

    .line 154
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 157
    move-result v2

    .line 158
    move-wide v15, v6

    .line 159
    int-to-long v6, v2

    .line 160
    shl-long/2addr v13, v11

    .line 161
    and-long/2addr v6, v15

    .line 162
    or-long/2addr v6, v13

    .line 163
    invoke-interface {v10, v6, v7}, Landroidx/compose/ui/layout/j0;->j0(J)J

    .line 166
    move-result-wide v6

    .line 167
    and-long/2addr v6, v15

    .line 168
    long-to-int v2, v6

    .line 169
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 172
    move-result v2

    .line 173
    goto :goto_4

    .line 174
    :cond_4
    move-wide v15, v6

    .line 175
    move v2, v12

    .line 176
    :goto_4
    iget-object v6, v0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 178
    if-eqz v6, :cond_6

    .line 180
    invoke-virtual {v6}, Landroidx/compose/foundation/text/s5;->m()Landroidx/compose/ui/layout/j0;

    .line 183
    move-result-object v6

    .line 184
    if-eqz v6, :cond_6

    .line 186
    invoke-virtual {v1}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 189
    move-result-object v7

    .line 190
    if-eqz v7, :cond_5

    .line 192
    invoke-virtual {v7}, Landroidx/compose/foundation/text/r8;->i()Landroidx/compose/ui/text/m4;

    .line 195
    move-result-object v7

    .line 196
    if-eqz v7, :cond_5

    .line 198
    invoke-virtual {v7, v3}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 201
    move-result-object v3

    .line 202
    invoke-virtual {v3}, Lo0/j;->B()F

    .line 205
    move-result v3

    .line 206
    goto :goto_5

    .line 207
    :cond_5
    move v3, v12

    .line 208
    :goto_5
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 211
    move-result v7

    .line 212
    int-to-long v12, v7

    .line 213
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 216
    move-result v3

    .line 217
    move v7, v11

    .line 218
    move-wide/from16 v17, v12

    .line 220
    int-to-long v11, v3

    .line 221
    shl-long v13, v17, v7

    .line 223
    and-long v10, v11, v15

    .line 225
    or-long/2addr v10, v13

    .line 226
    invoke-interface {v6, v10, v11}, Landroidx/compose/ui/layout/j0;->j0(J)J

    .line 229
    move-result-wide v10

    .line 230
    and-long/2addr v10, v15

    .line 231
    long-to-int v3, v10

    .line 232
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 235
    move-result v12

    .line 236
    goto :goto_6

    .line 237
    :cond_6
    move v7, v11

    .line 238
    :goto_6
    shr-long v10, v4, v7

    .line 240
    long-to-int v3, v10

    .line 241
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 244
    move-result v6

    .line 245
    shr-long v10, v8, v7

    .line 247
    long-to-int v7, v10

    .line 248
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 251
    move-result v10

    .line 252
    invoke-static {v6, v10}, Ljava/lang/Math;->min(FF)F

    .line 255
    move-result v6

    .line 256
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 259
    move-result v3

    .line 260
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 263
    move-result v7

    .line 264
    invoke-static {v3, v7}, Ljava/lang/Math;->max(FF)F

    .line 267
    move-result v3

    .line 268
    invoke-static {v2, v12}, Ljava/lang/Math;->min(FF)F

    .line 271
    move-result v2

    .line 272
    and-long/2addr v4, v15

    .line 273
    long-to-int v4, v4

    .line 274
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 277
    move-result v4

    .line 278
    and-long v7, v8, v15

    .line 280
    long-to-int v5, v7

    .line 281
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 284
    move-result v5

    .line 285
    invoke-static {v4, v5}, Ljava/lang/Math;->max(FF)F

    .line 288
    move-result v4

    .line 289
    const/16 v5, 0x19

    .line 291
    int-to-float v5, v5

    .line 292
    invoke-virtual {v1}, Landroidx/compose/foundation/text/s5;->A()Landroidx/compose/foundation/text/p6;

    .line 295
    move-result-object v1

    .line 296
    invoke-virtual {v1}, Landroidx/compose/foundation/text/p6;->a()Landroidx/compose/ui/unit/e;

    .line 299
    move-result-object v1

    .line 300
    invoke-interface {v1}, Landroidx/compose/ui/unit/e;->a()F

    .line 303
    move-result v1

    .line 304
    mul-float/2addr v1, v5

    .line 305
    add-float/2addr v1, v4

    .line 306
    new-instance v4, Lo0/j;

    .line 308
    invoke-direct {v4, v6, v2, v3, v1}, Lo0/j;-><init>(FFFF)V

    .line 311
    return-object v4

    .line 312
    :cond_7
    sget-object v1, Lo0/j;->e:Lo0/j$a;

    .line 314
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 317
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 320
    move-result-object v1

    .line 321
    return-object v1
.end method

.method private final S()Lkotlin/Pair;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/text/t4;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->t0()Landroidx/compose/ui/text/f;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/s4;->x:Landroidx/compose/ui/text/t4;

    .line 17
    if-eqz v2, :cond_1

    .line 19
    invoke-virtual {v2}, Landroidx/compose/ui/text/t4;->r()J

    .line 22
    move-result-wide v1

    .line 23
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 25
    const/16 v4, 0x20

    .line 27
    shr-long v4, v1, v4

    .line 29
    long-to-int v4, v4

    .line 30
    invoke-interface {v3, v4}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 33
    move-result v3

    .line 34
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 36
    const-wide v5, 0xffffffffL

    .line 41
    and-long/2addr v1, v5

    .line 42
    long-to-int v1, v1

    .line 43
    invoke-interface {v4, v1}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 46
    move-result v1

    .line 47
    invoke-static {v3, v1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 50
    move-result-wide v1

    .line 51
    new-instance v3, Lkotlin/Pair;

    .line 53
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v3, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    return-object v3

    .line 61
    :cond_1
    :goto_0
    return-object v1
.end method

.method private final S0(Landroidx/compose/foundation/text/n4;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->g()Landroidx/compose/foundation/text/n4;

    .line 8
    move-result-object v1

    .line 9
    if-ne v1, p1, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    :cond_0
    if-eqz v0, :cond_1

    .line 14
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/s5;->L(Landroidx/compose/foundation/text/n4;)V

    .line 17
    :cond_1
    return-void
.end method

.method private final U0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->y:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static a(Landroidx/compose/ui/text/input/y0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->c(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->Q()Lo0/j;

    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 7
    if-eqz p0, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->m()Landroidx/compose/ui/layout/j0;

    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {v0, p0, p1}, Landroidx/compose/foundation/text/contextmenu/modifier/q;->c(Lo0/j;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/s4;->G(Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->y:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public static final synthetic e(Landroidx/compose/foundation/text/selection/s4;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->Q()Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final e0()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 12
    move-result v0

    .line 13
    xor-int/lit8 v0, v0, 0x1

    .line 15
    return v0
.end method

.method public static final synthetic f(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Pair;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->S()Lkotlin/Pair;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/foundation/text/selection/s4;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/selection/s4;->p:J

    .line 3
    return-wide v0
.end method

.method public static final synthetic h(Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/text/t4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/selection/s4;->q:Landroidx/compose/ui/text/t4;

    .line 3
    return-object p0
.end method

.method public static final synthetic i(Landroidx/compose/foundation/text/selection/s4;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/selection/s4;->r:J

    .line 3
    return-wide v0
.end method

.method private final i1()Lkotlinx/coroutines/m2;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->i:Lkotlinx/coroutines/r0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 8
    new-instance v3, Landroidx/compose/foundation/text/selection/s4$k;

    .line 10
    invoke-direct {v3, p0, v1}, Landroidx/compose/foundation/text/selection/s4$k;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v4, 0x1

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_0
    return-object v1
.end method

.method public static final synthetic j(Landroidx/compose/foundation/text/selection/s4;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->e0()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final k(Landroidx/compose/foundation/text/selection/s4;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 3
    instance-of p0, p0, Landroidx/compose/ui/text/input/o0;

    .line 5
    return p0
.end method

.method private final k1(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/s5;->W(Z)V

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 10
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->h1()V

    .line 13
    return-void

    .line 14
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->y0()V

    .line 17
    return-void
.end method

.method public static final synthetic l(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/t4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->E0(Landroidx/compose/ui/text/t4;)V

    .line 4
    return-void
.end method

.method private final l1(Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p7

    .line 5
    iget-object v2, v0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 7
    if-eqz v2, :cond_14

    .line 9
    invoke-virtual {v2}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_0

    .line 15
    goto/16 :goto_8

    .line 17
    :cond_0
    iget-object v3, v0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 19
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 22
    move-result-wide v4

    .line 23
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 26
    move-result v4

    .line 27
    invoke-interface {v3, v4}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 30
    move-result v3

    .line 31
    iget-object v4, v0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 33
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 36
    move-result-wide v5

    .line 37
    const-wide v7, 0xffffffffL

    .line 42
    and-long/2addr v5, v7

    .line 43
    long-to-int v5, v5

    .line 44
    invoke-interface {v4, v5}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 47
    move-result v4

    .line 48
    invoke-static {v3, v4}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 51
    move-result-wide v13

    .line 52
    const/4 v3, 0x0

    .line 53
    move-wide/from16 v4, p2

    .line 55
    invoke-virtual {v2, v4, v5, v3}, Landroidx/compose/foundation/text/r8;->g(JZ)I

    .line 58
    move-result v4

    .line 59
    const/16 v5, 0x20

    .line 61
    if-nez p5, :cond_2

    .line 63
    if-eqz p4, :cond_1

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    shr-long v9, v13, v5

    .line 68
    long-to-int v6, v9

    .line 69
    move v10, v6

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    :goto_0
    move v10, v4

    .line 72
    :goto_1
    if-eqz p5, :cond_4

    .line 74
    if-eqz p4, :cond_3

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    and-long v11, v13, v7

    .line 79
    long-to-int v6, v11

    .line 80
    move v11, v6

    .line 81
    goto :goto_3

    .line 82
    :cond_4
    :goto_2
    move v11, v4

    .line 83
    :goto_3
    iget-object v6, v0, Landroidx/compose/foundation/text/selection/s4;->w:Landroidx/compose/foundation/text/selection/f2;

    .line 85
    const/4 v9, -0x1

    .line 86
    if-nez p4, :cond_5

    .line 88
    if-eqz v6, :cond_5

    .line 90
    iget v12, v0, Landroidx/compose/foundation/text/selection/s4;->u:I

    .line 92
    if-ne v12, v9, :cond_6

    .line 94
    :cond_5
    move v12, v9

    .line 95
    :cond_6
    invoke-virtual {v2}, Landroidx/compose/foundation/text/r8;->i()Landroidx/compose/ui/text/m4;

    .line 98
    move-result-object v9

    .line 99
    move/from16 v15, p4

    .line 101
    move/from16 v16, p5

    .line 103
    invoke-static/range {v9 .. v16}, Landroidx/compose/foundation/text/selection/i2;->b(Landroidx/compose/ui/text/m4;IIIJZZ)Landroidx/compose/foundation/text/selection/f2;

    .line 106
    move-result-object v2

    .line 107
    move-object v9, v2

    .line 108
    check-cast v9, Landroidx/compose/foundation/text/selection/i4;

    .line 110
    invoke-virtual {v9, v6}, Landroidx/compose/foundation/text/selection/i4;->f(Landroidx/compose/foundation/text/selection/f2;)Z

    .line 113
    move-result v6

    .line 114
    if-nez v6, :cond_7

    .line 116
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 119
    move-result-wide v1

    .line 120
    return-wide v1

    .line 121
    :cond_7
    iput-object v2, v0, Landroidx/compose/foundation/text/selection/s4;->w:Landroidx/compose/foundation/text/selection/f2;

    .line 123
    iput v4, v0, Landroidx/compose/foundation/text/selection/s4;->u:I

    .line 125
    move-object/from16 v4, p6

    .line 127
    invoke-interface {v4, v2}, Landroidx/compose/foundation/text/selection/c1;->a(Landroidx/compose/foundation/text/selection/f2;)Landroidx/compose/foundation/text/selection/w0;

    .line 130
    move-result-object v2

    .line 131
    iget-object v4, v0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 133
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 136
    move-result-object v6

    .line 137
    invoke-virtual {v6}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 140
    move-result v6

    .line 141
    invoke-interface {v4, v6}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 144
    move-result v4

    .line 145
    iget-object v6, v0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 147
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 154
    move-result v2

    .line 155
    invoke-interface {v6, v2}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 158
    move-result v2

    .line 159
    invoke-static {v4, v2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 162
    move-result-wide v9

    .line 163
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 166
    move-result-wide v11

    .line 167
    invoke-static {v9, v10, v11, v12}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 170
    move-result v2

    .line 171
    if-eqz v2, :cond_8

    .line 173
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 176
    move-result-wide v1

    .line 177
    return-wide v1

    .line 178
    :cond_8
    invoke-static {v9, v10}, Landroidx/compose/ui/text/t4;->m(J)Z

    .line 181
    move-result v2

    .line 182
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 185
    move-result-wide v11

    .line 186
    invoke-static {v11, v12}, Landroidx/compose/ui/text/t4;->m(J)Z

    .line 189
    move-result v4

    .line 190
    const/4 v6, 0x1

    .line 191
    if-eq v2, v4, :cond_9

    .line 193
    and-long/2addr v7, v9

    .line 194
    long-to-int v2, v7

    .line 195
    shr-long v4, v9, v5

    .line 197
    long-to-int v4, v4

    .line 198
    invoke-static {v2, v4}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 201
    move-result-wide v4

    .line 202
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 205
    move-result-wide v7

    .line 206
    invoke-static {v4, v5, v7, v8}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 209
    move-result v2

    .line 210
    if-eqz v2, :cond_9

    .line 212
    move v2, v6

    .line 213
    goto :goto_4

    .line 214
    :cond_9
    move v2, v3

    .line 215
    :goto_4
    invoke-static {v9, v10}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 218
    move-result v4

    .line 219
    if-eqz v4, :cond_a

    .line 221
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 224
    move-result-wide v4

    .line 225
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 228
    move-result v4

    .line 229
    if-eqz v4, :cond_a

    .line 231
    move v4, v6

    .line 232
    goto :goto_5

    .line 233
    :cond_a
    move v4, v3

    .line 234
    :goto_5
    if-eqz v1, :cond_b

    .line 236
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 239
    move-result-object v5

    .line 240
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 243
    move-result v5

    .line 244
    if-lez v5, :cond_b

    .line 246
    if-nez v2, :cond_b

    .line 248
    if-nez v4, :cond_b

    .line 250
    if-eqz p8, :cond_b

    .line 252
    iget-object v2, v0, Landroidx/compose/foundation/text/selection/s4;->l:Lq0/a;

    .line 254
    if-eqz v2, :cond_b

    .line 256
    invoke-virtual/range {p8 .. p8}, Lq0/b;->g()I

    .line 259
    move-result v4

    .line 260
    invoke-interface {v2, v4}, Lq0/a;->a(I)V

    .line 263
    :cond_b
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 266
    move-result-object v2

    .line 267
    invoke-direct {v0, v2, v9, v10}, Landroidx/compose/foundation/text/selection/s4;->G(Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;

    .line 270
    move-result-object v2

    .line 271
    iget-object v4, v0, Landroidx/compose/foundation/text/selection/s4;->c:Lkotlin/jvm/functions/Function1;

    .line 273
    invoke-interface {v4, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    invoke-static {v9, v10}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 279
    move-result-object v2

    .line 280
    iput-object v2, v0, Landroidx/compose/foundation/text/selection/s4;->x:Landroidx/compose/ui/text/t4;

    .line 282
    if-nez v1, :cond_c

    .line 284
    invoke-static {v9, v10}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 287
    move-result v2

    .line 288
    xor-int/2addr v2, v6

    .line 289
    invoke-direct {v0, v2}, Landroidx/compose/foundation/text/selection/s4;->k1(Z)V

    .line 292
    :cond_c
    iget-object v2, v0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 294
    if-eqz v2, :cond_d

    .line 296
    invoke-virtual {v2, v1}, Landroidx/compose/foundation/text/s5;->N(Z)V

    .line 299
    :cond_d
    iget-object v1, v0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 301
    if-eqz v1, :cond_f

    .line 303
    invoke-static {v9, v10}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 306
    move-result v2

    .line 307
    if-nez v2, :cond_e

    .line 309
    invoke-static {v0, v6}, Landroidx/compose/foundation/text/selection/f5;->s(Landroidx/compose/foundation/text/selection/s4;Z)Z

    .line 312
    move-result v2

    .line 313
    if-eqz v2, :cond_e

    .line 315
    move v2, v6

    .line 316
    goto :goto_6

    .line 317
    :cond_e
    move v2, v3

    .line 318
    :goto_6
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/text/s5;->Y(Z)V

    .line 321
    :cond_f
    iget-object v1, v0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 323
    if-eqz v1, :cond_11

    .line 325
    invoke-static {v9, v10}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 328
    move-result v2

    .line 329
    if-nez v2, :cond_10

    .line 331
    invoke-static {v0, v3}, Landroidx/compose/foundation/text/selection/f5;->s(Landroidx/compose/foundation/text/selection/s4;Z)Z

    .line 334
    move-result v2

    .line 335
    if-eqz v2, :cond_10

    .line 337
    move v2, v6

    .line 338
    goto :goto_7

    .line 339
    :cond_10
    move v2, v3

    .line 340
    :goto_7
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/text/s5;->X(Z)V

    .line 343
    :cond_11
    iget-object v1, v0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 345
    if-eqz v1, :cond_13

    .line 347
    invoke-static {v9, v10}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 350
    move-result v2

    .line 351
    if-eqz v2, :cond_12

    .line 353
    invoke-static {v0, v6}, Landroidx/compose/foundation/text/selection/f5;->s(Landroidx/compose/foundation/text/selection/s4;Z)Z

    .line 356
    move-result v2

    .line 357
    if-eqz v2, :cond_12

    .line 359
    move v3, v6

    .line 360
    :cond_12
    invoke-virtual {v1, v3}, Landroidx/compose/foundation/text/s5;->V(Z)V

    .line 363
    :cond_13
    return-wide v9

    .line 364
    :cond_14
    :goto_8
    sget-object v1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 366
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 369
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 372
    move-result-wide v1

    .line 373
    return-wide v1
.end method

.method public static final synthetic m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->M0(Lo0/g;)V

    .line 4
    return-void
.end method

.method public static final synthetic n(Landroidx/compose/foundation/text/selection/s4;J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/text/selection/s4;->p:J

    .line 3
    return-void
.end method

.method public static final synthetic o(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/t4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->q:Landroidx/compose/ui/text/t4;

    .line 3
    return-void
.end method

.method public static synthetic o0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final synthetic p(Landroidx/compose/foundation/text/selection/s4;J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/text/selection/s4;->r:J

    .line 3
    return-void
.end method

.method public static final synthetic q(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/m4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->O0(Landroidx/compose/foundation/text/m4;)V

    .line 4
    return-void
.end method

.method public static final synthetic r(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/n4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->S0(Landroidx/compose/foundation/text/n4;)V

    .line 4
    return-void
.end method

.method public static synthetic r0()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final synthetic s(Landroidx/compose/foundation/text/selection/s4;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/text/selection/s4;->u:I

    .line 3
    return-void
.end method

.method public static final synthetic t(Landroidx/compose/foundation/text/selection/s4;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->k1(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic u(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p8}, Landroidx/compose/foundation/text/selection/s4;->l1(Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method


# virtual methods
.method public final A()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->j(J)I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 24
    move-result v1

    .line 25
    if-eq v0, v1, :cond_0

    .line 27
    const/4 v0, 0x1

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method public final A0()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->e0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->X()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 15
    instance-of v0, v0, Landroidx/compose/ui/text/input/o0;

    .line 17
    if-nez v0, :cond_0

    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public final B()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 13
    move-result-wide v1

    .line 14
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/text/s5;->K(J)V

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    sget-object v1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 29
    move-result-wide v1

    .line 30
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/text/s5;->U(J)V

    .line 33
    :cond_1
    return-void
.end method

.method public final C(Z)Lkotlinx/coroutines/m2;
    .locals 6
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->i:Lkotlinx/coroutines/r0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 8
    new-instance v3, Landroidx/compose/foundation/text/selection/s4$d;

    .line 10
    invoke-direct {v3, p0, p1, v1}, Landroidx/compose/foundation/text/selection/s4$d;-><init>(Landroidx/compose/foundation/text/selection/s4;ZLkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v4, 0x1

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    return-object v1
.end method

.method public final C0()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->X()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final D0()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->v:Landroidx/compose/ui/text/input/y0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    xor-int/lit8 v0, v0, 0x1

    .line 21
    return v0
.end method

.method public final E(Z)Landroidx/compose/ui/text/f;
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->e0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 9
    instance-of v0, v0, Landroidx/compose/ui/text/input/o0;

    .line 11
    if-nez v0, :cond_1

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Landroidx/compose/ui/text/input/z0;->a(Landroidx/compose/ui/text/input/y0;)Landroidx/compose/ui/text/f;

    .line 20
    move-result-object v0

    .line 21
    if-nez p1, :cond_0

    .line 23
    return-object v0

    .line 24
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 31
    move-result-wide v1

    .line 32
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 43
    move-result-object v1

    .line 44
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 47
    move-result-wide v2

    .line 48
    invoke-direct {p0, v1, v2, v3}, Landroidx/compose/foundation/text/selection/s4;->G(Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;

    .line 51
    move-result-object p1

    .line 52
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4;->c:Lkotlin/jvm/functions/Function1;

    .line 54
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    sget-object p1, Landroidx/compose/foundation/text/n4;->None:Landroidx/compose/foundation/text/n4;

    .line 59
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->S0(Landroidx/compose/foundation/text/n4;)V

    .line 62
    return-object v0

    .line 63
    :cond_1
    const/4 p1, 0x0

    .line 64
    return-object p1
.end method

.method public final G0()Lkotlinx/coroutines/m2;
    .locals 6
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->i:Lkotlinx/coroutines/r0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 8
    new-instance v3, Landroidx/compose/foundation/text/selection/s4$j;

    .line 10
    invoke-direct {v3, p0, v1}, Landroidx/compose/foundation/text/selection/s4$j;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v4, 0x1

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_0
    return-object v1
.end method

.method public final H()Landroidx/compose/foundation/text/r6;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/s4$e;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/selection/s4$e;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 6
    return-object v0
.end method

.method public final H0(Landroidx/compose/ui/text/f;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->X()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 23
    move-result v1

    .line 24
    invoke-static {v0, v1}, Landroidx/compose/ui/text/input/z0;->c(Landroidx/compose/ui/text/input/y0;I)Landroidx/compose/ui/text/f;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/f;->t(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 47
    move-result v2

    .line 48
    invoke-static {v1, v2}, Landroidx/compose/ui/text/input/z0;->b(Landroidx/compose/ui/text/input/y0;I)Landroidx/compose/ui/text/f;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/f;->t(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;

    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 63
    move-result-wide v1

    .line 64
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 67
    move-result v1

    .line 68
    invoke-virtual {p1}, Landroidx/compose/ui/text/f;->length()I

    .line 71
    move-result p1

    .line 72
    add-int/2addr p1, v1

    .line 73
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 76
    move-result-wide v1

    .line 77
    invoke-direct {p0, v0, v1, v2}, Landroidx/compose/foundation/text/selection/s4;->G(Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;

    .line 80
    move-result-object p1

    .line 81
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->c:Lkotlin/jvm/functions/Function1;

    .line 83
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    sget-object p1, Landroidx/compose/foundation/text/n4;->None:Landroidx/compose/foundation/text/n4;

    .line 88
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->S0(Landroidx/compose/foundation/text/n4;)V

    .line 91
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->a:Landroidx/compose/foundation/text/q9;

    .line 93
    if-eqz p1, :cond_1

    .line 95
    invoke-virtual {p1}, Landroidx/compose/foundation/text/q9;->a()V

    .line 98
    :cond_1
    :goto_0
    return-void
.end method

.method public final I()Lkotlinx/coroutines/m2;
    .locals 6
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->i:Lkotlinx/coroutines/r0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 8
    new-instance v3, Landroidx/compose/foundation/text/selection/s4$f;

    .line 10
    invoke-direct {v3, p0, v1}, Landroidx/compose/foundation/text/selection/s4$f;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v4, 0x1

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_0
    return-object v1
.end method

.method public final I0()V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-static {v2, v1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 25
    move-result-wide v1

    .line 26
    invoke-direct {p0, v0, v1, v2}, Landroidx/compose/foundation/text/selection/s4;->G(Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;

    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4;->c:Lkotlin/jvm/functions/Function1;

    .line 32
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 38
    move-result-wide v1

    .line 39
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Landroidx/compose/foundation/text/selection/s4;->x:Landroidx/compose/ui/text/t4;

    .line 45
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/s4;->v:Landroidx/compose/ui/text/input/y0;

    .line 47
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 50
    move-result-wide v4

    .line 51
    const/4 v7, 0x5

    .line 52
    const/4 v8, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v6, 0x0

    .line 55
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/text/input/y0;->h(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/t4;ILjava/lang/Object;)Landroidx/compose/ui/text/input/y0;

    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->v:Landroidx/compose/ui/text/input/y0;

    .line 61
    const/4 v0, 0x1

    .line 62
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/selection/s4;->M(Z)V

    .line 65
    return-void
.end method

.method public final J()Landroidx/compose/ui/text/f;
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->e0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->X()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 15
    instance-of v0, v0, Landroidx/compose/ui/text/input/o0;

    .line 17
    if-nez v0, :cond_1

    .line 19
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Landroidx/compose/ui/text/input/z0;->a(Landroidx/compose/ui/text/input/y0;)Landroidx/compose/ui/text/f;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 42
    move-result v2

    .line 43
    invoke-static {v1, v2}, Landroidx/compose/ui/text/input/z0;->c(Landroidx/compose/ui/text/input/y0;I)Landroidx/compose/ui/text/f;

    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 62
    move-result v3

    .line 63
    invoke-static {v2, v3}, Landroidx/compose/ui/text/input/z0;->b(Landroidx/compose/ui/text/input/y0;I)Landroidx/compose/ui/text/f;

    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v1, v2}, Landroidx/compose/ui/text/f;->t(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;

    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 78
    move-result-wide v2

    .line 79
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 82
    move-result v2

    .line 83
    invoke-static {v2, v2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 86
    move-result-wide v2

    .line 87
    invoke-direct {p0, v1, v2, v3}, Landroidx/compose/foundation/text/selection/s4;->G(Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;

    .line 90
    move-result-object v1

    .line 91
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/s4;->c:Lkotlin/jvm/functions/Function1;

    .line 93
    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    sget-object v1, Landroidx/compose/foundation/text/n4;->None:Landroidx/compose/foundation/text/n4;

    .line 98
    invoke-direct {p0, v1}, Landroidx/compose/foundation/text/selection/s4;->S0(Landroidx/compose/foundation/text/n4;)V

    .line 101
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4;->a:Landroidx/compose/foundation/text/q9;

    .line 103
    if-eqz v1, :cond_0

    .line 105
    invoke-virtual {v1}, Landroidx/compose/foundation/text/q9;->a()V

    .line 108
    :cond_0
    return-object v0

    .line 109
    :cond_1
    const/4 v0, 0x0

    .line 110
    return-object v0
.end method

.method public final J0(J)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/r8;->i()Landroidx/compose/ui/text/m4;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/text/r8;->m(J)J

    .line 19
    move-result-wide v2

    .line 20
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 27
    move-result-wide v4

    .line 28
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 31
    move-result-object v0

    .line 32
    invoke-static {v1, v2, v3, v0}, Landroidx/compose/foundation/text/q8;->c(Landroidx/compose/ui/text/m4;JLandroidx/compose/ui/text/t4;)Z

    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 38
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 41
    move-result-object v2

    .line 42
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 44
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->o()Landroidx/compose/foundation/text/selection/c1;

    .line 47
    move-result-object v7

    .line 48
    const/4 v8, 0x0

    .line 49
    const/4 v9, 0x0

    .line 50
    const/4 v5, 0x1

    .line 51
    const/4 v6, 0x0

    .line 52
    move-object v1, p0

    .line 53
    move-wide v3, p1

    .line 54
    invoke-direct/range {v1 .. v9}, Landroidx/compose/foundation/text/selection/s4;->l1(Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J

    .line 57
    :cond_1
    :goto_0
    return-void
.end method

.method public final K(Lo0/g;)V
    .locals 8
    .param p1    # Lo0/g;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 15
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 22
    move-result-object v0

    .line 23
    :goto_0
    move-object v1, v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    if-eqz p1, :cond_1

    .line 29
    if-eqz v1, :cond_1

    .line 31
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 33
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 36
    move-result-wide v2

    .line 37
    const/4 v5, 0x2

    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/text/r8;->h(Landroidx/compose/foundation/text/r8;JZILjava/lang/Object;)I

    .line 43
    move-result v1

    .line 44
    invoke-interface {v0, v1}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 47
    move-result v0

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 56
    move-result-wide v0

    .line 57
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 60
    move-result v0

    .line 61
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 64
    move-result-object v1

    .line 65
    invoke-static {v0, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 68
    move-result-wide v3

    .line 69
    const/4 v6, 0x5

    .line 70
    const/4 v7, 0x0

    .line 71
    const/4 v2, 0x0

    .line 72
    const/4 v5, 0x0

    .line 73
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/text/input/y0;->h(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/t4;ILjava/lang/Object;)Landroidx/compose/ui/text/input/y0;

    .line 76
    move-result-object v0

    .line 77
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4;->c:Lkotlin/jvm/functions/Function1;

    .line 79
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 85
    move-result-wide v0

    .line 86
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 89
    move-result-object v0

    .line 90
    iput-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->x:Landroidx/compose/ui/text/t4;

    .line 92
    :cond_2
    if-eqz p1, :cond_3

    .line 94
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 101
    move-result-object p1

    .line 102
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 105
    move-result p1

    .line 106
    if-lez p1, :cond_3

    .line 108
    sget-object p1, Landroidx/compose/foundation/text/n4;->Cursor:Landroidx/compose/foundation/text/n4;

    .line 110
    goto :goto_3

    .line 111
    :cond_3
    sget-object p1, Landroidx/compose/foundation/text/n4;->None:Landroidx/compose/foundation/text/n4;

    .line 113
    :goto_3
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->S0(Landroidx/compose/foundation/text/n4;)V

    .line 116
    const/4 p1, 0x0

    .line 117
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->k1(Z)V

    .line 120
    return-void
.end method

.method public final K0(Landroidx/compose/ui/platform/h1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/platform/h1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->h:Landroidx/compose/ui/platform/h1;

    .line 3
    return-void
.end method

.method public final L0(Lkotlinx/coroutines/r0;)V
    .locals 0
    .param p1    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->i:Lkotlinx/coroutines/r0;

    .line 3
    return-void
.end method

.method public final M(Z)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->h()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->m:Landroidx/compose/ui/focus/k0;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/ui/focus/k0;->j(Landroidx/compose/ui/focus/k0;IILjava/lang/Object;)Z

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->v:Landroidx/compose/ui/text/input/y0;

    .line 27
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->k1(Z)V

    .line 30
    sget-object p1, Landroidx/compose/foundation/text/n4;->Selection:Landroidx/compose/foundation/text/n4;

    .line 32
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/s4;->S0(Landroidx/compose/foundation/text/n4;)V

    .line 35
    return-void
.end method

.method public final N0(J)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/text/s5;->K(J)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    sget-object v1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 20
    move-result-wide v1

    .line 21
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/text/s5;->U(J)V

    .line 24
    :cond_1
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_2

    .line 30
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->O()V

    .line 33
    :cond_2
    return-void
.end method

.method public final O()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/selection/s4;->k1(Z)V

    .line 5
    sget-object v0, Landroidx/compose/foundation/text/n4;->None:Landroidx/compose/foundation/text/n4;

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/selection/s4;->S0(Landroidx/compose/foundation/text/n4;)V

    .line 10
    return-void
.end method

.method public final P()Landroidx/compose/ui/platform/h1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->h:Landroidx/compose/ui/platform/h1;

    .line 3
    return-object v0
.end method

.method public final P0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final Q0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final R()Landroidx/compose/ui/g0;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->Y()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 9
    return-object v0

    .line 10
    :cond_0
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 12
    new-instance v1, Landroidx/compose/foundation/text/selection/s4$a;

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, v2}, Landroidx/compose/foundation/text/selection/s4$a;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 18
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/contextmenu/modifier/k;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;

    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4;->z:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 24
    new-instance v3, Landroidx/compose/foundation/text/selection/s4$b;

    .line 26
    invoke-direct {v3, p0, v2}, Landroidx/compose/foundation/text/selection/s4$b;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 29
    new-instance v4, Landroidx/compose/foundation/text/selection/s4$c;

    .line 31
    invoke-direct {v4, p0, v2}, Landroidx/compose/foundation/text/selection/s4$c;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 34
    new-instance v2, Landroidx/compose/foundation/text/selection/r4;

    .line 36
    invoke-direct {v2, p0}, Landroidx/compose/foundation/text/selection/r4;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 39
    invoke-static {v0, v1, v3, v4, v2}, Landroidx/compose/foundation/text/contextmenu/modifier/q;->a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method

.method public final R0(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->m:Landroidx/compose/ui/focus/k0;

    .line 3
    return-void
.end method

.method public final T()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->i:Lkotlinx/coroutines/r0;

    .line 3
    return-object v0
.end method

.method public final T0(Lq0/a;)V
    .locals 0
    .param p1    # Lq0/a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->l:Lq0/a;

    .line 3
    return-void
.end method

.method public final U()Lo0/g;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->t:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/g;

    .line 9
    return-object v0
.end method

.method public final V(Landroidx/compose/ui/unit/e;)J
    .locals 7
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 10
    move-result-wide v1

    .line 11
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, v1}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-virtual {v1}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 26
    move-result-object v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x0

    .line 29
    :goto_0
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 32
    invoke-virtual {v1}, Landroidx/compose/foundation/text/r8;->i()Landroidx/compose/ui/text/m4;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Landroidx/compose/ui/text/f;->length()I

    .line 47
    move-result v2

    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-static {v0, v3, v2}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 52
    move-result v0

    .line 53
    invoke-virtual {v1, v0}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Lo0/j;->t()F

    .line 60
    move-result v1

    .line 61
    invoke-static {}, Landroidx/compose/foundation/text/v6;->a()F

    .line 64
    move-result v2

    .line 65
    invoke-interface {p1, v2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 68
    move-result p1

    .line 69
    const/4 v2, 0x2

    .line 70
    int-to-float v2, v2

    .line 71
    div-float/2addr p1, v2

    .line 72
    add-float/2addr p1, v1

    .line 73
    invoke-virtual {v0}, Lo0/j;->j()F

    .line 76
    move-result v0

    .line 77
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 80
    move-result p1

    .line 81
    int-to-long v1, p1

    .line 82
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 85
    move-result p1

    .line 86
    int-to-long v3, p1

    .line 87
    const/16 p1, 0x20

    .line 89
    shl-long v0, v1, p1

    .line 91
    const-wide v5, 0xffffffffL

    .line 96
    and-long v2, v3, v5

    .line 98
    or-long/2addr v0, v2

    .line 99
    return-wide v0
.end method

.method public final V0(Landroidx/compose/ui/text/t4;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/t4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->x:Landroidx/compose/ui/text/t4;

    .line 3
    return-void
.end method

.method public final W()Landroidx/compose/foundation/text/m4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->s:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/m4;

    .line 9
    return-object v0
.end method

.method public final W0(Landroidx/compose/ui/text/input/m0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/input/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 3
    return-void
.end method

.method public final X()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final X0(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/input/y0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->c:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final Y()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final Y0(Landroidx/compose/foundation/text/selection/b0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/selection/b0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->j:Landroidx/compose/foundation/text/selection/b0;

    .line 3
    return-void
.end method

.method public final Z()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->m:Landroidx/compose/ui/focus/k0;

    .line 3
    return-object v0
.end method

.method public final Z0(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->g:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final a0(Z)F
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 14
    move-result p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 23
    move-result-wide v0

    .line 24
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 27
    move-result p1

    .line 28
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 38
    invoke-virtual {v0}, Landroidx/compose/foundation/text/r8;->i()Landroidx/compose/ui/text/m4;

    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_1

    .line 44
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/q8;->b(Landroidx/compose/ui/text/m4;I)F

    .line 47
    move-result p1

    .line 48
    return p1

    .line 49
    :cond_1
    const/4 p1, 0x0

    .line 50
    return p1
.end method

.method public final a1(J)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/text/s5;->U(J)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    sget-object v1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 20
    move-result-wide v1

    .line 21
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/text/s5;->K(J)V

    .line 24
    :cond_1
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_2

    .line 30
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->O()V

    .line 33
    :cond_2
    return-void
.end method

.method public final b0(Z)J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    if-eqz v0, :cond_4

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_4

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/r8;->i()Landroidx/compose/ui/text/m4;

    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->t0()Landroidx/compose/ui/text/f;

    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_1

    .line 24
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Lo0/g;->b()J

    .line 32
    move-result-wide v0

    .line 33
    return-wide v0

    .line 34
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_2

    .line 56
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 58
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    invoke-static {}, Lo0/g;->b()J

    .line 64
    move-result-wide v0

    .line 65
    return-wide v0

    .line 66
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 73
    move-result-wide v1

    .line 74
    if-eqz p1, :cond_3

    .line 76
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 79
    move-result v1

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 84
    move-result v1

    .line 85
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 87
    invoke-interface {v2, v1}, Landroidx/compose/ui/text/input/m0;->b(I)I

    .line 90
    move-result v1

    .line 91
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 98
    move-result-wide v2

    .line 99
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->m(J)Z

    .line 102
    move-result v2

    .line 103
    invoke-static {v0, v1, p1, v2}, Landroidx/compose/foundation/text/selection/y5;->b(Landroidx/compose/ui/text/m4;IZZ)J

    .line 106
    move-result-wide v0

    .line 107
    return-wide v0

    .line 108
    :cond_4
    :goto_1
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 110
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    invoke-static {}, Lo0/g;->b()J

    .line 116
    move-result-wide v0

    .line 117
    return-wide v0
.end method

.method public final b1(Landroidx/compose/foundation/text/s5;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/s5;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    return-void
.end method

.method public final c0()Lq0/a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->l:Lq0/a;

    .line 3
    return-object v0
.end method

.method public final c1(Landroidx/compose/ui/platform/b5;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/platform/b5;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->k:Landroidx/compose/ui/platform/b5;

    .line 3
    return-void
.end method

.method public final d1(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/selection/s4;->C:Z

    .line 3
    return-void
.end method

.method public final e1(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/contextmenu/modifier/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->z:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 3
    return-void
.end method

.method public final f0()Landroidx/compose/ui/text/t4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->x:Landroidx/compose/ui/text/t4;

    .line 3
    return-object v0
.end method

.method public final f1(Landroidx/compose/ui/text/input/y0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->x:Landroidx/compose/ui/text/t4;

    .line 16
    return-void
.end method

.method public final g0()Landroidx/compose/foundation/text/selection/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->B:Landroidx/compose/foundation/text/selection/v;

    .line 3
    return-object v0
.end method

.method public final g1(Landroidx/compose/ui/text/input/j1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/input/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 3
    return-void
.end method

.method public final h0()Landroidx/compose/ui/text/input/m0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->b:Landroidx/compose/ui/text/input/m0;

    .line 3
    return-object v0
.end method

.method public final h1()V
    .locals 5

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 12
    move-result-object v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 18
    move-result-object v3

    .line 19
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->Y()Z

    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_3

    .line 25
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 27
    if-eqz v4, :cond_1

    .line 29
    invoke-virtual {v4}, Landroidx/compose/foundation/text/s5;->D()Z

    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_1

    .line 35
    goto :goto_1

    .line 36
    :catchall_0
    move-exception v4

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 43
    sget-boolean v0, Landroidx/compose/foundation/k2;->b:Z

    .line 45
    if-eqz v0, :cond_2

    .line 47
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->z:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 49
    invoke-virtual {v0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->g()V

    .line 52
    return-void

    .line 53
    :cond_2
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->i1()Lkotlinx/coroutines/m2;

    .line 56
    return-void

    .line 57
    :cond_3
    :goto_1
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 60
    return-void

    .line 61
    :goto_2
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 64
    throw v4
.end method

.method public final i0()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/text/input/y0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->c:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final j0()Landroidx/compose/foundation/text/selection/b0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->j:Landroidx/compose/foundation/text/selection/b0;

    .line 3
    return-object v0
.end method

.method public final j1(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/text/selection/s4$m;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/selection/s4$m;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/selection/s4$m;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/selection/s4$m;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/selection/s4$m;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/selection/s4$m;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/text/selection/s4$m;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/text/selection/s4$m;->d:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object v0, v0, Landroidx/compose/foundation/text/selection/s4$m;->a:Ljava/lang/Object;

    .line 38
    check-cast v0, Landroidx/compose/foundation/text/selection/s4;

    .line 40
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 46
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1

    .line 52
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4;->h:Landroidx/compose/ui/platform/h1;

    .line 57
    if-eqz p1, :cond_4

    .line 59
    iput-object p0, v0, Landroidx/compose/foundation/text/selection/s4$m;->a:Ljava/lang/Object;

    .line 61
    iput v3, v0, Landroidx/compose/foundation/text/selection/s4$m;->d:I

    .line 63
    invoke-static {p0, v0}, Landroidx/compose/foundation/text/selection/s5;->x(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    move-result-object p1

    .line 67
    if-ne p1, v1, :cond_3

    .line 69
    return-object v1

    .line 70
    :cond_3
    move-object v0, p0

    .line 71
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 73
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 76
    iget-object v0, v0, Landroidx/compose/foundation/text/selection/s4;->y:Landroidx/compose/runtime/e5;

    .line 78
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 81
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    return-object p1
.end method

.method public final k0()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->g:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final l0()Landroidx/compose/foundation/text/s5;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    return-object v0
.end method

.method public final m0()Landroidx/compose/ui/platform/b5;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->k:Landroidx/compose/ui/platform/b5;

    .line 3
    return-object v0
.end method

.method public final n0()Z
    .locals 2

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/s4;->C:Z

    .line 7
    return v0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->k:Landroidx/compose/ui/platform/b5;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-interface {v0}, Landroidx/compose/ui/platform/b5;->getStatus()Landroidx/compose/ui/platform/d5;

    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    :goto_0
    sget-object v1, Landroidx/compose/ui/platform/d5;->Shown:Landroidx/compose/ui/platform/d5;

    .line 20
    if-ne v0, v1, :cond_2

    .line 22
    const/4 v0, 0x1

    .line 23
    return v0

    .line 24
    :cond_2
    const/4 v0, 0x0

    .line 25
    return v0
.end method

.method public final p0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/s4;->C:Z

    .line 3
    return v0
.end method

.method public final q0()Landroidx/compose/foundation/text/contextmenu/modifier/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->z:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 3
    return-object v0
.end method

.method public final s0()Landroidx/compose/foundation/text/r6;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->A:Landroidx/compose/foundation/text/r6;

    .line 3
    return-object v0
.end method

.method public final t0()Landroidx/compose/ui/text/f;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->d:Landroidx/compose/foundation/text/s5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->A()Landroidx/compose/foundation/text/p6;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/p6;->n()Landroidx/compose/ui/text/f;

    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return-object v0
.end method

.method public final u0()Landroidx/compose/foundation/text/q9;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->a:Landroidx/compose/foundation/text/q9;

    .line 3
    return-object v0
.end method

.method public final v()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->g:Lkotlin/jvm/functions/Function0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    :cond_0
    return-void
.end method

.method public final v0()Landroidx/compose/ui/text/input/y0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/input/y0;

    .line 9
    return-object v0
.end method

.method public final w()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->X()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public final w0()Landroidx/compose/ui/text/input/j1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 3
    return-object v0
.end method

.method public final x()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->e0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 9
    instance-of v0, v0, Landroidx/compose/ui/text/input/o0;

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->h:Landroidx/compose/ui/platform/h1;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final x0(Z)Landroidx/compose/foundation/text/r6;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/s4$g;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/selection/s4$g;-><init>(Landroidx/compose/foundation/text/selection/s4;Z)V

    .line 6
    return-object v0
.end method

.method public final y()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->e0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->X()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 15
    instance-of v0, v0, Landroidx/compose/ui/text/input/o0;

    .line 17
    if-nez v0, :cond_0

    .line 19
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->h:Landroidx/compose/ui/platform/h1;

    .line 21
    if-eqz v0, :cond_0

    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method public final y0()V
    .locals 2

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->z:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->c()V

    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->k:Landroidx/compose/ui/platform/b5;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-interface {v0}, Landroidx/compose/ui/platform/b5;->getStatus()Landroidx/compose/ui/platform/d5;

    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    sget-object v1, Landroidx/compose/ui/platform/d5;->Shown:Landroidx/compose/ui/platform/d5;

    .line 23
    if-ne v0, v1, :cond_2

    .line 25
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->k:Landroidx/compose/ui/platform/b5;

    .line 27
    if-eqz v0, :cond_2

    .line 29
    invoke-interface {v0}, Landroidx/compose/ui/platform/b5;->c()V

    .line 32
    :cond_2
    return-void
.end method

.method public final z()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->X()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->d0()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->h:Landroidx/compose/ui/platform/h1;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final z0()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4;->e0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4;->f:Landroidx/compose/ui/text/input/j1;

    .line 9
    instance-of v0, v0, Landroidx/compose/ui/text/input/o0;

    .line 11
    if-nez v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method
