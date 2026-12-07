.class public final synthetic Landroidx/compose/runtime/internal/y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/internal/z;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/internal/z;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/internal/y;->a:Landroidx/compose/runtime/internal/z;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/internal/y;->b:Ljava/lang/Object;

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/internal/y;->c:Ljava/lang/Object;

    .line 10
    iput-object p4, p0, Landroidx/compose/runtime/internal/y;->d:Ljava/lang/Object;

    .line 12
    iput-object p5, p0, Landroidx/compose/runtime/internal/y;->e:Ljava/lang/Object;

    .line 14
    iput-object p6, p0, Landroidx/compose/runtime/internal/y;->f:Ljava/lang/Object;

    .line 16
    iput p7, p0, Landroidx/compose/runtime/internal/y;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/y;->a:Landroidx/compose/runtime/internal/z;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/internal/y;->b:Ljava/lang/Object;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/internal/y;->c:Ljava/lang/Object;

    .line 7
    iget-object v3, p0, Landroidx/compose/runtime/internal/y;->d:Ljava/lang/Object;

    .line 9
    iget-object v4, p0, Landroidx/compose/runtime/internal/y;->e:Ljava/lang/Object;

    .line 11
    iget-object v5, p0, Landroidx/compose/runtime/internal/y;->f:Ljava/lang/Object;

    .line 13
    iget v6, p0, Landroidx/compose/runtime/internal/y;->g:I

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v8

    .line 24
    invoke-static/range {v0 .. v8}, Landroidx/compose/runtime/internal/z;->n(Landroidx/compose/runtime/internal/z;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
