.class public final Landroidx/compose/foundation/lazy/grid/n0$a$a;
.super Landroidx/compose/foundation/lazy/grid/y0;
.source "LazyGrid.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/grid/n0$a;->a(Landroidx/compose/foundation/lazy/layout/g1;J)Landroidx/compose/ui/layout/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J_\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u00022\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "androidx/compose/foundation/lazy/grid/n0$a$a",
        "Landroidx/compose/foundation/lazy/grid/y0;",
        "",
        "index",
        "",
        "key",
        "contentType",
        "crossAxisSize",
        "mainAxisSpacing",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "placeables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "lane",
        "span",
        "Landroidx/compose/foundation/lazy/grid/w0;",
        "c",
        "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Landroidx/compose/foundation/lazy/grid/w0;",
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
.field final synthetic g:Landroidx/compose/foundation/lazy/layout/g1;

.field final synthetic h:Landroidx/compose/foundation/lazy/grid/y1;

.field final synthetic i:Z

.field final synthetic j:Z

.field final synthetic k:I

.field final synthetic l:I

.field final synthetic m:J


# direct methods
.method constructor <init>(Landroidx/compose/foundation/lazy/grid/z;Landroidx/compose/foundation/lazy/layout/g1;ILandroidx/compose/foundation/lazy/grid/y1;ZZIIJ)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->g:Landroidx/compose/foundation/lazy/layout/g1;

    .line 3
    iput-object p4, p0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->h:Landroidx/compose/foundation/lazy/grid/y1;

    .line 5
    iput-boolean p5, p0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->i:Z

    .line 7
    iput-boolean p6, p0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->j:Z

    .line 9
    iput p7, p0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->k:I

    .line 11
    iput p8, p0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->l:I

    .line 13
    iput-wide p9, p0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->m:J

    .line 15
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/y0;-><init>(Landroidx/compose/foundation/lazy/grid/z;Landroidx/compose/foundation/lazy/layout/g1;I)V

    .line 18
    return-void
.end method


# virtual methods
.method public c(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Landroidx/compose/foundation/lazy/grid/w0;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "II",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/t2;",
            ">;JII)",
            "Landroidx/compose/foundation/lazy/grid/w0;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->g:Landroidx/compose/foundation/lazy/layout/g1;

    .line 5
    invoke-interface {v1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object v9

    .line 9
    iget-object v1, v0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->h:Landroidx/compose/foundation/lazy/grid/y1;

    .line 11
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/y1;->O()Landroidx/compose/foundation/lazy/layout/k0;

    .line 14
    move-result-object v16

    .line 15
    new-instance v2, Landroidx/compose/foundation/lazy/grid/w0;

    .line 17
    iget-boolean v5, v0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->i:Z

    .line 19
    iget-boolean v8, v0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->j:Z

    .line 21
    iget v10, v0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->k:I

    .line 23
    iget v11, v0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->l:I

    .line 25
    iget-wide v13, v0, Landroidx/compose/foundation/lazy/grid/n0$a$a;->m:J

    .line 27
    const/16 v21, 0x0

    .line 29
    move/from16 v3, p1

    .line 31
    move-object/from16 v4, p2

    .line 33
    move-object/from16 v15, p3

    .line 35
    move/from16 v6, p4

    .line 37
    move/from16 v7, p5

    .line 39
    move-object/from16 v12, p6

    .line 41
    move-wide/from16 v17, p7

    .line 43
    move/from16 v19, p9

    .line 45
    move/from16 v20, p10

    .line 47
    invoke-direct/range {v2 .. v21}, Landroidx/compose/foundation/lazy/grid/w0;-><init>(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/x;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 50
    return-object v2
.end method
