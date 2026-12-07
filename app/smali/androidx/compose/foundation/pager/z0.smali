.class public final Landroidx/compose/foundation/pager/z0;
.super Ljava/lang/Object;
.source "PagerMeasureResult.kt"

# interfaces
.implements Landroidx/compose/foundation/pager/l0;
.implements Landroidx/compose/ui/layout/g1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagerMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasureResult.kt\nandroidx/compose/foundation/pager/PagerMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,154:1\n30#2:155\n80#3:156\n35#4,5:157\n35#4,5:162\n35#4,5:167\n*S KotlinDebug\n*F\n+ 1 PagerMeasureResult.kt\nandroidx/compose/foundation/pager/PagerMeasureResult\n*L\n54#1:155\n54#1:156\n119#1:157,5\n120#1:162,5\n121#1:167,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u00080\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u00d1\u0001\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\u000e\u0008\u0002\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0008\u0002\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u0004\u0018\u00010\u00002\u0006\u0010%\u001a\u00020\u0006\u00a2\u0006\u0004\u0008&\u0010\'J\u0010\u0010)\u001a\u00020(H\u0096\u0001\u00a2\u0006\u0004\u0008)\u0010*R \u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102R\u001a\u0010\u0008\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00083\u00100\u001a\u0004\u00084\u00102R\u001a\u0010\t\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008&\u00100\u001a\u0004\u00083\u00102R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u0008+\u00107R\u001a\u0010\u000c\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00088\u00100\u001a\u0004\u00085\u00102R\u001a\u0010\r\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00089\u00100\u001a\u0004\u00088\u00102R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=R\u001a\u0010\u0010\u001a\u00020\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008>\u00100\u001a\u0004\u0008;\u00102R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008<\u0010?\u001a\u0004\u0008@\u0010AR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008B\u0010?\u001a\u0004\u0008C\u0010AR\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008D\u0010E\u001a\u0004\u0008F\u0010GR\u0017\u0010\u0015\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008C\u00100\u001a\u0004\u0008H\u00102R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008F\u0010;\u001a\u0004\u0008>\u0010=R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008I\u0010J\u001a\u0004\u0008K\u0010LR\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u0017\u0010\u001a\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008O\u0010;\u001a\u0004\u0008P\u0010=R\u001d\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008@\u0010,\u001a\u0004\u0008O\u0010.R\u001d\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008H\u0010,\u001a\u0004\u0008M\u0010.R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006\u00a2\u0006\u000c\n\u0004\u0008P\u0010Q\u001a\u0004\u0008D\u0010RR\u0017\u0010 \u001a\u00020\u001f8\u0006\u00a2\u0006\u000c\n\u0004\u0008S\u0010T\u001a\u0004\u0008I\u0010UR\u0017\u0010\"\u001a\u00020!8\u0006\u00a2\u0006\u000c\n\u0004\u0008V\u0010W\u001a\u0004\u0008B\u0010XR\u0014\u0010Z\u001a\u00020Y8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008/\u0010XR\u0014\u0010[\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u00102R\u0011\u0010\\\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010=R\u0014\u0010^\u001a\u00020\u00068\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008]\u00102R\u0014\u0010`\u001a\u00020\u00068\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008_\u00102R \u0010e\u001a\u000e\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020\u00060a8\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010dR\'\u0010k\u001a\u0015\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020(\u0018\u00010f\u00a2\u0006\u0002\u0008h8VX\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008i\u0010j\u00a8\u0006l"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/z0;",
        "Landroidx/compose/foundation/pager/l0;",
        "Landroidx/compose/ui/layout/g1;",
        "",
        "Landroidx/compose/foundation/pager/n;",
        "visiblePagesInfo",
        "",
        "pageSize",
        "pageSpacing",
        "afterContentPadding",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "viewportStartOffset",
        "viewportEndOffset",
        "",
        "reverseLayout",
        "beyondViewportPageCount",
        "firstVisiblePage",
        "currentPage",
        "",
        "currentPageOffsetFraction",
        "firstVisiblePageScrollOffset",
        "canScrollForward",
        "Landroidx/compose/foundation/gestures/snapping/o;",
        "snapPosition",
        "measureResult",
        "remeasureNeeded",
        "extraPagesBefore",
        "extraPagesAfter",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/c;",
        "childConstraints",
        "<init>",
        "(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "delta",
        "d",
        "(I)Landroidx/compose/foundation/pager/z0;",
        "",
        "y",
        "()V",
        "a",
        "Ljava/util/List;",
        "X",
        "()Ljava/util/List;",
        "b",
        "I",
        "U",
        "()I",
        "c",
        "Y",
        "e",
        "Landroidx/compose/foundation/gestures/u3;",
        "()Landroidx/compose/foundation/gestures/u3;",
        "f",
        "g",
        "h",
        "Z",
        "j",
        "()Z",
        "i",
        "Landroidx/compose/foundation/pager/n;",
        "r",
        "()Landroidx/compose/foundation/pager/n;",
        "k",
        "m",
        "l",
        "F",
        "n",
        "()F",
        "s",
        "o",
        "Landroidx/compose/foundation/gestures/snapping/o;",
        "V",
        "()Landroidx/compose/foundation/gestures/snapping/o;",
        "p",
        "Landroidx/compose/ui/layout/g1;",
        "q",
        "t",
        "Lkotlinx/coroutines/r0;",
        "()Lkotlinx/coroutines/r0;",
        "u",
        "Landroidx/compose/ui/unit/e;",
        "()Landroidx/compose/ui/unit/e;",
        "v",
        "J",
        "()J",
        "Landroidx/compose/ui/unit/v;",
        "viewportSize",
        "beforeContentPadding",
        "canScrollBackward",
        "getWidth",
        "width",
        "getHeight",
        "height",
        "",
        "Landroidx/compose/ui/layout/a;",
        "w",
        "()Ljava/util/Map;",
        "alignmentLines",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/f3;",
        "Lkotlin/ExtensionFunctionType;",
        "x",
        "()Lkotlin/jvm/functions/Function1;",
        "rulers",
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
        "SMAP\nPagerMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasureResult.kt\nandroidx/compose/foundation/pager/PagerMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,154:1\n30#2:155\n80#3:156\n35#4,5:157\n35#4,5:162\n35#4,5:167\n*S KotlinDebug\n*F\n+ 1 PagerMeasureResult.kt\nandroidx/compose/foundation/pager/PagerMeasureResult\n*L\n54#1:155\n54#1:156\n119#1:157,5\n120#1:162,5\n121#1:167,5\n*E\n"
    }
