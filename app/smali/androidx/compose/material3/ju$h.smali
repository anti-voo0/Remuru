.class final Landroidx/compose/material3/ju$h;
.super Ljava/lang/Object;
.source "SearchBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ju;->r(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Lkotlin/jvm/functions/Function2<",
        "-",
        "Landroidx/compose/runtime/h0;",
        "-",
        "Ljava/lang/Integer;",
        "+",
        "Lkotlin/Unit;",
        ">;",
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
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Z

.field final synthetic c:Landroidx/compose/foundation/interaction/j;

.field final synthetic d:Lkotlin/jvm/functions/Function2;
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

.field final synthetic f:Lkotlin/jvm/functions/Function2;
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

.field final synthetic g:Landroidx/compose/material3/j40;

.field final synthetic h:Z


# direct methods
.method constructor <init>(Ljava/lang/String;ZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/material3/j40;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ju$h;->a:Ljava/lang/String;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/ju$h;->b:Z

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/ju$h;->c:Landroidx/compose/foundation/interaction/j;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/ju$h;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/ju$h;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iput-object p6, p0, Landroidx/compose/material3/ju$h;->f:Lkotlin/jvm/functions/Function2;

    .line 13
    iput-object p7, p0, Landroidx/compose/material3/ju$h;->g:Landroidx/compose/material3/j40;

    .line 15
    iput-boolean p8, p0, Landroidx/compose/material3/ju$h;->h:Z

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    return-void
.end method


# virtual methods
.method public final d(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 25
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    and-int/lit8 v2, p3, 0x6

    .line 7
    move-object/from16 v3, p1

    .line 9
    if-nez v2, :cond_1

    .line 11
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 17
    const/4 v2, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x2

    .line 20
    :goto_0
    or-int v2, p3, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move/from16 v2, p3

    .line 25
    :goto_1
    and-int/lit8 v4, v2, 0x13

    .line 27
    const/16 v5, 0x12

    .line 29
    const/4 v6, 0x1

    .line 30
    if-eq v4, v5, :cond_2

    .line 32
    move v4, v6

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    const/4 v4, 0x0

    .line 35
    :goto_2
    and-int/lit8 v5, v2, 0x1

    .line 37
    invoke-interface {v1, v4, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_7

    .line 43
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_3

    .line 49
    const-string v4, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.kt:1698)"

    .line 51
    const v5, -0x308389bc

    .line 54
    const/4 v7, -0x1

    .line 55
    invoke-static {v5, v2, v7, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 58
    :cond_3
    sget-object v8, Landroidx/compose/material3/n40;->a:Landroidx/compose/material3/n40;

    .line 60
    move v4, v2

    .line 61
    iget-object v2, v0, Landroidx/compose/material3/ju$h;->a:Ljava/lang/String;

    .line 63
    move v5, v4

    .line 64
    iget-boolean v4, v0, Landroidx/compose/material3/ju$h;->b:Z

    .line 66
    sget-object v7, Landroidx/compose/ui/text/input/j1;->a:Landroidx/compose/ui/text/input/j1$a;

    .line 68
    invoke-virtual {v7}, Landroidx/compose/ui/text/input/j1$a;->c()Landroidx/compose/ui/text/input/j1;

    .line 71
    move-result-object v7

    .line 72
    move-object v15, v7

    .line 73
    iget-object v7, v0, Landroidx/compose/material3/ju$h;->c:Landroidx/compose/foundation/interaction/j;

    .line 75
    iget-object v9, v0, Landroidx/compose/material3/ju$h;->d:Lkotlin/jvm/functions/Function2;

    .line 77
    iget-object v10, v0, Landroidx/compose/material3/ju$h;->e:Lkotlin/jvm/functions/Function2;

    .line 79
    const/4 v11, 0x0

    .line 80
    const/16 v12, 0x36

    .line 82
    if-nez v10, :cond_4

    .line 84
    const v10, 0x64ceab4e

    .line 87
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->N(I)V

    .line 90
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 93
    move-object/from16 v16, v11

    .line 95
    goto :goto_3

    .line 96
    :cond_4
    const v13, 0x64ceab4f

    .line 99
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->N(I)V

    .line 102
    new-instance v13, Landroidx/compose/material3/ju$h$a;

    .line 104
    invoke-direct {v13, v10}, Landroidx/compose/material3/ju$h$a;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 107
    const v10, 0x667324a0

    .line 110
    invoke-static {v10, v6, v13, v1, v12}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 113
    move-result-object v10

    .line 114
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 117
    move-object/from16 v16, v10

    .line 119
    :goto_3
    iget-object v10, v0, Landroidx/compose/material3/ju$h;->f:Lkotlin/jvm/functions/Function2;

    .line 121
    if-nez v10, :cond_5

    .line 123
    const v10, 0x64d2176b

    .line 126
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->N(I)V

    .line 129
    :goto_4
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 132
    move-object/from16 v17, v11

    .line 134
    goto :goto_5

    .line 135
    :cond_5
    const v11, 0x64d2176c

    .line 138
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->N(I)V

    .line 141
    new-instance v11, Landroidx/compose/material3/ju$h$b;

    .line 143
    invoke-direct {v11, v10}, Landroidx/compose/material3/ju$h$b;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 146
    const v10, -0x12329c38

    .line 149
    invoke-static {v10, v6, v11, v1, v12}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 152
    move-result-object v11

    .line 153
    goto :goto_4

    .line 154
    :goto_5
    sget-object v10, Landroidx/compose/material3/ju;->a:Landroidx/compose/material3/ju;

    .line 156
    const/4 v11, 0x6

    .line 157
    invoke-virtual {v10, v1, v11}, Landroidx/compose/material3/ju;->S(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 160
    move-result-object v18

    .line 161
    iget-object v10, v0, Landroidx/compose/material3/ju$h;->g:Landroidx/compose/material3/j40;

    .line 163
    const/4 v11, 0x0

    .line 164
    move v13, v12

    .line 165
    const/4 v12, 0x0

    .line 166
    move-object v14, v9

    .line 167
    const/4 v9, 0x0

    .line 168
    move-object/from16 v19, v10

    .line 170
    const/4 v10, 0x0

    .line 171
    move/from16 v20, v13

    .line 173
    const/16 v13, 0xf

    .line 175
    move-object/from16 v21, v14

    .line 177
    const/4 v14, 0x0

    .line 178
    move-object/from16 v24, v19

    .line 180
    move-object/from16 v19, v2

    .line 182
    move/from16 v2, v20

    .line 184
    move-object/from16 v20, v17

    .line 186
    move-object/from16 v17, v24

    .line 188
    invoke-static/range {v8 .. v14}, Landroidx/compose/material3/n40;->o(Landroidx/compose/material3/n40;FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/g8;

    .line 191
    move-result-object v9

    .line 192
    new-instance v10, Landroidx/compose/material3/ju$h$c;

    .line 194
    iget-object v11, v0, Landroidx/compose/material3/ju$h;->g:Landroidx/compose/material3/j40;

    .line 196
    iget-boolean v12, v0, Landroidx/compose/material3/ju$h;->b:Z

    .line 198
    iget-boolean v13, v0, Landroidx/compose/material3/ju$h;->h:Z

    .line 200
    invoke-direct {v10, v11, v12, v13}, Landroidx/compose/material3/ju$h$c;-><init>(Landroidx/compose/material3/j40;ZZ)V

    .line 203
    const v11, -0x475fdb0a

    .line 206
    invoke-static {v11, v6, v10, v1, v2}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 209
    move-result-object v2

    .line 210
    shl-int/lit8 v5, v5, 0x3

    .line 212
    and-int/lit8 v5, v5, 0x70

    .line 214
    or-int/lit16 v5, v5, 0x6c00

    .line 216
    move-object v6, v15

    .line 217
    const/4 v15, 0x0

    .line 218
    move-object/from16 v10, v21

    .line 220
    move/from16 v21, v5

    .line 222
    const/4 v5, 0x1

    .line 223
    move-object v1, v8

    .line 224
    const/4 v8, 0x0

    .line 225
    move-object/from16 v11, v16

    .line 227
    move-object/from16 v16, v18

    .line 229
    move-object/from16 v18, v9

    .line 231
    const/4 v9, 0x0

    .line 232
    const/4 v13, 0x0

    .line 233
    const/high16 v22, 0x6c00000

    .line 235
    const/16 v23, 0x38c0

    .line 237
    move-object/from16 v12, v19

    .line 239
    move-object/from16 v19, v2

    .line 241
    move-object v2, v12

    .line 242
    move-object/from16 v12, v20

    .line 244
    move-object/from16 v20, p2

    .line 246
    invoke-virtual/range {v1 .. v23}, Landroidx/compose/material3/n40;->h(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/interaction/h;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 249
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 252
    move-result v1

    .line 253
    if-eqz v1, :cond_6

    .line 255
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 258
    :cond_6
    return-void

    .line 259
    :cond_7
    invoke-interface/range {p2 .. p2}, Landroidx/compose/runtime/h0;->E()V

    .line 262
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/jvm/functions/Function2;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/ju$h;->d(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
