.class public final Landroidx/compose/foundation/lazy/staggeredgrid/k0;
.super Ljava/lang/Object;
.source "LazyStaggeredGridMeasureResult.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/staggeredgrid/c0;
.implements Landroidx/compose/ui/layout/g1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyStaggeredGridMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasureResult.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,307:1\n35#2,5:308\n35#2,5:313\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasureResult.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult\n*L\n178#1:308,5\n212#1:313,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0002\n\u0002\u0008.\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u00ad\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0014\u0012\u0006\u0010\u001c\u001a\u00020\u0014\u0012\u0006\u0010\u001d\u001a\u00020\u0014\u0012\u0006\u0010\u001e\u001a\u00020\u0014\u0012\u0006\u0010\u001f\u001a\u00020\u0014\u0012\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\u0008\"\u0010#J\u001f\u0010&\u001a\u0004\u0018\u00010\u00002\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\n\u00a2\u0006\u0004\u0008&\u0010\'J\u0010\u0010)\u001a\u00020(H\u0096\u0001\u00a2\u0006\u0004\u0008)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.R\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u0010,\u001a\u0004\u00080\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104R\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108R\u0017\u0010\t\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u00089\u00102\u001a\u0004\u0008:\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>R\u0017\u0010\u000c\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008?\u0010<\u001a\u0004\u0008@\u0010>R\u0017\u0010\r\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008A\u0010<\u001a\u0004\u0008B\u0010>R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010FR\u0017\u0010\u0011\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010G\u001a\u0004\u0008H\u0010IR\u0017\u0010\u0013\u001a\u00020\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010MR\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008=\u0010N\u001a\u0004\u00085\u0010OR \u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00168\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00083\u0010P\u001a\u0004\u0008C\u0010QR\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008R\u0010S\u001a\u0004\u0008/\u0010TR\u001a\u0010\u001b\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008L\u0010N\u001a\u0004\u00089\u0010OR\u001a\u0010\u001c\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008-\u0010N\u001a\u0004\u0008;\u0010OR\u001a\u0010\u001d\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00080\u0010N\u001a\u0004\u0008?\u0010OR\u001a\u0010\u001e\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00087\u0010N\u001a\u0004\u00081\u0010OR\u001a\u0010\u001f\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008B\u0010N\u001a\u0004\u0008A\u0010OR\u0017\u0010!\u001a\u00020 8\u0006\u00a2\u0006\u000c\n\u0004\u0008:\u0010U\u001a\u0004\u0008R\u0010VR\u001a\u0010Z\u001a\u00020W8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008E\u0010X\u001a\u0004\u0008+\u0010YR\u0011\u0010[\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010>R\u0014\u0010]\u001a\u00020\u00148\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010OR\u0014\u0010_\u001a\u00020\u00148\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008^\u0010OR \u0010d\u001a\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020\u00140`8\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008b\u0010cR\'\u0010j\u001a\u0015\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020(\u0018\u00010e\u00a2\u0006\u0002\u0008g8VX\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010i\u00a8\u0006k"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/staggeredgrid/k0;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/c0;",
        "Landroidx/compose/ui/layout/g1;",
        "",
        "firstVisibleItemIndices",
        "firstVisibleItemScrollOffsets",
        "",
        "consumedScroll",
        "measureResult",
        "scrollBackAmount",
        "",
        "canScrollForward",
        "isVertical",
        "remeasureNeeded",
        "Landroidx/compose/foundation/lazy/staggeredgrid/v0;",
        "slots",
        "Landroidx/compose/foundation/lazy/staggeredgrid/w0;",
        "spanProvider",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "",
        "totalItemsCount",
        "",
        "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
        "visibleItemsInfo",
        "Landroidx/compose/ui/unit/v;",
        "viewportSize",
        "viewportStartOffset",
        "viewportEndOffset",
        "beforeContentPadding",
        "afterContentPadding",
        "mainAxisItemSpacing",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "<init>",
        "([I[IFLandroidx/compose/ui/layout/g1;FZZZLandroidx/compose/foundation/lazy/staggeredgrid/v0;Landroidx/compose/foundation/lazy/staggeredgrid/w0;Landroidx/compose/ui/unit/e;ILjava/util/List;JIIIIILkotlinx/coroutines/r0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "delta",
        "updateAnimations",
        "j",
        "(IZ)Landroidx/compose/foundation/lazy/staggeredgrid/k0;",
        "",
        "y",
        "()V",
        "a",
        "[I",
        "p",
        "()[I",
        "b",
        "q",
        "c",
        "F",
        "m",
        "()F",
        "d",
        "Landroidx/compose/ui/layout/g1;",
        "r",
        "()Landroidx/compose/ui/layout/g1;",
        "e",
        "t",
        "f",
        "Z",
        "l",
        "()Z",
        "g",
        "z",
        "h",
        "s",
        "i",
        "Landroidx/compose/foundation/lazy/staggeredgrid/v0;",
        "u",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/v0;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/w0;",
        "v",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/w0;",
        "k",
        "Landroidx/compose/ui/unit/e;",
        "o",
        "()Landroidx/compose/ui/unit/e;",
        "I",
        "()I",
        "Ljava/util/List;",
        "()Ljava/util/List;",
        "n",
        "J",
        "()J",
        "Lkotlinx/coroutines/r0;",
        "()Lkotlinx/coroutines/r0;",
        "Landroidx/compose/foundation/gestures/u3;",
        "Landroidx/compose/foundation/gestures/u3;",
        "()Landroidx/compose/foundation/gestures/u3;",
        "orientation",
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
        "SMAP\nLazyStaggeredGridMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasureResult.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,307:1\n35#2,5:308\n35#2,5:313\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasureResult.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult\n*L\n178#1:308,5\n212#1:313,5\n*E\n"
    }
