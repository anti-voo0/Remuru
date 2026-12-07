.class final Landroidx/compose/foundation/lazy/layout/t1$a;
.super Ljava/lang/Object;
.source "LazyLayoutPrefetchState.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/z2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/lazy/layout/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u0014R\u0017\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/t1$a;",
        "Landroidx/compose/foundation/lazy/layout/z2;",
        "",
        "nestedPrefetchItemCount",
        "<init>",
        "(Landroidx/compose/foundation/lazy/layout/t1;I)V",
        "index",
        "",
        "d",
        "(I)V",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "b",
        "(IJ)V",
        "a",
        "I",
        "e",
        "()I",
        "",
        "Landroidx/compose/foundation/lazy/layout/f3;",
        "Ljava/util/List;",
        "_requests",
        "",
        "f",
        "()Ljava/util/List;",
        "requests",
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


# instance fields
.field private final a:I

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/layout/f3;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/foundation/lazy/layout/t1;


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/t1;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->c:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->a:I

    .line 8
    new-instance p1, Ljava/util/ArrayList;

    .line 10
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->b:Ljava/util/List;

    .line 15
    return-void
.end method


# virtual methods
.method public b(IJ)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->c:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/t1;->f()Landroidx/compose/foundation/lazy/layout/d3;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->b:Ljava/util/List;

    .line 12
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->c:Landroidx/compose/foundation/lazy/layout/t1;

    .line 14
    invoke-static {v2}, Landroidx/compose/foundation/lazy/layout/t1;->a(Landroidx/compose/foundation/lazy/layout/t1;)Landroidx/compose/foundation/lazy/layout/e3;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, p1, p2, p3, v2}, Landroidx/compose/foundation/lazy/layout/d3;->e(IJLandroidx/compose/foundation/lazy/layout/e3;)Landroidx/compose/foundation/lazy/layout/f3;

    .line 21
    move-result-object p1

    .line 22
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    return-void
.end method

.method public d(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->c:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/t1;->f()Landroidx/compose/foundation/lazy/layout/d3;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->b:Ljava/util/List;

    .line 12
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->c:Landroidx/compose/foundation/lazy/layout/t1;

    .line 14
    invoke-static {v2}, Landroidx/compose/foundation/lazy/layout/t1;->a(Landroidx/compose/foundation/lazy/layout/t1;)Landroidx/compose/foundation/lazy/layout/e3;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, p1, v2}, Landroidx/compose/foundation/lazy/layout/d3;->d(ILandroidx/compose/foundation/lazy/layout/e3;)Landroidx/compose/foundation/lazy/layout/f3;

    .line 21
    move-result-object p1

    .line 22
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    return-void
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->a:I

    .line 3
    return v0
.end method

.method public final f()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/layout/f3;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/t1$a;->b:Ljava/util/List;

    .line 3
    return-object v0
.end method
