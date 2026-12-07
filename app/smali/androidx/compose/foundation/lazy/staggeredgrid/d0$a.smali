.class public final Landroidx/compose/foundation/lazy/staggeredgrid/d0$a;
.super Landroidx/compose/foundation/lazy/staggeredgrid/j0;
.source "LazyStaggeredGridMeasure.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/staggeredgrid/d0;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/staggeredgrid/v0;JZLandroidx/compose/foundation/lazy/layout/g1;IJIIZILkotlinx/coroutines/r0;ZZLjava/util/List;Landroidx/compose/ui/graphics/f3;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001JO\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00062\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "androidx/compose/foundation/lazy/staggeredgrid/d0$a",
        "Landroidx/compose/foundation/lazy/staggeredgrid/j0;",
        "",
        "index",
        "lane",
        "span",
        "",
        "key",
        "contentType",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "placeables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
        "d",
        "(IIILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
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
.field final synthetic h:Landroidx/compose/foundation/lazy/staggeredgrid/d0;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/lazy/staggeredgrid/d0;ZLandroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/layout/g1;Landroidx/compose/foundation/lazy/staggeredgrid/v0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/d0$a;->h:Landroidx/compose/foundation/lazy/staggeredgrid/d0;

    .line 3
    invoke-direct {p0, p2, p3, p4, p5}, Landroidx/compose/foundation/lazy/staggeredgrid/j0;-><init>(ZLandroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/layout/g1;Landroidx/compose/foundation/lazy/staggeredgrid/v0;)V

    .line 6
    return-void
.end method


# virtual methods
.method public d(IIILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/staggeredgrid/n0;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/t2;",
            ">;J)",
            "Landroidx/compose/foundation/lazy/staggeredgrid/n0;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/n0;

    .line 5
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/d0$a;->h:Landroidx/compose/foundation/lazy/staggeredgrid/d0;

    .line 7
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->y()Z

    .line 10
    move-result v5

    .line 11
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/d0$a;->h:Landroidx/compose/foundation/lazy/staggeredgrid/d0;

    .line 13
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->m()I

    .line 16
    move-result v6

    .line 17
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/d0$a;->h:Landroidx/compose/foundation/lazy/staggeredgrid/d0;

    .line 19
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->c()I

    .line 22
    move-result v9

    .line 23
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/d0$a;->h:Landroidx/compose/foundation/lazy/staggeredgrid/d0;

    .line 25
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->a()I

    .line 28
    move-result v10

    .line 29
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/d0$a;->h:Landroidx/compose/foundation/lazy/staggeredgrid/d0;

    .line 31
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/d0;->t()Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->M()Landroidx/compose/foundation/lazy/layout/k0;

    .line 38
    move-result-object v12

    .line 39
    const/4 v15, 0x0

    .line 40
    move/from16 v2, p1

    .line 42
    move/from16 v7, p2

    .line 44
    move/from16 v8, p3

    .line 46
    move-object/from16 v3, p4

    .line 48
    move-object/from16 v11, p5

    .line 50
    move-object/from16 v4, p6

    .line 52
    move-wide/from16 v13, p7

    .line 54
    invoke-direct/range {v1 .. v15}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;-><init>(ILjava/lang/Object;Ljava/util/List;ZIIIIILjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 57
    return-object v1
.end method
