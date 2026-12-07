.class public final Landroidx/compose/foundation/lazy/p0;
.super Ljava/lang/Object;
.source "LazyListMeasureResult.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/i0;
.implements Landroidx/compose/ui/layout/g1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyListMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasureResult.kt\nandroidx/compose/foundation/lazy/LazyListMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,152:1\n30#2:153\n80#3:154\n35#4,5:155\n*S KotlinDebug\n*F\n+ 1 LazyListMeasureResult.kt\nandroidx/compose/foundation/lazy/LazyListMeasureResult\n*L\n73#1:153\n73#1:154\n124#1:155,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0002\n\u0002\u00080\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u009f\u0001\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u000c\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u0004\u0018\u00010\u00002\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0096\u0001\u00a2\u0006\u0004\u0008%\u0010&R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u00083\u00104\u001a\u0004\u00085\u00106R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0017\u0010\u000c\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u00089\u00104\u001a\u0004\u0008:\u00106R\u0017\u0010\r\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008;\u00100\u001a\u0004\u0008<\u00102R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008=\u0010>\u001a\u0004\u0008?\u0010@R\u0017\u0010\u0011\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010DR\u0017\u0010\u0013\u001a\u00020\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010HR \u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008I\u0010J\u001a\u0004\u0008A\u0010KR\u001a\u0010\u0016\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008L\u0010,\u001a\u0004\u00087\u0010.R\u001a\u0010\u0017\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008M\u0010,\u001a\u0004\u00089\u0010.R\u001a\u0010\u0018\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008N\u0010,\u001a\u0004\u00083\u0010.R\u001a\u0010\u0019\u001a\u00020\u00078\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008O\u00100\u001a\u0004\u0008E\u00102R\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008P\u0010Q\u001a\u0004\u0008\'\u0010RR\u001a\u0010\u001c\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\"\u0010,\u001a\u0004\u0008/\u0010.R\u001a\u0010\u001d\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008S\u0010,\u001a\u0004\u0008=\u0010.R\u0011\u0010T\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008S\u00102R\u0014\u0010V\u001a\u00020U8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010HR\u0014\u0010W\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010.R\u0014\u0010Y\u001a\u00020\u00058\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008X\u0010.R\u0014\u0010[\u001a\u00020\u00058\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010.R \u0010`\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\u00050\\8\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008^\u0010_R\'\u0010f\u001a\u0015\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020$\u0018\u00010a\u00a2\u0006\u0002\u0008c8VX\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010e\u00a8\u0006g"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/p0;",
        "Landroidx/compose/foundation/lazy/i0;",
        "Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/foundation/lazy/q0;",
        "firstVisibleItem",
        "",
        "firstVisibleItemScrollOffset",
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
        "Landroidx/compose/ui/unit/c;",
        "childConstraints",
        "",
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
        "(Landroidx/compose/foundation/lazy/q0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLjava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;IILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "delta",
        "updateAnimations",
        "q",
        "(IZ)Landroidx/compose/foundation/lazy/p0;",
        "",
        "y",
        "()V",
        "a",
        "Landroidx/compose/foundation/lazy/q0;",
        "A",
        "()Landroidx/compose/foundation/lazy/q0;",
        "b",
        "I",
        "B",
        "()I",
        "c",
        "Z",
        "s",
        "()Z",
        "d",
        "F",
        "u",
        "()F",
        "e",
        "Landroidx/compose/ui/layout/g1;",
        "f",
        "D",
        "g",
        "C",
        "h",
        "Lkotlinx/coroutines/r0;",
        "v",
        "()Lkotlinx/coroutines/r0;",
        "i",
        "Landroidx/compose/ui/unit/e;",
        "z",
        "()Landroidx/compose/ui/unit/e;",
        "j",
        "J",
        "t",
        "()J",
        "k",
        "Ljava/util/List;",
        "()Ljava/util/List;",
        "l",
        "m",
        "n",
        "o",
        "p",
        "Landroidx/compose/foundation/gestures/u3;",
        "()Landroidx/compose/foundation/gestures/u3;",
        "r",
        "canScrollBackward",
        "Landroidx/compose/ui/unit/v;",
        "viewportSize",
        "beforeContentPadding",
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
        "SMAP\nLazyListMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasureResult.kt\nandroidx/compose/foundation/lazy/LazyListMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,152:1\n30#2:153\n80#3:154\n35#4,5:155\n*S KotlinDebug\n*F\n+ 1 LazyListMeasureResult.kt\nandroidx/compose/foundation/lazy/LazyListMeasureResult\n*L\n73#1:153\n73#1:154\n124#1:155,5\n*E\n"
    }
