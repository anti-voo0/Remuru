.class public final Landroidx/compose/foundation/lazy/staggeredgrid/n0;
.super Ljava/lang/Object;
.source "LazyStaggeredGridMeasure.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/staggeredgrid/p;
.implements Landroidx/compose/foundation/lazy/layout/j1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1485:1\n1471#1:1515\n1474#1:1516\n1471#1:1517\n1474#1:1521\n1474#1:1524\n345#2,7:1486\n345#2,7:1493\n71#2,3:1512\n75#2:1520\n30#3:1500\n30#3:1502\n80#4:1501\n80#4:1503\n80#4:1505\n80#4:1507\n80#4:1519\n80#4:1523\n80#4:1526\n80#4:1528\n32#5:1504\n32#5:1506\n32#5:1518\n32#5:1522\n32#5:1525\n32#5:1527\n97#6,4:1508\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem\n*L\n1389#1:1515\n1426#1:1516\n1427#1:1517\n1456#1:1521\n1461#1:1524\n1326#1:1486,7\n1333#1:1493,7\n1388#1:1512,3\n1388#1:1520\n1347#1:1500\n1349#1:1502\n1347#1:1501\n1349#1:1503\n1362#1:1505\n1364#1:1507\n1426#1:1519\n1456#1:1523\n1461#1:1526\n1474#1:1528\n1362#1:1504\n1364#1:1506\n1426#1:1518\n1456#1:1522\n1461#1:1525\n1474#1:1527\n1386#1:1508,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008%\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002Bu\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J(\u0010\u001b\u001a\u00020\u0018*\u00020\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0019H\u0082\u0008\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J%\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0003\u00a2\u0006\u0004\u0008%\u0010&J/\u0010+\u001a\u00020$2\u0006\u0010\'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008+\u0010,J-\u00102\u001a\u00020$2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\n\u00a2\u0006\u0004\u00082\u00103J\u0015\u00104\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0003\u00a2\u0006\u0004\u00084\u00105J\u001d\u00108\u001a\u00020$2\u0006\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\n\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010;\u001a\u00020:H\u0016\u00a2\u0006\u0004\u0008;\u0010<R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008=\u0010>\u001a\u0004\u0008?\u0010@R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010DR\u001a\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008G\u0010H\u001a\u0004\u0008I\u0010JR\u001a\u0010\r\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008I\u0010>\u001a\u0004\u0008A\u0010@R\u001a\u0010\u000e\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00088\u0010>\u001a\u0004\u0008=\u0010@R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010>R\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010>R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010B\u001a\u0004\u0008L\u0010DR\u001a\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008O\u0010P\u001a\u0004\u0008K\u0010QR\"\u0010U\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010H\u001a\u0004\u0008R\u0010J\"\u0004\u0008S\u0010TR\u0017\u0010W\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010>\u001a\u0004\u0008V\u0010@R\u001a\u0010Y\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008X\u0010>\u001a\u0004\u0008O\u0010@R\u0017\u0010[\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008Z\u0010>\u001a\u0004\u0008M\u0010@R\u0016\u0010#\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010>R\u0016\u0010]\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010>R\u0016\u0010^\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010>R\"\u0010_\u001a\u00020\n8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00082\u0010H\u001a\u0004\u0008G\u0010J\"\u0004\u0008E\u0010TR\u001a\u0010b\u001a\u00020`8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008%\u0010P\u001a\u0004\u0008a\u0010QR$\u0010e\u001a\u00020\u00182\u0006\u0010c\u001a\u00020\u00188\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008S\u0010P\u001a\u0004\u0008d\u0010QR\u0018\u0010!\u001a\u00020\u0003*\u00020\u00188BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008X\u0010fR\u0019\u0010W\u001a\u00020\u0003*\u00020\u00088\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010gR\u0014\u0010i\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010@R\u0011\u0010\'\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010@\u00a8\u0006j"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/p;",
        "Landroidx/compose/foundation/lazy/layout/j1;",
        "",
        "index",
        "",
        "key",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "placeables",
        "",
        "isVertical",
        "spacing",
        "lane",
        "span",
        "beforeContentPadding",
        "afterContentPadding",
        "contentType",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "animator",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "<init>",
        "(ILjava/lang/Object;Ljava/util/List;ZIIIIILjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/unit/r;",
        "Lkotlin/Function1;",
        "mainAxisMap",
        "l",
        "(JLkotlin/jvm/functions/Function1;)J",
        "o",
        "(I)Ljava/lang/Object;",
        "p",
        "(I)J",
        "mainAxis",
        "crossAxis",
        "mainAxisLayoutSize",
        "",
        "w",
        "(III)V",
        "mainAxisOffset",
        "crossAxisOffset",
        "layoutWidth",
        "layoutHeight",
        "k",
        "(IIII)V",
        "Landroidx/compose/ui/layout/t2$a;",
        "scope",
        "reverseLayout",
        "contentOffset",
        "isLookingAhead",
        "v",
        "(Landroidx/compose/ui/layout/t2$a;ZJZ)V",
        "y",
        "(I)V",
        "delta",
        "updateAnimations",
        "i",
        "(IZ)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "d",
        "I",
        "getIndex",
        "()I",
        "e",
        "Ljava/lang/Object;",
        "getKey",
        "()Ljava/lang/Object;",
        "f",
        "Ljava/util/List;",
        "g",
        "Z",
        "h",
        "()Z",
        "j",
        "getContentType",
        "m",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "n",
        "J",
        "()J",
        "u",
        "x",
        "(Z)V",
        "isVisible",
        "s",
        "mainAxisSize",
        "q",
        "mainAxisSizeWithSpacings",
        "r",
        "crossAxisSize",
        "t",
        "minMainAxisOffset",
        "maxMainAxisOffset",
        "nonScrollableItem",
        "Landroidx/compose/ui/unit/v;",
        "b",
        "size",
        "value",
        "c",
        "offset",
        "(J)I",
        "(Landroidx/compose/ui/layout/t2;)I",
        "a",
        "placeablesCount",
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
        "SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1485:1\n1471#1:1515\n1474#1:1516\n1471#1:1517\n1474#1:1521\n1474#1:1524\n345#2,7:1486\n345#2,7:1493\n71#2,3:1512\n75#2:1520\n30#3:1500\n30#3:1502\n80#4:1501\n80#4:1503\n80#4:1505\n80#4:1507\n80#4:1519\n80#4:1523\n80#4:1526\n80#4:1528\n32#5:1504\n32#5:1506\n32#5:1518\n32#5:1522\n32#5:1525\n32#5:1527\n97#6,4:1508\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem\n*L\n1389#1:1515\n1426#1:1516\n1427#1:1517\n1456#1:1521\n1461#1:1524\n1326#1:1486,7\n1333#1:1493,7\n1388#1:1512,3\n1388#1:1520\n1347#1:1500\n1349#1:1502\n1347#1:1501\n1349#1:1503\n1362#1:1505\n1364#1:1507\n1426#1:1519\n1456#1:1523\n1461#1:1526\n1474#1:1528\n1362#1:1504\n1364#1:1506\n1426#1:1518\n1456#1:1522\n1461#1:1525\n1474#1:1527\n1386#1:1508,4\n*E\n"
    }
