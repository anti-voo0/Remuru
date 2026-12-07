.class final Landroidx/compose/material3/wj$a;
.super Ljava/lang/Object;
.source "MaterialTheme.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/wj;->g(Landroidx/compose/material3/o6;Landroidx/compose/material3/im;Landroidx/compose/material3/bx;Landroidx/compose/material3/ka0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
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
.field final synthetic a:Landroidx/compose/material3/o6;

.field final synthetic b:Landroidx/compose/material3/im;

.field final synthetic c:Landroidx/compose/material3/bx;

.field final synthetic d:Landroidx/compose/material3/ka0;

.field final synthetic e:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/material3/o6;Landroidx/compose/material3/im;Landroidx/compose/material3/bx;Landroidx/compose/material3/ka0;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/o6;",
            "Landroidx/compose/material3/im;",
            "Landroidx/compose/material3/bx;",
            "Landroidx/compose/material3/ka0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/wj$a;->a:Landroidx/compose/material3/o6;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/wj$a;->b:Landroidx/compose/material3/im;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/wj$a;->c:Landroidx/compose/material3/bx;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/wj$a;->d:Landroidx/compose/material3/ka0;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/wj$a;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 28
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    if-eq v2, v3, :cond_0

    .line 10
    const/4 v2, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v2, 0x0

    .line 13
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 15
    move-object/from16 v9, p1

    .line 17
    invoke-interface {v9, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_7

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    const/4 v2, -0x1

    .line 30
    const-string v3, "androidx.compose.material3.MaterialExpressiveTheme.<anonymous> (MaterialTheme.kt:201)"

    .line 32
    const v4, 0x5b8825f8

    .line 35
    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    iget-object v1, v0, Landroidx/compose/material3/wj$a;->a:Landroidx/compose/material3/o6;

    .line 40
    if-nez v1, :cond_2

    .line 42
    invoke-static {}, Landroidx/compose/material3/r6;->n()Landroidx/compose/material3/o6;

    .line 45
    move-result-object v1

    .line 46
    :cond_2
    move-object v4, v1

    .line 47
    iget-object v1, v0, Landroidx/compose/material3/wj$a;->b:Landroidx/compose/material3/im;

    .line 49
    if-nez v1, :cond_3

    .line 51
    sget-object v1, Landroidx/compose/material3/im;->a:Landroidx/compose/material3/im$a;

    .line 53
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    sget-object v1, Landroidx/compose/material3/im$b;->b:Landroidx/compose/material3/im$b;

    .line 58
    :cond_3
    move-object v5, v1

    .line 59
    iget-object v1, v0, Landroidx/compose/material3/wj$a;->c:Landroidx/compose/material3/bx;

    .line 61
    if-nez v1, :cond_4

    .line 63
    new-instance v10, Landroidx/compose/material3/bx;

    .line 65
    const/16 v16, 0x1f

    .line 67
    const/16 v17, 0x0

    .line 69
    const/4 v11, 0x0

    .line 70
    const/4 v12, 0x0

    .line 71
    const/4 v13, 0x0

    .line 72
    const/4 v14, 0x0

    .line 73
    const/4 v15, 0x0

    .line 74
    invoke-direct/range {v10 .. v17}, Landroidx/compose/material3/bx;-><init>(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 77
    move-object v6, v10

    .line 78
    goto :goto_1

    .line 79
    :cond_4
    move-object v6, v1

    .line 80
    :goto_1
    iget-object v1, v0, Landroidx/compose/material3/wj$a;->d:Landroidx/compose/material3/ka0;

    .line 82
    if-nez v1, :cond_5

    .line 84
    new-instance v10, Landroidx/compose/material3/ka0;

    .line 86
    const/16 v26, 0x7fff

    .line 88
    const/16 v27, 0x0

    .line 90
    const/4 v11, 0x0

    .line 91
    const/4 v12, 0x0

    .line 92
    const/4 v13, 0x0

    .line 93
    const/4 v14, 0x0

    .line 94
    const/4 v15, 0x0

    .line 95
    const/16 v16, 0x0

    .line 97
    const/16 v17, 0x0

    .line 99
    const/16 v18, 0x0

    .line 101
    const/16 v19, 0x0

    .line 103
    const/16 v20, 0x0

    .line 105
    const/16 v21, 0x0

    .line 107
    const/16 v22, 0x0

    .line 109
    const/16 v23, 0x0

    .line 111
    const/16 v24, 0x0

    .line 113
    const/16 v25, 0x0

    .line 115
    invoke-direct/range {v10 .. v27}, Landroidx/compose/material3/ka0;-><init>(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 118
    move-object v7, v10

    .line 119
    goto :goto_2

    .line 120
    :cond_5
    move-object v7, v1

    .line 121
    :goto_2
    iget-object v8, v0, Landroidx/compose/material3/wj$a;->e:Lkotlin/jvm/functions/Function2;

    .line 123
    const/4 v10, 0x0

    .line 124
    const/4 v11, 0x0

    .line 125
    invoke-static/range {v4 .. v11}, Landroidx/compose/material3/wj;->i(Landroidx/compose/material3/o6;Landroidx/compose/material3/im;Landroidx/compose/material3/bx;Landroidx/compose/material3/ka0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 128
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_6

    .line 134
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 137
    :cond_6
    return-void

    .line 138
    :cond_7
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 141
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/wj$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
