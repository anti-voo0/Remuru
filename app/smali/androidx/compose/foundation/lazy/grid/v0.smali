.class public final Landroidx/compose/foundation/lazy/grid/v0;
.super Ljava/lang/Object;
.source "LazyGridMeasureResult.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/grid/o0;
.implements Landroidx/compose/ui/layout/g1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasureResult.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,165:1\n30#2:166\n80#3:167\n35#4,5:168\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasureResult.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureResult\n*L\n78#1:166\n78#1:167\n135#1:168,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0002\n\u0002\u0008-\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u00f7\u0001\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u000c\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u00123\u0010\u001a\u001a/\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u0016\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u0013\u0012!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u001b\u0012\u0004\u0012\u00020\u00050\u0013\u0012\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u0017\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\u0006\u0010!\u001a\u00020\u0005\u0012\u0006\u0010\"\u001a\u00020\u0007\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010%\u001a\u00020\u0005\u0012\u0006\u0010&\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\'\u0010(J\u001f\u0010+\u001a\u0004\u0018\u00010\u00002\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0007\u00a2\u0006\u0004\u0008+\u0010,J\u0010\u0010.\u001a\u00020-H\u0096\u0001\u00a2\u0006\u0004\u0008.\u0010/R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u00084\u00105\u001a\u0004\u00086\u00107R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u00088\u00109\u001a\u0004\u0008:\u0010;R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008<\u0010=\u001a\u0004\u0008>\u0010?R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0017\u0010\u000c\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008B\u0010=\u001a\u0004\u0008C\u0010?R\u0017\u0010\r\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008D\u00109\u001a\u0004\u0008E\u0010;R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008F\u0010G\u001a\u0004\u0008H\u0010IR\u0017\u0010\u0011\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010MR\u0017\u0010\u0012\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008N\u00105\u001a\u0004\u0008O\u00107RD\u0010\u001a\u001a/\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u0016\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010SR2\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u001b\u0012\u0004\u0012\u00020\u00050\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010Q\u001a\u0004\u0008T\u0010SR \u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u00178\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008U\u0010V\u001a\u0004\u0008J\u0010WR\u001a\u0010\u001f\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008:\u00105\u001a\u0004\u0008@\u00107R\u001a\u0010 \u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008>\u00105\u001a\u0004\u0008B\u00107R\u001a\u0010!\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008H\u00105\u001a\u0004\u0008<\u00107R\u001a\u0010\"\u001a\u00020\u00078\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008L\u00109\u001a\u0004\u0008N\u0010;R\u001a\u0010$\u001a\u00020#8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00082\u0010X\u001a\u0004\u00080\u0010YR\u001a\u0010%\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00086\u00105\u001a\u0004\u00088\u00107R\u001a\u0010&\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008T\u00105\u001a\u0004\u0008F\u00107R\u0011\u0010Z\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010;R\u0014\u0010]\u001a\u00020[8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00084\u0010\\R\u0014\u0010^\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008D\u00107R\u0014\u0010_\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008P\u00107R\u0014\u0010a\u001a\u00020\u00058\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008`\u00107R\u0014\u0010c\u001a\u00020\u00058\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008b\u00107R \u0010h\u001a\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\u00050d8\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010gR\'\u0010l\u001a\u0015\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020-\u0018\u00010\u0013\u00a2\u0006\u0002\u0008j8VX\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010S\u00a8\u0006m"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/grid/v0;",
        "Landroidx/compose/foundation/lazy/grid/o0;",
        "Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/foundation/lazy/grid/z0;",
        "firstVisibleLine",
        "",
        "firstVisibleLineScrollOffset",
        "",
        "canScrollForward",
        "",
        "consumedScroll",
        "measureResult",
        "scrollBackAmount",
        "remeasureNeeded",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "slotsPerLine",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "line",
        "",
        "Lkotlin/Pair;",
        "Landroidx/compose/ui/unit/c;",
        "prefetchInfoRetriever",
        "itemIndex",
        "lineIndexProvider",
        "Landroidx/compose/foundation/lazy/grid/w0;",
        "visibleItemsInfo",
        "viewportStartOffset",
        "viewportEndOffset",
        "totalItemsCount",
        "reverseLayout",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "afterContentPadding",
        "mainAxisItemSpacing",
        "<init>",
        "(Landroidx/compose/foundation/lazy/grid/z0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;II)V",
        "delta",
        "updateAnimations",
        "l",
        "(IZ)Landroidx/compose/foundation/lazy/grid/v0;",
        "",
        "y",
        "()V",
        "a",
        "Landroidx/compose/foundation/lazy/grid/z0;",
        "r",
        "()Landroidx/compose/foundation/lazy/grid/z0;",
        "b",
        "I",
        "s",
        "()I",
        "c",
        "Z",
        "n",
        "()Z",
        "d",
        "F",
        "o",
        "()F",
        "e",
        "Landroidx/compose/ui/layout/g1;",
        "f",
        "z",
        "g",
        "v",
        "h",
        "Lkotlinx/coroutines/r0;",
        "p",
        "()Lkotlinx/coroutines/r0;",
        "i",
        "Landroidx/compose/ui/unit/e;",
        "q",
        "()Landroidx/compose/ui/unit/e;",
        "j",
        "A",
        "k",
        "Lkotlin/jvm/functions/Function1;",
        "u",
        "()Lkotlin/jvm/functions/Function1;",
        "t",
        "m",
        "Ljava/util/List;",
        "()Ljava/util/List;",
        "Landroidx/compose/foundation/gestures/u3;",
        "()Landroidx/compose/foundation/gestures/u3;",
        "canScrollBackward",
        "Landroidx/compose/ui/unit/v;",
        "()J",
        "viewportSize",
        "beforeContentPadding",
        "maxSpan",
        "getWidth",
        "width",
        "getHeight",
        "height",
        "",
        "Landroidx/compose/ui/layout/a;",
        "w",
        "()Ljava/util/Map;",
        "alignmentLines",
        "Landroidx/compose/ui/layout/f3;",
        "Lkotlin/ExtensionFunctionType;",
        "x",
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
        "SMAP\nLazyGridMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasureResult.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,165:1\n30#2:166\n80#3:167\n35#4,5:168\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasureResult.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureResult\n*L\n78#1:166\n78#1:167\n135#1:168,5\n*E\n"
    }
