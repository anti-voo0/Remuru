.class final Landroidx/compose/ui/draw/f$a;
.super Lkotlin/jvm/internal/Lambda;
.source "Blur.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/draw/f;->a(Landroidx/compose/ui/g0;FFLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/graphics/j3;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/j3;",
        "",
        "d",
        "(Landroidx/compose/ui/graphics/j3;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:F

.field final synthetic c:F

.field final synthetic d:I

.field final synthetic e:Landroidx/compose/ui/graphics/j5;

.field final synthetic f:Z


# direct methods
.method constructor <init>(FFILandroidx/compose/ui/graphics/j5;Z)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/draw/f$a;->b:F

    .line 3
    iput p2, p0, Landroidx/compose/ui/draw/f$a;->c:F

    .line 5
    iput p3, p0, Landroidx/compose/ui/draw/f$a;->d:I

    .line 7
    iput-object p4, p0, Landroidx/compose/ui/draw/f$a;->e:Landroidx/compose/ui/graphics/j5;

    .line 9
    iput-boolean p5, p0, Landroidx/compose/ui/draw/f$a;->f:Z

    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 15
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/graphics/j3;)V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/f$a;->b:F

    .line 3
    invoke-interface {p1, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/ui/draw/f$a;->c:F

    .line 9
    invoke-interface {p1, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    cmpl-float v3, v0, v2

    .line 16
    if-lez v3, :cond_0

    .line 18
    cmpl-float v2, v1, v2

    .line 20
    if-lez v2, :cond_0

    .line 22
    iget v2, p0, Landroidx/compose/ui/draw/f$a;->d:I

    .line 24
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/graphics/y4;->a(FFI)Landroidx/compose/ui/graphics/w1;

    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :goto_0
    invoke-interface {p1, v0}, Landroidx/compose/ui/graphics/j3;->B(Landroidx/compose/ui/graphics/x4;)V

    .line 33
    iget-object v0, p0, Landroidx/compose/ui/draw/f$a;->e:Landroidx/compose/ui/graphics/j5;

    .line 35
    if-nez v0, :cond_1

    .line 37
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 40
    move-result-object v0

    .line 41
    :cond_1
    invoke-interface {p1, v0}, Landroidx/compose/ui/graphics/j3;->Y4(Landroidx/compose/ui/graphics/j5;)V

    .line 44
    iget-boolean v0, p0, Landroidx/compose/ui/draw/f$a;->f:Z

    .line 46
    invoke-interface {p1, v0}, Landroidx/compose/ui/graphics/j3;->Q(Z)V

    .line 49
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/graphics/j3;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/draw/f$a;->d(Landroidx/compose/ui/graphics/j3;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
