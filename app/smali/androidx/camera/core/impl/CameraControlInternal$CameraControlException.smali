.class public final Landroidx/camera/core/impl/CameraControlInternal$CameraControlException;
.super Ljava/lang/Exception;
.source "CameraControlInternal.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/impl/CameraControlInternal;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CameraControlException"
.end annotation


# instance fields
.field private a:Landroidx/camera/core/impl/t;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/camera/core/impl/t;)V
    .locals 0
    .param p1    # Landroidx/camera/core/impl/t;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/camera/core/impl/CameraControlInternal$CameraControlException;->a:Landroidx/camera/core/impl/t;

    return-void
.end method

.method public constructor <init>(Landroidx/camera/core/impl/t;Ljava/lang/Throwable;)V
    .locals 0
    .param p1    # Landroidx/camera/core/impl/t;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 3
    invoke-direct {p0, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/impl/CameraControlInternal$CameraControlException;->a:Landroidx/camera/core/impl/t;

    return-void
.end method


# virtual methods
.method public a()Landroidx/camera/core/impl/t;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/CameraControlInternal$CameraControlException;->a:Landroidx/camera/core/impl/t;

    .line 3
    return-object v0
.end method
