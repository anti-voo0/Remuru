.class final Landroidx/compose/material/kd;
.super Ljava/lang/Object;
.source "InteractiveComponentSize.kt"

# interfaces
.implements Landroidx/compose/ui/layout/t0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J#\u0010\u000c\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/compose/material/kd;",
        "Landroidx/compose/ui/layout/t0;",
        "Landroidx/compose/ui/unit/m;",
        "size",
        "<init>",
        "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "a",
        "J",
        "b",
        "()J",
        "material"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:J


# direct methods
.method private constructor <init>(J)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Landroidx/compose/material/kd;->a:J

    return-void
.end method

.method public synthetic constructor <init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/material/kd;-><init>(J)V

    return-void
.end method

.method public static synthetic a(ILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/kd;->c(ILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(ILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 4
    move-result v0

    .line 5
    sub-int/2addr p0, v0

    .line 6
    int-to-float p0, p0

    .line 7
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    div-float/2addr p0, v0

    .line 10
    invoke-static {p0}, Lkotlin/math/MathKt;->L0(F)I

    .line 13
    move-result v3

    .line 14
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 17
    move-result p0

    .line 18
    sub-int/2addr p2, p0

    .line 19
    int-to-float p0, p2

    .line 20
    div-float/2addr p0, v0

    .line 21
    invoke-static {p0}, Lkotlin/math/MathKt;->L0(F)I

    .line 24
    move-result v4

    .line 25
    const/4 v6, 0x4

    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    move-object v2, p1

    .line 29
    move-object v1, p3

    .line 30
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    return-object p0
.end method


# virtual methods
.method public final b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/kd;->a:J

    .line 3
    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/material/kd;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/material/kd;

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-nez p1, :cond_1

    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_1
    iget-wide v0, p0, Landroidx/compose/material/kd;->a:J

    .line 15
    iget-wide v2, p1, Landroidx/compose/material/kd;->a:J

    .line 17
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/unit/m;->l(JJ)Z

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/kd;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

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
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 8
    move-result p3

    .line 9
    iget-wide v0, p0, Landroidx/compose/material/kd;->a:J

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/m;->p(J)F

    .line 14
    move-result p4

    .line 15
    invoke-interface {p1, p4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 18
    move-result p4

    .line 19
    invoke-static {p3, p4}, Ljava/lang/Math;->max(II)I

    .line 22
    move-result v1

    .line 23
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 26
    move-result p3

    .line 27
    iget-wide v2, p0, Landroidx/compose/material/kd;->a:J

    .line 29
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/m;->m(J)F

    .line 32
    move-result p4

    .line 33
    invoke-interface {p1, p4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 36
    move-result p4

    .line 37
    invoke-static {p3, p4}, Ljava/lang/Math;->max(II)I

    .line 40
    move-result v2

    .line 41
    new-instance v4, Landroidx/compose/material/jd;

    .line 43
    invoke-direct {v4, v1, p2, v2}, Landroidx/compose/material/jd;-><init>(ILandroidx/compose/ui/layout/t2;I)V

    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v5, 0x4

    .line 49
    move-object v0, p1

    .line 50
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 53
    move-result-object p1

    .line 54
    return-object p1
.end method
