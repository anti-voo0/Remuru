.class final Landroidx/compose/foundation/gestures/z0;
.super Ljava/lang/Object;
.source "TransformableState.kt"

# interfaces
.implements Landroidx/compose/animation/core/n;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/compose/animation/core/n<",
        "Landroidx/compose/foundation/gestures/d0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0001\u00a2\u0006\u0004\u0008\u0008\u0010\tJ3\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000e\"\u0008\u0008\u0000\u0010\u000b*\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0011R\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0011R\u001a\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0011\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/z0;",
        "Landroidx/compose/animation/core/n;",
        "Landroidx/compose/foundation/gestures/d0;",
        "",
        "zoomAnimationSpec",
        "Lo0/g;",
        "offsetAnimationSpec",
        "rotationAnimationSpec",
        "<init>",
        "(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Landroidx/compose/animation/core/b4;",
        "converter",
        "Landroidx/compose/animation/core/w4;",
        "a",
        "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;",
        "Landroidx/compose/animation/core/n;",
        "b",
        "c",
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


# instance fields
.field private final a:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Lo0/g;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/z0;->a:Landroidx/compose/animation/core/n;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/z0;->b:Landroidx/compose/animation/core/n;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/gestures/z0;->c:Landroidx/compose/animation/core/n;

    .line 10
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;
    .locals 4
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
            "Landroidx/compose/foundation/gestures/d0;",
            "TV;>;)",
            "Landroidx/compose/animation/core/w4<",
            "TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/z0;->a:Landroidx/compose/animation/core/n;

    .line 3
    sget-object v1, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    .line 5
    invoke-static {v1}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v0, v2}, Landroidx/compose/animation/core/n;->a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;

    .line 12
    move-result-object v0

    .line 13
    iget-object v2, p0, Landroidx/compose/foundation/gestures/z0;->b:Landroidx/compose/animation/core/n;

    .line 15
    sget-object v3, Lo0/g;->b:Lo0/g$a;

    .line 17
    invoke-static {v3}, Landroidx/compose/animation/core/v4;->R(Lo0/g$a;)Landroidx/compose/animation/core/b4;

    .line 20
    move-result-object v3

    .line 21
    invoke-interface {v2, v3}, Landroidx/compose/animation/core/n;->a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;

    .line 24
    move-result-object v2

    .line 25
    iget-object v3, p0, Landroidx/compose/foundation/gestures/z0;->c:Landroidx/compose/animation/core/n;

    .line 27
    invoke-static {v1}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v3, v1}, Landroidx/compose/animation/core/n;->a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;

    .line 34
    move-result-object v1

    .line 35
    new-instance v3, Landroidx/compose/foundation/gestures/z0$a;

    .line 37
    invoke-direct {v3, p1, v0, v2, v1}, Landroidx/compose/foundation/gestures/z0$a;-><init>(Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/w4;Landroidx/compose/animation/core/w4;Landroidx/compose/animation/core/w4;)V

    .line 40
    return-object v3
.end method
