.class public Lnet/time4j/calendar/service/k;
.super Lnet/time4j/calendar/service/i;
.source "StdWeekdayElement.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lnet/time4j/engine/r<",
        "TT;>;>",
        "Lnet/time4j/calendar/service/i<",
        "Lnet/time4j/g1;",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x12d253f0081cd28L


# instance fields
.field private final transient h:Lnet/time4j/i1;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Lnet/time4j/i1;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lnet/time4j/i1;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/g1;

    .line 3
    const/16 v1, 0x45

    .line 5
    const-string v2, "DAY_OF_WEEK"

    .line 7
    invoke-direct {p0, v2, p1, v0, v1}, Lnet/time4j/calendar/service/i;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;C)V

    .line 10
    iput-object p2, p0, Lnet/time4j/calendar/service/k;->h:Lnet/time4j/i1;

    .line 12
    return-void
.end method


# virtual methods
.method public F0(Lnet/time4j/engine/p;Lnet/time4j/engine/p;)I
    .locals 1

    .prologue
    .line 1
    invoke-interface {p1, p0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lnet/time4j/g1;

    .line 7
    iget-object v0, p0, Lnet/time4j/calendar/service/k;->h:Lnet/time4j/i1;

    .line 9
    invoke-virtual {p1, v0}, Lnet/time4j/g1;->e(Lnet/time4j/i1;)I

    .line 12
    move-result p1

    .line 13
    invoke-interface {p2, p0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Lnet/time4j/g1;

    .line 19
    iget-object v0, p0, Lnet/time4j/calendar/service/k;->h:Lnet/time4j/i1;

    .line 21
    invoke-virtual {p2, v0}, Lnet/time4j/g1;->e(Lnet/time4j/i1;)I

    .line 24
    move-result p2

    .line 25
    if-ge p1, p2, :cond_0

    .line 27
    const/4 p1, -0x1

    .line 28
    return p1

    .line 29
    :cond_0
    if-ne p1, p2, :cond_1

    .line 31
    const/4 p1, 0x0

    .line 32
    return p1

    .line 33
    :cond_1
    const/4 p1, 0x1

    .line 34
    return p1
.end method

.method public bridge synthetic R()Ljava/lang/Enum;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/service/k;->k0()Lnet/time4j/g1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic V()Ljava/lang/Enum;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/service/k;->l0()Lnet/time4j/g1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic X(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/g1;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/service/k;->m0(Lnet/time4j/g1;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic Y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/service/k;->l0()Lnet/time4j/g1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/p;

    .line 3
    check-cast p2, Lnet/time4j/engine/p;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/service/k;->F0(Lnet/time4j/engine/p;Lnet/time4j/engine/p;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic d0(Ljava/lang/Enum;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/g1;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/service/k;->m0(Lnet/time4j/g1;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public k0()Lnet/time4j/g1;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/service/k;->h:Lnet/time4j/i1;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/i1;->f()Lnet/time4j/g1;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x6

    .line 8
    invoke-virtual {v0, v1}, Lnet/time4j/g1;->i(I)Lnet/time4j/g1;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public l0()Lnet/time4j/g1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/service/k;->h:Lnet/time4j/i1;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/i1;->f()Lnet/time4j/g1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m0(Lnet/time4j/g1;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/service/k;->h:Lnet/time4j/i1;

    .line 3
    invoke-virtual {p1, v0}, Lnet/time4j/g1;->e(Lnet/time4j/i1;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/service/k;->k0()Lnet/time4j/g1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
