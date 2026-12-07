.class public final Landroidx/media3/exoplayer/upstream/contentsteering/a$a;
.super Ljava/lang/Object;
.source "SteeringManifest.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/upstream/contentsteering/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Landroidx/media3/exoplayer/upstream/contentsteering/a$b;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Landroidx/media3/exoplayer/upstream/contentsteering/a$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->c:Landroidx/media3/exoplayer/upstream/contentsteering/a$b;

    .line 10
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4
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
    instance-of v1, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;

    .line 13
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->a:Ljava/lang/String;

    .line 15
    iget-object v3, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->a:Ljava/lang/String;

    .line 17
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->b:Ljava/lang/String;

    .line 25
    iget-object v3, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->b:Ljava/lang/String;

    .line 27
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->c:Landroidx/media3/exoplayer/upstream/contentsteering/a$b;

    .line 35
    iget-object p1, p1, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->c:Landroidx/media3/exoplayer/upstream/contentsteering/a$b;

    .line 37
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 43
    return v0

    .line 44
    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;->c:Landroidx/media3/exoplayer/upstream/contentsteering/a$b;

    .line 7
    filled-new-array {v0, v1, v2}, [Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 14
    move-result v0

    .line 15
    return v0
.end method
