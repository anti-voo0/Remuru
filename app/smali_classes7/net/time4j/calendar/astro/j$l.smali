.class Lnet/time4j/calendar/astro/j$l;
.super Ljava/lang/Object;
.source "SolarTime.java"

# interfaces
.implements Lnet/time4j/engine/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lnet/time4j/calendar/astro/j;->y()Lnet/time4j/engine/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/engine/o<",
        "Lnet/time4j/engine/h;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lnet/time4j/calendar/astro/j;


# direct methods
.method constructor <init>(Lnet/time4j/calendar/astro/j;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lnet/time4j/calendar/astro/j$l;->a:Lnet/time4j/calendar/astro/j;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Lnet/time4j/engine/h;)Z
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/astro/j$l;->a:Lnet/time4j/calendar/astro/j;

    .line 3
    invoke-static {v0}, Lnet/time4j/calendar/astro/j;->f(Lnet/time4j/calendar/astro/j;)D

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 10
    move-result-wide v0

    .line 11
    const-wide v2, 0x4050800000000000L    # 66.0

    .line 16
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Double;->compare(DD)I

    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    if-gez v0, :cond_0

    .line 23
    return v1

    .line 24
    :cond_0
    iget-object v0, p0, Lnet/time4j/calendar/astro/j$l;->a:Lnet/time4j/calendar/astro/j;

    .line 26
    invoke-static {v0, p1}, Lnet/time4j/calendar/astro/j;->b(Lnet/time4j/calendar/astro/j;Lnet/time4j/engine/h;)Lnet/time4j/engine/h;

    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lnet/time4j/calendar/astro/j;->S(Lnet/time4j/engine/h;)Lnet/time4j/l0;

    .line 33
    move-result-object v0

    .line 34
    iget-object v2, p0, Lnet/time4j/calendar/astro/j$l;->a:Lnet/time4j/calendar/astro/j;

    .line 36
    invoke-virtual {v2}, Lnet/time4j/calendar/astro/j;->v()Lnet/time4j/calendar/astro/j$p;

    .line 39
    move-result-object v3

    .line 40
    iget-object v2, p0, Lnet/time4j/calendar/astro/j$l;->a:Lnet/time4j/calendar/astro/j;

    .line 42
    invoke-static {v2}, Lnet/time4j/calendar/astro/j;->h(Lnet/time4j/calendar/astro/j;)D

    .line 45
    move-result-wide v9

    .line 46
    iget-object v2, p0, Lnet/time4j/calendar/astro/j$l;->a:Lnet/time4j/calendar/astro/j;

    .line 48
    invoke-static {v2}, Lnet/time4j/calendar/astro/j;->f(Lnet/time4j/calendar/astro/j;)D

    .line 51
    move-result-wide v5

    .line 52
    iget-object v2, p0, Lnet/time4j/calendar/astro/j$l;->a:Lnet/time4j/calendar/astro/j;

    .line 54
    invoke-static {v2}, Lnet/time4j/calendar/astro/j;->g(Lnet/time4j/calendar/astro/j;)D

    .line 57
    move-result-wide v7

    .line 58
    move-object v4, p1

    .line 59
    invoke-interface/range {v3 .. v10}, Lnet/time4j/calendar/astro/j$p;->a(Lnet/time4j/engine/h;DDD)Lnet/time4j/d0;

    .line 62
    move-result-object p1

    .line 63
    iget-object v2, p0, Lnet/time4j/calendar/astro/j$l;->a:Lnet/time4j/calendar/astro/j;

    .line 65
    invoke-static {v2}, Lnet/time4j/calendar/astro/j;->f(Lnet/time4j/calendar/astro/j;)D

    .line 68
    move-result-wide v5

    .line 69
    iget-object v2, p0, Lnet/time4j/calendar/astro/j$l;->a:Lnet/time4j/calendar/astro/j;

    .line 71
    invoke-static {v2}, Lnet/time4j/calendar/astro/j;->g(Lnet/time4j/calendar/astro/j;)D

    .line 74
    move-result-wide v7

    .line 75
    invoke-interface/range {v3 .. v10}, Lnet/time4j/calendar/astro/j$p;->d(Lnet/time4j/engine/h;DDD)Lnet/time4j/d0;

    .line 78
    move-result-object v2

    .line 79
    if-nez p1, :cond_2

    .line 81
    if-eqz v2, :cond_1

    .line 83
    goto :goto_0

    .line 84
    :cond_1
    iget-object p1, p0, Lnet/time4j/calendar/astro/j$l;->a:Lnet/time4j/calendar/astro/j;

    .line 86
    invoke-virtual {p1, v0}, Lnet/time4j/calendar/astro/j;->w(Lnet/time4j/l0;)D

    .line 89
    move-result-wide v2

    .line 90
    const-wide v4, 0x4056800000000000L    # 90.0

    .line 95
    sub-double/2addr v4, v9

    .line 96
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Double;->compare(DD)I

    .line 99
    move-result p1

    .line 100
    if-lez p1, :cond_2

    .line 102
    const/4 p1, 0x1

    .line 103
    return p1

    .line 104
    :cond_2
    :goto_0
    return v1
.end method

.method public bridge synthetic test(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/h;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/astro/j$l;->a(Lnet/time4j/engine/h;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method
