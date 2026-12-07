.class public final Landroidx/compose/foundation/text/selection/x5;
.super Ljava/lang/Object;
.source "TextSelectionColors.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\"\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0002\u0010\u0003\u001a\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/foundation/text/selection/v5;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "c",
        "()Landroidx/compose/runtime/g6;",
        "LocalTextSelectionColors",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/foundation/text/selection/v5;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/w5;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v2, v0, v1, v2}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/compose/foundation/text/selection/x5;->a:Landroidx/compose/runtime/g6;

    .line 14
    return-void
.end method

.method public static a()Landroidx/compose/foundation/text/selection/v5;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/text/selection/q;->a()Landroidx/compose/foundation/text/selection/v5;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final b()Landroidx/compose/foundation/text/selection/v5;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/text/selection/q;->a()Landroidx/compose/foundation/text/selection/v5;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final c()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/foundation/text/selection/v5;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/selection/x5;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method
