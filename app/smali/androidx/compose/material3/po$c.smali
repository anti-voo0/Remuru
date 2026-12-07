.class final Landroidx/compose/material3/po$c;
.super Ljava/lang/Object;
.source "NavigationDrawer.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/po;->L(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/material3/he;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/he;

.field final synthetic b:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/material3/he;Landroidx/compose/runtime/e5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/he;",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/po$c;->a:Landroidx/compose/material3/he;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/po$c;->b:Landroidx/compose/runtime/e5;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static synthetic f(FLandroidx/compose/foundation/gestures/q2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/po$c;->i(FLandroidx/compose/foundation/gestures/q2;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/material3/he;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/po$c;->h(Landroidx/compose/material3/he;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Landroidx/compose/material3/he;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/material3/he;->m()Landroidx/compose/foundation/gestures/y;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/compose/material3/je;->Closed:Landroidx/compose/material3/je;

    .line 11
    invoke-interface {v0, v1}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 14
    move-result v0

    .line 15
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 18
    move-result v1

    .line 19
    int-to-float v1, v1

    .line 20
    neg-float v1, v1

    .line 21
    invoke-static/range {p3 .. p3}, Landroidx/compose/material3/po;->A0(Landroidx/compose/runtime/e5;)Z

    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 27
    cmpg-float v0, v0, v1

    .line 29
    if-nez v0, :cond_0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static/range {p3 .. p3}, Landroidx/compose/material3/po;->A0(Landroidx/compose/runtime/e5;)Z

    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 38
    const/4 v0, 0x1

    .line 39
    move-object/from16 v2, p3

    .line 41
    invoke-static {v2, v0}, Landroidx/compose/material3/po;->B0(Landroidx/compose/runtime/e5;Z)V

    .line 44
    :cond_1
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/material3/he;->m()Landroidx/compose/foundation/gestures/y;

    .line 47
    move-result-object v0

    .line 48
    new-instance v2, Landroidx/compose/material3/ro;

    .line 50
    invoke-direct {v2, v1}, Landroidx/compose/material3/ro;-><init>(F)V

    .line 53
    invoke-static {v2}, Landroidx/compose/foundation/gestures/k;->o(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/p2;

    .line 56
    move-result-object v1

    .line 57
    const/4 v2, 0x2

    .line 58
    const/4 v3, 0x0

    .line 59
    invoke-static {v0, v1, v3, v2, v3}, Landroidx/compose/foundation/gestures/y;->g0(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 62
    :goto_0
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 65
    move-result v0

    .line 66
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/material3/he;->C()F

    .line 69
    move-result v1

    .line 70
    invoke-static {v1}, Lkotlin/math/MathKt;->L0(F)I

    .line 73
    move-result v1

    .line 74
    add-int v4, v1, v0

    .line 76
    const/4 v7, 0x4

    .line 77
    const/4 v8, 0x0

    .line 78
    const/4 v5, 0x0

    .line 79
    const/4 v6, 0x0

    .line 80
    move-object/from16 v3, p2

    .line 82
    move-object/from16 v2, p4

    .line 84
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 87
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/material3/he;->C()F

    .line 90
    move-result v0

    .line 91
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 94
    move-result v11

    .line 95
    const/4 v14, 0x4

    .line 96
    const/4 v15, 0x0

    .line 97
    const/4 v12, 0x0

    .line 98
    const/4 v13, 0x0

    .line 99
    move-object/from16 v10, p1

    .line 101
    move-object/from16 v9, p4

    .line 103
    invoke-static/range {v9 .. v15}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 106
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    return-object v0
.end method

.method private static final i(FLandroidx/compose/foundation/gestures/q2;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/je;->Closed:Landroidx/compose/material3/je;

    .line 3
    invoke-virtual {p1, v0, p0}, Landroidx/compose/foundation/gestures/q2;->a(Ljava/lang/Object;F)V

    .line 6
    sget-object p0, Landroidx/compose/material3/je;->Open:Landroidx/compose/material3/je;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p0, v0}, Landroidx/compose/foundation/gestures/q2;->a(Ljava/lang/Object;F)V

    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 8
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
    const/4 v0, 0x0

    .line 2
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    move-result-object v0

    .line 6
    check-cast v0, Landroidx/compose/ui/layout/e1;

    .line 8
    invoke-interface {v0, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Landroidx/compose/ui/layout/e1;

    .line 19
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 26
    move-result v2

    .line 27
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 30
    move-result v3

    .line 31
    iget-object p3, p0, Landroidx/compose/material3/po$c;->a:Landroidx/compose/material3/he;

    .line 33
    iget-object p4, p0, Landroidx/compose/material3/po$c;->b:Landroidx/compose/runtime/e5;

    .line 35
    new-instance v5, Landroidx/compose/material3/qo;

    .line 37
    invoke-direct {v5, p3, v0, p2, p4}, Landroidx/compose/material3/qo;-><init>(Landroidx/compose/material3/he;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/runtime/e5;)V

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v6, 0x4

    .line 43
    move-object v1, p1

    .line 44
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method