.end annotation


# static fields
.field public static final w:I = 0x8


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private final c:I

.field private final d:I

.field private final e:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:I

.field private final g:I

.field private final h:Z

.field private final i:I

.field private final j:Landroidx/compose/foundation/pager/n;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:Landroidx/compose/foundation/pager/n;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final l:F

.field private final m:I

.field private final n:Z

.field private final o:Landroidx/compose/foundation/gestures/snapping/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Landroidx/compose/ui/layout/g1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Z

.field private final r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final v:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;III",
            "Landroidx/compose/foundation/gestures/u3;",
            "IIZI",
            "Landroidx/compose/foundation/pager/n;",
            "Landroidx/compose/foundation/pager/n;",
            "FIZ",
            "Landroidx/compose/foundation/gestures/snapping/o;",
            "Landroidx/compose/ui/layout/g1;",
            "Z",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/ui/unit/e;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/pager/z0;->a:Ljava/util/List;

    .line 4
    iput p2, p0, Landroidx/compose/foundation/pager/z0;->b:I

    .line 5
    iput p3, p0, Landroidx/compose/foundation/pager/z0;->c:I

    .line 6
    iput p4, p0, Landroidx/compose/foundation/pager/z0;->d:I

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/pager/z0;->e:Landroidx/compose/foundation/gestures/u3;

    .line 8
    iput p6, p0, Landroidx/compose/foundation/pager/z0;->f:I

    .line 9
    iput p7, p0, Landroidx/compose/foundation/pager/z0;->g:I

    .line 10
    iput-boolean p8, p0, Landroidx/compose/foundation/pager/z0;->h:Z

    .line 11
    iput p9, p0, Landroidx/compose/foundation/pager/z0;->i:I

    .line 12
    iput-object p10, p0, Landroidx/compose/foundation/pager/z0;->j:Landroidx/compose/foundation/pager/n;

    .line 13
    iput-object p11, p0, Landroidx/compose/foundation/pager/z0;->k:Landroidx/compose/foundation/pager/n;

    .line 14
    iput p12, p0, Landroidx/compose/foundation/pager/z0;->l:F

    .line 15
    iput p13, p0, Landroidx/compose/foundation/pager/z0;->m:I

    .line 16
    iput-boolean p14, p0, Landroidx/compose/foundation/pager/z0;->n:Z

    .line 17
    iput-object p15, p0, Landroidx/compose/foundation/pager/z0;->o:Landroidx/compose/foundation/gestures/snapping/o;

    move-object/from16 p1, p16

    .line 18
    iput-object p1, p0, Landroidx/compose/foundation/pager/z0;->p:Landroidx/compose/ui/layout/g1;

    move/from16 p1, p17

    .line 19
    iput-boolean p1, p0, Landroidx/compose/foundation/pager/z0;->q:Z

    move-object/from16 p1, p18

    .line 20
    iput-object p1, p0, Landroidx/compose/foundation/pager/z0;->r:Ljava/util/List;

    move-object/from16 p1, p19

    .line 21
    iput-object p1, p0, Landroidx/compose/foundation/pager/z0;->s:Ljava/util/List;

    move-object/from16 p1, p20

    .line 22
    iput-object p1, p0, Landroidx/compose/foundation/pager/z0;->t:Lkotlinx/coroutines/r0;

    move-object/from16 p1, p21

    .line 23
    iput-object p1, p0, Landroidx/compose/foundation/pager/z0;->u:Landroidx/compose/ui/unit/e;

    move-wide/from16 p1, p22

    .line 24
    iput-wide p1, p0, Landroidx/compose/foundation/pager/z0;->v:J

    return-void
