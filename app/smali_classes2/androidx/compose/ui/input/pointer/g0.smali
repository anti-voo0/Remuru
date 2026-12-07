.class final Landroidx/compose/ui/input/pointer/g0;
.super Ljava/lang/Object;
.source "PointerInputEventProcessor.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/input/pointer/g0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPointerInputEventProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInputEventProcessor.kt\nandroidx/compose/ui/input/pointer/PointerInputChangeEventProducer\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,290:1\n35#2,5:291\n*S KotlinDebug\n*F\n+ 1 PointerInputEventProcessor.kt\nandroidx/compose/ui/input/pointer/PointerInputChangeEventProducer\n*L\n192#1:291,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u0001:\u0001\u000cB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\u0003R\u001a\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/g0;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/input/pointer/h0;",
        "pointerInputEvent",
        "Landroidx/compose/ui/input/pointer/u0;",
        "positionCalculator",
        "Landroidx/compose/ui/input/pointer/h;",
        "b",
        "(Landroidx/compose/ui/input/pointer/h0;Landroidx/compose/ui/input/pointer/u0;)Landroidx/compose/ui/input/pointer/h;",
        "",
        "a",
        "Landroidx/collection/i1;",
        "Landroidx/compose/ui/input/pointer/g0$a;",
        "Landroidx/collection/i1;",
        "previousPointerInputData",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPointerInputEventProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInputEventProcessor.kt\nandroidx/compose/ui/input/pointer/PointerInputChangeEventProducer\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,290:1\n35#2,5:291\n*S KotlinDebug\n*F\n+ 1 PointerInputEventProcessor.kt\nandroidx/compose/ui/input/pointer/PointerInputChangeEventProducer\n*L\n192#1:291,5\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/collection/i1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/i1<",
            "Landroidx/compose/ui/input/pointer/g0$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/collection/i1;

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v0, v3, v1, v2}, Landroidx/collection/i1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/g0;->a:Landroidx/collection/i1;

    .line 14
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/g0;->a:Landroidx/collection/i1;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/i1;->b()V

    .line 6
    return-void
.end method

.method public final b(Landroidx/compose/ui/input/pointer/h0;Landroidx/compose/ui/input/pointer/u0;)Landroidx/compose/ui/input/pointer/h;
    .locals 38
    .param p1    # Landroidx/compose/ui/input/pointer/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/collection/i1;

    .line 5
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/input/pointer/h0;->b()Ljava/util/List;

    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 12
    move-result v2

    .line 13
    invoke-direct {v1, v2}, Landroidx/collection/i1;-><init>(I)V

    .line 16
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/input/pointer/h0;->b()Ljava/util/List;

    .line 19
    move-result-object v2

    .line 20
    move-object v3, v2

    .line 21
    check-cast v3, Ljava/util/Collection;

    .line 23
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 26
    move-result v3

    .line 27
    const/4 v4, 0x0

    .line 28
    move v5, v4

    .line 29
    :goto_0
    if-ge v5, v3, :cond_2

    .line 31
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v6

    .line 35
    check-cast v6, Landroidx/compose/ui/input/pointer/i0;

    .line 37
    iget-object v7, v0, Landroidx/compose/ui/input/pointer/g0;->a:Landroidx/collection/i1;

    .line 39
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->s()J

    .line 42
    move-result-wide v8

    .line 43
    invoke-virtual {v7, v8, v9}, Landroidx/collection/i1;->g(J)Ljava/lang/Object;

    .line 46
    move-result-object v7

    .line 47
    check-cast v7, Landroidx/compose/ui/input/pointer/g0$a;

    .line 49
    if-nez v7, :cond_0

    .line 51
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->B()J

    .line 54
    move-result-wide v7

    .line 55
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->v()J

    .line 58
    move-result-wide v9

    .line 59
    move/from16 v26, v4

    .line 61
    move-wide/from16 v22, v7

    .line 63
    move-wide/from16 v24, v9

    .line 65
    move-object/from16 v7, p2

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/g0$a;->c()J

    .line 71
    move-result-wide v8

    .line 72
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/g0$a;->a()Z

    .line 75
    move-result v10

    .line 76
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/g0$a;->b()J

    .line 79
    move-result-wide v11

    .line 80
    move-object/from16 v7, p2

    .line 82
    invoke-interface {v7, v11, v12}, Landroidx/compose/ui/input/pointer/u0;->o(J)J

    .line 85
    move-result-wide v11

    .line 86
    move-wide/from16 v22, v8

    .line 88
    move/from16 v26, v10

    .line 90
    move-wide/from16 v24, v11

    .line 92
    :goto_1
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->s()J

    .line 95
    move-result-wide v8

    .line 96
    new-instance v13, Landroidx/compose/ui/input/pointer/f0;

    .line 98
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->s()J

    .line 101
    move-result-wide v14

    .line 102
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->B()J

    .line 105
    move-result-wide v16

    .line 106
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->v()J

    .line 109
    move-result-wide v18

    .line 110
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->q()Z

    .line 113
    move-result v20

    .line 114
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->x()F

    .line 117
    move-result v21

    .line 118
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->A()I

    .line 121
    move-result v28

    .line 122
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->r()Ljava/util/List;

    .line 125
    move-result-object v29

    .line 126
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->z()J

    .line 129
    move-result-wide v30

    .line 130
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->y()F

    .line 133
    move-result v32

    .line 134
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->u()J

    .line 137
    move-result-wide v33

    .line 138
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->t()J

    .line 141
    move-result-wide v35

    .line 142
    const/16 v37, 0x0

    .line 144
    const/16 v27, 0x0

    .line 146
    invoke-direct/range {v13 .. v37}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZILjava/util/List;JFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 149
    invoke-virtual {v1, v8, v9, v13}, Landroidx/collection/i1;->m(JLjava/lang/Object;)V

    .line 152
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->q()Z

    .line 155
    move-result v8

    .line 156
    if-eqz v8, :cond_1

    .line 158
    iget-object v8, v0, Landroidx/compose/ui/input/pointer/g0;->a:Landroidx/collection/i1;

    .line 160
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->s()J

    .line 163
    move-result-wide v9

    .line 164
    new-instance v11, Landroidx/compose/ui/input/pointer/g0$a;

    .line 166
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->B()J

    .line 169
    move-result-wide v12

    .line 170
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->w()J

    .line 173
    move-result-wide v14

    .line 174
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->q()Z

    .line 177
    move-result v16

    .line 178
    const/16 v17, 0x0

    .line 180
    invoke-direct/range {v11 .. v17}, Landroidx/compose/ui/input/pointer/g0$a;-><init>(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 183
    invoke-virtual {v8, v9, v10, v11}, Landroidx/collection/i1;->m(JLjava/lang/Object;)V

    .line 186
    goto :goto_2

    .line 187
    :cond_1
    iget-object v8, v0, Landroidx/compose/ui/input/pointer/g0;->a:Landroidx/collection/i1;

    .line 189
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/i0;->s()J

    .line 192
    move-result-wide v9

    .line 193
    invoke-virtual {v8, v9, v10}, Landroidx/collection/i1;->p(J)V

    .line 196
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 198
    goto/16 :goto_0

    .line 200
    :cond_2
    new-instance v2, Landroidx/compose/ui/input/pointer/h;

    .line 202
    move-object/from16 v3, p1

    .line 204
    invoke-direct {v2, v1, v3}, Landroidx/compose/ui/input/pointer/h;-><init>(Landroidx/collection/i1;Landroidx/compose/ui/input/pointer/h0;)V

    .line 207
    return-object v2
.end method
