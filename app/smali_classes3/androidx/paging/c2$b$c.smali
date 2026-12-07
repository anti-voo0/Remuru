.class public final Landroidx/paging/c2$b$c;
.super Landroidx/paging/c2$b;
.source "PageFetcher.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/c2$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\u0008\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u000b\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/paging/c2$b$c;",
        "Landroidx/paging/c2$b;",
        "",
        "triggerRemoteRefresh",
        "Landroidx/paging/c2$e;",
        "type",
        "<init>",
        "(ZLandroidx/paging/c2$e;)V",
        "b",
        "Z",
        "()Z",
        "c",
        "Landroidx/paging/c2$e;",
        "()Landroidx/paging/c2$e;",
        "paging-common"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final b:Z

.field private final c:Landroidx/paging/c2$e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLandroidx/paging/c2$e;)V
    .locals 2
    .param p2    # Landroidx/paging/c2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "type"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {p0, v0, v1}, Landroidx/paging/c2$b;-><init>(Landroidx/paging/r1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    iput-boolean p1, p0, Landroidx/paging/c2$b$c;->b:Z

    .line 14
    iput-object p2, p0, Landroidx/paging/c2$b$c;->c:Landroidx/paging/c2$e;

    .line 16
    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/paging/c2$b$c;->b:Z

    .line 3
    return v0
.end method

.method public final c()Landroidx/paging/c2$e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/c2$b$c;->c:Landroidx/paging/c2$e;

    .line 3
    return-object v0
.end method
