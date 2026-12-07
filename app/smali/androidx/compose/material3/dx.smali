.class public final Landroidx/compose/material3/dx;
.super Ljava/lang/Object;
.source "Shapes.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/dx$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001a\u001d\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0004\u001a\u001d\u0010\u0008\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\u0004\u001a\u001d\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\t\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u0004\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\" \u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0018\u0010\r\u001a\u00020\u000e*\u00020\u000c8AX\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/compose/foundation/shape/e;",
        "Landroidx/compose/foundation/shape/f;",
        "bottomSize",
        "l",
        "(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;",
        "topSize",
        "c",
        "endSize",
        "j",
        "startSize",
        "e",
        "Landroidx/compose/material3/bx;",
        "Lc0/j2;",
        "value",
        "Landroidx/compose/ui/graphics/j5;",
        "g",
        "(Landroidx/compose/material3/bx;Lc0/j2;)Landroidx/compose/ui/graphics/j5;",
        "Landroidx/compose/runtime/g6;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "h",
        "()Landroidx/compose/runtime/g6;",
        "LocalShapes",
        "i",
        "(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;",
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


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material3/bx;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/cx;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/runtime/e9;

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v0, v2}, Landroidx/compose/runtime/r0;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    sput-object v1, Landroidx/compose/material3/dx;->a:Landroidx/compose/runtime/g6;

    .line 14
    return-void
.end method

.method public static synthetic a()Landroidx/compose/material3/bx;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/material3/dx;->b()Landroidx/compose/material3/bx;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final b()Landroidx/compose/material3/bx;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/bx;

    .line 3
    const/16 v6, 0x1f

    .line 5
    const/4 v7, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/bx;-><init>(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    return-object v0
.end method

.method public static final c(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;
    .locals 7
    .param p0    # Landroidx/compose/foundation/shape/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/shape/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    const/16 v5, 0xc

    .line 5
    const/4 v6, 0x0

    .line 6
    move-object v2, p1

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/shape/e;->e(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/material3/zw;->a:Landroidx/compose/material3/zw;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/material3/zw;->i()Landroidx/compose/foundation/shape/f;

    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/material3/dx;->c(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final e(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;
    .locals 7
    .param p0    # Landroidx/compose/foundation/shape/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/shape/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v2, 0x0

    .line 2
    const/4 v3, 0x0

    .line 3
    const/4 v5, 0x6

    .line 4
    const/4 v6, 0x0

    .line 5
    move-object v4, p1

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/shape/e;->e(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/material3/zw;->a:Landroidx/compose/material3/zw;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/material3/zw;->i()Landroidx/compose/foundation/shape/f;

    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/material3/dx;->e(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final g(Landroidx/compose/material3/bx;Lc0/j2;)Landroidx/compose/ui/graphics/j5;
    .locals 2
    .param p0    # Landroidx/compose/material3/bx;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lc0/j2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/dx$a;->a:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 9
    const/4 v0, 0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    packed-switch p1, :pswitch_data_0

    .line 14
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 16
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 19
    throw p0

    .line 20
    :pswitch_0
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->j()Landroidx/compose/foundation/shape/e;

    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0, v1, v0, v1}, Landroidx/compose/material3/dx;->k(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;

    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_1
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->m()Landroidx/compose/foundation/shape/e;

    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_2
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :pswitch_3
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->l()Landroidx/compose/foundation/shape/e;

    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :pswitch_4
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->j()Landroidx/compose/foundation/shape/e;

    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0, v1, v0, v1}, Landroidx/compose/material3/dx;->m(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;

    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :pswitch_5
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->j()Landroidx/compose/foundation/shape/e;

    .line 56
    move-result-object p0

    .line 57
    invoke-static {p0, v1, v0, v1}, Landroidx/compose/material3/dx;->f(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;

    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :pswitch_6
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->k()Landroidx/compose/foundation/shape/e;

    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :pswitch_7
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->j()Landroidx/compose/foundation/shape/e;

    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :pswitch_8
    invoke-static {}, Landroidx/compose/foundation/shape/o;->k()Landroidx/compose/foundation/shape/n;

    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :pswitch_9
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->i()Landroidx/compose/foundation/shape/e;

    .line 80
    move-result-object p0

    .line 81
    invoke-static {p0, v1, v0, v1}, Landroidx/compose/material3/dx;->m(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;

    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :pswitch_a
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->i()Landroidx/compose/foundation/shape/e;

    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :pswitch_b
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->g()Landroidx/compose/foundation/shape/e;

    .line 94
    move-result-object p0

    .line 95
    invoke-static {p0, v1, v0, v1}, Landroidx/compose/material3/dx;->m(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;

    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    :pswitch_c
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->f()Landroidx/compose/foundation/shape/e;

    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :pswitch_d
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->h()Landroidx/compose/foundation/shape/e;

    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :pswitch_e
    invoke-virtual {p0}, Landroidx/compose/material3/bx;->g()Landroidx/compose/foundation/shape/e;

    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 11
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final h()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material3/bx;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/dx;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p0    # Lc0/j2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/j6;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getValue"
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
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.<get-value> (Shapes.kt:358)"

    .line 10
    const v2, 0x611b333f

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/bx;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1, p0}, Landroidx/compose/material3/dx;->g(Landroidx/compose/material3/bx;Lc0/j2;)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method

.method public static final j(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;
    .locals 7
    .param p0    # Landroidx/compose/foundation/shape/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/shape/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v1, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    const/16 v5, 0x9

    .line 5
    const/4 v6, 0x0

    .line 6
    move-object v3, p1

    .line 7
    move-object v0, p0

    .line 8
    move-object v2, p1

    .line 9
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/shape/e;->e(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic k(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/material3/zw;->a:Landroidx/compose/material3/zw;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/material3/zw;->i()Landroidx/compose/foundation/shape/f;

    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/material3/dx;->j(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final l(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;
    .locals 7
    .param p0    # Landroidx/compose/foundation/shape/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/shape/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v1, 0x0

    .line 2
    const/4 v2, 0x0

    .line 3
    const/4 v5, 0x3

    .line 4
    const/4 v6, 0x0

    .line 5
    move-object v4, p1

    .line 6
    move-object v0, p0

    .line 7
    move-object v3, p1

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/shape/e;->e(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;ILjava/lang/Object;)Landroidx/compose/foundation/shape/e;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/material3/zw;->a:Landroidx/compose/material3/zw;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/material3/zw;->i()Landroidx/compose/foundation/shape/f;

    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/material3/dx;->l(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
