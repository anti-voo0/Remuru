.class public abstract Landroidx/compose/ui/node/v0;
.super Landroidx/compose/ui/node/u0;
.source "LookaheadDelegate.kt"

# interfaces
.implements Landroidx/compose/ui/layout/e1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,686:1\n30#2:687\n30#2:690\n80#3:688\n80#3:691\n1#4:689\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n*L\n439#1:687\n450#1:690\n439#1:688\n450#1:691\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0010%\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u0008!\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J:\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u00a2\u0006\u0002\u0008\u0017H\u0004\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u0012J&\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001d2\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020 0\u001fH\u0086\u0008\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008(\u0010\'J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008*\u0010\'J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008+\u0010\'J\u001f\u0010/\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-H\u0000\u00a2\u0006\u0004\u0008/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104R\"\u0010\u0008\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010\u000bR$\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u000e\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0017\u0010C\u001a\u00020>8\u0006\u00a2\u0006\u000c\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010BR(\u0010I\u001a\u0004\u0018\u00010 2\u0008\u0010D\u001a\u0004\u0018\u00010 8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008E\u0010F\"\u0004\u0008G\u0010HR \u0010O\u001a\u0008\u0012\u0004\u0012\u00020\u000c0J8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008K\u0010L\u001a\u0004\u0008M\u0010NR\u0016\u0010R\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008P\u0010QR\u0014\u0010U\u001a\u00020-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010TR\u0014\u0010X\u001a\u00020 8PX\u0090\u0004\u00a2\u0006\u0006\u001a\u0004\u0008V\u0010WR\u0014\u0010Z\u001a\u00020-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Y\u0010TR\u0014\u0010^\u001a\u00020[8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010]R\u0014\u0010a\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008_\u0010`R\u0014\u0010c\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008b\u0010`R\u0016\u0010e\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010QR\u0014\u0010i\u001a\u00020f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010hR\u0014\u0010m\u001a\u00020j8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010lR\u0014\u0010p\u001a\u00020n8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008o\u00108R\u0014\u0010\u001e\u001a\u00020\u001d8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008q\u00108R\u0014\u0010u\u001a\u00020r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008s\u0010tR\u0016\u0010y\u001a\u0004\u0018\u00010v8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008w\u0010x\u00a8\u0006z"
    }
    d2 = {
        "Landroidx/compose/ui/node/v0;",
        "Landroidx/compose/ui/layout/e1;",
        "Landroidx/compose/ui/node/u0;",
        "Landroidx/compose/ui/node/m1;",
        "coordinator",
        "<init>",
        "(Landroidx/compose/ui/node/m1;)V",
        "Landroidx/compose/ui/unit/r;",
        "position",
        "",
        "s4",
        "(J)V",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLine",
        "",
        "a4",
        "(Landroidx/compose/ui/layout/a;)I",
        "C3",
        "()V",
        "",
        "zIndex",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/j3;",
        "Lkotlin/ExtensionFunctionType;",
        "layerBlock",
        "C1",
        "(JFLkotlin/jvm/functions/Function1;)V",
        "v4",
        "r4",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/layout/g1;",
        "block",
        "Landroidx/compose/ui/layout/t2;",
        "q4",
        "(JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/layout/t2;",
        "height",
        "U0",
        "(I)I",
        "Y0",
        "width",
        "K0",
        "r0",
        "ancestor",
        "",
        "excludingAgnosticOffset",
        "y4",
        "(Landroidx/compose/ui/node/v0;Z)J",
        "s",
        "Landroidx/compose/ui/node/m1;",
        "l4",
        "()Landroidx/compose/ui/node/m1;",
        "t",
        "J",
        "L2",
        "()J",
        "C4",
        "",
        "u",
        "Ljava/util/Map;",
        "oldAlignmentLines",
        "Landroidx/compose/ui/layout/z0;",
        "v",
        "Landroidx/compose/ui/layout/z0;",
        "n4",
        "()Landroidx/compose/ui/layout/z0;",
        "lookaheadLayoutCoordinates",
        "result",
        "w",
        "Landroidx/compose/ui/layout/g1;",
        "E4",
        "(Landroidx/compose/ui/layout/g1;)V",
        "_measureResult",
        "Landroidx/collection/m2;",
        "x",
        "Landroidx/collection/m2;",
        "b4",
        "()Landroidx/collection/m2;",
        "cachedAlignmentLinesMap",
        "q2",
        "()Landroidx/compose/ui/node/u0;",
        "child",
        "y2",
        "()Z",
        "hasMeasureResult",
        "z2",
        "()Landroidx/compose/ui/layout/g1;",
        "measureResult",
        "M7",
        "isLookingAhead",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "a",
        "()F",
        "density",
        "s0",
        "fontScale",
        "A2",
        "parent",
        "Landroidx/compose/ui/node/l0;",
        "C5",
        "()Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "Landroidx/compose/ui/layout/j0;",
        "X",
        "()Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "Landroidx/compose/ui/unit/v;",
        "p4",
        "size",
        "e4",
        "Landroidx/compose/ui/node/b;",
        "l2",
        "()Landroidx/compose/ui/node/b;",
        "alignmentLinesOwner",
        "",
        "i",
        "()Ljava/lang/Object;",
        "parentData",
        "ui"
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
        "SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,686:1\n30#2:687\n30#2:690\n80#3:688\n80#3:691\n1#4:689\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n*L\n439#1:687\n450#1:690\n439#1:688\n450#1:691\n*E\n"
    }
