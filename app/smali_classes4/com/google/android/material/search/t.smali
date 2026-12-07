.class public final synthetic Lcom/google/android/material/search/t;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/android/material/internal/g0$e;


# instance fields
.field public final synthetic a:Lcom/google/android/material/search/SearchView;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/search/SearchView;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/search/t;->a:Lcom/google/android/material/search/SearchView;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Landroidx/core/view/o3;Lcom/google/android/material/internal/g0$f;)Landroidx/core/view/o3;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/t;->a:Lcom/google/android/material/search/SearchView;

    .line 3
    invoke-static {v0, p1, p2, p3}, Lcom/google/android/material/search/SearchView;->j(Lcom/google/android/material/search/SearchView;Landroid/view/View;Landroidx/core/view/o3;Lcom/google/android/material/internal/g0$f;)Landroidx/core/view/o3;

    .line 6
    return-object p2
.end method
