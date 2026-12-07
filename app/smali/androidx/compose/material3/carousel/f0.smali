.class public final Landroidx/compose/material3/carousel/f0;
.super Landroidx/compose/foundation/pager/o1;
.source "CarouselState.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/carousel/f0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR.\u0010\u0011\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u00060\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/material3/carousel/f0;",
        "Landroidx/compose/foundation/pager/o1;",
        "",
        "currentPage",
        "",
        "currentPageOffsetFraction",
        "Lkotlin/Function0;",
        "updatedPageCount",
        "<init>",
        "(IFLkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/runtime/e5;",
        "Q",
        "Landroidx/compose/runtime/e5;",
        "h1",
        "()Landroidx/compose/runtime/e5;",
        "i1",
        "(Landroidx/compose/runtime/e5;)V",
        "pageCountState",
        "d0",
        "()I",
        "pageCount",
        "R",
        "a",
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
.field public static final R:Landroidx/compose/material3/carousel/f0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final S:I

.field private static final T:Landroidx/compose/runtime/saveable/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/material3/carousel/f0;",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private Q:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/carousel/f0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/carousel/f0;->R:Landroidx/compose/material3/carousel/f0$a;

    .line 8
    new-instance v0, Landroidx/compose/material3/carousel/d0;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/material3/carousel/e0;

    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/b;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/compose/material3/carousel/f0;->T:Landroidx/compose/runtime/saveable/d0;

    .line 24
    return-void
.end method

.method public constructor <init>(IFLkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IF",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/pager/o1;-><init>(IFLandroidx/compose/foundation/lazy/layout/h3;)V

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-static {p3, v0, p1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Landroidx/compose/material3/carousel/f0;->Q:Landroidx/compose/runtime/e5;

    .line 12
    return-void
.end method

.method public static synthetic a1(Ljava/util/List;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/carousel/f0;->f1(Ljava/util/List;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b1(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/carousel/f0;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/carousel/f0;->d1(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/carousel/f0;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c1(Ljava/util/List;)Landroidx/compose/material3/carousel/f0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/carousel/f0;->e1(Ljava/util/List;)Landroidx/compose/material3/carousel/f0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d1(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/carousel/f0;)Ljava/util/List;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->M()F

    .line 12
    move-result v0

    .line 13
    const/high16 v1, -0x41000000    # -0.5f

    .line 15
    const/high16 v2, 0x3f000000    # 0.5f

    .line 17
    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 24
    move-result-object v0

    .line 25
    iget-object p1, p1, Landroidx/compose/material3/carousel/f0;->Q:Landroidx/compose/runtime/e5;

    .line 27
    invoke-interface {p1}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    filled-new-array {p0, v0, p1}, [Ljava/lang/Object;

    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method private static final e1(Ljava/util/List;)Landroidx/compose/material3/carousel/f0;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/carousel/f0;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    move-result-object v1

    .line 8
    const-string v2, "null cannot be cast to non-null type kotlin.Int"

    .line 10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    check-cast v1, Ljava/lang/Integer;

    .line 15
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    const-string v3, "null cannot be cast to non-null type kotlin.Float"

    .line 26
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    check-cast v2, Ljava/lang/Float;

    .line 31
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 34
    move-result v2

    .line 35
    new-instance v3, Landroidx/compose/material3/carousel/c0;

    .line 37
    invoke-direct {v3, p0}, Landroidx/compose/material3/carousel/c0;-><init>(Ljava/util/List;)V

    .line 40
    invoke-direct {v0, v1, v2, v3}, Landroidx/compose/material3/carousel/f0;-><init>(IFLkotlin/jvm/functions/Function0;)V

    .line 43
    return-object v0
.end method

.method private static final f1(Ljava/util/List;)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    move-result-object p0

    .line 6
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 8
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    check-cast p0, Ljava/lang/Integer;

    .line 13
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static final synthetic g1()Landroidx/compose/runtime/saveable/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/carousel/f0;->T:Landroidx/compose/runtime/saveable/d0;

    .line 3
    return-object v0
.end method


# virtual methods
.method public d0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/f0;->Q:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 9
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Number;

    .line 15
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public final h1()Landroidx/compose/runtime/e5;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/f0;->Q:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final i1(Landroidx/compose/runtime/e5;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/e5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/carousel/f0;->Q:Landroidx/compose/runtime/e5;

    .line 3
    return-void
.end method
