.class final Landroidx/media3/exoplayer/dash/e;
.super Ljava/lang/Object;
.source "DashMediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0;
.implements Landroidx/media3/exoplayer/source/r1$a;
.implements Landroidx/media3/exoplayer/source/chunk/i$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/dash/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/media3/exoplayer/source/r0;",
        "Landroidx/media3/exoplayer/source/r1$a<",
        "Landroidx/media3/exoplayer/source/chunk/i<",
        "Landroidx/media3/exoplayer/dash/c;",
        ">;>;",
        "Landroidx/media3/exoplayer/source/chunk/i$b<",
        "Landroidx/media3/exoplayer/dash/c;",
        ">;"
    }
.end annotation


# static fields
.field private static final E:Ljava/util/regex/Pattern;

.field private static final F:Ljava/util/regex/Pattern;


# instance fields
.field private A:Z

.field private B:J

.field private C:J

.field private D:Z

.field final a:I

.field private final b:Landroidx/media3/exoplayer/dash/c$a;

.field private final c:Landroidx/media3/datasource/m1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final d:Landroidx/media3/exoplayer/upstream/f;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final e:Landroidx/media3/exoplayer/drm/r;

.field private final f:Landroidx/media3/exoplayer/upstream/m;

.field private final g:Landroidx/media3/exoplayer/dash/b;

.field private final h:J

.field private final i:Landroidx/media3/exoplayer/upstream/o;

.field private final j:Landroidx/media3/exoplayer/upstream/b;

.field private final k:Landroidx/media3/exoplayer/source/f2;

.field private final l:[Landroidx/media3/exoplayer/dash/e$a;

.field private final m:Landroidx/media3/exoplayer/source/h;

.field private final n:Landroidx/media3/exoplayer/dash/m;

.field private final o:Ljava/util/IdentityHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/IdentityHashMap<",
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "Landroidx/media3/exoplayer/dash/c;",
            ">;",
            "Landroidx/media3/exoplayer/dash/m$c;",
            ">;"
        }
    .end annotation
.end field

.field private final p:Landroidx/media3/exoplayer/source/a1$a;

.field private final q:Landroidx/media3/exoplayer/drm/q$a;

.field private final r:Landroidx/media3/exoplayer/analytics/j4;

.field private final s:Lcom/google/common/base/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;"
        }
    .end annotation
.end field

.field private t:Landroidx/media3/exoplayer/source/r0$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private u:[Landroidx/media3/exoplayer/source/chunk/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "Landroidx/media3/exoplayer/dash/c;",
            ">;"
        }
    .end annotation
.end field

