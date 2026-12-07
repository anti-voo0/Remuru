.class public final Landroidx/compose/material3/l6;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Landroidx/compose/ui/layout/t0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/material3/l6;",
        "Landroidx/compose/ui/layout/t0;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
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
.field public static final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/l6;->b(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p1

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method


# virtual methods
.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 4
    move-result p3

    .line 5
    invoke-interface {p1, p3}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 8
    move-result p3

    .line 9
    invoke-static {}, Landroidx/compose/material3/t70;->z1()F

    .line 12
    move-result p4

    .line 13
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/i;->f(FF)I

    .line 16
    move-result p4

    .line 17
    if-ltz p4, :cond_0

    .line 19
    sget-object p3, Lc0/b3;->a:Lc0/b3;

    .line 21
    invoke-virtual {p3}, Lc0/b3;->b()F

    .line 24
    move-result p3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {}, Landroidx/compose/material3/t70;->A1()F

    .line 29
    move-result p4

    .line 30
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/i;->f(FF)I

    .line 33
    move-result p3

    .line 34
    if-ltz p3, :cond_1

    .line 36
    invoke-static {}, Landroidx/compose/material3/t70;->r1()F

    .line 39
    move-result p3

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {}, Landroidx/compose/material3/t70;->I1()F

    .line 44
    move-result p3

    .line 45
    :goto_0
    invoke-interface {p1, p3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 48
    move-result p3

    .line 49
    sget-object p4, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 51
    invoke-virtual {p4, p3, p3}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 54
    move-result-wide p3

    .line 55
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 62
    move-result v1

    .line 63
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 66
    move-result v2

    .line 67
    new-instance v4, Landroidx/compose/material3/k6;

    .line 69
    invoke-direct {v4, p2}, Landroidx/compose/material3/k6;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 72
    const/4 v6, 0x0

    .line 73
    const/4 v3, 0x0

    .line 74
    const/4 v5, 0x4

    .line 75
    move-object v0, p1

    .line 76
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 79
    move-result-object p1

    .line 80
    return-object p1
.end method
