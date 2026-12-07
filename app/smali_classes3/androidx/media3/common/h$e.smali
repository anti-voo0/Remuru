.class public final Landroidx/media3/common/h$e;
.super Ljava/lang/Object;
.source "AudioAttributes.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private d:I

.field private e:I

.field private f:Z

.field private g:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/media3/common/h$e;->a:I

    .line 7
    iput v0, p0, Landroidx/media3/common/h$e;->b:I

    .line 9
    const/4 v1, 0x1

    .line 10
    iput v1, p0, Landroidx/media3/common/h$e;->c:I

    .line 12
    iput v1, p0, Landroidx/media3/common/h$e;->d:I

    .line 14
    iput v0, p0, Landroidx/media3/common/h$e;->e:I

    .line 16
    iput-boolean v0, p0, Landroidx/media3/common/h$e;->f:Z

    .line 18
    iput-boolean v1, p0, Landroidx/media3/common/h$e;->g:Z

    .line 20
    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/common/h;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/h;

    .line 3
    iget v1, p0, Landroidx/media3/common/h$e;->a:I

    .line 5
    iget v2, p0, Landroidx/media3/common/h$e;->b:I

    .line 7
    iget v3, p0, Landroidx/media3/common/h$e;->c:I

    .line 9
    iget v4, p0, Landroidx/media3/common/h$e;->d:I

    .line 11
    iget v5, p0, Landroidx/media3/common/h$e;->e:I

    .line 13
    iget-boolean v6, p0, Landroidx/media3/common/h$e;->f:Z

    .line 15
    iget-boolean v7, p0, Landroidx/media3/common/h$e;->g:Z

    .line 17
    const/4 v8, 0x0

    .line 18
    invoke-direct/range {v0 .. v8}, Landroidx/media3/common/h;-><init>(IIIIIZZLandroidx/media3/common/h$a;)V

    .line 21
    return-object v0
.end method

.method public b(I)Landroidx/media3/common/h$e;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/h$e;->d:I

    .line 3
    return-object p0
.end method

.method public c(I)Landroidx/media3/common/h$e;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/h$e;->a:I

    .line 3
    return-object p0
.end method

.method public d(I)Landroidx/media3/common/h$e;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/h$e;->b:I

    .line 3
    return-object p0
.end method

.method public e(Z)Landroidx/media3/common/h$e;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/h$e;->g:Z

    .line 3
    return-object p0
.end method

.method public f(Z)Landroidx/media3/common/h$e;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/h$e;->f:Z

    .line 3
    return-object p0
.end method

.method public g(I)Landroidx/media3/common/h$e;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/h$e;->e:I

    .line 3
    return-object p0
.end method

.method public h(I)Landroidx/media3/common/h$e;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/h$e;->c:I

    .line 3
    return-object p0
.end method