.field private v:[Landroidx/media3/exoplayer/dash/l;

.field private w:Landroidx/media3/exoplayer/source/r1;

.field private x:Landroidx/media3/exoplayer/dash/manifest/c;

.field private y:I

.field private z:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "CC([1-4])=(.+)"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/exoplayer/dash/e;->E:Ljava/util/regex/Pattern;

    .line 9
    const-string v0, "([1-4])=lang:(\\w+)(,.+)?"

    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/media3/exoplayer/dash/e;->F:Ljava/util/regex/Pattern;

    .line 17
    return-void
.end method

.method public constructor <init>(ILandroidx/media3/exoplayer/dash/manifest/c;Landroidx/media3/exoplayer/dash/b;ILandroidx/media3/exoplayer/dash/c$a;Landroidx/media3/datasource/m1;Landroidx/media3/exoplayer/upstream/f;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;Landroidx/media3/exoplayer/upstream/m;Landroidx/media3/exoplayer/source/a1$a;JLandroidx/media3/exoplayer/upstream/o;Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/source/h;Landroidx/media3/exoplayer/dash/m$b;Landroidx/media3/exoplayer/analytics/j4;Lcom/google/common/base/s0;)V
    .locals 1
    .param p6    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/exoplayer/upstream/f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p19    # Lcom/google/common/base/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/exoplayer/dash/manifest/c;",
            "Landroidx/media3/exoplayer/dash/b;",
            "I",
            "Landroidx/media3/exoplayer/dash/c$a;",
            "Landroidx/media3/datasource/m1;",
            "Landroidx/media3/exoplayer/upstream/f;",
            "Landroidx/media3/exoplayer/drm/r;",
            "Landroidx/media3/exoplayer/drm/q$a;",
            "Landroidx/media3/exoplayer/upstream/m;",
            "Landroidx/media3/exoplayer/source/a1$a;",
            "J",
            "Landroidx/media3/exoplayer/upstream/o;",
            "Landroidx/media3/exoplayer/upstream/b;",
            "Landroidx/media3/exoplayer/source/h;",
            "Landroidx/media3/exoplayer/dash/m$b;",
            "Landroidx/media3/exoplayer/analytics/j4;",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p15

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Landroidx/media3/exoplayer/dash/e;->a:I

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/dash/e;->x:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 4
    iput-object p3, p0, Landroidx/media3/exoplayer/dash/e;->g:Landroidx/media3/exoplayer/dash/b;

    .line 5
    iput p4, p0, Landroidx/media3/exoplayer/dash/e;->y:I

    .line 6
    iput-object p5, p0, Landroidx/media3/exoplayer/dash/e;->b:Landroidx/media3/exoplayer/dash/c$a;

    .line 7
    iput-object p6, p0, Landroidx/media3/exoplayer/dash/e;->c:Landroidx/media3/datasource/m1;

    .line 8
    iput-object p7, p0, Landroidx/media3/exoplayer/dash/e;->d:Landroidx/media3/exoplayer/upstream/f;

    .line 9
    iput-object p8, p0, Landroidx/media3/exoplayer/dash/e;->e:Landroidx/media3/exoplayer/drm/r;

    .line 10
    iput-object p9, p0, Landroidx/media3/exoplayer/dash/e;->q:Landroidx/media3/exoplayer/drm/q$a;

    .line 11
    iput-object p10, p0, Landroidx/media3/exoplayer/dash/e;->f:Landroidx/media3/exoplayer/upstream/m;

    .line 12
    iput-object p11, p0, Landroidx/media3/exoplayer/dash/e;->p:Landroidx/media3/exoplayer/source/a1$a;

    .line 13
    iput-wide p12, p0, Landroidx/media3/exoplayer/dash/e;->h:J

    .line 14
    iput-object p14, p0, Landroidx/media3/exoplayer/dash/e;->i:Landroidx/media3/exoplayer/upstream/o;

    .line 15
    iput-object v0, p0, Landroidx/media3/exoplayer/dash/e;->j:Landroidx/media3/exoplayer/upstream/b;

    move-object/from16 p1, p16

    .line 16
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/e;->m:Landroidx/media3/exoplayer/source/h;

    move-object/from16 p3, p18

    .line 17
    iput-object p3, p0, Landroidx/media3/exoplayer/dash/e;->r:Landroidx/media3/exoplayer/analytics/j4;

    move-object/from16 p3, p19

    .line 18
    iput-object p3, p0, Landroidx/media3/exoplayer/dash/e;->s:Lcom/google/common/base/s0;

    const/4 p3, 0x1

    .line 19
    iput-boolean p3, p0, Landroidx/media3/exoplayer/dash/e;->A:Z

    .line 20
    new-instance p3, Landroidx/media3/exoplayer/dash/m;

    move-object/from16 p6, p17

    invoke-direct {p3, p2, p6, v0}, Landroidx/media3/exoplayer/dash/m;-><init>(Landroidx/media3/exoplayer/dash/manifest/c;Landroidx/media3/exoplayer/dash/m$b;Landroidx/media3/exoplayer/upstream/b;)V

    iput-object p3, p0, Landroidx/media3/exoplayer/dash/e;->n:Landroidx/media3/exoplayer/dash/m;

    const/4 p3, 0x0

    .line 21
    new-array p6, p3, [Landroidx/media3/exoplayer/source/chunk/i;

    .line 22
    iput-object p6, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 23
    new-array p3, p3, [Landroidx/media3/exoplayer/dash/l;

    iput-object p3, p0, Landroidx/media3/exoplayer/dash/e;->v:[Landroidx/media3/exoplayer/dash/l;

    .line 24
    new-instance p3, Ljava/util/IdentityHashMap;

    invoke-direct {p3}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object p3, p0, Landroidx/media3/exoplayer/dash/e;->o:Ljava/util/IdentityHashMap;

    .line 25
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/h;->a()Landroidx/media3/exoplayer/source/r1;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/dash/e;->w:Landroidx/media3/exoplayer/source/r1;

    .line 26
    invoke-virtual {p2, p4}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    move-result-object p1

    .line 27
    iget-object p2, p1, Landroidx/media3/exoplayer/dash/manifest/g;->d:Ljava/util/List;

    iput-object p2, p0, Landroidx/media3/exoplayer/dash/e;->z:Ljava/util/List;

    .line 28
    iget-object p1, p1, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 29
    invoke-static {p8, p5, p1, p2}, Landroidx/media3/exoplayer/dash/e;->w(Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/dash/c$a;Ljava/util/List;Ljava/util/List;)Landroid/util/Pair;

    move-result-object p1

    .line 30
    iget-object p2, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast p2, Landroidx/media3/exoplayer/source/f2;

    iput-object p2, p0, Landroidx/media3/exoplayer/dash/e;->k:Landroidx/media3/exoplayer/source/f2;

    .line 31
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, [Landroidx/media3/exoplayer/dash/e$a;

    iput-object p1, p0, Landroidx/media3/exoplayer/dash/e;->l:[Landroidx/media3/exoplayer/dash/e$a;

    const-wide/high16 p1, -0x8000000000000000L

    .line 32
    iput-wide p1, p0, Landroidx/media3/exoplayer/dash/e;->C:J

    return-void
.end method

.method private static A(Ljava/util/List;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Landroidx/media3/exoplayer/dash/manifest/e;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 8
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 14
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 16
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 22
    return-object v1

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method private static B(Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)",
            "Landroidx/media3/exoplayer/dash/manifest/e;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "http://dashif.org/guidelines/trickmode"

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/exoplayer/dash/e;->A(Ljava/util/List;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static C(Ljava/util/List;[I)[Landroidx/media3/common/m0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/a;",
            ">;[I)[",
            "Landroidx/media3/common/m0;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, v0, :cond_3

    .line 6
    aget v3, p1, v2

    .line 8
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v4

    .line 12
    check-cast v4, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 14
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 20
    iget-object v3, v3, Landroidx/media3/exoplayer/dash/manifest/a;->d:Ljava/util/List;

    .line 22
    move v5, v1

    .line 23
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 26
    move-result v6

    .line 27
    if-ge v5, v6, :cond_2

    .line 29
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v6

    .line 33
    check-cast v6, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 35
    iget-object v7, v6, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 37
    const-string v8, "urn:scte:dash:cc:cea-608:2015"

    .line 39
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    move-result v7

    .line 43
    if-eqz v7, :cond_0

    .line 45
    new-instance p0, Landroidx/media3/common/m0$b;

    .line 47
    invoke-direct {p0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 50
    const-string p1, "application/cea-608"

    .line 52
    invoke-virtual {p0, p1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 55
    new-instance p1, Ljava/lang/StringBuilder;

    .line 57
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    iget-wide v0, v4, Landroidx/media3/exoplayer/dash/manifest/a;->a:J

    .line 62
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 65
    const-string v0, ":cea608"

    .line 67
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p0, p1}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 77
    invoke-virtual {p0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 80
    move-result-object p0

    .line 81
    sget-object p1, Landroidx/media3/exoplayer/dash/e;->E:Ljava/util/regex/Pattern;

    .line 83
    invoke-static {v6, p1, p0}, Landroidx/media3/exoplayer/dash/e;->N(Landroidx/media3/exoplayer/dash/manifest/e;Ljava/util/regex/Pattern;Landroidx/media3/common/m0;)[Landroidx/media3/common/m0;

    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :cond_0
    const-string v7, "urn:scte:dash:cc:cea-708:2015"

    .line 90
    iget-object v8, v6, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 92
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    move-result v7

    .line 96
    if-eqz v7, :cond_1

    .line 98
    new-instance p0, Landroidx/media3/common/m0$b;

    .line 100
    invoke-direct {p0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 103
    const-string p1, "application/cea-708"

    .line 105
    invoke-virtual {p0, p1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 108
    new-instance p1, Ljava/lang/StringBuilder;

    .line 110
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    iget-wide v0, v4, Landroidx/media3/exoplayer/dash/manifest/a;->a:J

    .line 115
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 118
    const-string v0, ":cea708"

    .line 120
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p0, p1}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 130
    invoke-virtual {p0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 133
    move-result-object p0

    .line 134
    sget-object p1, Landroidx/media3/exoplayer/dash/e;->F:Ljava/util/regex/Pattern;

    .line 136
    invoke-static {v6, p1, p0}, Landroidx/media3/exoplayer/dash/e;->N(Landroidx/media3/exoplayer/dash/manifest/e;Ljava/util/regex/Pattern;Landroidx/media3/common/m0;)[Landroidx/media3/common/m0;

    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 143
    goto :goto_1

    .line 144
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 146
    goto/16 :goto_0

    .line 148
    :cond_3
    new-array p0, v1, [Landroidx/media3/common/m0;

    .line 150
    return-object p0
.end method

.method private static D(JLandroidx/media3/exoplayer/dash/manifest/c;I[I)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2, p3}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 7
    const/4 v1, 0x0

    .line 8
    aget p4, p4, v1

    .line 10
    invoke-interface {v0, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object p4

    .line 14
    check-cast p4, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 16
    iget-object p4, p4, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 18
    invoke-interface {p4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object p4

    .line 22
    check-cast p4, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 24
    invoke-virtual {p4}, Landroidx/media3/exoplayer/dash/manifest/j;->l()Landroidx/media3/exoplayer/dash/h;

    .line 27
    move-result-object p4

    .line 28
    if-nez p4, :cond_0

    .line 30
    const-wide p0, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    return-wide p0

    .line 36
    :cond_0
    invoke-virtual {p2, p3}, Landroidx/media3/exoplayer/dash/manifest/c;->g(I)J

    .line 39
    move-result-wide p2

    .line 40
    invoke-interface {p4, p0, p1, p2, p3}, Landroidx/media3/exoplayer/dash/h;->e(JJ)J

    .line 43
    move-result-wide p0

    .line 44
    invoke-interface {p4, p0, p1}, Landroidx/media3/exoplayer/dash/h;->a(J)J

    .line 47
    move-result-wide p0

    .line 48
    return-wide p0
.end method

.method private static E(Ljava/util/List;)[[I
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/a;",
            ">;)[[I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/google/common/collect/a8;->a0(I)Ljava/util/HashMap;

    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    new-instance v3, Landroid/util/SparseArray;

    .line 16
    invoke-direct {v3, v0}, Landroid/util/SparseArray;-><init>(I)V

    .line 19
    const/4 v4, 0x0

    .line 20
    move v5, v4

    .line 21
    :goto_0
    if-ge v5, v0, :cond_0

    .line 23
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v6

    .line 27
    check-cast v6, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 29
    iget-wide v6, v6, Landroidx/media3/exoplayer/dash/manifest/a;->a:J

    .line 31
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 34
    move-result-object v6

    .line 35
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    move-result-object v7

    .line 39
    invoke-virtual {v1, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    new-instance v6, Ljava/util/ArrayList;

    .line 44
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 47
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    invoke-virtual {v3, v5, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 60
    add-int/lit8 v5, v5, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    move v5, v4

    .line 64
    :goto_1
    if-ge v5, v0, :cond_6

    .line 66
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    move-result-object v6

    .line 70
    check-cast v6, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 72
    iget-object v7, v6, Landroidx/media3/exoplayer/dash/manifest/a;->e:Ljava/util/List;

    .line 74
    const-string v8, "http://dashif.org/guidelines/trickmode"

    .line 76
    invoke-static {v7, v8}, Landroidx/media3/exoplayer/dash/e;->A(Ljava/util/List;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 79
    move-result-object v7

    .line 80
    if-nez v7, :cond_1

    .line 82
    iget-object v7, v6, Landroidx/media3/exoplayer/dash/manifest/a;->f:Ljava/util/List;

    .line 84
    invoke-static {v7, v8}, Landroidx/media3/exoplayer/dash/e;->A(Ljava/util/List;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 87
    move-result-object v7

    .line 88
    :cond_1
    if-eqz v7, :cond_2

    .line 90
    iget-object v7, v7, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 92
    invoke-static {v7}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 95
    move-result-wide v7

    .line 96
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 99
    move-result-object v7

    .line 100
    invoke-virtual {v1, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    move-result-object v7

    .line 104
    check-cast v7, Ljava/lang/Integer;

    .line 106
    if-eqz v7, :cond_2

    .line 108
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 111
    move-result v8

    .line 112
    invoke-interface {p0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 115
    move-result-object v8

    .line 116
    check-cast v8, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 118
    invoke-static {v6, v8}, Landroidx/media3/exoplayer/dash/e;->y(Landroidx/media3/exoplayer/dash/manifest/a;Landroidx/media3/exoplayer/dash/manifest/a;)Z

    .line 121
    move-result v8

    .line 122
    if-eqz v8, :cond_2

    .line 124
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 127
    move-result v7

    .line 128
    goto :goto_2

    .line 129
    :cond_2
    move v7, v5

    .line 130
    :goto_2
    if-ne v7, v5, :cond_4

    .line 132
    iget-object v8, v6, Landroidx/media3/exoplayer/dash/manifest/a;->f:Ljava/util/List;

    .line 134
    const-string v9, "urn:mpeg:dash:adaptation-set-switching:2016"

    .line 136
    invoke-static {v8, v9}, Landroidx/media3/exoplayer/dash/e;->A(Ljava/util/List;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 139
    move-result-object v8

    .line 140
    if-eqz v8, :cond_4

    .line 142
    iget-object v8, v8, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 144
    const-string v9, ","

    .line 146
    invoke-static {v8, v9}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 149
    move-result-object v8

    .line 150
    array-length v9, v8

    .line 151
    move v10, v4

    .line 152
    :goto_3
    if-ge v10, v9, :cond_4

    .line 154
    aget-object v11, v8, v10

    .line 156
    invoke-static {v11}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 159
    move-result-wide v11

    .line 160
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 163
    move-result-object v11

    .line 164
    invoke-virtual {v1, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    move-result-object v11

    .line 168
    check-cast v11, Ljava/lang/Integer;

    .line 170
    if-eqz v11, :cond_3

    .line 172
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 175
    move-result v12

    .line 176
    invoke-interface {p0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 179
    move-result-object v12

    .line 180
    check-cast v12, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 182
    invoke-static {v6, v12}, Landroidx/media3/exoplayer/dash/e;->y(Landroidx/media3/exoplayer/dash/manifest/a;Landroidx/media3/exoplayer/dash/manifest/a;)Z

    .line 185
    move-result v12

    .line 186
    if-eqz v12, :cond_3

    .line 188
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 191
    move-result v11

    .line 192
    invoke-static {v7, v11}, Ljava/lang/Math;->min(II)I

    .line 195
    move-result v7

    .line 196
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 198
    goto :goto_3

    .line 199
    :cond_4
    if-eq v7, v5, :cond_5

    .line 201
    invoke-virtual {v3, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 204
    move-result-object v6

    .line 205
    check-cast v6, Ljava/util/List;

    .line 207
    invoke-virtual {v3, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 210
    move-result-object v7

    .line 211
    check-cast v7, Ljava/util/List;

    .line 213
    invoke-interface {v7, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 216
    invoke-virtual {v3, v5, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 219
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 222
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 224
    goto/16 :goto_1

    .line 226
    :cond_6
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 229
    move-result p0

    .line 230
    new-array v0, p0, [[I

    .line 232
    :goto_4
    if-ge v4, p0, :cond_7

    .line 234
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 237
    move-result-object v1

    .line 238
    check-cast v1, Ljava/util/Collection;

    .line 240
    invoke-static {v1}, Lcom/google/common/primitives/l;->E(Ljava/util/Collection;)[I

    .line 243
    move-result-object v1

    .line 244
    aput-object v1, v0, v4

    .line 246
    invoke-static {v1}, Ljava/util/Arrays;->sort([I)V

    .line 249
    add-int/lit8 v4, v4, 0x1

    .line 251
    goto :goto_4

    .line 252
    :cond_7
    return-object v0
.end method

.method private F(I[I)I
    .locals 4

    .prologue
    .line 1
    aget p1, p2, p1

    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/e;->l:[Landroidx/media3/exoplayer/dash/e$a;

    .line 9
    aget-object p1, v1, p1

    .line 11
    iget p1, p1, Landroidx/media3/exoplayer/dash/e$a;->e:I

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    array-length v2, p2

    .line 15
    if-ge v1, v2, :cond_2

    .line 17
    aget v2, p2, v1

    .line 19
    if-ne v2, p1, :cond_1

    .line 21
    iget-object v3, p0, Landroidx/media3/exoplayer/dash/e;->l:[Landroidx/media3/exoplayer/dash/e$a;

    .line 23
    aget-object v2, v3, v2

    .line 25
    iget v2, v2, Landroidx/media3/exoplayer/dash/e$a;->c:I

    .line 27
    if-nez v2, :cond_1

    .line 29
    return v1

    .line 30
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return v0
.end method

.method private G([Landroidx/media3/exoplayer/trackselection/v;)[I
    .locals 4

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    new-array v0, v0, [I

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    array-length v2, p1

    .line 6
    if-ge v1, v2, :cond_1

    .line 8
    aget-object v2, p1, v1

    .line 10
    if-eqz v2, :cond_0

    .line 12
    iget-object v3, p0, Landroidx/media3/exoplayer/dash/e;->k:Landroidx/media3/exoplayer/source/f2;

    .line 14
    invoke-interface {v2}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v3, v2}, Landroidx/media3/exoplayer/source/f2;->e(Landroidx/media3/common/q4;)I

    .line 21
    move-result v2

    .line 22
    aput v2, v0, v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const/4 v2, -0x1

    .line 26
    aput v2, v0, v1

    .line 28
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-object v0
.end method

.method private static H(Ljava/util/List;[I)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/a;",
            ">;[I)Z"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, v0, :cond_2

    .line 6
    aget v3, p1, v2

    .line 8
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v3

    .line 12
    check-cast v3, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 14
    iget-object v3, v3, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 16
    move v4, v1

    .line 17
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 20
    move-result v5

    .line 21
    if-ge v4, v5, :cond_1

    .line 23
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v5

    .line 27
    check-cast v5, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 29
    iget-object v5, v5, Landroidx/media3/exoplayer/dash/manifest/j;->f:Ljava/util/List;

    .line 31
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 34
    move-result v5

    .line 35
    if-nez v5, :cond_0

    .line 37
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    return v1
.end method

.method private static I(ILjava/util/List;[[I[Z[[Landroidx/media3/common/m0;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/a;",
            ">;[[I[Z[[",
            "Landroidx/media3/common/m0;",
            ")I"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    if-ge v0, p0, :cond_2

    .line 5
    aget-object v2, p2, v0

    .line 7
    invoke-static {p1, v2}, Landroidx/media3/exoplayer/dash/e;->H(Ljava/util/List;[I)Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    const/4 v2, 0x1

    .line 14
    aput-boolean v2, p3, v0

    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 18
    :cond_0
    aget-object v2, p2, v0

    .line 20
    invoke-static {p1, v2}, Landroidx/media3/exoplayer/dash/e;->C(Ljava/util/List;[I)[Landroidx/media3/common/m0;

    .line 23
    move-result-object v2

    .line 24
    aput-object v2, p4, v0

    .line 26
    array-length v2, v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 31
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return v1
.end method

.method private J()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 8
    aget-object v4, v0, v3

    .line 10
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/chunk/i;->N()Z

    .line 13
    move-result v4

    .line 14
    if-eqz v4, :cond_0

    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return v2
.end method

.method private static K(Landroidx/media3/exoplayer/dash/c$a;[Landroidx/media3/common/m0;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_0

    .line 5
    aget-object v1, p1, v0

    .line 7
    invoke-interface {p0, v1}, Landroidx/media3/exoplayer/dash/c$a;->d(Landroidx/media3/common/m0;)Landroidx/media3/common/m0;

    .line 10
    move-result-object v1

    .line 11
    aput-object v1, p1, v0

    .line 13
    add-int/lit8 v0, v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.method private static L(I)[Landroidx/media3/exoplayer/source/chunk/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)[",
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "Landroidx/media3/exoplayer/dash/c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-array p0, p0, [Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    return-object p0
.end method

.method private static N(Landroidx/media3/exoplayer/dash/manifest/e;Ljava/util/regex/Pattern;Landroidx/media3/common/m0;)[Landroidx/media3/common/m0;
    .locals 7

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 3
    if-nez p0, :cond_0

    .line 5
    filled-new-array {p2}, [Landroidx/media3/common/m0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string v0, ";"

    .line 12
    invoke-static {p0, v0}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    array-length v0, p0

    .line 17
    new-array v0, v0, [Landroidx/media3/common/m0;

    .line 19
    const/4 v1, 0x0

    .line 20
    :goto_0
    array-length v2, p0

    .line 21
    if-ge v1, v2, :cond_2

    .line 23
    aget-object v2, p0, v1

    .line 25
    invoke-virtual {p1, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 35
    filled-new-array {p2}, [Landroidx/media3/common/m0;

    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_1
    const/4 v3, 0x1

    .line 41
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 44
    move-result-object v3

    .line 45
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 48
    move-result v3

    .line 49
    invoke-virtual {p2}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 52
    move-result-object v4

    .line 53
    new-instance v5, Ljava/lang/StringBuilder;

    .line 55
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    iget-object v6, p2, Landroidx/media3/common/m0;->a:Ljava/lang/String;

    .line 60
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    const-string v6, ":"

    .line 65
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    move-result-object v5

    .line 75
    invoke-virtual {v4, v5}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 78
    invoke-virtual {v4, v3}, Landroidx/media3/common/m0$b;->R(I)Landroidx/media3/common/m0$b;

    .line 81
    const/4 v3, 0x2

    .line 82
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v4, v2}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 89
    invoke-virtual {v4}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 92
    move-result-object v2

    .line 93
    aput-object v2, v0, v1

    .line 95
    add-int/lit8 v1, v1, 0x1

    .line 97
    goto :goto_0

    .line 98
    :cond_2
    return-object v0
.end method

.method private P([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_4

    .line 5
    aget-object v1, p1, v0

    .line 7
    if-eqz v1, :cond_0

    .line 9
    aget-boolean v1, p2, v0

    .line 11
    if-nez v1, :cond_3

    .line 13
    :cond_0
    aget-object v1, p3, v0

    .line 15
    instance-of v2, v1, Landroidx/media3/exoplayer/source/chunk/i;

    .line 17
    if-eqz v2, :cond_1

    .line 19
    check-cast v1, Landroidx/media3/exoplayer/source/chunk/i;

    .line 21
    invoke-virtual {v1, p0}, Landroidx/media3/exoplayer/source/chunk/i;->W(Landroidx/media3/exoplayer/source/chunk/i$b;)V

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    instance-of v2, v1, Landroidx/media3/exoplayer/source/chunk/i$a;

    .line 27
    if-eqz v2, :cond_2

    .line 29
    check-cast v1, Landroidx/media3/exoplayer/source/chunk/i$a;

    .line 31
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/chunk/i$a;->c()V

    .line 34
    :cond_2
    :goto_1
    const/4 v1, 0x0

    .line 35
    aput-object v1, p3, v0

    .line 37
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_4
    return-void
.end method

.method private Q([Landroidx/media3/exoplayer/trackselection/v;[Landroidx/media3/exoplayer/source/q1;[I)V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    if-ge v1, v2, :cond_5

    .line 6
    aget-object v2, p2, v1

    .line 8
    instance-of v3, v2, Landroidx/media3/exoplayer/source/u;

    .line 10
    if-nez v3, :cond_0

    .line 12
    instance-of v2, v2, Landroidx/media3/exoplayer/source/chunk/i$a;

    .line 14
    if-eqz v2, :cond_4

    .line 16
    :cond_0
    invoke-direct {p0, v1, p3}, Landroidx/media3/exoplayer/dash/e;->F(I[I)I

    .line 19
    move-result v2

    .line 20
    const/4 v3, -0x1

    .line 21
    if-ne v2, v3, :cond_1

    .line 23
    aget-object v2, p2, v1

    .line 25
    instance-of v2, v2, Landroidx/media3/exoplayer/source/u;

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    aget-object v3, p2, v1

    .line 30
    instance-of v4, v3, Landroidx/media3/exoplayer/source/chunk/i$a;

    .line 32
    if-eqz v4, :cond_2

    .line 34
    check-cast v3, Landroidx/media3/exoplayer/source/chunk/i$a;

    .line 36
    iget-object v3, v3, Landroidx/media3/exoplayer/source/chunk/i$a;->a:Landroidx/media3/exoplayer/source/chunk/i;

    .line 38
    aget-object v2, p2, v2

    .line 40
    if-ne v3, v2, :cond_2

    .line 42
    const/4 v2, 0x1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move v2, v0

    .line 45
    :goto_1
    if-nez v2, :cond_4

    .line 47
    aget-object v2, p2, v1

    .line 49
    instance-of v3, v2, Landroidx/media3/exoplayer/source/chunk/i$a;

    .line 51
    if-eqz v3, :cond_3

    .line 53
    check-cast v2, Landroidx/media3/exoplayer/source/chunk/i$a;

    .line 55
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/chunk/i$a;->c()V

    .line 58
    :cond_3
    const/4 v2, 0x0

    .line 59
    aput-object v2, p2, v1

    .line 61
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_5
    return-void
.end method

.method private R([Landroidx/media3/exoplayer/trackselection/v;[Landroidx/media3/exoplayer/source/q1;[ZJ[I)V
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    const/4 v3, 0x1

    .line 5
    if-ge v1, v2, :cond_4

    .line 7
    aget-object v2, p1, v1

    .line 9
    if-nez v2, :cond_0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    aget-object v4, p2, v1

    .line 14
    if-nez v4, :cond_2

    .line 16
    aput-boolean v3, p3, v1

    .line 18
    aget v3, p6, v1

    .line 20
    iget-object v4, p0, Landroidx/media3/exoplayer/dash/e;->l:[Landroidx/media3/exoplayer/dash/e$a;

    .line 22
    aget-object v3, v4, v3

    .line 24
    iget v4, v3, Landroidx/media3/exoplayer/dash/e$a;->c:I

    .line 26
    if-nez v4, :cond_1

    .line 28
    invoke-direct {p0, v3, v2, p4, p5}, Landroidx/media3/exoplayer/dash/e;->t(Landroidx/media3/exoplayer/dash/e$a;Landroidx/media3/exoplayer/trackselection/v;J)Landroidx/media3/exoplayer/source/chunk/i;

    .line 31
    move-result-object v2

    .line 32
    aput-object v2, p2, v1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v5, 0x2

    .line 36
    if-ne v4, v5, :cond_3

    .line 38
    iget-object v4, p0, Landroidx/media3/exoplayer/dash/e;->z:Ljava/util/List;

    .line 40
    iget v3, v3, Landroidx/media3/exoplayer/dash/e$a;->d:I

    .line 42
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Landroidx/media3/exoplayer/dash/manifest/f;

    .line 48
    invoke-interface {v2}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2, v0}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 55
    move-result-object v2

    .line 56
    new-instance v4, Landroidx/media3/exoplayer/dash/l;

    .line 58
    iget-object v5, p0, Landroidx/media3/exoplayer/dash/e;->x:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 60
    iget-boolean v5, v5, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 62
    invoke-direct {v4, v3, v2, v5}, Landroidx/media3/exoplayer/dash/l;-><init>(Landroidx/media3/exoplayer/dash/manifest/f;Landroidx/media3/common/m0;Z)V

    .line 65
    aput-object v4, p2, v1

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    instance-of v3, v4, Landroidx/media3/exoplayer/source/chunk/i;

    .line 70
    if-eqz v3, :cond_3

    .line 72
    check-cast v4, Landroidx/media3/exoplayer/source/chunk/i;

    .line 74
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/chunk/i;->I()Landroidx/media3/exoplayer/source/chunk/j;

    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Landroidx/media3/exoplayer/dash/c;

    .line 80
    invoke-interface {v3, v2}, Landroidx/media3/exoplayer/dash/c;->f(Landroidx/media3/exoplayer/trackselection/v;)V

    .line 83
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    :goto_2
    array-length p3, p1

    .line 87
    if-ge v0, p3, :cond_7

    .line 89
    aget-object p3, p2, v0

    .line 91
    if-nez p3, :cond_6

    .line 93
    aget-object p3, p1, v0

    .line 95
    if-eqz p3, :cond_6

    .line 97
    aget p3, p6, v0

    .line 99
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/e;->l:[Landroidx/media3/exoplayer/dash/e$a;

    .line 101
    aget-object p3, v1, p3

    .line 103
    iget v1, p3, Landroidx/media3/exoplayer/dash/e$a;->c:I

    .line 105
    if-ne v1, v3, :cond_6

    .line 107
    invoke-direct {p0, v0, p6}, Landroidx/media3/exoplayer/dash/e;->F(I[I)I

    .line 110
    move-result v1

    .line 111
    const/4 v2, -0x1

    .line 112
    if-ne v1, v2, :cond_5

    .line 114
    new-instance p3, Landroidx/media3/exoplayer/source/u;

    .line 116
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 119
    aput-object p3, p2, v0

    .line 121
    goto :goto_3

    .line 122
    :cond_5
    aget-object v1, p2, v1

    .line 124
    check-cast v1, Landroidx/media3/exoplayer/source/chunk/i;

    .line 126
    iget p3, p3, Landroidx/media3/exoplayer/dash/e$a;->b:I

    .line 128
    invoke-virtual {v1, p4, p5, p3}, Landroidx/media3/exoplayer/source/chunk/i;->Z(JI)Landroidx/media3/exoplayer/source/chunk/i$a;

    .line 131
    move-result-object p3

    .line 132
    aput-object p3, p2, v0

    .line 134
    :cond_6
    :goto_3
    add-int/lit8 v0, v0, 0x1

    .line 136
    goto :goto_2

    .line 137
    :cond_7
    return-void
.end method

.method private S(Z)V
    .locals 4

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/dash/e;->D:Z

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    aget-object v3, v0, v2

    .line 11
    invoke-virtual {v3, p1}, Landroidx/media3/exoplayer/source/chunk/i;->b0(Z)V

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void
.end method

.method private T()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v2, v1, :cond_0

    .line 8
    aget-object v4, v0, v2

    .line 10
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/chunk/i;->D()Z

    .line 13
    move-result v4

    .line 14
    or-int/2addr v3, v4

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return v3
.end method

.method public static synthetic n(Landroidx/media3/exoplayer/source/chunk/i;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static o(Landroidx/media3/exoplayer/dash/manifest/c;I[ILandroidx/media3/exoplayer/trackselection/b0;)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 7
    invoke-static {}, Lcom/google/common/collect/k6;->s()Lcom/google/common/collect/k6$a;

    .line 10
    move-result-object p1

    .line 11
    array-length v0, p2

    .line 12
    const/4 v1, 0x0

    .line 13
    move v2, v1

    .line 14
    :goto_0
    if-ge v2, v0, :cond_0

    .line 16
    aget v3, p2, v2

    .line 18
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 24
    iget-object v3, v3, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 26
    invoke-virtual {p1, v3}, Lcom/google/common/collect/k6$a;->l(Ljava/lang/Iterable;)Lcom/google/common/collect/k6$a;

    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p1}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 35
    move-result-object p0

    .line 36
    move p1, v1

    .line 37
    :goto_1
    invoke-interface {p3}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 40
    move-result p2

    .line 41
    if-ge p1, p2, :cond_2

    .line 43
    invoke-interface {p3, p1}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 46
    move-result p2

    .line 47
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object p2

    .line 51
    check-cast p2, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 53
    iget-object p2, p2, Landroidx/media3/exoplayer/dash/manifest/j;->c:Landroidx/media3/common/m0;

    .line 55
    iget-object v0, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 57
    iget-object p2, p2, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 59
    invoke-static {v0, p2}, Landroidx/media3/common/h1;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 62
    move-result p2

    .line 63
    if-nez p2, :cond_1

    .line 65
    return v1

    .line 66
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    const/4 p0, 0x1

    .line 70
    return p0
.end method

.method private static q(Ljava/util/List;[Landroidx/media3/common/q4;[Landroidx/media3/exoplayer/dash/e$a;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/f;",
            ">;[",
            "Landroidx/media3/common/q4;",
            "[",
            "Landroidx/media3/exoplayer/dash/e$a;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/media3/exoplayer/dash/manifest/f;

    .line 14
    new-instance v2, Landroidx/media3/common/m0$b;

    .line 16
    invoke-direct {v2}, Landroidx/media3/common/m0$b;-><init>()V

    .line 19
    invoke-virtual {v1}, Landroidx/media3/exoplayer/dash/manifest/f;->a()Ljava/lang/String;

    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2, v3}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 26
    const-string v3, "application/x-emsg"

    .line 28
    invoke-virtual {v2, v3}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 31
    invoke-virtual {v2}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 34
    move-result-object v2

    .line 35
    new-instance v3, Ljava/lang/StringBuilder;

    .line 37
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    invoke-virtual {v1}, Landroidx/media3/exoplayer/dash/manifest/f;->a()Ljava/lang/String;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    const-string v1, ":"

    .line 49
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    move-result-object v1

    .line 59
    new-instance v3, Landroidx/media3/common/q4;

    .line 61
    filled-new-array {v2}, [Landroidx/media3/common/m0;

    .line 64
    move-result-object v2

    .line 65
    invoke-direct {v3, v1, v2}, Landroidx/media3/common/q4;-><init>(Ljava/lang/String;[Landroidx/media3/common/m0;)V

    .line 68
    aput-object v3, p1, p3

    .line 70
    add-int/lit8 v1, p3, 0x1

    .line 72
    invoke-static {v0}, Landroidx/media3/exoplayer/dash/e$a;->c(I)Landroidx/media3/exoplayer/dash/e$a;

    .line 75
    move-result-object v2

    .line 76
    aput-object v2, p2, p3

    .line 78
    add-int/lit8 v0, v0, 0x1

    .line 80
    move p3, v1

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    return-void
.end method

.method private static r(Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/dash/c$a;Ljava/util/List;[[II[Z[[Landroidx/media3/common/m0;[Landroidx/media3/common/q4;[Landroidx/media3/exoplayer/dash/e$a;)I
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/drm/r;",
            "Landroidx/media3/exoplayer/dash/c$a;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/a;",
            ">;[[II[Z[[",
            "Landroidx/media3/common/m0;",
            "[",
            "Landroidx/media3/common/q4;",
            "[",
            "Landroidx/media3/exoplayer/dash/e$a;",
            ")I"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    const/4 v2, 0x0

    .line 6
    move/from16 v3, p4

    .line 8
    move v4, v2

    .line 9
    move v5, v4

    .line 10
    :goto_0
    if-ge v4, v3, :cond_8

    .line 12
    aget-object v6, p3, v4

    .line 14
    new-instance v7, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 19
    array-length v8, v6

    .line 20
    move v9, v2

    .line 21
    :goto_1
    if-ge v9, v8, :cond_0

    .line 23
    aget v10, v6, v9

    .line 25
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v10

    .line 29
    check-cast v10, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 31
    iget-object v10, v10, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 33
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 36
    add-int/lit8 v9, v9, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 42
    move-result v8

    .line 43
    new-array v9, v8, [Landroidx/media3/common/m0;

    .line 45
    move v10, v2

    .line 46
    :goto_2
    if-ge v10, v8, :cond_1

    .line 48
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object v11

    .line 52
    check-cast v11, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 54
    iget-object v11, v11, Landroidx/media3/exoplayer/dash/manifest/j;->c:Landroidx/media3/common/m0;

    .line 56
    invoke-virtual {v11}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 59
    move-result-object v12

    .line 60
    move-object/from16 v13, p0

    .line 62
    invoke-interface {v13, v11}, Landroidx/media3/exoplayer/drm/r;->a(Landroidx/media3/common/m0;)I

    .line 65
    move-result v11

    .line 66
    invoke-virtual {v12, v11}, Landroidx/media3/common/m0$b;->Y(I)Landroidx/media3/common/m0$b;

    .line 69
    invoke-virtual {v12}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 72
    move-result-object v11

    .line 73
    aput-object v11, v9, v10

    .line 75
    add-int/lit8 v10, v10, 0x1

    .line 77
    goto :goto_2

    .line 78
    :cond_1
    move-object/from16 v13, p0

    .line 80
    aget v7, v6, v2

    .line 82
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    move-result-object v7

    .line 86
    check-cast v7, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 88
    iget-wide v10, v7, Landroidx/media3/exoplayer/dash/manifest/a;->a:J

    .line 90
    const-wide/16 v14, -0x1

    .line 92
    cmp-long v8, v10, v14

    .line 94
    if-eqz v8, :cond_2

    .line 96
    invoke-static {v10, v11}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 99
    move-result-object v8

    .line 100
    goto :goto_3

    .line 101
    :cond_2
    const-string v8, "unset:"

    .line 103
    invoke-static {v8, v4}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 106
    move-result-object v8

    .line 107
    :goto_3
    add-int/lit8 v10, v5, 0x1

    .line 109
    aget-boolean v11, p5, v4

    .line 111
    const/4 v12, -0x1

    .line 112
    if-eqz v11, :cond_3

    .line 114
    add-int/lit8 v11, v5, 0x2

    .line 116
    goto :goto_4

    .line 117
    :cond_3
    move v11, v10

    .line 118
    move v10, v12

    .line 119
    :goto_4
    aget-object v14, p6, v4

    .line 121
    array-length v14, v14

    .line 122
    if-eqz v14, :cond_4

    .line 124
    add-int/lit8 v14, v11, 0x1

    .line 126
    goto :goto_5

    .line 127
    :cond_4
    move v14, v11

    .line 128
    move v11, v12

    .line 129
    :goto_5
    invoke-static {v0, v9}, Landroidx/media3/exoplayer/dash/e;->K(Landroidx/media3/exoplayer/dash/c$a;[Landroidx/media3/common/m0;)V

    .line 132
    new-instance v15, Landroidx/media3/common/q4;

    .line 134
    invoke-direct {v15, v8, v9}, Landroidx/media3/common/q4;-><init>(Ljava/lang/String;[Landroidx/media3/common/m0;)V

    .line 137
    aput-object v15, p7, v5

    .line 139
    iget v7, v7, Landroidx/media3/exoplayer/dash/manifest/a;->b:I

    .line 141
    invoke-static {v7, v6, v5, v10, v11}, Landroidx/media3/exoplayer/dash/e$a;->d(I[IIII)Landroidx/media3/exoplayer/dash/e$a;

    .line 144
    move-result-object v7

    .line 145
    aput-object v7, p8, v5

    .line 147
    if-eq v10, v12, :cond_5

    .line 149
    const-string v7, ":emsg"

    .line 151
    invoke-static {v8, v7}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    move-result-object v7

    .line 155
    new-instance v9, Landroidx/media3/common/m0$b;

    .line 157
    invoke-direct {v9}, Landroidx/media3/common/m0$b;-><init>()V

    .line 160
    invoke-virtual {v9, v7}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 163
    const-string v15, "application/x-emsg"

    .line 165
    invoke-virtual {v9, v15}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 168
    invoke-virtual {v9, v8}, Landroidx/media3/common/m0$b;->w0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 171
    invoke-virtual {v9}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 174
    move-result-object v9

    .line 175
    new-instance v15, Landroidx/media3/common/q4;

    .line 177
    filled-new-array {v9}, [Landroidx/media3/common/m0;

    .line 180
    move-result-object v9

    .line 181
    invoke-direct {v15, v7, v9}, Landroidx/media3/common/q4;-><init>(Ljava/lang/String;[Landroidx/media3/common/m0;)V

    .line 184
    aput-object v15, p7, v10

    .line 186
    invoke-static {v6, v5}, Landroidx/media3/exoplayer/dash/e$a;->b([II)Landroidx/media3/exoplayer/dash/e$a;

    .line 189
    move-result-object v7

    .line 190
    aput-object v7, p8, v10

    .line 192
    :cond_5
    if-eq v11, v12, :cond_7

    .line 194
    const-string v7, ":cc"

    .line 196
    invoke-static {v8, v7}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 199
    move-result-object v7

    .line 200
    aget-object v9, p6, v4

    .line 202
    invoke-static {v9}, Lcom/google/common/collect/k6;->E([Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 205
    move-result-object v9

    .line 206
    invoke-static {v6, v5, v9}, Landroidx/media3/exoplayer/dash/e$a;->a([IILcom/google/common/collect/k6;)Landroidx/media3/exoplayer/dash/e$a;

    .line 209
    move-result-object v5

    .line 210
    aput-object v5, p8, v11

    .line 212
    aget-object v5, p6, v4

    .line 214
    invoke-static {v0, v5}, Landroidx/media3/exoplayer/dash/e;->K(Landroidx/media3/exoplayer/dash/c$a;[Landroidx/media3/common/m0;)V

    .line 217
    move v5, v2

    .line 218
    :goto_6
    aget-object v6, p6, v4

    .line 220
    array-length v9, v6

    .line 221
    if-ge v5, v9, :cond_6

    .line 223
    aget-object v9, v6, v5

    .line 225
    invoke-virtual {v9}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 228
    move-result-object v9

    .line 229
    invoke-virtual {v9, v8}, Landroidx/media3/common/m0$b;->w0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 232
    invoke-virtual {v9}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 235
    move-result-object v9

    .line 236
    aput-object v9, v6, v5

    .line 238
    add-int/lit8 v5, v5, 0x1

    .line 240
    goto :goto_6

    .line 241
    :cond_6
    new-instance v5, Landroidx/media3/common/q4;

    .line 243
    aget-object v6, p6, v4

    .line 245
    invoke-direct {v5, v7, v6}, Landroidx/media3/common/q4;-><init>(Ljava/lang/String;[Landroidx/media3/common/m0;)V

    .line 248
    aput-object v5, p7, v11

    .line 250
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 252
    move v5, v14

    .line 253
    goto/16 :goto_0

    .line 255
    :cond_8
    return v5
.end method

.method private t(Landroidx/media3/exoplayer/dash/e$a;Landroidx/media3/exoplayer/trackselection/v;J)Landroidx/media3/exoplayer/source/chunk/i;
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/dash/e$a;",
            "Landroidx/media3/exoplayer/trackselection/v;",
            "J)",
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "Landroidx/media3/exoplayer/dash/c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v5, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    iget v1, v0, Landroidx/media3/exoplayer/dash/e$a;->f:I

    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, -0x1

    .line 10
    if-eq v1, v4, :cond_0

    .line 12
    move/from16 v16, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move/from16 v16, v3

    .line 17
    :goto_0
    const/16 v22, 0x0

    .line 19
    if-eqz v16, :cond_1

    .line 21
    iget-object v6, v5, Landroidx/media3/exoplayer/dash/e;->k:Landroidx/media3/exoplayer/source/f2;

    .line 23
    invoke-virtual {v6, v1}, Landroidx/media3/exoplayer/source/f2;->c(I)Landroidx/media3/common/q4;

    .line 26
    move-result-object v1

    .line 27
    move v6, v2

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v6, v3

    .line 30
    move-object/from16 v1, v22

    .line 32
    :goto_1
    iget v7, v0, Landroidx/media3/exoplayer/dash/e$a;->g:I

    .line 34
    if-eq v7, v4, :cond_2

    .line 36
    iget-object v4, v5, Landroidx/media3/exoplayer/dash/e;->l:[Landroidx/media3/exoplayer/dash/e$a;

    .line 38
    aget-object v4, v4, v7

    .line 40
    iget-object v4, v4, Landroidx/media3/exoplayer/dash/e$a;->h:Lcom/google/common/collect/k6;

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 46
    move-result-object v4

    .line 47
    :goto_2
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->size()I

    .line 50
    move-result v7

    .line 51
    add-int/2addr v7, v6

    .line 52
    new-array v6, v7, [Landroidx/media3/common/m0;

    .line 54
    new-array v7, v7, [I

    .line 56
    if-eqz v16, :cond_3

    .line 58
    invoke-virtual {v1, v3}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 61
    move-result-object v1

    .line 62
    aput-object v1, v6, v3

    .line 64
    const/4 v1, 0x5

    .line 65
    aput v1, v7, v3

    .line 67
    move v1, v2

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    move v1, v3

    .line 70
    :goto_3
    new-instance v8, Ljava/util/ArrayList;

    .line 72
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 75
    move v9, v3

    .line 76
    :goto_4
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->size()I

    .line 79
    move-result v10

    .line 80
    if-ge v9, v10, :cond_4

    .line 82
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    move-result-object v10

    .line 86
    check-cast v10, Landroidx/media3/common/m0;

    .line 88
    aput-object v10, v6, v1

    .line 90
    const/4 v11, 0x3

    .line 91
    aput v11, v7, v1

    .line 93
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    add-int/2addr v1, v2

    .line 97
    add-int/lit8 v9, v9, 0x1

    .line 99
    goto :goto_4

    .line 100
    :cond_4
    iget-object v1, v5, Landroidx/media3/exoplayer/dash/e;->x:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 102
    iget-boolean v1, v1, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 104
    if-eqz v1, :cond_5

    .line 106
    if-eqz v16, :cond_5

    .line 108
    iget-object v1, v5, Landroidx/media3/exoplayer/dash/e;->n:Landroidx/media3/exoplayer/dash/m;

    .line 110
    invoke-virtual {v1}, Landroidx/media3/exoplayer/dash/m;->k()Landroidx/media3/exoplayer/dash/m$c;

    .line 113
    move-result-object v1

    .line 114
    move-object/from16 v18, v1

    .line 116
    goto :goto_5

    .line 117
    :cond_5
    move-object/from16 v18, v22

    .line 119
    :goto_5
    iget-object v1, v5, Landroidx/media3/exoplayer/dash/e;->x:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 121
    iget v4, v5, Landroidx/media3/exoplayer/dash/e;->y:I

    .line 123
    iget-object v9, v0, Landroidx/media3/exoplayer/dash/e$a;->a:[I

    .line 125
    move-wide/from16 v10, p3

    .line 127
    invoke-static {v10, v11, v1, v4, v9}, Landroidx/media3/exoplayer/dash/e;->D(JLandroidx/media3/exoplayer/dash/manifest/c;I[I)J

    .line 130
    move-result-wide v23

    .line 131
    iget-boolean v1, v5, Landroidx/media3/exoplayer/dash/e;->A:Z

    .line 133
    if-eqz v1, :cond_6

    .line 135
    iget-object v1, v5, Landroidx/media3/exoplayer/dash/e;->x:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 137
    iget v4, v5, Landroidx/media3/exoplayer/dash/e;->y:I

    .line 139
    iget-object v9, v0, Landroidx/media3/exoplayer/dash/e$a;->a:[I

    .line 141
    move-object/from16 v12, p2

    .line 143
    invoke-static {v1, v4, v9, v12}, Landroidx/media3/exoplayer/dash/e;->o(Landroidx/media3/exoplayer/dash/manifest/c;I[ILandroidx/media3/exoplayer/trackselection/b0;)Z

    .line 146
    move-result v1

    .line 147
    if-nez v1, :cond_7

    .line 149
    :goto_6
    move-object v3, v6

    .line 150
    goto :goto_7

    .line 151
    :cond_6
    move-object/from16 v12, p2

    .line 153
    :cond_7
    move v2, v3

    .line 154
    goto :goto_6

    .line 155
    :goto_7
    iget-object v6, v5, Landroidx/media3/exoplayer/dash/e;->b:Landroidx/media3/exoplayer/dash/c$a;

    .line 157
    move-object v1, v7

    .line 158
    iget-object v7, v5, Landroidx/media3/exoplayer/dash/e;->i:Landroidx/media3/exoplayer/upstream/o;

    .line 160
    move-object/from16 v17, v8

    .line 162
    iget-object v8, v5, Landroidx/media3/exoplayer/dash/e;->x:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 164
    iget-object v9, v5, Landroidx/media3/exoplayer/dash/e;->g:Landroidx/media3/exoplayer/dash/b;

    .line 166
    iget v10, v5, Landroidx/media3/exoplayer/dash/e;->y:I

    .line 168
    iget-object v11, v0, Landroidx/media3/exoplayer/dash/e$a;->a:[I

    .line 170
    iget v13, v0, Landroidx/media3/exoplayer/dash/e$a;->b:I

    .line 172
    iget-wide v14, v5, Landroidx/media3/exoplayer/dash/e;->h:J

    .line 174
    iget-object v4, v5, Landroidx/media3/exoplayer/dash/e;->c:Landroidx/media3/datasource/m1;

    .line 176
    move-object/from16 v19, v1

    .line 178
    iget-object v1, v5, Landroidx/media3/exoplayer/dash/e;->r:Landroidx/media3/exoplayer/analytics/j4;

    .line 180
    move-object/from16 v20, v1

    .line 182
    iget-object v1, v5, Landroidx/media3/exoplayer/dash/e;->d:Landroidx/media3/exoplayer/upstream/f;

    .line 184
    move-object/from16 v21, v1

    .line 186
    move-object/from16 v1, v19

    .line 188
    move-object/from16 v19, v4

    .line 190
    invoke-interface/range {v6 .. v21}, Landroidx/media3/exoplayer/dash/c$a;->e(Landroidx/media3/exoplayer/upstream/o;Landroidx/media3/exoplayer/dash/manifest/c;Landroidx/media3/exoplayer/dash/b;I[ILandroidx/media3/exoplayer/trackselection/v;IJZLjava/util/List;Landroidx/media3/exoplayer/dash/m$c;Landroidx/media3/datasource/m1;Landroidx/media3/exoplayer/analytics/j4;Landroidx/media3/exoplayer/upstream/f;)Landroidx/media3/exoplayer/dash/c;

    .line 193
    move-result-object v4

    .line 194
    new-instance v6, Landroidx/media3/exoplayer/source/chunk/i;

    .line 196
    iget v0, v0, Landroidx/media3/exoplayer/dash/e$a;->b:I

    .line 198
    move-object/from16 v19, v1

    .line 200
    move v1, v0

    .line 201
    move-object v0, v6

    .line 202
    iget-object v6, v5, Landroidx/media3/exoplayer/dash/e;->j:Landroidx/media3/exoplayer/upstream/b;

    .line 204
    iget-object v9, v5, Landroidx/media3/exoplayer/dash/e;->e:Landroidx/media3/exoplayer/drm/r;

    .line 206
    iget-object v10, v5, Landroidx/media3/exoplayer/dash/e;->q:Landroidx/media3/exoplayer/drm/q$a;

    .line 208
    iget-object v11, v5, Landroidx/media3/exoplayer/dash/e;->f:Landroidx/media3/exoplayer/upstream/m;

    .line 210
    iget-object v12, v5, Landroidx/media3/exoplayer/dash/e;->p:Landroidx/media3/exoplayer/source/a1$a;

    .line 212
    iget-object v7, v5, Landroidx/media3/exoplayer/dash/e;->s:Lcom/google/common/base/s0;

    .line 214
    if-eqz v7, :cond_8

    .line 216
    invoke-interface {v7}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 219
    move-result-object v7

    .line 220
    move-object/from16 v22, v7

    .line 222
    check-cast v22, Landroidx/media3/exoplayer/util/c;

    .line 224
    :cond_8
    move-wide/from16 v7, p3

    .line 226
    move v13, v2

    .line 227
    move-object/from16 v25, v18

    .line 229
    move-object/from16 v2, v19

    .line 231
    move-object/from16 v16, v22

    .line 233
    move-wide/from16 v14, v23

    .line 235
    invoke-direct/range {v0 .. v16}, Landroidx/media3/exoplayer/source/chunk/i;-><init>(I[I[Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/chunk/j;Landroidx/media3/exoplayer/source/r1$a;Landroidx/media3/exoplayer/upstream/b;JLandroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;Landroidx/media3/exoplayer/upstream/m;Landroidx/media3/exoplayer/source/a1$a;ZJLandroidx/media3/exoplayer/util/c;)V

    .line 238
    iget-wide v1, v5, Landroidx/media3/exoplayer/dash/e;->C:J

    .line 240
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/source/chunk/i;->a0(J)V

    .line 243
    monitor-enter p0

    .line 244
    :try_start_0
    iget-object v1, v5, Landroidx/media3/exoplayer/dash/e;->o:Ljava/util/IdentityHashMap;

    .line 246
    move-object/from16 v2, v25

    .line 248
    invoke-virtual {v1, v0, v2}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    monitor-exit p0

    .line 252
    return-object v0

    .line 253
    :catchall_0
    move-exception v0

    .line 254
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 255
    throw v0
.end method

.method private static w(Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/dash/c$a;Ljava/util/List;Ljava/util/List;)Landroid/util/Pair;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/drm/r;",
            "Landroidx/media3/exoplayer/dash/c$a;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/a;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/f;",
            ">;)",
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/source/f2;",
            "[",
            "Landroidx/media3/exoplayer/dash/e$a;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Landroidx/media3/exoplayer/dash/e;->E(Ljava/util/List;)[[I

    .line 4
    move-result-object v3

    .line 5
    array-length v4, v3

    .line 6
    new-array v5, v4, [Z

    .line 8
    new-array v6, v4, [[Landroidx/media3/common/m0;

    .line 10
    invoke-static {v4, p2, v3, v5, v6}, Landroidx/media3/exoplayer/dash/e;->I(ILjava/util/List;[[I[Z[[Landroidx/media3/common/m0;)I

    .line 13
    move-result v0

    .line 14
    add-int/2addr v0, v4

    .line 15
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 18
    move-result v1

    .line 19
    add-int/2addr v1, v0

    .line 20
    new-array v7, v1, [Landroidx/media3/common/q4;

    .line 22
    new-array v8, v1, [Landroidx/media3/exoplayer/dash/e$a;

    .line 24
    move-object v0, p0

    .line 25
    move-object v1, p1

    .line 26
    move-object v2, p2

    .line 27
    invoke-static/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/e;->r(Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/dash/c$a;Ljava/util/List;[[II[Z[[Landroidx/media3/common/m0;[Landroidx/media3/common/q4;[Landroidx/media3/exoplayer/dash/e$a;)I

    .line 30
    move-result p0

    .line 31
    invoke-static {p3, v7, v8, p0}, Landroidx/media3/exoplayer/dash/e;->q(Ljava/util/List;[Landroidx/media3/common/q4;[Landroidx/media3/exoplayer/dash/e$a;I)V

    .line 34
    new-instance p0, Landroidx/media3/exoplayer/source/f2;

    .line 36
    invoke-direct {p0, v7}, Landroidx/media3/exoplayer/source/f2;-><init>([Landroidx/media3/common/q4;)V

    .line 39
    invoke-static {p0, v8}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method private static y(Landroidx/media3/exoplayer/dash/manifest/a;Landroidx/media3/exoplayer/dash/manifest/a;)Z
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/dash/manifest/a;->b:I

    .line 3
    iget v1, p1, Landroidx/media3/exoplayer/dash/manifest/a;->b:I

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-nez v0, :cond_3

    .line 18
    iget-object v0, p1, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 20
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object p0, p0, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 29
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 35
    iget-object p0, p0, Landroidx/media3/exoplayer/dash/manifest/j;->c:Landroidx/media3/common/m0;

    .line 37
    iget-object p1, p1, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 39
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 45
    iget-object p1, p1, Landroidx/media3/exoplayer/dash/manifest/j;->c:Landroidx/media3/common/m0;

    .line 47
    iget v0, p0, Landroidx/media3/common/m0;->f:I

    .line 49
    and-int/lit16 v0, v0, -0x4001

    .line 51
    iget v3, p1, Landroidx/media3/common/m0;->f:I

    .line 53
    and-int/lit16 v3, v3, -0x4001

    .line 55
    iget-object p0, p0, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 57
    iget-object p1, p1, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 59
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_2

    .line 65
    if-ne v0, v3, :cond_2

    .line 67
    return v1

    .line 68
    :cond_2
    return v2

    .line 69
    :cond_3
    :goto_0
    return v1
.end method

.method private static z(Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)",
            "Landroidx/media3/exoplayer/dash/manifest/e;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "urn:mpeg:dash:adaptation-set-switching:2016"

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/exoplayer/dash/e;->A(Ljava/util/List;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public M(Landroidx/media3/exoplayer/source/chunk/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "Landroidx/media3/exoplayer/dash/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/dash/e;->t:Landroidx/media3/exoplayer/source/r0$a;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 6
    return-void
.end method

.method public O()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->n:Landroidx/media3/exoplayer/dash/m;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/dash/m;->o()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    aget-object v3, v0, v2

    .line 14
    invoke-virtual {v3, p0}, Landroidx/media3/exoplayer/source/chunk/i;->W(Landroidx/media3/exoplayer/source/chunk/i$b;)V

    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Landroidx/media3/exoplayer/dash/e;->t:Landroidx/media3/exoplayer/source/r0$a;

    .line 23
    return-void
.end method

.method public U(Landroidx/media3/exoplayer/dash/manifest/c;I)V
    .locals 9

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/e;->x:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 3
    iput p2, p0, Landroidx/media3/exoplayer/dash/e;->y:I

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->n:Landroidx/media3/exoplayer/dash/m;

    .line 7
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/dash/m;->q(Landroidx/media3/exoplayer/dash/manifest/c;)V

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    array-length v2, v0

    .line 16
    move v3, v1

    .line 17
    :goto_0
    if-ge v3, v2, :cond_0

    .line 19
    aget-object v4, v0, v3

    .line 21
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/chunk/i;->I()Landroidx/media3/exoplayer/source/chunk/j;

    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Landroidx/media3/exoplayer/dash/c;

    .line 27
    invoke-interface {v4, p1, p2}, Landroidx/media3/exoplayer/dash/c;->h(Landroidx/media3/exoplayer/dash/manifest/c;I)V

    .line 30
    add-int/lit8 v3, v3, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->t:Landroidx/media3/exoplayer/source/r0$a;

    .line 35
    invoke-interface {v0, p0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 38
    :cond_1
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 41
    move-result-object v0

    .line 42
    iget-object v0, v0, Landroidx/media3/exoplayer/dash/manifest/g;->d:Ljava/util/List;

    .line 44
    iput-object v0, p0, Landroidx/media3/exoplayer/dash/e;->z:Ljava/util/List;

    .line 46
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->v:[Landroidx/media3/exoplayer/dash/l;

    .line 48
    array-length v2, v0

    .line 49
    move v3, v1

    .line 50
    :goto_1
    if-ge v3, v2, :cond_5

    .line 52
    aget-object v4, v0, v3

    .line 54
    iget-object v5, p0, Landroidx/media3/exoplayer/dash/e;->z:Ljava/util/List;

    .line 56
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 59
    move-result-object v5

    .line 60
    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    move-result v6

    .line 64
    if-eqz v6, :cond_4

    .line 66
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    move-result-object v6

    .line 70
    check-cast v6, Landroidx/media3/exoplayer/dash/manifest/f;

    .line 72
    invoke-virtual {v6}, Landroidx/media3/exoplayer/dash/manifest/f;->a()Ljava/lang/String;

    .line 75
    move-result-object v7

    .line 76
    invoke-virtual {v4}, Landroidx/media3/exoplayer/dash/l;->a()Ljava/lang/String;

    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    move-result v7

    .line 84
    if-eqz v7, :cond_2

    .line 86
    invoke-virtual {p1}, Landroidx/media3/exoplayer/dash/manifest/c;->e()I

    .line 89
    move-result v5

    .line 90
    const/4 v7, 0x1

    .line 91
    sub-int/2addr v5, v7

    .line 92
    iget-boolean v8, p1, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 94
    if-eqz v8, :cond_3

    .line 96
    if-ne p2, v5, :cond_3

    .line 98
    goto :goto_2

    .line 99
    :cond_3
    move v7, v1

    .line 100
    :goto_2
    invoke-virtual {v4, v6, v7}, Landroidx/media3/exoplayer/dash/l;->d(Landroidx/media3/exoplayer/dash/manifest/f;Z)V

    .line 103
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 105
    goto :goto_1

    .line 106
    :cond_5
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->w:Landroidx/media3/exoplayer/source/r1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r1;->a()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public declared-synchronized b(Landroidx/media3/exoplayer/source/chunk/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "Landroidx/media3/exoplayer/dash/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->o:Ljava/util/IdentityHashMap;

    .line 4
    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroidx/media3/exoplayer/dash/m$c;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    invoke-virtual {p1}, Landroidx/media3/exoplayer/dash/m$c;->o()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw p1
.end method

.method public c(JLandroidx/media3/exoplayer/o5;)J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_1

    .line 7
    aget-object v3, v0, v2

    .line 9
    iget v4, v3, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 11
    const/4 v5, 0x2

    .line 12
    if-ne v4, v5, :cond_0

    .line 14
    invoke-virtual {v3, p1, p2, p3}, Landroidx/media3/exoplayer/source/chunk/i;->c(JLandroidx/media3/exoplayer/o5;)J

    .line 17
    move-result-wide p1

    .line 18
    return-wide p1

    .line 19
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return-wide p1
.end method

.method public d()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->w:Landroidx/media3/exoplayer/source/r1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r1;->d()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public e(J)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_1

    .line 7
    aget-object v3, v0, v2

    .line 9
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/chunk/i;->a()Z

    .line 12
    move-result v4

    .line 13
    if-nez v4, :cond_0

    .line 15
    iget-object v4, p0, Landroidx/media3/exoplayer/dash/e;->x:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 17
    iget v5, p0, Landroidx/media3/exoplayer/dash/e;->y:I

    .line 19
    invoke-virtual {v4, v5}, Landroidx/media3/exoplayer/dash/manifest/c;->g(I)J

    .line 22
    move-result-wide v4

    .line 23
    invoke-virtual {v3, v4, v5}, Landroidx/media3/exoplayer/source/chunk/i;->H(J)V

    .line 26
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->w:Landroidx/media3/exoplayer/source/r1;

    .line 31
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/r1;->e(J)V

    .line 34
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/w3;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->w:Landroidx/media3/exoplayer/source/r1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r1;->f(Landroidx/media3/exoplayer/w3;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->w:Landroidx/media3/exoplayer/source/r1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r1;->g()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public i(Ljava/util/List;)Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/v;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/media3/common/StreamKey;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->x:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/dash/e;->y:I

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object p1

    .line 20
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_4

    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroidx/media3/exoplayer/trackselection/v;

    .line 32
    iget-object v3, p0, Landroidx/media3/exoplayer/dash/e;->k:Landroidx/media3/exoplayer/source/f2;

    .line 34
    invoke-interface {v2}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v3, v4}, Landroidx/media3/exoplayer/source/f2;->e(Landroidx/media3/common/q4;)I

    .line 41
    move-result v3

    .line 42
    iget-object v4, p0, Landroidx/media3/exoplayer/dash/e;->l:[Landroidx/media3/exoplayer/dash/e$a;

    .line 44
    aget-object v3, v4, v3

    .line 46
    iget v4, v3, Landroidx/media3/exoplayer/dash/e$a;->c:I

    .line 48
    if-eqz v4, :cond_1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget-object v3, v3, Landroidx/media3/exoplayer/dash/e$a;->a:[I

    .line 53
    invoke-interface {v2}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 56
    move-result v4

    .line 57
    new-array v5, v4, [I

    .line 59
    const/4 v6, 0x0

    .line 60
    move v7, v6

    .line 61
    :goto_1
    invoke-interface {v2}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 64
    move-result v8

    .line 65
    if-ge v7, v8, :cond_2

    .line 67
    invoke-interface {v2, v7}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 70
    move-result v8

    .line 71
    aput v8, v5, v7

    .line 73
    add-int/lit8 v7, v7, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    invoke-static {v5}, Ljava/util/Arrays;->sort([I)V

    .line 79
    aget v2, v3, v6

    .line 81
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 87
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 89
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 92
    move-result v2

    .line 93
    move v7, v6

    .line 94
    move v8, v7

    .line 95
    :goto_2
    if-ge v6, v4, :cond_0

    .line 97
    aget v9, v5, v6

    .line 99
    :goto_3
    add-int v10, v8, v2

    .line 101
    if-lt v9, v10, :cond_3

    .line 103
    add-int/lit8 v7, v7, 0x1

    .line 105
    aget v2, v3, v7

    .line 107
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 110
    move-result-object v2

    .line 111
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 113
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 115
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 118
    move-result v2

    .line 119
    move v8, v10

    .line 120
    goto :goto_3

    .line 121
    :cond_3
    new-instance v10, Landroidx/media3/common/StreamKey;

    .line 123
    iget v11, p0, Landroidx/media3/exoplayer/dash/e;->y:I

    .line 125
    aget v12, v3, v7

    .line 127
    sub-int/2addr v9, v8

    .line 128
    invoke-direct {v10, v11, v12, v9}, Landroidx/media3/common/StreamKey;-><init>(III)V

    .line 131
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    add-int/lit8 v6, v6, 0x1

    .line 136
    goto :goto_2

    .line 137
    :cond_4
    return-object v1
.end method

.method public j(J)J
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_0

    .line 8
    aget-object v4, v0, v3

    .line 10
    invoke-virtual {v4, p1, p2}, Landroidx/media3/exoplayer/source/chunk/i;->Y(J)V

    .line 13
    add-int/lit8 v3, v3, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->v:[Landroidx/media3/exoplayer/dash/l;

    .line 18
    array-length v1, v0

    .line 19
    :goto_1
    if-ge v2, v1, :cond_1

    .line 21
    aget-object v3, v0, v2

    .line 23
    invoke-virtual {v3, p1, p2}, Landroidx/media3/exoplayer/dash/l;->c(J)V

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    return-wide p1
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/dash/e;->D:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-direct {p0}, Landroidx/media3/exoplayer/dash/e;->T()Z

    .line 8
    move-result v0

    .line 9
    invoke-direct {p0}, Landroidx/media3/exoplayer/dash/e;->J()Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/dash/e;->S(Z)V

    .line 19
    :cond_0
    if-eqz v0, :cond_1

    .line 21
    iget-wide v0, p0, Landroidx/media3/exoplayer/dash/e;->B:J

    .line 23
    return-wide v0

    .line 24
    :cond_1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    return-wide v0
.end method

.method public l(J)J
    .locals 4

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/dash/e;->C:J

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    aget-object v3, v0, v2

    .line 11
    invoke-virtual {v3, p1, p2}, Landroidx/media3/exoplayer/source/chunk/i;->a0(J)V

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-wide p1
.end method

.method public bridge synthetic m(Landroidx/media3/exoplayer/source/r1;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/chunk/i;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/dash/e;->M(Landroidx/media3/exoplayer/source/chunk/i;)V

    .line 6
    return-void
.end method

.method public p()Landroidx/media3/exoplayer/source/f2;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->k:Landroidx/media3/exoplayer/source/f2;

    .line 3
    return-object v0
.end method

.method public s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/dash/e;->G([Landroidx/media3/exoplayer/trackselection/v;)[I

    .line 4
    move-result-object v6

    .line 5
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/dash/e;->P([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;)V

    .line 8
    invoke-direct {p0, p1, p3, v6}, Landroidx/media3/exoplayer/dash/e;->Q([Landroidx/media3/exoplayer/trackselection/v;[Landroidx/media3/exoplayer/source/q1;[I)V

    .line 11
    move-object v0, p0

    .line 12
    move-object v1, p1

    .line 13
    move-object v2, p3

    .line 14
    move-object v3, p4

    .line 15
    move-wide v4, p5

    .line 16
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/dash/e;->R([Landroidx/media3/exoplayer/trackselection/v;[Landroidx/media3/exoplayer/source/q1;[ZJ[I)V

    .line 19
    new-instance p1, Ljava/util/ArrayList;

    .line 21
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 24
    new-instance p2, Ljava/util/ArrayList;

    .line 26
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 29
    array-length p3, v2

    .line 30
    const/4 p4, 0x0

    .line 31
    move p5, p4

    .line 32
    :goto_0
    if-ge p5, p3, :cond_2

    .line 34
    aget-object p6, v2, p5

    .line 36
    instance-of v1, p6, Landroidx/media3/exoplayer/source/chunk/i;

    .line 38
    if-eqz v1, :cond_0

    .line 40
    check-cast p6, Landroidx/media3/exoplayer/source/chunk/i;

    .line 42
    invoke-virtual {p1, p6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    instance-of v1, p6, Landroidx/media3/exoplayer/dash/l;

    .line 48
    if-eqz v1, :cond_1

    .line 50
    check-cast p6, Landroidx/media3/exoplayer/dash/l;

    .line 52
    invoke-virtual {p2, p6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    :cond_1
    :goto_1
    add-int/lit8 p5, p5, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 61
    move-result p3

    .line 62
    new-array p3, p3, [Landroidx/media3/exoplayer/source/chunk/i;

    .line 64
    iput-object p3, v0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

    .line 66
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 69
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 72
    move-result p3

    .line 73
    new-array p3, p3, [Landroidx/media3/exoplayer/dash/l;

    .line 75
    iput-object p3, v0, Landroidx/media3/exoplayer/dash/e;->v:[Landroidx/media3/exoplayer/dash/l;

    .line 77
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 80
    iget-object p2, v0, Landroidx/media3/exoplayer/dash/e;->m:Landroidx/media3/exoplayer/source/h;

    .line 82
    new-instance p3, Landroidx/media3/exoplayer/dash/d;

    .line 84
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 87
    invoke-static {p1, p3}, Lcom/google/common/collect/w7;->D(Ljava/util/List;Lcom/google/common/base/t;)Ljava/util/List;

    .line 90
    move-result-object p3

    .line 91
    invoke-interface {p2, p1, p3}, Landroidx/media3/exoplayer/source/h;->c(Ljava/util/List;Ljava/util/List;)Landroidx/media3/exoplayer/source/r1;

    .line 94
    move-result-object p1

    .line 95
    iput-object p1, v0, Landroidx/media3/exoplayer/dash/e;->w:Landroidx/media3/exoplayer/source/r1;

    .line 97
    iget-boolean p1, v0, Landroidx/media3/exoplayer/dash/e;->A:Z

    .line 99
    if-eqz p1, :cond_3

    .line 101
    iput-boolean p4, v0, Landroidx/media3/exoplayer/dash/e;->A:Z

    .line 103
    iput-wide v4, v0, Landroidx/media3/exoplayer/dash/e;->B:J

    .line 105
    invoke-direct {p0}, Landroidx/media3/exoplayer/dash/e;->J()Z

    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_3

    .line 111
    const/4 p1, 0x1

    .line 112
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/dash/e;->S(Z)V

    .line 115
    :cond_3
    return-wide v4
.end method

.method public u()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->i:Landroidx/media3/exoplayer/upstream/o;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/upstream/o;->b()V

    .line 6
    return-void
.end method

.method public v(Landroidx/media3/exoplayer/source/r0$a;J)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/e;->t:Landroidx/media3/exoplayer/source/r0$a;

    .line 3
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r0$a;->h(Landroidx/media3/exoplayer/source/r0;)V

    .line 6
    return-void
.end method

.method public x(JZ)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/e;->u:[Landroidx/media3/exoplayer/source/chunk/i;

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
    invoke-virtual {v3, p1, p2, p3}, Landroidx/media3/exoplayer/source/chunk/i;->x(JZ)V

    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method