.end method

.method public constructor <init>(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 25

    .prologue
    const/high16 v0, 0x20000

    and-int v0, p24, v0

    if-eqz v0, :cond_0

    .line 25
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    move-object/from16 v19, v0

    goto :goto_0

    :cond_0
    move-object/from16 v19, p18

    :goto_0
    const/high16 v0, 0x40000

    and-int v0, p24, v0

    if-eqz v0, :cond_1

    .line 26
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    move-object/from16 v20, v0

    :goto_1
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move/from16 v13, p12

    move/from16 v14, p13

    move/from16 v15, p14

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    move/from16 v18, p17

    move-object/from16 v21, p20

    move-object/from16 v22, p21

    move-wide/from16 v23, p22

    goto :goto_2

    :cond_1
    move-object/from16 v20, p19

    goto :goto_1

    .line 27
    :goto_2
    invoke-direct/range {v1 .. v24}, Landroidx/compose/foundation/pager/z0;-><init>(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;J)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p23}, Landroidx/compose/foundation/pager/z0;-><init>(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;J)V

    return-void
.end method


# virtual methods
.method public U()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/z0;->b:I

    .line 3
    return v0
.end method

.method public V()Landroidx/compose/foundation/gestures/snapping/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->o:Landroidx/compose/foundation/gestures/snapping/o;

    .line 3
    return-object v0
.end method

.method public X()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->a:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public Y()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/z0;->c:I

    .line 3
    return v0
.end method

.method public Z()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/z0;->i:I

    .line 3
    return v0
.end method

.method public a()Landroidx/compose/foundation/gestures/u3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->e:Landroidx/compose/foundation/gestures/u3;

    .line 3
    return-object v0
.end method

.method public b()J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->p:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/pager/z0;->p:Landroidx/compose/ui/layout/g1;

    .line 9
    invoke-interface {v1}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 12
    move-result v1

    .line 13
    int-to-long v2, v0

    .line 14
    const/16 v0, 0x20

    .line 16
    shl-long/2addr v2, v0

    .line 17
    int-to-long v0, v1

    .line 18
    const-wide v4, 0xffffffffL

    .line 23
    and-long/2addr v0, v4

    .line 24
    or-long/2addr v0, v2

    .line 25
    return-wide v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/z0;->d:I

    .line 3
    return v0
