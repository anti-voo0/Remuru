.class public Landroidx/media3/extractor/mp4/i;
.super Ljava/lang/Object;
.source "FragmentedMp4Extractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/mp4/i$c;,
        Landroidx/media3/extractor/mp4/i$b;,
        Landroidx/media3/extractor/mp4/i$a;
    }
.end annotation


# static fields
.field public static final S:I = 0x1

.field public static final T:I = 0x2

.field public static final U:I = 0x4

.field public static final V:I = 0x10

.field public static final W:I = 0x20

.field public static final X:I = 0x40

.field public static final Y:I = 0x80

.field public static final Z:I = 0x100

.field public static final a0:Landroidx/media3/extractor/x;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final b0:Ljava/lang/String;

.field private static final c0:I = 0x73656967

.field private static final d0:[B

.field private static final e0:Landroidx/media3/common/m0;

.field private static final f0:I = 0x64

.field private static final g0:I = 0x0

.field private static final h0:I = 0x1

.field private static final i0:I = 0x2

.field private static final j0:I = 0x3

.field private static final k0:I = 0x4


# instance fields
.field private A:Landroidx/media3/common/util/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private B:J

.field private C:I

.field private D:J

.field private E:J

.field private F:J

.field private G:Landroidx/media3/extractor/mp4/i$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private H:I

.field private I:I

.field private J:I

.field private K:Z

.field private L:Z

.field private M:Landroidx/media3/extractor/u;

.field private N:[Landroidx/media3/extractor/a1;

.field private O:[Landroidx/media3/extractor/a1;

.field private P:Z

.field private Q:Z

.field private R:J

.field private final d:Landroidx/media3/extractor/text/q$a;

.field private final e:I

.field private final f:Landroidx/media3/extractor/mp4/y;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/extractor/mp4/i$c;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Landroidx/media3/common/util/s0;

.field private final j:Landroidx/media3/common/util/s0;

.field private final k:Landroidx/media3/common/util/s0;

.field private final l:[B

.field private final m:Landroidx/media3/common/util/s0;

.field private final n:Landroidx/media3/common/util/c1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final o:Landroidx/media3/extractor/metadata/emsg/c;

.field private final p:Landroidx/media3/common/util/s0;

.field private final q:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/container/d$b;",
            ">;"
        }
    .end annotation
.end field

.field private final r:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/extractor/mp4/i$b;",
            ">;"
        }
    .end annotation
.end field

.field private final s:Landroidx/media3/container/m;

.field private final t:Landroidx/media3/extractor/a1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final u:Landroidx/media3/extractor/h;

.field private v:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/extractor/w0;",
            ">;"
        }
    .end annotation
.end field

.field private w:I

.field private x:I

.field private y:J

.field private z:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "FragmentedMp4Extractor"

    sput-object v0, Landroidx/media3/extractor/mp4/i;->b0:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/media3/extractor/mp4/f;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/extractor/mp4/i;->a0:Landroidx/media3/extractor/x;

    .line 8
    const/16 v0, 0x10

    .line 10
    new-array v0, v0, [B

    .line 12
    fill-array-data v0, :array_0

    .line 15
    sput-object v0, Landroidx/media3/extractor/mp4/i;->d0:[B

    .line 17
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 19
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 22
    const-string v1, "application/x-emsg"

    .line 24
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 27
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Landroidx/media3/extractor/mp4/i;->e0:Landroidx/media3/common/m0;

    .line 33
    return-void

    .line 12
    nop

    :array_0
    .array-data 1
        -0x5et
        0x39t
        0x4ft
        0x52t
        0x5at
        -0x65t
        0x4ft
        0x14t
        -0x5et
        0x44t
        0x6ct
        0x42t
        0x7ct
        0x64t
        -0x73t
        -0xct
    .end array-data
.end method

.method public constructor <init>()V
    .locals 7
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v1, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    .line 2
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v5

    const/4 v6, 0x0

    const/16 v2, 0x20

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    .line 3
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 7
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 6
    sget-object v1, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    or-int/lit8 v2, p1, 0x20

    .line 7
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    .line 8
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V

    return-void
.end method

.method public constructor <init>(ILandroidx/media3/common/util/c1;)V
    .locals 7
    .param p2    # Landroidx/media3/common/util/c1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 11
    sget-object v1, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    or-int/lit8 v2, p1, 0x20

    .line 12
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v3, p2

    .line 13
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V

    return-void
.end method

.method public constructor <init>(ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;)V
    .locals 7
    .param p2    # Landroidx/media3/common/util/c1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/extractor/mp4/y;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 14
    sget-object v1, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    or-int/lit8 v2, p1, 0x20

    .line 15
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v5

    const/4 v6, 0x0

    move-object v0, p0

    move-object v3, p2

    move-object v4, p3

    .line 16
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V

    return-void
.end method

.method public constructor <init>(ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;)V
    .locals 7
    .param p2    # Landroidx/media3/common/util/c1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/extractor/mp4/y;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/common/util/c1;",
            "Landroidx/media3/extractor/mp4/y;",
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 17
    sget-object v1, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    or-int/lit8 v2, p1, 0x20

    const/4 v6, 0x0

    move-object v0, p0

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V

    return-void
.end method

.method public constructor <init>(ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V
    .locals 7
    .param p2    # Landroidx/media3/common/util/c1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/extractor/mp4/y;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # Landroidx/media3/extractor/a1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/common/util/c1;",
            "Landroidx/media3/extractor/mp4/y;",
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;",
            "Landroidx/media3/extractor/a1;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 18
    sget-object v1, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    or-int/lit8 v2, p1, 0x20

    move-object v0, p0

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/extractor/text/q$a;)V
    .locals 7

    .prologue
    .line 4
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    .line 5
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/extractor/text/q$a;I)V
    .locals 7

    .prologue
    .line 9
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    .line 10
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/extractor/text/q$a;ILandroidx/media3/common/util/c1;Landroidx/media3/extractor/mp4/y;Ljava/util/List;Landroidx/media3/extractor/a1;)V
    .locals 0
    .param p3    # Landroidx/media3/common/util/c1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/extractor/mp4/y;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/extractor/a1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/extractor/text/q$a;",
            "I",
            "Landroidx/media3/common/util/c1;",
            "Landroidx/media3/extractor/mp4/y;",
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;",
            "Landroidx/media3/extractor/a1;",
            ")V"
        }
    .end annotation

    .prologue
    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->d:Landroidx/media3/extractor/text/q$a;

    .line 21
    iput p2, p0, Landroidx/media3/extractor/mp4/i;->e:I

    .line 22
    iput-object p3, p0, Landroidx/media3/extractor/mp4/i;->n:Landroidx/media3/common/util/c1;

    .line 23
    iput-object p4, p0, Landroidx/media3/extractor/mp4/i;->f:Landroidx/media3/extractor/mp4/y;

    .line 24
    invoke-static {p5}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->g:Ljava/util/List;

    .line 25
    iput-object p6, p0, Landroidx/media3/extractor/mp4/i;->t:Landroidx/media3/extractor/a1;

    .line 26
    new-instance p1, Landroidx/media3/extractor/metadata/emsg/c;

    invoke-direct {p1}, Landroidx/media3/extractor/metadata/emsg/c;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->o:Landroidx/media3/extractor/metadata/emsg/c;

    .line 27
    new-instance p1, Landroidx/media3/common/util/s0;

    const/16 p2, 0x10

    invoke-direct {p1, p2}, Landroidx/media3/common/util/s0;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->p:Landroidx/media3/common/util/s0;

    .line 28
    new-instance p1, Landroidx/media3/common/util/s0;

    sget-object p3, Landroidx/media3/container/h;->F:[B

    invoke-direct {p1, p3}, Landroidx/media3/common/util/s0;-><init>([B)V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->i:Landroidx/media3/common/util/s0;

    .line 29
    new-instance p1, Landroidx/media3/common/util/s0;

    const/4 p3, 0x6

    invoke-direct {p1, p3}, Landroidx/media3/common/util/s0;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->j:Landroidx/media3/common/util/s0;

    .line 30
    new-instance p1, Landroidx/media3/common/util/s0;

    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->k:Landroidx/media3/common/util/s0;

    .line 31
    new-array p1, p2, [B

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->l:[B

    .line 32
    new-instance p2, Landroidx/media3/common/util/s0;

    invoke-direct {p2, p1}, Landroidx/media3/common/util/s0;-><init>([B)V

    iput-object p2, p0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

    .line 33
    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 34
    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->r:Ljava/util/ArrayDeque;

    .line 35
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 36
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->v:Lcom/google/common/collect/k6;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 37
    iput-wide p1, p0, Landroidx/media3/extractor/mp4/i;->E:J

    .line 38
    iput-wide p1, p0, Landroidx/media3/extractor/mp4/i;->D:J

    .line 39
    iput-wide p1, p0, Landroidx/media3/extractor/mp4/i;->F:J

    .line 40
    sget-object p1, Landroidx/media3/extractor/u;->d1:Landroidx/media3/extractor/u;

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    const/4 p1, 0x0

    .line 41
    new-array p2, p1, [Landroidx/media3/extractor/a1;

    iput-object p2, p0, Landroidx/media3/extractor/mp4/i;->N:[Landroidx/media3/extractor/a1;

    .line 42
    new-array p1, p1, [Landroidx/media3/extractor/a1;

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->O:[Landroidx/media3/extractor/a1;

    .line 43
    new-instance p1, Landroidx/media3/container/m;

    new-instance p2, Landroidx/media3/extractor/mp4/h;

    invoke-direct {p2, p0}, Landroidx/media3/extractor/mp4/h;-><init>(Landroidx/media3/extractor/mp4/i;)V

    invoke-direct {p1, p2}, Landroidx/media3/container/m;-><init>(Landroidx/media3/container/m$b;)V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->s:Landroidx/media3/container/m;

    .line 44
    new-instance p1, Landroidx/media3/extractor/h;

    invoke-direct {p1}, Landroidx/media3/extractor/h;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->u:Landroidx/media3/extractor/h;

    const-wide/16 p1, -0x1

    .line 45
    iput-wide p1, p0, Landroidx/media3/extractor/mp4/i;->R:J

    return-void
.end method

.method private A(Landroidx/media3/container/d$b;)V
    .locals 17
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
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->f:Landroidx/media3/extractor/mp4/y;

    .line 7
    const/4 v10, 0x0

    .line 8
    const/4 v11, 0x1

    .line 9
    if-nez v2, :cond_0

    .line 11
    move v2, v11

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v2, v10

    .line 14
    :goto_0
    const-string v3, "Unexpected moov box."

    .line 16
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 19
    iget-object v2, v1, Landroidx/media3/container/d$b;->c2:Ljava/util/List;

    .line 21
    invoke-static {v2}, Landroidx/media3/extractor/mp4/i;->o(Ljava/util/List;)Landroidx/media3/common/DrmInitData;

    .line 24
    move-result-object v5

    .line 25
    const v2, 0x6d766578

    .line 28
    invoke-virtual {v1, v2}, Landroidx/media3/container/d$b;->d(I)Landroidx/media3/container/d$b;

    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    new-instance v12, Landroid/util/SparseArray;

    .line 37
    invoke-direct {v12}, Landroid/util/SparseArray;-><init>()V

    .line 40
    iget-object v3, v2, Landroidx/media3/container/d$b;->c2:Ljava/util/List;

    .line 42
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 45
    move-result v3

    .line 46
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 51
    move v4, v10

    .line 52
    :goto_1
    if-ge v4, v3, :cond_3

    .line 54
    iget-object v8, v2, Landroidx/media3/container/d$b;->c2:Ljava/util/List;

    .line 56
    invoke-interface {v8, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    move-result-object v8

    .line 60
    check-cast v8, Landroidx/media3/container/d$c;

    .line 62
    iget v9, v8, Landroidx/media3/container/d;->a:I

    .line 64
    const v13, 0x74726578

    .line 67
    if-ne v9, v13, :cond_1

    .line 69
    iget-object v8, v8, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 71
    invoke-static {v8}, Landroidx/media3/extractor/mp4/i;->N(Landroidx/media3/common/util/s0;)Landroid/util/Pair;

    .line 74
    move-result-object v8

    .line 75
    iget-object v9, v8, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 77
    check-cast v9, Ljava/lang/Integer;

    .line 79
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 82
    move-result v9

    .line 83
    iget-object v8, v8, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 85
    check-cast v8, Landroidx/media3/extractor/mp4/c;

    .line 87
    invoke-virtual {v12, v9, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 90
    goto :goto_2

    .line 91
    :cond_1
    const v13, 0x6d656864

    .line 94
    if-ne v9, v13, :cond_2

    .line 96
    iget-object v6, v8, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 98
    invoke-static {v6}, Landroidx/media3/extractor/mp4/i;->C(Landroidx/media3/common/util/s0;)J

    .line 101
    move-result-wide v6

    .line 102
    :cond_2
    :goto_2
    add-int/2addr v4, v11

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    const v2, 0x6d657461

    .line 107
    invoke-virtual {v1, v2}, Landroidx/media3/container/d$b;->d(I)Landroidx/media3/container/d$b;

    .line 110
    move-result-object v2

    .line 111
    const/4 v3, 0x0

    .line 112
    if-eqz v2, :cond_4

    .line 114
    invoke-static {v2}, Landroidx/media3/extractor/mp4/b;->u(Landroidx/media3/container/d$b;)Landroidx/media3/common/g1;

    .line 117
    move-result-object v2

    .line 118
    move-object v13, v2

    .line 119
    goto :goto_3

    .line 120
    :cond_4
    move-object v13, v3

    .line 121
    :goto_3
    new-instance v2, Landroidx/media3/extractor/k0;

    .line 123
    invoke-direct {v2}, Landroidx/media3/extractor/k0;-><init>()V

    .line 126
    const v4, 0x75647461

    .line 129
    invoke-virtual {v1, v4}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 132
    move-result-object v4

    .line 133
    if-eqz v4, :cond_5

    .line 135
    invoke-static {v4}, Landroidx/media3/extractor/mp4/b;->I(Landroidx/media3/container/d$c;)Landroidx/media3/common/g1;

    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v2, v3}, Landroidx/media3/extractor/k0;->e(Landroidx/media3/common/g1;)Z

    .line 142
    :cond_5
    move-object v14, v3

    .line 143
    new-instance v15, Landroidx/media3/common/g1;

    .line 145
    const v3, 0x6d766864

    .line 148
    invoke-virtual {v1, v3}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    iget-object v3, v3, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 157
    invoke-static {v3}, Landroidx/media3/extractor/mp4/b;->w(Landroidx/media3/common/util/s0;)Landroidx/media3/container/g;

    .line 160
    move-result-object v3

    .line 161
    new-array v4, v11, [Landroidx/media3/common/g1$a;

    .line 163
    aput-object v3, v4, v10

    .line 165
    invoke-direct {v15, v4}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 168
    iget v3, v0, Landroidx/media3/extractor/mp4/i;->e:I

    .line 170
    and-int/lit8 v3, v3, 0x10

    .line 172
    if-eqz v3, :cond_6

    .line 174
    move-wide v3, v6

    .line 175
    move v6, v11

    .line 176
    goto :goto_4

    .line 177
    :cond_6
    move-wide v3, v6

    .line 178
    move v6, v10

    .line 179
    :goto_4
    new-instance v8, Landroidx/media3/extractor/mp4/e;

    .line 181
    invoke-direct {v8, v0}, Landroidx/media3/extractor/mp4/e;-><init>(Landroidx/media3/extractor/mp4/i;)V

    .line 184
    const/4 v9, 0x0

    .line 185
    const/4 v7, 0x0

    .line 186
    invoke-static/range {v1 .. v9}, Landroidx/media3/extractor/mp4/b;->H(Landroidx/media3/container/d$b;Landroidx/media3/extractor/k0;JLandroidx/media3/common/DrmInitData;ZZLcom/google/common/base/t;Z)Ljava/util/List;

    .line 189
    move-result-object v1

    .line 190
    move-object v3, v1

    .line 191
    check-cast v3, Ljava/util/ArrayList;

    .line 193
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 196
    move-result v4

    .line 197
    iget-object v5, v0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 199
    invoke-virtual {v5}, Landroid/util/SparseArray;->size()I

    .line 202
    move-result v5

    .line 203
    if-nez v5, :cond_8

    .line 205
    invoke-static {v1}, Landroidx/media3/extractor/mp4/l;->b(Ljava/util/List;)Ljava/lang/String;

    .line 208
    move-result-object v1

    .line 209
    :goto_5
    if-ge v10, v4, :cond_7

    .line 211
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 214
    move-result-object v5

    .line 215
    check-cast v5, Landroidx/media3/extractor/mp4/b0;

    .line 217
    iget-object v6, v5, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 219
    iget-object v7, v0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    .line 221
    iget v8, v6, Landroidx/media3/extractor/mp4/y;->b:I

    .line 223
    invoke-interface {v7, v10, v8}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 226
    move-result-object v7

    .line 227
    iget-wide v8, v6, Landroidx/media3/extractor/mp4/y;->e:J

    .line 229
    invoke-interface {v7, v8, v9}, Landroidx/media3/extractor/a1;->c(J)V

    .line 232
    iget-object v8, v6, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 234
    invoke-virtual {v8}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 237
    move-result-object v8

    .line 238
    invoke-virtual {v8, v1}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 241
    iget v9, v6, Landroidx/media3/extractor/mp4/y;->b:I

    .line 243
    invoke-static {v9, v2, v8}, Landroidx/media3/extractor/mp4/k;->l(ILandroidx/media3/extractor/k0;Landroidx/media3/common/m0$b;)V

    .line 246
    iget v9, v6, Landroidx/media3/extractor/mp4/y;->b:I

    .line 248
    move/from16 v16, v11

    .line 250
    iget-object v11, v6, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 252
    iget-object v11, v11, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 254
    move-object/from16 p1, v1

    .line 256
    filled-new-array {v14, v15}, [Landroidx/media3/common/g1;

    .line 259
    move-result-object v1

    .line 260
    invoke-static {v9, v13, v8, v11, v1}, Landroidx/media3/extractor/mp4/k;->m(ILandroidx/media3/common/g1;Landroidx/media3/common/m0$b;Landroidx/media3/common/g1;[Landroidx/media3/common/g1;)V

    .line 263
    new-instance v1, Landroidx/media3/extractor/mp4/i$c;

    .line 265
    iget v9, v6, Landroidx/media3/extractor/mp4/y;->a:I

    .line 267
    invoke-direct {v0, v12, v9}, Landroidx/media3/extractor/mp4/i;->n(Landroid/util/SparseArray;I)Landroidx/media3/extractor/mp4/c;

    .line 270
    move-result-object v9

    .line 271
    invoke-virtual {v8}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 274
    move-result-object v8

    .line 275
    invoke-direct {v1, v7, v5, v9, v8}, Landroidx/media3/extractor/mp4/i$c;-><init>(Landroidx/media3/extractor/a1;Landroidx/media3/extractor/mp4/b0;Landroidx/media3/extractor/mp4/c;Landroidx/media3/common/m0;)V

    .line 278
    iget-object v5, v0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 280
    iget v7, v6, Landroidx/media3/extractor/mp4/y;->a:I

    .line 282
    invoke-virtual {v5, v7, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 285
    iget-wide v7, v0, Landroidx/media3/extractor/mp4/i;->E:J

    .line 287
    iget-wide v5, v6, Landroidx/media3/extractor/mp4/y;->e:J

    .line 289
    invoke-static {v7, v8, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 292
    move-result-wide v5

    .line 293
    iput-wide v5, v0, Landroidx/media3/extractor/mp4/i;->E:J

    .line 295
    add-int/lit8 v10, v10, 0x1

    .line 297
    move-object/from16 v1, p1

    .line 299
    move/from16 v11, v16

    .line 301
    goto :goto_5

    .line 302
    :cond_7
    iget-object v1, v0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    .line 304
    invoke-interface {v1}, Landroidx/media3/extractor/u;->o()V

    .line 307
    return-void

    .line 308
    :cond_8
    move/from16 v16, v11

    .line 310
    iget-object v1, v0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 312
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 315
    move-result v1

    .line 316
    if-ne v1, v4, :cond_9

    .line 318
    move/from16 v1, v16

    .line 320
    goto :goto_6

    .line 321
    :cond_9
    move v1, v10

    .line 322
    :goto_6
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 325
    :goto_7
    if-ge v10, v4, :cond_a

    .line 327
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 330
    move-result-object v1

    .line 331
    check-cast v1, Landroidx/media3/extractor/mp4/b0;

    .line 333
    iget-object v2, v1, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 335
    iget-object v5, v0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 337
    iget v6, v2, Landroidx/media3/extractor/mp4/y;->a:I

    .line 339
    invoke-virtual {v5, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 342
    move-result-object v5

    .line 343
    check-cast v5, Landroidx/media3/extractor/mp4/i$c;

    .line 345
    iget v2, v2, Landroidx/media3/extractor/mp4/y;->a:I

    .line 347
    invoke-direct {v0, v12, v2}, Landroidx/media3/extractor/mp4/i;->n(Landroid/util/SparseArray;I)Landroidx/media3/extractor/mp4/c;

    .line 350
    move-result-object v2

    .line 351
    invoke-virtual {v5, v1, v2}, Landroidx/media3/extractor/mp4/i$c;->j(Landroidx/media3/extractor/mp4/b0;Landroidx/media3/extractor/mp4/c;)V

    .line 354
    add-int/lit8 v10, v10, 0x1

    .line 356
    goto :goto_7

    .line 357
    :cond_a
    return-void
.end method

.method private B(J)V
    .locals 11

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->r:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 9
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->r:Ljava/util/ArrayDeque;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/extractor/mp4/i$b;

    .line 17
    iget v1, p0, Landroidx/media3/extractor/mp4/i;->C:I

    .line 19
    iget v2, v0, Landroidx/media3/extractor/mp4/i$b;->c:I

    .line 21
    sub-int/2addr v1, v2

    .line 22
    iput v1, p0, Landroidx/media3/extractor/mp4/i;->C:I

    .line 24
    iget-wide v1, v0, Landroidx/media3/extractor/mp4/i$b;->a:J

    .line 26
    iget-boolean v3, v0, Landroidx/media3/extractor/mp4/i$b;->b:Z

    .line 28
    if-eqz v3, :cond_1

    .line 30
    add-long/2addr v1, p1

    .line 31
    :cond_1
    iget-object v3, p0, Landroidx/media3/extractor/mp4/i;->n:Landroidx/media3/common/util/c1;

    .line 33
    if-eqz v3, :cond_2

    .line 35
    invoke-virtual {v3, v1, v2}, Landroidx/media3/common/util/c1;->a(J)J

    .line 38
    move-result-wide v1

    .line 39
    :cond_2
    move-wide v4, v1

    .line 40
    iget-object v1, p0, Landroidx/media3/extractor/mp4/i;->N:[Landroidx/media3/extractor/a1;

    .line 42
    array-length v2, v1

    .line 43
    const/4 v3, 0x0

    .line 44
    move v10, v3

    .line 45
    :goto_0
    if-ge v10, v2, :cond_0

    .line 47
    aget-object v3, v1, v10

    .line 49
    iget v7, v0, Landroidx/media3/extractor/mp4/i$b;->c:I

    .line 51
    iget v8, p0, Landroidx/media3/extractor/mp4/i;->C:I

    .line 53
    const/4 v9, 0x0

    .line 54
    const/4 v6, 0x1

    .line 55
    invoke-interface/range {v3 .. v9}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 58
    add-int/lit8 v10, v10, 0x1

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    return-void
.end method

.method private static C(Landroidx/media3/common/util/s0;)J
    .locals 2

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
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 19
    move-result-wide v0

    .line 20
    return-wide v0

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->b0()J

    .line 24
    move-result-wide v0

    .line 25
    return-wide v0
.end method

.method private static D(Landroidx/media3/container/d$b;Landroid/util/SparseArray;ZI[B)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/container/d$b;",
            "Landroid/util/SparseArray<",
            "Landroidx/media3/extractor/mp4/i$c;",
            ">;ZI[B)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/container/d$b;->d2:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_1

    .line 10
    iget-object v2, p0, Landroidx/media3/container/d$b;->d2:Ljava/util/List;

    .line 12
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Landroidx/media3/container/d$b;

    .line 18
    iget v3, v2, Landroidx/media3/container/d;->a:I

    .line 20
    const v4, 0x74726166

    .line 23
    if-ne v3, v4, :cond_0

    .line 25
    invoke-static {v2, p1, p2, p3, p4}, Landroidx/media3/extractor/mp4/i;->M(Landroidx/media3/container/d$b;Landroid/util/SparseArray;ZI[B)V

    .line 28
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-void
.end method

.method private static E(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/mp4/a0;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 9
    move-result v1

    .line 10
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b;->p(I)I

    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x1

    .line 15
    and-int/2addr v2, v3

    .line 16
    if-ne v2, v3, :cond_0

    .line 18
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->Y()I

    .line 24
    move-result v0

    .line 25
    if-ne v0, v3, :cond_2

    .line 27
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 30
    move-result v0

    .line 31
    iget-wide v1, p1, Landroidx/media3/extractor/mp4/a0;->d:J

    .line 33
    if-nez v0, :cond_1

    .line 35
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 38
    move-result-wide v3

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->b0()J

    .line 43
    move-result-wide v3

    .line 44
    :goto_0
    add-long/2addr v1, v3

    .line 45
    iput-wide v1, p1, Landroidx/media3/extractor/mp4/a0;->d:J

    .line 47
    return-void

    .line 48
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 50
    const-string p1, "Unexpected saio entry count: "

    .line 52
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    move-result-object p0

    .line 62
    const/4 p1, 0x0

    .line 63
    invoke-static {p0, p1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 66
    move-result-object p0

    .line 67
    throw p0
.end method

.method private static F(Landroidx/media3/extractor/mp4/z;Landroidx/media3/common/util/s0;Landroidx/media3/extractor/mp4/a0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/extractor/mp4/z;->d:I

    .line 3
    const/16 v0, 0x8

    .line 5
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 8
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->B()I

    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b;->p(I)I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    and-int/2addr v1, v2

    .line 18
    if-ne v1, v2, :cond_0

    .line 20
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 23
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 26
    move-result v0

    .line 27
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->Y()I

    .line 30
    move-result v1

    .line 31
    iget v3, p2, Landroidx/media3/extractor/mp4/a0;->f:I

    .line 33
    if-gt v1, v3, :cond_6

    .line 35
    const/4 v3, 0x0

    .line 36
    if-nez v0, :cond_2

    .line 38
    iget-object v0, p2, Landroidx/media3/extractor/mp4/a0;->m:[Z

    .line 40
    move v4, v3

    .line 41
    move v5, v4

    .line 42
    :goto_0
    if-ge v4, v1, :cond_4

    .line 44
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 47
    move-result v6

    .line 48
    add-int/2addr v5, v6

    .line 49
    if-le v6, p0, :cond_1

    .line 51
    move v6, v2

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move v6, v3

    .line 54
    :goto_1
    aput-boolean v6, v0, v4

    .line 56
    add-int/lit8 v4, v4, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    if-le v0, p0, :cond_3

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move v2, v3

    .line 63
    :goto_2
    mul-int v5, v0, v1

    .line 65
    iget-object p0, p2, Landroidx/media3/extractor/mp4/a0;->m:[Z

    .line 67
    invoke-static {p0, v3, v1, v2}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 70
    :cond_4
    iget-object p0, p2, Landroidx/media3/extractor/mp4/a0;->m:[Z

    .line 72
    iget p1, p2, Landroidx/media3/extractor/mp4/a0;->f:I

    .line 74
    invoke-static {p0, v1, p1, v3}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 77
    if-lez v5, :cond_5

    .line 79
    invoke-virtual {p2, v5}, Landroidx/media3/extractor/mp4/a0;->d(I)V

    .line 82
    :cond_5
    return-void

    .line 83
    :cond_6
    const-string p0, "Saiz sample count "

    .line 85
    const-string p1, " is greater than fragment sample count"

    .line 87
    invoke-static {p0, v1, p1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    move-result-object p0

    .line 91
    iget p1, p2, Landroidx/media3/extractor/mp4/a0;->f:I

    .line 93
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    move-result-object p0

    .line 100
    const/4 p1, 0x0

    .line 101
    invoke-static {p0, p1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 104
    move-result-object p0

    .line 105
    throw p0
.end method

.method private static G(Landroidx/media3/container/d$b;Ljava/lang/String;Landroidx/media3/extractor/mp4/a0;)V
    .locals 17
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    move-object v5, v2

    .line 8
    move-object v6, v5

    .line 9
    move v4, v3

    .line 10
    :goto_0
    iget-object v7, v0, Landroidx/media3/container/d$b;->c2:Ljava/util/List;

    .line 12
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 15
    move-result v7

    .line 16
    if-ge v4, v7, :cond_2

    .line 18
    iget-object v7, v0, Landroidx/media3/container/d$b;->c2:Ljava/util/List;

    .line 20
    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v7

    .line 24
    check-cast v7, Landroidx/media3/container/d$c;

    .line 26
    iget-object v8, v7, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 28
    iget v7, v7, Landroidx/media3/container/d;->a:I

    .line 30
    const v9, 0x73626770

    .line 33
    const v10, 0x73656967

    .line 36
    const/16 v11, 0xc

    .line 38
    if-ne v7, v9, :cond_0

    .line 40
    invoke-virtual {v8, v11}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 43
    invoke-virtual {v8}, Landroidx/media3/common/util/s0;->B()I

    .line 46
    move-result v7

    .line 47
    if-ne v7, v10, :cond_1

    .line 49
    move-object v5, v8

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    const v9, 0x73677064

    .line 54
    if-ne v7, v9, :cond_1

    .line 56
    invoke-virtual {v8, v11}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 59
    invoke-virtual {v8}, Landroidx/media3/common/util/s0;->B()I

    .line 62
    move-result v7

    .line 63
    if-ne v7, v10, :cond_1

    .line 65
    move-object v6, v8

    .line 66
    :cond_1
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    if-eqz v5, :cond_d

    .line 71
    if-nez v6, :cond_3

    .line 73
    goto/16 :goto_4

    .line 75
    :cond_3
    const/16 v0, 0x8

    .line 77
    invoke-virtual {v5, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 80
    invoke-virtual {v5}, Landroidx/media3/common/util/s0;->B()I

    .line 83
    move-result v4

    .line 84
    invoke-static {v4}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 87
    move-result v4

    .line 88
    const/4 v7, 0x4

    .line 89
    invoke-virtual {v5, v7}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 92
    const/4 v8, 0x1

    .line 93
    if-ne v4, v8, :cond_4

    .line 95
    invoke-virtual {v5, v7}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 98
    :cond_4
    invoke-virtual {v5}, Landroidx/media3/common/util/s0;->B()I

    .line 101
    move-result v4

    .line 102
    if-ne v4, v8, :cond_c

    .line 104
    invoke-virtual {v6, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 107
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->B()I

    .line 110
    move-result v0

    .line 111
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 114
    move-result v0

    .line 115
    invoke-virtual {v6, v7}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 118
    if-ne v0, v8, :cond_6

    .line 120
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->W()J

    .line 123
    move-result-wide v4

    .line 124
    const-wide/16 v9, 0x0

    .line 126
    cmp-long v0, v4, v9

    .line 128
    if-eqz v0, :cond_5

    .line 130
    goto :goto_2

    .line 131
    :cond_5
    const-string v0, "Variable length description in sgpd found (unsupported)"

    .line 133
    invoke-static {v0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 136
    move-result-object v0

    .line 137
    throw v0

    .line 138
    :cond_6
    const/4 v4, 0x2

    .line 139
    if-lt v0, v4, :cond_7

    .line 141
    invoke-virtual {v6, v7}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 144
    :cond_7
    :goto_2
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->W()J

    .line 147
    move-result-wide v4

    .line 148
    const-wide/16 v9, 0x1

    .line 150
    cmp-long v0, v4, v9

    .line 152
    if-nez v0, :cond_b

    .line 154
    invoke-virtual {v6, v8}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 157
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->U()I

    .line 160
    move-result v0

    .line 161
    and-int/lit16 v4, v0, 0xf0

    .line 163
    shr-int/lit8 v14, v4, 0x4

    .line 165
    and-int/lit8 v15, v0, 0xf

    .line 167
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->U()I

    .line 170
    move-result v0

    .line 171
    if-ne v0, v8, :cond_8

    .line 173
    move v10, v8

    .line 174
    goto :goto_3

    .line 175
    :cond_8
    move v10, v3

    .line 176
    :goto_3
    if-nez v10, :cond_9

    .line 178
    goto :goto_4

    .line 179
    :cond_9
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->U()I

    .line 182
    move-result v12

    .line 183
    const/16 v0, 0x10

    .line 185
    new-array v13, v0, [B

    .line 187
    invoke-virtual {v6, v13, v3, v0}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 190
    if-nez v12, :cond_a

    .line 192
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->U()I

    .line 195
    move-result v0

    .line 196
    new-array v2, v0, [B

    .line 198
    invoke-virtual {v6, v2, v3, v0}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 201
    :cond_a
    move-object/from16 v16, v2

    .line 203
    iput-boolean v8, v1, Landroidx/media3/extractor/mp4/a0;->l:Z

    .line 205
    new-instance v9, Landroidx/media3/extractor/mp4/z;

    .line 207
    move-object/from16 v11, p1

    .line 209
    invoke-direct/range {v9 .. v16}, Landroidx/media3/extractor/mp4/z;-><init>(ZLjava/lang/String;I[BII[B)V

    .line 212
    iput-object v9, v1, Landroidx/media3/extractor/mp4/a0;->n:Landroidx/media3/extractor/mp4/z;

    .line 214
    return-void

    .line 215
    :cond_b
    const-string v0, "Entry count in sgpd != 1 (unsupported)."

    .line 217
    invoke-static {v0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 220
    move-result-object v0

    .line 221
    throw v0

    .line 222
    :cond_c
    const-string v0, "Entry count in sbgp != 1 (unsupported)."

    .line 224
    invoke-static {v0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 227
    move-result-object v0

    .line 228
    throw v0

    .line 229
    :cond_d
    :goto_4
    return-void
.end method

.method private static H(Landroidx/media3/common/util/s0;ILandroidx/media3/extractor/mp4/a0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x8

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 9
    move-result p1

    .line 10
    invoke-static {p1}, Landroidx/media3/extractor/mp4/b;->p(I)I

    .line 13
    move-result p1

    .line 14
    and-int/lit8 v0, p1, 0x1

    .line 16
    if-nez v0, :cond_3

    .line 18
    and-int/lit8 p1, p1, 0x2

    .line 20
    const/4 v0, 0x0

    .line 21
    if-eqz p1, :cond_0

    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move p1, v0

    .line 26
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->Y()I

    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 32
    iget-object p0, p2, Landroidx/media3/extractor/mp4/a0;->m:[Z

    .line 34
    iget p1, p2, Landroidx/media3/extractor/mp4/a0;->f:I

    .line 36
    invoke-static {p0, v0, p1, v0}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 39
    return-void

    .line 40
    :cond_1
    iget v2, p2, Landroidx/media3/extractor/mp4/a0;->f:I

    .line 42
    if-ne v1, v2, :cond_2

    .line 44
    iget-object v2, p2, Landroidx/media3/extractor/mp4/a0;->m:[Z

    .line 46
    invoke-static {v2, v0, v1, p1}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 49
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 52
    move-result p1

    .line 53
    invoke-virtual {p2, p1}, Landroidx/media3/extractor/mp4/a0;->d(I)V

    .line 56
    invoke-virtual {p2, p0}, Landroidx/media3/extractor/mp4/a0;->a(Landroidx/media3/common/util/s0;)V

    .line 59
    return-void

    .line 60
    :cond_2
    const-string p0, "Senc sample count "

    .line 62
    const-string p1, " is different from fragment sample count"

    .line 64
    invoke-static {p0, v1, p1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    move-result-object p0

    .line 68
    iget p1, p2, Landroidx/media3/extractor/mp4/a0;->f:I

    .line 70
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    move-result-object p0

    .line 77
    const/4 p1, 0x0

    .line 78
    invoke-static {p0, p1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 81
    move-result-object p0

    .line 82
    throw p0

    .line 83
    :cond_3
    const-string p0, "Overriding TrackEncryptionBox parameters is unsupported."

    .line 85
    invoke-static {p0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 88
    move-result-object p0

    .line 89
    throw p0
.end method

.method private static I(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/mp4/a0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, p1}, Landroidx/media3/extractor/mp4/i;->H(Landroidx/media3/common/util/s0;ILandroidx/media3/extractor/mp4/a0;)V

    .line 5
    return-void
.end method

.method private static J(Landroidx/media3/common/util/s0;J)Landroid/util/Pair;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            "J)",
            "Landroid/util/Pair<",
            "Ljava/lang/Long;",
            "Landroidx/media3/extractor/g;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/16 v1, 0x8

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 8
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x4

    .line 17
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 20
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    .line 23
    move-result-wide v7

    .line 24
    if-nez v1, :cond_0

    .line 26
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    .line 29
    move-result-wide v3

    .line 30
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    .line 33
    move-result-wide v5

    .line 34
    :goto_0
    add-long v5, v5, p1

    .line 36
    move-wide v10, v5

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->b0()J

    .line 41
    move-result-wide v3

    .line 42
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->b0()J

    .line 45
    move-result-wide v5

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    sget-object v9, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 49
    const-wide/32 v5, 0xf4240

    .line 52
    invoke-static/range {v3 .. v9}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 55
    move-result-wide v12

    .line 56
    const/4 v1, 0x2

    .line 57
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 60
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 63
    move-result v1

    .line 64
    new-array v14, v1, [I

    .line 66
    new-array v15, v1, [J

    .line 68
    new-array v5, v1, [J

    .line 70
    new-array v6, v1, [J

    .line 72
    const/4 v9, 0x0

    .line 73
    move-wide/from16 v16, v10

    .line 75
    move-wide/from16 v18, v12

    .line 77
    move v10, v9

    .line 78
    :goto_2
    if-ge v10, v1, :cond_2

    .line 80
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 83
    move-result v9

    .line 84
    const/high16 v11, -0x80000000

    .line 86
    and-int/2addr v11, v9

    .line 87
    if-nez v11, :cond_1

    .line 89
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    .line 92
    move-result-wide v20

    .line 93
    const v11, 0x7fffffff

    .line 96
    and-int/2addr v9, v11

    .line 97
    aput v9, v14, v10

    .line 99
    aput-wide v16, v15, v10

    .line 101
    aput-wide v18, v6, v10

    .line 103
    add-long v3, v3, v20

    .line 105
    sget-object v9, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 107
    move-object v11, v5

    .line 108
    move-object/from16 v18, v6

    .line 110
    const-wide/32 v5, 0xf4240

    .line 113
    move-object/from16 v2, v18

    .line 115
    invoke-static/range {v3 .. v9}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 118
    move-result-wide v5

    .line 119
    aget-wide v19, v2, v10

    .line 121
    sub-long v19, v5, v19

    .line 123
    aput-wide v19, v11, v10

    .line 125
    const/4 v9, 0x4

    .line 126
    invoke-virtual {v0, v9}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 129
    aget v9, v14, v10

    .line 131
    move/from16 p1, v1

    .line 133
    int-to-long v0, v9

    .line 134
    add-long v16, v16, v0

    .line 136
    add-int/lit8 v10, v10, 0x1

    .line 138
    move-object/from16 v0, p0

    .line 140
    move/from16 v1, p1

    .line 142
    move-wide/from16 v18, v5

    .line 144
    move-object v5, v11

    .line 145
    move-object v6, v2

    .line 146
    const/4 v2, 0x4

    .line 147
    goto :goto_2

    .line 148
    :cond_1
    const-string v0, "Unhandled indirect reference"

    .line 150
    const/4 v1, 0x0

    .line 151
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 154
    move-result-object v0

    .line 155
    throw v0

    .line 156
    :cond_2
    move-object v11, v5

    .line 157
    move-object v2, v6

    .line 158
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 161
    move-result-object v0

    .line 162
    new-instance v1, Landroidx/media3/extractor/g;

    .line 164
    invoke-direct {v1, v14, v15, v11, v2}, Landroidx/media3/extractor/g;-><init>([I[J[J[J)V

    .line 167
    invoke-static {v0, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 170
    move-result-object v0

    .line 171
    return-object v0
.end method

.method private static K(Landroidx/media3/common/util/s0;)J
    .locals 2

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
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->b0()J

    .line 20
    move-result-wide v0

    .line 21
    return-wide v0

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 25
    move-result-wide v0

    .line 26
    return-wide v0
.end method

.method private static L(Landroidx/media3/common/util/s0;Landroid/util/SparseArray;Z)Landroidx/media3/extractor/mp4/i$c;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            "Landroid/util/SparseArray<",
            "Landroidx/media3/extractor/mp4/i$c;",
            ">;Z)",
            "Landroidx/media3/extractor/mp4/i$c;"
        }
    .end annotation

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
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->p(I)I

    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 17
    move-result v1

    .line 18
    if-eqz p2, :cond_0

    .line 20
    const/4 p2, 0x0

    .line 21
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    :goto_0
    check-cast p1, Landroidx/media3/extractor/mp4/i$c;

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    if-nez p1, :cond_1

    .line 35
    const/4 p0, 0x0

    .line 36
    return-object p0

    .line 37
    :cond_1
    and-int/lit8 p2, v0, 0x1

    .line 39
    if-eqz p2, :cond_2

    .line 41
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->b0()J

    .line 44
    move-result-wide v1

    .line 45
    iget-object p2, p1, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 47
    iput-wide v1, p2, Landroidx/media3/extractor/mp4/a0;->c:J

    .line 49
    iput-wide v1, p2, Landroidx/media3/extractor/mp4/a0;->d:J

    .line 51
    :cond_2
    iget-object p2, p1, Landroidx/media3/extractor/mp4/i$c;->e:Landroidx/media3/extractor/mp4/c;

    .line 53
    and-int/lit8 v1, v0, 0x2

    .line 55
    if-eqz v1, :cond_3

    .line 57
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 60
    move-result v1

    .line 61
    add-int/lit8 v1, v1, -0x1

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    iget v1, p2, Landroidx/media3/extractor/mp4/c;->a:I

    .line 66
    :goto_2
    and-int/lit8 v2, v0, 0x8

    .line 68
    if-eqz v2, :cond_4

    .line 70
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 73
    move-result v2

    .line 74
    goto :goto_3

    .line 75
    :cond_4
    iget v2, p2, Landroidx/media3/extractor/mp4/c;->b:I

    .line 77
    :goto_3
    and-int/lit8 v3, v0, 0x10

    .line 79
    if-eqz v3, :cond_5

    .line 81
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 84
    move-result v3

    .line 85
    goto :goto_4

    .line 86
    :cond_5
    iget v3, p2, Landroidx/media3/extractor/mp4/c;->c:I

    .line 88
    :goto_4
    and-int/lit8 v0, v0, 0x20

    .line 90
    if-eqz v0, :cond_6

    .line 92
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 95
    move-result p0

    .line 96
    goto :goto_5

    .line 97
    :cond_6
    iget p0, p2, Landroidx/media3/extractor/mp4/c;->d:I

    .line 99
    :goto_5
    iget-object p2, p1, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 101
    new-instance v0, Landroidx/media3/extractor/mp4/c;

    .line 103
    invoke-direct {v0, v1, v2, v3, p0}, Landroidx/media3/extractor/mp4/c;-><init>(IIII)V

    .line 106
    iput-object v0, p2, Landroidx/media3/extractor/mp4/a0;->a:Landroidx/media3/extractor/mp4/c;

    .line 108
    return-object p1
.end method

.method private static M(Landroidx/media3/container/d$b;Landroid/util/SparseArray;ZI[B)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/container/d$b;",
            "Landroid/util/SparseArray<",
            "Landroidx/media3/extractor/mp4/i$c;",
            ">;ZI[B)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x74666864

    .line 4
    invoke-virtual {p0, v0}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object v0, v0, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 13
    invoke-static {v0, p1, p2}, Landroidx/media3/extractor/mp4/i;->L(Landroidx/media3/common/util/s0;Landroid/util/SparseArray;Z)Landroidx/media3/extractor/mp4/i$c;

    .line 16
    move-result-object p1

    .line 17
    if-nez p1, :cond_0

    .line 19
    goto/16 :goto_3

    .line 21
    :cond_0
    iget-object p2, p1, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 23
    iget-wide v0, p2, Landroidx/media3/extractor/mp4/a0;->q:J

    .line 25
    iget-boolean v2, p2, Landroidx/media3/extractor/mp4/a0;->r:Z

    .line 27
    invoke-virtual {p1}, Landroidx/media3/extractor/mp4/i$c;->k()V

    .line 30
    const/4 v3, 0x1

    .line 31
    invoke-static {p1, v3}, Landroidx/media3/extractor/mp4/i$c;->b(Landroidx/media3/extractor/mp4/i$c;Z)Z

    .line 34
    const v4, 0x74666474

    .line 37
    invoke-virtual {p0, v4}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 40
    move-result-object v4

    .line 41
    if-eqz v4, :cond_1

    .line 43
    and-int/lit8 v5, p3, 0x2

    .line 45
    if-nez v5, :cond_1

    .line 47
    iget-object v0, v4, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 49
    invoke-static {v0}, Landroidx/media3/extractor/mp4/i;->K(Landroidx/media3/common/util/s0;)J

    .line 52
    move-result-wide v0

    .line 53
    iput-wide v0, p2, Landroidx/media3/extractor/mp4/a0;->q:J

    .line 55
    iput-boolean v3, p2, Landroidx/media3/extractor/mp4/a0;->r:Z

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iput-wide v0, p2, Landroidx/media3/extractor/mp4/a0;->q:J

    .line 60
    iput-boolean v2, p2, Landroidx/media3/extractor/mp4/a0;->r:Z

    .line 62
    :goto_0
    invoke-static {p0, p1, p3}, Landroidx/media3/extractor/mp4/i;->P(Landroidx/media3/container/d$b;Landroidx/media3/extractor/mp4/i$c;I)V

    .line 65
    iget-object p1, p1, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 67
    iget-object p1, p1, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 69
    iget-object p3, p2, Landroidx/media3/extractor/mp4/a0;->a:Landroidx/media3/extractor/mp4/c;

    .line 71
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    iget p3, p3, Landroidx/media3/extractor/mp4/c;->a:I

    .line 76
    invoke-virtual {p1, p3}, Landroidx/media3/extractor/mp4/y;->c(I)Landroidx/media3/extractor/mp4/z;

    .line 79
    move-result-object p1

    .line 80
    const p3, 0x7361697a

    .line 83
    invoke-virtual {p0, p3}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 86
    move-result-object p3

    .line 87
    if-eqz p3, :cond_2

    .line 89
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    iget-object p3, p3, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 94
    invoke-static {p1, p3, p2}, Landroidx/media3/extractor/mp4/i;->F(Landroidx/media3/extractor/mp4/z;Landroidx/media3/common/util/s0;Landroidx/media3/extractor/mp4/a0;)V

    .line 97
    :cond_2
    const p3, 0x7361696f

    .line 100
    invoke-virtual {p0, p3}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 103
    move-result-object p3

    .line 104
    if-eqz p3, :cond_3

    .line 106
    iget-object p3, p3, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 108
    invoke-static {p3, p2}, Landroidx/media3/extractor/mp4/i;->E(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/mp4/a0;)V

    .line 111
    :cond_3
    const p3, 0x73656e63

    .line 114
    invoke-virtual {p0, p3}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 117
    move-result-object p3

    .line 118
    const/4 v0, 0x0

    .line 119
    if-eqz p3, :cond_4

    .line 121
    iget-object p3, p3, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 123
    invoke-static {p3, v0, p2}, Landroidx/media3/extractor/mp4/i;->H(Landroidx/media3/common/util/s0;ILandroidx/media3/extractor/mp4/a0;)V

    .line 126
    :cond_4
    if-eqz p1, :cond_5

    .line 128
    iget-object p1, p1, Landroidx/media3/extractor/mp4/z;->b:Ljava/lang/String;

    .line 130
    goto :goto_1

    .line 131
    :cond_5
    const/4 p1, 0x0

    .line 132
    :goto_1
    invoke-static {p0, p1, p2}, Landroidx/media3/extractor/mp4/i;->G(Landroidx/media3/container/d$b;Ljava/lang/String;Landroidx/media3/extractor/mp4/a0;)V

    .line 135
    iget-object p1, p0, Landroidx/media3/container/d$b;->c2:Ljava/util/List;

    .line 137
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 140
    move-result p1

    .line 141
    :goto_2
    if-ge v0, p1, :cond_7

    .line 143
    iget-object p3, p0, Landroidx/media3/container/d$b;->c2:Ljava/util/List;

    .line 145
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 148
    move-result-object p3

    .line 149
    check-cast p3, Landroidx/media3/container/d$c;

    .line 151
    iget v1, p3, Landroidx/media3/container/d;->a:I

    .line 153
    const v2, 0x75756964

    .line 156
    if-ne v1, v2, :cond_6

    .line 158
    iget-object p3, p3, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 160
    invoke-static {p3, p2, p4}, Landroidx/media3/extractor/mp4/i;->Q(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/mp4/a0;[B)V

    .line 163
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 165
    goto :goto_2

    .line 166
    :cond_7
    :goto_3
    return-void
.end method

.method private static N(Landroidx/media3/common/util/s0;)Landroid/util/Pair;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Landroidx/media3/extractor/mp4/c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xc

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 13
    move-result v1

    .line 14
    add-int/lit8 v1, v1, -0x1

    .line 16
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 19
    move-result v2

    .line 20
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 23
    move-result v3

    .line 24
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 27
    move-result p0

    .line 28
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    move-result-object v0

    .line 32
    new-instance v4, Landroidx/media3/extractor/mp4/c;

    .line 34
    invoke-direct {v4, v1, v2, v3, p0}, Landroidx/media3/extractor/mp4/c;-><init>(IIII)V

    .line 37
    invoke-static {v0, v4}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method private static O(Landroidx/media3/extractor/mp4/i$c;IILandroidx/media3/common/util/s0;I)I
    .locals 29
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/16 v1, 0x8

    .line 5
    move-object/from16 v2, p3

    .line 7
    invoke-virtual {v2, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 10
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->B()I

    .line 13
    move-result v1

    .line 14
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b;->p(I)I

    .line 17
    move-result v1

    .line 18
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 20
    iget-object v3, v3, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 22
    iget-object v4, v0, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 24
    iget-object v5, v4, Landroidx/media3/extractor/mp4/a0;->a:Landroidx/media3/extractor/mp4/c;

    .line 26
    iget-object v6, v4, Landroidx/media3/extractor/mp4/a0;->h:[I

    .line 28
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->Y()I

    .line 31
    move-result v7

    .line 32
    aput v7, v6, p1

    .line 34
    iget-object v6, v4, Landroidx/media3/extractor/mp4/a0;->g:[J

    .line 36
    iget-wide v7, v4, Landroidx/media3/extractor/mp4/a0;->c:J

    .line 38
    aput-wide v7, v6, p1

    .line 40
    and-int/lit8 v9, v1, 0x1

    .line 42
    if-eqz v9, :cond_0

    .line 44
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->B()I

    .line 47
    move-result v9

    .line 48
    int-to-long v9, v9

    .line 49
    add-long/2addr v7, v9

    .line 50
    aput-wide v7, v6, p1

    .line 52
    :cond_0
    and-int/lit8 v6, v1, 0x4

    .line 54
    const/4 v7, 0x0

    .line 55
    if-eqz v6, :cond_1

    .line 57
    const/4 v6, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    move v6, v7

    .line 60
    :goto_0
    iget v9, v5, Landroidx/media3/extractor/mp4/c;->d:I

    .line 62
    if-eqz v6, :cond_2

    .line 64
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->B()I

    .line 67
    move-result v9

    .line 68
    :cond_2
    and-int/lit16 v10, v1, 0x100

    .line 70
    if-eqz v10, :cond_3

    .line 72
    const/4 v10, 0x1

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    move v10, v7

    .line 75
    :goto_1
    and-int/lit16 v11, v1, 0x200

    .line 77
    if-eqz v11, :cond_4

    .line 79
    const/4 v11, 0x1

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    move v11, v7

    .line 82
    :goto_2
    and-int/lit16 v12, v1, 0x400

    .line 84
    if-eqz v12, :cond_5

    .line 86
    const/4 v12, 0x1

    .line 87
    goto :goto_3

    .line 88
    :cond_5
    move v12, v7

    .line 89
    :goto_3
    and-int/lit16 v1, v1, 0x800

    .line 91
    if-eqz v1, :cond_6

    .line 93
    const/4 v1, 0x1

    .line 94
    goto :goto_4

    .line 95
    :cond_6
    move v1, v7

    .line 96
    :goto_4
    invoke-static {v3}, Landroidx/media3/extractor/mp4/i;->s(Landroidx/media3/extractor/mp4/y;)Z

    .line 99
    move-result v13

    .line 100
    if-eqz v13, :cond_7

    .line 102
    iget-object v13, v3, Landroidx/media3/extractor/mp4/y;->j:[J

    .line 104
    aget-wide v14, v13, v7

    .line 106
    goto :goto_5

    .line 107
    :cond_7
    const-wide/16 v14, 0x0

    .line 109
    :goto_5
    iget-object v13, v4, Landroidx/media3/extractor/mp4/a0;->i:[I

    .line 111
    iget-object v7, v4, Landroidx/media3/extractor/mp4/a0;->j:[J

    .line 113
    const/16 v16, 0x1

    .line 115
    iget-object v8, v4, Landroidx/media3/extractor/mp4/a0;->k:[Z

    .line 117
    move/from16 v17, v1

    .line 119
    iget v1, v3, Landroidx/media3/extractor/mp4/y;->b:I

    .line 121
    const/4 v2, 0x2

    .line 122
    if-ne v1, v2, :cond_8

    .line 124
    and-int/lit8 v1, p2, 0x1

    .line 126
    if-eqz v1, :cond_8

    .line 128
    move/from16 v1, v16

    .line 130
    goto :goto_6

    .line 131
    :cond_8
    const/4 v1, 0x0

    .line 132
    :goto_6
    iget-object v2, v4, Landroidx/media3/extractor/mp4/a0;->h:[I

    .line 134
    aget v2, v2, p1

    .line 136
    add-int v2, p4, v2

    .line 138
    move/from16 v25, v6

    .line 140
    move-object/from16 v26, v7

    .line 142
    iget-wide v6, v3, Landroidx/media3/extractor/mp4/y;->c:J

    .line 144
    move-wide/from16 v22, v6

    .line 146
    iget-wide v6, v4, Landroidx/media3/extractor/mp4/a0;->q:J

    .line 148
    move/from16 v3, p4

    .line 150
    :goto_7
    if-ge v3, v2, :cond_11

    .line 152
    if-eqz v10, :cond_9

    .line 154
    invoke-virtual/range {p3 .. p3}, Landroidx/media3/common/util/s0;->B()I

    .line 157
    move-result v18

    .line 158
    move/from16 p2, v1

    .line 160
    move/from16 v1, v18

    .line 162
    goto :goto_8

    .line 163
    :cond_9
    move/from16 p2, v1

    .line 165
    iget v1, v5, Landroidx/media3/extractor/mp4/c;->b:I

    .line 167
    :goto_8
    invoke-static {v1}, Landroidx/media3/extractor/mp4/i;->k(I)I

    .line 170
    if-eqz v11, :cond_a

    .line 172
    invoke-virtual/range {p3 .. p3}, Landroidx/media3/common/util/s0;->B()I

    .line 175
    move-result v18

    .line 176
    move/from16 p1, v2

    .line 178
    move/from16 v2, v18

    .line 180
    goto :goto_9

    .line 181
    :cond_a
    move/from16 p1, v2

    .line 183
    iget v2, v5, Landroidx/media3/extractor/mp4/c;->c:I

    .line 185
    :goto_9
    invoke-static {v2}, Landroidx/media3/extractor/mp4/i;->k(I)I

    .line 188
    if-eqz v12, :cond_b

    .line 190
    invoke-virtual/range {p3 .. p3}, Landroidx/media3/common/util/s0;->B()I

    .line 193
    move-result v18

    .line 194
    move/from16 p4, v2

    .line 196
    move/from16 v2, v18

    .line 198
    goto :goto_a

    .line 199
    :cond_b
    if-nez v3, :cond_c

    .line 201
    if-eqz v25, :cond_c

    .line 203
    move/from16 p4, v2

    .line 205
    move v2, v9

    .line 206
    goto :goto_a

    .line 207
    :cond_c
    move/from16 p4, v2

    .line 209
    iget v2, v5, Landroidx/media3/extractor/mp4/c;->d:I

    .line 211
    :goto_a
    if-eqz v17, :cond_d

    .line 213
    invoke-virtual/range {p3 .. p3}, Landroidx/media3/common/util/s0;->B()I

    .line 216
    move-result v18

    .line 217
    move/from16 v27, v2

    .line 219
    move/from16 v2, v18

    .line 221
    :goto_b
    move/from16 v28, v3

    .line 223
    goto :goto_c

    .line 224
    :cond_d
    move/from16 v27, v2

    .line 226
    const/4 v2, 0x0

    .line 227
    goto :goto_b

    .line 228
    :goto_c
    int-to-long v2, v2

    .line 229
    add-long/2addr v2, v6

    .line 230
    sub-long v18, v2, v14

    .line 232
    sget-object v24, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 234
    const-wide/32 v20, 0xf4240

    .line 237
    invoke-static/range {v18 .. v24}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 240
    move-result-wide v2

    .line 241
    aput-wide v2, v26, v28

    .line 243
    move-wide/from16 v18, v2

    .line 245
    iget-boolean v2, v4, Landroidx/media3/extractor/mp4/a0;->r:Z

    .line 247
    if-nez v2, :cond_e

    .line 249
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 251
    iget-wide v2, v2, Landroidx/media3/extractor/mp4/b0;->i:J

    .line 253
    add-long v2, v18, v2

    .line 255
    aput-wide v2, v26, v28

    .line 257
    :cond_e
    aput p4, v13, v28

    .line 259
    shr-int/lit8 v2, v27, 0x10

    .line 261
    and-int/lit8 v2, v2, 0x1

    .line 263
    if-nez v2, :cond_10

    .line 265
    if-eqz p2, :cond_f

    .line 267
    if-nez v28, :cond_10

    .line 269
    :cond_f
    move/from16 v2, v16

    .line 271
    goto :goto_d

    .line 272
    :cond_10
    const/4 v2, 0x0

    .line 273
    :goto_d
    aput-boolean v2, v8, v28

    .line 275
    int-to-long v1, v1

    .line 276
    add-long/2addr v6, v1

    .line 277
    add-int/lit8 v3, v28, 0x1

    .line 279
    move/from16 v2, p1

    .line 281
    move/from16 v1, p2

    .line 283
    goto/16 :goto_7

    .line 285
    :cond_11
    move/from16 p1, v2

    .line 287
    iput-wide v6, v4, Landroidx/media3/extractor/mp4/a0;->q:J

    .line 289
    return p1
.end method

.method private static P(Landroidx/media3/container/d$b;Landroidx/media3/extractor/mp4/i$c;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/container/d$b;->c2:Ljava/util/List;

    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    move v3, v2

    .line 10
    move v4, v3

    .line 11
    :goto_0
    const v5, 0x7472756e

    .line 14
    if-ge v2, v0, :cond_1

    .line 16
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v6

    .line 20
    check-cast v6, Landroidx/media3/container/d$c;

    .line 22
    iget v7, v6, Landroidx/media3/container/d;->a:I

    .line 24
    if-ne v7, v5, :cond_0

    .line 26
    iget-object v5, v6, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 28
    const/16 v6, 0xc

    .line 30
    invoke-virtual {v5, v6}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 33
    invoke-virtual {v5}, Landroidx/media3/common/util/s0;->Y()I

    .line 36
    move-result v5

    .line 37
    if-lez v5, :cond_0

    .line 39
    add-int/2addr v4, v5

    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 42
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iput v1, p1, Landroidx/media3/extractor/mp4/i$c;->h:I

    .line 47
    iput v1, p1, Landroidx/media3/extractor/mp4/i$c;->g:I

    .line 49
    iput v1, p1, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 51
    iget-object v2, p1, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 53
    invoke-virtual {v2, v3, v4}, Landroidx/media3/extractor/mp4/a0;->e(II)V

    .line 56
    move v2, v1

    .line 57
    move v3, v2

    .line 58
    :goto_1
    if-ge v1, v0, :cond_3

    .line 60
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Landroidx/media3/container/d$c;

    .line 66
    iget v6, v4, Landroidx/media3/container/d;->a:I

    .line 68
    if-ne v6, v5, :cond_2

    .line 70
    add-int/lit8 v6, v2, 0x1

    .line 72
    iget-object v4, v4, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 74
    invoke-static {p1, v2, p2, v4, v3}, Landroidx/media3/extractor/mp4/i;->O(Landroidx/media3/extractor/mp4/i$c;IILandroidx/media3/common/util/s0;I)I

    .line 77
    move-result v2

    .line 78
    move v3, v2

    .line 79
    move v2, v6

    .line 80
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    return-void
.end method

.method private static Q(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/mp4/a0;[B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    const/4 v0, 0x0

    .line 7
    const/16 v1, 0x10

    .line 9
    invoke-virtual {p0, p2, v0, v1}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 12
    sget-object v0, Landroidx/media3/extractor/mp4/i;->d0:[B

    .line 14
    invoke-static {p2, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 20
    return-void

    .line 21
    :cond_0
    invoke-static {p0, v1, p1}, Landroidx/media3/extractor/mp4/i;->H(Landroidx/media3/common/util/s0;ILandroidx/media3/extractor/mp4/a0;)V

    .line 24
    return-void
.end method

.method private R(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/container/d$b;

    .line 17
    iget-wide v0, v0, Landroidx/media3/container/d$b;->b2:J

    .line 19
    cmp-long v0, v0, p1

    .line 21
    if-nez v0, :cond_0

    .line 23
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 25
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroidx/media3/container/d$b;

    .line 31
    invoke-direct {p0, v0}, Landroidx/media3/extractor/mp4/i;->w(Landroidx/media3/container/d$b;)V

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-direct {p0}, Landroidx/media3/extractor/mp4/i;->m()V

    .line 38
    return-void
.end method

.method private S(Landroidx/media3/extractor/t;)Z
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/16 v3, 0x8

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->p:Landroidx/media3/common/util/s0;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {p1, v0, v1, v3, v2}, Landroidx/media3/extractor/t;->e([BIIZ)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 21
    return v1

    .line 22
    :cond_0
    iput v3, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 24
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->p:Landroidx/media3/common/util/s0;

    .line 26
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 29
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->p:Landroidx/media3/common/util/s0;

    .line 31
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    .line 34
    move-result-wide v4

    .line 35
    iput-wide v4, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 37
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->p:Landroidx/media3/common/util/s0;

    .line 39
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 42
    move-result v0

    .line 43
    iput v0, p0, Landroidx/media3/extractor/mp4/i;->x:I

    .line 45
    :cond_1
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 47
    const-wide/16 v6, 0x1

    .line 49
    cmp-long v0, v4, v6

    .line 51
    const-wide/16 v6, -0x1

    .line 53
    if-nez v0, :cond_2

    .line 55
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->p:Landroidx/media3/common/util/s0;

    .line 57
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 60
    move-result-object v0

    .line 61
    invoke-interface {p1, v0, v3, v3}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 64
    iget v0, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 66
    add-int/2addr v0, v3

    .line 67
    iput v0, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 69
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->p:Landroidx/media3/common/util/s0;

    .line 71
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->b0()J

    .line 74
    move-result-wide v4

    .line 75
    iput-wide v4, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    const-wide/16 v8, 0x0

    .line 80
    cmp-long v0, v4, v8

    .line 82
    if-nez v0, :cond_4

    .line 84
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getLength()J

    .line 87
    move-result-wide v4

    .line 88
    cmp-long v0, v4, v6

    .line 90
    if-nez v0, :cond_3

    .line 92
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 94
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_3

    .line 100
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 102
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Landroidx/media3/container/d$b;

    .line 108
    iget-wide v4, v0, Landroidx/media3/container/d$b;->b2:J

    .line 110
    :cond_3
    cmp-long v0, v4, v6

    .line 112
    if-eqz v0, :cond_4

    .line 114
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 117
    move-result-wide v8

    .line 118
    sub-long/2addr v4, v8

    .line 119
    iget v0, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 121
    int-to-long v8, v0

    .line 122
    add-long/2addr v4, v8

    .line 123
    iput-wide v4, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 125
    :cond_4
    :goto_0
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 127
    iget v0, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 129
    int-to-long v8, v0

    .line 130
    cmp-long v4, v4, v8

    .line 132
    if-gez v4, :cond_6

    .line 134
    iget v4, p0, Landroidx/media3/extractor/mp4/i;->x:I

    .line 136
    const v5, 0x66726565

    .line 139
    if-ne v4, v5, :cond_5

    .line 141
    if-ne v0, v3, :cond_5

    .line 143
    int-to-long v4, v0

    .line 144
    iput-wide v4, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 146
    goto :goto_1

    .line 147
    :cond_5
    const-string p1, "Atom size less than header length (unsupported)."

    .line 149
    invoke-static {p1}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 152
    move-result-object p1

    .line 153
    throw p1

    .line 154
    :cond_6
    :goto_1
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/i;->R:J

    .line 156
    cmp-long v4, v4, v6

    .line 158
    if-eqz v4, :cond_8

    .line 160
    iget v4, p0, Landroidx/media3/extractor/mp4/i;->x:I

    .line 162
    const v5, 0x73696478

    .line 165
    if-ne v4, v5, :cond_7

    .line 167
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

    .line 169
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 171
    long-to-int v4, v4

    .line 172
    invoke-virtual {v0, v4}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 175
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->p:Landroidx/media3/common/util/s0;

    .line 177
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 180
    move-result-object v0

    .line 181
    iget-object v4, p0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

    .line 183
    invoke-virtual {v4}, Landroidx/media3/common/util/s0;->f()[B

    .line 186
    move-result-object v4

    .line 187
    invoke-static {v0, v1, v4, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 190
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

    .line 192
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 195
    move-result-object v0

    .line 196
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 198
    iget v1, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 200
    int-to-long v6, v1

    .line 201
    sub-long/2addr v4, v6

    .line 202
    long-to-int v1, v4

    .line 203
    invoke-interface {p1, v0, v3, v1}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 206
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

    .line 208
    invoke-interface {p1}, Landroidx/media3/extractor/t;->p()J

    .line 211
    move-result-wide v3

    .line 212
    invoke-static {v0, v3, v4}, Landroidx/media3/extractor/mp4/i;->J(Landroidx/media3/common/util/s0;J)Landroid/util/Pair;

    .line 215
    move-result-object p1

    .line 216
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->u:Landroidx/media3/extractor/h;

    .line 218
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 220
    check-cast p1, Landroidx/media3/extractor/g;

    .line 222
    invoke-virtual {v0, p1}, Landroidx/media3/extractor/h;->a(Landroidx/media3/extractor/g;)V

    .line 225
    goto :goto_2

    .line 226
    :cond_7
    iget-wide v3, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 228
    int-to-long v0, v0

    .line 229
    sub-long/2addr v3, v0

    .line 230
    long-to-int v0, v3

    .line 231
    invoke-interface {p1, v0, v2}, Landroidx/media3/extractor/t;->d(IZ)Z

    .line 234
    :goto_2
    invoke-direct {p0}, Landroidx/media3/extractor/mp4/i;->m()V

    .line 237
    return v2

    .line 238
    :cond_8
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 241
    move-result-wide v4

    .line 242
    iget v0, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 244
    int-to-long v6, v0

    .line 245
    sub-long/2addr v4, v6

    .line 246
    iget v0, p0, Landroidx/media3/extractor/mp4/i;->x:I

    .line 248
    const v6, 0x6d646174

    .line 251
    const v7, 0x6d6f6f66

    .line 254
    if-eq v0, v7, :cond_9

    .line 256
    if-ne v0, v6, :cond_a

    .line 258
    :cond_9
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/i;->P:Z

    .line 260
    if-nez v0, :cond_a

    .line 262
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    .line 264
    new-instance v8, Landroidx/media3/extractor/s0$b;

    .line 266
    iget-wide v9, p0, Landroidx/media3/extractor/mp4/i;->E:J

    .line 268
    invoke-direct {v8, v9, v10, v4, v5}, Landroidx/media3/extractor/s0$b;-><init>(JJ)V

    .line 271
    invoke-interface {v0, v8}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 274
    iput-boolean v2, p0, Landroidx/media3/extractor/mp4/i;->P:Z

    .line 276
    :cond_a
    iget v0, p0, Landroidx/media3/extractor/mp4/i;->x:I

    .line 278
    if-ne v0, v7, :cond_b

    .line 280
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 282
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 285
    move-result v0

    .line 286
    move v7, v1

    .line 287
    :goto_3
    if-ge v7, v0, :cond_b

    .line 289
    iget-object v8, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 291
    invoke-virtual {v8, v7}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 294
    move-result-object v8

    .line 295
    check-cast v8, Landroidx/media3/extractor/mp4/i$c;

    .line 297
    iget-object v8, v8, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 299
    iput-wide v4, v8, Landroidx/media3/extractor/mp4/a0;->b:J

    .line 301
    iput-wide v4, v8, Landroidx/media3/extractor/mp4/a0;->d:J

    .line 303
    iput-wide v4, v8, Landroidx/media3/extractor/mp4/a0;->c:J

    .line 305
    add-int/lit8 v7, v7, 0x1

    .line 307
    goto :goto_3

    .line 308
    :cond_b
    iget v0, p0, Landroidx/media3/extractor/mp4/i;->x:I

    .line 310
    const/4 v7, 0x0

    .line 311
    if-ne v0, v6, :cond_c

    .line 313
    iput-object v7, p0, Landroidx/media3/extractor/mp4/i;->G:Landroidx/media3/extractor/mp4/i$c;

    .line 315
    iget-wide v0, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 317
    add-long/2addr v4, v0

    .line 318
    iput-wide v4, p0, Landroidx/media3/extractor/mp4/i;->B:J

    .line 320
    const/4 p1, 0x2

    .line 321
    iput p1, p0, Landroidx/media3/extractor/mp4/i;->w:I

    .line 323
    return v2

    .line 324
    :cond_c
    invoke-static {v0}, Landroidx/media3/extractor/mp4/i;->W(I)Z

    .line 327
    move-result v0

    .line 328
    if-eqz v0, :cond_f

    .line 330
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 333
    move-result-wide v0

    .line 334
    iget-wide v3, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 336
    add-long/2addr v0, v3

    .line 337
    const-wide/16 v5, 0x8

    .line 339
    sub-long/2addr v0, v5

    .line 340
    iget v5, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 342
    int-to-long v5, v5

    .line 343
    cmp-long v3, v3, v5

    .line 345
    if-eqz v3, :cond_d

    .line 347
    iget v3, p0, Landroidx/media3/extractor/mp4/i;->x:I

    .line 349
    const v4, 0x6d657461

    .line 352
    if-ne v3, v4, :cond_d

    .line 354
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp4/i;->t(Landroidx/media3/extractor/t;)V

    .line 357
    :cond_d
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 359
    new-instance v3, Landroidx/media3/container/d$b;

    .line 361
    iget v4, p0, Landroidx/media3/extractor/mp4/i;->x:I

    .line 363
    invoke-direct {v3, v4, v0, v1}, Landroidx/media3/container/d$b;-><init>(IJ)V

    .line 366
    invoke-virtual {p1, v3}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 369
    iget-wide v3, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 371
    iget p1, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 373
    int-to-long v5, p1

    .line 374
    cmp-long p1, v3, v5

    .line 376
    if-nez p1, :cond_e

    .line 378
    invoke-direct {p0, v0, v1}, Landroidx/media3/extractor/mp4/i;->R(J)V

    .line 381
    goto :goto_4

    .line 382
    :cond_e
    invoke-direct {p0}, Landroidx/media3/extractor/mp4/i;->m()V

    .line 385
    goto :goto_4

    .line 386
    :cond_f
    iget p1, p0, Landroidx/media3/extractor/mp4/i;->x:I

    .line 388
    invoke-static {p1}, Landroidx/media3/extractor/mp4/i;->X(I)Z

    .line 391
    move-result p1

    .line 392
    const-wide/32 v4, 0x7fffffff

    .line 395
    if-eqz p1, :cond_12

    .line 397
    iget p1, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 399
    if-ne p1, v3, :cond_11

    .line 401
    iget-wide v6, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 403
    cmp-long p1, v6, v4

    .line 405
    if-gtz p1, :cond_10

    .line 407
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 409
    iget-wide v4, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 411
    long-to-int v0, v4

    .line 412
    invoke-direct {p1, v0}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 415
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->p:Landroidx/media3/common/util/s0;

    .line 417
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 420
    move-result-object v0

    .line 421
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 424
    move-result-object v4

    .line 425
    invoke-static {v0, v1, v4, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 428
    iput-object p1, p0, Landroidx/media3/extractor/mp4/i;->A:Landroidx/media3/common/util/s0;

    .line 430
    iput v2, p0, Landroidx/media3/extractor/mp4/i;->w:I

    .line 432
    goto :goto_4

    .line 433
    :cond_10
    const-string p1, "Leaf atom with length > 2147483647 (unsupported)."

    .line 435
    invoke-static {p1}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 438
    move-result-object p1

    .line 439
    throw p1

    .line 440
    :cond_11
    const-string p1, "Leaf atom defines extended atom size (unsupported)."

    .line 442
    invoke-static {p1}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 445
    move-result-object p1

    .line 446
    throw p1

    .line 447
    :cond_12
    iget-wide v0, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 449
    cmp-long p1, v0, v4

    .line 451
    if-gtz p1, :cond_13

    .line 453
    iput-object v7, p0, Landroidx/media3/extractor/mp4/i;->A:Landroidx/media3/common/util/s0;

    .line 455
    iput v2, p0, Landroidx/media3/extractor/mp4/i;->w:I

    .line 457
    :goto_4
    return v2

    .line 458
    :cond_13
    const-string p1, "Skipping atom with length > 2147483647 (unsupported)."

    .line 460
    invoke-static {p1}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 463
    move-result-object p1

    .line 464
    throw p1
.end method

.method private T(Landroidx/media3/extractor/t;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/mp4/i;->y:J

    .line 3
    iget v2, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 5
    int-to-long v2, v2

    .line 6
    sub-long/2addr v0, v2

    .line 7
    long-to-int v0, v0

    .line 8
    iget-object v1, p0, Landroidx/media3/extractor/mp4/i;->A:Landroidx/media3/common/util/s0;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->f()[B

    .line 15
    move-result-object v2

    .line 16
    const/16 v3, 0x8

    .line 18
    invoke-interface {p1, v2, v3, v0}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 21
    new-instance v0, Landroidx/media3/container/d$c;

    .line 23
    iget v2, p0, Landroidx/media3/extractor/mp4/i;->x:I

    .line 25
    invoke-direct {v0, v2, v1}, Landroidx/media3/container/d$c;-><init>(ILandroidx/media3/common/util/s0;)V

    .line 28
    invoke-direct {p0, v0, p1}, Landroidx/media3/extractor/mp4/i;->y(Landroidx/media3/container/d$c;Landroidx/media3/extractor/t;)V

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 35
    :goto_0
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 38
    move-result-wide v0

    .line 39
    invoke-direct {p0, v0, v1}, Landroidx/media3/extractor/mp4/i;->R(J)V

    .line 42
    return-void
.end method

.method private U(Landroidx/media3/extractor/t;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const-wide v2, 0x7fffffffffffffffL

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v5, v1

    .line 15
    :goto_0
    if-ge v4, v0, :cond_1

    .line 17
    iget-object v6, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 19
    invoke-virtual {v6, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 22
    move-result-object v6

    .line 23
    check-cast v6, Landroidx/media3/extractor/mp4/i$c;

    .line 25
    iget-object v6, v6, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 27
    iget-boolean v7, v6, Landroidx/media3/extractor/mp4/a0;->p:Z

    .line 29
    if-eqz v7, :cond_0

    .line 31
    iget-wide v6, v6, Landroidx/media3/extractor/mp4/a0;->d:J

    .line 33
    cmp-long v8, v6, v2

    .line 35
    if-gez v8, :cond_0

    .line 37
    iget-object v2, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 39
    invoke-virtual {v2, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 42
    move-result-object v2

    .line 43
    move-object v5, v2

    .line 44
    check-cast v5, Landroidx/media3/extractor/mp4/i$c;

    .line 46
    move-wide v2, v6

    .line 47
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    if-nez v5, :cond_2

    .line 52
    const/4 p1, 0x3

    .line 53
    iput p1, p0, Landroidx/media3/extractor/mp4/i;->w:I

    .line 55
    return-void

    .line 56
    :cond_2
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 59
    move-result-wide v6

    .line 60
    sub-long/2addr v2, v6

    .line 61
    long-to-int v0, v2

    .line 62
    if-ltz v0, :cond_3

    .line 64
    invoke-interface {p1, v0}, Landroidx/media3/extractor/t;->r(I)V

    .line 67
    iget-object v0, v5, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 69
    invoke-virtual {v0, p1}, Landroidx/media3/extractor/mp4/a0;->b(Landroidx/media3/extractor/t;)V

    .line 72
    return-void

    .line 73
    :cond_3
    const-string p1, "Offset to encryption data was negative."

    .line 75
    invoke-static {p1, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 78
    move-result-object p1

    .line 79
    throw p1
.end method

.method private V(Landroidx/media3/extractor/t;)Z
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
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->G:Landroidx/media3/extractor/mp4/i$c;

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    if-nez v2, :cond_3

    .line 11
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 13
    invoke-static {v2}, Landroidx/media3/extractor/mp4/i;->p(Landroid/util/SparseArray;)Landroidx/media3/extractor/mp4/i$c;

    .line 16
    move-result-object v2

    .line 17
    if-nez v2, :cond_1

    .line 19
    iget-wide v5, v0, Landroidx/media3/extractor/mp4/i;->B:J

    .line 21
    invoke-interface {v1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 24
    move-result-wide v7

    .line 25
    sub-long/2addr v5, v7

    .line 26
    long-to-int v2, v5

    .line 27
    if-ltz v2, :cond_0

    .line 29
    invoke-interface {v1, v2}, Landroidx/media3/extractor/t;->r(I)V

    .line 32
    invoke-direct {v0}, Landroidx/media3/extractor/mp4/i;->m()V

    .line 35
    return v4

    .line 36
    :cond_0
    const-string v1, "Offset to end of mdat was negative."

    .line 38
    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 41
    move-result-object v1

    .line 42
    throw v1

    .line 43
    :cond_1
    invoke-virtual {v2}, Landroidx/media3/extractor/mp4/i$c;->d()J

    .line 46
    move-result-wide v5

    .line 47
    invoke-interface {v1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 50
    move-result-wide v7

    .line 51
    sub-long/2addr v5, v7

    .line 52
    long-to-int v5, v5

    .line 53
    if-gez v5, :cond_2

    .line 55
    const-string v5, "FragmentedMp4Extractor"

    .line 57
    const-string v6, "Ignoring negative offset to sample data."

    .line 59
    invoke-static {v5, v6}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    move v5, v4

    .line 63
    :cond_2
    invoke-interface {v1, v5}, Landroidx/media3/extractor/t;->r(I)V

    .line 66
    iput-object v2, v0, Landroidx/media3/extractor/mp4/i;->G:Landroidx/media3/extractor/mp4/i$c;

    .line 68
    :cond_3
    iget v5, v0, Landroidx/media3/extractor/mp4/i;->w:I

    .line 70
    const/4 v6, 0x3

    .line 71
    const/4 v7, 0x4

    .line 72
    const/4 v8, 0x1

    .line 73
    if-ne v5, v6, :cond_8

    .line 75
    invoke-virtual {v2}, Landroidx/media3/extractor/mp4/i$c;->f()I

    .line 78
    move-result v5

    .line 79
    iput v5, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 81
    iget-object v5, v2, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 83
    iget-object v5, v5, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 85
    iget-object v5, v5, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 87
    invoke-direct {v0, v5}, Landroidx/media3/extractor/mp4/i;->j(Landroidx/media3/common/m0;)Z

    .line 90
    move-result v5

    .line 91
    xor-int/2addr v5, v8

    .line 92
    iput-boolean v5, v0, Landroidx/media3/extractor/mp4/i;->K:Z

    .line 94
    iget v5, v2, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 96
    iget v9, v2, Landroidx/media3/extractor/mp4/i$c;->i:I

    .line 98
    if-ge v5, v9, :cond_5

    .line 100
    iget v4, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 102
    invoke-interface {v1, v4}, Landroidx/media3/extractor/t;->r(I)V

    .line 105
    invoke-virtual {v2}, Landroidx/media3/extractor/mp4/i$c;->m()V

    .line 108
    invoke-virtual {v2}, Landroidx/media3/extractor/mp4/i$c;->h()Z

    .line 111
    move-result v1

    .line 112
    if-nez v1, :cond_4

    .line 114
    iput-object v3, v0, Landroidx/media3/extractor/mp4/i;->G:Landroidx/media3/extractor/mp4/i$c;

    .line 116
    :cond_4
    iput v6, v0, Landroidx/media3/extractor/mp4/i;->w:I

    .line 118
    return v8

    .line 119
    :cond_5
    iget-object v5, v2, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 121
    iget-object v5, v5, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 123
    iget v5, v5, Landroidx/media3/extractor/mp4/y;->h:I

    .line 125
    if-ne v5, v8, :cond_6

    .line 127
    iget v5, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 129
    const/16 v9, 0x8

    .line 131
    sub-int/2addr v5, v9

    .line 132
    iput v5, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 134
    invoke-interface {v1, v9}, Landroidx/media3/extractor/t;->r(I)V

    .line 137
    :cond_6
    iget-object v5, v2, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 139
    iget-object v5, v5, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 141
    iget-object v5, v5, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 143
    iget-object v5, v5, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 145
    const-string v9, "audio/ac4"

    .line 147
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    move-result v5

    .line 151
    if-eqz v5, :cond_7

    .line 153
    iget v5, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 155
    const/4 v9, 0x7

    .line 156
    invoke-virtual {v2, v5, v9}, Landroidx/media3/extractor/mp4/i$c;->i(II)I

    .line 159
    move-result v5

    .line 160
    iput v5, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 162
    iget v5, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 164
    iget-object v10, v0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

    .line 166
    invoke-static {v5, v10}, Landroidx/media3/extractor/c;->b(ILandroidx/media3/common/util/s0;)V

    .line 169
    iget-object v5, v2, Landroidx/media3/extractor/mp4/i$c;->a:Landroidx/media3/extractor/a1;

    .line 171
    iget-object v10, v0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

    .line 173
    invoke-interface {v5, v10, v9}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 176
    iget v5, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 178
    add-int/2addr v5, v9

    .line 179
    iput v5, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 181
    goto :goto_0

    .line 182
    :cond_7
    iget v5, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 184
    invoke-virtual {v2, v5, v4}, Landroidx/media3/extractor/mp4/i$c;->i(II)I

    .line 187
    move-result v5

    .line 188
    iput v5, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 190
    :goto_0
    iget v5, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 192
    iget v9, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 194
    add-int/2addr v5, v9

    .line 195
    iput v5, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 197
    iput v7, v0, Landroidx/media3/extractor/mp4/i;->w:I

    .line 199
    iput v4, v0, Landroidx/media3/extractor/mp4/i;->J:I

    .line 201
    :cond_8
    iget-object v5, v2, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 203
    iget-object v5, v5, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 205
    iget-object v9, v2, Landroidx/media3/extractor/mp4/i$c;->a:Landroidx/media3/extractor/a1;

    .line 207
    invoke-virtual {v2}, Landroidx/media3/extractor/mp4/i$c;->e()J

    .line 210
    move-result-wide v10

    .line 211
    iget-object v12, v0, Landroidx/media3/extractor/mp4/i;->n:Landroidx/media3/common/util/c1;

    .line 213
    if-eqz v12, :cond_9

    .line 215
    invoke-virtual {v12, v10, v11}, Landroidx/media3/common/util/c1;->a(J)J

    .line 218
    move-result-wide v10

    .line 219
    :cond_9
    iget v12, v5, Landroidx/media3/extractor/mp4/y;->k:I

    .line 221
    if-eqz v12, :cond_14

    .line 223
    iget-object v12, v0, Landroidx/media3/extractor/mp4/i;->j:Landroidx/media3/common/util/s0;

    .line 225
    invoke-virtual {v12}, Landroidx/media3/common/util/s0;->f()[B

    .line 228
    move-result-object v12

    .line 229
    aput-byte v4, v12, v4

    .line 231
    aput-byte v4, v12, v8

    .line 233
    const/4 v13, 0x2

    .line 234
    aput-byte v4, v12, v13

    .line 236
    iget v13, v5, Landroidx/media3/extractor/mp4/y;->k:I

    .line 238
    rsub-int/lit8 v13, v13, 0x4

    .line 240
    :goto_1
    iget v14, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 242
    iget v15, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 244
    if-ge v14, v15, :cond_15

    .line 246
    iget v14, v0, Landroidx/media3/extractor/mp4/i;->J:I

    .line 248
    if-nez v14, :cond_f

    .line 250
    iget-object v14, v0, Landroidx/media3/extractor/mp4/i;->O:[Landroidx/media3/extractor/a1;

    .line 252
    array-length v14, v14

    .line 253
    if-gtz v14, :cond_a

    .line 255
    iget-boolean v14, v0, Landroidx/media3/extractor/mp4/i;->K:Z

    .line 257
    if-nez v14, :cond_b

    .line 259
    :cond_a
    iget-object v14, v5, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 261
    invoke-static {v14}, Landroidx/media3/container/h;->s(Landroidx/media3/common/m0;)I

    .line 264
    move-result v14

    .line 265
    iget v15, v5, Landroidx/media3/extractor/mp4/y;->k:I

    .line 267
    add-int/2addr v15, v14

    .line 268
    iget v6, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 270
    iget v3, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 272
    sub-int/2addr v6, v3

    .line 273
    if-gt v15, v6, :cond_b

    .line 275
    goto :goto_2

    .line 276
    :cond_b
    move v14, v4

    .line 277
    :goto_2
    iget v3, v5, Landroidx/media3/extractor/mp4/y;->k:I

    .line 279
    add-int/2addr v3, v14

    .line 280
    invoke-interface {v1, v12, v13, v3}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 283
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i;->j:Landroidx/media3/common/util/s0;

    .line 285
    invoke-virtual {v3, v4}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 288
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i;->j:Landroidx/media3/common/util/s0;

    .line 290
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->B()I

    .line 293
    move-result v3

    .line 294
    if-ltz v3, :cond_e

    .line 296
    sub-int/2addr v3, v14

    .line 297
    iput v3, v0, Landroidx/media3/extractor/mp4/i;->J:I

    .line 299
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i;->i:Landroidx/media3/common/util/s0;

    .line 301
    invoke-virtual {v3, v4}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 304
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i;->i:Landroidx/media3/common/util/s0;

    .line 306
    invoke-interface {v9, v3, v7}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 309
    iget v3, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 311
    add-int/2addr v3, v7

    .line 312
    iput v3, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 314
    iget v3, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 316
    add-int/2addr v3, v13

    .line 317
    iput v3, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 319
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i;->O:[Landroidx/media3/extractor/a1;

    .line 321
    array-length v3, v3

    .line 322
    if-lez v3, :cond_c

    .line 324
    if-lez v14, :cond_c

    .line 326
    iget-object v3, v5, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 328
    invoke-static {v3, v12, v7}, Landroidx/media3/container/h;->q(Landroidx/media3/common/m0;[BI)Z

    .line 331
    move-result v3

    .line 332
    if-eqz v3, :cond_c

    .line 334
    move v3, v8

    .line 335
    goto :goto_3

    .line 336
    :cond_c
    move v3, v4

    .line 337
    :goto_3
    iput-boolean v3, v0, Landroidx/media3/extractor/mp4/i;->L:Z

    .line 339
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i;->j:Landroidx/media3/common/util/s0;

    .line 341
    invoke-interface {v9, v3, v14}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 344
    iget v3, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 346
    add-int/2addr v3, v14

    .line 347
    iput v3, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 349
    if-lez v14, :cond_d

    .line 351
    iget-boolean v3, v0, Landroidx/media3/extractor/mp4/i;->K:Z

    .line 353
    if-nez v3, :cond_d

    .line 355
    iget-object v3, v5, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 357
    invoke-static {v12, v7, v14, v3}, Landroidx/media3/container/h;->m([BIILandroidx/media3/common/m0;)Z

    .line 360
    move-result v3

    .line 361
    if-eqz v3, :cond_d

    .line 363
    iput-boolean v8, v0, Landroidx/media3/extractor/mp4/i;->K:Z

    .line 365
    :cond_d
    :goto_4
    const/4 v3, 0x0

    .line 366
    const/4 v6, 0x3

    .line 367
    goto :goto_1

    .line 368
    :cond_e
    const-string v1, "Invalid NAL length"

    .line 370
    const/4 v2, 0x0

    .line 371
    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 374
    move-result-object v1

    .line 375
    throw v1

    .line 376
    :cond_f
    iget-boolean v3, v0, Landroidx/media3/extractor/mp4/i;->L:Z

    .line 378
    if-eqz v3, :cond_12

    .line 380
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i;->k:Landroidx/media3/common/util/s0;

    .line 382
    invoke-virtual {v3, v14}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 385
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i;->k:Landroidx/media3/common/util/s0;

    .line 387
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->f()[B

    .line 390
    move-result-object v3

    .line 391
    iget v6, v0, Landroidx/media3/extractor/mp4/i;->J:I

    .line 393
    invoke-interface {v1, v3, v4, v6}, Landroidx/media3/extractor/t;->readFully([BII)V

    .line 396
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i;->k:Landroidx/media3/common/util/s0;

    .line 398
    iget v6, v0, Landroidx/media3/extractor/mp4/i;->J:I

    .line 400
    invoke-interface {v9, v3, v6}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 403
    iget v3, v0, Landroidx/media3/extractor/mp4/i;->J:I

    .line 405
    iget-object v6, v0, Landroidx/media3/extractor/mp4/i;->k:Landroidx/media3/common/util/s0;

    .line 407
    invoke-virtual {v6}, Landroidx/media3/common/util/s0;->f()[B

    .line 410
    move-result-object v6

    .line 411
    iget-object v14, v0, Landroidx/media3/extractor/mp4/i;->k:Landroidx/media3/common/util/s0;

    .line 413
    invoke-virtual {v14}, Landroidx/media3/common/util/s0;->j()I

    .line 416
    move-result v14

    .line 417
    invoke-static {v6, v14}, Landroidx/media3/container/h;->P([BI)I

    .line 420
    move-result v6

    .line 421
    iget-object v14, v0, Landroidx/media3/extractor/mp4/i;->k:Landroidx/media3/common/util/s0;

    .line 423
    invoke-virtual {v14, v4}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 426
    iget-object v14, v0, Landroidx/media3/extractor/mp4/i;->k:Landroidx/media3/common/util/s0;

    .line 428
    invoke-virtual {v14, v6}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 431
    iget-object v6, v5, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 433
    iget v6, v6, Landroidx/media3/common/m0;->r:I

    .line 435
    const/4 v14, -0x1

    .line 436
    if-ne v6, v14, :cond_10

    .line 438
    iget-object v6, v0, Landroidx/media3/extractor/mp4/i;->s:Landroidx/media3/container/m;

    .line 440
    invoke-virtual {v6}, Landroidx/media3/container/m;->f()I

    .line 443
    move-result v6

    .line 444
    if-eqz v6, :cond_11

    .line 446
    iget-object v6, v0, Landroidx/media3/extractor/mp4/i;->s:Landroidx/media3/container/m;

    .line 448
    invoke-virtual {v6, v4}, Landroidx/media3/container/m;->g(I)V

    .line 451
    goto :goto_5

    .line 452
    :cond_10
    iget-object v6, v0, Landroidx/media3/extractor/mp4/i;->s:Landroidx/media3/container/m;

    .line 454
    invoke-virtual {v6}, Landroidx/media3/container/m;->f()I

    .line 457
    move-result v6

    .line 458
    iget-object v14, v5, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 460
    iget v14, v14, Landroidx/media3/common/m0;->r:I

    .line 462
    if-eq v6, v14, :cond_11

    .line 464
    iget-object v6, v0, Landroidx/media3/extractor/mp4/i;->s:Landroidx/media3/container/m;

    .line 466
    invoke-virtual {v6, v14}, Landroidx/media3/container/m;->g(I)V

    .line 469
    :cond_11
    :goto_5
    iget-object v6, v0, Landroidx/media3/extractor/mp4/i;->s:Landroidx/media3/container/m;

    .line 471
    iget-object v14, v0, Landroidx/media3/extractor/mp4/i;->k:Landroidx/media3/common/util/s0;

    .line 473
    invoke-virtual {v6, v10, v11, v14}, Landroidx/media3/container/m;->a(JLandroidx/media3/common/util/s0;)V

    .line 476
    invoke-virtual {v2}, Landroidx/media3/extractor/mp4/i$c;->c()I

    .line 479
    move-result v6

    .line 480
    and-int/2addr v6, v7

    .line 481
    if-eqz v6, :cond_13

    .line 483
    iget-object v6, v0, Landroidx/media3/extractor/mp4/i;->s:Landroidx/media3/container/m;

    .line 485
    invoke-virtual {v6}, Landroidx/media3/container/m;->d()V

    .line 488
    goto :goto_6

    .line 489
    :cond_12
    invoke-interface {v9, v1, v14, v4}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 492
    move-result v3

    .line 493
    :cond_13
    :goto_6
    iget v6, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 495
    add-int/2addr v6, v3

    .line 496
    iput v6, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 498
    iget v6, v0, Landroidx/media3/extractor/mp4/i;->J:I

    .line 500
    sub-int/2addr v6, v3

    .line 501
    iput v6, v0, Landroidx/media3/extractor/mp4/i;->J:I

    .line 503
    goto/16 :goto_4

    .line 505
    :cond_14
    :goto_7
    iget v3, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 507
    iget v5, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 509
    if-ge v3, v5, :cond_15

    .line 511
    sub-int/2addr v5, v3

    .line 512
    invoke-interface {v9, v1, v5, v4}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 515
    move-result v3

    .line 516
    iget v5, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 518
    add-int/2addr v5, v3

    .line 519
    iput v5, v0, Landroidx/media3/extractor/mp4/i;->I:I

    .line 521
    goto :goto_7

    .line 522
    :cond_15
    invoke-virtual {v2}, Landroidx/media3/extractor/mp4/i$c;->c()I

    .line 525
    move-result v1

    .line 526
    iget-boolean v3, v0, Landroidx/media3/extractor/mp4/i;->K:Z

    .line 528
    if-nez v3, :cond_16

    .line 530
    const/high16 v3, 0x4000000

    .line 532
    or-int/2addr v1, v3

    .line 533
    :cond_16
    move v12, v1

    .line 534
    invoke-virtual {v2}, Landroidx/media3/extractor/mp4/i$c;->g()Landroidx/media3/extractor/mp4/z;

    .line 537
    move-result-object v1

    .line 538
    if-eqz v1, :cond_17

    .line 540
    iget-object v1, v1, Landroidx/media3/extractor/mp4/z;->c:Landroidx/media3/extractor/a1$a;

    .line 542
    move-object v15, v1

    .line 543
    goto :goto_8

    .line 544
    :cond_17
    const/4 v15, 0x0

    .line 545
    :goto_8
    iget v13, v0, Landroidx/media3/extractor/mp4/i;->H:I

    .line 547
    const/4 v14, 0x0

    .line 548
    invoke-interface/range {v9 .. v15}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 551
    invoke-direct {v0, v10, v11}, Landroidx/media3/extractor/mp4/i;->B(J)V

    .line 554
    invoke-virtual {v2}, Landroidx/media3/extractor/mp4/i$c;->h()Z

    .line 557
    move-result v1

    .line 558
    if-nez v1, :cond_18

    .line 560
    const/4 v2, 0x0

    .line 561
    iput-object v2, v0, Landroidx/media3/extractor/mp4/i;->G:Landroidx/media3/extractor/mp4/i$c;

    .line 563
    :cond_18
    const/4 v1, 0x3

    .line 564
    iput v1, v0, Landroidx/media3/extractor/mp4/i;->w:I

    .line 566
    return v8
.end method

.method private static W(I)Z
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
    const v0, 0x6d6f6f66

    .line 29
    if-eq p0, v0, :cond_1

    .line 31
    const v0, 0x74726166

    .line 34
    if-eq p0, v0, :cond_1

    .line 36
    const v0, 0x6d766578

    .line 39
    if-eq p0, v0, :cond_1

    .line 41
    const v0, 0x65647473

    .line 44
    if-eq p0, v0, :cond_1

    .line 46
    const v0, 0x6d657461

    .line 49
    if-ne p0, v0, :cond_0

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 p0, 0x0

    .line 53
    return p0

    .line 54
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 55
    return p0
.end method

.method private static X(I)Z
    .locals 1

    .prologue
    .line 1
    const v0, 0x68646c72    # 4.3148E24f

    .line 4
    if-eq p0, v0, :cond_1

    .line 6
    const v0, 0x6d646864

    .line 9
    if-eq p0, v0, :cond_1

    .line 11
    const v0, 0x6d766864

    .line 14
    if-eq p0, v0, :cond_1

    .line 16
    const v0, 0x73696478

    .line 19
    if-eq p0, v0, :cond_1

    .line 21
    const v0, 0x73747364

    .line 24
    if-eq p0, v0, :cond_1

    .line 26
    const v0, 0x73747473

    .line 29
    if-eq p0, v0, :cond_1

    .line 31
    const v0, 0x63747473

    .line 34
    if-eq p0, v0, :cond_1

    .line 36
    const v0, 0x73747363

    .line 39
    if-eq p0, v0, :cond_1

    .line 41
    const v0, 0x7374737a

    .line 44
    if-eq p0, v0, :cond_1

    .line 46
    const v0, 0x73747a32

    .line 49
    if-eq p0, v0, :cond_1

    .line 51
    const v0, 0x7374636f

    .line 54
    if-eq p0, v0, :cond_1

    .line 56
    const v0, 0x636f3634

    .line 59
    if-eq p0, v0, :cond_1

    .line 61
    const v0, 0x73747373

    .line 64
    if-eq p0, v0, :cond_1

    .line 66
    const v0, 0x74666474

    .line 69
    if-eq p0, v0, :cond_1

    .line 71
    const v0, 0x74666864

    .line 74
    if-eq p0, v0, :cond_1

    .line 76
    const v0, 0x746b6864

    .line 79
    if-eq p0, v0, :cond_1

    .line 81
    const v0, 0x74726578

    .line 84
    if-eq p0, v0, :cond_1

    .line 86
    const v0, 0x7472756e

    .line 89
    if-eq p0, v0, :cond_1

    .line 91
    const v0, 0x70737368    # 3.013775E29f

    .line 94
    if-eq p0, v0, :cond_1

    .line 96
    const v0, 0x7361697a

    .line 99
    if-eq p0, v0, :cond_1

    .line 101
    const v0, 0x7361696f

    .line 104
    if-eq p0, v0, :cond_1

    .line 106
    const v0, 0x73656e63

    .line 109
    if-eq p0, v0, :cond_1

    .line 111
    const v0, 0x75756964

    .line 114
    if-eq p0, v0, :cond_1

    .line 116
    const v0, 0x73626770

    .line 119
    if-eq p0, v0, :cond_1

    .line 121
    const v0, 0x73677064

    .line 124
    if-eq p0, v0, :cond_1

    .line 126
    const v0, 0x656c7374

    .line 129
    if-eq p0, v0, :cond_1

    .line 131
    const v0, 0x6d656864

    .line 134
    if-eq p0, v0, :cond_1

    .line 136
    const v0, 0x656d7367

    .line 139
    if-eq p0, v0, :cond_1

    .line 141
    const v0, 0x75647461

    .line 144
    if-eq p0, v0, :cond_1

    .line 146
    const v0, 0x6b657973

    .line 149
    if-eq p0, v0, :cond_1

    .line 151
    const v0, 0x696c7374

    .line 154
    if-ne p0, v0, :cond_0

    .line 156
    goto :goto_0

    .line 157
    :cond_0
    const/4 p0, 0x0

    .line 158
    return p0

    .line 159
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 160
    return p0
.end method

.method public static synthetic g(Landroidx/media3/extractor/text/q$a;)[Landroidx/media3/extractor/s;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/mp4/i;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;)V

    .line 6
    const/4 p0, 0x1

    .line 7
    new-array p0, p0, [Landroidx/media3/extractor/s;

    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object v0, p0, v1

    .line 12
    return-object p0
.end method

.method public static synthetic h()[Landroidx/media3/extractor/s;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/mp4/i;

    .line 3
    sget-object v1, Landroidx/media3/extractor/text/q$a;->a:Landroidx/media3/extractor/text/q$a;

    .line 5
    const/16 v2, 0x20

    .line 7
    invoke-direct {v0, v1, v2}, Landroidx/media3/extractor/mp4/i;-><init>(Landroidx/media3/extractor/text/q$a;I)V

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

.method public static synthetic i(Landroidx/media3/extractor/mp4/i;JLandroidx/media3/common/util/s0;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/extractor/mp4/i;->O:[Landroidx/media3/extractor/a1;

    .line 3
    invoke-static {p1, p2, p3, p0}, Landroidx/media3/extractor/f;->a(JLandroidx/media3/common/util/s0;[Landroidx/media3/extractor/a1;)V

    .line 6
    return-void
.end method

.method private j(Landroidx/media3/common/m0;)Z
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
    iget p1, p0, Landroidx/media3/extractor/mp4/i;->e:I

    .line 15
    and-int/lit8 p1, p1, 0x40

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
    iget p1, p0, Landroidx/media3/extractor/mp4/i;->e:I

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

.method private static k(I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p0, :cond_0

    .line 3
    return p0

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    const-string v1, "Unexpected negative value: "

    .line 8
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    move-result-object p0

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-static {p0, v0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 22
    move-result-object p0

    .line 23
    throw p0
.end method

.method public static l(I)I
    .locals 1

    .prologue
    .line 1
    and-int/lit8 v0, p0, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/16 v0, 0x40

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

.method private m()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/extractor/mp4/i;->w:I

    .line 4
    iput v0, p0, Landroidx/media3/extractor/mp4/i;->z:I

    .line 6
    return-void
.end method

.method private n(Landroid/util/SparseArray;I)Landroidx/media3/extractor/mp4/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Landroidx/media3/extractor/mp4/c;",
            ">;I)",
            "Landroidx/media3/extractor/mp4/c;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroidx/media3/extractor/mp4/c;

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroidx/media3/extractor/mp4/c;

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    return-object p1
.end method

.method private static o(Ljava/util/List;)Landroidx/media3/common/DrmInitData;
    .locals 8
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/container/d$c;",
            ">;)",
            "Landroidx/media3/common/DrmInitData;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    move-object v3, v1

    .line 8
    :goto_0
    if-ge v2, v0, :cond_3

    .line 10
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v4

    .line 14
    check-cast v4, Landroidx/media3/container/d$c;

    .line 16
    iget v5, v4, Landroidx/media3/container/d;->a:I

    .line 18
    const v6, 0x70737368    # 3.013775E29f

    .line 21
    if-ne v5, v6, :cond_2

    .line 23
    if-nez v3, :cond_0

    .line 25
    new-instance v3, Ljava/util/ArrayList;

    .line 27
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 30
    :cond_0
    iget-object v4, v4, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 32
    invoke-virtual {v4}, Landroidx/media3/common/util/s0;->f()[B

    .line 35
    move-result-object v4

    .line 36
    invoke-static {v4}, Landroidx/media3/extractor/mp4/u;->f([B)Ljava/util/UUID;

    .line 39
    move-result-object v5

    .line 40
    if-nez v5, :cond_1

    .line 42
    const-string v4, "FragmentedMp4Extractor"

    .line 44
    const-string v5, "Skipped pssh atom (failed to extract uuid)"

    .line 46
    invoke-static {v4, v5}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    new-instance v6, Landroidx/media3/common/DrmInitData$SchemeData;

    .line 52
    const-string v7, "video/mp4"

    .line 54
    invoke-direct {v6, v5, v1, v7, v4}, Landroidx/media3/common/DrmInitData$SchemeData;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 57
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    if-nez v3, :cond_4

    .line 65
    return-object v1

    .line 66
    :cond_4
    new-instance p0, Landroidx/media3/common/DrmInitData;

    .line 68
    invoke-direct {p0, v3}, Landroidx/media3/common/DrmInitData;-><init>(Ljava/util/List;)V

    .line 71
    return-object p0
.end method

.method private static p(Landroid/util/SparseArray;)Landroidx/media3/extractor/mp4/i$c;
    .locals 9
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Landroidx/media3/extractor/mp4/i$c;",
            ">;)",
            "Landroidx/media3/extractor/mp4/i$c;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const-wide v2, 0x7fffffffffffffffL

    .line 11
    const/4 v4, 0x0

    .line 12
    :goto_0
    if-ge v4, v0, :cond_3

    .line 14
    invoke-virtual {p0, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 17
    move-result-object v5

    .line 18
    check-cast v5, Landroidx/media3/extractor/mp4/i$c;

    .line 20
    invoke-static {v5}, Landroidx/media3/extractor/mp4/i$c;->a(Landroidx/media3/extractor/mp4/i$c;)Z

    .line 23
    move-result v6

    .line 24
    if-nez v6, :cond_0

    .line 26
    iget v6, v5, Landroidx/media3/extractor/mp4/i$c;->f:I

    .line 28
    iget-object v7, v5, Landroidx/media3/extractor/mp4/i$c;->d:Landroidx/media3/extractor/mp4/b0;

    .line 30
    iget v7, v7, Landroidx/media3/extractor/mp4/b0;->b:I

    .line 32
    if-eq v6, v7, :cond_2

    .line 34
    :cond_0
    invoke-static {v5}, Landroidx/media3/extractor/mp4/i$c;->a(Landroidx/media3/extractor/mp4/i$c;)Z

    .line 37
    move-result v6

    .line 38
    if-eqz v6, :cond_1

    .line 40
    iget v6, v5, Landroidx/media3/extractor/mp4/i$c;->h:I

    .line 42
    iget-object v7, v5, Landroidx/media3/extractor/mp4/i$c;->b:Landroidx/media3/extractor/mp4/a0;

    .line 44
    iget v7, v7, Landroidx/media3/extractor/mp4/a0;->e:I

    .line 46
    if-ne v6, v7, :cond_1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {v5}, Landroidx/media3/extractor/mp4/i$c;->d()J

    .line 52
    move-result-wide v6

    .line 53
    cmp-long v8, v6, v2

    .line 55
    if-gez v8, :cond_2

    .line 57
    move-object v1, v5

    .line 58
    move-wide v2, v6

    .line 59
    :cond_2
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    return-object v1
.end method

.method private r()V
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [Landroidx/media3/extractor/a1;

    .line 4
    iput-object v0, p0, Landroidx/media3/extractor/mp4/i;->N:[Landroidx/media3/extractor/a1;

    .line 6
    iget-object v1, p0, Landroidx/media3/extractor/mp4/i;->t:Landroidx/media3/extractor/a1;

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 11
    aput-object v1, v0, v2

    .line 13
    const/4 v1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v2

    .line 16
    :goto_0
    iget v3, p0, Landroidx/media3/extractor/mp4/i;->e:I

    .line 18
    and-int/lit8 v3, v3, 0x4

    .line 20
    const/16 v4, 0x64

    .line 22
    if-eqz v3, :cond_1

    .line 24
    add-int/lit8 v3, v1, 0x1

    .line 26
    iget-object v5, p0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    .line 28
    const/4 v6, 0x5

    .line 29
    invoke-interface {v5, v4, v6}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 32
    move-result-object v4

    .line 33
    aput-object v4, v0, v1

    .line 35
    const/16 v4, 0x65

    .line 37
    move v1, v3

    .line 38
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->N:[Landroidx/media3/extractor/a1;

    .line 40
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->T1([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 43
    move-result-object v0

    .line 44
    check-cast v0, [Landroidx/media3/extractor/a1;

    .line 46
    iput-object v0, p0, Landroidx/media3/extractor/mp4/i;->N:[Landroidx/media3/extractor/a1;

    .line 48
    array-length v1, v0

    .line 49
    move v3, v2

    .line 50
    :goto_1
    if-ge v3, v1, :cond_2

    .line 52
    aget-object v5, v0, v3

    .line 54
    sget-object v6, Landroidx/media3/extractor/mp4/i;->e0:Landroidx/media3/common/m0;

    .line 56
    invoke-interface {v5, v6}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 59
    add-int/lit8 v3, v3, 0x1

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->g:Ljava/util/List;

    .line 64
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 67
    move-result v0

    .line 68
    new-array v0, v0, [Landroidx/media3/extractor/a1;

    .line 70
    iput-object v0, p0, Landroidx/media3/extractor/mp4/i;->O:[Landroidx/media3/extractor/a1;

    .line 72
    :goto_2
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->O:[Landroidx/media3/extractor/a1;

    .line 74
    array-length v0, v0

    .line 75
    if-ge v2, v0, :cond_3

    .line 77
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    .line 79
    add-int/lit8 v1, v4, 0x1

    .line 81
    const/4 v3, 0x3

    .line 82
    invoke-interface {v0, v4, v3}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 85
    move-result-object v0

    .line 86
    iget-object v3, p0, Landroidx/media3/extractor/mp4/i;->g:Ljava/util/List;

    .line 88
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    move-result-object v3

    .line 92
    check-cast v3, Landroidx/media3/common/m0;

    .line 94
    invoke-interface {v0, v3}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 97
    iget-object v3, p0, Landroidx/media3/extractor/mp4/i;->O:[Landroidx/media3/extractor/a1;

    .line 99
    aput-object v0, v3, v2

    .line 101
    add-int/lit8 v2, v2, 0x1

    .line 103
    move v4, v1

    .line 104
    goto :goto_2

    .line 105
    :cond_3
    return-void
.end method

.method private static s(Landroidx/media3/extractor/mp4/y;)Z
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    array-length v2, v0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-ne v2, v3, :cond_2

    .line 10
    iget-object v2, p0, Landroidx/media3/extractor/mp4/y;->j:[J

    .line 12
    if-nez v2, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    aget-wide v4, v0, v1

    .line 17
    const-wide/16 v6, 0x0

    .line 19
    cmp-long v0, v4, v6

    .line 21
    if-nez v0, :cond_1

    .line 23
    return v3

    .line 24
    :cond_1
    const-wide/32 v6, 0xf4240

    .line 27
    iget-wide v8, p0, Landroidx/media3/extractor/mp4/y;->d:J

    .line 29
    invoke-static/range {v4 .. v9}, Landroidx/media3/common/util/r1;->l2(JJJ)J

    .line 32
    move-result-wide v4

    .line 33
    iget-object v0, p0, Landroidx/media3/extractor/mp4/y;->j:[J

    .line 35
    aget-wide v6, v0, v1

    .line 37
    iget-wide v10, p0, Landroidx/media3/extractor/mp4/y;->c:J

    .line 39
    sget-object v12, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 41
    const-wide/32 v8, 0xf4240

    .line 44
    invoke-static/range {v6 .. v12}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 47
    move-result-wide v6

    .line 48
    add-long/2addr v4, v6

    .line 49
    iget-wide v6, p0, Landroidx/media3/extractor/mp4/y;->e:J

    .line 51
    cmp-long p0, v4, v6

    .line 53
    if-ltz p0, :cond_2

    .line 55
    return v3

    .line 56
    :cond_2
    :goto_0
    return v1
.end method

.method private t(Landroidx/media3/extractor/t;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

    .line 3
    const/16 v1, 0x8

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 8
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 13
    move-result-object v0

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-interface {p1, v0, v2, v1}, Landroidx/media3/extractor/t;->j([BII)V

    .line 18
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

    .line 20
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->g(Landroidx/media3/common/util/s0;)V

    .line 23
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->m:Landroidx/media3/common/util/s0;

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

.method public static v(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/extractor/x;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/mp4/g;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/extractor/mp4/g;-><init>(Landroidx/media3/extractor/text/q$a;)V

    .line 6
    return-object v0
.end method

.method private w(Landroidx/media3/container/d$b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p1, Landroidx/media3/container/d;->a:I

    .line 3
    const v1, 0x6d6f6f76

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp4/i;->A(Landroidx/media3/container/d$b;)V

    .line 11
    return-void

    .line 12
    :cond_0
    const v1, 0x6d6f6f66

    .line 15
    if-ne v0, v1, :cond_1

    .line 17
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp4/i;->z(Landroidx/media3/container/d$b;)V

    .line 20
    return-void

    .line 21
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 29
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 31
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroidx/media3/container/d$b;

    .line 37
    invoke-virtual {v0, p1}, Landroidx/media3/container/d$b;->b(Landroidx/media3/container/d$b;)V

    .line 40
    :cond_2
    return-void
.end method

.method private x(Landroidx/media3/common/util/s0;)V
    .locals 24

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->N:[Landroidx/media3/extractor/a1;

    .line 7
    array-length v2, v2

    .line 8
    if-nez v2, :cond_0

    .line 10
    goto/16 :goto_5

    .line 12
    :cond_0
    const/16 v2, 0x8

    .line 14
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 17
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->B()I

    .line 20
    move-result v2

    .line 21
    invoke-static {v2}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x1

    .line 26
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 31
    const/4 v6, 0x0

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-eq v2, v3, :cond_1

    .line 36
    const-string v1, "Skipping unsupported emsg version: "

    .line 38
    const-string v3, "FragmentedMp4Extractor"

    .line 40
    invoke-static {v1, v2, v3}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 43
    return-void

    .line 44
    :cond_1
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->W()J

    .line 47
    move-result-wide v11

    .line 48
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->b0()J

    .line 51
    move-result-wide v7

    .line 52
    sget-object v13, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 54
    const-wide/32 v9, 0xf4240

    .line 57
    invoke-static/range {v7 .. v13}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 60
    move-result-wide v14

    .line 61
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->W()J

    .line 64
    move-result-wide v7

    .line 65
    const-wide/16 v9, 0x3e8

    .line 67
    invoke-static/range {v7 .. v13}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 70
    move-result-wide v7

    .line 71
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->W()J

    .line 74
    move-result-wide v9

    .line 75
    invoke-virtual {v1, v6}, Landroidx/media3/common/util/s0;->y(C)Ljava/lang/String;

    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    invoke-virtual {v1, v6}, Landroidx/media3/common/util/s0;->y(C)Ljava/lang/String;

    .line 85
    move-result-object v11

    .line 86
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    move-wide/from16 v19, v7

    .line 91
    move-wide/from16 v21, v9

    .line 93
    move-wide v7, v4

    .line 94
    :goto_0
    move-object/from16 v17, v2

    .line 96
    move-object/from16 v18, v11

    .line 98
    goto :goto_2

    .line 99
    :cond_2
    invoke-virtual {v1, v6}, Landroidx/media3/common/util/s0;->y(C)Ljava/lang/String;

    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    invoke-virtual {v1, v6}, Landroidx/media3/common/util/s0;->y(C)Ljava/lang/String;

    .line 109
    move-result-object v11

    .line 110
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->W()J

    .line 116
    move-result-wide v16

    .line 117
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->W()J

    .line 120
    move-result-wide v12

    .line 121
    sget-object v18, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 123
    const-wide/32 v14, 0xf4240

    .line 126
    invoke-static/range {v12 .. v18}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 129
    move-result-wide v7

    .line 130
    iget-wide v9, v0, Landroidx/media3/extractor/mp4/i;->F:J

    .line 132
    cmp-long v12, v9, v4

    .line 134
    if-eqz v12, :cond_3

    .line 136
    add-long/2addr v9, v7

    .line 137
    goto :goto_1

    .line 138
    :cond_3
    move-wide v9, v4

    .line 139
    :goto_1
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->W()J

    .line 142
    move-result-wide v12

    .line 143
    const-wide/16 v14, 0x3e8

    .line 145
    invoke-static/range {v12 .. v18}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 148
    move-result-wide v12

    .line 149
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->W()J

    .line 152
    move-result-wide v14

    .line 153
    move-wide/from16 v19, v12

    .line 155
    move-wide/from16 v21, v14

    .line 157
    move-wide v14, v9

    .line 158
    goto :goto_0

    .line 159
    :goto_2
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->a()I

    .line 162
    move-result v2

    .line 163
    new-array v2, v2, [B

    .line 165
    invoke-virtual {v1}, Landroidx/media3/common/util/s0;->a()I

    .line 168
    move-result v9

    .line 169
    invoke-virtual {v1, v2, v6, v9}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 172
    new-instance v16, Landroidx/media3/extractor/metadata/emsg/a;

    .line 174
    move-object/from16 v23, v2

    .line 176
    invoke-direct/range {v16 .. v23}, Landroidx/media3/extractor/metadata/emsg/a;-><init>(Ljava/lang/String;Ljava/lang/String;JJ[B)V

    .line 179
    move-object/from16 v1, v16

    .line 181
    new-instance v2, Landroidx/media3/common/util/s0;

    .line 183
    iget-object v9, v0, Landroidx/media3/extractor/mp4/i;->o:Landroidx/media3/extractor/metadata/emsg/c;

    .line 185
    invoke-virtual {v9, v1}, Landroidx/media3/extractor/metadata/emsg/c;->a(Landroidx/media3/extractor/metadata/emsg/a;)[B

    .line 188
    move-result-object v1

    .line 189
    invoke-direct {v2, v1}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 192
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->a()I

    .line 195
    move-result v1

    .line 196
    iget-object v9, v0, Landroidx/media3/extractor/mp4/i;->N:[Landroidx/media3/extractor/a1;

    .line 198
    array-length v10, v9

    .line 199
    move v11, v6

    .line 200
    :goto_3
    if-ge v11, v10, :cond_4

    .line 202
    aget-object v12, v9, v11

    .line 204
    invoke-virtual {v2, v6}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 207
    invoke-interface {v12, v2, v1}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 210
    add-int/lit8 v11, v11, 0x1

    .line 212
    goto :goto_3

    .line 213
    :cond_4
    cmp-long v2, v14, v4

    .line 215
    if-nez v2, :cond_5

    .line 217
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->r:Ljava/util/ArrayDeque;

    .line 219
    new-instance v4, Landroidx/media3/extractor/mp4/i$b;

    .line 221
    invoke-direct {v4, v7, v8, v3, v1}, Landroidx/media3/extractor/mp4/i$b;-><init>(JZI)V

    .line 224
    invoke-virtual {v2, v4}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 227
    iget v2, v0, Landroidx/media3/extractor/mp4/i;->C:I

    .line 229
    add-int/2addr v2, v1

    .line 230
    iput v2, v0, Landroidx/media3/extractor/mp4/i;->C:I

    .line 232
    return-void

    .line 233
    :cond_5
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->r:Ljava/util/ArrayDeque;

    .line 235
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 238
    move-result v2

    .line 239
    if-nez v2, :cond_6

    .line 241
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->r:Ljava/util/ArrayDeque;

    .line 243
    new-instance v3, Landroidx/media3/extractor/mp4/i$b;

    .line 245
    invoke-direct {v3, v14, v15, v6, v1}, Landroidx/media3/extractor/mp4/i$b;-><init>(JZI)V

    .line 248
    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 251
    iget v2, v0, Landroidx/media3/extractor/mp4/i;->C:I

    .line 253
    add-int/2addr v2, v1

    .line 254
    iput v2, v0, Landroidx/media3/extractor/mp4/i;->C:I

    .line 256
    return-void

    .line 257
    :cond_6
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->n:Landroidx/media3/common/util/c1;

    .line 259
    if-eqz v2, :cond_7

    .line 261
    invoke-virtual {v2}, Landroidx/media3/common/util/c1;->g()Z

    .line 264
    move-result v2

    .line 265
    if-nez v2, :cond_7

    .line 267
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->r:Ljava/util/ArrayDeque;

    .line 269
    new-instance v3, Landroidx/media3/extractor/mp4/i$b;

    .line 271
    invoke-direct {v3, v14, v15, v6, v1}, Landroidx/media3/extractor/mp4/i$b;-><init>(JZI)V

    .line 274
    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 277
    iget v2, v0, Landroidx/media3/extractor/mp4/i;->C:I

    .line 279
    add-int/2addr v2, v1

    .line 280
    iput v2, v0, Landroidx/media3/extractor/mp4/i;->C:I

    .line 282
    return-void

    .line 283
    :cond_7
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->n:Landroidx/media3/common/util/c1;

    .line 285
    if-eqz v2, :cond_8

    .line 287
    invoke-virtual {v2, v14, v15}, Landroidx/media3/common/util/c1;->a(J)J

    .line 290
    move-result-wide v14

    .line 291
    :cond_8
    move-wide/from16 v17, v14

    .line 293
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->N:[Landroidx/media3/extractor/a1;

    .line 295
    array-length v3, v2

    .line 296
    :goto_4
    if-ge v6, v3, :cond_9

    .line 298
    aget-object v16, v2, v6

    .line 300
    const/16 v21, 0x0

    .line 302
    const/16 v22, 0x0

    .line 304
    const/16 v19, 0x1

    .line 306
    move/from16 v20, v1

    .line 308
    invoke-interface/range {v16 .. v22}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 311
    add-int/lit8 v6, v6, 0x1

    .line 313
    goto :goto_4

    .line 314
    :cond_9
    :goto_5
    return-void
.end method

.method private y(Landroidx/media3/container/d$c;Landroidx/media3/extractor/t;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object p2, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 11
    invoke-virtual {p2}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Landroidx/media3/container/d$b;

    .line 17
    invoke-virtual {p2, p1}, Landroidx/media3/container/d$b;->c(Landroidx/media3/container/d$c;)V

    .line 20
    return-void

    .line 21
    :cond_0
    iget v0, p1, Landroidx/media3/container/d;->a:I

    .line 23
    const v1, 0x73696478

    .line 26
    if-ne v0, v1, :cond_3

    .line 28
    iget-object p1, p1, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 30
    invoke-interface {p2}, Landroidx/media3/extractor/t;->getPosition()J

    .line 33
    move-result-wide v0

    .line 34
    invoke-static {p1, v0, v1}, Landroidx/media3/extractor/mp4/i;->J(Landroidx/media3/common/util/s0;J)Landroid/util/Pair;

    .line 37
    move-result-object p1

    .line 38
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->u:Landroidx/media3/extractor/h;

    .line 40
    iget-object v1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 42
    check-cast v1, Landroidx/media3/extractor/g;

    .line 44
    invoke-virtual {v0, v1}, Landroidx/media3/extractor/h;->a(Landroidx/media3/extractor/g;)V

    .line 47
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 49
    check-cast v0, Ljava/lang/Long;

    .line 51
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 54
    move-result-wide v0

    .line 55
    iput-wide v0, p0, Landroidx/media3/extractor/mp4/i;->F:J

    .line 57
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/i;->Q:Z

    .line 59
    const/4 v1, 0x1

    .line 60
    if-nez v0, :cond_2

    .line 62
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    .line 64
    iget-object v2, p0, Landroidx/media3/extractor/mp4/i;->u:Landroidx/media3/extractor/h;

    .line 66
    invoke-virtual {v2}, Landroidx/media3/extractor/h;->d()I

    .line 69
    move-result v2

    .line 70
    if-ne v2, v1, :cond_1

    .line 72
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 74
    check-cast p1, Landroidx/media3/extractor/s0;

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i;->u:Landroidx/media3/extractor/h;

    .line 79
    invoke-virtual {p1}, Landroidx/media3/extractor/h;->c()Landroidx/media3/extractor/g;

    .line 82
    move-result-object p1

    .line 83
    :goto_0
    invoke-interface {v0, p1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 86
    iput-boolean v1, p0, Landroidx/media3/extractor/mp4/i;->P:Z

    .line 88
    :cond_2
    iget p1, p0, Landroidx/media3/extractor/mp4/i;->e:I

    .line 90
    and-int/lit16 p1, p1, 0x100

    .line 92
    if-eqz p1, :cond_4

    .line 94
    iget-boolean p1, p0, Landroidx/media3/extractor/mp4/i;->Q:Z

    .line 96
    if-nez p1, :cond_4

    .line 98
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i;->u:Landroidx/media3/extractor/h;

    .line 100
    invoke-virtual {p1}, Landroidx/media3/extractor/h;->d()I

    .line 103
    move-result p1

    .line 104
    if-le p1, v1, :cond_4

    .line 106
    invoke-interface {p2}, Landroidx/media3/extractor/t;->getPosition()J

    .line 109
    move-result-wide p1

    .line 110
    iput-wide p1, p0, Landroidx/media3/extractor/mp4/i;->R:J

    .line 112
    return-void

    .line 113
    :cond_3
    const p2, 0x656d7367

    .line 116
    if-ne v0, p2, :cond_4

    .line 118
    iget-object p1, p1, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 120
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp4/i;->x(Landroidx/media3/common/util/s0;)V

    .line 123
    :cond_4
    return-void
.end method

.method private z(Landroidx/media3/container/d$b;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 3
    iget-object v1, p0, Landroidx/media3/extractor/mp4/i;->f:Landroidx/media3/extractor/mp4/y;

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 8
    const/4 v1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v1, v2

    .line 11
    :goto_0
    iget v3, p0, Landroidx/media3/extractor/mp4/i;->e:I

    .line 13
    iget-object v4, p0, Landroidx/media3/extractor/mp4/i;->l:[B

    .line 15
    invoke-static {p1, v0, v1, v3, v4}, Landroidx/media3/extractor/mp4/i;->D(Landroidx/media3/container/d$b;Landroid/util/SparseArray;ZI[B)V

    .line 18
    iget-object p1, p1, Landroidx/media3/container/d$b;->c2:Ljava/util/List;

    .line 20
    invoke-static {p1}, Landroidx/media3/extractor/mp4/i;->o(Ljava/util/List;)Landroidx/media3/common/DrmInitData;

    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_1

    .line 26
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 28
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 31
    move-result v0

    .line 32
    move v1, v2

    .line 33
    :goto_1
    if-ge v1, v0, :cond_1

    .line 35
    iget-object v3, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 37
    invoke-virtual {v3, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Landroidx/media3/extractor/mp4/i$c;

    .line 43
    invoke-virtual {v3, p1}, Landroidx/media3/extractor/mp4/i$c;->n(Landroidx/media3/common/DrmInitData;)V

    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget-wide v0, p0, Landroidx/media3/extractor/mp4/i;->D:J

    .line 51
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 56
    cmp-long p1, v0, v3

    .line 58
    if-eqz p1, :cond_3

    .line 60
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 62
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 65
    move-result p1

    .line 66
    :goto_2
    if-ge v2, p1, :cond_2

    .line 68
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 70
    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Landroidx/media3/extractor/mp4/i$c;

    .line 76
    iget-wide v5, p0, Landroidx/media3/extractor/mp4/i;->D:J

    .line 78
    invoke-virtual {v0, v5, v6}, Landroidx/media3/extractor/mp4/i$c;->l(J)V

    .line 81
    add-int/lit8 v2, v2, 0x1

    .line 83
    goto :goto_2

    .line 84
    :cond_2
    iput-wide v3, p0, Landroidx/media3/extractor/mp4/i;->D:J

    .line 86
    :cond_3
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 6
    move-result p1

    .line 7
    const/4 p2, 0x0

    .line 8
    move v0, p2

    .line 9
    :goto_0
    if-ge v0, p1, :cond_0

    .line 11
    iget-object v1, p0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 13
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/media3/extractor/mp4/i$c;

    .line 19
    invoke-virtual {v1}, Landroidx/media3/extractor/mp4/i$c;->k()V

    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i;->r:Ljava/util/ArrayDeque;

    .line 27
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 30
    iput p2, p0, Landroidx/media3/extractor/mp4/i;->C:I

    .line 32
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i;->s:Landroidx/media3/container/m;

    .line 34
    invoke-virtual {p1}, Landroidx/media3/container/m;->b()V

    .line 37
    iput-wide p3, p0, Landroidx/media3/extractor/mp4/i;->D:J

    .line 39
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i;->q:Ljava/util/ArrayDeque;

    .line 41
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 44
    invoke-direct {p0}, Landroidx/media3/extractor/mp4/i;->m()V

    .line 47
    return-void
.end method

.method public bridge synthetic c()Ljava/util/List;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/extractor/mp4/i;->q()Lcom/google/common/collect/k6;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    :goto_0
    iget v0, p0, Landroidx/media3/extractor/mp4/i;->w:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_3

    .line 6
    if-eq v0, v1, :cond_2

    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 11
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp4/i;->V(Landroidx/media3/extractor/t;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp4/i;->U(Landroidx/media3/extractor/t;)V

    .line 22
    goto :goto_0

    .line 23
    :cond_2
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp4/i;->T(Landroidx/media3/extractor/t;)V

    .line 26
    goto :goto_0

    .line 27
    :cond_3
    invoke-direct {p0, p1}, Landroidx/media3/extractor/mp4/i;->S(Landroidx/media3/extractor/t;)Z

    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 33
    iget-wide v2, p0, Landroidx/media3/extractor/mp4/i;->R:J

    .line 35
    const-wide/16 v4, -0x1

    .line 37
    cmp-long p1, v2, v4

    .line 39
    if-eqz p1, :cond_4

    .line 41
    iput-wide v2, p2, Landroidx/media3/extractor/q0;->a:J

    .line 43
    iput-wide v4, p0, Landroidx/media3/extractor/mp4/i;->R:J

    .line 45
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    .line 47
    iget-object p2, p0, Landroidx/media3/extractor/mp4/i;->u:Landroidx/media3/extractor/h;

    .line 49
    invoke-virtual {p2}, Landroidx/media3/extractor/h;->c()Landroidx/media3/extractor/g;

    .line 52
    move-result-object p2

    .line 53
    invoke-interface {p1, p2}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 56
    iput-boolean v1, p0, Landroidx/media3/extractor/mp4/i;->Q:Z

    .line 58
    return v1

    .line 59
    :cond_4
    iget-object p1, p0, Landroidx/media3/extractor/mp4/i;->s:Landroidx/media3/container/m;

    .line 61
    invoke-virtual {p1}, Landroidx/media3/container/m;->d()V

    .line 64
    const/4 p1, -0x1

    .line 65
    return p1
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/extractor/mp4/x;->b(Landroidx/media3/extractor/t;)Landroidx/media3/extractor/w0;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-static {p1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 15
    move-result-object v0

    .line 16
    :goto_0
    iput-object v0, p0, Landroidx/media3/extractor/mp4/i;->v:Lcom/google/common/collect/k6;

    .line 18
    if-nez p1, :cond_1

    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Landroidx/media3/extractor/mp4/i;->e:I

    .line 5
    and-int/lit8 v1, v1, 0x20

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v1, Landroidx/media3/extractor/text/s;

    .line 11
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->d:Landroidx/media3/extractor/text/q$a;

    .line 13
    move-object/from16 v3, p1

    .line 15
    invoke-direct {v1, v3, v2}, Landroidx/media3/extractor/text/s;-><init>(Landroidx/media3/extractor/u;Landroidx/media3/extractor/text/q$a;)V

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object/from16 v3, p1

    .line 21
    move-object v1, v3

    .line 22
    :goto_0
    iput-object v1, v0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    .line 24
    invoke-direct {v0}, Landroidx/media3/extractor/mp4/i;->m()V

    .line 27
    invoke-direct {v0}, Landroidx/media3/extractor/mp4/i;->r()V

    .line 30
    iget-object v1, v0, Landroidx/media3/extractor/mp4/i;->f:Landroidx/media3/extractor/mp4/y;

    .line 32
    if-eqz v1, :cond_1

    .line 34
    iget-object v1, v1, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 36
    invoke-virtual {v1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 39
    move-result-object v1

    .line 40
    iget-object v2, v0, Landroidx/media3/extractor/mp4/i;->f:Landroidx/media3/extractor/mp4/y;

    .line 42
    iget-object v2, v2, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 44
    invoke-static {v2}, Landroidx/media3/extractor/mp4/l;->a(Landroidx/media3/common/m0;)Ljava/lang/String;

    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 51
    new-instance v2, Landroidx/media3/extractor/mp4/i$c;

    .line 53
    iget-object v3, v0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    .line 55
    iget-object v4, v0, Landroidx/media3/extractor/mp4/i;->f:Landroidx/media3/extractor/mp4/y;

    .line 57
    iget v4, v4, Landroidx/media3/extractor/mp4/y;->b:I

    .line 59
    const/4 v5, 0x0

    .line 60
    invoke-interface {v3, v5, v4}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 63
    move-result-object v3

    .line 64
    new-instance v6, Landroidx/media3/extractor/mp4/b0;

    .line 66
    iget-object v7, v0, Landroidx/media3/extractor/mp4/i;->f:Landroidx/media3/extractor/mp4/y;

    .line 68
    new-array v8, v5, [J

    .line 70
    new-array v9, v5, [I

    .line 72
    new-array v11, v5, [J

    .line 74
    new-array v12, v5, [I

    .line 76
    new-array v13, v5, [I

    .line 78
    const-wide/16 v15, 0x0

    .line 80
    const/16 v17, 0x0

    .line 82
    const/4 v10, 0x0

    .line 83
    const/4 v14, 0x0

    .line 84
    invoke-direct/range {v6 .. v17}, Landroidx/media3/extractor/mp4/b0;-><init>(Landroidx/media3/extractor/mp4/y;[J[II[J[I[IZJI)V

    .line 87
    new-instance v4, Landroidx/media3/extractor/mp4/c;

    .line 89
    invoke-direct {v4, v5, v5, v5, v5}, Landroidx/media3/extractor/mp4/c;-><init>(IIII)V

    .line 92
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 95
    move-result-object v1

    .line 96
    invoke-direct {v2, v3, v6, v4, v1}, Landroidx/media3/extractor/mp4/i$c;-><init>(Landroidx/media3/extractor/a1;Landroidx/media3/extractor/mp4/b0;Landroidx/media3/extractor/mp4/c;Landroidx/media3/common/m0;)V

    .line 99
    iget-object v1, v0, Landroidx/media3/extractor/mp4/i;->h:Landroid/util/SparseArray;

    .line 101
    invoke-virtual {v1, v5, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 104
    iget-object v1, v0, Landroidx/media3/extractor/mp4/i;->M:Landroidx/media3/extractor/u;

    .line 106
    invoke-interface {v1}, Landroidx/media3/extractor/u;->o()V

    .line 109
    :cond_1
    return-void
.end method

.method public q()Lcom/google/common/collect/k6;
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
    iget-object v0, p0, Landroidx/media3/extractor/mp4/i;->v:Lcom/google/common/collect/k6;

    .line 3
    return-object v0
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected u(Landroidx/media3/extractor/mp4/y;)Landroidx/media3/extractor/mp4/y;
    .locals 0
    .param p1    # Landroidx/media3/extractor/mp4/y;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    return-object p1
.end method
