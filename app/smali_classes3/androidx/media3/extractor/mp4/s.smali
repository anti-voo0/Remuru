.class public final Landroidx/media3/extractor/mp4/s;
.super Ljava/lang/Object;
.source "Mp4Extractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/mp4/s$c;,
        Landroidx/media3/extractor/mp4/s$b;,
        Landroidx/media3/extractor/mp4/s$a;
    }
.end annotation


# static fields
.field public static final J:I = 0x1

.field public static final K:I = 0x2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final L:I = 0x4

.field public static final M:I = 0x8

.field public static final N:I = 0x10

.field public static final O:I = 0x20

.field public static final P:I = 0x40

.field public static final Q:I = 0x80

.field public static final R:I = 0x100

.field private static final S:I = 0x14

.field private static final T:J = 0x989680L

.field public static final U:Landroidx/media3/extractor/x;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final V:I = 0x0

.field private static final W:I = 0x1

.field private static final X:I = 0x2

.field private static final Y:I = 0x3

.field private static final Z:I = 0x0

.field private static final a0:I = 0x1

.field private static final b0:I = 0x2

.field private static final c0:J = 0x40000L

.field private static final d0:J = 0xa00000L


# instance fields
.field private A:J

.field private B:Z

.field private C:Z

.field private D:J

.field private E:Landroidx/media3/extractor/u;

.field private F:[Landroidx/media3/extractor/mp4/s$c;

.field private G:[[J
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private H:I

.field private I:Landroidx/media3/extractor/metadata/c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final d:Landroidx/media3/extractor/text/q$a;

.field private final e:I

.field private final f:Z

.field private final g:Landroidx/media3/common/util/s0;

.field private final h:Landroidx/media3/common/util/s0;

.field private final i:Landroidx/media3/common/util/s0;

.field private final j:Landroidx/media3/common/util/s0;

.field private final k:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/container/d$b;",
            ">;"
        }
    .end annotation
.end field

.field private final l:Landroidx/media3/extractor/mp4/v;

.field private final m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/common/g1$a;",
            ">;"
        }
    .end annotation
.end field

.field private n:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/extractor/w0;",
            ">;"
        }
    .end annotation
.end field

.field private o:I

.field private p:I

.field private q:J

.field private r:I

.field private s:Landroidx/media3/common/util/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private t:I

.field private u:I

.field private v:I

.field private w:I

.field private x:Z

