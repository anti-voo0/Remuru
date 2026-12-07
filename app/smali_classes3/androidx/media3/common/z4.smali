.class public interface abstract Landroidx/media3/common/z4;
.super Ljava/lang/Object;
.source "VideoFrameProcessor.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/z4$d;,
        Landroidx/media3/common/z4$b;,
        Landroidx/media3/common/z4$c;
    }
.end annotation


# static fields
.field public static final a:I = 0x1

.field public static final b:I = 0x2

.field public static final c:I = 0x3

.field public static final d:I = 0x4

.field public static final e:J = -0x1L
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final f:J = -0x2L

.field public static final g:J = -0x3L

.field public static final h:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/f0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/z4$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {v0}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Landroidx/media3/common/z4;->h:Lcom/google/common/collect/k6;

    .line 12
    return-void
.end method


# virtual methods
.method public abstract c()Landroid/view/Surface;
.end method

.method public abstract e()V
.end method

.method public abstract f(Landroidx/media3/common/k4;)V
    .param p1    # Landroidx/media3/common/k4;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method

.method public abstract flush()V
.end method

.method public abstract g()V
.end method

.method public abstract h(J)V
.end method

.method public abstract i(IJ)Z
.end method

.method public abstract j(Landroidx/media3/common/i1;)V
.end method

.method public abstract k(Landroid/graphics/Bitmap;Landroidx/media3/common/util/e1;)Z
.end method

.method public abstract l(Ljava/lang/Runnable;)V
.end method

.method public abstract m(ILandroidx/media3/common/m0;Ljava/util/List;J)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/common/m0;",
            "Ljava/util/List<",
            "Landroidx/media3/common/f0;",
            ">;J)V"
        }
    .end annotation
.end method

.method public abstract n()Z
.end method

.method public abstract o()I
.end method

.method public abstract release()V
.end method
