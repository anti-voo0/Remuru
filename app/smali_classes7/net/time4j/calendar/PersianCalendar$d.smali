.class Lnet/time4j/calendar/PersianCalendar$d;
.super Ljava/lang/Object;
.source "PersianCalendar.java"

# interfaces
.implements Lnet/time4j/engine/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/PersianCalendar;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/engine/a0<",
        "Lnet/time4j/calendar/PersianCalendar;",
        "Lnet/time4j/calendar/i0;",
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

.method constructor <init>(Lnet/time4j/calendar/PersianCalendar$a;)V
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
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$d;->c(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/engine/q;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/PersianCalendar;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/PersianCalendar;->h:Lnet/time4j/calendar/o0;

    .line 3
    return-object p1
.end method

.method public c(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/PersianCalendar;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/PersianCalendar;->h:Lnet/time4j/calendar/o0;

    .line 3
    return-object p1
.end method

.method public e(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/calendar/i0;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/i0;->ANNO_PERSICO:Lnet/time4j/calendar/i0;

    .line 3
    return-object p1
.end method

.method public f(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/calendar/i0;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/i0;->ANNO_PERSICO:Lnet/time4j/calendar/i0;

    .line 3
    return-object p1
.end method

.method public bridge synthetic g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    check-cast p2, Lnet/time4j/calendar/i0;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/calendar/PersianCalendar$d;->j(Lnet/time4j/calendar/PersianCalendar;Lnet/time4j/calendar/i0;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic h(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    check-cast p2, Lnet/time4j/calendar/i0;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/calendar/PersianCalendar$d;->l(Lnet/time4j/calendar/PersianCalendar;Lnet/time4j/calendar/i0;Z)Lnet/time4j/calendar/PersianCalendar;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public i(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/calendar/i0;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Lnet/time4j/calendar/i0;->ANNO_PERSICO:Lnet/time4j/calendar/i0;

    .line 3
    return-object p1
.end method

.method public j(Lnet/time4j/calendar/PersianCalendar;Lnet/time4j/calendar/i0;)Z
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

.method public l(Lnet/time4j/calendar/PersianCalendar;Lnet/time4j/calendar/i0;Z)Lnet/time4j/calendar/PersianCalendar;
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    return-object p1

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 6
    const-string p2, "Missing era value."

    .line 8
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    throw p1
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$d;->i(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/calendar/i0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$d;->b(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/engine/q;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic u(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$d;->e(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/calendar/i0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic v(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/PersianCalendar;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/PersianCalendar$d;->f(Lnet/time4j/calendar/PersianCalendar;)Lnet/time4j/calendar/i0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
