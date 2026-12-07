.class public final synthetic Landroidx/compose/material3/ks;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:J

.field public final synthetic f:Landroidx/compose/ui/graphics/drawscope/n;

.field public final synthetic g:J


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;IFFJLandroidx/compose/ui/graphics/drawscope/n;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ks;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput p2, p0, Landroidx/compose/material3/ks;->b:I

    .line 8
    iput p3, p0, Landroidx/compose/material3/ks;->c:F

    .line 10
    iput p4, p0, Landroidx/compose/material3/ks;->d:F

    .line 12
    iput-wide p5, p0, Landroidx/compose/material3/ks;->e:J

    .line 14
    iput-object p7, p0, Landroidx/compose/material3/ks;->f:Landroidx/compose/ui/graphics/drawscope/n;

    .line 16
    iput-wide p8, p0, Landroidx/compose/material3/ks;->g:J

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ks;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget v1, p0, Landroidx/compose/material3/ks;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/material3/ks;->c:F

    .line 7
    iget v3, p0, Landroidx/compose/material3/ks;->d:F

    .line 9
    iget-wide v4, p0, Landroidx/compose/material3/ks;->e:J

    .line 11
    iget-object v6, p0, Landroidx/compose/material3/ks;->f:Landroidx/compose/ui/graphics/drawscope/n;

    .line 13
    iget-wide v7, p0, Landroidx/compose/material3/ks;->g:J

    .line 15
    move-object v9, p1

    .line 16
    check-cast v9, Landroidx/compose/ui/graphics/drawscope/f;

    .line 18
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/ps;->v(Lkotlin/jvm/functions/Function0;IFFJLandroidx/compose/ui/graphics/drawscope/n;JLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
