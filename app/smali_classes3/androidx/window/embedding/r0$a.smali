.class public final Landroidx/window/embedding/r0$a;
.super Ljava/lang/Object;
.source "EmbeddingConfiguration.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/r0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/window/embedding/r0$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/window/embedding/r0$b;",
        "area",
        "c",
        "(Landroidx/window/embedding/r0$b;)Landroidx/window/embedding/r0$a;",
        "",
        "saveState",
        "b",
        "(Z)Landroidx/window/embedding/r0$a;",
        "Landroidx/window/embedding/r0;",
        "a",
        "()Landroidx/window/embedding/r0;",
        "Landroidx/window/embedding/r0$b;",
        "mDimAreaBehavior",
        "Z",
        "mSaveEmbeddingState",
        "window_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private a:Landroidx/window/embedding/r0$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Landroidx/window/embedding/r0$b;->c:Landroidx/window/embedding/r0$b;

    .line 6
    iput-object v0, p0, Landroidx/window/embedding/r0$a;->a:Landroidx/window/embedding/r0$b;

    .line 8
    return-void
.end method


# virtual methods
.method public final a()Landroidx/window/embedding/r0;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/r0;

    .line 3
    iget-object v1, p0, Landroidx/window/embedding/r0$a;->a:Landroidx/window/embedding/r0$b;

    .line 5
    iget-boolean v2, p0, Landroidx/window/embedding/r0$a;->b:Z

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3}, Landroidx/window/embedding/r0;-><init>(Landroidx/window/embedding/r0$b;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    return-object v0
.end method

.method public final b(Z)Landroidx/window/embedding/r0$a;
    .locals 0
    .annotation build Landroidx/window/c;
        version = 0x8
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/window/embedding/r0$a;->b:Z

    .line 3
    return-object p0
.end method

.method public final c(Landroidx/window/embedding/r0$b;)Landroidx/window/embedding/r0$a;
    .locals 1
    .param p1    # Landroidx/window/embedding/r0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x5
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "area"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/window/embedding/r0$a;->a:Landroidx/window/embedding/r0$b;

    .line 8
    return-object p0
.end method
