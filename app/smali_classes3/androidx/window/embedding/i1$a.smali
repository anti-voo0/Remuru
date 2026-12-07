.class public final Landroidx/window/embedding/i1$a;
.super Ljava/lang/Object;
.source "OverlayCreateParams.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/i1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOverlayCreateParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayCreateParams.kt\nandroidx/window/embedding/OverlayCreateParams$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/window/embedding/i1$a;",
        "",
        "<init>",
        "()V",
        "",
        "tag",
        "c",
        "(Ljava/lang/String;)Landroidx/window/embedding/i1$a;",
        "Landroidx/window/embedding/y0;",
        "attrs",
        "b",
        "(Landroidx/window/embedding/y0;)Landroidx/window/embedding/i1$a;",
        "Landroidx/window/embedding/i1;",
        "a",
        "()Landroidx/window/embedding/i1;",
        "Ljava/lang/String;",
        "Landroidx/window/embedding/y0;",
        "launchAttrs",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nOverlayCreateParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayCreateParams.kt\nandroidx/window/embedding/OverlayCreateParams$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"
    }
.end annotation


# instance fields
.field private a:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Landroidx/window/embedding/y0;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a()Landroidx/window/embedding/i1;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/window/embedding/i1;

    .line 3
    iget-object v1, p0, Landroidx/window/embedding/i1$a;->a:Ljava/lang/String;

    .line 5
    if-nez v1, :cond_0

    .line 7
    sget-object v1, Landroidx/window/embedding/i1;->c:Landroidx/window/embedding/i1$b;

    .line 9
    invoke-virtual {v1}, Landroidx/window/embedding/i1$b;->a()Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    :cond_0
    iget-object v2, p0, Landroidx/window/embedding/i1$a;->b:Landroidx/window/embedding/y0;

    .line 15
    if-nez v2, :cond_1

    .line 17
    new-instance v2, Landroidx/window/embedding/y0$a;

    .line 19
    invoke-direct {v2}, Landroidx/window/embedding/y0$a;-><init>()V

    .line 22
    invoke-virtual {v2}, Landroidx/window/embedding/y0$a;->a()Landroidx/window/embedding/y0;

    .line 25
    move-result-object v2

    .line 26
    :cond_1
    invoke-direct {v0, v1, v2}, Landroidx/window/embedding/i1;-><init>(Ljava/lang/String;Landroidx/window/embedding/y0;)V

    .line 29
    return-object v0
.end method

.method public final b(Landroidx/window/embedding/y0;)Landroidx/window/embedding/i1$a;
    .locals 1
    .param p1    # Landroidx/window/embedding/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "attrs"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/window/embedding/i1$a;->b:Landroidx/window/embedding/y0;

    .line 8
    return-object p0
.end method

.method public final c(Ljava/lang/String;)Landroidx/window/embedding/i1$a;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "tag"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/window/embedding/i1$a;->a:Ljava/lang/String;

    .line 8
    return-object p0
.end method
