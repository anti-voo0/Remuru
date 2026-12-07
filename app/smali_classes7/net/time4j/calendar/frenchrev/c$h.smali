.class Lnet/time4j/calendar/frenchrev/c$h;
.super Ljava/lang/Object;
.source "FrenchRepublicanCalendar.java"

# interfaces
.implements Lnet/time4j/engine/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/frenchrev/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/engine/a0<",
        "Lnet/time4j/calendar/frenchrev/c;",
        "Lnet/time4j/calendar/frenchrev/e;",
        ">;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Lnet/time4j/calendar/frenchrev/c$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/frenchrev/c$h;->c(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/engine/q;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/frenchrev/c;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/frenchrev/c;->p:Lnet/time4j/calendar/o0;

    .line 3
    return-object p1
.end method

.method public c(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/frenchrev/c;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/frenchrev/c;->p:Lnet/time4j/calendar/o0;

    .line 3
    return-object p1
.end method

.method public e(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/e;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/frenchrev/e;->FRUCTIDOR:Lnet/time4j/calendar/frenchrev/e;

    .line 3
    return-object p1
.end method

.method public f(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/e;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/frenchrev/e;->VENDEMIAIRE:Lnet/time4j/calendar/frenchrev/e;

    .line 3
    return-object p1
.end method

.method public bridge synthetic g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    check-cast p2, Lnet/time4j/calendar/frenchrev/e;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/frenchrev/c$h;->j(Lnet/time4j/calendar/frenchrev/c;Lnet/time4j/calendar/frenchrev/e;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic h(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    check-cast p2, Lnet/time4j/calendar/frenchrev/e;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/frenchrev/c$h;->l(Lnet/time4j/calendar/frenchrev/c;Lnet/time4j/calendar/frenchrev/e;Z)Lnet/time4j/calendar/frenchrev/c;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public i(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/e;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/calendar/frenchrev/c;->H0()Lnet/time4j/calendar/frenchrev/e;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j(Lnet/time4j/calendar/frenchrev/c;Lnet/time4j/calendar/frenchrev/e;)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    return p1
.end method

.method public l(Lnet/time4j/calendar/frenchrev/c;Lnet/time4j/calendar/frenchrev/e;Z)Lnet/time4j/calendar/frenchrev/c;
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    invoke-virtual {p1}, Lnet/time4j/calendar/frenchrev/c;->K0()Z

    .line 6
    move-result p3

    .line 7
    if-eqz p3, :cond_0

    .line 9
    invoke-static {p1}, Lnet/time4j/calendar/frenchrev/c;->u0(Lnet/time4j/calendar/frenchrev/c;)I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {p2}, Lnet/time4j/calendar/frenchrev/e;->d()I

    .line 16
    move-result p2

    .line 17
    const/16 p3, 0x1e

    .line 19
    invoke-static {p1, p2, p3}, Lnet/time4j/calendar/frenchrev/c;->S0(III)Lnet/time4j/calendar/frenchrev/c;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-static {p1}, Lnet/time4j/calendar/frenchrev/c;->u0(Lnet/time4j/calendar/frenchrev/c;)I

    .line 27
    move-result p3

    .line 28
    invoke-virtual {p1}, Lnet/time4j/calendar/frenchrev/c;->w()I

    .line 31
    move-result p1

    .line 32
    invoke-virtual {p2}, Lnet/time4j/calendar/frenchrev/e;->d()I

    .line 35
    move-result p2

    .line 36
    invoke-static {p3, p2, p1}, Lnet/time4j/calendar/frenchrev/c;->S0(III)Lnet/time4j/calendar/frenchrev/c;

    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 43
    const-string p2, "Missing republican month."

    .line 45
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p1
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/frenchrev/c$h;->i(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/e;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/frenchrev/c$h;->b(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/engine/q;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic u(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/frenchrev/c$h;->e(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/e;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic v(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/frenchrev/c;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/frenchrev/c$h;->f(Lnet/time4j/calendar/frenchrev/c;)Lnet/time4j/calendar/frenchrev/e;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
