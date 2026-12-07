.class public final Landroidx/core/content/res/f$f;
.super Ljava/lang/Object;
.source "FontResourcesParserCompat.java"

# interfaces
.implements Landroidx/core/content/res/f$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/content/res/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation


# instance fields
.field private final a:Landroidx/core/provider/f;

.field private final b:Landroidx/core/provider/f;

.field private final c:I

.field private final d:I

.field private final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/core/provider/f;II)V
    .locals 6

    .prologue
    const/4 v2, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move v3, p2

    move v4, p3

    .line 7
    invoke-direct/range {v0 .. v5}, Landroidx/core/content/res/f$f;-><init>(Landroidx/core/provider/f;Landroidx/core/provider/f;IILjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroidx/core/provider/f;Landroidx/core/provider/f;IILjava/lang/String;)V
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/core/content/res/f$f;->a:Landroidx/core/provider/f;

    .line 3
    iput-object p2, p0, Landroidx/core/content/res/f$f;->b:Landroidx/core/provider/f;

    .line 4
    iput p3, p0, Landroidx/core/content/res/f$f;->d:I

    .line 5
    iput p4, p0, Landroidx/core/content/res/f$f;->c:I

    .line 6
    iput-object p5, p0, Landroidx/core/content/res/f$f;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()Landroidx/core/provider/f;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/content/res/f$f;->b:Landroidx/core/provider/f;

    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/f$f;->d:I

    .line 3
    return v0
.end method

.method public c()Landroidx/core/provider/f;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/content/res/f$f;->a:Landroidx/core/provider/f;

    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/content/res/f$f;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/f$f;->c:I

    .line 3
    return v0
.end method
