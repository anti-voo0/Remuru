.class public final synthetic Landroidx/compose/foundation/x4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/foundation/y4;


# instance fields
.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/x4;->b:F

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/unit/e;II)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/x4;->b:F

    .line 3
    invoke-static {v0, p1, p2, p3}, Landroidx/compose/foundation/y4$a;->a(FLandroidx/compose/ui/unit/e;II)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method
