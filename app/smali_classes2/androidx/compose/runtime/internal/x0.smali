.class public final Landroidx/compose/runtime/internal/x0;
.super Ljava/lang/Object;
.source "SnapshotThreadLocal.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0001\u0010\u0002\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/compose/runtime/internal/a1;",
        "a",
        "Landroidx/compose/runtime/internal/a1;",
        "emptyThreadMap",
        "runtime"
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
.field private static final a:Landroidx/compose/runtime/internal/a1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/internal/a1;

    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [J

    .line 6
    new-array v3, v1, [Ljava/lang/Object;

    .line 8
    invoke-direct {v0, v1, v2, v3}, Landroidx/compose/runtime/internal/a1;-><init>(I[J[Ljava/lang/Object;)V

    .line 11
    sput-object v0, Landroidx/compose/runtime/internal/x0;->a:Landroidx/compose/runtime/internal/a1;

    .line 13
    return-void
.end method

.method public static final synthetic a()Landroidx/compose/runtime/internal/a1;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/internal/x0;->a:Landroidx/compose/runtime/internal/a1;

    .line 3
    return-object v0
.end method
