.class final Lnet/time4j/j1;
.super Lnet/time4j/a;
.source "YOWElement.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/j1$b;,
        Lnet/time4j/j1$c;,
        Lnet/time4j/j1$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/a<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# static fields
.field private static final f:Lnet/time4j/engine/o0;

.field static final g:Lnet/time4j/j1;

.field private static final serialVersionUID:J = -0x5fdba1420201c0f4L


# instance fields
.field private final transient d:Lnet/time4j/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/q<",
            "Lnet/time4j/l0;",
            ">;"
        }
    .end annotation
.end field

.field private final transient e:Lnet/time4j/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/q<",
            "Lnet/time4j/l0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/j1$c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lnet/time4j/j1;->f:Lnet/time4j/engine/o0;

    .line 8
    new-instance v0, Lnet/time4j/j1;

    .line 10
    const-string v1, "YEAR_OF_WEEKDATE"

    .line 12
    invoke-direct {v0, v1}, Lnet/time4j/j1;-><init>(Ljava/lang/String;)V

    .line 15
    sput-object v0, Lnet/time4j/j1;->g:Lnet/time4j/j1;

    .line 17
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lnet/time4j/a;-><init>(Ljava/lang/String;)V

    .line 4
    new-instance p1, Lnet/time4j/j1$d;

    .line 6
    const-wide/16 v0, -0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {p1, v0, v1, v2}, Lnet/time4j/j1$d;-><init>(JLnet/time4j/j1$a;)V

    .line 12
    iput-object p1, p0, Lnet/time4j/j1;->d:Lnet/time4j/q;

    .line 14
    new-instance p1, Lnet/time4j/j1$d;

    .line 16
    const-wide/16 v0, 0x1

    .line 18
    invoke-direct {p1, v0, v1, v2}, Lnet/time4j/j1$d;-><init>(JLnet/time4j/j1$a;)V

    .line 21
    iput-object p1, p0, Lnet/time4j/j1;->e:Lnet/time4j/q;

    .line 23
    return-void
.end method

.method static synthetic P(Lnet/time4j/l0;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lnet/time4j/j1;->e0(Lnet/time4j/l0;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic Q(Lnet/time4j/l0;I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/j1;->c0(Lnet/time4j/l0;I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic R(Lnet/time4j/l0;I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/j1;->d0(Lnet/time4j/l0;I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic V(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lnet/time4j/j1;->b0(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static W(Ljava/lang/Class;)Lnet/time4j/engine/a0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lnet/time4j/engine/r<",
            "TT;>;>(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lnet/time4j/engine/a0<",
            "TT;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p0, Lnet/time4j/j1$b;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-object p0
.end method

.method private static b0(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0, v0}, Lnet/time4j/base/b;->c(III)I

    .line 5
    move-result p0

    .line 6
    invoke-static {p0}, Lnet/time4j/g1;->k(I)Lnet/time4j/g1;

    .line 9
    move-result-object p0

    .line 10
    sget-object v0, Lnet/time4j/i1;->q:Lnet/time4j/i1;

    .line 12
    invoke-virtual {p0, v0}, Lnet/time4j/g1;->e(Lnet/time4j/i1;)I

    .line 15
    move-result p0

    .line 16
    invoke-virtual {v0}, Lnet/time4j/i1;->h()I

    .line 19
    move-result v0

    .line 20
    rsub-int/lit8 v0, v0, 0x8

    .line 22
    if-gt p0, v0, :cond_0

    .line 24
    rsub-int/lit8 p0, p0, 0x2

    .line 26
    return p0

    .line 27
    :cond_0
    rsub-int/lit8 p0, p0, 0x9

    .line 29
    return p0
.end method

.method private static c0(Lnet/time4j/l0;I)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/l0;->l()I

    .line 4
    move-result p0

    .line 5
    add-int/2addr p0, p1

    .line 6
    invoke-static {p0}, Lnet/time4j/j1;->b0(I)I

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static d0(Lnet/time4j/l0;I)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/l0;->l()I

    .line 4
    move-result p0

    .line 5
    add-int/2addr p0, p1

    .line 6
    invoke-static {p0}, Lnet/time4j/base/b;->e(I)Z

    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_0

    .line 12
    const/16 p0, 0x16e

    .line 14
    return p0

    .line 15
    :cond_0
    const/16 p0, 0x16d

    .line 17
    return p0
.end method

.method private static e0(Lnet/time4j/l0;)I
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/l0;->j1()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lnet/time4j/l0;->l()I

    .line 8
    move-result v1

    .line 9
    invoke-static {v1}, Lnet/time4j/j1;->b0(I)I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x7

    .line 14
    const/4 v3, 0x1

    .line 15
    if-gt v1, v0, :cond_1

    .line 17
    invoke-static {v0, v1, v2, v3}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 20
    move-result v1

    .line 21
    const/16 v2, 0x35

    .line 23
    if-lt v1, v2, :cond_0

    .line 25
    invoke-virtual {p0}, Lnet/time4j/l0;->l()I

    .line 28
    move-result v2

    .line 29
    add-int/2addr v2, v3

    .line 30
    invoke-static {v2}, Lnet/time4j/j1;->b0(I)I

    .line 33
    move-result v2

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-static {p0, v4}, Lnet/time4j/j1;->d0(Lnet/time4j/l0;I)I

    .line 38
    move-result p0

    .line 39
    add-int/2addr v2, p0

    .line 40
    if-gt v2, v0, :cond_0

    .line 42
    return v3

    .line 43
    :cond_0
    return v1

    .line 44
    :cond_1
    invoke-virtual {p0}, Lnet/time4j/l0;->l()I

    .line 47
    move-result v1

    .line 48
    const/4 v4, -0x1

    .line 49
    add-int/2addr v1, v4

    .line 50
    invoke-static {v1}, Lnet/time4j/j1;->b0(I)I

    .line 53
    move-result v1

    .line 54
    invoke-static {p0, v4}, Lnet/time4j/j1;->d0(Lnet/time4j/l0;I)I

    .line 57
    move-result p0

    .line 58
    add-int/2addr v0, p0

    .line 59
    sub-int/2addr v0, v1

    .line 60
    div-int/2addr v0, v2

    .line 61
    add-int/2addr v0, v3

    .line 62
    return v0
.end method

.method static g0()Lnet/time4j/engine/o0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lnet/time4j/engine/r<",
            "TT;>;>()",
            "Lnet/time4j/engine/o0<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/j1;->f:Lnet/time4j/engine/o0;

    .line 3
    return-object v0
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
    sget-object v0, Lnet/time4j/j1;->g:Lnet/time4j/j1;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected K()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public Y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/l0;->g:Ljava/lang/Integer;

    .line 3
    return-object v0
.end method

.method public Z()Ljava/lang/Integer;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/l0;->h:Ljava/lang/Integer;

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

.method public a0()Ljava/lang/Integer;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/l0;->g:Ljava/lang/Integer;

    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Ljava/lang/Integer;

    .line 3
    return-object v0
.end method

.method public i()Lnet/time4j/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/q<",
            "Lnet/time4j/l0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/j1;->d:Lnet/time4j/q;

    .line 3
    return-object v0
.end method

.method public l()C
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x59

    .line 3
    return v0
.end method

.method public m()Lnet/time4j/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/q<",
            "Lnet/time4j/l0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/j1;->e:Lnet/time4j/q;

    .line 3
    return-object v0
.end method

.method public s0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/l0;->h:Ljava/lang/Integer;

    .line 3
    return-object v0
.end method
