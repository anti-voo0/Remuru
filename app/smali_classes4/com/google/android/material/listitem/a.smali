.class public final synthetic Lcom/google/android/material/listitem/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/material/listitem/ListItemLayout;

.field public final synthetic b:Z

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/listitem/ListItemLayout;ZII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/listitem/a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 6
    iput-boolean p2, p0, Lcom/google/android/material/listitem/a;->b:Z

    .line 8
    iput p3, p0, Lcom/google/android/material/listitem/a;->c:I

    .line 10
    iput p4, p0, Lcom/google/android/material/listitem/a;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/a;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    iget-boolean v1, p0, Lcom/google/android/material/listitem/a;->b:Z

    .line 5
    iget v2, p0, Lcom/google/android/material/listitem/a;->c:I

    .line 7
    iget v3, p0, Lcom/google/android/material/listitem/a;->d:I

    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/google/android/material/listitem/ListItemLayout;->a(Lcom/google/android/material/listitem/ListItemLayout;ZII)V

    .line 12
    return-void
.end method
