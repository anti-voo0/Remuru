.class public final Landroidx/compose/animation/core/s1;
.super Ljava/lang/Object;
.source "AnimationSpec.kt"

# interfaces
.implements Landroidx/compose/animation/core/k0;


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/core/s1$a;,
        Landroidx/compose/animation/core/s1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/animation/core/k0<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1096:1\n382#2,4:1097\n354#2,6:1101\n364#2,3:1108\n367#2,9:1112\n386#2:1121\n425#2:1122\n425#2:1123\n1399#3:1107\n1270#3:1111\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec\n*L\n667#1:1097,4\n667#1:1101,6\n667#1:1108,3\n667#1:1112,9\n667#1:1121\n677#1:1122\n680#1:1123\n667#1:1107\n667#1:1111\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0012\u000eB\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J3\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u000b\"\u0008\u0008\u0001\u0010\u0008*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/animation/core/s1;",
        "T",
        "Landroidx/compose/animation/core/k0;",
        "Landroidx/compose/animation/core/s1$b;",
        "config",
        "<init>",
        "(Landroidx/compose/animation/core/s1$b;)V",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Landroidx/compose/animation/core/b4;",
        "converter",
        "Landroidx/compose/animation/core/f5;",
        "i",
        "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/f5;",
        "a",
        "Landroidx/compose/animation/core/s1$b;",
        "h",
        "()Landroidx/compose/animation/core/s1$b;",
        "b",
        "animation-core"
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
        "SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1096:1\n382#2,4:1097\n354#2,6:1101\n364#2,3:1108\n367#2,9:1112\n386#2:1121\n425#2:1122\n425#2:1123\n1399#3:1107\n1270#3:1111\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec\n*L\n667#1:1097,4\n667#1:1101,6\n667#1:1108,3\n667#1:1112,9\n667#1:1121\n677#1:1122\n680#1:1123\n667#1:1107\n667#1:1111\n*E\n"
    }
.end annotation


# static fields
.field public static final b:I


