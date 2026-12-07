.class public final Landroidx/compose/foundation/lazy/staggeredgrid/d0;
.super Ljava/lang/Object;
.source "LazyStaggeredGridMeasure.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n+ 2 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1485:1\n262#1:1491\n1135#2:1486\n1132#2:1487\n1129#2:1489\n1135#2:1492\n1132#2:1493\n1129#2:1495\n90#3:1488\n85#3:1490\n90#3:1494\n85#3:1496\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n*L\n265#1:1491\n262#1:1486\n262#1:1487\n262#1:1489\n265#1:1492\n265#1:1493\n265#1:1495\n262#1:1488\n262#1:1490\n265#1:1494\n265#1:1496\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008,\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u00002\u00020\u0001B\u00a5\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\r\u0012\u0006\u0010\u001b\u001a\u00020\r\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0004\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008 \u0010!J\u0019\u0010#\u001a\u00020\r*\u00020\u00072\u0006\u0010\"\u001a\u00020\u0005\u00a2\u0006\u0004\u0008#\u0010$J!\u0010\'\u001a\u00020&*\u00020\u00072\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,R\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u00100R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108R\u0017\u0010\u000c\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u00089\u0010:\u001a\u0004\u00085\u0010;R\u0017\u0010\u000e\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008<\u0010=\u001a\u0004\u0008>\u0010?R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010CR\u0017\u0010\u0011\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u00083\u0010D\u001a\u0004\u0008E\u0010FR\u0017\u0010\u0013\u001a\u00020\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008G\u0010:\u001a\u0004\u00089\u0010;R\u0017\u0010\u0014\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008H\u0010D\u001a\u0004\u00081\u0010FR\u0017\u0010\u0015\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008I\u0010D\u001a\u0004\u0008)\u0010FR\u0017\u0010\u0016\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008E\u0010=\u001a\u0004\u0008J\u0010?R\u0017\u0010\u0017\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008K\u0010D\u001a\u0004\u0008K\u0010FR\u0017\u0010\u0019\u001a\u00020\u00188\u0006\u00a2\u0006\u000c\n\u0004\u0008B\u0010L\u001a\u0004\u0008<\u0010MR\u0017\u0010\u001a\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008N\u0010=\u001a\u0004\u0008O\u0010?R\u0017\u0010\u001b\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u0010=\u001a\u0004\u0008P\u0010?R\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u00087\u0010.\u001a\u0004\u0008-\u00100R\u0017\u0010\u001f\u001a\u00020\u001e8\u0006\u00a2\u0006\u000c\n\u0004\u0008J\u0010Q\u001a\u0004\u0008@\u0010RR\u0017\u0010V\u001a\u00020S8\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010T\u001a\u0004\u0008N\u0010UR\u0017\u0010Z\u001a\u00020W8\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010X\u001a\u0004\u0008H\u0010YR\u0017\u0010[\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010D\u001a\u0004\u0008G\u0010FR\u0016\u0010^\u001a\u00020\r*\u00020&8\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010]R\u0016\u0010Z\u001a\u00020\u0005*\u00020&8\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\u0008I\u0010_\u00a8\u0006`"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/staggeredgrid/d0;",
        "",
        "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
        "state",
        "",
        "",
        "pinnedItems",
        "Landroidx/compose/foundation/lazy/staggeredgrid/q;",
        "itemProvider",
        "Landroidx/compose/foundation/lazy/staggeredgrid/v0;",
        "resolvedSlots",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "",
        "isVertical",
        "Landroidx/compose/foundation/lazy/layout/g1;",
        "measureScope",
        "mainAxisAvailableSize",
        "Landroidx/compose/ui/unit/r;",
        "contentOffset",
        "beforeContentPadding",
        "afterContentPadding",
        "reverseLayout",
        "mainAxisSpacing",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "isInLookaheadScope",
        "isLookingAhead",
        "Landroidx/compose/foundation/lazy/staggeredgrid/p;",
        "approachVisibleItems",
        "Landroidx/compose/ui/graphics/f3;",
        "graphicsContext",
        "<init>",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/staggeredgrid/v0;JZLandroidx/compose/foundation/lazy/layout/g1;IJIIZILkotlinx/coroutines/r0;ZZLjava/util/List;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "itemIndex",
        "u",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/q;I)Z",
        "lane",
        "Landroidx/compose/foundation/lazy/staggeredgrid/d1;",
        "s",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/q;II)J",
        "a",
        "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
        "t",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
        "b",
        "Ljava/util/List;",
        "p",
        "()Ljava/util/List;",
        "c",
        "Landroidx/compose/foundation/lazy/staggeredgrid/q;",
        "h",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/q;",
        "d",
        "Landroidx/compose/foundation/lazy/staggeredgrid/v0;",
        "q",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/v0;",
        "e",
        "J",
        "()J",
        "f",
        "Z",
        "y",
        "()Z",
        "g",
        "Landroidx/compose/foundation/lazy/layout/g1;",
        "n",
        "()Landroidx/compose/foundation/lazy/layout/g1;",
        "I",
        "l",
        "()I",
        "i",
        "j",
        "k",
        "r",
        "m",
        "Lkotlinx/coroutines/r0;",
        "()Lkotlinx/coroutines/r0;",
        "o",
        "w",
        "x",
        "Landroidx/compose/ui/graphics/f3;",
        "()Landroidx/compose/ui/graphics/f3;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/j0;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/j0;",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/j0;",
        "measuredItemProvider",
        "Landroidx/compose/foundation/lazy/staggeredgrid/b0;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/b0;",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/b0;",
        "laneInfo",
        "laneCount",
        "v",
        "(J)Z",
        "isFullSpan",
        "(J)I",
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
        "SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n+ 2 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1485:1\n262#1:1491\n1135#2:1486\n1132#2:1487\n1129#2:1489\n1135#2:1492\n1132#2:1493\n1129#2:1495\n90#3:1488\n85#3:1490\n90#3:1494\n85#3:1496\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n*L\n265#1:1491\n262#1:1486\n262#1:1487\n262#1:1489\n265#1:1492\n265#1:1493\n265#1:1495\n262#1:1488\n262#1:1490\n265#1:1494\n265#1:1496\n*E\n"
    }
