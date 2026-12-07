.class final Landroidx/compose/material3/internal/b4$e;
.super Ljava/lang/Object;
.source "TextFieldImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/internal/b4;->l(Landroidx/compose/material3/internal/f4;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/layout/g8;Landroidx/compose/material3/j40;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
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
.field final synthetic a:Landroidx/compose/ui/text/v4;

.field final synthetic b:Landroidx/compose/ui/text/v4;

.field final synthetic c:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Z

.field final synthetic f:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic g:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/material3/w40;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:Landroidx/compose/material3/internal/b4$l;


# direct methods
.method constructor <init>(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;ZLandroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/internal/b4$l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/v4;",
            "Landroidx/compose/ui/text/v4;",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;Z",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/w40;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/material3/internal/b4$l;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/b4$e;->a:Landroidx/compose/ui/text/v4;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/internal/b4$e;->b:Landroidx/compose/ui/text/v4;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/internal/b4$e;->c:Landroidx/compose/runtime/d9;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/internal/b4$e;->d:Landroidx/compose/runtime/d9;

    .line 9
    iput-boolean p5, p0, Landroidx/compose/material3/internal/b4$e;->e:Z

    .line 11
    iput-object p6, p0, Landroidx/compose/material3/internal/b4$e;->f:Landroidx/compose/runtime/d9;

    .line 13
    iput-object p7, p0, Landroidx/compose/material3/internal/b4$e;->g:Lkotlin/jvm/functions/Function3;

    .line 15
    iput-object p8, p0, Landroidx/compose/material3/internal/b4$e;->h:Landroidx/compose/material3/internal/b4$l;

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 38
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v5, p1

    .line 5
    move/from16 v1, p2

    .line 7
    and-int/lit8 v2, v1, 0x3

    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x1

    .line 11
    if-eq v2, v3, :cond_0

    .line 13
    move v2, v4

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 18
    invoke-interface {v5, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_4

    .line 24
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 30
    const-string v2, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)"

    .line 32
    const v3, -0x402b4ec0

    .line 35
    const/4 v6, -0x1

    .line 36
    invoke-static {v3, v1, v6, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 39
    :cond_1
    iget-object v1, v0, Landroidx/compose/material3/internal/b4$e;->a:Landroidx/compose/ui/text/v4;

    .line 41
    iget-object v2, v0, Landroidx/compose/material3/internal/b4$e;->b:Landroidx/compose/ui/text/v4;

    .line 43
    iget-object v3, v0, Landroidx/compose/material3/internal/b4$e;->c:Landroidx/compose/runtime/d9;

    .line 45
    invoke-interface {v3}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Ljava/lang/Number;

    .line 51
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 54
    move-result v3

    .line 55
    invoke-static {v1, v2, v3}, Landroidx/compose/ui/text/w4;->c(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;F)Landroidx/compose/ui/text/v4;

    .line 58
    move-result-object v6

    .line 59
    iget-boolean v1, v0, Landroidx/compose/material3/internal/b4$e;->e:Z

    .line 61
    iget-object v2, v0, Landroidx/compose/material3/internal/b4$e;->f:Landroidx/compose/runtime/d9;

    .line 63
    if-eqz v1, :cond_2

    .line 65
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 71
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 74
    move-result-wide v7

    .line 75
    const/16 v34, 0x0

    .line 77
    const/16 v35, 0x0

    .line 79
    const-wide/16 v9, 0x0

    .line 81
    const/4 v11, 0x0

    .line 82
    const/4 v12, 0x0

    .line 83
    const/4 v13, 0x0

    .line 84
    const/4 v14, 0x0

    .line 85
    const/4 v15, 0x0

    .line 86
    const-wide/16 v16, 0x0

    .line 88
    const/16 v18, 0x0

    .line 90
    const/16 v19, 0x0

    .line 92
    const/16 v20, 0x0

    .line 94
    const-wide/16 v21, 0x0

    .line 96
    const/16 v23, 0x0

    .line 98
    const/16 v24, 0x0

    .line 100
    const/16 v25, 0x0

    .line 102
    const/16 v26, 0x0

    .line 104
    const/16 v27, 0x0

    .line 106
    const-wide/16 v28, 0x0

    .line 108
    const/16 v30, 0x0

    .line 110
    const/16 v31, 0x0

    .line 112
    const/16 v32, 0x0

    .line 114
    const/16 v33, 0x0

    .line 116
    const v36, 0xfffffe

    .line 119
    const/16 v37, 0x0

    .line 121
    invoke-static/range {v6 .. v37}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 124
    move-result-object v6

    .line 125
    :cond_2
    move-object v3, v6

    .line 126
    iget-object v1, v0, Landroidx/compose/material3/internal/b4$e;->d:Landroidx/compose/runtime/d9;

    .line 128
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 131
    move-result-object v1

    .line 132
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 134
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 137
    move-result-wide v1

    .line 138
    new-instance v6, Landroidx/compose/material3/internal/b4$e$a;

    .line 140
    iget-object v7, v0, Landroidx/compose/material3/internal/b4$e;->g:Lkotlin/jvm/functions/Function3;

    .line 142
    iget-object v8, v0, Landroidx/compose/material3/internal/b4$e;->h:Landroidx/compose/material3/internal/b4$l;

    .line 144
    invoke-direct {v6, v7, v8}, Landroidx/compose/material3/internal/b4$e$a;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/internal/b4$l;)V

    .line 147
    const/16 v7, 0x36

    .line 149
    const v8, 0x44fdd1bf

    .line 152
    invoke-static {v8, v4, v6, v5, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 155
    move-result-object v4

    .line 156
    const/16 v6, 0x180

    .line 158
    invoke-static/range {v1 .. v6}, Landroidx/compose/material3/internal/b4;->x(JLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 161
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_3

    .line 167
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 170
    :cond_3
    return-void

    .line 171
    :cond_4
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 174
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/b4$e;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
