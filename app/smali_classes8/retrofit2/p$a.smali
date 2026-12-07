.class final Lretrofit2/p$a;
.super Lretrofit2/p;
.source "Platform.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lretrofit2/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lretrofit2/p$a$a;
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lretrofit2/p;-><init>(Z)V

    .line 5
    return-void
.end method


# virtual methods
.method public c()Ljava/util/concurrent/Executor;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lretrofit2/p$a$a;

    .line 3
    invoke-direct {v0}, Lretrofit2/p$a$a;-><init>()V

    .line 6
    return-object v0
.end method
