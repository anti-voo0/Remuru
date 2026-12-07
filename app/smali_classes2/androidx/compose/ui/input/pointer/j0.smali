.class public final Landroidx/compose/ui/input/pointer/j0;
.super Ljava/lang/Object;
.source "PointerInputEventProcessor.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\'\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010 \u00a8\u0006\""
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/j0;",
        "",
        "Landroidx/compose/ui/node/l0;",
        "root",
        "<init>",
        "(Landroidx/compose/ui/node/l0;)V",
        "Landroidx/compose/ui/input/pointer/h0;",
        "pointerEvent",
        "Landroidx/compose/ui/input/pointer/u0;",
        "positionCalculator",
        "",
        "isInBounds",
        "Landroidx/compose/ui/input/pointer/v0;",
        "c",
        "(Landroidx/compose/ui/input/pointer/h0;Landroidx/compose/ui/input/pointer/u0;Z)I",
        "",
        "e",
        "()V",
        "a",
        "Landroidx/compose/ui/node/l0;",
        "b",
        "()Landroidx/compose/ui/node/l0;",
        "Landroidx/compose/ui/input/pointer/f;",
        "Landroidx/compose/ui/input/pointer/f;",
        "hitPathTracker",
        "Landroidx/compose/ui/input/pointer/g0;",
        "Landroidx/compose/ui/input/pointer/g0;",
        "pointerInputChangeEventProducer",
        "Landroidx/compose/ui/node/w;",
        "d",
        "Landroidx/compose/ui/node/w;",
        "hitResult",
        "Z",
        "isProcessing",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final f:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/node/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/input/pointer/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/input/pointer/g0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/node/w;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/node/l0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/j0;->a:Landroidx/compose/ui/node/l0;

    .line 6
    new-instance v0, Landroidx/compose/ui/input/pointer/f;

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->X()Landroidx/compose/ui/layout/j0;

    .line 11
    move-result-object p1

    .line 12
    invoke-direct {v0, p1}, Landroidx/compose/ui/input/pointer/f;-><init>(Landroidx/compose/ui/layout/j0;)V

    .line 15
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/j0;->b:Landroidx/compose/ui/input/pointer/f;

    .line 17
    new-instance p1, Landroidx/compose/ui/input/pointer/g0;

    .line 19
    invoke-direct {p1}, Landroidx/compose/ui/input/pointer/g0;-><init>()V

    .line 22
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/j0;->c:Landroidx/compose/ui/input/pointer/g0;

    .line 24
    new-instance p1, Landroidx/compose/ui/node/w;

    .line 26
    invoke-direct {p1}, Landroidx/compose/ui/node/w;-><init>()V

    .line 29
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/j0;->d:Landroidx/compose/ui/node/w;

    .line 31
    return-void
.end method

