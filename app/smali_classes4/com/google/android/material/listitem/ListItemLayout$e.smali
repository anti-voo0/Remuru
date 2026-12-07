.class Lcom/google/android/material/listitem/ListItemLayout$e;
.super Ljava/lang/Object;
.source "ListItemLayout.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/listitem/ListItemLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "e"
.end annotation


# instance fields
.field private a:I

.field private b:I

.field private c:Z

.field private final d:Ljava/lang/Runnable;

.field final synthetic e:Lcom/google/android/material/listitem/ListItemLayout;


# direct methods
.method private constructor <init>(Lcom/google/android/material/listitem/ListItemLayout;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->e:Lcom/google/android/material/listitem/ListItemLayout;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance p1, Lcom/google/android/material/listitem/b;

    invoke-direct {p1, p0}, Lcom/google/android/material/listitem/b;-><init>(Lcom/google/android/material/listitem/ListItemLayout$e;)V

    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->d:Ljava/lang/Runnable;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/material/listitem/ListItemLayout;Lcom/google/android/material/listitem/ListItemLayout$a;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/google/android/material/listitem/ListItemLayout$e;-><init>(Lcom/google/android/material/listitem/ListItemLayout;)V

    return-void
.end method

.method public static synthetic a(Lcom/google/android/material/listitem/ListItemLayout$e;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->c:Z

    .line 4
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->e:Lcom/google/android/material/listitem/ListItemLayout;

    .line 6
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->b(Lcom/google/android/material/listitem/ListItemLayout;)Landroidx/customview/widget/d;

    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->e:Lcom/google/android/material/listitem/ListItemLayout;

    .line 14
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->b(Lcom/google/android/material/listitem/ListItemLayout;)Landroidx/customview/widget/d;

    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {v0, v1}, Landroidx/customview/widget/d;->p(Z)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    iget v0, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->a:I

    .line 27
    iget v1, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->b:I

    .line 29
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/listitem/ListItemLayout$e;->c(II)V

    .line 32
    return-void

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->e:Lcom/google/android/material/listitem/ListItemLayout;

    .line 35
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->k(Lcom/google/android/material/listitem/ListItemLayout;)I

    .line 38
    move-result v0

    .line 39
    const/4 v1, 0x2

    .line 40
    if-ne v0, v1, :cond_1

    .line 42
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->e:Lcom/google/android/material/listitem/ListItemLayout;

    .line 44
    iget v1, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->a:I

    .line 46
    iget p0, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->b:I

    .line 48
    invoke-static {v0, v1, p0}, Lcom/google/android/material/listitem/ListItemLayout;->l(Lcom/google/android/material/listitem/ListItemLayout;II)V

    .line 51
    :cond_1
    return-void
.end method

.method static synthetic b(Lcom/google/android/material/listitem/ListItemLayout$e;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/listitem/ListItemLayout$e;->c(II)V

    .line 4
    return-void
.end method

.method private c(II)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->a:I

    .line 3
    iput p2, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->b:I

    .line 5
    iget-boolean p1, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->c:Z

    .line 7
    if-nez p1, :cond_0

    .line 9
    iget-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->e:Lcom/google/android/material/listitem/ListItemLayout;

    .line 11
    iget-object p2, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->d:Ljava/lang/Runnable;

    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 16
    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, Lcom/google/android/material/listitem/ListItemLayout$e;->c:Z

    .line 19
    :cond_0
    return-void
.end method
