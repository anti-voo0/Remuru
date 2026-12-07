.class public Landroidx/core/provider/h$c;
.super Ljava/lang/Object;
.source "FontsContractCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/provider/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field private final a:Landroid/net/Uri;

.field private final b:I

.field private final c:I

.field private final d:Z

.field private final e:I


# direct methods
.method public constructor <init>(Landroid/net/Uri;IIZI)V
    .locals 0
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
            to = 0x3e8L
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p1, p0, Landroidx/core/provider/h$c;->a:Landroid/net/Uri;

    .line 9
    iput p2, p0, Landroidx/core/provider/h$c;->b:I

    .line 11
    iput p3, p0, Landroidx/core/provider/h$c;->c:I

    .line 13
    iput-boolean p4, p0, Landroidx/core/provider/h$c;->d:Z

    .line 15
    iput p5, p0, Landroidx/core/provider/h$c;->e:I

    .line 17
    return-void
.end method

.method static a(Landroid/net/Uri;IIZI)Landroidx/core/provider/h$c;
    .locals 6
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
            to = 0x3e8L
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/core/provider/h$c;

    .line 3
    move-object v1, p0

    .line 4
    move v2, p1

    .line 5
    move v3, p2

    .line 6
    move v4, p3

    .line 7
    move v5, p4

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/core/provider/h$c;-><init>(Landroid/net/Uri;IIZI)V

    .line 11
    return-object v0
.end method


# virtual methods
.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/provider/h$c;->e:I

    .line 3
    return v0
.end method

.method public c()I
    .locals 1
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/provider/h$c;->b:I

    .line 3
    return v0
.end method

.method public d()Landroid/net/Uri;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/provider/h$c;->a:Landroid/net/Uri;

    .line 3
    return-object v0
.end method

.method public e()I
    .locals 1
    .annotation build Landroidx/annotation/g0;
        from = 0x1L
        to = 0x3e8L
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/provider/h$c;->c:I

    .line 3
    return v0
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/provider/h$c;->d:Z

    .line 3
    return v0
.end method
