.class public final Landroidx/constraintlayout/compose/u$l;
.super Ljava/lang/Object;
.source "ConstraintLayout.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/u;->c(Landroidx/constraintlayout/compose/a0;Landroidx/compose/ui/g0;ILandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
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
.field final synthetic a:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/constraintlayout/compose/s1;

.field final synthetic c:Landroidx/constraintlayout/compose/a0;

.field final synthetic d:I


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/e5;Landroidx/constraintlayout/compose/s1;Landroidx/constraintlayout/compose/a0;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/constraintlayout/compose/s1;",
            "Landroidx/constraintlayout/compose/a0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/u$l;->a:Landroidx/compose/runtime/e5;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/u$l;->b:Landroidx/constraintlayout/compose/s1;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/u$l;->c:Landroidx/constraintlayout/compose/a0;

    .line 7
    iput p4, p0, Landroidx/constraintlayout/compose/u$l;->d:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 14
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
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 3
    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/compose/u$l;->a:Landroidx/compose/runtime/e5;

    .line 8
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/compose/u$l;->b:Landroidx/constraintlayout/compose/s1;

    .line 13
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 16
    move-result-object v3

    .line 17
    iget-object v4, p0, Landroidx/constraintlayout/compose/u$l;->c:Landroidx/constraintlayout/compose/a0;

    .line 19
    iget v7, p0, Landroidx/constraintlayout/compose/u$l;->d:I

    .line 21
    move-object/from16 v5, p2

    .line 23
    move-wide/from16 v1, p3

    .line 25
    invoke-virtual/range {v0 .. v7}, Landroidx/constraintlayout/compose/s1;->s(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Ljava/util/List;Ljava/util/Map;I)J

    .line 28
    move-result-wide v0

    .line 29
    const/16 v2, 0x20

    .line 31
    shr-long v2, v0, v2

    .line 33
    long-to-int v8, v2

    .line 34
    const-wide v2, 0xffffffffL

    .line 39
    and-long/2addr v0, v2

    .line 40
    long-to-int v9, v0

    .line 41
    new-instance v11, Landroidx/constraintlayout/compose/u$l$a;

    .line 43
    iget-object v0, p0, Landroidx/constraintlayout/compose/u$l;->b:Landroidx/constraintlayout/compose/s1;

    .line 45
    move-object/from16 v5, p2

    .line 47
    invoke-direct {v11, v0, v5, v6}, Landroidx/constraintlayout/compose/u$l$a;-><init>(Landroidx/constraintlayout/compose/s1;Ljava/util/List;Ljava/util/Map;)V

    .line 50
    const/4 v13, 0x0

    .line 51
    const/4 v10, 0x0

    .line 52
    const/4 v12, 0x4

    .line 53
    move-object v7, p1

    .line 54
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 57
    move-result-object p1

    .line 58
    return-object p1
.end method
