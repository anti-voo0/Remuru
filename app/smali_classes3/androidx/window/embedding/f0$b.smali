.class public final Landroidx/window/embedding/f0$b;
.super Ljava/lang/Object;
.source "EmbeddingAnimationParams.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/f0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000c\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000bJ\r\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u0013\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/window/embedding/f0$b;",
        "",
        "<init>",
        "()V",
        "Landroidx/window/embedding/e0;",
        "background",
        "b",
        "(Landroidx/window/embedding/e0;)Landroidx/window/embedding/f0$b;",
        "Landroidx/window/embedding/f0$a;",
        "spec",
        "e",
        "(Landroidx/window/embedding/f0$a;)Landroidx/window/embedding/f0$b;",
        "d",
        "c",
        "Landroidx/window/embedding/f0;",
        "a",
        "()Landroidx/window/embedding/f0;",
        "Landroidx/window/embedding/e0;",
        "animationBackground",
        "Landroidx/window/embedding/f0$a;",
        "openAnimation",
        "closeAnimation",
        "changeAnimation",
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
.field private a:Landroidx/window/embedding/e0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/window/embedding/f0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/window/embedding/f0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/window/embedding/f0$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Landroidx/window/embedding/e0;->b:Landroidx/window/embedding/e0;

    .line 6
    iput-object v0, p0, Landroidx/window/embedding/f0$b;->a:Landroidx/window/embedding/e0;

    .line 8
    sget-object v0, Landroidx/window/embedding/f0$a;->c:Landroidx/window/embedding/f0$a;

    .line 10
    iput-object v0, p0, Landroidx/window/embedding/f0$b;->b:Landroidx/window/embedding/f0$a;

    .line 12
    iput-object v0, p0, Landroidx/window/embedding/f0$b;->c:Landroidx/window/embedding/f0$a;

    .line 14
    iput-object v0, p0, Landroidx/window/embedding/f0$b;->d:Landroidx/window/embedding/f0$a;

    .line 16
    return-void
.end method


# virtual methods
.method public final a()Landroidx/window/embedding/f0;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/f0;

    .line 3
    iget-object v1, p0, Landroidx/window/embedding/f0$b;->a:Landroidx/window/embedding/e0;

    .line 5
    iget-object v2, p0, Landroidx/window/embedding/f0$b;->b:Landroidx/window/embedding/f0$a;

    .line 7
    iget-object v3, p0, Landroidx/window/embedding/f0$b;->c:Landroidx/window/embedding/f0$a;

    .line 9
    iget-object v4, p0, Landroidx/window/embedding/f0$b;->d:Landroidx/window/embedding/f0$a;

    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/window/embedding/f0;-><init>(Landroidx/window/embedding/e0;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    return-object v0
.end method

.method public final b(Landroidx/window/embedding/e0;)Landroidx/window/embedding/f0$b;
    .locals 1
    .param p1    # Landroidx/window/embedding/e0;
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
    const-string v0, "background"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/window/embedding/f0$b;->a:Landroidx/window/embedding/e0;

    .line 8
    return-object p0
.end method

.method public final c(Landroidx/window/embedding/f0$a;)Landroidx/window/embedding/f0$b;
    .locals 1
    .param p1    # Landroidx/window/embedding/f0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x7
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "spec"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/window/embedding/f0$b;->d:Landroidx/window/embedding/f0$a;

    .line 8
    return-object p0
.end method

.method public final d(Landroidx/window/embedding/f0$a;)Landroidx/window/embedding/f0$b;
    .locals 1
    .param p1    # Landroidx/window/embedding/f0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x7
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "spec"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/window/embedding/f0$b;->c:Landroidx/window/embedding/f0$a;

    .line 8
    return-object p0
.end method

.method public final e(Landroidx/window/embedding/f0$a;)Landroidx/window/embedding/f0$b;
    .locals 1
    .param p1    # Landroidx/window/embedding/f0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x7
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "spec"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/window/embedding/f0$b;->b:Landroidx/window/embedding/f0$a;

    .line 8
    return-object p0
.end method
