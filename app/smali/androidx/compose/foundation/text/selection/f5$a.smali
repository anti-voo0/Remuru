.class final Landroidx/compose/foundation/text/selection/f5$a;
.super Ljava/lang/Object;
.source "TextFieldSelectionManager.kt"

# interfaces
.implements Landroidx/compose/foundation/text/selection/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/f5;->h(ZLandroidx/compose/ui/text/style/k;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/runtime/h0;I)V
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
.field final synthetic a:Landroidx/compose/foundation/text/selection/s4;

.field final synthetic b:Z


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/s4;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/f5$a;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/foundation/text/selection/f5$a;->b:Z

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/f5$a;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/text/selection/f5$a;->b:Z

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->b0(Z)J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method
