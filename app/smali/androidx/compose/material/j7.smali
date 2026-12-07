.class final Landroidx/compose/material/j7;
.super Ljava/lang/Object;
.source "FloatingActionButton.kt"

# interfaces
.implements Landroidx/compose/material/jb;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/DefaultFloatingActionButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n1047#2,6:399\n1047#2,6:405\n1047#2,6:411\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/DefaultFloatingActionButtonElevation\n*L\n262#1:399,6\n271#1:405,6\n280#1:411,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0008\u0003\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001d\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0016\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/compose/material/j7;",
        "Landroidx/compose/material/jb;",
        "Landroidx/compose/ui/unit/i;",
        "defaultElevation",
        "pressedElevation",
        "hoveredElevation",
        "focusedElevation",
        "<init>",
        "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "Landroidx/compose/runtime/d9;",
        "a",
        "(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "F",
        "b",
        "c",
        "d",
        "material"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/DefaultFloatingActionButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n1047#2,6:399\n1047#2,6:405\n1047#2,6:411\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/DefaultFloatingActionButtonElevation\n*L\n262#1:399,6\n271#1:405,6\n280#1:411,6\n*E\n"
    }
.end annotation


# instance fields
.field private final a:F

.field private final b:F

.field private final c:F

.field private final d:F


# direct methods
.method private constructor <init>(FFFF)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/material/j7;->a:F

    .line 4
    iput p2, p0, Landroidx/compose/material/j7;->b:F

    .line 5
    iput p3, p0, Landroidx/compose/material/j7;->c:F

    .line 6
    iput p4, p0, Landroidx/compose/material/j7;->d:F

    return-void
.end method

