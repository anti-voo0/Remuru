.class public final Landroidx/compose/material3/i7;
.super Ljava/lang/Object;
.source "AppBarDsl.kt"

# interfaces
.implements Landroidx/compose/material3/c0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u0001B3\u0012\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0004\u0012\u0017\u0010\u0008\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\u0002\u0008\u0004\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0017\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0007H\u0017\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001f\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0010R%\u0010\u0008\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\u0002\u0008\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/material3/i7;",
        "Landroidx/compose/material3/c0;",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "appbarContent",
        "Lkotlin/Function1;",
        "Landroidx/compose/material3/q1;",
        "menuContent",
        "<init>",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V",
        "b",
        "(Landroidx/compose/runtime/h0;I)V",
        "state",
        "a",
        "(Landroidx/compose/material3/q1;Landroidx/compose/runtime/h0;I)V",
        "Lkotlin/jvm/functions/Function2;",
        "Lkotlin/jvm/functions/Function3;",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final c:I


# instance fields
.field private final a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/material3/q1;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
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

.method public constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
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
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/q1;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/i7;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/i7;->b:Lkotlin/jvm/functions/Function3;

    .line 8
    return-void
.end method

.method public static synthetic c(Landroidx/compose/material3/i7;Landroidx/compose/material3/q1;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/i7;->f(Landroidx/compose/material3/i7;Landroidx/compose/material3/q1;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/material3/i7;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/i7;->e(Landroidx/compose/material3/i7;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Landroidx/compose/material3/i7;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 3
    invoke-static {p1}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p2, p1}, Landroidx/compose/material3/i7;->b(Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final f(Landroidx/compose/material3/i7;Landroidx/compose/material3/q1;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p3, p2}, Landroidx/compose/material3/i7;->a(Landroidx/compose/material3/q1;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/material3/q1;Landroidx/compose/runtime/h0;I)V
    .locals 4
    .param p1    # Landroidx/compose/material3/q1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, -0x6e7dc108

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v1, p3, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p3

    .line 24
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    const/16 v2, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v2, 0x10

    .line 39
    :goto_2
    or-int/2addr v1, v2

    .line 40
    :cond_3
    and-int/lit8 v2, v1, 0x13

    .line 42
    const/16 v3, 0x12

    .line 44
    if-eq v2, v3, :cond_4

    .line 46
    const/4 v2, 0x1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    const/4 v2, 0x0

    .line 49
    :goto_3
    and-int/lit8 v3, v1, 0x1

    .line 51
    invoke-interface {p2, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_6

    .line 57
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_5

    .line 63
    const/4 v2, -0x1

    .line 64
    const-string v3, "androidx.compose.material3.CustomAppBarItem.MenuContent (AppBarDsl.kt:233)"

    .line 66
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 69
    :cond_5
    iget-object v0, p0, Landroidx/compose/material3/i7;->b:Lkotlin/jvm/functions/Function3;

    .line 71
    and-int/lit8 v1, v1, 0xe

    .line 73
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    move-result-object v1

    .line 77
    invoke-interface {v0, p1, p2, v1}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_7

    .line 86
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 89
    goto :goto_4

    .line 90
    :cond_6
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 93
    :cond_7
    :goto_4
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 96
    move-result-object p2

    .line 97
    if-eqz p2, :cond_8

    .line 99
    new-instance v0, Landroidx/compose/material3/h7;

    .line 101
    invoke-direct {v0, p0, p1, p3}, Landroidx/compose/material3/h7;-><init>(Landroidx/compose/material3/i7;Landroidx/compose/material3/q1;I)V

    .line 104
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 106
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 109
    :cond_8
    return-void
.end method

.method public b(Landroidx/compose/runtime/h0;I)V
    .locals 5
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, 0x42dcf12d

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v1, p2, 0x6

    .line 10
    const/4 v2, 0x2

    .line 11
    if-nez v1, :cond_1

    .line 13
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    const/4 v1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v1, v2

    .line 22
    :goto_0
    or-int/2addr v1, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, p2

    .line 25
    :goto_1
    and-int/lit8 v3, v1, 0x3

    .line 27
    const/4 v4, 0x0

    .line 28
    if-eq v3, v2, :cond_2

    .line 30
    const/4 v2, 0x1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v2, v4

    .line 33
    :goto_2
    and-int/lit8 v3, v1, 0x1

    .line 35
    invoke-interface {p1, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_4

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 47
    const/4 v2, -0x1

    .line 48
    const-string v3, "androidx.compose.material3.CustomAppBarItem.AppbarContent (AppBarDsl.kt:228)"

    .line 50
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 53
    :cond_3
    iget-object v0, p0, Landroidx/compose/material3/i7;->a:Lkotlin/jvm/functions/Function2;

    .line 55
    invoke-static {v4, v0, p1}, Landroidx/compose/foundation/s0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_5

    .line 61
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 68
    :cond_5
    :goto_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_6

    .line 74
    new-instance v0, Landroidx/compose/material3/g7;

    .line 76
    invoke-direct {v0, p0, p2}, Landroidx/compose/material3/g7;-><init>(Landroidx/compose/material3/i7;I)V

    .line 79
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 81
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 84
    :cond_6
    return-void
.end method
