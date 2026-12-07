.class public final Landroidx/core/view/r2$a;
.super Ljava/lang/Object;
.source "WindowInsetsAnimationCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/r2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Landroidx/core/graphics/m;

.field private final b:Landroidx/core/graphics/m;


# direct methods
.method private constructor <init>(Landroid/view/WindowInsetsAnimation$Bounds;)V
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1e
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    invoke-static {p1}, Landroidx/core/view/r2$d;->k(Landroid/view/WindowInsetsAnimation$Bounds;)Landroidx/core/graphics/m;

    move-result-object v0

    iput-object v0, p0, Landroidx/core/view/r2$a;->a:Landroidx/core/graphics/m;

    .line 6
    invoke-static {p1}, Landroidx/core/view/d3;->a(Landroid/view/WindowInsetsAnimation$Bounds;)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, Landroidx/core/graphics/m;->g(Landroid/graphics/Insets;)Landroidx/core/graphics/m;

    move-result-object p1

    .line 7
    iput-object p1, p0, Landroidx/core/view/r2$a;->b:Landroidx/core/graphics/m;

    return-void
.end method

.method public constructor <init>(Landroidx/core/graphics/m;Landroidx/core/graphics/m;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/core/view/r2$a;->a:Landroidx/core/graphics/m;

    .line 3
    iput-object p2, p0, Landroidx/core/view/r2$a;->b:Landroidx/core/graphics/m;

    return-void
.end method

.method public static e(Landroid/view/WindowInsetsAnimation$Bounds;)Landroidx/core/view/r2$a;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1e
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/core/view/r2$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/core/view/r2$a;-><init>(Landroid/view/WindowInsetsAnimation$Bounds;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public a()Landroidx/core/graphics/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r2$a;->a:Landroidx/core/graphics/m;

    .line 3
    return-object v0
.end method

.method public b()Landroidx/core/graphics/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r2$a;->b:Landroidx/core/graphics/m;

    .line 3
    return-object v0
.end method

.method public c(Landroidx/core/graphics/m;)Landroidx/core/view/r2$a;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/core/view/r2$a;

    .line 3
    iget-object v1, p0, Landroidx/core/view/r2$a;->a:Landroidx/core/graphics/m;

    .line 5
    iget v2, p1, Landroidx/core/graphics/m;->a:I

    .line 7
    iget v3, p1, Landroidx/core/graphics/m;->b:I

    .line 9
    iget v4, p1, Landroidx/core/graphics/m;->c:I

    .line 11
    iget v5, p1, Landroidx/core/graphics/m;->d:I

    .line 13
    invoke-static {v1, v2, v3, v4, v5}, Landroidx/core/view/o3;->z(Landroidx/core/graphics/m;IIII)Landroidx/core/graphics/m;

    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Landroidx/core/view/r2$a;->b:Landroidx/core/graphics/m;

    .line 19
    iget v3, p1, Landroidx/core/graphics/m;->a:I

    .line 21
    iget v4, p1, Landroidx/core/graphics/m;->b:I

    .line 23
    iget v5, p1, Landroidx/core/graphics/m;->c:I

    .line 25
    iget p1, p1, Landroidx/core/graphics/m;->d:I

    .line 27
    invoke-static {v2, v3, v4, v5, p1}, Landroidx/core/view/o3;->z(Landroidx/core/graphics/m;IIII)Landroidx/core/graphics/m;

    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, v1, p1}, Landroidx/core/view/r2$a;-><init>(Landroidx/core/graphics/m;Landroidx/core/graphics/m;)V

    .line 34
    return-object v0
.end method

.method public d()Landroid/view/WindowInsetsAnimation$Bounds;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1e
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/core/view/r2$d;->i(Landroidx/core/view/r2$a;)Landroid/view/WindowInsetsAnimation$Bounds;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Bounds{lower="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/core/view/r2$a;->a:Landroidx/core/graphics/m;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, " upper="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/core/view/r2$a;->b:Landroidx/core/graphics/m;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, "}"

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method
