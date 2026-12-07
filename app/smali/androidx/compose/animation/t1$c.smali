.class final Landroidx/compose/animation/t1$c;
.super Lkotlin/jvm/internal/Lambda;
.source "SharedContentNode.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/t1;->tc(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/graphics/layer/c;Lo0/j;Landroidx/compose/animation/e1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "",
        "d",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/graphics/drawscope/c;

.field final synthetic c:Landroidx/compose/animation/t1;

.field final synthetic d:Landroidx/compose/animation/e1;

.field final synthetic e:F

.field final synthetic f:Landroidx/compose/animation/x2;

.field final synthetic g:Lo0/j;

.field final synthetic h:J


# direct methods
.method constructor <init>(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/animation/t1;Landroidx/compose/animation/e1;FLandroidx/compose/animation/x2;Lo0/j;J)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/t1$c;->b:Landroidx/compose/ui/graphics/drawscope/c;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/t1$c;->c:Landroidx/compose/animation/t1;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/t1$c;->d:Landroidx/compose/animation/e1;

    .line 7
    iput p4, p0, Landroidx/compose/animation/t1$c;->e:F

    .line 9
    iput-object p5, p0, Landroidx/compose/animation/t1$c;->f:Landroidx/compose/animation/x2;

    .line 11
    iput-object p6, p0, Landroidx/compose/animation/t1$c;->g:Lo0/j;

    .line 13
    iput-wide p7, p0, Landroidx/compose/animation/t1$c;->h:J

    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 19
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/graphics/drawscope/f;)V
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v2, v0, Landroidx/compose/animation/t1$c;->b:Landroidx/compose/ui/graphics/drawscope/c;

    .line 5
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 8
    iget-object v1, v0, Landroidx/compose/animation/t1$c;->c:Landroidx/compose/animation/t1;

    .line 10
    invoke-virtual {v1}, Landroidx/compose/animation/t1;->yc()Landroidx/compose/animation/x1;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroidx/compose/animation/x1;->u()Z

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 20
    goto/16 :goto_0

    .line 22
    :cond_0
    iget-object v1, v0, Landroidx/compose/animation/t1$c;->c:Landroidx/compose/animation/t1;

    .line 24
    invoke-static {v1}, Landroidx/compose/animation/t1;->jc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/g1;

    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 31
    iget-object v3, v0, Landroidx/compose/animation/t1$c;->c:Landroidx/compose/animation/t1;

    .line 33
    iget-object v4, v0, Landroidx/compose/animation/t1$c;->d:Landroidx/compose/animation/e1;

    .line 35
    iget v6, v0, Landroidx/compose/animation/t1$c;->e:F

    .line 37
    iget-object v5, v0, Landroidx/compose/animation/t1$c;->f:Landroidx/compose/animation/x2;

    .line 39
    iget-object v9, v0, Landroidx/compose/animation/t1$c;->g:Lo0/j;

    .line 41
    move-object v7, v3

    .line 42
    move-object v8, v4

    .line 43
    iget-wide v3, v0, Landroidx/compose/animation/t1$c;->h:J

    .line 45
    invoke-static {v7}, Landroidx/compose/animation/t1;->kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;

    .line 48
    move-result-object v10

    .line 49
    invoke-virtual {v10}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 52
    move-result-object v10

    .line 53
    invoke-virtual {v10}, Landroidx/compose/animation/c2;->o()Z

    .line 56
    move-result v10

    .line 57
    if-eqz v10, :cond_4

    .line 59
    invoke-static {v7}, Landroidx/compose/animation/t1;->kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;

    .line 62
    move-result-object v10

    .line 63
    invoke-virtual {v10}, Landroidx/compose/animation/w1;->f()Z

    .line 66
    move-result v10

    .line 67
    if-eqz v10, :cond_3

    .line 69
    invoke-static {v7}, Landroidx/compose/animation/t1;->kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;

    .line 72
    move-result-object v10

    .line 73
    invoke-virtual {v10}, Landroidx/compose/animation/w1;->g()Ljava/util/List;

    .line 76
    move-result-object v10

    .line 77
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 80
    move-result v10

    .line 81
    const/4 v11, 0x2

    .line 82
    if-le v10, v11, :cond_1

    .line 84
    invoke-virtual {v8}, Landroidx/compose/animation/e1;->a()J

    .line 87
    move-result-wide v3

    .line 88
    invoke-virtual {v8}, Landroidx/compose/animation/e1;->e()Z

    .line 91
    move-result v5

    .line 92
    invoke-static {v7}, Landroidx/compose/animation/t1;->kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;

    .line 95
    move-result-object v8

    .line 96
    invoke-virtual {v8}, Landroidx/compose/animation/w1;->i()Ljava/lang/Object;

    .line 99
    move-result-object v8

    .line 100
    invoke-static {v7}, Landroidx/compose/animation/t1;->kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;

    .line 103
    move-result-object v9

    .line 104
    invoke-virtual {v9}, Landroidx/compose/animation/w1;->g()Ljava/util/List;

    .line 107
    move-result-object v9

    .line 108
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 111
    move-result v9

    .line 112
    add-int/lit8 v9, v9, -0x1

    .line 114
    move v13, v6

    .line 115
    move-object v6, v8

    .line 116
    invoke-static {v7}, Landroidx/compose/animation/t1;->lc(Landroidx/compose/animation/t1;)Landroidx/compose/ui/text/o4;

    .line 119
    move-result-object v8

    .line 120
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 123
    const/4 v7, 0x3

    .line 124
    int-to-float v7, v7

    .line 125
    mul-float/2addr v7, v13

    .line 126
    move/from16 v17, v9

    .line 128
    move v9, v7

    .line 129
    move/from16 v7, v17

    .line 131
    invoke-virtual/range {v1 .. v9}, Landroidx/compose/animation/g1;->l(Landroidx/compose/ui/graphics/drawscope/c;JZLjava/lang/Object;ILandroidx/compose/ui/text/o4;F)V

    .line 134
    return-void

    .line 135
    :cond_1
    move v13, v6

    .line 136
    if-eqz v5, :cond_2

    .line 138
    if-eqz v9, :cond_2

    .line 140
    invoke-static {v5}, Landroidx/compose/animation/h2;->d(Landroidx/compose/animation/x2;)Lo0/j;

    .line 143
    move-result-object v6

    .line 144
    invoke-virtual {v6}, Lo0/j;->E()J

    .line 147
    move-result-wide v10

    .line 148
    invoke-virtual {v5}, Landroidx/compose/animation/x2;->c()J

    .line 151
    move-result-wide v5

    .line 152
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 155
    move-result-wide v14

    .line 156
    invoke-virtual {v8}, Landroidx/compose/animation/e1;->e()Z

    .line 159
    move-result v12

    .line 160
    invoke-static {v7}, Landroidx/compose/animation/t1;->kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;

    .line 163
    move-result-object v8

    .line 164
    invoke-virtual {v8}, Landroidx/compose/animation/w1;->i()Ljava/lang/Object;

    .line 167
    move-result-object v8

    .line 168
    move-object/from16 v16, v8

    .line 170
    move-wide/from16 v17, v14

    .line 172
    move-object v14, v7

    .line 173
    move-wide v7, v5

    .line 174
    move-wide v5, v10

    .line 175
    move-wide/from16 v10, v17

    .line 177
    invoke-static {v14}, Landroidx/compose/animation/t1;->lc(Landroidx/compose/animation/t1;)Landroidx/compose/ui/text/o4;

    .line 180
    move-result-object v15

    .line 181
    move-object/from16 v14, v16

    .line 183
    invoke-virtual/range {v1 .. v15}, Landroidx/compose/animation/g1;->j(Landroidx/compose/ui/graphics/drawscope/c;JJJLo0/j;JZFLjava/lang/Object;Landroidx/compose/ui/text/o4;)V

    .line 186
    :cond_2
    :goto_0
    return-void

    .line 187
    :cond_3
    move v13, v6

    .line 188
    move-object v14, v7

    .line 189
    invoke-virtual {v8}, Landroidx/compose/animation/e1;->c()J

    .line 192
    move-result-wide v3

    .line 193
    invoke-virtual {v8}, Landroidx/compose/animation/e1;->e()Z

    .line 196
    move-result v5

    .line 197
    invoke-static {v14}, Landroidx/compose/animation/t1;->kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;

    .line 200
    move-result-object v6

    .line 201
    invoke-virtual {v6}, Landroidx/compose/animation/w1;->i()Ljava/lang/Object;

    .line 204
    move-result-object v6

    .line 205
    invoke-static {v14}, Landroidx/compose/animation/t1;->lc(Landroidx/compose/animation/t1;)Landroidx/compose/ui/text/o4;

    .line 208
    move-result-object v7

    .line 209
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 212
    move v8, v13

    .line 213
    invoke-virtual/range {v1 .. v8}, Landroidx/compose/animation/g1;->n(Landroidx/compose/ui/graphics/drawscope/c;JZLjava/lang/Object;Landroidx/compose/ui/text/o4;F)V

    .line 216
    return-void

    .line 217
    :cond_4
    move v13, v6

    .line 218
    move-object v14, v7

    .line 219
    invoke-virtual {v8}, Landroidx/compose/animation/e1;->e()Z

    .line 222
    move-result v5

    .line 223
    invoke-static {v14}, Landroidx/compose/animation/t1;->kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;

    .line 226
    move-result-object v6

    .line 227
    invoke-virtual {v6}, Landroidx/compose/animation/w1;->i()Ljava/lang/Object;

    .line 230
    move-result-object v7

    .line 231
    invoke-static {v14}, Landroidx/compose/animation/t1;->lc(Landroidx/compose/animation/t1;)Landroidx/compose/ui/text/o4;

    .line 234
    move-result-object v8

    .line 235
    move v6, v13

    .line 236
    invoke-virtual/range {v1 .. v8}, Landroidx/compose/animation/g1;->h(Landroidx/compose/ui/graphics/drawscope/c;JZFLjava/lang/Object;Landroidx/compose/ui/text/o4;)V

    .line 239
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/t1$c;->d(Landroidx/compose/ui/graphics/drawscope/f;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
