.class public final synthetic Landroidx/compose/runtime/internal/u;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/internal/z;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/internal/z;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/internal/u;->a:Landroidx/compose/runtime/internal/z;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/internal/u;->b:Ljava/lang/Object;

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/internal/u;->c:Ljava/lang/Object;

    .line 10
    iput-object p4, p0, Landroidx/compose/runtime/internal/u;->d:Ljava/lang/Object;

    .line 12
    iput p5, p0, Landroidx/compose/runtime/internal/u;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/u;->a:Landroidx/compose/runtime/internal/z;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/internal/u;->b:Ljava/lang/Object;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/internal/u;->c:Ljava/lang/Object;

    .line 7
    iget-object v3, p0, Landroidx/compose/runtime/internal/u;->d:Ljava/lang/Object;

    .line 9
    iget v4, p0, Landroidx/compose/runtime/internal/u;->e:I

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v6

    .line 20
    invoke-static/range {v0 .. v6}, Landroidx/compose/runtime/internal/z;->w(Landroidx/compose/runtime/internal/z;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
