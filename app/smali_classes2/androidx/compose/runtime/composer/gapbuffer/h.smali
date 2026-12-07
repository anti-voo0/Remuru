.class final Landroidx/compose/runtime/composer/gapbuffer/h;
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
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\r\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H\u0096\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0016\u001a\u0004\u0008\u0012\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0016\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/gapbuffer/h;",
        "",
        "Landroidx/compose/runtime/tooling/q;",
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "table",
        "",
        "start",
        "end",
        "<init>",
        "(Landroidx/compose/runtime/composer/gapbuffer/n;II)V",
        "",
        "d",
        "()V",
        "",
        "hasNext",
        "()Z",
        "c",
        "()Landroidx/compose/runtime/tooling/q;",
        "a",
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "b",
        "()Landroidx/compose/runtime/composer/gapbuffer/n;",
        "I",
        "()I",
        "index",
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
.field private final a:Landroidx/compose/runtime/composer/gapbuffer/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private c:I

.field private final d:I


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/composer/gapbuffer/n;II)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 6
    iput p3, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->b:I

    .line 8
    iput p2, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->c:I

    .line 10
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->x0()I

    .line 13
    move-result p2

    .line 14
    iput p2, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->d:I

    .line 16
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->y0()Z

    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 22
    invoke-static {}, Landroidx/compose/runtime/composer/gapbuffer/p;->o0()V

    .line 25
    :cond_0
    return-void
.end method

.method private final d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->x0()I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->d:I

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    invoke-static {}, Landroidx/compose/runtime/composer/gapbuffer/p;->o0()V

    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->b:I

    .line 3
    return v0
.end method

.method public final b()Landroidx/compose/runtime/composer/gapbuffer/n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    return-object v0
.end method

.method public c()Landroidx/compose/runtime/tooling/q;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/h;->d()V

    .line 4
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->c:I

    .line 6
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 8
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 15
    move-result v1

    .line 16
    add-int/2addr v1, v0

    .line 17
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->c:I

    .line 19
    new-instance v1, Landroidx/compose/runtime/composer/gapbuffer/o;

    .line 21
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 23
    iget v3, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->d:I

    .line 25
    invoke-direct {v1, v2, v0, v3}, Landroidx/compose/runtime/composer/gapbuffer/o;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;II)V

    .line 28
    return-object v1
.end method

.method public hasNext()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->c:I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/h;->b:I

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/h;->c()Landroidx/compose/runtime/tooling/q;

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
