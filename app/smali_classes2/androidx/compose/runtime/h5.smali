.class final Landroidx/compose/runtime/h5;
.super Ljava/lang/Object;
.source "Recomposer.kt"


# annotations
.annotation build Landroidx/compose/runtime/c3;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0008\u001a\u0004\u0008\u0007\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/runtime/h5;",
        "",
        "Landroidx/compose/runtime/v4;",
        "content",
        "container",
        "<init>",
        "(Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V",
        "a",
        "Landroidx/compose/runtime/v4;",
        "b",
        "()Landroidx/compose/runtime/v4;",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroidx/compose/runtime/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/v4;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/h5;->a:Landroidx/compose/runtime/v4;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/h5;->b:Landroidx/compose/runtime/v4;

    .line 8
    return-void
.end method


# virtual methods
.method public final a()Landroidx/compose/runtime/v4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/h5;->b:Landroidx/compose/runtime/v4;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/compose/runtime/v4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/h5;->a:Landroidx/compose/runtime/v4;

    .line 3
    return-object v0
.end method
