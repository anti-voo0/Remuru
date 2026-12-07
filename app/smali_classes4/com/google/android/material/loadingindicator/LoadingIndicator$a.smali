.class Lcom/google/android/material/loadingindicator/LoadingIndicator$a;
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
    iput-object p1, p0, Lcom/google/android/material/loadingindicator/LoadingIndicator$a;->a:Lcom/google/android/material/loadingindicator/LoadingIndicator;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/loadingindicator/LoadingIndicator$a;->a:Lcom/google/android/material/loadingindicator/LoadingIndicator;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/loadingindicator/LoadingIndicator;->a(Lcom/google/android/material/loadingindicator/LoadingIndicator;)V

    .line 6
    return-void
.end method
