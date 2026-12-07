.class public final Landroidx/compose/foundation/contextmenu/o;
.super Ljava/lang/Object;
.source "ContextMenuPopupPositionProvider.kt"

# interfaces
.implements Landroidx/compose/ui/window/v;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nContextMenuPopupPositionProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuPopupPositionProvider.kt\nandroidx/compose/foundation/contextmenu/ContextMenuPopupPositionProvider\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,159:1\n54#2:160\n54#2:162\n59#2:164\n59#2:166\n85#3:161\n85#3:163\n90#3:165\n90#3:167\n80#3:169\n32#4:168\n*S KotlinDebug\n*F\n+ 1 ContextMenuPopupPositionProvider.kt\nandroidx/compose/foundation/contextmenu/ContextMenuPopupPositionProvider\n*L\n80#1:160\n81#1:162\n87#1:164\n88#1:166\n80#1:161\n81#1:163\n87#1:165\n88#1:167\n76#1:169\n76#1:168\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001BQ\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012:\u0008\u0002\u0010\u000c\u001a4\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0008\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\r\u0010\u000eBM\u0008\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012:\u0008\u0002\u0010\u000c\u001a4\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0008\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\r\u0010\u0010J/\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0019RF\u0010\u000c\u001a4\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0008\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/compose/foundation/contextmenu/o;",
        "Landroidx/compose/ui/window/v;",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/unit/r;",
        "anchorPositionBlock",
        "Lkotlin/Function2;",
        "Lkotlin/ParameterName;",
        "name",
        "position",
        "Landroidx/compose/ui/unit/t;",
        "menuBounds",
        "",
        "onPositionCalculated",
        "<init>",
        "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V",
        "anchorPosition",
        "(JLkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "anchorBounds",
        "Landroidx/compose/ui/unit/v;",
        "windowSize",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "popupContentSize",
        "a",
        "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J",
        "Lkotlin/jvm/functions/Function0;",
        "b",
        "Lkotlin/jvm/functions/Function2;",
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
        "SMAP\nContextMenuPopupPositionProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuPopupPositionProvider.kt\nandroidx/compose/foundation/contextmenu/ContextMenuPopupPositionProvider\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,159:1\n54#2:160\n54#2:162\n59#2:164\n59#2:166\n85#3:161\n85#3:163\n90#3:165\n90#3:167\n80#3:169\n32#4:168\n*S KotlinDebug\n*F\n+ 1 ContextMenuPopupPositionProvider.kt\nandroidx/compose/foundation/contextmenu/ContextMenuPopupPositionProvider\n*L\n80#1:160\n81#1:162\n87#1:164\n88#1:166\n80#1:161\n81#1:163\n87#1:165\n88#1:167\n76#1:169\n76#1:168\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I


# instance fields
.field private final a:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/unit/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(JLkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/r;",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 7
    new-instance v0, Landroidx/compose/foundation/contextmenu/n;

    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/contextmenu/n;-><init>(J)V

    invoke-direct {p0, v0, p3}, Landroidx/compose/foundation/contextmenu/o;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public synthetic constructor <init>(JLkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/contextmenu/o;-><init>(JLkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public synthetic constructor <init>(JLkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/contextmenu/o;-><init>(JLkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/unit/r;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/r;",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/contextmenu/o;->a:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-object p2, p0, Landroidx/compose/foundation/contextmenu/o;->b:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/contextmenu/o;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public static b(J)Landroidx/compose/ui/unit/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(J)Landroidx/compose/ui/unit/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J
    .locals 17
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v1, p5

    .line 5
    iget-object v3, v0, Landroidx/compose/foundation/contextmenu/o;->a:Lkotlin/jvm/functions/Function0;

    .line 7
    invoke-interface {v3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    move-result-object v3

    .line 11
    check-cast v3, Landroidx/compose/ui/unit/r;

    .line 13
    invoke-virtual {v3}, Landroidx/compose/ui/unit/r;->x()J

    .line 16
    move-result-wide v3

    .line 17
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 20
    move-result v5

    .line 21
    const/16 v6, 0x20

    .line 23
    shr-long v7, v3, v6

    .line 25
    long-to-int v7, v7

    .line 26
    add-int/2addr v5, v7

    .line 27
    shr-long v7, v1, v6

    .line 29
    long-to-int v7, v7

    .line 30
    shr-long v8, p2, v6

    .line 32
    long-to-int v8, v8

    .line 33
    sget-object v9, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 35
    move-object/from16 v10, p4

    .line 37
    if-ne v10, v9, :cond_0

    .line 39
    const/4 v9, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v9, 0x0

    .line 42
    :goto_0
    invoke-static {v5, v7, v8, v9}, Landroidx/compose/foundation/contextmenu/p;->b(IIIZ)I

    .line 45
    move-result v5

    .line 46
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 49
    move-result v7

    .line 50
    const-wide v8, 0xffffffffL

    .line 55
    and-long v10, v3, v8

    .line 57
    long-to-int v10, v10

    .line 58
    add-int v11, v7, v10

    .line 60
    and-long v12, v1, v8

    .line 62
    long-to-int v12, v12

    .line 63
    and-long v13, p2, v8

    .line 65
    long-to-int v13, v13

    .line 66
    const/16 v15, 0x8

    .line 68
    const/16 v16, 0x0

    .line 70
    const/4 v14, 0x0

    .line 71
    invoke-static/range {v11 .. v16}, Landroidx/compose/foundation/contextmenu/p;->c(IIIZILjava/lang/Object;)I

    .line 74
    move-result v7

    .line 75
    int-to-long v10, v5

    .line 76
    shl-long v5, v10, v6

    .line 78
    int-to-long v10, v7

    .line 79
    and-long v7, v10, v8

    .line 81
    or-long/2addr v5, v7

    .line 82
    iget-object v7, v0, Landroidx/compose/foundation/contextmenu/o;->b:Lkotlin/jvm/functions/Function2;

    .line 84
    if-eqz v7, :cond_1

    .line 86
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 89
    move-result-object v3

    .line 90
    invoke-static {v5, v6, v1, v2}, Landroidx/compose/ui/unit/u;->b(JJ)Landroidx/compose/ui/unit/t;

    .line 93
    move-result-object v1

    .line 94
    invoke-interface {v7, v3, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    :cond_1
    return-wide v5
.end method
