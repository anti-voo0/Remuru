.class public final Landroidx/compose/foundation/text/input/internal/w3;
.super Ljava/lang/Object;
.source "IntIntervalTree.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/internal/w3$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIntIntervalTree.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntIntervalTree.kt\nandroidx/compose/foundation/text/input/internal/IntIntervalTree\n+ 2 LongList.kt\nandroidx/collection/LongList\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 LongList.kt\nandroidx/collection/MutableLongList\n+ 5 LongList.kt\nandroidx/collection/LongListKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,1049:1\n373#1:1083\n396#1,20:1084\n374#1,5:1104\n419#1,21:1109\n379#1:1130\n396#1,44:1155\n396#1,44:1199\n65#2:1050\n65#2:1078\n65#2:1082\n65#2:1137\n65#2:1138\n65#2:1140\n65#2:1154\n65#2:1250\n65#2:1253\n1#3:1051\n655#4:1052\n908#5:1053\n85#6:1054\n90#6:1055\n80#6:1056\n90#6:1057\n85#6:1058\n80#6:1059\n85#6:1060\n90#6:1061\n80#6:1062\n90#6:1063\n85#6:1064\n80#6:1065\n85#6:1066\n90#6:1067\n80#6:1068\n90#6:1069\n85#6:1070\n80#6:1071\n85#6:1072\n90#6:1073\n80#6:1074\n90#6:1075\n85#6:1076\n80#6:1077\n80#6:1079\n80#6:1080\n80#6:1081\n85#6:1139\n85#6:1141\n85#6:1142\n90#6:1143\n80#6:1144\n85#6:1145\n90#6:1146\n80#6:1147\n85#6:1148\n90#6:1149\n80#6:1150\n85#6:1151\n90#6:1152\n80#6:1153\n85#6:1251\n85#6:1252\n237#7,6:1131\n237#7,6:1243\n366#7:1249\n65#7:1254\n*S KotlinDebug\n*F\n+ 1 IntIntervalTree.kt\nandroidx/compose/foundation/text/input/internal/IntIntervalTree\n*L\n253#1:1083\n253#1:1084,20\n253#1:1104,5\n253#1:1109,21\n253#1:1130\n373#1:1155,44\n467#1:1199,44\n229#1:1050\n181#1:1078\n202#1:1082\n277#1:1137\n295#1:1138\n321#1:1140\n357#1:1154\n933#1:1250\n960#1:1253\n229#1:1052\n235#1:1053\n82#1:1054\n85#1:1055\n85#1:1056\n90#1:1057\n93#1:1058\n93#1:1059\n98#1:1060\n101#1:1061\n101#1:1062\n106#1:1063\n109#1:1064\n109#1:1065\n114#1:1066\n116#1:1067\n116#1:1068\n121#1:1069\n123#1:1070\n123#1:1071\n128#1:1072\n130#1:1073\n130#1:1074\n135#1:1075\n137#1:1076\n137#1:1077\n183#1:1079\n187#1:1080\n189#1:1081\n308#1:1139\n322#1:1141\n329#1:1142\n330#1:1143\n331#1:1144\n334#1:1145\n335#1:1146\n336#1:1147\n344#1:1148\n345#1:1149\n346#1:1150\n349#1:1151\n350#1:1152\n351#1:1153\n934#1:1251\n939#1:1252\n256#1:1131,6\n482#1:1243,6\n557#1:1249\n990#1:1254\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010!\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0017\u0008\u0001\u0018\u0000 8*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u0001\u000cB\u0019\u0012\u0010\u0008\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J3\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00018\u00002\u0008\u0008\u0002\u0010\n\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J6\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u0011H\u0082\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J6\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u0011H\u0082\u0008\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J\'\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008!\u0010\u001cJ\u000f\u0010\"\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\"\u0010\u0010J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008$\u0010\u001fJ\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010\'\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\'\u0010&J\u0017\u0010\u0001\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0001\u0010&J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008(\u0010&J\u0011\u0010)\u001a\u00020\u000b*\u00020\u000b\u00a2\u0006\u0004\u0008)\u0010*J\u0011\u0010+\u001a\u00020\u000b*\u00020\u000b\u00a2\u0006\u0004\u0008+\u0010*J!\u0010,\u001a\u00020\u0019*\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006\u00a2\u0006\u0004\u0008,\u0010-Jj\u00101\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062K\u0010\u0012\u001aG\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(\t\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(\u0007\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(\u0008\u0012\u0004\u0012\u00020\u000e0.\u00a2\u0006\u0004\u00081\u00102JZ\u00103\u001a\u00020\u000e2K\u0010\u0012\u001aG\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(\t\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(\u0007\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(\u0008\u0012\u0004\u0012\u00020\u000e0.\u00a2\u0006\u0004\u00083\u00104J\r\u00105\u001a\u00020\u000e\u00a2\u0006\u0004\u00085\u0010\u0010J4\u00107\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0011H\u0086\u0008\u00a2\u0006\u0004\u00087\u0010\u0014J%\u00108\u001a\u00020\u00192\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006\u00a2\u0006\u0004\u00088\u00109J%\u0010:\u001a\u00020\u00192\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006\u00a2\u0006\u0004\u0008:\u00109J\u001a\u0010<\u001a\u00020\u00192\u0008\u0010;\u001a\u0004\u0018\u00010\u0002H\u0096\u0002\u00a2\u0006\u0004\u0008<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u0013\u0010@\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0000\u00a2\u0006\u0004\u0008@\u0010AJ\r\u0010B\u001a\u00020\u0019\u00a2\u0006\u0004\u0008B\u0010CJ\u001d\u0010F\u001a\u00020\u000e*\u00060Dj\u0002`E2\u0006\u0010 \u001a\u00020\u000b\u00a2\u0006\u0004\u0008F\u0010GJ\u0015\u0010H\u001a\u00020\u000b*\u00060Dj\u0002`E\u00a2\u0006\u0004\u0008H\u0010IR\u001c\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000J8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0016\u0010R\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010)R\"\u0010V\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010)\u001a\u0004\u0008T\u0010?\"\u0004\u0008U\u0010&R\u0017\u0010Y\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008W\u0010)\u001a\u0004\u0008X\u0010?R\u001e\u0010[\u001a\n\u0018\u00010Dj\u0004\u0018\u0001`E8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010ZR\u001a\u0010\t\u001a\u0004\u0018\u00018\u0000*\u00020\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010]R\u0014\u0010_\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008^\u0010?R\u0018\u0010b\u001a\u00060Dj\u0002`E8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010aR0\u0010\n\u001a\u00060\u0006j\u0002`c*\u00020\u000b2\n\u0010d\u001a\u00060\u0006j\u0002`c8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008e\u0010*\"\u0004\u0008f\u0010\u001fR(\u0010i\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010d\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008g\u0010*\"\u0004\u0008h\u0010\u001fR(\u0010l\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010d\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008j\u0010*\"\u0004\u0008k\u0010\u001fR(\u0010o\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010d\u001a\u00020\u000b8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008m\u0010*\"\u0004\u0008n\u0010\u001fR(\u0010\u0007\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010d\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008p\u0010*\"\u0004\u0008q\u0010\u001fR(\u0010\u0008\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010d\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008r\u0010*\"\u0004\u0008s\u0010\u001fR(\u0010v\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010d\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008t\u0010*\"\u0004\u0008u\u0010\u001fR(\u0010y\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010d\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008w\u0010*\"\u0004\u0008x\u0010\u001f\u00a8\u0006z"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/w3;",
        "T",
        "",
        "source",
        "<init>",
        "(Landroidx/compose/foundation/text/input/internal/w3;)V",
        "",
        "start",
        "end",
        "item",
        "color",
        "Landroidx/compose/foundation/text/input/internal/m4;",
        "a",
        "(IILjava/lang/Object;I)I",
        "",
        "h",
        "()V",
        "Lkotlin/Function1;",
        "block",
        "q",
        "(IILkotlin/jvm/functions/Function1;)V",
        "s",
        "n",
        "(Ljava/lang/Object;II)I",
        "target",
        "",
        "cleanUp",
        "Q",
        "(IZ)V",
        "replacement",
        "d0",
        "(II)V",
        "node",
        "m",
        "j",
        "targetParent",
        "N",
        "O",
        "(I)V",
        "S",
        "e0",
        "I",
        "(I)I",
        "K",
        "L",
        "(III)Z",
        "Lkotlin/Function3;",
        "Lkotlin/ParameterName;",
        "name",
        "p",
        "(IILkotlin/jvm/functions/Function3;)V",
        "o",
        "(Lkotlin/jvm/functions/Function3;)V",
        "k",
        "mapper",
        "J",
        "g",
        "(Ljava/lang/Object;II)Z",
        "P",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "l",
        "()Landroidx/compose/foundation/text/input/internal/w3;",
        "H",
        "()Z",
        "Landroidx/collection/y1;",
        "Landroidx/compose/foundation/text/input/internal/NodeList;",
        "f",
        "(Landroidx/collection/y1;I)V",
        "M",
        "(Landroidx/collection/y1;)I",
        "",
        "Ljava/util/List;",
        "items",
        "Landroidx/collection/f2;",
        "b",
        "Landroidx/collection/f2;",
        "nodeInfo",
        "c",
        "deletedNodeCount",
        "d",
        "C",
        "b0",
        "root",
        "e",
        "F",
        "terminator",
        "Landroidx/collection/y1;",
        "_tempArray",
        "w",
        "(I)Ljava/lang/Object;",
        "G",
        "totalNodeCount",
        "E",
        "()Landroidx/collection/y1;",
        "tempArray",
        "Landroidx/compose/foundation/text/input/internal/TreeColor;",
        "value",
        "u",
        "U",
        "A",
        "Z",
        "parent",
        "x",
        "W",
        "left",
        "B",
        "a0",
        "right",
        "D",
        "c0",
        "v",
        "V",
        "z",
        "Y",
        "min",
        "y",
        "X",
        "max",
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
        "SMAP\nIntIntervalTree.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntIntervalTree.kt\nandroidx/compose/foundation/text/input/internal/IntIntervalTree\n+ 2 LongList.kt\nandroidx/collection/LongList\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 LongList.kt\nandroidx/collection/MutableLongList\n+ 5 LongList.kt\nandroidx/collection/LongListKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,1049:1\n373#1:1083\n396#1,20:1084\n374#1,5:1104\n419#1,21:1109\n379#1:1130\n396#1,44:1155\n396#1,44:1199\n65#2:1050\n65#2:1078\n65#2:1082\n65#2:1137\n65#2:1138\n65#2:1140\n65#2:1154\n65#2:1250\n65#2:1253\n1#3:1051\n655#4:1052\n908#5:1053\n85#6:1054\n90#6:1055\n80#6:1056\n90#6:1057\n85#6:1058\n80#6:1059\n85#6:1060\n90#6:1061\n80#6:1062\n90#6:1063\n85#6:1064\n80#6:1065\n85#6:1066\n90#6:1067\n80#6:1068\n90#6:1069\n85#6:1070\n80#6:1071\n85#6:1072\n90#6:1073\n80#6:1074\n90#6:1075\n85#6:1076\n80#6:1077\n80#6:1079\n80#6:1080\n80#6:1081\n85#6:1139\n85#6:1141\n85#6:1142\n90#6:1143\n80#6:1144\n85#6:1145\n90#6:1146\n80#6:1147\n85#6:1148\n90#6:1149\n80#6:1150\n85#6:1151\n90#6:1152\n80#6:1153\n85#6:1251\n85#6:1252\n237#7,6:1131\n237#7,6:1243\n366#7:1249\n65#7:1254\n*S KotlinDebug\n*F\n+ 1 IntIntervalTree.kt\nandroidx/compose/foundation/text/input/internal/IntIntervalTree\n*L\n253#1:1083\n253#1:1084,20\n253#1:1104,5\n253#1:1109,21\n253#1:1130\n373#1:1155,44\n467#1:1199,44\n229#1:1050\n181#1:1078\n202#1:1082\n277#1:1137\n295#1:1138\n321#1:1140\n357#1:1154\n933#1:1250\n960#1:1253\n229#1:1052\n235#1:1053\n82#1:1054\n85#1:1055\n85#1:1056\n90#1:1057\n93#1:1058\n93#1:1059\n98#1:1060\n101#1:1061\n101#1:1062\n106#1:1063\n109#1:1064\n109#1:1065\n114#1:1066\n116#1:1067\n116#1:1068\n121#1:1069\n123#1:1070\n123#1:1071\n128#1:1072\n130#1:1073\n130#1:1074\n135#1:1075\n137#1:1076\n137#1:1077\n183#1:1079\n187#1:1080\n189#1:1081\n308#1:1139\n322#1:1141\n329#1:1142\n330#1:1143\n331#1:1144\n334#1:1145\n335#1:1146\n336#1:1147\n344#1:1148\n345#1:1149\n346#1:1150\n349#1:1151\n350#1:1152\n351#1:1153\n934#1:1251\n939#1:1252\n256#1:1131,6\n482#1:1243,6\n557#1:1249\n990#1:1254\n*E\n"
    }
