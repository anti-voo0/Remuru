.class public final Landroidx/media3/common/g4$c;
.super Ljava/lang/Object;
.source "SimpleBasePlayer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/g4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/g4$c$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Landroidx/media3/common/x4;

.field public final c:Landroidx/media3/common/z0;

.field public final d:Landroidx/media3/common/f1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final e:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final f:Landroidx/media3/common/z0$g;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final g:J

.field public final h:J

.field public final i:J

.field public final j:Z

.field public final k:Z

.field public final l:J

.field public final m:J

.field public final n:J

.field public final o:Z

.field public final p:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/g4$d;",
            ">;"
        }
    .end annotation
.end field

.field private final q:[J


# direct methods
.method private constructor <init>(Landroidx/media3/common/g4$c$a;)V
    .locals 9

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->a(Landroidx/media3/common/g4$c$a;)Landroidx/media3/common/z0$g;

    move-result-object v0

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-nez v0, :cond_3

    .line 4
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->b(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v5

    cmp-long v0, v5, v1

    if-nez v0, :cond_0

    move v0, v4

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    const-string v5, "presentationStartTimeMs can only be set if liveConfiguration != null"

    .line 5
    invoke-static {v0, v5}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 6
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->c(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v5

    cmp-long v0, v5, v1

    if-nez v0, :cond_1

    move v0, v4

    goto :goto_1

    :cond_1
    move v0, v3

    :goto_1
    const-string v5, "windowStartTimeMs can only be set if liveConfiguration != null"

    .line 7
    invoke-static {v0, v5}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 8
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->d(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v5

    cmp-long v0, v5, v1

    if-nez v0, :cond_2

    move v0, v4

    goto :goto_2

    :cond_2
    move v0, v3

    :goto_2
    const-string v5, "elapsedRealtimeEpochOffsetMs can only be set if liveConfiguration != null"

    .line 9
    invoke-static {v0, v5}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    goto :goto_4

    .line 10
    :cond_3
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->b(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v5

    cmp-long v0, v5, v1

    if-eqz v0, :cond_5

    .line 11
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->c(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v5

    cmp-long v0, v5, v1

    if-eqz v0, :cond_5

    .line 12
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->c(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v5

    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->b(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v7

    cmp-long v0, v5, v7

    if-ltz v0, :cond_4

    move v0, v4

    goto :goto_3

    :cond_4
    move v0, v3

    :goto_3
    const-string v5, "windowStartTimeMs can\'t be less than presentationStartTimeMs"

    .line 13
    invoke-static {v0, v5}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 14
    :cond_5
    :goto_4
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->e(Landroidx/media3/common/g4$c$a;)Lcom/google/common/collect/k6;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    .line 15
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->f(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v5

    cmp-long v1, v5, v1

    if-eqz v1, :cond_7

    .line 16
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->g(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v1

    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->f(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v5

    cmp-long v1, v1, v5

    if-gtz v1, :cond_6

    move v1, v4

    goto :goto_5

    :cond_6
    move v1, v3

    :goto_5
    const-string v2, "defaultPositionUs can\'t be greater than durationUs"

    .line 17
    invoke-static {v1, v2}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 18
    :cond_7
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->h(Landroidx/media3/common/g4$c$a;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/common/g4$c;->a:Ljava/lang/Object;

    .line 19
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->i(Landroidx/media3/common/g4$c$a;)Landroidx/media3/common/x4;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/common/g4$c;->b:Landroidx/media3/common/x4;

    .line 20
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->j(Landroidx/media3/common/g4$c$a;)Landroidx/media3/common/z0;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/common/g4$c;->c:Landroidx/media3/common/z0;

    .line 21
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->k(Landroidx/media3/common/g4$c$a;)Landroidx/media3/common/f1;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/common/g4$c;->d:Landroidx/media3/common/f1;

    .line 22
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->l(Landroidx/media3/common/g4$c$a;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/common/g4$c;->e:Ljava/lang/Object;

    .line 23
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->a(Landroidx/media3/common/g4$c$a;)Landroidx/media3/common/z0$g;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/common/g4$c;->f:Landroidx/media3/common/z0$g;

    .line 24
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->b(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v1

    iput-wide v1, p0, Landroidx/media3/common/g4$c;->g:J

    .line 25
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->c(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v1

    iput-wide v1, p0, Landroidx/media3/common/g4$c;->h:J

    .line 26
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->d(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v1

    iput-wide v1, p0, Landroidx/media3/common/g4$c;->i:J

    .line 27
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->m(Landroidx/media3/common/g4$c$a;)Z

    move-result v1

    iput-boolean v1, p0, Landroidx/media3/common/g4$c;->j:Z

    .line 28
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->n(Landroidx/media3/common/g4$c$a;)Z

    move-result v1

    iput-boolean v1, p0, Landroidx/media3/common/g4$c;->k:Z

    .line 29
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->g(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v1

    iput-wide v1, p0, Landroidx/media3/common/g4$c;->l:J

    .line 30
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->f(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v1

    iput-wide v1, p0, Landroidx/media3/common/g4$c;->m:J

    .line 31
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->o(Landroidx/media3/common/g4$c$a;)J

    move-result-wide v1

    iput-wide v1, p0, Landroidx/media3/common/g4$c;->n:J

    .line 32
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->p(Landroidx/media3/common/g4$c$a;)Z

    move-result v5

    iput-boolean v5, p0, Landroidx/media3/common/g4$c;->o:Z

    .line 33
    invoke-static {p1}, Landroidx/media3/common/g4$c$a;->e(Landroidx/media3/common/g4$c$a;)Lcom/google/common/collect/k6;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    .line 34
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    move-result v5

    new-array v5, v5, [J

    iput-object v5, p0, Landroidx/media3/common/g4$c;->q:[J

    .line 35
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_8

    neg-long v1, v1

    .line 36
    aput-wide v1, v5, v3

    :goto_6
    add-int/lit8 p1, v0, -0x1

    if-ge v3, p1, :cond_8

    .line 37
    iget-object p1, p0, Landroidx/media3/common/g4$c;->q:[J

    add-int/lit8 v1, v3, 0x1

    aget-wide v5, p1, v3

    iget-object v2, p0, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/common/g4$d;

    iget-wide v2, v2, Landroidx/media3/common/g4$d;->b:J

    add-long/2addr v5, v2

    aput-wide v5, p1, v1

    move v3, v1

    goto :goto_6

    :cond_8
    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/g4$c$a;Landroidx/media3/common/g4$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/g4$c;-><init>(Landroidx/media3/common/g4$c$a;)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/common/g4$h;ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$c;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/media3/common/g4$c;->e(Landroidx/media3/common/g4$h;ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/common/g4$c;I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/g4$c;->h(I)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/common/g4$c;ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/common/g4$c;->i(ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;

    .line 4
    return-object p2
.end method

.method static synthetic d(Landroidx/media3/common/g4$c;IILandroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/common/g4$c;->g(IILandroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 4
    return-object p3
.end method

.method private static e(Landroidx/media3/common/g4$h;ILandroidx/media3/common/o4$b;Landroidx/media3/common/o4$d;)Landroidx/media3/common/g4$c;
    .locals 6

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/g4;->g4(Landroidx/media3/common/g4$h;)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, p1, :cond_0

    .line 8
    move v0, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v2, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 13
    invoke-virtual {v2, p1, p3}, Landroidx/media3/common/o4;->w(ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;

    .line 16
    invoke-static {}, Lcom/google/common/collect/k6;->s()Lcom/google/common/collect/k6$a;

    .line 19
    move-result-object p1

    .line 20
    iget v2, p3, Landroidx/media3/common/o4$d;->n:I

    .line 22
    :goto_1
    iget v3, p3, Landroidx/media3/common/o4$d;->o:I

    .line 24
    if-gt v2, v3, :cond_1

    .line 26
    iget-object v3, p0, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    .line 28
    invoke-virtual {v3, v2, p2, v1}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 31
    new-instance v3, Landroidx/media3/common/g4$d$a;

    .line 33
    iget-object v4, p2, Landroidx/media3/common/o4$b;->b:Ljava/lang/Object;

    .line 35
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-direct {v3, v4}, Landroidx/media3/common/g4$d$a;-><init>(Ljava/lang/Object;)V

    .line 41
    iget-object v4, p2, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 43
    invoke-virtual {v3, v4}, Landroidx/media3/common/g4$d$a;->f(Landroidx/media3/common/b;)Landroidx/media3/common/g4$d$a;

    .line 46
    iget-wide v4, p2, Landroidx/media3/common/o4$b;->d:J

    .line 48
    invoke-virtual {v3, v4, v5}, Landroidx/media3/common/g4$d$a;->g(J)Landroidx/media3/common/g4$d$a;

    .line 51
    iget-boolean v4, p2, Landroidx/media3/common/o4$b;->f:Z

    .line 53
    invoke-virtual {v3, v4}, Landroidx/media3/common/g4$d$a;->h(Z)Landroidx/media3/common/g4$d$a;

    .line 56
    invoke-virtual {v3}, Landroidx/media3/common/g4$d$a;->e()Landroidx/media3/common/g4$d;

    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {p1, v3}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 63
    add-int/lit8 v2, v2, 0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    new-instance p2, Landroidx/media3/common/g4$c$a;

    .line 68
    iget-object v1, p3, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 70
    invoke-direct {p2, v1}, Landroidx/media3/common/g4$c$a;-><init>(Ljava/lang/Object;)V

    .line 73
    iget-wide v1, p3, Landroidx/media3/common/o4$d;->l:J

    .line 75
    invoke-virtual {p2, v1, v2}, Landroidx/media3/common/g4$c$a;->r(J)Landroidx/media3/common/g4$c$a;

    .line 78
    iget-wide v1, p3, Landroidx/media3/common/o4$d;->m:J

    .line 80
    invoke-virtual {p2, v1, v2}, Landroidx/media3/common/g4$c$a;->s(J)Landroidx/media3/common/g4$c$a;

    .line 83
    iget-wide v1, p3, Landroidx/media3/common/o4$d;->g:J

    .line 85
    invoke-virtual {p2, v1, v2}, Landroidx/media3/common/g4$c$a;->t(J)Landroidx/media3/common/g4$c$a;

    .line 88
    iget-boolean v1, p3, Landroidx/media3/common/o4$d;->i:Z

    .line 90
    invoke-virtual {p2, v1}, Landroidx/media3/common/g4$c$a;->u(Z)Landroidx/media3/common/g4$c$a;

    .line 93
    iget-boolean v1, p3, Landroidx/media3/common/o4$d;->k:Z

    .line 95
    invoke-virtual {p2, v1}, Landroidx/media3/common/g4$c$a;->v(Z)Landroidx/media3/common/g4$c$a;

    .line 98
    iget-boolean v1, p3, Landroidx/media3/common/o4$d;->h:Z

    .line 100
    invoke-virtual {p2, v1}, Landroidx/media3/common/g4$c$a;->w(Z)Landroidx/media3/common/g4$c$a;

    .line 103
    iget-object v1, p3, Landroidx/media3/common/o4$d;->j:Landroidx/media3/common/z0$g;

    .line 105
    invoke-virtual {p2, v1}, Landroidx/media3/common/g4$c$a;->x(Landroidx/media3/common/z0$g;)Landroidx/media3/common/g4$c$a;

    .line 108
    iget-object v1, p3, Landroidx/media3/common/o4$d;->d:Ljava/lang/Object;

    .line 110
    invoke-virtual {p2, v1}, Landroidx/media3/common/g4$c$a;->y(Ljava/lang/Object;)Landroidx/media3/common/g4$c$a;

    .line 113
    iget-object v1, p3, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 115
    invoke-virtual {p2, v1}, Landroidx/media3/common/g4$c$a;->z(Landroidx/media3/common/z0;)Landroidx/media3/common/g4$c$a;

    .line 118
    if-eqz v0, :cond_2

    .line 120
    iget-object v1, p0, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    .line 122
    goto :goto_2

    .line 123
    :cond_2
    const/4 v1, 0x0

    .line 124
    :goto_2
    invoke-virtual {p2, v1}, Landroidx/media3/common/g4$c$a;->A(Landroidx/media3/common/f1;)Landroidx/media3/common/g4$c$a;

    .line 127
    invoke-virtual {p1}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p2, p1}, Landroidx/media3/common/g4$c$a;->B(Ljava/util/List;)Landroidx/media3/common/g4$c$a;

    .line 134
    iget-wide v1, p3, Landroidx/media3/common/o4$d;->p:J

    .line 136
    invoke-virtual {p2, v1, v2}, Landroidx/media3/common/g4$c$a;->C(J)Landroidx/media3/common/g4$c$a;

    .line 139
    iget-wide v1, p3, Landroidx/media3/common/o4$d;->e:J

    .line 141
    invoke-virtual {p2, v1, v2}, Landroidx/media3/common/g4$c$a;->D(J)Landroidx/media3/common/g4$c$a;

    .line 144
    if-eqz v0, :cond_3

    .line 146
    iget-object p0, p0, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    .line 148
    goto :goto_3

    .line 149
    :cond_3
    sget-object p0, Landroidx/media3/common/x4;->b:Landroidx/media3/common/x4;

    .line 151
    :goto_3
    invoke-virtual {p2, p0}, Landroidx/media3/common/g4$c$a;->E(Landroidx/media3/common/x4;)Landroidx/media3/common/g4$c$a;

    .line 154
    iget-wide p0, p3, Landroidx/media3/common/o4$d;->f:J

    .line 156
    invoke-virtual {p2, p0, p1}, Landroidx/media3/common/g4$c$a;->G(J)Landroidx/media3/common/g4$c$a;

    .line 159
    invoke-virtual {p2}, Landroidx/media3/common/g4$c$a;->q()Landroidx/media3/common/g4$c;

    .line 162
    move-result-object p0

    .line 163
    return-object p0
.end method

.method private g(IILandroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    iget-object v2, v0, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    .line 7
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    iget-object v4, v0, Landroidx/media3/common/g4$c;->a:Ljava/lang/Object;

    .line 15
    iget-wide v1, v0, Landroidx/media3/common/g4$c;->n:J

    .line 17
    iget-wide v5, v0, Landroidx/media3/common/g4$c;->m:J

    .line 19
    add-long v7, v1, v5

    .line 21
    neg-long v9, v1

    .line 22
    sget-object v11, Landroidx/media3/common/b;->l:Landroidx/media3/common/b;

    .line 24
    iget-boolean v12, v0, Landroidx/media3/common/g4$c;->o:Z

    .line 26
    move-object v5, v4

    .line 27
    move/from16 v6, p1

    .line 29
    move-object/from16 v3, p3

    .line 31
    invoke-virtual/range {v3 .. v12}, Landroidx/media3/common/o4$b;->x(Ljava/lang/Object;Ljava/lang/Object;IJJLandroidx/media3/common/b;Z)Landroidx/media3/common/o4$b;

    .line 34
    return-object p3

    .line 35
    :cond_0
    iget-object v2, v0, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    .line 37
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Landroidx/media3/common/g4$d;

    .line 43
    iget-object v14, v2, Landroidx/media3/common/g4$d;->a:Ljava/lang/Object;

    .line 45
    iget-object v3, v0, Landroidx/media3/common/g4$c;->a:Ljava/lang/Object;

    .line 47
    invoke-static {v3, v14}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 50
    move-result-object v15

    .line 51
    iget-wide v3, v2, Landroidx/media3/common/g4$d;->b:J

    .line 53
    iget-object v5, v0, Landroidx/media3/common/g4$c;->q:[J

    .line 55
    aget-wide v19, v5, v1

    .line 57
    iget-object v1, v2, Landroidx/media3/common/g4$d;->c:Landroidx/media3/common/b;

    .line 59
    iget-boolean v2, v2, Landroidx/media3/common/g4$d;->d:Z

    .line 61
    move/from16 v16, p1

    .line 63
    move-object/from16 v13, p3

    .line 65
    move-object/from16 v21, v1

    .line 67
    move/from16 v22, v2

    .line 69
    move-wide/from16 v17, v3

    .line 71
    invoke-virtual/range {v13 .. v22}, Landroidx/media3/common/o4$b;->x(Ljava/lang/Object;Ljava/lang/Object;IJJLandroidx/media3/common/b;Z)Landroidx/media3/common/o4$b;

    .line 74
    return-object p3
.end method

.method private h(I)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/media3/common/g4$c;->a:Ljava/lang/Object;

    .line 11
    return-object p1

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Landroidx/media3/common/g4$d;

    .line 20
    iget-object p1, p1, Landroidx/media3/common/g4$d;->a:Ljava/lang/Object;

    .line 22
    iget-object v0, p0, Landroidx/media3/common/g4$c;->a:Ljava/lang/Object;

    .line 24
    invoke-static {v0, p1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method private i(ILandroidx/media3/common/o4$d;)Landroidx/media3/common/o4$d;
    .locals 22

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    .line 5
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    move v1, v2

    .line 13
    move v3, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, v0, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    .line 17
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 20
    move-result v1

    .line 21
    move v3, v2

    .line 22
    :goto_0
    iget-object v2, v0, Landroidx/media3/common/g4$c;->a:Ljava/lang/Object;

    .line 24
    move v4, v3

    .line 25
    iget-object v3, v0, Landroidx/media3/common/g4$c;->c:Landroidx/media3/common/z0;

    .line 27
    move v5, v4

    .line 28
    iget-object v4, v0, Landroidx/media3/common/g4$c;->e:Ljava/lang/Object;

    .line 30
    move v7, v5

    .line 31
    iget-wide v5, v0, Landroidx/media3/common/g4$c;->g:J

    .line 33
    move v9, v7

    .line 34
    iget-wide v7, v0, Landroidx/media3/common/g4$c;->h:J

    .line 36
    move v11, v9

    .line 37
    iget-wide v9, v0, Landroidx/media3/common/g4$c;->i:J

    .line 39
    move v12, v11

    .line 40
    iget-boolean v11, v0, Landroidx/media3/common/g4$c;->j:Z

    .line 42
    move v13, v12

    .line 43
    iget-boolean v12, v0, Landroidx/media3/common/g4$c;->k:Z

    .line 45
    move v14, v13

    .line 46
    iget-object v13, v0, Landroidx/media3/common/g4$c;->f:Landroidx/media3/common/z0$g;

    .line 48
    move/from16 v16, v14

    .line 50
    iget-wide v14, v0, Landroidx/media3/common/g4$c;->l:J

    .line 52
    move/from16 v17, v1

    .line 54
    move-object/from16 v18, v2

    .line 56
    iget-wide v1, v0, Landroidx/media3/common/g4$c;->m:J

    .line 58
    add-int v17, p1, v17

    .line 60
    add-int/lit8 v19, v17, -0x1

    .line 62
    move-wide/from16 v16, v1

    .line 64
    iget-wide v1, v0, Landroidx/media3/common/g4$c;->n:J

    .line 66
    move-wide/from16 v20, v1

    .line 68
    move-object/from16 v2, v18

    .line 70
    move/from16 v18, p1

    .line 72
    move-object/from16 v1, p2

    .line 74
    invoke-virtual/range {v1 .. v21}, Landroidx/media3/common/o4$d;->k(Ljava/lang/Object;Landroidx/media3/common/z0;Ljava/lang/Object;JJJZZLandroidx/media3/common/z0$g;JJIIJ)Landroidx/media3/common/o4$d;

    .line 77
    iget-boolean v2, v0, Landroidx/media3/common/g4$c;->o:Z

    .line 79
    iput-boolean v2, v1, Landroidx/media3/common/o4$d;->k:Z

    .line 81
    return-object v1
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/media3/common/g4$c;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/media3/common/g4$c;

    .line 13
    iget-object v1, p0, Landroidx/media3/common/g4$c;->a:Ljava/lang/Object;

    .line 15
    iget-object v3, p1, Landroidx/media3/common/g4$c;->a:Ljava/lang/Object;

    .line 17
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    iget-object v1, p0, Landroidx/media3/common/g4$c;->b:Landroidx/media3/common/x4;

    .line 25
    iget-object v3, p1, Landroidx/media3/common/g4$c;->b:Landroidx/media3/common/x4;

    .line 27
    invoke-virtual {v1, v3}, Landroidx/media3/common/x4;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    iget-object v1, p0, Landroidx/media3/common/g4$c;->c:Landroidx/media3/common/z0;

    .line 35
    iget-object v3, p1, Landroidx/media3/common/g4$c;->c:Landroidx/media3/common/z0;

    .line 37
    invoke-virtual {v1, v3}, Landroidx/media3/common/z0;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 43
    iget-object v1, p0, Landroidx/media3/common/g4$c;->d:Landroidx/media3/common/f1;

    .line 45
    iget-object v3, p1, Landroidx/media3/common/g4$c;->d:Landroidx/media3/common/f1;

    .line 47
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 53
    iget-object v1, p0, Landroidx/media3/common/g4$c;->e:Ljava/lang/Object;

    .line 55
    iget-object v3, p1, Landroidx/media3/common/g4$c;->e:Ljava/lang/Object;

    .line 57
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_2

    .line 63
    iget-object v1, p0, Landroidx/media3/common/g4$c;->f:Landroidx/media3/common/z0$g;

    .line 65
    iget-object v3, p1, Landroidx/media3/common/g4$c;->f:Landroidx/media3/common/z0$g;

    .line 67
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_2

    .line 73
    iget-wide v3, p0, Landroidx/media3/common/g4$c;->g:J

    .line 75
    iget-wide v5, p1, Landroidx/media3/common/g4$c;->g:J

    .line 77
    cmp-long v1, v3, v5

    .line 79
    if-nez v1, :cond_2

    .line 81
    iget-wide v3, p0, Landroidx/media3/common/g4$c;->h:J

    .line 83
    iget-wide v5, p1, Landroidx/media3/common/g4$c;->h:J

    .line 85
    cmp-long v1, v3, v5

    .line 87
    if-nez v1, :cond_2

    .line 89
    iget-wide v3, p0, Landroidx/media3/common/g4$c;->i:J

    .line 91
    iget-wide v5, p1, Landroidx/media3/common/g4$c;->i:J

    .line 93
    cmp-long v1, v3, v5

    .line 95
    if-nez v1, :cond_2

    .line 97
    iget-boolean v1, p0, Landroidx/media3/common/g4$c;->j:Z

    .line 99
    iget-boolean v3, p1, Landroidx/media3/common/g4$c;->j:Z

    .line 101
    if-ne v1, v3, :cond_2

    .line 103
    iget-boolean v1, p0, Landroidx/media3/common/g4$c;->k:Z

    .line 105
    iget-boolean v3, p1, Landroidx/media3/common/g4$c;->k:Z

    .line 107
    if-ne v1, v3, :cond_2

    .line 109
    iget-wide v3, p0, Landroidx/media3/common/g4$c;->l:J

    .line 111
    iget-wide v5, p1, Landroidx/media3/common/g4$c;->l:J

    .line 113
    cmp-long v1, v3, v5

    .line 115
    if-nez v1, :cond_2

    .line 117
    iget-wide v3, p0, Landroidx/media3/common/g4$c;->m:J

    .line 119
    iget-wide v5, p1, Landroidx/media3/common/g4$c;->m:J

    .line 121
    cmp-long v1, v3, v5

    .line 123
    if-nez v1, :cond_2

    .line 125
    iget-wide v3, p0, Landroidx/media3/common/g4$c;->n:J

    .line 127
    iget-wide v5, p1, Landroidx/media3/common/g4$c;->n:J

    .line 129
    cmp-long v1, v3, v5

    .line 131
    if-nez v1, :cond_2

    .line 133
    iget-boolean v1, p0, Landroidx/media3/common/g4$c;->o:Z

    .line 135
    iget-boolean v3, p1, Landroidx/media3/common/g4$c;->o:Z

    .line 137
    if-ne v1, v3, :cond_2

    .line 139
    iget-object v1, p0, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    .line 141
    iget-object p1, p1, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    .line 143
    invoke-virtual {v1, p1}, Lcom/google/common/collect/k6;->equals(Ljava/lang/Object;)Z

    .line 146
    move-result p1

    .line 147
    if-eqz p1, :cond_2

    .line 149
    return v0

    .line 150
    :cond_2
    return v2
.end method

.method public f()Landroidx/media3/common/g4$c$a;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/g4$c$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/common/g4$c$a;-><init>(Landroidx/media3/common/g4$c;Landroidx/media3/common/g4$a;)V

    .line 7
    return-object v0
.end method

.method public hashCode()I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/g4$c;->a:Ljava/lang/Object;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    add-int/lit16 v0, v0, 0xd9

    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 11
    iget-object v1, p0, Landroidx/media3/common/g4$c;->b:Landroidx/media3/common/x4;

    .line 13
    invoke-virtual {v1}, Landroidx/media3/common/x4;->hashCode()I

    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    mul-int/lit8 v1, v1, 0x1f

    .line 20
    iget-object v0, p0, Landroidx/media3/common/g4$c;->c:Landroidx/media3/common/z0;

    .line 22
    invoke-virtual {v0}, Landroidx/media3/common/z0;->hashCode()I

    .line 25
    move-result v0

    .line 26
    add-int/2addr v0, v1

    .line 27
    mul-int/lit8 v0, v0, 0x1f

    .line 29
    iget-object v1, p0, Landroidx/media3/common/g4$c;->d:Landroidx/media3/common/f1;

    .line 31
    const/4 v2, 0x0

    .line 32
    if-nez v1, :cond_0

    .line 34
    move v1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v1}, Landroidx/media3/common/f1;->hashCode()I

    .line 39
    move-result v1

    .line 40
    :goto_0
    add-int/2addr v0, v1

    .line 41
    mul-int/lit8 v0, v0, 0x1f

    .line 43
    iget-object v1, p0, Landroidx/media3/common/g4$c;->e:Ljava/lang/Object;

    .line 45
    if-nez v1, :cond_1

    .line 47
    move v1, v2

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 52
    move-result v1

    .line 53
    :goto_1
    add-int/2addr v0, v1

    .line 54
    mul-int/lit8 v0, v0, 0x1f

    .line 56
    iget-object v1, p0, Landroidx/media3/common/g4$c;->f:Landroidx/media3/common/z0$g;

    .line 58
    if-nez v1, :cond_2

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    invoke-virtual {v1}, Landroidx/media3/common/z0$g;->hashCode()I

    .line 64
    move-result v2

    .line 65
    :goto_2
    add-int/2addr v0, v2

    .line 66
    mul-int/lit8 v0, v0, 0x1f

    .line 68
    iget-wide v1, p0, Landroidx/media3/common/g4$c;->g:J

    .line 70
    const/16 v3, 0x20

    .line 72
    ushr-long v4, v1, v3

    .line 74
    xor-long/2addr v1, v4

    .line 75
    long-to-int v1, v1

    .line 76
    add-int/2addr v0, v1

    .line 77
    mul-int/lit8 v0, v0, 0x1f

    .line 79
    iget-wide v1, p0, Landroidx/media3/common/g4$c;->h:J

    .line 81
    ushr-long v4, v1, v3

    .line 83
    xor-long/2addr v1, v4

    .line 84
    long-to-int v1, v1

    .line 85
    add-int/2addr v0, v1

    .line 86
    mul-int/lit8 v0, v0, 0x1f

    .line 88
    iget-wide v1, p0, Landroidx/media3/common/g4$c;->i:J

    .line 90
    ushr-long v4, v1, v3

    .line 92
    xor-long/2addr v1, v4

    .line 93
    long-to-int v1, v1

    .line 94
    add-int/2addr v0, v1

    .line 95
    mul-int/lit8 v0, v0, 0x1f

    .line 97
    iget-boolean v1, p0, Landroidx/media3/common/g4$c;->j:Z

    .line 99
    add-int/2addr v0, v1

    .line 100
    mul-int/lit8 v0, v0, 0x1f

    .line 102
    iget-boolean v1, p0, Landroidx/media3/common/g4$c;->k:Z

    .line 104
    add-int/2addr v0, v1

    .line 105
    mul-int/lit8 v0, v0, 0x1f

    .line 107
    iget-wide v1, p0, Landroidx/media3/common/g4$c;->l:J

    .line 109
    ushr-long v4, v1, v3

    .line 111
    xor-long/2addr v1, v4

    .line 112
    long-to-int v1, v1

    .line 113
    add-int/2addr v0, v1

    .line 114
    mul-int/lit8 v0, v0, 0x1f

    .line 116
    iget-wide v1, p0, Landroidx/media3/common/g4$c;->m:J

    .line 118
    ushr-long v4, v1, v3

    .line 120
    xor-long/2addr v1, v4

    .line 121
    long-to-int v1, v1

    .line 122
    add-int/2addr v0, v1

    .line 123
    mul-int/lit8 v0, v0, 0x1f

    .line 125
    iget-wide v1, p0, Landroidx/media3/common/g4$c;->n:J

    .line 127
    ushr-long v3, v1, v3

    .line 129
    xor-long/2addr v1, v3

    .line 130
    long-to-int v1, v1

    .line 131
    add-int/2addr v0, v1

    .line 132
    mul-int/lit8 v0, v0, 0x1f

    .line 134
    iget-boolean v1, p0, Landroidx/media3/common/g4$c;->o:Z

    .line 136
    add-int/2addr v0, v1

    .line 137
    mul-int/lit8 v0, v0, 0x1f

    .line 139
    iget-object v1, p0, Landroidx/media3/common/g4$c;->p:Lcom/google/common/collect/k6;

    .line 141
    invoke-virtual {v1}, Lcom/google/common/collect/k6;->hashCode()I

    .line 144
    move-result v1

    .line 145
    add-int/2addr v1, v0

    .line 146
    return v1
.end method
