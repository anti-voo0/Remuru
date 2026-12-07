.class public final Landroidx/window/embedding/l$e$a;
.super Ljava/lang/Object;
.source "DividerAttributes.kt"


# annotations
.annotation build Landroidx/window/c;
    version = 0x6
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/l$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\t\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\u000c\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\u000f\u0010\r\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0016\u0010\u0008\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/window/embedding/l$e$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/window/embedding/l$e;",
        "original",
        "(Landroidx/window/embedding/l$e;)V",
        "",
        "widthDp",
        "c",
        "(I)Landroidx/window/embedding/l$e$a;",
        "color",
        "b",
        "a",
        "()Landroidx/window/embedding/l$e;",
        "I",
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


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/window/embedding/l$e$a;->a:I

    const/high16 v0, -0x1000000

    .line 3
    iput v0, p0, Landroidx/window/embedding/l$e$a;->b:I

    return-void
.end method

.method public constructor <init>(Landroidx/window/embedding/l$e;)V
    .locals 1
    .param p1    # Landroidx/window/embedding/l$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .prologue
    const-string v0, "original"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Landroidx/window/embedding/l$e$a;-><init>()V

    .line 5
    invoke-virtual {p1}, Landroidx/window/embedding/l;->b()I

    move-result v0

    iput v0, p0, Landroidx/window/embedding/l$e$a;->a:I

    .line 6
    invoke-virtual {p1}, Landroidx/window/embedding/l;->a()I

    move-result p1

    iput p1, p0, Landroidx/window/embedding/l$e$a;->b:I

    return-void
.end method


# virtual methods
.method public final a()Landroidx/window/embedding/l$e;
    .locals 4
    .annotation build Landroidx/window/c;
        version = 0x6
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/l$e;

    .line 3
    iget v1, p0, Landroidx/window/embedding/l$e$a;->a:I

    .line 5
    iget v2, p0, Landroidx/window/embedding/l$e$a;->b:I

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3}, Landroidx/window/embedding/l;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    return-object v0
.end method

.method public final b(I)Landroidx/window/embedding/l$e$a;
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
    iput p1, p0, Landroidx/window/embedding/l$e$a;->b:I

    .line 8
    return-object p0
.end method

.method public final c(I)Landroidx/window/embedding/l$e$a;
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
    iput p1, p0, Landroidx/window/embedding/l$e$a;->a:I

    .line 8
    return-object p0
.end method