.end annotation


# static fields
.field public static final y:I


# instance fields
.field private final s:Landroidx/compose/ui/node/m1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:J

.field private u:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final v:Landroidx/compose/ui/layout/z0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:Landroidx/compose/ui/layout/g1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final x:Landroidx/collection/m2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/m2<",
            "Landroidx/compose/ui/layout/a;",
            ">;"
        }
    .end annotation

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

.method public constructor <init>(Landroidx/compose/ui/node/m1;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/node/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/u0;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 6
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, Landroidx/compose/ui/node/v0;->t:J

    .line 17
    new-instance p1, Landroidx/compose/ui/layout/z0;

    .line 19
    invoke-direct {p1, p0}, Landroidx/compose/ui/layout/z0;-><init>(Landroidx/compose/ui/node/v0;)V

    .line 22
    iput-object p1, p0, Landroidx/compose/ui/node/v0;->v:Landroidx/compose/ui/layout/z0;

    .line 24
    invoke-static {}, Landroidx/collection/y2;->d()Landroidx/collection/m2;

    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Landroidx/compose/ui/node/v0;->x:Landroidx/collection/m2;

    .line 30
    return-void
.end method

.method private final E4(Landroidx/compose/ui/layout/g1;)V
    .locals 6

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 6
    move-result v0

    .line 7
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 10
    move-result v1

    .line 11
    int-to-long v2, v0

    .line 12
    const/16 v0, 0x20

    .line 14
    shl-long/2addr v2, v0

    .line 15
    int-to-long v0, v1

    .line 16
    const-wide v4, 0xffffffffL

    .line 21
    and-long/2addr v0, v4

    .line 22
    or-long/2addr v0, v2

    .line 23
    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/layout/t2;->H1(J)V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    sget-object v0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 35
    move-result-wide v0

    .line 36
    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/layout/t2;->H1(J)V

    .line 39
    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->w:Landroidx/compose/ui/layout/g1;

    .line 41
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_4

    .line 47
    if-eqz p1, :cond_4

    .line 49
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->u:Ljava/util/Map;

    .line 51
    if-eqz v0, :cond_1

    .line 53
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_2

    .line 59
    :cond_1
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 62
    move-result-object v0

    .line 63
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_4

    .line 69
    :cond_2
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 72
    move-result-object v0

    .line 73
    iget-object v1, p0, Landroidx/compose/ui/node/v0;->u:Ljava/util/Map;

    .line 75
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_4

    .line 81
    invoke-virtual {p0}, Landroidx/compose/ui/node/v0;->l2()Landroidx/compose/ui/node/b;

    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Landroidx/compose/ui/node/x0;

    .line 87
    invoke-virtual {v0}, Landroidx/compose/ui/node/x0;->w()Landroidx/compose/ui/node/a;

    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Landroidx/compose/ui/node/a;->q()V

    .line 94
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->u:Ljava/util/Map;

    .line 96
    if-nez v0, :cond_3

    .line 98
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 100
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 103
    iput-object v0, p0, Landroidx/compose/ui/node/v0;->u:Ljava/util/Map;

    .line 105
    :cond_3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 108
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 111
    move-result-object v1

    .line 112
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 115
    :cond_4
    iput-object p1, p0, Landroidx/compose/ui/node/v0;->w:Landroidx/compose/ui/layout/g1;

    .line 117
    return-void
.end method

.method public static final synthetic X3(Landroidx/compose/ui/node/v0;J)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/t2;->J1(J)V

    .line 4
    return-void
.end method

.method public static final synthetic Z3(Landroidx/compose/ui/node/v0;Landroidx/compose/ui/layout/g1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/v0;->E4(Landroidx/compose/ui/layout/g1;)V

    .line 4
    return-void
.end method

.method private final s4(J)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/v0;->L2()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/v0;->C4(J)V

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/node/v0;->C5()Landroidx/compose/ui/node/l0;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->u()Landroidx/compose/ui/node/x0;

    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_0

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/node/x0;->a4()V

    .line 31
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 33
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/u0;->g3(Landroidx/compose/ui/node/m1;)V

    .line 36
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->n3()Z

    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_2

    .line 42
    invoke-virtual {p0}, Landroidx/compose/ui/node/v0;->z2()Landroidx/compose/ui/layout/g1;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/u0;->g2(Landroidx/compose/ui/layout/g1;)V

    .line 49
    :cond_2
    return-void
.end method


# virtual methods
.method public A2()Landroidx/compose/ui/node/u0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method protected final C1(JFLkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/v0;->s4(J)V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->p3()Z

    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/v0;->r4()V

    .line 14
    return-void
.end method

.method public C3()V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/v0;->L2()J

    .line 4
    move-result-wide v0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-virtual {p0, v0, v1, v2, v3}, Landroidx/compose/ui/node/v0;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 10
    return-void
.end method

.method public C4(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/node/v0;->t:J

    .line 3
    return-void
.end method

.method public C5()Landroidx/compose/ui/node/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public K0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->v6()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v0;->K0(I)I

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public L2()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/node/v0;->t:J

    .line 3
    return-wide v0
.end method

.method public M7()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public U0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->v6()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v0;->U0(I)I

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public X()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->v:Landroidx/compose/ui/layout/z0;

    .line 3
    return-object v0
.end method

.method public Y0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->v6()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v0;->Y0(I)I

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final a4(Landroidx/compose/ui/layout/a;)I
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->x:Landroidx/collection/m2;

    .line 3
    const/high16 v1, -0x80000000

    .line 5
    invoke-virtual {v0, p1, v1}, Landroidx/collection/x2;->r(Ljava/lang/Object;I)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method protected final b4()Landroidx/collection/m2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/m2<",
            "Landroidx/compose/ui/layout/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->x:Landroidx/collection/m2;

    .line 3
    return-object v0
.end method

.method public final e4()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->v1()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public getLayoutDirection()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->i()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public l2()Landroidx/compose/ui/node/b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->o()Landroidx/compose/ui/node/b;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 18
    return-object v0
.end method

.method public final l4()Landroidx/compose/ui/node/m1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    return-object v0
.end method

.method public final n4()Landroidx/compose/ui/layout/z0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->v:Landroidx/compose/ui/layout/z0;

    .line 3
    return-object v0
.end method

.method public final p4()J
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 8
    move-result v1

    .line 9
    int-to-long v2, v0

    .line 10
    const/16 v0, 0x20

    .line 12
    shl-long/2addr v2, v0

    .line 13
    int-to-long v0, v1

    .line 14
    const-wide v4, 0xffffffffL

    .line 19
    and-long/2addr v0, v4

    .line 20
    or-long/2addr v0, v2

    .line 21
    return-wide v0
.end method

.method public q2()Landroidx/compose/ui/node/u0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->v6()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method public final q4(JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/layout/t2;
    .locals 0
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/g1;",
            ">;)",
            "Landroidx/compose/ui/layout/t2;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/t2;->J1(J)V

    .line 4
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroidx/compose/ui/layout/g1;

    .line 10
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/v0;->E4(Landroidx/compose/ui/layout/g1;)V

    .line 13
    return-object p0
.end method

.method public r0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->v6()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v0;->r0(I)I

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method protected r4()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/v0;->z2()Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->y()V

    .line 8
    return-void
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final v4(J)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->q1()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p1, p2, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 8
    move-result-wide p1

    .line 9
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/v0;->s4(J)V

    .line 12
    return-void
.end method

.method public y2()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->w:Landroidx/compose/ui/layout/g1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final y4(Landroidx/compose/ui/node/v0;Z)J
    .locals 5
    .param p1    # Landroidx/compose/ui/node/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 9
    move-result-wide v0

    .line 10
    move-object v2, p0

    .line 11
    :goto_0
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v3

    .line 15
    if-nez v3, :cond_2

    .line 17
    invoke-virtual {v2}, Landroidx/compose/ui/node/u0;->M0()Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 23
    if-nez p2, :cond_1

    .line 25
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/node/v0;->L2()J

    .line 28
    move-result-wide v3

    .line 29
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 32
    move-result-wide v0

    .line 33
    :cond_1
    iget-object v2, v2, Landroidx/compose/ui/node/v0;->s:Landroidx/compose/ui/node/m1;

    .line 35
    invoke-virtual {v2}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 38
    move-result-object v2

    .line 39
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 42
    invoke-virtual {v2}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 45
    move-result-object v2

    .line 46
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-wide v0
.end method

.method public z2()Landroidx/compose/ui/layout/g1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/v0;->w:Landroidx/compose/ui/layout/g1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "LookaheadDelegate has not been measured yet when measureResult is requested."

    .line 8
    invoke-static {v0}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 11
    move-result-object v0

    .line 12
    throw v0
.end method
