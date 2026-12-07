.class public final Landroidx/compose/ui/graphics/m1;
.super Ljava/lang/Object;
.source "Bezier.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/m1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBezier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1001:1\n151#1:1002\n469#1:1003\n470#1:1014\n469#1:1015\n470#1:1026\n469#1:1027\n470#1:1038\n469#1:1039\n470#1:1050\n469#1:1051\n470#1:1062\n451#1:1063\n451#1:1064\n451#1:1065\n469#1:1066\n470#1:1077\n469#1:1078\n470#1:1089\n469#1:1090\n470#1:1101\n469#1:1112\n470#1:1123\n469#1:1124\n470#1:1135\n469#1:1136\n470#1:1147\n469#1:1148\n470#1:1159\n469#1:1160\n470#1:1171\n469#1:1172\n470#1:1183\n270#1:1184\n270#1:1185\n975#1:1186\n975#1:1187\n989#1:1188\n989#1:1189\n270#1:1190\n469#1:1201\n470#1:1212\n453#1:1213\n453#1:1216\n65#2,10:1004\n65#2,10:1016\n65#2,10:1028\n65#2,10:1040\n65#2,10:1052\n65#2,10:1067\n65#2,10:1079\n65#2,10:1091\n83#2,10:1102\n65#2,10:1113\n65#2,10:1125\n65#2,10:1137\n65#2,10:1149\n65#2,10:1161\n65#2,10:1173\n65#2,10:1191\n65#2,10:1202\n46#2:1214\n56#2:1215\n65#2,10:1217\n*S KotlinDebug\n*F\n+ 1 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n*L\n131#1:1002\n131#1:1003\n131#1:1014\n151#1:1015\n151#1:1026\n171#1:1027\n171#1:1038\n174#1:1039\n174#1:1050\n176#1:1051\n176#1:1062\n205#1:1063\n207#1:1064\n209#1:1065\n212#1:1066\n212#1:1077\n217#1:1078\n217#1:1089\n220#1:1090\n220#1:1101\n241#1:1112\n241#1:1123\n244#1:1124\n244#1:1135\n247#1:1136\n247#1:1147\n251#1:1148\n251#1:1159\n254#1:1160\n254#1:1171\n261#1:1172\n261#1:1183\n344#1:1184\n359#1:1185\n378#1:1186\n379#1:1187\n403#1:1188\n404#1:1189\n436#1:1190\n480#1:1201\n480#1:1212\n615#1:1213\n796#1:1216\n131#1:1004,10\n151#1:1016,10\n171#1:1028,10\n174#1:1040,10\n176#1:1052,10\n212#1:1067,10\n217#1:1079,10\n220#1:1091,10\n237#1:1102,10\n241#1:1113,10\n244#1:1125,10\n247#1:1137,10\n251#1:1149,10\n254#1:1161,10\n261#1:1173,10\n469#1:1191,10\n480#1:1202,10\n780#1:1214\n783#1:1215\n836#1:1217,10\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0017\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0006\n\u0002\u0008\u001c\n\u0002\u0010\u0002\n\u0002\u0008%\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0005\u001a\'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\t\u0010\n\u001a/\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a7\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\'\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\n\u001a\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0005\u001a \u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u0002H\u0082\u0008\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\'\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\n\u001a/\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u000f\u001a2\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001cH\u0082\u0008\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a9\u0010 \u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008 \u0010!\u001a/\u0010$\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008$\u0010%\u001a)\u0010\'\u001a\u00020&2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001cH\u0007\u00a2\u0006\u0004\u0008\'\u0010(\u001a)\u0010)\u001a\u00020&2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001cH\u0000\u00a2\u0006\u0004\u0008)\u0010(\u001aA\u0010,\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001cH\u0007\u00a2\u0006\u0004\u0008,\u0010-\u001a\u001c\u00100\u001a\u00020\"*\u00020.2\u0006\u0010/\u001a\u00020.H\u0080\u0008\u00a2\u0006\u0004\u00080\u00101\u001a\u001c\u00102\u001a\u00020\"*\u00020\u00022\u0006\u0010/\u001a\u00020\u0002H\u0080\u0008\u00a2\u0006\u0004\u00082\u00103\u001a\u0018\u0010/\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0082\u0008\u00a2\u0006\u0004\u0008/\u00104\u001a\'\u00105\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u00085\u00106\u001a\'\u00108\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u00088\u00109\u001a\'\u0010=\u001a\u00020\"2\u0006\u0010:\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008=\u0010>\u001a7\u0010A\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u001aH\u0000\u00a2\u0006\u0004\u0008A\u0010B\u001a7\u0010D\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008D\u0010E\u001a\u001f\u0010H\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008H\u0010I\u001a\'\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008L\u0010M\u001a\u001f\u0010N\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008N\u0010\u0017\u001a7\u0010P\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u001aH\u0000\u00a2\u0006\u0004\u0008P\u0010B\u001a/\u0010Q\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008Q\u0010R\u001a\'\u0010U\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008U\u0010V\u001a\u001f\u0010\u0003\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010W\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u0003\u0010I\u001a7\u0010Z\u001a\u00020K2\u0006\u0010J\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008Z\u0010[\u001aO\u0010a\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u00022\u0006\u0010]\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u00022\u0006\u0010_\u001a\u00020\u00022\u0006\u0010`\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008a\u0010b\"\u0014\u0010e\u001a\u00020.8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008c\u0010d\"\u0014\u0010f\u001a\u00020.8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008/\u0010d\"\u0014\u0010h\u001a\u00020\u00028\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00080\u0010g\"\u0019\u0010j\u001a\u00020\u0002*\u00020\u00008\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010i\"\u0018\u0010k\u001a\u00020\u0002*\u00020\u00008BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010i\"\u0019\u0010m\u001a\u00020\u0002*\u00020\u00008\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008l\u0010i\"\u0018\u0010o\u001a\u00020\u0002*\u00020\u00008BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010i\u00a8\u0006p"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/o4;",
        "segment",
        "",
        "t",
        "r",
        "(Landroidx/compose/ui/graphics/o4;F)F",
        "s",
        "p0y",
        "p1y",
        "p",
        "(FFF)F",
        "p0",
        "p1",
        "p2",
        "q",
        "(FFFF)F",
        "p3",
        "o",
        "(FFFFF)F",
        "n",
        "fraction",
        "y",
        "w",
        "(FF)F",
        "x",
        "v",
        "",
        "roots",
        "",
        "index",
        "z",
        "(FF[FI)I",
        "B",
        "(FFF[FI)I",
        "",
        "horizontal",
        "u",
        "(Landroidx/compose/ui/graphics/o4;Z[FI)I",
        "Landroidx/collection/t;",
        "g",
        "(Landroidx/compose/ui/graphics/o4;[FI)J",
        "i",
        "p2y",
        "p3y",
        "e",
        "(FFFF[FI)J",
        "",
        "b",
        "c",
        "(DD)Z",
        "d",
        "(FF)Z",
        "(F)F",
        "Q",
        "(F[FI)I",
        "points",
        "I",
        "([FFF)I",
        "y0",
        "y1",
        "y2",
        "H",
        "(FFF)Z",
        "tmpQuadratics",
        "tmpRoots",
        "M",
        "([FFF[F[F)I",
        "offset",
        "K",
        "([FIFF[F)I",
        "quadratic",
        "dst",
        "L",
        "([F[F)I",
        "src",
        "",
        "O",
        "([F[FF)V",
        "P",
        "tmpCubics",
        "m",
        "J",
        "([FIFF)I",
        "cubic",
        "tmpRoot",
        "l",
        "([F[F[F)I",
        "dstRoots",
        "srcOffset",
        "dstOffset",
        "N",
        "([FI[FIF)V",
        "x0",
        "x1",
        "x2",
        "x3",
        "y3",
        "k",
        "(FFFFFFFF)F",
        "a",
        "D",
        "Tau",
        "Epsilon",
        "F",
        "FloatEpsilon",
        "(Landroidx/compose/ui/graphics/o4;)F",
        "startX",
        "endX",
        "G",
        "startY",
        "E",
        "endY",
        "ui-graphics"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBezier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1001:1\n151#1:1002\n469#1:1003\n470#1:1014\n469#1:1015\n470#1:1026\n469#1:1027\n470#1:1038\n469#1:1039\n470#1:1050\n469#1:1051\n470#1:1062\n451#1:1063\n451#1:1064\n451#1:1065\n469#1:1066\n470#1:1077\n469#1:1078\n470#1:1089\n469#1:1090\n470#1:1101\n469#1:1112\n470#1:1123\n469#1:1124\n470#1:1135\n469#1:1136\n470#1:1147\n469#1:1148\n470#1:1159\n469#1:1160\n470#1:1171\n469#1:1172\n470#1:1183\n270#1:1184\n270#1:1185\n975#1:1186\n975#1:1187\n989#1:1188\n989#1:1189\n270#1:1190\n469#1:1201\n470#1:1212\n453#1:1213\n453#1:1216\n65#2,10:1004\n65#2,10:1016\n65#2,10:1028\n65#2,10:1040\n65#2,10:1052\n65#2,10:1067\n65#2,10:1079\n65#2,10:1091\n83#2,10:1102\n65#2,10:1113\n65#2,10:1125\n65#2,10:1137\n65#2,10:1149\n65#2,10:1161\n65#2,10:1173\n65#2,10:1191\n65#2,10:1202\n46#2:1214\n56#2:1215\n65#2,10:1217\n*S KotlinDebug\n*F\n+ 1 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n*L\n131#1:1002\n131#1:1003\n131#1:1014\n151#1:1015\n151#1:1026\n171#1:1027\n171#1:1038\n174#1:1039\n174#1:1050\n176#1:1051\n176#1:1062\n205#1:1063\n207#1:1064\n209#1:1065\n212#1:1066\n212#1:1077\n217#1:1078\n217#1:1089\n220#1:1090\n220#1:1101\n241#1:1112\n241#1:1123\n244#1:1124\n244#1:1135\n247#1:1136\n247#1:1147\n251#1:1148\n251#1:1159\n254#1:1160\n254#1:1171\n261#1:1172\n261#1:1183\n344#1:1184\n359#1:1185\n378#1:1186\n379#1:1187\n403#1:1188\n404#1:1189\n436#1:1190\n480#1:1201\n480#1:1212\n615#1:1213\n796#1:1216\n131#1:1004,10\n151#1:1016,10\n171#1:1028,10\n174#1:1040,10\n176#1:1052,10\n212#1:1067,10\n217#1:1079,10\n220#1:1091,10\n237#1:1102,10\n241#1:1113,10\n244#1:1125,10\n247#1:1137,10\n251#1:1149,10\n254#1:1161,10\n261#1:1173,10\n469#1:1191,10\n480#1:1202,10\n780#1:1214\n783#1:1215\n836#1:1217,10\n*E\n"
    }
