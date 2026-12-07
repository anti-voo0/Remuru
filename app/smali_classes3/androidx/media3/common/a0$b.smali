.class public final Landroidx/media3/common/a0$b;
.super Ljava/lang/Object;
.source "ColorInfo.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private d:[B
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:I

.field private f:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Landroidx/media3/common/a0$b;->a:I

    .line 4
    iput v0, p0, Landroidx/media3/common/a0$b;->b:I

    .line 5
    iput v0, p0, Landroidx/media3/common/a0$b;->c:I

    .line 6
    iput v0, p0, Landroidx/media3/common/a0$b;->e:I

    .line 7
    iput v0, p0, Landroidx/media3/common/a0$b;->f:I

    return-void
.end method

.method private constructor <init>(Landroidx/media3/common/a0;)V
    .locals 1

    .prologue
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iget v0, p1, Landroidx/media3/common/a0;->a:I

    iput v0, p0, Landroidx/media3/common/a0$b;->a:I

    .line 10
    iget v0, p1, Landroidx/media3/common/a0;->b:I

    iput v0, p0, Landroidx/media3/common/a0$b;->b:I

    .line 11
    iget v0, p1, Landroidx/media3/common/a0;->c:I

    iput v0, p0, Landroidx/media3/common/a0$b;->c:I

    .line 12
    iget-object v0, p1, Landroidx/media3/common/a0;->d:[B

    iput-object v0, p0, Landroidx/media3/common/a0$b;->d:[B

    .line 13
    iget v0, p1, Landroidx/media3/common/a0;->e:I

    iput v0, p0, Landroidx/media3/common/a0$b;->e:I

    .line 14
    iget p1, p1, Landroidx/media3/common/a0;->f:I

    iput p1, p0, Landroidx/media3/common/a0$b;->f:I

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/a0;Landroidx/media3/common/a0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/a0$b;-><init>(Landroidx/media3/common/a0;)V

    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/common/a0;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/a0;

    .line 3
    iget v1, p0, Landroidx/media3/common/a0$b;->a:I

    .line 5
    iget v2, p0, Landroidx/media3/common/a0$b;->b:I

    .line 7
    iget v3, p0, Landroidx/media3/common/a0$b;->c:I

    .line 9
    iget-object v4, p0, Landroidx/media3/common/a0$b;->d:[B

    .line 11
    iget v5, p0, Landroidx/media3/common/a0$b;->e:I

    .line 13
    iget v6, p0, Landroidx/media3/common/a0$b;->f:I

    .line 15
    const/4 v7, 0x0

    .line 16
    invoke-direct/range {v0 .. v7}, Landroidx/media3/common/a0;-><init>(III[BIILandroidx/media3/common/a0$a;)V

    .line 19
    return-object v0
.end method

.method public b(I)Landroidx/media3/common/a0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/a0$b;->f:I

    .line 3
    return-object p0
.end method

.method public c(I)Landroidx/media3/common/a0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/a0$b;->b:I

    .line 3
    return-object p0
.end method

.method public d(I)Landroidx/media3/common/a0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/a0$b;->a:I

    .line 3
    return-object p0
.end method

.method public e(I)Landroidx/media3/common/a0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/a0$b;->c:I

    .line 3
    return-object p0
.end method

.method public f([B)Landroidx/media3/common/a0$b;
    .locals 0
    .param p1    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/a0$b;->d:[B

    .line 3
    return-object p0
.end method

.method public g(I)Landroidx/media3/common/a0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/a0$b;->e:I

    .line 3
    return-object p0
.end method
