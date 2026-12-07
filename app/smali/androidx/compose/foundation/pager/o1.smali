.class public abstract Landroidx/compose/foundation/pager/o1;
.super Ljava/lang/Object;
.source "PagerState.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/b5;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 5 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1069:1\n97#2,4:1070\n97#2,4:1102\n97#2,4:1143\n85#3:1074\n117#3,2:1075\n85#3:1095\n85#3:1096\n85#3:1098\n117#3,2:1099\n85#3:1101\n85#3:1106\n117#3,2:1107\n85#3:1109\n117#3,2:1110\n972#4,4:1077\n972#4,4:1081\n972#4,4:1085\n972#4,4:1112\n972#4,4:1116\n972#4,4:1121\n78#5:1089\n111#5,2:1090\n78#5:1092\n111#5,2:1093\n128#6:1097\n1#7:1120\n614#8,7:1125\n614#8,7:1147\n614#8,7:1154\n69#9:1132\n65#9:1135\n65#9:1138\n69#9:1141\n70#10:1133\n60#10:1136\n60#10:1139\n70#10:1142\n23#11:1134\n23#11:1137\n23#11:1140\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n*L\n184#1:1070,4\n664#1:1102,4\n902#1:1143,4\n191#1:1074\n191#1:1075,2\n407#1:1095\n425#1:1096\n515#1:1098\n515#1:1099,2\n532#1:1101\n707#1:1106\n707#1:1107,2\n710#1:1109\n710#1:1110,2\n225#1:1077,4\n282#1:1081,4\n292#1:1085,4\n741#1:1112,4\n745#1:1116,4\n770#1:1121,4\n393#1:1089\n393#1:1090,2\n395#1:1092\n395#1:1093,2\n497#1:1097\n775#1:1125,7\n915#1:1147,7\n465#1:1154,7\n799#1:1132\n801#1:1135\n805#1:1138\n805#1:1141\n799#1:1133\n801#1:1136\n805#1:1139\n805#1:1142\n799#1:1134\n801#1:1137\n805#1:1140\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\t\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0008\u0004\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0004\u00b7\u0001\u00bb\u0001\u0008\'\u0018\u00002\u00020\u0001B)\u0008\u0000\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tB\u001d\u0008\u0016\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0003\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0002*\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u001f\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008$\u0010%J\"\u0010(\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00022\u0008\u0008\u0003\u0010\'\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008(\u0010)J#\u0010+\u001a\u00020\u0010*\u00020*2\u0006\u0010&\u001a\u00020\u00022\u0008\u0008\u0003\u0010\'\u001a\u00020\u0004\u00a2\u0006\u0004\u0008+\u0010,J\u0019\u0010.\u001a\u00020\u0010*\u00020*2\u0006\u0010-\u001a\u00020\u0002\u00a2\u0006\u0004\u0008.\u0010/J\'\u00102\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u001aH\u0000\u00a2\u0006\u0004\u00082\u00103J!\u00104\u001a\u00020\u00102\u0008\u0008\u0001\u0010&\u001a\u00020\u00022\u0008\u0008\u0003\u0010\'\u001a\u00020\u0004\u00a2\u0006\u0004\u00084\u0010\nJ2\u00107\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00022\u0008\u0008\u0003\u0010\'\u001a\u00020\u00042\u000e\u0008\u0002\u00106\u001a\u0008\u0012\u0004\u0012\u00020\u000405H\u0086@\u00a2\u0006\u0004\u00087\u00108JA\u0010@\u001a\u00020\u00102\u0006\u0010:\u001a\u0002092\'\u0010?\u001a#\u0008\u0001\u0012\u0004\u0012\u00020*\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100<\u0012\u0006\u0012\u0004\u0018\u00010=0;\u00a2\u0006\u0002\u0008>H\u0096@\u00a2\u0006\u0004\u0008@\u0010AJ\u0017\u0010B\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008B\u0010\rJ)\u0010E\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u001a2\u0008\u0008\u0002\u0010D\u001a\u00020\u001aH\u0000\u00a2\u0006\u0004\u0008E\u0010FJ\u000f\u0010G\u001a\u00020\u001aH\u0000\u00a2\u0006\u0004\u0008G\u0010HJ\u0015\u0010I\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0002\u00a2\u0006\u0004\u0008I\u0010JJ!\u0010M\u001a\u00020\u00022\u0006\u0010L\u001a\u00020K2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008M\u0010NR$\u0010S\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u001a8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010HR(\u0010W\u001a\u0004\u0018\u00010\u00132\u0008\u0010O\u001a\u0004\u0018\u00010\u00138\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008B\u0010T\u001a\u0004\u0008U\u0010VR+\u0010_\u001a\u00020X2\u0006\u0010Y\u001a\u00020X8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008@\u0010Z\u001a\u0004\u0008[\u0010\\\"\u0004\u0008]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR$\u0010g\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u00028\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008d\u0010e\u001a\u0004\u0008f\u0010\u000fR$\u0010j\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u00028\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008h\u0010e\u001a\u0004\u0008i\u0010\u000fR\"\u0010p\u001a\u00020k8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008l\u0010m\u001a\u0004\u0008n\u0010\\\"\u0004\u0008o\u0010^R\"\u0010t\u001a\u00020k8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008q\u0010m\u001a\u0004\u0008r\u0010\\\"\u0004\u0008s\u0010^R\u0016\u0010v\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008u\u0010!R\u0016\u0010x\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010!R\u0014\u0010{\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008y\u0010zR$\u0010~\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u00028\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008|\u0010e\u001a\u0004\u0008}\u0010\u000fR\u0017\u0010\u0080\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u007f\u0010eR\'\u0010\u0085\u0001\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0016\n\u0005\u0008\u0081\u0001\u0010Q\u001a\u0005\u0008\u0082\u0001\u0010H\"\u0006\u0008\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0087\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0086\u0001\u0010eR\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008d\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u008c\u0001\u0010QR\u001f\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u008e\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u008f\u0001\u0010ZR*\u0010\u0098\u0001\u001a\u00030\u0091\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0092\u0001\u0010\u0093\u0001\u001a\u0006\u0008\u0094\u0001\u0010\u0095\u0001\"\u0006\u0008\u0096\u0001\u0010\u0097\u0001R\'\u0010\u009d\u0001\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0016\n\u0005\u0008\u0099\u0001\u0010e\u001a\u0005\u0008\u009a\u0001\u0010\u000f\"\u0006\u0008\u009b\u0001\u0010\u009c\u0001R \u0010\u00a3\u0001\u001a\u00030\u009e\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u009f\u0001\u0010\u00a0\u0001\u001a\u0006\u0008\u00a1\u0001\u0010\u00a2\u0001R1\u0010\u00a8\u0001\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020\u00028B@BX\u0082\u008e\u0002\u00a2\u0006\u0017\n\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001\u001a\u0005\u0008\u00a6\u0001\u0010\u000f\"\u0006\u0008\u00a7\u0001\u0010\u009c\u0001R1\u0010\u00ac\u0001\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020\u00028B@BX\u0082\u008e\u0002\u00a2\u0006\u0017\n\u0006\u0008\u00a9\u0001\u0010\u00a5\u0001\u001a\u0005\u0008\u00aa\u0001\u0010\u000f\"\u0006\u0008\u00ab\u0001\u0010\u009c\u0001R\u001e\u0010\u00af\u0001\u001a\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\u00087\u0010\u00ad\u0001\u001a\u0005\u0008\u00ae\u0001\u0010\u000fR\u001e\u0010-\u001a\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\u000f\n\u0006\u0008\u00b0\u0001\u0010\u00ad\u0001\u001a\u0005\u0008\u00b1\u0001\u0010\u000fR\u001f\u0010\u00b6\u0001\u001a\u00030\u00b2\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008E\u0010\u00b3\u0001\u001a\u0006\u0008\u00b4\u0001\u0010\u00b5\u0001R\u0018\u0010\u00ba\u0001\u001a\u00030\u00b7\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001R\u0017\u0010\u00bd\u0001\u001a\u00030\u00bb\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0011\u0010\u00bc\u0001R \u0010\u00c3\u0001\u001a\u00030\u00be\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001\u001a\u0006\u0008\u00c1\u0001\u0010\u00c2\u0001R\u001e\u0010\u00c7\u0001\u001a\u00030\u00c4\u00018\u0000X\u0080\u0004\u00a2\u0006\u000e\n\u0005\u0008$\u0010\u00c5\u0001\u001a\u0005\u0008m\u0010\u00c6\u0001R\u001e\u0010\u00cb\u0001\u001a\u00030\u00c8\u00018\u0000X\u0080\u0004\u00a2\u0006\u000e\n\u0005\u0008\u000e\u0010\u00c9\u0001\u001a\u0005\u0008e\u0010\u00ca\u0001R6\u0010\u00d1\u0001\u001a\u0005\u0018\u00010\u00cc\u00012\t\u0010Y\u001a\u0005\u0018\u00010\u00cc\u00018@@BX\u0080\u008e\u0002\u00a2\u0006\u0016\n\u0004\u0008!\u0010Z\u001a\u0006\u0008\u00cd\u0001\u0010\u00ce\u0001\"\u0006\u0008\u00cf\u0001\u0010\u00d0\u0001R\u001f\u0010\u00d6\u0001\u001a\u00030\u00d2\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008\u0017\u0010\u00d3\u0001\u001a\u0006\u0008\u00d4\u0001\u0010\u00d5\u0001R&\u0010\u00da\u0001\u001a\u00030\u00d7\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0014\n\u0004\u0008U\u0010m\u001a\u0005\u0008\u00d8\u0001\u0010\\\"\u0005\u0008\u00d9\u0001\u0010^R\u001f\u0010\u00df\u0001\u001a\u00030\u00db\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008e\u0010\u00dc\u0001\u001a\u0006\u0008\u00dd\u0001\u0010\u00de\u0001R\u001e\u0010\u00e3\u0001\u001a\u00030\u00e0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000e\n\u0004\u0008m\u0010Z\u001a\u0006\u0008\u00e1\u0001\u0010\u00e2\u0001R\u001f\u0010\u00e5\u0001\u001a\u00030\u00e0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008\u00c1\u0001\u0010Z\u001a\u0006\u0008\u00e4\u0001\u0010\u00e2\u0001R/\u0010\u00e8\u0001\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u001a8F@BX\u0086\u008e\u0002\u00a2\u0006\u0015\n\u0005\u0008\u00e6\u0001\u0010Z\u001a\u0004\u0008l\u0010H\"\u0006\u0008\u00e7\u0001\u0010\u0084\u0001R/\u0010\u00eb\u0001\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u001a8F@BX\u0086\u008e\u0002\u00a2\u0006\u0015\n\u0005\u0008\u00e9\u0001\u0010Z\u001a\u0004\u0008|\u0010H\"\u0006\u0008\u00ea\u0001\u0010\u0084\u0001R\u001d\u0010\u00ec\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u008e\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0094\u0001\u0010ZR\u001c\u0010\u00ed\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u008e\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008f\u0010ZR\u0016\u0010\u00ef\u0001\u001a\u00020\u00028&X\u00a6\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00ee\u0001\u0010\u000fR\u0016\u0010\u00f1\u0001\u001a\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00f0\u0001\u0010\u000fR\u0014\u0010\u00f4\u0001\u001a\u00020\u001d8F\u00a2\u0006\u0008\u001a\u0006\u0008\u00f2\u0001\u0010\u00f3\u0001R\u0016\u0010\u00f6\u0001\u001a\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00f5\u0001\u0010\u000fR\u0016\u0010\u00f8\u0001\u001a\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00f7\u0001\u0010\u000fR\u0016\u0010\u00fa\u0001\u001a\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00f9\u0001\u0010\u000fR\u0017\u0010\u00fd\u0001\u001a\u00020\u00048@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00fb\u0001\u0010\u00fc\u0001R\u0015\u0010\u0081\u0002\u001a\u00030\u00fe\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00ff\u0001\u0010\u0080\u0002R\u0012\u0010\u0003\u001a\u00020\u00028F\u00a2\u0006\u0007\u001a\u0005\u0008\u00e6\u0001\u0010\u000fR\u0013\u0010\u0005\u001a\u00020\u00048G\u00a2\u0006\u0008\u001a\u0006\u0008\u00e9\u0001\u0010\u00fc\u0001R \u0010\u0086\u0002\u001a\u00030\u0082\u00028@X\u0080\u0084\u0002\u00a2\u0006\u000f\u001a\u0005\u0008Q\u0010\u0083\u0002*\u0006\u0008\u0084\u0002\u0010\u0085\u0002R\u0015\u0010\u0087\u0002\u001a\u00020\u001a8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008P\u0010HR\u0015\u0010\u0088\u0002\u001a\u00020\u001a8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008y\u0010HR\u0015\u0010\u0089\u0002\u001a\u00020\u001a8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008q\u0010HR\u001a\u0010\u008c\u0002\u001a\u0005\u0018\u00010\u008a\u00028VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0081\u0001\u0010\u008b\u0002\u00a8\u0006\u008d\u0002"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/o1;",
        "Landroidx/compose/foundation/gestures/b5;",
        "",
        "currentPage",
        "",
        "currentPageOffsetFraction",
        "Landroidx/compose/foundation/lazy/layout/h3;",
        "prefetchScheduler",
        "<init>",
        "(IFLandroidx/compose/foundation/lazy/layout/h3;)V",
        "(IF)V",
        "delta",
        "z0",
        "(F)F",
        "E",
        "()I",
        "",
        "B",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/pager/z0;",
        "result",
        "W0",
        "(Landroidx/compose/foundation/pager/z0;)V",
        "G",
        "(I)I",
        "scrollDelta",
        "",
        "u0",
        "(F)Z",
        "Landroidx/compose/foundation/pager/l0;",
        "info",
        "y0",
        "(FLandroidx/compose/foundation/pager/l0;)V",
        "F",
        "(Landroidx/compose/foundation/pager/l0;)V",
        "forward",
        "D",
        "(ZLandroidx/compose/foundation/pager/l0;)I",
        "page",
        "pageOffsetFraction",
        "E0",
        "(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/gestures/d4;",
        "X0",
        "(Landroidx/compose/foundation/gestures/d4;IF)V",
        "targetPage",
        "Z0",
        "(Landroidx/compose/foundation/gestures/d4;I)V",
        "offsetFraction",
        "forceRemeasure",
        "U0",
        "(IFZ)V",
        "B0",
        "Landroidx/compose/animation/core/n;",
        "animationSpec",
        "x",
        "(IFLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/z4;",
        "scrollPriority",
        "Lkotlin/Function2;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "c",
        "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "b",
        "isLookingAhead",
        "visibleItemsStayedTheSame",
        "z",
        "(Landroidx/compose/foundation/pager/z0;ZZ)V",
        "v0",
        "()Z",
        "c0",
        "(I)F",
        "Landroidx/compose/foundation/pager/q0;",
        "itemProvider",
        "w0",
        "(Landroidx/compose/foundation/pager/q0;I)I",
        "value",
        "a",
        "Z",
        "Q",
        "hasLookaheadOccurred",
        "Landroidx/compose/foundation/pager/z0;",
        "H",
        "()Landroidx/compose/foundation/pager/z0;",
        "approachLayoutInfo",
        "Lo0/g;",
        "<set-?>",
        "Landroidx/compose/runtime/e5;",
        "t0",
        "()J",
        "S0",
        "(J)V",
        "upDownDifference",
        "Landroidx/compose/foundation/pager/c1;",
        "d",
        "Landroidx/compose/foundation/pager/c1;",
        "scrollPosition",
        "e",
        "I",
        "O",
        "firstVisiblePage",
        "f",
        "P",
        "firstVisiblePageOffset",
        "",
        "g",
        "J",
        "W",
        "L0",
        "maxScrollOffset",
        "h",
        "Y",
        "M0",
        "minScrollOffset",
        "i",
        "accumulator",
        "j",
        "previousPassDelta",
        "k",
        "Landroidx/compose/foundation/gestures/b5;",
        "scrollableState",
        "l",
        "V",
        "layoutWithMeasurement",
        "m",
        "layoutWithoutMeasurement",
        "n",
        "l0",
        "N0",
        "(Z)V",
        "prefetchingEnabled",
        "o",
        "indexToPrefetch",
        "Landroidx/compose/foundation/lazy/layout/t1$b;",
        "p",
        "Landroidx/compose/foundation/lazy/layout/t1$b;",
        "currentPrefetchHandle",
        "q",
        "wasPrefetchingForward",
        "Landroidx/compose/runtime/e5;",
        "r",
        "pagerLayoutInfoState",
        "Landroidx/compose/ui/unit/e;",
        "s",
        "Landroidx/compose/ui/unit/e;",
        "N",
        "()Landroidx/compose/ui/unit/e;",
        "J0",
        "(Landroidx/compose/ui/unit/e;)V",
        "density",
        "t",
        "T",
        "K0",
        "(I)V",
        "latestPageSizeWithSpacing",
        "Landroidx/compose/foundation/interaction/j;",
        "u",
        "Landroidx/compose/foundation/interaction/j;",
        "S",
        "()Landroidx/compose/foundation/interaction/j;",
        "internalInteractionSource",
        "v",
        "Landroidx/compose/runtime/c5;",
        "n0",
        "P0",
        "programmaticScrollTargetPage",
        "w",
        "r0",
        "R0",
        "settledPageState",
        "Landroidx/compose/runtime/d9;",
        "q0",
        "settledPage",
        "y",
        "s0",
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "k0",
        "()Landroidx/compose/foundation/lazy/layout/t1;",
        "prefetchState",
        "androidx/compose/foundation/pager/o1$d",
        "A",
        "Landroidx/compose/foundation/pager/o1$d;",
        "pagerCacheWindow",
        "androidx/compose/foundation/pager/o1$a",
        "Landroidx/compose/foundation/pager/o1$a;",
        "_scrollIndicatorState",
        "Landroidx/compose/foundation/pager/u;",
        "C",
        "Landroidx/compose/foundation/pager/u;",
        "K",
        "()Landroidx/compose/foundation/pager/u;",
        "cacheWindowLogic",
        "Landroidx/compose/foundation/lazy/layout/u;",
        "Landroidx/compose/foundation/lazy/layout/u;",
        "()Landroidx/compose/foundation/lazy/layout/u;",
        "beyondBoundsInfo",
        "Landroidx/compose/foundation/lazy/layout/e;",
        "Landroidx/compose/foundation/lazy/layout/e;",
        "()Landroidx/compose/foundation/lazy/layout/e;",
        "awaitLayoutModifier",
        "Landroidx/compose/ui/layout/a3;",
        "o0",
        "()Landroidx/compose/ui/layout/a3;",
        "Q0",
        "(Landroidx/compose/ui/layout/a3;)V",
        "remeasurement",
        "Landroidx/compose/ui/layout/b3;",
        "Landroidx/compose/ui/layout/b3;",
        "p0",
        "()Landroidx/compose/ui/layout/b3;",
        "remeasurementModifier",
        "Landroidx/compose/ui/unit/c;",
        "m0",
        "O0",
        "premeasureConstraints",
        "Landroidx/compose/foundation/lazy/layout/s1;",
        "Landroidx/compose/foundation/lazy/layout/s1;",
        "h0",
        "()Landroidx/compose/foundation/lazy/layout/s1;",
        "pinnedPages",
        "Landroidx/compose/foundation/lazy/layout/a3;",
        "i0",
        "()Landroidx/compose/runtime/e5;",
        "placementScopeInvalidator",
        "X",
        "measurementScopeInvalidator",
        "L",
        "I0",
        "canScrollForward",
        "M",
        "H0",
        "canScrollBackward",
        "isLastScrollForwardState",
        "isLastScrollBackwardState",
        "d0",
        "pageCount",
        "b0",
        "numMeasurePasses",
        "U",
        "()Landroidx/compose/foundation/pager/l0;",
        "layoutInfo",
        "g0",
        "pageSpacing",
        "e0",
        "pageSize",
        "f0",
        "pageSizeWithSpacing",
        "j0",
        "()F",
        "positionThresholdFraction",
        "Landroidx/compose/foundation/interaction/h;",
        "R",
        "()Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "Lkotlin/ranges/IntRange;",
        "()Lkotlin/ranges/IntRange;",
        "getNearestRange$foundation$delegate",
        "(Landroidx/compose/foundation/pager/o1;)Ljava/lang/Object;",
        "nearestRange",
        "isScrollInProgress",
        "lastScrolledForward",
        "lastScrolledBackward",
        "Landroidx/compose/foundation/z5;",
        "()Landroidx/compose/foundation/z5;",
        "scrollIndicatorState",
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
        "SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 5 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1069:1\n97#2,4:1070\n97#2,4:1102\n97#2,4:1143\n85#3:1074\n117#3,2:1075\n85#3:1095\n85#3:1096\n85#3:1098\n117#3,2:1099\n85#3:1101\n85#3:1106\n117#3,2:1107\n85#3:1109\n117#3,2:1110\n972#4,4:1077\n972#4,4:1081\n972#4,4:1085\n972#4,4:1112\n972#4,4:1116\n972#4,4:1121\n78#5:1089\n111#5,2:1090\n78#5:1092\n111#5,2:1093\n128#6:1097\n1#7:1120\n614#8,7:1125\n614#8,7:1147\n614#8,7:1154\n69#9:1132\n65#9:1135\n65#9:1138\n69#9:1141\n70#10:1133\n60#10:1136\n60#10:1139\n70#10:1142\n23#11:1134\n23#11:1137\n23#11:1140\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n*L\n184#1:1070,4\n664#1:1102,4\n902#1:1143,4\n191#1:1074\n191#1:1075,2\n407#1:1095\n425#1:1096\n515#1:1098\n515#1:1099,2\n532#1:1101\n707#1:1106\n707#1:1107,2\n710#1:1109\n710#1:1110,2\n225#1:1077,4\n282#1:1081,4\n292#1:1085,4\n741#1:1112,4\n745#1:1116,4\n770#1:1121,4\n393#1:1089\n393#1:1090,2\n395#1:1092\n395#1:1093,2\n497#1:1097\n775#1:1125,7\n915#1:1147,7\n465#1:1154,7\n799#1:1132\n801#1:1135\n805#1:1138\n805#1:1141\n799#1:1133\n801#1:1136\n805#1:1139\n805#1:1142\n799#1:1134\n801#1:1137\n805#1:1140\n*E\n"
    }
