.class public final Landroidx/compose/material3/sb;
.super Ljava/lang/Object;
.source "AlertDialog.kt"

# interfaces
.implements Landroidx/compose/material3/n2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/material3/sb;",
        "Landroidx/compose/material3/n2;",
        "<init>",
        "()V",
        "Landroidx/compose/material3/o2;",
        "",
        "a",
        "(Landroidx/compose/material3/o2;Landroidx/compose/runtime/h0;I)V",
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
.field public static final a:Landroidx/compose/material3/sb;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/sb;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/sb;->a:Landroidx/compose/material3/sb;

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

.method public static synthetic b(Landroidx/compose/material3/sb;Landroidx/compose/material3/o2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/sb;->c(Landroidx/compose/material3/sb;Landroidx/compose/material3/o2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroidx/compose/material3/sb;Landroidx/compose/material3/o2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p3, p2}, Landroidx/compose/material3/sb;->a(Landroidx/compose/material3/o2;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/material3/o2;Landroidx/compose/runtime/h0;I)V
    .locals 7
    .param p1    # Landroidx/compose/material3/o2;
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
    const v0, 0x5d549e6c

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v4

    .line 8
    and-int/lit8 p2, p3, 0x6

    .line 10
    const/4 v1, 0x2

    .line 11
    if-nez p2, :cond_1

    .line 13
    invoke-interface {v4, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 19
    const/4 p2, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p2, v1

    .line 22
    :goto_0
    or-int/2addr p2, p3

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move p2, p3

    .line 25
    :goto_1
    and-int/lit8 v2, p2, 0x3

    .line 27
    const/4 v3, 0x1

    .line 28
    if-eq v2, v1, :cond_2

    .line 30
    move v1, v3

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    const/4 v1, 0x0

    .line 33
    :goto_2
    and-int/lit8 v2, p2, 0x1

    .line 35
    invoke-interface {v4, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_4

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_3

    .line 47
    const/4 v1, -0x1

    .line 48
    const-string v2, "androidx.compose.material3.DefaultBasicAlertDialogOverride.BasicAlertDialog (AlertDialog.kt:163)"

    .line 50
    invoke-static {v0, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 53
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/material3/o2;->c()Lkotlin/jvm/functions/Function0;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p1}, Landroidx/compose/material3/o2;->d()Landroidx/compose/ui/window/l;

    .line 60
    move-result-object v2

    .line 61
    new-instance p2, Landroidx/compose/material3/sb$a;

    .line 63
    invoke-direct {p2, p1}, Landroidx/compose/material3/sb$a;-><init>(Landroidx/compose/material3/o2;)V

    .line 66
    const/16 v0, 0x36

    .line 68
    const v5, 0x455a0383

    .line 71
    invoke-static {v5, v3, p2, v4, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 74
    move-result-object v3

    .line 75
    const/16 v5, 0x180

    .line 77
    const/4 v6, 0x0

    .line 78
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/window/b;->a(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 81
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 84
    move-result p2

    .line 85
    if-eqz p2, :cond_5

    .line 87
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 90
    goto :goto_3

    .line 91
    :cond_4
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 94
    :cond_5
    :goto_3
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 97
    move-result-object p2

    .line 98
    if-eqz p2, :cond_6

    .line 100
    new-instance v0, Landroidx/compose/material3/qb;

    .line 102
    invoke-direct {v0, p0, p1, p3}, Landroidx/compose/material3/qb;-><init>(Landroidx/compose/material3/sb;Landroidx/compose/material3/o2;I)V

    .line 105
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 107
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 110
    :cond_6
    return-void
.end method
