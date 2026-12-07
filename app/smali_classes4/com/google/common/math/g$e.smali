.class final Lcom/google/common/math/g$e;
.super Lcom/google/common/math/g;
.source "LinearTransformation.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/math/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "e"
.end annotation


# instance fields
.field final a:D

.field b:Lcom/google/common/math/g;
    .annotation runtime Ltb/a;
    .end annotation

    .annotation runtime Lz5/b;
    .end annotation
.end field


# direct methods
.method constructor <init>(D)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "x"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Lcom/google/common/math/g$e;->a:D

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/google/common/math/g$e;->b:Lcom/google/common/math/g;

    return-void
.end method

.method constructor <init>(DLcom/google/common/math/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "x",
            "inverse"
        }
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-wide p1, p0, Lcom/google/common/math/g$e;->a:D

    .line 6
    iput-object p3, p0, Lcom/google/common/math/g$e;->b:Lcom/google/common/math/g;

    return-void
.end method

.method private j()Lcom/google/common/math/g;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/math/g$d;

    .line 3
    const-wide/16 v1, 0x0

    .line 5
    iget-wide v3, p0, Lcom/google/common/math/g$e;->a:D

    .line 7
    move-object v5, p0

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/google/common/math/g$d;-><init>(DDLcom/google/common/math/g;)V

    .line 11
    return-object v0
.end method


# virtual methods
.method public c()Lcom/google/common/math/g;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/math/g$e;->b:Lcom/google/common/math/g;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/google/common/math/g$e;->j()Lcom/google/common/math/g;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/google/common/math/g$e;->b:Lcom/google/common/math/g;

    .line 11
    :cond_0
    return-object v0
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public g()D
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 6
    throw v0
.end method

.method public h(D)D
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "x"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 3
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 6
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/common/math/g$e;->a:D

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 6
    move-result-object v0

    .line 7
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "x = %g"

    .line 13
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method
