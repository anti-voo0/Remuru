.class public final Landroidx/compose/runtime/j0;
.super Ljava/lang/Object;
.source "Composer.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composition.kt\nandroidx/compose/runtime/CompositionImpl\n+ 4 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 5 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 8 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 9 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 10 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n1#1,1584:1\n1409#1,4:1586\n1395#1,4:1590\n1#2:1585\n1#2:1680\n1#2:1688\n1028#3,3:1594\n1031#3,10:1637\n1042#3,2:1674\n190#4:1597\n191#4,5:1613\n196#4,6:1657\n203#4:1673\n842#5:1598\n844#5:1612\n845#5,3:1663\n848#5:1672\n329#6,6:1599\n339#6,3:1606\n342#6,2:1610\n345#6,6:1666\n1399#7:1605\n1270#7:1609\n809#8,2:1618\n812#8:1636\n813#8,3:1647\n816#8:1656\n200#9,16:1620\n217#9,6:1650\n207#10,4:1676\n212#10,3:1681\n207#10,4:1684\n212#10,3:1689\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1414#1:1586,4\n1416#1:1590,4\n1514#1:1680\n1574#1:1688\n1503#1:1594,3\n1503#1:1637,10\n1503#1:1674,2\n1503#1:1597\n1503#1:1613,5\n1503#1:1657,6\n1503#1:1673\n1503#1:1598\n1503#1:1612\n1503#1:1663,3\n1503#1:1672\n1503#1:1599,6\n1503#1:1606,3\n1503#1:1610,2\n1503#1:1666,6\n1503#1:1605\n1503#1:1609\n1503#1:1618,2\n1503#1:1636\n1503#1:1647,3\n1503#1:1656\n1503#1:1620,16\n1503#1:1650,6\n1514#1:1676,4\n1514#1:1681,3\n1574#1:1684,4\n1574#1:1689,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0001\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0000\n\u0002\u0008(\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a5\u0010\u0007\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00028\u00000\u0004\u00a2\u0006\u0002\u0008\u0005H\u0087\u0008\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u001f\u0010\r\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\'\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u001f\u0010\u0016\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a/\u0010\u001a\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u0001H\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a\u001b\u0010#\u001a\u00020\u000c*\u00020 2\u0006\u0010\"\u001a\u00020!H\u0000\u00a2\u0006\u0004\u0008#\u0010$\u001a>\u0010)\u001a\u00020\u000c\"\u0004\u0008\u0000\u0010\u0016*\u00020 2\u0008\u0010&\u001a\u0004\u0018\u00010%2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u00000\'H\u0080\u0008\u00a2\u0006\u0004\u0008)\u0010*\u001a1\u0010-\u001a\u00020\u000c2\u0006\u0010+\u001a\u00020\u00022\u000c\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0004H\u0080\u0008\u0082\u0002\u0008\n\u0006\u0008\u0000\u001a\u0002\u0010\u0001\u00a2\u0006\u0004\u0008-\u0010.\u001a&\u0010/\u001a\u00020\u000c2\u0006\u0010+\u001a\u00020\u00022\u000c\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0004H\u0080\u0008\u00a2\u0006\u0004\u0008/\u0010.\u001a\u0018\u00100\u001a\u00020\u000c2\u0006\u0010+\u001a\u00020\u0002H\u0080\u0008\u00a2\u0006\u0004\u00080\u00101\u001a\u0018\u00102\u001a\u00020\u000c2\u0006\u0010+\u001a\u00020\u0002H\u0080\u0008\u00a2\u0006\u0004\u00082\u00101\u001a\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u00085\u00106\u001a\u0017\u00107\u001a\u00020\u000c2\u0006\u00103\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u00087\u00108\u001a5\u0010A\u001a\u00020@2\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020 2\u000c\u0010?\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010>H\u0000\u00a2\u0006\u0004\u0008A\u0010B\"\u001e\u0010G\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008D\u0010E\u0012\u0004\u0008F\u0010\u001d\"\"\u0010O\u001a\u00020H8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010J\u001a\u0004\u0008K\u0010L\"\u0004\u0008M\u0010N\"\u0014\u0010P\u001a\u00020\u000f8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010J\"\u001a\u0010R\u001a\u00020\u000f8\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u00087\u0010J\u0012\u0004\u0008Q\u0010\u001d\" \u0010X\u001a\u00020S8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u00085\u0010T\u0012\u0004\u0008W\u0010\u001d\u001a\u0004\u0008U\u0010V\"\u001a\u0010Z\u001a\u00020\u000f8\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u00080\u0010J\u0012\u0004\u0008Y\u0010\u001d\" \u0010]\u001a\u00020S8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008/\u0010T\u0012\u0004\u0008\\\u0010\u001d\u001a\u0004\u0008[\u0010V\"\u001a\u0010_\u001a\u00020\u000f8\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u0008A\u0010J\u0012\u0004\u0008^\u0010\u001d\" \u0010b\u001a\u00020S8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008K\u0010T\u0012\u0004\u0008a\u0010\u001d\u001a\u0004\u0008`\u0010V\"\u001a\u0010d\u001a\u00020\u000f8\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u0008`\u0010J\u0012\u0004\u0008c\u0010\u001d\" \u0010g\u001a\u00020S8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008a\u0010T\u0012\u0004\u0008f\u0010\u001d\u001a\u0004\u0008e\u0010V\"\u001a\u0010i\u001a\u00020\u000f8\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u0008^\u0010J\u0012\u0004\u0008h\u0010\u001d\" \u0010l\u001a\u00020S8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008F\u0010T\u0012\u0004\u0008k\u0010\u001d\u001a\u0004\u0008j\u0010V\"\u001a\u0010n\u001a\u00020\u000f8\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u0008U\u0010J\u0012\u0004\u0008m\u0010\u001d\" \u0010<\u001a\u00020S8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008W\u0010T\u0012\u0004\u0008p\u0010\u001d\u001a\u0004\u0008o\u0010V\"\u001a\u0010r\u001a\u00020\u000f8\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u0008Q\u0010J\u0012\u0004\u0008q\u0010\u001d\"\u0014\u0010t\u001a\u00020\u000f8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008s\u0010J\"\u0014\u0010v\u001a\u00020\u00028\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008[\u0010u\"\u0018\u0010x\u001a\u00020\u000f*\u00020 8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008s\u0010w\"\u0018\u0010{\u001a\u00020\u0002*\u00020 8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008y\u0010z\"\u0018\u0010{\u001a\u00020\u0002*\u00020|8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008}\u0010~\u00a8\u0006\u007f"
    }
    d2 = {
        "T",
        "Landroidx/compose/runtime/h0;",
        "",
        "invalid",
        "Lkotlin/Function0;",
        "Landroidx/compose/runtime/p1;",
        "block",
        "c",
        "(Landroidx/compose/runtime/h0;ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "composer",
        "",
        "sourceInformation",
        "",
        "M",
        "(Landroidx/compose/runtime/h0;Ljava/lang/String;)V",
        "",
        "key",
        "O",
        "(Landroidx/compose/runtime/h0;ILjava/lang/String;)V",
        "G",
        "()Z",
        "info",
        "R",
        "(ILjava/lang/String;)V",
        "dirty1",
        "dirty2",
        "Q",
        "(IIILjava/lang/String;)V",
        "P",
        "()V",
        "N",
        "(Landroidx/compose/runtime/h0;)V",
        "Landroidx/compose/runtime/composer/gapbuffer/q;",
        "Le0/e;",
        "rememberManager",
        "H",
        "(Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;)V",
        "Landroidx/compose/runtime/g;",
        "anchor",
        "Lkotlin/Function2;",
        "cb",
        "S",
        "(Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/g;Lkotlin/jvm/functions/Function2;)V",
        "value",
        "lazyMessage",
        "K",
        "(ZLkotlin/jvm/functions/Function0;)V",
        "g",
        "f",
        "(Z)V",
        "J",
        "message",
        "",
        "e",
        "(Ljava/lang/String;)Ljava/lang/Void;",
        "d",
        "(Ljava/lang/String;)V",
        "Landroidx/compose/runtime/j1;",
        "composition",
        "Landroidx/compose/runtime/v4;",
        "reference",
        "slots",
        "Landroidx/compose/runtime/h;",
        "applier",
        "Landroidx/compose/runtime/u4;",
        "h",
        "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/h;)Landroidx/compose/runtime/u4;",
        "Landroidx/compose/runtime/f1;",
        "a",
        "Landroidx/compose/runtime/f1;",
        "m",
        "compositionTracer",
        "Landroidx/compose/runtime/tooling/f;",
        "b",
        "I",
        "i",
        "()I",
        "L",
        "(I)V",
        "composeStackTraceMode",
        "defaultsKey",
        "p",
        "invocationKey",
        "",
        "Ljava/lang/Object;",
        "n",
        "()Ljava/lang/Object;",
        "o",
        "invocation",
        "t",
        "providerKey",
        "r",
        "s",
        "provider",
        "l",
        "compositionLocalMapKey",
        "j",
        "k",
        "compositionLocalMap",
        "z",
        "providerValuesKey",
        "x",
        "y",
        "providerValues",
        "w",
        "providerMapsKey",
        "u",
        "v",
        "providerMaps",
        "C",
        "referenceKey",
        "A",
        "B",
        "D",
        "reuseKey",
        "q",
        "invalidGroupLocation",
        "Z",
        "EnableDebugRuntimeChecks",
        "(Landroidx/compose/runtime/composer/gapbuffer/q;)I",
        "nextGroup",
        "F",
        "(Landroidx/compose/runtime/composer/gapbuffer/q;)Z",
        "isAfterFirstChild",
        "Landroidx/compose/runtime/composer/gapbuffer/l;",
        "E",
        "(Landroidx/compose/runtime/composer/gapbuffer/l;)Z",
        "runtime"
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
        "SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composition.kt\nandroidx/compose/runtime/CompositionImpl\n+ 4 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 5 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 8 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 9 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 10 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n1#1,1584:1\n1409#1,4:1586\n1395#1,4:1590\n1#2:1585\n1#2:1680\n1#2:1688\n1028#3,3:1594\n1031#3,10:1637\n1042#3,2:1674\n190#4:1597\n191#4,5:1613\n196#4,6:1657\n203#4:1673\n842#5:1598\n844#5:1612\n845#5,3:1663\n848#5:1672\n329#6,6:1599\n339#6,3:1606\n342#6,2:1610\n345#6,6:1666\n1399#7:1605\n1270#7:1609\n809#8,2:1618\n812#8:1636\n813#8,3:1647\n816#8:1656\n200#9,16:1620\n217#9,6:1650\n207#10,4:1676\n212#10,3:1681\n207#10,4:1684\n212#10,3:1689\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1414#1:1586,4\n1416#1:1590,4\n1514#1:1680\n1574#1:1688\n1503#1:1594,3\n1503#1:1637,10\n1503#1:1674,2\n1503#1:1597\n1503#1:1613,5\n1503#1:1657,6\n1503#1:1673\n1503#1:1598\n1503#1:1612\n1503#1:1663,3\n1503#1:1672\n1503#1:1599,6\n1503#1:1606,3\n1503#1:1610,2\n1503#1:1666,6\n1503#1:1605\n1503#1:1609\n1503#1:1618,2\n1503#1:1636\n1503#1:1647,3\n1503#1:1656\n1503#1:1620,16\n1503#1:1650,6\n1514#1:1676,4\n1514#1:1681,3\n1574#1:1684,4\n1574#1:1689,3\n*E\n"
    }