.field private y:Z

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/mp4/q;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/extractor/mp4/s;->U:Landroidx/media3/extractor/x;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    const/16 v1, 0x10

    invoke-direct {p0, v0, v1}, Landroidx/media3/extractor/mp4/s;-><init>(Landroidx/media3/extractor/text/q$a;I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    sget-object v0, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    invoke-direct {p0, v0, p1}, Landroidx/media3/extractor/mp4/s;-><init>(Landroidx/media3/extractor/text/q$a;I)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/extractor/text/q$a;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/mp4/s;-><init>(Landroidx/media3/extractor/text/q$a;I)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/extractor/text/q$a;I)V
    .locals 1

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->d:Landroidx/media3/extractor/text/q$a;

    .line 6
    iput p2, p0, Landroidx/media3/extractor/mp4/s;->e:I

    and-int/lit16 p1, p2, 0x100

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    move p1, v0

    .line 7
    :goto_0
    iput-boolean p1, p0, Landroidx/media3/extractor/mp4/s;->f:Z

    .line 8
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->n:Lcom/google/common/collect/k6;

    and-int/lit8 p1, p2, 0x4

    if-eqz p1, :cond_1

    const/4 p1, 0x3

    goto :goto_1

    :cond_1
    move p1, v0

    .line 9
    :goto_1
    iput p1, p0, Landroidx/media3/extractor/mp4/s;->o:I

    .line 10
    new-instance p1, Landroidx/media3/extractor/mp4/v;

    invoke-direct {p1}, Landroidx/media3/extractor/mp4/v;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->l:Landroidx/media3/extractor/mp4/v;

    .line 11
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->m:Ljava/util/List;

    .line 12
    new-instance p1, Landroidx/media3/common/util/s0;

    const/16 p2, 0x10

    invoke-direct {p1, p2}, Landroidx/media3/common/util/s0;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->j:Landroidx/media3/common/util/s0;

    .line 13
    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 14
    new-instance p1, Landroidx/media3/common/util/s0;

    sget-object p2, Landroidx/media3/container/h;->F:[B

    invoke-direct {p1, p2}, Landroidx/media3/common/util/s0;-><init>([B)V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->g:Landroidx/media3/common/util/s0;

    .line 15
    new-instance p1, Landroidx/media3/common/util/s0;

    const/4 p2, 0x6

    invoke-direct {p1, p2}, Landroidx/media3/common/util/s0;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->h:Landroidx/media3/common/util/s0;

    .line 16
    new-instance p1, Landroidx/media3/common/util/s0;

    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->i:Landroidx/media3/common/util/s0;

    const/4 p1, -0x1

    .line 17
    iput p1, p0, Landroidx/media3/extractor/mp4/s;->t:I

    .line 18
    sget-object p1, Landroidx/media3/extractor/u;->d1:Landroidx/media3/extractor/u;

    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->E:Landroidx/media3/extractor/u;

    .line 19
    new-array p1, v0, [Landroidx/media3/extractor/mp4/s$c;

    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->F:[Landroidx/media3/extractor/mp4/s$c;

    return-void
.end method

.method private A(Landroidx/media3/common/g1;)V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/mp4/n;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-class v1, Landroidx/media3/container/b;

    .line 8
    invoke-virtual {p1, v1, v0}, Landroidx/media3/common/g1;->h(Ljava/lang/Class;Lcom/google/common/base/k0;)Landroidx/media3/common/g1$a;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/media3/container/b;

    .line 14
    if-eqz p1, :cond_0

    .line 16
    iget-object p1, p1, Landroidx/media3/container/b;->b:[B

    .line 18
    const/4 v0, 0x0

    .line 19
    aget-byte p1, p1, v0

    .line 21
    if-nez p1, :cond_0

    .line 23
    iget-wide v0, p0, Landroidx/media3/extractor/mp4/s;->A:J

    .line 25
    const-wide/16 v2, 0x10

    .line 27
    add-long/2addr v0, v2

    .line 28
    iput-wide v0, p0, Landroidx/media3/extractor/mp4/s;->D:J

    .line 30
    :cond_0
    return-void
.end method

.method private B(Landroidx/media3/extractor/t;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->i:Landroidx/media3/common/util/s0;

    .line 3
    const/16 v1, 0x8

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 8
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->i:Landroidx/media3/common/util/s0;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 13
    move-result-object v0

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-interface {p1, v0, v2, v1}, Landroidx/media3/extractor/t;->j([BII)V

    .line 18
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->i:Landroidx/media3/common/util/s0;

    .line 20
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->g(Landroidx/media3/common/util/s0;)V

    .line 23
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->i:Landroidx/media3/common/util/s0;

    .line 25
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 28
    move-result v0

    .line 29
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 32
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 35
    return-void
.end method

.method public static C(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/extractor/x;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/mp4/m;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/extractor/mp4/m;-><init>(Landroidx/media3/extractor/text/q$a;)V

    .line 6
    return-object v0
.end method

.method private D(J)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    if-nez v0, :cond_2

    .line 10
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/media3/container/d$b;

    .line 18
    iget-wide v2, v0, Landroidx/media3/container/d$b;->b2:J

    .line 20
    cmp-long v0, v2, p1

    .line 22
    if-nez v0, :cond_2

    .line 24
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 26
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroidx/media3/container/d$b;

    .line 32
    iget v2, v0, Landroidx/media3/container/d;->a:I

    .line 34
    const v3, 0x6d6f6f76

    .line 37
    if-ne v2, v3, :cond_1

    .line 39
    invoke-direct {p0, v0}, Landroidx/media3/extractor/mp4/s;->G(Landroidx/media3/container/d$b;)V

    .line 42
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 44
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 47
    const/4 v0, 0x1

    .line 48
    iput-boolean v0, p0, Landroidx/media3/extractor/mp4/s;->C:Z

    .line 50
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/s;->z:Z

    .line 52
    if-nez v0, :cond_0

    .line 54
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/s;->f:Z

    .line 56
    if-nez v0, :cond_0

    .line 58
    iput v1, p0, Landroidx/media3/extractor/mp4/s;->o:I

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object v1, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 63
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_0

    .line 69
    iget-object v1, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 71
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Landroidx/media3/container/d$b;

    .line 77
    invoke-virtual {v1, v0}, Landroidx/media3/container/d$b;->b(Landroidx/media3/container/d$b;)V

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    iget p1, p0, Landroidx/media3/extractor/mp4/s;->o:I

    .line 83
    if-eq p1, v1, :cond_3

    .line 85
    invoke-direct {p0}, Landroidx/media3/extractor/mp4/s;->s()V

    .line 88
    :cond_3
    return-void
.end method

.method private E()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, Landroidx/media3/extractor/mp4/s;->H:I

    .line 4
    const/4 v2, 0x2

    .line 5
    if-ne v1, v2, :cond_1

    .line 7
    iget v1, p0, Landroidx/media3/extractor/mp4/s;->e:I

    .line 9
    and-int/2addr v1, v2

    .line 10
    if-eqz v1, :cond_1

    .line 12
    iget-object v1, p0, Landroidx/media3/extractor/mp4/s;->E:Landroidx/media3/extractor/u;

    .line 14
    const/4 v2, 0x4

    .line 15
    invoke-interface {v1, v0, v2}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, Landroidx/media3/extractor/mp4/s;->I:Landroidx/media3/extractor/metadata/c;

    .line 21
    if-nez v2, :cond_0

    .line 23
    const/4 v0, 0x0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v3, Landroidx/media3/common/g1;

    .line 27
    const/4 v4, 0x1

    .line 28
    new-array v4, v4, [Landroidx/media3/common/g1$a;

    .line 30
    aput-object v2, v4, v0

    .line 32
    invoke-direct {v3, v4}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 35
    move-object v0, v3

    .line 36
    :goto_0
    new-instance v2, Landroidx/media3/common/m0$b;

    .line 38
    invoke-direct {v2}, Landroidx/media3/common/m0$b;-><init>()V

    .line 41
    invoke-virtual {v2, v0}, Landroidx/media3/common/m0$b;->s0(Landroidx/media3/common/g1;)Landroidx/media3/common/m0$b;

    .line 44
    invoke-virtual {v2}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 47
    move-result-object v0

    .line 48
    invoke-interface {v1, v0}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 51
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->E:Landroidx/media3/extractor/u;

    .line 53
    invoke-interface {v0}, Landroidx/media3/extractor/u;->o()V

    .line 56
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->E:Landroidx/media3/extractor/u;

    .line 58
    new-instance v1, Landroidx/media3/extractor/s0$b;

    .line 60
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 65
    invoke-direct {v1, v2, v3}, Landroidx/media3/extractor/s0$b;-><init>(J)V

    .line 68
    invoke-interface {v0, v1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 71
    :cond_1
    return-void
.end method

.method private static F(Landroidx/media3/common/util/s0;)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Landroidx/media3/extractor/mp4/s;->o(I)I

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x4

    .line 18
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 21
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 24
    move-result v0

    .line 25
    if-lez v0, :cond_2

    .line 27
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 30
    move-result v0

    .line 31
    invoke-static {v0}, Landroidx/media3/extractor/mp4/s;->o(I)I

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 37
    return v0

    .line 38
    :cond_2
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method private G(Landroidx/media3/container/d$b;)V
    .locals 27
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/4 v10, 0x0

    .line 6
    const v2, 0x6d657461

    .line 9
    invoke-virtual {v1, v2}, Landroidx/media3/container/d$b;->d(I)Landroidx/media3/container/d$b;

    .line 12
    move-result-object v2

    .line 13
    new-instance v3, Ljava/util/ArrayList;

    .line 15
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 18
    const/4 v11, 0x1

    .line 19
    if-eqz v2, :cond_2

    .line 21
    invoke-static {v2}, Landroidx/media3/extractor/mp4/b;->u(Landroidx/media3/container/d$b;)Landroidx/media3/common/g1;

    .line 24
    move-result-object v2

    .line 25
    iget-boolean v4, v0, Landroidx/media3/extractor/mp4/s;->B:Z

    .line 27
    if-eqz v4, :cond_1

    .line 29
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-direct {v0, v2}, Landroidx/media3/extractor/mp4/s;->A(Landroidx/media3/common/g1;)V

    .line 35
    invoke-direct {v0, v2}, Landroidx/media3/extractor/mp4/s;->u(Landroidx/media3/common/g1;)Ljava/util/List;

    .line 38
    move-result-object v3

    .line 39
    :cond_0
    move-object v13, v2

    .line 40
    move-object v14, v3

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-direct {v0, v2}, Landroidx/media3/extractor/mp4/s;->O(Landroidx/media3/common/g1;)Z

    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_0

    .line 48
    iput-boolean v11, v0, Landroidx/media3/extractor/mp4/s;->z:Z

    .line 50
    return-void

    .line 51
    :cond_2
    move-object v14, v3

    .line 52
    const/4 v13, 0x0

    .line 53
    :goto_0
    new-instance v15, Ljava/util/ArrayList;

    .line 55
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 58
    iget v2, v0, Landroidx/media3/extractor/mp4/s;->H:I

    .line 60
    if-ne v2, v11, :cond_3

    .line 62
    move v7, v11

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    move v7, v10

    .line 65
    :goto_1
    new-instance v2, Landroidx/media3/extractor/k0;

    .line 67
    invoke-direct {v2}, Landroidx/media3/extractor/k0;-><init>()V

    .line 70
    const v3, 0x75647461

    .line 73
    invoke-virtual {v1, v3}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 76
    move-result-object v3

    .line 77
    if-eqz v3, :cond_4

    .line 79
    invoke-static {v3}, Landroidx/media3/extractor/mp4/b;->I(Landroidx/media3/container/d$c;)Landroidx/media3/common/g1;

    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v2, v3}, Landroidx/media3/extractor/k0;->e(Landroidx/media3/common/g1;)Z

    .line 86
    goto :goto_2

    .line 87
    :cond_4
    const/4 v3, 0x0

    .line 88
    :goto_2
    new-instance v4, Landroidx/media3/common/g1;

    .line 90
    const v5, 0x6d766864

    .line 93
    invoke-virtual {v1, v5}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 96
    move-result-object v5

    .line 97
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    iget-object v5, v5, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 102
    invoke-static {v5}, Landroidx/media3/extractor/mp4/b;->w(Landroidx/media3/common/util/s0;)Landroidx/media3/container/g;

    .line 105
    move-result-object v5

    .line 106
    new-array v6, v11, [Landroidx/media3/common/g1$a;

    .line 108
    aput-object v5, v6, v10

    .line 110
    invoke-direct {v4, v6}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 113
    iget v5, v0, Landroidx/media3/extractor/mp4/s;->e:I

    .line 115
    and-int/2addr v5, v11

    .line 116
    if-eqz v5, :cond_5

    .line 118
    move v6, v11

    .line 119
    goto :goto_3

    .line 120
    :cond_5
    move v6, v10

    .line 121
    :goto_3
    new-instance v8, Landroidx/media3/extractor/mp4/o;

    .line 123
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 126
    iget-boolean v9, v0, Landroidx/media3/extractor/mp4/s;->f:Z

    .line 128
    move-object v5, v3

    .line 129
    move-object/from16 v16, v4

    .line 131
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 136
    move-object/from16 v17, v5

    .line 138
    const/4 v5, 0x0

    .line 139
    move-object/from16 v12, v16

    .line 141
    move/from16 v16, v10

    .line 143
    move-object v10, v12

    .line 144
    move-object/from16 v12, v17

    .line 146
    invoke-static/range {v1 .. v9}, Landroidx/media3/extractor/mp4/b;->H(Landroidx/media3/container/d$b;Landroidx/media3/extractor/k0;JLandroidx/media3/common/DrmInitData;ZZLcom/google/common/base/t;Z)Ljava/util/List;

    .line 149
    move-result-object v1

    .line 150
    iget-boolean v3, v0, Landroidx/media3/extractor/mp4/s;->B:Z

    .line 152
    if-eqz v3, :cond_7

    .line 154
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 157
    move-result v3

    .line 158
    move-object v4, v1

    .line 159
    check-cast v4, Ljava/util/ArrayList;

    .line 161
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 164
    move-result v5

    .line 165
    if-ne v3, v5, :cond_6

    .line 167
    move v3, v11

    .line 168
    goto :goto_4

    .line 169
    :cond_6
    move/from16 v3, v16

    .line 171
    :goto_4
    sget-object v5, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 173
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 176
    move-result v6

    .line 177
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 180
    move-result-object v6

    .line 181
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 184
    move-result v4

    .line 185
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 188
    move-result-object v4

    .line 189
    filled-new-array {v6, v4}, [Ljava/lang/Object;

    .line 192
    move-result-object v4

    .line 193
    const-string v6, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)"

    .line 195
    invoke-static {v5, v6, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 198
    move-result-object v4

    .line 199
    invoke-static {v3, v4}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 202
    :cond_7
    invoke-static {v1}, Landroidx/media3/extractor/mp4/l;->b(Ljava/util/List;)Ljava/lang/String;

    .line 205
    move-result-object v3

    .line 206
    move/from16 v17, v11

    .line 208
    move/from16 v7, v16

    .line 210
    move v8, v7

    .line 211
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 216
    const/4 v9, -0x1

    .line 217
    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    .line 222
    :goto_5
    move-object v11, v1

    .line 223
    check-cast v11, Ljava/util/ArrayList;

    .line 225
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 228
    move-result v6

    .line 229
    if-ge v7, v6, :cond_13

    .line 231
    invoke-virtual {v11, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 234
    move-result-object v6

    .line 235
    check-cast v6, Landroidx/media3/extractor/mp4/b0;

    .line 237
    iget v11, v6, Landroidx/media3/extractor/mp4/b0;->b:I

    .line 239
    if-nez v11, :cond_8

    .line 241
    move-object/from16 v20, v1

    .line 243
    move-object v6, v3

    .line 244
    move/from16 v22, v8

    .line 246
    move-object v3, v15

    .line 247
    const/4 v8, -0x1

    .line 248
    move-object v15, v12

    .line 249
    move-object v12, v13

    .line 250
    goto/16 :goto_c

    .line 252
    :cond_8
    iget-object v11, v6, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 254
    move-object/from16 v20, v1

    .line 256
    new-instance v1, Landroidx/media3/extractor/mp4/s$c;

    .line 258
    move-object/from16 v21, v15

    .line 260
    iget-object v15, v0, Landroidx/media3/extractor/mp4/s;->E:Landroidx/media3/extractor/u;

    .line 262
    add-int/lit8 v22, v8, 0x1

    .line 264
    move-object/from16 v23, v3

    .line 266
    iget v3, v11, Landroidx/media3/extractor/mp4/y;->b:I

    .line 268
    invoke-interface {v15, v8, v3}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 271
    move-result-object v3

    .line 272
    invoke-direct {v1, v11, v6, v3}, Landroidx/media3/extractor/mp4/s$c;-><init>(Landroidx/media3/extractor/mp4/y;Landroidx/media3/extractor/mp4/b0;Landroidx/media3/extractor/a1;)V

    .line 275
    move-object v15, v12

    .line 276
    move-object v8, v13

    .line 277
    iget-wide v12, v11, Landroidx/media3/extractor/mp4/y;->e:J

    .line 279
    cmp-long v24, v12, v18

    .line 281
    if-eqz v24, :cond_9

    .line 283
    goto :goto_6

    .line 284
    :cond_9
    iget-wide v12, v6, Landroidx/media3/extractor/mp4/b0;->i:J

    .line 286
    :goto_6
    invoke-interface {v3, v12, v13}, Landroidx/media3/extractor/a1;->c(J)V

    .line 289
    invoke-static {v4, v5, v12, v13}, Ljava/lang/Math;->max(JJ)J

    .line 292
    move-result-wide v4

    .line 293
    move-wide/from16 v24, v4

    .line 295
    iget-object v4, v11, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 297
    iget-object v4, v4, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 299
    const-string v5, "audio/true-hd"

    .line 301
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 304
    move-result v4

    .line 305
    if-eqz v4, :cond_a

    .line 307
    iget v4, v6, Landroidx/media3/extractor/mp4/b0;->e:I

    .line 309
    mul-int/lit8 v4, v4, 0x10

    .line 311
    goto :goto_7

    .line 312
    :cond_a
    iget v4, v6, Landroidx/media3/extractor/mp4/b0;->e:I

    .line 314
    add-int/lit8 v4, v4, 0x1e

    .line 316
    :goto_7
    iget-object v5, v11, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 318
    invoke-virtual {v5}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 321
    move-result-object v5

    .line 322
    invoke-virtual {v5, v4}, Landroidx/media3/common/m0$b;->p0(I)Landroidx/media3/common/m0$b;

    .line 325
    iget v4, v11, Landroidx/media3/extractor/mp4/y;->b:I

    .line 327
    move-object/from16 v26, v8

    .line 329
    const/4 v8, 0x2

    .line 330
    if-ne v4, v8, :cond_e

    .line 332
    iget-object v4, v11, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 334
    iget v4, v4, Landroidx/media3/common/m0;->f:I

    .line 336
    iget v8, v0, Landroidx/media3/extractor/mp4/s;->e:I

    .line 338
    and-int/lit8 v8, v8, 0x8

    .line 340
    if-eqz v8, :cond_c

    .line 342
    const/4 v8, -0x1

    .line 343
    if-ne v9, v8, :cond_b

    .line 345
    move/from16 v8, v17

    .line 347
    goto :goto_8

    .line 348
    :cond_b
    const/4 v8, 0x2

    .line 349
    :goto_8
    or-int/2addr v4, v8

    .line 350
    :cond_c
    iget-boolean v8, v0, Landroidx/media3/extractor/mp4/s;->B:Z

    .line 352
    if-eqz v8, :cond_d

    .line 354
    const v8, 0x8000

    .line 357
    or-int/2addr v4, v8

    .line 358
    invoke-interface {v14, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 361
    move-result-object v8

    .line 362
    check-cast v8, Ljava/lang/Integer;

    .line 364
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 367
    move-result v8

    .line 368
    invoke-virtual {v5, v8}, Landroidx/media3/common/m0$b;->S(I)Landroidx/media3/common/m0$b;

    .line 371
    :cond_d
    invoke-virtual {v5, v4}, Landroidx/media3/common/m0$b;->y0(I)Landroidx/media3/common/m0$b;

    .line 374
    :cond_e
    invoke-static {v6, v12, v13}, Landroidx/media3/extractor/mp4/s;->t(Landroidx/media3/extractor/mp4/b0;J)J

    .line 377
    move-result-wide v12

    .line 378
    cmp-long v4, v12, v18

    .line 380
    if-eqz v4, :cond_f

    .line 382
    new-instance v4, Landroidx/media3/common/g1;

    .line 384
    new-instance v6, Landroidx/media3/extractor/metadata/e;

    .line 386
    invoke-direct {v6, v12, v13}, Landroidx/media3/extractor/metadata/e;-><init>(J)V

    .line 389
    move/from16 v8, v17

    .line 391
    new-array v12, v8, [Landroidx/media3/common/g1$a;

    .line 393
    aput-object v6, v12, v16

    .line 395
    invoke-direct {v4, v12}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 398
    goto :goto_9

    .line 399
    :cond_f
    const/4 v4, 0x0

    .line 400
    :goto_9
    iget v6, v11, Landroidx/media3/extractor/mp4/y;->b:I

    .line 402
    invoke-static {v6, v2, v5}, Landroidx/media3/extractor/mp4/k;->l(ILandroidx/media3/extractor/k0;Landroidx/media3/common/m0$b;)V

    .line 405
    iget v6, v11, Landroidx/media3/extractor/mp4/y;->b:I

    .line 407
    iget-object v8, v11, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 409
    iget-object v8, v8, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 411
    iget-object v12, v0, Landroidx/media3/extractor/mp4/s;->m:Ljava/util/List;

    .line 413
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 416
    move-result v12

    .line 417
    if-eqz v12, :cond_10

    .line 419
    const/4 v12, 0x0

    .line 420
    goto :goto_a

    .line 421
    :cond_10
    new-instance v12, Landroidx/media3/common/g1;

    .line 423
    iget-object v13, v0, Landroidx/media3/extractor/mp4/s;->m:Ljava/util/List;

    .line 425
    invoke-direct {v12, v13}, Landroidx/media3/common/g1;-><init>(Ljava/util/List;)V

    .line 428
    :goto_a
    filled-new-array {v12, v15, v10, v4}, [Landroidx/media3/common/g1;

    .line 431
    move-result-object v4

    .line 432
    move-object/from16 v12, v26

    .line 434
    invoke-static {v6, v12, v5, v8, v4}, Landroidx/media3/extractor/mp4/k;->m(ILandroidx/media3/common/g1;Landroidx/media3/common/m0$b;Landroidx/media3/common/g1;[Landroidx/media3/common/g1;)V

    .line 437
    move-object/from16 v6, v23

    .line 439
    invoke-virtual {v5, v6}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 442
    iget-object v4, v11, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 444
    iget-object v4, v4, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 446
    const-string v8, "audio/mpeg"

    .line 448
    invoke-static {v4, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 451
    move-result v4

    .line 452
    if-eqz v4, :cond_11

    .line 454
    invoke-virtual {v5}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 457
    move-result-object v3

    .line 458
    iput-object v3, v1, Landroidx/media3/extractor/mp4/s$c;->f:Landroidx/media3/common/m0;

    .line 460
    goto :goto_b

    .line 461
    :cond_11
    invoke-virtual {v5}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 464
    move-result-object v4

    .line 465
    invoke-interface {v3, v4}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 468
    :goto_b
    iget v3, v11, Landroidx/media3/extractor/mp4/y;->b:I

    .line 470
    const/4 v4, 0x2

    .line 471
    const/4 v8, -0x1

    .line 472
    if-ne v3, v4, :cond_12

    .line 474
    if-ne v9, v8, :cond_12

    .line 476
    invoke-virtual/range {v21 .. v21}, Ljava/util/ArrayList;->size()I

    .line 479
    move-result v9

    .line 480
    :cond_12
    move-object/from16 v3, v21

    .line 482
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 485
    move-wide/from16 v4, v24

    .line 487
    const/16 v17, 0x1

    .line 489
    :goto_c
    add-int/lit8 v7, v7, 0x1

    .line 491
    move-object v13, v12

    .line 492
    move-object v12, v15

    .line 493
    move-object/from16 v1, v20

    .line 495
    move/from16 v8, v22

    .line 497
    move-object v15, v3

    .line 498
    move-object v3, v6

    .line 499
    goto/16 :goto_5

    .line 501
    :cond_13
    move-object v3, v15

    .line 502
    move/from16 v1, v16

    .line 504
    new-array v1, v1, [Landroidx/media3/extractor/mp4/s$c;

    .line 506
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 509
    move-result-object v1

    .line 510
    check-cast v1, [Landroidx/media3/extractor/mp4/s$c;

    .line 512
    iput-object v1, v0, Landroidx/media3/extractor/mp4/s;->F:[Landroidx/media3/extractor/mp4/s$c;

    .line 514
    iget-boolean v2, v0, Landroidx/media3/extractor/mp4/s;->f:Z

    .line 516
    if-nez v2, :cond_14

    .line 518
    invoke-static {v1}, Landroidx/media3/extractor/mp4/s;->p([Landroidx/media3/extractor/mp4/s$c;)[[J

    .line 521
    move-result-object v12

    .line 522
    goto :goto_d

    .line 523
    :cond_14
    const/4 v12, 0x0

    .line 524
    :goto_d
    iput-object v12, v0, Landroidx/media3/extractor/mp4/s;->G:[[J

    .line 526
    iget-object v1, v0, Landroidx/media3/extractor/mp4/s;->E:Landroidx/media3/extractor/u;

    .line 528
    invoke-interface {v1}, Landroidx/media3/extractor/u;->o()V

    .line 531
    iget-object v1, v0, Landroidx/media3/extractor/mp4/s;->E:Landroidx/media3/extractor/u;

    .line 533
    new-instance v2, Landroidx/media3/extractor/mp4/s$b;

    .line 535
    iget-object v3, v0, Landroidx/media3/extractor/mp4/s;->F:[Landroidx/media3/extractor/mp4/s$c;

    .line 537
    invoke-direct {v2, v4, v5, v3, v9}, Landroidx/media3/extractor/mp4/s$b;-><init>(J[Landroidx/media3/extractor/mp4/s$c;I)V

    .line 540
    invoke-interface {v1, v2}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 543
    return-void
.end method

.method private H(J)V
    .locals 13

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->p:I

    .line 3
    const v1, 0x6d707664

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    new-instance v2, Landroidx/media3/extractor/metadata/c;

    .line 10
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 12
    int-to-long v3, v0

    .line 13
    add-long v9, p1, v3

    .line 15
    iget-wide v3, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 17
    int-to-long v0, v0

    .line 18
    sub-long v11, v3, v0

    .line 20
    const-wide/16 v3, 0x0

    .line 22
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 27
    move-wide v5, p1

    .line 28
    invoke-direct/range {v2 .. v12}, Landroidx/media3/extractor/metadata/mp4/a;-><init>(JJJJJ)V

    .line 31
    iput-object v2, p0, Landroidx/media3/extractor/mp4/s;->I:Landroidx/media3/extractor/metadata/c;

    .line 33
    :cond_0
    return-void
.end method

.method private I(Landroidx/media3/extractor/t;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 3
    const/4 v1, 0x1

    .line 4
    const/16 v2, 0x8

    .line 6
    const/4 v3, 0x0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->j:Landroidx/media3/common/util/s0;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {p1, v0, v3, v2, v1}, Landroidx/media3/extractor/t;->e([BIIZ)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 21
    invoke-direct {p0}, Landroidx/media3/extractor/mp4/s;->E()V

    .line 24
    return v3

    .line 25
    :cond_0
    iput v2, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 27
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->j:Landroidx/media3/common/util/s0;

    .line 29
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 32
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->j:Landroidx/media3/common/util/s0;

    .line 34
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    .line 37
    move-result-wide v4

    .line 38
    iput-wide v4, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 40
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->j:Landroidx/media3/common/util/s0;

    .line 42
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 45
    move-result v0

    .line 46
    iput v0, p0, Landroidx/media3/extractor/mp4/s;->p:I

    .line 48
    :cond_1
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 50
    const-wide/16 v6, 0x1

    .line 52
    cmp-long v0, v4, v6

    .line 54
    if-nez v0, :cond_2

    .line 56
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->j:Landroidx/media3/common/util/s0;

    .line 58
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 61
    move-result-object v0

    .line 62
    invoke-interface {p1, v0, v2, v2}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 65
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 67
    add-int/2addr v0, v2

    .line 68
    iput v0, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 70
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->j:Landroidx/media3/common/util/s0;

    .line 72
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->b0()J

    .line 75
    move-result-wide v4

    .line 76
    iput-wide v4, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    const-wide/16 v6, 0x0

    .line 81
    cmp-long v0, v4, v6

    .line 83
    if-nez v0, :cond_4

    .line 85
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 88
    move-result-wide v4

    .line 89
    const-wide/16 v6, -0x1

    .line 91
    cmp-long v0, v4, v6

    .line 93
    if-nez v0, :cond_3

    .line 95
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 97
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Landroidx/media3/container/d$b;

    .line 103
    if-eqz v0, :cond_3

    .line 105
    iget-wide v4, v0, Landroidx/media3/container/d$b;->b2:J

    .line 107
    :cond_3
    cmp-long v0, v4, v6

    .line 109
    if-eqz v0, :cond_4

    .line 111
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 114
    move-result-wide v6

    .line 115
    sub-long/2addr v4, v6

    .line 116
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 118
    int-to-long v6, v0

    .line 119
    add-long/2addr v4, v6

    .line 120
    iput-wide v4, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 122
    :cond_4
    :goto_0
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 124
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 126
    int-to-long v6, v0

    .line 127
    cmp-long v4, v4, v6

    .line 129
    if-gez v4, :cond_6

    .line 131
    iget v4, p0, Landroidx/media3/extractor/mp4/s;->p:I

    .line 133
    const v5, 0x66726565

    .line 136
    if-ne v4, v5, :cond_5

    .line 138
    if-ne v0, v2, :cond_5

    .line 140
    int-to-long v4, v0

    .line 141
    iput-wide v4, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 143
    goto :goto_1

    .line 144
    :cond_5
    const-string p1, "Atom size less than header length (unsupported)."

    .line 146
    invoke-static {p1}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 149
    move-result-object p1

    .line 150
    throw p1

    .line 151
    :cond_6
    :goto_1
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->p:I

    .line 153
    invoke-static {v0}, Landroidx/media3/extractor/mp4/s;->M(I)Z

    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_9

    .line 159
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 162
    move-result-wide v2

    .line 163
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 165
    add-long/2addr v2, v4

    .line 166
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 168
    int-to-long v6, v0

    .line 169
    sub-long/2addr v2, v6

    .line 170
    int-to-long v6, v0

    .line 171
    cmp-long v0, v4, v6

    .line 173
    if-eqz v0, :cond_7

    .line 175
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->p:I

    .line 177
    const v4, 0x6d657461

    .line 180
    if-ne v0, v4, :cond_7

    .line 182
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp4/s;->B(Landroidx/media3/extractor/t;)V

    .line 185
    :cond_7
    iget-object p1, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 187
    new-instance v0, Landroidx/media3/container/d$b;

    .line 189
    iget v4, p0, Landroidx/media3/extractor/mp4/s;->p:I

    .line 191
    invoke-direct {v0, v4, v2, v3}, Landroidx/media3/container/d$b;-><init>(IJ)V

    .line 194
    invoke-virtual {p1, v0}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 197
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 199
    iget p1, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 201
    int-to-long v6, p1

    .line 202
    cmp-long p1, v4, v6

    .line 204
    if-nez p1, :cond_8

    .line 206
    invoke-direct {p0, v2, v3}, Landroidx/media3/extractor/mp4/s;->D(J)V

    .line 209
    goto :goto_4

    .line 210
    :cond_8
    invoke-direct {p0}, Landroidx/media3/extractor/mp4/s;->s()V

    .line 213
    goto :goto_4

    .line 214
    :cond_9
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->p:I

    .line 216
    invoke-static {v0}, Landroidx/media3/extractor/mp4/s;->N(I)Z

    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_c

    .line 222
    iget p1, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 224
    if-ne p1, v2, :cond_a

    .line 226
    move p1, v1

    .line 227
    goto :goto_2

    .line 228
    :cond_a
    move p1, v3

    .line 229
    :goto_2
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 232
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 234
    const-wide/32 v6, 0x7fffffff

    .line 237
    cmp-long p1, v4, v6

    .line 239
    if-gtz p1, :cond_b

    .line 241
    move p1, v1

    .line 242
    goto :goto_3

    .line 243
    :cond_b
    move p1, v3

    .line 244
    :goto_3
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 247
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 249
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 251
    long-to-int v0, v4

    .line 252
    invoke-direct {p1, v0}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 255
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->j:Landroidx/media3/common/util/s0;

    .line 257
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 264
    move-result-object v4

    .line 265
    invoke-static {v0, v3, v4, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 268
    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->s:Landroidx/media3/common/util/s0;

    .line 270
    iput v1, p0, Landroidx/media3/extractor/mp4/s;->o:I

    .line 272
    goto :goto_4

    .line 273
    :cond_c
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 276
    move-result-wide v2

    .line 277
    iget p1, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 279
    int-to-long v4, p1

    .line 280
    sub-long/2addr v2, v4

    .line 281
    invoke-direct {p0, v2, v3}, Landroidx/media3/extractor/mp4/s;->H(J)V

    .line 284
    const/4 p1, 0x0

    .line 285
    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->s:Landroidx/media3/common/util/s0;

    .line 287
    iput v1, p0, Landroidx/media3/extractor/mp4/s;->o:I

    .line 289
    :goto_4
    return v1
.end method

.method private J(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp4/s;->q:J

    .line 3
    iget v2, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 5
    int-to-long v2, v2

    .line 6
    sub-long/2addr v0, v2

    .line 7
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 10
    move-result-wide v2

    .line 11
    add-long/2addr v2, v0

    .line 12
    iget-object v4, p0, Landroidx/media3/extractor/mp4/s;->s:Landroidx/media3/common/util/s0;

    .line 14
    const/4 v5, 0x1

    .line 15
    const/4 v6, 0x0

    .line 16
    if-eqz v4, :cond_1

    .line 18
    invoke-virtual {v4}, Landroidx/media3/common/util/s0;->f()[B

    .line 21
    move-result-object v7

    .line 22
    iget v8, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 24
    long-to-int v0, v0

    .line 25
    invoke-interface {p1, v7, v8, v0}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 28
    iget p1, p0, Landroidx/media3/extractor/mp4/s;->p:I

    .line 30
    const v0, 0x66747970

    .line 33
    if-ne p1, v0, :cond_0

    .line 35
    iput-boolean v5, p0, Landroidx/media3/extractor/mp4/s;->y:Z

    .line 37
    invoke-static {v4}, Landroidx/media3/extractor/mp4/s;->F(Landroidx/media3/common/util/s0;)I

    .line 40
    move-result p1

    .line 41
    iput p1, p0, Landroidx/media3/extractor/mp4/s;->H:I

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object p1, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 46
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_3

    .line 52
    iget-object p1, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 54
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Landroidx/media3/container/d$b;

    .line 60
    new-instance v0, Landroidx/media3/container/d$c;

    .line 62
    iget v1, p0, Landroidx/media3/extractor/mp4/s;->p:I

    .line 64
    invoke-direct {v0, v1, v4}, Landroidx/media3/container/d$c;-><init>(ILandroidx/media3/common/util/s0;)V

    .line 67
    invoke-virtual {p1, v0}, Landroidx/media3/container/d$b;->c(Landroidx/media3/container/d$c;)V

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    iget-boolean v4, p0, Landroidx/media3/extractor/mp4/s;->y:Z

    .line 73
    if-nez v4, :cond_2

    .line 75
    iget v4, p0, Landroidx/media3/extractor/mp4/s;->p:I

    .line 77
    const v7, 0x6d646174

    .line 80
    if-ne v4, v7, :cond_2

    .line 82
    iput v5, p0, Landroidx/media3/extractor/mp4/s;->H:I

    .line 84
    :cond_2
    const-wide/32 v7, 0x40000

    .line 87
    cmp-long v4, v0, v7

    .line 89
    if-gez v4, :cond_4

    .line 91
    long-to-int v0, v0

    .line 92
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 95
    :cond_3
    :goto_0
    move p1, v6

    .line 96
    goto :goto_1

    .line 97
    :cond_4
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 100
    move-result-wide v7

    .line 101
    add-long/2addr v7, v0

    .line 102
    iput-wide v7, p2, Landroidx/media3/extractor/q0;->a:J

    .line 104
    move p1, v5

    .line 105
    :goto_1
    invoke-direct {p0, v2, v3}, Landroidx/media3/extractor/mp4/s;->D(J)V

    .line 108
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/s;->z:Z

    .line 110
    if-eqz v0, :cond_5

    .line 112
    iput-boolean v5, p0, Landroidx/media3/extractor/mp4/s;->B:Z

    .line 114
    iget-wide v0, p0, Landroidx/media3/extractor/mp4/s;->A:J

    .line 116
    iput-wide v0, p2, Landroidx/media3/extractor/q0;->a:J

    .line 118
    iput-boolean v6, p0, Landroidx/media3/extractor/mp4/s;->z:Z

    .line 120
    move p1, v5

    .line 121
    :cond_5
    if-eqz p1, :cond_6

    .line 123
    iget p1, p0, Landroidx/media3/extractor/mp4/s;->o:I

    .line 125
    const/4 p2, 0x2

    .line 126
    if-eq p1, p2, :cond_6

    .line 128
    return v5

    .line 129
    :cond_6
    return v6
.end method

.method private K(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-interface {v1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 8
    move-result-wide v2

    .line 9
    iget v4, v0, Landroidx/media3/extractor/mp4/s;->t:I

    .line 11
    const/4 v5, -0x1

    .line 12
    if-ne v4, v5, :cond_0

    .line 14
    invoke-direct {v0, v2, v3}, Landroidx/media3/extractor/mp4/s;->y(J)I

    .line 17
    move-result v4

    .line 18
    iput v4, v0, Landroidx/media3/extractor/mp4/s;->t:I

    .line 20
    if-ne v4, v5, :cond_0

    .line 22
    return v5

    .line 23
    :cond_0
    iget-object v4, v0, Landroidx/media3/extractor/mp4/s;->F:[Landroidx/media3/extractor/mp4/s$c;

    .line 25
    iget v6, v0, Landroidx/media3/extractor/mp4/s;->t:I

    .line 27
    aget-object v4, v4, v6

    .line 29
    iget-object v6, v4, Landroidx/media3/extractor/mp4/s$c;->c:Landroidx/media3/extractor/a1;

    .line 31
    iget v14, v4, Landroidx/media3/extractor/mp4/s$c;->e:I

    .line 33
    iget-object v7, v4, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 35
    iget-object v8, v7, Landroidx/media3/extractor/mp4/b0;->c:[J

    .line 37
    aget-wide v9, v8, v14

    .line 39
    iget-wide v11, v0, Landroidx/media3/extractor/mp4/s;->D:J

    .line 41
    add-long/2addr v9, v11

    .line 42
    iget-object v7, v7, Landroidx/media3/extractor/mp4/b0;->d:[I

    .line 44
    aget v7, v7, v14

    .line 46
    iget-object v8, v4, Landroidx/media3/extractor/mp4/s$c;->d:Landroidx/media3/extractor/b1;

    .line 48
    sub-long v2, v9, v2

    .line 50
    iget v11, v0, Landroidx/media3/extractor/mp4/s;->u:I

    .line 52
    int-to-long v11, v11

    .line 53
    add-long/2addr v2, v11

    .line 54
    const-wide/16 v11, 0x0

    .line 56
    cmp-long v11, v2, v11

    .line 58
    const/4 v15, 0x1

    .line 59
    if-ltz v11, :cond_1

    .line 61
    const-wide/32 v11, 0x40000

    .line 64
    cmp-long v11, v2, v11

    .line 66
    if-ltz v11, :cond_2

    .line 68
    :cond_1
    move-object/from16 v1, p2

    .line 70
    goto/16 :goto_6

    .line 72
    :cond_2
    iget-object v9, v4, Landroidx/media3/extractor/mp4/s$c;->a:Landroidx/media3/extractor/mp4/y;

    .line 74
    iget v9, v9, Landroidx/media3/extractor/mp4/y;->h:I

    .line 76
    if-ne v9, v15, :cond_3

    .line 78
    const-wide/16 v9, 0x8

    .line 80
    add-long/2addr v2, v9

    .line 81
    add-int/lit8 v7, v7, -0x8

    .line 83
    :cond_3
    long-to-int v2, v2

    .line 84
    invoke-interface {v1, v2}, Landroidx/media3/extractor/t;->r(I)V

    .line 87
    iget-object v2, v4, Landroidx/media3/extractor/mp4/s$c;->a:Landroidx/media3/extractor/mp4/y;

    .line 89
    iget-object v2, v2, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 91
    invoke-direct {v0, v2}, Landroidx/media3/extractor/mp4/s;->q(Landroidx/media3/common/m0;)Z

    .line 94
    move-result v2

    .line 95
    if-nez v2, :cond_4

    .line 97
    iput-boolean v15, v0, Landroidx/media3/extractor/mp4/s;->x:Z

    .line 99
    :cond_4
    iget-object v2, v4, Landroidx/media3/extractor/mp4/s$c;->a:Landroidx/media3/extractor/mp4/y;

    .line 101
    iget v3, v2, Landroidx/media3/extractor/mp4/y;->k:I

    .line 103
    const/4 v10, 0x4

    .line 104
    const/4 v11, 0x0

    .line 105
    if-eqz v3, :cond_b

    .line 107
    iget-object v2, v0, Landroidx/media3/extractor/mp4/s;->h:Landroidx/media3/common/util/s0;

    .line 109
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->f()[B

    .line 112
    move-result-object v2

    .line 113
    aput-byte v11, v2, v11

    .line 115
    aput-byte v11, v2, v15

    .line 117
    const/4 v3, 0x2

    .line 118
    aput-byte v11, v2, v3

    .line 120
    iget-object v3, v4, Landroidx/media3/extractor/mp4/s$c;->a:Landroidx/media3/extractor/mp4/y;

    .line 122
    iget v3, v3, Landroidx/media3/extractor/mp4/y;->k:I

    .line 124
    rsub-int/lit8 v3, v3, 0x4

    .line 126
    add-int/2addr v7, v3

    .line 127
    :goto_0
    iget v12, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 129
    if-ge v12, v7, :cond_9

    .line 131
    iget v12, v0, Landroidx/media3/extractor/mp4/s;->w:I

    .line 133
    if-nez v12, :cond_8

    .line 135
    iget-object v12, v4, Landroidx/media3/extractor/mp4/s$c;->a:Landroidx/media3/extractor/mp4/y;

    .line 137
    iget v13, v12, Landroidx/media3/extractor/mp4/y;->k:I

    .line 139
    iget-boolean v5, v0, Landroidx/media3/extractor/mp4/s;->x:Z

    .line 141
    if-nez v5, :cond_5

    .line 143
    iget-object v5, v12, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 145
    invoke-static {v5}, Landroidx/media3/container/h;->s(Landroidx/media3/common/m0;)I

    .line 148
    move-result v5

    .line 149
    add-int/2addr v5, v13

    .line 150
    iget-object v12, v4, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 152
    iget-object v12, v12, Landroidx/media3/extractor/mp4/b0;->d:[I

    .line 154
    aget v12, v12, v14

    .line 156
    iget v9, v0, Landroidx/media3/extractor/mp4/s;->u:I

    .line 158
    sub-int/2addr v12, v9

    .line 159
    if-gt v5, v12, :cond_5

    .line 161
    iget-object v5, v4, Landroidx/media3/extractor/mp4/s$c;->a:Landroidx/media3/extractor/mp4/y;

    .line 163
    iget-object v5, v5, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 165
    invoke-static {v5}, Landroidx/media3/container/h;->s(Landroidx/media3/common/m0;)I

    .line 168
    move-result v5

    .line 169
    iget-object v9, v4, Landroidx/media3/extractor/mp4/s$c;->a:Landroidx/media3/extractor/mp4/y;

    .line 171
    iget v9, v9, Landroidx/media3/extractor/mp4/y;->k:I

    .line 173
    add-int v13, v9, v5

    .line 175
    goto :goto_1

    .line 176
    :cond_5
    move v5, v11

    .line 177
    :goto_1
    invoke-interface {v1, v2, v3, v13}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 180
    iget v9, v0, Landroidx/media3/extractor/mp4/s;->u:I

    .line 182
    add-int/2addr v9, v13

    .line 183
    iput v9, v0, Landroidx/media3/extractor/mp4/s;->u:I

    .line 185
    iget-object v9, v0, Landroidx/media3/extractor/mp4/s;->h:Landroidx/media3/common/util/s0;

    .line 187
    invoke-virtual {v9, v11}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 190
    iget-object v9, v0, Landroidx/media3/extractor/mp4/s;->h:Landroidx/media3/common/util/s0;

    .line 192
    invoke-virtual {v9}, Landroidx/media3/common/util/s0;->B()I

    .line 195
    move-result v9

    .line 196
    if-ltz v9, :cond_7

    .line 198
    sub-int/2addr v9, v5

    .line 199
    iput v9, v0, Landroidx/media3/extractor/mp4/s;->w:I

    .line 201
    iget-object v9, v0, Landroidx/media3/extractor/mp4/s;->g:Landroidx/media3/common/util/s0;

    .line 203
    invoke-virtual {v9, v11}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 206
    iget-object v9, v0, Landroidx/media3/extractor/mp4/s;->g:Landroidx/media3/common/util/s0;

    .line 208
    invoke-interface {v6, v9, v10}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 211
    iget v9, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 213
    add-int/2addr v9, v10

    .line 214
    iput v9, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 216
    if-lez v5, :cond_6

    .line 218
    iget-object v9, v0, Landroidx/media3/extractor/mp4/s;->h:Landroidx/media3/common/util/s0;

    .line 220
    invoke-interface {v6, v9, v5}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 223
    iget v9, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 225
    add-int/2addr v9, v5

    .line 226
    iput v9, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 228
    iget-object v9, v4, Landroidx/media3/extractor/mp4/s$c;->a:Landroidx/media3/extractor/mp4/y;

    .line 230
    iget-object v9, v9, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 232
    invoke-static {v2, v10, v5, v9}, Landroidx/media3/container/h;->m([BIILandroidx/media3/common/m0;)Z

    .line 235
    move-result v5

    .line 236
    if-eqz v5, :cond_6

    .line 238
    iput-boolean v15, v0, Landroidx/media3/extractor/mp4/s;->x:Z

    .line 240
    :cond_6
    :goto_2
    const/4 v5, -0x1

    .line 241
    goto :goto_0

    .line 242
    :cond_7
    const-string v1, "Invalid NAL length"

    .line 244
    const/4 v2, 0x0

    .line 245
    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 248
    move-result-object v1

    .line 249
    throw v1

    .line 250
    :cond_8
    invoke-interface {v6, v1, v12, v11}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 253
    move-result v5

    .line 254
    iget v9, v0, Landroidx/media3/extractor/mp4/s;->u:I

    .line 256
    add-int/2addr v9, v5

    .line 257
    iput v9, v0, Landroidx/media3/extractor/mp4/s;->u:I

    .line 259
    iget v9, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 261
    add-int/2addr v9, v5

    .line 262
    iput v9, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 264
    iget v9, v0, Landroidx/media3/extractor/mp4/s;->w:I

    .line 266
    sub-int/2addr v9, v5

    .line 267
    iput v9, v0, Landroidx/media3/extractor/mp4/s;->w:I

    .line 269
    goto :goto_2

    .line 270
    :cond_9
    const/4 v2, 0x0

    .line 271
    :cond_a
    move v10, v7

    .line 272
    goto/16 :goto_4

    .line 274
    :cond_b
    iget-object v2, v2, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 276
    iget-object v2, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 278
    const-string v3, "audio/ac4"

    .line 280
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 283
    move-result v2

    .line 284
    if-eqz v2, :cond_d

    .line 286
    iget v2, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 288
    if-nez v2, :cond_c

    .line 290
    iget-object v2, v0, Landroidx/media3/extractor/mp4/s;->i:Landroidx/media3/common/util/s0;

    .line 292
    invoke-static {v7, v2}, Landroidx/media3/extractor/c;->b(ILandroidx/media3/common/util/s0;)V

    .line 295
    iget-object v2, v0, Landroidx/media3/extractor/mp4/s;->i:Landroidx/media3/common/util/s0;

    .line 297
    const/4 v3, 0x7

    .line 298
    invoke-interface {v6, v2, v3}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 301
    iget v2, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 303
    add-int/2addr v2, v3

    .line 304
    iput v2, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 306
    :cond_c
    add-int/lit8 v7, v7, 0x7

    .line 308
    const/4 v2, 0x0

    .line 309
    goto :goto_3

    .line 310
    :cond_d
    iget-object v2, v4, Landroidx/media3/extractor/mp4/s$c;->f:Landroidx/media3/common/m0;

    .line 312
    if-eqz v2, :cond_f

    .line 314
    iget-object v2, v4, Landroidx/media3/extractor/mp4/s$c;->a:Landroidx/media3/extractor/mp4/y;

    .line 316
    iget-object v2, v2, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 318
    iget-object v2, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 320
    const-string v3, "audio/mpeg"

    .line 322
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 325
    move-result v2

    .line 326
    if-eqz v2, :cond_f

    .line 328
    iget-object v2, v4, Landroidx/media3/extractor/mp4/s$c;->f:Landroidx/media3/common/m0;

    .line 330
    iget-object v3, v0, Landroidx/media3/extractor/mp4/s;->i:Landroidx/media3/common/util/s0;

    .line 332
    invoke-virtual {v3, v10}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 335
    iget-object v3, v0, Landroidx/media3/extractor/mp4/s;->i:Landroidx/media3/common/util/s0;

    .line 337
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->f()[B

    .line 340
    move-result-object v3

    .line 341
    invoke-interface {v1, v3, v11, v10}, Landroidx/media3/extractor/t;->j([BII)V

    .line 344
    invoke-interface {v1}, Landroidx/media3/extractor/t;->o()V

    .line 347
    new-instance v3, Landroidx/media3/extractor/o0$a;

    .line 349
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 352
    iget-object v5, v4, Landroidx/media3/extractor/mp4/s$c;->c:Landroidx/media3/extractor/a1;

    .line 354
    iget-object v9, v0, Landroidx/media3/extractor/mp4/s;->i:Landroidx/media3/common/util/s0;

    .line 356
    invoke-virtual {v9}, Landroidx/media3/common/util/s0;->B()I

    .line 359
    move-result v9

    .line 360
    invoke-virtual {v3, v9}, Landroidx/media3/extractor/o0$a;->a(I)Z

    .line 363
    move-result v9

    .line 364
    if-eqz v9, :cond_e

    .line 366
    iget-object v9, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 368
    iget-object v10, v3, Landroidx/media3/extractor/o0$a;->b:Ljava/lang/String;

    .line 370
    invoke-static {v9, v10}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 373
    move-result v9

    .line 374
    if-nez v9, :cond_e

    .line 376
    invoke-virtual {v2}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 379
    move-result-object v2

    .line 380
    iget-object v3, v3, Landroidx/media3/extractor/o0$a;->b:Ljava/lang/String;

    .line 382
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 385
    invoke-virtual {v2, v3}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 388
    invoke-virtual {v2}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 391
    move-result-object v2

    .line 392
    :cond_e
    invoke-interface {v5, v2}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 395
    const/4 v2, 0x0

    .line 396
    iput-object v2, v4, Landroidx/media3/extractor/mp4/s$c;->f:Landroidx/media3/common/m0;

    .line 398
    goto :goto_3

    .line 399
    :cond_f
    const/4 v2, 0x0

    .line 400
    if-eqz v8, :cond_10

    .line 402
    invoke-virtual {v8, v1}, Landroidx/media3/extractor/b1;->d(Landroidx/media3/extractor/t;)V

    .line 405
    :cond_10
    :goto_3
    iget v3, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 407
    if-ge v3, v7, :cond_a

    .line 409
    sub-int v3, v7, v3

    .line 411
    invoke-interface {v6, v1, v3, v11}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 414
    move-result v3

    .line 415
    iget v5, v0, Landroidx/media3/extractor/mp4/s;->u:I

    .line 417
    add-int/2addr v5, v3

    .line 418
    iput v5, v0, Landroidx/media3/extractor/mp4/s;->u:I

    .line 420
    iget v5, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 422
    add-int/2addr v5, v3

    .line 423
    iput v5, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 425
    iget v5, v0, Landroidx/media3/extractor/mp4/s;->w:I

    .line 427
    sub-int/2addr v5, v3

    .line 428
    iput v5, v0, Landroidx/media3/extractor/mp4/s;->w:I

    .line 430
    goto :goto_3

    .line 431
    :goto_4
    iget-object v1, v4, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 433
    iget-object v3, v1, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 435
    aget-wide v12, v3, v14

    .line 437
    iget-object v1, v1, Landroidx/media3/extractor/mp4/b0;->g:[I

    .line 439
    aget v1, v1, v14

    .line 441
    iget-boolean v3, v0, Landroidx/media3/extractor/mp4/s;->x:Z

    .line 443
    if-nez v3, :cond_11

    .line 445
    const/high16 v3, 0x4000000

    .line 447
    or-int/2addr v1, v3

    .line 448
    :cond_11
    move v9, v1

    .line 449
    if-eqz v8, :cond_12

    .line 451
    move-object v7, v6

    .line 452
    move-object v6, v8

    .line 453
    move v1, v11

    .line 454
    move v11, v10

    .line 455
    move v10, v9

    .line 456
    move-wide v8, v12

    .line 457
    const/4 v12, 0x0

    .line 458
    const/4 v13, 0x0

    .line 459
    invoke-virtual/range {v6 .. v13}, Landroidx/media3/extractor/b1;->c(Landroidx/media3/extractor/a1;JIIILandroidx/media3/extractor/a1$a;)V

    .line 462
    add-int/2addr v14, v15

    .line 463
    iget-object v3, v4, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 465
    iget v3, v3, Landroidx/media3/extractor/mp4/b0;->b:I

    .line 467
    if-ne v14, v3, :cond_13

    .line 469
    invoke-virtual {v6, v7, v2}, Landroidx/media3/extractor/b1;->a(Landroidx/media3/extractor/a1;Landroidx/media3/extractor/a1$a;)V

    .line 472
    goto :goto_5

    .line 473
    :cond_12
    move-object v7, v6

    .line 474
    move v1, v11

    .line 475
    move v11, v10

    .line 476
    move v10, v9

    .line 477
    move-wide v8, v12

    .line 478
    const/4 v2, 0x0

    .line 479
    const/4 v12, 0x0

    .line 480
    move-wide v7, v8

    .line 481
    move v9, v10

    .line 482
    move v10, v11

    .line 483
    move v11, v2

    .line 484
    invoke-interface/range {v6 .. v12}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 487
    :cond_13
    :goto_5
    iget v2, v4, Landroidx/media3/extractor/mp4/s$c;->e:I

    .line 489
    add-int/2addr v2, v15

    .line 490
    iput v2, v4, Landroidx/media3/extractor/mp4/s$c;->e:I

    .line 492
    const/4 v2, -0x1

    .line 493
    iput v2, v0, Landroidx/media3/extractor/mp4/s;->t:I

    .line 495
    iput v1, v0, Landroidx/media3/extractor/mp4/s;->u:I

    .line 497
    iput v1, v0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 499
    iput v1, v0, Landroidx/media3/extractor/mp4/s;->w:I

    .line 501
    iput-boolean v1, v0, Landroidx/media3/extractor/mp4/s;->x:Z

    .line 503
    return v1

    .line 504
    :goto_6
    iput-wide v9, v1, Landroidx/media3/extractor/q0;->a:J

    .line 506
    return v15
.end method

.method private L(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->l:Landroidx/media3/extractor/mp4/v;

    .line 3
    iget-object v1, p0, Landroidx/media3/extractor/mp4/s;->m:Ljava/util/List;

    .line 5
    invoke-virtual {v0, p1, p2, v1}, Landroidx/media3/extractor/mp4/v;->c(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;Ljava/util/List;)I

    .line 8
    iget-wide p1, p2, Landroidx/media3/extractor/q0;->a:J

    .line 10
    const-wide/16 v0, 0x0

    .line 12
    cmp-long p1, p1, v0

    .line 14
    const/4 p2, 0x1

    .line 15
    if-nez p1, :cond_0

    .line 17
    invoke-direct {p0}, Landroidx/media3/extractor/mp4/s;->s()V

    .line 20
    :cond_0
    return p2
.end method

.method private static M(I)Z
    .locals 1

    .prologue
    .line 1
    const v0, 0x6d6f6f76

    .line 4
    if-eq p0, v0, :cond_1

    .line 6
    const v0, 0x7472616b

    .line 9
    if-eq p0, v0, :cond_1

    .line 11
    const v0, 0x6d646961

    .line 14
    if-eq p0, v0, :cond_1

    .line 16
    const v0, 0x6d696e66

    .line 19
    if-eq p0, v0, :cond_1

    .line 21
    const v0, 0x7374626c

    .line 24
    if-eq p0, v0, :cond_1

    .line 26
    const v0, 0x65647473

    .line 29
    if-eq p0, v0, :cond_1

    .line 31
    const v0, 0x6d657461

    .line 34
    if-eq p0, v0, :cond_1

    .line 36
    const v0, 0x61787465

    .line 39
    if-ne p0, v0, :cond_0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 p0, 0x0

    .line 43
    return p0

    .line 44
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 45
    return p0
.end method

.method private static N(I)Z
    .locals 1

    .prologue
    .line 1
    const v0, 0x6d646864

    .line 4
    if-eq p0, v0, :cond_1

    .line 6
    const v0, 0x6d766864

    .line 9
    if-eq p0, v0, :cond_1

    .line 11
    const v0, 0x68646c72    # 4.3148E24f

    .line 14
    if-eq p0, v0, :cond_1

    .line 16
    const v0, 0x73747364

    .line 19
    if-eq p0, v0, :cond_1

    .line 21
    const v0, 0x73747473

    .line 24
    if-eq p0, v0, :cond_1

    .line 26
    const v0, 0x73747373

    .line 29
    if-eq p0, v0, :cond_1

    .line 31
    const v0, 0x63747473

    .line 34
    if-eq p0, v0, :cond_1

    .line 36
    const v0, 0x656c7374

    .line 39
    if-eq p0, v0, :cond_1

    .line 41
    const v0, 0x73747363

    .line 44
    if-eq p0, v0, :cond_1

    .line 46
    const v0, 0x7374737a

    .line 49
    if-eq p0, v0, :cond_1

    .line 51
    const v0, 0x73747a32

    .line 54
    if-eq p0, v0, :cond_1

    .line 56
    const v0, 0x7374636f

    .line 59
    if-eq p0, v0, :cond_1

    .line 61
    const v0, 0x636f3634

    .line 64
    if-eq p0, v0, :cond_1

    .line 66
    const v0, 0x746b6864

    .line 69
    if-eq p0, v0, :cond_1

    .line 71
    const v0, 0x66747970

    .line 74
    if-eq p0, v0, :cond_1

    .line 76
    const v0, 0x75647461

    .line 79
    if-eq p0, v0, :cond_1

    .line 81
    const v0, 0x6b657973

    .line 84
    if-eq p0, v0, :cond_1

    .line 86
    const v0, 0x696c7374

    .line 89
    if-ne p0, v0, :cond_0

    .line 91
    goto :goto_0

    .line 92
    :cond_0
    const/4 p0, 0x0

    .line 93
    return p0

    .line 94
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 95
    return p0
.end method

.method private O(Landroidx/media3/common/g1;)Z
    .locals 5
    .param p1    # Landroidx/media3/common/g1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 4
    iget v1, p0, Landroidx/media3/extractor/mp4/s;->e:I

    .line 6
    and-int/lit8 v1, v1, 0x40

    .line 8
    if-nez v1, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v1, Landroidx/media3/extractor/mp4/p;

    .line 13
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 16
    const-class v2, Landroidx/media3/container/b;

    .line 18
    invoke-virtual {p1, v2, v1}, Landroidx/media3/common/g1;->h(Ljava/lang/Class;Lcom/google/common/base/k0;)Landroidx/media3/common/g1$a;

    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Landroidx/media3/container/b;

    .line 24
    if-nez p1, :cond_1

    .line 26
    return v0

    .line 27
    :cond_1
    new-instance v1, Landroidx/media3/common/util/s0;

    .line 29
    iget-object p1, p1, Landroidx/media3/container/b;->b:[B

    .line 31
    invoke-direct {v1, p1}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 34
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->b0()J

    .line 37
    move-result-wide v1

    .line 38
    const-wide/16 v3, 0x0

    .line 40
    cmp-long p1, v1, v3

    .line 42
    if-gtz p1, :cond_2

    .line 44
    return v0

    .line 45
    :cond_2
    iput-wide v1, p0, Landroidx/media3/extractor/mp4/s;->A:J

    .line 47
    const/4 p1, 0x1

    .line 48
    return p1

    .line 49
    :cond_3
    :goto_0
    return v0
.end method

.method private P(Landroidx/media3/extractor/mp4/s$c;J)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 3
    invoke-virtual {v0, p2, p3}, Landroidx/media3/extractor/mp4/b0;->a(J)I

    .line 6
    move-result v1

    .line 7
    const/4 v2, -0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-virtual {v0, p2, p3}, Landroidx/media3/extractor/mp4/b0;->b(J)I

    .line 13
    move-result v1

    .line 14
    :cond_0
    iput v1, p1, Landroidx/media3/extractor/mp4/s$c;->e:I

    .line 16
    return-void
.end method

.method public static synthetic g(Landroidx/media3/extractor/mp4/y;)Landroidx/media3/extractor/mp4/y;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public static synthetic h(Landroidx/media3/container/b;)Z
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/container/b;->a:Ljava/lang/String;

    .line 3
    const-string v0, "auxiliary.tracks.offset"

    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static i(Landroidx/media3/extractor/text/q$a;)[Landroidx/media3/extractor/s;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Landroidx/media3/extractor/mp4/s;

    .line 4
    invoke-direct {v1, p0, v0}, Landroidx/media3/extractor/mp4/s;-><init>(Landroidx/media3/extractor/text/q$a;I)V

    .line 7
    const/4 p0, 0x1

    .line 8
    new-array p0, p0, [Landroidx/media3/extractor/s;

    .line 10
    aput-object v1, p0, v0

    .line 12
    return-object p0
.end method

.method public static synthetic j()[Landroidx/media3/extractor/s;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/mp4/s;

    .line 3
    sget-object v1, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    .line 5
    const/16 v2, 0x10

    .line 7
    invoke-direct {v0, v1, v2}, Landroidx/media3/extractor/mp4/s;-><init>(Landroidx/media3/extractor/text/q$a;I)V

    .line 10
    const/4 v1, 0x1

    .line 11
    new-array v1, v1, [Landroidx/media3/extractor/s;

    .line 13
    const/4 v2, 0x0

    .line 14
    aput-object v0, v1, v2

    .line 16
    return-object v1
.end method

.method public static synthetic k(Landroidx/media3/container/b;)Z
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/container/b;->a:Ljava/lang/String;

    .line 3
    const-string v0, "auxiliary.tracks.map"

    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static synthetic l(Landroidx/media3/container/b;)Z
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/container/b;->a:Ljava/lang/String;

    .line 3
    const-string v0, "auxiliary.tracks.interleaved"

    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method static synthetic m(Landroidx/media3/extractor/mp4/b0;J)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/media3/extractor/mp4/s;->x(Landroidx/media3/extractor/mp4/b0;J)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic n(Landroidx/media3/extractor/mp4/b0;JJ)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/media3/extractor/mp4/s;->z(Landroidx/media3/extractor/mp4/b0;JJ)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private static o(I)I
    .locals 1

    .prologue
    .line 1
    const v0, 0x68656963

    .line 4
    if-eq p0, v0, :cond_1

    .line 6
    const v0, 0x71742020

    .line 9
    if-eq p0, v0, :cond_0

    .line 11
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_1
    const/4 p0, 0x2

    .line 16
    return p0
.end method

.method private static p([Landroidx/media3/extractor/mp4/s$c;)[[J
    .locals 15

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    new-array v0, v0, [[J

    .line 4
    array-length v1, p0

    .line 5
    new-array v1, v1, [I

    .line 7
    array-length v2, p0

    .line 8
    new-array v2, v2, [J

    .line 10
    array-length v3, p0

    .line 11
    new-array v3, v3, [Z

    .line 13
    const/4 v4, 0x0

    .line 14
    move v5, v4

    .line 15
    :goto_0
    array-length v6, p0

    .line 16
    if-ge v5, v6, :cond_0

    .line 18
    aget-object v6, p0, v5

    .line 20
    iget-object v6, v6, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 22
    iget v6, v6, Landroidx/media3/extractor/mp4/b0;->b:I

    .line 24
    new-array v6, v6, [J

    .line 26
    aput-object v6, v0, v5

    .line 28
    aget-object v6, p0, v5

    .line 30
    iget-object v6, v6, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 32
    iget-object v6, v6, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 34
    aget-wide v7, v6, v4

    .line 36
    aput-wide v7, v2, v5

    .line 38
    add-int/lit8 v5, v5, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const-wide/16 v5, 0x0

    .line 43
    move v7, v4

    .line 44
    :goto_1
    array-length v8, p0

    .line 45
    if-ge v7, v8, :cond_4

    .line 47
    const-wide v8, 0x7fffffffffffffffL

    .line 52
    const/4 v10, -0x1

    .line 53
    move v11, v4

    .line 54
    :goto_2
    array-length v12, p0

    .line 55
    if-ge v11, v12, :cond_2

    .line 57
    aget-boolean v12, v3, v11

    .line 59
    if-nez v12, :cond_1

    .line 61
    aget-wide v12, v2, v11

    .line 63
    cmp-long v14, v12, v8

    .line 65
    if-gtz v14, :cond_1

    .line 67
    move v10, v11

    .line 68
    move-wide v8, v12

    .line 69
    :cond_1
    add-int/lit8 v11, v11, 0x1

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    aget v8, v1, v10

    .line 74
    aget-object v9, v0, v10

    .line 76
    aput-wide v5, v9, v8

    .line 78
    aget-object v11, p0, v10

    .line 80
    iget-object v11, v11, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 82
    iget-object v12, v11, Landroidx/media3/extractor/mp4/b0;->d:[I

    .line 84
    aget v12, v12, v8

    .line 86
    int-to-long v12, v12

    .line 87
    add-long/2addr v5, v12

    .line 88
    const/4 v12, 0x1

    .line 89
    add-int/2addr v8, v12

    .line 90
    aput v8, v1, v10

    .line 92
    array-length v9, v9

    .line 93
    if-ge v8, v9, :cond_3

    .line 95
    iget-object v9, v11, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 97
    aget-wide v8, v9, v8

    .line 99
    aput-wide v8, v2, v10

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    aput-boolean v12, v3, v10

    .line 104
    add-int/lit8 v7, v7, 0x1

    .line 106
    goto :goto_1

    .line 107
    :cond_4
    return-object v0
.end method

.method private q(Landroidx/media3/common/m0;)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    const-string v1, "video/avc"

    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget p1, p0, Landroidx/media3/extractor/mp4/s;->e:I

    .line 15
    and-int/lit8 p1, p1, 0x20

    .line 17
    if-eqz p1, :cond_0

    .line 19
    return v1

    .line 20
    :cond_0
    return v2

    .line 21
    :cond_1
    iget-object p1, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 23
    const-string v0, "video/hevc"

    .line 25
    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_2

    .line 31
    iget p1, p0, Landroidx/media3/extractor/mp4/s;->e:I

    .line 33
    and-int/lit16 p1, p1, 0x80

    .line 35
    if-eqz p1, :cond_2

    .line 37
    return v1

    .line 38
    :cond_2
    return v2
.end method

.method public static r(I)I
    .locals 1

    .prologue
    .line 1
    and-int/lit8 v0, p0, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/16 v0, 0x20

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 p0, p0, 0x2

    .line 11
    if-eqz p0, :cond_1

    .line 13
    or-int/lit16 p0, v0, 0x80

    .line 15
    return p0

    .line 16
    :cond_1
    return v0
.end method

.method private s()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/extractor/mp4/s;->o:I

    .line 4
    iput v0, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 6
    return-void
.end method

.method private static t(Landroidx/media3/extractor/mp4/b0;J)J
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 3
    iget-object v0, v0, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 5
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 7
    invoke-static {v0}, Landroidx/media3/common/h1;->w(Ljava/lang/String;)Z

    .line 10
    move-result v0

    .line 11
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    if-eqz v0, :cond_8

    .line 18
    invoke-virtual {p0}, Landroidx/media3/extractor/mp4/b0;->c()Z

    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 24
    goto :goto_5

    .line 25
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/b0;->j:Z

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget v0, p0, Landroidx/media3/extractor/mp4/b0;->b:I

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 34
    array-length v0, v0

    .line 35
    :goto_0
    const/16 v3, 0x14

    .line 37
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 40
    move-result v0

    .line 41
    cmp-long v3, p1, v1

    .line 43
    const/4 v4, 0x0

    .line 44
    if-eqz v3, :cond_2

    .line 46
    const/4 v3, 0x1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move v3, v4

    .line 49
    :goto_1
    invoke-static {v3}, Lcom/google/common/base/j0;->g0(Z)V

    .line 52
    const-wide/32 v5, 0x989680

    .line 55
    invoke-static {p1, p2, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 58
    move-result-wide p1

    .line 59
    const/4 v3, -0x1

    .line 60
    move v6, v3

    .line 61
    move v5, v4

    .line 62
    :goto_2
    if-ge v4, v0, :cond_6

    .line 64
    iget-boolean v7, p0, Landroidx/media3/extractor/mp4/b0;->j:Z

    .line 66
    if-eqz v7, :cond_3

    .line 68
    move v7, v4

    .line 69
    goto :goto_3

    .line 70
    :cond_3
    iget-object v7, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 72
    aget v7, v7, v4

    .line 74
    :goto_3
    iget-object v8, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 76
    aget-wide v9, v8, v7

    .line 78
    cmp-long v8, v9, p1

    .line 80
    if-lez v8, :cond_4

    .line 82
    goto :goto_4

    .line 83
    :cond_4
    const-wide/16 v11, 0x0

    .line 85
    cmp-long v8, v9, v11

    .line 87
    if-ltz v8, :cond_5

    .line 89
    iget-object v8, p0, Landroidx/media3/extractor/mp4/b0;->d:[I

    .line 91
    aget v8, v8, v7

    .line 93
    if-le v8, v5, :cond_5

    .line 95
    move v6, v7

    .line 96
    move v5, v8

    .line 97
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 99
    goto :goto_2

    .line 100
    :cond_6
    :goto_4
    if-ne v6, v3, :cond_7

    .line 102
    return-wide v1

    .line 103
    :cond_7
    iget-object p0, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 105
    aget-wide p1, p0, v6

    .line 107
    return-wide p1

    .line 108
    :cond_8
    :goto_5
    return-wide v1
.end method

.method private u(Landroidx/media3/common/g1;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/g1;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/mp4/r;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-class v1, Landroidx/media3/container/b;

    .line 8
    invoke-virtual {p1, v1, v0}, Landroidx/media3/common/g1;->h(Ljava/lang/Class;Lcom/google/common/base/k0;)Landroidx/media3/common/g1$a;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/media3/container/b;

    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-virtual {p1}, Landroidx/media3/container/b;->d()Ljava/util/List;

    .line 20
    move-result-object p1

    .line 21
    new-instance v0, Ljava/util/ArrayList;

    .line 23
    check-cast p1, Ljava/util/ArrayList;

    .line 25
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 28
    move-result v1

    .line 29
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    const/4 v1, 0x0

    .line 33
    move v2, v1

    .line 34
    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 37
    move-result v3

    .line 38
    if-ge v2, v3, :cond_3

    .line 40
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Ljava/lang/Integer;

    .line 46
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 49
    move-result v3

    .line 50
    const/4 v4, 0x1

    .line 51
    if-eqz v3, :cond_2

    .line 53
    const/4 v5, 0x2

    .line 54
    if-eq v3, v4, :cond_1

    .line 56
    const/4 v4, 0x3

    .line 57
    if-eq v3, v5, :cond_2

    .line 59
    if-eq v3, v4, :cond_0

    .line 61
    move v4, v1

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    const/4 v4, 0x4

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move v4, v5

    .line 66
    :cond_2
    :goto_1
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    add-int/lit8 v2, v2, 0x1

    .line 75
    goto :goto_0

    .line 76
    :cond_3
    return-object v0
.end method

.method private static x(Landroidx/media3/extractor/mp4/b0;J)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/extractor/mp4/b0;->a(J)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-virtual {p0, p1, p2}, Landroidx/media3/extractor/mp4/b0;->b(J)I

    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_0
    return v0
.end method

.method private y(J)I
    .locals 22

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v4, -0x1

    .line 4
    const/4 v5, 0x0

    .line 5
    move v6, v4

    .line 6
    move v7, v5

    .line 7
    const-wide v8, 0x7fffffffffffffffL

    .line 12
    const/4 v10, 0x1

    .line 13
    const-wide v11, 0x7fffffffffffffffL

    .line 18
    const/4 v13, 0x1

    .line 19
    const-wide v14, 0x7fffffffffffffffL

    .line 24
    const-wide v16, 0x7fffffffffffffffL

    .line 29
    :goto_0
    iget-object v1, v0, Landroidx/media3/extractor/mp4/s;->F:[Landroidx/media3/extractor/mp4/s$c;

    .line 31
    array-length v2, v1

    .line 32
    if-ge v7, v2, :cond_7

    .line 34
    aget-object v1, v1, v7

    .line 36
    iget v2, v1, Landroidx/media3/extractor/mp4/s$c;->e:I

    .line 38
    iget-object v1, v1, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 40
    iget v3, v1, Landroidx/media3/extractor/mp4/b0;->b:I

    .line 42
    if-ne v2, v3, :cond_0

    .line 44
    goto :goto_3

    .line 45
    :cond_0
    iget-object v1, v1, Landroidx/media3/extractor/mp4/b0;->c:[J

    .line 47
    aget-wide v18, v1, v2

    .line 49
    iget-object v1, v0, Landroidx/media3/extractor/mp4/s;->G:[[J

    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    aget-object v1, v1, v7

    .line 56
    aget-wide v2, v1, v2

    .line 58
    sub-long v18, v18, p1

    .line 60
    const-wide/16 v20, 0x0

    .line 62
    cmp-long v1, v18, v20

    .line 64
    if-ltz v1, :cond_2

    .line 66
    const-wide/32 v20, 0x40000

    .line 69
    cmp-long v1, v18, v20

    .line 71
    if-ltz v1, :cond_1

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    move v1, v5

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    :goto_1
    const/4 v1, 0x1

    .line 77
    :goto_2
    if-nez v1, :cond_3

    .line 79
    if-nez v13, :cond_4

    .line 81
    :cond_3
    if-ne v1, v13, :cond_5

    .line 83
    cmp-long v20, v18, v14

    .line 85
    if-gez v20, :cond_5

    .line 87
    :cond_4
    move v13, v1

    .line 88
    move-wide v11, v2

    .line 89
    move v6, v7

    .line 90
    move-wide/from16 v14, v18

    .line 92
    :cond_5
    cmp-long v18, v2, v8

    .line 94
    if-gez v18, :cond_6

    .line 96
    move v10, v1

    .line 97
    move-wide v8, v2

    .line 98
    move v4, v7

    .line 99
    :cond_6
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 101
    goto :goto_0

    .line 102
    :cond_7
    cmp-long v1, v8, v16

    .line 104
    if-eqz v1, :cond_9

    .line 106
    if-eqz v10, :cond_9

    .line 108
    const-wide/32 v1, 0xa00000

    .line 111
    add-long/2addr v8, v1

    .line 112
    cmp-long v1, v11, v8

    .line 114
    if-gez v1, :cond_8

    .line 116
    goto :goto_4

    .line 117
    :cond_8
    return v4

    .line 118
    :cond_9
    :goto_4
    return v6
.end method

.method private static z(Landroidx/media3/extractor/mp4/b0;JJ)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/media3/extractor/mp4/s;->x(Landroidx/media3/extractor/mp4/b0;J)I

    .line 4
    move-result p1

    .line 5
    const/4 p2, -0x1

    .line 6
    if-ne p1, p2, :cond_0

    .line 8
    return-wide p3

    .line 9
    :cond_0
    iget-object p0, p0, Landroidx/media3/extractor/mp4/b0;->c:[J

    .line 11
    aget-wide p1, p0, p1

    .line 13
    invoke-static {p1, p2, p3, p4}, Ljava/lang/Math;->min(JJ)J

    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method


# virtual methods
.method public a(JJ)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->k:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Landroidx/media3/extractor/mp4/s;->r:I

    .line 9
    const/4 v1, -0x1

    .line 10
    iput v1, p0, Landroidx/media3/extractor/mp4/s;->t:I

    .line 12
    iput v0, p0, Landroidx/media3/extractor/mp4/s;->u:I

    .line 14
    iput v0, p0, Landroidx/media3/extractor/mp4/s;->v:I

    .line 16
    iput v0, p0, Landroidx/media3/extractor/mp4/s;->w:I

    .line 18
    iput-boolean v0, p0, Landroidx/media3/extractor/mp4/s;->x:Z

    .line 20
    iput-boolean v0, p0, Landroidx/media3/extractor/mp4/s;->C:Z

    .line 22
    const-wide/16 v1, 0x0

    .line 24
    cmp-long p1, p1, v1

    .line 26
    if-nez p1, :cond_1

    .line 28
    iget p1, p0, Landroidx/media3/extractor/mp4/s;->o:I

    .line 30
    const/4 p2, 0x3

    .line 31
    if-eq p1, p2, :cond_0

    .line 33
    invoke-direct {p0}, Landroidx/media3/extractor/mp4/s;->s()V

    .line 36
    return-void

    .line 37
    :cond_0
    iget-object p1, p0, Landroidx/media3/extractor/mp4/s;->l:Landroidx/media3/extractor/mp4/v;

    .line 39
    invoke-virtual {p1}, Landroidx/media3/extractor/mp4/v;->g()V

    .line 42
    iget-object p1, p0, Landroidx/media3/extractor/mp4/s;->m:Ljava/util/List;

    .line 44
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 47
    return-void

    .line 48
    :cond_1
    iget-object p1, p0, Landroidx/media3/extractor/mp4/s;->F:[Landroidx/media3/extractor/mp4/s$c;

    .line 50
    array-length p2, p1

    .line 51
    :goto_0
    if-ge v0, p2, :cond_3

    .line 53
    aget-object v1, p1, v0

    .line 55
    invoke-direct {p0, v1, p3, p4}, Landroidx/media3/extractor/mp4/s;->P(Landroidx/media3/extractor/mp4/s$c;J)V

    .line 58
    iget-object v1, v1, Landroidx/media3/extractor/mp4/s$c;->d:Landroidx/media3/extractor/b1;

    .line 60
    if-eqz v1, :cond_2

    .line 62
    invoke-virtual {v1}, Landroidx/media3/extractor/b1;->b()V

    .line 65
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 67
    goto :goto_0

    .line 68
    :cond_3
    return-void
.end method

.method public c()Ljava/util/List;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->n:Lcom/google/common/collect/k6;

    .line 3
    return-object v0
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/s;->f:Z

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/s;->C:Z

    .line 8
    if-eqz v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->o:I

    .line 13
    if-eqz v0, :cond_4

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eq v0, v2, :cond_3

    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq v0, v1, :cond_2

    .line 21
    const/4 v1, 0x3

    .line 22
    if-ne v0, v1, :cond_1

    .line 24
    invoke-direct {p0, p1, p2}, Landroidx/media3/extractor/mp4/s;->L(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 27
    return v2

    .line 28
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 33
    throw p1

    .line 34
    :cond_2
    invoke-direct {p0, p1, p2}, Landroidx/media3/extractor/mp4/s;->K(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 37
    move-result p1

    .line 38
    return p1

    .line 39
    :cond_3
    invoke-direct {p0, p1, p2}, Landroidx/media3/extractor/mp4/s;->J(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)Z

    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 45
    return v2

    .line 46
    :cond_4
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp4/s;->I(Landroidx/media3/extractor/t;)Z

    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_0

    .line 52
    return v1
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->e:I

    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    invoke-static {p1, v0}, Landroidx/media3/extractor/mp4/x;->d(Landroidx/media3/extractor/t;Z)Landroidx/media3/extractor/w0;

    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_1

    .line 18
    invoke-static {p1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 21
    move-result-object v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 26
    move-result-object v0

    .line 27
    :goto_1
    iput-object v0, p0, Landroidx/media3/extractor/mp4/s;->n:Lcom/google/common/collect/k6;

    .line 29
    if-nez p1, :cond_2

    .line 31
    return v2

    .line 32
    :cond_2
    return v1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp4/s;->e:I

    .line 3
    and-int/lit8 v0, v0, 0x10

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Landroidx/media3/extractor/text/s;

    .line 9
    iget-object v1, p0, Landroidx/media3/extractor/mp4/s;->d:Landroidx/media3/extractor/text/q$a;

    .line 11
    invoke-direct {v0, p1, v1}, Landroidx/media3/extractor/text/s;-><init>(Landroidx/media3/extractor/u;Landroidx/media3/extractor/text/q$a;)V

    .line 14
    move-object p1, v0

    .line 15
    :cond_0
    iput-object p1, p0, Landroidx/media3/extractor/mp4/s;->E:Landroidx/media3/extractor/u;

    .line 17
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public v(I)[J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->F:[Landroidx/media3/extractor/mp4/s$c;

    .line 3
    array-length v1, v0

    .line 4
    if-gt v1, p1, :cond_0

    .line 6
    const/4 p1, 0x0

    .line 7
    new-array p1, p1, [J

    .line 9
    return-object p1

    .line 10
    :cond_0
    aget-object p1, v0, p1

    .line 12
    iget-object p1, p1, Landroidx/media3/extractor/mp4/s$c;->b:Landroidx/media3/extractor/mp4/b0;

    .line 14
    iget-object p1, p1, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 16
    return-object p1
.end method

.method public w()Lcom/google/common/collect/k6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/extractor/w0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/s;->n:Lcom/google/common/collect/k6;

    .line 3
    return-object v0
.end method