.end annotation


# static fields
.field public static final s:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/q0;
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

.field private final j:J

.field private final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:I

.field private final m:I

.field private final n:I

.field private final o:Z

.field private final p:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:I

.field private final r:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Landroidx/compose/foundation/lazy/q0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLjava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/q0;",
            "IZF",
            "Landroidx/compose/ui/layout/g1;",
            "FZ",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/ui/unit/e;",
            "J",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;IIIZ",
            "Landroidx/compose/foundation/gestures/u3;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/lazy/p0;->a:Landroidx/compose/foundation/lazy/q0;

    .line 4
    iput p2, p0, Landroidx/compose/foundation/lazy/p0;->b:I

    .line 5
    iput-boolean p3, p0, Landroidx/compose/foundation/lazy/p0;->c:Z

    .line 6
    iput p4, p0, Landroidx/compose/foundation/lazy/p0;->d:F

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/lazy/p0;->e:Landroidx/compose/ui/layout/g1;

    .line 8
    iput p6, p0, Landroidx/compose/foundation/lazy/p0;->f:F

    .line 9
    iput-boolean p7, p0, Landroidx/compose/foundation/lazy/p0;->g:Z

    .line 10
    iput-object p8, p0, Landroidx/compose/foundation/lazy/p0;->h:Lkotlinx/coroutines/r0;

    .line 11
    iput-object p9, p0, Landroidx/compose/foundation/lazy/p0;->i:Landroidx/compose/ui/unit/e;

    .line 12
    iput-wide p10, p0, Landroidx/compose/foundation/lazy/p0;->j:J

    .line 13
    iput-object p12, p0, Landroidx/compose/foundation/lazy/p0;->k:Ljava/util/List;

    .line 14
    iput p13, p0, Landroidx/compose/foundation/lazy/p0;->l:I

    .line 15
    iput p14, p0, Landroidx/compose/foundation/lazy/p0;->m:I

    .line 16
    iput p15, p0, Landroidx/compose/foundation/lazy/p0;->n:I

    move/from16 p1, p16

    .line 17
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/p0;->o:Z

    move-object/from16 p1, p17

    .line 18
    iput-object p1, p0, Landroidx/compose/foundation/lazy/p0;->p:Landroidx/compose/foundation/gestures/u3;

    move/from16 p1, p18

    .line 19
    iput p1, p0, Landroidx/compose/foundation/lazy/p0;->q:I

    move/from16 p1, p19

    .line 20
    iput p1, p0, Landroidx/compose/foundation/lazy/p0;->r:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/q0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLjava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p19}, Landroidx/compose/foundation/lazy/p0;-><init>(Landroidx/compose/foundation/lazy/q0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLjava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;II)V

    return-void
.end method


# virtual methods
.method public final A()Landroidx/compose/foundation/lazy/q0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->a:Landroidx/compose/foundation/lazy/q0;

    .line 3
    return-object v0
.end method

.method public final B()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/p0;->b:I

    .line 3
    return v0
.end method

.method public final C()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/p0;->g:Z

    .line 3
    return v0
.end method

.method public final D()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/p0;->f:F

    .line 3
    return v0
.end method

.method public a()Landroidx/compose/foundation/gestures/u3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->p:Landroidx/compose/foundation/gestures/u3;

    .line 3
    return-object v0
.end method

.method public b()J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->e:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/lazy/p0;->e:Landroidx/compose/ui/layout/g1;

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
    iget v0, p0, Landroidx/compose/foundation/lazy/p0;->q:I

    .line 3
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/p0;->n:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/p0;->l:I

    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/p0;->m:I

    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/p0;->l:I

    .line 3
    neg-int v0, v0

    .line 4
    return v0