.end annotation


# static fields
.field private static a:Landroidx/compose/runtime/f1; = null
    .annotation build Lqd/m;
    .end annotation
.end field

.field private static b:I = 0x0

.field public static final c:I = -0x7f

.field public static final d:I = 0xc8

.field private static final e:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I = 0xc9

.field private static final g:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final h:I = 0xca

.field private static final i:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final j:I = 0xcb

.field private static final k:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final l:I = 0xcc

.field private static final m:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final n:I = 0xce

.field private static final o:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final p:I = 0xcf

.field private static final q:I = -0x2

.field public static final r:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/tooling/f;->b:Landroidx/compose/runtime/tooling/f$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/runtime/tooling/f;->b()I

    .line 9
    move-result v0

    .line 10
    sput v0, Landroidx/compose/runtime/j0;->b:I

    .line 12
    new-instance v0, Landroidx/compose/runtime/r5;

    .line 14
    const-string v1, "provider"

    .line 16
    invoke-direct {v0, v1}, Landroidx/compose/runtime/r5;-><init>(Ljava/lang/String;)V

    .line 19
    sput-object v0, Landroidx/compose/runtime/j0;->e:Ljava/lang/Object;

    .line 21
    new-instance v0, Landroidx/compose/runtime/r5;

    .line 23
    invoke-direct {v0, v1}, Landroidx/compose/runtime/r5;-><init>(Ljava/lang/String;)V

    .line 26
    sput-object v0, Landroidx/compose/runtime/j0;->g:Ljava/lang/Object;

    .line 28
    new-instance v0, Landroidx/compose/runtime/r5;

    .line 30
    const-string v1, "compositionLocalMap"

    .line 32
    invoke-direct {v0, v1}, Landroidx/compose/runtime/r5;-><init>(Ljava/lang/String;)V

    .line 35
    sput-object v0, Landroidx/compose/runtime/j0;->i:Ljava/lang/Object;

    .line 37
    new-instance v0, Landroidx/compose/runtime/r5;

    .line 39
    const-string v1, "providerValues"

    .line 41
    invoke-direct {v0, v1}, Landroidx/compose/runtime/r5;-><init>(Ljava/lang/String;)V

    .line 44
    sput-object v0, Landroidx/compose/runtime/j0;->k:Ljava/lang/Object;

    .line 46
    new-instance v0, Landroidx/compose/runtime/r5;

    .line 48
    const-string v1, "providers"

    .line 50
    invoke-direct {v0, v1}, Landroidx/compose/runtime/r5;-><init>(Ljava/lang/String;)V

    .line 53
    sput-object v0, Landroidx/compose/runtime/j0;->m:Ljava/lang/Object;

    .line 55
    new-instance v0, Landroidx/compose/runtime/r5;

    .line 57
    const-string v1, "reference"

    .line 59
    invoke-direct {v0, v1}, Landroidx/compose/runtime/r5;-><init>(Ljava/lang/String;)V

    .line 62
    sput-object v0, Landroidx/compose/runtime/j0;->o:Ljava/lang/Object;

    .line 64
    return-void
