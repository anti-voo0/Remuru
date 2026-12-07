.class public final Landroidx/compose/foundation/text/selection/q;
.super Ljava/lang/Object;
.source "DefaultTextSelectionColors.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0001\u0010\u0002\" \u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0006\u0012\u0004\u0008\u0005\u0010\u0008\u001a\u0004\u0008\u0001\u0010\u0007\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/h2;",
        "a",
        "J",
        "DefaultSelectionColor",
        "Landroidx/compose/foundation/text/selection/v5;",
        "b",
        "Landroidx/compose/foundation/text/selection/v5;",
        "()Landroidx/compose/foundation/text/selection/v5;",
        "()V",
        "DefaultTextSelectionColors",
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
.field private static final a:J

.field private static final b:Landroidx/compose/foundation/text/selection/v5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .prologue
    .line 1
    const-wide v0, 0xff4286f4L

    .line 6
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/j2;->d(J)J

    .line 9
    move-result-wide v2

    .line 10
    sput-wide v2, Landroidx/compose/foundation/text/selection/q;->a:J

    .line 12
    new-instance v0, Landroidx/compose/foundation/text/selection/v5;

    .line 14
    const/16 v8, 0xe

    .line 16
    const/4 v9, 0x0

    .line 17
    const v4, 0x3ecccccd    # 0.4f

    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 26
    move-result-wide v5

    .line 27
    const/4 v7, 0x0

    .line 28
    move-wide v3, v2

    .line 29
    move-object v2, v0

    .line 30
    invoke-direct/range {v2 .. v7}, Landroidx/compose/foundation/text/selection/v5;-><init>(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 33
    sput-object v2, Landroidx/compose/foundation/text/selection/q;->b:Landroidx/compose/foundation/text/selection/v5;

    .line 35
    return-void
.end method

.method public static final a()Landroidx/compose/foundation/text/selection/v5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/selection/q;->b:Landroidx/compose/foundation/text/selection/v5;

    .line 3
    return-object v0
.end method

.method public static synthetic b()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method
