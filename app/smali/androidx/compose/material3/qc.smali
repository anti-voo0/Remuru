.class public final Landroidx/compose/material3/qc;
.super Ljava/lang/Object;
.source "Tooltip.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/j5;


# annotations
.annotation build Landroidx/compose/material3/af;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\'\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/material3/qc;",
        "Landroidx/compose/ui/graphics/j5;",
        "Landroidx/compose/ui/unit/m;",
        "caretSize",
        "<init>",
        "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/graphics/y3;",
        "a",
        "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;",
        "b",
        "J",
        "()J",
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
.field private final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(J)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Landroidx/compose/material3/qc;->b:J

    return-void
.end method

.method public synthetic constructor <init>(JILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    .line 3
    sget-object p1, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    invoke-virtual {p1}, Landroidx/compose/material3/v80;->d()J

    move-result-wide p1

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/material3/qc;-><init>(J)V

    return-void
.end method

.method public synthetic constructor <init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/material3/qc;-><init>(J)V

    return-void
.end method


# virtual methods
.method public a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;
    .locals 3
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object p1

    .line 5
    iget-wide p2, p0, Landroidx/compose/material3/qc;->b:J

    .line 7
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/m;->p(J)F

    .line 10
    move-result p2

    .line 11
    invoke-interface {p4, p2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 14
    move-result p2

    .line 15
    iget-wide v0, p0, Landroidx/compose/material3/qc;->b:J

    .line 17
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/m;->m(J)F

    .line 20
    move-result p3

    .line 21
    invoke-interface {p4, p3}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 24
    move-result p3

    .line 25
    move-object p4, p1

    .line 26
    check-cast p4, Landroidx/compose/ui/graphics/v0;

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p4, v0, v0}, Landroidx/compose/ui/graphics/v0;->E(FF)V

    .line 32
    const/4 v1, 0x2

    .line 33
    int-to-float v1, v1

    .line 34
    div-float v2, p2, v1

    .line 36
    invoke-virtual {p4, v2, v0}, Landroidx/compose/ui/graphics/v0;->I(FF)V

    .line 39
    invoke-virtual {p4, v0, p3}, Landroidx/compose/ui/graphics/v0;->I(FF)V

    .line 42
    neg-float p2, p2

    .line 43
    div-float/2addr p2, v1

    .line 44
    invoke-virtual {p4, p2, v0}, Landroidx/compose/ui/graphics/v0;->I(FF)V

    .line 47
    invoke-virtual {p4}, Landroidx/compose/ui/graphics/v0;->close()V

    .line 50
    new-instance p2, Landroidx/compose/ui/graphics/y3$a;

    .line 52
    invoke-direct {p2, p1}, Landroidx/compose/ui/graphics/y3$a;-><init>(Landroidx/compose/ui/graphics/d4;)V

    .line 55
    return-object p2
.end method

.method public final b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/qc;->b:J

    .line 3
    return-wide v0
.end method
