.class public final Landroidx/window/layout/a0;
.super Ljava/lang/Object;
.source "WindowMetricsCalculatorCompat.kt"

# interfaces
.implements Landroidx/window/layout/z;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R*\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\u0008\u0012\u0004\u0012\u00020\u0014`\u00158\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/window/layout/a0;",
        "Landroidx/window/layout/z;",
        "Landroidx/window/layout/util/l;",
        "densityCompatHelper",
        "<init>",
        "(Landroidx/window/layout/util/l;)V",
        "Landroid/content/Context;",
        "context",
        "Landroidx/window/layout/w;",
        "c",
        "(Landroid/content/Context;)Landroidx/window/layout/w;",
        "Landroid/app/Activity;",
        "activity",
        "d",
        "(Landroid/app/Activity;)Landroidx/window/layout/w;",
        "e",
        "f",
        "b",
        "Landroidx/window/layout/util/l;",
        "Ljava/util/ArrayList;",
        "",
        "Lkotlin/collections/ArrayList;",
        "Ljava/util/ArrayList;",
        "g",
        "()Ljava/util/ArrayList;",
        "insetsTypeMasks",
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
.field private final b:Landroidx/window/layout/util/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/window/layout/a0;-><init>(Landroidx/window/layout/util/l;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/window/layout/util/l;)V
    .locals 8
    .param p1    # Landroidx/window/layout/util/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "densityCompatHelper"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/window/layout/a0;->b:Landroidx/window/layout/util/l;

    const/4 p1, 0x1

    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 p1, 0x2

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 p1, 0x4

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 p1, 0x8

    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 p1, 0x10

    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 p1, 0x20

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 p1, 0x40

    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/16 p1, 0x80

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    filled-new-array/range {v0 .. v7}, [Ljava/lang/Integer;

    move-result-object p1

    .line 12
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->t([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Landroidx/window/layout/a0;->c:Ljava/util/ArrayList;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/window/layout/util/l;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 13
    sget-object p1, Landroidx/window/layout/util/l;->a:Landroidx/window/layout/util/l$a;

    invoke-virtual {p1}, Landroidx/window/layout/util/l$a;->a()Landroidx/window/layout/util/l;

    move-result-object p1

    .line 14
    :cond_0
    invoke-direct {p0, p1}, Landroidx/window/layout/a0;-><init>(Landroidx/window/layout/util/l;)V

    return-void
.end method


# virtual methods
.method public c(Landroid/content/Context;)Landroidx/window/layout/w;
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/layout/util/u;->a:Landroidx/window/layout/util/u$a;

    .line 8
    invoke-virtual {v0}, Landroidx/window/layout/util/u$a;->a()Landroidx/window/layout/util/u;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Landroidx/window/layout/a0;->b:Landroidx/window/layout/util/l;

    .line 14
    invoke-interface {v0, p1, v1}, Landroidx/window/layout/util/u;->b(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public d(Landroid/app/Activity;)Landroidx/window/layout/w;
    .locals 2
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/layout/util/u;->a:Landroidx/window/layout/util/u$a;

    .line 8
    invoke-virtual {v0}, Landroidx/window/layout/util/u$a;->a()Landroidx/window/layout/util/u;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Landroidx/window/layout/a0;->b:Landroidx/window/layout/util/l;

    .line 14
    invoke-interface {v0, p1, v1}, Landroidx/window/layout/util/u;->c(Landroid/app/Activity;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public e(Landroid/app/Activity;)Landroidx/window/layout/w;
    .locals 2
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/layout/util/u;->a:Landroidx/window/layout/util/u$a;

    .line 8
    invoke-virtual {v0}, Landroidx/window/layout/util/u$a;->a()Landroidx/window/layout/util/u;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Landroidx/window/layout/a0;->b:Landroidx/window/layout/util/l;

    .line 14
    invoke-interface {v0, p1, v1}, Landroidx/window/layout/util/u;->d(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public f(Landroid/content/Context;)Landroidx/window/layout/w;
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/layout/util/u;->a:Landroidx/window/layout/util/u$a;

    .line 8
    invoke-virtual {v0}, Landroidx/window/layout/util/u$a;->a()Landroidx/window/layout/util/u;

    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Landroidx/window/layout/a0;->b:Landroidx/window/layout/util/l;

    .line 14
    invoke-interface {v0, p1, v1}, Landroidx/window/layout/util/u;->d(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final g()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/layout/a0;->c:Ljava/util/ArrayList;

    .line 3
    return-object v0
.end method
