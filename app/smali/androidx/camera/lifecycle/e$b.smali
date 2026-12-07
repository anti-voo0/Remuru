.class Landroidx/camera/lifecycle/e$b;
.super Ljava/lang/Object;
.source "LifecycleCameraRepository.java"

# interfaces
.implements Landroidx/lifecycle/n0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/lifecycle/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation


# instance fields
.field private final a:Landroidx/camera/lifecycle/e;

.field private final b:Landroidx/lifecycle/o0;


# direct methods
.method constructor <init>(Landroidx/lifecycle/o0;Landroidx/camera/lifecycle/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/lifecycle/e$b;->b:Landroidx/lifecycle/o0;

    .line 6
    iput-object p2, p0, Landroidx/camera/lifecycle/e$b;->a:Landroidx/camera/lifecycle/e;

    .line 8
    return-void
.end method


# virtual methods
.method a()Landroidx/lifecycle/o0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/lifecycle/e$b;->b:Landroidx/lifecycle/o0;

    .line 3
    return-object v0
.end method

.method public onDestroy(Landroidx/lifecycle/o0;)V
    .locals 1
    .annotation runtime Landroidx/lifecycle/d1;
        value = .enum Landroidx/lifecycle/d0$a;->ON_DESTROY:Landroidx/lifecycle/d0$a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/lifecycle/e$b;->a:Landroidx/camera/lifecycle/e;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/camera/lifecycle/e;->n(Landroidx/lifecycle/o0;)V

    .line 6
    return-void
.end method

.method public onStart(Landroidx/lifecycle/o0;)V
    .locals 1
    .annotation runtime Landroidx/lifecycle/d1;
        value = .enum Landroidx/lifecycle/d0$a;->ON_START:Landroidx/lifecycle/d0$a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/lifecycle/e$b;->a:Landroidx/camera/lifecycle/e;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/camera/lifecycle/e;->i(Landroidx/lifecycle/o0;)V

    .line 6
    return-void
.end method

.method public onStop(Landroidx/lifecycle/o0;)V
    .locals 1
    .annotation runtime Landroidx/lifecycle/d1;
        value = .enum Landroidx/lifecycle/d0$a;->ON_STOP:Landroidx/lifecycle/d0$a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/lifecycle/e$b;->a:Landroidx/camera/lifecycle/e;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/camera/lifecycle/e;->j(Landroidx/lifecycle/o0;)V

    .line 6
    return-void
.end method
