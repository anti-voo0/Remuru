.class final Landroidx/compose/animation/o0;
.super Landroidx/compose/animation/n0;
.source "EnterExitTransition.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/animation/o0;",
        "Landroidx/compose/animation/n0;",
        "Landroidx/compose/animation/z2;",
        "data",
        "<init>",
        "(Landroidx/compose/animation/z2;)V",
        "d",
        "Landroidx/compose/animation/z2;",
        "b",
        "()Landroidx/compose/animation/z2;",
        "animation"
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
.field private final d:Landroidx/compose/animation/z2;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/animation/z2;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/z2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/animation/n0;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    iput-object p1, p0, Landroidx/compose/animation/o0;->d:Landroidx/compose/animation/z2;

    .line 7
    return-void
.end method


# virtual methods
.method public b()Landroidx/compose/animation/z2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/o0;->d:Landroidx/compose/animation/z2;

    .line 3
    return-object v0
.end method
