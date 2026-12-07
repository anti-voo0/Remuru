.class public final synthetic Landroidx/compose/material/pullrefresh/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/material/pullrefresh/r;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/material/pullrefresh/r;Landroidx/compose/ui/g0;JJZII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/pullrefresh/e;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/pullrefresh/e;->b:Landroidx/compose/material/pullrefresh/r;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/pullrefresh/e;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material/pullrefresh/e;->d:J

    .line 12
    iput-wide p6, p0, Landroidx/compose/material/pullrefresh/e;->e:J

    .line 14
    iput-boolean p8, p0, Landroidx/compose/material/pullrefresh/e;->f:Z

    .line 16
    iput p9, p0, Landroidx/compose/material/pullrefresh/e;->g:I

    .line 18
    iput p10, p0, Landroidx/compose/material/pullrefresh/e;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/pullrefresh/e;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material/pullrefresh/e;->b:Landroidx/compose/material/pullrefresh/r;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/pullrefresh/e;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-wide v3, p0, Landroidx/compose/material/pullrefresh/e;->d:J

    .line 9
    iget-wide v5, p0, Landroidx/compose/material/pullrefresh/e;->e:J

    .line 11
    iget-boolean v7, p0, Landroidx/compose/material/pullrefresh/e;->f:Z

    .line 13
    iget v8, p0, Landroidx/compose/material/pullrefresh/e;->g:I

    .line 15
    iget v9, p0, Landroidx/compose/material/pullrefresh/e;->h:I

    .line 17
    move-object v10, p1

    .line 18
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v11

    .line 26
    invoke-static/range {v0 .. v11}, Landroidx/compose/material/pullrefresh/j;->a(ZLandroidx/compose/material/pullrefresh/r;Landroidx/compose/ui/g0;JJZIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