.method public static synthetic d(Landroidx/compose/ui/input/pointer/j0;Landroidx/compose/ui/input/pointer/h0;Landroidx/compose/ui/input/pointer/u0;ZILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p3, 0x1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/input/pointer/j0;->c(Landroidx/compose/ui/input/pointer/h0;Landroidx/compose/ui/input/pointer/u0;Z)I

    .line 9
    move-result p0

    .line 10
    return p0
.end method


# virtual methods
.method public final a()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/j0;->b:Landroidx/compose/ui/input/pointer/f;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f;->d()V

    .line 6
    return-void
.end method

.method public final b()Landroidx/compose/ui/node/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/j0;->a:Landroidx/compose/ui/node/l0;

    .line 3
    return-object v0
.end method

.method public final c(Landroidx/compose/ui/input/pointer/h0;Landroidx/compose/ui/input/pointer/u0;Z)I
    .locals 16
    .param p1    # Landroidx/compose/ui/input/pointer/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-boolean v0, v1, Landroidx/compose/ui/input/pointer/j0;->e:Z

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {v2, v2, v2}, Landroidx/compose/ui/input/pointer/k0;->a(ZZZ)I

    .line 11
    move-result v0

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    :try_start_0
    iput-boolean v0, v1, Landroidx/compose/ui/input/pointer/j0;->e:Z

    .line 16
    iget-object v3, v1, Landroidx/compose/ui/input/pointer/j0;->c:Landroidx/compose/ui/input/pointer/g0;

    .line 18
    move-object/from16 v4, p1

    .line 20
    move-object/from16 v5, p2

    .line 22
    invoke-virtual {v3, v4, v5}, Landroidx/compose/ui/input/pointer/g0;->b(Landroidx/compose/ui/input/pointer/h0;Landroidx/compose/ui/input/pointer/u0;)Landroidx/compose/ui/input/pointer/h;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/h;->b()Landroidx/collection/i1;

    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, Landroidx/collection/i1;->v()I

    .line 33
    move-result v4

    .line 34
    move v5, v2

    .line 35
    :goto_0
    if-ge v5, v4, :cond_3

    .line 37
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/h;->b()Landroidx/collection/i1;

    .line 40
    move-result-object v6

    .line 41
    invoke-virtual {v6, v5}, Landroidx/collection/i1;->w(I)Ljava/lang/Object;

    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Landroidx/compose/ui/input/pointer/f0;

    .line 47
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 50
    move-result v7

    .line 51
    if-nez v7, :cond_2

    .line 53
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->C()Z

    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_1

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    goto/16 :goto_8

    .line 66
    :cond_2
    :goto_1
    move v4, v2

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    move v4, v0

    .line 69
    :goto_2
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/h;->b()Landroidx/collection/i1;

    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5}, Landroidx/collection/i1;->v()I

    .line 76
    move-result v5

    .line 77
    move v6, v2

    .line 78
    :goto_3
    if-ge v6, v5, :cond_6

    .line 80
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/h;->b()Landroidx/collection/i1;

    .line 83
    move-result-object v7

    .line 84
    invoke-virtual {v7, v6}, Landroidx/collection/i1;->w(I)Ljava/lang/Object;

    .line 87
    move-result-object v7

    .line 88
    check-cast v7, Landroidx/compose/ui/input/pointer/f0;

    .line 90
    if-nez v4, :cond_4

    .line 92
    invoke-static {v7}, Landroidx/compose/ui/input/pointer/t;->c(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 95
    move-result v8

    .line 96
    if-eqz v8, :cond_5

    .line 98
    :cond_4
    iget-object v8, v1, Landroidx/compose/ui/input/pointer/j0;->a:Landroidx/compose/ui/node/l0;

    .line 100
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 103
    move-result-wide v9

    .line 104
    iget-object v11, v1, Landroidx/compose/ui/input/pointer/j0;->d:Landroidx/compose/ui/node/w;

    .line 106
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 109
    move-result v12

    .line 110
    const/16 v14, 0x8

    .line 112
    const/4 v15, 0x0

    .line 113
    const/4 v13, 0x0

    .line 114
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/node/l0;->V0(Landroidx/compose/ui/node/l0;JLandroidx/compose/ui/node/w;IZILjava/lang/Object;)V

    .line 117
    iget-object v8, v1, Landroidx/compose/ui/input/pointer/j0;->d:Landroidx/compose/ui/node/w;

    .line 119
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 122
    move-result v8

    .line 123
    if-nez v8, :cond_5

    .line 125
    iget-object v8, v1, Landroidx/compose/ui/input/pointer/j0;->b:Landroidx/compose/ui/input/pointer/f;

    .line 127
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 130
    move-result-wide v9

    .line 131
    iget-object v11, v1, Landroidx/compose/ui/input/pointer/j0;->d:Landroidx/compose/ui/node/w;

    .line 133
    invoke-static {v7}, Landroidx/compose/ui/input/pointer/t;->c(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 136
    move-result v7

    .line 137
    invoke-virtual {v8, v9, v10, v11, v7}, Landroidx/compose/ui/input/pointer/f;->b(JLjava/util/List;Z)V

    .line 140
    iget-object v7, v1, Landroidx/compose/ui/input/pointer/j0;->d:Landroidx/compose/ui/node/w;

    .line 142
    invoke-virtual {v7}, Landroidx/compose/ui/node/w;->clear()V

    .line 145
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 147
    goto :goto_3

    .line 148
    :cond_6
    iget-object v4, v1, Landroidx/compose/ui/input/pointer/j0;->b:Landroidx/compose/ui/input/pointer/f;

    .line 150
    move/from16 v5, p3

    .line 152
    invoke-virtual {v4, v3, v5}, Landroidx/compose/ui/input/pointer/f;->e(Landroidx/compose/ui/input/pointer/h;Z)Z

    .line 155
    move-result v4

    .line 156
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/h;->e()Z

    .line 159
    move-result v5

    .line 160
    if-eqz v5, :cond_8

    .line 162
    :cond_7
    move v5, v2

    .line 163
    goto :goto_5

    .line 164
    :cond_8
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/h;->b()Landroidx/collection/i1;

    .line 167
    move-result-object v5

    .line 168
    invoke-virtual {v5}, Landroidx/collection/i1;->v()I

    .line 171
    move-result v5

    .line 172
    move v6, v2

    .line 173
    :goto_4
    if-ge v6, v5, :cond_7

    .line 175
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/h;->b()Landroidx/collection/i1;

    .line 178
    move-result-object v7

    .line 179
    invoke-virtual {v7, v6}, Landroidx/collection/i1;->w(I)Ljava/lang/Object;

    .line 182
    move-result-object v7

    .line 183
    check-cast v7, Landroidx/compose/ui/input/pointer/f0;

    .line 185
    invoke-static {v7}, Landroidx/compose/ui/input/pointer/t;->q(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 188
    move-result v8

    .line 189
    if-eqz v8, :cond_9

    .line 191
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 194
    move-result v7

    .line 195
    if-eqz v7, :cond_9

    .line 197
    move v5, v0

    .line 198
    goto :goto_5

    .line 199
    :cond_9
    add-int/lit8 v6, v6, 0x1

    .line 201
    goto :goto_4

    .line 202
    :goto_5
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/h;->b()Landroidx/collection/i1;

    .line 205
    move-result-object v6

    .line 206
    invoke-virtual {v6}, Landroidx/collection/i1;->v()I

    .line 209
    move-result v6

    .line 210
    move v7, v2

    .line 211
    :goto_6
    if-ge v7, v6, :cond_b

    .line 213
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/h;->b()Landroidx/collection/i1;

    .line 216
    move-result-object v8

    .line 217
    invoke-virtual {v8, v7}, Landroidx/collection/i1;->w(I)Ljava/lang/Object;

    .line 220
    move-result-object v8

    .line 221
    check-cast v8, Landroidx/compose/ui/input/pointer/f0;

    .line 223
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 226
    move-result v8

    .line 227
    if-eqz v8, :cond_a

    .line 229
    goto :goto_7

    .line 230
    :cond_a
    add-int/lit8 v7, v7, 0x1

    .line 232
    goto :goto_6

    .line 233
    :cond_b
    move v0, v2

    .line 234
    :goto_7
    invoke-static {v4, v5, v0}, Landroidx/compose/ui/input/pointer/k0;->a(ZZZ)I

    .line 237
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 238
    iput-boolean v2, v1, Landroidx/compose/ui/input/pointer/j0;->e:Z

    .line 240
    return v0

    .line 241
    :goto_8
    iput-boolean v2, v1, Landroidx/compose/ui/input/pointer/j0;->e:Z

    .line 243
    throw v0
.end method

.method public final e()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/j0;->e:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/j0;->c:Landroidx/compose/ui/input/pointer/g0;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/g0;->a()V

    .line 10
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/j0;->b:Landroidx/compose/ui/input/pointer/f;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f;->h()V

    .line 15
    :cond_0
    return-void
.end method
