.class public final synthetic Landroidx/window/embedding/n0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/window/reflection/Consumer2;


# instance fields
.field public final synthetic a:Landroidx/window/embedding/s0$a;

.field public final synthetic b:Landroidx/window/embedding/q0;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/embedding/s0$a;Landroidx/window/embedding/q0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/embedding/n0;->a:Landroidx/window/embedding/s0$a;

    .line 6
    iput-object p2, p0, Landroidx/window/embedding/n0;->b:Landroidx/window/embedding/q0;

    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/n0;->a:Landroidx/window/embedding/s0$a;

    .line 3
    iget-object v1, p0, Landroidx/window/embedding/n0;->b:Landroidx/window/embedding/q0;

    .line 5
    check-cast p1, Ljava/util/List;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/window/embedding/q0;->v(Landroidx/window/embedding/s0$a;Landroidx/window/embedding/q0;Ljava/util/List;)V

    .line 10
    return-void
.end method
