.class public final synthetic Landroidx/window/embedding/w0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/window/embedding/v0$e;

.field public final synthetic b:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/embedding/v0$e;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/embedding/w0;->a:Landroidx/window/embedding/v0$e;

    .line 6
    iput-object p2, p0, Landroidx/window/embedding/w0;->b:Ljava/util/List;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/w0;->a:Landroidx/window/embedding/v0$e;

    .line 3
    iget-object v1, p0, Landroidx/window/embedding/w0;->b:Ljava/util/List;

    .line 5
    invoke-static {v0, v1}, Landroidx/window/embedding/v0$e;->a(Landroidx/window/embedding/v0$e;Ljava/util/List;)V

    .line 8
    return-void
.end method
