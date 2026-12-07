.class public final Landroidx/media3/common/m1$k;
.super Ljava/lang/Object;
.source "Player.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/m1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation


# static fields
.field static final k:Ljava/lang/String;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private static final l:Ljava/lang/String;

.field static final m:Ljava/lang/String;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field static final n:Ljava/lang/String;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field static final o:Ljava/lang/String;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private static final p:Ljava/lang/String;

.field private static final q:Ljava/lang/String;


# instance fields
.field public final a:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final b:I
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public final c:I

.field public final d:Landroidx/media3/common/z0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public final e:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final f:I

.field public final g:J

.field public final h:J

.field public final i:I

.field public final j:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Landroidx/media3/common/util/r1;->k1(I)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    sput-object v0, Landroidx/media3/common/m1$k;->k:Ljava/lang/String;

    .line 8
    const/4 v0, 0x1

    .line 9
    const/16 v1, 0x24

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/media3/common/m1$k;->l:Ljava/lang/String;

    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/media3/common/m1$k;->m:Ljava/lang/String;

    .line 24
    const/4 v0, 0x3

    .line 25
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Landroidx/media3/common/m1$k;->n:Ljava/lang/String;

    .line 31
    const/4 v0, 0x4

    .line 32
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Landroidx/media3/common/m1$k;->o:Ljava/lang/String;

    .line 38
    const/4 v0, 0x5

    .line 39
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Landroidx/media3/common/m1$k;->p:Ljava/lang/String;

    .line 45
    const/4 v0, 0x6

    .line 46
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Landroidx/media3/common/m1$k;->q:Ljava/lang/String;

    .line 52
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;ILandroidx/media3/common/z0;Ljava/lang/Object;IJJII)V
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/common/z0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ltz p2, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    .line 3
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    if-ltz p5, :cond_1

    move v0, v1

    .line 4
    :cond_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 5
    iput-object p1, p0, Landroidx/media3/common/m1$k;->a:Ljava/lang/Object;

    .line 6
    iput p2, p0, Landroidx/media3/common/m1$k;->b:I

    .line 7
    iput p2, p0, Landroidx/media3/common/m1$k;->c:I

    .line 8
    iput-object p3, p0, Landroidx/media3/common/m1$k;->d:Landroidx/media3/common/z0;

    .line 9
    iput-object p4, p0, Landroidx/media3/common/m1$k;->e:Ljava/lang/Object;

    .line 10
    iput p5, p0, Landroidx/media3/common/m1$k;->f:I

    .line 11
    iput-wide p6, p0, Landroidx/media3/common/m1$k;->g:J

    .line 12
    iput-wide p8, p0, Landroidx/media3/common/m1$k;->h:J

    .line 13
    iput p10, p0, Landroidx/media3/common/m1$k;->i:I

    .line 14
    iput p11, p0, Landroidx/media3/common/m1$k;->j:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;ILjava/lang/Object;IJJII)V
    .locals 12
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v3, Landroidx/media3/common/z0;->j:Landroidx/media3/common/z0;

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v4, p3

    move/from16 v5, p4

    move-wide/from16 v6, p5

    move-wide/from16 v8, p7

    move/from16 v10, p9

    move/from16 v11, p10

    invoke-direct/range {v0 .. v11}, Landroidx/media3/common/m1$k;-><init>(Ljava/lang/Object;ILandroidx/media3/common/z0;Ljava/lang/Object;IJJII)V

    return-void
.end method