.end annotation


# static fields
.field public static final u:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/grid/z0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final b:I

.field private final c:Z

.field private final d:F

.field private final e:Landroidx/compose/ui/layout/g1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:F

.field private final g:Z

.field private final h:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:I

.field private final k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Landroidx/compose/ui/unit/c;",
            ">;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:I

.field private final o:I

.field private final p:I

.field private final q:Z

.field private final r:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:I

.field private final t:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/lazy/grid/z0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;II)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/grid/z0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/layout/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p13    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p18    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/grid/z0;",
            "IZF",
            "Landroidx/compose/ui/layout/g1;",
            "FZ",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/ui/unit/e;",
            "I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Landroidx/compose/ui/unit/c;",
            ">;>;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;IIIZ",
            "Landroidx/compose/foundation/gestures/u3;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/v0;->a:Landroidx/compose/foundation/lazy/grid/z0;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/grid/v0;->b:I

    .line 8
    iput-boolean p3, p0, Landroidx/compose/foundation/lazy/grid/v0;->c:Z

    .line 10
    iput p4, p0, Landroidx/compose/foundation/lazy/grid/v0;->d:F

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/lazy/grid/v0;->e:Landroidx/compose/ui/layout/g1;

    .line 14
    iput p6, p0, Landroidx/compose/foundation/lazy/grid/v0;->f:F

    .line 16
    iput-boolean p7, p0, Landroidx/compose/foundation/lazy/grid/v0;->g:Z

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/lazy/grid/v0;->h:Lkotlinx/coroutines/r0;

    .line 20
    iput-object p9, p0, Landroidx/compose/foundation/lazy/grid/v0;->i:Landroidx/compose/ui/unit/e;

    .line 22
    iput p10, p0, Landroidx/compose/foundation/lazy/grid/v0;->j:I

    .line 24
    iput-object p11, p0, Landroidx/compose/foundation/lazy/grid/v0;->k:Lkotlin/jvm/functions/Function1;

    .line 26
    iput-object p12, p0, Landroidx/compose/foundation/lazy/grid/v0;->l:Lkotlin/jvm/functions/Function1;

    .line 28
    iput-object p13, p0, Landroidx/compose/foundation/lazy/grid/v0;->m:Ljava/util/List;

    .line 30
    iput p14, p0, Landroidx/compose/foundation/lazy/grid/v0;->n:I

    .line 32
    iput p15, p0, Landroidx/compose/foundation/lazy/grid/v0;->o:I

    .line 34
    move/from16 p1, p16

    .line 36
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/v0;->p:I

    .line 38
    move/from16 p1, p17

    .line 40
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/grid/v0;->q:Z

    .line 42
    move-object/from16 p1, p18

    .line 44
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/v0;->r:Landroidx/compose/foundation/gestures/u3;

    .line 46
    move/from16 p1, p19

    .line 48
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/v0;->s:I

    .line 50
    move/from16 p1, p20

    .line 52
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/v0;->t:I

    .line 54
    return-void
