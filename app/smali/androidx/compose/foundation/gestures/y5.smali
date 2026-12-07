.class public final Landroidx/compose/foundation/gestures/y5;
.super Ljava/lang/Object;
.source "Transformable.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransformable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,539:1\n326#2:540\n1#3:541\n150#4:542\n150#4:556\n270#5,2:543\n35#5,5:545\n272#5:550\n35#5,5:551\n270#5,2:557\n35#5,5:559\n272#5:564\n35#5,5:565\n35#5,3:570\n35#5,5:573\n39#5:578\n35#5,5:579\n103#5:584\n35#5,5:585\n104#5:590\n35#5,5:591\n103#5:596\n35#5,5:597\n104#5:602\n103#5:603\n35#5,5:604\n104#5:609\n*S KotlinDebug\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt\n*L\n279#1:540\n383#1:542\n412#1:556\n384#1:543,2\n384#1:545,5\n384#1:550\n396#1:551,5\n413#1:557,2\n413#1:559,5\n413#1:564\n422#1:565,5\n437#1:570,3\n439#1:573,5\n437#1:578\n446#1:579,5\n466#1:584\n466#1:585,5\n466#1:590\n512#1:591,5\n523#1:596\n523#1:597,5\n523#1:602\n524#1:603\n524#1:604,5\n524#1:609\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\t\u001a-\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001aA\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u00082\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a*\u0010\u0014\u001a\u00020\u0013*\u00020\r2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a%\u0010\u0019\u001a\u0004\u0018\u00010\t*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u001d\u0010\u001b\u001a\u0004\u0018\u00010\t*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a>\u0010!\u001a\u00020\u0013*\u00020\u00162\u0006\u0010 \u001a\u00020\u00032\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u0008H\u0082@\u00a2\u0006\u0004\u0008!\u0010\"\"\u0014\u0010%\u001a\u00020\u001d8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008#\u0010$\u00a8\u0006&"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/gestures/b6;",
        "state",
        "",
        "lockRotationOnZoomPan",
        "enabled",
        "m",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;ZZ)Landroidx/compose/ui/g0;",
        "Lkotlin/Function1;",
        "Lo0/g;",
        "canPan",
        "l",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;Lkotlin/jvm/functions/Function1;ZZ)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/input/pointer/n0;",
        "Lkotlinx/coroutines/channels/p;",
        "Landroidx/compose/foundation/gestures/r5;",
        "channel",
        "Landroidx/compose/foundation/gestures/y3;",
        "scrollConfig",
        "",
        "j",
        "(Landroidx/compose/ui/input/pointer/n0;Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/gestures/y3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/input/pointer/c;",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointer",
        "g",
        "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/foundation/gestures/y3;)Lo0/g;",
        "h",
        "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Lo0/g;",
        "",
        "i",
        "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Ljava/lang/Float;",
        "panZoomLock",
        "k",
        "(Landroidx/compose/ui/input/pointer/c;ZLkotlinx/coroutines/channels/p;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "a",
        "F",
        "SCROLL_FACTOR",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTransformable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,539:1\n326#2:540\n1#3:541\n150#4:542\n150#4:556\n270#5,2:543\n35#5,5:545\n272#5:550\n35#5,5:551\n270#5,2:557\n35#5,5:559\n272#5:564\n35#5,5:565\n35#5,3:570\n35#5,5:573\n39#5:578\n35#5,5:579\n103#5:584\n35#5,5:585\n104#5:590\n35#5,5:591\n103#5:596\n35#5,5:597\n104#5:602\n103#5:603\n35#5,5:604\n104#5:609\n*S KotlinDebug\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt\n*L\n279#1:540\n383#1:542\n412#1:556\n384#1:543,2\n384#1:545,5\n384#1:550\n396#1:551,5\n413#1:557,2\n413#1:559,5\n413#1:564\n422#1:565,5\n437#1:570,3\n439#1:573,5\n437#1:578\n446#1:579,5\n466#1:584\n466#1:585,5\n466#1:590\n512#1:591,5\n523#1:596\n523#1:597,5\n523#1:602\n524#1:603\n524#1:604,5\n524#1:609\n*E\n"
    }
.end annotation


# static fields
.field public static final a:F = 545.0f


