.class public final Lcom/bumptech/glide/load/resource/drawable/c;
.super Lcom/bumptech/glide/l;
.source "DrawableTransitionOptions.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/bumptech/glide/l<",
        "Lcom/bumptech/glide/load/resource/drawable/c;",
        "Landroid/graphics/drawable/Drawable;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/l;-><init>()V

    .line 4
    return-void
.end method

.method public static l(Lcom/bumptech/glide/request/transition/g;)Lcom/bumptech/glide/load/resource/drawable/c;
    .locals 1
    .param p0    # Lcom/bumptech/glide/request/transition/g;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/request/transition/g<",
            "Landroid/graphics/drawable/Drawable;",
            ">;)",
            "Lcom/bumptech/glide/load/resource/drawable/c;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/resource/drawable/c;

    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/drawable/c;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/l;->f(Lcom/bumptech/glide/request/transition/g;)Lcom/bumptech/glide/l;

    .line 9
    return-object v0
.end method

.method public static m()Lcom/bumptech/glide/load/resource/drawable/c;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/resource/drawable/c;

    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/drawable/c;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/bumptech/glide/load/resource/drawable/c;->h()Lcom/bumptech/glide/load/resource/drawable/c;

    .line 9
    return-object v0
.end method

.method public static n(I)Lcom/bumptech/glide/load/resource/drawable/c;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/resource/drawable/c;

    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/drawable/c;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/load/resource/drawable/c;->i(I)Lcom/bumptech/glide/load/resource/drawable/c;

    .line 9
    return-object v0
.end method

.method public static o(Lcom/bumptech/glide/request/transition/c$a;)Lcom/bumptech/glide/load/resource/drawable/c;
    .locals 1
    .param p0    # Lcom/bumptech/glide/request/transition/c$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/resource/drawable/c;

    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/drawable/c;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/load/resource/drawable/c;->j(Lcom/bumptech/glide/request/transition/c$a;)Lcom/bumptech/glide/load/resource/drawable/c;

    .line 9
    return-object v0
.end method

.method public static p(Lcom/bumptech/glide/request/transition/c;)Lcom/bumptech/glide/load/resource/drawable/c;
    .locals 1
    .param p0    # Lcom/bumptech/glide/request/transition/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/resource/drawable/c;

    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/drawable/c;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/l;->f(Lcom/bumptech/glide/request/transition/g;)Lcom/bumptech/glide/l;

    .line 9
    return-object v0
.end method


# virtual methods
.method public h()Lcom/bumptech/glide/load/resource/drawable/c;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/request/transition/c$a;

    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/request/transition/c$a;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/bumptech/glide/request/transition/c$a;->a()Lcom/bumptech/glide/request/transition/c;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/bumptech/glide/l;->f(Lcom/bumptech/glide/request/transition/g;)Lcom/bumptech/glide/l;

    .line 13
    return-object p0
.end method

.method public i(I)Lcom/bumptech/glide/load/resource/drawable/c;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/request/transition/c$a;

    .line 3
    invoke-direct {v0, p1}, Lcom/bumptech/glide/request/transition/c$a;-><init>(I)V

    .line 6
    invoke-virtual {v0}, Lcom/bumptech/glide/request/transition/c$a;->a()Lcom/bumptech/glide/request/transition/c;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/l;->f(Lcom/bumptech/glide/request/transition/g;)Lcom/bumptech/glide/l;

    .line 13
    return-object p0
.end method

.method public j(Lcom/bumptech/glide/request/transition/c$a;)Lcom/bumptech/glide/load/resource/drawable/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/request/transition/c$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/bumptech/glide/request/transition/c$a;->a()Lcom/bumptech/glide/request/transition/c;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/l;->f(Lcom/bumptech/glide/request/transition/g;)Lcom/bumptech/glide/l;

    .line 8
    return-object p0
.end method

.method public k(Lcom/bumptech/glide/request/transition/c;)Lcom/bumptech/glide/load/resource/drawable/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/request/transition/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/l;->f(Lcom/bumptech/glide/request/transition/g;)Lcom/bumptech/glide/l;

    .line 4
    return-object p0
.end method