.end method

.method public getHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->e:Landroidx/compose/ui/layout/g1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->e:Landroidx/compose/ui/layout/g1;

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
    iget v0, p0, Landroidx/compose/foundation/lazy/p0;->r:I

    .line 3
    return v0
.end method

.method public i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->k:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/p0;->o:Z

    .line 3
    return v0
.end method

.method public final q(IZ)Landroidx/compose/foundation/lazy/p0;
    .locals 26
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    iget-boolean v2, v0, Landroidx/compose/foundation/lazy/p0;->g:Z

    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_5

    .line 10
    iget-object v2, v0, Landroidx/compose/foundation/lazy/p0;->k:Ljava/util/List;

    .line 12
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_5

    .line 18
    iget-object v2, v0, Landroidx/compose/foundation/lazy/p0;->a:Landroidx/compose/foundation/lazy/q0;

    .line 20
    if-eqz v2, :cond_5

    .line 22
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->n()I

    .line 25
    move-result v2

    .line 26
    iget v4, v0, Landroidx/compose/foundation/lazy/p0;->b:I

    .line 28
    sub-int/2addr v4, v1

    .line 29
    if-ltz v4, :cond_5

    .line 31
    if-ge v4, v2, :cond_5

    .line 33
    iget-object v2, v0, Landroidx/compose/foundation/lazy/p0;->k:Ljava/util/List;

    .line 35
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Landroidx/compose/foundation/lazy/q0;

    .line 41
    iget-object v4, v0, Landroidx/compose/foundation/lazy/p0;->k:Ljava/util/List;

    .line 43
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Landroidx/compose/foundation/lazy/q0;

    .line 49
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->g()Z

    .line 52
    move-result v5

    .line 53
    if-nez v5, :cond_5

    .line 55
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/q0;->g()Z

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
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->b()I

    .line 68
    move-result v5

    .line 69
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->n()I

    .line 72
    move-result v2

    .line 73
    add-int/2addr v2, v5

    .line 74
    iget v5, v0, Landroidx/compose/foundation/lazy/p0;->l:I

    .line 76
    sub-int/2addr v2, v5

    .line 77
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/q0;->b()I

    .line 80
    move-result v5

    .line 81
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/q0;->n()I

    .line 84
    move-result v4

    .line 85
    add-int/2addr v4, v5

    .line 86
    iget v5, v0, Landroidx/compose/foundation/lazy/p0;->m:I

    .line 88
    sub-int/2addr v4, v5

    .line 89
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 92
    move-result v2

    .line 93
    neg-int v4, v1

    .line 94
    if-le v2, v4, :cond_5

    .line 96
    goto :goto_0

    .line 97
    :cond_1
    iget v5, v0, Landroidx/compose/foundation/lazy/p0;->l:I

    .line 99
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->b()I

    .line 102
    move-result v2

    .line 103
    sub-int/2addr v5, v2

    .line 104
    iget v2, v0, Landroidx/compose/foundation/lazy/p0;->m:I

    .line 106
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/q0;->b()I

    .line 109
    move-result v4

    .line 110
    sub-int/2addr v2, v4

    .line 111
    invoke-static {v5, v2}, Ljava/lang/Math;->min(II)I

    .line 114
    move-result v2

    .line 115
    if-le v2, v1, :cond_5

    .line 117
    :goto_0
    iget-object v2, v0, Landroidx/compose/foundation/lazy/p0;->k:Ljava/util/List;

    .line 119
    move-object v3, v2

    .line 120
    check-cast v3, Ljava/util/Collection;

    .line 122
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 125
    move-result v3

    .line 126
    const/4 v4, 0x0

    .line 127
    move v5, v4

    .line 128
    :goto_1
    if-ge v5, v3, :cond_2

    .line 130
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 133
    move-result-object v6

    .line 134
    check-cast v6, Landroidx/compose/foundation/lazy/q0;

    .line 136
    move/from16 v7, p2

    .line 138
    invoke-virtual {v6, v1, v7}, Landroidx/compose/foundation/lazy/q0;->c(IZ)V

    .line 141
    add-int/lit8 v5, v5, 0x1

    .line 143
    goto :goto_1

    .line 144
    :cond_2
    new-instance v6, Landroidx/compose/foundation/lazy/p0;

    .line 146
    iget-object v7, v0, Landroidx/compose/foundation/lazy/p0;->a:Landroidx/compose/foundation/lazy/q0;

    .line 148
    iget v2, v0, Landroidx/compose/foundation/lazy/p0;->b:I

    .line 150
    sub-int v8, v2, v1

    .line 152
    iget-boolean v2, v0, Landroidx/compose/foundation/lazy/p0;->c:Z

    .line 154
    if-nez v2, :cond_4

    .line 156
    if-lez v1, :cond_3

    .line 158
    goto :goto_3

    .line 159
    :cond_3
    :goto_2
    move v9, v4

    .line 160
    goto :goto_4

    .line 161
    :cond_4
    :goto_3
    const/4 v4, 0x1

    .line 162
    goto :goto_2

    .line 163
    :goto_4
    int-to-float v10, v1

    .line 164
    iget-object v11, v0, Landroidx/compose/foundation/lazy/p0;->e:Landroidx/compose/ui/layout/g1;

    .line 166
    iget v12, v0, Landroidx/compose/foundation/lazy/p0;->f:F

    .line 168
    iget-boolean v13, v0, Landroidx/compose/foundation/lazy/p0;->g:Z

    .line 170
    iget-object v14, v0, Landroidx/compose/foundation/lazy/p0;->h:Lkotlinx/coroutines/r0;

    .line 172
    iget-object v15, v0, Landroidx/compose/foundation/lazy/p0;->i:Landroidx/compose/ui/unit/e;

    .line 174
    iget-wide v1, v0, Landroidx/compose/foundation/lazy/p0;->j:J

    .line 176
    iget-object v3, v0, Landroidx/compose/foundation/lazy/p0;->k:Ljava/util/List;

    .line 178
    iget v4, v0, Landroidx/compose/foundation/lazy/p0;->l:I

    .line 180
    iget v5, v0, Landroidx/compose/foundation/lazy/p0;->m:I

    .line 182
    move-wide/from16 v16, v1

    .line 184
    iget v1, v0, Landroidx/compose/foundation/lazy/p0;->n:I

    .line 186
    iget-boolean v2, v0, Landroidx/compose/foundation/lazy/p0;->o:Z

    .line 188
    move/from16 v21, v1

    .line 190
    iget-object v1, v0, Landroidx/compose/foundation/lazy/p0;->p:Landroidx/compose/foundation/gestures/u3;

    .line 192
    move-object/from16 v23, v1

    .line 194
    iget v1, v0, Landroidx/compose/foundation/lazy/p0;->q:I

    .line 196
    move/from16 v24, v1

    .line 198
    iget v1, v0, Landroidx/compose/foundation/lazy/p0;->r:I

    .line 200
    move/from16 v25, v1

    .line 202
    move/from16 v22, v2

    .line 204
    move-object/from16 v18, v3

    .line 206
    move/from16 v19, v4

    .line 208
    move/from16 v20, v5

    .line 210
    invoke-direct/range {v6 .. v25}, Landroidx/compose/foundation/lazy/p0;-><init>(Landroidx/compose/foundation/lazy/q0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLjava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;II)V

    .line 213
    return-object v6

    .line 214
    :cond_5
    :goto_5
    return-object v3
.end method

.method public final r()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->a:Landroidx/compose/foundation/lazy/q0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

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
    iget v0, p0, Landroidx/compose/foundation/lazy/p0;->b:I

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

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/p0;->c:Z

    .line 3
    return v0
.end method

.method public final t()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/p0;->j:J

    .line 3
    return-wide v0
.end method

.method public final u()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/p0;->d:F

    .line 3
    return v0
.end method

.method public final v()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->h:Lkotlinx/coroutines/r0;

    .line 3
    return-object v0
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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->e:Landroidx/compose/ui/layout/g1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->e:Landroidx/compose/ui/layout/g1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->e:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->y()V

    .line 6
    return-void
.end method

.method public final z()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p0;->i:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method
