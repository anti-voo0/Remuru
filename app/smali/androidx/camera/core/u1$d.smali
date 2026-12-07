.class public final Landroidx/camera/core/u1$d;
.super Ljava/lang/Object;
.source "ImageCapture.java"

# interfaces
.implements Landroidx/camera/core/impl/x0;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation build Landroidx/annotation/s0;
    markerClass = {
        Landroidx/camera/core/p0;
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/u1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/camera/core/impl/x0<",
        "Landroidx/camera/core/impl/q1;",
        ">;"
    }
.end annotation


# static fields
.field private static final a:I = 0x4

.field private static final b:I

.field private static final c:I

.field private static final d:Landroidx/camera/core/resolutionselector/c;

.field private static final e:Landroidx/camera/core/impl/q1;

.field private static final f:Landroidx/camera/core/m0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/resolutionselector/c$b;

    .line 3
    invoke-direct {v0}, Landroidx/camera/core/resolutionselector/c$b;-><init>()V

    .line 6
    sget-object v1, Landroidx/camera/core/resolutionselector/a;->e:Landroidx/camera/core/resolutionselector/a;

    .line 8
    invoke-virtual {v0, v1}, Landroidx/camera/core/resolutionselector/c$b;->d(Landroidx/camera/core/resolutionselector/a;)Landroidx/camera/core/resolutionselector/c$b;

    .line 11
    sget-object v1, Landroidx/camera/core/resolutionselector/d;->c:Landroidx/camera/core/resolutionselector/d;

    .line 13
    invoke-virtual {v0, v1}, Landroidx/camera/core/resolutionselector/c$b;->f(Landroidx/camera/core/resolutionselector/d;)Landroidx/camera/core/resolutionselector/c$b;

    .line 16
    invoke-virtual {v0}, Landroidx/camera/core/resolutionselector/c$b;->a()Landroidx/camera/core/resolutionselector/c;

    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Landroidx/camera/core/u1$d;->d:Landroidx/camera/core/resolutionselector/c;

    .line 22
    sget-object v1, Landroidx/camera/core/m0;->n:Landroidx/camera/core/m0;

    .line 24
    sput-object v1, Landroidx/camera/core/u1$d;->f:Landroidx/camera/core/m0;

    .line 26
    new-instance v2, Landroidx/camera/core/u1$b;

    .line 28
    invoke-direct {v2}, Landroidx/camera/core/u1$b;-><init>()V

    .line 31
    const/4 v3, 0x4

    .line 32
    invoke-virtual {v2, v3}, Landroidx/camera/core/u1$b;->a0(I)Landroidx/camera/core/u1$b;

    .line 35
    const/4 v3, 0x0

    .line 36
    invoke-virtual {v2, v3}, Landroidx/camera/core/u1$b;->b0(I)Landroidx/camera/core/u1$b;

    .line 39
    invoke-virtual {v2, v0}, Landroidx/camera/core/u1$b;->V(Landroidx/camera/core/resolutionselector/c;)Landroidx/camera/core/u1$b;

    .line 42
    invoke-virtual {v2, v3}, Landroidx/camera/core/u1$b;->S(I)Landroidx/camera/core/u1$b;

    .line 45
    invoke-virtual {v2, v1}, Landroidx/camera/core/u1$b;->J(Landroidx/camera/core/m0;)Landroidx/camera/core/u1$b;

    .line 48
    invoke-virtual {v2}, Landroidx/camera/core/u1$b;->A()Landroidx/camera/core/impl/q1;

    .line 51
    move-result-object v0

    .line 52
    sput-object v0, Landroidx/camera/core/u1$d;->e:Landroidx/camera/core/impl/q1;

    .line 54
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a()Landroidx/camera/core/impl/q1;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/u1$d;->e:Landroidx/camera/core/impl/q1;

    .line 3
    return-object v0
.end method

.method public getConfig()Landroidx/camera/core/impl/w0;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/u1$d;->e:Landroidx/camera/core/impl/q1;

    .line 3
    return-object v0
.end method
