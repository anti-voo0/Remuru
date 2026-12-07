.class public final Landroidx/compose/foundation/lazy/h0$a$a;
.super Landroidx/compose/foundation/lazy/s0;
.source "LazyList.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/h0$a;->a(Landroidx/compose/foundation/lazy/layout/g1;J)Landroidx/compose/ui/layout/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J?\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "androidx/compose/foundation/lazy/h0$a$a",
        "Landroidx/compose/foundation/lazy/s0;",
        "",
        "index",
        "",
        "key",
        "contentType",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "placeables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/foundation/lazy/q0;",
        "c",
        "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/q0;",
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
.field final synthetic g:Z

.field final synthetic h:Landroidx/compose/foundation/lazy/layout/g1;

.field final synthetic i:I

.field final synthetic j:I

.field final synthetic k:Landroidx/compose/ui/e$b;

.field final synthetic l:Landroidx/compose/ui/e$c;

.field final synthetic m:Z

.field final synthetic n:I

.field final synthetic o:I

.field final synthetic p:J

.field final synthetic q:Landroidx/compose/foundation/lazy/o1;


# direct methods
.method constructor <init>(JZLandroidx/compose/foundation/lazy/y;Landroidx/compose/foundation/lazy/layout/g1;IILandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZIIJLandroidx/compose/foundation/lazy/o1;)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p3, p0, Landroidx/compose/foundation/lazy/h0$a$a;->g:Z

    .line 3
    iput-object p5, p0, Landroidx/compose/foundation/lazy/h0$a$a;->h:Landroidx/compose/foundation/lazy/layout/g1;

    .line 5
    iput p6, p0, Landroidx/compose/foundation/lazy/h0$a$a;->i:I

    .line 7
    iput p7, p0, Landroidx/compose/foundation/lazy/h0$a$a;->j:I

    .line 9
    iput-object p8, p0, Landroidx/compose/foundation/lazy/h0$a$a;->k:Landroidx/compose/ui/e$b;

    .line 11
    iput-object p9, p0, Landroidx/compose/foundation/lazy/h0$a$a;->l:Landroidx/compose/ui/e$c;

    .line 13
    iput-boolean p10, p0, Landroidx/compose/foundation/lazy/h0$a$a;->m:Z

    .line 15
    iput p11, p0, Landroidx/compose/foundation/lazy/h0$a$a;->n:I

    .line 17
    iput p12, p0, Landroidx/compose/foundation/lazy/h0$a$a;->o:I

    .line 19
    iput-wide p13, p0, Landroidx/compose/foundation/lazy/h0$a$a;->p:J

    .line 21
    iput-object p15, p0, Landroidx/compose/foundation/lazy/h0$a$a;->q:Landroidx/compose/foundation/lazy/o1;

    .line 23
    const/4 p12, 0x0

    .line 24
    move-object p6, p0

    .line 25
    move-wide p7, p1

    .line 26
    move p9, p3

    .line 27
    move-object p10, p4

    .line 28
    move-object p11, p5

    .line 29
    invoke-direct/range {p6 .. p12}, Landroidx/compose/foundation/lazy/s0;-><init>(JZLandroidx/compose/foundation/lazy/y;Landroidx/compose/foundation/lazy/layout/g1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 32
    return-void
.end method


# virtual methods
.method public c(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/q0;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/t2;",
            ">;J)",
            "Landroidx/compose/foundation/lazy/q0;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Landroidx/compose/foundation/lazy/h0$a$a;->i:I

    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 7
    move/from16 v3, p1

    .line 9
    if-ne v3, v1, :cond_0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    move v12, v1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget v1, v0, Landroidx/compose/foundation/lazy/h0$a$a;->j:I

    .line 16
    goto :goto_0

    .line 17
    :goto_1
    new-instance v2, Landroidx/compose/foundation/lazy/q0;

    .line 19
    iget-boolean v5, v0, Landroidx/compose/foundation/lazy/h0$a$a;->g:Z

    .line 21
    iget-object v6, v0, Landroidx/compose/foundation/lazy/h0$a$a;->k:Landroidx/compose/ui/e$b;

    .line 23
    iget-object v7, v0, Landroidx/compose/foundation/lazy/h0$a$a;->l:Landroidx/compose/ui/e$c;

    .line 25
    iget-object v1, v0, Landroidx/compose/foundation/lazy/h0$a$a;->h:Landroidx/compose/foundation/lazy/layout/g1;

    .line 27
    invoke-interface {v1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 30
    move-result-object v8

    .line 31
    iget-boolean v9, v0, Landroidx/compose/foundation/lazy/h0$a$a;->m:Z

    .line 33
    iget v10, v0, Landroidx/compose/foundation/lazy/h0$a$a;->n:I

    .line 35
    iget v11, v0, Landroidx/compose/foundation/lazy/h0$a$a;->o:I

    .line 37
    iget-wide v13, v0, Landroidx/compose/foundation/lazy/h0$a$a;->p:J

    .line 39
    iget-object v1, v0, Landroidx/compose/foundation/lazy/h0$a$a;->q:Landroidx/compose/foundation/lazy/o1;

    .line 41
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/o1;->N()Landroidx/compose/foundation/lazy/layout/k0;

    .line 44
    move-result-object v17

    .line 45
    const/16 v20, 0x0

    .line 47
    move-object/from16 v15, p2

    .line 49
    move-object/from16 v16, p3

    .line 51
    move-object/from16 v4, p4

    .line 53
    move-wide/from16 v18, p5

    .line 55
    invoke-direct/range {v2 .. v20}, Landroidx/compose/foundation/lazy/q0;-><init>(ILjava/util/List;ZLandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 58
    return-object v2
.end method
