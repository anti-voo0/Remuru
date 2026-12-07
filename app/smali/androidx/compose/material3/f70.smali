.class public final synthetic Landroidx/compose/material3/f70;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(IIZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/f70;->a:I

    .line 6
    iput p2, p0, Landroidx/compose/material3/f70;->b:I

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/f70;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/f70;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/material3/f70;->b:I

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/f70;->c:Z

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/material3/t70;->n(IIZ)Landroidx/compose/material3/l80;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
