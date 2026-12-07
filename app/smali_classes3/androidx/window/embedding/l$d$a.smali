.class public final Landroidx/window/embedding/l$d$a;
.super Ljava/lang/Object;
.source "DividerAttributes.kt"


# annotations
.annotation build Landroidx/window/c;
    version = 0x6
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/l$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\u000c\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\u0008\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u0017R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/window/embedding/l$d$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/window/embedding/l$d;",
        "original",
        "(Landroidx/window/embedding/l$d;)V",
        "",
        "widthDp",
        "e",
        "(I)Landroidx/window/embedding/l$d$a;",
        "color",
        "b",
        "Landroidx/window/embedding/l$c;",
        "dragRange",
        "c",
        "(Landroidx/window/embedding/l$c;)Landroidx/window/embedding/l$d$a;",
        "",
        "allowed",
        "d",
        "(Z)Landroidx/window/embedding/l$d$a;",
        "a",
        "()Landroidx/window/embedding/l$d;",
        "I",
        "Landroidx/window/embedding/l$c;",
        "Z",
        "isDraggingToFullscreenAllowed",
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
.field private a:I
    .annotation build Landroidx/annotation/g0;
        from = -0x1L
    .end annotation
.end field

.field private b:I
    .annotation build Landroidx/annotation/l;
    .end annotation
.end field

.field private c:Landroidx/window/embedding/l$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/window/embedding/l$d$a;->a:I

    const/high16 v0, -0x1000000

    .line 3
    iput v0, p0, Landroidx/window/embedding/l$d$a;->b:I

    .line 4
    sget-object v0, Landroidx/window/embedding/l$c;->b:Landroidx/window/embedding/l$c;

    iput-object v0, p0, Landroidx/window/embedding/l$d$a;->c:Landroidx/window/embedding/l$c;

    return-void
.end method

.method public constructor <init>(Landroidx/window/embedding/l$d;)V
    .locals 1
    .param p1    # Landroidx/window/embedding/l$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .prologue
    const-string v0, "original"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Landroidx/window/embedding/l$d$a;-><init>()V

    .line 6
    invoke-virtual {p1}, Landroidx/window/embedding/l;->b()I

    move-result v0

    iput v0, p0, Landroidx/window/embedding/l$d$a;->a:I

    .line 7
    invoke-virtual {p1}, Landroidx/window/embedding/l$d;->c()Landroidx/window/embedding/l$c;

    move-result-object v0

    iput-object v0, p0, Landroidx/window/embedding/l$d$a;->c:Landroidx/window/embedding/l$c;

    .line 8
    invoke-virtual {p1}, Landroidx/window/embedding/l;->a()I

    move-result v0

    iput v0, p0, Landroidx/window/embedding/l$d$a;->b:I

    .line 9
    invoke-virtual {p1}, Landroidx/window/embedding/l$d;->d()Z

    move-result p1

    iput-boolean p1, p0, Landroidx/window/embedding/l$d$a;->d:Z

    return-void
.end method


# virtual methods
.method public final a()Landroidx/window/embedding/l$d;
    .locals 6
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/l$d;

    .line 3
    iget v1, p0, Landroidx/window/embedding/l$d$a;->a:I

    .line 5
    iget v2, p0, Landroidx/window/embedding/l$d$a;->b:I

    .line 7
    iget-object v3, p0, Landroidx/window/embedding/l$d$a;->c:Landroidx/window/embedding/l$c;

    .line 9
    iget-boolean v4, p0, Landroidx/window/embedding/l$d$a;->d:Z

    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/window/embedding/l$d;-><init>(IILandroidx/window/embedding/l$c;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    return-object v0
.end method

.method public final b(I)Landroidx/window/embedding/l$d$a;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/l;->c:Landroidx/window/embedding/l$b;

    .line 3
    invoke-static {v0, p1}, Landroidx/window/embedding/l$b;->a(Landroidx/window/embedding/l$b;I)V

    .line 6
    iput p1, p0, Landroidx/window/embedding/l$d$a;->b:I

    .line 8
    return-object p0
.end method

.method public final c(Landroidx/window/embedding/l$c;)Landroidx/window/embedding/l$d$a;
    .locals 1
    .param p1    # Landroidx/window/embedding/l$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "dragRange"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/window/embedding/l$d$a;->c:Landroidx/window/embedding/l$c;

    .line 8
    return-object p0
.end method

.method public final d(Z)Landroidx/window/embedding/l$d$a;
    .locals 0
    .annotation build Landroidx/window/c;
        version = 0x7
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/window/embedding/l$d$a;->d:Z

    .line 3
    return-object p0
.end method

.method public final e(I)Landroidx/window/embedding/l$d$a;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = -0x1L
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/l;->c:Landroidx/window/embedding/l$b;

    .line 3
    invoke-static {v0, p1}, Landroidx/window/embedding/l$b;->b(Landroidx/window/embedding/l$b;I)V

    .line 6
    iput p1, p0, Landroidx/window/embedding/l$d$a;->a:I

    .line 8
    return-object p0
.end method