.end annotation


# static fields
.field public static final P:I


# instance fields
.field private final A:Landroidx/compose/foundation/pager/o1$d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final B:Landroidx/compose/foundation/pager/o1$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final C:Landroidx/compose/foundation/pager/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final D:Landroidx/compose/foundation/lazy/layout/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final E:Landroidx/compose/foundation/lazy/layout/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final F:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final G:Landroidx/compose/ui/layout/b3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private H:J

.field private final I:Landroidx/compose/foundation/lazy/layout/s1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final J:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final K:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final L:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final M:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final N:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final O:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private a:Z

.field private b:Landroidx/compose/foundation/pager/z0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/foundation/pager/c1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:I

.field private f:I

.field private g:J

.field private h:J

.field private i:F

.field private j:F

.field private final k:Landroidx/compose/foundation/gestures/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private l:I

.field private m:I

.field private n:Z

.field private o:I

.field private p:Landroidx/compose/foundation/lazy/layout/t1$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private q:Z

.field private r:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/foundation/pager/z0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:I

.field private final u:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final v:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final w:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final x:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final y:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final z:Landroidx/compose/foundation/lazy/layout/t1;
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
    .locals 6

    .prologue
    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/pager/o1;-><init>(IFLandroidx/compose/foundation/lazy/layout/h3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(IF)V
    .locals 1
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = -0.5
            to = 0.5
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 38
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/pager/o1;-><init>(IFLandroidx/compose/foundation/lazy/layout/h3;)V

    return-void
.end method

.method public constructor <init>(IFILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    const/4 p2, 0x0

    :cond_1
    const/4 p3, 0x0

    .line 39
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/pager/o1;-><init>(IFLandroidx/compose/foundation/lazy/layout/h3;)V

    return-void
.end method

.method public constructor <init>(IFLandroidx/compose/foundation/lazy/layout/h3;)V
    .locals 11
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = -0.5
            to = 0.5
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/lazy/layout/h3;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    float-to-double v0, p2

    const-wide/high16 v2, -0x4020000000000000L    # -0.5

    cmpg-double v2, v2, v0

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-gtz v2, :cond_0

    const-wide/high16 v5, 0x3fe0000000000000L    # 0.5

    cmpg-double v0, v0, v5

    if-gtz v0, :cond_0

    move v3, v4

    :cond_0
    if-nez v3, :cond_1

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "currentPageOffsetFraction "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, " is not within the range -0.5 to 0.5"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 4
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 5
    :cond_1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/pager/o1;->c:Landroidx/compose/runtime/e5;

    .line 8
    new-instance v0, Landroidx/compose/foundation/pager/c1;

    invoke-direct {v0, p1, p2, p0}, Landroidx/compose/foundation/pager/c1;-><init>(IFLandroidx/compose/foundation/pager/o1;)V

    iput-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 9
    iput p1, p0, Landroidx/compose/foundation/pager/o1;->e:I

    const-wide v5, 0x7fffffffffffffffL

    .line 10
    iput-wide v5, p0, Landroidx/compose/foundation/pager/o1;->g:J

    .line 11
    new-instance p2, Landroidx/compose/foundation/pager/j1;

    invoke-direct {p2, p0}, Landroidx/compose/foundation/pager/j1;-><init>(Landroidx/compose/foundation/pager/o1;)V

    invoke-static {p2}, Landroidx/compose/foundation/gestures/d5;->b(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/pager/o1;->k:Landroidx/compose/foundation/gestures/b5;

    .line 12
    iput-boolean v4, p0, Landroidx/compose/foundation/pager/o1;->n:Z

    const/4 p2, -0x1

    .line 13
    iput p2, p0, Landroidx/compose/foundation/pager/o1;->o:I

    .line 14
    invoke-static {}, Landroidx/compose/foundation/pager/s1;->p()Landroidx/compose/foundation/pager/z0;

    move-result-object v0

    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    move-result-object v3

    invoke-static {v0, v3}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/pager/o1;->r:Landroidx/compose/runtime/e5;

    .line 15
    invoke-static {}, Landroidx/compose/foundation/pager/s1;->g()Landroidx/compose/foundation/pager/s1$b;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/pager/o1;->s:Landroidx/compose/ui/unit/e;

    .line 16
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/pager/o1;->u:Landroidx/compose/foundation/interaction/j;

    .line 17
    invoke-static {p2}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/pager/o1;->v:Landroidx/compose/runtime/c5;

    .line 18
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->w:Landroidx/compose/runtime/c5;

    .line 19
    invoke-static {}, Landroidx/compose/runtime/t8;->A()Landroidx/compose/runtime/r8;

    move-result-object p1

    new-instance p2, Landroidx/compose/foundation/pager/k1;

    invoke-direct {p2, p0}, Landroidx/compose/foundation/pager/k1;-><init>(Landroidx/compose/foundation/pager/o1;)V

    invoke-static {p1, p2}, Landroidx/compose/runtime/t8;->d(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->x:Landroidx/compose/runtime/d9;

    .line 20
    invoke-static {}, Landroidx/compose/runtime/t8;->A()Landroidx/compose/runtime/r8;

    move-result-object p1

    new-instance p2, Landroidx/compose/foundation/pager/l1;

    invoke-direct {p2, p0}, Landroidx/compose/foundation/pager/l1;-><init>(Landroidx/compose/foundation/pager/o1;)V

    invoke-static {p1, p2}, Landroidx/compose/runtime/t8;->d(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->y:Landroidx/compose/runtime/d9;

    .line 21
    new-instance p1, Landroidx/compose/foundation/lazy/layout/t1;

    new-instance p2, Landroidx/compose/foundation/pager/m1;

    invoke-direct {p2, p0}, Landroidx/compose/foundation/pager/m1;-><init>(Landroidx/compose/foundation/pager/o1;)V

    invoke-direct {p1, p3, p2}, Landroidx/compose/foundation/lazy/layout/t1;-><init>(Landroidx/compose/foundation/lazy/layout/h3;Lkotlin/jvm/functions/Function1;)V

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->z:Landroidx/compose/foundation/lazy/layout/t1;

    .line 22
    new-instance p2, Landroidx/compose/foundation/pager/o1$d;

    invoke-direct {p2, p0}, Landroidx/compose/foundation/pager/o1$d;-><init>(Landroidx/compose/foundation/pager/o1;)V

    iput-object p2, p0, Landroidx/compose/foundation/pager/o1;->A:Landroidx/compose/foundation/pager/o1$d;

    .line 23
    new-instance p3, Landroidx/compose/foundation/pager/o1$a;

    invoke-direct {p3, p0}, Landroidx/compose/foundation/pager/o1$a;-><init>(Landroidx/compose/foundation/pager/o1;)V

    iput-object p3, p0, Landroidx/compose/foundation/pager/o1;->B:Landroidx/compose/foundation/pager/o1$a;

    .line 24
    new-instance p3, Landroidx/compose/foundation/pager/u;

    new-instance v0, Landroidx/compose/foundation/pager/n1;

    invoke-direct {v0, p0}, Landroidx/compose/foundation/pager/n1;-><init>(Landroidx/compose/foundation/pager/o1;)V

    invoke-direct {p3, p2, p1, v0}, Landroidx/compose/foundation/pager/u;-><init>(Landroidx/compose/foundation/lazy/layout/b0;Landroidx/compose/foundation/lazy/layout/t1;Lkotlin/jvm/functions/Function0;)V

    iput-object p3, p0, Landroidx/compose/foundation/pager/o1;->C:Landroidx/compose/foundation/pager/u;

    .line 25
    new-instance p1, Landroidx/compose/foundation/lazy/layout/u;

    invoke-direct {p1}, Landroidx/compose/foundation/lazy/layout/u;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->D:Landroidx/compose/foundation/lazy/layout/u;

    .line 26
    new-instance p1, Landroidx/compose/foundation/lazy/layout/e;

    invoke-direct {p1}, Landroidx/compose/foundation/lazy/layout/e;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->E:Landroidx/compose/foundation/lazy/layout/e;

    .line 27
    invoke-static {v1, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->F:Landroidx/compose/runtime/e5;

    .line 28
    new-instance p1, Landroidx/compose/foundation/pager/o1$e;

    invoke-direct {p1, p0}, Landroidx/compose/foundation/pager/o1$e;-><init>(Landroidx/compose/foundation/pager/o1;)V

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->G:Landroidx/compose/ui/layout/b3;

    const/16 v9, 0xf

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    .line 29
    invoke-static/range {v5 .. v10}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/compose/foundation/pager/o1;->H:J

    .line 30
    new-instance p1, Landroidx/compose/foundation/lazy/layout/s1;

    invoke-direct {p1}, Landroidx/compose/foundation/lazy/layout/s1;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->I:Landroidx/compose/foundation/lazy/layout/s1;

    .line 31
    invoke-static {v1, v4, v1}, Landroidx/compose/foundation/lazy/layout/a3;->d(Landroidx/compose/runtime/e5;ILkotlin/jvm/internal/DefaultConstructorMarker;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->J:Landroidx/compose/runtime/e5;

    .line 32
    invoke-static {v1, v4, v1}, Landroidx/compose/foundation/lazy/layout/a3;->d(Landroidx/compose/runtime/e5;ILkotlin/jvm/internal/DefaultConstructorMarker;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->K:Landroidx/compose/runtime/e5;

    .line 33
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/pager/o1;->L:Landroidx/compose/runtime/e5;

    .line 34
    invoke-static {p1, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/pager/o1;->M:Landroidx/compose/runtime/e5;

    .line 35
    invoke-static {p1, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/pager/o1;->N:Landroidx/compose/runtime/e5;

    .line 36
    invoke-static {p1, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->O:Landroidx/compose/runtime/e5;

    return-void
.end method

.method public synthetic constructor <init>(IFLandroidx/compose/foundation/lazy/layout/h3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    const/4 p2, 0x0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    const/4 p3, 0x0

    .line 37
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/pager/o1;-><init>(IFLandroidx/compose/foundation/lazy/layout/h3;)V

    return-void
.end method

.method public static synthetic A(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/z0;ZZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x4

    .line 5
    if-eqz p4, :cond_0

    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/pager/o1;->z(Landroidx/compose/foundation/pager/z0;ZZ)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: applyMeasureResult"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method private static final A0(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/lazy/layout/z2;)Lkotlin/Unit;
    .locals 4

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
    iget p0, p0, Landroidx/compose/foundation/pager/o1;->e:I

    .line 21
    invoke-interface {p1, p0}, Landroidx/compose/foundation/lazy/layout/z2;->d(I)V

    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 29
    return-object p0

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 34
    throw p0
.end method

.method private final B(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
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

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->r:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Landroidx/compose/foundation/pager/s1;->p()Landroidx/compose/foundation/pager/z0;

    .line 10
    move-result-object v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->E:Landroidx/compose/foundation/lazy/layout/e;

    .line 15
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/lazy/layout/e;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 21
    if-ne p1, v0, :cond_0

    .line 23
    return-object p1

    .line 24
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p1

    .line 27
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    return-object p1
.end method

.method private static final C(Landroidx/compose/foundation/pager/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic C0(Landroidx/compose/foundation/pager/o1;IFILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/pager/o1;->B0(IF)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: requestScrollToPage"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method private final D(ZLandroidx/compose/foundation/pager/l0;)I
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->Z()I

    .line 6
    move-result p1

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    if-gez p1, :cond_0

    .line 11
    const p1, 0x7fffffff

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->X()Ljava/util/List;

    .line 18
    move-result-object p2

    .line 19
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Landroidx/compose/foundation/pager/p;

    .line 25
    invoke-interface {p2}, Landroidx/compose/foundation/pager/p;->getIndex()I

    .line 28
    move-result p2

    .line 29
    add-int/2addr p2, p1

    .line 30
    return p2

    .line 31
    :cond_1
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->X()Ljava/util/List;

    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroidx/compose/foundation/pager/p;

    .line 41
    invoke-interface {p1}, Landroidx/compose/foundation/pager/p;->getIndex()I

    .line 44
    move-result p1

    .line 45
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->Z()I

    .line 48
    move-result p2

    .line 49
    sub-int/2addr p1, p2

    .line 50
    add-int/lit8 p1, p1, -0x1

    .line 52
    return p1
.end method

.method static D0(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/pager/o1;",
            "Landroidx/compose/foundation/z4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/foundation/gestures/d4;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/pager/o1$g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/pager/o1$g;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/pager/o1$g;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/pager/o1$g;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/pager/o1$g;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/foundation/pager/o1$g;-><init>(Landroidx/compose/foundation/pager/o1;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/pager/o1$g;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/pager/o1$g;->f:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 35
    if-eq v2, v4, :cond_2

    .line 37
    if-ne v2, v3, :cond_1

    .line 39
    iget-object p0, v0, Landroidx/compose/foundation/pager/o1$g;->a:Ljava/lang/Object;

    .line 41
    check-cast p0, Landroidx/compose/foundation/pager/o1;

    .line 43
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 46
    goto :goto_3

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p0, v0, Landroidx/compose/foundation/pager/o1$g;->c:Ljava/lang/Object;

    .line 57
    move-object p2, p0

    .line 58
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 60
    iget-object p0, v0, Landroidx/compose/foundation/pager/o1$g;->b:Ljava/lang/Object;

    .line 62
    move-object p1, p0

    .line 63
    check-cast p1, Landroidx/compose/foundation/z4;

    .line 65
    iget-object p0, v0, Landroidx/compose/foundation/pager/o1$g;->a:Ljava/lang/Object;

    .line 67
    check-cast p0, Landroidx/compose/foundation/pager/o1;

    .line 69
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 76
    iput-object p0, v0, Landroidx/compose/foundation/pager/o1$g;->a:Ljava/lang/Object;

    .line 78
    iput-object p1, v0, Landroidx/compose/foundation/pager/o1$g;->b:Ljava/lang/Object;

    .line 80
    iput-object p2, v0, Landroidx/compose/foundation/pager/o1$g;->c:Ljava/lang/Object;

    .line 82
    iput v4, v0, Landroidx/compose/foundation/pager/o1$g;->f:I

    .line 84
    invoke-direct {p0, v0}, Landroidx/compose/foundation/pager/o1;->B(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    move-result-object p3

    .line 88
    if-ne p3, v1, :cond_4

    .line 90
    goto :goto_2

    .line 91
    :cond_4
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->a()Z

    .line 94
    move-result p3

    .line 95
    if-nez p3, :cond_5

    .line 97
    iget-object p3, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 99
    invoke-virtual {p3}, Landroidx/compose/foundation/pager/c1;->b()I

    .line 102
    move-result p3

    .line 103
    invoke-direct {p0, p3}, Landroidx/compose/foundation/pager/o1;->R0(I)V

    .line 106
    :cond_5
    iget-object p3, p0, Landroidx/compose/foundation/pager/o1;->k:Landroidx/compose/foundation/gestures/b5;

    .line 108
    iput-object p0, v0, Landroidx/compose/foundation/pager/o1$g;->a:Ljava/lang/Object;

    .line 110
    const/4 v2, 0x0

    .line 111
    iput-object v2, v0, Landroidx/compose/foundation/pager/o1$g;->b:Ljava/lang/Object;

    .line 113
    iput-object v2, v0, Landroidx/compose/foundation/pager/o1$g;->c:Ljava/lang/Object;

    .line 115
    iput v3, v0, Landroidx/compose/foundation/pager/o1$g;->f:I

    .line 117
    invoke-interface {p3, p1, p2, v0}, Landroidx/compose/foundation/gestures/b5;->c(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    move-result-object p1

    .line 121
    if-ne p1, v1, :cond_6

    .line 123
    :goto_2
    return-object v1

    .line 124
    :cond_6
    :goto_3
    const/4 p1, -0x1

    .line 125
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/o1;->P0(I)V

    .line 128
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    return-object p0
.end method

.method private final E()I
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    iget v2, p0, Landroidx/compose/foundation/pager/o1;->e:I

    .line 8
    int-to-long v2, v2

    .line 9
    mul-long/2addr v0, v2

    .line 10
    iget v2, p0, Landroidx/compose/foundation/pager/o1;->f:I

    .line 12
    int-to-long v2, v2

    .line 13
    add-long/2addr v0, v2

    .line 14
    const-wide/32 v2, 0x7fffffff

    .line 17
    cmp-long v4, v0, v2

    .line 19
    if-lez v4, :cond_0

    .line 21
    move-wide v0, v2

    .line 22
    :cond_0
    long-to-int v0, v0

    .line 23
    return v0
.end method

.method private final F(Landroidx/compose/foundation/pager/l0;)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->o:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    invoke-interface {p1}, Landroidx/compose/foundation/pager/l0;->X()Ljava/util/List;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/util/Collection;

    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/o1;->q:Z

    .line 20
    invoke-direct {p0, v0, p1}, Landroidx/compose/foundation/pager/o1;->D(ZLandroidx/compose/foundation/pager/l0;)I

    .line 23
    move-result p1

    .line 24
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->o:I

    .line 26
    if-eq v0, p1, :cond_1

    .line 28
    iput v1, p0, Landroidx/compose/foundation/pager/o1;->o:I

    .line 30
    iget-object p1, p0, Landroidx/compose/foundation/pager/o1;->p:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 32
    if-eqz p1, :cond_0

    .line 34
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->p:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 40
    :cond_1
    return-void
.end method

.method public static synthetic F0(Landroidx/compose/foundation/pager/o1;IFLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 5
    if-eqz p4, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/pager/o1;->E0(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: scrollToPage"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method private final G(I)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-lez v0, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 11
    move-result v0

    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 14
    invoke-static {p1, v1, v0}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_0
    return v1
.end method

.method private static final G0(Landroidx/compose/foundation/pager/o1;F)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/o1;->z0(F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final H0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->M:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final I0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->L:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final P0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->v:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method private final Q0(Landroidx/compose/ui/layout/a3;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->F:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final R0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->w:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method private static final T0(Landroidx/compose/foundation/pager/o1;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->a()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object p0, p0, Landroidx/compose/foundation/pager/o1;->w:Landroidx/compose/runtime/c5;

    .line 9
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    iget-object p0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 16
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/c1;->b()I

    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method private static final V0(Landroidx/compose/foundation/pager/o1;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->a()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/c1;->b()I

    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->v:Landroidx/compose/runtime/c5;

    .line 16
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 19
    move-result v0

    .line 20
    const/4 v1, -0x1

    .line 21
    if-eq v0, v1, :cond_1

    .line 23
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->v:Landroidx/compose/runtime/c5;

    .line 25
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 28
    move-result v0

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 32
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/c1;->c()F

    .line 35
    move-result v0

    .line 36
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 39
    move-result v0

    .line 40
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->j0()F

    .line 43
    move-result v1

    .line 44
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 47
    move-result v1

    .line 48
    cmpl-float v0, v0, v1

    .line 50
    if-ltz v0, :cond_3

    .line 52
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->k()Z

    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_2

    .line 58
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->e:I

    .line 60
    add-int/lit8 v0, v0, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->e:I

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 68
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/c1;->b()I

    .line 71
    move-result v0

    .line 72
    :goto_0
    invoke-direct {p0, v0}, Landroidx/compose/foundation/pager/o1;->G(I)I

    .line 75
    move-result p0

    .line 76
    return p0
.end method

.method private final W0(Landroidx/compose/foundation/pager/z0;)V
    .locals 6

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
    iget-boolean v4, p0, Landroidx/compose/foundation/pager/o1;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    if-nez v4, :cond_1

    .line 23
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 26
    return-void

    .line 27
    :cond_1
    :try_start_1
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->Z()I

    .line 30
    move-result v4

    .line 31
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 34
    move-result v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    if-lt v4, v5, :cond_2

    .line 37
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 40
    return-void

    .line 41
    :cond_2
    :try_start_2
    iget v4, p0, Landroidx/compose/foundation/pager/o1;->j:F

    .line 43
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 46
    move-result v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    const/high16 v5, 0x3f000000    # 0.5f

    .line 49
    cmpg-float v4, v4, v5

    .line 51
    if-gtz v4, :cond_3

    .line 53
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 56
    return-void

    .line 57
    :cond_3
    :try_start_3
    iget v4, p0, Landroidx/compose/foundation/pager/o1;->j:F

    .line 59
    invoke-direct {p0, v4}, Landroidx/compose/foundation/pager/o1;->u0(F)Z

    .line 62
    move-result v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 63
    if-nez v4, :cond_4

    .line 65
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 68
    return-void

    .line 69
    :cond_4
    :try_start_4
    sget-boolean v4, Landroidx/compose/foundation/k2;->f:Z

    .line 71
    if-eqz v4, :cond_5

    .line 73
    iget-object v4, p0, Landroidx/compose/foundation/pager/o1;->C:Landroidx/compose/foundation/pager/u;

    .line 75
    iget v5, p0, Landroidx/compose/foundation/pager/o1;->j:F

    .line 77
    invoke-virtual {v4, v5, p1}, Landroidx/compose/foundation/pager/u;->N(FLandroidx/compose/foundation/pager/z0;)V

    .line 80
    goto :goto_1

    .line 81
    :catchall_0
    move-exception p1

    .line 82
    goto :goto_2

    .line 83
    :cond_5
    iget v4, p0, Landroidx/compose/foundation/pager/o1;->j:F

    .line 85
    invoke-direct {p0, v4, p1}, Landroidx/compose/foundation/pager/o1;->y0(FLandroidx/compose/foundation/pager/l0;)V

    .line 88
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 90
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 93
    return-void

    .line 94
    :goto_2
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 97
    throw p1
.end method

.method public static Y0(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/d4;IFILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p1, p4, 0x2

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    const/4 p1, 0x1

    .line 9
    invoke-virtual {p0, p2, p3, p1}, Landroidx/compose/foundation/pager/o1;->U0(IFZ)V

    .line 12
    return-void

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: updateCurrentPage"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method private static a0(Landroidx/compose/foundation/pager/o1;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/c1;->d()Landroidx/compose/foundation/lazy/layout/n1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final n0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->v:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public static o(Landroidx/compose/foundation/pager/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static p(Landroidx/compose/foundation/pager/o1;F)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/o1;->z0(F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic q(Landroidx/compose/foundation/pager/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/pager/o1;->V0(Landroidx/compose/foundation/pager/o1;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic r(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/lazy/layout/z2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/o1;->A0(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/lazy/layout/z2;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final r0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->w:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public static synthetic s(Landroidx/compose/foundation/pager/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/pager/o1;->T0(Landroidx/compose/foundation/pager/o1;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic t(Landroidx/compose/foundation/pager/o1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/o1;->B(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic u(Landroidx/compose/foundation/pager/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/pager/o1;->E()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final u0(F)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->U()Landroidx/compose/foundation/pager/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/pager/l0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->t0()J

    .line 20
    move-result-wide v0

    .line 21
    const-wide v2, 0xffffffffL

    .line 26
    and-long/2addr v0, v2

    .line 27
    long-to-int v0, v0

    .line 28
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    move-result v0

    .line 32
    neg-float v0, v0

    .line 33
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 36
    move-result v0

    .line 37
    cmpg-float p1, p1, v0

    .line 39
    if-nez p1, :cond_1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 45
    move-result p1

    .line 46
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->t0()J

    .line 49
    move-result-wide v0

    .line 50
    const/16 v2, 0x20

    .line 52
    shr-long/2addr v0, v2

    .line 53
    long-to-int v0, v0

    .line 54
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 57
    move-result v0

    .line 58
    neg-float v0, v0

    .line 59
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 62
    move-result v0

    .line 63
    cmpg-float p1, p1, v0

    .line 65
    if-nez p1, :cond_1

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->v0()Z

    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_2

    .line 74
    :goto_0
    const/4 p1, 0x1

    .line 75
    return p1

    .line 76
    :cond_2
    const/4 p1, 0x0

    .line 77
    return p1
.end method

.method public static final synthetic v(Landroidx/compose/foundation/pager/o1;I)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/o1;->G(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic w(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/layout/a3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/o1;->Q0(Landroidx/compose/ui/layout/a3;)V

    .line 4
    return-void
.end method

.method public static x0(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/q0;IILjava/lang/Object;)I
    .locals 2

    .prologue
    .line 1
    if-nez p4, :cond_2

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_1

    .line 7
    sget-object p2, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 9
    invoke-virtual {p2}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 12
    move-result-object p3

    .line 13
    if-eqz p3, :cond_0

    .line 15
    invoke-virtual {p3}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 18
    move-result-object p4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p4, 0x0

    .line 21
    :goto_0
    invoke-virtual {p2, p3}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 24
    move-result-object v0

    .line 25
    :try_start_0
    iget-object v1, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 27
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/c1;->b()I

    .line 30
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    invoke-virtual {p2, p3, v0, p4}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 34
    move p2, v1

    .line 35
    goto :goto_1

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    invoke-virtual {p2, p3, v0, p4}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 40
    throw p0

    .line 41
    :cond_1
    :goto_1
    iget-object p0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 43
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/pager/c1;->f(Landroidx/compose/foundation/pager/q0;I)I

    .line 46
    move-result p0

    .line 47
    return p0

    .line 48
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 50
    const-string p1, "Super calls with default arguments not supported in this target, function: matchScrollPositionWithKey"

    .line 52
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p0
.end method

.method public static synthetic y(Landroidx/compose/foundation/pager/o1;IFLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    if-nez p6, :cond_2

    .line 3
    and-int/lit8 p6, p5, 0x2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p6, :cond_0

    .line 8
    move p2, v0

    .line 9
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 11
    if-eqz p5, :cond_1

    .line 13
    const/4 p3, 0x7

    .line 14
    const/4 p5, 0x0

    .line 15
    invoke-static {v0, v0, p5, p3, p5}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 18
    move-result-object p3

    .line 19
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/pager/o1;->x(IFLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 26
    const-string p1, "Super calls with default arguments not supported in this target, function: animateScrollToPage"

    .line 28
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 31
    throw p0
.end method

.method private final y0(FLandroidx/compose/foundation/pager/l0;)V
    .locals 8

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/o1;->n:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto/16 :goto_1

    .line 7
    :cond_0
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->X()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/Collection;

    .line 13
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_5

    .line 19
    const/4 v0, 0x0

    .line 20
    cmpl-float v0, p1, v0

    .line 22
    if-lez v0, :cond_1

    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-direct {p0, v0, p2}, Landroidx/compose/foundation/pager/o1;->D(ZLandroidx/compose/foundation/pager/l0;)I

    .line 30
    move-result v2

    .line 31
    if-ltz v2, :cond_5

    .line 33
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 36
    move-result v1

    .line 37
    if-ge v2, v1, :cond_5

    .line 39
    iget v1, p0, Landroidx/compose/foundation/pager/o1;->o:I

    .line 41
    if-eq v2, v1, :cond_3

    .line 43
    iget-boolean v1, p0, Landroidx/compose/foundation/pager/o1;->q:Z

    .line 45
    if-eq v1, v0, :cond_2

    .line 47
    iget-object v1, p0, Landroidx/compose/foundation/pager/o1;->p:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 49
    if-eqz v1, :cond_2

    .line 51
    invoke-interface {v1}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 54
    :cond_2
    iput-boolean v0, p0, Landroidx/compose/foundation/pager/o1;->q:Z

    .line 56
    iput v2, p0, Landroidx/compose/foundation/pager/o1;->o:I

    .line 58
    iget-object v1, p0, Landroidx/compose/foundation/pager/o1;->z:Landroidx/compose/foundation/lazy/layout/t1;

    .line 60
    iget-wide v3, p0, Landroidx/compose/foundation/pager/o1;->H:J

    .line 62
    const/4 v7, 0x0

    .line 63
    const/4 v5, 0x0

    .line 64
    const/4 v6, 0x4

    .line 65
    invoke-static/range {v1 .. v7}, Landroidx/compose/foundation/lazy/layout/t1;->n(Landroidx/compose/foundation/lazy/layout/t1;IJLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 68
    move-result-object v1

    .line 69
    iput-object v1, p0, Landroidx/compose/foundation/pager/o1;->p:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 71
    :cond_3
    if-eqz v0, :cond_4

    .line 73
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->X()Ljava/util/List;

    .line 76
    move-result-object v0

    .line 77
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Landroidx/compose/foundation/pager/p;

    .line 83
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->U()I

    .line 86
    move-result v1

    .line 87
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->Y()I

    .line 90
    move-result v2

    .line 91
    add-int/2addr v2, v1

    .line 92
    invoke-interface {v0}, Landroidx/compose/foundation/pager/p;->b()I

    .line 95
    move-result v0

    .line 96
    add-int/2addr v0, v2

    .line 97
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->f()I

    .line 100
    move-result p2

    .line 101
    sub-int/2addr v0, p2

    .line 102
    int-to-float p2, v0

    .line 103
    cmpg-float p1, p2, p1

    .line 105
    if-gez p1, :cond_5

    .line 107
    iget-object p1, p0, Landroidx/compose/foundation/pager/o1;->p:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 109
    if-eqz p1, :cond_5

    .line 111
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/t1$b;->c()V

    .line 114
    return-void

    .line 115
    :cond_4
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->X()Ljava/util/List;

    .line 118
    move-result-object v0

    .line 119
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Landroidx/compose/foundation/pager/p;

    .line 125
    invoke-interface {p2}, Landroidx/compose/foundation/pager/l0;->e()I

    .line 128
    move-result p2

    .line 129
    invoke-interface {v0}, Landroidx/compose/foundation/pager/p;->b()I

    .line 132
    move-result v0

    .line 133
    sub-int/2addr p2, v0

    .line 134
    int-to-float p2, p2

    .line 135
    neg-float p1, p1

    .line 136
    cmpg-float p1, p2, p1

    .line 138
    if-gez p1, :cond_5

    .line 140
    iget-object p1, p0, Landroidx/compose/foundation/pager/o1;->p:Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 142
    if-eqz p1, :cond_5

    .line 144
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/t1$b;->c()V

    .line 147
    :cond_5
    :goto_1
    return-void
.end method

.method private final z0(F)F
    .locals 11

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/pager/d1;->a(Landroidx/compose/foundation/pager/o1;)J

    .line 4
    move-result-wide v0

    .line 5
    iget v2, p0, Landroidx/compose/foundation/pager/o1;->i:F

    .line 7
    add-float/2addr v2, p1

    .line 8
    invoke-static {v2}, Lkotlin/math/MathKt;->N0(F)J

    .line 11
    move-result-wide v3

    .line 12
    long-to-float v5, v3

    .line 13
    sub-float/2addr v2, v5

    .line 14
    iput v2, p0, Landroidx/compose/foundation/pager/o1;->i:F

    .line 16
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 19
    move-result v2

    .line 20
    const v5, 0x38d1b717    # 1.0E-4f

    .line 23
    cmpg-float v2, v2, v5

    .line 25
    if-gez v2, :cond_0

    .line 27
    return p1

    .line 28
    :cond_0
    add-long v5, v0, v3

    .line 30
    iget-wide v7, p0, Landroidx/compose/foundation/pager/o1;->h:J

    .line 32
    iget-wide v9, p0, Landroidx/compose/foundation/pager/o1;->g:J

    .line 34
    invoke-static/range {v5 .. v10}, Lkotlin/ranges/RangesKt;->K(JJJ)J

    .line 37
    move-result-wide v2

    .line 38
    cmp-long v4, v5, v2

    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v6, 0x1

    .line 42
    if-eqz v4, :cond_1

    .line 44
    move v4, v6

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move v4, v5

    .line 47
    :goto_0
    sub-long/2addr v2, v0

    .line 48
    long-to-float v0, v2

    .line 49
    iput v0, p0, Landroidx/compose/foundation/pager/o1;->j:F

    .line 51
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    .line 54
    move-result-wide v7

    .line 55
    const-wide/16 v9, 0x0

    .line 57
    cmp-long v1, v7, v9

    .line 59
    if-eqz v1, :cond_4

    .line 61
    iget-object v1, p0, Landroidx/compose/foundation/pager/o1;->N:Landroidx/compose/runtime/e5;

    .line 63
    const/4 v7, 0x0

    .line 64
    cmpl-float v8, v0, v7

    .line 66
    if-lez v8, :cond_2

    .line 68
    move v8, v6

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    move v8, v5

    .line 71
    :goto_1
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 74
    move-result-object v8

    .line 75
    invoke-interface {v1, v8}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 78
    iget-object v1, p0, Landroidx/compose/foundation/pager/o1;->O:Landroidx/compose/runtime/e5;

    .line 80
    cmpg-float v0, v0, v7

    .line 82
    if-gez v0, :cond_3

    .line 84
    move v5, v6

    .line 85
    :cond_3
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v1, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 92
    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->r:Landroidx/compose/runtime/e5;

    .line 94
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Landroidx/compose/foundation/pager/z0;

    .line 100
    long-to-int v1, v2

    .line 101
    neg-int v5, v1

    .line 102
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/pager/z0;->d(I)Landroidx/compose/foundation/pager/z0;

    .line 105
    move-result-object v0

    .line 106
    if-eqz v0, :cond_6

    .line 108
    iget-object v7, p0, Landroidx/compose/foundation/pager/o1;->b:Landroidx/compose/foundation/pager/z0;

    .line 110
    if-eqz v7, :cond_6

    .line 112
    invoke-virtual {v7, v5}, Landroidx/compose/foundation/pager/z0;->d(I)Landroidx/compose/foundation/pager/z0;

    .line 115
    move-result-object v5

    .line 116
    if-eqz v5, :cond_5

    .line 118
    iput-object v5, p0, Landroidx/compose/foundation/pager/o1;->b:Landroidx/compose/foundation/pager/z0;

    .line 120
    goto :goto_2

    .line 121
    :cond_5
    const/4 v0, 0x0

    .line 122
    :cond_6
    :goto_2
    if-eqz v0, :cond_7

    .line 124
    iget-boolean v1, p0, Landroidx/compose/foundation/pager/o1;->a:Z

    .line 126
    invoke-virtual {p0, v0, v1, v6}, Landroidx/compose/foundation/pager/o1;->z(Landroidx/compose/foundation/pager/z0;ZZ)V

    .line 129
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->J:Landroidx/compose/runtime/e5;

    .line 131
    invoke-static {v0}, Landroidx/compose/foundation/lazy/layout/a3;->h(Landroidx/compose/runtime/e5;)V

    .line 134
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->m:I

    .line 136
    add-int/2addr v0, v6

    .line 137
    iput v0, p0, Landroidx/compose/foundation/pager/o1;->m:I

    .line 139
    goto :goto_3

    .line 140
    :cond_7
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 142
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/pager/c1;->a(I)V

    .line 145
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->o0()Landroidx/compose/ui/layout/a3;

    .line 148
    move-result-object v0

    .line 149
    if-eqz v0, :cond_8

    .line 151
    invoke-interface {v0}, Landroidx/compose/ui/layout/a3;->j()V

    .line 154
    :cond_8
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->l:I

    .line 156
    add-int/2addr v0, v6

    .line 157
    iput v0, p0, Landroidx/compose/foundation/pager/o1;->l:I

    .line 159
    :goto_3
    if-eqz v4, :cond_9

    .line 161
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 164
    move-result-object p1

    .line 165
    goto :goto_4

    .line 166
    :cond_9
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 169
    move-result-object p1

    .line 170
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 173
    move-result p1

    .line 174
    return p1
.end method


# virtual methods
.method public final B0(IF)V
    .locals 7
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = -0.5
            to = 0.5
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->a()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->r:Landroidx/compose/runtime/e5;

    .line 9
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/foundation/pager/z0;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->l()Lkotlinx/coroutines/r0;

    .line 18
    move-result-object v1

    .line 19
    new-instance v4, Landroidx/compose/foundation/pager/o1$f;

    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-direct {v4, p0, v0}, Landroidx/compose/foundation/pager/o1$f;-><init>(Landroidx/compose/foundation/pager/o1;Lkotlin/coroutines/Continuation;)V

    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v5, 0x3

    .line 28
    const/4 v6, 0x0

    .line 29
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    invoke-virtual {p0, p1, p2, v0}, Landroidx/compose/foundation/pager/o1;->U0(IFZ)V

    .line 36
    return-void
.end method

.method public final E0(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = -0.5
            to = 0.5
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IF",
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
    new-instance v2, Landroidx/compose/foundation/pager/o1$h;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v2, p0, p2, p1, v0}, Landroidx/compose/foundation/pager/o1$h;-><init>(Landroidx/compose/foundation/pager/o1;FILkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v3, p3

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/b5;->i(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 18
    if-ne p1, p2, :cond_0

    .line 20
    return-object p1

    .line 21
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p1
.end method

.method public final H()Landroidx/compose/foundation/pager/z0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->b:Landroidx/compose/foundation/pager/z0;

    .line 3
    return-object v0
.end method

.method public final I()Landroidx/compose/foundation/lazy/layout/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->E:Landroidx/compose/foundation/lazy/layout/e;

    .line 3
    return-object v0
.end method

.method public final J()Landroidx/compose/foundation/lazy/layout/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->D:Landroidx/compose/foundation/lazy/layout/u;

    .line 3
    return-object v0
.end method

.method public final J0(Landroidx/compose/ui/unit/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->s:Landroidx/compose/ui/unit/e;

    .line 3
    return-void
.end method

.method public final K()Landroidx/compose/foundation/pager/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->C:Landroidx/compose/foundation/pager/u;

    .line 3
    return-object v0
.end method

.method public final K0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/pager/o1;->t:I

    .line 3
    return-void
.end method

.method public final L()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/c1;->b()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final L0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/pager/o1;->g:J

    .line 3
    return-void
.end method

.method public final M()F
    .locals 1
    .annotation build Ld0/b;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/c1;->c()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final M0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/pager/o1;->h:J

    .line 3
    return-void
.end method

.method public final N()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->s:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final N0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/pager/o1;->n:Z

    .line 3
    return-void
.end method

.method public final O()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->e:I

    .line 3
    return v0
.end method

.method public final O0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/pager/o1;->H:J

    .line 3
    return-void
.end method

.method public final P()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->f:I

    .line 3
    return v0
.end method

.method public final Q()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/o1;->a:Z

    .line 3
    return v0
.end method

.method public final R()Landroidx/compose/foundation/interaction/h;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->u:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final S()Landroidx/compose/foundation/interaction/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->u:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final S0(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final T()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->t:I

    .line 3
    return v0
.end method

.method public final U()Landroidx/compose/foundation/pager/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->r:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/pager/l0;

    .line 9
    return-object v0
.end method

.method public final U0(IFZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/c1;->b()I

    .line 6
    move-result v0

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/c1;->c()F

    .line 14
    move-result v0

    .line 15
    cmpg-float v0, v0, p2

    .line 17
    if-nez v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->C:Landroidx/compose/foundation/pager/u;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/i;->E()V

    .line 25
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 27
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/pager/c1;->g(IF)V

    .line 30
    if-eqz p3, :cond_2

    .line 32
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->o0()Landroidx/compose/ui/layout/a3;

    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_1

    .line 38
    invoke-interface {p1}, Landroidx/compose/ui/layout/a3;->j()V

    .line 41
    :cond_1
    return-void

    .line 42
    :cond_2
    iget-object p1, p0, Landroidx/compose/foundation/pager/o1;->K:Landroidx/compose/runtime/e5;

    .line 44
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/a3;->h(Landroidx/compose/runtime/e5;)V

    .line 47
    return-void
.end method

.method public final V()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->l:I

    .line 3
    return v0
.end method

.method public final W()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/pager/o1;->g:J

    .line 3
    return-wide v0
.end method

.method public final X()Landroidx/compose/runtime/e5;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->K:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final X0(Landroidx/compose/foundation/gestures/d4;IF)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # F
        .annotation build Landroidx/annotation/x;
            from = -0.5
            to = 0.5
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p2, p3, p1}, Landroidx/compose/foundation/pager/o1;->U0(IFZ)V

    .line 5
    return-void
.end method

.method public final Y()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/pager/o1;->h:J

    .line 3
    return-wide v0
.end method

.method public final Z()Lkotlin/ranges/IntRange;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/c1;->d()Landroidx/compose/foundation/lazy/layout/n1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/n1;->c()Lkotlin/ranges/IntRange;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final Z0(Landroidx/compose/foundation/gestures/d4;I)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/compose/foundation/pager/o1;->G(I)I

    .line 4
    move-result p1

    .line 5
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/o1;->P0(I)V

    .line 8
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->k:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->a()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->k:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/b5;->b(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final b0()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/o1;->l:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/pager/o1;->m:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public c(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroidx/compose/foundation/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/z4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/foundation/gestures/d4;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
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
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/pager/o1;->D0(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final c0(I)F
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 4
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 7
    move-result v1

    .line 8
    if-gt p1, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    :cond_0
    if-nez v0, :cond_1

    .line 13
    const-string v0, "page "

    .line 15
    const-string v1, " is not within the range 0 to "

    .line 17
    invoke-static {v0, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 35
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/c1;->b()I

    .line 40
    move-result v0

    .line 41
    sub-int/2addr p1, v0

    .line 42
    int-to-float p1, p1

    .line 43
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 45
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/c1;->c()F

    .line 48
    move-result v0

    .line 49
    sub-float/2addr p1, v0

    .line 50
    return p1
.end method

.method public abstract d0()I
.end method

.method public final e0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->r:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/pager/z0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->U()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final f0()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->e0()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->g0()I

    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    return v1
.end method

.method public final g()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->L:Landroidx/compose/runtime/e5;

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

.method public final g0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->r:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/pager/z0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/z0;->Y()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->O:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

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

.method public final h0()Landroidx/compose/foundation/lazy/layout/s1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->I:Landroidx/compose/foundation/lazy/layout/s1;

    .line 3
    return-object v0
.end method

.method public final i0()Landroidx/compose/runtime/e5;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->J:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final j0()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->s:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-static {}, Landroidx/compose/foundation/pager/s1;->o()F

    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->e0()I

    .line 14
    move-result v1

    .line 15
    int-to-float v1, v1

    .line 16
    const/high16 v2, 0x40000000    # 2.0f

    .line 18
    div-float/2addr v1, v2

    .line 19
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 22
    move-result v0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->e0()I

    .line 26
    move-result v1

    .line 27
    int-to-float v1, v1

    .line 28
    div-float/2addr v0, v1

    .line 29
    return v0
.end method

.method public k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->N:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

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

.method public final k0()Landroidx/compose/foundation/lazy/layout/t1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->z:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    return-object v0
.end method

.method public final l()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->M:Landroidx/compose/runtime/e5;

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

.method public final l0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/o1;->n:Z

    .line 3
    return v0
.end method

.method public final m0()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/pager/o1;->H:J

    .line 3
    return-wide v0
.end method

.method public n()Landroidx/compose/foundation/z5;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->B:Landroidx/compose/foundation/pager/o1$a;

    .line 3
    return-object v0
.end method

.method public final o0()Landroidx/compose/ui/layout/a3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->F:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/layout/a3;

    .line 9
    return-object v0
.end method

.method public final p0()Landroidx/compose/ui/layout/b3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->G:Landroidx/compose/ui/layout/b3;

    .line 3
    return-object v0
.end method

.method public final q0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->x:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final s0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->y:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final t0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/g;

    .line 9
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final v0()Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->t0()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 12
    move-result v0

    .line 13
    float-to-int v0, v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->t0()J

    .line 19
    move-result-wide v0

    .line 20
    const-wide v2, 0xffffffffL

    .line 25
    and-long/2addr v0, v2

    .line 26
    long-to-int v0, v0

    .line 27
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 30
    move-result v0

    .line 31
    float-to-int v0, v0

    .line 32
    if-nez v0, :cond_0

    .line 34
    const/4 v0, 0x1

    .line 35
    return v0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    return v0
.end method

.method public final w0(Landroidx/compose/foundation/pager/q0;I)I
    .locals 1
    .param p1    # Landroidx/compose/foundation/pager/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/pager/c1;->f(Landroidx/compose/foundation/pager/q0;I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final x(IFLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = -0.5
            to = 0.5
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IF",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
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
    instance-of v0, p4, Landroidx/compose/foundation/pager/o1$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Landroidx/compose/foundation/pager/o1$b;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/pager/o1$b;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/pager/o1$b;->f:I

    .line 19
    :goto_0
    move-object v4, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Landroidx/compose/foundation/pager/o1$b;

    .line 23
    invoke-direct {v0, p0, p4}, Landroidx/compose/foundation/pager/o1$b;-><init>(Landroidx/compose/foundation/pager/o1;Lkotlin/coroutines/Continuation;)V

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p4, v4, Landroidx/compose/foundation/pager/o1$b;->d:Ljava/lang/Object;

    .line 29
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 31
    iget v1, v4, Landroidx/compose/foundation/pager/o1$b;->f:I

    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v1, :cond_4

    .line 37
    if-eq v1, v3, :cond_2

    .line 39
    if-ne v1, v2, :cond_1

    .line 41
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 44
    goto/16 :goto_6

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p1

    .line 54
    :cond_2
    iget p2, v4, Landroidx/compose/foundation/pager/o1$b;->b:F

    .line 56
    iget p1, v4, Landroidx/compose/foundation/pager/o1$b;->a:I

    .line 58
    iget-object p3, v4, Landroidx/compose/foundation/pager/o1$b;->c:Ljava/lang/Object;

    .line 60
    check-cast p3, Landroidx/compose/animation/core/n;

    .line 62
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 65
    :cond_3
    move-object v9, p3

    .line 66
    goto :goto_3

    .line 67
    :cond_4
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 70
    iget-object p4, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 72
    invoke-virtual {p4}, Landroidx/compose/foundation/pager/c1;->b()I

    .line 75
    move-result p4

    .line 76
    if-ne p1, p4, :cond_5

    .line 78
    iget-object p4, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 80
    invoke-virtual {p4}, Landroidx/compose/foundation/pager/c1;->c()F

    .line 83
    move-result p4

    .line 84
    cmpg-float p4, p4, p2

    .line 86
    if-nez p4, :cond_5

    .line 88
    goto :goto_2

    .line 89
    :cond_5
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 92
    move-result p4

    .line 93
    if-nez p4, :cond_6

    .line 95
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    return-object p1

    .line 98
    :cond_6
    iput-object p3, v4, Landroidx/compose/foundation/pager/o1$b;->c:Ljava/lang/Object;

    .line 100
    iput p1, v4, Landroidx/compose/foundation/pager/o1$b;->a:I

    .line 102
    iput p2, v4, Landroidx/compose/foundation/pager/o1$b;->b:F

    .line 104
    iput v3, v4, Landroidx/compose/foundation/pager/o1$b;->f:I

    .line 106
    invoke-direct {p0, v4}, Landroidx/compose/foundation/pager/o1;->B(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    move-result-object p4

    .line 110
    if-ne p4, v0, :cond_3

    .line 112
    goto :goto_5

    .line 113
    :goto_3
    float-to-double p3, p2

    .line 114
    const-wide/high16 v5, -0x4020000000000000L    # -0.5

    .line 116
    cmpg-double v1, v5, p3

    .line 118
    const/4 v5, 0x0

    .line 119
    if-gtz v1, :cond_7

    .line 121
    const-wide/high16 v6, 0x3fe0000000000000L    # 0.5

    .line 123
    cmpg-double p3, p3, v6

    .line 125
    if-gtz p3, :cond_7

    .line 127
    goto :goto_4

    .line 128
    :cond_7
    move v3, v5

    .line 129
    :goto_4
    if-nez v3, :cond_8

    .line 131
    new-instance p3, Ljava/lang/StringBuilder;

    .line 133
    const-string p4, "pageOffsetFraction "

    .line 135
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 141
    const-string p4, " is not within the range -0.5 to 0.5"

    .line 143
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    move-result-object p3

    .line 150
    invoke-static {p3}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 153
    :cond_8
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/o1;->G(I)I

    .line 156
    move-result v7

    .line 157
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 160
    move-result p1

    .line 161
    int-to-float p1, p1

    .line 162
    mul-float v8, p2, p1

    .line 164
    new-instance v3, Landroidx/compose/foundation/pager/o1$c;

    .line 166
    const/4 v10, 0x0

    .line 167
    move-object v6, p0

    .line 168
    move-object v5, v3

    .line 169
    invoke-direct/range {v5 .. v10}, Landroidx/compose/foundation/pager/o1$c;-><init>(Landroidx/compose/foundation/pager/o1;IFLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 172
    const/4 p1, 0x0

    .line 173
    iput-object p1, v4, Landroidx/compose/foundation/pager/o1$b;->c:Ljava/lang/Object;

    .line 175
    iput v2, v4, Landroidx/compose/foundation/pager/o1$b;->f:I

    .line 177
    const/4 v2, 0x0

    .line 178
    const/4 v5, 0x1

    .line 179
    const/4 v6, 0x0

    .line 180
    move-object v1, p0

    .line 181
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/gestures/b5;->i(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 184
    move-result-object p1

    .line 185
    if-ne p1, v0, :cond_9

    .line 187
    :goto_5
    return-object v0

    .line 188
    :cond_9
    :goto_6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    return-object p1
.end method

.method public final z(Landroidx/compose/foundation/pager/z0;ZZ)V
    .locals 2
    .param p1    # Landroidx/compose/foundation/pager/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/o1;->z:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->X()Ljava/util/List;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/lazy/layout/t1;->q(I)V

    .line 14
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->U()I

    .line 17
    move-result v0

    .line 18
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->Y()I

    .line 21
    move-result v1

    .line 22
    add-int/2addr v1, v0

    .line 23
    iput v1, p0, Landroidx/compose/foundation/pager/o1;->t:I

    .line 25
    if-nez p2, :cond_0

    .line 27
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/o1;->a:Z

    .line 29
    if-eqz v0, :cond_0

    .line 31
    iput-object p1, p0, Landroidx/compose/foundation/pager/o1;->b:Landroidx/compose/foundation/pager/z0;

    .line 33
    return-void

    .line 34
    :cond_0
    if-eqz p2, :cond_1

    .line 36
    const/4 p2, 0x1

    .line 37
    iput-boolean p2, p0, Landroidx/compose/foundation/pager/o1;->a:Z

    .line 39
    :cond_1
    if-eqz p3, :cond_2

    .line 41
    iget-object p2, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 43
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->n()F

    .line 46
    move-result p3

    .line 47
    invoke-virtual {p2, p3}, Landroidx/compose/foundation/pager/c1;->k(F)V

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object p2, p0, Landroidx/compose/foundation/pager/o1;->d:Landroidx/compose/foundation/pager/c1;

    .line 53
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/pager/c1;->l(Landroidx/compose/foundation/pager/z0;)V

    .line 56
    sget-boolean p2, Landroidx/compose/foundation/k2;->f:Z

    .line 58
    if-eqz p2, :cond_3

    .line 60
    iget-boolean p2, p0, Landroidx/compose/foundation/pager/o1;->n:Z

    .line 62
    if-eqz p2, :cond_4

    .line 64
    iget-object p2, p0, Landroidx/compose/foundation/pager/o1;->C:Landroidx/compose/foundation/pager/u;

    .line 66
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/pager/u;->O(Landroidx/compose/foundation/pager/z0;)V

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/o1;->F(Landroidx/compose/foundation/pager/l0;)V

    .line 73
    :cond_4
    :goto_0
    iget-object p2, p0, Landroidx/compose/foundation/pager/o1;->r:Landroidx/compose/runtime/e5;

    .line 75
    invoke-interface {p2, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 78
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->i()Z

    .line 81
    move-result p2

    .line 82
    invoke-direct {p0, p2}, Landroidx/compose/foundation/pager/o1;->I0(Z)V

    .line 85
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->h()Z

    .line 88
    move-result p2

    .line 89
    invoke-direct {p0, p2}, Landroidx/compose/foundation/pager/o1;->H0(Z)V

    .line 92
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->r()Landroidx/compose/foundation/pager/n;

    .line 95
    move-result-object p2

    .line 96
    if-eqz p2, :cond_5

    .line 98
    invoke-virtual {p2}, Landroidx/compose/foundation/pager/n;->getIndex()I

    .line 101
    move-result p2

    .line 102
    iput p2, p0, Landroidx/compose/foundation/pager/o1;->e:I

    .line 104
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/z0;->s()I

    .line 107
    move-result p2

    .line 108
    iput p2, p0, Landroidx/compose/foundation/pager/o1;->f:I

    .line 110
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/o1;->W0(Landroidx/compose/foundation/pager/z0;)V

    .line 113
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 116
    move-result p2

    .line 117
    invoke-static {p1, p2}, Landroidx/compose/foundation/pager/s1;->l(Landroidx/compose/foundation/pager/l0;I)J

    .line 120
    move-result-wide p2

    .line 121
    iput-wide p2, p0, Landroidx/compose/foundation/pager/o1;->g:J

    .line 123
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 126
    move-result p2

    .line 127
    invoke-static {p1, p2}, Landroidx/compose/foundation/pager/s1;->f(Landroidx/compose/foundation/pager/z0;I)J

    .line 130
    move-result-wide p1

    .line 131
    iget-wide v0, p0, Landroidx/compose/foundation/pager/o1;->g:J

    .line 133
    cmp-long p3, p1, v0

    .line 135
    if-lez p3, :cond_6

    .line 137
    move-wide p1, v0

    .line 138
    :cond_6
    iput-wide p1, p0, Landroidx/compose/foundation/pager/o1;->h:J

    .line 140
    return-void
.end method
