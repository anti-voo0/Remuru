.class final Landroidx/compose/runtime/composer/linkbuffer/i;
.super Ljava/lang/Object;
.source "SlotTable.kt"

# interfaces
.implements Ljava/util/Iterator;
.implements Lkotlin/jvm/internal/markers/KMappedMarker;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Landroidx/compose/runtime/tooling/q;",
        ">;",
        "Lkotlin/jvm/internal/markers/KMappedMarker;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000b\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H\u0096\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0012\u0010\u0014R\u001a\u0010\u0016\u001a\u00060\u0005j\u0002`\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/i;",
        "",
        "Landroidx/compose/runtime/tooling/q;",
        "Landroidx/compose/runtime/composer/linkbuffer/r;",
        "table",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;",
        "address",
        "<init>",
        "(Landroidx/compose/runtime/composer/linkbuffer/r;I)V",
        "",
        "c",
        "()V",
        "",
        "hasNext",
        "()Z",
        "b",
        "()Landroidx/compose/runtime/tooling/q;",
        "a",
        "Landroidx/compose/runtime/composer/linkbuffer/r;",
        "()Landroidx/compose/runtime/composer/linkbuffer/r;",
        "I",
        "nextGroup",
        "version",
        "runtime"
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
.field private final a:Landroidx/compose/runtime/composer/linkbuffer/r;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I

.field private final c:I


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/r;I)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/r;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 6
    iput p2, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->b:I

    .line 8
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/r;->z0()I

    .line 11
    move-result p2

    .line 12
    iput p2, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->c:I

    .line 14
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/r;->s0()Z

    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 20
    invoke-static {}, Landroidx/compose/runtime/composer/linkbuffer/d0;->t()V

    .line 23
    :cond_0
    return-void
.end method

.method private final c()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->z0()I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->c:I

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    invoke-static {}, Landroidx/compose/runtime/composer/linkbuffer/d0;->t()V

    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public final a()Landroidx/compose/runtime/composer/linkbuffer/r;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    return-object v0
.end method

.method public b()Landroidx/compose/runtime/tooling/q;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/i;->c()V

    .line 4
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->b:I

    .line 6
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 8
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->O0(I)I

    .line 11
    move-result v1

    .line 12
    iput v1, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->b:I

    .line 14
    new-instance v1, Landroidx/compose/runtime/composer/linkbuffer/a0;

    .line 16
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 18
    iget v3, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->c:I

    .line 20
    invoke-direct {v1, v2, v0, v3}, Landroidx/compose/runtime/composer/linkbuffer/a0;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;II)V

    .line 23
    return-object v1
.end method

.method public hasNext()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/i;->b:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/i;->b()Landroidx/compose/runtime/tooling/q;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public remove()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method
