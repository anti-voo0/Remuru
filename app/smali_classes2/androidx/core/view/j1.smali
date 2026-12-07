.class public Landroidx/core/view/j1;
.super Ljava/lang/Object;
.source "ScrollFeedbackProviderCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/j1$b;,
        Landroidx/core/view/j1$d;,
        Landroidx/core/view/j1$c;
    }
.end annotation


# instance fields
.field private final a:Landroidx/core/view/j1$d;


# direct methods
.method private constructor <init>(Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    const/16 v1, 0x23

    .line 8
    if-lt v0, v1, :cond_0

    .line 10
    new-instance v0, Landroidx/core/view/j1$b;

    .line 12
    invoke-direct {v0, p1}, Landroidx/core/view/j1$b;-><init>(Landroid/view/View;)V

    .line 15
    iput-object v0, p0, Landroidx/core/view/j1;->a:Landroidx/core/view/j1$d;

    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Landroidx/core/view/j1$c;

    .line 20
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 23
    iput-object p1, p0, Landroidx/core/view/j1;->a:Landroidx/core/view/j1$d;

    .line 25
    return-void
.end method

.method public static a(Landroid/view/View;)Landroidx/core/view/j1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/core/view/j1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/core/view/j1;-><init>(Landroid/view/View;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b(IIIZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/j1;->a:Landroidx/core/view/j1$d;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/core/view/j1$d;->a(IIIZ)V

    .line 6
    return-void
.end method

.method public c(IIII)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/j1;->a:Landroidx/core/view/j1$d;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/core/view/j1$d;->b(IIII)V

    .line 6
    return-void
.end method

.method public d(III)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/j1;->a:Landroidx/core/view/j1$d;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/core/view/j1$d;->c(III)V

    .line 6
    return-void
.end method
