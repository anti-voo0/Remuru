.class public final synthetic Landroidx/compose/material3/pulltorefresh/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/pulltorefresh/i;

.field public final synthetic b:Landroidx/compose/material3/pulltorefresh/s;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/b;->a:Landroidx/compose/material3/pulltorefresh/i;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/pulltorefresh/b;->b:Landroidx/compose/material3/pulltorefresh/s;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/pulltorefresh/b;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/pulltorefresh/b;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-wide p5, p0, Landroidx/compose/material3/pulltorefresh/b;->e:J

    .line 14
    iput-wide p7, p0, Landroidx/compose/material3/pulltorefresh/b;->f:J

    .line 16
    iput p9, p0, Landroidx/compose/material3/pulltorefresh/b;->g:F

    .line 18
    iput p10, p0, Landroidx/compose/material3/pulltorefresh/b;->h:I

    .line 20
    iput p11, p0, Landroidx/compose/material3/pulltorefresh/b;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/b;->a:Landroidx/compose/material3/pulltorefresh/i;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/pulltorefresh/b;->b:Landroidx/compose/material3/pulltorefresh/s;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/pulltorefresh/b;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/pulltorefresh/b;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-wide v4, p0, Landroidx/compose/material3/pulltorefresh/b;->e:J

    .line 11
    iget-wide v6, p0, Landroidx/compose/material3/pulltorefresh/b;->f:J

    .line 13
    iget v8, p0, Landroidx/compose/material3/pulltorefresh/b;->g:F

    .line 15
    iget v9, p0, Landroidx/compose/material3/pulltorefresh/b;->h:I

    .line 17
    iget v10, p0, Landroidx/compose/material3/pulltorefresh/b;->i:I

    .line 19
    move-object v11, p1

    .line 20
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v12

    .line 28
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/pulltorefresh/i;->f(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
