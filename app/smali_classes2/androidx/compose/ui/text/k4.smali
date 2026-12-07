.class public final Landroidx/compose/ui/text/k4;
.super Ljava/lang/Object;
.source "TextMeasurer.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\r\u0010\u000eR\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/compose/ui/text/k4;",
        "",
        "",
        "capacity",
        "<init>",
        "(I)V",
        "Landroidx/compose/ui/text/l4;",
        "key",
        "Landroidx/compose/ui/text/m4;",
        "a",
        "(Landroidx/compose/ui/text/l4;)Landroidx/compose/ui/text/m4;",
        "value",
        "",
        "b",
        "(Landroidx/compose/ui/text/l4;Landroidx/compose/ui/text/m4;)V",
        "Landroidx/collection/k1;",
        "Landroidx/compose/ui/text/r;",
        "Landroidx/collection/k1;",
        "cache",
        "Landroidx/compose/ui/text/r;",
        "singleSizeCacheInput",
        "c",
        "Landroidx/compose/ui/text/m4;",
        "singleSizeCacheResult",
        "ui-text"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final a:Landroidx/collection/k1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/k1<",
            "Landroidx/compose/ui/text/r;",
            "Landroidx/compose/ui/text/m4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/text/r;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/text/m4;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1}, Landroidx/compose/ui/text/k4;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    .line 3
    new-instance v0, Landroidx/collection/k1;

    invoke-direct {v0, p1}, Landroidx/collection/k1;-><init>(I)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 4
    :goto_0
    iput-object v0, p0, Landroidx/compose/ui/text/k4;->a:Landroidx/collection/k1;

    return-void
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/16 p1, 0x8

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/k4;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/text/l4;)Landroidx/compose/ui/text/m4;
    .locals 2
    .param p1    # Landroidx/compose/ui/text/l4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/r;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/ui/text/r;-><init>(Landroidx/compose/ui/text/l4;)V

    .line 6
    iget-object p1, p0, Landroidx/compose/ui/text/k4;->a:Landroidx/collection/k1;

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1, v0}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/compose/ui/text/m4;

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/text/k4;->b:Landroidx/compose/ui/text/r;

    .line 20
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_3

    .line 26
    iget-object p1, p0, Landroidx/compose/ui/text/k4;->c:Landroidx/compose/ui/text/m4;

    .line 28
    :goto_0
    if-nez p1, :cond_1

    .line 30
    return-object v1

    .line 31
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/text/g0;->m()Landroidx/compose/ui/text/j0;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->a()Z

    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 45
    return-object v1

    .line 46
    :cond_2
    return-object p1

    .line 47
    :cond_3
    return-object v1
.end method

.method public final b(Landroidx/compose/ui/text/l4;Landroidx/compose/ui/text/m4;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/text/l4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/k4;->a:Landroidx/collection/k1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/ui/text/r;

    .line 7
    invoke-direct {v1, p1}, Landroidx/compose/ui/text/r;-><init>(Landroidx/compose/ui/text/l4;)V

    .line 10
    invoke-virtual {v0, v1, p2}, Landroidx/collection/k1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Landroidx/compose/ui/text/r;

    .line 16
    invoke-direct {v0, p1}, Landroidx/compose/ui/text/r;-><init>(Landroidx/compose/ui/text/l4;)V

    .line 19
    iput-object v0, p0, Landroidx/compose/ui/text/k4;->b:Landroidx/compose/ui/text/r;

    .line 21
    iput-object p2, p0, Landroidx/compose/ui/text/k4;->c:Landroidx/compose/ui/text/m4;

    .line 23
    return-void
.end method
