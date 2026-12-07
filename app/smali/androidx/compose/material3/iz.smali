.class public final synthetic Landroidx/compose/material3/iz;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroidx/compose/material3/n00;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:J


# direct methods
.method public synthetic constructor <init>(JLandroidx/compose/material3/n00;JJJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material3/iz;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/material3/iz;->b:Landroidx/compose/material3/n00;

    .line 8
    iput-wide p4, p0, Landroidx/compose/material3/iz;->c:J

    .line 10
    iput-wide p6, p0, Landroidx/compose/material3/iz;->d:J

    .line 12
    iput-wide p8, p0, Landroidx/compose/material3/iz;->e:J

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/iz;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/material3/iz;->b:Landroidx/compose/material3/n00;

    .line 5
    iget-wide v3, p0, Landroidx/compose/material3/iz;->c:J

    .line 7
    iget-wide v5, p0, Landroidx/compose/material3/iz;->d:J

    .line 9
    iget-wide v7, p0, Landroidx/compose/material3/iz;->e:J

    .line 11
    move-object v9, p1

    .line 12
    check-cast v9, Landroidx/compose/ui/graphics/drawscope/f;

    .line 14
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/jz;->k(JLandroidx/compose/material3/n00;JJJLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