.method public static c(Landroid/os/Bundle;)Landroidx/media3/common/m1$k;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x9

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/common/m1$k;->d(Landroid/os/Bundle;I)Landroidx/media3/common/m1$k;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static d(Landroid/os/Bundle;I)Landroidx/media3/common/m1$k;
    .locals 14
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/m1$k;->k:Ljava/lang/String;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 7
    move-result v0

    .line 8
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 11
    move-result v4

    .line 12
    sget-object v0, Landroidx/media3/common/m1$k;->l:Ljava/lang/String;

    .line 14
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 20
    const/4 p1, 0x0

    .line 21
    :goto_0
    move-object v5, p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-static {v0, p1}, Landroidx/media3/common/z0;->c(Landroid/os/Bundle;I)Landroidx/media3/common/z0;

    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :goto_1
    sget-object p1, Landroidx/media3/common/m1$k;->m:Ljava/lang/String;

    .line 30
    invoke-virtual {p0, p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 33
    move-result p1

    .line 34
    invoke-static {v1, p1}, Ljava/lang/Math;->max(II)I

    .line 37
    move-result v7

    .line 38
    sget-object p1, Landroidx/media3/common/m1$k;->n:Ljava/lang/String;

    .line 40
    const-wide/16 v0, 0x0

    .line 42
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 45
    move-result-wide v8

    .line 46
    sget-object p1, Landroidx/media3/common/m1$k;->o:Ljava/lang/String;

    .line 48
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 51
    move-result-wide v10

    .line 52
    sget-object p1, Landroidx/media3/common/m1$k;->p:Ljava/lang/String;

    .line 54
    const/4 v0, -0x1

    .line 55
    invoke-virtual {p0, p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 58
    move-result v12

    .line 59
    sget-object p1, Landroidx/media3/common/m1$k;->q:Ljava/lang/String;

    .line 61
    invoke-virtual {p0, p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 64
    move-result v13

    .line 65
    new-instance v2, Landroidx/media3/common/m1$k;

    .line 67
    const/4 v3, 0x0

    .line 68
    const/4 v6, 0x0

    .line 69
    invoke-direct/range {v2 .. v13}, Landroidx/media3/common/m1$k;-><init>(Ljava/lang/Object;ILandroidx/media3/common/z0;Ljava/lang/Object;IJJII)V

    .line 72
    return-object v2
.end method


# virtual methods
.method public a(Landroidx/media3/common/m1$k;)Z
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/m1$k;->c:I

    .line 3
    iget v1, p1, Landroidx/media3/common/m1$k;->c:I

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    iget v0, p0, Landroidx/media3/common/m1$k;->f:I

    .line 9
    iget v1, p1, Landroidx/media3/common/m1$k;->f:I

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    iget-wide v0, p0, Landroidx/media3/common/m1$k;->g:J

    .line 15
    iget-wide v2, p1, Landroidx/media3/common/m1$k;->g:J

    .line 17
    cmp-long v0, v0, v2

    .line 19
    if-nez v0, :cond_0

    .line 21
    iget-wide v0, p0, Landroidx/media3/common/m1$k;->h:J

    .line 23
    iget-wide v2, p1, Landroidx/media3/common/m1$k;->h:J

    .line 25
    cmp-long v0, v0, v2

    .line 27
    if-nez v0, :cond_0

    .line 29
    iget v0, p0, Landroidx/media3/common/m1$k;->i:I

    .line 31
    iget v1, p1, Landroidx/media3/common/m1$k;->i:I

    .line 33
    if-ne v0, v1, :cond_0

    .line 35
    iget v0, p0, Landroidx/media3/common/m1$k;->j:I

    .line 37
    iget v1, p1, Landroidx/media3/common/m1$k;->j:I

    .line 39
    if-ne v0, v1, :cond_0

    .line 41
    iget-object v0, p0, Landroidx/media3/common/m1$k;->d:Landroidx/media3/common/z0;

    .line 43
    iget-object p1, p1, Landroidx/media3/common/m1$k;->d:Landroidx/media3/common/z0;

    .line 45
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_0

    .line 51
    const/4 p1, 0x1

    .line 52
    return p1

    .line 53
    :cond_0
    const/4 p1, 0x0

    .line 54
    return p1
.end method

.method public b(ZZ)Landroidx/media3/common/m1$k;
    .locals 14
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    if-eqz p2, :cond_0

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Landroidx/media3/common/m1$k;

    .line 8
    iget-object v1, p0, Landroidx/media3/common/m1$k;->a:Ljava/lang/Object;

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz p2, :cond_1

    .line 13
    iget v3, p0, Landroidx/media3/common/m1$k;->c:I

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move v3, v2

    .line 17
    :goto_0
    if-eqz p1, :cond_2

    .line 19
    iget-object v4, p0, Landroidx/media3/common/m1$k;->d:Landroidx/media3/common/z0;

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    const/4 v4, 0x0

    .line 23
    :goto_1
    iget-object v5, p0, Landroidx/media3/common/m1$k;->e:Ljava/lang/Object;

    .line 25
    if-eqz p2, :cond_3

    .line 27
    iget v2, p0, Landroidx/media3/common/m1$k;->f:I

    .line 29
    :cond_3
    const-wide/16 v6, 0x0

    .line 31
    if-eqz p1, :cond_4

    .line 33
    iget-wide v8, p0, Landroidx/media3/common/m1$k;->g:J

    .line 35
    goto :goto_2

    .line 36
    :cond_4
    move-wide v8, v6

    .line 37
    :goto_2
    if-eqz p1, :cond_5

    .line 39
    iget-wide v6, p0, Landroidx/media3/common/m1$k;->h:J

    .line 41
    :cond_5
    const/4 v10, -0x1

    .line 42
    if-eqz p1, :cond_6

    .line 44
    iget v11, p0, Landroidx/media3/common/m1$k;->i:I

    .line 46
    goto :goto_3

    .line 47
    :cond_6
    move v11, v10

    .line 48
    :goto_3
    if-eqz p1, :cond_7

    .line 50
    iget v10, p0, Landroidx/media3/common/m1$k;->j:I

    .line 52
    :cond_7
    move-object v12, v5

    .line 53
    move v5, v2

    .line 54
    move v2, v3

    .line 55
    move-object v3, v4

    .line 56
    move-object v4, v12

    .line 57
    move-wide v12, v8

    .line 58
    move-wide v8, v6

    .line 59
    move-wide v6, v12

    .line 60
    move v12, v11

    .line 61
    move v11, v10

    .line 62
    move v10, v12

    .line 63
    invoke-direct/range {v0 .. v11}, Landroidx/media3/common/m1$k;-><init>(Ljava/lang/Object;ILandroidx/media3/common/z0;Ljava/lang/Object;IJJII)V

    .line 66
    return-object v0
.end method

.method public e()Landroid/os/Bundle;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const v0, 0x7fffffff

    .line 4
    invoke-virtual {p0, v0}, Landroidx/media3/common/m1$k;->f(I)Landroid/os/Bundle;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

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
    const-class v3, Landroidx/media3/common/m1$k;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/common/m1$k;

    .line 19
    invoke-virtual {p0, p1}, Landroidx/media3/common/m1$k;->a(Landroidx/media3/common/m1$k;)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_2

    .line 25
    iget-object v2, p0, Landroidx/media3/common/m1$k;->a:Ljava/lang/Object;

    .line 27
    iget-object v3, p1, Landroidx/media3/common/m1$k;->a:Ljava/lang/Object;

    .line 29
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 35
    iget-object v2, p0, Landroidx/media3/common/m1$k;->e:Ljava/lang/Object;

    .line 37
    iget-object p1, p1, Landroidx/media3/common/m1$k;->e:Ljava/lang/Object;

    .line 39
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 45
    return v0

    .line 46
    :cond_2
    :goto_0
    return v1
.end method

.method public f(I)Landroid/os/Bundle;
    .locals 7
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    const/4 v1, 0x3

    .line 7
    if-lt p1, v1, :cond_0

    .line 9
    iget v2, p0, Landroidx/media3/common/m1$k;->c:I

    .line 11
    if-eqz v2, :cond_1

    .line 13
    :cond_0
    sget-object v2, Landroidx/media3/common/m1$k;->k:Ljava/lang/String;

    .line 15
    iget v3, p0, Landroidx/media3/common/m1$k;->c:I

    .line 17
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 20
    :cond_1
    iget-object v2, p0, Landroidx/media3/common/m1$k;->d:Landroidx/media3/common/z0;

    .line 22
    if-eqz v2, :cond_2

    .line 24
    sget-object v3, Landroidx/media3/common/m1$k;->l:Ljava/lang/String;

    .line 26
    invoke-virtual {v2, p1}, Landroidx/media3/common/z0;->g(I)Landroid/os/Bundle;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v3, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 33
    :cond_2
    if-lt p1, v1, :cond_3

    .line 35
    iget v2, p0, Landroidx/media3/common/m1$k;->f:I

    .line 37
    if-eqz v2, :cond_4

    .line 39
    :cond_3
    sget-object v2, Landroidx/media3/common/m1$k;->m:Ljava/lang/String;

    .line 41
    iget v3, p0, Landroidx/media3/common/m1$k;->f:I

    .line 43
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 46
    :cond_4
    const-wide/16 v2, 0x0

    .line 48
    if-lt p1, v1, :cond_5

    .line 50
    iget-wide v4, p0, Landroidx/media3/common/m1$k;->g:J

    .line 52
    cmp-long v4, v4, v2

    .line 54
    if-eqz v4, :cond_6

    .line 56
    :cond_5
    sget-object v4, Landroidx/media3/common/m1$k;->n:Ljava/lang/String;

    .line 58
    iget-wide v5, p0, Landroidx/media3/common/m1$k;->g:J

    .line 60
    invoke-virtual {v0, v4, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 63
    :cond_6
    if-lt p1, v1, :cond_7

    .line 65
    iget-wide v4, p0, Landroidx/media3/common/m1$k;->h:J

    .line 67
    cmp-long p1, v4, v2

    .line 69
    if-eqz p1, :cond_8

    .line 71
    :cond_7
    sget-object p1, Landroidx/media3/common/m1$k;->o:Ljava/lang/String;

    .line 73
    iget-wide v1, p0, Landroidx/media3/common/m1$k;->h:J

    .line 75
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 78
    :cond_8
    iget p1, p0, Landroidx/media3/common/m1$k;->i:I

    .line 80
    const/4 v1, -0x1

    .line 81
    if-eq p1, v1, :cond_9

    .line 83
    sget-object v2, Landroidx/media3/common/m1$k;->p:Ljava/lang/String;

    .line 85
    invoke-virtual {v0, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 88
    :cond_9
    iget p1, p0, Landroidx/media3/common/m1$k;->j:I

    .line 90
    if-eq p1, v1, :cond_a

    .line 92
    sget-object v1, Landroidx/media3/common/m1$k;->q:Ljava/lang/String;

    .line 94
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 97
    :cond_a
    return-object v0
.end method

.method public hashCode()I
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/m1$k;->a:Ljava/lang/Object;

    .line 3
    iget v1, p0, Landroidx/media3/common/m1$k;->c:I

    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Landroidx/media3/common/m1$k;->d:Landroidx/media3/common/z0;

    .line 11
    iget-object v3, p0, Landroidx/media3/common/m1$k;->e:Ljava/lang/Object;

    .line 13
    iget v4, p0, Landroidx/media3/common/m1$k;->f:I

    .line 15
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object v4

    .line 19
    iget-wide v5, p0, Landroidx/media3/common/m1$k;->g:J

    .line 21
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 24
    move-result-object v5

    .line 25
    iget-wide v6, p0, Landroidx/media3/common/m1$k;->h:J

    .line 27
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    move-result-object v6

    .line 31
    iget v7, p0, Landroidx/media3/common/m1$k;->i:I

    .line 33
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object v7

    .line 37
    iget v8, p0, Landroidx/media3/common/m1$k;->j:I

    .line 39
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    move-result-object v8

    .line 43
    filled-new-array/range {v0 .. v8}, [Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 50
    move-result v0

    .line 51
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "mediaItem="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/media3/common/m1$k;->c:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", period="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Landroidx/media3/common/m1$k;->f:I

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", pos="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-wide v1, p0, Landroidx/media3/common/m1$k;->g:J

    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object v0

    .line 37
    iget v1, p0, Landroidx/media3/common/m1$k;->i:I

    .line 39
    const/4 v2, -0x1

    .line 40
    if-ne v1, v2, :cond_0

    .line 42
    return-object v0

    .line 43
    :cond_0
    const-string v1, ", contentPos="

    .line 45
    invoke-static {v0, v1}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    move-result-object v0

    .line 49
    iget-wide v1, p0, Landroidx/media3/common/m1$k;->h:J

    .line 51
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 54
    const-string v1, ", adGroup="

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    iget v1, p0, Landroidx/media3/common/m1$k;->i:I

    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    const-string v1, ", ad="

    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    iget v1, p0, Landroidx/media3/common/m1$k;->j:I

    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    move-result-object v0

    .line 78
    return-object v0
.end method
