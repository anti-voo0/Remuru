.class public final synthetic Lcom/google/android/material/search/g0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/dynamicanimation/animation/h$q;


# instance fields
.field public final synthetic a:Lcom/google/android/material/search/f0$f;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/appcompat/widget/Toolbar;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/search/f0$f;ZLandroidx/appcompat/widget/Toolbar;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/search/g0;->a:Lcom/google/android/material/search/f0$f;

    .line 6
    iput-boolean p2, p0, Lcom/google/android/material/search/g0;->b:Z

    .line 8
    iput-object p3, p0, Lcom/google/android/material/search/g0;->c:Landroidx/appcompat/widget/Toolbar;

    .line 10
    return-void
.end method


# virtual methods
.method public final a(Landroidx/dynamicanimation/animation/h;ZFF)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/g0;->a:Lcom/google/android/material/search/f0$f;

    .line 3
    iget-boolean v1, p0, Lcom/google/android/material/search/g0;->b:Z

    .line 5
    iget-object v2, p0, Lcom/google/android/material/search/g0;->c:Landroidx/appcompat/widget/Toolbar;

    .line 7
    move-object v3, p1

    .line 8
    move v4, p2

    .line 9
    move v5, p3

    .line 10
    move v6, p4

    .line 11
    invoke-static/range {v0 .. v6}, Lcom/google/android/material/search/f0$f;->h(Lcom/google/android/material/search/f0$f;ZLandroidx/appcompat/widget/Toolbar;Landroidx/dynamicanimation/animation/h;ZFF)V

    .line 14
    return-void
.end method
