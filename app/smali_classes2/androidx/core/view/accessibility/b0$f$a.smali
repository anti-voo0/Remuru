.class public final Landroidx/core/view/accessibility/b0$f$a;
.super Ljava/lang/Object;
.source "AccessibilityNodeInfoCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/accessibility/b0$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:I

.field private b:I

.field private c:Z

.field private d:I

.field private e:I

.field private f:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/core/view/accessibility/b0$f$a;->a:I

    .line 7
    iput v0, p0, Landroidx/core/view/accessibility/b0$f$a;->b:I

    .line 9
    iput-boolean v0, p0, Landroidx/core/view/accessibility/b0$f$a;->c:Z

    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Landroidx/core/view/accessibility/b0$f$a;->e:I

    .line 14
    iput v0, p0, Landroidx/core/view/accessibility/b0$f$a;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public a()Landroidx/core/view/accessibility/b0$f;
    .locals 8

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x23

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget v2, p0, Landroidx/core/view/accessibility/b0$f$a;->a:I

    .line 9
    iget v3, p0, Landroidx/core/view/accessibility/b0$f$a;->b:I

    .line 11
    iget-boolean v4, p0, Landroidx/core/view/accessibility/b0$f$a;->c:Z

    .line 13
    iget v5, p0, Landroidx/core/view/accessibility/b0$f$a;->d:I

    .line 15
    iget v6, p0, Landroidx/core/view/accessibility/b0$f$a;->e:I

    .line 17
    iget v7, p0, Landroidx/core/view/accessibility/b0$f$a;->f:I

    .line 19
    invoke-static/range {v2 .. v7}, Landroidx/core/view/accessibility/b0$e;->a(IIZIII)Landroidx/core/view/accessibility/b0$f;

    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    iget v0, p0, Landroidx/core/view/accessibility/b0$f$a;->a:I

    .line 26
    iget v1, p0, Landroidx/core/view/accessibility/b0$f$a;->b:I

    .line 28
    iget-boolean v2, p0, Landroidx/core/view/accessibility/b0$f$a;->c:Z

    .line 30
    iget v3, p0, Landroidx/core/view/accessibility/b0$f$a;->d:I

    .line 32
    invoke-static {v0, v1, v2, v3}, Landroidx/core/view/accessibility/b0$f;->h(IIZI)Landroidx/core/view/accessibility/b0$f;

    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.method public b(I)Landroidx/core/view/accessibility/b0$f$a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/view/accessibility/b0$f$a;->b:I

    .line 3
    return-object p0
.end method

.method public c(Z)Landroidx/core/view/accessibility/b0$f$a;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/view/accessibility/b0$f$a;->c:Z

    .line 3
    return-object p0
.end method

.method public d(I)Landroidx/core/view/accessibility/b0$f$a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/view/accessibility/b0$f$a;->f:I

    .line 3
    return-object p0
.end method

.method public e(I)Landroidx/core/view/accessibility/b0$f$a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/view/accessibility/b0$f$a;->e:I

    .line 3
    return-object p0
.end method

.method public f(I)Landroidx/core/view/accessibility/b0$f$a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/view/accessibility/b0$f$a;->a:I

    .line 3
    return-object p0
.end method

.method public g(I)Landroidx/core/view/accessibility/b0$f$a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/view/accessibility/b0$f$a;->d:I

    .line 3
    return-object p0
.end method
