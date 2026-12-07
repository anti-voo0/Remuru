.class final Landroidx/compose/foundation/text/b1$h;
.super Ljava/lang/Object;
.source "BasicTextField.kt"

# interfaces
.implements Landroidx/compose/foundation/text/selection/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/b1;->l0(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/text/input/internal/selection/a0;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/selection/a0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/b1$h;->a:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/b1$h;->a:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->z0(ZZ)Landroidx/compose/foundation/text/input/internal/selection/g;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/g;->l()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method