.end annotation


# static fields
.field public static final v:I = 0x8


# instance fields
.field private final a:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:F

.field private final d:Landroidx/compose/ui/layout/g1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:F

.field private final f:Z

.field private final g:Z

.field private final h:Z

.field private final i:Landroidx/compose/foundation/lazy/staggeredgrid/v0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/foundation/lazy/staggeredgrid/w0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:I

.field private final m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:J

.field private final o:I

.field private final p:I

.field private final q:I

.field private final r:I

.field private final s:I

.field private final t:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/foundation/gestures/u3;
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

.method private constructor <init>([I[IFLandroidx/compose/ui/layout/g1;FZZZLandroidx/compose/foundation/lazy/staggeredgrid/v0;Landroidx/compose/foundation/lazy/staggeredgrid/w0;Landroidx/compose/ui/unit/e;ILjava/util/List;JIIIIILkotlinx/coroutines/r0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I[IF",
            "Landroidx/compose/ui/layout/g1;",
            "FZZZ",
            "Landroidx/compose/foundation/lazy/staggeredgrid/v0;",
            "Landroidx/compose/foundation/lazy/staggeredgrid/w0;",
            "Landroidx/compose/ui/unit/e;",
            "I",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
            ">;JIIIII",
            "Lkotlinx/coroutines/r0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->a:[I

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->b:[I

    .line 5
    iput p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->c:F

    .line 6
    iput-object p4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->d:Landroidx/compose/ui/layout/g1;

    .line 7
    iput p5, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->e:F

    .line 8
    iput-boolean p6, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->f:Z

    .line 9
    iput-boolean p7, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->g:Z

    .line 10
    iput-boolean p8, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->h:Z

    .line 11
    iput-object p9, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->i:Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 12
    iput-object p10, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->j:Landroidx/compose/foundation/lazy/staggeredgrid/w0;

    .line 13
    iput-object p11, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->k:Landroidx/compose/ui/unit/e;

    .line 14
    iput p12, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->l:I

    .line 15
    iput-object p13, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->m:Ljava/util/List;

    .line 16
    iput-wide p14, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->n:J

    move/from16 p1, p16

    .line 17
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->o:I

    move/from16 p1, p17

    .line 18
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->p:I

    move/from16 p1, p18

    .line 19
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->q:I

    move/from16 p1, p19

    .line 20
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->r:I

    move/from16 p1, p20

    .line 21
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->s:I

    move-object/from16 p1, p21

    .line 22
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->t:Lkotlinx/coroutines/r0;

    if-eqz p7, :cond_0

    .line 23
    sget-object p1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    goto :goto_0

    :cond_0
    sget-object p1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    :goto_0
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->u:Landroidx/compose/foundation/gestures/u3;

    return-void
.end method

.method public synthetic constructor <init>([I[IFLandroidx/compose/ui/layout/g1;FZZZLandroidx/compose/foundation/lazy/staggeredgrid/v0;Landroidx/compose/foundation/lazy/staggeredgrid/w0;Landroidx/compose/ui/unit/e;ILjava/util/List;JIIIIILkotlinx/coroutines/r0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p21}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;-><init>([I[IFLandroidx/compose/ui/layout/g1;FZZZLandroidx/compose/foundation/lazy/staggeredgrid/v0;Landroidx/compose/foundation/lazy/staggeredgrid/w0;Landroidx/compose/ui/unit/e;ILjava/util/List;JIIIIILkotlinx/coroutines/r0;)V

    return-void
.end method


# virtual methods
.method public a()Landroidx/compose/foundation/gestures/u3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->u:Landroidx/compose/foundation/gestures/u3;

    .line 3
    return-object v0
.end method

.method public b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->n:J

    .line 3
    return-wide v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->r:I

    .line 3
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->l:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->o:I

    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->p:I

    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->q:I

    .line 3
    return v0
.end method

.method public getHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->d:Landroidx/compose/ui/layout/g1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->d:Landroidx/compose/ui/layout/g1;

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
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->s:I

    .line 3
    return v0
.end method

.method public i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->m:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final j(IZ)Landroidx/compose/foundation/lazy/staggeredgrid/k0;
    .locals 31
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    iget-boolean v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->h:Z

    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_11

    .line 10
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->m:Ljava/util/List;

    .line 12
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_11

    .line 18
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->a:[I

    .line 20
    array-length v2, v2

    .line 21
    if-nez v2, :cond_0

    .line 23
    goto/16 :goto_a

    .line 25
    :cond_0
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->b:[I

    .line 27
    array-length v2, v2

    .line 28
    if-nez v2, :cond_1

    .line 30
    goto/16 :goto_a

    .line 32
    :cond_1
    iget v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->p:I

    .line 34
    iget v4, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->r:I

    .line 36
    sub-int/2addr v2, v4

    .line 37
    iget-object v4, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->m:Ljava/util/List;

    .line 39
    move-object v5, v4

    .line 40
    check-cast v5, Ljava/util/Collection;

    .line 42
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 45
    move-result v5

    .line 46
    const/4 v6, 0x0

    .line 47
    move v7, v6

    .line 48
    :goto_0
    const/4 v8, 0x1

    .line 49
    if-ge v7, v5, :cond_c

    .line 51
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v9

    .line 55
    check-cast v9, Landroidx/compose/foundation/lazy/staggeredgrid/n0;

    .line 57
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->g()Z

    .line 60
    move-result v10

    .line 61
    if-nez v10, :cond_b

    .line 63
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->r()I

    .line 66
    move-result v10

    .line 67
    if-gtz v10, :cond_2

    .line 69
    move v10, v8

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    move v10, v6

    .line 72
    :goto_1
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->r()I

    .line 75
    move-result v11

    .line 76
    add-int/2addr v11, v1

    .line 77
    if-gtz v11, :cond_3

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    move v8, v6

    .line 81
    :goto_2
    if-eq v10, v8, :cond_4

    .line 83
    goto :goto_5

    .line 84
    :cond_4
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->r()I

    .line 87
    move-result v8

    .line 88
    iget v10, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->o:I

    .line 90
    if-gt v8, v10, :cond_7

    .line 92
    if-gez v1, :cond_5

    .line 94
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->r()I

    .line 97
    move-result v8

    .line 98
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->n()I

    .line 101
    move-result v10

    .line 102
    add-int/2addr v10, v8

    .line 103
    iget v8, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->o:I

    .line 105
    sub-int/2addr v10, v8

    .line 106
    neg-int v8, v1

    .line 107
    if-le v10, v8, :cond_6

    .line 109
    goto :goto_3

    .line 110
    :cond_5
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->r()I

    .line 113
    move-result v8

    .line 114
    sub-int/2addr v10, v8

    .line 115
    if-le v10, v1, :cond_6

    .line 117
    goto :goto_3

    .line 118
    :cond_6
    return-object v3

    .line 119
    :cond_7
    :goto_3
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->r()I

    .line 122
    move-result v8

    .line 123
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->n()I

    .line 126
    move-result v10

    .line 127
    add-int/2addr v10, v8

    .line 128
    if-lt v10, v2, :cond_a

    .line 130
    if-gez v1, :cond_8

    .line 132
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->r()I

    .line 135
    move-result v8

    .line 136
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->n()I

    .line 139
    move-result v9

    .line 140
    add-int/2addr v9, v8

    .line 141
    iget v8, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->p:I

    .line 143
    sub-int/2addr v9, v8

    .line 144
    neg-int v8, v1

    .line 145
    if-le v9, v8, :cond_9

    .line 147
    goto :goto_4

    .line 148
    :cond_8
    iget v8, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->p:I

    .line 150
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->r()I

    .line 153
    move-result v9

    .line 154
    sub-int/2addr v8, v9

    .line 155
    if-le v8, v1, :cond_9

    .line 157
    goto :goto_4

    .line 158
    :cond_9
    return-object v3

    .line 159
    :cond_a
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 161
    goto :goto_0

    .line 162
    :cond_b
    :goto_5
    return-object v3

    .line 163
    :cond_c
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->m:Ljava/util/List;

    .line 165
    move-object v3, v2

    .line 166
    check-cast v3, Ljava/util/Collection;

    .line 168
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 171
    move-result v3

    .line 172
    move v4, v6

    .line 173
    :goto_6
    if-ge v4, v3, :cond_d

    .line 175
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 178
    move-result-object v5

    .line 179
    check-cast v5, Landroidx/compose/foundation/lazy/staggeredgrid/n0;

    .line 181
    move/from16 v7, p2

    .line 183
    invoke-virtual {v5, v1, v7}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->i(IZ)V

    .line 186
    add-int/lit8 v4, v4, 0x1

    .line 188
    goto :goto_6

    .line 189
    :cond_d
    iget-object v10, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->a:[I

    .line 191
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->b:[I

    .line 193
    array-length v2, v2

    .line 194
    new-array v11, v2, [I

    .line 196
    move v3, v6

    .line 197
    :goto_7
    if-ge v3, v2, :cond_e

    .line 199
    iget-object v4, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->b:[I

    .line 201
    aget v4, v4, v3

    .line 203
    sub-int/2addr v4, v1

    .line 204
    aput v4, v11, v3

    .line 206
    add-int/lit8 v3, v3, 0x1

    .line 208
    goto :goto_7

    .line 209
    :cond_e
    int-to-float v12, v1

    .line 210
    iget v14, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->e:F

    .line 212
    iget-object v13, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->d:Landroidx/compose/ui/layout/g1;

    .line 214
    iget-boolean v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->f:Z

    .line 216
    if-nez v2, :cond_10

    .line 218
    if-lez v1, :cond_f

    .line 220
    goto :goto_8

    .line 221
    :cond_f
    move v15, v6

    .line 222
    goto :goto_9

    .line 223
    :cond_10
    :goto_8
    move v15, v8

    .line 224
    :goto_9
    iget-boolean v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->g:Z

    .line 226
    iget-boolean v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->h:Z

    .line 228
    iget-object v3, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->i:Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 230
    iget-object v4, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->j:Landroidx/compose/foundation/lazy/staggeredgrid/w0;

    .line 232
    iget-object v5, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->k:Landroidx/compose/ui/unit/e;

    .line 234
    iget v6, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->l:I

    .line 236
    iget-object v7, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->m:Ljava/util/List;

    .line 238
    iget-wide v8, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->n:J

    .line 240
    move/from16 v16, v1

    .line 242
    iget v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->o:I

    .line 244
    move/from16 v25, v1

    .line 246
    iget v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->p:I

    .line 248
    move/from16 v26, v1

    .line 250
    iget v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->q:I

    .line 252
    move/from16 v27, v1

    .line 254
    iget v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->r:I

    .line 256
    move/from16 v28, v1

    .line 258
    iget v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->s:I

    .line 260
    move/from16 v29, v1

    .line 262
    iget-object v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->t:Lkotlinx/coroutines/r0;

    .line 264
    move-wide/from16 v23, v8

    .line 266
    new-instance v9, Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 268
    move-object/from16 v30, v1

    .line 270
    move/from16 v17, v2

    .line 272
    move-object/from16 v18, v3

    .line 274
    move-object/from16 v19, v4

    .line 276
    move-object/from16 v20, v5

    .line 278
    move/from16 v21, v6

    .line 280
    move-object/from16 v22, v7

    .line 282
    invoke-direct/range {v9 .. v30}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;-><init>([I[IFLandroidx/compose/ui/layout/g1;FZZZLandroidx/compose/foundation/lazy/staggeredgrid/v0;Landroidx/compose/foundation/lazy/staggeredgrid/w0;Landroidx/compose/ui/unit/e;ILjava/util/List;JIIIIILkotlinx/coroutines/r0;)V

    .line 285
    return-object v9

    .line 286
    :cond_11
    :goto_a
    return-object v3
.end method

.method public final k()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->a:[I

    .line 3
    const/4 v1, 0x0

    .line 4
    aget v0, v0, v1

    .line 6
    if-nez v0, :cond_1

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->b:[I

    .line 10
    aget v0, v0, v1

    .line 12
    if-lez v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return v1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method public final l()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->f:Z

    .line 3
    return v0
.end method

.method public final m()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->c:F

    .line 3
    return v0
.end method

.method public final n()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->t:Lkotlinx/coroutines/r0;

    .line 3
    return-object v0
.end method

.method public final o()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->k:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final p()[I
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->a:[I

    .line 3
    return-object v0
.end method

.method public final q()[I
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->b:[I

    .line 3
    return-object v0
.end method

.method public final r()Landroidx/compose/ui/layout/g1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->d:Landroidx/compose/ui/layout/g1;

    .line 3
    return-object v0
.end method

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->h:Z

    .line 3
    return v0
.end method

.method public final t()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->e:F

    .line 3
    return v0
.end method

.method public final u()Landroidx/compose/foundation/lazy/staggeredgrid/v0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->i:Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 3
    return-object v0
.end method

.method public final v()Landroidx/compose/foundation/lazy/staggeredgrid/w0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->j:Landroidx/compose/foundation/lazy/staggeredgrid/w0;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->d:Landroidx/compose/ui/layout/g1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->d:Landroidx/compose/ui/layout/g1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->d:Landroidx/compose/ui/layout/g1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->y()V

    .line 6
    return-void
.end method

.method public final z()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->g:Z

    .line 3
    return v0
.end method
