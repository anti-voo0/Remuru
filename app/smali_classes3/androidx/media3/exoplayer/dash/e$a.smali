.class final Landroidx/media3/exoplayer/dash/e$a;
.super Ljava/lang/Object;
.source "DashMediaPeriod.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/dash/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/dash/e$a$a;
    }
.end annotation


# static fields
.field private static final i:I = 0x0

.field private static final j:I = 0x1

.field private static final k:I = 0x2


# instance fields
.field public final a:[I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:I

.field public final h:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/m0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(II[IIIIILcom/google/common/collect/k6;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II[IIIII",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/m0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/exoplayer/dash/e$a;->b:I

    .line 6
    iput-object p3, p0, Landroidx/media3/exoplayer/dash/e$a;->a:[I

    .line 8
    iput p2, p0, Landroidx/media3/exoplayer/dash/e$a;->c:I

    .line 10
    iput p4, p0, Landroidx/media3/exoplayer/dash/e$a;->e:I

    .line 12
    iput p5, p0, Landroidx/media3/exoplayer/dash/e$a;->f:I

    .line 14
    iput p6, p0, Landroidx/media3/exoplayer/dash/e$a;->g:I

    .line 16
    iput p7, p0, Landroidx/media3/exoplayer/dash/e$a;->d:I

    .line 18
    iput-object p8, p0, Landroidx/media3/exoplayer/dash/e$a;->h:Lcom/google/common/collect/k6;

    .line 20
    return-void
.end method

.method public static a([IILcom/google/common/collect/k6;)Landroidx/media3/exoplayer/dash/e$a;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/m0;",
            ">;)",
            "Landroidx/media3/exoplayer/dash/e$a;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/e$a;

    .line 3
    const/4 v6, -0x1

    .line 4
    const/4 v7, -0x1

    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v5, -0x1

    .line 8
    move-object v3, p0

    .line 9
    move v4, p1

    .line 10
    move-object v8, p2

    .line 11
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/e$a;-><init>(II[IIIIILcom/google/common/collect/k6;)V

    .line 14
    return-object v0
.end method

.method public static b([II)Landroidx/media3/exoplayer/dash/e$a;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/e$a;

    .line 3
    const/4 v7, -0x1

    .line 4
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 7
    move-result-object v8

    .line 8
    const/4 v1, 0x5

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v5, -0x1

    .line 11
    const/4 v6, -0x1

    .line 12
    move-object v3, p0

    .line 13
    move v4, p1

    .line 14
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/e$a;-><init>(II[IIIIILcom/google/common/collect/k6;)V

    .line 17
    return-object v0
.end method

.method public static c(I)Landroidx/media3/exoplayer/dash/e$a;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/e$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v3, v1, [I

    .line 6
    const/4 v6, -0x1

    .line 7
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 10
    move-result-object v8

    .line 11
    const/4 v1, 0x5

    .line 12
    const/4 v2, 0x2

    .line 13
    const/4 v4, -0x1

    .line 14
    const/4 v5, -0x1

    .line 15
    move v7, p0

    .line 16
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/e$a;-><init>(II[IIIIILcom/google/common/collect/k6;)V

    .line 19
    return-object v0
.end method

.method public static d(I[IIII)Landroidx/media3/exoplayer/dash/e$a;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/e$a;

    .line 3
    const/4 v7, -0x1

    .line 4
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 7
    move-result-object v8

    .line 8
    const/4 v2, 0x0

    .line 9
    move v1, p0

    .line 10
    move-object v3, p1

    .line 11
    move v4, p2

    .line 12
    move v5, p3

    .line 13
    move v6, p4

    .line 14
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/e$a;-><init>(II[IIIIILcom/google/common/collect/k6;)V

    .line 17
    return-object v0
.end method
