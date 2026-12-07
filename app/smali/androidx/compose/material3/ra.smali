.class public final synthetic Landroidx/compose/material3/ra;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/sa;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Ljava/lang/Long;

.field public final synthetic d:I

.field public final synthetic e:Landroidx/compose/material3/b8;

.field public final synthetic f:Landroidx/compose/ui/g0;

.field public final synthetic g:J

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/sa;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ra;->a:Landroidx/compose/material3/sa;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/ra;->b:Ljava/lang/Long;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/ra;->c:Ljava/lang/Long;

    .line 10
    iput p4, p0, Landroidx/compose/material3/ra;->d:I

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/ra;->e:Landroidx/compose/material3/b8;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/ra;->f:Landroidx/compose/ui/g0;

    .line 16
    iput-wide p7, p0, Landroidx/compose/material3/ra;->g:J

    .line 18
    iput p9, p0, Landroidx/compose/material3/ra;->h:I

    .line 20
    iput p10, p0, Landroidx/compose/material3/ra;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ra;->a:Landroidx/compose/material3/sa;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/ra;->b:Ljava/lang/Long;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/ra;->c:Ljava/lang/Long;

    .line 7
    iget v3, p0, Landroidx/compose/material3/ra;->d:I

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/ra;->e:Landroidx/compose/material3/b8;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/ra;->f:Landroidx/compose/ui/g0;

    .line 13
    iget-wide v6, p0, Landroidx/compose/material3/ra;->g:J

    .line 15
    iget v8, p0, Landroidx/compose/material3/ra;->h:I

    .line 17
    iget v9, p0, Landroidx/compose/material3/ra;->i:I

    .line 19
    move-object v10, p1

    .line 20
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v11

    .line 28
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/sa;->c(Landroidx/compose/material3/sa;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
