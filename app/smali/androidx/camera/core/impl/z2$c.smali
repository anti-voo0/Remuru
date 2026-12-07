.class public final Landroidx/camera/core/impl/z2$c;
.super Ljava/lang/Object;
.source "SessionConfig.java"

# interfaces
.implements Landroidx/camera/core/impl/z2$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/impl/z2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final b:Landroidx/camera/core/impl/z2$d;


# direct methods
.method public constructor <init>(Landroidx/camera/core/impl/z2$d;)V
    .locals 2
    .param p1    # Landroidx/camera/core/impl/z2$d;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 10
    iput-object v0, p0, Landroidx/camera/core/impl/z2$c;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    iput-object p1, p0, Landroidx/camera/core/impl/z2$c;->b:Landroidx/camera/core/impl/z2$d;

    .line 14
    return-void
.end method


# virtual methods
.method public a(Landroidx/camera/core/impl/z2;Landroidx/camera/core/impl/z2$g;)V
    .locals 1
    .param p1    # Landroidx/camera/core/impl/z2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/z2$g;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/z2$c;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/camera/core/impl/z2$c;->b:Landroidx/camera/core/impl/z2$d;

    .line 11
    invoke-interface {v0, p1, p2}, Landroidx/camera/core/impl/z2$d;->a(Landroidx/camera/core/impl/z2;Landroidx/camera/core/impl/z2$g;)V

    .line 14
    :cond_0
    return-void
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/z2$c;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 7
    return-void
.end method
