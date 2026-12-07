.class final Landroidx/constraintlayout/compose/d2$q;
.super Ljava/lang/Object;
.source "MotionLayout.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/d2;->v(Landroidx/compose/runtime/d9;Landroidx/compose/ui/node/h2;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;Landroidx/compose/runtime/b5;Landroidx/constraintlayout/compose/g2;ILandroidx/constraintlayout/compose/c1;)Landroidx/compose/ui/layout/f1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n\u00a2\u0006\u0004\u0008\u0007\u0010\u0008"
    }
    d2 = {
        "Landroidx/compose/ui/layout/h1;",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "a",
        "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/constraintlayout/compose/g2;

.field final synthetic c:Landroidx/constraintlayout/compose/a0;

.field final synthetic d:Landroidx/constraintlayout/compose/a0;

.field final synthetic e:Landroidx/constraintlayout/compose/f3;

.field final synthetic f:I

.field final synthetic g:Landroidx/compose/runtime/b5;

.field final synthetic h:Landroidx/compose/ui/node/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/node/h2<",
            "Landroidx/constraintlayout/compose/o;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic i:Landroidx/constraintlayout/compose/c1;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/d9;Landroidx/constraintlayout/compose/g2;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;ILandroidx/compose/runtime/b5;Landroidx/compose/ui/node/h2;Landroidx/constraintlayout/compose/c1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/constraintlayout/compose/g2;",
            "Landroidx/constraintlayout/compose/a0;",
            "Landroidx/constraintlayout/compose/a0;",
            "Landroidx/constraintlayout/compose/f3;",
            "I",
            "Landroidx/compose/runtime/b5;",
            "Landroidx/compose/ui/node/h2<",
            "Landroidx/constraintlayout/compose/o;",
            ">;",
            "Landroidx/constraintlayout/compose/c1;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/d2$q;->a:Landroidx/compose/runtime/d9;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/d2$q;->b:Landroidx/constraintlayout/compose/g2;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/d2$q;->c:Landroidx/constraintlayout/compose/a0;

    .line 7
    iput-object p4, p0, Landroidx/constraintlayout/compose/d2$q;->d:Landroidx/constraintlayout/compose/a0;

    .line 9
    iput-object p5, p0, Landroidx/constraintlayout/compose/d2$q;->e:Landroidx/constraintlayout/compose/f3;

    .line 11
    iput p6, p0, Landroidx/constraintlayout/compose/d2$q;->f:I

    .line 13
    iput-object p7, p0, Landroidx/constraintlayout/compose/d2$q;->g:Landroidx/compose/runtime/b5;

    .line 15
    iput-object p8, p0, Landroidx/constraintlayout/compose/d2$q;->h:Landroidx/compose/ui/node/h2;

    .line 17
    iput-object p9, p0, Landroidx/constraintlayout/compose/d2$q;->i:Landroidx/constraintlayout/compose/c1;

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;J)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 5
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 8
    iget-object v1, v0, Landroidx/constraintlayout/compose/d2$q;->a:Landroidx/compose/runtime/d9;

    .line 10
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 13
    iget-object v1, v0, Landroidx/constraintlayout/compose/d2$q;->b:Landroidx/constraintlayout/compose/g2;

    .line 15
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 18
    move-result-object v4

    .line 19
    iget-object v5, v0, Landroidx/constraintlayout/compose/d2$q;->c:Landroidx/constraintlayout/compose/a0;

    .line 21
    iget-object v6, v0, Landroidx/constraintlayout/compose/d2$q;->d:Landroidx/constraintlayout/compose/a0;

    .line 23
    iget-object v7, v0, Landroidx/constraintlayout/compose/d2$q;->e:Landroidx/constraintlayout/compose/f3;

    .line 25
    iget v10, v0, Landroidx/constraintlayout/compose/d2$q;->f:I

    .line 27
    iget-object v2, v0, Landroidx/constraintlayout/compose/d2$q;->g:Landroidx/compose/runtime/b5;

    .line 29
    invoke-interface {v2}, Landroidx/compose/runtime/b5;->d()F

    .line 32
    move-result v11

    .line 33
    iget-object v2, v0, Landroidx/constraintlayout/compose/d2$q;->h:Landroidx/compose/ui/node/h2;

    .line 35
    invoke-virtual {v2}, Landroidx/compose/ui/node/h2;->a()Ljava/lang/Object;

    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Landroidx/constraintlayout/compose/o;

    .line 41
    if-nez v2, :cond_0

    .line 43
    sget-object v2, Landroidx/constraintlayout/compose/o;->Unknown:Landroidx/constraintlayout/compose/o;

    .line 45
    :cond_0
    move-object v12, v2

    .line 46
    iget-object v2, v0, Landroidx/constraintlayout/compose/d2$q;->i:Landroidx/constraintlayout/compose/c1;

    .line 48
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/c1;->e()Landroidx/constraintlayout/compose/s2;

    .line 51
    move-result-object v13

    .line 52
    move-object/from16 v8, p2

    .line 54
    move-wide/from16 v2, p3

    .line 56
    invoke-virtual/range {v1 .. v13}, Landroidx/constraintlayout/compose/g2;->M(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;Ljava/util/List;Ljava/util/Map;IFLandroidx/constraintlayout/compose/o;Landroidx/constraintlayout/compose/s2;)J

    .line 59
    move-result-wide v1

    .line 60
    iget-object v3, v0, Landroidx/constraintlayout/compose/d2$q;->h:Landroidx/compose/ui/node/h2;

    .line 62
    sget-object v4, Landroidx/constraintlayout/compose/o;->Unknown:Landroidx/constraintlayout/compose/o;

    .line 64
    invoke-virtual {v3, v4}, Landroidx/compose/ui/node/h2;->b(Ljava/lang/Object;)V

    .line 67
    const/16 v3, 0x20

    .line 69
    shr-long v3, v1, v3

    .line 71
    long-to-int v11, v3

    .line 72
    const-wide v3, 0xffffffffL

    .line 77
    and-long/2addr v1, v3

    .line 78
    long-to-int v12, v1

    .line 79
    new-instance v14, Landroidx/constraintlayout/compose/d2$q$a;

    .line 81
    iget-object v1, v0, Landroidx/constraintlayout/compose/d2$q;->b:Landroidx/constraintlayout/compose/g2;

    .line 83
    move-object/from16 v8, p2

    .line 85
    invoke-direct {v14, v1, v8, v9}, Landroidx/constraintlayout/compose/d2$q$a;-><init>(Landroidx/constraintlayout/compose/g2;Ljava/util/List;Ljava/util/Map;)V

    .line 88
    const/16 v16, 0x0

    .line 90
    const/4 v13, 0x0

    .line 91
    const/4 v15, 0x4

    .line 92
    move-object/from16 v10, p1

    .line 94
    invoke-static/range {v10 .. v16}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 97
    move-result-object v1

    .line 98
    return-object v1
.end method
