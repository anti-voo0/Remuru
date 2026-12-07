.class final Landroidx/compose/material3/pc$d;
.super Ljava/lang/Object;
.source "AppBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/pc;->a(Landroidx/compose/material3/iy;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function0<",
        "Landroidx/compose/ui/graphics/h2;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/iy;


# direct methods
.method constructor <init>(Landroidx/compose/material3/iy;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/pc$d;->a:Landroidx/compose/material3/iy;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d()J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pc$d;->a:Landroidx/compose/material3/iy;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/iy;->f()Landroidx/compose/material3/da0;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0}, Landroidx/compose/material3/da0;->getState()Landroidx/compose/material3/ga0;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/material3/ga0;->j()F

    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    iget-object v2, p0, Landroidx/compose/material3/pc$d;->a:Landroidx/compose/material3/iy;

    .line 24
    invoke-virtual {v2}, Landroidx/compose/material3/iy;->b()Landroidx/compose/material3/v90;

    .line 27
    move-result-object v2

    .line 28
    const v3, 0x3c23d70a    # 0.01f

    .line 31
    cmpl-float v0, v0, v3

    .line 33
    if-lez v0, :cond_1

    .line 35
    const/high16 v1, 0x3f800000    # 1.0f

    .line 37
    :cond_1
    invoke-virtual {v2, v1}, Landroidx/compose/material3/v90;->a(F)J

    .line 40
    move-result-wide v0

    .line 41
    return-wide v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/pc$d;->d()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
