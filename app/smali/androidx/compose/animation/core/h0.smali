.class final Landroidx/compose/animation/core/h0;
.super Ljava/lang/Object;
.source "DecayAnimationSpec.kt"

# interfaces
.implements Landroidx/compose/animation/core/g0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/animation/core/g0<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J3\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u000b\"\u0008\u0008\u0001\u0010\u0008*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/animation/core/h0;",
        "T",
        "Landroidx/compose/animation/core/g0;",
        "Landroidx/compose/animation/core/b1;",
        "floatDecaySpec",
        "<init>",
        "(Landroidx/compose/animation/core/b1;)V",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Landroidx/compose/animation/core/b4;",
        "typeConverter",
        "Landroidx/compose/animation/core/y4;",
        "a",
        "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/y4;",
        "Landroidx/compose/animation/core/b1;",
        "animation-core"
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
.field private final a:Landroidx/compose/animation/core/b1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/animation/core/b1;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/b1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/h0;->a:Landroidx/compose/animation/core/b1;

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/y4;
    .locals 1
    .param p1    # Landroidx/compose/animation/core/b4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Landroidx/compose/animation/core/v;",
            ">(",
            "Landroidx/compose/animation/core/b4<",
            "TT;TV;>;)",
            "Landroidx/compose/animation/core/y4<",
            "TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/animation/core/c5;

    .line 3
    iget-object v0, p0, Landroidx/compose/animation/core/h0;->a:Landroidx/compose/animation/core/b1;

    .line 5
    invoke-direct {p1, v0}, Landroidx/compose/animation/core/c5;-><init>(Landroidx/compose/animation/core/b1;)V

    .line 8
    return-object p1
.end method
