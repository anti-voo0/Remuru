.class Landroidx/media3/common/y4$a;
.super Ljava/lang/Object;
.source "VideoCompositorSettings.java"

# interfaces
.implements Landroidx/media3/common/y4;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/y4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)Landroidx/media3/common/util/v0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/util/v0;",
            ">;)",
            "Landroidx/media3/common/util/v0;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    move-result-object p1

    .line 6
    check-cast p1, Landroidx/media3/common/util/v0;

    .line 8
    return-object p1
.end method

.method public b(IJ)Landroidx/media3/common/j1;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/media3/common/y4$a$a;

    .line 3
    invoke-direct {p1, p0}, Landroidx/media3/common/y4$a$a;-><init>(Landroidx/media3/common/y4$a;)V

    .line 6
    return-object p1
.end method
