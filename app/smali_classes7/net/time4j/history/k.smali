.class final Lnet/time4j/history/k;
.super Lnet/time4j/format/d;
.source "HistoricEraElement.java"

# interfaces
.implements Lnet/time4j/format/v;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/history/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/format/d<",
        "Lnet/time4j/history/j;",
        ">;",
        "Lnet/time4j/format/v<",
        "Lnet/time4j/history/j;",
        ">;"
    }
.end annotation


# static fields
.field private static final b:Ljava/util/Locale;

.field private static final serialVersionUID:J = 0x482c0196e2afe7feL


# instance fields
.field private final history:Lnet/time4j/history/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/util/Locale;

    .line 3
    const-string v1, "la"

    .line 5
    invoke-direct {v0, v1}, Ljava/util/Locale;-><init>(Ljava/lang/String;)V

    .line 8
    sput-object v0, Lnet/time4j/history/k;->b:Ljava/util/Locale;

    .line 10
    return-void
.end method

.method constructor <init>(Lnet/time4j/history/d;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "ERA"

    .line 3
    invoke-direct {p0, v0}, Lnet/time4j/engine/e;-><init>(Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Lnet/time4j/history/k;->history:Lnet/time4j/history/d;

    .line 8
    return-void
.end method

.method private L(Lnet/time4j/engine/d;)Lnet/time4j/format/u;
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 3
    sget-object v1, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 5
    invoke-interface {p1, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lnet/time4j/format/x;

    .line 11
    sget-object v2, Lnet/time4j/history/internal/a;->c:Lnet/time4j/engine/c;

    .line 13
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 15
    invoke-interface {p1, v2, v3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljava/lang/Boolean;

    .line 21
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    move-result v2

    .line 25
    const-class v4, Lnet/time4j/history/j;

    .line 27
    const-string v5, "a"

    .line 29
    const-string v6, "w"

    .line 31
    if-eqz v2, :cond_1

    .line 33
    const-string p1, "historic"

    .line 35
    sget-object v2, Lnet/time4j/history/k;->b:Ljava/util/Locale;

    .line 37
    invoke-static {p1, v2}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 40
    move-result-object p1

    .line 41
    if-ne v0, v1, :cond_0

    .line 43
    move-object v5, v6

    .line 44
    :cond_0
    filled-new-array {v5}, [Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {p1, v1, v4, v0}, Lnet/time4j/format/b;->p(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/String;)Lnet/time4j/format/u;

    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_1
    sget-object v2, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 59
    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 61
    invoke-interface {p1, v2, v7}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Ljava/util/Locale;

    .line 67
    invoke-static {v2}, Lnet/time4j/format/b;->f(Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 70
    move-result-object v2

    .line 71
    sget-object v7, Lnet/time4j/history/internal/a;->b:Lnet/time4j/engine/c;

    .line 73
    invoke-interface {p1, v7, v3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Ljava/lang/Boolean;

    .line 79
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_3

    .line 85
    if-ne v0, v1, :cond_2

    .line 87
    move-object v5, v6

    .line 88
    :cond_2
    const-string p1, "alt"

    .line 90
    filled-new-array {v5, p1}, [Ljava/lang/String;

    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v2, v0, v4, p1}, Lnet/time4j/format/b;->p(Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/String;)Lnet/time4j/format/u;

    .line 104
    move-result-object p1

    .line 105
    return-object p1

    .line 106
    :cond_3
    invoke-virtual {v2, v0}, Lnet/time4j/format/b;->c(Lnet/time4j/format/x;)Lnet/time4j/format/u;

    .line 109
    move-result-object p1

    .line 110
    return-object p1
.end method

.method private readResolve()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/ObjectStreamException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/k;->history:Lnet/time4j/history/d;

    .line 3
    invoke-virtual {v0}, Lnet/time4j/history/d;->i()Lnet/time4j/engine/q;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method protected A(Lnet/time4j/engine/e;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/e<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/k;->history:Lnet/time4j/history/d;

    .line 3
    check-cast p1, Lnet/time4j/history/k;

    .line 5
    iget-object p1, p1, Lnet/time4j/history/k;->history:Lnet/time4j/history/d;

    .line 7
    invoke-virtual {v0, p1}, Lnet/time4j/history/d;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public J0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lnet/time4j/history/k;->L(Lnet/time4j/engine/d;)Lnet/time4j/format/u;

    .line 4
    move-result-object p3

    .line 5
    invoke-interface {p1, p0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/Enum;

    .line 11
    invoke-virtual {p3, p1}, Lnet/time4j/format/u;->g(Ljava/lang/Enum;)Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 18
    return-void
.end method

.method public N()Lnet/time4j/history/j;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/j;->AD:Lnet/time4j/history/j;

    .line 3
    return-object v0
.end method

.method public P()Lnet/time4j/history/j;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/j;->BC:Lnet/time4j/history/j;

    .line 3
    return-object v0
.end method

.method public Q(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/history/j;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lnet/time4j/history/k;->L(Lnet/time4j/engine/d;)Lnet/time4j/format/u;

    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lnet/time4j/history/j;

    .line 7
    invoke-virtual {v0, p1, p2, v1, p3}, Lnet/time4j/format/u;->d(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/lang/Class;Lnet/time4j/engine/d;)Ljava/lang/Enum;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lnet/time4j/history/j;

    .line 13
    return-object p1
.end method

.method public Y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/j;->BC:Lnet/time4j/history/j;

    .line 3
    return-object v0
.end method

.method public Z0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public getType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lnet/time4j/history/j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/history/j;

    .line 3
    return-object v0
.end method

.method public l()C
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x47

    .line 3
    return v0
.end method

.method public s0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method protected y(Lnet/time4j/engine/x;)Lnet/time4j/engine/a0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lnet/time4j/engine/r<",
            "TT;>;>(",
            "Lnet/time4j/engine/x<",
            "TT;>;)",
            "Lnet/time4j/engine/a0<",
            "TT;",
            "Lnet/time4j/history/j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/l0;->p:Lnet/time4j/f;

    .line 3
    invoke-virtual {p1, v0}, Lnet/time4j/engine/x;->R(Lnet/time4j/engine/q;)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    new-instance p1, Lnet/time4j/history/k$a;

    .line 11
    iget-object v0, p0, Lnet/time4j/history/k;->history:Lnet/time4j/history/d;

    .line 13
    invoke-direct {p1, v0}, Lnet/time4j/history/k$a;-><init>(Lnet/time4j/history/d;)V

    .line 16
    return-object p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return-object p1
.end method

.method public y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/j;->AD:Lnet/time4j/history/j;

    .line 3
    return-object v0
.end method

.method public bridge synthetic z(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/history/k;->Q(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Lnet/time4j/history/j;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
