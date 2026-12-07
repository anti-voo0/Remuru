.class public final Landroidx/window/embedding/z0;
.super Ljava/lang/Object;
.source "OverlayAttributesCalculatorParams.kt"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0014\u0008\u0007\u0018\u00002\u00020\u0001B1\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u001b\u001a\u0004\u0008\u0014\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u001c\u001a\u0004\u0008\u0010\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/window/embedding/z0;",
        "",
        "Landroidx/window/layout/w;",
        "parentWindowMetrics",
        "Landroid/content/res/Configuration;",
        "parentConfiguration",
        "Landroidx/window/layout/v;",
        "parentWindowLayoutInfo",
        "",
        "overlayTag",
        "Landroidx/window/embedding/y0;",
        "defaultOverlayAttributes",
        "<init>",
        "(Landroidx/window/layout/w;Landroid/content/res/Configuration;Landroidx/window/layout/v;Ljava/lang/String;Landroidx/window/embedding/y0;)V",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Landroidx/window/layout/w;",
        "e",
        "()Landroidx/window/layout/w;",
        "b",
        "Landroid/content/res/Configuration;",
        "c",
        "()Landroid/content/res/Configuration;",
        "Landroidx/window/layout/v;",
        "d",
        "()Landroidx/window/layout/v;",
        "Ljava/lang/String;",
        "Landroidx/window/embedding/y0;",
        "()Landroidx/window/embedding/y0;",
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
.field private final a:Landroidx/window/layout/w;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroid/content/res/Configuration;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/window/layout/v;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/window/embedding/y0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/window/layout/w;Landroid/content/res/Configuration;Landroidx/window/layout/v;Ljava/lang/String;Landroidx/window/embedding/y0;)V
    .locals 1
    .param p1    # Landroidx/window/layout/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/Configuration;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/window/layout/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/window/embedding/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "parentWindowMetrics"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "parentConfiguration"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "parentWindowLayoutInfo"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "overlayTag"

    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    const-string v0, "defaultOverlayAttributes"

    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    iput-object p1, p0, Landroidx/window/embedding/z0;->a:Landroidx/window/layout/w;

    .line 31
    iput-object p2, p0, Landroidx/window/embedding/z0;->b:Landroid/content/res/Configuration;

    .line 33
    iput-object p3, p0, Landroidx/window/embedding/z0;->c:Landroidx/window/layout/v;

    .line 35
    iput-object p4, p0, Landroidx/window/embedding/z0;->d:Ljava/lang/String;

    .line 37
    iput-object p5, p0, Landroidx/window/embedding/z0;->e:Landroidx/window/embedding/y0;

    .line 39
    return-void
.end method


# virtual methods
.method public final a()Landroidx/window/embedding/y0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/z0;->e:Landroidx/window/embedding/y0;

    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/z0;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final c()Landroid/content/res/Configuration;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/z0;->b:Landroid/content/res/Configuration;

    .line 3
    return-object v0
.end method

.method public final d()Landroidx/window/layout/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/z0;->c:Landroidx/window/layout/v;

    .line 3
    return-object v0
.end method

.method public final e()Landroidx/window/layout/w;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/z0;->a:Landroidx/window/layout/w;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    const-class v1, Landroidx/window/embedding/z0;

    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    const-string v1, ":{parentWindowMetrics="

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    iget-object v1, p0, Landroidx/window/embedding/z0;->a:Landroidx/window/layout/w;

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    const-string v1, "parentConfiguration="

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    iget-object v1, p0, Landroidx/window/embedding/z0;->b:Landroid/content/res/Configuration;

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    const-string v1, "parentWindowLayoutInfo="

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    iget-object v1, p0, Landroidx/window/embedding/z0;->c:Landroidx/window/layout/v;

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    const-string v1, "overlayTag="

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    iget-object v1, p0, Landroidx/window/embedding/z0;->d:Ljava/lang/String;

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    const-string v1, "defaultOverlayAttributes="

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    iget-object v1, p0, Landroidx/window/embedding/z0;->e:Landroidx/window/embedding/y0;

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object v0

    .line 65
    return-object v0
.end method
