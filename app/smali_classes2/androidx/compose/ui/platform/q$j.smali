.class final Landroidx/compose/ui/platform/q$j;
.super Lkotlin/jvm/internal/Lambda;
.source "AndroidComposeViewAccessibilityDelegateCompat.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/q;->w0(Landroidx/compose/ui/platform/r4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "()V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/platform/r4;

.field final synthetic c:Landroidx/compose/ui/platform/q;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/r4;Landroidx/compose/ui/platform/q;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/q$j;->b:Landroidx/compose/ui/platform/r4;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q$j;->b:Landroidx/compose/ui/platform/r4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/r4;->b()Landroidx/compose/ui/semantics/p;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/platform/q$j;->b:Landroidx/compose/ui/platform/r4;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/platform/r4;->f()Landroidx/compose/ui/semantics/p;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Landroidx/compose/ui/platform/q$j;->b:Landroidx/compose/ui/platform/r4;

    .line 15
    invoke-virtual {v2}, Landroidx/compose/ui/platform/r4;->c()Ljava/lang/Float;

    .line 18
    move-result-object v2

    .line 19
    iget-object v3, p0, Landroidx/compose/ui/platform/q$j;->b:Landroidx/compose/ui/platform/r4;

    .line 21
    invoke-virtual {v3}, Landroidx/compose/ui/platform/r4;->d()Ljava/lang/Float;

    .line 24
    move-result-object v3

    .line 25
    const/4 v4, 0x0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    if-eqz v2, :cond_0

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 33
    move-result-object v5

    .line 34
    invoke-interface {v5}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 37
    move-result-object v5

    .line 38
    check-cast v5, Ljava/lang/Number;

    .line 40
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 43
    move-result v5

    .line 44
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 47
    move-result v2

    .line 48
    sub-float/2addr v5, v2

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move v5, v4

    .line 51
    :goto_0
    if-eqz v1, :cond_1

    .line 53
    if-eqz v3, :cond_1

    .line 55
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 58
    move-result-object v2

    .line 59
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Ljava/lang/Number;

    .line 65
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 68
    move-result v2

    .line 69
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 72
    move-result v3

    .line 73
    sub-float/2addr v2, v3

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    move v2, v4

    .line 76
    :goto_1
    cmpg-float v3, v5, v4

    .line 78
    if-nez v3, :cond_2

    .line 80
    cmpg-float v2, v2, v4

    .line 82
    if-nez v2, :cond_2

    .line 84
    goto/16 :goto_4

    .line 86
    :cond_2
    iget-object v2, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 88
    iget-object v3, p0, Landroidx/compose/ui/platform/q$j;->b:Landroidx/compose/ui/platform/r4;

    .line 90
    invoke-virtual {v3}, Landroidx/compose/ui/platform/r4;->e()I

    .line 93
    move-result v3

    .line 94
    invoke-static {v2, v3}, Landroidx/compose/ui/platform/q;->p(Landroidx/compose/ui/platform/q;I)I

    .line 97
    move-result v2

    .line 98
    iget-object v3, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 100
    invoke-static {v3}, Landroidx/compose/ui/platform/q;->f(Landroidx/compose/ui/platform/q;)Landroidx/collection/q0;

    .line 103
    move-result-object v3

    .line 104
    iget-object v4, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 106
    invoke-static {v4}, Landroidx/compose/ui/platform/q;->e(Landroidx/compose/ui/platform/q;)I

    .line 109
    move-result v4

    .line 110
    invoke-virtual {v3, v4}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 113
    move-result-object v3

    .line 114
    check-cast v3, Landroidx/compose/ui/semantics/b0;

    .line 116
    if-eqz v3, :cond_3

    .line 118
    iget-object v4, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 120
    :try_start_0
    invoke-static {v4}, Landroidx/compose/ui/platform/q;->g(Landroidx/compose/ui/platform/q;)Landroidx/core/view/accessibility/b0;

    .line 123
    move-result-object v5

    .line 124
    if-eqz v5, :cond_3

    .line 126
    invoke-static {v4, v3}, Landroidx/compose/ui/platform/q;->c(Landroidx/compose/ui/platform/q;Landroidx/compose/ui/semantics/b0;)Landroid/graphics/Rect;

    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v5, v3}, Landroidx/core/view/accessibility/b0;->f1(Landroid/graphics/Rect;)V

    .line 133
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 135
    goto :goto_2

    .line 136
    :catch_0
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    :cond_3
    :goto_2
    iget-object v3, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 140
    invoke-static {v3}, Landroidx/compose/ui/platform/q;->f(Landroidx/compose/ui/platform/q;)Landroidx/collection/q0;

    .line 143
    move-result-object v3

    .line 144
    iget-object v4, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 146
    invoke-static {v4}, Landroidx/compose/ui/platform/q;->i(Landroidx/compose/ui/platform/q;)I

    .line 149
    move-result v4

    .line 150
    invoke-virtual {v3, v4}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 153
    move-result-object v3

    .line 154
    check-cast v3, Landroidx/compose/ui/semantics/b0;

    .line 156
    if-eqz v3, :cond_4

    .line 158
    iget-object v4, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 160
    :try_start_1
    invoke-static {v4}, Landroidx/compose/ui/platform/q;->h(Landroidx/compose/ui/platform/q;)Landroidx/core/view/accessibility/b0;

    .line 163
    move-result-object v5

    .line 164
    if-eqz v5, :cond_4

    .line 166
    invoke-static {v4, v3}, Landroidx/compose/ui/platform/q;->c(Landroidx/compose/ui/platform/q;Landroidx/compose/ui/semantics/b0;)Landroid/graphics/Rect;

    .line 169
    move-result-object v3

    .line 170
    invoke-virtual {v5, v3}, Landroidx/core/view/accessibility/b0;->f1(Landroid/graphics/Rect;)V

    .line 173
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 175
    goto :goto_3

    .line 176
    :catch_1
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    :cond_4
    :goto_3
    iget-object v3, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 180
    invoke-virtual {v3}, Landroidx/compose/ui/platform/q;->c0()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    .line 187
    iget-object v3, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 189
    invoke-static {v3}, Landroidx/compose/ui/platform/q;->f(Landroidx/compose/ui/platform/q;)Landroidx/collection/q0;

    .line 192
    move-result-object v3

    .line 193
    invoke-virtual {v3, v2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 196
    move-result-object v3

    .line 197
    check-cast v3, Landroidx/compose/ui/semantics/b0;

    .line 199
    if-eqz v3, :cond_7

    .line 201
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 204
    move-result-object v3

    .line 205
    if-eqz v3, :cond_7

    .line 207
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->u()Landroidx/compose/ui/node/l0;

    .line 210
    move-result-object v3

    .line 211
    if-eqz v3, :cond_7

    .line 213
    iget-object v4, p0, Landroidx/compose/ui/platform/q$j;->c:Landroidx/compose/ui/platform/q;

    .line 215
    if-eqz v0, :cond_5

    .line 217
    invoke-static {v4}, Landroidx/compose/ui/platform/q;->j(Landroidx/compose/ui/platform/q;)Landroidx/collection/a2;

    .line 220
    move-result-object v5

    .line 221
    invoke-virtual {v5, v2, v0}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 224
    :cond_5
    if-eqz v1, :cond_6

    .line 226
    invoke-static {v4}, Landroidx/compose/ui/platform/q;->k(Landroidx/compose/ui/platform/q;)Landroidx/collection/a2;

    .line 229
    move-result-object v5

    .line 230
    invoke-virtual {v5, v2, v1}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 233
    :cond_6
    invoke-static {v4, v3}, Landroidx/compose/ui/platform/q;->m(Landroidx/compose/ui/platform/q;Landroidx/compose/ui/node/l0;)V

    .line 236
    :cond_7
    :goto_4
    if-eqz v0, :cond_8

    .line 238
    iget-object v2, p0, Landroidx/compose/ui/platform/q$j;->b:Landroidx/compose/ui/platform/r4;

    .line 240
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 243
    move-result-object v0

    .line 244
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 247
    move-result-object v0

    .line 248
    check-cast v0, Ljava/lang/Float;

    .line 250
    invoke-virtual {v2, v0}, Landroidx/compose/ui/platform/r4;->h(Ljava/lang/Float;)V

    .line 253
    :cond_8
    if-eqz v1, :cond_9

    .line 255
    iget-object v0, p0, Landroidx/compose/ui/platform/q$j;->b:Landroidx/compose/ui/platform/r4;

    .line 257
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 260
    move-result-object v1

    .line 261
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 264
    move-result-object v1

    .line 265
    check-cast v1, Ljava/lang/Float;

    .line 267
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/r4;->i(Ljava/lang/Float;)V

    .line 270
    :cond_9
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/q$j;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
