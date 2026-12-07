.class public final Landroidx/compose/material3/internal/m0;
.super Ljava/lang/Object;
.source "BasicEdgeToEdgeDialog.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBasicEdgeToEdgeDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicEdgeToEdgeDialog.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,122:1\n1282#2,6:123\n1282#2,6:129\n85#3:135\n*S KotlinDebug\n*F\n+ 1 BasicEdgeToEdgeDialog.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialogKt\n*L\n78#1:123,6\n97#1:129,6\n93#1:135\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a/\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0001\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000c\u00b2\u0006\u0012\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/compose/material3/internal/h3;",
        "f",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/internal/h3;",
        "state",
        "",
        "enabled",
        "Lkotlin/Function0;",
        "",
        "onBack",
        "b",
        "(Landroidx/compose/material3/internal/h3;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V",
        "currentOnBack",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBasicEdgeToEdgeDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicEdgeToEdgeDialog.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,122:1\n1282#2,6:123\n1282#2,6:129\n85#3:135\n*S KotlinDebug\n*F\n+ 1 BasicEdgeToEdgeDialog.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialogKt\n*L\n78#1:123,6\n97#1:129,6\n93#1:135\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/material3/internal/h3;ZLkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/internal/m0;->d(Landroidx/compose/material3/internal/h3;ZLkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/material3/internal/h3;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V
    .locals 8
    .param p0    # Landroidx/compose/material3/internal/h3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/internal/h3;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x29a62a33

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p5, 0x1

    .line 10
    const/4 v2, 0x4

    .line 11
    if-eqz v1, :cond_0

    .line 13
    or-int/lit8 v1, p4, 0x6

    .line 15
    goto :goto_2

    .line 16
    :cond_0
    and-int/lit8 v1, p4, 0x6

    .line 18
    if-nez v1, :cond_3

    .line 20
    and-int/lit8 v1, p4, 0x8

    .line 22
    if-nez v1, :cond_1

    .line 24
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 27
    move-result v1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 32
    move-result v1

    .line 33
    :goto_0
    if-eqz v1, :cond_2

    .line 35
    move v1, v2

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    const/4 v1, 0x2

    .line 38
    :goto_1
    or-int/2addr v1, p4

    .line 39
    goto :goto_2

    .line 40
    :cond_3
    move v1, p4

    .line 41
    :goto_2
    and-int/lit8 v3, p5, 0x2

    .line 43
    if-eqz v3, :cond_4

    .line 45
    or-int/lit8 v1, v1, 0x30

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    and-int/lit8 v4, p4, 0x30

    .line 50
    if-nez v4, :cond_6

    .line 52
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_5

    .line 58
    const/16 v4, 0x20

    .line 60
    goto :goto_3

    .line 61
    :cond_5
    const/16 v4, 0x10

    .line 63
    :goto_3
    or-int/2addr v1, v4

    .line 64
    :cond_6
    :goto_4
    and-int/lit8 v4, p5, 0x4

    .line 66
    if-eqz v4, :cond_7

    .line 68
    or-int/lit16 v1, v1, 0x180

    .line 70
    goto :goto_6

    .line 71
    :cond_7
    and-int/lit16 v4, p4, 0x180

    .line 73
    if-nez v4, :cond_9

    .line 75
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 78
    move-result v4

    .line 79
    if-eqz v4, :cond_8

    .line 81
    const/16 v4, 0x100

    .line 83
    goto :goto_5

    .line 84
    :cond_8
    const/16 v4, 0x80

    .line 86
    :goto_5
    or-int/2addr v1, v4

    .line 87
    :cond_9
    :goto_6
    and-int/lit16 v4, v1, 0x93

    .line 89
    const/4 v5, 0x1

    .line 90
    const/16 v6, 0x92

    .line 92
    const/4 v7, 0x0

    .line 93
    if-eq v4, v6, :cond_a

    .line 95
    move v4, v5

    .line 96
    goto :goto_7

    .line 97
    :cond_a
    move v4, v7

    .line 98
    :goto_7
    and-int/lit8 v6, v1, 0x1

    .line 100
    invoke-interface {p3, v4, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 103
    move-result v4

    .line 104
    if-eqz v4, :cond_13

    .line 106
    if-eqz v3, :cond_b

    .line 108
    move p1, v5

    .line 109
    :cond_b
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_c

    .line 115
    const/4 v3, -0x1

    .line 116
    const-string v4, "androidx.compose.material3.internal.PredictiveBackStateHandler (BasicEdgeToEdgeDialog.kt:90)"

    .line 118
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 121
    :cond_c
    shr-int/lit8 v0, v1, 0x6

    .line 123
    and-int/lit8 v0, v0, 0xe

    .line 125
    invoke-static {p2, p3, v0}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 128
    move-result-object v0

    .line 129
    const v3, 0x58c49039

    .line 132
    invoke-interface {p3, v3, p0}, Landroidx/compose/runtime/h0;->v0(ILjava/lang/Object;)V

    .line 135
    const-string v3, "null cannot be cast to non-null type androidx.compose.material3.internal.PredictiveBackStateImpl"

    .line 137
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    move-object v3, p0

    .line 141
    check-cast v3, Landroidx/compose/material3/internal/i3;

    .line 143
    if-eqz p1, :cond_d

    .line 145
    invoke-virtual {v3}, Landroidx/compose/material3/internal/i3;->getValue()Landroidx/compose/material3/internal/g0;

    .line 148
    move-result-object v3

    .line 149
    instance-of v3, v3, Landroidx/compose/material3/internal/g0$a;

    .line 151
    if-nez v3, :cond_d

    .line 153
    move v3, v5

    .line 154
    goto :goto_8

    .line 155
    :cond_d
    move v3, v7

    .line 156
    :goto_8
    and-int/lit8 v4, v1, 0xe

    .line 158
    if-eq v4, v2, :cond_f

    .line 160
    and-int/lit8 v1, v1, 0x8

    .line 162
    if-eqz v1, :cond_e

    .line 164
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 167
    move-result v1

    .line 168
    if-eqz v1, :cond_e

    .line 170
    goto :goto_9

    .line 171
    :cond_e
    move v5, v7

    .line 172
    :cond_f
    :goto_9
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 175
    move-result v1

    .line 176
    or-int/2addr v1, v5

    .line 177
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 180
    move-result-object v2

    .line 181
    if-nez v1, :cond_10

    .line 183
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 185
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 188
    move-result-object v1

    .line 189
    if-ne v2, v1, :cond_11

    .line 191
    :cond_10
    new-instance v2, Landroidx/compose/material3/internal/m0$a;

    .line 193
    const/4 v1, 0x0

    .line 194
    invoke-direct {v2, p0, v0, v1}, Landroidx/compose/material3/internal/m0$a;-><init>(Landroidx/compose/material3/internal/h3;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V

    .line 197
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 200
    :cond_11
    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 202
    invoke-static {v3, v2, p3, v7, v7}, Landroidx/compose/material3/internal/k0;->e(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 205
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E0()V

    .line 208
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_12

    .line 214
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 217
    :cond_12
    :goto_a
    move v3, p1

    .line 218
    goto :goto_b

    .line 219
    :cond_13
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 222
    goto :goto_a

    .line 223
    :goto_b
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 226
    move-result-object p1

    .line 227
    if-eqz p1, :cond_14

    .line 229
    new-instance v1, Landroidx/compose/material3/internal/l0;

    .line 231
    move-object v2, p0

    .line 232
    move-object v4, p2

    .line 233
    move v5, p4

    .line 234
    move v6, p5

    .line 235
    invoke-direct/range {v1 .. v6}, Landroidx/compose/material3/internal/l0;-><init>(Landroidx/compose/material3/internal/h3;ZLkotlin/jvm/functions/Function0;II)V

    .line 238
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 240
    invoke-virtual {p1, v1}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 243
    :cond_14
    return-void
.end method

.method private static final c(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function0;

    .line 7
    return-object p0
.end method

.method private static final d(Landroidx/compose/material3/internal/h3;ZLkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/internal/m0;->b(Landroidx/compose/material3/internal/h3;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final e(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function0;

    .line 7
    return-object p0
.end method

.method public static final f(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/internal/h3;
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.internal.rememberPredictiveBackState (BasicEdgeToEdgeDialog.kt:77)"

    .line 9
    const v1, 0x70431098

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p1, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    if-ne p1, v0, :cond_1

    .line 28
    new-instance p1, Landroidx/compose/material3/internal/i3;

    .line 30
    invoke-direct {p1}, Landroidx/compose/material3/internal/i3;-><init>()V

    .line 33
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 36
    :cond_1
    check-cast p1, Landroidx/compose/material3/internal/i3;

    .line 38
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 41
    move-result p0

    .line 42
    if-eqz p0, :cond_2

    .line 44
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 47
    :cond_2
    return-object p1
.end method