.end method

.method public static final A()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/j0;->o:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public static synthetic B()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic C()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic D()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final E(Landroidx/compose/runtime/composer/gapbuffer/l;)Z
    .locals 2
    .param p0    # Landroidx/compose/runtime/composer/gapbuffer/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->m()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->z()I

    .line 8
    move-result p0

    .line 9
    const/4 v1, 0x1

    .line 10
    add-int/2addr p0, v1

    .line 11
    if-le v0, p0, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public static final F(Landroidx/compose/runtime/composer/gapbuffer/q;)Z
    .locals 2
    .param p0    # Landroidx/compose/runtime/composer/gapbuffer/q;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->l0()I

    .line 8
    move-result p0

    .line 9
    const/4 v1, 0x1

    .line 10
    add-int/2addr p0, v1

    .line 11
    if-le v0, p0, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public static final G()Z
    .locals 1
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/j0;->a:Landroidx/compose/runtime/f1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/runtime/f1;->a()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public static final H(Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;)V
    .locals 2
    .param p0    # Landroidx/compose/runtime/composer/gapbuffer/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 4
    move-result v0

    .line 5
    new-instance v1, Landroidx/compose/runtime/i0;

    .line 7
    invoke-direct {v1, p1}, Landroidx/compose/runtime/i0;-><init>(Le0/e;)V

    .line 10
    invoke-virtual {p0, v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->c0(ILkotlin/jvm/functions/Function2;)V

    .line 13
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->k1()Z

    .line 16
    return-void
.end method

.method private static final I(Le0/e;ILjava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    instance-of p1, p2, Landroidx/compose/runtime/c0;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    move-object p1, p2

    .line 6
    check-cast p1, Landroidx/compose/runtime/c0;

    .line 8
    invoke-interface {p0, p1}, Le0/e;->f(Landroidx/compose/runtime/c0;)V

    .line 11
    :cond_0
    instance-of p1, p2, Landroidx/compose/runtime/g7;

    .line 13
    if-eqz p1, :cond_1

    .line 15
    move-object p1, p2

    .line 16
    check-cast p1, Landroidx/compose/runtime/g7;

    .line 18
    invoke-interface {p0, p1}, Le0/e;->d(Landroidx/compose/runtime/g7;)V

    .line 21
    :cond_1
    instance-of p0, p2, Landroidx/compose/runtime/m6;

    .line 23
    if-eqz p0, :cond_2

    .line 25
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 27
    invoke-virtual {p2}, Landroidx/compose/runtime/m6;->E()V

    .line 30
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    return-object p0
.end method

.method public static final J(Z)V
    .locals 0

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const-string p0, "Check failed"

    .line 5
    invoke-static {p0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 8
    :cond_0
    return-void
.end method

.method public static final K(ZLkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 9
    invoke-static {p0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 12
    :cond_0
    return-void
.end method

.method public static final L(I)V
    .locals 0

    .prologue
    .line 1
    sput p0, Landroidx/compose/runtime/j0;->b:I

    .line 3
    return-void
.end method

.method public static final M(Landroidx/compose/runtime/h0;Ljava/lang/String;)V
    .locals 0
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->D(Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method public static final N(Landroidx/compose/runtime/h0;)V
    .locals 0
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->L()V

    .line 4
    return-void
.end method

.method public static final O(Landroidx/compose/runtime/h0;ILjava/lang/String;)V
    .locals 0
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1, p2}, Landroidx/compose/runtime/h0;->G(ILjava/lang/String;)V

    .line 4
    return-void
.end method

.method public static final P()V
    .locals 1
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/j0;->a:Landroidx/compose/runtime/f1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/runtime/f1;->c()V

    .line 8
    :cond_0
    return-void
.end method

.method public static final Q(IIILjava/lang/String;)V
    .locals 1
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/j0;->a:Landroidx/compose/runtime/f1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p0, p1, p2, p3}, Landroidx/compose/runtime/f1;->b(IIILjava/lang/String;)V

    .line 8
    :cond_0
    return-void
.end method

.method public static final synthetic R(ILjava/lang/String;)V
    .locals 1
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use the overload with $dirty metadata instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "traceEventStart(key, dirty1, dirty2, info)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-static {p0, v0, v0, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 5
    return-void
.end method

.method public static final S(Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/g;Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .param p0    # Landroidx/compose/runtime/composer/gapbuffer/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/g;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/composer/gapbuffer/q;",
            "Landroidx/compose/runtime/g;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "+TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Landroidx/compose/runtime/g;->a()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-static {p1}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->E(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->n0()I

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->B1(I)I

    .line 24
    move-result p0

    .line 25
    sub-int/2addr v0, p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, -0x1

    .line 28
    move v0, p1

    .line 29
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    move-result-object p0

    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p2, p0, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    return-void
.end method

.method public static synthetic a(Le0/e;ILjava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/j0;->I(Le0/e;ILjava/lang/Object;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/runtime/f1;)V
    .locals 0

    .prologue
    .line 1
    sput-object p0, Landroidx/compose/runtime/j0;->a:Landroidx/compose/runtime/f1;

    .line 3
    return-void
.end method

.method public static final c(Landroidx/compose/runtime/h0;ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 1
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/h0;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez p1, :cond_1

    .line 7
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    if-ne v0, p1, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object v0

    .line 17
    :cond_1
    :goto_0
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 24
    return-object p1
.end method

.method public static final d(Ljava/lang/String;)V
    .locals 3
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/ComposeRuntimeError;

    .line 3
    const-string v1, "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("

    .line 5
    const-string v2, "). Please report to Google or use https://goo.gle/compose-feedback"

    .line 7
    invoke-static {v1, p0, v2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, p0}, Landroidx/compose/runtime/ComposeRuntimeError;-><init>(Ljava/lang/String;)V

    .line 14
    throw v0
.end method

.method public static final e(Ljava/lang/String;)Ljava/lang/Void;
    .locals 3
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/ComposeRuntimeError;

    .line 3
    const-string v1, "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("

    .line 5
    const-string v2, "). Please report to Google or use https://goo.gle/compose-feedback"

    .line 7
    invoke-static {v1, p0, v2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, p0}, Landroidx/compose/runtime/ComposeRuntimeError;-><init>(Ljava/lang/String;)V

    .line 14
    throw v0
.end method

.method public static final f(Z)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final g(ZLkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final h(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/h;)Landroidx/compose/runtime/u4;
    .locals 37
    .param p0    # Landroidx/compose/runtime/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/gapbuffer/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/j1;",
            "Landroidx/compose/runtime/v4;",
            "Landroidx/compose/runtime/composer/gapbuffer/q;",
            "Landroidx/compose/runtime/h<",
            "*>;)",
            "Landroidx/compose/runtime/u4;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v2, p2

    .line 5
    move-object/from16 v3, p3

    .line 7
    new-instance v4, Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 9
    invoke-direct {v4}, Landroidx/compose/runtime/composer/gapbuffer/n;-><init>()V

    .line 12
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/gapbuffer/q;->h0()Z

    .line 15
    move-result v5

    .line 16
    if-eqz v5, :cond_0

    .line 18
    invoke-virtual {v4}, Landroidx/compose/runtime/composer/gapbuffer/n;->w()V

    .line 21
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/gapbuffer/q;->g0()Z

    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_1

    .line 27
    invoke-virtual {v4}, Landroidx/compose/runtime/composer/gapbuffer/n;->t()V

    .line 30
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 33
    move-result v5

    .line 34
    if-eqz v3, :cond_7

    .line 36
    invoke-virtual {v2, v5}, Landroidx/compose/runtime/composer/gapbuffer/q;->X0(I)I

    .line 39
    move-result v8

    .line 40
    if-lez v8, :cond_7

    .line 42
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/gapbuffer/q;->l0()I

    .line 45
    move-result v8

    .line 46
    :goto_0
    if-lez v8, :cond_2

    .line 48
    invoke-virtual {v2, v8}, Landroidx/compose/runtime/composer/gapbuffer/q;->I0(I)Z

    .line 51
    move-result v9

    .line 52
    if-nez v9, :cond_2

    .line 54
    invoke-virtual {v2, v8}, Landroidx/compose/runtime/composer/gapbuffer/q;->Z0(I)I

    .line 57
    move-result v8

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    if-ltz v8, :cond_7

    .line 61
    invoke-virtual {v2, v8}, Landroidx/compose/runtime/composer/gapbuffer/q;->I0(I)Z

    .line 64
    move-result v9

    .line 65
    if-eqz v9, :cond_7

    .line 67
    invoke-virtual {v2, v8}, Landroidx/compose/runtime/composer/gapbuffer/q;->V0(I)Ljava/lang/Object;

    .line 70
    move-result-object v9

    .line 71
    add-int/lit8 v10, v8, 0x1

    .line 73
    invoke-virtual {v2, v8}, Landroidx/compose/runtime/composer/gapbuffer/q;->u0(I)I

    .line 76
    move-result v11

    .line 77
    add-int/2addr v11, v8

    .line 78
    const/4 v8, 0x0

    .line 79
    :goto_1
    if-ge v10, v11, :cond_5

    .line 81
    invoke-virtual {v2, v10}, Landroidx/compose/runtime/composer/gapbuffer/q;->u0(I)I

    .line 84
    move-result v12

    .line 85
    add-int/2addr v12, v10

    .line 86
    if-le v12, v5, :cond_3

    .line 88
    goto :goto_3

    .line 89
    :cond_3
    invoke-virtual {v2, v10}, Landroidx/compose/runtime/composer/gapbuffer/q;->I0(I)Z

    .line 92
    move-result v13

    .line 93
    if-eqz v13, :cond_4

    .line 95
    const/4 v10, 0x1

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    invoke-virtual {v2, v10}, Landroidx/compose/runtime/composer/gapbuffer/q;->X0(I)I

    .line 100
    move-result v10

    .line 101
    :goto_2
    add-int/2addr v8, v10

    .line 102
    move v10, v12

    .line 103
    goto :goto_1

    .line 104
    :cond_5
    :goto_3
    invoke-virtual {v2, v5}, Landroidx/compose/runtime/composer/gapbuffer/q;->I0(I)Z

    .line 107
    move-result v10

    .line 108
    if-eqz v10, :cond_6

    .line 110
    const/4 v5, 0x1

    .line 111
    goto :goto_4

    .line 112
    :cond_6
    invoke-virtual {v2, v5}, Landroidx/compose/runtime/composer/gapbuffer/q;->X0(I)I

    .line 115
    move-result v5

    .line 116
    :goto_4
    invoke-interface {v3, v9}, Landroidx/compose/runtime/h;->n(Ljava/lang/Object;)V

    .line 119
    invoke-interface {v3, v8, v5}, Landroidx/compose/runtime/h;->b(II)V

    .line 122
    invoke-interface {v3}, Landroidx/compose/runtime/h;->o()V

    .line 125
    :cond_7
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/runtime/v4;->a()Landroidx/compose/runtime/g;

    .line 128
    move-result-object v3

    .line 129
    invoke-interface {v3}, Landroidx/compose/runtime/g;->a()Z

    .line 132
    move-result v5

    .line 133
    if-eqz v5, :cond_18

    .line 135
    const-string v5, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl"

    .line 137
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    move-object v5, v0

    .line 141
    check-cast v5, Landroidx/compose/runtime/p0;

    .line 143
    invoke-static {v5}, Landroidx/compose/runtime/p0;->k(Landroidx/compose/runtime/p0;)Landroidx/collection/r2;

    .line 146
    move-result-object v8

    .line 147
    iget v8, v8, Landroidx/collection/h3;->e:I

    .line 149
    if-lez v8, :cond_16

    .line 151
    new-instance v8, Ljava/util/ArrayList;

    .line 153
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 156
    invoke-static {v5}, Landroidx/compose/runtime/p0;->k(Landroidx/compose/runtime/p0;)Landroidx/collection/r2;

    .line 159
    move-result-object v5

    .line 160
    iget-object v9, v5, Landroidx/collection/h3;->a:[J

    .line 162
    array-length v10, v9

    .line 163
    add-int/lit8 v10, v10, -0x2

    .line 165
    if-ltz v10, :cond_15

    .line 167
    const/4 v11, 0x0

    .line 168
    :goto_5
    aget-wide v12, v9, v11

    .line 170
    not-long v14, v12

    .line 171
    const/16 v16, 0x7

    .line 173
    shl-long v14, v14, v16

    .line 175
    and-long/2addr v14, v12

    .line 176
    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 181
    and-long v14, v14, v17

    .line 183
    cmp-long v14, v14, v17

    .line 185
    if-eqz v14, :cond_14

    .line 187
    sub-int v14, v11, v10

    .line 189
    not-int v14, v14

    .line 190
    ushr-int/lit8 v14, v14, 0x1f

    .line 192
    const/16 v15, 0x8

    .line 194
    rsub-int/lit8 v14, v14, 0x8

    .line 196
    const/4 v6, 0x0

    .line 197
    :goto_6
    if-ge v6, v14, :cond_13

    .line 199
    const-wide/16 v19, 0xff

    .line 201
    and-long v21, v12, v19

    .line 203
    const-wide/16 v23, 0x80

    .line 205
    cmp-long v21, v21, v23

    .line 207
    if-gez v21, :cond_12

    .line 209
    shl-int/lit8 v21, v11, 0x3

    .line 211
    add-int v7, v21, v6

    .line 213
    move/from16 p3, v15

    .line 215
    iget-object v15, v5, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 217
    aget-object v15, v15, v7

    .line 219
    move-object/from16 v21, v3

    .line 221
    iget-object v3, v5, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 223
    aget-object v3, v3, v7

    .line 225
    move/from16 v25, v6

    .line 227
    const-string v6, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap"

    .line 229
    invoke-static {v15, v6}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    instance-of v6, v3, Landroidx/collection/s2;

    .line 234
    if-eqz v6, :cond_f

    .line 236
    const-string v6, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>"

    .line 238
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 241
    check-cast v3, Landroidx/collection/s2;

    .line 243
    iget-object v6, v3, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 245
    move-object/from16 v26, v6

    .line 247
    iget-object v6, v3, Landroidx/collection/j3;->a:[J

    .line 249
    move-object/from16 v27, v9

    .line 251
    array-length v9, v6

    .line 252
    add-int/lit8 v9, v9, -0x2

    .line 254
    if-ltz v9, :cond_d

    .line 256
    move-object/from16 v28, v6

    .line 258
    move-wide/from16 v29, v12

    .line 260
    const/4 v6, 0x0

    .line 261
    :goto_7
    aget-wide v12, v28, v6

    .line 263
    not-long v0, v12

    .line 264
    shl-long v0, v0, v16

    .line 266
    and-long/2addr v0, v12

    .line 267
    and-long v0, v0, v17

    .line 269
    cmp-long v0, v0, v17

    .line 271
    if-eqz v0, :cond_c

    .line 273
    sub-int v0, v6, v9

    .line 275
    not-int v0, v0

    .line 276
    ushr-int/lit8 v0, v0, 0x1f

    .line 278
    rsub-int/lit8 v0, v0, 0x8

    .line 280
    const/4 v1, 0x0

    .line 281
    :goto_8
    if-ge v1, v0, :cond_b

    .line 283
    and-long v31, v12, v19

    .line 285
    cmp-long v31, v31, v23

    .line 287
    if-gez v31, :cond_9

    .line 289
    shl-int/lit8 v31, v6, 0x3

    .line 291
    move/from16 v32, v1

    .line 293
    add-int v1, v31, v32

    .line 295
    move-wide/from16 v33, v12

    .line 297
    aget-object v12, v26, v1

    .line 299
    move-object v13, v15

    .line 300
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 302
    invoke-virtual {v13}, Landroidx/compose/runtime/m6;->i()Landroidx/compose/runtime/g;

    .line 305
    move-result-object v31

    .line 306
    if-eqz v31, :cond_8

    .line 308
    move-object/from16 v35, v15

    .line 310
    invoke-static/range {v21 .. v21}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 313
    move-result-object v15

    .line 314
    move-object/from16 v36, v4

    .line 316
    invoke-static/range {v31 .. v31}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 319
    move-result-object v4

    .line 320
    invoke-virtual {v2, v15, v4}, Landroidx/compose/runtime/composer/gapbuffer/q;->z0(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 323
    move-result v4

    .line 324
    if-eqz v4, :cond_a

    .line 326
    new-instance v4, Lkotlin/Pair;

    .line 328
    invoke-direct {v4, v13, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 331
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 334
    invoke-virtual {v3, v1}, Landroidx/collection/s2;->n0(I)V

    .line 337
    goto :goto_a

    .line 338
    :cond_8
    move-object/from16 v36, v4

    .line 340
    goto :goto_9

    .line 341
    :cond_9
    move/from16 v32, v1

    .line 343
    move-object/from16 v36, v4

    .line 345
    move-wide/from16 v33, v12

    .line 347
    :goto_9
    move-object/from16 v35, v15

    .line 349
    :cond_a
    :goto_a
    shr-long v12, v33, p3

    .line 351
    add-int/lit8 v1, v32, 0x1

    .line 353
    move-object/from16 v15, v35

    .line 355
    move-object/from16 v4, v36

    .line 357
    goto :goto_8

    .line 358
    :cond_b
    move/from16 v1, p3

    .line 360
    move-object/from16 v36, v4

    .line 362
    move-object/from16 v35, v15

    .line 364
    if-ne v0, v1, :cond_e

    .line 366
    goto :goto_b

    .line 367
    :cond_c
    move-object/from16 v36, v4

    .line 369
    move-object/from16 v35, v15

    .line 371
    :goto_b
    if-eq v6, v9, :cond_e

    .line 373
    add-int/lit8 v6, v6, 0x1

    .line 375
    move-object/from16 v0, p0

    .line 377
    move-object/from16 v15, v35

    .line 379
    move-object/from16 v4, v36

    .line 381
    const/16 p3, 0x8

    .line 383
    goto :goto_7

    .line 384
    :cond_d
    move-object/from16 v36, v4

    .line 386
    move-wide/from16 v29, v12

    .line 388
    :cond_e
    invoke-virtual {v3}, Landroidx/collection/j3;->r()Z

    .line 391
    move-result v0

    .line 392
    goto :goto_c

    .line 393
    :cond_f
    move-object/from16 v36, v4

    .line 395
    move-object/from16 v27, v9

    .line 397
    move-wide/from16 v29, v12

    .line 399
    move-object/from16 v35, v15

    .line 401
    const-string v0, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap"

    .line 403
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 406
    move-object/from16 v15, v35

    .line 408
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 410
    invoke-virtual {v15}, Landroidx/compose/runtime/m6;->i()Landroidx/compose/runtime/g;

    .line 413
    move-result-object v0

    .line 414
    if-eqz v0, :cond_10

    .line 416
    invoke-static/range {v21 .. v21}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 419
    move-result-object v1

    .line 420
    invoke-static {v0}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 423
    move-result-object v0

    .line 424
    invoke-virtual {v2, v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/q;->z0(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 427
    move-result v0

    .line 428
    if-eqz v0, :cond_10

    .line 430
    new-instance v0, Lkotlin/Pair;

    .line 432
    invoke-direct {v0, v15, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 435
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 438
    const/4 v0, 0x1

    .line 439
    goto :goto_c

    .line 440
    :cond_10
    const/4 v0, 0x0

    .line 441
    :goto_c
    if-eqz v0, :cond_11

    .line 443
    invoke-virtual {v5, v7}, Landroidx/collection/r2;->o0(I)Ljava/lang/Object;

    .line 446
    :cond_11
    const/16 v1, 0x8

    .line 448
    goto :goto_d

    .line 449
    :cond_12
    move-object/from16 v21, v3

    .line 451
    move-object/from16 v36, v4

    .line 453
    move/from16 v25, v6

    .line 455
    move-object/from16 v27, v9

    .line 457
    move-wide/from16 v29, v12

    .line 459
    move v1, v15

    .line 460
    :goto_d
    shr-long v12, v29, v1

    .line 462
    add-int/lit8 v6, v25, 0x1

    .line 464
    move-object/from16 v0, p0

    .line 466
    move v15, v1

    .line 467
    move-object/from16 v3, v21

    .line 469
    move-object/from16 v9, v27

    .line 471
    move-object/from16 v4, v36

    .line 473
    goto/16 :goto_6

    .line 475
    :cond_13
    move-object/from16 v21, v3

    .line 477
    move-object/from16 v36, v4

    .line 479
    move-object/from16 v27, v9

    .line 481
    move v1, v15

    .line 482
    if-ne v14, v1, :cond_17

    .line 484
    goto :goto_e

    .line 485
    :cond_14
    move-object/from16 v21, v3

    .line 487
    move-object/from16 v36, v4

    .line 489
    move-object/from16 v27, v9

    .line 491
    :goto_e
    if-eq v11, v10, :cond_17

    .line 493
    add-int/lit8 v11, v11, 0x1

    .line 495
    move-object/from16 v0, p0

    .line 497
    move-object/from16 v3, v21

    .line 499
    move-object/from16 v9, v27

    .line 501
    move-object/from16 v4, v36

    .line 503
    goto/16 :goto_5

    .line 505
    :cond_15
    move-object/from16 v36, v4

    .line 507
    goto :goto_f

    .line 508
    :cond_16
    move-object/from16 v36, v4

    .line 510
    sget-object v8, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 512
    :cond_17
    :goto_f
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/runtime/v4;->d()Ljava/util/List;

    .line 515
    move-result-object v0

    .line 516
    check-cast v0, Ljava/util/Collection;

    .line 518
    check-cast v8, Ljava/lang/Iterable;

    .line 520
    invoke-static {v0, v8}, Lkotlin/collections/CollectionsKt;->I4(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 523
    move-result-object v0

    .line 524
    move-object/from16 v1, p1

    .line 526
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/v4;->i(Ljava/util/List;)V

    .line 529
    goto :goto_10

    .line 530
    :cond_18
    move-object/from16 v1, p1

    .line 532
    move-object/from16 v36, v4

    .line 534
    :goto_10
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/runtime/composer/gapbuffer/n;->E0()Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 537
    move-result-object v3

    .line 538
    :try_start_0
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/gapbuffer/q;->I()V

    .line 541
    invoke-virtual {v1}, Landroidx/compose/runtime/v4;->c()Landroidx/compose/runtime/c4;

    .line 544
    move-result-object v0

    .line 545
    const v4, 0x78cc281

    .line 548
    invoke-virtual {v3, v4, v0}, Landroidx/compose/runtime/composer/gapbuffer/q;->J1(ILjava/lang/Object;)V

    .line 551
    const/4 v0, 0x0

    .line 552
    const/4 v4, 0x1

    .line 553
    const/4 v5, 0x0

    .line 554
    invoke-static {v3, v5, v4, v0}, Landroidx/compose/runtime/composer/gapbuffer/q;->M0(Landroidx/compose/runtime/composer/gapbuffer/q;IILjava/lang/Object;)V

    .line 557
    invoke-virtual {v1}, Landroidx/compose/runtime/v4;->g()Ljava/lang/Object;

    .line 560
    move-result-object v0

    .line 561
    invoke-virtual {v3, v0}, Landroidx/compose/runtime/composer/gapbuffer/q;->R1(Ljava/lang/Object;)Ljava/lang/Object;

    .line 564
    invoke-virtual {v1}, Landroidx/compose/runtime/v4;->a()Landroidx/compose/runtime/g;

    .line 567
    move-result-object v0

    .line 568
    invoke-static {v0}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 571
    move-result-object v0

    .line 572
    invoke-virtual {v2, v0, v4, v3}, Landroidx/compose/runtime/composer/gapbuffer/q;->U0(Landroidx/compose/runtime/composer/gapbuffer/e;ILandroidx/compose/runtime/composer/gapbuffer/q;)Ljava/util/List;

    .line 575
    move-result-object v0

    .line 576
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/gapbuffer/q;->v1()I

    .line 579
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/gapbuffer/q;->W()I

    .line 582
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/gapbuffer/q;->X()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 585
    invoke-virtual {v3, v4}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 588
    new-instance v2, Landroidx/compose/runtime/u4;

    .line 590
    move-object/from16 v3, v36

    .line 592
    invoke-direct {v2, v3}, Landroidx/compose/runtime/u4;-><init>(Landroidx/compose/runtime/u7;)V

    .line 595
    sget-object v4, Landroidx/compose/runtime/m6;->h:Landroidx/compose/runtime/m6$a;

    .line 597
    invoke-virtual {v4, v3, v0}, Landroidx/compose/runtime/m6$a;->b(Landroidx/compose/runtime/composer/gapbuffer/n;Ljava/util/List;)Z

    .line 600
    move-result v5

    .line 601
    if-eqz v5, :cond_19

    .line 603
    new-instance v5, Landroidx/compose/runtime/j0$a;

    .line 605
    move-object/from16 v6, p0

    .line 607
    invoke-direct {v5, v6, v1}, Landroidx/compose/runtime/j0$a;-><init>(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/v4;)V

    .line 610
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/gapbuffer/n;->E0()Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 613
    move-result-object v1

    .line 614
    :try_start_1
    invoke-virtual {v4, v1, v0, v5}, Landroidx/compose/runtime/m6$a;->a(Landroidx/compose/runtime/composer/gapbuffer/q;Ljava/util/List;Landroidx/compose/runtime/o6;)V

    .line 617
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 619
    const/4 v4, 0x1

    .line 620
    invoke-virtual {v1, v4}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 623
    return-object v2

    .line 624
    :catchall_0
    move-exception v0

    .line 625
    const/4 v5, 0x0

    .line 626
    invoke-virtual {v1, v5}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 629
    throw v0

    .line 630
    :cond_19
    return-object v2

    .line 631
    :catchall_1
    move-exception v0

    .line 632
    const/4 v5, 0x0

    .line 633
    invoke-virtual {v3, v5}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 636
    throw v0
.end method

.method public static final i()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/runtime/j0;->b:I

    .line 3
    return v0
.end method

.method public static final j()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/j0;->i:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public static synthetic k()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic l()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic m()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final n()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/j0;->e:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public static synthetic o()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic p()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final q(Landroidx/compose/runtime/composer/gapbuffer/q;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->u0(I)I

    .line 12
    move-result p0

    .line 13
    add-int/2addr p0, v0

    .line 14
    return p0
.end method

.method public static final r()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/j0;->g:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public static synthetic s()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic t()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final u()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/j0;->m:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public static synthetic v()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic w()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final x()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/j0;->k:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public static synthetic y()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic z()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method
