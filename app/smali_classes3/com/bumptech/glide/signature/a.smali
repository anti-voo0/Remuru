.class public final Lcom/bumptech/glide/signature/a;
.super Ljava/lang/Object;
.source "AndroidResourceSignature.java"

# interfaces
.implements Lcom/bumptech/glide/load/f;


# instance fields
.field private final c:I

.field private final d:Lcom/bumptech/glide/load/f;


# direct methods
.method private constructor <init>(ILcom/bumptech/glide/load/f;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/bumptech/glide/signature/a;->c:I

    .line 6
    iput-object p2, p0, Lcom/bumptech/glide/signature/a;->d:Lcom/bumptech/glide/load/f;

    .line 8
    return-void
.end method

.method public static a(Landroid/content/Context;)Lcom/bumptech/glide/load/f;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/signature/b;->c(Landroid/content/Context;)Lcom/bumptech/glide/load/f;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 12
    move-result-object p0

    .line 13
    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    .line 15
    and-int/lit8 p0, p0, 0x30

    .line 17
    new-instance v1, Lcom/bumptech/glide/signature/a;

    .line 19
    invoke-direct {v1, p0, v0}, Lcom/bumptech/glide/signature/a;-><init>(ILcom/bumptech/glide/load/f;)V

    .line 22
    return-object v1
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .prologue
    .line 1
    instance-of v0, p1, Lcom/bumptech/glide/signature/a;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/bumptech/glide/signature/a;

    .line 8
    iget v0, p0, Lcom/bumptech/glide/signature/a;->c:I

    .line 10
    iget v2, p1, Lcom/bumptech/glide/signature/a;->c:I

    .line 12
    if-ne v0, v2, :cond_0

    .line 14
    iget-object v0, p0, Lcom/bumptech/glide/signature/a;->d:Lcom/bumptech/glide/load/f;

    .line 16
    iget-object p1, p1, Lcom/bumptech/glide/signature/a;->d:Lcom/bumptech/glide/load/f;

    .line 18
    invoke-interface {v0, p1}, Lcom/bumptech/glide/load/f;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/signature/a;->d:Lcom/bumptech/glide/load/f;

    .line 3
    iget v1, p0, Lcom/bumptech/glide/signature/a;->c:I

    .line 5
    invoke-static {v0, v1}, Lcom/bumptech/glide/util/m;->p(Ljava/lang/Object;I)I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public updateDiskCacheKey(Ljava/security/MessageDigest;)V
    .locals 2
    .param p1    # Ljava/security/MessageDigest;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/signature/a;->d:Lcom/bumptech/glide/load/f;

    .line 3
    invoke-interface {v0, p1}, Lcom/bumptech/glide/load/f;->updateDiskCacheKey(Ljava/security/MessageDigest;)V

    .line 6
    const/4 v0, 0x4

    .line 7
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 10
    move-result-object v0

    .line 11
    iget v1, p0, Lcom/bumptech/glide/signature/a;->c:I

    .line 13
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    .line 24
    return-void
.end method