.end annotation


# static fields
.field public static final v:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/lazy/staggeredgrid/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/foundation/lazy/staggeredgrid/v0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:J

.field private final f:Z

.field private final g:Landroidx/compose/foundation/lazy/layout/g1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:I

.field private final i:J

.field private final j:I

.field private final k:I

.field private final l:Z

.field private final m:I

.field private final n:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Z

.field private final p:Z

.field private final q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/p;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final r:Landroidx/compose/ui/graphics/f3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Landroidx/compose/foundation/lazy/staggeredgrid/j0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/foundation/lazy/staggeredgrid/b0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/staggeredgrid/v0;JZLandroidx/compose/foundation/lazy/layout/g1;IJIIZILkotlinx/coroutines/r0;ZZLjava/util/List;Landroidx/compose/ui/graphics/f3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Landroidx/compose/foundation/lazy/staggeredgrid/q;",
            "Landroidx/compose/foundation/lazy/staggeredgrid/v0;",
            "JZ",
            "Landroidx/compose/foundation/lazy/layout/g1;",
            "IJIIZI",
            "Lkotlinx/coroutines/r0;",
            "ZZ",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/foundation/lazy/staggeredgrid/p;",
            ">;",
            "Landroidx/compose/ui/graphics/f3;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->b:Ljava/util/List;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q;

    .line 6
    iput-object p4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->d:Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 7
    iput-wide p5, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->e:J

    .line 8
    iput-boolean p7, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->f:Z

    .line 9
    iput-object p8, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->g:Landroidx/compose/foundation/lazy/layout/g1;

    .line 10
    iput p9, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->h:I

    .line 11
    iput-wide p10, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->i:J

    .line 12
    iput p12, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->j:I

    .line 13
    iput p13, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->k:I

    .line 14
    iput-boolean p14, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->l:Z

    .line 15
    iput p15, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->m:I

    move-object/from16 p2, p16

    .line 16
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->n:Lkotlinx/coroutines/r0;

    move/from16 p2, p17

    .line 17
    iput-boolean p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->o:Z

    move/from16 p2, p18

    .line 18
    iput-boolean p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->p:Z

    move-object/from16 p2, p19

    .line 19
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->q:Ljava/util/List;

    move-object/from16 p2, p20

    .line 20
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->r:Landroidx/compose/ui/graphics/f3;

    .line 21
    new-instance p9, Landroidx/compose/foundation/lazy/staggeredgrid/d0$a;

    move-object p10, p0

    move-object p12, p3

    move-object p14, p4

    move p11, p7

    move-object p13, p8

    invoke-direct/range {p9 .. p14}, Landroidx/compose/foundation/lazy/staggeredgrid/d0$a;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/d0;ZLandroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/layout/g1;Landroidx/compose/foundation/lazy/staggeredgrid/v0;)V

    iput-object p9, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->s:Landroidx/compose/foundation/lazy/staggeredgrid/j0;

    .line 22
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->O()Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->t:Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    .line 23
    invoke-virtual {p4}, Landroidx/compose/foundation/lazy/staggeredgrid/v0;->b()[I

    move-result-object p1

    array-length p1, p1

    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->u:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/staggeredgrid/v0;JZLandroidx/compose/foundation/lazy/layout/g1;IJIIZILkotlinx/coroutines/r0;ZZLjava/util/List;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p20}, Landroidx/compose/foundation/lazy/staggeredgrid/d0;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/staggeredgrid/v0;JZLandroidx/compose/foundation/lazy/layout/g1;IJIIZILkotlinx/coroutines/r0;ZZLjava/util/List;Landroidx/compose/ui/graphics/f3;)V

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->k:I

    .line 3
    return v0