.end annotation


# static fields
.field public static final g:Landroidx/compose/foundation/text/input/internal/w3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final h:I = 0x8

.field private static final i:I = 0x40

.field private static final j:I = 0x0

.field private static final k:I = 0x1

.field private static final l:I = 0x2

.field private static final m:I = 0x3

.field private static final n:I = 0x4


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/f2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:I

.field private d:I

.field private final e:I

.field private f:Landroidx/collection/y1;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/w3$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/input/internal/w3;->g:Landroidx/compose/foundation/text/input/internal/w3$a;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/compose/foundation/text/input/internal/w3;-><init>(Landroidx/compose/foundation/text/input/internal/w3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/w3;)V
    .locals 4
    .param p1    # Landroidx/compose/foundation/text/input/internal/w3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/w3<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    .line 3
    iget-object v1, p1, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->d6(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    .line 4
    new-instance v1, Landroidx/collection/f2;

    iget-object v2, p1, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 5
    iget v2, v2, Landroidx/collection/z0;->b:I

    .line 6
    invoke-direct {v1, v2, v0}, Landroidx/collection/z0;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    iget-object v0, p1, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 8
    iget v2, v1, Landroidx/collection/z0;->b:I

    invoke-virtual {v1, v2, v0}, Landroidx/collection/f2;->c0(ILandroidx/collection/z0;)Z

    .line 9
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 10
    iget v0, p1, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    iput v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 11
    iget v0, p1, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    iput v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 12
    iget p1, p1, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    iput p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    return-void

    .line 13
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    .line 14
    new-instance p1, Landroidx/collection/f2;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {p1, v1, v2, v0}, Landroidx/collection/f2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    const p1, 0x7fffffff

    const/high16 v3, -0x80000000

    .line 16
    invoke-direct {p0, p1, v3, v0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->a(IILjava/lang/Object;I)I

    move-result p1

    iput p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 17
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 18
    iput v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/internal/w3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 19
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;-><init>(Landroidx/compose/foundation/text/input/internal/w3;)V

    return-void
.end method

.method private final E()Landroidx/collection/y1;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->f:Landroidx/collection/y1;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/collection/y1;

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v3, v1, v2}, Landroidx/collection/y1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->f:Landroidx/collection/y1;

    .line 15
    :cond_0
    return-object v0
.end method

.method private final G()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    iget v0, v0, Landroidx/collection/z0;->b:I

    .line 5
    div-int/lit8 v0, v0, 0x4

    .line 7
    return v0
.end method

.method private final N(II)V
    .locals 4

    .prologue
    .line 1
    :goto_0
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 6
    goto/16 :goto_2

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 11
    move-result v0

    .line 12
    if-ne v0, v1, :cond_8

    .line 14
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 17
    move-result v0

    .line 18
    const/4 v2, 0x0

    .line 19
    if-ne p1, v0, :cond_4

    .line 21
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 24
    move-result p1

    .line 25
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 31
    invoke-virtual {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 34
    invoke-virtual {p0, p2, v2}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 37
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->S(I)V

    .line 40
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 43
    move-result p1

    .line 44
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 47
    move-result v0

    .line 48
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 51
    move-result v0

    .line 52
    if-ne v0, v1, :cond_2

    .line 54
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 57
    move-result v0

    .line 58
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 61
    move-result v0

    .line 62
    if-ne v0, v1, :cond_2

    .line 64
    invoke-virtual {p0, p1, v2}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 67
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 70
    move-result p1

    .line 71
    :goto_1
    move v3, p2

    .line 72
    move p2, p1

    .line 73
    move p1, v3

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 78
    move-result v0

    .line 79
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 82
    move-result v0

    .line 83
    if-ne v0, v1, :cond_3

    .line 85
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 88
    move-result v0

    .line 89
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 92
    invoke-virtual {p0, p1, v2}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 95
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->T(I)V

    .line 98
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 101
    move-result p1

    .line 102
    :cond_3
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 105
    move-result v0

    .line 106
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 109
    invoke-virtual {p0, p2, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 112
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 115
    move-result p1

    .line 116
    invoke-virtual {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 119
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->S(I)V

    .line 122
    iget p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 124
    goto :goto_0

    .line 125
    :cond_4
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 128
    move-result p1

    .line 129
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_5

    .line 135
    invoke-virtual {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 138
    invoke-virtual {p0, p2, v2}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 141
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->T(I)V

    .line 144
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 147
    move-result p1

    .line 148
    :cond_5
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 151
    move-result v0

    .line 152
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 155
    move-result v0

    .line 156
    if-ne v0, v1, :cond_6

    .line 158
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 161
    move-result v0

    .line 162
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 165
    move-result v0

    .line 166
    if-ne v0, v1, :cond_6

    .line 168
    invoke-virtual {p0, p1, v2}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 171
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 174
    move-result p1

    .line 175
    goto :goto_1

    .line 176
    :cond_6
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 179
    move-result v0

    .line 180
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 183
    move-result v0

    .line 184
    if-ne v0, v1, :cond_7

    .line 186
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 189
    move-result v0

    .line 190
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 193
    invoke-virtual {p0, p1, v2}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 196
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->S(I)V

    .line 199
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 202
    move-result p1

    .line 203
    :cond_7
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 206
    move-result v0

    .line 207
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 210
    invoke-virtual {p0, p2, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 213
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 216
    move-result p1

    .line 217
    invoke-virtual {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 220
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->T(I)V

    .line 223
    iget p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 225
    goto/16 :goto_0

    .line 227
    :cond_8
    :goto_2
    invoke-virtual {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 230
    return-void
.end method

.method private final O(I)V
    .locals 5

    .prologue
    .line 1
    :goto_0
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 6
    goto/16 :goto_2

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_6

    .line 18
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 25
    move-result v0

    .line 26
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 29
    move-result v2

    .line 30
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 33
    move-result v3

    .line 34
    const/4 v4, 0x0

    .line 35
    if-ne v2, v3, :cond_3

    .line 37
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 40
    move-result v2

    .line 41
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_1

    .line 47
    invoke-virtual {p0, v2, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 50
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 53
    move-result p1

    .line 54
    invoke-virtual {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 57
    invoke-virtual {p0, v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 64
    move-result v2

    .line 65
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 68
    move-result v2

    .line 69
    if-ne p1, v2, :cond_2

    .line 71
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 74
    move-result p1

    .line 75
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->S(I)V

    .line 78
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 81
    move-result v2

    .line 82
    invoke-virtual {p0, v2, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 85
    invoke-virtual {p0, v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 88
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->T(I)V

    .line 91
    goto :goto_0

    .line 92
    :cond_3
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 95
    move-result v2

    .line 96
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 99
    move-result v3

    .line 100
    if-nez v3, :cond_4

    .line 102
    invoke-virtual {p0, v2, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 105
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 108
    move-result p1

    .line 109
    invoke-virtual {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 112
    invoke-virtual {p0, v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 115
    :goto_1
    move p1, v0

    .line 116
    goto :goto_0

    .line 117
    :cond_4
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 120
    move-result v2

    .line 121
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 124
    move-result v2

    .line 125
    if-ne p1, v2, :cond_5

    .line 127
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 130
    move-result p1

    .line 131
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->T(I)V

    .line 134
    :cond_5
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 137
    move-result v2

    .line 138
    invoke-virtual {p0, v2, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 141
    invoke-virtual {p0, v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 144
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->S(I)V

    .line 147
    goto/16 :goto_0

    .line 149
    :cond_6
    :goto_2
    iget p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 151
    invoke-virtual {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 154
    return-void
.end method

.method private final Q(IZ)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 8
    move-result v1

    .line 9
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 16
    move-result v1

    .line 17
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 20
    move-result v2

    .line 21
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 24
    move-result v3

    .line 25
    invoke-direct {p0, p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->d0(II)V

    .line 28
    goto/16 :goto_1

    .line 30
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 33
    move-result v1

    .line 34
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 36
    if-ne v1, v2, :cond_1

    .line 38
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 41
    move-result v1

    .line 42
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 45
    move-result v2

    .line 46
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 49
    move-result v3

    .line 50
    invoke-direct {p0, p1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->d0(II)V

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 57
    move-result v0

    .line 58
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->I(I)I

    .line 61
    move-result v0

    .line 62
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 65
    move-result v1

    .line 66
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 69
    move-result v2

    .line 70
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 73
    move-result v3

    .line 74
    if-ne v3, p1, :cond_2

    .line 76
    move v3, v0

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 81
    move-result v3

    .line 82
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 85
    move-result v4

    .line 86
    invoke-direct {p0, v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->d0(II)V

    .line 89
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 92
    move-result v4

    .line 93
    invoke-virtual {p0, v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->a0(II)V

    .line 96
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 99
    move-result v4

    .line 100
    invoke-virtual {p0, v4, v0}, Landroidx/compose/foundation/text/input/internal/w3;->Z(II)V

    .line 103
    :goto_0
    invoke-direct {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->d0(II)V

    .line 106
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 109
    move-result v4

    .line 110
    invoke-virtual {p0, v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->W(II)V

    .line 113
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 116
    move-result v4

    .line 117
    invoke-virtual {p0, v4, v0}, Landroidx/compose/foundation/text/input/internal/w3;->Z(II)V

    .line 120
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 123
    move-result v4

    .line 124
    invoke-virtual {p0, v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 127
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 130
    move-result v4

    .line 131
    invoke-virtual {p0, v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->Y(II)V

    .line 134
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 137
    move-result v4

    .line 138
    invoke-virtual {p0, v0, v4}, Landroidx/compose/foundation/text/input/internal/w3;->X(II)V

    .line 141
    move v0, v1

    .line 142
    move v1, v2

    .line 143
    move v2, v3

    .line 144
    :goto_1
    invoke-direct {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->e0(I)V

    .line 147
    const/4 v3, 0x1

    .line 148
    if-ne v0, v3, :cond_3

    .line 150
    invoke-direct {p0, v1, v2}, Landroidx/compose/foundation/text/input/internal/w3;->N(II)V

    .line 153
    :cond_3
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/w3;->m(IZ)V

    .line 156
    return-void
.end method

.method static synthetic R(Landroidx/compose/foundation/text/input/internal/w3;IZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/w3;->Q(IZ)V

    .line 9
    return-void
.end method

.method private final S(I)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/w3;->a0(II)V

    .line 12
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 15
    move-result v1

    .line 16
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 18
    if-ne v1, v2, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {p0, v1, p1}, Landroidx/compose/foundation/text/input/internal/w3;->Z(II)V

    .line 28
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 31
    move-result v1

    .line 32
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->Z(II)V

    .line 35
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 38
    move-result v1

    .line 39
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 41
    if-ne v1, v2, :cond_1

    .line 43
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 49
    move-result v1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 53
    move-result v1

    .line 54
    if-ne v1, p1, :cond_2

    .line 56
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 59
    move-result v1

    .line 60
    invoke-virtual {p0, v1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->W(II)V

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 67
    move-result v1

    .line 68
    invoke-virtual {p0, v1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->a0(II)V

    .line 71
    :goto_1
    invoke-virtual {p0, v0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->W(II)V

    .line 74
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->Z(II)V

    .line 77
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->e0(I)V

    .line 80
    return-void
.end method

.method private final T(I)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/w3;->W(II)V

    .line 12
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 15
    move-result v1

    .line 16
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 18
    if-ne v1, v2, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {p0, v1, p1}, Landroidx/compose/foundation/text/input/internal/w3;->Z(II)V

    .line 28
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 31
    move-result v1

    .line 32
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->Z(II)V

    .line 35
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 38
    move-result v1

    .line 39
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 41
    if-ne v1, v2, :cond_1

    .line 43
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 49
    move-result v1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 53
    move-result v1

    .line 54
    if-ne v1, p1, :cond_2

    .line 56
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 59
    move-result v1

    .line 60
    invoke-virtual {p0, v1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->a0(II)V

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 67
    move-result v1

    .line 68
    invoke-virtual {p0, v1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->W(II)V

    .line 71
    :goto_1
    invoke-virtual {p0, v0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->a0(II)V

    .line 74
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->Z(II)V

    .line 77
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->e0(I)V

    .line 80
    return-void
.end method

.method private final a(IILjava/lang/Object;I)I
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IITT;I)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    iget v1, v0, Landroidx/collection/z0;->b:I

    .line 5
    int-to-long v2, p4

    .line 6
    const/16 p4, 0x20

    .line 8
    shl-long/2addr v2, p4

    .line 9
    const/4 v4, 0x0

    .line 10
    int-to-long v4, v4

    .line 11
    const-wide v6, 0xffffffffL

    .line 16
    and-long/2addr v4, v6

    .line 17
    or-long/2addr v2, v4

    .line 18
    invoke-virtual {v0, v2, v3}, Landroidx/collection/f2;->b0(J)Z

    .line 21
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 23
    const-wide/16 v2, 0x0

    .line 25
    invoke-virtual {v0, v2, v3}, Landroidx/collection/f2;->b0(J)Z

    .line 28
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 30
    int-to-long v2, p1

    .line 31
    shl-long/2addr v2, p4

    .line 32
    int-to-long p1, p2

    .line 33
    and-long/2addr p1, v6

    .line 34
    or-long/2addr p1, v2

    .line 35
    invoke-virtual {v0, p1, p2}, Landroidx/collection/f2;->b0(J)Z

    .line 38
    iget-object p4, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 40
    invoke-virtual {p4, p1, p2}, Landroidx/collection/f2;->b0(J)Z

    .line 43
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    .line 45
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    return v1
.end method

.method static synthetic b(Landroidx/compose/foundation/text/input/internal/w3;IILjava/lang/Object;IILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/w3;->a(IILjava/lang/Object;I)I

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static final synthetic c(Landroidx/compose/foundation/text/input/internal/w3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->j()V

    .line 4
    return-void
.end method

.method public static final synthetic d(Landroidx/compose/foundation/text/input/internal/w3;)Landroidx/collection/y1;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->E()Landroidx/collection/y1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d0(II)V
    .locals 2

    .prologue
    .line 1
    if-ne p1, p2, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 7
    move-result v0

    .line 8
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 10
    if-ne v0, v1, :cond_1

    .line 12
    iput p2, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 22
    move-result v0

    .line 23
    if-ne p1, v0, :cond_2

    .line 25
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 28
    move-result v0

    .line 29
    invoke-virtual {p0, v0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->W(II)V

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 36
    move-result v0

    .line 37
    invoke-virtual {p0, v0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->a0(II)V

    .line 40
    :goto_0
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 42
    if-ne p2, v0, :cond_3

    .line 44
    return-void

    .line 45
    :cond_3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 48
    move-result p1

    .line 49
    invoke-virtual {p0, p2, p1}, Landroidx/compose/foundation/text/input/internal/w3;->Z(II)V

    .line 52
    return-void
.end method

.method public static final synthetic e(Landroidx/compose/foundation/text/input/internal/w3;IZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/w3;->Q(IZ)V

    .line 4
    return-void
.end method

.method private final e0(I)V
    .locals 3

    .prologue
    .line 1
    :goto_0
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 17
    move-result v1

    .line 18
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 21
    move-result v2

    .line 22
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 25
    move-result v2

    .line 26
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 29
    move-result v1

    .line 30
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 33
    move-result v0

    .line 34
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->Y(II)V

    .line 37
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 40
    move-result v0

    .line 41
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 44
    move-result v1

    .line 45
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 48
    move-result v1

    .line 49
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 52
    move-result v2

    .line 53
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 56
    move-result v2

    .line 57
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 60
    move-result v1

    .line 61
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 64
    move-result v0

    .line 65
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->X(II)V

    .line 68
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 71
    move-result p1

    .line 72
    goto :goto_0
.end method

.method private final h()V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    .line 5
    if-nez v1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/w3;->E()Landroidx/collection/y1;

    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/w3;->G()I

    .line 15
    move-result v2

    .line 16
    invoke-virtual {v1, v2}, Landroidx/collection/y1;->h0(I)V

    .line 19
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/w3;->G()I

    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x0

    .line 24
    move v4, v3

    .line 25
    move v5, v4

    .line 26
    :goto_0
    const/4 v6, 0x2

    .line 27
    const/16 v7, 0x20

    .line 29
    const/4 v8, 0x4

    .line 30
    if-ge v4, v2, :cond_2

    .line 32
    iget-object v9, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 34
    mul-int/lit8 v10, v4, 0x4

    .line 36
    invoke-virtual {v9, v10}, Landroidx/collection/z0;->w(I)J

    .line 39
    move-result-wide v9

    .line 40
    shr-long/2addr v9, v7

    .line 41
    long-to-int v7, v9

    .line 42
    if-ne v7, v6, :cond_1

    .line 44
    add-int/lit8 v5, v5, 0x1

    .line 46
    :cond_1
    sub-int v6, v4, v5

    .line 48
    mul-int/2addr v6, v8

    .line 49
    invoke-virtual {v1, v6}, Landroidx/collection/y1;->b0(I)Z

    .line 52
    add-int/lit8 v4, v4, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget v2, v0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 57
    div-int/2addr v2, v8

    .line 58
    invoke-virtual {v1, v2}, Landroidx/collection/m0;->w(I)I

    .line 61
    move-result v2

    .line 62
    iput v2, v0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 64
    move v2, v8

    .line 65
    move v4, v2

    .line 66
    :goto_1
    iget-object v5, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 68
    iget v9, v5, Landroidx/collection/z0;->b:I

    .line 70
    if-ge v2, v9, :cond_5

    .line 72
    invoke-virtual {v5, v2}, Landroidx/collection/z0;->w(I)J

    .line 75
    move-result-wide v9

    .line 76
    shr-long/2addr v9, v7

    .line 77
    long-to-int v5, v9

    .line 78
    if-ne v5, v6, :cond_3

    .line 80
    add-int/lit8 v2, v2, 0x4

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    const-wide v9, 0xffffffffL

    .line 88
    if-eq v4, v2, :cond_4

    .line 90
    iget-object v5, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 92
    invoke-virtual {v5, v2}, Landroidx/collection/z0;->w(I)J

    .line 95
    move-result-wide v11

    .line 96
    shr-long v13, v11, v7

    .line 98
    long-to-int v5, v13

    .line 99
    and-long/2addr v11, v9

    .line 100
    long-to-int v11, v11

    .line 101
    iget-object v12, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 103
    div-int/2addr v11, v8

    .line 104
    invoke-virtual {v1, v11}, Landroidx/collection/m0;->w(I)I

    .line 107
    move-result v11

    .line 108
    int-to-long v13, v5

    .line 109
    shl-long/2addr v13, v7

    .line 110
    move v15, v7

    .line 111
    int-to-long v6, v11

    .line 112
    and-long v5, v6, v9

    .line 114
    or-long/2addr v5, v13

    .line 115
    invoke-virtual {v12, v4, v5, v6}, Landroidx/collection/f2;->w0(IJ)J

    .line 118
    iget-object v5, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 120
    add-int/lit8 v6, v2, 0x1

    .line 122
    invoke-virtual {v5, v6}, Landroidx/collection/z0;->w(I)J

    .line 125
    move-result-wide v5

    .line 126
    shr-long v11, v5, v15

    .line 128
    long-to-int v7, v11

    .line 129
    and-long/2addr v5, v9

    .line 130
    long-to-int v5, v5

    .line 131
    iget-object v6, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 133
    add-int/lit8 v11, v4, 0x1

    .line 135
    div-int/2addr v7, v8

    .line 136
    invoke-virtual {v1, v7}, Landroidx/collection/m0;->w(I)I

    .line 139
    move-result v7

    .line 140
    div-int/2addr v5, v8

    .line 141
    invoke-virtual {v1, v5}, Landroidx/collection/m0;->w(I)I

    .line 144
    move-result v5

    .line 145
    int-to-long v12, v7

    .line 146
    shl-long/2addr v12, v15

    .line 147
    move v7, v8

    .line 148
    move-wide/from16 v16, v9

    .line 150
    int-to-long v8, v5

    .line 151
    and-long v8, v8, v16

    .line 153
    or-long/2addr v8, v12

    .line 154
    invoke-virtual {v6, v11, v8, v9}, Landroidx/collection/f2;->w0(IJ)J

    .line 157
    iget-object v5, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 159
    add-int/lit8 v6, v4, 0x2

    .line 161
    add-int/lit8 v8, v2, 0x2

    .line 163
    invoke-virtual {v5, v8}, Landroidx/collection/z0;->w(I)J

    .line 166
    move-result-wide v8

    .line 167
    invoke-virtual {v5, v6, v8, v9}, Landroidx/collection/f2;->w0(IJ)J

    .line 170
    iget-object v5, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 172
    add-int/lit8 v6, v4, 0x3

    .line 174
    add-int/lit8 v8, v2, 0x3

    .line 176
    invoke-virtual {v5, v8}, Landroidx/collection/z0;->w(I)J

    .line 179
    move-result-wide v8

    .line 180
    invoke-virtual {v5, v6, v8, v9}, Landroidx/collection/f2;->w0(IJ)J

    .line 183
    iget-object v5, v0, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    .line 185
    div-int/lit8 v6, v4, 0x4

    .line 187
    div-int/lit8 v8, v2, 0x4

    .line 189
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 192
    move-result-object v8

    .line 193
    invoke-interface {v5, v6, v8}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 196
    goto :goto_2

    .line 197
    :cond_4
    move v15, v7

    .line 198
    move v7, v8

    .line 199
    move-wide/from16 v16, v9

    .line 201
    iget-object v5, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 203
    invoke-virtual {v5, v2}, Landroidx/collection/z0;->w(I)J

    .line 206
    move-result-wide v5

    .line 207
    shr-long v8, v5, v15

    .line 209
    long-to-int v8, v8

    .line 210
    and-long v5, v5, v16

    .line 212
    long-to-int v5, v5

    .line 213
    iget-object v6, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 215
    div-int/2addr v5, v7

    .line 216
    invoke-virtual {v1, v5}, Landroidx/collection/m0;->w(I)I

    .line 219
    move-result v5

    .line 220
    int-to-long v8, v8

    .line 221
    shl-long/2addr v8, v15

    .line 222
    int-to-long v10, v5

    .line 223
    and-long v10, v10, v16

    .line 225
    or-long/2addr v8, v10

    .line 226
    invoke-virtual {v6, v4, v8, v9}, Landroidx/collection/f2;->w0(IJ)J

    .line 229
    iget-object v5, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 231
    add-int/lit8 v6, v2, 0x1

    .line 233
    invoke-virtual {v5, v6}, Landroidx/collection/z0;->w(I)J

    .line 236
    move-result-wide v5

    .line 237
    shr-long v8, v5, v15

    .line 239
    long-to-int v8, v8

    .line 240
    and-long v5, v5, v16

    .line 242
    long-to-int v5, v5

    .line 243
    iget-object v6, v0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 245
    add-int/lit8 v9, v4, 0x1

    .line 247
    div-int/2addr v8, v7

    .line 248
    invoke-virtual {v1, v8}, Landroidx/collection/m0;->w(I)I

    .line 251
    move-result v8

    .line 252
    div-int/2addr v5, v7

    .line 253
    invoke-virtual {v1, v5}, Landroidx/collection/m0;->w(I)I

    .line 256
    move-result v5

    .line 257
    int-to-long v10, v8

    .line 258
    shl-long/2addr v10, v15

    .line 259
    int-to-long v12, v5

    .line 260
    and-long v12, v12, v16

    .line 262
    or-long/2addr v10, v12

    .line 263
    invoke-virtual {v6, v9, v10, v11}, Landroidx/collection/f2;->w0(IJ)J

    .line 266
    :goto_2
    add-int/lit8 v2, v2, 0x4

    .line 268
    add-int/lit8 v4, v4, 0x4

    .line 270
    move v8, v7

    .line 271
    move v7, v15

    .line 272
    const/4 v6, 0x2

    .line 273
    goto/16 :goto_1

    .line 275
    :cond_5
    invoke-virtual {v5, v4, v9}, Landroidx/collection/f2;->t0(II)V

    .line 278
    iget-object v2, v0, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    .line 280
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 283
    move-result v4

    .line 284
    iget v5, v0, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    .line 286
    sub-int/2addr v4, v5

    .line 287
    iget-object v5, v0, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    .line 289
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 292
    move-result v5

    .line 293
    invoke-interface {v2, v4, v5}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 296
    move-result-object v2

    .line 297
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 300
    iput v3, v0, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    .line 302
    iput v3, v1, Landroidx/collection/m0;->b:I

    .line 304
    return-void
.end method

.method private static final i(Landroidx/collection/y1;I)I
    .locals 0

    .prologue
    .line 1
    div-int/lit8 p1, p1, 0x4

    .line 3
    invoke-virtual {p0, p1}, Landroidx/collection/m0;->w(I)I

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private final j()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->G()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x40

    .line 7
    if-le v0, v1, :cond_0

    .line 9
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    .line 11
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->G()I

    .line 14
    move-result v1

    .line 15
    div-int/lit8 v1, v1, 0x2

    .line 17
    if-lt v0, v1, :cond_0

    .line 19
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->h()V

    .line 22
    :cond_0
    return-void
.end method

.method private final m(IZ)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->U(II)V

    .line 5
    iget p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    .line 11
    if-eqz p2, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->j()V

    .line 16
    :cond_0
    return-void
.end method

.method private final n(Ljava/lang/Object;II)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)I"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    goto/16 :goto_2

    .line 9
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 12
    move-result v0

    .line 13
    if-lt v0, p3, :cond_8

    .line 15
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 17
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 20
    move-result v0

    .line 21
    if-le v0, p2, :cond_1

    .line 23
    goto :goto_2

    .line 24
    :cond_1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->E()Landroidx/collection/y1;

    .line 27
    move-result-object v0

    .line 28
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 30
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 33
    :cond_2
    :goto_0
    iget v1, v0, Landroidx/collection/m0;->b:I

    .line 35
    if-eqz v1, :cond_7

    .line 37
    add-int/lit8 v1, v1, -0x1

    .line 39
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->s0(I)I

    .line 42
    move-result v1

    .line 43
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 46
    move-result v2

    .line 47
    if-ne v2, p2, :cond_3

    .line 49
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 52
    move-result v2

    .line 53
    if-ne v2, p3, :cond_3

    .line 55
    invoke-direct {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->w(I)Ljava/lang/Object;

    .line 58
    move-result-object v2

    .line 59
    invoke-static {v2, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_3

    .line 65
    const/4 p1, 0x0

    .line 66
    iput p1, v0, Landroidx/collection/m0;->b:I

    .line 68
    return v1

    .line 69
    :cond_3
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 72
    move-result v2

    .line 73
    if-lt v2, p2, :cond_5

    .line 75
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 78
    move-result v2

    .line 79
    iget v3, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 81
    if-ne v2, v3, :cond_4

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 87
    move-result v3

    .line 88
    if-lt v3, p3, :cond_5

    .line 90
    invoke-virtual {v0, v2}, Landroidx/collection/y1;->b0(I)Z

    .line 93
    :cond_5
    :goto_1
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 96
    move-result v2

    .line 97
    if-gt v2, p2, :cond_2

    .line 99
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 102
    move-result v1

    .line 103
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 105
    if-ne v1, v2, :cond_6

    .line 107
    goto :goto_0

    .line 108
    :cond_6
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 111
    move-result v2

    .line 112
    if-gt v2, p2, :cond_2

    .line 114
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 117
    move-result v2

    .line 118
    if-lt v2, p3, :cond_2

    .line 120
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 123
    goto :goto_0

    .line 124
    :cond_7
    iget p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 126
    return p1

    .line 127
    :cond_8
    :goto_2
    iget p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 129
    return p1
.end method

.method private final q(IILkotlin/jvm/functions/Function1;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 11
    move-result v0

    .line 12
    if-lt v0, p1, :cond_d

    .line 14
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 16
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 19
    move-result v0

    .line 20
    if-le v0, p2, :cond_1

    .line 22
    goto/16 :goto_5

    .line 24
    :cond_1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    move v2, v1

    .line 28
    :goto_1
    iget v3, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 30
    if-ne v0, v3, :cond_2

    .line 32
    return-void

    .line 33
    :cond_2
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_a

    .line 36
    const/4 v4, 0x2

    .line 37
    if-eq v2, v3, :cond_6

    .line 39
    if-eq v2, v4, :cond_3

    .line 41
    goto :goto_1

    .line 42
    :cond_3
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 45
    move-result v5

    .line 46
    iget v6, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 48
    if-ne v5, v6, :cond_4

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 54
    move-result v2

    .line 55
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 58
    move-result v2

    .line 59
    if-ne v0, v2, :cond_5

    .line 61
    move v2, v3

    .line 62
    goto :goto_2

    .line 63
    :cond_5
    move v2, v4

    .line 64
    :goto_2
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 67
    move-result v0

    .line 68
    goto :goto_1

    .line 69
    :cond_6
    invoke-virtual {p0, v0, p1, p2}, Landroidx/compose/foundation/text/input/internal/w3;->L(III)Z

    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_7

    .line 75
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    move-result-object v2

    .line 79
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    :cond_7
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 85
    move-result v2

    .line 86
    iget v3, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 88
    if-ne v2, v3, :cond_8

    .line 90
    goto :goto_3

    .line 91
    :cond_8
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 94
    move-result v2

    .line 95
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 98
    move-result v2

    .line 99
    if-lt v2, p1, :cond_9

    .line 101
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 104
    move-result v2

    .line 105
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 108
    move-result v2

    .line 109
    if-gt v2, p2, :cond_9

    .line 111
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 114
    move-result v0

    .line 115
    goto :goto_0

    .line 116
    :cond_9
    :goto_3
    move v2, v4

    .line 117
    goto :goto_1

    .line 118
    :cond_a
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 121
    move-result v2

    .line 122
    iget v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 124
    if-ne v2, v4, :cond_b

    .line 126
    goto :goto_4

    .line 127
    :cond_b
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 130
    move-result v2

    .line 131
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 134
    move-result v2

    .line 135
    if-lt v2, p1, :cond_c

    .line 137
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 140
    move-result v0

    .line 141
    goto :goto_0

    .line 142
    :cond_c
    :goto_4
    move v2, v3

    .line 143
    goto :goto_1

    .line 144
    :cond_d
    :goto_5
    return-void
.end method

.method static r(Landroidx/compose/foundation/text/input/internal/w3;IILkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 5

    .prologue
    .line 1
    const/4 p5, 0x2

    .line 2
    and-int/2addr p4, p5

    .line 3
    if-eqz p4, :cond_0

    .line 5
    move p2, p1

    .line 6
    :cond_0
    iget p4, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 8
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 10
    if-ne p4, v0, :cond_1

    .line 12
    return-void

    .line 13
    :cond_1
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 16
    move-result p4

    .line 17
    if-lt p4, p1, :cond_e

    .line 19
    iget p4, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 21
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 24
    move-result p4

    .line 25
    if-le p4, p2, :cond_2

    .line 27
    goto/16 :goto_5

    .line 29
    :cond_2
    iget p4, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 31
    const/4 v0, 0x0

    .line 32
    :goto_0
    move v1, v0

    .line 33
    :goto_1
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 35
    if-ne p4, v2, :cond_3

    .line 37
    return-void

    .line 38
    :cond_3
    const/4 v2, 0x1

    .line 39
    if-eqz v1, :cond_b

    .line 41
    if-eq v1, v2, :cond_7

    .line 43
    if-eq v1, p5, :cond_4

    .line 45
    goto :goto_1

    .line 46
    :cond_4
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 49
    move-result v3

    .line 50
    iget v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 52
    if-ne v3, v4, :cond_5

    .line 54
    goto :goto_2

    .line 55
    :cond_5
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 58
    move-result v1

    .line 59
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 62
    move-result v1

    .line 63
    if-ne p4, v1, :cond_6

    .line 65
    move v1, v2

    .line 66
    goto :goto_2

    .line 67
    :cond_6
    move v1, p5

    .line 68
    :goto_2
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 71
    move-result p4

    .line 72
    goto :goto_1

    .line 73
    :cond_7
    invoke-virtual {p0, p4, p1, p2}, Landroidx/compose/foundation/text/input/internal/w3;->L(III)Z

    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_8

    .line 79
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    move-result-object v1

    .line 83
    invoke-interface {p3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    :cond_8
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 89
    move-result v1

    .line 90
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 92
    if-ne v1, v2, :cond_9

    .line 94
    goto :goto_3

    .line 95
    :cond_9
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 98
    move-result v1

    .line 99
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 102
    move-result v1

    .line 103
    if-lt v1, p1, :cond_a

    .line 105
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 108
    move-result v1

    .line 109
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 112
    move-result v1

    .line 113
    if-gt v1, p2, :cond_a

    .line 115
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 118
    move-result p4

    .line 119
    goto :goto_0

    .line 120
    :cond_a
    :goto_3
    move v1, p5

    .line 121
    goto :goto_1

    .line 122
    :cond_b
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 125
    move-result v1

    .line 126
    iget v3, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 128
    if-ne v1, v3, :cond_c

    .line 130
    goto :goto_4

    .line 131
    :cond_c
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 134
    move-result v1

    .line 135
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 138
    move-result v1

    .line 139
    if-lt v1, p1, :cond_d

    .line 141
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 144
    move-result p4

    .line 145
    goto :goto_0

    .line 146
    :cond_d
    :goto_4
    move v1, v2

    .line 147
    goto :goto_1

    .line 148
    :cond_e
    :goto_5
    return-void
.end method

.method private final s(IILkotlin/jvm/functions/Function1;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 11
    move-result v0

    .line 12
    if-lt v0, p1, :cond_c

    .line 14
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 16
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 19
    move-result v0

    .line 20
    if-le v0, p2, :cond_1

    .line 22
    goto/16 :goto_5

    .line 24
    :cond_1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    move v2, v1

    .line 28
    :goto_1
    iget v3, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 30
    if-ne v0, v3, :cond_2

    .line 32
    return-void

    .line 33
    :cond_2
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_9

    .line 36
    const/4 v4, 0x2

    .line 37
    if-eq v2, v3, :cond_6

    .line 39
    if-eq v2, v4, :cond_3

    .line 41
    goto :goto_1

    .line 42
    :cond_3
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 45
    move-result v5

    .line 46
    iget v6, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 48
    if-ne v5, v6, :cond_4

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 54
    move-result v2

    .line 55
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 58
    move-result v2

    .line 59
    if-ne v0, v2, :cond_5

    .line 61
    move v2, v3

    .line 62
    goto :goto_2

    .line 63
    :cond_5
    move v2, v4

    .line 64
    :goto_2
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 67
    move-result v0

    .line 68
    goto :goto_1

    .line 69
    :cond_6
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    move-result-object v2

    .line 73
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 79
    move-result v2

    .line 80
    iget v3, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 82
    if-ne v2, v3, :cond_7

    .line 84
    goto :goto_3

    .line 85
    :cond_7
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 88
    move-result v2

    .line 89
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 92
    move-result v2

    .line 93
    if-lt v2, p1, :cond_8

    .line 95
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 98
    move-result v2

    .line 99
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 102
    move-result v2

    .line 103
    if-gt v2, p2, :cond_8

    .line 105
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 108
    move-result v0

    .line 109
    goto :goto_0

    .line 110
    :cond_8
    :goto_3
    move v2, v4

    .line 111
    goto :goto_1

    .line 112
    :cond_9
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 115
    move-result v2

    .line 116
    iget v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 118
    if-ne v2, v4, :cond_a

    .line 120
    goto :goto_4

    .line 121
    :cond_a
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 124
    move-result v2

    .line 125
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 128
    move-result v2

    .line 129
    if-lt v2, p1, :cond_b

    .line 131
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 134
    move-result v0

    .line 135
    goto :goto_0

    .line 136
    :cond_b
    :goto_4
    move v2, v3

    .line 137
    goto :goto_1

    .line 138
    :cond_c
    :goto_5
    return-void
.end method

.method static t(Landroidx/compose/foundation/text/input/internal/w3;IILkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 5

    .prologue
    .line 1
    const/4 p5, 0x2

    .line 2
    and-int/2addr p4, p5

    .line 3
    if-eqz p4, :cond_0

    .line 5
    move p2, p1

    .line 6
    :cond_0
    iget p4, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 8
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 10
    if-ne p4, v0, :cond_1

    .line 12
    return-void

    .line 13
    :cond_1
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 16
    move-result p4

    .line 17
    if-lt p4, p1, :cond_d

    .line 19
    iget p4, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 21
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 24
    move-result p4

    .line 25
    if-le p4, p2, :cond_2

    .line 27
    goto/16 :goto_5

    .line 29
    :cond_2
    iget p4, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 31
    const/4 v0, 0x0

    .line 32
    :goto_0
    move v1, v0

    .line 33
    :goto_1
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 35
    if-ne p4, v2, :cond_3

    .line 37
    return-void

    .line 38
    :cond_3
    const/4 v2, 0x1

    .line 39
    if-eqz v1, :cond_a

    .line 41
    if-eq v1, v2, :cond_7

    .line 43
    if-eq v1, p5, :cond_4

    .line 45
    goto :goto_1

    .line 46
    :cond_4
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 49
    move-result v3

    .line 50
    iget v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 52
    if-ne v3, v4, :cond_5

    .line 54
    goto :goto_2

    .line 55
    :cond_5
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 58
    move-result v1

    .line 59
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 62
    move-result v1

    .line 63
    if-ne p4, v1, :cond_6

    .line 65
    move v1, v2

    .line 66
    goto :goto_2

    .line 67
    :cond_6
    move v1, p5

    .line 68
    :goto_2
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 71
    move-result p4

    .line 72
    goto :goto_1

    .line 73
    :cond_7
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    move-result-object v1

    .line 77
    invoke-interface {p3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 83
    move-result v1

    .line 84
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 86
    if-ne v1, v2, :cond_8

    .line 88
    goto :goto_3

    .line 89
    :cond_8
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 92
    move-result v1

    .line 93
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 96
    move-result v1

    .line 97
    if-lt v1, p1, :cond_9

    .line 99
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 102
    move-result v1

    .line 103
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 106
    move-result v1

    .line 107
    if-gt v1, p2, :cond_9

    .line 109
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 112
    move-result p4

    .line 113
    goto :goto_0

    .line 114
    :cond_9
    :goto_3
    move v1, p5

    .line 115
    goto :goto_1

    .line 116
    :cond_a
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 119
    move-result v1

    .line 120
    iget v3, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 122
    if-ne v1, v3, :cond_b

    .line 124
    goto :goto_4

    .line 125
    :cond_b
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 128
    move-result v1

    .line 129
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 132
    move-result v1

    .line 133
    if-lt v1, p1, :cond_c

    .line 135
    invoke-virtual {p0, p4}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 138
    move-result p4

    .line 139
    goto :goto_0

    .line 140
    :cond_c
    :goto_4
    move v1, v2

    .line 141
    goto :goto_1

    .line 142
    :cond_d
    :goto_5
    return-void
.end method

.method private final w(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    .line 3
    div-int/lit8 p1, p1, 0x4

    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method


# virtual methods
.method public final A(I)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 6
    move-result-wide v0

    .line 7
    const-wide v2, 0xffffffffL

    .line 12
    and-long/2addr v0, v2

    .line 13
    long-to-int p1, v0

    .line 14
    return p1
.end method

.method public final B(I)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v0

    .line 9
    const-wide v2, 0xffffffffL

    .line 14
    and-long/2addr v0, v2

    .line 15
    long-to-int p1, v0

    .line 16
    return p1
.end method

.method public final C()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 3
    return v0
.end method

.method public final D(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x2

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v0

    .line 9
    const/16 p1, 0x20

    .line 11
    shr-long/2addr v0, p1

    .line 12
    long-to-int p1, v0

    .line 13
    return p1
.end method

.method public final F()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 3
    return v0
.end method

.method public final H()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final I(I)I
    .locals 2

    .prologue
    .line 1
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 13
    move-result p1

    .line 14
    goto :goto_0
.end method

.method public final J(IILkotlin/jvm/functions/Function1;)V
    .locals 8
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->E()Landroidx/collection/y1;

    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 7
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 9
    const/4 v3, 0x0

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    goto/16 :goto_5

    .line 14
    :cond_0
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 17
    move-result v1

    .line 18
    if-lt v1, p1, :cond_d

    .line 20
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 22
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 25
    move-result v1

    .line 26
    if-le v1, p2, :cond_1

    .line 28
    goto/16 :goto_5

    .line 30
    :cond_1
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 32
    :goto_0
    move v2, v3

    .line 33
    :goto_1
    iget v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 35
    if-ne v1, v4, :cond_2

    .line 37
    goto/16 :goto_5

    .line 39
    :cond_2
    const/4 v4, 0x1

    .line 40
    if-eqz v2, :cond_a

    .line 42
    const/4 v5, 0x2

    .line 43
    if-eq v2, v4, :cond_6

    .line 45
    if-eq v2, v5, :cond_3

    .line 47
    goto :goto_1

    .line 48
    :cond_3
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 51
    move-result v6

    .line 52
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 54
    if-ne v6, v7, :cond_4

    .line 56
    goto :goto_2

    .line 57
    :cond_4
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 60
    move-result v2

    .line 61
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 64
    move-result v2

    .line 65
    if-ne v1, v2, :cond_5

    .line 67
    move v2, v4

    .line 68
    goto :goto_2

    .line 69
    :cond_5
    move v2, v5

    .line 70
    :goto_2
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 73
    move-result v1

    .line 74
    goto :goto_1

    .line 75
    :cond_6
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 78
    move-result v2

    .line 79
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    move-result-object v2

    .line 83
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Ljava/lang/Number;

    .line 89
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 92
    move-result v2

    .line 93
    invoke-virtual {p0, v1, v2}, Landroidx/compose/foundation/text/input/internal/w3;->c0(II)V

    .line 96
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 99
    move-result v2

    .line 100
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    move-result-object v2

    .line 104
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    move-result-object v2

    .line 108
    check-cast v2, Ljava/lang/Number;

    .line 110
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 113
    move-result v2

    .line 114
    invoke-virtual {p0, v1, v2}, Landroidx/compose/foundation/text/input/internal/w3;->V(II)V

    .line 117
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 120
    move-result v2

    .line 121
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    move-result-object v2

    .line 125
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    move-result-object v2

    .line 129
    check-cast v2, Ljava/lang/Number;

    .line 131
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 134
    move-result v2

    .line 135
    invoke-virtual {p0, v1, v2}, Landroidx/compose/foundation/text/input/internal/w3;->Y(II)V

    .line 138
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 141
    move-result v2

    .line 142
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    move-result-object v2

    .line 146
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    move-result-object v2

    .line 150
    check-cast v2, Ljava/lang/Number;

    .line 152
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 155
    move-result v2

    .line 156
    invoke-virtual {p0, v1, v2}, Landroidx/compose/foundation/text/input/internal/w3;->X(II)V

    .line 159
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 162
    move-result v2

    .line 163
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 166
    move-result v4

    .line 167
    if-gt v2, v4, :cond_7

    .line 169
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 172
    :cond_7
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 175
    move-result v2

    .line 176
    iget v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 178
    if-ne v2, v4, :cond_8

    .line 180
    goto :goto_3

    .line 181
    :cond_8
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 184
    move-result v2

    .line 185
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 188
    move-result v2

    .line 189
    if-lt v2, p1, :cond_9

    .line 191
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 194
    move-result v2

    .line 195
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 198
    move-result v2

    .line 199
    if-gt v2, p2, :cond_9

    .line 201
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 204
    move-result v1

    .line 205
    goto/16 :goto_0

    .line 207
    :cond_9
    :goto_3
    move v2, v5

    .line 208
    goto/16 :goto_1

    .line 210
    :cond_a
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 213
    move-result v2

    .line 214
    iget v5, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 216
    if-ne v2, v5, :cond_b

    .line 218
    goto :goto_4

    .line 219
    :cond_b
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 222
    move-result v2

    .line 223
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 226
    move-result v2

    .line 227
    if-lt v2, p1, :cond_c

    .line 229
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 232
    move-result v1

    .line 233
    goto/16 :goto_0

    .line 235
    :cond_c
    :goto_4
    move v2, v4

    .line 236
    goto/16 :goto_1

    .line 238
    :cond_d
    :goto_5
    iget-object p1, v0, Landroidx/collection/m0;->a:[I

    .line 240
    iget p2, v0, Landroidx/collection/m0;->b:I

    .line 242
    move p3, v3

    .line 243
    :goto_6
    if-ge p3, p2, :cond_e

    .line 245
    aget v1, p1, p3

    .line 247
    invoke-direct {p0, v1, v3}, Landroidx/compose/foundation/text/input/internal/w3;->Q(IZ)V

    .line 250
    add-int/lit8 p3, p3, 0x1

    .line 252
    goto :goto_6

    .line 253
    :cond_e
    iput v3, v0, Landroidx/collection/m0;->b:I

    .line 255
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->j()V

    .line 258
    return-void
.end method

.method public final K(I)I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 7
    if-ne v0, v1, :cond_2

    .line 9
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 12
    move-result v0

    .line 13
    :goto_0
    move v2, v0

    .line 14
    move v0, p1

    .line 15
    move p1, v2

    .line 16
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 18
    if-ne p1, v1, :cond_0

    .line 20
    return p1

    .line 21
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 24
    move-result v1

    .line 25
    if-ne v0, v1, :cond_1

    .line 27
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 30
    move-result v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return p1

    .line 33
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->I(I)I

    .line 40
    move-result p1

    .line 41
    return p1
.end method

.method public final L(III)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 8
    move-result p1

    .line 9
    invoke-static {p2, p3, v0, p1}, Landroidx/compose/foundation/text/input/internal/x3;->a(IIII)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final M(Landroidx/collection/y1;)I
    .locals 1
    .param p1    # Landroidx/collection/y1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p1, Landroidx/collection/m0;->b:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    invoke-virtual {p1, v0}, Landroidx/collection/y1;->s0(I)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final P(Ljava/lang/Object;II)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-lt p2, p3, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/w3;->n(Ljava/lang/Object;II)I

    .line 8
    move-result p1

    .line 9
    iget p2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 11
    if-ne p1, p2, :cond_1

    .line 13
    return v0

    .line 14
    :cond_1
    const/4 p2, 0x2

    .line 15
    const/4 p3, 0x0

    .line 16
    invoke-static {p0, p1, v0, p2, p3}, Landroidx/compose/foundation/text/input/internal/w3;->R(Landroidx/compose/foundation/text/input/internal/w3;IZILjava/lang/Object;)V

    .line 19
    const/4 p1, 0x1

    .line 20
    return p1
.end method

.method public final U(II)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 6
    move-result-wide v1

    .line 7
    const-wide v3, 0xffffffffL

    .line 12
    and-long/2addr v1, v3

    .line 13
    long-to-int v1, v1

    .line 14
    int-to-long v5, p2

    .line 15
    const/16 p2, 0x20

    .line 17
    shl-long/2addr v5, p2

    .line 18
    int-to-long v1, v1

    .line 19
    and-long/2addr v1, v3

    .line 20
    or-long/2addr v1, v5

    .line 21
    invoke-virtual {v0, p1, v1, v2}, Landroidx/collection/f2;->w0(IJ)J

    .line 24
    return-void
.end method

.method public final V(II)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x2

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v1

    .line 9
    const/16 v3, 0x20

    .line 11
    shr-long/2addr v1, v3

    .line 12
    long-to-int v1, v1

    .line 13
    int-to-long v1, v1

    .line 14
    shl-long/2addr v1, v3

    .line 15
    int-to-long v3, p2

    .line 16
    const-wide v5, 0xffffffffL

    .line 21
    and-long/2addr v3, v5

    .line 22
    or-long/2addr v1, v3

    .line 23
    invoke-virtual {v0, p1, v1, v2}, Landroidx/collection/f2;->w0(IJ)J

    .line 26
    return-void
.end method

.method public final W(II)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v1

    .line 9
    const-wide v3, 0xffffffffL

    .line 14
    and-long/2addr v1, v3

    .line 15
    long-to-int v1, v1

    .line 16
    int-to-long v5, p2

    .line 17
    const/16 p2, 0x20

    .line 19
    shl-long/2addr v5, p2

    .line 20
    int-to-long v1, v1

    .line 21
    and-long/2addr v1, v3

    .line 22
    or-long/2addr v1, v5

    .line 23
    invoke-virtual {v0, p1, v1, v2}, Landroidx/collection/f2;->w0(IJ)J

    .line 26
    return-void
.end method

.method public final X(II)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x3

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v1

    .line 9
    const/16 v3, 0x20

    .line 11
    shr-long/2addr v1, v3

    .line 12
    long-to-int v1, v1

    .line 13
    int-to-long v1, v1

    .line 14
    shl-long/2addr v1, v3

    .line 15
    int-to-long v3, p2

    .line 16
    const-wide v5, 0xffffffffL

    .line 21
    and-long/2addr v3, v5

    .line 22
    or-long/2addr v1, v3

    .line 23
    invoke-virtual {v0, p1, v1, v2}, Landroidx/collection/f2;->w0(IJ)J

    .line 26
    return-void
.end method

.method public final Y(II)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x3

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v1

    .line 9
    const-wide v3, 0xffffffffL

    .line 14
    and-long/2addr v1, v3

    .line 15
    long-to-int v1, v1

    .line 16
    int-to-long v5, p2

    .line 17
    const/16 p2, 0x20

    .line 19
    shl-long/2addr v5, p2

    .line 20
    int-to-long v1, v1

    .line 21
    and-long/2addr v1, v3

    .line 22
    or-long/2addr v1, v5

    .line 23
    invoke-virtual {v0, p1, v1, v2}, Landroidx/collection/f2;->w0(IJ)J

    .line 26
    return-void
.end method

.method public final Z(II)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 6
    move-result-wide v1

    .line 7
    const/16 v3, 0x20

    .line 9
    shr-long/2addr v1, v3

    .line 10
    long-to-int v1, v1

    .line 11
    int-to-long v1, v1

    .line 12
    shl-long/2addr v1, v3

    .line 13
    int-to-long v3, p2

    .line 14
    const-wide v5, 0xffffffffL

    .line 19
    and-long/2addr v3, v5

    .line 20
    or-long/2addr v1, v3

    .line 21
    invoke-virtual {v0, p1, v1, v2}, Landroidx/collection/f2;->w0(IJ)J

    .line 24
    return-void
.end method

.method public final a0(II)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v1

    .line 9
    const/16 v3, 0x20

    .line 11
    shr-long/2addr v1, v3

    .line 12
    long-to-int v1, v1

    .line 13
    int-to-long v1, v1

    .line 14
    shl-long/2addr v1, v3

    .line 15
    int-to-long v3, p2

    .line 16
    const-wide v5, 0xffffffffL

    .line 21
    and-long/2addr v3, v5

    .line 22
    or-long/2addr v1, v3

    .line 23
    invoke-virtual {v0, p1, v1, v2}, Landroidx/collection/f2;->w0(IJ)J

    .line 26
    return-void
.end method

.method public final b0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 3
    return-void
.end method

.method public final c0(II)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x2

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v1

    .line 9
    const-wide v3, 0xffffffffL

    .line 14
    and-long/2addr v1, v3

    .line 15
    long-to-int v1, v1

    .line 16
    int-to-long v5, p2

    .line 17
    const/16 p2, 0x20

    .line 19
    shl-long/2addr v5, p2

    .line 20
    int-to-long v1, v1

    .line 21
    and-long/2addr v1, v3

    .line 22
    or-long/2addr v1, v5

    .line 23
    invoke-virtual {v0, p1, v1, v2}, Landroidx/collection/f2;->w0(IJ)J

    .line 26
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 9
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/text/input/internal/w3;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 13
    iget v3, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 15
    add-int/lit8 v3, v3, 0x3

    .line 17
    invoke-virtual {v1, v3}, Landroidx/collection/z0;->w(I)J

    .line 20
    move-result-wide v3

    .line 21
    check-cast p1, Landroidx/compose/foundation/text/input/internal/w3;

    .line 23
    iget-object v1, p1, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 25
    iget v5, p1, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 27
    add-int/lit8 v5, v5, 0x3

    .line 29
    invoke-virtual {v1, v5}, Landroidx/collection/z0;->w(I)J

    .line 32
    move-result-wide v5

    .line 33
    cmp-long v1, v3, v5

    .line 35
    if-eqz v1, :cond_2

    .line 37
    return v2

    .line 38
    :cond_2
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->G()I

    .line 41
    move-result v1

    .line 42
    iget v3, p0, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    .line 44
    sub-int/2addr v1, v3

    .line 45
    invoke-direct {p1}, Landroidx/compose/foundation/text/input/internal/w3;->G()I

    .line 48
    move-result v3

    .line 49
    iget v4, p1, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    .line 51
    sub-int/2addr v3, v4

    .line 52
    if-eq v1, v3, :cond_3

    .line 54
    return v2

    .line 55
    :cond_3
    const/4 v1, 0x4

    .line 56
    move v3, v1

    .line 57
    :goto_0
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 59
    iget v5, v4, Landroidx/collection/z0;->b:I

    .line 61
    if-ge v1, v5, :cond_8

    .line 63
    iget-object v5, p1, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 65
    iget v5, v5, Landroidx/collection/z0;->b:I

    .line 67
    if-ge v3, v5, :cond_8

    .line 69
    invoke-virtual {v4, v1}, Landroidx/collection/z0;->w(I)J

    .line 72
    move-result-wide v4

    .line 73
    const/16 v6, 0x20

    .line 75
    shr-long/2addr v4, v6

    .line 76
    long-to-int v4, v4

    .line 77
    const/4 v5, 0x2

    .line 78
    if-ne v4, v5, :cond_4

    .line 80
    add-int/lit8 v1, v1, 0x4

    .line 82
    goto :goto_0

    .line 83
    :cond_4
    iget-object v4, p1, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 85
    invoke-virtual {v4, v3}, Landroidx/collection/z0;->w(I)J

    .line 88
    move-result-wide v7

    .line 89
    shr-long v6, v7, v6

    .line 91
    long-to-int v4, v6

    .line 92
    if-ne v4, v5, :cond_5

    .line 94
    :goto_1
    add-int/lit8 v3, v3, 0x4

    .line 96
    goto :goto_0

    .line 97
    :cond_5
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 99
    add-int/lit8 v5, v1, 0x2

    .line 101
    invoke-virtual {v4, v5}, Landroidx/collection/z0;->w(I)J

    .line 104
    move-result-wide v4

    .line 105
    iget-object v6, p1, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 107
    add-int/lit8 v7, v3, 0x2

    .line 109
    invoke-virtual {v6, v7}, Landroidx/collection/z0;->w(I)J

    .line 112
    move-result-wide v6

    .line 113
    cmp-long v4, v4, v6

    .line 115
    if-eqz v4, :cond_6

    .line 117
    return v2

    .line 118
    :cond_6
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    .line 120
    div-int/lit8 v5, v1, 0x4

    .line 122
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 125
    move-result-object v4

    .line 126
    iget-object v5, p1, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    .line 128
    div-int/lit8 v6, v3, 0x4

    .line 130
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 133
    move-result-object v5

    .line 134
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    move-result v4

    .line 138
    if-nez v4, :cond_7

    .line 140
    return v2

    .line 141
    :cond_7
    add-int/lit8 v1, v1, 0x4

    .line 143
    goto :goto_1

    .line 144
    :cond_8
    return v0
.end method

.method public final f(Landroidx/collection/y1;I)V
    .locals 0
    .param p1    # Landroidx/collection/y1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/collection/y1;->b0(I)Z

    .line 4
    return-void
.end method

.method public final g(Ljava/lang/Object;II)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-lt p2, p3, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/w3;->n(Ljava/lang/Object;II)I

    .line 8
    move-result v1

    .line 9
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 11
    if-ne v1, v2, :cond_5

    .line 13
    invoke-direct {p0, p2, p3, p1, v0}, Landroidx/compose/foundation/text/input/internal/w3;->a(IILjava/lang/Object;I)I

    .line 16
    move-result p1

    .line 17
    iget p2, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 19
    iget p3, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 21
    :goto_0
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 23
    if-ne p2, v0, :cond_3

    .line 25
    invoke-virtual {p0, p1, p3}, Landroidx/compose/foundation/text/input/internal/w3;->Z(II)V

    .line 28
    iget p2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 30
    if-ne p3, p2, :cond_1

    .line 32
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 38
    move-result p2

    .line 39
    invoke-virtual {p0, p3}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 42
    move-result v0

    .line 43
    if-gt p2, v0, :cond_2

    .line 45
    invoke-virtual {p0, p3, p1}, Landroidx/compose/foundation/text/input/internal/w3;->W(II)V

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-virtual {p0, p3, p1}, Landroidx/compose/foundation/text/input/internal/w3;->a0(II)V

    .line 52
    :goto_1
    invoke-direct {p0, p3}, Landroidx/compose/foundation/text/input/internal/w3;->e0(I)V

    .line 55
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->O(I)V

    .line 58
    const/4 p1, 0x1

    .line 59
    return p1

    .line 60
    :cond_3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 63
    move-result p3

    .line 64
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 67
    move-result v0

    .line 68
    if-gt p3, v0, :cond_4

    .line 70
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 73
    move-result p3

    .line 74
    goto :goto_2

    .line 75
    :cond_4
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 78
    move-result p3

    .line 79
    :goto_2
    move v3, p3

    .line 80
    move p3, p2

    .line 81
    move p2, v3

    .line 82
    goto :goto_0

    .line 83
    :cond_5
    return v0
.end method

.method public hashCode()I
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    move v2, v0

    .line 4
    :goto_0
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 6
    iget v3, v3, Landroidx/collection/z0;->b:I

    .line 8
    if-ge v1, v3, :cond_2

    .line 10
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 13
    move-result v3

    .line 14
    const/4 v4, 0x2

    .line 15
    if-eq v3, v4, :cond_1

    .line 17
    mul-int/lit8 v2, v2, 0x1f

    .line 19
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 22
    move-result v3

    .line 23
    add-int/2addr v3, v2

    .line 24
    mul-int/lit8 v3, v3, 0x1f

    .line 26
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 29
    move-result v2

    .line 30
    add-int/2addr v2, v3

    .line 31
    mul-int/lit8 v2, v2, 0x1f

    .line 33
    invoke-direct {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->w(I)Ljava/lang/Object;

    .line 36
    move-result-object v3

    .line 37
    if-eqz v3, :cond_0

    .line 39
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 42
    move-result v3

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    move v3, v0

    .line 45
    :goto_1
    add-int/2addr v2, v3

    .line 46
    :cond_1
    add-int/lit8 v1, v1, 0x4

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    return v2
.end method

.method public final k()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 3
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 7
    const/4 v1, 0x4

    .line 8
    iget v2, v0, Landroidx/collection/z0;->b:I

    .line 10
    invoke-virtual {v0, v1, v2}, Landroidx/collection/f2;->t0(II)V

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->a:Ljava/util/List;

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    move-result v2

    .line 20
    invoke-interface {v0, v1, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 27
    const/4 v0, 0x0

    .line 28
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->c:I

    .line 30
    return-void
.end method

.method public final l()Landroidx/compose/foundation/text/input/internal/w3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/text/input/internal/w3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->h()V

    .line 4
    new-instance v0, Landroidx/compose/foundation/text/input/internal/w3;

    .line 6
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/w3;-><init>(Landroidx/compose/foundation/text/input/internal/w3;)V

    .line 9
    return-object v0
.end method

.method public final o(Lkotlin/jvm/functions/Function3;)V
    .locals 4
    .param p1    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-TT;-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x4

    .line 9
    :goto_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 11
    iget v1, v1, Landroidx/collection/z0;->b:I

    .line 13
    if-ge v0, v1, :cond_2

    .line 15
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->u(I)I

    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x2

    .line 20
    if-eq v1, v2, :cond_1

    .line 22
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 25
    move-result v1

    .line 26
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 29
    move-result v2

    .line 30
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/w3;->w(I)Ljava/lang/Object;

    .line 33
    move-result-object v3

    .line 34
    if-eqz v3, :cond_1

    .line 36
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    move-result-object v1

    .line 40
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    move-result-object v2

    .line 44
    invoke-interface {p1, v3, v1, v2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    :cond_1
    add-int/lit8 v0, v0, 0x4

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-void
.end method

.method public final p(IILkotlin/jvm/functions/Function3;)V
    .locals 8
    .param p3    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lkotlin/jvm/functions/Function3<",
            "-TT;-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/w3;->E()Landroidx/collection/y1;

    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 7
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 9
    const/4 v3, 0x0

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    goto/16 :goto_5

    .line 14
    :cond_0
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 17
    move-result v1

    .line 18
    if-lt v1, p1, :cond_d

    .line 20
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 22
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 25
    move-result v1

    .line 26
    if-le v1, p2, :cond_1

    .line 28
    goto/16 :goto_5

    .line 30
    :cond_1
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/w3;->d:I

    .line 32
    :goto_0
    move v2, v3

    .line 33
    :goto_1
    iget v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 35
    if-ne v1, v4, :cond_2

    .line 37
    goto/16 :goto_5

    .line 39
    :cond_2
    const/4 v4, 0x1

    .line 40
    if-eqz v2, :cond_a

    .line 42
    const/4 v5, 0x2

    .line 43
    if-eq v2, v4, :cond_6

    .line 45
    if-eq v2, v5, :cond_3

    .line 47
    goto :goto_1

    .line 48
    :cond_3
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 51
    move-result v6

    .line 52
    iget v7, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 54
    if-ne v6, v7, :cond_4

    .line 56
    goto :goto_2

    .line 57
    :cond_4
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 60
    move-result v2

    .line 61
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 64
    move-result v2

    .line 65
    if-ne v1, v2, :cond_5

    .line 67
    move v2, v4

    .line 68
    goto :goto_2

    .line 69
    :cond_5
    move v2, v5

    .line 70
    :goto_2
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->A(I)I

    .line 73
    move-result v1

    .line 74
    goto :goto_1

    .line 75
    :cond_6
    invoke-virtual {p0, v1, p1, p2}, Landroidx/compose/foundation/text/input/internal/w3;->L(III)Z

    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_7

    .line 81
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 84
    :cond_7
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 87
    move-result v2

    .line 88
    iget v4, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 90
    if-ne v2, v4, :cond_8

    .line 92
    goto :goto_3

    .line 93
    :cond_8
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 96
    move-result v2

    .line 97
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 100
    move-result v2

    .line 101
    if-lt v2, p1, :cond_9

    .line 103
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 106
    move-result v2

    .line 107
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->z(I)I

    .line 110
    move-result v2

    .line 111
    if-gt v2, p2, :cond_9

    .line 113
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->B(I)I

    .line 116
    move-result v1

    .line 117
    goto :goto_0

    .line 118
    :cond_9
    :goto_3
    move v2, v5

    .line 119
    goto :goto_1

    .line 120
    :cond_a
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 123
    move-result v2

    .line 124
    iget v5, p0, Landroidx/compose/foundation/text/input/internal/w3;->e:I

    .line 126
    if-ne v2, v5, :cond_b

    .line 128
    goto :goto_4

    .line 129
    :cond_b
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 132
    move-result v2

    .line 133
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->y(I)I

    .line 136
    move-result v2

    .line 137
    if-lt v2, p1, :cond_c

    .line 139
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/input/internal/w3;->x(I)I

    .line 142
    move-result v1

    .line 143
    goto :goto_0

    .line 144
    :cond_c
    :goto_4
    move v2, v4

    .line 145
    goto :goto_1

    .line 146
    :cond_d
    :goto_5
    invoke-virtual {v0}, Landroidx/collection/y1;->x0()V

    .line 149
    iget-object p1, v0, Landroidx/collection/m0;->a:[I

    .line 151
    iget p2, v0, Landroidx/collection/m0;->b:I

    .line 153
    move v1, v3

    .line 154
    :goto_6
    if-ge v1, p2, :cond_f

    .line 156
    aget v2, p1, v1

    .line 158
    invoke-direct {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->w(I)Ljava/lang/Object;

    .line 161
    move-result-object v4

    .line 162
    if-eqz v4, :cond_e

    .line 164
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->D(I)I

    .line 167
    move-result v5

    .line 168
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    move-result-object v5

    .line 172
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/input/internal/w3;->v(I)I

    .line 175
    move-result v2

    .line 176
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    move-result-object v2

    .line 180
    invoke-interface {p3, v4, v5, v2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    :cond_e
    add-int/lit8 v1, v1, 0x1

    .line 185
    goto :goto_6

    .line 186
    :cond_f
    iput v3, v0, Landroidx/collection/m0;->b:I

    .line 188
    return-void
.end method

.method public final u(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 6
    move-result-wide v0

    .line 7
    const/16 p1, 0x20

    .line 9
    shr-long/2addr v0, p1

    .line 10
    long-to-int p1, v0

    .line 11
    return p1
.end method

.method public final v(I)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x2

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v0

    .line 9
    const-wide v2, 0xffffffffL

    .line 14
    and-long/2addr v0, v2

    .line 15
    long-to-int p1, v0

    .line 16
    return p1
.end method

.method public final x(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v0

    .line 9
    const/16 p1, 0x20

    .line 11
    shr-long/2addr v0, p1

    .line 12
    long-to-int p1, v0

    .line 13
    return p1
.end method

.method public final y(I)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x3

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v0

    .line 9
    const-wide v2, 0xffffffffL

    .line 14
    and-long/2addr v0, v2

    .line 15
    long-to-int p1, v0

    .line 16
    return p1
.end method

.method public final z(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w3;->b:Landroidx/collection/f2;

    .line 3
    add-int/lit8 p1, p1, 0x3

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/z0;->w(I)J

    .line 8
    move-result-wide v0

    .line 9
    const/16 p1, 0x20

    .line 11
    shr-long/2addr v0, p1

    .line 12
    long-to-int p1, v0

    .line 13
    return p1
.end method
