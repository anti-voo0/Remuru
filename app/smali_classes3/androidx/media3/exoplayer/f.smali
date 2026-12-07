.class public final Landroidx/media3/exoplayer/f;
.super Ljava/lang/Object;
.source "DecoderReuseEvaluation.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/f$a;,
        Landroidx/media3/exoplayer/f$b;
    }
.end annotation


# static fields
.field public static final f:I = 0x0

.field public static final g:I = 0x1

.field public static final h:I = 0x2

.field public static final i:I = 0x3

.field public static final j:I = 0x1

.field public static final k:I = 0x2

.field public static final l:I = 0x4

.field public static final m:I = 0x8

.field public static final n:I = 0x10

.field public static final o:I = 0x20

.field public static final p:I = 0x40

.field public static final q:I = 0x80

.field public static final r:I = 0x100

.field public static final s:I = 0x200

.field public static final t:I = 0x400

.field public static final u:I = 0x800

.field public static final v:I = 0x1000

.field public static final w:I = 0x2000

.field public static final x:I = 0x4000

.field public static final y:I = 0x8000

.field public static final z:I = 0x10000


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Landroidx/media3/common/m0;

.field public final c:Landroidx/media3/common/m0;

.field public final d:I

.field public final e:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    if-eqz p4, :cond_1

    .line 7
    if-nez p5, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    move v1, v0

    .line 13
    :goto_1
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 16
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 19
    move-result v1

    .line 20
    xor-int/2addr v0, v1

    .line 21
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 24
    iput-object p1, p0, Landroidx/media3/exoplayer/f;->a:Ljava/lang/String;

    .line 26
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    iput-object p2, p0, Landroidx/media3/exoplayer/f;->b:Landroidx/media3/common/m0;

    .line 31
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    iput-object p3, p0, Landroidx/media3/exoplayer/f;->c:Landroidx/media3/common/m0;

    .line 36
    iput p4, p0, Landroidx/media3/exoplayer/f;->d:I

    .line 38
    iput p5, p0, Landroidx/media3/exoplayer/f;->e:I

    .line 40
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
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Landroidx/media3/exoplayer/f;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/f;

    .line 19
    iget v2, p0, Landroidx/media3/exoplayer/f;->d:I

    .line 21
    iget v3, p1, Landroidx/media3/exoplayer/f;->d:I

    .line 23
    if-ne v2, v3, :cond_2

    .line 25
    iget v2, p0, Landroidx/media3/exoplayer/f;->e:I

    .line 27
    iget v3, p1, Landroidx/media3/exoplayer/f;->e:I

    .line 29
    if-ne v2, v3, :cond_2

    .line 31
    iget-object v2, p0, Landroidx/media3/exoplayer/f;->a:Ljava/lang/String;

    .line 33
    iget-object v3, p1, Landroidx/media3/exoplayer/f;->a:Ljava/lang/String;

    .line 35
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 41
    iget-object v2, p0, Landroidx/media3/exoplayer/f;->b:Landroidx/media3/common/m0;

    .line 43
    iget-object v3, p1, Landroidx/media3/exoplayer/f;->b:Landroidx/media3/common/m0;

    .line 45
    invoke-virtual {v2, v3}, Landroidx/media3/common/m0;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 51
    iget-object v2, p0, Landroidx/media3/exoplayer/f;->c:Landroidx/media3/common/m0;

    .line 53
    iget-object p1, p1, Landroidx/media3/exoplayer/f;->c:Landroidx/media3/common/m0;

    .line 55
    invoke-virtual {v2, p1}, Landroidx/media3/common/m0;->equals(Ljava/lang/Object;)Z

    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_2

    .line 61
    return v0

    .line 62
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x20f

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/f;->d:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    const/16 v1, 0x1f

    .line 8
    mul-int/2addr v0, v1

    .line 9
    iget v2, p0, Landroidx/media3/exoplayer/f;->e:I

    .line 11
    add-int/2addr v0, v2

    .line 12
    mul-int/2addr v0, v1

    .line 13
    iget-object v2, p0, Landroidx/media3/exoplayer/f;->a:Ljava/lang/String;

    .line 15
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 18
    move-result v0

    .line 19
    iget-object v2, p0, Landroidx/media3/exoplayer/f;->b:Landroidx/media3/common/m0;

    .line 21
    invoke-virtual {v2}, Landroidx/media3/common/m0;->hashCode()I

    .line 24
    move-result v2

    .line 25
    add-int/2addr v2, v0

    .line 26
    mul-int/2addr v2, v1

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/f;->c:Landroidx/media3/common/m0;

    .line 29
    invoke-virtual {v0}, Landroidx/media3/common/m0;->hashCode()I

    .line 32
    move-result v0

    .line 33
    add-int/2addr v0, v2

    .line 34
    return v0
.end method