.method public synthetic constructor <init>(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/material/j7;-><init>(FFFF)V

    return-void
.end method

.method public static final synthetic b(Landroidx/compose/material/j7;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/material/j7;->a:F

    .line 3
    return p0
.end method

.method public static final synthetic c(Landroidx/compose/material/j7;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/material/j7;->d:F

    .line 3
    return p0
.end method

.method public static final synthetic d(Landroidx/compose/material/j7;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/material/j7;->c:F

    .line 3
    return p0
.end method

.method public static final synthetic e(Landroidx/compose/material/j7;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/material/j7;->b:F

    .line 3
    return p0
.end method


# virtual methods
.method public a(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 17
    .param p1    # Landroidx/compose/foundation/interaction/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3422
        key = -0x1c84f447
        startOffset = 0x2bd5
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/h;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/unit/i;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move/from16 v3, p3

    .line 9
    const v4, -0x1c84f447

    .line 12
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 15
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 18
    move-result v5

    .line 19
    if-eqz v5, :cond_0

    .line 21
    const/4 v5, -0x1

    .line 22
    const-string v6, "androidx.compose.material.DefaultFloatingActionButtonElevation.elevation (FloatingActionButton.kt:259)"

    .line 24
    invoke-static {v4, v3, v5, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 27
    :cond_0
    and-int/lit8 v4, v3, 0xe

    .line 29
    xor-int/lit8 v5, v4, 0x6

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x1

    .line 33
    const/4 v8, 0x4

    .line 34
    if-le v5, v8, :cond_1

    .line 36
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 39
    move-result v9

    .line 40
    if-nez v9, :cond_2

    .line 42
    :cond_1
    and-int/lit8 v9, v3, 0x6

    .line 44
    if-ne v9, v8, :cond_3

    .line 46
    :cond_2
    move v9, v7

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    move v9, v6

    .line 49
    :goto_0
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 52
    move-result-object v10

    .line 53
    if-nez v9, :cond_4

    .line 55
    sget-object v9, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 57
    invoke-virtual {v9}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 60
    move-result-object v9

    .line 61
    if-ne v10, v9, :cond_5

    .line 63
    :cond_4
    new-instance v11, Landroidx/compose/material/kb;

    .line 65
    iget v12, v0, Landroidx/compose/material/j7;->a:F

    .line 67
    iget v13, v0, Landroidx/compose/material/j7;->b:F

    .line 69
    iget v14, v0, Landroidx/compose/material/j7;->c:F

    .line 71
    iget v15, v0, Landroidx/compose/material/j7;->d:F

    .line 73
    const/16 v16, 0x0

    .line 75
    invoke-direct/range {v11 .. v16}, Landroidx/compose/material/kb;-><init>(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 78
    invoke-interface {v2, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 81
    move-object v10, v11

    .line 82
    :cond_5
    check-cast v10, Landroidx/compose/material/kb;

    .line 84
    invoke-interface {v2, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 87
    move-result v9

    .line 88
    and-int/lit8 v11, v3, 0x70

    .line 90
    xor-int/lit8 v11, v11, 0x30

    .line 92
    const/16 v12, 0x20

    .line 94
    if-le v11, v12, :cond_6

    .line 96
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 99
    move-result v11

    .line 100
    if-nez v11, :cond_7

    .line 102
    :cond_6
    and-int/lit8 v11, v3, 0x30

    .line 104
    if-ne v11, v12, :cond_8

    .line 106
    :cond_7
    move v11, v7

    .line 107
    goto :goto_1

    .line 108
    :cond_8
    move v11, v6

    .line 109
    :goto_1
    or-int/2addr v9, v11

    .line 110
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 113
    move-result-object v11

    .line 114
    const/4 v12, 0x0

    .line 115
    if-nez v9, :cond_9

    .line 117
    sget-object v9, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 119
    invoke-virtual {v9}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 122
    move-result-object v9

    .line 123
    if-ne v11, v9, :cond_a

    .line 125
    :cond_9
    new-instance v11, Landroidx/compose/material/j7$a;

    .line 127
    invoke-direct {v11, v10, v0, v12}, Landroidx/compose/material/j7$a;-><init>(Landroidx/compose/material/kb;Landroidx/compose/material/j7;Lkotlin/coroutines/Continuation;)V

    .line 130
    invoke-interface {v2, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 133
    :cond_a
    check-cast v11, Lkotlin/jvm/functions/Function2;

    .line 135
    shr-int/lit8 v9, v3, 0x3

    .line 137
    and-int/lit8 v9, v9, 0xe

    .line 139
    invoke-static {v0, v11, v2, v9}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 142
    if-le v5, v8, :cond_b

    .line 144
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 147
    move-result v5

    .line 148
    if-nez v5, :cond_c

    .line 150
    :cond_b
    and-int/lit8 v3, v3, 0x6

    .line 152
    if-ne v3, v8, :cond_d

    .line 154
    :cond_c
    move v6, v7

    .line 155
    :cond_d
    invoke-interface {v2, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 158
    move-result v3

    .line 159
    or-int/2addr v3, v6

    .line 160
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 163
    move-result-object v5

    .line 164
    if-nez v3, :cond_e

    .line 166
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 168
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 171
    move-result-object v3

    .line 172
    if-ne v5, v3, :cond_f

    .line 174
    :cond_e
    new-instance v5, Landroidx/compose/material/j7$b;

    .line 176
    invoke-direct {v5, v1, v10, v12}, Landroidx/compose/material/j7$b;-><init>(Landroidx/compose/foundation/interaction/h;Landroidx/compose/material/kb;Lkotlin/coroutines/Continuation;)V

    .line 179
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 182
    :cond_f
    check-cast v5, Lkotlin/jvm/functions/Function2;

    .line 184
    invoke-static {v1, v5, v2, v4}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 187
    invoke-virtual {v10}, Landroidx/compose/material/kb;->c()Landroidx/compose/runtime/d9;

    .line 190
    move-result-object v1

    .line 191
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 194
    move-result v3

    .line 195
    if-eqz v3, :cond_10

    .line 197
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 200
    :cond_10
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 203
    return-object v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Landroidx/compose/material/j7;

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 10
    return v1

    .line 11
    :cond_1
    iget v0, p0, Landroidx/compose/material/j7;->a:F

    .line 13
    check-cast p1, Landroidx/compose/material/j7;

    .line 15
    iget v2, p1, Landroidx/compose/material/j7;->a:F

    .line 17
    invoke-static {v0, v2}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 23
    return v1

    .line 24
    :cond_2
    iget v0, p0, Landroidx/compose/material/j7;->b:F

    .line 26
    iget v2, p1, Landroidx/compose/material/j7;->b:F

    .line 28
    invoke-static {v0, v2}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_3

    .line 34
    return v1

    .line 35
    :cond_3
    iget v0, p0, Landroidx/compose/material/j7;->c:F

    .line 37
    iget v2, p1, Landroidx/compose/material/j7;->c:F

    .line 39
    invoke-static {v0, v2}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_4

    .line 45
    return v1

    .line 46
    :cond_4
    iget v0, p0, Landroidx/compose/material/j7;->d:F

    .line 48
    iget p1, p1, Landroidx/compose/material/j7;->d:F

    .line 50
    invoke-static {v0, p1}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 53
    move-result p1

    .line 54
    return p1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/j7;->a:F

    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Landroidx/compose/material/j7;->b:F

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 15
    move-result v0

    .line 16
    iget v2, p0, Landroidx/compose/material/j7;->c:F

    .line 18
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 21
    move-result v0

    .line 22
    iget v1, p0, Landroidx/compose/material/j7;->d:F

    .line 24
    invoke-static {v1}, Ljava/lang/Float;->hashCode(F)I

    .line 27
    move-result v1

    .line 28
    add-int/2addr v1, v0

    .line 29
    return v1
.end method
