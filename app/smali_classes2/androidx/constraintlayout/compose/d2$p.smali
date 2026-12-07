.class final Landroidx/constraintlayout/compose/d2$p;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionLayout.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/d2;->u(Landroidx/compose/ui/g0;Landroidx/constraintlayout/compose/g2;FZZZ)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "",
        "d",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/constraintlayout/compose/g2;

.field final synthetic c:Z

.field final synthetic d:Z

.field final synthetic e:Z


# direct methods
.method constructor <init>(Landroidx/constraintlayout/compose/g2;ZZZ)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/d2$p;->b:Landroidx/constraintlayout/compose/g2;

    .line 3
    iput-boolean p2, p0, Landroidx/constraintlayout/compose/d2$p;->c:Z

    .line 5
    iput-boolean p3, p0, Landroidx/constraintlayout/compose/d2$p;->d:Z

    .line 7
    iput-boolean p4, p0, Landroidx/constraintlayout/compose/d2$p;->e:Z

    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/graphics/drawscope/f;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$p;->b:Landroidx/constraintlayout/compose/g2;

    .line 3
    iget-boolean v1, p0, Landroidx/constraintlayout/compose/d2$p;->c:Z

    .line 5
    iget-boolean v2, p0, Landroidx/constraintlayout/compose/d2$p;->d:Z

    .line 7
    iget-boolean v3, p0, Landroidx/constraintlayout/compose/d2$p;->e:Z

    .line 9
    invoke-virtual {v0, p1, v1, v2, v3}, Landroidx/constraintlayout/compose/g2;->z(Landroidx/compose/ui/graphics/drawscope/f;ZZZ)V

    .line 12
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/compose/d2$p;->d(Landroidx/compose/ui/graphics/drawscope/f;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
