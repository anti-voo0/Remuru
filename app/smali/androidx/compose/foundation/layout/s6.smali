.class public Landroidx/compose/foundation/layout/s6;
.super Landroidx/compose/foundation/layout/n6;
.source "WindowInsetsPadding.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0008\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\r\u0010\u0006J#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/s6;",
        "Landroidx/compose/foundation/layout/n6;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/foundation/layout/qa;",
        "insets",
        "<init>",
        "(Landroidx/compose/foundation/layout/qa;)V",
        "ancestorConsumedInsets",
        "ic",
        "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;",
        "",
        "lc",
        "()V",
        "sc",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "s",
        "Landroidx/compose/foundation/layout/qa;",
        "foundation-layout"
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
.field public static final t:I = 0x8


# instance fields
.field private s:Landroidx/compose/foundation/layout/qa;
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

.method public constructor <init>(Landroidx/compose/foundation/layout/qa;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/layout/n6;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/s6;->s:Landroidx/compose/foundation/layout/qa;

    .line 6
    return-void
.end method

.method public static synthetic qc(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/layout/s6;->rc(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final rc(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v4, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move v2, p1

    .line 6
    move v3, p2

    .line 7
    move-object v0, p3

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method


# virtual methods
.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 9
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
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->kc()Landroidx/compose/foundation/layout/qa;

    .line 4
    move-result-object v3

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object v4

    .line 9
    invoke-interface {v3, p1, v4}, Landroidx/compose/foundation/layout/qa;->d(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I

    .line 12
    move-result v3

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->jc()Landroidx/compose/foundation/layout/qa;

    .line 16
    move-result-object v4

    .line 17
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 20
    move-result-object v5

    .line 21
    invoke-interface {v4, p1, v5}, Landroidx/compose/foundation/layout/qa;->d(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I

    .line 24
    move-result v4

    .line 25
    sub-int/2addr v3, v4

    .line 26
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->kc()Landroidx/compose/foundation/layout/qa;

    .line 29
    move-result-object v4

    .line 30
    invoke-interface {v4, p1}, Landroidx/compose/foundation/layout/qa;->a(Landroidx/compose/ui/unit/e;)I

    .line 33
    move-result v4

    .line 34
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->jc()Landroidx/compose/foundation/layout/qa;

    .line 37
    move-result-object v5

    .line 38
    invoke-interface {v5, p1}, Landroidx/compose/foundation/layout/qa;->a(Landroidx/compose/ui/unit/e;)I

    .line 41
    move-result v5

    .line 42
    sub-int/2addr v4, v5

    .line 43
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->kc()Landroidx/compose/foundation/layout/qa;

    .line 46
    move-result-object v5

    .line 47
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 50
    move-result-object v6

    .line 51
    invoke-interface {v5, p1, v6}, Landroidx/compose/foundation/layout/qa;->b(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I

    .line 54
    move-result v5

    .line 55
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->jc()Landroidx/compose/foundation/layout/qa;

    .line 58
    move-result-object v6

    .line 59
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 62
    move-result-object v7

    .line 63
    invoke-interface {v6, p1, v7}, Landroidx/compose/foundation/layout/qa;->b(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I

    .line 66
    move-result v6

    .line 67
    sub-int/2addr v5, v6

    .line 68
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->kc()Landroidx/compose/foundation/layout/qa;

    .line 71
    move-result-object v6

    .line 72
    invoke-interface {v6, p1}, Landroidx/compose/foundation/layout/qa;->c(Landroidx/compose/ui/unit/e;)I

    .line 75
    move-result v6

    .line 76
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->jc()Landroidx/compose/foundation/layout/qa;

    .line 79
    move-result-object v7

    .line 80
    invoke-interface {v7, p1}, Landroidx/compose/foundation/layout/qa;->c(Landroidx/compose/ui/unit/e;)I

    .line 83
    move-result v7

    .line 84
    sub-int/2addr v6, v7

    .line 85
    add-int/2addr v5, v3

    .line 86
    add-int/2addr v6, v4

    .line 87
    neg-int v7, v5

    .line 88
    neg-int v8, v6

    .line 89
    invoke-static {p3, p4, v7, v8}, Landroidx/compose/ui/unit/d;->q(JII)J

    .line 92
    move-result-wide v7

    .line 93
    invoke-interface {p2, v7, v8}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 96
    move-result-object v7

    .line 97
    invoke-virtual {v7}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 100
    move-result v8

    .line 101
    add-int/2addr v8, v5

    .line 102
    invoke-static {p3, p4, v8}, Landroidx/compose/ui/unit/d;->i(JI)I

    .line 105
    move-result v5

    .line 106
    invoke-virtual {v7}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 109
    move-result v8

    .line 110
    add-int/2addr v8, v6

    .line 111
    invoke-static {p3, p4, v8}, Landroidx/compose/ui/unit/d;->h(JI)I

    .line 114
    move-result v2

    .line 115
    new-instance v1, Landroidx/compose/foundation/layout/r6;

    .line 117
    invoke-direct {v1, v7, v3, v4}, Landroidx/compose/foundation/layout/r6;-><init>(Landroidx/compose/ui/layout/t2;II)V

    .line 120
    const/4 v6, 0x0

    .line 121
    const/4 v3, 0x0

    .line 122
    move-object v4, v1

    .line 123
    move v1, v5

    .line 124
    const/4 v5, 0x4

    .line 125
    move-object v0, p1

    .line 126
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 129
    move-result-object v0

    .line 130
    return-object v0
.end method

.method public ic(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;
    .locals 2
    .param p1    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/s6;->s:Landroidx/compose/foundation/layout/qa;

    .line 3
    new-instance v1, Landroidx/compose/foundation/layout/da;

    .line 5
    invoke-direct {v1, p1, v0}, Landroidx/compose/foundation/layout/da;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)V

    .line 8
    return-object v1
.end method

.method public lc()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/foundation/layout/n6;->lc()V

    .line 4
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->f1()V

    .line 11
    return-void
.end method

.method public final sc(Landroidx/compose/foundation/layout/qa;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/s6;->s:Landroidx/compose/foundation/layout/qa;

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/layout/s6;->s:Landroidx/compose/foundation/layout/qa;

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/s6;->lc()V

    .line 14
    :cond_0
    return-void
.end method
