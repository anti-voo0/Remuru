.class public final Landroidx/media3/datasource/w$a;
.super Ljava/lang/Object;
.source "DefaultDataSource.java"

# interfaces
.implements Landroidx/media3/datasource/o$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/datasource/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroidx/media3/datasource/o$a;

.field private c:Landroidx/media3/datasource/m1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/z$b;

    invoke-direct {v0}, Landroidx/media3/datasource/z$b;-><init>()V

    invoke-direct {p0, p1, v0}, Landroidx/media3/datasource/w$a;-><init>(Landroid/content/Context;Landroidx/media3/datasource/o$a;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/datasource/o$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/datasource/w$a;->a:Landroid/content/Context;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    iput-object p2, p0, Landroidx/media3/datasource/w$a;->b:Landroidx/media3/datasource/o$a;

    return-void
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/media3/datasource/o;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/datasource/w$a;->c()Landroidx/media3/datasource/w;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()Landroidx/media3/datasource/w;
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/w;

    .line 3
    iget-object v1, p0, Landroidx/media3/datasource/w$a;->a:Landroid/content/Context;

    .line 5
    iget-object v2, p0, Landroidx/media3/datasource/w$a;->b:Landroidx/media3/datasource/o$a;

    .line 7
    invoke-interface {v2}, Landroidx/media3/datasource/o$a;->a()Landroidx/media3/datasource/o;

    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2}, Landroidx/media3/datasource/w;-><init>(Landroid/content/Context;Landroidx/media3/datasource/o;)V

    .line 14
    iget-object v1, p0, Landroidx/media3/datasource/w$a;->c:Landroidx/media3/datasource/m1;

    .line 16
    if-eqz v1, :cond_0

    .line 18
    invoke-virtual {v0, v1}, Landroidx/media3/datasource/w;->k(Landroidx/media3/datasource/m1;)V

    .line 21
    :cond_0
    return-object v0
.end method

.method public d(Landroidx/media3/datasource/m1;)Landroidx/media3/datasource/w$a;
    .locals 0
    .param p1    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/datasource/w$a;->c:Landroidx/media3/datasource/m1;

    .line 3
    return-object p0
.end method