# instance fields
.field private final a:Landroidx/compose/animation/core/s1$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/s1$b<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/animation/core/s1$b;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/s1$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/s1$b<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/a5;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/s1;->i(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/f5;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/s1;->i(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/f5;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/z4;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/s1;->i(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/f5;

    move-result-object p1

    return-object p1
.end method

.method public final h()Landroidx/compose/animation/core/s1$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/s1$b<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 3
    return-object v0
.end method

.method public i(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/f5;
    .locals 21
    .param p1    # Landroidx/compose/animation/core/b4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Landroidx/compose/animation/core/v;",
            ">(",
            "Landroidx/compose/animation/core/b4<",
            "TT;TV;>;)",
            "Landroidx/compose/animation/core/f5<",
            "TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v2, Landroidx/collection/y1;

    .line 5
    iget-object v1, v0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/animation/core/t1;->f()Landroidx/collection/a2;

    .line 10
    move-result-object v1

    .line 11
    iget v1, v1, Landroidx/collection/q0;->e:I

    .line 13
    add-int/lit8 v1, v1, 0x2

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v2, v1, v3}, Landroidx/collection/m0;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    new-instance v1, Landroidx/collection/a2;

    .line 21
    iget-object v4, v0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 23
    invoke-virtual {v4}, Landroidx/compose/animation/core/t1;->f()Landroidx/collection/a2;

    .line 26
    move-result-object v4

    .line 27
    iget v4, v4, Landroidx/collection/q0;->e:I

    .line 29
    invoke-direct {v1, v4}, Landroidx/collection/a2;-><init>(I)V

    .line 32
    iget-object v4, v0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 34
    invoke-virtual {v4}, Landroidx/compose/animation/core/t1;->f()Landroidx/collection/a2;

    .line 37
    move-result-object v4

    .line 38
    iget-object v5, v4, Landroidx/collection/q0;->b:[I

    .line 40
    iget-object v6, v4, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 42
    iget-object v4, v4, Landroidx/collection/q0;->a:[J

    .line 44
    array-length v7, v4

    .line 45
    add-int/lit8 v7, v7, -0x2

    .line 47
    if-ltz v7, :cond_3

    .line 49
    const/4 v9, 0x0

    .line 50
    :goto_0
    aget-wide v10, v4, v9

    .line 52
    not-long v12, v10

    .line 53
    const/4 v14, 0x7

    .line 54
    shl-long/2addr v12, v14

    .line 55
    and-long/2addr v12, v10

    .line 56
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 61
    and-long/2addr v12, v14

    .line 62
    cmp-long v12, v12, v14

    .line 64
    if-eqz v12, :cond_2

    .line 66
    sub-int v12, v9, v7

    .line 68
    not-int v12, v12

    .line 69
    ushr-int/lit8 v12, v12, 0x1f

    .line 71
    const/16 v13, 0x8

    .line 73
    rsub-int/lit8 v12, v12, 0x8

    .line 75
    const/4 v14, 0x0

    .line 76
    :goto_1
    if-ge v14, v12, :cond_1

    .line 78
    const-wide/16 v15, 0xff

    .line 80
    and-long/2addr v15, v10

    .line 81
    const-wide/16 v17, 0x80

    .line 83
    cmp-long v15, v15, v17

    .line 85
    if-gez v15, :cond_0

    .line 87
    shl-int/lit8 v15, v9, 0x3

    .line 89
    add-int/2addr v15, v14

    .line 90
    aget v8, v5, v15

    .line 92
    aget-object v15, v6, v15

    .line 94
    check-cast v15, Landroidx/compose/animation/core/s1$a;

    .line 96
    invoke-virtual {v2, v8}, Landroidx/collection/y1;->b0(I)Z

    .line 99
    move/from16 v17, v13

    .line 101
    new-instance v13, Landroidx/compose/animation/core/e5;

    .line 103
    invoke-interface/range {p1 .. p1}, Landroidx/compose/animation/core/b4;->a()Lkotlin/jvm/functions/Function1;

    .line 106
    move-result-object v3

    .line 107
    move-object/from16 v19, v4

    .line 109
    invoke-virtual {v15}, Landroidx/compose/animation/core/q1;->b()Ljava/lang/Object;

    .line 112
    move-result-object v4

    .line 113
    invoke-interface {v3, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    move-result-object v3

    .line 117
    check-cast v3, Landroidx/compose/animation/core/v;

    .line 119
    invoke-virtual {v15}, Landroidx/compose/animation/core/q1;->a()Landroidx/compose/animation/core/l0;

    .line 122
    move-result-object v4

    .line 123
    invoke-virtual {v15}, Landroidx/compose/animation/core/s1$a;->e()I

    .line 126
    move-result v15

    .line 127
    move-object/from16 v20, v5

    .line 129
    const/4 v5, 0x0

    .line 130
    invoke-direct {v13, v3, v4, v15, v5}, Landroidx/compose/animation/core/e5;-><init>(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 133
    invoke-virtual {v1, v8, v13}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 136
    goto :goto_2

    .line 137
    :cond_0
    move-object/from16 v19, v4

    .line 139
    move-object/from16 v20, v5

    .line 141
    move/from16 v17, v13

    .line 143
    move-object v5, v3

    .line 144
    :goto_2
    shr-long v10, v10, v17

    .line 146
    add-int/lit8 v14, v14, 0x1

    .line 148
    move-object v3, v5

    .line 149
    move/from16 v13, v17

    .line 151
    move-object/from16 v4, v19

    .line 153
    move-object/from16 v5, v20

    .line 155
    goto :goto_1

    .line 156
    :cond_1
    move-object/from16 v19, v4

    .line 158
    move-object/from16 v20, v5

    .line 160
    move-object v5, v3

    .line 161
    move v3, v13

    .line 162
    if-ne v12, v3, :cond_3

    .line 164
    goto :goto_3

    .line 165
    :cond_2
    move-object/from16 v19, v4

    .line 167
    move-object/from16 v20, v5

    .line 169
    move-object v5, v3

    .line 170
    :goto_3
    if-eq v9, v7, :cond_3

    .line 172
    add-int/lit8 v9, v9, 0x1

    .line 174
    move-object v3, v5

    .line 175
    move-object/from16 v4, v19

    .line 177
    move-object/from16 v5, v20

    .line 179
    goto/16 :goto_0

    .line 181
    :cond_3
    iget-object v3, v0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 183
    invoke-virtual {v3}, Landroidx/compose/animation/core/t1;->f()Landroidx/collection/a2;

    .line 186
    move-result-object v3

    .line 187
    const/4 v4, 0x0

    .line 188
    invoke-virtual {v3, v4}, Landroidx/collection/q0;->e(I)Z

    .line 191
    move-result v3

    .line 192
    if-nez v3, :cond_4

    .line 194
    invoke-virtual {v2, v4, v4}, Landroidx/collection/y1;->a0(II)V

    .line 197
    :cond_4
    iget-object v3, v0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 199
    invoke-virtual {v3}, Landroidx/compose/animation/core/t1;->f()Landroidx/collection/a2;

    .line 202
    move-result-object v3

    .line 203
    iget-object v4, v0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 205
    invoke-virtual {v4}, Landroidx/compose/animation/core/t1;->e()I

    .line 208
    move-result v4

    .line 209
    invoke-virtual {v3, v4}, Landroidx/collection/q0;->e(I)Z

    .line 212
    move-result v3

    .line 213
    if-nez v3, :cond_5

    .line 215
    iget-object v3, v0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 217
    invoke-virtual {v3}, Landroidx/compose/animation/core/t1;->e()I

    .line 220
    move-result v3

    .line 221
    invoke-virtual {v2, v3}, Landroidx/collection/y1;->b0(I)Z

    .line 224
    :cond_5
    invoke-virtual {v2}, Landroidx/collection/y1;->x0()V

    .line 227
    move-object v3, v1

    .line 228
    new-instance v1, Landroidx/compose/animation/core/f5;

    .line 230
    iget-object v4, v0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 232
    invoke-virtual {v4}, Landroidx/compose/animation/core/t1;->e()I

    .line 235
    move-result v4

    .line 236
    iget-object v5, v0, Landroidx/compose/animation/core/s1;->a:Landroidx/compose/animation/core/s1$b;

    .line 238
    invoke-virtual {v5}, Landroidx/compose/animation/core/t1;->d()I

    .line 241
    move-result v5

    .line 242
    invoke-static {}, Landroidx/compose/animation/core/v0;->e()Landroidx/compose/animation/core/l0;

    .line 245
    move-result-object v6

    .line 246
    sget-object v7, Landroidx/compose/animation/core/a0;->b:Landroidx/compose/animation/core/a0$a;

    .line 248
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    invoke-static {}, Landroidx/compose/animation/core/a0;->c()I

    .line 254
    move-result v7

    .line 255
    const/4 v8, 0x0

    .line 256
    invoke-direct/range {v1 .. v8}, Landroidx/compose/animation/core/f5;-><init>(Landroidx/collection/m0;Landroidx/collection/q0;IILandroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 259
    return-object v1
.end method