.end method

.method public final d(I)Landroidx/compose/foundation/pager/z0;
    .locals 31
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    iget v2, v0, Landroidx/compose/foundation/pager/z0;->b:I

    .line 7
    iget v3, v0, Landroidx/compose/foundation/pager/z0;->c:I

    .line 9
    add-int/2addr v2, v3

    .line 10
    iget-boolean v3, v0, Landroidx/compose/foundation/pager/z0;->q:Z

    .line 12
    const/4 v4, 0x0

    .line 13
    if-nez v3, :cond_8

    .line 15
    iget-object v3, v0, Landroidx/compose/foundation/pager/z0;->a:Ljava/util/List;

    .line 17
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_8

    .line 23
    iget-object v3, v0, Landroidx/compose/foundation/pager/z0;->j:Landroidx/compose/foundation/pager/n;

    .line 25
    if-eqz v3, :cond_8

    .line 27
    iget v3, v0, Landroidx/compose/foundation/pager/z0;->m:I

    .line 29
    sub-int/2addr v3, v1

    .line 30
    if-ltz v3, :cond_8

    .line 32
    if-ge v3, v2, :cond_8

    .line 34
    if-eqz v2, :cond_0

    .line 36
    int-to-float v3, v1

    .line 37
    int-to-float v5, v2

    .line 38
    div-float/2addr v3, v5

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v3, 0x0

    .line 41
    :goto_0
    iget v5, v0, Landroidx/compose/foundation/pager/z0;->l:F

    .line 43
    sub-float/2addr v5, v3

    .line 44
    iget-object v6, v0, Landroidx/compose/foundation/pager/z0;->k:Landroidx/compose/foundation/pager/n;

    .line 46
    if-eqz v6, :cond_8

    .line 48
    const/high16 v6, 0x3f000000    # 0.5f

    .line 50
    cmpl-float v6, v5, v6

    .line 52
    if-gez v6, :cond_8

    .line 54
    const/high16 v6, -0x41000000    # -0.5f

    .line 56
    cmpg-float v5, v5, v6

    .line 58
    if-gtz v5, :cond_1

    .line 60
    goto/16 :goto_7

    .line 62
    :cond_1
    iget-object v5, v0, Landroidx/compose/foundation/pager/z0;->a:Ljava/util/List;

    .line 64
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Landroidx/compose/foundation/pager/n;

    .line 70
    iget-object v6, v0, Landroidx/compose/foundation/pager/z0;->a:Ljava/util/List;

    .line 72
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 75
    move-result-object v6

    .line 76
    check-cast v6, Landroidx/compose/foundation/pager/n;

    .line 78
    if-gez v1, :cond_2

    .line 80
    invoke-virtual {v5}, Landroidx/compose/foundation/pager/n;->b()I

    .line 83
    move-result v5

    .line 84
    add-int/2addr v5, v2

    .line 85
    iget v7, v0, Landroidx/compose/foundation/pager/z0;->f:I

    .line 87
    sub-int/2addr v5, v7

    .line 88
    invoke-virtual {v6}, Landroidx/compose/foundation/pager/n;->b()I

    .line 91
    move-result v6

    .line 92
    add-int/2addr v6, v2

    .line 93
    iget v2, v0, Landroidx/compose/foundation/pager/z0;->g:I

    .line 95
    sub-int/2addr v6, v2

    .line 96
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 99
    move-result v2

    .line 100
    neg-int v5, v1

    .line 101
    if-le v2, v5, :cond_8

    .line 103
    goto :goto_1

    .line 104
    :cond_2
    iget v2, v0, Landroidx/compose/foundation/pager/z0;->f:I

    .line 106
    invoke-virtual {v5}, Landroidx/compose/foundation/pager/n;->b()I

    .line 109
    move-result v5

    .line 110
    sub-int/2addr v2, v5

    .line 111
    iget v5, v0, Landroidx/compose/foundation/pager/z0;->g:I

    .line 113
    invoke-virtual {v6}, Landroidx/compose/foundation/pager/n;->b()I

    .line 116
    move-result v6

    .line 117
    sub-int/2addr v5, v6

    .line 118
    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    .line 121
    move-result v2

    .line 122
    if-le v2, v1, :cond_8

    .line 124
    :goto_1
    iget-object v2, v0, Landroidx/compose/foundation/pager/z0;->a:Ljava/util/List;

    .line 126
    move-object v4, v2

    .line 127
    check-cast v4, Ljava/util/Collection;

    .line 129
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 132
    move-result v4

    .line 133
    const/4 v6, 0x0

    .line 134
    :goto_2
    if-ge v6, v4, :cond_3

    .line 136
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 139
    move-result-object v7

    .line 140
    check-cast v7, Landroidx/compose/foundation/pager/n;

    .line 142
    invoke-virtual {v7, v1}, Landroidx/compose/foundation/pager/n;->a(I)V

    .line 145
    add-int/lit8 v6, v6, 0x1

    .line 147
    goto :goto_2

    .line 148
    :cond_3
    iget-object v2, v0, Landroidx/compose/foundation/pager/z0;->r:Ljava/util/List;

    .line 150
    move-object v4, v2

    .line 151
    check-cast v4, Ljava/util/Collection;

    .line 153
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 156
    move-result v4

    .line 157
    const/4 v6, 0x0

    .line 158
    :goto_3
    if-ge v6, v4, :cond_4

    .line 160
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 163
    move-result-object v7

    .line 164
    check-cast v7, Landroidx/compose/foundation/pager/n;

    .line 166
    invoke-virtual {v7, v1}, Landroidx/compose/foundation/pager/n;->a(I)V

    .line 169
    add-int/lit8 v6, v6, 0x1

    .line 171
    goto :goto_3

    .line 172
    :cond_4
    iget-object v2, v0, Landroidx/compose/foundation/pager/z0;->s:Ljava/util/List;

    .line 174
    move-object v4, v2

    .line 175
    check-cast v4, Ljava/util/Collection;

    .line 177
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 180
    move-result v4

    .line 181
    const/4 v6, 0x0

    .line 182
    :goto_4
    if-ge v6, v4, :cond_5

    .line 184
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 187
    move-result-object v7

    .line 188
    check-cast v7, Landroidx/compose/foundation/pager/n;

    .line 190
    invoke-virtual {v7, v1}, Landroidx/compose/foundation/pager/n;->a(I)V

    .line 193
    add-int/lit8 v6, v6, 0x1

    .line 195
    goto :goto_4

    .line 196
    :cond_5
    new-instance v7, Landroidx/compose/foundation/pager/z0;

    .line 198
    iget-object v8, v0, Landroidx/compose/foundation/pager/z0;->a:Ljava/util/List;

    .line 200
    iget v9, v0, Landroidx/compose/foundation/pager/z0;->b:I

    .line 202
    iget v10, v0, Landroidx/compose/foundation/pager/z0;->c:I

    .line 204
    iget v11, v0, Landroidx/compose/foundation/pager/z0;->d:I

    .line 206
    iget-object v12, v0, Landroidx/compose/foundation/pager/z0;->e:Landroidx/compose/foundation/gestures/u3;

    .line 208
    iget v13, v0, Landroidx/compose/foundation/pager/z0;->f:I

    .line 210
    iget v14, v0, Landroidx/compose/foundation/pager/z0;->g:I

    .line 212
    iget-boolean v15, v0, Landroidx/compose/foundation/pager/z0;->h:Z

    .line 214
    iget v2, v0, Landroidx/compose/foundation/pager/z0;->i:I

    .line 216
    iget-object v4, v0, Landroidx/compose/foundation/pager/z0;->j:Landroidx/compose/foundation/pager/n;

    .line 218
    iget-object v6, v0, Landroidx/compose/foundation/pager/z0;->k:Landroidx/compose/foundation/pager/n;

    .line 220
    iget v5, v0, Landroidx/compose/foundation/pager/z0;->l:F

    .line 222
    sub-float v19, v5, v3

    .line 224
    iget v3, v0, Landroidx/compose/foundation/pager/z0;->m:I

    .line 226
    sub-int v20, v3, v1

    .line 228
    iget-boolean v3, v0, Landroidx/compose/foundation/pager/z0;->n:Z

    .line 230
    if-nez v3, :cond_7

    .line 232
    if-lez v1, :cond_6

    .line 234
    goto :goto_5

    .line 235
    :cond_6
    const/16 v21, 0x0

    .line 237
    goto :goto_6

    .line 238
    :cond_7
    :goto_5
    const/4 v5, 0x1

    .line 239
    move/from16 v21, v5

    .line 241
    :goto_6
    iget-object v1, v0, Landroidx/compose/foundation/pager/z0;->o:Landroidx/compose/foundation/gestures/snapping/o;

    .line 243
    iget-object v3, v0, Landroidx/compose/foundation/pager/z0;->p:Landroidx/compose/ui/layout/g1;

    .line 245
    iget-boolean v5, v0, Landroidx/compose/foundation/pager/z0;->q:Z

    .line 247
    move-object/from16 v22, v1

    .line 249
    iget-object v1, v0, Landroidx/compose/foundation/pager/z0;->r:Ljava/util/List;

    .line 251
    move-object/from16 v25, v1

    .line 253
    iget-object v1, v0, Landroidx/compose/foundation/pager/z0;->s:Ljava/util/List;

    .line 255
    move-object/from16 v26, v1

    .line 257
    iget-object v1, v0, Landroidx/compose/foundation/pager/z0;->t:Lkotlinx/coroutines/r0;

    .line 259
    move-object/from16 v27, v1

    .line 261
    iget-object v1, v0, Landroidx/compose/foundation/pager/z0;->u:Landroidx/compose/ui/unit/e;

    .line 263
    move-object/from16 v28, v1

    .line 265
    move/from16 v16, v2

    .line 267
    iget-wide v1, v0, Landroidx/compose/foundation/pager/z0;->v:J

    .line 269
    move-wide/from16 v29, v1

    .line 271
    move-object/from16 v23, v3

    .line 273
    move-object/from16 v17, v4

    .line 275
    move/from16 v24, v5

    .line 277
    move-object/from16 v18, v6

    .line 279
    invoke-direct/range {v7 .. v30}, Landroidx/compose/foundation/pager/z0;-><init>(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;J)V

    .line 282
    return-object v7

    .line 283
    :cond_8
    :goto_7
    return-object v4
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/z0;->f:I

    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/z0;->g:I

    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/z0;->f:I

    .line 3
    neg-int v0, v0

    .line 4
    return v0