.end method


# virtual methods
.method public final A()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->j:I

    .line 3
    return v0
.end method

.method public a()Landroidx/compose/foundation/gestures/u3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->r:Landroidx/compose/foundation/gestures/u3;

    .line 3
    return-object v0
.end method

.method public b()J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->e:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/v0;->e:Landroidx/compose/ui/layout/g1;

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
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->s:I

    .line 3
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->p:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->n:I

    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->o:I

    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->n:I

    .line 3
    neg-int v0, v0

    .line 4
    return v0
.end method

.method public getHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->e:Landroidx/compose/ui/layout/g1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->e:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->t:I

    .line 3
    return v0
.end method

.method public i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->m:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->q:Z

    .line 3
    return v0
.end method

.method public k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->j:I

    .line 3
    return v0
.end method

.method public final l(IZ)Landroidx/compose/foundation/lazy/grid/v0;
    .locals 27
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    iget-boolean v2, v0, Landroidx/compose/foundation/lazy/grid/v0;->g:Z

    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_5

    .line 10
    iget-object v2, v0, Landroidx/compose/foundation/lazy/grid/v0;->m:Ljava/util/List;

    .line 12
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_5

    .line 18
    iget-object v2, v0, Landroidx/compose/foundation/lazy/grid/v0;->a:Landroidx/compose/foundation/lazy/grid/z0;

    .line 20
    if-eqz v2, :cond_5

    .line 22
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/grid/z0;->d()I

    .line 25
    move-result v2

    .line 26
    iget v4, v0, Landroidx/compose/foundation/lazy/grid/v0;->b:I

    .line 28
    sub-int/2addr v4, v1

    .line 29
    if-ltz v4, :cond_5

    .line 31
    if-ge v4, v2, :cond_5

    .line 33
    iget-object v2, v0, Landroidx/compose/foundation/lazy/grid/v0;->m:Ljava/util/List;

    .line 35
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Landroidx/compose/foundation/lazy/grid/w0;

    .line 41
    iget-object v4, v0, Landroidx/compose/foundation/lazy/grid/v0;->m:Ljava/util/List;

    .line 43
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Landroidx/compose/foundation/lazy/grid/w0;

    .line 49
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/grid/w0;->g()Z

    .line 52
    move-result v5

    .line 53
    if-nez v5, :cond_5

    .line 55
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/grid/w0;->g()Z

    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_0

    .line 61
    goto/16 :goto_5

    .line 63
    :cond_0
    if-gez v1, :cond_1

    .line 65
    iget-object v5, v0, Landroidx/compose/foundation/lazy/grid/v0;->r:Landroidx/compose/foundation/gestures/u3;

    .line 67
    invoke-static {v2, v5}, Landroidx/compose/foundation/gestures/snapping/e;->d(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 70
    move-result v5

    .line 71
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/grid/w0;->n()I

    .line 74
    move-result v2

    .line 75
    add-int/2addr v2, v5

    .line 76
    iget v5, v0, Landroidx/compose/foundation/lazy/grid/v0;->n:I

    .line 78
    sub-int/2addr v2, v5

    .line 79
    iget-object v5, v0, Landroidx/compose/foundation/lazy/grid/v0;->r:Landroidx/compose/foundation/gestures/u3;

    .line 81
    invoke-static {v4, v5}, Landroidx/compose/foundation/gestures/snapping/e;->d(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 84
    move-result v5

    .line 85
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/grid/w0;->n()I

    .line 88
    move-result v4

    .line 89
    add-int/2addr v4, v5

    .line 90
    iget v5, v0, Landroidx/compose/foundation/lazy/grid/v0;->o:I

    .line 92
    sub-int/2addr v4, v5

    .line 93
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 96
    move-result v2

    .line 97
    neg-int v4, v1

    .line 98
    if-le v2, v4, :cond_5

    .line 100
    goto :goto_0

    .line 101
    :cond_1
    iget v5, v0, Landroidx/compose/foundation/lazy/grid/v0;->n:I

    .line 103
    iget-object v6, v0, Landroidx/compose/foundation/lazy/grid/v0;->r:Landroidx/compose/foundation/gestures/u3;

    .line 105
    invoke-static {v2, v6}, Landroidx/compose/foundation/gestures/snapping/e;->d(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 108
    move-result v2

    .line 109
    sub-int/2addr v5, v2

    .line 110
    iget v2, v0, Landroidx/compose/foundation/lazy/grid/v0;->o:I

    .line 112
    iget-object v6, v0, Landroidx/compose/foundation/lazy/grid/v0;->r:Landroidx/compose/foundation/gestures/u3;

    .line 114
    invoke-static {v4, v6}, Landroidx/compose/foundation/gestures/snapping/e;->d(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 117
    move-result v4

    .line 118
    sub-int/2addr v2, v4

    .line 119
    invoke-static {v5, v2}, Ljava/lang/Math;->min(II)I

    .line 122
    move-result v2

    .line 123
    if-le v2, v1, :cond_5

    .line 125
    :goto_0
    iget-object v2, v0, Landroidx/compose/foundation/lazy/grid/v0;->m:Ljava/util/List;

    .line 127
    move-object v3, v2

    .line 128
    check-cast v3, Ljava/util/Collection;

    .line 130
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 133
    move-result v3

    .line 134
    const/4 v4, 0x0

    .line 135
    move v5, v4

    .line 136
    :goto_1
    if-ge v5, v3, :cond_2

    .line 138
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    move-result-object v6

    .line 142
    check-cast v6, Landroidx/compose/foundation/lazy/grid/w0;

    .line 144
    move/from16 v7, p2

    .line 146
    invoke-virtual {v6, v1, v7}, Landroidx/compose/foundation/lazy/grid/w0;->m(IZ)V

    .line 149
    add-int/lit8 v5, v5, 0x1

    .line 151
    goto :goto_1

    .line 152
    :cond_2
    iget-object v7, v0, Landroidx/compose/foundation/lazy/grid/v0;->a:Landroidx/compose/foundation/lazy/grid/z0;

    .line 154
    iget v2, v0, Landroidx/compose/foundation/lazy/grid/v0;->b:I

    .line 156
    sub-int v8, v2, v1

    .line 158
    iget-boolean v2, v0, Landroidx/compose/foundation/lazy/grid/v0;->c:Z

    .line 160
    if-nez v2, :cond_4

    .line 162
    if-lez v1, :cond_3

    .line 164
    goto :goto_3

    .line 165
    :cond_3
    :goto_2
    move v9, v4

    .line 166
    goto :goto_4

    .line 167
    :cond_4
    :goto_3
    const/4 v4, 0x1

    .line 168
    goto :goto_2

    .line 169
    :goto_4
    int-to-float v10, v1

    .line 170
    iget v12, v0, Landroidx/compose/foundation/lazy/grid/v0;->f:F

    .line 172
    iget-object v11, v0, Landroidx/compose/foundation/lazy/grid/v0;->e:Landroidx/compose/ui/layout/g1;

    .line 174
    iget-boolean v13, v0, Landroidx/compose/foundation/lazy/grid/v0;->g:Z

    .line 176
    iget-object v14, v0, Landroidx/compose/foundation/lazy/grid/v0;->h:Lkotlinx/coroutines/r0;

    .line 178
    iget-object v15, v0, Landroidx/compose/foundation/lazy/grid/v0;->i:Landroidx/compose/ui/unit/e;

    .line 180
    iget v1, v0, Landroidx/compose/foundation/lazy/grid/v0;->j:I

    .line 182
    iget-object v2, v0, Landroidx/compose/foundation/lazy/grid/v0;->k:Lkotlin/jvm/functions/Function1;

    .line 184
    iget-object v3, v0, Landroidx/compose/foundation/lazy/grid/v0;->l:Lkotlin/jvm/functions/Function1;

    .line 186
    iget-object v4, v0, Landroidx/compose/foundation/lazy/grid/v0;->m:Ljava/util/List;

    .line 188
    iget v5, v0, Landroidx/compose/foundation/lazy/grid/v0;->n:I

    .line 190
    iget v6, v0, Landroidx/compose/foundation/lazy/grid/v0;->o:I

    .line 192
    move/from16 v16, v1

    .line 194
    iget v1, v0, Landroidx/compose/foundation/lazy/grid/v0;->p:I

    .line 196
    move/from16 v22, v1

    .line 198
    iget-boolean v1, v0, Landroidx/compose/foundation/lazy/grid/v0;->q:Z

    .line 200
    move/from16 v23, v1

    .line 202
    iget-object v1, v0, Landroidx/compose/foundation/lazy/grid/v0;->r:Landroidx/compose/foundation/gestures/u3;

    .line 204
    move-object/from16 v24, v1

    .line 206
    iget v1, v0, Landroidx/compose/foundation/lazy/grid/v0;->s:I

    .line 208
    move/from16 v25, v1

    .line 210
    iget v1, v0, Landroidx/compose/foundation/lazy/grid/v0;->t:I

    .line 212
    move/from16 v21, v6

    .line 214
    new-instance v6, Landroidx/compose/foundation/lazy/grid/v0;

    .line 216
    move/from16 v26, v1

    .line 218
    move-object/from16 v17, v2

    .line 220
    move-object/from16 v18, v3

    .line 222
    move-object/from16 v19, v4

    .line 224
    move/from16 v20, v5

    .line 226
    invoke-direct/range {v6 .. v26}, Landroidx/compose/foundation/lazy/grid/v0;-><init>(Landroidx/compose/foundation/lazy/grid/z0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;II)V

    .line 229
    return-object v6

    .line 230
    :cond_5
    :goto_5
    return-object v3
.end method

.method public final m()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->a:Landroidx/compose/foundation/lazy/grid/z0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/z0;->a()I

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
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->b:I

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

.method public final n()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->c:Z

    .line 3
    return v0
.end method

.method public final o()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->d:F

    .line 3
    return v0
.end method

.method public final p()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->h:Lkotlinx/coroutines/r0;

    .line 3
    return-object v0
.end method

.method public final q()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->i:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final r()Landroidx/compose/foundation/lazy/grid/z0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->a:Landroidx/compose/foundation/lazy/grid/z0;

    .line 3
    return-object v0
.end method

.method public final s()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->b:I

    .line 3
    return v0
.end method

.method public final t()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->l:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final u()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Landroidx/compose/ui/unit/c;",
            ">;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->k:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final v()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->g:Z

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->e:Landroidx/compose/ui/layout/g1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->e:Landroidx/compose/ui/layout/g1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->e:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->y()V

    .line 6
    return-void
.end method

.method public final z()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/v0;->f:F

    .line 3
    return v0
.end method
