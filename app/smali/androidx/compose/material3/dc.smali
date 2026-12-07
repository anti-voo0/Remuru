.class public final Landroidx/compose/material3/dc;
.super Ljava/lang/Object;
.source "NavigationBar.kt"

# interfaces
.implements Landroidx/compose/material3/cn;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/material3/dc;",
        "Landroidx/compose/material3/cn;",
        "<init>",
        "()V",
        "Landroidx/compose/material3/dn;",
        "",
        "a",
        "(Landroidx/compose/material3/dn;Landroidx/compose/runtime/h0;I)V",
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
.field public static final a:Landroidx/compose/material3/dc;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/dc;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/dc;->a:Landroidx/compose/material3/dc;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic b(Landroidx/compose/material3/dc;Landroidx/compose/material3/dn;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/dc;->c(Landroidx/compose/material3/dc;Landroidx/compose/material3/dn;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroidx/compose/material3/dc;Landroidx/compose/material3/dn;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p3, p2}, Landroidx/compose/material3/dc;->a(Landroidx/compose/material3/dn;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/material3/dn;Landroidx/compose/runtime/h0;I)V
    .locals 16
    .param p1    # Landroidx/compose/material3/dn;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move/from16 v1, p3

    .line 5
    const v2, 0x34946814

    .line 8
    move-object/from16 v3, p2

    .line 10
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v13

    .line 14
    and-int/lit8 v3, v1, 0x6

    .line 16
    const/4 v4, 0x2

    .line 17
    if-nez v3, :cond_1

    .line 19
    invoke-interface {v13, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 25
    const/4 v3, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v3, v4

    .line 28
    :goto_0
    or-int/2addr v3, v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v3, v1

    .line 31
    :goto_1
    and-int/lit8 v5, v3, 0x3

    .line 33
    const/4 v6, 0x1

    .line 34
    if-eq v5, v4, :cond_2

    .line 36
    move v4, v6

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/4 v4, 0x0

    .line 39
    :goto_2
    and-int/lit8 v5, v3, 0x1

    .line 41
    invoke-interface {v13, v4, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_4

    .line 47
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_3

    .line 53
    const/4 v4, -0x1

    .line 54
    const-string v5, "androidx.compose.material3.DefaultNavigationBarOverride.NavigationBar (NavigationBar.kt:139)"

    .line 56
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 59
    :cond_3
    invoke-virtual {v0}, Landroidx/compose/material3/dn;->a()J

    .line 62
    move-result-wide v2

    .line 63
    invoke-virtual {v0}, Landroidx/compose/material3/dn;->c()J

    .line 66
    move-result-wide v7

    .line 67
    invoke-virtual {v0}, Landroidx/compose/material3/dn;->e()F

    .line 70
    move-result v9

    .line 71
    move-wide v4, v2

    .line 72
    invoke-virtual {v0}, Landroidx/compose/material3/dn;->d()Landroidx/compose/ui/g0;

    .line 75
    move-result-object v3

    .line 76
    new-instance v2, Landroidx/compose/material3/dc$a;

    .line 78
    invoke-direct {v2, v0}, Landroidx/compose/material3/dc$a;-><init>(Landroidx/compose/material3/dn;)V

    .line 81
    const/16 v10, 0x36

    .line 83
    const v11, 0x76b04459

    .line 86
    invoke-static {v11, v6, v2, v13, v10}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 89
    move-result-object v12

    .line 90
    const/4 v10, 0x0

    .line 91
    const/4 v11, 0x0

    .line 92
    move-wide v5, v4

    .line 93
    const/4 v4, 0x0

    .line 94
    const/high16 v14, 0xc00000

    .line 96
    const/16 v15, 0x62

    .line 98
    invoke-static/range {v3 .. v15}, Landroidx/compose/material3/t10;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 101
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_5

    .line 107
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 110
    goto :goto_3

    .line 111
    :cond_4
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 114
    :cond_5
    :goto_3
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 117
    move-result-object v2

    .line 118
    if-eqz v2, :cond_6

    .line 120
    new-instance v3, Landroidx/compose/material3/cc;

    .line 122
    move-object/from16 v4, p0

    .line 124
    invoke-direct {v3, v4, v0, v1}, Landroidx/compose/material3/cc;-><init>(Landroidx/compose/material3/dc;Landroidx/compose/material3/dn;I)V

    .line 127
    check-cast v2, Landroidx/compose/runtime/m6;

    .line 129
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 132
    return-void

    .line 133
    :cond_6
    move-object/from16 v4, p0

    .line 135
    return-void
.end method
