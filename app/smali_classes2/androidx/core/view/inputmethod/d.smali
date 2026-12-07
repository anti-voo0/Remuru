.class public final Landroidx/core/view/inputmethod/d;
.super Ljava/lang/Object;
.source "InputContentInfoCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/inputmethod/d$a;,
        Landroidx/core/view/inputmethod/d$c;,
        Landroidx/core/view/inputmethod/d$b;
    }
.end annotation


# instance fields
.field private final a:Landroidx/core/view/inputmethod/d$c;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroidx/core/view/inputmethod/d$a;

    invoke-direct {v0, p1, p2, p3}, Landroidx/core/view/inputmethod/d$a;-><init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V

    iput-object v0, p0, Landroidx/core/view/inputmethod/d;->a:Landroidx/core/view/inputmethod/d$c;

    return-void
.end method

.method private constructor <init>(Landroidx/core/view/inputmethod/d$c;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/view/inputmethod/d;->a:Landroidx/core/view/inputmethod/d$c;

    return-void
.end method

.method public static g(Ljava/lang/Object;)Landroidx/core/view/inputmethod/d;
    .locals 2

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Landroidx/core/view/inputmethod/d;

    .line 7
    new-instance v1, Landroidx/core/view/inputmethod/d$a;

    .line 9
    invoke-direct {v1, p0}, Landroidx/core/view/inputmethod/d$a;-><init>(Ljava/lang/Object;)V

    .line 12
    invoke-direct {v0, v1}, Landroidx/core/view/inputmethod/d;-><init>(Landroidx/core/view/inputmethod/d$c;)V

    .line 15
    return-object v0
.end method


# virtual methods
.method public a()Landroid/net/Uri;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/inputmethod/d;->a:Landroidx/core/view/inputmethod/d$c;

    .line 3
    invoke-interface {v0}, Landroidx/core/view/inputmethod/d$c;->c()Landroid/net/Uri;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b()Landroid/content/ClipDescription;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/inputmethod/d;->a:Landroidx/core/view/inputmethod/d$c;

    .line 3
    invoke-interface {v0}, Landroidx/core/view/inputmethod/d$c;->e()Landroid/content/ClipDescription;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c()Landroid/net/Uri;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/inputmethod/d;->a:Landroidx/core/view/inputmethod/d$c;

    .line 3
    invoke-interface {v0}, Landroidx/core/view/inputmethod/d$c;->b()Landroid/net/Uri;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/inputmethod/d;->a:Landroidx/core/view/inputmethod/d$c;

    .line 3
    invoke-interface {v0}, Landroidx/core/view/inputmethod/d$c;->f()V

    .line 6
    return-void
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/inputmethod/d;->a:Landroidx/core/view/inputmethod/d$c;

    .line 3
    invoke-interface {v0}, Landroidx/core/view/inputmethod/d$c;->d()V

    .line 6
    return-void
.end method

.method public f()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/inputmethod/d;->a:Landroidx/core/view/inputmethod/d$c;

    .line 3
    invoke-interface {v0}, Landroidx/core/view/inputmethod/d$c;->a()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