.end annotation


# static fields
.field public static final y:I = 0x8


# instance fields
.field private final d:I

.field private final e:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/t2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Z

.field private final h:I

.field private final i:I

.field private final j:I

.field private final k:I

.field private final l:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final m:Landroidx/compose/foundation/lazy/layout/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:J

.field private o:Z

.field private final p:I

.field private final q:I

.field private final r:I

.field private s:I

.field private t:I

.field private u:I

.field private v:Z

.field private final w:J

.field private x:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(ILjava/lang/Object;Ljava/util/List;ZIIIIILjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Object;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/t2;",
            ">;ZIIIII",
            "Ljava/lang/Object;",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
            ">;J)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->d:I

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->e:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->f:Ljava/util/List;

    .line 6
    iput-boolean p4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 7
    iput p6, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->h:I

    .line 8
    iput p7, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->i:I

    .line 9
    iput p8, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->j:I

    .line 10
    iput p9, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->k:I

    .line 11
    iput-object p10, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->l:Ljava/lang/Object;

    .line 12
    iput-object p11, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->m:Landroidx/compose/foundation/lazy/layout/k0;

    .line 13
    iput-wide p12, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->n:J

    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->o:Z

    .line 15
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result p2

    const/4 p6, 0x0

    if-eqz p2, :cond_0

    move p2, p6

    goto :goto_3

    .line 16
    :cond_0
    invoke-interface {p3, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/compose/ui/layout/t2;

    if-eqz p4, :cond_1

    .line 17
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    move-result p2

    goto :goto_0

    :cond_1
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    move-result p2

    .line 18
    :goto_0
    invoke-static {p3}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    move-result p4

    if-gt p1, p4, :cond_4

    move p7, p1

    .line 19
    :goto_1
    invoke-interface {p3, p7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p8

    check-cast p8, Landroidx/compose/ui/layout/t2;

    .line 20
    iget-boolean p9, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    if-eqz p9, :cond_2

    .line 21
    invoke-virtual {p8}, Landroidx/compose/ui/layout/t2;->t1()I

    move-result p8

    goto :goto_2

    :cond_2
    invoke-virtual {p8}, Landroidx/compose/ui/layout/t2;->w1()I

    move-result p8

    :goto_2
    if-le p8, p2, :cond_3

    move p2, p8

    :cond_3
    if-eq p7, p4, :cond_4

    add-int/lit8 p7, p7, 0x1

    goto :goto_1

    .line 22
    :cond_4
    :goto_3
    iput p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->p:I

    add-int/2addr p2, p5

    if-gez p2, :cond_5

    move p2, p6

    .line 23
    :cond_5
    iput p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->q:I

    .line 24
    iget-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->f:Ljava/util/List;

    .line 25
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p3

    if-eqz p3, :cond_6

    goto :goto_7

    .line 26
    :cond_6
    invoke-interface {p2, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/compose/ui/layout/t2;

    .line 27
    iget-boolean p4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    if-eqz p4, :cond_7

    .line 28
    invoke-virtual {p3}, Landroidx/compose/ui/layout/t2;->w1()I

    move-result p3

    goto :goto_4

    :cond_7
    invoke-virtual {p3}, Landroidx/compose/ui/layout/t2;->t1()I

    move-result p3

    .line 29
    :goto_4
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    move-result p4

    if-gt p1, p4, :cond_a

    .line 30
    :goto_5
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Landroidx/compose/ui/layout/t2;

    .line 31
    iget-boolean p6, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    if-eqz p6, :cond_8

    .line 32
    invoke-virtual {p5}, Landroidx/compose/ui/layout/t2;->w1()I

    move-result p5

    goto :goto_6

    :cond_8
    invoke-virtual {p5}, Landroidx/compose/ui/layout/t2;->t1()I

    move-result p5

    :goto_6
    if-le p5, p3, :cond_9

    move p3, p5

    :cond_9
    if-eq p1, p4, :cond_a

    add-int/lit8 p1, p1, 0x1

    goto :goto_5

    :cond_a
    move p6, p3

    :goto_7
    iput p6, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->r:I

    const/high16 p1, -0x80000000

    .line 33
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->s:I

    .line 34
    iget-boolean p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    const-wide p2, 0xffffffffL

    const/16 p4, 0x20

    if-eqz p1, :cond_b

    .line 35
    iget p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->p:I

    int-to-long p5, p6

    shl-long p4, p5, p4

    int-to-long p6, p1

    :goto_8
    and-long p1, p6, p2

    or-long/2addr p1, p4

    goto :goto_9

    .line 36
    :cond_b
    iget p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->p:I

    int-to-long p7, p1

    shl-long p4, p7, p4

    int-to-long p6, p6

    goto :goto_8

    .line 37
    :goto_9
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->w:J

    .line 38
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    move-result-wide p1

    .line 40
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->x:J

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/util/List;ZIIIIILjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p13}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;-><init>(ILjava/lang/Object;Ljava/util/List;ZIIIIILjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;J)V

    return-void
.end method

.method private final l(JLkotlin/jvm/functions/Function1;)J
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 3
    const/16 v1, 0x20

    .line 5
    if-eqz v0, :cond_0

    .line 7
    shr-long v2, p1, v1

    .line 9
    long-to-int v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    shr-long v2, p1, v1

    .line 13
    long-to-int v0, v2

    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Number;

    .line 24
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 27
    move-result v0

    .line 28
    :goto_0
    iget-boolean v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 30
    const-wide v3, 0xffffffffL

    .line 35
    if-eqz v2, :cond_1

    .line 37
    and-long/2addr p1, v3

    .line 38
    long-to-int p1, p1

    .line 39
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Ljava/lang/Number;

    .line 49
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 52
    move-result p1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    and-long/2addr p1, v3

    .line 55
    long-to-int p1, p1

    .line 56
    :goto_1
    int-to-long p2, v0

    .line 57
    shl-long/2addr p2, v1

    .line 58
    int-to-long v0, p1

    .line 59
    and-long/2addr v0, v3

    .line 60
    or-long p1, p2, v0

    .line 62
    return-wide p1
.end method

.method private final q(J)I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-wide v0, 0xffffffffL

    .line 10
    and-long/2addr p1, v0

    .line 11
    :goto_0
    long-to-int p1, p1

    .line 12
    return p1

    .line 13
    :cond_0
    const/16 v0, 0x20

    .line 15
    shr-long/2addr p1, v0

    .line 16
    goto :goto_0
.end method

.method private final t(Landroidx/compose/ui/layout/t2;)I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 13
    move-result p1

    .line 14
    return p1
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->f:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->w:J

    .line 3
    return-wide v0
.end method

.method public c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->x:J

    .line 3
    return-wide v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->i:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->h:I

    .line 3
    return v0
.end method

.method public f(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->v:Z

    .line 3
    return-void
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->v:Z

    .line 3
    return v0
.end method

.method public getContentType()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->l:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public getIndex()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->d:I

    .line 3
    return v0
.end method

.method public getKey()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->e:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 3
    return v0
.end method

.method public final i(IZ)V
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->v:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto/16 :goto_5

    .line 7
    :cond_0
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->x:J

    .line 9
    iget-boolean v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 11
    const/16 v3, 0x20

    .line 13
    if-eqz v2, :cond_1

    .line 15
    shr-long v4, v0, v3

    .line 17
    long-to-int v4, v4

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    shr-long v4, v0, v3

    .line 21
    long-to-int v4, v4

    .line 22
    add-int/2addr v4, p1

    .line 23
    :goto_0
    const-wide v5, 0xffffffffL

    .line 28
    if-eqz v2, :cond_2

    .line 30
    and-long/2addr v0, v5

    .line 31
    long-to-int v0, v0

    .line 32
    add-int/2addr v0, p1

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    and-long/2addr v0, v5

    .line 35
    long-to-int v0, v0

    .line 36
    :goto_1
    int-to-long v1, v4

    .line 37
    shl-long/2addr v1, v3

    .line 38
    int-to-long v7, v0

    .line 39
    and-long/2addr v7, v5

    .line 40
    or-long v0, v1, v7

    .line 42
    iput-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->x:J

    .line 44
    if-eqz p2, :cond_6

    .line 46
    iget-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->f:Ljava/util/List;

    .line 48
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 51
    move-result p2

    .line 52
    const/4 v0, 0x0

    .line 53
    :goto_2
    if-ge v0, p2, :cond_6

    .line 55
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->m:Landroidx/compose/foundation/lazy/layout/k0;

    .line 57
    iget-object v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->e:Ljava/lang/Object;

    .line 59
    invoke-virtual {v1, v2, v0}, Landroidx/compose/foundation/lazy/layout/k0;->e(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/f0;

    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_5

    .line 65
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/layout/f0;->x()J

    .line 68
    move-result-wide v7

    .line 69
    iget-boolean v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 71
    if-eqz v2, :cond_3

    .line 73
    shr-long v9, v7, v3

    .line 75
    long-to-int v2, v9

    .line 76
    goto :goto_3

    .line 77
    :cond_3
    shr-long v9, v7, v3

    .line 79
    long-to-int v2, v9

    .line 80
    add-int/2addr v2, p1

    .line 81
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 88
    move-result v2

    .line 89
    :goto_3
    iget-boolean v4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 91
    if-eqz v4, :cond_4

    .line 93
    and-long/2addr v7, v5

    .line 94
    long-to-int v4, v7

    .line 95
    add-int/2addr v4, p1

    .line 96
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 103
    move-result v4

    .line 104
    goto :goto_4

    .line 105
    :cond_4
    and-long/2addr v7, v5

    .line 106
    long-to-int v4, v7

    .line 107
    :goto_4
    int-to-long v7, v2

    .line 108
    shl-long/2addr v7, v3

    .line 109
    int-to-long v9, v4

    .line 110
    and-long/2addr v9, v5

    .line 111
    or-long/2addr v7, v9

    .line 112
    invoke-virtual {v1, v7, v8}, Landroidx/compose/foundation/lazy/layout/f0;->O(J)V

    .line 115
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 117
    goto :goto_2

    .line 118
    :cond_6
    :goto_5
    return-void
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->n:J

    .line 3
    return-wide v0
.end method

.method public k(IIII)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move p3, p4

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->w(III)V

    .line 9
    return-void
.end method

.method public final m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->r:I

    .line 3
    return v0
.end method

.method public n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->q:I

    .line 3
    return v0
.end method

.method public o(I)Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->f:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/compose/ui/layout/t2;

    .line 9
    invoke-interface {p1}, Landroidx/compose/ui/layout/j1;->i()Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public p(I)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->x:J

    .line 3
    return-wide v0
.end method

.method public final r()I
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->x:J

    .line 7
    const/16 v2, 0x20

    .line 9
    shr-long/2addr v0, v2

    .line 10
    :goto_0
    long-to-int v0, v0

    .line 11
    return v0

    .line 12
    :cond_0
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->x:J

    .line 14
    const-wide v2, 0xffffffffL

    .line 19
    and-long/2addr v0, v2

    .line 20
    goto :goto_0
.end method

.method public final s()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->p:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final u()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->o:Z

    .line 3
    return v0
.end method

.method public final v(Landroidx/compose/ui/layout/t2$a;ZJZ)V
    .locals 16
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->s:I

    .line 5
    const/high16 v2, -0x80000000

    .line 7
    const/4 v3, 0x0

    .line 8
    if-eq v1, v2, :cond_0

    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v1, v3

    .line 13
    :goto_0
    if-nez v1, :cond_1

    .line 15
    const-string v1, "position() should be called first"

    .line 17
    invoke-static {v1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 20
    :cond_1
    iget-object v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->f:Ljava/util/List;

    .line 22
    move-object v2, v1

    .line 23
    check-cast v2, Ljava/util/Collection;

    .line 25
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 28
    move-result v2

    .line 29
    :goto_1
    if-ge v3, v2, :cond_10

    .line 31
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v4

    .line 35
    move-object v6, v4

    .line 36
    check-cast v6, Landroidx/compose/ui/layout/t2;

    .line 38
    iget v4, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->t:I

    .line 40
    iget-boolean v5, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 42
    if-eqz v5, :cond_2

    .line 44
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 47
    move-result v5

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 52
    move-result v5

    .line 53
    :goto_2
    sub-int/2addr v4, v5

    .line 54
    iget v5, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->u:I

    .line 56
    iget-wide v7, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->x:J

    .line 58
    iget-object v9, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->m:Landroidx/compose/foundation/lazy/layout/k0;

    .line 60
    iget-object v10, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->e:Ljava/lang/Object;

    .line 62
    invoke-virtual {v9, v10, v3}, Landroidx/compose/foundation/lazy/layout/k0;->e(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/f0;

    .line 65
    move-result-object v9

    .line 66
    if-eqz v9, :cond_8

    .line 68
    if-eqz p5, :cond_3

    .line 70
    invoke-virtual {v9, v7, v8}, Landroidx/compose/foundation/lazy/layout/f0;->K(J)V

    .line 73
    goto :goto_4

    .line 74
    :cond_3
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/layout/f0;->u()J

    .line 77
    move-result-wide v10

    .line 78
    sget-object v12, Landroidx/compose/foundation/lazy/layout/f0;->s:Landroidx/compose/foundation/lazy/layout/f0$a;

    .line 80
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    invoke-static {}, Landroidx/compose/foundation/lazy/layout/f0;->c()J

    .line 86
    move-result-wide v12

    .line 87
    invoke-static {v10, v11, v12, v13}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 90
    move-result v10

    .line 91
    if-nez v10, :cond_4

    .line 93
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/layout/f0;->u()J

    .line 96
    move-result-wide v10

    .line 97
    goto :goto_3

    .line 98
    :cond_4
    move-wide v10, v7

    .line 99
    :goto_3
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/layout/f0;->v()J

    .line 102
    move-result-wide v12

    .line 103
    invoke-static {v10, v11, v12, v13}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 106
    move-result-wide v10

    .line 107
    invoke-direct {v0, v7, v8}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->q(J)I

    .line 110
    move-result v12

    .line 111
    if-gt v12, v4, :cond_5

    .line 113
    invoke-direct {v0, v10, v11}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->q(J)I

    .line 116
    move-result v12

    .line 117
    if-le v12, v4, :cond_6

    .line 119
    :cond_5
    invoke-direct {v0, v7, v8}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->q(J)I

    .line 122
    move-result v4

    .line 123
    if-lt v4, v5, :cond_7

    .line 125
    invoke-direct {v0, v10, v11}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->q(J)I

    .line 128
    move-result v4

    .line 129
    if-lt v4, v5, :cond_7

    .line 131
    :cond_6
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/layout/f0;->p()V

    .line 134
    :cond_7
    move-wide v7, v10

    .line 135
    :goto_4
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/layout/f0;->t()Landroidx/compose/ui/graphics/layer/c;

    .line 138
    move-result-object v4

    .line 139
    goto :goto_5

    .line 140
    :cond_8
    const/4 v4, 0x0

    .line 141
    :goto_5
    if-eqz p2, :cond_d

    .line 143
    iget-boolean v5, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 145
    const/16 v10, 0x20

    .line 147
    if-eqz v5, :cond_9

    .line 149
    shr-long v11, v7, v10

    .line 151
    long-to-int v5, v11

    .line 152
    goto :goto_7

    .line 153
    :cond_9
    shr-long v11, v7, v10

    .line 155
    long-to-int v11, v11

    .line 156
    iget v12, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->s:I

    .line 158
    sub-int/2addr v12, v11

    .line 159
    if-eqz v5, :cond_a

    .line 161
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 164
    move-result v5

    .line 165
    goto :goto_6

    .line 166
    :cond_a
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 169
    move-result v5

    .line 170
    :goto_6
    sub-int v5, v12, v5

    .line 172
    :goto_7
    iget-boolean v11, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 174
    const-wide v12, 0xffffffffL

    .line 179
    if-eqz v11, :cond_c

    .line 181
    and-long/2addr v7, v12

    .line 182
    long-to-int v7, v7

    .line 183
    iget v8, v0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->s:I

    .line 185
    sub-int/2addr v8, v7

    .line 186
    if-eqz v11, :cond_b

    .line 188
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 191
    move-result v7

    .line 192
    goto :goto_8

    .line 193
    :cond_b
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 196
    move-result v7

    .line 197
    :goto_8
    sub-int/2addr v8, v7

    .line 198
    goto :goto_9

    .line 199
    :cond_c
    and-long/2addr v7, v12

    .line 200
    long-to-int v8, v7

    .line 201
    :goto_9
    int-to-long v14, v5

    .line 202
    shl-long v10, v14, v10

    .line 204
    int-to-long v7, v8

    .line 205
    and-long/2addr v7, v12

    .line 206
    or-long/2addr v7, v10

    .line 207
    :cond_d
    move-wide/from16 v13, p3

    .line 209
    invoke-static {v7, v8, v13, v14}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 212
    move-result-wide v7

    .line 213
    if-nez p5, :cond_e

    .line 215
    if-eqz v9, :cond_e

    .line 217
    invoke-virtual {v9, v7, v8}, Landroidx/compose/foundation/lazy/layout/f0;->J(J)V

    .line 220
    :cond_e
    if-eqz v4, :cond_f

    .line 222
    const/4 v11, 0x4

    .line 223
    const/4 v12, 0x0

    .line 224
    const/4 v10, 0x0

    .line 225
    move-object/from16 v5, p1

    .line 227
    move-object v9, v4

    .line 228
    invoke-static/range {v5 .. v12}, Landroidx/compose/ui/layout/t2$a;->z0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;FILjava/lang/Object;)V

    .line 231
    goto :goto_a

    .line 232
    :cond_f
    const/4 v11, 0x6

    .line 233
    const/4 v12, 0x0

    .line 234
    const/4 v9, 0x0

    .line 235
    const/4 v10, 0x0

    .line 236
    move-object/from16 v5, p1

    .line 238
    invoke-static/range {v5 .. v12}, Landroidx/compose/ui/layout/t2$a;->y0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 241
    :goto_a
    add-int/lit8 v3, v3, 0x1

    .line 243
    goto/16 :goto_1

    .line 245
    :cond_10
    return-void
.end method

.method public final w(III)V
    .locals 5

    .prologue
    .line 1
    iput p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->s:I

    .line 3
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->j:I

    .line 5
    neg-int v0, v0

    .line 6
    iput v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->t:I

    .line 8
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->k:I

    .line 10
    add-int/2addr p3, v0

    .line 11
    iput p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->u:I

    .line 13
    iget-boolean p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g:Z

    .line 15
    const-wide v0, 0xffffffffL

    .line 20
    const/16 v2, 0x20

    .line 22
    if-eqz p3, :cond_0

    .line 24
    int-to-long p2, p2

    .line 25
    shl-long/2addr p2, v2

    .line 26
    int-to-long v2, p1

    .line 27
    and-long/2addr v0, v2

    .line 28
    or-long p1, p2, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    int-to-long v3, p1

    .line 32
    shl-long v2, v3, v2

    .line 34
    int-to-long p1, p2

    .line 35
    and-long/2addr p1, v0

    .line 36
    or-long/2addr p1, v2

    .line 37
    :goto_0
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->x:J

    .line 39
    return-void
.end method

.method public final x(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->o:Z

    .line 3
    return-void
.end method

.method public final y(I)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->s:I

    .line 3
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->k:I

    .line 5
    add-int/2addr p1, v0

    .line 6
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->u:I

    .line 8
    return-void
.end method
