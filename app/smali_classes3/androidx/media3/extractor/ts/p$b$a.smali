.class final Landroidx/media3/extractor/ts/p$b$a;
.super Ljava/lang/Object;
.source "H264Reader.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/ts/p$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field private static final q:I = 0x2

.field private static final r:I = 0x7


# instance fields
.field private a:Z

.field private b:Z

.field private c:Landroidx/media3/container/h$m;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:Z

.field private i:Z

.field private j:Z

.field private k:Z

.field private l:I

.field private m:I

.field private n:I

.field private o:I

.field private p:I


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Landroidx/media3/extractor/ts/p$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic a(Landroidx/media3/extractor/ts/p$b$a;Landroidx/media3/extractor/ts/p$b$a;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/p$b$a;->c(Landroidx/media3/extractor/ts/p$b$a;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private c(Landroidx/media3/extractor/ts/p$b$a;)Z
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p$b$a;->a:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    iget-boolean v0, p1, Landroidx/media3/extractor/ts/p$b$a;->a:Z

    .line 9
    const/4 v2, 0x1

    .line 10
    if-nez v0, :cond_1

    .line 12
    return v2

    .line 13
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/ts/p$b$a;->c:Landroidx/media3/container/h$m;

    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    iget-object v3, p1, Landroidx/media3/extractor/ts/p$b$a;->c:Landroidx/media3/container/h$m;

    .line 20
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    iget v4, p0, Landroidx/media3/extractor/ts/p$b$a;->f:I

    .line 25
    iget v5, p1, Landroidx/media3/extractor/ts/p$b$a;->f:I

    .line 27
    if-ne v4, v5, :cond_7

    .line 29
    iget v4, p0, Landroidx/media3/extractor/ts/p$b$a;->g:I

    .line 31
    iget v5, p1, Landroidx/media3/extractor/ts/p$b$a;->g:I

    .line 33
    if-ne v4, v5, :cond_7

    .line 35
    iget-boolean v4, p0, Landroidx/media3/extractor/ts/p$b$a;->h:Z

    .line 37
    iget-boolean v5, p1, Landroidx/media3/extractor/ts/p$b$a;->h:Z

    .line 39
    if-ne v4, v5, :cond_7

    .line 41
    iget-boolean v4, p0, Landroidx/media3/extractor/ts/p$b$a;->i:Z

    .line 43
    if-eqz v4, :cond_2

    .line 45
    iget-boolean v4, p1, Landroidx/media3/extractor/ts/p$b$a;->i:Z

    .line 47
    if-eqz v4, :cond_2

    .line 49
    iget-boolean v4, p0, Landroidx/media3/extractor/ts/p$b$a;->j:Z

    .line 51
    iget-boolean v5, p1, Landroidx/media3/extractor/ts/p$b$a;->j:Z

    .line 53
    if-ne v4, v5, :cond_7

    .line 55
    :cond_2
    iget v4, p0, Landroidx/media3/extractor/ts/p$b$a;->d:I

    .line 57
    iget v5, p1, Landroidx/media3/extractor/ts/p$b$a;->d:I

    .line 59
    if-eq v4, v5, :cond_3

    .line 61
    if-eqz v4, :cond_7

    .line 63
    if-eqz v5, :cond_7

    .line 65
    :cond_3
    iget v0, v0, Landroidx/media3/container/h$m;->n:I

    .line 67
    if-nez v0, :cond_4

    .line 69
    iget v4, v3, Landroidx/media3/container/h$m;->n:I

    .line 71
    if-nez v4, :cond_4

    .line 73
    iget v4, p0, Landroidx/media3/extractor/ts/p$b$a;->m:I

    .line 75
    iget v5, p1, Landroidx/media3/extractor/ts/p$b$a;->m:I

    .line 77
    if-ne v4, v5, :cond_7

    .line 79
    iget v4, p0, Landroidx/media3/extractor/ts/p$b$a;->n:I

    .line 81
    iget v5, p1, Landroidx/media3/extractor/ts/p$b$a;->n:I

    .line 83
    if-ne v4, v5, :cond_7

    .line 85
    :cond_4
    if-ne v0, v2, :cond_5

    .line 87
    iget v0, v3, Landroidx/media3/container/h$m;->n:I

    .line 89
    if-ne v0, v2, :cond_5

    .line 91
    iget v0, p0, Landroidx/media3/extractor/ts/p$b$a;->o:I

    .line 93
    iget v3, p1, Landroidx/media3/extractor/ts/p$b$a;->o:I

    .line 95
    if-ne v0, v3, :cond_7

    .line 97
    iget v0, p0, Landroidx/media3/extractor/ts/p$b$a;->p:I

    .line 99
    iget v3, p1, Landroidx/media3/extractor/ts/p$b$a;->p:I

    .line 101
    if-ne v0, v3, :cond_7

    .line 103
    :cond_5
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p$b$a;->k:Z

    .line 105
    iget-boolean v3, p1, Landroidx/media3/extractor/ts/p$b$a;->k:Z

    .line 107
    if-ne v0, v3, :cond_7

    .line 109
    if-eqz v0, :cond_6

    .line 111
    iget v0, p0, Landroidx/media3/extractor/ts/p$b$a;->l:I

    .line 113
    iget p1, p1, Landroidx/media3/extractor/ts/p$b$a;->l:I

    .line 115
    if-eq v0, p1, :cond_6

    .line 117
    goto :goto_0

    .line 118
    :cond_6
    return v1

    .line 119
    :cond_7
    :goto_0
    return v2
.end method


# virtual methods
.method public b()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/p$b$a;->b:Z

    .line 4
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/p$b$a;->a:Z

    .line 6
    return-void
.end method

.method public d()Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p$b$a;->b:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget v0, p0, Landroidx/media3/extractor/ts/p$b$a;->e:I

    .line 7
    const/4 v1, 0x7

    .line 8
    if-eq v0, v1, :cond_0

    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_1
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public e(Landroidx/media3/container/h$m;IIIIZZZZIIIII)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/ts/p$b$a;->c:Landroidx/media3/container/h$m;

    .line 3
    iput p2, p0, Landroidx/media3/extractor/ts/p$b$a;->d:I

    .line 5
    iput p3, p0, Landroidx/media3/extractor/ts/p$b$a;->e:I

    .line 7
    iput p4, p0, Landroidx/media3/extractor/ts/p$b$a;->f:I

    .line 9
    iput p5, p0, Landroidx/media3/extractor/ts/p$b$a;->g:I

    .line 11
    iput-boolean p6, p0, Landroidx/media3/extractor/ts/p$b$a;->h:Z

    .line 13
    iput-boolean p7, p0, Landroidx/media3/extractor/ts/p$b$a;->i:Z

    .line 15
    iput-boolean p8, p0, Landroidx/media3/extractor/ts/p$b$a;->j:Z

    .line 17
    iput-boolean p9, p0, Landroidx/media3/extractor/ts/p$b$a;->k:Z

    .line 19
    iput p10, p0, Landroidx/media3/extractor/ts/p$b$a;->l:I

    .line 21
    iput p11, p0, Landroidx/media3/extractor/ts/p$b$a;->m:I

    .line 23
    iput p12, p0, Landroidx/media3/extractor/ts/p$b$a;->n:I

    .line 25
    iput p13, p0, Landroidx/media3/extractor/ts/p$b$a;->o:I

    .line 27
    iput p14, p0, Landroidx/media3/extractor/ts/p$b$a;->p:I

    .line 29
    const/4 p1, 0x1

    .line 30
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/p$b$a;->a:Z

    .line 32
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/p$b$a;->b:Z

    .line 34
    return-void
.end method

.method public f(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/ts/p$b$a;->e:I

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/p$b$a;->b:Z

    .line 6
    return-void
.end method
