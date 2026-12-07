.class public final synthetic Landroidx/compose/foundation/layout/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/foundation/layout/t$k;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/e$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/e$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/s;->a:Landroidx/compose/ui/e$b;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/compose/ui/unit/x;)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/s;->a:Landroidx/compose/ui/e$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1, p1, p2}, Landroidx/compose/ui/e$b;->a(IILandroidx/compose/ui/unit/x;)I

    .line 7
    move-result p1

    .line 8
    return p1
.end method
