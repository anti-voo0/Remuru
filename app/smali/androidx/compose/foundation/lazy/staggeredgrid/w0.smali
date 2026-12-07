.class public final Landroidx/compose/foundation/lazy/staggeredgrid/w0;
.super Ljava/lang/Object;
.source "LazyStaggeredGridSpan.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/staggeredgrid/w0;",
        "",
        "Landroidx/compose/foundation/lazy/layout/p;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/l;",
        "intervals",
        "<init>",
        "(Landroidx/compose/foundation/lazy/layout/p;)V",
        "",
        "itemIndex",
        "",
        "b",
        "(I)Z",
        "a",
        "Landroidx/compose/foundation/lazy/layout/p;",
        "()Landroidx/compose/foundation/lazy/layout/p;",
        "foundation"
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
.field public static final b:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/layout/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/lazy/layout/p<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/l;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/p;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/layout/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/p<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/l;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/w0;->a:Landroidx/compose/foundation/lazy/layout/p;

    .line 6
    return-void
.end method


# virtual methods
.method public final a()Landroidx/compose/foundation/lazy/layout/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/lazy/layout/p<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/l;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/w0;->a:Landroidx/compose/foundation/lazy/layout/p;

    .line 3
    return-object v0
.end method

.method public final b(I)Z
    .locals 2

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/w0;->a:Landroidx/compose/foundation/lazy/layout/p;

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/p;->m()I

    .line 8
    move-result v0

    .line 9
    if-ge p1, v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/w0;->a:Landroidx/compose/foundation/lazy/layout/p;

    .line 13
    invoke-interface {v0, p1}, Landroidx/compose/foundation/lazy/layout/p;->get(I)Landroidx/compose/foundation/lazy/layout/p$a;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/p$a;->c()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/compose/foundation/lazy/staggeredgrid/l;

    .line 23
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/staggeredgrid/l;->b()Lkotlin/jvm/functions/Function1;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/p$a;->b()I

    .line 30
    move-result v0

    .line 31
    sub-int/2addr p1, v0

    .line 32
    if-eqz v1, :cond_0

    .line 34
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object p1

    .line 38
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    move-result-object p1

    .line 42
    sget-object v0, Landroidx/compose/foundation/lazy/staggeredgrid/f1;->b:Landroidx/compose/foundation/lazy/staggeredgrid/f1$a;

    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    invoke-static {}, Landroidx/compose/foundation/lazy/staggeredgrid/f1;->a()Landroidx/compose/foundation/lazy/staggeredgrid/f1;

    .line 50
    move-result-object v0

    .line 51
    if-ne p1, v0, :cond_0

    .line 53
    const/4 p1, 0x1

    .line 54
    return p1

    .line 55
    :cond_0
    const/4 p1, 0x0

    .line 56
    return p1
.end method
