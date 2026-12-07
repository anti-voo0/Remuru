.class public final synthetic Landroidx/compose/foundation/layout/q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/foundation/layout/t$k;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/e$c;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/e$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/q;->a:Landroidx/compose/ui/e$c;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/compose/ui/unit/x;)I
    .locals 1

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/foundation/layout/q;->a:Landroidx/compose/ui/e$c;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p2, v0, p1}, Landroidx/compose/ui/e$c;->a(II)I

    .line 7
    move-result p1

    .line 8
    return p1
.end method
