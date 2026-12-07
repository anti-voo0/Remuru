.class Lcom/google/common/collect/z7;
.super Ljava/util/AbstractMap;
.source "MapMakerInternalMap.java"

# interfaces
.implements Ljava/util/concurrent/ConcurrentMap;
.implements Ljava/io/Serializable;


# annotations
.annotation build Lcom/google/common/annotations/c;
.end annotation

.annotation build Lcom/google/common/annotations/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/common/collect/z7$k;,
        Lcom/google/common/collect/z7$n;,
        Lcom/google/common/collect/z7$p;,
        Lcom/google/common/collect/z7$s;,
        Lcom/google/common/collect/z7$u;,
        Lcom/google/common/collect/z7$b0;,
        Lcom/google/common/collect/z7$d0;,
        Lcom/google/common/collect/z7$q;,
        Lcom/google/common/collect/z7$z;,
        Lcom/google/common/collect/z7$g0;,
        Lcom/google/common/collect/z7$j;,
        Lcom/google/common/collect/z7$m;,
        Lcom/google/common/collect/z7$y;,
        Lcom/google/common/collect/z7$h;,
        Lcom/google/common/collect/z7$o;,
        Lcom/google/common/collect/z7$b;,
        Lcom/google/common/collect/z7$g;,
        Lcom/google/common/collect/z7$i0;,
        Lcom/google/common/collect/z7$x;,
        Lcom/google/common/collect/z7$l;,
        Lcom/google/common/collect/z7$i;,
        Lcom/google/common/collect/z7$e;,
        Lcom/google/common/collect/z7$a0;,
        Lcom/google/common/collect/z7$e0;,
        Lcom/google/common/collect/z7$c0;,
        Lcom/google/common/collect/z7$r;,
        Lcom/google/common/collect/z7$v;,
        Lcom/google/common/collect/z7$t;,
        Lcom/google/common/collect/z7$h0;,
        Lcom/google/common/collect/z7$f;,
        Lcom/google/common/collect/z7$d;,
        Lcom/google/common/collect/z7$f0;,
        Lcom/google/common/collect/z7$w;,
        Lcom/google/common/collect/z7$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        "E::",
        "Lcom/google/common/collect/z7$j<",
        "TK;TV;TE;>;S:",
        "Lcom/google/common/collect/z7$n<",
        "TK;TV;TE;TS;>;>",
        "Ljava/util/AbstractMap<",
        "TK;TV;>;",
        "Ljava/util/concurrent/ConcurrentMap<",
        "TK;TV;>;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field static final j:I = 0x40000000

.field static final k:I = 0x10000

.field static final l:I = 0x3

.field static final m:I = 0x3f

.field static final n:I = 0x10

.field static final o:Lcom/google/common/collect/z7$g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/z7$g0<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Lcom/google/common/collect/z7$f;",
            ">;"
        }
    .end annotation
.end field

.field private static final p:J = 0x5L


# instance fields
.field final transient a:I

.field final transient b:I

.field final transient c:[Lcom/google/common/collect/z7$n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/google/common/collect/z7$n<",
            "TK;TV;TE;TS;>;"
        }
    .end annotation
.end field

.field final d:I

.field final e:Lcom/google/common/base/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/m<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final transient f:Lcom/google/common/collect/z7$k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/z7$k<",
            "TK;TV;TE;TS;>;"
        }
    .end annotation
.end field

.field transient g:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "TK;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation runtime Lz5/b;
    .end annotation
.end field

.field transient h:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "TV;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation runtime Lz5/b;
    .end annotation
.end field

.field transient i:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation runtime Lz5/b;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/collect/z7$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/google/common/collect/z7;->o:Lcom/google/common/collect/z7$g0;

    .line 8
    return-void
.end method

