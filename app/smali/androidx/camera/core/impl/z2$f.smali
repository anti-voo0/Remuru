.class public abstract Landroidx/camera/core/impl/z2$f;
.super Ljava/lang/Object;
.source "SessionConfig.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/impl/z2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/impl/z2$f$a;
    }
.end annotation

.annotation build Lr5/c;
.end annotation


# static fields
.field public static final a:I = -0x1


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/camera/core/impl/DeferrableSurface;)Landroidx/camera/core/impl/z2$f$a;
    .locals 1
    .param p0    # Landroidx/camera/core/impl/DeferrableSurface;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/impl/m$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Landroidx/camera/core/impl/m$b;->f(Landroidx/camera/core/impl/DeferrableSurface;)Landroidx/camera/core/impl/z2$f$a;

    .line 9
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 11
    invoke-virtual {v0, p0}, Landroidx/camera/core/impl/m$b;->e(Ljava/util/List;)Landroidx/camera/core/impl/z2$f$a;

    .line 14
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v0, p0}, Landroidx/camera/core/impl/m$b;->d(Ljava/lang/String;)Landroidx/camera/core/impl/z2$f$a;

    .line 18
    const/4 p0, -0x1

    .line 19
    invoke-virtual {v0, p0}, Landroidx/camera/core/impl/m$b;->c(I)Landroidx/camera/core/impl/z2$f$a;

    .line 22
    invoke-virtual {v0, p0}, Landroidx/camera/core/impl/m$b;->g(I)Landroidx/camera/core/impl/z2$f$a;

    .line 25
    sget-object p0, Landroidx/camera/core/m0;->n:Landroidx/camera/core/m0;

    .line 27
    invoke-virtual {v0, p0}, Landroidx/camera/core/impl/m$b;->b(Landroidx/camera/core/m0;)Landroidx/camera/core/impl/z2$f$a;

    .line 30
    return-object v0
.end method


# virtual methods
.method public abstract b()Landroidx/camera/core/m0;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public abstract c()I
.end method

.method public abstract d()Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public abstract e()Ljava/util/List;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/DeferrableSurface;",
            ">;"
        }
    .end annotation
.end method

.method public abstract f()Landroidx/camera/core/impl/DeferrableSurface;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public abstract g()I
.end method
