.class Lcom/google/android/material/loadingindicator/LoadingIndicator$b;
.super Ljava/lang/Object;
.source "LoadingIndicator.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/loadingindicator/LoadingIndicator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/loadingindicator/LoadingIndicator;


# direct methods
.method constructor <init>(Lcom/google/android/material/loadingindicator/LoadingIndicator;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/LoadingIndicator$b;->a:Lcom/google/android/material/loadingindicator/LoadingIndicator;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/LoadingIndicator$b;->a:Lcom/google/android/material/loadingindicator/LoadingIndicator;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/loadingindicator/LoadingIndicator;->b(Lcom/google/android/material/loadingindicator/LoadingIndicator;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/LoadingIndicator$b;->a:Lcom/google/android/material/loadingindicator/LoadingIndicator;

    .line 8
    const-wide/16 v1, -0x1

    .line 10
    invoke-static {v0, v1, v2}, Lcom/google/android/material/loadingindicator/LoadingIndicator;->c(Lcom/google/android/material/loadingindicator/LoadingIndicator;J)J

    .line 13
    return-void
.end method