.end method

.method public final b()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/p;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->q:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->j:I

    .line 3
    return v0
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->e:J

    .line 3
    return-wide v0
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->i:J

    .line 3
    return-wide v0
.end method

.method public final f()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->n:Lkotlinx/coroutines/r0;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/ui/graphics/f3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->r:Landroidx/compose/ui/graphics/f3;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/foundation/lazy/staggeredgrid/q;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q;

    .line 3
    return-object v0
.end method

.method public final i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->u:I

    .line 3
    return v0
.end method

.method public final j()Landroidx/compose/foundation/lazy/staggeredgrid/b0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->t:Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    .line 3
    return-object v0
.end method

.method public final k(J)I
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0xffffffffL

    .line 6
    and-long/2addr v0, p1

    .line 7
    long-to-int v0, v0

    .line 8
    const/16 v1, 0x20

    .line 10
    shr-long/2addr p1, v1

    .line 11
    long-to-int p1, p1

    .line 12
    sub-int/2addr v0, p1

    .line 13
    const/4 p2, 0x1

    .line 14
    if-eq v0, p2, :cond_0

    .line 16
    const/4 p1, -0x2

    .line 17
    :cond_0
    return p1
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->h:I

    .line 3
    return v0
.end method

.method public final m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->m:I

    .line 3
    return v0
.end method

.method public final n()Landroidx/compose/foundation/lazy/layout/g1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->g:Landroidx/compose/foundation/lazy/layout/g1;

    .line 3
    return-object v0
.end method

.method public final o()Landroidx/compose/foundation/lazy/staggeredgrid/j0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->s:Landroidx/compose/foundation/lazy/staggeredgrid/j0;

    .line 3
    return-object v0
.end method

.method public final p()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->b:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final q()Landroidx/compose/foundation/lazy/staggeredgrid/v0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->d:Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 3
    return-object v0
.end method

.method public final r()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->l:Z

    .line 3
    return v0
.end method

.method public final s(Landroidx/compose/foundation/lazy/staggeredgrid/q;II)J
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/staggeredgrid/q;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/q;->d()Landroidx/compose/foundation/lazy/staggeredgrid/w0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/w0;->b(I)Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    iget p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->u:I

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p2, 0x1

    .line 15
    :goto_0
    if-eqz p1, :cond_1

    .line 17
    const/4 p3, 0x0

    .line 18
    :cond_1
    invoke-static {p3, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/d1;->b(II)J

    .line 21
    move-result-wide p1

    .line 22
    return-wide p1
.end method

.method public final t()Landroidx/compose/foundation/lazy/staggeredgrid/a1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    return-object v0
.end method

.method public final u(Landroidx/compose/foundation/lazy/staggeredgrid/q;I)Z
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/staggeredgrid/q;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/q;->d()Landroidx/compose/foundation/lazy/staggeredgrid/w0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/w0;->b(I)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final v(J)Z
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0xffffffffL

    .line 6
    and-long/2addr v0, p1

    .line 7
    long-to-int v0, v0

    .line 8
    const/16 v1, 0x20

    .line 10
    shr-long/2addr p1, v1

    .line 11
    long-to-int p1, p1

    .line 12
    sub-int/2addr v0, p1

    .line 13
    const/4 p1, 0x1

    .line 14
    if-eq v0, p1, :cond_0

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method public final w()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->o:Z

    .line 3
    return v0
.end method

.method public final x()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->p:Z

    .line 3
    return v0
.end method

.method public final y()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->f:Z

    .line 3
    return v0
.end method
