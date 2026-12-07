.class public interface abstract Landroidx/constraintlayout/core/motion/utils/v$d;
.super Ljava/lang/Object;
.source "TypedValues.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/motion/utils/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "d"
.end annotation


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/lang/String;

.field public static final c:Ljava/lang/String;

.field public static final d:I = 0x258

.field public static final e:I = 0x259

.field public static final f:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "MotionScene"

    sput-object v0, Landroidx/constraintlayout/core/motion/utils/v$d;->a:Ljava/lang/String;

    const-string v0, "defaultDuration"

    sput-object v0, Landroidx/constraintlayout/core/motion/utils/v$d;->b:Ljava/lang/String;

    const-string v0, "layoutDuringTransition"

    sput-object v0, Landroidx/constraintlayout/core/motion/utils/v$d;->c:Ljava/lang/String;

    .line 1
    const-string v0, "defaultDuration"

    .line 3
    const-string v1, "layoutDuringTransition"

    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Landroidx/constraintlayout/core/motion/utils/v$d;->f:[Ljava/lang/String;

    .line 11
    return-void
.end method

.method public static a(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const-string v0, "defaultDuration"

    .line 6
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 12
    const-string v0, "layoutDuringTransition"

    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_0

    .line 20
    const/4 p0, -0x1

    .line 21
    return p0

    .line 22
    :cond_0
    const/16 p0, 0x259

    .line 24
    return p0

    .line 25
    :cond_1
    const/16 p0, 0x258

    .line 27
    return p0
.end method

.method public static getType(I)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x258

    .line 3
    if-eq p0, v0, :cond_1

    .line 5
    const/16 v0, 0x259

    .line 7
    if-eq p0, v0, :cond_0

    .line 9
    const/4 p0, -0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_1
    const/4 p0, 0x2

    .line 14
    return p0
.end method
