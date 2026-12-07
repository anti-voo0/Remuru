.class final Landroidx/compose/runtime/composer/linkbuffer/p;
.super Landroidx/compose/runtime/composer/linkbuffer/i0;
.source "SlotTable.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\tH\u0096\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0002\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0015\u0010\u0011\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/p;",
        "Landroidx/compose/runtime/composer/linkbuffer/i0;",
        "parent",
        "",
        "index",
        "<init>",
        "(Landroidx/compose/runtime/composer/linkbuffer/i0;I)V",
        "Landroidx/compose/runtime/composer/linkbuffer/t;",
        "addressSpace",
        "",
        "a",
        "(Landroidx/compose/runtime/composer/linkbuffer/t;)Ljava/lang/Object;",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "Landroidx/compose/runtime/composer/linkbuffer/i0;",
        "c",
        "()Landroidx/compose/runtime/composer/linkbuffer/i0;",
        "b",
        "I",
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
.field private final a:Landroidx/compose/runtime/composer/linkbuffer/i0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/i0;I)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/i0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/runtime/composer/linkbuffer/i0;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/p;->a:Landroidx/compose/runtime/composer/linkbuffer/i0;

    .line 7
    iput p2, p0, Landroidx/compose/runtime/composer/linkbuffer/p;->b:I

    .line 9
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/runtime/composer/linkbuffer/t;)Ljava/lang/Object;
    .locals 2
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/k0;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/p;->a:Landroidx/compose/runtime/composer/linkbuffer/i0;

    .line 5
    invoke-virtual {v1, p1}, Landroidx/compose/runtime/composer/linkbuffer/i0;->a(Landroidx/compose/runtime/composer/linkbuffer/t;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/p;->b:I

    .line 11
    invoke-direct {v0, p1, v1}, Landroidx/compose/runtime/composer/linkbuffer/k0;-><init>(Ljava/lang/Object;I)V

    .line 14
    return-object v0
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/p;->b:I

    .line 3
    return v0
.end method

.method public final c()Landroidx/compose/runtime/composer/linkbuffer/i0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/p;->a:Landroidx/compose/runtime/composer/linkbuffer/i0;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/runtime/composer/linkbuffer/p;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/runtime/composer/linkbuffer/p;

    .line 7
    iget-object v0, p1, Landroidx/compose/runtime/composer/linkbuffer/p;->a:Landroidx/compose/runtime/composer/linkbuffer/i0;

    .line 9
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/p;->a:Landroidx/compose/runtime/composer/linkbuffer/i0;

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget p1, p1, Landroidx/compose/runtime/composer/linkbuffer/p;->b:I

    .line 19
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/p;->b:I

    .line 21
    if-ne p1, v0, :cond_0

    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/p;->b:I

    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 5
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/p;->a:Landroidx/compose/runtime/composer/linkbuffer/i0;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 10
    move-result v1

    .line 11
    add-int/2addr v1, v0

    .line 12
    return v1
.end method
