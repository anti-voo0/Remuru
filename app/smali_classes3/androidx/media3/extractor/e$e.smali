.class public final Landroidx/media3/extractor/e$e;
.super Ljava/lang/Object;
.source "BinarySearchSeeker.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# static fields
.field public static final d:I = 0x0

.field public static final e:I = -0x1

.field public static final f:I = -0x2

.field public static final g:I = -0x3

.field public static final h:Landroidx/media3/extractor/e$e;


# instance fields
.field private final a:I

.field private final b:J

.field private final c:J


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/e$e;

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    const-wide/16 v4, -0x1

    .line 10
    const/4 v1, -0x3

    .line 11
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/e$e;-><init>(IJJ)V

    .line 14
    sput-object v0, Landroidx/media3/extractor/e$e;->h:Landroidx/media3/extractor/e$e;

    .line 16
    return-void
.end method

.method private constructor <init>(IJJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/extractor/e$e;->a:I

    .line 6
    iput-wide p2, p0, Landroidx/media3/extractor/e$e;->b:J

    .line 8
    iput-wide p4, p0, Landroidx/media3/extractor/e$e;->c:J

    .line 10
    return-void
.end method

.method static synthetic a(Landroidx/media3/extractor/e$e;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/extractor/e$e;->a:I

    .line 3
    return p0
.end method

.method static synthetic b(Landroidx/media3/extractor/e$e;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/e$e;->b:J

    .line 3
    return-wide v0
.end method

.method static synthetic c(Landroidx/media3/extractor/e$e;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/e$e;->c:J

    .line 3
    return-wide v0
.end method

.method public static d(JJ)Landroidx/media3/extractor/e$e;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/e$e;

    .line 3
    const/4 v1, -0x1

    .line 4
    move-wide v2, p0

    .line 5
    move-wide v4, p2

    .line 6
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/e$e;-><init>(IJJ)V

    .line 9
    return-object v0
.end method

.method public static e(J)Landroidx/media3/extractor/e$e;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/e$e;

    .line 3
    const/4 v1, 0x0

    .line 4
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    move-wide v4, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/e$e;-><init>(IJJ)V

    .line 13
    return-object v0
.end method

.method public static f(JJ)Landroidx/media3/extractor/e$e;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/e$e;

    .line 3
    const/4 v1, -0x2

    .line 4
    move-wide v2, p0

    .line 5
    move-wide v4, p2

    .line 6
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/e$e;-><init>(IJJ)V

    .line 9
    return-object v0
.end method
