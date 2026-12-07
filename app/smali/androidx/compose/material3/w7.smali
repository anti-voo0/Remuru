.class public final synthetic Landroidx/compose/material3/w7;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/y7;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:I

.field public final synthetic d:Landroidx/compose/material3/b8;

.field public final synthetic e:Landroidx/compose/ui/g0;

.field public final synthetic f:J

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/y7;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/w7;->a:Landroidx/compose/material3/y7;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/w7;->b:Ljava/lang/Long;

    .line 8
    iput p3, p0, Landroidx/compose/material3/w7;->c:I

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/w7;->d:Landroidx/compose/material3/b8;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/w7;->e:Landroidx/compose/ui/g0;

    .line 14
    iput-wide p6, p0, Landroidx/compose/material3/w7;->f:J

    .line 16
    iput p8, p0, Landroidx/compose/material3/w7;->g:I

    .line 18
    iput p9, p0, Landroidx/compose/material3/w7;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/w7;->a:Landroidx/compose/material3/y7;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/w7;->b:Ljava/lang/Long;

    .line 5
    iget v2, p0, Landroidx/compose/material3/w7;->c:I

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/w7;->d:Landroidx/compose/material3/b8;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/w7;->e:Landroidx/compose/ui/g0;

    .line 11
    iget-wide v5, p0, Landroidx/compose/material3/w7;->f:J

    .line 13
    iget v7, p0, Landroidx/compose/material3/w7;->g:I

    .line 15
    iget v8, p0, Landroidx/compose/material3/w7;->h:I

    .line 17
    move-object v9, p1

    .line 18
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v10

    .line 26
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/y7;->a(Landroidx/compose/material3/y7;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
