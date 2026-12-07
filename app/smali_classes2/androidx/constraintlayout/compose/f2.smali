.class public final synthetic Landroidx/constraintlayout/compose/f2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/constraintlayout/core/state/d;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/unit/e;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/unit/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/compose/f2;->a:Landroidx/compose/ui/unit/e;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/f2;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method