.end method

.method public getHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->p:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getWidth()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->p:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final h()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->j:Landroidx/compose/foundation/pager/n;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/n;->getIndex()I

    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-nez v0, :cond_2

    .line 14
    iget v0, p0, Landroidx/compose/foundation/pager/z0;->m:I

    .line 16
    if-eqz v0, :cond_1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    return v1

    .line 20
    :cond_2
    :goto_1
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method public final i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/z0;->n:Z

    .line 3
    return v0
.end method

.method public j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/z0;->h:Z

    .line 3
    return v0
.end method

.method public final k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/pager/z0;->v:J

    .line 3
    return-wide v0
.end method

.method public final l()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->t:Lkotlinx/coroutines/r0;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/compose/foundation/pager/n;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->k:Landroidx/compose/foundation/pager/n;

    .line 3
    return-object v0
.end method

.method public final n()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/z0;->l:F

    .line 3
    return v0
.end method

.method public final o()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->u:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final p()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->s:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final q()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->r:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final r()Landroidx/compose/foundation/pager/n;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->j:Landroidx/compose/foundation/pager/n;

    .line 3
    return-object v0
.end method

.method public final s()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/pager/z0;->m:I

    .line 3
    return v0
.end method

.method public final t()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/z0;->q:Z

    .line 3
    return v0
.end method

.method public w()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->p:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public x()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/layout/f3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->p:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->x()Lkotlin/jvm/functions/Function1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public y()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/z0;->p:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->y()V

    .line 6
    return-void
.end method
