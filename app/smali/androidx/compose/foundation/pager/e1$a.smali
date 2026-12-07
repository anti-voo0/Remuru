.class public final Landroidx/compose/foundation/pager/e1$a;
.super Ljava/lang/Object;
.source "PagerScrollScope.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/x1;
.implements Landroidx/compose/foundation/gestures/d4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/pager/e1;->a(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/d4;)Landroidx/compose/foundation/lazy/layout/x1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u0008\r*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0012\u00a8\u0006\u001a"
    }
    d2 = {
        "androidx/compose/foundation/pager/e1$a",
        "Landroidx/compose/foundation/lazy/layout/x1;",
        "Landroidx/compose/foundation/gestures/d4;",
        "",
        "index",
        "offset",
        "",
        "e",
        "(II)V",
        "targetIndex",
        "targetOffset",
        "g",
        "(II)I",
        "",
        "pixels",
        "f",
        "(F)F",
        "c",
        "()I",
        "firstVisibleItemIndex",
        "i",
        "firstVisibleItemScrollOffset",
        "d",
        "lastVisibleItemIndex",
        "a",
        "itemCount",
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
.field private final synthetic a:Landroidx/compose/foundation/gestures/d4;

.field final synthetic b:Landroidx/compose/foundation/pager/o1;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/d4;Landroidx/compose/foundation/pager/o1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Landroidx/compose/foundation/pager/e1$a;->a:Landroidx/compose/foundation/gestures/d4;

    .line 8
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->O()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->U()Landroidx/compose/foundation/pager/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/pager/l0;->X()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/foundation/pager/p;

    .line 17
    invoke-interface {v0}, Landroidx/compose/foundation/pager/p;->getIndex()I

    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public e(II)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    const/4 v1, 0x0

    .line 9
    cmpg-float v2, v0, v1

    .line 11
    if-nez v2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    int-to-float p2, p2

    .line 15
    div-float v1, p2, v0

    .line 17
    :goto_0
    iget-object p2, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p2, p1, v1, v0}, Landroidx/compose/foundation/pager/o1;->U0(IFZ)V

    .line 23
    return-void
.end method

.method public f(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/e1$a;->a:Landroidx/compose/foundation/gestures/d4;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/d4;->f(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g(II)I
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 6
    move-result v0

    .line 7
    sub-int/2addr p1, v0

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 13
    move-result v0

    .line 14
    mul-int/2addr v0, p1

    .line 15
    int-to-float p1, v0

    .line 16
    iget-object v0, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->M()F

    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 24
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 27
    move-result v1

    .line 28
    int-to-float v1, v1

    .line 29
    mul-float/2addr v0, v1

    .line 30
    sub-float/2addr p1, v0

    .line 31
    int-to-float p2, p2

    .line 32
    add-float/2addr p1, p2

    .line 33
    invoke-static {p1}, Lkotlin/math/MathKt;->L0(F)I

    .line 36
    move-result p1

    .line 37
    iget-object p2, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 39
    invoke-static {p2}, Landroidx/compose/foundation/pager/d1;->a(Landroidx/compose/foundation/pager/o1;)J

    .line 42
    move-result-wide v0

    .line 43
    int-to-long p1, p1

    .line 44
    add-long v2, v0, p1

    .line 46
    iget-object p1, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 48
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->Y()J

    .line 51
    move-result-wide v4

    .line 52
    iget-object p1, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 54
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->W()J

    .line 57
    move-result-wide v6

    .line 58
    invoke-static/range {v2 .. v7}, Lkotlin/ranges/RangesKt;->K(JJJ)J

    .line 61
    move-result-wide p1

    .line 62
    iget-object v0, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 64
    invoke-static {v0}, Landroidx/compose/foundation/pager/d1;->a(Landroidx/compose/foundation/pager/o1;)J

    .line 67
    move-result-wide v0

    .line 68
    sub-long/2addr p1, v0

    .line 69
    long-to-int p1, p1

    .line 70
    return p1
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/e1$a;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->P()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