.end annotation


# static fields
.field private static final a:D = 6.283185307179586

.field private static final b:D = 1.0E-7

.field private static final c:F = 1.05E-6f


# direct methods
.method static synthetic A(FF[FIILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x8

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    neg-float p4, p0

    .line 7
    sub-float/2addr p1, p0

    .line 8
    div-float/2addr p4, p1

    .line 9
    invoke-static {p4, p2, p3}, Landroidx/compose/ui/graphics/m1;->Q(F[FI)I

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private static final B(FFF[FI)I
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    move/from16 v1, p0

    .line 5
    move/from16 v2, p4

    .line 7
    float-to-double v3, v1

    .line 8
    move/from16 v1, p1

    .line 10
    float-to-double v5, v1

    .line 11
    move/from16 v1, p2

    .line 13
    float-to-double v7, v1

    .line 14
    const-wide/high16 v9, 0x4000000000000000L    # 2.0

    .line 16
    mul-double v11, v5, v9

    .line 18
    sub-double v13, v3, v11

    .line 20
    add-double/2addr v13, v7

    .line 21
    const-wide/16 v15, 0x0

    .line 23
    cmpg-double v1, v13, v15

    .line 25
    if-nez v1, :cond_1

    .line 27
    cmpg-double v1, v5, v7

    .line 29
    if-nez v1, :cond_0

    .line 31
    const/4 v0, 0x0

    .line 32
    return v0

    .line 33
    :cond_0
    sub-double v3, v11, v7

    .line 35
    mul-double/2addr v7, v9

    .line 36
    sub-double/2addr v11, v7

    .line 37
    div-double/2addr v3, v11

    .line 38
    double-to-float v1, v3

    .line 39
    invoke-static {v1, v0, v2}, Landroidx/compose/ui/graphics/m1;->Q(F[FI)I

    .line 42
    move-result v0

    .line 43
    return v0

    .line 44
    :cond_1
    mul-double v9, v5, v5

    .line 46
    mul-double/2addr v7, v3

    .line 47
    sub-double/2addr v9, v7

    .line 48
    invoke-static {v9, v10}, Ljava/lang/Math;->sqrt(D)D

    .line 51
    move-result-wide v7

    .line 52
    neg-double v7, v7

    .line 53
    neg-double v3, v3

    .line 54
    add-double/2addr v3, v5

    .line 55
    add-double v5, v7, v3

    .line 57
    neg-double v5, v5

    .line 58
    div-double/2addr v5, v13

    .line 59
    double-to-float v1, v5

    .line 60
    invoke-static {v1, v0, v2}, Landroidx/compose/ui/graphics/m1;->Q(F[FI)I

    .line 63
    move-result v1

    .line 64
    sub-double/2addr v7, v3

    .line 65
    div-double/2addr v7, v13

    .line 66
    double-to-float v3, v7

    .line 67
    add-int v4, v2, v1

    .line 69
    invoke-static {v3, v0, v4}, Landroidx/compose/ui/graphics/m1;->Q(F[FI)I

    .line 72
    move-result v3

    .line 73
    add-int/2addr v1, v3

    .line 74
    const/4 v3, 0x1

    .line 75
    if-le v1, v3, :cond_3

    .line 77
    aget v3, v0, v2

    .line 79
    add-int/lit8 v4, v2, 0x1

    .line 81
    aget v5, v0, v4

    .line 83
    cmpl-float v6, v3, v5

    .line 85
    if-lez v6, :cond_2

    .line 87
    aput v5, v0, v2

    .line 89
    aput v3, v0, v4

    .line 91
    return v1

    .line 92
    :cond_2
    cmpg-float v0, v3, v5

    .line 94
    if-nez v0, :cond_3

    .line 96
    add-int/lit8 v1, v1, -0x1

    .line 98
    :cond_3
    return v1
.end method

.method static synthetic C(FFF[FIILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x10

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/m1;->B(FFF[FI)I

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static final D(Landroidx/compose/ui/graphics/o4;)F
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->b()Landroidx/compose/ui/graphics/o4$a;

    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/m1$a;->a:[I

    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result p0

    .line 15
    aget p0, v1, p0

    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p0, v1, :cond_2

    .line 20
    const/4 v1, 0x3

    .line 21
    const/4 v2, 0x4

    .line 22
    if-eq p0, v1, :cond_0

    .line 24
    if-eq p0, v2, :cond_1

    .line 26
    const/4 v1, 0x5

    .line 27
    if-eq p0, v1, :cond_0

    .line 29
    const/4 v1, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v1, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x6

    .line 34
    :cond_2
    :goto_0
    aget p0, v0, v1

    .line 36
    return p0
.end method

.method private static final E(Landroidx/compose/ui/graphics/o4;)F
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->b()Landroidx/compose/ui/graphics/o4$a;

    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/m1$a;->a:[I

    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result p0

    .line 15
    aget p0, v1, p0

    .line 17
    const/4 v1, 0x2

    .line 18
    const/4 v2, 0x3

    .line 19
    if-eq p0, v1, :cond_2

    .line 21
    const/4 v1, 0x5

    .line 22
    if-eq p0, v2, :cond_0

    .line 24
    const/4 v2, 0x4

    .line 25
    if-eq p0, v2, :cond_1

    .line 27
    if-eq p0, v1, :cond_0

    .line 29
    const/4 v2, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v2, v1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v2, 0x7

    .line 34
    :cond_2
    :goto_0
    aget p0, v0, v2

    .line 36
    return p0
.end method

.method private static final F(Landroidx/compose/ui/graphics/o4;)F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    aget p0, p0, v0

    .line 8
    return p0
.end method

.method private static final G(Landroidx/compose/ui/graphics/o4;)F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    aget p0, p0, v0

    .line 8
    return p0
.end method

.method private static final H(FFF)Z
    .locals 0

    .prologue
    .line 1
    sub-float/2addr p0, p1

    .line 2
    invoke-static {p0}, Ljava/lang/Math;->signum(F)F

    .line 5
    move-result p0

    .line 6
    sub-float/2addr p1, p2

    .line 7
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 10
    move-result p1

    .line 11
    add-float/2addr p1, p0

    .line 12
    const/4 p0, 0x0

    .line 13
    cmpg-float p0, p1, p0

    .line 15
    const/4 p1, 0x1

    .line 16
    if-nez p0, :cond_0

    .line 18
    move p0, p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    :goto_0
    xor-int/2addr p0, p1

    .line 22
    return p0
.end method

.method public static final I([FFF)I
    .locals 7
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x4

    .line 3
    const/4 v2, 0x0

    .line 4
    if-ge v0, v1, :cond_0

    .line 6
    return v2

    .line 7
    :cond_0
    aget v0, p0, v2

    .line 9
    const/4 v1, 0x1

    .line 10
    aget v3, p0, v1

    .line 12
    const/4 v4, 0x2

    .line 13
    aget v4, p0, v4

    .line 15
    const/4 v5, 0x3

    .line 16
    aget p0, p0, v5

    .line 18
    sub-float v5, p0, v3

    .line 20
    cmpl-float v6, v3, p0

    .line 22
    if-lez v6, :cond_1

    .line 24
    const/4 v1, -0x1

    .line 25
    move v6, v1

    .line 26
    move v1, v3

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v6, v1

    .line 29
    move v1, p0

    .line 30
    move p0, v3

    .line 31
    :goto_0
    cmpg-float p0, p2, p0

    .line 33
    if-ltz p0, :cond_5

    .line 35
    cmpl-float p0, p2, v1

    .line 37
    if-ltz p0, :cond_2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    sub-float/2addr v4, v0

    .line 41
    sub-float/2addr p2, v3

    .line 42
    mul-float/2addr p2, v4

    .line 43
    sub-float/2addr p1, v0

    .line 44
    mul-float/2addr p1, v5

    .line 45
    sub-float/2addr p2, p1

    .line 46
    const/4 p0, 0x0

    .line 47
    cmpg-float p0, p2, p0

    .line 49
    if-nez p0, :cond_3

    .line 51
    return v2

    .line 52
    :cond_3
    invoke-static {p2}, Ljava/lang/Math;->signum(F)F

    .line 55
    move-result p0

    .line 56
    float-to-int p0, p0

    .line 57
    if-ne p0, v6, :cond_4

    .line 59
    return v2

    .line 60
    :cond_4
    return v6

    .line 61
    :cond_5
    :goto_1
    return v2
.end method

.method private static final J([FIFF)I
    .locals 10

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 3
    aget v1, p0, v0

    .line 5
    add-int/lit8 v2, p1, 0x7

    .line 7
    aget v3, p0, v2

    .line 9
    cmpl-float v4, v1, v3

    .line 11
    if-lez v4, :cond_0

    .line 13
    const/4 v4, -0x1

    .line 14
    move v9, v3

    .line 15
    move v3, v1

    .line 16
    move v1, v9

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v4, 0x1

    .line 19
    :goto_0
    cmpg-float v1, p3, v1

    .line 21
    const/4 v5, 0x0

    .line 22
    if-ltz v1, :cond_7

    .line 24
    cmpl-float v1, p3, v3

    .line 26
    if-ltz v1, :cond_1

    .line 28
    goto :goto_3

    .line 29
    :cond_1
    aget v1, p0, p1

    .line 31
    add-int/lit8 v3, p1, 0x2

    .line 33
    aget v3, p0, v3

    .line 35
    add-int/lit8 v6, p1, 0x4

    .line 37
    aget v6, p0, v6

    .line 39
    add-int/lit8 v7, p1, 0x6

    .line 41
    aget v7, p0, v7

    .line 43
    invoke-static {v6, v7}, Ljava/lang/Math;->min(FF)F

    .line 46
    move-result v8

    .line 47
    invoke-static {v3, v8}, Ljava/lang/Math;->min(FF)F

    .line 50
    move-result v8

    .line 51
    invoke-static {v1, v8}, Ljava/lang/Math;->min(FF)F

    .line 54
    move-result v8

    .line 55
    cmpg-float v8, p2, v8

    .line 57
    if-gez v8, :cond_2

    .line 59
    return v5

    .line 60
    :cond_2
    invoke-static {v6, v7}, Ljava/lang/Math;->max(FF)F

    .line 63
    move-result v8

    .line 64
    invoke-static {v3, v8}, Ljava/lang/Math;->max(FF)F

    .line 67
    move-result v8

    .line 68
    invoke-static {v1, v8}, Ljava/lang/Math;->max(FF)F

    .line 71
    move-result v8

    .line 72
    cmpl-float v8, p2, v8

    .line 74
    if-lez v8, :cond_3

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    aget v0, p0, v0

    .line 79
    add-int/lit8 v8, p1, 0x3

    .line 81
    aget v8, p0, v8

    .line 83
    add-int/lit8 p1, p1, 0x5

    .line 85
    aget p1, p0, p1

    .line 87
    aget p0, p0, v2

    .line 89
    sub-float/2addr v0, p3

    .line 90
    sub-float/2addr v8, p3

    .line 91
    sub-float/2addr p1, p3

    .line 92
    sub-float v2, p0, p3

    .line 94
    invoke-static {v0, v8, p1, v2}, Landroidx/compose/ui/graphics/m1;->v(FFFF)F

    .line 97
    move-result p1

    .line 98
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_4

    .line 104
    return v5

    .line 105
    :cond_4
    invoke-static {v1, v3, v6, v7, p1}, Landroidx/compose/ui/graphics/m1;->o(FFFFF)F

    .line 108
    move-result p1

    .line 109
    sub-float v0, p1, p2

    .line 111
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 114
    move-result v0

    .line 115
    const v1, 0x358cedba    # 1.05E-6f

    .line 118
    cmpg-float v0, v0, v1

    .line 120
    if-gez v0, :cond_6

    .line 122
    cmpg-float v0, p2, v7

    .line 124
    if-nez v0, :cond_5

    .line 126
    cmpg-float p0, p3, p0

    .line 128
    if-nez p0, :cond_5

    .line 130
    goto :goto_1

    .line 131
    :cond_5
    return v5

    .line 132
    :cond_6
    :goto_1
    cmpg-float p0, p1, p2

    .line 134
    if-gez p0, :cond_7

    .line 136
    :goto_2
    return v4

    .line 137
    :cond_7
    :goto_3
    return v5
.end method

.method private static final K([FIFF[F)I
    .locals 13

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 3
    aget v0, p0, v0

    .line 5
    add-int/lit8 v1, p1, 0x5

    .line 7
    aget v1, p0, v1

    .line 9
    cmpl-float v2, v0, v1

    .line 11
    if-lez v2, :cond_0

    .line 13
    const/4 v2, -0x1

    .line 14
    move v4, v0

    .line 15
    move v3, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x1

    .line 18
    move v3, v0

    .line 19
    move v4, v1

    .line 20
    :goto_0
    cmpg-float v3, p3, v3

    .line 22
    const/4 v5, 0x0

    .line 23
    if-ltz v3, :cond_5

    .line 25
    cmpl-float v3, p3, v4

    .line 27
    if-ltz v3, :cond_1

    .line 29
    goto :goto_3

    .line 30
    :cond_1
    add-int/lit8 p1, p1, 0x3

    .line 32
    aget p1, p0, p1

    .line 34
    const/high16 v3, 0x40000000    # 2.0f

    .line 36
    mul-float v4, p1, v3

    .line 38
    sub-float v4, v0, v4

    .line 40
    add-float v6, v4, v1

    .line 42
    sub-float/2addr p1, v0

    .line 43
    mul-float v7, p1, v3

    .line 45
    sub-float v8, v0, p3

    .line 47
    const/16 v11, 0x10

    .line 49
    const/4 v12, 0x0

    .line 50
    const/4 v10, 0x0

    .line 51
    move-object/from16 v9, p4

    .line 53
    invoke-static/range {v6 .. v12}, Landroidx/compose/ui/graphics/m1;->C(FFF[FIILjava/lang/Object;)I

    .line 56
    move-result p1

    .line 57
    const/4 v0, 0x4

    .line 58
    const/4 v3, 0x2

    .line 59
    if-nez p1, :cond_2

    .line 61
    rsub-int/lit8 p1, v2, 0x1

    .line 63
    mul-int/2addr p1, v3

    .line 64
    aget p1, p0, p1

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    aget p1, p0, v5

    .line 69
    aget v3, p0, v3

    .line 71
    aget v4, p0, v0

    .line 73
    aget v6, p4, v5

    .line 75
    invoke-static {p1, v3, v4, v6}, Landroidx/compose/ui/graphics/m1;->q(FFFF)F

    .line 78
    move-result p1

    .line 79
    :goto_1
    sub-float v3, p1, p2

    .line 81
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 84
    move-result v3

    .line 85
    const v4, 0x358cedba    # 1.05E-6f

    .line 88
    cmpg-float v3, v3, v4

    .line 90
    if-gez v3, :cond_4

    .line 92
    aget p0, p0, v0

    .line 94
    cmpg-float p0, p2, p0

    .line 96
    if-nez p0, :cond_3

    .line 98
    cmpg-float p0, p3, v1

    .line 100
    if-nez p0, :cond_3

    .line 102
    goto :goto_2

    .line 103
    :cond_3
    return v5

    .line 104
    :cond_4
    :goto_2
    cmpg-float p0, p1, p2

    .line 106
    if-gez p0, :cond_5

    .line 108
    return v2

    .line 109
    :cond_5
    :goto_3
    return v5
.end method

.method private static final L([F[F)I
    .locals 10

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x6

    .line 4
    if-ge v0, v2, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    array-length v0, p1

    .line 8
    if-ge v0, v2, :cond_1

    .line 10
    return v1

    .line 11
    :cond_1
    const/4 v0, 0x1

    .line 12
    aget v3, p0, v0

    .line 14
    const/4 v4, 0x3

    .line 15
    aget v5, p0, v4

    .line 17
    const/4 v6, 0x5

    .line 18
    aget v6, p0, v6

    .line 20
    invoke-static {v3, v5, v6}, Landroidx/compose/ui/graphics/m1;->H(FFF)Z

    .line 23
    move-result v7

    .line 24
    if-nez v7, :cond_4

    .line 26
    sub-float v7, v3, v5

    .line 28
    sub-float v8, v7, v5

    .line 30
    add-float/2addr v8, v6

    .line 31
    invoke-static {v7, v8}, Landroidx/compose/ui/graphics/m1;->P(FF)F

    .line 34
    move-result v8

    .line 35
    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    .line 38
    move-result v9

    .line 39
    if-nez v9, :cond_2

    .line 41
    invoke-static {p0, p1, v8}, Landroidx/compose/ui/graphics/m1;->O([F[FF)V

    .line 44
    return v0

    .line 45
    :cond_2
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 48
    move-result v0

    .line 49
    sub-float/2addr v5, v6

    .line 50
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 53
    move-result v5

    .line 54
    cmpg-float v0, v0, v5

    .line 56
    if-gez v0, :cond_3

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    move v3, v6

    .line 60
    :goto_0
    move v5, v3

    .line 61
    :cond_4
    invoke-static {p0, p1, v1, v1, v2}, Lkotlin/collections/ArraysKt;->y0([F[FIII)[F

    .line 64
    aput v5, p1, v4

    .line 66
    return v1
.end method

.method public static final M([FFF[F[F)I
    .locals 3
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    aget v0, p0, v0

    .line 4
    const/4 v1, 0x3

    .line 5
    aget v1, p0, v1

    .line 7
    const/4 v2, 0x5

    .line 8
    aget v2, p0, v2

    .line 10
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/graphics/m1;->H(FFF)Z

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-static {p0, v1, p1, p2, p4}, Landroidx/compose/ui/graphics/m1;->K([FIFF[F)I

    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    invoke-static {p0, p3}, Landroidx/compose/ui/graphics/m1;->L([F[F)I

    .line 25
    move-result p0

    .line 26
    invoke-static {p3, v1, p1, p2, p4}, Landroidx/compose/ui/graphics/m1;->K([FIFF[F)I

    .line 29
    move-result v0

    .line 30
    if-lez p0, :cond_1

    .line 32
    const/4 p0, 0x4

    .line 33
    invoke-static {p3, p0, p1, p2, p4}, Landroidx/compose/ui/graphics/m1;->K([FIFF[F)I

    .line 36
    move-result p0

    .line 37
    add-int/2addr v0, p0

    .line 38
    :cond_1
    return v0
.end method

.method private static final N([FI[FIF)V
    .locals 7

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    add-int/lit8 v1, p1, 0x8

    .line 4
    if-ge v0, v1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    array-length v0, p2

    .line 8
    add-int/lit8 v1, p3, 0xe

    .line 10
    if-ge v0, v1, :cond_1

    .line 12
    :goto_0
    return-void

    .line 13
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 15
    cmpl-float v0, p4, v0

    .line 17
    if-ltz v0, :cond_2

    .line 19
    const/16 p4, 0x8

    .line 21
    invoke-static {p0, p2, p3, p1, p4}, Lkotlin/collections/ArraysKt;->y0([F[FIII)[F

    .line 24
    add-int/lit8 p4, p1, 0x6

    .line 26
    aget p4, p0, p4

    .line 28
    add-int/lit8 p1, p1, 0x7

    .line 30
    aget p0, p0, p1

    .line 32
    add-int/lit8 p1, p3, 0x8

    .line 34
    aput p4, p2, p1

    .line 36
    add-int/lit8 p1, p3, 0x9

    .line 38
    aput p0, p2, p1

    .line 40
    add-int/lit8 p1, p3, 0xa

    .line 42
    aput p4, p2, p1

    .line 44
    add-int/lit8 p1, p3, 0xb

    .line 46
    aput p0, p2, p1

    .line 48
    add-int/lit8 p1, p3, 0xc

    .line 50
    aput p4, p2, p1

    .line 52
    add-int/lit8 p3, p3, 0xd

    .line 54
    aput p0, p2, p3

    .line 56
    return-void

    .line 57
    :cond_2
    aget v0, p0, p1

    .line 59
    add-int/lit8 v1, p1, 0x1

    .line 61
    aget v1, p0, v1

    .line 63
    aput v0, p2, p3

    .line 65
    add-int/lit8 v2, p3, 0x1

    .line 67
    aput v1, p2, v2

    .line 69
    add-int/lit8 v2, p1, 0x2

    .line 71
    aget v2, p0, v2

    .line 73
    add-int/lit8 v3, p1, 0x3

    .line 75
    aget v3, p0, v3

    .line 77
    invoke-static {v0, v2, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 80
    move-result v0

    .line 81
    invoke-static {v1, v3, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 84
    move-result v1

    .line 85
    add-int/lit8 v4, p3, 0x2

    .line 87
    aput v0, p2, v4

    .line 89
    add-int/lit8 v4, p3, 0x3

    .line 91
    aput v1, p2, v4

    .line 93
    add-int/lit8 v4, p1, 0x4

    .line 95
    aget v4, p0, v4

    .line 97
    add-int/lit8 v5, p1, 0x5

    .line 99
    aget v5, p0, v5

    .line 101
    invoke-static {v2, v4, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 104
    move-result v2

    .line 105
    invoke-static {v3, v5, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 108
    move-result v3

    .line 109
    invoke-static {v0, v2, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 112
    move-result v0

    .line 113
    invoke-static {v1, v3, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 116
    move-result v1

    .line 117
    add-int/lit8 v6, p3, 0x4

    .line 119
    aput v0, p2, v6

    .line 121
    add-int/lit8 v6, p3, 0x5

    .line 123
    aput v1, p2, v6

    .line 125
    add-int/lit8 v6, p1, 0x6

    .line 127
    aget v6, p0, v6

    .line 129
    add-int/lit8 p1, p1, 0x7

    .line 131
    aget p0, p0, p1

    .line 133
    invoke-static {v4, v6, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 136
    move-result p1

    .line 137
    invoke-static {v5, p0, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 140
    move-result v4

    .line 141
    invoke-static {v2, p1, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 144
    move-result v2

    .line 145
    invoke-static {v3, v4, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 148
    move-result v3

    .line 149
    invoke-static {v0, v2, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 152
    move-result v0

    .line 153
    invoke-static {v1, v3, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 156
    move-result p4

    .line 157
    add-int/lit8 v1, p3, 0x6

    .line 159
    aput v0, p2, v1

    .line 161
    add-int/lit8 v0, p3, 0x7

    .line 163
    aput p4, p2, v0

    .line 165
    add-int/lit8 p4, p3, 0x8

    .line 167
    aput v2, p2, p4

    .line 169
    add-int/lit8 p4, p3, 0x9

    .line 171
    aput v3, p2, p4

    .line 173
    add-int/lit8 p4, p3, 0xa

    .line 175
    aput p1, p2, p4

    .line 177
    add-int/lit8 p1, p3, 0xb

    .line 179
    aput v4, p2, p1

    .line 181
    add-int/lit8 p1, p3, 0xc

    .line 183
    aput v6, p2, p1

    .line 185
    add-int/lit8 p3, p3, 0xd

    .line 187
    aput p0, p2, p3

    .line 189
    return-void
.end method

.method private static final O([F[FF)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    array-length v3, v0

    .line 8
    const/4 v4, 0x6

    .line 9
    if-ge v3, v4, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    array-length v3, v1

    .line 13
    const/16 v5, 0xa

    .line 15
    if-ge v3, v5, :cond_1

    .line 17
    :goto_0
    return-void

    .line 18
    :cond_1
    const/4 v3, 0x0

    .line 19
    aget v5, v0, v3

    .line 21
    const/4 v6, 0x1

    .line 22
    aget v7, v0, v6

    .line 24
    const/4 v8, 0x2

    .line 25
    aget v9, v0, v8

    .line 27
    const/4 v10, 0x3

    .line 28
    aget v11, v0, v10

    .line 30
    const/4 v12, 0x4

    .line 31
    aget v13, v0, v12

    .line 33
    const/4 v14, 0x5

    .line 34
    aget v0, v0, v14

    .line 36
    invoke-static {v5, v9, v2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 39
    move-result v15

    .line 40
    move/from16 v16, v3

    .line 42
    invoke-static {v7, v11, v2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 45
    move-result v3

    .line 46
    aput v5, v1, v16

    .line 48
    aput v7, v1, v6

    .line 50
    aput v15, v1, v8

    .line 52
    aput v3, v1, v10

    .line 54
    invoke-static {v9, v13, v2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 57
    move-result v5

    .line 58
    invoke-static {v11, v0, v2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 61
    move-result v6

    .line 62
    invoke-static {v15, v5, v2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 65
    move-result v7

    .line 66
    invoke-static {v3, v6, v2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 69
    move-result v2

    .line 70
    aput v7, v1, v12

    .line 72
    aput v2, v1, v14

    .line 74
    aput v5, v1, v4

    .line 76
    const/4 v2, 0x7

    .line 77
    aput v6, v1, v2

    .line 79
    const/16 v2, 0x8

    .line 81
    aput v13, v1, v2

    .line 83
    const/16 v2, 0x9

    .line 85
    aput v0, v1, v2

    .line 87
    return-void
.end method

.method private static final P(FF)F
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p0, v0

    .line 4
    if-gez v1, :cond_0

    .line 6
    neg-float p0, p0

    .line 7
    neg-float p1, p1

    .line 8
    :cond_0
    cmpg-float v1, p1, v0

    .line 10
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 12
    if-nez v1, :cond_1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    cmpg-float v1, p0, v0

    .line 17
    if-nez v1, :cond_2

    .line 19
    goto :goto_0

    .line 20
    :cond_2
    cmpl-float v1, p0, p1

    .line 22
    if-ltz v1, :cond_3

    .line 24
    :goto_0
    return v2

    .line 25
    :cond_3
    div-float/2addr p0, p1

    .line 26
    cmpg-float p1, p0, v0

    .line 28
    if-nez p1, :cond_4

    .line 30
    return v2

    .line 31
    :cond_4
    return p0
.end method

.method private static final Q(F[FI)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p0, v0

    .line 4
    if-gez v1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v0, p0

    .line 8
    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 10
    cmpl-float v2, v0, v1

    .line 12
    if-lez v2, :cond_1

    .line 14
    move v0, v1

    .line 15
    :cond_1
    sub-float p0, v0, p0

    .line 17
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 20
    move-result p0

    .line 21
    const v1, 0x358cedba    # 1.05E-6f

    .line 24
    cmpl-float p0, p0, v1

    .line 26
    if-lez p0, :cond_2

    .line 28
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 30
    :cond_2
    aput v0, p1, p2

    .line 32
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 35
    move-result p0

    .line 36
    xor-int/lit8 p0, p0, 0x1

    .line 38
    return p0
.end method

.method public static final synthetic a(F[FI)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/m1;->Q(F[FI)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final b(F)F
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p0, v0

    .line 4
    if-gez v1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v0, p0

    .line 8
    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 10
    cmpl-float v2, v0, v1

    .line 12
    if-lez v2, :cond_1

    .line 14
    move v0, v1

    .line 15
    :cond_1
    sub-float p0, v0, p0

    .line 17
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 20
    move-result p0

    .line 21
    const v1, 0x358cedba    # 1.05E-6f

    .line 24
    cmpl-float p0, p0, v1

    .line 26
    if-lez p0, :cond_2

    .line 28
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 30
    return p0

    .line 31
    :cond_2
    return v0
.end method

.method public static final c(DD)Z
    .locals 0

    .prologue
    .line 1
    sub-double/2addr p0, p2

    .line 2
    invoke-static {p0, p1}, Ljava/lang/Math;->abs(D)D

    .line 5
    move-result-wide p0

    .line 6
    const-wide p2, 0x3e7ad7f29abcaf48L    # 1.0E-7

    .line 11
    cmpg-double p0, p0, p2

    .line 13
    if-gez p0, :cond_0

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public static final d(FF)Z
    .locals 0

    .prologue
    .line 1
    sub-float/2addr p0, p1

    .line 2
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 5
    move-result p0

    .line 6
    const p1, 0x358cedba    # 1.05E-6f

    .line 9
    cmpg-float p0, p0, p1

    .line 11
    if-gez p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static final e(FFFF[FI)J
    .locals 5
    .param p4    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    sub-float v0, p1, p0

    .line 3
    const/high16 v1, 0x40400000    # 3.0f

    .line 5
    mul-float/2addr v0, v1

    .line 6
    sub-float v2, p2, p1

    .line 8
    mul-float/2addr v2, v1

    .line 9
    sub-float v3, p3, p2

    .line 11
    mul-float/2addr v3, v1

    .line 12
    invoke-static {v0, v2, v3, p4, p5}, Landroidx/compose/ui/graphics/m1;->B(FFF[FI)I

    .line 15
    move-result v1

    .line 16
    sub-float v0, v2, v0

    .line 18
    const/high16 v4, 0x40000000    # 2.0f

    .line 20
    mul-float/2addr v0, v4

    .line 21
    sub-float/2addr v3, v2

    .line 22
    mul-float/2addr v3, v4

    .line 23
    add-int/2addr p5, v1

    .line 24
    neg-float v2, v0

    .line 25
    sub-float/2addr v3, v0

    .line 26
    div-float/2addr v2, v3

    .line 27
    invoke-static {v2, p4, p5}, Landroidx/compose/ui/graphics/m1;->Q(F[FI)I

    .line 30
    move-result p5

    .line 31
    add-int/2addr v1, p5

    .line 32
    invoke-static {p0, p3}, Ljava/lang/Math;->min(FF)F

    .line 35
    move-result p5

    .line 36
    invoke-static {p0, p3}, Ljava/lang/Math;->max(FF)F

    .line 39
    move-result v0

    .line 40
    const/4 v2, 0x0

    .line 41
    :goto_0
    if-ge v2, v1, :cond_0

    .line 43
    aget v3, p4, v2

    .line 45
    invoke-static {p0, p1, p2, p3, v3}, Landroidx/compose/ui/graphics/m1;->o(FFFFF)F

    .line 48
    move-result v3

    .line 49
    invoke-static {p5, v3}, Ljava/lang/Math;->min(FF)F

    .line 52
    move-result p5

    .line 53
    invoke-static {v0, v3}, Ljava/lang/Math;->max(FF)F

    .line 56
    move-result v0

    .line 57
    add-int/lit8 v2, v2, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-static {p5, v0}, Landroidx/collection/t;->d(FF)J

    .line 63
    move-result-wide p0

    .line 64
    return-wide p0
.end method

.method public static synthetic f(FFFF[FIILjava/lang/Object;)J
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p6, p6, 0x20

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/4 p5, 0x0

    .line 6
    :cond_0
    move v0, p0

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move v5, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/graphics/m1;->e(FFFF[FI)J

    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final g(Landroidx/compose/ui/graphics/o4;[FI)J
    .locals 4
    .param p0    # Landroidx/compose/ui/graphics/o4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0, p1, p2}, Landroidx/compose/ui/graphics/m1;->u(Landroidx/compose/ui/graphics/o4;Z[FI)I

    .line 5
    move-result p2

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    aget v0, v0, v1

    .line 13
    invoke-static {p0}, Landroidx/compose/ui/graphics/m1;->D(Landroidx/compose/ui/graphics/o4;)F

    .line 16
    move-result v2

    .line 17
    invoke-static {v0, v2}, Ljava/lang/Math;->min(FF)F

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 24
    move-result-object v2

    .line 25
    aget v2, v2, v1

    .line 27
    invoke-static {p0}, Landroidx/compose/ui/graphics/m1;->D(Landroidx/compose/ui/graphics/o4;)F

    .line 30
    move-result v3

    .line 31
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 34
    move-result v2

    .line 35
    :goto_0
    if-ge v1, p2, :cond_0

    .line 37
    aget v3, p1, v1

    .line 39
    invoke-static {p0, v3}, Landroidx/compose/ui/graphics/m1;->r(Landroidx/compose/ui/graphics/o4;F)F

    .line 42
    move-result v3

    .line 43
    invoke-static {v0, v3}, Ljava/lang/Math;->min(FF)F

    .line 46
    move-result v0

    .line 47
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 50
    move-result v2

    .line 51
    add-int/lit8 v1, v1, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-static {v0, v2}, Landroidx/collection/t;->d(FF)J

    .line 57
    move-result-wide p0

    .line 58
    return-wide p0
.end method

.method public static synthetic h(Landroidx/compose/ui/graphics/o4;[FIILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/m1;->g(Landroidx/compose/ui/graphics/o4;[FI)J

    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method public static final i(Landroidx/compose/ui/graphics/o4;[FI)J
    .locals 4
    .param p0    # Landroidx/compose/ui/graphics/o4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, p1, p2}, Landroidx/compose/ui/graphics/m1;->u(Landroidx/compose/ui/graphics/o4;Z[FI)I

    .line 5
    move-result p2

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x1

    .line 11
    aget v1, v1, v2

    .line 13
    invoke-static {p0}, Landroidx/compose/ui/graphics/m1;->E(Landroidx/compose/ui/graphics/o4;)F

    .line 16
    move-result v3

    .line 17
    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    .line 20
    move-result v1

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 24
    move-result-object v3

    .line 25
    aget v2, v3, v2

    .line 27
    invoke-static {p0}, Landroidx/compose/ui/graphics/m1;->E(Landroidx/compose/ui/graphics/o4;)F

    .line 30
    move-result v3

    .line 31
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 34
    move-result v2

    .line 35
    :goto_0
    if-ge v0, p2, :cond_0

    .line 37
    aget v3, p1, v0

    .line 39
    invoke-static {p0, v3}, Landroidx/compose/ui/graphics/m1;->s(Landroidx/compose/ui/graphics/o4;F)F

    .line 42
    move-result v3

    .line 43
    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    .line 46
    move-result v1

    .line 47
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 50
    move-result v2

    .line 51
    add-int/lit8 v0, v0, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-static {v1, v2}, Landroidx/collection/t;->d(FF)J

    .line 57
    move-result-wide p0

    .line 58
    return-wide p0
.end method

.method public static synthetic j(Landroidx/compose/ui/graphics/o4;[FIILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/m1;->i(Landroidx/compose/ui/graphics/o4;[FI)J

    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method public static final k(FFFFFFFF)F
    .locals 3

    .prologue
    .line 1
    sub-float v0, p7, p1

    .line 3
    add-float v1, p2, p4

    .line 5
    mul-float/2addr v1, v0

    .line 6
    sub-float v0, p6, p0

    .line 8
    add-float v2, p3, p5

    .line 10
    mul-float/2addr v2, v0

    .line 11
    sub-float/2addr v1, v2

    .line 12
    invoke-static {p0, p4, p3, v1}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 15
    move-result p3

    .line 16
    sub-float v0, p1, p5

    .line 18
    mul-float/2addr v0, p2

    .line 19
    sub-float/2addr p3, v0

    .line 20
    const/high16 p2, 0x40400000    # 3.0f

    .line 22
    div-float/2addr p0, p2

    .line 23
    add-float/2addr p0, p4

    .line 24
    mul-float/2addr p0, p7

    .line 25
    add-float/2addr p0, p3

    .line 26
    div-float/2addr p1, p2

    .line 27
    add-float/2addr p1, p5

    .line 28
    mul-float/2addr p1, p6

    .line 29
    sub-float/2addr p0, p1

    .line 30
    mul-float/2addr p0, p2

    .line 31
    const/high16 p1, 0x41a00000    # 20.0f

    .line 33
    div-float/2addr p0, p1

    .line 34
    return p0
.end method

.method private static final l([F[F[F)I
    .locals 7

    .prologue
    .line 1
    invoke-static {p0, p2}, Landroidx/compose/ui/graphics/m1;->t([F[F)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 8
    array-length p2, p1

    .line 9
    const/16 v2, 0x8

    .line 11
    if-ge p2, v2, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    invoke-static {p0, p1, v1, v1, v2}, Lkotlin/collections/ArraysKt;->y0([F[FIII)[F

    .line 17
    return v0

    .line 18
    :cond_1
    const/4 v2, 0x0

    .line 19
    move v3, v1

    .line 20
    move v4, v2

    .line 21
    :goto_0
    if-ge v1, v0, :cond_4

    .line 23
    aget v5, p2, v1

    .line 25
    sub-float/2addr v5, v4

    .line 26
    const/high16 v6, 0x3f800000    # 1.0f

    .line 28
    sub-float v4, v6, v4

    .line 30
    div-float/2addr v5, v4

    .line 31
    cmpg-float v4, v5, v2

    .line 33
    if-gez v4, :cond_2

    .line 35
    move v5, v2

    .line 36
    :cond_2
    cmpl-float v4, v5, v6

    .line 38
    if-lez v4, :cond_3

    .line 40
    move v4, v6

    .line 41
    goto :goto_1

    .line 42
    :cond_3
    move v4, v5

    .line 43
    :goto_1
    invoke-static {p0, v3, p1, v3, v4}, Landroidx/compose/ui/graphics/m1;->N([FI[FIF)V

    .line 46
    add-int/lit8 v3, v3, 0x6

    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 50
    move-object p0, p1

    .line 51
    goto :goto_0

    .line 52
    :cond_4
    return v0
.end method

.method public static final m([FFF[F[F)I
    .locals 2
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0, p3, p4}, Landroidx/compose/ui/graphics/m1;->l([F[F[F)I

    .line 4
    move-result p0

    .line 5
    const/4 p4, 0x0

    .line 6
    if-ltz p0, :cond_0

    .line 8
    move v0, p4

    .line 9
    :goto_0
    mul-int/lit8 v1, v0, 0x6

    .line 11
    invoke-static {p3, v1, p1, p2}, Landroidx/compose/ui/graphics/m1;->J([FIFF)I

    .line 14
    move-result v1

    .line 15
    add-int/2addr p4, v1

    .line 16
    if-eq v0, p0, :cond_0

    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return p4
.end method

.method public static final n(FFF)F
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x3eaaaaab

    .line 4
    sub-float v1, p0, p1

    .line 6
    add-float/2addr v1, v0

    .line 7
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    mul-float/2addr v0, p0

    .line 10
    sub-float/2addr p1, v0

    .line 11
    mul-float/2addr v1, p2

    .line 12
    add-float/2addr v1, p1

    .line 13
    mul-float/2addr v1, p2

    .line 14
    add-float/2addr v1, p0

    .line 15
    const/high16 p0, 0x40400000    # 3.0f

    .line 17
    mul-float/2addr v1, p0

    .line 18
    mul-float/2addr v1, p2

    .line 19
    return v1
.end method

.method private static final o(FFFFF)F
    .locals 2

    .prologue
    .line 1
    sub-float v0, p1, p2

    .line 3
    const/high16 v1, 0x40400000    # 3.0f

    .line 5
    mul-float/2addr v0, v1

    .line 6
    add-float/2addr v0, p3

    .line 7
    sub-float/2addr v0, p0

    .line 8
    const/high16 p3, 0x40000000    # 2.0f

    .line 10
    mul-float/2addr p3, p1

    .line 11
    sub-float/2addr p2, p3

    .line 12
    add-float/2addr p2, p0

    .line 13
    mul-float/2addr p2, v1

    .line 14
    sub-float/2addr p1, p0

    .line 15
    mul-float/2addr p1, v1

    .line 16
    mul-float/2addr v0, p4

    .line 17
    add-float/2addr v0, p2

    .line 18
    mul-float/2addr v0, p4

    .line 19
    add-float/2addr v0, p1

    .line 20
    mul-float/2addr v0, p4

    .line 21
    add-float/2addr v0, p0

    .line 22
    return v0
.end method

.method private static final p(FFF)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p0, p2, p0}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final q(FFFF)F
    .locals 2

    .prologue
    .line 1
    sub-float v0, p1, p0

    .line 3
    const/high16 v1, 0x40000000    # 2.0f

    .line 5
    mul-float/2addr v0, v1

    .line 6
    mul-float/2addr p1, v1

    .line 7
    sub-float/2addr p2, p1

    .line 8
    add-float/2addr p2, p0

    .line 9
    mul-float/2addr p2, p3

    .line 10
    add-float/2addr p2, v0

    .line 11
    mul-float/2addr p2, p3

    .line 12
    add-float/2addr p2, p0

    .line 13
    return p2
.end method

.method private static final r(Landroidx/compose/ui/graphics/o4;F)F
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->b()Landroidx/compose/ui/graphics/o4$a;

    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/m1$a;->a:[I

    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result p0

    .line 15
    aget p0, v1, p0

    .line 17
    const/4 v1, 0x1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eq p0, v1, :cond_3

    .line 21
    const/4 v1, 0x2

    .line 22
    if-eq p0, v1, :cond_2

    .line 24
    const/4 v3, 0x3

    .line 25
    const/4 v4, 0x4

    .line 26
    if-eq p0, v3, :cond_1

    .line 28
    if-eq p0, v4, :cond_0

    .line 30
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 32
    return p0

    .line 33
    :cond_0
    aget p0, v0, v2

    .line 35
    aget v1, v0, v1

    .line 37
    aget v2, v0, v4

    .line 39
    const/4 v3, 0x6

    .line 40
    aget v0, v0, v3

    .line 42
    invoke-static {p0, v1, v2, v0, p1}, Landroidx/compose/ui/graphics/m1;->o(FFFFF)F

    .line 45
    move-result p0

    .line 46
    return p0

    .line 47
    :cond_1
    aget p0, v0, v2

    .line 49
    aget v1, v0, v1

    .line 51
    aget v0, v0, v4

    .line 53
    invoke-static {p0, v1, v0, p1}, Landroidx/compose/ui/graphics/m1;->q(FFFF)F

    .line 56
    move-result p0

    .line 57
    return p0

    .line 58
    :cond_2
    aget p0, v0, v2

    .line 60
    aget v0, v0, v1

    .line 62
    invoke-static {p0, v0, p1}, Landroidx/compose/ui/graphics/m1;->p(FFF)F

    .line 65
    move-result p0

    .line 66
    return p0

    .line 67
    :cond_3
    aget p0, v0, v2

    .line 69
    return p0
.end method

.method public static final s(Landroidx/compose/ui/graphics/o4;F)F
    .locals 5
    .param p0    # Landroidx/compose/ui/graphics/o4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->b()Landroidx/compose/ui/graphics/o4$a;

    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/m1$a;->a:[I

    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result p0

    .line 15
    aget p0, v1, p0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq p0, v1, :cond_3

    .line 20
    const/4 v2, 0x2

    .line 21
    const/4 v3, 0x3

    .line 22
    if-eq p0, v2, :cond_2

    .line 24
    const/4 v2, 0x5

    .line 25
    if-eq p0, v3, :cond_1

    .line 27
    const/4 v4, 0x4

    .line 28
    if-eq p0, v4, :cond_0

    .line 30
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 32
    return p0

    .line 33
    :cond_0
    aget p0, v0, v1

    .line 35
    aget v1, v0, v3

    .line 37
    aget v2, v0, v2

    .line 39
    const/4 v3, 0x7

    .line 40
    aget v0, v0, v3

    .line 42
    invoke-static {p0, v1, v2, v0, p1}, Landroidx/compose/ui/graphics/m1;->o(FFFFF)F

    .line 45
    move-result p0

    .line 46
    return p0

    .line 47
    :cond_1
    aget p0, v0, v1

    .line 49
    aget v1, v0, v3

    .line 51
    aget v0, v0, v2

    .line 53
    invoke-static {p0, v1, v0, p1}, Landroidx/compose/ui/graphics/m1;->q(FFFF)F

    .line 56
    move-result p0

    .line 57
    return p0

    .line 58
    :cond_2
    aget p0, v0, v1

    .line 60
    aget v0, v0, v3

    .line 62
    invoke-static {p0, v0, p1}, Landroidx/compose/ui/graphics/m1;->p(FFF)F

    .line 65
    move-result p0

    .line 66
    return p0

    .line 67
    :cond_3
    aget p0, v0, v1

    .line 69
    return p0
.end method

.method private static final t([F[F)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    aget v0, p0, v0

    .line 4
    const/4 v1, 0x3

    .line 5
    aget v1, p0, v1

    .line 7
    const/4 v2, 0x5

    .line 8
    aget v2, p0, v2

    .line 10
    const/4 v3, 0x7

    .line 11
    aget p0, p0, v3

    .line 13
    sub-float/2addr p0, v0

    .line 14
    const/high16 v3, 0x40400000    # 3.0f

    .line 16
    invoke-static {v1, v2, v3, p0}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 19
    move-result p0

    .line 20
    sub-float v3, v0, v1

    .line 22
    sub-float/2addr v3, v1

    .line 23
    sub-float/2addr v3, v2

    .line 24
    const/high16 v2, 0x40000000    # 2.0f

    .line 26
    mul-float/2addr v3, v2

    .line 27
    sub-float/2addr v1, v0

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-static {p0, v3, v1, p1, v0}, Landroidx/compose/ui/graphics/m1;->B(FFF[FI)I

    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method private static final u(Landroidx/compose/ui/graphics/o4;Z[FI)I
    .locals 4

    .prologue
    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->b()Landroidx/compose/ui/graphics/o4$a;

    .line 10
    move-result-object p0

    .line 11
    sget-object v1, Landroidx/compose/ui/graphics/m1$a;->a:[I

    .line 13
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 16
    move-result p0

    .line 17
    aget p0, v1, p0

    .line 19
    const/4 v1, 0x3

    .line 20
    const/4 v2, 0x4

    .line 21
    if-eq p0, v1, :cond_1

    .line 23
    if-eq p0, v2, :cond_0

    .line 25
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :cond_0
    add-int/lit8 p0, p1, 0x2

    .line 29
    aget p0, v0, p0

    .line 31
    aget v1, v0, p1

    .line 33
    sub-float v1, p0, v1

    .line 35
    const/high16 v2, 0x40400000    # 3.0f

    .line 37
    mul-float/2addr v1, v2

    .line 38
    add-int/lit8 v3, p1, 0x4

    .line 40
    aget v3, v0, v3

    .line 42
    sub-float p0, v3, p0

    .line 44
    mul-float/2addr p0, v2

    .line 45
    add-int/lit8 p1, p1, 0x6

    .line 47
    aget p1, v0, p1

    .line 49
    sub-float/2addr p1, v3

    .line 50
    mul-float/2addr p1, v2

    .line 51
    invoke-static {v1, p0, p1, p2, p3}, Landroidx/compose/ui/graphics/m1;->B(FFF[FI)I

    .line 54
    move-result v0

    .line 55
    sub-float v1, p0, v1

    .line 57
    const/high16 v2, 0x40000000    # 2.0f

    .line 59
    mul-float/2addr v1, v2

    .line 60
    sub-float/2addr p1, p0

    .line 61
    mul-float/2addr p1, v2

    .line 62
    add-int/2addr p3, v0

    .line 63
    neg-float p0, v1

    .line 64
    sub-float/2addr p1, v1

    .line 65
    div-float/2addr p0, p1

    .line 66
    invoke-static {p0, p2, p3}, Landroidx/compose/ui/graphics/m1;->Q(F[FI)I

    .line 69
    move-result p0

    .line 70
    add-int/2addr v0, p0

    .line 71
    return v0

    .line 72
    :cond_1
    const/4 p0, 0x2

    .line 73
    int-to-float p0, p0

    .line 74
    add-int/lit8 v1, p1, 0x2

    .line 76
    aget v1, v0, v1

    .line 78
    aget v3, v0, p1

    .line 80
    sub-float v3, v1, v3

    .line 82
    mul-float/2addr v3, p0

    .line 83
    add-int/2addr p1, v2

    .line 84
    aget p1, v0, p1

    .line 86
    sub-float/2addr p1, v1

    .line 87
    mul-float/2addr p1, p0

    .line 88
    neg-float p0, v3

    .line 89
    sub-float/2addr p1, v3

    .line 90
    div-float/2addr p0, p1

    .line 91
    invoke-static {p0, p2, p3}, Landroidx/compose/ui/graphics/m1;->Q(F[FI)I

    .line 94
    move-result p0

    .line 95
    return p0
.end method

.method public static final v(FFFF)F
    .locals 29
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    float-to-double v3, v0

    .line 8
    float-to-double v5, v1

    .line 9
    const-wide/high16 v7, 0x4000000000000000L    # 2.0

    .line 11
    mul-double/2addr v5, v7

    .line 12
    sub-double v5, v3, v5

    .line 14
    float-to-double v9, v2

    .line 15
    add-double/2addr v5, v9

    .line 16
    const-wide/high16 v9, 0x4008000000000000L    # 3.0

    .line 18
    mul-double/2addr v5, v9

    .line 19
    sub-float v11, v1, v0

    .line 21
    float-to-double v11, v11

    .line 22
    mul-double/2addr v11, v9

    .line 23
    neg-float v0, v0

    .line 24
    float-to-double v13, v0

    .line 25
    sub-float v0, v1, v2

    .line 27
    float-to-double v0, v0

    .line 28
    mul-double/2addr v0, v9

    .line 29
    add-double/2addr v0, v13

    .line 30
    move/from16 v2, p3

    .line 32
    float-to-double v13, v2

    .line 33
    add-double/2addr v0, v13

    .line 34
    const-wide/16 v13, 0x0

    .line 36
    sub-double v15, v0, v13

    .line 38
    invoke-static/range {v15 .. v16}, Ljava/lang/Math;->abs(D)D

    .line 41
    move-result-wide v15

    .line 42
    const-wide v17, 0x3e7ad7f29abcaf48L    # 1.0E-7

    .line 47
    cmpg-double v2, v15, v17

    .line 49
    const v15, 0x358cedba    # 1.05E-6f

    .line 52
    const/high16 v16, 0x3f800000    # 1.0f

    .line 54
    const/16 v19, 0x0

    .line 56
    const/high16 v20, 0x7fc00000    # Float.NaN

    .line 58
    if-gez v2, :cond_c

    .line 60
    sub-double v0, v5, v13

    .line 62
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 65
    move-result-wide v0

    .line 66
    cmpg-double v0, v0, v17

    .line 68
    if-gez v0, :cond_4

    .line 70
    sub-double v0, v11, v13

    .line 72
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 75
    move-result-wide v0

    .line 76
    cmpg-double v0, v0, v17

    .line 78
    if-gez v0, :cond_0

    .line 80
    return v20

    .line 81
    :cond_0
    neg-double v0, v3

    .line 82
    div-double/2addr v0, v11

    .line 83
    double-to-float v0, v0

    .line 84
    cmpg-float v1, v0, v19

    .line 86
    if-gez v1, :cond_1

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    move/from16 v19, v0

    .line 91
    :goto_0
    cmpl-float v1, v19, v16

    .line 93
    if-lez v1, :cond_2

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move/from16 v16, v19

    .line 98
    :goto_1
    sub-float v0, v16, v0

    .line 100
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 103
    move-result v0

    .line 104
    cmpl-float v0, v0, v15

    .line 106
    if-lez v0, :cond_3

    .line 108
    return v20

    .line 109
    :cond_3
    return v16

    .line 110
    :cond_4
    mul-double v0, v11, v11

    .line 112
    const-wide/high16 v9, 0x4010000000000000L    # 4.0

    .line 114
    mul-double/2addr v9, v5

    .line 115
    mul-double/2addr v9, v3

    .line 116
    sub-double/2addr v0, v9

    .line 117
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 120
    move-result-wide v0

    .line 121
    mul-double/2addr v5, v7

    .line 122
    sub-double v2, v0, v11

    .line 124
    div-double/2addr v2, v5

    .line 125
    double-to-float v2, v2

    .line 126
    cmpg-float v3, v2, v19

    .line 128
    if-gez v3, :cond_5

    .line 130
    move/from16 v3, v19

    .line 132
    goto :goto_2

    .line 133
    :cond_5
    move v3, v2

    .line 134
    :goto_2
    cmpl-float v4, v3, v16

    .line 136
    if-lez v4, :cond_6

    .line 138
    move/from16 v3, v16

    .line 140
    :cond_6
    sub-float v2, v3, v2

    .line 142
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 145
    move-result v2

    .line 146
    cmpl-float v2, v2, v15

    .line 148
    if-lez v2, :cond_7

    .line 150
    move/from16 v3, v20

    .line 152
    :cond_7
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 155
    move-result v2

    .line 156
    if-nez v2, :cond_8

    .line 158
    return v3

    .line 159
    :cond_8
    neg-double v2, v11

    .line 160
    sub-double/2addr v2, v0

    .line 161
    div-double/2addr v2, v5

    .line 162
    double-to-float v0, v2

    .line 163
    cmpg-float v1, v0, v19

    .line 165
    if-gez v1, :cond_9

    .line 167
    goto :goto_3

    .line 168
    :cond_9
    move/from16 v19, v0

    .line 170
    :goto_3
    cmpl-float v1, v19, v16

    .line 172
    if-lez v1, :cond_a

    .line 174
    goto :goto_4

    .line 175
    :cond_a
    move/from16 v16, v19

    .line 177
    :goto_4
    sub-float v0, v16, v0

    .line 179
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 182
    move-result v0

    .line 183
    cmpl-float v0, v0, v15

    .line 185
    if-lez v0, :cond_b

    .line 187
    return v20

    .line 188
    :cond_b
    return v16

    .line 189
    :cond_c
    div-double v21, v5, v0

    .line 191
    div-double/2addr v11, v0

    .line 192
    div-double/2addr v3, v0

    .line 193
    mul-double v25, v11, v9

    .line 195
    const-wide/high16 v27, 0x4022000000000000L    # 9.0

    .line 197
    move-wide/from16 v23, v21

    .line 199
    invoke-static/range {v21 .. v28}, Landroidx/compose/animation/core/o2;->a(DDDD)D

    .line 202
    move-result-wide v0

    .line 203
    mul-double v5, v21, v7

    .line 205
    mul-double v5, v5, v21

    .line 207
    mul-double v5, v5, v21

    .line 209
    mul-double v7, v21, v27

    .line 211
    mul-double/2addr v7, v11

    .line 212
    sub-double/2addr v5, v7

    .line 213
    const-wide/high16 v7, 0x403b000000000000L    # 27.0

    .line 215
    mul-double/2addr v3, v7

    .line 216
    add-double/2addr v3, v5

    .line 217
    const-wide/high16 v5, 0x404b000000000000L    # 54.0

    .line 219
    div-double/2addr v3, v5

    .line 220
    mul-double v5, v3, v3

    .line 222
    mul-double v7, v0, v0

    .line 224
    mul-double/2addr v7, v0

    .line 225
    add-double/2addr v5, v7

    .line 226
    div-double v0, v21, v9

    .line 228
    cmpg-double v2, v5, v13

    .line 230
    const/high16 v11, 0x40000000    # 2.0f

    .line 232
    if-gez v2, :cond_1a

    .line 234
    neg-double v5, v7

    .line 235
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 238
    move-result-wide v5

    .line 239
    neg-double v2, v3

    .line 240
    div-double/2addr v2, v5

    .line 241
    const-wide/high16 v7, -0x4010000000000000L    # -1.0

    .line 243
    cmpg-double v4, v2, v7

    .line 245
    if-gez v4, :cond_d

    .line 247
    move-wide v2, v7

    .line 248
    :cond_d
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 250
    cmpl-double v4, v2, v7

    .line 252
    if-lez v4, :cond_e

    .line 254
    move-wide v2, v7

    .line 255
    :cond_e
    invoke-static {v2, v3}, Ljava/lang/Math;->acos(D)D

    .line 258
    move-result-wide v2

    .line 259
    double-to-float v4, v5

    .line 260
    invoke-static {v4}, Landroidx/compose/ui/util/f;->a(F)F

    .line 263
    move-result v4

    .line 264
    mul-float/2addr v4, v11

    .line 265
    float-to-double v4, v4

    .line 266
    div-double v6, v2, v9

    .line 268
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 271
    move-result-wide v6

    .line 272
    mul-double/2addr v6, v4

    .line 273
    sub-double/2addr v6, v0

    .line 274
    double-to-float v6, v6

    .line 275
    cmpg-float v7, v6, v19

    .line 277
    if-gez v7, :cond_f

    .line 279
    move/from16 v7, v19

    .line 281
    goto :goto_5

    .line 282
    :cond_f
    move v7, v6

    .line 283
    :goto_5
    cmpl-float v8, v7, v16

    .line 285
    if-lez v8, :cond_10

    .line 287
    move/from16 v7, v16

    .line 289
    :cond_10
    sub-float v6, v7, v6

    .line 291
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 294
    move-result v6

    .line 295
    cmpl-float v6, v6, v15

    .line 297
    if-lez v6, :cond_11

    .line 299
    move/from16 v7, v20

    .line 301
    :cond_11
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 304
    move-result v6

    .line 305
    if-nez v6, :cond_12

    .line 307
    return v7

    .line 308
    :cond_12
    const-wide v6, 0x401921fb54442d18L    # 6.283185307179586

    .line 313
    add-double/2addr v6, v2

    .line 314
    div-double/2addr v6, v9

    .line 315
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 318
    move-result-wide v6

    .line 319
    mul-double/2addr v6, v4

    .line 320
    sub-double/2addr v6, v0

    .line 321
    double-to-float v6, v6

    .line 322
    cmpg-float v7, v6, v19

    .line 324
    if-gez v7, :cond_13

    .line 326
    move/from16 v7, v19

    .line 328
    goto :goto_6

    .line 329
    :cond_13
    move v7, v6

    .line 330
    :goto_6
    cmpl-float v8, v7, v16

    .line 332
    if-lez v8, :cond_14

    .line 334
    move/from16 v7, v16

    .line 336
    :cond_14
    sub-float v6, v7, v6

    .line 338
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 341
    move-result v6

    .line 342
    cmpl-float v6, v6, v15

    .line 344
    if-lez v6, :cond_15

    .line 346
    move/from16 v7, v20

    .line 348
    :cond_15
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 351
    move-result v6

    .line 352
    if-nez v6, :cond_16

    .line 354
    return v7

    .line 355
    :cond_16
    const-wide v6, 0x402921fb54442d18L    # 12.566370614359172

    .line 360
    add-double/2addr v2, v6

    .line 361
    div-double/2addr v2, v9

    .line 362
    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    .line 365
    move-result-wide v2

    .line 366
    mul-double/2addr v2, v4

    .line 367
    sub-double/2addr v2, v0

    .line 368
    double-to-float v0, v2

    .line 369
    cmpg-float v1, v0, v19

    .line 371
    if-gez v1, :cond_17

    .line 373
    goto :goto_7

    .line 374
    :cond_17
    move/from16 v19, v0

    .line 376
    :goto_7
    cmpl-float v1, v19, v16

    .line 378
    if-lez v1, :cond_18

    .line 380
    goto :goto_8

    .line 381
    :cond_18
    move/from16 v16, v19

    .line 383
    :goto_8
    sub-float v0, v16, v0

    .line 385
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 388
    move-result v0

    .line 389
    cmpl-float v0, v0, v15

    .line 391
    if-lez v0, :cond_19

    .line 393
    return v20

    .line 394
    :cond_19
    return v16

    .line 395
    :cond_1a
    if-nez v2, :cond_22

    .line 397
    double-to-float v2, v3

    .line 398
    invoke-static {v2}, Landroidx/compose/ui/util/f;->a(F)F

    .line 401
    move-result v2

    .line 402
    neg-float v2, v2

    .line 403
    mul-float/2addr v11, v2

    .line 404
    double-to-float v0, v0

    .line 405
    sub-float/2addr v11, v0

    .line 406
    cmpg-float v1, v11, v19

    .line 408
    if-gez v1, :cond_1b

    .line 410
    move/from16 v1, v19

    .line 412
    goto :goto_9

    .line 413
    :cond_1b
    move v1, v11

    .line 414
    :goto_9
    cmpl-float v3, v1, v16

    .line 416
    if-lez v3, :cond_1c

    .line 418
    move/from16 v1, v16

    .line 420
    :cond_1c
    sub-float v3, v1, v11

    .line 422
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 425
    move-result v3

    .line 426
    cmpl-float v3, v3, v15

    .line 428
    if-lez v3, :cond_1d

    .line 430
    move/from16 v1, v20

    .line 432
    :cond_1d
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 435
    move-result v3

    .line 436
    if-nez v3, :cond_1e

    .line 438
    return v1

    .line 439
    :cond_1e
    neg-float v1, v2

    .line 440
    sub-float/2addr v1, v0

    .line 441
    cmpg-float v0, v1, v19

    .line 443
    if-gez v0, :cond_1f

    .line 445
    goto :goto_a

    .line 446
    :cond_1f
    move/from16 v19, v1

    .line 448
    :goto_a
    cmpl-float v0, v19, v16

    .line 450
    if-lez v0, :cond_20

    .line 452
    goto :goto_b

    .line 453
    :cond_20
    move/from16 v16, v19

    .line 455
    :goto_b
    sub-float v0, v16, v1

    .line 457
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 460
    move-result v0

    .line 461
    cmpl-float v0, v0, v15

    .line 463
    if-lez v0, :cond_21

    .line 465
    return v20

    .line 466
    :cond_21
    return v16

    .line 467
    :cond_22
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 470
    move-result-wide v5

    .line 471
    neg-double v7, v3

    .line 472
    add-double/2addr v7, v5

    .line 473
    double-to-float v2, v7

    .line 474
    invoke-static {v2}, Landroidx/compose/ui/util/f;->a(F)F

    .line 477
    move-result v2

    .line 478
    add-double/2addr v3, v5

    .line 479
    double-to-float v3, v3

    .line 480
    invoke-static {v3}, Landroidx/compose/ui/util/f;->a(F)F

    .line 483
    move-result v3

    .line 484
    sub-float/2addr v2, v3

    .line 485
    float-to-double v2, v2

    .line 486
    sub-double/2addr v2, v0

    .line 487
    double-to-float v0, v2

    .line 488
    cmpg-float v1, v0, v19

    .line 490
    if-gez v1, :cond_23

    .line 492
    goto :goto_c

    .line 493
    :cond_23
    move/from16 v19, v0

    .line 495
    :goto_c
    cmpl-float v1, v19, v16

    .line 497
    if-lez v1, :cond_24

    .line 499
    goto :goto_d

    .line 500
    :cond_24
    move/from16 v16, v19

    .line 502
    :goto_d
    sub-float v0, v16, v0

    .line 504
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 507
    move-result v0

    .line 508
    cmpl-float v0, v0, v15

    .line 510
    if-lez v0, :cond_25

    .line 512
    return v20

    .line 513
    :cond_25
    return v16
.end method

.method private static final w(FF)F
    .locals 2

    .prologue
    .line 1
    neg-float v0, p0

    .line 2
    sub-float/2addr p1, p0

    .line 3
    div-float/2addr v0, p1

    .line 4
    const/4 p0, 0x0

    .line 5
    cmpg-float p1, v0, p0

    .line 7
    if-gez p1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p0, v0

    .line 11
    :goto_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 13
    cmpl-float v1, p0, p1

    .line 15
    if-lez v1, :cond_1

    .line 17
    move p0, p1

    .line 18
    :cond_1
    sub-float p1, p0, v0

    .line 20
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 23
    move-result p1

    .line 24
    const v0, 0x358cedba    # 1.05E-6f

    .line 27
    cmpl-float p1, p1, v0

    .line 29
    if-lez p1, :cond_2

    .line 31
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 33
    :cond_2
    return p0
.end method

.method private static final x(FFF)F
    .locals 17

    .prologue
    .line 1
    move/from16 v0, p0

    .line 3
    float-to-double v0, v0

    .line 4
    move/from16 v2, p1

    .line 6
    float-to-double v2, v2

    .line 7
    move/from16 v4, p2

    .line 9
    float-to-double v4, v4

    .line 10
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    .line 12
    mul-double v8, v2, v6

    .line 14
    sub-double v10, v0, v8

    .line 16
    add-double/2addr v10, v4

    .line 17
    const-wide/16 v12, 0x0

    .line 19
    cmpg-double v12, v10, v12

    .line 21
    const v13, 0x358cedba    # 1.05E-6f

    .line 24
    const/high16 v14, 0x3f800000    # 1.0f

    .line 26
    const/4 v15, 0x0

    .line 27
    const/high16 v16, 0x7fc00000    # Float.NaN

    .line 29
    if-nez v12, :cond_4

    .line 31
    cmpg-double v0, v2, v4

    .line 33
    if-nez v0, :cond_0

    .line 35
    return v16

    .line 36
    :cond_0
    sub-double v0, v8, v4

    .line 38
    mul-double/2addr v4, v6

    .line 39
    sub-double/2addr v8, v4

    .line 40
    div-double/2addr v0, v8

    .line 41
    double-to-float v0, v0

    .line 42
    cmpg-float v1, v0, v15

    .line 44
    if-gez v1, :cond_1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move v15, v0

    .line 48
    :goto_0
    cmpl-float v1, v15, v14

    .line 50
    if-lez v1, :cond_2

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move v14, v15

    .line 54
    :goto_1
    sub-float v0, v14, v0

    .line 56
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 59
    move-result v0

    .line 60
    cmpl-float v0, v0, v13

    .line 62
    if-lez v0, :cond_3

    .line 64
    return v16

    .line 65
    :cond_3
    return v14

    .line 66
    :cond_4
    mul-double v6, v2, v2

    .line 68
    mul-double/2addr v4, v0

    .line 69
    sub-double/2addr v6, v4

    .line 70
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 73
    move-result-wide v4

    .line 74
    neg-double v4, v4

    .line 75
    neg-double v0, v0

    .line 76
    add-double/2addr v0, v2

    .line 77
    add-double v2, v4, v0

    .line 79
    neg-double v2, v2

    .line 80
    div-double/2addr v2, v10

    .line 81
    double-to-float v2, v2

    .line 82
    cmpg-float v3, v2, v15

    .line 84
    if-gez v3, :cond_5

    .line 86
    move v3, v15

    .line 87
    goto :goto_2

    .line 88
    :cond_5
    move v3, v2

    .line 89
    :goto_2
    cmpl-float v6, v3, v14

    .line 91
    if-lez v6, :cond_6

    .line 93
    move v3, v14

    .line 94
    :cond_6
    sub-float v2, v3, v2

    .line 96
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 99
    move-result v2

    .line 100
    cmpl-float v2, v2, v13

    .line 102
    if-lez v2, :cond_7

    .line 104
    move/from16 v3, v16

    .line 106
    :cond_7
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 109
    move-result v2

    .line 110
    if-nez v2, :cond_8

    .line 112
    return v3

    .line 113
    :cond_8
    sub-double/2addr v4, v0

    .line 114
    div-double/2addr v4, v10

    .line 115
    double-to-float v0, v4

    .line 116
    cmpg-float v1, v0, v15

    .line 118
    if-gez v1, :cond_9

    .line 120
    goto :goto_3

    .line 121
    :cond_9
    move v15, v0

    .line 122
    :goto_3
    cmpl-float v1, v15, v14

    .line 124
    if-lez v1, :cond_a

    .line 126
    goto :goto_4

    .line 127
    :cond_a
    move v14, v15

    .line 128
    :goto_4
    sub-float v0, v14, v0

    .line 130
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 133
    move-result v0

    .line 134
    cmpl-float v0, v0, v13

    .line 136
    if-lez v0, :cond_b

    .line 138
    return v16

    .line 139
    :cond_b
    return v14
.end method

.method public static final y(Landroidx/compose/ui/graphics/o4;F)F
    .locals 5
    .param p0    # Landroidx/compose/ui/graphics/o4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->a()[F

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/o4;->b()Landroidx/compose/ui/graphics/o4$a;

    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/m1$a;->a:[I

    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result p0

    .line 15
    aget p0, v1, p0

    .line 17
    const/4 v1, 0x4

    .line 18
    const/4 v2, 0x2

    .line 19
    const/4 v3, 0x0

    .line 20
    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 22
    packed-switch p0, :pswitch_data_0

    .line 25
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 27
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 30
    throw p0

    .line 31
    :pswitch_0
    return v4

    .line 32
    :pswitch_1
    aget p0, v0, v3

    .line 34
    sub-float/2addr p0, p1

    .line 35
    aget v2, v0, v2

    .line 37
    sub-float/2addr v2, p1

    .line 38
    aget v1, v0, v1

    .line 40
    sub-float/2addr v1, p1

    .line 41
    const/4 v3, 0x6

    .line 42
    aget v0, v0, v3

    .line 44
    sub-float/2addr v0, p1

    .line 45
    invoke-static {p0, v2, v1, v0}, Landroidx/compose/ui/graphics/m1;->v(FFFF)F

    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :pswitch_2
    aget p0, v0, v3

    .line 52
    sub-float/2addr p0, p1

    .line 53
    aget v2, v0, v2

    .line 55
    sub-float/2addr v2, p1

    .line 56
    aget v0, v0, v1

    .line 58
    sub-float/2addr v0, p1

    .line 59
    invoke-static {p0, v2, v0}, Landroidx/compose/ui/graphics/m1;->x(FFF)F

    .line 62
    move-result p0

    .line 63
    return p0

    .line 64
    :pswitch_3
    aget p0, v0, v3

    .line 66
    sub-float/2addr p0, p1

    .line 67
    aget v0, v0, v2

    .line 69
    sub-float/2addr v0, p1

    .line 70
    neg-float p1, p0

    .line 71
    sub-float/2addr v0, p0

    .line 72
    div-float/2addr p1, v0

    .line 73
    const/4 p0, 0x0

    .line 74
    cmpg-float v0, p1, p0

    .line 76
    if-gez v0, :cond_0

    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move p0, p1

    .line 80
    :goto_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 82
    cmpl-float v1, p0, v0

    .line 84
    if-lez v1, :cond_1

    .line 86
    move p0, v0

    .line 87
    :cond_1
    sub-float p1, p0, p1

    .line 89
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 92
    move-result p1

    .line 93
    const v0, 0x358cedba    # 1.05E-6f

    .line 96
    cmpl-float p1, p1, v0

    .line 98
    if-lez p1, :cond_2

    .line 100
    return v4

    .line 101
    :cond_2
    return p0

    .line 102
    :pswitch_4
    return v4

    .line 22
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private static final z(FF[FI)I
    .locals 1

    .prologue
    .line 1
    neg-float v0, p0

    .line 2
    sub-float/2addr p1, p0

    .line 3
    div-float/2addr v0, p1

    .line 4
    invoke-static {v0, p2, p3}, Landroidx/compose/ui/graphics/m1;->Q(F[FI)I

    .line 7
    move-result p0

    .line 8
    return p0
.end method
