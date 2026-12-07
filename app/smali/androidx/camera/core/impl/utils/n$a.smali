.class final Landroidx/camera/core/impl/utils/n$a;
.super Ljava/lang/Object;
.source "ExifOutputStream.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/impl/utils/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation


# static fields
.field public static final a:S = -0x28s

.field public static final b:S = -0x1fs

.field public static final c:S = -0x27s

.field public static final d:S = -0x40s

.field public static final e:S = -0x31s

.field public static final f:S = -0x3cs

.field public static final g:S = -0x38s

.field public static final h:S = -0x34s


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(S)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, -0x40

    .line 3
    if-lt p0, v0, :cond_0

    .line 5
    const/16 v0, -0x31

    .line 7
    if-gt p0, v0, :cond_0

    .line 9
    const/16 v0, -0x3c

    .line 11
    if-eq p0, v0, :cond_0

    .line 13
    const/16 v0, -0x38

    .line 15
    if-eq p0, v0, :cond_0

    .line 17
    const/16 v0, -0x34

    .line 19
    if-eq p0, v0, :cond_0

    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method
