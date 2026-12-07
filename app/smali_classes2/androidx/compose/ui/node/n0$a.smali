.class final Landroidx/compose/ui/node/n0$a;
.super Lkotlin/jvm/internal/Lambda;
.source "LayoutNodeDrawScope.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/node/n0;->M4(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V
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

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope$record$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,153:1\n305#2,26:154\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope$record$1\n*L\n88#1:154,26\n*E\n"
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope$record$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,153:1\n305#2,26:154\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope$record$1\n*L\n88#1:154,26\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/node/n0;

.field final synthetic c:Landroidx/compose/ui/node/t;

.field final synthetic d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/node/n0;Landroidx/compose/ui/node/t;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/node/n0;",
            "Landroidx/compose/ui/node/t;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/n0$a;->b:Landroidx/compose/ui/node/n0;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/node/n0$a;->c:Landroidx/compose/ui/node/t;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/node/n0$a;->d:Lkotlin/jvm/functions/Function1;

    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/graphics/drawscope/f;)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Landroidx/compose/ui/node/n0$a;->b:Landroidx/compose/ui/node/n0;

    .line 5
    invoke-static {v0}, Landroidx/compose/ui/node/n0;->i(Landroidx/compose/ui/node/n0;)Landroidx/compose/ui/node/t;

    .line 8
    move-result-object v2

    .line 9
    iget-object v0, v1, Landroidx/compose/ui/node/n0$a;->b:Landroidx/compose/ui/node/n0;

    .line 11
    iget-object v3, v1, Landroidx/compose/ui/node/n0$a;->c:Landroidx/compose/ui/node/t;

    .line 13
    invoke-static {v0, v3}, Landroidx/compose/ui/node/n0;->o(Landroidx/compose/ui/node/n0;Landroidx/compose/ui/node/t;)V

    .line 16
    :try_start_0
    iget-object v3, v1, Landroidx/compose/ui/node/n0$a;->b:Landroidx/compose/ui/node/n0;

    .line 18
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->a()Landroidx/compose/ui/unit/e;

    .line 25
    move-result-object v0

    .line 26
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 29
    move-result-object v4

    .line 30
    invoke-interface {v4}, Landroidx/compose/ui/graphics/drawscope/d;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 33
    move-result-object v4

    .line 34
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 37
    move-result-object v5

    .line 38
    invoke-interface {v5}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 41
    move-result-object v5

    .line 42
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 45
    move-result-object v6

    .line 46
    invoke-interface {v6}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 49
    move-result-wide v6

    .line 50
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 53
    move-result-object v8

    .line 54
    invoke-interface {v8}, Landroidx/compose/ui/graphics/drawscope/d;->i()Landroidx/compose/ui/graphics/layer/c;

    .line 57
    move-result-object v8

    .line 58
    iget-object v9, v1, Landroidx/compose/ui/node/n0$a;->d:Lkotlin/jvm/functions/Function1;

    .line 60
    invoke-virtual {v3}, Landroidx/compose/ui/node/n0;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 63
    move-result-object v10

    .line 64
    invoke-interface {v10}, Landroidx/compose/ui/graphics/drawscope/d;->a()Landroidx/compose/ui/unit/e;

    .line 67
    move-result-object v10

    .line 68
    invoke-virtual {v3}, Landroidx/compose/ui/node/n0;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 71
    move-result-object v11

    .line 72
    invoke-interface {v11}, Landroidx/compose/ui/graphics/drawscope/d;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 75
    move-result-object v11

    .line 76
    invoke-virtual {v3}, Landroidx/compose/ui/node/n0;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 79
    move-result-object v12

    .line 80
    invoke-interface {v12}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 83
    move-result-object v12

    .line 84
    invoke-virtual {v3}, Landroidx/compose/ui/node/n0;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 87
    move-result-object v13

    .line 88
    invoke-interface {v13}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 91
    move-result-wide v13

    .line 92
    invoke-virtual {v3}, Landroidx/compose/ui/node/n0;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 95
    move-result-object v15

    .line 96
    invoke-interface {v15}, Landroidx/compose/ui/graphics/drawscope/d;->i()Landroidx/compose/ui/graphics/layer/c;

    .line 99
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 100
    move-object/from16 v16, v2

    .line 102
    :try_start_1
    invoke-virtual {v3}, Landroidx/compose/ui/node/n0;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 105
    move-result-object v2

    .line 106
    invoke-interface {v2, v0}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 109
    invoke-interface {v2, v4}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 112
    invoke-interface {v2, v5}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 115
    invoke-interface {v2, v6, v7}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 118
    invoke-interface {v2, v8}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 121
    invoke-interface {v5}, Landroidx/compose/ui/graphics/z1;->I()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 124
    :try_start_2
    invoke-interface {v9, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 127
    :try_start_3
    invoke-interface {v5}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 130
    invoke-virtual {v3}, Landroidx/compose/ui/node/n0;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 133
    move-result-object v0

    .line 134
    invoke-interface {v0, v10}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 137
    invoke-interface {v0, v11}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 140
    invoke-interface {v0, v12}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 143
    invoke-interface {v0, v13, v14}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 146
    invoke-interface {v0, v15}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 149
    iget-object v0, v1, Landroidx/compose/ui/node/n0$a;->b:Landroidx/compose/ui/node/n0;

    .line 151
    move-object/from16 v2, v16

    .line 153
    invoke-static {v0, v2}, Landroidx/compose/ui/node/n0;->o(Landroidx/compose/ui/node/n0;Landroidx/compose/ui/node/t;)V

    .line 156
    return-void

    .line 157
    :catchall_0
    move-exception v0

    .line 158
    move-object/from16 v2, v16

    .line 160
    goto :goto_0

    .line 161
    :catchall_1
    move-exception v0

    .line 162
    move-object/from16 v2, v16

    .line 164
    :try_start_4
    invoke-interface {v5}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 167
    invoke-virtual {v3}, Landroidx/compose/ui/node/n0;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 170
    move-result-object v3

    .line 171
    invoke-interface {v3, v10}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 174
    invoke-interface {v3, v11}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 177
    invoke-interface {v3, v12}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 180
    invoke-interface {v3, v13, v14}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 183
    invoke-interface {v3, v15}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 186
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 187
    :catchall_2
    move-exception v0

    .line 188
    :goto_0
    iget-object v3, v1, Landroidx/compose/ui/node/n0$a;->b:Landroidx/compose/ui/node/n0;

    .line 190
    invoke-static {v3, v2}, Landroidx/compose/ui/node/n0;->o(Landroidx/compose/ui/node/n0;Landroidx/compose/ui/node/t;)V

    .line 193
    throw v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/n0$a;->d(Landroidx/compose/ui/graphics/drawscope/f;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