# direct methods
.method public static synthetic a(Lo0/g;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static final synthetic b(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/foundation/gestures/y3;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/y5;->g(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/foundation/gestures/y3;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/y5;->h(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Ljava/lang/Float;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/y5;->i(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Ljava/lang/Float;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/input/pointer/n0;Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/gestures/y3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/y5;->j(Landroidx/compose/ui/input/pointer/n0;Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/gestures/y3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/ui/input/pointer/c;ZLkotlinx/coroutines/channels/p;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/y5;->k(Landroidx/compose/ui/input/pointer/c;ZLkotlinx/coroutines/channels/p;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/foundation/gestures/y3;)Lo0/g;
    .locals 12

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->h()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Landroidx/compose/ui/input/pointer/x;->i(I)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_8

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 14
    move-result v0

    .line 15
    sget-object v1, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->l()I

    .line 23
    move-result v1

    .line 24
    if-ne v0, v1, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 30
    move-result v0

    .line 31
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->f()I

    .line 34
    move-result v1

    .line 35
    if-ne v0, v1, :cond_1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 41
    move-result v0

    .line 42
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->e()I

    .line 45
    move-result v1

    .line 46
    if-ne v0, v1, :cond_2

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 52
    move-result v0

    .line 53
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->d()I

    .line 56
    move-result v1

    .line 57
    if-ne v0, v1, :cond_8

    .line 59
    :goto_0
    invoke-interface {p0}, Landroidx/compose/ui/input/pointer/c;->b()J

    .line 62
    move-result-wide v0

    .line 63
    invoke-interface {p2, p0, p1, v0, v1}, Landroidx/compose/foundation/gestures/y3;->c(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/input/pointer/s;J)J

    .line 66
    move-result-wide v0

    .line 67
    sget-boolean p0, Landroidx/compose/foundation/k2;->k:Z

    .line 69
    const/4 p2, 0x0

    .line 70
    if-eqz p0, :cond_5

    .line 72
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 75
    move-result-object p0

    .line 76
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Landroidx/compose/ui/input/pointer/f0;

    .line 82
    if-eqz p0, :cond_4

    .line 84
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->w()J

    .line 87
    move-result-wide v2

    .line 88
    const-wide v4, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 93
    xor-long/2addr v2, v4

    .line 94
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 97
    move-result-object p0

    .line 98
    sget-object v4, Lo0/g;->b:Lo0/g$a;

    .line 100
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    invoke-static {}, Lo0/g;->c()J

    .line 106
    move-result-wide v4

    .line 107
    invoke-static {v4, v5}, Lo0/g;->d(J)Lo0/g;

    .line 110
    move-result-object v4

    .line 111
    move-object v5, p0

    .line 112
    check-cast v5, Ljava/util/Collection;

    .line 114
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 117
    move-result v5

    .line 118
    move v6, p2

    .line 119
    :goto_1
    if-ge v6, v5, :cond_3

    .line 121
    invoke-interface {p0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 124
    move-result-object v7

    .line 125
    check-cast v7, Landroidx/compose/ui/input/pointer/e;

    .line 127
    invoke-virtual {v4}, Lo0/g;->B()J

    .line 130
    move-result-wide v8

    .line 131
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/e;->b()J

    .line 134
    move-result-wide v10

    .line 135
    invoke-static {v8, v9, v10, v11}, Lo0/g;->v(JJ)J

    .line 138
    move-result-wide v7

    .line 139
    invoke-static {v7, v8}, Lo0/g;->d(J)Lo0/g;

    .line 142
    move-result-object v4

    .line 143
    add-int/lit8 v6, v6, 0x1

    .line 145
    goto :goto_1

    .line 146
    :cond_3
    invoke-virtual {v4}, Lo0/g;->B()J

    .line 149
    move-result-wide v4

    .line 150
    invoke-static {v2, v3, v4, v5}, Lo0/g;->w(JJ)J

    .line 153
    move-result-wide v2

    .line 154
    goto :goto_2

    .line 155
    :cond_4
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 157
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    invoke-static {}, Lo0/g;->c()J

    .line 163
    move-result-wide v2

    .line 164
    goto :goto_2

    .line 165
    :cond_5
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 167
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    invoke-static {}, Lo0/g;->c()J

    .line 173
    move-result-wide v2

    .line 174
    :goto_2
    invoke-static {v0, v1, v2, v3}, Lo0/g;->w(JJ)J

    .line 177
    move-result-wide v0

    .line 178
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 180
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    invoke-static {}, Lo0/g;->c()J

    .line 186
    move-result-wide v2

    .line 187
    invoke-static {v0, v1, v2, v3}, Lo0/g;->l(JJ)Z

    .line 190
    move-result p0

    .line 191
    if-eqz p0, :cond_6

    .line 193
    goto :goto_4

    .line 194
    :cond_6
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 197
    move-result-object p0

    .line 198
    move-object p1, p0

    .line 199
    check-cast p1, Ljava/util/Collection;

    .line 201
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 204
    move-result p1

    .line 205
    :goto_3
    if-ge p2, p1, :cond_7

    .line 207
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 210
    move-result-object v2

    .line 211
    check-cast v2, Landroidx/compose/ui/input/pointer/f0;

    .line 213
    invoke-virtual {v2}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 216
    add-int/lit8 p2, p2, 0x1

    .line 218
    goto :goto_3

    .line 219
    :cond_7
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 222
    move-result-object p0

    .line 223
    return-object p0

    .line 224
    :cond_8
    :goto_4
    const/4 p0, 0x0

    .line 225
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Lo0/g;
    .locals 12

    .prologue
    .line 1
    sget-boolean p0, Landroidx/compose/foundation/k2;->k:Z

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_6

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 9
    move-result p0

    .line 10
    sget-object v1, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->f()I

    .line 18
    move-result v2

    .line 19
    if-ne p0, v2, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 25
    move-result p0

    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->e()I

    .line 32
    move-result v2

    .line 33
    if-ne p0, v2, :cond_1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 39
    move-result p0

    .line 40
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->d()I

    .line 46
    move-result v1

    .line 47
    if-ne p0, v1, :cond_6

    .line 49
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 52
    move-result-object p0

    .line 53
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Landroidx/compose/ui/input/pointer/f0;

    .line 59
    const/4 v1, 0x0

    .line 60
    if-eqz p0, :cond_3

    .line 62
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->w()J

    .line 65
    move-result-wide v2

    .line 66
    const-wide v4, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 71
    xor-long/2addr v2, v4

    .line 72
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 75
    move-result-object p0

    .line 76
    sget-object v4, Lo0/g;->b:Lo0/g$a;

    .line 78
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-static {}, Lo0/g;->c()J

    .line 84
    move-result-wide v4

    .line 85
    invoke-static {v4, v5}, Lo0/g;->d(J)Lo0/g;

    .line 88
    move-result-object v4

    .line 89
    move-object v5, p0

    .line 90
    check-cast v5, Ljava/util/Collection;

    .line 92
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 95
    move-result v5

    .line 96
    move v6, v1

    .line 97
    :goto_1
    if-ge v6, v5, :cond_2

    .line 99
    invoke-interface {p0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    move-result-object v7

    .line 103
    check-cast v7, Landroidx/compose/ui/input/pointer/e;

    .line 105
    invoke-virtual {v4}, Lo0/g;->B()J

    .line 108
    move-result-wide v8

    .line 109
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/e;->b()J

    .line 112
    move-result-wide v10

    .line 113
    invoke-static {v8, v9, v10, v11}, Lo0/g;->v(JJ)J

    .line 116
    move-result-wide v7

    .line 117
    invoke-static {v7, v8}, Lo0/g;->d(J)Lo0/g;

    .line 120
    move-result-object v4

    .line 121
    add-int/lit8 v6, v6, 0x1

    .line 123
    goto :goto_1

    .line 124
    :cond_2
    invoke-virtual {v4}, Lo0/g;->B()J

    .line 127
    move-result-wide v4

    .line 128
    invoke-static {v2, v3, v4, v5}, Lo0/g;->w(JJ)J

    .line 131
    move-result-wide v2

    .line 132
    goto :goto_2

    .line 133
    :cond_3
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 135
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    invoke-static {}, Lo0/g;->c()J

    .line 141
    move-result-wide v2

    .line 142
    :goto_2
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 144
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    invoke-static {}, Lo0/g;->c()J

    .line 150
    move-result-wide v4

    .line 151
    invoke-static {v2, v3, v4, v5}, Lo0/g;->l(JJ)Z

    .line 154
    move-result p0

    .line 155
    if-eqz p0, :cond_4

    .line 157
    return-object v0

    .line 158
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 161
    move-result-object p0

    .line 162
    move-object p1, p0

    .line 163
    check-cast p1, Ljava/util/Collection;

    .line 165
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 168
    move-result p1

    .line 169
    :goto_3
    if-ge v1, p1, :cond_5

    .line 171
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Landroidx/compose/ui/input/pointer/f0;

    .line 177
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 180
    add-int/lit8 v1, v1, 0x1

    .line 182
    goto :goto_3

    .line 183
    :cond_5
    invoke-static {v2, v3}, Lo0/g;->d(J)Lo0/g;

    .line 186
    move-result-object p0

    .line 187
    return-object p0

    .line 188
    :cond_6
    return-object v0
.end method

.method private static final i(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Ljava/lang/Float;
    .locals 10

    .prologue
    .line 1
    sget-boolean p0, Landroidx/compose/foundation/k2;->k:Z

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_6

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 9
    move-result p0

    .line 10
    sget-object v1, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->k()I

    .line 18
    move-result v2

    .line 19
    if-ne p0, v2, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 25
    move-result p0

    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->i()I

    .line 32
    move-result v2

    .line 33
    if-ne p0, v2, :cond_1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 39
    move-result p0

    .line 40
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->j()I

    .line 46
    move-result v1

    .line 47
    if-ne p0, v1, :cond_6

    .line 49
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 52
    move-result-object p0

    .line 53
    move-object v1, p0

    .line 54
    check-cast v1, Ljava/util/Collection;

    .line 56
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 59
    move-result v1

    .line 60
    const/high16 v2, 0x3f800000    # 1.0f

    .line 62
    const/4 v3, 0x0

    .line 63
    move v5, v2

    .line 64
    move v4, v3

    .line 65
    :goto_1
    if-ge v4, v1, :cond_3

    .line 67
    invoke-interface {p0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    move-result-object v6

    .line 71
    check-cast v6, Landroidx/compose/ui/input/pointer/f0;

    .line 73
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->E()F

    .line 76
    move-result v7

    .line 77
    mul-float/2addr v7, v5

    .line 78
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 81
    move-result-object v5

    .line 82
    move-object v6, v5

    .line 83
    check-cast v6, Ljava/util/Collection;

    .line 85
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 88
    move-result v6

    .line 89
    move v8, v3

    .line 90
    :goto_2
    if-ge v8, v6, :cond_2

    .line 92
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    move-result-object v9

    .line 96
    check-cast v9, Landroidx/compose/ui/input/pointer/e;

    .line 98
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/e;->d()F

    .line 101
    move-result v9

    .line 102
    mul-float/2addr v7, v9

    .line 103
    add-int/lit8 v8, v8, 0x1

    .line 105
    goto :goto_2

    .line 106
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 108
    move v5, v7

    .line 109
    goto :goto_1

    .line 110
    :cond_3
    cmpg-float p0, v5, v2

    .line 112
    if-nez p0, :cond_4

    .line 114
    return-object v0

    .line 115
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 118
    move-result-object p0

    .line 119
    move-object p1, p0

    .line 120
    check-cast p1, Ljava/util/Collection;

    .line 122
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 125
    move-result p1

    .line 126
    :goto_3
    if-ge v3, p1, :cond_5

    .line 128
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Landroidx/compose/ui/input/pointer/f0;

    .line 134
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 137
    add-int/lit8 v3, v3, 0x1

    .line 139
    goto :goto_3

    .line 140
    :cond_5
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 143
    move-result-object p0

    .line 144
    return-object p0

    .line 145
    :cond_6
    return-object v0
.end method

.method private static final j(Landroidx/compose/ui/input/pointer/n0;Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/gestures/y3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/gestures/r5;",
            ">;",
            "Landroidx/compose/foundation/gestures/y3;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p3}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/compose/foundation/gestures/y5$a;

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, v0, p2, p1, v2}, Landroidx/compose/foundation/gestures/y5$a;-><init>(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/foundation/gestures/y3;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V

    .line 11
    invoke-interface {p0, v1, p3}, Landroidx/compose/ui/input/pointer/n0;->T6(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 17
    if-ne p0, p1, :cond_0

    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final k(Landroidx/compose/ui/input/pointer/c;ZLkotlinx/coroutines/channels/p;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 30
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Z",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/gestures/r5;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    instance-of v1, v0, Landroidx/compose/foundation/gestures/y5$b;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Landroidx/compose/foundation/gestures/y5$b;

    .line 10
    iget v2, v1, Landroidx/compose/foundation/gestures/y5$b;->n:I

    .line 12
    const/high16 v3, -0x80000000

    .line 14
    and-int v4, v2, v3

    .line 16
    if-eqz v4, :cond_0

    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Landroidx/compose/foundation/gestures/y5$b;->n:I

    .line 21
    :goto_0
    move-object v5, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Landroidx/compose/foundation/gestures/y5$b;

    .line 25
    invoke-direct {v1, v0}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v5, Landroidx/compose/foundation/gestures/y5$b;->m:Ljava/lang/Object;

    .line 31
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 33
    iget v2, v5, Landroidx/compose/foundation/gestures/y5$b;->n:I

    .line 35
    const/4 v8, 0x1

    .line 36
    const/4 v10, 0x3

    .line 37
    const/4 v11, 0x2

    .line 38
    if-eqz v2, :cond_4

    .line 40
    if-eq v2, v8, :cond_3

    .line 42
    if-eq v2, v11, :cond_2

    .line 44
    if-ne v2, v10, :cond_1

    .line 46
    iget v2, v5, Landroidx/compose/foundation/gestures/y5$b;->l:I

    .line 48
    iget v3, v5, Landroidx/compose/foundation/gestures/y5$b;->k:I

    .line 50
    iget v4, v5, Landroidx/compose/foundation/gestures/y5$b;->h:F

    .line 52
    iget v6, v5, Landroidx/compose/foundation/gestures/y5$b;->j:I

    .line 54
    iget-wide v14, v5, Landroidx/compose/foundation/gestures/y5$b;->i:J

    .line 56
    iget v7, v5, Landroidx/compose/foundation/gestures/y5$b;->g:F

    .line 58
    iget v10, v5, Landroidx/compose/foundation/gestures/y5$b;->f:F

    .line 60
    iget-boolean v11, v5, Landroidx/compose/foundation/gestures/y5$b;->e:Z

    .line 62
    iget-object v8, v5, Landroidx/compose/foundation/gestures/y5$b;->d:Ljava/lang/Object;

    .line 64
    check-cast v8, Landroidx/compose/ui/input/pointer/s;

    .line 66
    iget-object v13, v5, Landroidx/compose/foundation/gestures/y5$b;->c:Ljava/lang/Object;

    .line 68
    check-cast v13, Lkotlin/jvm/functions/Function1;

    .line 70
    iget-object v9, v5, Landroidx/compose/foundation/gestures/y5$b;->b:Ljava/lang/Object;

    .line 72
    check-cast v9, Lkotlinx/coroutines/channels/p;

    .line 74
    iget-object v12, v5, Landroidx/compose/foundation/gestures/y5$b;->a:Ljava/lang/Object;

    .line 76
    check-cast v12, Landroidx/compose/ui/input/pointer/c;

    .line 78
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 81
    move-object/from16 v16, v12

    .line 83
    const/high16 v19, 0x3f800000    # 1.0f

    .line 85
    const/16 v20, 0x0

    .line 87
    move v12, v11

    .line 88
    move-object v11, v9

    .line 89
    move v9, v7

    .line 90
    move-object v7, v5

    .line 91
    move v5, v4

    .line 92
    move-object v4, v0

    .line 93
    const/4 v0, 0x3

    .line 94
    goto/16 :goto_11

    .line 96
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 98
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 100
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 103
    throw v0

    .line 104
    :cond_2
    iget v2, v5, Landroidx/compose/foundation/gestures/y5$b;->k:I

    .line 106
    iget v3, v5, Landroidx/compose/foundation/gestures/y5$b;->h:F

    .line 108
    iget v4, v5, Landroidx/compose/foundation/gestures/y5$b;->j:I

    .line 110
    iget-wide v6, v5, Landroidx/compose/foundation/gestures/y5$b;->i:J

    .line 112
    iget v8, v5, Landroidx/compose/foundation/gestures/y5$b;->g:F

    .line 114
    iget v9, v5, Landroidx/compose/foundation/gestures/y5$b;->f:F

    .line 116
    iget-boolean v10, v5, Landroidx/compose/foundation/gestures/y5$b;->e:Z

    .line 118
    iget-object v11, v5, Landroidx/compose/foundation/gestures/y5$b;->c:Ljava/lang/Object;

    .line 120
    check-cast v11, Lkotlin/jvm/functions/Function1;

    .line 122
    iget-object v12, v5, Landroidx/compose/foundation/gestures/y5$b;->b:Ljava/lang/Object;

    .line 124
    check-cast v12, Lkotlinx/coroutines/channels/p;

    .line 126
    iget-object v13, v5, Landroidx/compose/foundation/gestures/y5$b;->a:Ljava/lang/Object;

    .line 128
    check-cast v13, Landroidx/compose/ui/input/pointer/c;

    .line 130
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 133
    move v14, v10

    .line 134
    move v10, v9

    .line 135
    move-object v9, v12

    .line 136
    move-object v12, v13

    .line 137
    move-object v13, v11

    .line 138
    move v11, v14

    .line 139
    const/4 v14, 0x2

    .line 140
    goto/16 :goto_3

    .line 142
    :cond_3
    iget v2, v5, Landroidx/compose/foundation/gestures/y5$b;->k:I

    .line 144
    iget v3, v5, Landroidx/compose/foundation/gestures/y5$b;->h:F

    .line 146
    iget v4, v5, Landroidx/compose/foundation/gestures/y5$b;->j:I

    .line 148
    iget-wide v6, v5, Landroidx/compose/foundation/gestures/y5$b;->i:J

    .line 150
    iget v8, v5, Landroidx/compose/foundation/gestures/y5$b;->g:F

    .line 152
    iget v9, v5, Landroidx/compose/foundation/gestures/y5$b;->f:F

    .line 154
    iget-boolean v10, v5, Landroidx/compose/foundation/gestures/y5$b;->e:Z

    .line 156
    iget-object v11, v5, Landroidx/compose/foundation/gestures/y5$b;->c:Ljava/lang/Object;

    .line 158
    check-cast v11, Lkotlin/jvm/functions/Function1;

    .line 160
    iget-object v12, v5, Landroidx/compose/foundation/gestures/y5$b;->b:Ljava/lang/Object;

    .line 162
    check-cast v12, Lkotlinx/coroutines/channels/p;

    .line 164
    iget-object v13, v5, Landroidx/compose/foundation/gestures/y5$b;->a:Ljava/lang/Object;

    .line 166
    check-cast v13, Landroidx/compose/ui/input/pointer/c;

    .line 168
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 171
    move-object/from16 v29, v12

    .line 173
    move v12, v10

    .line 174
    move-object/from16 v10, v29

    .line 176
    goto :goto_2

    .line 177
    :cond_4
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 180
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 182
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    invoke-static {}, Lo0/g;->c()J

    .line 188
    move-result-wide v8

    .line 189
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/c;->c()Landroidx/compose/ui/platform/l5;

    .line 192
    move-result-object v0

    .line 193
    invoke-interface {v0}, Landroidx/compose/ui/platform/l5;->g()F

    .line 196
    move-result v0

    .line 197
    move-object/from16 v2, p0

    .line 199
    iput-object v2, v5, Landroidx/compose/foundation/gestures/y5$b;->a:Ljava/lang/Object;

    .line 201
    move-object/from16 v10, p2

    .line 203
    iput-object v10, v5, Landroidx/compose/foundation/gestures/y5$b;->b:Ljava/lang/Object;

    .line 205
    move-object/from16 v11, p3

    .line 207
    iput-object v11, v5, Landroidx/compose/foundation/gestures/y5$b;->c:Ljava/lang/Object;

    .line 209
    move/from16 v12, p1

    .line 211
    iput-boolean v12, v5, Landroidx/compose/foundation/gestures/y5$b;->e:Z

    .line 213
    const/4 v3, 0x0

    .line 214
    iput v3, v5, Landroidx/compose/foundation/gestures/y5$b;->f:F

    .line 216
    const/high16 v3, 0x3f800000    # 1.0f

    .line 218
    iput v3, v5, Landroidx/compose/foundation/gestures/y5$b;->g:F

    .line 220
    iput-wide v8, v5, Landroidx/compose/foundation/gestures/y5$b;->i:J

    .line 222
    const/4 v3, 0x0

    .line 223
    iput v3, v5, Landroidx/compose/foundation/gestures/y5$b;->j:I

    .line 225
    iput v0, v5, Landroidx/compose/foundation/gestures/y5$b;->h:F

    .line 227
    iput v3, v5, Landroidx/compose/foundation/gestures/y5$b;->k:I

    .line 229
    const/4 v3, 0x1

    .line 230
    iput v3, v5, Landroidx/compose/foundation/gestures/y5$b;->n:I

    .line 232
    const/4 v6, 0x2

    .line 233
    const/4 v7, 0x0

    .line 234
    const/4 v3, 0x0

    .line 235
    const/4 v4, 0x0

    .line 236
    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/gestures/j5;->f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 239
    move-result-object v3

    .line 240
    if-ne v3, v1, :cond_5

    .line 242
    goto/16 :goto_10

    .line 244
    :cond_5
    move v3, v0

    .line 245
    move-wide v6, v8

    .line 246
    const/4 v2, 0x0

    .line 247
    const/4 v4, 0x0

    .line 248
    const/high16 v8, 0x3f800000    # 1.0f

    .line 250
    const/4 v9, 0x0

    .line 251
    move-object/from16 v13, p0

    .line 253
    :goto_2
    iput-object v13, v5, Landroidx/compose/foundation/gestures/y5$b;->a:Ljava/lang/Object;

    .line 255
    iput-object v10, v5, Landroidx/compose/foundation/gestures/y5$b;->b:Ljava/lang/Object;

    .line 257
    iput-object v11, v5, Landroidx/compose/foundation/gestures/y5$b;->c:Ljava/lang/Object;

    .line 259
    const/4 v0, 0x0

    .line 260
    iput-object v0, v5, Landroidx/compose/foundation/gestures/y5$b;->d:Ljava/lang/Object;

    .line 262
    iput-boolean v12, v5, Landroidx/compose/foundation/gestures/y5$b;->e:Z

    .line 264
    iput v9, v5, Landroidx/compose/foundation/gestures/y5$b;->f:F

    .line 266
    iput v8, v5, Landroidx/compose/foundation/gestures/y5$b;->g:F

    .line 268
    iput-wide v6, v5, Landroidx/compose/foundation/gestures/y5$b;->i:J

    .line 270
    iput v4, v5, Landroidx/compose/foundation/gestures/y5$b;->j:I

    .line 272
    iput v3, v5, Landroidx/compose/foundation/gestures/y5$b;->h:F

    .line 274
    iput v2, v5, Landroidx/compose/foundation/gestures/y5$b;->k:I

    .line 276
    const/4 v14, 0x2

    .line 277
    iput v14, v5, Landroidx/compose/foundation/gestures/y5$b;->n:I

    .line 279
    const/4 v15, 0x1

    .line 280
    invoke-static {v13, v0, v5, v15, v0}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 283
    move-result-object v0

    .line 284
    if-ne v0, v1, :cond_6

    .line 286
    goto/16 :goto_10

    .line 288
    :cond_6
    move-object/from16 v29, v10

    .line 290
    move v10, v9

    .line 291
    move-object/from16 v9, v29

    .line 293
    move-object/from16 v29, v13

    .line 295
    move-object v13, v11

    .line 296
    move v11, v12

    .line 297
    move-object/from16 v12, v29

    .line 299
    :goto_3
    check-cast v0, Landroidx/compose/ui/input/pointer/s;

    .line 301
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 304
    move-result-object v15

    .line 305
    move-object/from16 v16, v15

    .line 307
    check-cast v16, Ljava/util/Collection;

    .line 309
    invoke-interface/range {v16 .. v16}, Ljava/util/Collection;->size()I

    .line 312
    move-result v14

    .line 313
    move/from16 p1, v2

    .line 315
    const/4 v2, 0x0

    .line 316
    :goto_4
    if-ge v2, v14, :cond_8

    .line 318
    invoke-interface {v15, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 321
    move-result-object v16

    .line 322
    check-cast v16, Landroidx/compose/ui/input/pointer/f0;

    .line 324
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 327
    move-result v16

    .line 328
    if-eqz v16, :cond_7

    .line 330
    goto :goto_5

    .line 331
    :cond_7
    add-int/lit8 v2, v2, 0x1

    .line 333
    goto :goto_4

    .line 334
    :cond_8
    sget-boolean v2, Landroidx/compose/foundation/k2;->k:Z

    .line 336
    if-eqz v2, :cond_e

    .line 338
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 341
    move-result v2

    .line 342
    sget-object v14, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 344
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 347
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->f()I

    .line 350
    move-result v14

    .line 351
    if-ne v2, v14, :cond_9

    .line 353
    goto :goto_5

    .line 354
    :cond_9
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 357
    move-result v2

    .line 358
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->e()I

    .line 361
    move-result v14

    .line 362
    if-ne v2, v14, :cond_a

    .line 364
    goto :goto_5

    .line 365
    :cond_a
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 368
    move-result v2

    .line 369
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->d()I

    .line 372
    move-result v14

    .line 373
    if-ne v2, v14, :cond_b

    .line 375
    goto :goto_5

    .line 376
    :cond_b
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 379
    move-result v2

    .line 380
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->k()I

    .line 383
    move-result v14

    .line 384
    if-ne v2, v14, :cond_c

    .line 386
    goto :goto_5

    .line 387
    :cond_c
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 390
    move-result v2

    .line 391
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->i()I

    .line 394
    move-result v14

    .line 395
    if-ne v2, v14, :cond_d

    .line 397
    goto :goto_5

    .line 398
    :cond_d
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 401
    move-result v2

    .line 402
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->j()I

    .line 405
    move-result v14

    .line 406
    if-ne v2, v14, :cond_e

    .line 408
    :goto_5
    const/4 v2, 0x1

    .line 409
    goto :goto_6

    .line 410
    :cond_e
    const/4 v2, 0x0

    .line 411
    :goto_6
    if-nez v2, :cond_1a

    .line 413
    invoke-static {v0}, Landroidx/compose/foundation/gestures/t5;->l(Landroidx/compose/ui/input/pointer/s;)F

    .line 416
    move-result v24

    .line 417
    invoke-static {v0}, Landroidx/compose/foundation/gestures/t5;->k(Landroidx/compose/ui/input/pointer/s;)F

    .line 420
    move-result v14

    .line 421
    move/from16 p2, v14

    .line 423
    invoke-static {v0}, Landroidx/compose/foundation/gestures/t5;->j(Landroidx/compose/ui/input/pointer/s;)J

    .line 426
    move-result-wide v14

    .line 427
    if-nez v4, :cond_12

    .line 429
    mul-float v8, v8, v24

    .line 431
    add-float v10, v10, p2

    .line 433
    invoke-static {v6, v7, v14, v15}, Lo0/g;->w(JJ)J

    .line 436
    move-result-wide v6

    .line 437
    move/from16 p3, v4

    .line 439
    const/4 v4, 0x0

    .line 440
    invoke-static {v0, v4}, Landroidx/compose/foundation/gestures/t5;->h(Landroidx/compose/ui/input/pointer/s;Z)F

    .line 443
    move-result v16

    .line 444
    move-wide/from16 v21, v6

    .line 446
    const/4 v4, 0x1

    .line 447
    int-to-float v6, v4

    .line 448
    sub-float/2addr v6, v8

    .line 449
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 452
    move-result v6

    .line 453
    mul-float v6, v6, v16

    .line 455
    const v7, 0x40490fdb    # (float)Math.PI

    .line 458
    mul-float/2addr v7, v10

    .line 459
    mul-float v7, v7, v16

    .line 461
    const/high16 v16, 0x43340000    # 180.0f

    .line 463
    div-float v7, v7, v16

    .line 465
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 468
    move-result v7

    .line 469
    invoke-static/range {v21 .. v22}, Lo0/g;->m(J)F

    .line 472
    move-result v16

    .line 473
    cmpl-float v6, v6, v3

    .line 475
    if-gtz v6, :cond_10

    .line 477
    cmpl-float v6, v7, v3

    .line 479
    if-gtz v6, :cond_10

    .line 481
    cmpl-float v6, v16, v3

    .line 483
    if-lez v6, :cond_f

    .line 485
    invoke-static {v14, v15}, Lo0/g;->d(J)Lo0/g;

    .line 488
    move-result-object v6

    .line 489
    invoke-interface {v13, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 492
    move-result-object v6

    .line 493
    check-cast v6, Ljava/lang/Boolean;

    .line 495
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 498
    move-result v6

    .line 499
    if-eqz v6, :cond_f

    .line 501
    goto :goto_8

    .line 502
    :cond_f
    move/from16 v6, p1

    .line 504
    move/from16 v7, p3

    .line 506
    :goto_7
    move-wide/from16 v16, v21

    .line 508
    goto :goto_a

    .line 509
    :cond_10
    :goto_8
    if-eqz v11, :cond_11

    .line 511
    cmpg-float v6, v7, v3

    .line 513
    if-gez v6, :cond_11

    .line 515
    move v6, v4

    .line 516
    goto :goto_9

    .line 517
    :cond_11
    const/4 v6, 0x0

    .line 518
    :goto_9
    sget-object v7, Landroidx/compose/foundation/gestures/r5$b;->a:Landroidx/compose/foundation/gestures/r5$b;

    .line 520
    invoke-interface {v9, v7}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 523
    move v7, v4

    .line 524
    goto :goto_7

    .line 525
    :cond_12
    move/from16 p3, v4

    .line 527
    const/4 v4, 0x1

    .line 528
    move-wide/from16 v16, v6

    .line 530
    move/from16 v6, p1

    .line 532
    move/from16 v7, p3

    .line 534
    :goto_a
    if-eqz v7, :cond_18

    .line 536
    const/4 v4, 0x0

    .line 537
    invoke-static {v0, v4}, Landroidx/compose/foundation/gestures/t5;->c(Landroidx/compose/ui/input/pointer/s;Z)J

    .line 540
    move-result-wide v22

    .line 541
    if-eqz v6, :cond_13

    .line 543
    const/16 v27, 0x0

    .line 545
    :goto_b
    const/16 v20, 0x0

    .line 547
    goto :goto_c

    .line 548
    :cond_13
    move/from16 v27, p2

    .line 550
    goto :goto_b

    .line 551
    :goto_c
    cmpg-float v18, v27, v20

    .line 553
    if-nez v18, :cond_15

    .line 555
    const/high16 v19, 0x3f800000    # 1.0f

    .line 557
    cmpg-float v18, v24, v19

    .line 559
    if-nez v18, :cond_14

    .line 561
    sget-object v18, Lo0/g;->b:Lo0/g$a;

    .line 563
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 566
    move-object/from16 v18, v5

    .line 568
    invoke-static {}, Lo0/g;->c()J

    .line 571
    move-result-wide v4

    .line 572
    invoke-static {v14, v15, v4, v5}, Lo0/g;->l(JJ)Z

    .line 575
    move-result v4

    .line 576
    if-nez v4, :cond_16

    .line 578
    invoke-static {v14, v15}, Lo0/g;->d(J)Lo0/g;

    .line 581
    move-result-object v4

    .line 582
    invoke-interface {v13, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 585
    move-result-object v4

    .line 586
    check-cast v4, Ljava/lang/Boolean;

    .line 588
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 591
    move-result v4

    .line 592
    if-eqz v4, :cond_16

    .line 594
    goto :goto_d

    .line 595
    :cond_14
    move-object/from16 v18, v5

    .line 597
    goto :goto_d

    .line 598
    :cond_15
    move-object/from16 v18, v5

    .line 600
    const/high16 v19, 0x3f800000    # 1.0f

    .line 602
    :goto_d
    new-instance v21, Landroidx/compose/foundation/gestures/r5$a;

    .line 604
    const/16 v28, 0x0

    .line 606
    move-wide/from16 v25, v14

    .line 608
    invoke-direct/range {v21 .. v28}, Landroidx/compose/foundation/gestures/r5$a;-><init>(JFJFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 611
    move-object/from16 v4, v21

    .line 613
    invoke-interface {v9, v4}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 616
    :cond_16
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 619
    move-result-object v4

    .line 620
    move-object v5, v4

    .line 621
    check-cast v5, Ljava/util/Collection;

    .line 623
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 626
    move-result v5

    .line 627
    const/4 v14, 0x0

    .line 628
    :goto_e
    if-ge v14, v5, :cond_19

    .line 630
    invoke-interface {v4, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 633
    move-result-object v15

    .line 634
    check-cast v15, Landroidx/compose/ui/input/pointer/f0;

    .line 636
    invoke-static {v15}, Landroidx/compose/ui/input/pointer/t;->p(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 639
    move-result v21

    .line 640
    if-eqz v21, :cond_17

    .line 642
    invoke-virtual {v15}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 645
    :cond_17
    add-int/lit8 v14, v14, 0x1

    .line 647
    goto :goto_e

    .line 648
    :cond_18
    move-object/from16 v18, v5

    .line 650
    const/high16 v19, 0x3f800000    # 1.0f

    .line 652
    const/16 v20, 0x0

    .line 654
    :cond_19
    move-wide/from16 v14, v16

    .line 656
    goto :goto_f

    .line 657
    :cond_1a
    move/from16 p3, v4

    .line 659
    move-object/from16 v18, v5

    .line 661
    const/high16 v19, 0x3f800000    # 1.0f

    .line 663
    const/16 v20, 0x0

    .line 665
    sget-object v4, Landroidx/compose/foundation/gestures/r5$c;->a:Landroidx/compose/foundation/gestures/r5$c;

    .line 667
    invoke-interface {v9, v4}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 670
    move-wide v14, v6

    .line 671
    move/from16 v6, p1

    .line 673
    move/from16 v7, p3

    .line 675
    :goto_f
    sget-object v4, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 677
    move-object/from16 v5, v18

    .line 679
    iput-object v12, v5, Landroidx/compose/foundation/gestures/y5$b;->a:Ljava/lang/Object;

    .line 681
    iput-object v9, v5, Landroidx/compose/foundation/gestures/y5$b;->b:Ljava/lang/Object;

    .line 683
    iput-object v13, v5, Landroidx/compose/foundation/gestures/y5$b;->c:Ljava/lang/Object;

    .line 685
    iput-object v0, v5, Landroidx/compose/foundation/gestures/y5$b;->d:Ljava/lang/Object;

    .line 687
    iput-boolean v11, v5, Landroidx/compose/foundation/gestures/y5$b;->e:Z

    .line 689
    iput v10, v5, Landroidx/compose/foundation/gestures/y5$b;->f:F

    .line 691
    iput v8, v5, Landroidx/compose/foundation/gestures/y5$b;->g:F

    .line 693
    iput-wide v14, v5, Landroidx/compose/foundation/gestures/y5$b;->i:J

    .line 695
    iput v7, v5, Landroidx/compose/foundation/gestures/y5$b;->j:I

    .line 697
    iput v3, v5, Landroidx/compose/foundation/gestures/y5$b;->h:F

    .line 699
    iput v6, v5, Landroidx/compose/foundation/gestures/y5$b;->k:I

    .line 701
    iput v2, v5, Landroidx/compose/foundation/gestures/y5$b;->l:I

    .line 703
    move-object/from16 p1, v0

    .line 705
    const/4 v0, 0x3

    .line 706
    iput v0, v5, Landroidx/compose/foundation/gestures/y5$b;->n:I

    .line 708
    invoke-interface {v12, v4, v5}, Landroidx/compose/ui/input/pointer/c;->W8(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 711
    move-result-object v4

    .line 712
    if-ne v4, v1, :cond_1b

    .line 714
    :goto_10
    return-object v1

    .line 715
    :cond_1b
    move-object/from16 v16, v5

    .line 717
    move v5, v3

    .line 718
    move v3, v6

    .line 719
    move v6, v7

    .line 720
    move-object/from16 v7, v16

    .line 722
    move-object/from16 v16, v12

    .line 724
    move v12, v11

    .line 725
    move-object v11, v9

    .line 726
    move v9, v8

    .line 727
    move-object/from16 v8, p1

    .line 729
    :goto_11
    check-cast v4, Landroidx/compose/ui/input/pointer/s;

    .line 731
    invoke-virtual {v4}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 734
    move-result-object v4

    .line 735
    move-object/from16 v17, v4

    .line 737
    check-cast v17, Ljava/util/Collection;

    .line 739
    invoke-interface/range {v17 .. v17}, Ljava/util/Collection;->size()I

    .line 742
    move-result v0

    .line 743
    move-object/from16 v17, v1

    .line 745
    const/4 v1, 0x0

    .line 746
    :goto_12
    if-ge v1, v0, :cond_1d

    .line 748
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 751
    move-result-object v18

    .line 752
    check-cast v18, Landroidx/compose/ui/input/pointer/f0;

    .line 754
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 757
    move-result v18

    .line 758
    if-eqz v18, :cond_1c

    .line 760
    if-nez v6, :cond_1d

    .line 762
    const/4 v0, 0x1

    .line 763
    goto :goto_13

    .line 764
    :cond_1c
    add-int/lit8 v1, v1, 0x1

    .line 766
    goto :goto_12

    .line 767
    :cond_1d
    const/4 v0, 0x0

    .line 768
    :goto_13
    if-nez v2, :cond_1f

    .line 770
    if-nez v0, :cond_1f

    .line 772
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 775
    move-result-object v0

    .line 776
    move-object v1, v0

    .line 777
    check-cast v1, Ljava/util/Collection;

    .line 779
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 782
    move-result v1

    .line 783
    const/4 v2, 0x0

    .line 784
    :goto_14
    if-ge v2, v1, :cond_1f

    .line 786
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 789
    move-result-object v4

    .line 790
    check-cast v4, Landroidx/compose/ui/input/pointer/f0;

    .line 792
    invoke-virtual {v4}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 795
    move-result v4

    .line 796
    if-eqz v4, :cond_1e

    .line 798
    move v2, v3

    .line 799
    move v3, v5

    .line 800
    move v4, v6

    .line 801
    move-object v5, v7

    .line 802
    move v8, v9

    .line 803
    move v9, v10

    .line 804
    move-object v10, v11

    .line 805
    move-object v11, v13

    .line 806
    move-wide v6, v14

    .line 807
    move-object/from16 v13, v16

    .line 809
    move-object/from16 v1, v17

    .line 811
    goto/16 :goto_2

    .line 813
    :cond_1e
    add-int/lit8 v2, v2, 0x1

    .line 815
    goto :goto_14

    .line 816
    :cond_1f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 818
    return-object v0
.end method

.method public static final l(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;Lkotlin/jvm/functions/Function1;ZZ)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/b6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/gestures/b6;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Ljava/lang/Boolean;",
            ">;ZZ)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/v5;

    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/v5;-><init>(Landroidx/compose/foundation/gestures/b6;Lkotlin/jvm/functions/Function1;ZZ)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final m(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;ZZ)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/b6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/w5;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {p0, p1, v0, p2, p3}, Landroidx/compose/foundation/gestures/y5;->l(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;Lkotlin/jvm/functions/Function1;ZZ)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic n(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;Lkotlin/jvm/functions/Function1;ZZILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 8
    if-eqz p5, :cond_1

    .line 10
    const/4 p4, 0x1

    .line 11
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/y5;->l(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;Lkotlin/jvm/functions/Function1;ZZ)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic o(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;ZZILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    if-eqz p4, :cond_1

    .line 10
    const/4 p3, 0x1

    .line 11
    :cond_1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/y5;->m(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;ZZ)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final p(Lo0/g;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
