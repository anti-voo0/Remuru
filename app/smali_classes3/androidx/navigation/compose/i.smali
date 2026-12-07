.class public final synthetic Landroidx/navigation/compose/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/lifecycle/j0;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Landroidx/navigation/p0;


# direct methods
.method public synthetic constructor <init>(ZLjava/util/List;Landroidx/navigation/p0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/navigation/compose/i;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/navigation/compose/i;->b:Ljava/util/List;

    .line 8
    iput-object p3, p0, Landroidx/navigation/compose/i;->c:Landroidx/navigation/p0;

    .line 10
    return-void
.end method


# virtual methods
.method public final k(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/navigation/compose/i;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/i;->b:Ljava/util/List;

    .line 5
    iget-object v2, p0, Landroidx/navigation/compose/i;->c:Landroidx/navigation/p0;

    .line 7
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/navigation/compose/m;->c(ZLjava/util/List;Landroidx/navigation/p0;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 10
    return-void
.end method
