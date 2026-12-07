.class public final Landroidx/compose/foundation/text/input/internal/undo/d$a;
.super Ljava/lang/Object;
.source "TextUndoOperation.kt"

# interfaces
.implements Landroidx/compose/runtime/saveable/d0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/input/internal/undo/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/compose/runtime/saveable/d0<",
        "Landroidx/compose/foundation/text/input/internal/undo/d;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "androidx/compose/foundation/text/input/internal/undo/d$a",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroidx/compose/foundation/text/input/internal/undo/d;",
        "",
        "Landroidx/compose/runtime/saveable/h0;",
        "value",
        "d",
        "(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/internal/undo/d;)Ljava/lang/Object;",
        "c",
        "(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/internal/undo/d;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Landroidx/compose/runtime/saveable/h0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p2, Landroidx/compose/foundation/text/input/internal/undo/d;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/undo/d$a;->d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/internal/undo/d;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/undo/d$a;->c(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/internal/undo/d;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/internal/undo/d;
    .locals 13

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<*>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Ljava/util/List;

    .line 8
    new-instance v0, Landroidx/compose/foundation/text/input/internal/undo/d;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    const-string v2, "null cannot be cast to non-null type kotlin.Int"

    .line 17
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    check-cast v1, Ljava/lang/Integer;

    .line 22
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v1

    .line 26
    const/4 v3, 0x1

    .line 27
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v3

    .line 31
    const-string v4, "null cannot be cast to non-null type kotlin.String"

    .line 33
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    check-cast v3, Ljava/lang/String;

    .line 38
    const/4 v5, 0x2

    .line 39
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v5

    .line 43
    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    check-cast v5, Ljava/lang/String;

    .line 48
    const/4 v4, 0x3

    .line 49
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    move-result-object v4

    .line 53
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    check-cast v4, Ljava/lang/Integer;

    .line 58
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 61
    move-result v4

    .line 62
    const/4 v6, 0x4

    .line 63
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    move-result-object v6

    .line 67
    invoke-static {v6, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    check-cast v6, Ljava/lang/Integer;

    .line 72
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 75
    move-result v6

    .line 76
    invoke-static {v4, v6}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 79
    move-result-wide v6

    .line 80
    const/4 v4, 0x5

    .line 81
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    move-result-object v4

    .line 85
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    check-cast v4, Ljava/lang/Integer;

    .line 90
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 93
    move-result v4

    .line 94
    const/4 v8, 0x6

    .line 95
    invoke-interface {p1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    move-result-object v8

    .line 99
    invoke-static {v8, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    check-cast v8, Ljava/lang/Integer;

    .line 104
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 107
    move-result v2

    .line 108
    invoke-static {v4, v2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 111
    move-result-wide v8

    .line 112
    const/4 v2, 0x7

    .line 113
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object p1

    .line 117
    const-string v2, "null cannot be cast to non-null type kotlin.Long"

    .line 119
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    check-cast p1, Ljava/lang/Long;

    .line 124
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 127
    move-result-wide v10

    .line 128
    move-object v2, v3

    .line 129
    move-object v3, v5

    .line 130
    move-wide v4, v6

    .line 131
    move-wide v6, v8

    .line 132
    move-wide v8, v10

    .line 133
    const/16 v11, 0x40

    .line 135
    const/4 v12, 0x0

    .line 136
    const/4 v10, 0x0

    .line 137
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/text/input/internal/undo/d;-><init>(ILjava/lang/String;Ljava/lang/String;JJJZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 140
    return-object v0
.end method

.method public d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/internal/undo/d;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/undo/d;->d()I

    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/undo/d;->h()Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/undo/d;->f()Ljava/lang/String;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/undo/d;->g()J

    .line 20
    move-result-wide v3

    .line 21
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 24
    move-result p1

    .line 25
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/undo/d;->g()J

    .line 32
    move-result-wide v4

    .line 33
    const-wide v6, 0xffffffffL

    .line 38
    and-long/2addr v4, v6

    .line 39
    long-to-int p1, v4

    .line 40
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/undo/d;->e()J

    .line 47
    move-result-wide v8

    .line 48
    const/16 p1, 0x20

    .line 50
    shr-long/2addr v8, p1

    .line 51
    long-to-int p1, v8

    .line 52
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    move-result-object v5

    .line 56
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/undo/d;->e()J

    .line 59
    move-result-wide v8

    .line 60
    and-long/2addr v6, v8

    .line 61
    long-to-int p1, v6

    .line 62
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    move-result-object v6

    .line 66
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/undo/d;->j()J

    .line 69
    move-result-wide p1

    .line 70
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 73
    move-result-object v7

    .line 74
    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    .line 77
    move-result-object p1

    .line 78
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 81
    move-result-object p1

    .line 82
    return-object p1
.end method