.method private constructor <init>(Lcom/google/common/collect/y7;Lcom/google/common/collect/z7$k;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "builder",
            "entryHelper"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/collect/y7;",
            "Lcom/google/common/collect/z7$k<",
            "TK;TV;TE;TS;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/AbstractMap;-><init>()V

    .line 4
    invoke-virtual {p1}, Lcom/google/common/collect/y7;->b()I

    .line 7
    move-result v0

    .line 8
    const/high16 v1, 0x10000

    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/google/common/collect/z7;->d:I

    .line 16
    invoke-virtual {p1}, Lcom/google/common/collect/y7;->d()Lcom/google/common/base/m;

    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/google/common/collect/z7;->e:Lcom/google/common/base/m;

    .line 22
    iput-object p2, p0, Lcom/google/common/collect/z7;->f:Lcom/google/common/collect/z7$k;

    .line 24
    invoke-virtual {p1}, Lcom/google/common/collect/y7;->c()I

    .line 27
    move-result p1

    .line 28
    const/high16 p2, 0x40000000    # 2.0f

    .line 30
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 33
    move-result p1

    .line 34
    const/4 p2, 0x0

    .line 35
    const/4 v0, 0x1

    .line 36
    move v2, p2

    .line 37
    move v1, v0

    .line 38
    :goto_0
    iget v3, p0, Lcom/google/common/collect/z7;->d:I

    .line 40
    if-ge v1, v3, :cond_0

    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 44
    shl-int/lit8 v1, v1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    rsub-int/lit8 v2, v2, 0x20

    .line 49
    iput v2, p0, Lcom/google/common/collect/z7;->b:I

    .line 51
    add-int/lit8 v2, v1, -0x1

    .line 53
    iput v2, p0, Lcom/google/common/collect/z7;->a:I

    .line 55
    new-array v2, v1, [Lcom/google/common/collect/z7$n;

    .line 57
    iput-object v2, p0, Lcom/google/common/collect/z7;->c:[Lcom/google/common/collect/z7$n;

    .line 59
    div-int v2, p1, v1

    .line 61
    mul-int/2addr v1, v2

    .line 62
    if-ge v1, p1, :cond_1

    .line 64
    add-int/lit8 v2, v2, 0x1

    .line 66
    :cond_1
    :goto_1
    if-ge v0, v2, :cond_2

    .line 68
    shl-int/lit8 v0, v0, 0x1

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    :goto_2
    iget-object p1, p0, Lcom/google/common/collect/z7;->c:[Lcom/google/common/collect/z7$n;

    .line 73
    array-length v1, p1

    .line 74
    if-ge p2, v1, :cond_3

    .line 76
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->c(I)Lcom/google/common/collect/z7$n;

    .line 79
    move-result-object v1

    .line 80
    aput-object v1, p1, p2

    .line 82
    add-int/lit8 p2, p2, 0x1

    .line 84
    goto :goto_2

    .line 85
    :cond_3
    return-void
.end method

.method static b(Lcom/google/common/collect/y7;)Lcom/google/common/collect/z7;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "builder"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/common/collect/y7;",
            ")",
            "Lcom/google/common/collect/z7<",
            "TK;TV;+",
            "Lcom/google/common/collect/z7$j<",
            "TK;TV;*>;*>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->e()Lcom/google/common/collect/z7$p;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/google/common/collect/z7$p;->STRONG:Lcom/google/common/collect/z7$p;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->f()Lcom/google/common/collect/z7$p;

    .line 12
    move-result-object v0

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    new-instance v0, Lcom/google/common/collect/z7;

    .line 17
    invoke-static {}, Lcom/google/common/collect/z7$s$a;->h()Lcom/google/common/collect/z7$s$a;

    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, p0, v1}, Lcom/google/common/collect/z7;-><init>(Lcom/google/common/collect/y7;Lcom/google/common/collect/z7$k;)V

    .line 24
    return-object v0

    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->e()Lcom/google/common/collect/z7$p;

    .line 28
    move-result-object v0

    .line 29
    if-ne v0, v1, :cond_1

    .line 31
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->f()Lcom/google/common/collect/z7$p;

    .line 34
    move-result-object v0

    .line 35
    sget-object v2, Lcom/google/common/collect/z7$p;->WEAK:Lcom/google/common/collect/z7$p;

    .line 37
    if-ne v0, v2, :cond_1

    .line 39
    new-instance v0, Lcom/google/common/collect/z7;

    .line 41
    invoke-static {}, Lcom/google/common/collect/z7$u$a;->h()Lcom/google/common/collect/z7$u$a;

    .line 44
    move-result-object v1

    .line 45
    invoke-direct {v0, p0, v1}, Lcom/google/common/collect/z7;-><init>(Lcom/google/common/collect/y7;Lcom/google/common/collect/z7$k;)V

    .line 48
    return-object v0

    .line 49
    :cond_1
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->e()Lcom/google/common/collect/z7$p;

    .line 52
    move-result-object v0

    .line 53
    sget-object v2, Lcom/google/common/collect/z7$p;->WEAK:Lcom/google/common/collect/z7$p;

    .line 55
    if-ne v0, v2, :cond_2

    .line 57
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->f()Lcom/google/common/collect/z7$p;

    .line 60
    move-result-object v0

    .line 61
    if-ne v0, v1, :cond_2

    .line 63
    new-instance v0, Lcom/google/common/collect/z7;

    .line 65
    invoke-static {}, Lcom/google/common/collect/z7$b0$a;->h()Lcom/google/common/collect/z7$b0$a;

    .line 68
    move-result-object v1

    .line 69
    invoke-direct {v0, p0, v1}, Lcom/google/common/collect/z7;-><init>(Lcom/google/common/collect/y7;Lcom/google/common/collect/z7$k;)V

    .line 72
    return-object v0

    .line 73
    :cond_2
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->e()Lcom/google/common/collect/z7$p;

    .line 76
    move-result-object v0

    .line 77
    if-ne v0, v2, :cond_3

    .line 79
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->f()Lcom/google/common/collect/z7$p;

    .line 82
    move-result-object v0

    .line 83
    if-ne v0, v2, :cond_3

    .line 85
    new-instance v0, Lcom/google/common/collect/z7;

    .line 87
    invoke-static {}, Lcom/google/common/collect/z7$d0$a;->h()Lcom/google/common/collect/z7$d0$a;

    .line 90
    move-result-object v1

    .line 91
    invoke-direct {v0, p0, v1}, Lcom/google/common/collect/z7;-><init>(Lcom/google/common/collect/y7;Lcom/google/common/collect/z7$k;)V

    .line 94
    return-object v0

    .line 95
    :cond_3
    new-instance p0, Ljava/lang/AssertionError;

    .line 97
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 100
    throw p0
.end method

.method static d(Lcom/google/common/collect/y7;)Lcom/google/common/collect/z7;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "builder"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/common/collect/y7;",
            ")",
            "Lcom/google/common/collect/z7<",
            "TK;",
            "Lcom/google/common/collect/y7$a;",
            "+",
            "Lcom/google/common/collect/z7$j<",
            "TK;",
            "Lcom/google/common/collect/y7$a;",
            "*>;*>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->e()Lcom/google/common/collect/z7$p;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/google/common/collect/z7$p;->STRONG:Lcom/google/common/collect/z7$p;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->f()Lcom/google/common/collect/z7$p;

    .line 12
    move-result-object v0

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    new-instance v0, Lcom/google/common/collect/z7;

    .line 17
    invoke-static {}, Lcom/google/common/collect/z7$q$a;->h()Lcom/google/common/collect/z7$q$a;

    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, p0, v1}, Lcom/google/common/collect/z7;-><init>(Lcom/google/common/collect/y7;Lcom/google/common/collect/z7$k;)V

    .line 24
    return-object v0

    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->e()Lcom/google/common/collect/z7$p;

    .line 28
    move-result-object v0

    .line 29
    sget-object v2, Lcom/google/common/collect/z7$p;->WEAK:Lcom/google/common/collect/z7$p;

    .line 31
    if-ne v0, v2, :cond_1

    .line 33
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->f()Lcom/google/common/collect/z7$p;

    .line 36
    move-result-object v0

    .line 37
    if-ne v0, v1, :cond_1

    .line 39
    new-instance v0, Lcom/google/common/collect/z7;

    .line 41
    invoke-static {}, Lcom/google/common/collect/z7$z$a;->h()Lcom/google/common/collect/z7$z$a;

    .line 44
    move-result-object v1

    .line 45
    invoke-direct {v0, p0, v1}, Lcom/google/common/collect/z7;-><init>(Lcom/google/common/collect/y7;Lcom/google/common/collect/z7$k;)V

    .line 48
    return-object v0

    .line 49
    :cond_1
    invoke-virtual {p0}, Lcom/google/common/collect/y7;->f()Lcom/google/common/collect/z7$p;

    .line 52
    move-result-object p0

    .line 53
    if-ne p0, v2, :cond_2

    .line 55
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 57
    const-string v0, "Map cannot have both weak and dummy values"

    .line 59
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p0

    .line 63
    :cond_2
    new-instance p0, Ljava/lang/AssertionError;

    .line 65
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 68
    throw p0
.end method

.method private l(Ljava/io/ObjectInputStream;)V
    .locals 1
    .annotation build Lcom/google/common/annotations/d;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "in"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/InvalidObjectException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/io/InvalidObjectException;

    .line 3
    const-string v0, "Use SerializationProxy"

    .line 5
    invoke-direct {p1, v0}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method static o(I)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "h"
        }
    .end annotation

    .prologue
    .line 1
    shl-int/lit8 v0, p0, 0xf

    .line 3
    xor-int/lit16 v0, v0, -0x3283

    .line 5
    add-int/2addr p0, v0

    .line 6
    ushr-int/lit8 v0, p0, 0xa

    .line 8
    xor-int/2addr p0, v0

    .line 9
    shl-int/lit8 v0, p0, 0x3

    .line 11
    add-int/2addr p0, v0

    .line 12
    ushr-int/lit8 v0, p0, 0x6

    .line 14
    xor-int/2addr p0, v0

    .line 15
    shl-int/lit8 v0, p0, 0x2

    .line 17
    shl-int/lit8 v1, p0, 0xe

    .line 19
    add-int/2addr v0, v1

    .line 20
    add-int/2addr v0, p0

    .line 21
    ushr-int/lit8 p0, v0, 0x10

    .line 23
    xor-int/2addr p0, v0

    .line 24
    return p0
.end method

.method static q()Lcom/google/common/collect/z7$g0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            "E::",
            "Lcom/google/common/collect/z7$j<",
            "TK;TV;TE;>;>()",
            "Lcom/google/common/collect/z7$g0<",
            "TK;TV;TE;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/collect/z7;->o:Lcom/google/common/collect/z7$g0;

    .line 3
    return-object v0
.end method


# virtual methods
.method a(Lcom/google/common/collect/z7$j;Lcom/google/common/collect/z7$j;)Lcom/google/common/collect/z7$j;
    .locals 1
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "original",
            "newNext"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;TE;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/common/collect/z7$j;->G()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/google/common/collect/z7$n;->g(Lcom/google/common/collect/z7$j;Lcom/google/common/collect/z7$j;)Lcom/google/common/collect/z7$j;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method c(I)Lcom/google/common/collect/z7$n;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "initialCapacity"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/google/common/collect/z7$n<",
            "TK;TV;TE;TS;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->f:Lcom/google/common/collect/z7$k;

    .line 3
    invoke-interface {v0, p0, p1}, Lcom/google/common/collect/z7$k;->a(Lcom/google/common/collect/z7;I)Lcom/google/common/collect/z7$n;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public clear()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->c:[Lcom/google/common/collect/z7$n;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    aget-object v3, v0, v2

    .line 9
    invoke-virtual {v3}, Lcom/google/common/collect/z7$n;->b()V

    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public containsKey(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "key"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/common/collect/z7;->h(Ljava/lang/Object;)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, p1, v0}, Lcom/google/common/collect/z7$n;->e(Ljava/lang/Object;I)Z

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public containsValue(Ljava/lang/Object;)Z
    .locals 17
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    if-nez v0, :cond_1

    .line 5
    move-object/from16 v2, p0

    .line 7
    :cond_0
    const/16 v16, 0x0

    .line 9
    goto :goto_4

    .line 10
    :cond_1
    move-object/from16 v2, p0

    .line 12
    iget-object v3, v2, Lcom/google/common/collect/z7;->c:[Lcom/google/common/collect/z7$n;

    .line 14
    const-wide/16 v4, -0x1

    .line 16
    const/4 v6, 0x0

    .line 17
    :goto_0
    const/4 v7, 0x3

    .line 18
    if-ge v6, v7, :cond_0

    .line 20
    array-length v7, v3

    .line 21
    const-wide/16 v8, 0x0

    .line 23
    const/4 v10, 0x0

    .line 24
    :goto_1
    if-ge v10, v7, :cond_5

    .line 26
    aget-object v11, v3, v10

    .line 28
    iget v12, v11, Lcom/google/common/collect/z7$n;->b:I

    .line 30
    iget-object v12, v11, Lcom/google/common/collect/z7$n;->e:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 32
    const/4 v13, 0x0

    .line 33
    :goto_2
    invoke-virtual {v12}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 36
    move-result v14

    .line 37
    if-ge v13, v14, :cond_4

    .line 39
    invoke-virtual {v12, v13}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v14

    .line 43
    check-cast v14, Lcom/google/common/collect/z7$j;

    .line 45
    :goto_3
    if-eqz v14, :cond_3

    .line 47
    invoke-virtual {v11, v14}, Lcom/google/common/collect/z7$n;->q(Lcom/google/common/collect/z7$j;)Ljava/lang/Object;

    .line 50
    move-result-object v15

    .line 51
    const/16 v16, 0x0

    .line 53
    if-eqz v15, :cond_2

    .line 55
    invoke-virtual {v2}, Lcom/google/common/collect/z7;->r()Lcom/google/common/base/m;

    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1, v0, v15}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_2

    .line 65
    const/4 v0, 0x1

    .line 66
    return v0

    .line 67
    :cond_2
    invoke-interface {v14}, Lcom/google/common/collect/z7$j;->F()Lcom/google/common/collect/z7$j;

    .line 70
    move-result-object v14

    .line 71
    goto :goto_3

    .line 72
    :cond_3
    const/16 v16, 0x0

    .line 74
    add-int/lit8 v13, v13, 0x1

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    const/16 v16, 0x0

    .line 79
    iget v1, v11, Lcom/google/common/collect/z7$n;->c:I

    .line 81
    int-to-long v11, v1

    .line 82
    add-long/2addr v8, v11

    .line 83
    add-int/lit8 v10, v10, 0x1

    .line 85
    goto :goto_1

    .line 86
    :cond_5
    const/16 v16, 0x0

    .line 88
    cmp-long v1, v8, v4

    .line 90
    if-nez v1, :cond_6

    .line 92
    goto :goto_4

    .line 93
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 95
    move-wide v4, v8

    .line 96
    goto :goto_0

    .line 97
    :goto_4
    return v16
.end method

.method e(Ljava/lang/Object;)Lcom/google/common/collect/z7$j;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "key"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TE;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/common/collect/z7;->h(Ljava/lang/Object;)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, p1, v0}, Lcom/google/common/collect/z7$n;->m(Ljava/lang/Object;I)Lcom/google/common/collect/z7$j;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public entrySet()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->i:Ljava/util/Set;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lcom/google/common/collect/z7$h;

    .line 8
    invoke-direct {v0, p0}, Lcom/google/common/collect/z7$h;-><init>(Lcom/google/common/collect/z7;)V

    .line 11
    iput-object v0, p0, Lcom/google/common/collect/z7;->i:Ljava/util/Set;

    .line 13
    return-object v0
.end method

.method g(Lcom/google/common/collect/z7$j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/common/collect/z7$j;->getKey()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-interface {p1}, Lcom/google/common/collect/z7$j;->getValue()Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "key"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/common/collect/z7;->h(Ljava/lang/Object;)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, p1, v0}, Lcom/google/common/collect/z7$n;->l(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method h(Ljava/lang/Object;)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "key"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->e:Lcom/google/common/base/m;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/common/base/m;->f(Ljava/lang/Object;)I

    .line 6
    move-result p1

    .line 7
    invoke-static {p1}, Lcom/google/common/collect/z7;->o(I)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method i(Lcom/google/common/collect/z7$j;)Z
    .locals 1
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/collect/z7$j<",
            "TK;TV;*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/common/collect/z7$j;->G()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lcom/google/common/collect/z7$n;->r(Lcom/google/common/collect/z7$j;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method public isEmpty()Z
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->c:[Lcom/google/common/collect/z7$n;

    .line 3
    const-wide/16 v1, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move-wide v5, v1

    .line 7
    move v4, v3

    .line 8
    :goto_0
    array-length v7, v0

    .line 9
    if-ge v4, v7, :cond_1

    .line 11
    aget-object v7, v0, v4

    .line 13
    iget v7, v7, Lcom/google/common/collect/z7$n;->b:I

    .line 15
    if-eqz v7, :cond_0

    .line 17
    return v3

    .line 18
    :cond_0
    aget-object v7, v0, v4

    .line 20
    iget v7, v7, Lcom/google/common/collect/z7$n;->c:I

    .line 22
    int-to-long v7, v7

    .line 23
    add-long/2addr v5, v7

    .line 24
    add-int/lit8 v4, v4, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    cmp-long v4, v5, v1

    .line 29
    const/4 v7, 0x1

    .line 30
    if-eqz v4, :cond_5

    .line 32
    move v4, v3

    .line 33
    :goto_1
    array-length v8, v0

    .line 34
    if-ge v4, v8, :cond_3

    .line 36
    aget-object v8, v0, v4

    .line 38
    iget v8, v8, Lcom/google/common/collect/z7$n;->b:I

    .line 40
    if-eqz v8, :cond_2

    .line 42
    return v3

    .line 43
    :cond_2
    aget-object v8, v0, v4

    .line 45
    iget v8, v8, Lcom/google/common/collect/z7$n;->c:I

    .line 47
    int-to-long v8, v8

    .line 48
    sub-long/2addr v5, v8

    .line 49
    add-int/lit8 v4, v4, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    cmp-long v0, v5, v1

    .line 54
    if-nez v0, :cond_4

    .line 56
    return v7

    .line 57
    :cond_4
    return v3

    .line 58
    :cond_5
    return v7
.end method

.method j()Lcom/google/common/collect/z7$p;
    .locals 1
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->f:Lcom/google/common/collect/z7$k;

    .line 3
    invoke-interface {v0}, Lcom/google/common/collect/z7$k;->c()Lcom/google/common/collect/z7$p;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method final k(I)[Lcom/google/common/collect/z7$n;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "ssize"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)[",
            "Lcom/google/common/collect/z7$n<",
            "TK;TV;TE;TS;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-array p1, p1, [Lcom/google/common/collect/z7$n;

    .line 3
    return-object p1
.end method

.method public keySet()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TK;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->g:Ljava/util/Set;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lcom/google/common/collect/z7$m;

    .line 8
    invoke-direct {v0, p0}, Lcom/google/common/collect/z7$m;-><init>(Lcom/google/common/collect/z7;)V

    .line 11
    iput-object v0, p0, Lcom/google/common/collect/z7;->g:Ljava/util/Set;

    .line 13
    return-object v0
.end method

.method m(Lcom/google/common/collect/z7$j;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/common/collect/z7$j;->G()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1, v0}, Lcom/google/common/collect/z7$n;->E(Lcom/google/common/collect/z7$j;I)Z

    .line 12
    return-void
.end method

.method n(Lcom/google/common/collect/z7$g0;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "valueReference"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/collect/z7$g0<",
            "TK;TV;TE;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/common/collect/z7$g0;->c()Lcom/google/common/collect/z7$j;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/google/common/collect/z7$j;->G()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v1}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v0}, Lcom/google/common/collect/z7$j;->getKey()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v2, v0, v1, p1}, Lcom/google/common/collect/z7$n;->F(Ljava/lang/Object;ILcom/google/common/collect/z7$g0;)Z

    .line 20
    return-void
.end method

.method p(I)Lcom/google/common/collect/z7$n;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "hash"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/google/common/collect/z7$n<",
            "TK;TV;TE;TS;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->c:[Lcom/google/common/collect/z7$n;

    .line 3
    iget v1, p0, Lcom/google/common/collect/z7;->b:I

    .line 5
    ushr-int/2addr p1, v1

    .line 6
    iget v1, p0, Lcom/google/common/collect/z7;->a:I

    .line 8
    and-int/2addr p1, v1

    .line 9
    aget-object p1, v0, p1

    .line 11
    return-object p1
.end method

.method public put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "key",
            "value"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/common/collect/z7;->h(Ljava/lang/Object;)I

    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v1, p1, v0, p2, v2}, Lcom/google/common/collect/z7$n;->D(Ljava/lang/Object;ILjava/lang/Object;Z)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public putAll(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "m"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "+TK;+TV;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object p1

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/util/Map$Entry;

    .line 21
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v1, v0}, Lcom/google/common/collect/z7;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "key",
            "value"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/common/collect/z7;->h(Ljava/lang/Object;)I

    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-virtual {v1, p1, v0, p2, v2}, Lcom/google/common/collect/z7$n;->D(Ljava/lang/Object;ILjava/lang/Object;Z)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method r()Lcom/google/common/base/m;
    .locals 1
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/base/m<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->f:Lcom/google/common/collect/z7$k;

    .line 3
    invoke-interface {v0}, Lcom/google/common/collect/z7$k;->e()Lcom/google/common/collect/z7$p;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/common/collect/z7$p;->b()Lcom/google/common/base/m;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "key"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/common/collect/z7;->h(Ljava/lang/Object;)I

    move-result v0

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    move-result-object v1

    invoke-virtual {v1, p1, v0}, Lcom/google/common/collect/z7$n;->G(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "key",
            "value"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    if-eqz p1, :cond_1

    if-nez p2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/common/collect/z7;->h(Ljava/lang/Object;)I

    move-result v0

    .line 4
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    move-result-object v1

    invoke-virtual {v1, p1, v0, p2}, Lcom/google/common/collect/z7$n;->H(Ljava/lang/Object;ILjava/lang/Object;)Z

    move-result p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "key",
            "value"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-virtual {p0, p1}, Lcom/google/common/collect/z7;->h(Ljava/lang/Object;)I

    move-result v0

    .line 4
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    move-result-object v1

    invoke-virtual {v1, p1, v0, p2}, Lcom/google/common/collect/z7$n;->M(Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2
    .param p2    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "oldValue",
            "newValue"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;TV;)Z"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return p1

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/common/collect/z7;->h(Ljava/lang/Object;)I

    move-result v0

    .line 8
    invoke-virtual {p0, v0}, Lcom/google/common/collect/z7;->p(I)Lcom/google/common/collect/z7$n;

    move-result-object v1

    invoke-virtual {v1, p1, v0, p2, p3}, Lcom/google/common/collect/z7$n;->N(Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method s()Lcom/google/common/collect/z7$p;
    .locals 1
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->f:Lcom/google/common/collect/z7$k;

    .line 3
    invoke-interface {v0}, Lcom/google/common/collect/z7$k;->e()Lcom/google/common/collect/z7$p;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public size()I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->c:[Lcom/google/common/collect/z7$n;

    .line 3
    const-wide/16 v1, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    array-length v4, v0

    .line 7
    if-ge v3, v4, :cond_0

    .line 9
    aget-object v4, v0, v3

    .line 11
    iget v4, v4, Lcom/google/common/collect/z7$n;->b:I

    .line 13
    int-to-long v4, v4

    .line 14
    add-long/2addr v1, v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {v1, v2}, Lcom/google/common/primitives/l;->A(J)I

    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method t()Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/collect/z7$o;

    .line 3
    iget-object v1, p0, Lcom/google/common/collect/z7;->f:Lcom/google/common/collect/z7$k;

    .line 5
    invoke-interface {v1}, Lcom/google/common/collect/z7$k;->c()Lcom/google/common/collect/z7$p;

    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/google/common/collect/z7;->f:Lcom/google/common/collect/z7$k;

    .line 11
    invoke-interface {v2}, Lcom/google/common/collect/z7$k;->e()Lcom/google/common/collect/z7$p;

    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lcom/google/common/collect/z7;->e:Lcom/google/common/base/m;

    .line 17
    iget-object v4, p0, Lcom/google/common/collect/z7;->f:Lcom/google/common/collect/z7$k;

    .line 19
    invoke-interface {v4}, Lcom/google/common/collect/z7$k;->e()Lcom/google/common/collect/z7$p;

    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v4}, Lcom/google/common/collect/z7$p;->b()Lcom/google/common/base/m;

    .line 26
    move-result-object v4

    .line 27
    iget v5, p0, Lcom/google/common/collect/z7;->d:I

    .line 29
    move-object v6, p0

    .line 30
    invoke-direct/range {v0 .. v6}, Lcom/google/common/collect/z7$b;-><init>(Lcom/google/common/collect/z7$p;Lcom/google/common/collect/z7$p;Lcom/google/common/base/m;Lcom/google/common/base/m;ILjava/util/concurrent/ConcurrentMap;)V

    .line 33
    return-object v0
.end method

.method public values()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/z7;->h:Ljava/util/Collection;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lcom/google/common/collect/z7$y;

    .line 8
    invoke-direct {v0, p0}, Lcom/google/common/collect/z7$y;-><init>(Lcom/google/common/collect/z7;)V

    .line 11
    iput-object v0, p0, Lcom/google/common/collect/z7;->h:Ljava/util/Collection;

    .line 13
    return-object v0
.end method
