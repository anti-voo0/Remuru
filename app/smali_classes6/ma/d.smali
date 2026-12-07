.class public final Lma/d;
.super Ljava/lang/Object;
.source "ForwardServiceModule_ProvideHandlerFactoryFactory.java"

# interfaces
.implements Ldagger/internal/h;


# annotations
.annotation build Ldagger/internal/e;
.end annotation

.annotation build Ldagger/internal/w;
    value = {
        "javax.inject.Named"
    }
.end annotation

.annotation build Ldagger/internal/x;
    value = "javax.inject.Singleton"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldagger/internal/h<",
        "Lcom/sand/server/http/f;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lma/b;

.field private final b:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lma/b;Ldagger/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "module",
            "contextProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lma/b;",
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lma/d;->a:Lma/b;

    .line 6
    iput-object p2, p0, Lma/d;->b:Ldagger/internal/t;

    .line 8
    return-void
.end method

.method public static a(Lma/b;Ldagger/internal/t;)Lma/d;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "module",
            "contextProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lma/b;",
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;)",
            "Lma/d;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lma/d;

    .line 3
    invoke-direct {v0, p0, p1}, Lma/d;-><init>(Lma/b;Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Lma/b;Landroid/content/Context;)Lcom/sand/server/http/f;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "instance",
            "context"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lma/b;->c(Landroid/content/Context;)Lcom/sand/server/http/f;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public b()Lcom/sand/server/http/f;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lma/d;->a:Lma/b;

    .line 3
    iget-object v1, p0, Lma/d;->b:Ldagger/internal/t;

    .line 5
    invoke-interface {v1}, Lwb/c;->get()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroid/content/Context;

    .line 11
    invoke-virtual {v0, v1}, Lma/b;->c(Landroid/content/Context;)Lcom/sand/server/http/f;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lma/d;->b()Lcom/sand/server/http/f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
